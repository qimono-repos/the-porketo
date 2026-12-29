// Upserts the full Sheet history (notes included) into the_porketo_db.sheet_history.
// Run from this folder: mongosh "<atlas uri>/the_porketo_db" import.mongosh.js
// Safe to run again: each document is replaced by _id ("<tab>:<event id>").
const docs = EJSON.parse(fs.readFileSync('sheet-history.json', 'utf8'));
const coll = db.getSiblingDB('the_porketo_db').sheet_history;
let n = 0;
for (const d of docs) { coll.replaceOne({ _id: d._id }, d, { upsert: true }); n++; }
coll.createIndex({ sourceTab: 1, sourceRow: 1 });
coll.createIndex({ asset: 1 });
print(`upserted ${n}; total ${coll.countDocuments()}`);
