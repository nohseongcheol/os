"""Build TinyCC as a native EL0 program; no Linux runtime or host compiler service."""
import json
from pathlib import Path


def Crea_C_compilatore(radice_percorso, archivio_percorso, C_compilatore, linker_strumento, configurazione_BITS, Esegui_comando):
    KR_dati = radice_percorso / 'build/ccompiler'; KR_dati.mkdir(exist_ok=True)
    datiDiOrigine = radice_percorso / 'C_compilatore'
    upstream = radice_percorso / 'vendor/tinycc'
    # Only declarations and arithmetic builtins are used from the prepared SDK.
    # No musl libc, startup file, dynamic loader, or Linux syscall code is linked.
    kit_di_sviluppo = radice_percorso / 'vendor/sdk'
    if not (kit_di_sviluppo/'usr/include/stdio.h').exists():
        raise SystemExit('C compiler build needs ARM64 SDK headers: make rpi-prepare')
    operazioniIntrinseche = sorted((kit_di_sviluppo/'usr/lib/gcc/aarch64-alpine-linux-musl').glob('*/libgcc.a'))
    if not operazioniIntrinseche: raise SystemExit('ARM64 libgcc arithmetic builtins missing in prepared SDK')
    configurazione_BITS = [Impostazioni_VALORE for Impostazioni_VALORE in configurazione_BITS if Impostazioni_VALORE != '-mgeneral-regs-only']
    inclusioni = ['-I', datiDiOrigine, '-I', upstream, '-I', radice_percorso/'spazio_utente', '-I', KR_dati, '-isystem', kit_di_sviluppo/'usr/include']
    Esegui_comando([C_compilatore]+configurazione_BITS+['-ffunction-sections','-fdata-sections']+inclusioni+['-c',datiDiOrigine/'avvio_Supporto.c','-o',KR_dati/'crt.o'])
    Esegui_comando([C_compilatore]+configurazione_BITS+['-I',archivio_percorso/'posix-kor/arm64-native/dichiarazioni']+inclusioni+['-c',datiDiOrigine/'AOT_CLR.c','-o',KR_dati/'aot-runtime.o'])
    risorseDellApplicazione = [('/sdk/include/'+dati_funzione.name,dati_funzione) for dati_funzione in sorted((archivio_percorso/'posix-kor/arm64-native/dichiarazioni').glob('*.h'))]
    risorseDellApplicazione += [('/sdk/include/'+dati_funzione.name,dati_funzione) for dati_funzione in sorted((upstream/'include').glob('*.h'))]
    risorseDellApplicazione += [('/sdk/include/'+dati_funzione.name,dati_funzione) for dati_funzione in sorted((datiDiOrigine/'IntestazioniDiSviluppo').glob('*.h'))]
    risorseDellApplicazione += [('/sdk/lib/start.o',radice_percorso/'build/user/start.o'),('/sdk/lib/crt.o',KR_dati/'crt.o'),('/sdk/lib/aot-runtime.o',KR_dati/'aot-runtime.o'),('/sdk/lib/libposix-kor-user.a',radice_percorso/'build/libposix-kor-user.a')]
    Intestazione_VALORE=['typedef struct { const char *Nome; const unsigned char *dati; unsigned Dimensione; } compilatore_risorsa;']
    for indiceOrdinale,(_,percorso) in enumerate(risorseDellApplicazione):
        Intestazione_VALORE.append('static const unsigned char 탑재자원_%d[] = {%s};'%(indiceOrdinale,','.join(str(datiTemporanei) for datiTemporanei in percorso.read_bytes())))
    Intestazione_VALORE.append('static const compilatore_risorsa compilatore_Risorse[] = {')
    for indiceOrdinale,(Nome,percorso) in enumerate(risorseDellApplicazione): Intestazione_VALORE.append('{%s, 탑재자원_%d, %d},'%(json.dumps(Nome,ensure_ascii=False),indiceOrdinale,percorso.stat().st_size))
    Intestazione_VALORE.append('};');(KR_dati/'resources.h').write_text('\n'.join(Intestazione_VALORE)+'\n',encoding='utf-8')
    meta_File=[]
    for Nome in ('compilatore_strumento.c','CLR_Supporto.c','avvia.c','compilaInAnticipo.c','Reso_bridge.S'):
        file_di_destinazione=KR_dati/(Path(Nome).stem+'.o');meta_File.append(file_di_destinazione)
        Esegui_comando([C_compilatore]+configurazione_BITS+['-ffunction-sections','-fdata-sections']+inclusioni+['-c',datiDiOrigine/Nome,'-o',file_di_destinazione])
    eseguibile=radice_percorso/'build/user/cc.elf'
    Esegui_comando([linker_strumento,'--gc-sections','-T',radice_percorso/'spazio_utente/disposizione_di_collegamento.ld','-z','max-page-size=4096','-o',eseguibile,
         radice_percorso/'build/user/start.o',radice_percorso/'build/user/runtime.o']+meta_File+
         [radice_percorso/'build/user'/Nome for Nome in ('jar.o','tinflate.o','crc32.o','adler32.o')]+[operazioniIntrinseche[-1]])
