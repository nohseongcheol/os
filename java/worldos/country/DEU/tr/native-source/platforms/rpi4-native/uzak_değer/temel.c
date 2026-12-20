/* çekirdek_değer 전용 할당기와 parola_değer 난수 공급. kullanıcı_alanı ELF의 libc와 별개이다. */
#include "şifreleme_Destek.h"
#include "../adlandırma/makineBağlantıAdları.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t kartMilisaniyesi(void);
typedef struct Bellek_blok { size_t süre_değer; struct Bellek_blok *Sonraki_öğe; int kullanmak_değer; } Bellek_blok;
static unsigned char Bellek_Alan[2*1024*1024] __attribute__((aligned(16)));
static Bellek_blok *ilkParçaDeğeri;
void *ayırmak_uzak(size_t süre_değer) {
    if (!süre_değer || süre_değer>sizeof(Bellek_Alan)-64) return 0;
    süre_değer=(süre_değer+15)&~(size_t)15;
    if(!ilkParçaDeğeri){ilkParçaDeğeri=(void*)Bellek_Alan;ilkParçaDeğeri->süre_değer=sizeof(Bellek_Alan)-32;}
    for(Bellek_blok *parça_değer=ilkParçaDeğeri;parça_değer;parça_değer=parça_değer->Sonraki_öğe)if(!parça_değer->kullanmak_değer&&parça_değer->süre_değer>=süre_değer){
        if(parça_değer->süre_değer>=süre_değer+64){Bellek_blok *yeniParça=(void*)((char*)parça_değer+32+süre_değer);
            yeniParça->süre_değer=parça_değer->süre_değer-süre_değer-32;yeniParça->Sonraki_öğe=parça_değer->Sonraki_öğe;yeniParça->kullanmak_değer=0;parça_değer->Sonraki_öğe=yeniParça;parça_değer->süre_değer=süre_değer;}
        parça_değer->kullanmak_değer=1;return(char*)parça_değer+32;
    }return 0;
}
void sürüm_uzak(void *ADRES) {
    if(!ADRES)return;Bellek_blok *parça_değer=(void*)((char*)ADRES-32);
    volatile unsigned char *silinenDeğer=ADRES;for(size_t sıraDizini=0;sıraDizini<parça_değer->süre_değer;sıraDizini++)silinenDeğer[sıraDizini]=0;
    parça_değer->kullanmak_değer=0;
    for(parça_değer=ilkParçaDeğeri;parça_değer&&parça_değer->Sonraki_öğe;){if(!parça_değer->kullanmak_değer&&!parça_değer->Sonraki_öğe->kullanmak_değer){parça_değer->süre_değer+=32+parça_değer->Sonraki_öğe->süre_değer;parça_değer->Sonraki_öğe=parça_değer->Sonraki_öğe->Sonraki_öğe;}else parça_değer=parça_değer->Sonraki_öğe;}
}
void *uzaktaYenidenYerAyır(void *ADRES,size_t süre_değer){
    if(!ADRES)return ayırmak_uzak(süre_değer);if(!süre_değer){sürüm_uzak(ADRES);return 0;}
    Bellek_blok *parça_değer=(void*)((char*)ADRES-32);void *yeniAdres=ayırmak_uzak(süre_değer);
    if(yeniAdres){memcpy(yeniAdres,ADRES,süre_değer<parça_değer->süre_değer?süre_değer:parça_değer->süre_değer);sürüm_uzak(ADRES);}return yeniAdres;
}
int strcmp(const char *birinciİşlenen,const char *SANİYE_işlenen){while(*birinciİşlenen&&*birinciİşlenen==*SANİYE_işlenen){birinciİşlenen++;SANİYE_işlenen++;}return(unsigned char)*birinciİşlenen-(unsigned char)*SANİYE_işlenen;}
char *strchr(const char *Word_SMS,int karakter_değer){for(;;Word_SMS++){if(*Word_SMS==(char)karakter_değer)return(char*)Word_SMS;if(!*Word_SMS)return 0;}}
char *strstr(const char *Word_SMS,const char *aramadaBulunanDeğer){size_t süre_değer=strlen(aramadaBulunanDeğer);for(;*Word_SMS;Word_SMS++)if(!strncmp(Word_SMS,aramadaBulunanDeğer,süre_değer))return(char*)Word_SMS;return süre_değer?0:(char*)Word_SMS;}
char *strncpy(char *hedef_değer,const char *asıl,size_t süre_değer){size_t sıraDizini=0;for(;sıraDizini<süre_değer&&asıl[sıraDizini];sıraDizini++)hedef_değer[sıraDizini]=asıl[sıraDizini];for(;sıraDizini<süre_değer;sıraDizini++)hedef_değer[sıraDizini]=0;return hedef_değer;}
char *strncat(char *hedef_değer,const char *asıl,size_t süre_değer){char *sonlanış=hedef_değer+strlen(hedef_değer);while(süre_değer--&&*asıl)*sonlanış++=*asıl++;*sonlanış=0;return hedef_değer;}
int strncasecmp(const char *birinciİşlenen,const char *SANİYE_işlenen,size_t süre_değer){while(süre_değer--){unsigned ilkKarakter=*birinciİşlenen++,SANİYE_karakter=*SANİYE_işlenen++;if(ilkKarakter>='A'&&ilkKarakter<='Z')ilkKarakter+=32;if(SANİYE_karakter>='A'&&SANİYE_karakter<='Z')SANİYE_karakter+=32;if(ilkKarakter!=SANİYE_karakter)return(int)ilkKarakter-(int)SANİYE_karakter;if(!ilkKarakter)break;}return 0;}
int strcasecmp(const char *birinciİşlenen,const char *SANİYE_işlenen){return strncasecmp(birinciİşlenen,SANİYE_işlenen,(size_t)-1);}
char *strtok_r(char *Word_SMS,const char *sınırlayıcı_değer,char **Sonraki_öğe){if(!Word_SMS)Word_SMS=*Sonraki_öğe;while(*Word_SMS&&strchr(sınırlayıcı_değer,*Word_SMS))Word_SMS++;if(!*Word_SMS){*Sonraki_öğe=Word_SMS;return 0;}char *ilkÖgeDeğeri=Word_SMS;while(*Word_SMS&&!strchr(sınırlayıcı_değer,*Word_SMS))Word_SMS++;if(*Word_SMS)*Word_SMS++=0;*Sonraki_öğe=Word_SMS;return ilkÖgeDeğeri;}
unsigned long strtoul(const char *Word_SMS, char **sonlanış, int TABAN_değer) {
    const char *kaynakKod=Word_SMS;unsigned long değer=0;int Negatif_değer=0,Taşma_değer=0;
    while(*Word_SMS==' '||(*Word_SMS>=9&&*Word_SMS<=13))Word_SMS++;
    if(*Word_SMS=='-'||*Word_SMS=='+')Negatif_değer=*Word_SMS++=='-';
    if((TABAN_değer==0||TABAN_değer==16)&&Word_SMS[0]=='0'&&(Word_SMS[1]=='x'||Word_SMS[1]=='X')&&
       ((Word_SMS[2]>='0'&&Word_SMS[2]<='9')||(Word_SMS[2]>='a'&&Word_SMS[2]<='f')||(Word_SMS[2]>='A'&&Word_SMS[2]<='F'))) {TABAN_değer=16;Word_SMS+=2;}
    if(!TABAN_değer)TABAN_değer=*Word_SMS=='0'?8:10;
    if(TABAN_değer<2||TABAN_değer>36){if(sonlanış)*sonlanış=(char*)kaynakKod;return 0;}
    const char *ilkÖgeDeğeri=Word_SMS;
    for(;;Word_SMS++) {
        unsigned karakter_değer=(unsigned char)*Word_SMS;
        unsigned sayı=karakter_değer>='0'&&karakter_değer<='9'?karakter_değer-'0':karakter_değer>='a'&&karakter_değer<='z'?karakter_değer-'a'+10:karakter_değer>='A'&&karakter_değer<='Z'?karakter_değer-'A'+10:36;
        if(sayı>=(unsigned)TABAN_değer)break;
        if(değer>(~0ul-sayı)/(unsigned)TABAN_değer)Taşma_değer=1;
        if(!Taşma_değer)değer=değer*(unsigned)TABAN_değer+sayı;
    }
    if(sonlanış)*sonlanış=(char*)(Word_SMS==ilkÖgeDeğeri?kaynakKod:Word_SMS);
    return Taşma_değer?~0ul:Negatif_değer?0ul-değer:değer;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char denemeTohumu[32];
static int çekirdek_değer_Durum;
void uzak_özet(const void *veri, size_t süre_değer, unsigned char sonuç[32]) {
    br_sha256_context Bağlam_değer;
    br_sha256_init(&Bağlam_değer); br_sha256_update(&Bağlam_değer, veri, süre_değer); br_sha256_out(&Bağlam_değer, sonuç);
    memset(&Bağlam_değer, 0, sizeof(Bağlam_değer));
}
#define rastgelelikYazmaçları(konum) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(konum)))
int uzak_rastgele(unsigned char *hedef_değer,unsigned süre_değer){
    if(!çekirdek_değer_Durum){volatile unsigned char *veri=(void*)0x01ff0000ul;const char *işaret_değer="JKRENRG1";unsigned fark=0;
        for(unsigned sıraDizini=0;sıraDizini<8;sıraDizini++)fark|=veri[sıraDizini]^(unsigned char)işaret_değer[sıraDizini];
        if(!fark){for(unsigned sıraDizini=0;sıraDizini<32;sıraDizini++)denemeTohumu[sıraDizini]=veri[8+sıraDizini];for(unsigned sıraDizini=0;sıraDizini<40;sıraDizini++)veri[sıraDizini]=0;çekirdek_değer_Durum=2;}
        else {çekirdek_değer_Durum=1;rastgelelikYazmaçları(0)=(rastgelelikYazmaçları(0)&~0x1fffu)|1;}
    }
    if(çekirdek_değer_Durum==2){while(süre_değer){unsigned char Sonraki_öğe[32],artış_değer[33];memcpy(artış_değer,denemeTohumu,32);artış_değer[32]=0;uzak_özet(artış_değer,33,Sonraki_öğe);
        artış_değer[32]=1;uzak_özet(artış_değer,33,denemeTohumu);memset(artış_değer,0,33);
        unsigned sayı=süre_değer<32?süre_değer:32;memcpy(hedef_değer,Sonraki_öğe,sayı);memset(Sonraki_öğe,0,32);hedef_değer+=sayı;süre_değer-=sayı;}return 0;}
    uintptr_t sınırDeğeri=kartMilisaniyesi()+1000;
    while(süre_değer){if((rastgelelikYazmaçları(0x18)&0x80000020u)||kartMilisaniyesi()>sınırDeğeri)return -1;
        if(!(rastgelelikYazmaçları(0x24)&255))continue;uint32_t değer=rastgelelikYazmaçları(0x20);
        for(unsigned sıraDizini=0;sıraDizini<4&&süre_değer;sıraDizini++,süre_değer--){*hedef_değer++=değer&255;değer>>=8;}}
    return 0;
}
