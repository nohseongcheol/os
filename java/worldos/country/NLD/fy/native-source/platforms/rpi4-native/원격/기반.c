/* 커널 전용 할당기와 Wachtwurd 난수 공급. Brûker ELF의 libc와 별개이다. */
#include "암호기반.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct 기억조각 { size_t lingtemaat; struct 기억조각 *다음; int 사용; } 기억조각;
static unsigned char 기억터[2*1024*1024] __attribute__((aligned(16)));
static 기억조각 *첫조각;
void *원격할당(size_t lingtemaat) {
    if (!lingtemaat || lingtemaat>sizeof(기억터)-64) return 0;
    lingtemaat=(lingtemaat+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)기억터;첫조각->lingtemaat=sizeof(기억터)-32;}
    for(기억조각 *조각=첫조각;조각;조각=조각->다음)if(!조각->사용&&조각->lingtemaat>=lingtemaat){
        if(조각->lingtemaat>=lingtemaat+64){기억조각 *새조각=(void*)((char*)조각+32+lingtemaat);
            새조각->lingtemaat=조각->lingtemaat-lingtemaat-32;새조각->다음=조각->다음;새조각->사용=0;조각->다음=새조각;조각->lingtemaat=lingtemaat;}
        조각->사용=1;return(char*)조각+32;
    }return 0;
}
void 원격해제(void *Adres) {
    if(!Adres)return;기억조각 *조각=(void*)((char*)Adres-32);
    volatile unsigned char *지움=Adres;for(size_t 순번=0;순번<조각->lingtemaat;순번++)지움[순번]=0;
    조각->사용=0;
    for(조각=첫조각;조각&&조각->다음;){if(!조각->사용&&!조각->다음->사용){조각->lingtemaat+=32+조각->다음->lingtemaat;조각->다음=조각->다음->다음;}else 조각=조각->다음;}
}
void *원격재할당(void *Adres,size_t lingtemaat){
    if(!Adres)return 원격할당(lingtemaat);if(!lingtemaat){원격해제(Adres);return 0;}
    기억조각 *조각=(void*)((char*)Adres-32);void *새주소=원격할당(lingtemaat);
    if(새주소){memcpy(새주소,Adres,lingtemaat<조각->lingtemaat?lingtemaat:조각->lingtemaat);원격해제(Adres);}return 새주소;
}
int strcmp(const char *가,const char *나){while(*가&&*가==*나){가++;나++;}return(unsigned char)*가-(unsigned char)*나;}
char *strchr(const char *말,int Teken){for(;;말++){if(*말==(char)Teken)return(char*)말;if(!*말)return 0;}}
char *strstr(const char *말,const char *찾음){size_t lingtemaat=strlen(찾음);for(;*말;말++)if(!strncmp(말,찾음,lingtemaat))return(char*)말;return lingtemaat?0:(char*)말;}
char *strncpy(char *목적,const char *원본,size_t lingtemaat){size_t 순번=0;for(;순번<lingtemaat&&원본[순번];순번++)목적[순번]=원본[순번];for(;순번<lingtemaat;순번++)목적[순번]=0;return 목적;}
char *strncat(char *목적,const char *원본,size_t lingtemaat){char *끝=목적+strlen(목적);while(lingtemaat--&&*원본)*끝++=*원본++;*끝=0;return 목적;}
int strncasecmp(const char *가,const char *나,size_t lingtemaat){while(lingtemaat--){unsigned 첫글자=*가++,둘째글자=*나++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(둘째글자>='A'&&둘째글자<='Z')둘째글자+=32;if(첫글자!=둘째글자)return(int)첫글자-(int)둘째글자;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *나){return strncasecmp(가,나,(size_t)-1);}
char *strtok_r(char *말,const char *구분,char **다음){if(!말)말=*다음;while(*말&&strchr(구분,*말))말++;if(!*말){*다음=말;return 0;}char *처음=말;while(*말&&!strchr(구분,*말))말++;if(*말)*말++=0;*다음=말;return 처음;}
unsigned long strtoul(const char *말, char **끝, int 밑) {
    const char *Boarne_koade=말;unsigned long Wearde=0;int Negatyf=0,넘침=0;
    while(*말==' '||(*말>=9&&*말<=13))말++;
    if(*말=='-'||*말=='+')Negatyf=*말++=='-';
    if((밑==0||밑==16)&&말[0]=='0'&&(말[1]=='x'||말[1]=='X')&&
       ((말[2]>='0'&&말[2]<='9')||(말[2]>='a'&&말[2]<='f')||(말[2]>='A'&&말[2]<='F'))) {밑=16;말+=2;}
    if(!밑)밑=*말=='0'?8:10;
    if(밑<2||밑>36){if(끝)*끝=(char*)Boarne_koade;return 0;}
    const char *처음=말;
    for(;;말++) {
        unsigned Teken=(unsigned char)*말;
        unsigned nûmer=Teken>='0'&&Teken<='9'?Teken-'0':Teken>='a'&&Teken<='z'?Teken-'a'+10:Teken>='A'&&Teken<='Z'?Teken-'A'+10:36;
        if(nûmer>=(unsigned)밑)break;
        if(Wearde>(~0ul-nûmer)/(unsigned)밑)넘침=1;
        if(!넘침)Wearde=Wearde*(unsigned)밑+nûmer;
    }
    if(끝)*끝=(char*)(말==처음?Boarne_koade:말);
    return 넘침?~0ul:Negatyf?0ul-Wearde:Wearde;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int 씨앗상태;
void 원격요약(const void *자료, size_t lingtemaat, unsigned char ôfrin[32]) {
    br_sha256_context Kontekst;
    br_sha256_init(&Kontekst); br_sha256_update(&Kontekst, 자료, lingtemaat); br_sha256_out(&Kontekst, ôfrin);
    memset(&Kontekst, 0, sizeof(Kontekst));
}
#define 난수저장기(plak) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(plak)))
int 원격난수(unsigned char *목적,unsigned lingtemaat){
    if(!씨앗상태){volatile unsigned char *자료=(void*)0x01ff0000ul;const char *표식="JKRENRG1";unsigned 차이=0;
        for(unsigned 순번=0;순번<8;순번++)차이|=자료[순번]^(unsigned char)표식[순번];
        if(!차이){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=자료[8+순번];for(unsigned 순번=0;순번<40;순번++)자료[순번]=0;씨앗상태=2;}
        else {씨앗상태=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(씨앗상태==2){while(lingtemaat){unsigned char 다음[32],Ynfier[33];memcpy(Ynfier,모의씨앗,32);Ynfier[32]=0;원격요약(Ynfier,33,다음);
        Ynfier[32]=1;원격요약(Ynfier,33,모의씨앗);memset(Ynfier,0,33);
        unsigned nûmer=lingtemaat<32?lingtemaat:32;memcpy(목적,다음,nûmer);memset(다음,0,32);목적+=nûmer;lingtemaat-=nûmer;}return 0;}
    uintptr_t Limyt=보드밀리초()+1000;
    while(lingtemaat){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>Limyt)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t Wearde=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&lingtemaat;순번++,lingtemaat--){*목적++=Wearde&255;Wearde>>=8;}}
    return 0;
}
