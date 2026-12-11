import io, re, sys
from collections import Counter
raw = open('compile21.log','rb').read()
s = raw.decode('utf-8', errors='ignore')
errs = [l for l in s.split('\n') if l.startswith('[ERROR]') and '.java' in l]
pat = Counter()
for l in errs:
    m = re.search(r'\[ERROR\]\s+(.+?):\[(\d+),(\d+)\]\s+(.+)', l)
    if m:
        msg = m.group(4)
        msg = re.sub(r'\d+', 'N', msg)
        msg = re.sub(r'[^\x00-\x7f]', 'X', msg)
        fn = m.group(1).replace('\\','/').split('/')[-1]
        pat[(fn, msg[:70])] += 1
for k, v in pat.most_common(30):
    print(v, k[0], '|', k[1])
print('total error lines:', len(errs))
