"""Embed boot-installed guest examples; canonical sources live in jkoros/example."""
import hashlib
import json
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, configure_guest_text
from bouwJavaBibliotheek import maakJavaBibliotheek


def maakVoorbeelden(wortel_pad, opslagplaats_pad, Uitvoeren_opdracht):
    oorspronkelijkeGegevens=opslagplaats_pad/'example';HR_gegevens=wortel_pad/'build/examples';HR_gegevens.mkdir(parents=True,exist_ok=True)
    les_pad=HR_gegevens/'classes';les_pad.mkdir(exist_ok=True)
    maakJavaBibliotheek(wortel_pad,Uitvoeren_opdracht)
    ip_settings = read_config(wortel_pad)
    def guest_bytes(path):
        data = path.read_bytes()
        return configure_guest_text(data.decode('utf-8'), ip_settings).encode('utf-8') if path.suffix in ('.java','.py','.c','.h','.md') else data
    java_sources = HR_gegevens/'java-source'; java_sources.mkdir(exist_ok=True)
    voerJavaUit=[]
    for path in sorted((oorspronkelijkeGegevens/'java').glob('*.java')):
        target = java_sources/path.name; target.write_bytes(guest_bytes(path)); voerJavaUit.append(target)
    Uitvoeren_opdracht(['javac','--release','8','-encoding','UTF-8','-cp',wortel_pad/'build/java-library/classes','-d',les_pad]+voerJavaUit)
    instructie_REEKS=['public final class Voorbeeldbundel { public static int installeren_WAARDE(int Taal) { int verwerkteWaarde;',
          'verwerkteWaarde=Opdrachtvertolker.voorbeeldmap("/example"); if(verwerkteWaarde<0)return verwerkteWaarde;']
    bundel_manifest={}
    LEESMIJ=guest_bytes(oorspronkelijkeGegevens/'README.md')
    if len(LEESMIJ)>16384: raise ValueError('example README exceeds native VFS limit')
    instructie_REEKS.append('verwerkteWaarde=Opdrachtvertolker.voorbeeldbestand("/example/README.md","%s"); if(verwerkteWaarde<0)return verwerkteWaarde;'%LEESMIJ.hex())
    bundel_manifest['/example/README.md']={'bytes':len(LEESMIJ),'sha256':hashlib.sha256(LEESMIJ).hexdigest()}
    instructie_REEKS.append('if(Taal==0){verwerkteWaarde=Opdrachtvertolker.voorbeeldmap("/lib"); if(verwerkteWaarde<0)return verwerkteWaarde;')
    for pad in [oorspronkelijkeGegevens/'python/Nederlands.py'] + sorted((wortel_pad/'PYTHON_brug/bibliotheek').glob('*.py')):
        Inhoud_WAARDE=guest_bytes(pad);doel='/lib/'+pad.name
        if len(Inhoud_WAARDE)>16384: raise ValueError('Python library exceeds native VFS limit: '+doel)
        instructie_REEKS.append('verwerkteWaarde=Opdrachtvertolker.voorbeeldbestand(%s,"%s"); if(verwerkteWaarde<0)return verwerkteWaarde;'%(json.dumps(doel,ensure_ascii=True),Inhoud_WAARDE.hex()))
        bundel_manifest[doel]={'bytes':len(Inhoud_WAARDE),'sha256':hashlib.sha256(Inhoud_WAARDE).hexdigest()}
    instructie_REEKS.append('}')
    for ZOEKEN_INDEX,Taal in enumerate(('java','c','python')):
        bestandslijst=[(gegevens_functie.name,gegevens_functie) for gegevens_functie in sorted((oorspronkelijkeGegevens/Taal).iterdir()) if gegevens_functie.is_file()]
        if Taal=='java':bestandslijst += [(gegevens_functie.stem+'.class',les_pad/(gegevens_functie.stem+'.class')) for gegevens_functie in voerJavaUit]
        instructie_REEKS += ['if(Taal==%d){'%ZOEKEN_INDEX,'verwerkteWaarde=Opdrachtvertolker.voorbeeldmap("/example/%s"); if(verwerkteWaarde<0)return verwerkteWaarde;'%Taal]
        for Naam,pad in bestandslijst:
            Inhoud_WAARDE=guest_bytes(pad);doel='/example/'+Taal+'/'+Naam
            if len(Inhoud_WAARDE)>16384 or len(doel.encode('utf-8'))>63:raise ValueError('example exceeds native VFS limit: '+doel)
            instructie_REEKS.append('verwerkteWaarde=Opdrachtvertolker.voorbeeldbestand(%s,"%s"); if(verwerkteWaarde<0)return verwerkteWaarde;'%(json.dumps(doel,ensure_ascii=True),Inhoud_WAARDE.hex()))
            bundel_manifest[doel]={'bytes':len(Inhoud_WAARDE),'sha256':hashlib.sha256(Inhoud_WAARDE).hexdigest()}
        instructie_REEKS += ['return 0;}']
    instructie_REEKS += ['return -22;}}']
    (wortel_pad/'build/Voorbeeldbundel.java').write_text('\n'.join(instructie_REEKS)+'\n')
    (HR_gegevens/'manifest.json').write_text(json.dumps(bundel_manifest,ensure_ascii=False,indent=2)+'\n')
