/* 커널 전용 할당기와 Ger_tremen 난수 공급. Arveriad ELF의 libc와 별개이다. */
#include "암호기반.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct 기억조각 { size_t hed; struct 기억조각 *War_lerc_h; int 사용; } 기억조각;
static unsigned char 기억터[2*1024*1024] __attribute__((aligned(16)));
static 기억조각 *첫조각;
void *원격할당(size_t hed) {
    if (!hed || hed>sizeof(기억터)-64) return 0;
    hed=(hed+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)기억터;첫조각->hed=sizeof(기억터)-32;}
    for(기억조각 *조각=첫조각;조각;조각=조각->War_lerc_h)if(!조각->사용&&조각->hed>=hed){
        if(조각->hed>=hed+64){기억조각 *새조각=(void*)((char*)조각+32+hed);
            새조각->hed=조각->hed-hed-32;새조각->War_lerc_h=조각->War_lerc_h;새조각->사용=0;조각->War_lerc_h=새조각;조각->hed=hed;}
        조각->사용=1;return(char*)조각+32;
    }return 0;
}
void 원격해제(void *Chomlec_h) {
    if(!Chomlec_h)return;기억조각 *조각=(void*)((char*)Chomlec_h-32);
    volatile unsigned char *지움=Chomlec_h;for(size_t 순번=0;순번<조각->hed;순번++)지움[순번]=0;
    조각->사용=0;
    for(조각=첫조각;조각&&조각->War_lerc_h;){if(!조각->사용&&!조각->War_lerc_h->사용){조각->hed+=32+조각->War_lerc_h->hed;조각->War_lerc_h=조각->War_lerc_h->War_lerc_h;}else 조각=조각->War_lerc_h;}
}
void *원격재할당(void *Chomlec_h,size_t hed){
    if(!Chomlec_h)return 원격할당(hed);if(!hed){원격해제(Chomlec_h);return 0;}
    기억조각 *조각=(void*)((char*)Chomlec_h-32);void *새주소=원격할당(hed);
    if(새주소){memcpy(새주소,Chomlec_h,hed<조각->hed?hed:조각->hed);원격해제(Chomlec_h);}return 새주소;
}
int strcmp(const char *가,const char *나){while(*가&&*가==*나){가++;나++;}return(unsigned char)*가-(unsigned char)*나;}
char *strchr(const char *말,int Arouezennoù){for(;;말++){if(*말==(char)Arouezennoù)return(char*)말;if(!*말)return 0;}}
char *strstr(const char *말,const char *찾음){size_t hed=strlen(찾음);for(;*말;말++)if(!strncmp(말,찾음,hed))return(char*)말;return hed?0:(char*)말;}
char *strncpy(char *목적,const char *원본,size_t hed){size_t 순번=0;for(;순번<hed&&원본[순번];순번++)목적[순번]=원본[순번];for(;순번<hed;순번++)목적[순번]=0;return 목적;}
char *strncat(char *목적,const char *원본,size_t hed){char *끝=목적+strlen(목적);while(hed--&&*원본)*끝++=*원본++;*끝=0;return 목적;}
int strncasecmp(const char *가,const char *나,size_t hed){while(hed--){unsigned 첫글자=*가++,둘째글자=*나++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(둘째글자>='A'&&둘째글자<='Z')둘째글자+=32;if(첫글자!=둘째글자)return(int)첫글자-(int)둘째글자;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *나){return strncasecmp(가,나,(size_t)-1);}
char *strtok_r(char *말,const char *구분,char **War_lerc_h){if(!말)말=*War_lerc_h;while(*말&&strchr(구분,*말))말++;if(!*말){*War_lerc_h=말;return 0;}char *처음=말;while(*말&&!strchr(구분,*말))말++;if(*말)*말++=0;*War_lerc_h=말;return 처음;}
unsigned long strtoul(const char *말, char **끝, int 밑) {
    const char *Tarzh=말;unsigned long Talvoud=0;int Leiel=0,넘침=0;
    while(*말==' '||(*말>=9&&*말<=13))말++;
    if(*말=='-'||*말=='+')Leiel=*말++=='-';
    if((밑==0||밑==16)&&말[0]=='0'&&(말[1]=='x'||말[1]=='X')&&
       ((말[2]>='0'&&말[2]<='9')||(말[2]>='a'&&말[2]<='f')||(말[2]>='A'&&말[2]<='F'))) {밑=16;말+=2;}
    if(!밑)밑=*말=='0'?8:10;
    if(밑<2||밑>36){if(끝)*끝=(char*)Tarzh;return 0;}
    const char *처음=말;
    for(;;말++) {
        unsigned Arouezennoù=(unsigned char)*말;
        unsigned niver=Arouezennoù>='0'&&Arouezennoù<='9'?Arouezennoù-'0':Arouezennoù>='a'&&Arouezennoù<='z'?Arouezennoù-'a'+10:Arouezennoù>='A'&&Arouezennoù<='Z'?Arouezennoù-'A'+10:36;
        if(niver>=(unsigned)밑)break;
        if(Talvoud>(~0ul-niver)/(unsigned)밑)넘침=1;
        if(!넘침)Talvoud=Talvoud*(unsigned)밑+niver;
    }
    if(끝)*끝=(char*)(말==처음?Tarzh:말);
    return 넘침?~0ul:Leiel?0ul-Talvoud:Talvoud;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int 씨앗상태;
void 원격요약(const void *자료, size_t hed, unsigned char disoc_h[32]) {
    br_sha256_context Kemperzh;
    br_sha256_init(&Kemperzh); br_sha256_update(&Kemperzh, 자료, hed); br_sha256_out(&Kemperzh, disoc_h);
    memset(&Kemperzh, 0, sizeof(Kemperzh));
}
#define 난수저장기(Lec_hiadur) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(Lec_hiadur)))
int 원격난수(unsigned char *목적,unsigned hed){
    if(!씨앗상태){volatile unsigned char *자료=(void*)0x01ff0000ul;const char *표식="JKRENRG1";unsigned 차이=0;
        for(unsigned 순번=0;순번<8;순번++)차이|=자료[순번]^(unsigned char)표식[순번];
        if(!차이){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=자료[8+순번];for(unsigned 순번=0;순번<40;순번++)자료[순번]=0;씨앗상태=2;}
        else {씨앗상태=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(씨앗상태==2){while(hed){unsigned char War_lerc_h[32],Enankañ[33];memcpy(Enankañ,모의씨앗,32);Enankañ[32]=0;원격요약(Enankañ,33,War_lerc_h);
        Enankañ[32]=1;원격요약(Enankañ,33,모의씨앗);memset(Enankañ,0,33);
        unsigned niver=hed<32?hed:32;memcpy(목적,War_lerc_h,niver);memset(War_lerc_h,0,32);목적+=niver;hed-=niver;}return 0;}
    uintptr_t 제한=보드밀리초()+1000;
    while(hed){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>제한)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t Talvoud=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&hed;순번++,hed--){*목적++=Talvoud&255;Talvoud>>=8;}}
    return 0;
}
