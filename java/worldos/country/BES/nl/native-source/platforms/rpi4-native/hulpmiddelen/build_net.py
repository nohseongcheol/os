from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def maken_net(wortel_pad, C_compiler, Archief_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht):
    oorspronkelijkeGegevens = wortel_pad / 'vendor/lwip/src'
    poortnummer = wortel_pad / 'net_stack'
    uitvoer = wortel_pad / 'build/network'
    uitvoer.mkdir(exist_ok=True)
    write_header(wortel_pad, uitvoer / 'ip_config.h')
    bestandslijst = sorted((oorspronkelijkeGegevens / 'core').glob('*.c')) + sorted((oorspronkelijkeGegevens / 'core/ipv4').glob('*.c'))
    bestandslijst += [oorspronkelijkeGegevens / 'netif/ethernet.c']
    bestandslijst += sorted(poortnummer.glob('*.c'))
    doel_Files = []
    for pad in bestandslijst:
        doelbestand = uitvoer / (pad.stem + '.o')
        Uitvoeren_opdracht([C_compiler] + configuratie_BITS + ['-include', uitvoer / 'ip_config.h', '-std=c11', '-I', poortnummer, '-I', oorspronkelijkeGegevens / 'include',
             '-I', wortel_pad.parents[1] / 'posix-kor/arm64-native/declaraties', '-c', pad, '-o', doelbestand])
        doel_Files.append(doelbestand)
    bibliotheek = uitvoer / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(uitvoer)) as tijdelijkPad:
        nieuweBibliotheek=Path(tijdelijkPad)/'libnetwork.a'
        Uitvoeren_opdracht([Archief_hulpmiddel, 'rcs', nieuweBibliotheek] + doel_Files)
        nieuweBibliotheek.replace(bibliotheek)
    return bibliotheek
