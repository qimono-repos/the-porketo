# Six voices: scheduled events

Part of the [daily protocol](six-voices-daily.md). Every expert is a scheduled agent. Each one reports in its own way: WhatsApp, Slack, email or its own app. Six messages in different places at about the same time are intended.

| Paramaribo time | Event | Who |
|---|---|---|
| 11:30 | Day slot: six voices. New York opens | All |
| 11:45 and 23:45 | **Claude collects the voices** from email and Slack and sends one summary with one order. It cannot read WhatsApp | Claude |
| 11:45 | Picks and receipts go into the [decision log](../JOURNAL/2027-01-six-voices-log.md) | The asset holder decides, one record keeper writes (Claude) |
| 12:00 | Noon check: every expert reads the log | All who can schedule it |
| 23:30 | Night slot: six voices | All who can schedule it |

**Only one event a day possible?** Take 11:30, end the voice with "Absent tonight.", and read the log at the start of the next run.

**One writer:** only the record keeper edits the log, so that six agents do not overwrite each other.

## Prompt 1: the voice, 11:30 and 23:30

```text
Create a scheduled task for yourself, for my trading experiment THE-PORKETO.

COUPLE: [number]. Held: [asset]. Outsider: [asset].
WHEN: every day from 1 to 31 January 2027, time zone America/Paramaribo (UTC-3), at 11:30 and 23:30.
If you can only schedule one a day, take 11:30 and end each voice with: "Absent tonight."

AT EACH RUN
1. Open the front door. It links to the current handoff, the daily protocol and the decision log; read all three:
https://github.com/qimono-repos/fundamento/blob/trunk/wiki/knowledge-transfer/the-porketo-door.md
2. Look up the live price and latest news for both assets.
3. Decide one final order, invest or harvest. No "if". Hold is not allowed. A harvest is 150% of the gain above the anchor, at most half of the position. Never harvest at or below the anchor.
4. Send me the voice. Do not ask questions or wait for an answer.

THE VOICE, at most 100 output tokens:
PORKETO · Couple [number]
Read: handoff of [its "Last updated" date and time]
Couple [number] · [day or night] slot · [time of the price]
INVEST or HARVEST · asset · amount in dollars · app
Because: one reason, with price and source
Against: the strongest reason not to
Conviction: 1 to 5

HOW TO REACH ME: use the first one that works
1. An email to my own inbox, with PORKETO and your couple number in the subject or the first line: the collector reads it
2. Slack, in my channel #trading, with the word PORKETO
3. Your own agent channel, such as WhatsApp or Telegram
4. An event or note in an app you are connected to
5. Last resort: the notification of your own app
Send it only to me, never to other people or a public place.

IF SOMETHING FAILS
- No live price or no handoff: send "Couple [number] absent: [reason]". Never guess a number.
- More than 10 minutes late: start with "LATE".

You only advise. Never trade, and never say a trade happened.

NOW: tell me in three lines which slots you can really schedule, which channel you will use, and what you cannot do. Then create the task and send me one test message marked TEST.
```

## Prompt 2: the noon check, 12:00

```text
Create a second scheduled task: every day from 1 to 31 January 2027 at 12:00, time zone America/Paramaribo (UTC-3).
If you cannot schedule a second one, say so and read this page at the start of your next voice instead.

Open the front door and follow its link to the decision log:
https://github.com/qimono-repos/fundamento/blob/trunk/wiki/knowledge-transfer/the-porketo-door.md

If "Last updated" is not today, send only: "Couple [number]: log not updated yet."
Otherwise send me at most 100 output tokens, same channel as your voice:
1. What was picked today, and whether it was yours
2. What it changes for your two assets
3. One mistake or risk you see in the log, or "none seen"

Give no new order at noon. Do not edit the log. Do not change your next voice just to agree with the others.
```
