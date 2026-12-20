"""Eigen JVM용 Nederlands class/JAR와 EL0에 넣을 Lezen 전용 class 자료를 만든다."""
from pathlib import Path
import json
import zipfile


def maakJavaBibliotheek(wortel_pad, Uitvoeren_opdracht):
    (wortel_pad / 'build/user').mkdir(parents=True, exist_ok=True)
    uitvoer = wortel_pad / 'build/java-library'
    les_pad = uitvoer / 'classes'
    les_pad.mkdir(parents=True, exist_ok=True)
    bronbestanden = sorted((wortel_pad / 'EigenJava').rglob('*.java'))
    Uitvoeren_opdracht(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', les_pad] + bronbestanden)
    vermeldingenlijst = []
    for oorspronkelijkAdres in bronbestanden:
        relatief_pad = oorspronkelijkAdres.relative_to(wortel_pad / 'EigenJava').with_suffix('.class')
        payload_gegevens = (les_pad / relatief_pad).read_bytes()
        Naam = str(relatief_pad).replace('/', '.')
        if len(payload_gegevens) > 16384 or len(Naam.encode('utf-8')) > 511:
            raise ValueError('JVM class/name limit: ' + Naam)
        vermeldingenlijst.append((relatief_pad, Naam, payload_gegevens))
    header_WAARDE = ['/* Generated class resources; accessed only within the EL0 JVM. */',
              'typedef struct { const char *Naam; const unsigned char *gegevens; unsigned Grootte; } 자바자원;']
    for rangindex, (_, Naam, payload_gegevens) in enumerate(vermeldingenlijst):
        header_WAARDE.append('static const unsigned char 자바클래스자료_%d[] = {%s};' % (rangindex, ','.join(str(SECONDE_WAARDE) for SECONDE_WAARDE in payload_gegevens)))
    header_WAARDE.append('static const 자바자원 lijstVanJavaKlassen[] = {')
    for rangindex, (_, Naam, payload_gegevens) in enumerate(vermeldingenlijst):
        header_WAARDE.append('{%s, 자바클래스자료_%d, %d},' % (json.dumps(Naam, ensure_ascii=False), rangindex, len(payload_gegevens)))
    header_WAARDE.append('};')
    (wortel_pad / 'build/user/java-resources.h').write_text('\n'.join(header_WAARDE) + '\n', encoding='utf-8')
    distributie_pad = wortel_pad / 'dist'; distributie_pad.mkdir(exist_ok=True)
    with zipfile.ZipFile(str(distributie_pad / 'jkoros-native-korean.jar'), 'w', compression=zipfile.ZIP_DEFLATED) as JavaBundel:
        for relatief_pad, _, payload_gegevens in vermeldingenlijst:
            msinfo32_exe = zipfile.ZipInfo(str(relatief_pad), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            JavaBundel.writestr(msinfo32_exe, payload_gegevens)
    with zipfile.ZipFile(str(distributie_pad / 'jkoros-native-korean-sources.zip'), 'w', compression=zipfile.ZIP_DEFLATED) as Archief:
        for oorspronkelijkAdres in bronbestanden:
            msinfo32_exe = zipfile.ZipInfo(str(oorspronkelijkAdres.relative_to(wortel_pad / 'EigenJava')), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            Archief.writestr(msinfo32_exe, oorspronkelijkAdres.read_bytes())
