"""Run with Python 3 and JDK 25 from the extracted source directory."""
from pathlib import Path
from urllib.request import urlopen
import json, hashlib, subprocess, os, zipfile
def fetch(url,sha=None):
    data=urlopen(url).read()
    if sha and hashlib.sha1(data).hexdigest()!=sha: raise ValueError(url)
    return data
v=next(x for x in json.loads(fetch('https://piston-meta.mojang.com/mc/game/version_manifest_v2.json'))['versions'] if x['id']=='26.3')
meta=json.loads(fetch(v['url'],v['sha1']))
deps=Path('deps')
deps.mkdir(exist_ok=True)
for a in [meta['downloads']['client']]+[x['downloads']['artifact'] for x in meta['libraries'] if x['name'].split(':')[1] in ('joml','brigadier','datafixerupper','authlib','jspecify','slf4j-api','guava','fastutil')]:
    (deps/a['url'].split('/')[-1]).write_bytes(fetch(a['url'],a['sha1']))
(deps/'mix.jar').write_bytes(fetch('https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.17.0+mixin.0.8.7/sponge-mixin-0.17.0+mixin.0.8.7.jar'))
subprocess.run(['javac','-proc:none','-encoding','UTF-8','-cp',os.pathsep.join(map(str,deps.glob('*.jar'))),'-d','classes','Overlay.java','Display.java'],check=True)
with zipfile.ZipFile('REINA-26.3.jar','w',zipfile.ZIP_DEFLATED) as out:
    for folder in ('classes','res'):
        for p in Path(folder).rglob('*'):
            if p.is_file(): out.write(p,p.relative_to(folder))
