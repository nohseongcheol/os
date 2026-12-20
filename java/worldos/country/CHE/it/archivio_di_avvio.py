"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def scrivi_archivio_di_avvio(voci, percorso_di_uscita):
    numero_inode = 1
    with Path(percorso_di_uscita).open('wb') as flusso_di_uscita:
        for nome_voce, modalità_file, byte_del_contenuto, numero_maggiore, numero_minore in list(voci) + [('TRAILER!!!', 0, b'', 0, 0)]:
            nome_in_byte = nome_voce.encode('utf-8') + b'\0'
            campi_intestazione = [numero_inode, modalità_file, 0, 0, 1, 0, len(byte_del_contenuto), 0, 0, numero_maggiore, numero_minore, len(nome_in_byte), 0]
            flusso_di_uscita.write(b'070701' + b''.join(('%08x' % valore_campo).encode() for valore_campo in campi_intestazione))
            flusso_di_uscita.write(nome_in_byte)
            flusso_di_uscita.write(b'\0' * (-(110 + len(nome_in_byte)) % 4))
            flusso_di_uscita.write(byte_del_contenuto)
            flusso_di_uscita.write(b'\0' * (-len(byte_del_contenuto) % 4))
            numero_inode += 1

def elenca_voci_della_cartella(cartella_radice):
    cartella_radice = Path(cartella_radice)
    for percorso_voce in sorted(cartella_radice.rglob('*')):
        stato_file = percorso_voce.lstat()
        modalità_file = stato_file.st_mode
        if percorso_voce.is_symlink():
            byte_del_contenuto = os.readlink(str(percorso_voce)).encode()
        elif stat.S_ISREG(modalità_file):
            byte_del_contenuto = percorso_voce.read_bytes()
        elif stat.S_ISDIR(modalità_file):
            byte_del_contenuto = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(percorso_voce))
        yield str(percorso_voce.relative_to(cartella_radice)), modalità_file, byte_del_contenuto, 0, 0
