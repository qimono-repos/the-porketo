#!/usr/bin/env bash
# Install or roll back borsu. Safe to run twice.
# Does not touch nginx, the firewall, SSH, or porketo-api.
set -Eeuo pipefail
umask 077

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BORSU_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$BORSU_DIR/.." && pwd)"
TRADE_MESSAGE="$REPO_ROOT/the-porketo/no-sql/the_porketo_db/trade-message"
SCRIPTS="$REPO_ROOT/the-porketo/SCRIPTS"
UNIT=/etc/systemd/system/borsu.service
ENV_DIR=/etc/borsu
ENV_FILE="$ENV_DIR/borsu.env"
ROOT_DIR=/opt/borsu
RELEASES="$ROOT_DIR/releases"
CURRENT="$ROOT_DIR/current"
PREVIOUS="$ROOT_DIR/previous"
SERVICE_USER=borsu
SERVICE_GROUP=borsu
HOST=127.0.0.1
PORT=8090
STAMP="$(date -u +%Y%m%dT%H%M%SZ)"
JAVA_BIN=/usr/bin/java

fail() { echo "ERROR: $*" >&2; exit 1; }
need() { command -v "$1" >/dev/null 2>&1 || fail "Missing required command: $1"; }

[[ "$EUID" -eq 0 ]] || fail "Run as root: sudo bash $0 [--rollback]"

health() {
  curl --fail --silent --max-time 2 "http://$HOST:$PORT/health" >/dev/null
}

if [[ "${1:-}" == "--rollback" ]]; then
  [[ -L "$CURRENT" && -L "$PREVIOUS" ]] || fail "No current/previous release pair is available to roll back."
  CURRENT_TARGET="$(readlink -f "$CURRENT")"
  PREVIOUS_TARGET="$(readlink -f "$PREVIOUS")"
  [[ -x "$PREVIOUS_TARGET/bin/borsu" ]] || fail "Previous release is incomplete: $PREVIOUS_TARGET"
  ln -sfn "$PREVIOUS_TARGET" "$ROOT_DIR/.rollback.$STAMP"
  mv -Tf "$ROOT_DIR/.rollback.$STAMP" "$CURRENT"
  ln -sfn "$CURRENT_TARGET" "$ROOT_DIR/.previous.$STAMP"
  mv -Tf "$ROOT_DIR/.previous.$STAMP" "$PREVIOUS"
  systemctl restart borsu.service
  for _ in $(seq 1 30); do
    if health; then
      echo "Rollback successful: $(readlink -f "$CURRENT")"
      exit 0
    fi
    sleep 1
  done
  fail "Rolled-back release did not become healthy; inspect journalctl -u borsu."
fi

