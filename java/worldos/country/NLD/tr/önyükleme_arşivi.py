"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def önyükleme_arşivini_yaz(girdiler, çıktı_yolu):
    inode_numarası = 1
    with Path(çıktı_yolu).open('wb') as çıktı_akışı:
        for girdi_adı, dosya_kipi, içerik_baytları, ana_aygıt_numarası, alt_aygıt_numarası in list(girdiler) + [('TRAILER!!!', 0, b'', 0, 0)]:
            ad_baytları = girdi_adı.encode('utf-8') + b'\0'
            başlık_alanları = [inode_numarası, dosya_kipi, 0, 0, 1, 0, len(içerik_baytları), 0, 0, ana_aygıt_numarası, alt_aygıt_numarası, len(ad_baytları), 0]
            çıktı_akışı.write(b'070701' + b''.join(('%08x' % alan_değeri).encode() for alan_değeri in başlık_alanları))
            çıktı_akışı.write(ad_baytları)
            çıktı_akışı.write(b'\0' * (-(110 + len(ad_baytları)) % 4))
            çıktı_akışı.write(içerik_baytları)
            çıktı_akışı.write(b'\0' * (-len(içerik_baytları) % 4))
            inode_numarası += 1

def dizin_girdilerini_listele(kök_dizin):
    kök_dizin = Path(kök_dizin)
    for girdi_yolu in sorted(kök_dizin.rglob('*')):
        dosya_durumu = girdi_yolu.lstat()
        dosya_kipi = dosya_durumu.st_mode
        if girdi_yolu.is_symlink():
            içerik_baytları = os.readlink(str(girdi_yolu)).encode()
        elif stat.S_ISREG(dosya_kipi):
            içerik_baytları = girdi_yolu.read_bytes()
        elif stat.S_ISDIR(dosya_kipi):
            içerik_baytları = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(girdi_yolu))
        yield str(girdi_yolu.relative_to(kök_dizin)), dosya_kipi, içerik_baytları, 0, 0
