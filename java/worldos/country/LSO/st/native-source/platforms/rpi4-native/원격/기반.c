/* 커널 전용 할당기와 Lentswephetiso 난수 공급. 사용자 ELF의 libc와 별개이다. */
#include "암호기반.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct 기억조각 { size_t Botelele; struct 기억조각 *E_latelang; int 사용; } 기억조각;
static unsigned char 기억터[2*1024*1024] __attribute__((aligned(16)));
static 기억조각 *첫조각;
void *원격할당(size_t Botelele) {
    if (!Botelele || Botelele>sizeof(기억터)-64) return 0;
    Botelele=(Botelele+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)기억터;첫조각->Botelele=sizeof(기억터)-32;}
    for(기억조각 *조각=첫조각;조각;조각=조각->E_latelang)if(!조각->사용&&조각->Botelele>=Botelele){
        if(조각->Botelele>=Botelele+64){기억조각 *새조각=(void*)((char*)조각+32+Botelele);
            새조각->Botelele=조각->Botelele-Botelele-32;새조각->E_latelang=조각->E_latelang;새조각->사용=0;조각->E_latelang=새조각;조각->Botelele=Botelele;}
        조각->사용=1;return(char*)조각+32;
    }return 0;
}
void 원격해제(void *주소) {
    if(!주소)return;기억조각 *조각=(void*)((char*)주소-32);
    volatile unsigned char *지움=주소;for(size_t 순번=0;순번<조각->Botelele;순번++)지움[순번]=0;
    조각->사용=0;
    for(조각=첫조각;조각&&조각->E_latelang;){if(!조각->사용&&!조각->E_latelang->사용){조각->Botelele+=32+조각->E_latelang->Botelele;조각->E_latelang=조각->E_latelang->E_latelang;}else 조각=조각->E_latelang;}
}
void *원격재할당(void *주소,size_t Botelele){
    if(!주소)return 원격할당(Botelele);if(!Botelele){원격해제(주소);return 0;}
    기억조각 *조각=(void*)((char*)주소-32);void *새주소=원격할당(Botelele);
    if(새주소){memcpy(새주소,주소,Botelele<조각->Botelele?Botelele:조각->Botelele);원격해제(주소);}return 새주소;
}
int strcmp(const char *가,const char *나){while(*가&&*가==*나){가++;나++;}return(unsigned char)*가-(unsigned char)*나;}
char *strchr(const char *말,int 글자){for(;;말++){if(*말==(char)글자)return(char*)말;if(!*말)return 0;}}
char *strstr(const char *말,const char *찾음){size_t Botelele=strlen(찾음);for(;*말;말++)if(!strncmp(말,찾음,Botelele))return(char*)말;return Botelele?0:(char*)말;}
char *strncpy(char *목적,const char *원본,size_t Botelele){size_t 순번=0;for(;순번<Botelele&&원본[순번];순번++)목적[순번]=원본[순번];for(;순번<Botelele;순번++)목적[순번]=0;return 목적;}
char *strncat(char *목적,const char *원본,size_t Botelele){char *끝=목적+strlen(목적);while(Botelele--&&*원본)*끝++=*원본++;*끝=0;return 목적;}
int strncasecmp(const char *가,const char *나,size_t Botelele){while(Botelele--){unsigned 첫글자=*가++,둘째글자=*나++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(둘째글자>='A'&&둘째글자<='Z')둘째글자+=32;if(첫글자!=둘째글자)return(int)첫글자-(int)둘째글자;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *나){return strncasecmp(가,나,(size_t)-1);}
char *strtok_r(char *말,const char *구분,char **E_latelang){if(!말)말=*E_latelang;while(*말&&strchr(구분,*말))말++;if(!*말){*E_latelang=말;return 0;}char *처음=말;while(*말&&!strchr(구분,*말))말++;if(*말)*말++=0;*E_latelang=말;return 처음;}
unsigned long strtoul(const char *말, char **끝, int 밑) {
    const char *Khoutu_ya_mohlodi=말;unsigned long Boleng=0;int 음수=0,넘침=0;
    while(*말==' '||(*말>=9&&*말<=13))말++;
    if(*말=='-'||*말=='+')음수=*말++=='-';
    if((밑==0||밑==16)&&말[0]=='0'&&(말[1]=='x'||말[1]=='X')&&
       ((말[2]>='0'&&말[2]<='9')||(말[2]>='a'&&말[2]<='f')||(말[2]>='A'&&말[2]<='F'))) {밑=16;말+=2;}
    if(!밑)밑=*말=='0'?8:10;
    if(밑<2||밑>36){if(끝)*끝=(char*)Khoutu_ya_mohlodi;return 0;}
    const char *처음=말;
    for(;;말++) {
        unsigned 글자=(unsigned char)*말;
        unsigned 수=글자>='0'&&글자<='9'?글자-'0':글자>='a'&&글자<='z'?글자-'a'+10:글자>='A'&&글자<='Z'?글자-'A'+10:36;
        if(수>=(unsigned)밑)break;
        if(Boleng>(~0ul-수)/(unsigned)밑)넘침=1;
        if(!넘침)Boleng=Boleng*(unsigned)밑+수;
    }
    if(끝)*끝=(char*)(말==처음?Khoutu_ya_mohlodi:말);
    return 넘침?~0ul:음수?0ul-Boleng:Boleng;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int 씨앗상태;
void 원격요약(const void *자료, size_t Botelele, unsigned char 결과[32]) {
    br_sha256_context 문맥;
    br_sha256_init(&문맥); br_sha256_update(&문맥, 자료, Botelele); br_sha256_out(&문맥, 결과);
    memset(&문맥, 0, sizeof(문맥));
}
#define 난수저장기(Boemo) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(Boemo)))
int 원격난수(unsigned char *목적,unsigned Botelele){
    if(!씨앗상태){volatile unsigned char *자료=(void*)0x01ff0000ul;const char *표식="JKRENRG1";unsigned 차이=0;
        for(unsigned 순번=0;순번<8;순번++)차이|=자료[순번]^(unsigned char)표식[순번];
        if(!차이){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=자료[8+순번];for(unsigned 순번=0;순번<40;순번++)자료[순번]=0;씨앗상태=2;}
        else {씨앗상태=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(씨앗상태==2){while(Botelele){unsigned char E_latelang[32],Tse_kentsweng[33];memcpy(Tse_kentsweng,모의씨앗,32);Tse_kentsweng[32]=0;원격요약(Tse_kentsweng,33,E_latelang);
        Tse_kentsweng[32]=1;원격요약(Tse_kentsweng,33,모의씨앗);memset(Tse_kentsweng,0,33);
        unsigned 수=Botelele<32?Botelele:32;memcpy(목적,E_latelang,수);memset(E_latelang,0,32);목적+=수;Botelele-=수;}return 0;}
    uintptr_t 제한=보드밀리초()+1000;
    while(Botelele){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>제한)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t Boleng=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&Botelele;순번++,Botelele--){*목적++=Boleng&255;Boleng>>=8;}}
    return 0;
}
