#include "../adlandırma/makineBağlantıAdları.h"
#include "çağrıYap.h"
typedef void (*başlatıcı_metot)(void);
extern başlatıcı_metot __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int Start_kullanıcı_program(int);
int kullanıcı_Start(int iletilenDeğer) {
    for (başlatıcı_metot *veri_konum = __init_array_start; veri_konum < __init_array_end; veri_konum++) (*veri_konum)();
    int sonuç = Start_kullanıcı_program(iletilenDeğer);
    for (başlatıcı_metot *veri_konum = __fini_array_end; veri_konum != __fini_array_start;) (*--veri_konum)();
    return sonuç;
}
void *memset(void *veri_konum, int değer, size_t girdi_BAĞ_DEĞ_SAY) { unsigned char *hedef_veri = veri_konum; while (girdi_BAĞ_DEĞ_SAY--) *hedef_veri++ = değer; return veri_konum; }
void *memcpy(void *hedef_veri, const void *dize_veri, size_t girdi_BAĞ_DEĞ_SAY) { unsigned char *ilkDeğer = hedef_veri; const unsigned char *SANİYE_değer = dize_veri; while (girdi_BAĞ_DEĞ_SAY--) *ilkDeğer++ = *SANİYE_değer++; return hedef_veri; }

extern __typeof__(kullanıcı_Start) user_start __attribute__((alias("kullanıcı_Start")));