[[ $# -eq 0 ]] || fail "Usage: sudo bash $0 [--rollback]"
[[ -f "$BORSU_DIR/deps.edn" && -f "$BORSU_DIR/schema.graphql" ]] || fail "borsu sources missing in $BORSU_DIR"
[[ -f "$TRADE_MESSAGE/trade_message.clj" && -f "$SCRIPTS/pi_notation.clj" ]] || fail "trade-message or pi_notation missing"
[[ -x "$JAVA_BIN" ]] || fail "Ubuntu Java is missing at $JAVA_BIN"
need curl
need clojure
need systemctl

echo '=== Preflight (read only) ==='
printf 'memory_before='; free -h | awk '/Mem:/ {print $7 " available of " $2}'
printf 'disk_before='; df -h / | awk 'NR==2 {print $4 " available"}'
OLD_RELEASE=""
if [[ -L "$CURRENT" ]]; then OLD_RELEASE="$(readlink -f "$CURRENT" || true)"; fi
if [[ -e "$CURRENT" && ! -L "$CURRENT" ]]; then fail "$CURRENT exists and is not a symlink; refusing to replace it."; fi

echo '=== Resolve libraries ==='
(
  cd "$BORSU_DIR"
  clojure -Spath >/tmp/borsu-classpath.txt
)
CLASSPATH="$(cat /tmp/borsu-classpath.txt)"
rm -f /tmp/borsu-classpath.txt

echo '=== Create dedicated service identity and protected configuration ==='
getent group "$SERVICE_GROUP" >/dev/null || groupadd --system "$SERVICE_GROUP"
id "$SERVICE_USER" >/dev/null 2>&1 || useradd --system --gid "$SERVICE_GROUP" \
  --home-dir /var/lib/borsu --create-home --shell /usr/sbin/nologin "$SERVICE_USER"
install -d -o root -g root -m 0755 "$ROOT_DIR" "$RELEASES"
install -d -o "$SERVICE_USER" -g "$SERVICE_GROUP" -m 0750 /var/lib/borsu
install -d -o root -g "$SERVICE_GROUP" -m 0750 "$ENV_DIR"
if [[ ! -e "$ENV_FILE" ]]; then
  cat > "$ENV_FILE" <<EOF
# Root-managed service environment. Do not commit credentials.
MONGODB_URI=
MONGODB_DATABASE=the_porketo_db
HOST=$HOST
PORT=$PORT
EOF
  echo "Created $ENV_FILE with no Atlas credential. Type the connection string with: sudoedit $ENV_FILE"
fi
chown root:"$SERVICE_GROUP" "$ENV_FILE"
chmod 0640 "$ENV_FILE"

echo '=== Install immutable release ==='
REV="$(git -C "$REPO_ROOT" rev-parse --short HEAD 2>/dev/null || echo nogit)"
RELEASE="$RELEASES/${STAMP}-${REV}"
[[ ! -e "$RELEASE" ]] || fail "Release already exists: $RELEASE"
install -d -o root -g root -m 0755 \
  "$RELEASE/bin" "$RELEASE/lib" "$RELEASE/src" "$RELEASE/resources" \
  "$RELEASE/extra/trade-message" "$RELEASE/extra/scripts" "$RELEASE/extra/docs/wiki"

cp -a "$BORSU_DIR/src/." "$RELEASE/src/"
cp -a "$BORSU_DIR/resources/." "$RELEASE/resources/"
cp -a "$BORSU_DIR/schema.graphql" "$RELEASE/schema.graphql"
cp -a "$TRADE_MESSAGE/." "$RELEASE/extra/trade-message/"
cp -a "$SCRIPTS/pi_notation.clj" "$RELEASE/extra/scripts/pi_notation.clj"
cp -a "$REPO_ROOT/README.md" "$RELEASE/extra/docs/README.md"
cp -a "$REPO_ROOT/AGENTS.md" "$RELEASE/extra/docs/AGENTS.md"
cp -a "$REPO_ROOT/wiki/index.md" "$RELEASE/extra/docs/wiki/index.md"

IFS=':' read -r -a CP_PARTS <<< "$CLASSPATH"
for part in "${CP_PARTS[@]}"; do
  if [[ -f "$part" && "$part" == *.jar ]]; then
    cp -a "$part" "$RELEASE/lib/"
  fi
done

cat > "$RELEASE/bin/borsu" <<'EOF'
#!/bin/sh
set -eu
ROOT="$(CDPATH= cd -- "$(dirname "$0")/.." && pwd)"
CP="$ROOT/lib/*:$ROOT/src:$ROOT/resources:$ROOT/extra/trade-message:$ROOT/extra/scripts"
exec /usr/bin/java -Xmx256m -cp "$CP" clojure.main -m borsu.core
EOF
chmod 0755 "$RELEASE/bin/borsu"
chown -R root:root "$RELEASE"
chmod -R a+rX,go-w "$RELEASE"

if [[ -e "$UNIT" ]] && ! grep -q 'Managed by borsu/deploy/install.sh' "$UNIT"; then
  cp -a "$UNIT" "$UNIT.pre-borsu.$STAMP"
  echo "Backed up existing unit to $UNIT.pre-borsu.$STAMP"
fi
install -o root -g root -m 0644 "$SCRIPT_DIR/borsu.service" "$UNIT"

ln -sfn "$RELEASE" "$ROOT_DIR/.current.$STAMP"
mv -Tf "$ROOT_DIR/.current.$STAMP" "$CURRENT"
systemctl daemon-reload
systemctl enable --now borsu.service
systemctl restart borsu.service

echo '=== Check local health; roll back release if it fails ==='
HEALTHY=0
for _ in $(seq 1 40); do
  if health; then HEALTHY=1; curl --fail --silent --max-time 2 "http://$HOST:$PORT/health"; echo; break; fi
  sleep 1
done
if (( ! HEALTHY )); then
  systemctl --no-pager --full status borsu.service >&2 || true
  journalctl -u borsu.service -n 40 --no-pager >&2 || true
  if [[ -n "$OLD_RELEASE" && -d "$OLD_RELEASE" ]]; then
    ln -sfn "$OLD_RELEASE" "$ROOT_DIR/.rollback.$STAMP"
    mv -Tf "$ROOT_DIR/.rollback.$STAMP" "$CURRENT"
    systemctl restart borsu.service || true
    echo "Previous release restored: $OLD_RELEASE" >&2
  else
    systemctl stop borsu.service || true
    echo 'First deployment failed; service stopped.' >&2
  fi
  fail 'Health check failed; inspect the service journal.'
fi

if [[ -n "$OLD_RELEASE" && -d "$OLD_RELEASE" ]]; then
  ln -sfn "$OLD_RELEASE" "$ROOT_DIR/.previous.$STAMP"
  mv -Tf "$ROOT_DIR/.previous.$STAMP" "$PREVIOUS"
fi

echo '=== Atlas readiness (informational) ==='
if ! curl --fail --silent --max-time 8 "http://$HOST:$PORT/ready"; then
  echo
  echo "Atlas is not ready. Type the connection string into $ENV_FILE with sudoedit, then restart borsu."
fi
echo
echo '=== Deployment complete ==='
printf 'release=%s\ncurrent=%s\nhealth=http://%s:%s/health\nenvironment_file=%s (values not shown)\n' \
  "$RELEASE" "$(readlink -f "$CURRENT")" "$HOST" "$PORT" "$ENV_FILE"
printf 'memory_after='; free -h | awk '/Mem:/ {print $7 " available of " $2}'
printf 'disk_after='; df -h / | awk 'NR==2 {print $4 " available"}'
ss -ltnp | grep ":$PORT" || true
