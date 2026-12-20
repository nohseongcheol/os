"""Embed boot-installed guest examples; canonical sources live in jkoros/example."""
import hashlib
import json
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, configure_guest_text
from javaKitaplığınıDerle import javaKitaplığıOluştur


def örnekleriOluştur(kök_yol, depo_yol, yürütmek_komut):
    özgünVeri=depo_yol/'example';KR_veri=kök_yol/'build/examples';KR_veri.mkdir(parents=True,exist_ok=True)
    Sınıf_yol=KR_veri/'classes';Sınıf_yol.mkdir(exist_ok=True)
    javaKitaplığıOluştur(kök_yol,yürütmek_komut)
    ip_settings = read_config(kök_yol)
    def guest_bytes(path):
        data = path.read_bytes()
        return configure_guest_text(data.decode('utf-8'), ip_settings).encode('utf-8') if path.suffix in ('.java','.py','.c','.h','.md') else data
    java_sources = KR_veri/'java-source'; java_sources.mkdir(exist_ok=True)
    javayıÇalıştır=[]
    for path in sorted((özgünVeri/'java').glob('*.java')):
        target = java_sources/path.name; target.write_bytes(guest_bytes(path)); javayıÇalıştır.append(target)
    yürütmek_komut(['javac','--release','8','-encoding','UTF-8','-cp',kök_yol/'build/java-library/classes','-d',Sınıf_yol]+javayıÇalıştır)
    komutDizisi=['public final class ÖrnekPaketi { public static int yükle_değer(int Dil) { int işlenenDeğer;',
          'işlenenDeğer=KomutYorumlayıcı.örnekDizin("/example"); if(işlenenDeğer<0)return işlenenDeğer;']
    paket_iş_bildirim={}
    beniOku=guest_bytes(özgünVeri/'README.md')
    if len(beniOku)>16384: raise ValueError('example README exceeds native VFS limit')
    komutDizisi.append('işlenenDeğer=KomutYorumlayıcı.örnekDosya("/example/README.md","%s"); if(işlenenDeğer<0)return işlenenDeğer;'%beniOku.hex())
    paket_iş_bildirim['/example/README.md']={'bytes':len(beniOku),'sha256':hashlib.sha256(beniOku).hexdigest()}
    komutDizisi.append('if(Dil==0){işlenenDeğer=KomutYorumlayıcı.örnekDizin("/lib"); if(işlenenDeğer<0)return işlenenDeğer;')
    for yol in [özgünVeri/'python/Türkçe.py'] + sorted((kök_yol/'PYTHON_köprü/kitaplık').glob('*.py')):
        içerik_değer=guest_bytes(yol);hedef='/lib/'+yol.name
        if len(içerik_değer)>16384: raise ValueError('Python library exceeds native VFS limit: '+hedef)
        komutDizisi.append('işlenenDeğer=KomutYorumlayıcı.örnekDosya(%s,"%s"); if(işlenenDeğer<0)return işlenenDeğer;'%(json.dumps(hedef,ensure_ascii=True),içerik_değer.hex()))
        paket_iş_bildirim[hedef]={'bytes':len(içerik_değer),'sha256':hashlib.sha256(içerik_değer).hexdigest()}
    komutDizisi.append('}')
    for ARA_Dizin,Dil in enumerate(('java','c','python')):
        dosya_listesi=[(veri_konum.name,veri_konum) for veri_konum in sorted((özgünVeri/Dil).iterdir()) if veri_konum.is_file()]
        if Dil=='java':dosya_listesi += [(veri_konum.stem+'.class',Sınıf_yol/(veri_konum.stem+'.class')) for veri_konum in javayıÇalıştır]
        komutDizisi += ['if(Dil==%d){'%ARA_Dizin,'işlenenDeğer=KomutYorumlayıcı.örnekDizin("/example/%s"); if(işlenenDeğer<0)return işlenenDeğer;'%Dil]
        for İsim,yol in dosya_listesi:
            içerik_değer=guest_bytes(yol);hedef='/example/'+Dil+'/'+İsim
            if len(içerik_değer)>16384 or len(hedef.encode('utf-8'))>63:raise ValueError('example exceeds native VFS limit: '+hedef)
            komutDizisi.append('işlenenDeğer=KomutYorumlayıcı.örnekDosya(%s,"%s"); if(işlenenDeğer<0)return işlenenDeğer;'%(json.dumps(hedef,ensure_ascii=True),içerik_değer.hex()))
            paket_iş_bildirim[hedef]={'bytes':len(içerik_değer),'sha256':hashlib.sha256(içerik_değer).hexdigest()}
        komutDizisi += ['return 0;}']
    komutDizisi += ['return -22;}}']
    (kök_yol/'build/ÖrnekPaketi.java').write_text('\n'.join(komutDizisi)+'\n')
    (KR_veri/'manifest.json').write_text(json.dumps(paket_iş_bildirim,ensure_ascii=False,indent=2)+'\n')
