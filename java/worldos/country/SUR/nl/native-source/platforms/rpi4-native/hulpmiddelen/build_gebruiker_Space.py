"""독립된 Eigen ABI ELF64와 로더 weigeren_WAARDE tests 자료를 만든다."""
import struct
import tempfile
from pathlib import Path
from build_PYTHON import maken_PYTHON
from bouwJavaBibliotheek import maakJavaBibliotheek
from build_C_compiler import maken_C_compiler


def maken_gebruiker_Space(wortel_pad, opslagplaats_pad, C_compiler, CppCompiler, linker_hulpmiddel, Archief_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht):
    configuratie_BITS = [Instellingen_WAARDE for Instellingen_WAARDE in configuratie_BITS if Instellingen_WAARDE != '-mgeneral-regs-only']
    build_pad = wortel_pad / 'build'
    uitvoer = build_pad / 'user'
    uitvoer.mkdir(exist_ok=True)
    oorspronkelijkeGegevens = wortel_pad / 'gebruikersruimte'
    padNaarPOSIXBroncode = opslagplaats_pad / 'posix-kor/arm64-native'
    bevatten_pad = ['-I', oorspronkelijkeGegevens, '-I', padNaarPOSIXBroncode / 'declaraties', '-I', uitvoer]
    for compiler_hulpmiddel, aanvullendGebied, pad, Naam in [
            (C_compiler, [], oorspronkelijkeGegevens / 'starten.S', 'start.o'),
            (C_compiler, ['-std=c11'], oorspronkelijkeGegevens / 'Uitvoeren_opdracht.c', 'runtime.o'),
            (C_compiler, ['-std=c11'], padNaarPOSIXBroncode / 'gebruiker_brug.c', 'posix.o'),
            (CppCompiler, ['-std=c++11', '-fno-exceptions', '-fno-rtti'], oorspronkelijkeGegevens / 'Bestandsvoorbeeld.cpp', 'demo.o'),
            (CppCompiler, ['-std=c++11', '-fno-exceptions', '-fno-rtti'], oorspronkelijkeGegevens / 'Communicatievoorbeeld.cpp', 'network.o'),
            (C_compiler, ['-std=c11'], oorspronkelijkeGegevens / 'Beveiliging_test.c', 'fault.o'),
            (C_compiler, ['-std=c11'], oorspronkelijkeGegevens / 'Editor.c', 'vi.o')]:
        Uitvoeren_opdracht([compiler_hulpmiddel] + configuratie_BITS + aanvullendGebied + bevatten_pad + ['-Wall', '-Wextra', '-Werror', '-c', pad, '-o', uitvoer / Naam])
    Uitvoeren_opdracht([Archief_hulpmiddel, 'rcs', build_pad / 'libposix-kor-user.a', uitvoer / 'posix.o'])
    for Naam in ('demo', 'fault', 'network', 'vi'):
        Uitvoeren_opdracht([linker_hulpmiddel, '-T', oorspronkelijkeGegevens / 'koppelindeling.ld', '-z', 'max-page-size=4096', '-o', uitvoer / (Naam + '.elf'),
             uitvoer / 'start.o', uitvoer / 'runtime.o', uitvoer / (Naam + '.o'), build_pad / 'libposix-kor-user.a'])
    maakJavaBibliotheek(wortel_pad, Uitvoeren_opdracht)
    # 기존 Eigen Java compiler/JVM을 별도의 EL0 ELF로 재사용한다.
    with tempfile.TemporaryDirectory(prefix='java-tools-', dir=str(build_pad)) as werkpad:
        les_pad = Path(werkpad)
        Uitvoeren_opdracht(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', les_pad, '-sourcepath', les_pad, '-d', les_pad] +
            [gegevens_functie for gegevens_functie in sorted((opslagplaats_pad / 'os/gebruikersruimte/Javataal').glob('*.java')) if gegevens_functie.name != 'JavaMachine.java'] + sorted((oorspronkelijkeGegevens / 'Javataal').glob('*.java')))
        Uitvoeren_opdracht(['sh', opslagplaats_pad / 'compiler/voorafVertaald.sh', '--entry', 'hulpmiddel_invoer.starten',
             '--profile', 'user', '--heap-words', '1048576', '-o', uitvoer / 'java-tools.c'] + sorted(les_pad.glob('*.class')))
    padNaarUzlibBroncode = wortel_pad / 'vendor/uzlib'
    for pad, Naam in [(uitvoer / 'java-tools.c', 'java-tools.o'), (oorspronkelijkeGegevens / 'JavaBrug.c', 'java-link.o'),
                       (oorspronkelijkeGegevens / 'bundel.c', 'jar.o')] + [(padNaarUzlibBroncode / (Naam + '.c'), Naam + '.o') for Naam in ('tinflate', 'crc32', 'adler32')]:
        Uitvoeren_opdracht([C_compiler] + configuratie_BITS + ['-std=c11', '-DUZLIB_CONF_PARANOID_CHECKS=1', '-I', padNaarUzlibBroncode] + bevatten_pad + ['-c', pad, '-o', uitvoer / Naam])
    Uitvoeren_opdracht([linker_hulpmiddel, '-T', oorspronkelijkeGegevens / 'koppelindeling.ld', '-z', 'max-page-size=4096', '-o', uitvoer / 'java-tools.elf'] +
        [uitvoer / Naam for Naam in ('start.o', 'runtime.o', 'java-tools.o', 'java-link.o', 'jar.o', 'tinflate.o', 'crc32.o', 'adler32.o')])
    maken_PYTHON(wortel_pad, C_compiler, linker_hulpmiddel)
    maken_C_compiler(wortel_pad, opslagplaats_pad, C_compiler, linker_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht)
    geldig = (uitvoer / 'demo.elf').read_bytes()
    app_header_VERSCHUIVING = struct.unpack_from('<Q', geldig, 32)[0]
    header_Lijst = [app_header_VERSCHUIVING + item_AANTAL * 56 for item_AANTAL in range(struct.unpack_from('<H', geldig, 56)[0])]
    laadbewerkingen = [gegevens_functie for gegevens_functie in header_Lijst if struct.unpack_from('<I', geldig, gegevens_functie)[0] == 1]
    tekst, gegevens = laadbewerkingen[:2]
    opdracht_ADRES = struct.unpack_from('<Q', geldig, tekst + 16)[0]
    gegevens_ADRES = struct.unpack_from('<Q', geldig, gegevens + 16)[0]
    AanroepABI = geldig.index(b'JKOROS\0')
    test_case = [('empty', b''), ('short', geldig[:63])]
    wijzigingen = [('magic', 0, 'B', 0), ('elf32', 4, 'B', 1), ('endian', 5, 'B', 2),
               ('machine', 18, 'H', 62), ('shared', 16, 'H', 3),
               ('phoff-overflow', 32, 'Q', 2**64 - 8), ('phnum', 56, 'H', 17), ('phsize', 54, 'H', 57),
               ('unaligned-entry', 24, 'Q', opdracht_ADRES + 1), ('data-entry', 24, 'Q', gegevens_ADRES),
               ('outside-file', tekst + 32, 'Q', len(geldig) + 1), ('short-memory', tekst + 40, 'Q', 1),
               ('kernel-address', tekst + 16, 'Q', 0x80000), ('memory-overflow', tekst + 40, 'Q', 2**64 - 1),
               ('writable-code', tekst + 4, 'I', 7), ('missing-abi', AanroepABI, 'B', ord('X')),
               ('wrong-abi', AanroepABI + 8, 'I', 2), ('dynamic', tekst, 'I', 2),
               ('unaligned-load', tekst + 16, 'Q', opdracht_ADRES + 8),
               ('overlap', gegevens + 16, 'Q', opdracht_ADRES)]
    for Naam, VERSCHUIVING_WAARDE, indeling, WAARDE in wijzigingen:
        gewijzigd = bytearray(geldig); struct.pack_into('<' + indeling, gewijzigd, VERSCHUIVING_WAARDE, WAARDE)
        test_case.append((Naam, bytes(gewijzigd)))
    binaireGegevensblokken = [(Naam.replace('-', '_'), uitvoer / (Naam + '.elf')) for Naam in ('demo', 'fault', 'network', 'java-tools', 'python', 'vi', 'cc')]
    for ZOEKEN_INDEX, (Naam, payload_gegevens) in enumerate(test_case):
        pad = uitvoer / ('invalid-{}.elf'.format(Naam)); pad.write_bytes(payload_gegevens)
        binaireGegevensblokken.append(('invalid_{}'.format(ZOEKEN_INDEX), pad))
    assembly, header_WAARDE = ['.section .rodata.user,"a"'], []
    groottes = {}
    for Naam, pad in binaireGegevensblokken:
        symbool_WAARDE = 'user_blob_' + Naam
        groottes[Naam] = pad.stat().st_size
        # 생성한 peer_WAARDE 경로만 넣어 프로젝트 경로의 공백/Citaat 영향을 피한다.
        assembly += ['.balign 16', '.global ' + symbool_WAARDE, symbool_WAARDE + ':', '.incbin "{}"'.format(pad.relative_to(wortel_pad))]
        header_WAARDE.append('extern const unsigned char {}[];'.format(symbool_WAARDE))
    assembly.append('.section .note.GNU-stack,"",%progbits')
    header_WAARDE += ['static const app uitvoerbareVermeldingen[] = {', '{user_blob_demo, %d, 0},' % groottes['demo']]
    header_WAARDE += ['{user_blob_fault, %d, %d},' % (groottes['fault'], doorgestuurdeWaarde) for doorgestuurdeWaarde in range(8)]
    header_WAARDE += ['{user_blob_network, %d, 0},' % groottes['network']]
    header_WAARDE += ['{user_blob_java_tools, %d, %d},' % (groottes['java_tools'], methode_MODUS) for methode_MODUS in (0, 1)]
    header_WAARDE += ['{user_blob_python, %d, 0},' % groottes['python'], '{user_blob_vi, %d, 0},' % groottes['vi']]
    header_WAARDE += ['{user_blob_java_tools, %d, 2},' % groottes['java_tools']]
    header_WAARDE += ['{user_blob_cc, %d, 0},' % groottes['cc']]
    header_WAARDE += ['{user_blob_cc, %d, 1},' % groottes['cc']]
    header_WAARDE += ['};', 'static const app ongeldigeUitvoerbareBestanden[] = {']
    header_WAARDE += ['{user_blob_invalid_%d, %d, 0},' % (rangindex, len(payload_gegevens)) for rangindex, (_, payload_gegevens) in enumerate(test_case)]
    header_WAARDE += ['};']
    (build_pad / 'programs.S').write_text('\n'.join(assembly) + '\n')
    (build_pad / 'programs.h').write_text('\n'.join(header_WAARDE) + '\n')
    (uitvoer / 'invalid-cases.txt').write_text('\n'.join(Naam for Naam, _ in test_case) + '\n')
    Uitvoeren_opdracht([C_compiler] + configuratie_BITS + ['-c', build_pad / 'programs.S', '-o', build_pad / 'programs.o'])
