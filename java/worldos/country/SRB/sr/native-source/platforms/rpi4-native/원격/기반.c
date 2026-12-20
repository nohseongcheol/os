/* 커널 전용 할당기와 Лозинка 난수 공급. Корисник ELF의 libc와 별개이다. */
#include "암호기반.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct 기억조각 { size_t дужина; struct 기억조각 *Даље; int 사용; } 기억조각;
static unsigned char 기억터[2*1024*1024] __attribute__((aligned(16)));
static 기억조각 *첫조각;
void *원격할당(size_t дужина) {
    if (!дужина || дужина>sizeof(기억터)-64) return 0;
    дужина=(дужина+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)기억터;첫조각->дужина=sizeof(기억터)-32;}
    for(기억조각 *조각=첫조각;조각;조각=조각->Даље)if(!조각->사용&&조각->дужина>=дужина){
        if(조각->дужина>=дужина+64){기억조각 *새조각=(void*)((char*)조각+32+дужина);
            새조각->дужина=조각->дужина-дужина-32;새조각->Даље=조각->Даље;새조각->사용=0;조각->Даље=새조각;조각->дужина=дужина;}
        조각->사용=1;return(char*)조각+32;
    }return 0;
}
void 원격해제(void *Адреса) {
    if(!Адреса)return;기억조각 *조각=(void*)((char*)Адреса-32);
    volatile unsigned char *지움=Адреса;for(size_t 순번=0;순번<조각->дужина;순번++)지움[순번]=0;
    조각->사용=0;
    for(조각=첫조각;조각&&조각->Даље;){if(!조각->사용&&!조각->Даље->사용){조각->дужина+=32+조각->Даље->дужина;조각->Даље=조각->Даље->Даље;}else 조각=조각->Даље;}
}
void *원격재할당(void *Адреса,size_t дужина){
    if(!Адреса)return 원격할당(дужина);if(!дужина){원격해제(Адреса);return 0;}
    기억조각 *조각=(void*)((char*)Адреса-32);void *새주소=원격할당(дужина);
    if(새주소){memcpy(새주소,Адреса,дужина<조각->дужина?дужина:조각->дужина);원격해제(Адреса);}return 새주소;
}
int strcmp(const char *가,const char *나){while(*가&&*가==*나){가++;나++;}return(unsigned char)*가-(unsigned char)*나;}
char *strchr(const char *말,int Знак){for(;;말++){if(*말==(char)Знак)return(char*)말;if(!*말)return 0;}}
char *strstr(const char *말,const char *찾음){size_t дужина=strlen(찾음);for(;*말;말++)if(!strncmp(말,찾음,дужина))return(char*)말;return дужина?0:(char*)말;}
char *strncpy(char *목적,const char *원본,size_t дужина){size_t 순번=0;for(;순번<дужина&&원본[순번];순번++)목적[순번]=원본[순번];for(;순번<дужина;순번++)목적[순번]=0;return 목적;}
char *strncat(char *목적,const char *원본,size_t дужина){char *끝=목적+strlen(목적);while(дужина--&&*원본)*끝++=*원본++;*끝=0;return 목적;}
int strncasecmp(const char *가,const char *나,size_t дужина){while(дужина--){unsigned 첫글자=*가++,둘째글자=*나++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(둘째글자>='A'&&둘째글자<='Z')둘째글자+=32;if(첫글자!=둘째글자)return(int)첫글자-(int)둘째글자;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *나){return strncasecmp(가,나,(size_t)-1);}
char *strtok_r(char *말,const char *구분,char **Даље){if(!말)말=*Даље;while(*말&&strchr(구분,*말))말++;if(!*말){*Даље=말;return 0;}char *처음=말;while(*말&&!strchr(구분,*말))말++;if(*말)*말++=0;*Даље=말;return 처음;}
unsigned long strtoul(const char *말, char **끝, int 밑) {
    const char *ИЗВОР=말;unsigned long Вредност=0;int Негативно=0,넘침=0;
    while(*말==' '||(*말>=9&&*말<=13))말++;
    if(*말=='-'||*말=='+')Негативно=*말++=='-';
    if((밑==0||밑==16)&&말[0]=='0'&&(말[1]=='x'||말[1]=='X')&&
       ((말[2]>='0'&&말[2]<='9')||(말[2]>='a'&&말[2]<='f')||(말[2]>='A'&&말[2]<='F'))) {밑=16;말+=2;}
    if(!밑)밑=*말=='0'?8:10;
    if(밑<2||밑>36){if(끝)*끝=(char*)ИЗВОР;return 0;}
    const char *처음=말;
    for(;;말++) {
        unsigned Знак=(unsigned char)*말;
        unsigned број=Знак>='0'&&Знак<='9'?Знак-'0':Знак>='a'&&Знак<='z'?Знак-'a'+10:Знак>='A'&&Знак<='Z'?Знак-'A'+10:36;
        if(број>=(unsigned)밑)break;
        if(Вредност>(~0ul-број)/(unsigned)밑)넘침=1;
        if(!넘침)Вредност=Вредност*(unsigned)밑+број;
    }
    if(끝)*끝=(char*)(말==처음?ИЗВОР:말);
    return 넘침?~0ul:Негативно?0ul-Вредност:Вредност;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int 씨앗상태;
void 원격요약(const void *податак, size_t дужина, unsigned char ИСХОД[32]) {
    br_sha256_context 문맥;
    br_sha256_init(&문맥); br_sha256_update(&문맥, податак, дужина); br_sha256_out(&문맥, ИСХОД);
    memset(&문맥, 0, sizeof(문맥));
}
#define 난수저장기(Положај) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(Положај)))
int 원격난수(unsigned char *목적,unsigned дужина){
    if(!씨앗상태){volatile unsigned char *податак=(void*)0x01ff0000ul;const char *표식="JKRENRG1";unsigned 차이=0;
        for(unsigned 순번=0;순번<8;순번++)차이|=податак[순번]^(unsigned char)표식[순번];
        if(!차이){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=податак[8+순번];for(unsigned 순번=0;순번<40;순번++)податак[순번]=0;씨앗상태=2;}
        else {씨앗상태=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(씨앗상태==2){while(дужина){unsigned char Даље[32],Унос[33];memcpy(Унос,모의씨앗,32);Унос[32]=0;원격요약(Унос,33,Даље);
        Унос[32]=1;원격요약(Унос,33,모의씨앗);memset(Унос,0,33);
        unsigned број=дужина<32?дужина:32;memcpy(목적,Даље,број);memset(Даље,0,32);목적+=број;дужина-=број;}return 0;}
    uintptr_t 제한=보드밀리초()+1000;
    while(дужина){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>제한)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t Вредност=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&дужина;순번++,дужина--){*목적++=Вредност&255;Вредност>>=8;}}
    return 0;
}
