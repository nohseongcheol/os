/* jedro_VALUE 전용 할당기와 geslo_VALUE 난수 공급. uporabnik ELF의 libc와 별개이다. */
#include "kriptografija_Podpora.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct pomnilnik_blok { size_t dolžina; struct pomnilnik_blok *Naprej_element; int uporaba_VALUE; } pomnilnik_blok;
static unsigned char pomnilnik_Arena[2*1024*1024] __attribute__((aligned(16)));
static pomnilnik_blok *첫조각;
void *dodeliti_oddaljen(size_t dolžina) {
    if (!dolžina || dolžina>sizeof(pomnilnik_Arena)-64) return 0;
    dolžina=(dolžina+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)pomnilnik_Arena;첫조각->dolžina=sizeof(pomnilnik_Arena)-32;}
    for(pomnilnik_blok *조각=첫조각;조각;조각=조각->Naprej_element)if(!조각->uporaba_VALUE&&조각->dolžina>=dolžina){
        if(조각->dolžina>=dolžina+64){pomnilnik_blok *새조각=(void*)((char*)조각+32+dolžina);
            새조각->dolžina=조각->dolžina-dolžina-32;새조각->Naprej_element=조각->Naprej_element;새조각->uporaba_VALUE=0;조각->Naprej_element=새조각;조각->dolžina=dolžina;}
        조각->uporaba_VALUE=1;return(char*)조각+32;
    }return 0;
}
void izdaja_oddaljen(void *naslov) {
    if(!naslov)return;pomnilnik_blok *조각=(void*)((char*)naslov-32);
    volatile unsigned char *지움=naslov;for(size_t 순번=0;순번<조각->dolžina;순번++)지움[순번]=0;
    조각->uporaba_VALUE=0;
    for(조각=첫조각;조각&&조각->Naprej_element;){if(!조각->uporaba_VALUE&&!조각->Naprej_element->uporaba_VALUE){조각->dolžina+=32+조각->Naprej_element->dolžina;조각->Naprej_element=조각->Naprej_element->Naprej_element;}else 조각=조각->Naprej_element;}
}
void *원격재할당(void *naslov,size_t dolžina){
    if(!naslov)return dodeliti_oddaljen(dolžina);if(!dolžina){izdaja_oddaljen(naslov);return 0;}
    pomnilnik_blok *조각=(void*)((char*)naslov-32);void *새주소=dodeliti_oddaljen(dolžina);
    if(새주소){memcpy(새주소,naslov,dolžina<조각->dolžina?dolžina:조각->dolžina);izdaja_oddaljen(naslov);}return 새주소;
}
int strcmp(const char *가,const char *SECOND_operand){while(*가&&*가==*SECOND_operand){가++;SECOND_operand++;}return(unsigned char)*가-(unsigned char)*SECOND_operand;}
char *strchr(const char *Word_SMS,int znak_VALUE){for(;;Word_SMS++){if(*Word_SMS==(char)znak_VALUE)return(char*)Word_SMS;if(!*Word_SMS)return 0;}}
char *strstr(const char *Word_SMS,const char *찾음){size_t dolžina=strlen(찾음);for(;*Word_SMS;Word_SMS++)if(!strncmp(Word_SMS,찾음,dolžina))return(char*)Word_SMS;return dolžina?0:(char*)Word_SMS;}
char *strncpy(char *cilj_VALUE,const char *원본,size_t dolžina){size_t 순번=0;for(;순번<dolžina&&원본[순번];순번++)cilj_VALUE[순번]=원본[순번];for(;순번<dolžina;순번++)cilj_VALUE[순번]=0;return cilj_VALUE;}
char *strncat(char *cilj_VALUE,const char *원본,size_t dolžina){char *끝=cilj_VALUE+strlen(cilj_VALUE);while(dolžina--&&*원본)*끝++=*원본++;*끝=0;return cilj_VALUE;}
int strncasecmp(const char *가,const char *SECOND_operand,size_t dolžina){while(dolžina--){unsigned 첫글자=*가++,SECOND_znak=*SECOND_operand++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(SECOND_znak>='A'&&SECOND_znak<='Z')SECOND_znak+=32;if(첫글자!=SECOND_znak)return(int)첫글자-(int)SECOND_znak;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *SECOND_operand){return strncasecmp(가,SECOND_operand,(size_t)-1);}
char *strtok_r(char *Word_SMS,const char *ločilo_VALUE_d8ba4873,char **Naprej_element){if(!Word_SMS)Word_SMS=*Naprej_element;while(*Word_SMS&&strchr(ločilo_VALUE_d8ba4873,*Word_SMS))Word_SMS++;if(!*Word_SMS){*Naprej_element=Word_SMS;return 0;}char *처음=Word_SMS;while(*Word_SMS&&!strchr(ločilo_VALUE_d8ba4873,*Word_SMS))Word_SMS++;if(*Word_SMS)*Word_SMS++=0;*Naprej_element=Word_SMS;return 처음;}
unsigned long strtoul(const char *Word_SMS, char **끝, int BASE_VALUE) {
    const char *VIR=Word_SMS;unsigned long VALUE=0;int Negativno=0,presežek_VALUE=0;
    while(*Word_SMS==' '||(*Word_SMS>=9&&*Word_SMS<=13))Word_SMS++;
    if(*Word_SMS=='-'||*Word_SMS=='+')Negativno=*Word_SMS++=='-';
    if((BASE_VALUE==0||BASE_VALUE==16)&&Word_SMS[0]=='0'&&(Word_SMS[1]=='x'||Word_SMS[1]=='X')&&
       ((Word_SMS[2]>='0'&&Word_SMS[2]<='9')||(Word_SMS[2]>='a'&&Word_SMS[2]<='f')||(Word_SMS[2]>='A'&&Word_SMS[2]<='F'))) {BASE_VALUE=16;Word_SMS+=2;}
    if(!BASE_VALUE)BASE_VALUE=*Word_SMS=='0'?8:10;
    if(BASE_VALUE<2||BASE_VALUE>36){if(끝)*끝=(char*)VIR;return 0;}
    const char *처음=Word_SMS;
    for(;;Word_SMS++) {
        unsigned znak_VALUE=(unsigned char)*Word_SMS;
        unsigned 수=znak_VALUE>='0'&&znak_VALUE<='9'?znak_VALUE-'0':znak_VALUE>='a'&&znak_VALUE<='z'?znak_VALUE-'a'+10:znak_VALUE>='A'&&znak_VALUE<='Z'?znak_VALUE-'A'+10:36;
        if(수>=(unsigned)BASE_VALUE)break;
        if(VALUE>(~0ul-수)/(unsigned)BASE_VALUE)presežek_VALUE=1;
        if(!presežek_VALUE)VALUE=VALUE*(unsigned)BASE_VALUE+수;
    }
    if(끝)*끝=(char*)(Word_SMS==처음?VIR:Word_SMS);
    return presežek_VALUE?~0ul:Negativno?0ul-VALUE:VALUE;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int seme_stanje;
void oddaljen_povzetek(const void *podatki, size_t dolžina, unsigned char REZULTAT[32]) {
    br_sha256_context Kontekst;
    br_sha256_init(&Kontekst); br_sha256_update(&Kontekst, podatki, dolžina); br_sha256_out(&Kontekst, REZULTAT);
    memset(&Kontekst, 0, sizeof(Kontekst));
}
#define 난수저장기(Položaj) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(Položaj)))
int 원격난수(unsigned char *cilj_VALUE,unsigned dolžina){
    if(!seme_stanje){volatile unsigned char *podatki=(void*)0x01ff0000ul;const char *oznaka_VALUE_7e8f90bd="JKRENRG1";unsigned razlika=0;
        for(unsigned 순번=0;순번<8;순번++)razlika|=podatki[순번]^(unsigned char)oznaka_VALUE_7e8f90bd[순번];
        if(!razlika){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=podatki[8+순번];for(unsigned 순번=0;순번<40;순번++)podatki[순번]=0;seme_stanje=2;}
        else {seme_stanje=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(seme_stanje==2){while(dolžina){unsigned char Naprej_element[32],Vnos[33];memcpy(Vnos,모의씨앗,32);Vnos[32]=0;oddaljen_povzetek(Vnos,33,Naprej_element);
        Vnos[32]=1;oddaljen_povzetek(Vnos,33,모의씨앗);memset(Vnos,0,33);
        unsigned 수=dolžina<32?dolžina:32;memcpy(cilj_VALUE,Naprej_element,수);memset(Naprej_element,0,32);cilj_VALUE+=수;dolžina-=수;}return 0;}
    uintptr_t Meja=보드밀리초()+1000;
    while(dolžina){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>Meja)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t VALUE=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&dolžina;순번++,dolžina--){*cilj_VALUE++=VALUE&255;VALUE>>=8;}}
    return 0;
}
