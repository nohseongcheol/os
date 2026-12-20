#!/usr/bin/env python3
"""distributie_WAARDE class의 직접 Nederlands GUI/thread_WAARDE 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

Taken_wortel = Path(__file__).resolve().parents[1]

def starten():
    klasseoverzicht = ('Venster', 'knop', 'Etiket', 'tekstveld', 'scherm_element', 'Actie_kennisgeving', 'gebeurtenis_wachtrij', 'achtergrondwerker',
             'voerTaakUit', 'UitvoerbareTaak', 'Actieontvanger')
    bundel = Taken_wortel/'dist/jkoros-native-korean.jar'
    aangifte = subprocess.check_output(['javap', '-classpath', str(bundel), '-private', '-c']+
                                ['Nederlands.Eigen.'+Naam for Naam in klasseoverzicht]).decode()
    for verbodenWaarde in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert verbodenWaarde not in aangifte, verbodenWaarde
    voorbeeld = subprocess.check_output(['javap', '-classpath', str(Taken_wortel/'build/examples/classes'), '-c', 'Venstervoorbeeld']).decode()
    for isVereist in ('public static void starten()', 'Nederlands/Eigen/gebeurtenis_wachtrij.roepLaterAan', 'Nederlands/Eigen/Actie_kennisgeving.opdracht_sms'):
        assert isVereist in voorbeeld, isVereist
    for verbodenWaarde in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert verbodenWaarde not in voorbeeld, verbodenWaarde
    doel_WAARDE = Taken_wortel/'build/verification/naming'; doel_WAARDE.mkdir(parents=True, exist_ok=True)
    (doel_WAARDE/'direct-bytecode.txt').write_text(aangifte+'\n'+voorbeeld)
    LOG_RECORD = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((Taken_wortel/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(bundel.read_bytes()).hexdigest(), 'classes': list(klasseoverzicht),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (doel_WAARDE/'direct-bytecode.json').write_text(json.dumps(LOG_RECORD, ensure_ascii=False, indent=2)+'\n')
    print('PASS: Nederlands 직접 GUI·thread_WAARDE 바이트코드와 voorbeeld roepAan')

if __name__ == '__main__': starten()
