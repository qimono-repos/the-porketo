// Books the 29 Dec 2026 opening balances into the_porketo_db.trades.
// Run from the repo's the-porketo/ folder:
//   mongosh "$MONGODB_URI" --file no-sql/the_porketo_db/opening-2026-12-29/import.mongosh.js
// Safe to run twice: it stops if the opening is already booked.
// Event IDs are assigned here, continuing after the highest EVT-#### already in the collection.

const docs = EJSON.parse(fs.readFileSync('no-sql/the_porketo_db/opening-2026-12-29/opening-balances.json', 'utf8'));
const t = db.getSiblingDB('the_porketo_db').trades;

print(`trades before: ${t.countDocuments()} documents`);
if (t.countDocuments({ relatedEvents: 'OPENING-2026-12-29' }) > 0) {
  print('Opening 2026-12-29 is already booked. Nothing done.');
  quit(0);
}
const last = t.find({ _id: /^EVT-\d+$/ }).sort({ _id: -1 }).limit(1).toArray()[0];
let n = last ? parseInt(last._id.slice(4), 10) : 0;
docs.forEach(d => { n += 1; d._id = 'EVT-' + String(n).padStart(4, '0'); });
const res = t.insertMany(docs);
print(`inserted ${Object.keys(res.insertedIds).length}: ${docs[0]._id} .. ${docs[docs.length - 1]._id}`);
printjson(t.aggregate([
  { $match: { relatedEvents: 'OPENING-2026-12-29' } },
  { $group: { _id: '$venue', positions: { $sum: 1 }, value: { $sum: '$openingValueUsd' } } }
]).toArray());
