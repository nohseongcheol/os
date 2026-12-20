/* jezgra_sustava_VALUE 전용 할당기와 lozinka_VALUE 난수 공급. korisnik ELF의 libc와 별개이다. */
#include "kriptografija_Podrška.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct Memorija_blok { size_t duljina; struct Memorija_blok *Dalje_artikl; int uporaba_VALUE; } Memorija_blok;
static unsigned char Memorija_Arena[2*1024*1024] __attribute__((aligned(16)));
static Memorija_blok *첫조각;
void *dodijeli_udaljeno(size_t duljina) {
    if (!duljina || duljina>sizeof(Memorija_Arena)-64) return 0;
    duljina=(duljina+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)Memorija_Arena;첫조각->duljina=sizeof(Memorija_Arena)-32;}
    for(Memorija_blok *fragment_VALUE=첫조각;fragment_VALUE;fragment_VALUE=fragment_VALUE->Dalje_artikl)if(!fragment_VALUE->uporaba_VALUE&&fragment_VALUE->duljina>=duljina){
        if(fragment_VALUE->duljina>=duljina+64){Memorija_blok *새조각=(void*)((char*)fragment_VALUE+32+duljina);
            새조각->duljina=fragment_VALUE->duljina-duljina-32;새조각->Dalje_artikl=fragment_VALUE->Dalje_artikl;새조각->uporaba_VALUE=0;fragment_VALUE->Dalje_artikl=새조각;fragment_VALUE->duljina=duljina;}
        fragment_VALUE->uporaba_VALUE=1;return(char*)fragment_VALUE+32;
    }return 0;
}
void izdati_udaljeno(void *adresa) {
    if(!adresa)return;Memorija_blok *fragment_VALUE=(void*)((char*)adresa-32);
    volatile unsigned char *지움=adresa;for(size_t 순번=0;순번<fragment_VALUE->duljina;순번++)지움[순번]=0;
    fragment_VALUE->uporaba_VALUE=0;
    for(fragment_VALUE=첫조각;fragment_VALUE&&fragment_VALUE->Dalje_artikl;){if(!fragment_VALUE->uporaba_VALUE&&!fragment_VALUE->Dalje_artikl->uporaba_VALUE){fragment_VALUE->duljina+=32+fragment_VALUE->Dalje_artikl->duljina;fragment_VALUE->Dalje_artikl=fragment_VALUE->Dalje_artikl->Dalje_artikl;}else fragment_VALUE=fragment_VALUE->Dalje_artikl;}
}
void *원격재할당(void *adresa,size_t duljina){
    if(!adresa)return dodijeli_udaljeno(duljina);if(!duljina){izdati_udaljeno(adresa);return 0;}
    Memorija_blok *fragment_VALUE=(void*)((char*)adresa-32);void *새주소=dodijeli_udaljeno(duljina);
    if(새주소){memcpy(새주소,adresa,duljina<fragment_VALUE->duljina?duljina:fragment_VALUE->duljina);izdati_udaljeno(adresa);}return 새주소;
}
int strcmp(const char *가,const char *SECOND_operand){while(*가&&*가==*SECOND_operand){가++;SECOND_operand++;}return(unsigned char)*가-(unsigned char)*SECOND_operand;}
char *strchr(const char *Word_SMS,int znak_VALUE){for(;;Word_SMS++){if(*Word_SMS==(char)znak_VALUE)return(char*)Word_SMS;if(!*Word_SMS)return 0;}}
char *strstr(const char *Word_SMS,const char *찾음){size_t duljina=strlen(찾음);for(;*Word_SMS;Word_SMS++)if(!strncmp(Word_SMS,찾음,duljina))return(char*)Word_SMS;return duljina?0:(char*)Word_SMS;}
char *strncpy(char *odredište_VALUE,const char *원본,size_t duljina){size_t 순번=0;for(;순번<duljina&&원본[순번];순번++)odredište_VALUE[순번]=원본[순번];for(;순번<duljina;순번++)odredište_VALUE[순번]=0;return odredište_VALUE;}
char *strncat(char *odredište_VALUE,const char *원본,size_t duljina){char *끝=odredište_VALUE+strlen(odredište_VALUE);while(duljina--&&*원본)*끝++=*원본++;*끝=0;return odredište_VALUE;}
int strncasecmp(const char *가,const char *SECOND_operand,size_t duljina){while(duljina--){unsigned 첫글자=*가++,SECOND_znak=*SECOND_operand++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(SECOND_znak>='A'&&SECOND_znak<='Z')SECOND_znak+=32;if(첫글자!=SECOND_znak)return(int)첫글자-(int)SECOND_znak;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *SECOND_operand){return strncasecmp(가,SECOND_operand,(size_t)-1);}
char *strtok_r(char *Word_SMS,const char *graničnik_VALUE,char **Dalje_artikl){if(!Word_SMS)Word_SMS=*Dalje_artikl;while(*Word_SMS&&strchr(graničnik_VALUE,*Word_SMS))Word_SMS++;if(!*Word_SMS){*Dalje_artikl=Word_SMS;return 0;}char *처음=Word_SMS;while(*Word_SMS&&!strchr(graničnik_VALUE,*Word_SMS))Word_SMS++;if(*Word_SMS)*Word_SMS++=0;*Dalje_artikl=Word_SMS;return 처음;}
unsigned long strtoul(const char *Word_SMS, char **끝, int BASE_VALUE) {
    const char *IZVOR=Word_SMS;unsigned long VALUE=0;int Negativno=0,preljev_VALUE=0;
    while(*Word_SMS==' '||(*Word_SMS>=9&&*Word_SMS<=13))Word_SMS++;
    if(*Word_SMS=='-'||*Word_SMS=='+')Negativno=*Word_SMS++=='-';
    if((BASE_VALUE==0||BASE_VALUE==16)&&Word_SMS[0]=='0'&&(Word_SMS[1]=='x'||Word_SMS[1]=='X')&&
       ((Word_SMS[2]>='0'&&Word_SMS[2]<='9')||(Word_SMS[2]>='a'&&Word_SMS[2]<='f')||(Word_SMS[2]>='A'&&Word_SMS[2]<='F'))) {BASE_VALUE=16;Word_SMS+=2;}
    if(!BASE_VALUE)BASE_VALUE=*Word_SMS=='0'?8:10;
    if(BASE_VALUE<2||BASE_VALUE>36){if(끝)*끝=(char*)IZVOR;return 0;}
    const char *처음=Word_SMS;
    for(;;Word_SMS++) {
        unsigned znak_VALUE=(unsigned char)*Word_SMS;
        unsigned broj=znak_VALUE>='0'&&znak_VALUE<='9'?znak_VALUE-'0':znak_VALUE>='a'&&znak_VALUE<='z'?znak_VALUE-'a'+10:znak_VALUE>='A'&&znak_VALUE<='Z'?znak_VALUE-'A'+10:36;
        if(broj>=(unsigned)BASE_VALUE)break;
        if(VALUE>(~0ul-broj)/(unsigned)BASE_VALUE)preljev_VALUE=1;
        if(!preljev_VALUE)VALUE=VALUE*(unsigned)BASE_VALUE+broj;
    }
    if(끝)*끝=(char*)(Word_SMS==처음?IZVOR:Word_SMS);
    return preljev_VALUE?~0ul:Negativno?0ul-VALUE:VALUE;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int početno_unijeti_Stanje;
void udaljeno_sažetak(const void *podaci, size_t duljina, unsigned char REZULTAT[32]) {
    br_sha256_context Kontekst;
    br_sha256_init(&Kontekst); br_sha256_update(&Kontekst, podaci, duljina); br_sha256_out(&Kontekst, REZULTAT);
    memset(&Kontekst, 0, sizeof(Kontekst));
}
#define 난수저장기(Položaj) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(Položaj)))
int udaljeno_slučajan(unsigned char *odredište_VALUE,unsigned duljina){
    if(!početno_unijeti_Stanje){volatile unsigned char *podaci=(void*)0x01ff0000ul;const char *marker_VALUE="JKRENRG1";unsigned 차이=0;
        for(unsigned 순번=0;순번<8;순번++)차이|=podaci[순번]^(unsigned char)marker_VALUE[순번];
        if(!차이){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=podaci[8+순번];for(unsigned 순번=0;순번<40;순번++)podaci[순번]=0;početno_unijeti_Stanje=2;}
        else {početno_unijeti_Stanje=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(početno_unijeti_Stanje==2){while(duljina){unsigned char Dalje_artikl[32],Unos[33];memcpy(Unos,모의씨앗,32);Unos[32]=0;udaljeno_sažetak(Unos,33,Dalje_artikl);
        Unos[32]=1;udaljeno_sažetak(Unos,33,모의씨앗);memset(Unos,0,33);
        unsigned broj=duljina<32?duljina:32;memcpy(odredište_VALUE,Dalje_artikl,broj);memset(Dalje_artikl,0,32);odredište_VALUE+=broj;duljina-=broj;}return 0;}
    uintptr_t Ograničenje=보드밀리초()+1000;
    while(duljina){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>Ograničenje)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t VALUE=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&duljina;순번++,duljina--){*odredište_VALUE++=VALUE&255;VALUE>>=8;}}
    return 0;
}
