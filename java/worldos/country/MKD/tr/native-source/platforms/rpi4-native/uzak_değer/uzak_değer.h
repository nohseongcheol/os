#ifndef yerel_uzak_bağlantı_Başlık
#define yerel_uzak_bağlantı_Başlık
#include "../adlandırma/makineBağlantıAdları.h"
#include <stdint.h>
void Hazırlan_uzak(void);
void uzağıİncele(void);
void uzak_çıktı(unsigned char);
int uzak_artış(void);
int akış_uzak_artış(const unsigned char *,unsigned);
uintptr_t Pano_gölge_kullanım(uintptr_t,uintptr_t);
uintptr_t Pano_Bitiş_uzak_komut(uintptr_t);
uintptr_t Pano_uzak_bekle(uintptr_t);
void uzakEkranıİncele(void);
int denetim_uzak_monitör(unsigned);
#endif
