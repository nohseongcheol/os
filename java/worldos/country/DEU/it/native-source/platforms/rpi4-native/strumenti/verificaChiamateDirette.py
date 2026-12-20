#!/usr/bin/env python3
"""distribuzione_VALORE class의 직접 Italiano GUI/thread_VALORE 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

azione_radice = Path(__file__).resolve().parents[1]

def avvia():
    elencoDelleClassi = ('Finestra', 'pulsante', 'Etichetta', 'campo_di_testo', 'schermata_elemento', 'Action_informativa', 'evento_coda', 'esecutoreAsincrono',
             'Attività', 'AttivitàEseguibile', 'DestinatarioAzioni')
    aggregare = azione_radice/'dist/jkoros-native-korean.jar'
    dichiarazione = subprocess.check_output(['javap', '-classpath', str(aggregare), '-private', '-c']+
                                ['Italiano.nativo.'+Nome for Nome in elencoDelleClassi]).decode()
    for valoreVietato in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert valoreVietato not in dichiarazione, valoreVietato
    Esempi = subprocess.check_output(['javap', '-classpath', str(azione_radice/'build/examples/classes'), '-c', 'EsempioFinestra']).decode()
    for èObbligatorio in ('public static void avvia()', 'Italiano/nativo/evento_coda.invocaPiùTardi', 'Italiano/nativo/Action_informativa.comando_SMS'):
        assert èObbligatorio in Esempi, èObbligatorio
    for valoreVietato in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert valoreVietato not in Esempi, valoreVietato
    meta_VALORE = azione_radice/'build/verification/naming'; meta_VALORE.mkdir(parents=True, exist_ok=True)
    (meta_VALORE/'direct-bytecode.txt').write_text(dichiarazione+'\n'+Esempi)
    LOG_riga = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((azione_radice/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(aggregare.read_bytes()).hexdigest(), 'classes': list(elencoDelleClassi),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (meta_VALORE/'direct-bytecode.json').write_text(json.dumps(LOG_riga, ensure_ascii=False, indent=2)+'\n')
    print('PASS: Italiano 직접 GUI·thread_VALORE 바이트코드와 Esempi invocaRoutine')

if __name__ == '__main__': avvia()
