#ifndef nativo_aggregare_Intestazione
#define nativo_aggregare_Intestazione
#include <stddef.h>
int apriPacchettoJar(const char *File_voce_nome);
int leggiPacchettoJar(const char *Nome, unsigned char *KR_dati, unsigned buffer_capacità);
const char *classePrincipaleDelPacchetto(void);
#endif
