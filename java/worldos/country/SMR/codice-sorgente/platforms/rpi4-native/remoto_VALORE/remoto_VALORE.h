#ifndef nativo_connessione_remota_Intestazione
#define nativo_connessione_remota_Intestazione
#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include <stdint.h>
void Prepara_remoto(void);
void ispezionaMacchinaRemota(void);
void remoto_output(unsigned char);
int remoto_input(void);
int feed_remoto_input(const unsigned char *,unsigned);
uintptr_t scheda_shadowing(uintptr_t,uintptr_t);
uintptr_t scheda_chiudere_remoto_comando(uintptr_t);
uintptr_t scheda_remoto_aspetta(uintptr_t);
void ispezionaSchermoRemoto(void);
int controllo_remoto_display(unsigned);
#endif
