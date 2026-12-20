#include "string.h"
size_t strlen(const char *dize_veri) { const char *veri_konum = dize_veri; while (*veri_konum) veri_konum++; return veri_konum - dize_veri; }
int memcmp(const void *ilkDeğer, const void *SANİYE_değer, size_t öğe_BAĞ_DEĞ_SAY) { const unsigned char *x_koordinatı = ilkDeğer, *Y_koordinat = SANİYE_değer; while (öğe_BAĞ_DEĞ_SAY--) { if (*x_koordinatı != *Y_koordinat) return (int)*x_koordinatı - *Y_koordinat; x_koordinatı++; Y_koordinat++; } return 0; }
void *memmove(void *hedef_veri, const void *dize_veri, size_t öğe_BAĞ_DEĞ_SAY) { unsigned char *x_koordinatı = hedef_veri; const unsigned char *Y_koordinat = dize_veri; if (x_koordinatı < Y_koordinat) { for (size_t sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY; sıraDizini++) x_koordinatı[sıraDizini] = Y_koordinat[sıraDizini]; } else { while (öğe_BAĞ_DEĞ_SAY) { öğe_BAĞ_DEĞ_SAY--; x_koordinatı[öğe_BAĞ_DEĞ_SAY] = Y_koordinat[öğe_BAĞ_DEĞ_SAY]; } } return hedef_veri; }
int strncmp(const char *ilkDeğer, const char *SANİYE_değer, size_t öğe_BAĞ_DEĞ_SAY) { while (öğe_BAĞ_DEĞ_SAY--) { unsigned char x_koordinatı = *ilkDeğer++, Y_koordinat = *SANİYE_değer++; if (x_koordinatı != Y_koordinat) return (int)x_koordinatı-Y_koordinat; if (!x_koordinatı) return 0; } return 0; }
/* lwIP only uses this for small decimal interface numbers. */
long strtol(const char *dize_veri, char **Bitiş_Ofset, int Arka_Plan_değer) {
    const char *Start_Ofset = dize_veri; unsigned long değer = 0; int kodlama_değer = 1, herhangiBirDeğer = 0;
    while (*dize_veri == ' ' || (*dize_veri >= 9 && *dize_veri <= 13)) dize_veri++;
    if (*dize_veri == '-' || *dize_veri == '+') { if (*dize_veri == '-') kodlama_değer = -1; dize_veri++; }
    if (Arka_Plan_değer == 0) Arka_Plan_değer = 10;
    while (*dize_veri >= '0' && *dize_veri <= '9' && *dize_veri - '0' < Arka_Plan_değer) {
        unsigned rakam_değer = *dize_veri++ - '0'; herhangiBirDeğer = 1;
        if (değer > (0x7ffffffffffffffful - rakam_değer) / (unsigned)Arka_Plan_değer) değer = 0x7ffffffffffffffful;
        else değer = değer * Arka_Plan_değer + rakam_değer;
    }
    if (Bitiş_Ofset) *Bitiş_Ofset = (char *)(herhangiBirDeğer ? dize_veri : Start_Ofset); return kodlama_değer > 0 ? (long)değer : -(long)değer;
}
int atoi(const char *dize_veri) { return (int)strtol(dize_veri, 0, 10); }
