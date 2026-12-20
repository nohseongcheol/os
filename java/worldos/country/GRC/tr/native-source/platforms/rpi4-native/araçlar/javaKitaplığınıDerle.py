"""Öz JVM용 Türkçe class/JAR와 EL0에 넣을 Okuma 전용 class 자료를 만든다."""
from pathlib import Path
import json
import zipfile


def javaKitaplığıOluştur(kök_yol, yürütmek_komut):
    (kök_yol / 'build/user').mkdir(parents=True, exist_ok=True)
    çıktı = kök_yol / 'build/java-library'
    Sınıf_yol = çıktı / 'classes'
    Sınıf_yol.mkdir(parents=True, exist_ok=True)
    kaynaklar = sorted((kök_yol / 'YerelJava').rglob('*.java'))
    yürütmek_komut(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', Sınıf_yol] + kaynaklar)
    girdiListesi = []
    for özgünAdres in kaynaklar:
        göreli_yol = özgünAdres.relative_to(kök_yol / 'YerelJava').with_suffix('.class')
        yük_veri = (Sınıf_yol / göreli_yol).read_bytes()
        İsim = str(göreli_yol).replace('/', '.')
        if len(yük_veri) > 16384 or len(İsim.encode('utf-8')) > 511:
            raise ValueError('JVM class/name limit: ' + İsim)
        girdiListesi.append((göreli_yol, İsim, yük_veri))
    Başlık_değer = ['/* Generated class resources; accessed only within the EL0 JVM. */',
              'typedef struct { const char *İsim; const unsigned char *veri; unsigned Boyut; } 자바자원;']
    for sıraDizini, (_, İsim, yük_veri) in enumerate(girdiListesi):
        Başlık_değer.append('static const unsigned char 자바클래스자료_%d[] = {%s};' % (sıraDizini, ','.join(str(SANİYE_değer) for SANİYE_değer in yük_veri)))
    Başlık_değer.append('static const 자바자원 javaSınıfListesi[] = {')
    for sıraDizini, (_, İsim, yük_veri) in enumerate(girdiListesi):
        Başlık_değer.append('{%s, 자바클래스자료_%d, %d},' % (json.dumps(İsim, ensure_ascii=False), sıraDizini, len(yük_veri)))
    Başlık_değer.append('};')
    (kök_yol / 'build/user/java-resources.h').write_text('\n'.join(Başlık_değer) + '\n', encoding='utf-8')
    dağıtım_yol = kök_yol / 'dist'; dağıtım_yol.mkdir(exist_ok=True)
    with zipfile.ZipFile(str(dağıtım_yol / 'jkoros-native-korean.jar'), 'w', compression=zipfile.ZIP_DEFLATED) as javaPaketi:
        for göreli_yol, _, yük_veri in girdiListesi:
            msinfo32_exe = zipfile.ZipInfo(str(göreli_yol), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            javaPaketi.writestr(msinfo32_exe, yük_veri)
    with zipfile.ZipFile(str(dağıtım_yol / 'jkoros-native-korean-sources.zip'), 'w', compression=zipfile.ZIP_DEFLATED) as Arşiv:
        for özgünAdres in kaynaklar:
            msinfo32_exe = zipfile.ZipInfo(str(özgünAdres.relative_to(kök_yol / 'YerelJava')), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            Arşiv.writestr(msinfo32_exe, özgünAdres.read_bytes())
