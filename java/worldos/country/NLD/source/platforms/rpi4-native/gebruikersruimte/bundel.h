#ifndef systeemeigen_bundel_header
#define systeemeigen_bundel_header
#include <stddef.h>
int openJAR(const char *Bestand_invoer_naam);
int leesJAR(const char *Naam, unsigned char *HR_gegevens, unsigned buffer_capaciteit);
const char *hoofdklasseVanJAR(void);
#endif
