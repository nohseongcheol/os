"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def tulis_arsip_boot(daftar_entri, jalur_keluaran):
    nomor_inode = 1
    with Path(jalur_keluaran).open('wb') as aliran_keluaran:
        for nama_entri, modus_berkas, bita_isi, nomor_perangkat_mayor, nomor_perangkat_minor in list(daftar_entri) + [('TRAILER!!!', 0, b'', 0, 0)]:
            bita_nama = nama_entri.encode('utf-8') + b'\0'
            ruas_tajuk = [nomor_inode, modus_berkas, 0, 0, 1, 0, len(bita_isi), 0, 0, nomor_perangkat_mayor, nomor_perangkat_minor, len(bita_nama), 0]
            aliran_keluaran.write(b'070701' + b''.join(('%08x' % nilai_ruas).encode() for nilai_ruas in ruas_tajuk))
            aliran_keluaran.write(bita_nama)
            aliran_keluaran.write(b'\0' * (-(110 + len(bita_nama)) % 4))
            aliran_keluaran.write(bita_isi)
            aliran_keluaran.write(b'\0' * (-len(bita_isi) % 4))
            nomor_inode += 1

def daftarkan_entri_direktori(direktori_akar):
    direktori_akar = Path(direktori_akar)
    for jalur_entri in sorted(direktori_akar.rglob('*')):
        status_berkas = jalur_entri.lstat()
        modus_berkas = status_berkas.st_mode
        if jalur_entri.is_symlink():
            bita_isi = os.readlink(str(jalur_entri)).encode()
        elif stat.S_ISREG(modus_berkas):
            bita_isi = jalur_entri.read_bytes()
        elif stat.S_ISDIR(modus_berkas):
            bita_isi = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(jalur_entri))
        yield str(jalur_entri.relative_to(direktori_akar)), modus_berkas, bita_isi, 0, 0
