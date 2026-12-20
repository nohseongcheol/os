#!/usr/bin/env python3
"""actueel_item 커널과 werkelijk_gegevens tests·배포물이 일치할 때에만 통합 valideren 기록을 만든다."""
import datetime
import hashlib
import json
from pathlib import Path
import subprocess
import tempfile
import zipfile

Taken_wortel = Path(__file__).resolve().parents[1]

def hash_Bestand(pad):
    berekening = hashlib.sha256()
    with pad.open('rb') as bestand:
        for gegevens in iter(lambda: bestand.read(1048576), b''): berekening.update(gegevens)
    return berekening.hexdigest()

def starten():
    validatie_pad = Taken_wortel/'build/verification'
    kernel_hash = hash_Bestand(Taken_wortel/'build/kernel8.img')
    logboekvermeldingen = {}
    for Naam in ('boot','shell','desktop','windows','swing','stream','coding','jvm','examples','ftp','elf','remmina','pip','resolution','resize'):
        relatief_pad = 'report.json' if Naam == 'boot' else Naam+'/report.json'
        gegevens = json.loads((validatie_pad/relatief_pad).read_text())
        if not gegevens.get('passed') or gegevens.get('kernel_sha256') != kernel_hash:
            raise SystemExit('actueel_item 커널에 대한 succes 기록이 필요합니다: '+relatief_pad)
        logboekvermeldingen[Naam] = {'passed': True, 'report': relatief_pad}
    cheque_naam = json.loads((validatie_pad/'naming/report.json').read_text())
    if not cheque_naam['passed'] or not cheque_naam['c_semantic_checked']: raise SystemExit('C 선언을 포함한 naamgeving Controles benodigdeWaarde')
    for pad, verwachteWaarde in cheque_naam['c_source_sha256'].items():
        if hash_Bestand(Taken_wortel/pad) != verwachteWaarde: raise SystemExit('naamgeving Controles BACK_WAARDE 바뀐 C broncode: '+pad)
    controleerJava = json.loads((validatie_pad/'jvm/report.json').read_text())
    RechtstreeksScherm = json.loads((validatie_pad/'swing/report.json').read_text())
    if not RechtstreeksScherm.get('direct_korean_gui'): raise SystemExit('Nederlands 직접 scherm Uitvoeren_opdracht tests benodigdeWaarde')
    cheque_byte_WAARDE = json.loads((validatie_pad/'naming/direct-bytecode.json').read_text())
    if not cheque_byte_WAARDE['passed'] or cheque_byte_WAARDE['jar_sha256'] != hash_Bestand(Taken_wortel/'dist/jkoros-native-korean.jar'):
        raise SystemExit('actueel_item Nederlands 라이브러리의 직접 roepAan bytecodeInstructies bevestigen benodigdeWaarde')
    cheque_resolutie = json.loads((validatie_pad/'resolution/report.json').read_text())
    cheque_formaat_wijzigen = json.loads((validatie_pad/'resize/report.json').read_text())
    controleerOpUpdates = json.loads((validatie_pad/'redraw/report.json').read_text())
    if not controleerOpUpdates['passed'] or controleerOpUpdates['kernel_sha256'] != kernel_hash:
        raise SystemExit('actueel_item 커널의 deelwaarde vernieuwen tests benodigdeWaarde')
    for pad, verwachteWaarde in controleerOpUpdates['source_sha256'].items():
        if hash_Bestand(Taken_wortel/pad) != verwachteWaarde: raise SystemExit('deelwaarde vernieuwen tests BACK_WAARDE 바뀐 broncode: '+pad)
    if not controleerJava.get('direct_korean_thread_and_entry'):
        raise SystemExit('Nederlands 직접 가닥과 starten beginpunt tests benodigdeWaarde')
    controleerVoorbeeld = json.loads((validatie_pad/'examples/report.json').read_text())
    if sorted(cheque_formaat_wijzigen['resolutions']) != [[640,480],[1920,1080]]:
        raise SystemExit('두 해상도의 hoekwaarde Grootte 조절 tests benodigdeWaarde')
    if not controleerVoorbeeld.get('swing_example_korean_input_button_label_and_close') or controleerVoorbeeld['examples_executed'] != 13:
        raise SystemExit('Nederlands Swing 창을 포함한 voorbeeld 13개 tests benodigdeWaarde')
    if sorted(cheque_resolutie['resolutions']) != [[640,480], [1280,720], [1920,1080]]:
        raise SystemExit('640×480, 1280×720, 1920×1080 werkelijk_gegevens scherm tests benodigdeWaarde')
    if controleerJava['korean_library_sha256'] != hash_Bestand(Taken_wortel/'dist/jkoros-native-korean.jar'):
        raise SystemExit('Javataal tests BACK_WAARDE 라이브러리가 바뀌었습니다.')
    for Naam in ('testKoreaansNetwerk','testKoreaanseUitzonderingen'):
        if not any(invoer_WAARDE_962f286b['name']==Naam and invoer_WAARDE_962f286b.get('openjdk_output_equal') for invoer_WAARDE_962f286b in controleerJava['tests']):
            raise SystemExit('OpenJDK 대조 tests benodigdeWaarde: '+Naam)
    uitzondering_Lijst = sorted(pad.stem for pad in (Taken_wortel/'EigenJava/Nederlands/Eigen').glob('*uitzondering.java'))
    uitzondering_LOG = (validatie_pad/'jvm/testKoreaanseUitzonderingen.log').read_text().replace('\r\n','\n')
    for Naam in uitzondering_Lijst:
        if '\n'+Naam+'\n' not in uitzondering_LOG: raise SystemExit('uitzondering genereren·잡기·Beschrijving tests benodigdeWaarde: '+Naam)
    specificatie = json.loads((Taken_wortel/'dist/manifest.json').read_text())
    if specificatie['image_sha256'] != hash_Bestand(Taken_wortel/'dist/jkoros-native-rpi4.img'):
        raise SystemExit('distributie_WAARDE kopie_WAARDE hash_Bestand 불일치')
    with zipfile.ZipFile(str(Taken_wortel/'dist/jkoros-native-rpi4-boot.zip')) as bundel:
        if hashlib.sha256(bundel.read('kernel8.img')).hexdigest() != kernel_hash:
            raise SystemExit('machineopstart ZIP kernel_WAARDE 불일치')
        opstartinstellingen = bundel.read('config.txt')
        for Naam, Grootte in zip(('width', 'height'), specificatie['framebuffer_resolution']):
            if 'framebuffer_'+Naam+'='+str(Grootte) not in opstartinstellingen.decode().splitlines():
                raise SystemExit('machineopstart ZIP scherm Instellingen 불일치')
    with tempfile.TemporaryDirectory(prefix='release-check-', dir=str(Taken_wortel/'build')) as tijdelijkeWaarde:
        gekopieerdeWaarde = Path(tijdelijkeWaarde)/'kernel8.img'
        subprocess.check_call(['mcopy','-i',str(Taken_wortel/'dist/jkoros-native-rpi4.img')+'@@1048576','::/kernel8.img',str(gekopieerdeWaarde)])
        if hash_Bestand(gekopieerdeWaarde) != kernel_hash: raise SystemExit('SD kopie_WAARDE kernel_WAARDE 불일치')
        kopiëren_Instellingen = Path(tijdelijkeWaarde)/'config.txt'
        subprocess.check_call(['mcopy','-i',str(Taken_wortel/'dist/jkoros-native-rpi4.img')+'@@1048576','::/config.txt',str(kopiëren_Instellingen)])
        if kopiëren_Instellingen.read_bytes() != opstartinstellingen: raise SystemExit('SD 영상과 ZIP scherm Instellingen 불일치')
    LOG_RECORD = {'passed': True, 'verified_at_utc': datetime.datetime.now(datetime.timezone.utc).isoformat(),
            'target': 'own Java AOT kernel, Raspberry Pi 4 ARM64', 'kernel_sha256': kernel_hash,
            'linux_kernel_loaded': False, 'physical_board_tested': False,
            'full_regression_and_integration_reports': logboekvermeldingen, 'naming_report': 'naming/report.json',
            'korean_exception_classes': uitzondering_Lijst, 'openjdk_korean_api_comparison': True,
            'korean_examples_executed': controleerVoorbeeld['examples_executed'], 'image_and_zip_kernel_match': True,
            'terminal_resize_mouse_button': 'left', 'native_resize_cursor': True,
            'live_shell_and_vi_resize': True, 'swing_example_tested': True,
            'direct_korean_gui_and_thread': True, 'korean_start_entry': True,
            'partial_redraw_report': 'redraw/report.json',
            'combined_desktop_network': True, 'remmina_actual_client_tested': True,
            'framebuffer_resolutions_tested': sorted(cheque_resolutie['resolutions']),
            'sd_framebuffer_resolution': specificatie['framebuffer_resolution'],
            'pip_external_source_install_tested': True, 'cpython_pip': False,
            'c_korean_structs_and_real_functions': True, 'python_korean_os_error': True,
            'artifacts_sha256': {Naam:hash_Bestand(Taken_wortel/'dist'/Naam) for Naam in (
                'jkoros-native-rpi4.img', 'jkoros-native-rpi4-boot.zip', 'jkoros-native-korean.jar',
                'jkoros-native-korean-sources.zip', 'jkoros-native-aarch64-sdk.tar.gz', 'jkoros-native-compiler-source.tar.gz')}}
    (validatie_pad/'native-runtime-summary.json').write_text(json.dumps(LOG_RECORD,ensure_ascii=False,indent=2)+'\n')
    print('PASS: actueel_item 커널의',len(logboekvermeldingen),'개 통합 tests LOG_RECORD, Nederlands uitzondering',len(uitzondering_Lijst),'les_Definitie, SD kopie_WAARDE·ZIP isGelijk')

if __name__ == '__main__': starten()
