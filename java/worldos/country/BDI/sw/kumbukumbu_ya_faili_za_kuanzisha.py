"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def andika_kumbukumbu_ya_kuanzisha(maingizo, njia_ya_tokeo):
    namba_ya_nodi_ya_faharasa = 1
    with Path(njia_ya_tokeo).open('wb') as mkondo_wa_tokeo:
        for jina_la_ingizo, hali_ya_faili, baiti_za_maudhui, namba_kuu_ya_kifaa, namba_ndogo_ya_kifaa in list(maingizo) + [('TRAILER!!!', 0, b'', 0, 0)]:
            baiti_za_jina = jina_la_ingizo.encode('utf-8') + b'\0'
            sehemu_za_kichwa = [namba_ya_nodi_ya_faharasa, hali_ya_faili, 0, 0, 1, 0, len(baiti_za_maudhui), 0, 0, namba_kuu_ya_kifaa, namba_ndogo_ya_kifaa, len(baiti_za_jina), 0]
            mkondo_wa_tokeo.write(b'070701' + b''.join(('%08x' % thamani_ya_sehemu).encode() for thamani_ya_sehemu in sehemu_za_kichwa))
            mkondo_wa_tokeo.write(baiti_za_jina)
            mkondo_wa_tokeo.write(b'\0' * (-(110 + len(baiti_za_jina)) % 4))
            mkondo_wa_tokeo.write(baiti_za_maudhui)
            mkondo_wa_tokeo.write(b'\0' * (-len(baiti_za_maudhui) % 4))
            namba_ya_nodi_ya_faharasa += 1

def orodhesha_maingizo_ya_saraka(saraka_ya_mzizi):
    saraka_ya_mzizi = Path(saraka_ya_mzizi)
    for njia_ya_ingizo in sorted(saraka_ya_mzizi.rglob('*')):
        hali_ya_faili_kwenye_diski = njia_ya_ingizo.lstat()
        hali_ya_faili = hali_ya_faili_kwenye_diski.st_mode
        if njia_ya_ingizo.is_symlink():
            baiti_za_maudhui = os.readlink(str(njia_ya_ingizo)).encode()
        elif stat.S_ISREG(hali_ya_faili):
            baiti_za_maudhui = njia_ya_ingizo.read_bytes()
        elif stat.S_ISDIR(hali_ya_faili):
            baiti_za_maudhui = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(njia_ya_ingizo))
        yield str(njia_ya_ingizo.relative_to(saraka_ya_mzizi)), hali_ya_faili, baiti_za_maudhui, 0, 0
