import json,re,collections
sheet-tabs.raw.json.load(open('tabs.json'))
from decimal import Decimal, InvalidOperation
def dec(s):
    if s is None: return None
    s=str(s).strip().replace(',','')
    if s=='' : return None
    try: Decimal(s); return {"$numberDecimal":s}
    except InvalidOperation: return None
def pick(row,i): return row[i].strip() if i<len(row) and row[i].strip()!='' else None
full=[];compact=[]
spec={
 "Trades!A1:Q1004":("Trades",{"eventId":0,"executedAtText":1,"asset":2,"action":3,"amount":4,"executionPrice":5,"units":6,"instrumentType":7,"fee":9,"reason":10,"relatedEvent":11,"notes":12,"cashFlow":13,"signedUnits":14,"venue":15,"slot":16}),
 "'Trades-October'!A1:X1011":("Trades-October",{"eventId":0,"executedAtText":1,"asset":2,"action":3,"quoteAsset":4,"amount":5,"executionPrice":6,"units":7,"feeAsset":8,"fee":9,"method":10,"relatedEvent":11,"notes":12,"cashFlow":13,"signedUnits":14,"usdcWalletFlow":15,"usdtWalletFlow":16,"tier":17,"slot":18,"forecastRange":19,"forecastTargetTime":20,"forecastResult":21,"squareError":22,"spe":23}),
 "'Crypto Trades'!A1:W1011":("Crypto Trades",{"eventId":0,"executedAtText":1,"asset":2,"action":3,"quoteAsset":4,"amount":5,"executionPrice":6,"units":7,"feeAsset":8,"fee":9,"method":10,"relatedEvent":11,"notes":12,"cashFlow":13,"venue":14,"usdcWalletFlow":15,"usdtWalletFlow":16,"forecastValue":17,"slot":18,"forecastTargetTime":19,"forecastResult":20,"squareError":21,"spe":22}),
}
NUM={"amount","executionPrice","units","fee","cashFlow","signedUnits","usdcWalletFlow","usdtWalletFlow","squareError","spe","forecastValue"}
cnt=collections.Counter()
for rng,(tab,m) in spec.items():
    vals=tabs[rng]['values']
    for r,row in enumerate(vals[1:],start=2):
        if not row or not row[0].strip(): continue
        cnt[(tab,row[0])]+=1
        dup=cnt[(tab,row[0])]
        d={"_id":f"{tab}:{row[0].strip()}"+(f"#{dup}" if dup>1 else ""),"sourceTab":tab,"sourceRow":r}
        for k,i in m.items():
            v=pick(row,i)
            if v is None: continue
            if k in NUM:
                dv=dec(v)
                d[k]=dv if dv else v
            else: d[k]=v
        d["countsInPositions"]=False
        full.append(d)
        c={k:v for k,v in d.items() if k not in("notes","forecastResult","reason")}
        if "notes" in d: c["notesHead"]=d["notes"][:120]
        compact.append(c)
json.dump(full,open('sheet-history.full.json','w'),ensure_ascii=False,indent=1)
json.dump(compact,open('sheet-history.compact.json','w'),ensure_ascii=False,separators=(',',':'))
print(len(full), collections.Counter(d['sourceTab'] for d in full))
print([k for k,v in cnt.items() if v>1])
print(len(json.dumps(compact,ensure_ascii=False,separators=(',',':'))))
# cash flow sums per tab
s=collections.defaultdict(Decimal)
for d in full:
    cf=d.get('cashFlow')
    if isinstance(cf,dict): s[d['sourceTab']]+=Decimal(cf['$numberDecimal'])
print(dict(s))
