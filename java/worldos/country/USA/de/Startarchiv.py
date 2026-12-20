"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def StartarchivSchreiben(Archiveinträge, Ausgabepfad):
    InodeNummer = 1
    with Path(Ausgabepfad).open('wb') as Ausgabestrom:
        for Eintragsname, Dateimodus, Inhaltsbytes, Hauptgerätenummer, Nebengerätenummer in list(Archiveinträge) + [('TRAILER!!!', 0, b'', 0, 0)]:
            Namensbytes = Eintragsname.encode('utf-8') + b'\0'
            Kopffelder = [InodeNummer, Dateimodus, 0, 0, 1, 0, len(Inhaltsbytes), 0, 0, Hauptgerätenummer, Nebengerätenummer, len(Namensbytes), 0]
            Ausgabestrom.write(b'070701' + b''.join(('%08x' % Feldwert).encode() for Feldwert in Kopffelder))
            Ausgabestrom.write(Namensbytes)
            Ausgabestrom.write(b'\0' * (-(110 + len(Namensbytes)) % 4))
            Ausgabestrom.write(Inhaltsbytes)
            Ausgabestrom.write(b'\0' * (-len(Inhaltsbytes) % 4))
            InodeNummer += 1

def VerzeichniseinträgeAufzählen(Wurzelverzeichnis):
    Wurzelverzeichnis = Path(Wurzelverzeichnis)
    for Eintragspfad in sorted(Wurzelverzeichnis.rglob('*')):
        Dateistatus = Eintragspfad.lstat()
        Dateimodus = Dateistatus.st_mode
        if Eintragspfad.is_symlink():
            Inhaltsbytes = os.readlink(str(Eintragspfad)).encode()
        elif stat.S_ISREG(Dateimodus):
            Inhaltsbytes = Eintragspfad.read_bytes()
        elif stat.S_ISDIR(Dateimodus):
            Inhaltsbytes = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(Eintragspfad))
        yield str(Eintragspfad.relative_to(Wurzelverzeichnis)), Dateimodus, Inhaltsbytes, 0, 0
