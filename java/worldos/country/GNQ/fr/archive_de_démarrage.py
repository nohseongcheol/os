"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def écrire_archive_de_démarrage(entrées, chemin_de_sortie):
    numéro_inode = 1
    with Path(chemin_de_sortie).open('wb') as flux_de_sortie:
        for nom_entrée, mode_fichier, octets_contenu, numéro_majeur, numéro_mineur in list(entrées) + [('TRAILER!!!', 0, b'', 0, 0)]:
            nom_en_octets = nom_entrée.encode('utf-8') + b'\0'
            champs_entête = [numéro_inode, mode_fichier, 0, 0, 1, 0, len(octets_contenu), 0, 0, numéro_majeur, numéro_mineur, len(nom_en_octets), 0]
            flux_de_sortie.write(b'070701' + b''.join(('%08x' % valeur_champ).encode() for valeur_champ in champs_entête))
            flux_de_sortie.write(nom_en_octets)
            flux_de_sortie.write(b'\0' * (-(110 + len(nom_en_octets)) % 4))
            flux_de_sortie.write(octets_contenu)
            flux_de_sortie.write(b'\0' * (-len(octets_contenu) % 4))
            numéro_inode += 1

def énumérer_entrées_du_répertoire(répertoire_racine):
    répertoire_racine = Path(répertoire_racine)
    for chemin_entrée in sorted(répertoire_racine.rglob('*')):
        état_fichier = chemin_entrée.lstat()
        mode_fichier = état_fichier.st_mode
        if chemin_entrée.is_symlink():
            octets_contenu = os.readlink(str(chemin_entrée)).encode()
        elif stat.S_ISREG(mode_fichier):
            octets_contenu = chemin_entrée.read_bytes()
        elif stat.S_ISDIR(mode_fichier):
            octets_contenu = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(chemin_entrée))
        yield str(chemin_entrée.relative_to(répertoire_racine)), mode_fichier, octets_contenu, 0, 0
