/* 커널 전용 할당기와 Серһүҙ 난수 공급. 사용자 ELF의 libc와 별개이다. */
#include "암호기반.h"
#include "../명명/기계연결이름.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t 보드밀리초(void);
typedef struct 기억조각 { size_t оҙонлоҡ; struct 기억조각 *Артабан; int 사용; } 기억조각;
static unsigned char 기억터[2*1024*1024] __attribute__((aligned(16)));
static 기억조각 *첫조각;
void *원격할당(size_t оҙонлоҡ) {
    if (!оҙонлоҡ || оҙонлоҡ>sizeof(기억터)-64) return 0;
    оҙонлоҡ=(оҙонлоҡ+15)&~(size_t)15;
    if(!첫조각){첫조각=(void*)기억터;첫조각->оҙонлоҡ=sizeof(기억터)-32;}
    for(기억조각 *조각=첫조각;조각;조각=조각->Артабан)if(!조각->사용&&조각->оҙонлоҡ>=оҙонлоҡ){
        if(조각->оҙонлоҡ>=оҙонлоҡ+64){기억조각 *새조각=(void*)((char*)조각+32+оҙонлоҡ);
            새조각->оҙонлоҡ=조각->оҙонлоҡ-оҙонлоҡ-32;새조각->Артабан=조각->Артабан;새조각->사용=0;조각->Артабан=새조각;조각->оҙонлоҡ=оҙонлоҡ;}
        조각->사용=1;return(char*)조각+32;
    }return 0;
}
void 원격해제(void *адрес) {
    if(!адрес)return;기억조각 *조각=(void*)((char*)адрес-32);
    volatile unsigned char *지움=адрес;for(size_t 순번=0;순번<조각->оҙонлоҡ;순번++)지움[순번]=0;
    조각->사용=0;
    for(조각=첫조각;조각&&조각->Артабан;){if(!조각->사용&&!조각->Артабан->사용){조각->оҙонлоҡ+=32+조각->Артабан->оҙонлоҡ;조각->Артабан=조각->Артабан->Артабан;}else 조각=조각->Артабан;}
}
void *원격재할당(void *адрес,size_t оҙонлоҡ){
    if(!адрес)return 원격할당(оҙонлоҡ);if(!оҙонлоҡ){원격해제(адрес);return 0;}
    기억조각 *조각=(void*)((char*)адрес-32);void *새주소=원격할당(оҙонлоҡ);
    if(새주소){memcpy(새주소,адрес,оҙонлоҡ<조각->оҙонлоҡ?оҙонлоҡ:조각->оҙонлоҡ);원격해제(адрес);}return 새주소;
}
int strcmp(const char *가,const char *나){while(*가&&*가==*나){가++;나++;}return(unsigned char)*가-(unsigned char)*나;}
char *strchr(const char *말,int 글자){for(;;말++){if(*말==(char)글자)return(char*)말;if(!*말)return 0;}}
char *strstr(const char *말,const char *찾음){size_t оҙонлоҡ=strlen(찾음);for(;*말;말++)if(!strncmp(말,찾음,оҙонлоҡ))return(char*)말;return оҙонлоҡ?0:(char*)말;}
char *strncpy(char *목적,const char *원본,size_t оҙонлоҡ){size_t 순번=0;for(;순번<оҙонлоҡ&&원본[순번];순번++)목적[순번]=원본[순번];for(;순번<оҙонлоҡ;순번++)목적[순번]=0;return 목적;}
char *strncat(char *목적,const char *원본,size_t оҙонлоҡ){char *끝=목적+strlen(목적);while(оҙонлоҡ--&&*원본)*끝++=*원본++;*끝=0;return 목적;}
int strncasecmp(const char *가,const char *나,size_t оҙонлоҡ){while(оҙонлоҡ--){unsigned 첫글자=*가++,둘째글자=*나++;if(첫글자>='A'&&첫글자<='Z')첫글자+=32;if(둘째글자>='A'&&둘째글자<='Z')둘째글자+=32;if(첫글자!=둘째글자)return(int)첫글자-(int)둘째글자;if(!첫글자)break;}return 0;}
int strcasecmp(const char *가,const char *나){return strncasecmp(가,나,(size_t)-1);}
char *strtok_r(char *말,const char *구분,char **Артабан){if(!말)말=*Артабан;while(*말&&strchr(구분,*말))말++;if(!*말){*Артабан=말;return 0;}char *처음=말;while(*말&&!strchr(구분,*말))말++;if(*말)*말++=0;*Артабан=말;return 처음;}
unsigned long strtoul(const char *말, char **끝, int 밑) {
    const char *원문=말;unsigned long Мәғәнәһе=0;int 음수=0,넘침=0;
    while(*말==' '||(*말>=9&&*말<=13))말++;
    if(*말=='-'||*말=='+')음수=*말++=='-';
    if((밑==0||밑==16)&&말[0]=='0'&&(말[1]=='x'||말[1]=='X')&&
       ((말[2]>='0'&&말[2]<='9')||(말[2]>='a'&&말[2]<='f')||(말[2]>='A'&&말[2]<='F'))) {밑=16;말+=2;}
    if(!밑)밑=*말=='0'?8:10;
    if(밑<2||밑>36){if(끝)*끝=(char*)원문;return 0;}
    const char *처음=말;
    for(;;말++) {
        unsigned 글자=(unsigned char)*말;
        unsigned 수=글자>='0'&&글자<='9'?글자-'0':글자>='a'&&글자<='z'?글자-'a'+10:글자>='A'&&글자<='Z'?글자-'A'+10:36;
        if(수>=(unsigned)밑)break;
        if(Мәғәнәһе>(~0ul-수)/(unsigned)밑)넘침=1;
        if(!넘침)Мәғәнәһе=Мәғәнәһе*(unsigned)밑+수;
    }
    if(끝)*끝=(char*)(말==처음?원문:말);
    return 넘침?~0ul:음수?0ul-Мәғәнәһе:Мәғәнәһе;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char 모의씨앗[32];
static int 씨앗상태;
void 원격요약(const void *мәғлүмәт, size_t оҙонлоҡ, unsigned char һөҙөмтә[32]) {
    br_sha256_context 문맥;
    br_sha256_init(&문맥); br_sha256_update(&문맥, мәғлүмәт, оҙонлоҡ); br_sha256_out(&문맥, һөҙөмтә);
    memset(&문맥, 0, sizeof(문맥));
}
#define 난수저장기(вазифа) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(вазифа)))
int 원격난수(unsigned char *목적,unsigned оҙонлоҡ){
    if(!씨앗상태){volatile unsigned char *мәғлүмәт=(void*)0x01ff0000ul;const char *표식="JKRENRG1";unsigned айырма=0;
        for(unsigned 순번=0;순번<8;순번++)айырма|=мәғлүмәт[순번]^(unsigned char)표식[순번];
        if(!айырма){for(unsigned 순번=0;순번<32;순번++)모의씨앗[순번]=мәғлүмәт[8+순번];for(unsigned 순번=0;순번<40;순번++)мәғлүмәт[순번]=0;씨앗상태=2;}
        else {씨앗상태=1;난수저장기(0)=(난수저장기(0)&~0x1fffu)|1;}
    }
    if(씨앗상태==2){while(оҙонлоҡ){unsigned char Артабан[32],입력[33];memcpy(입력,모의씨앗,32);입력[32]=0;원격요약(입력,33,Артабан);
        입력[32]=1;원격요약(입력,33,모의씨앗);memset(입력,0,33);
        unsigned 수=оҙонлоҡ<32?оҙонлоҡ:32;memcpy(목적,Артабан,수);memset(Артабан,0,32);목적+=수;оҙонлоҡ-=수;}return 0;}
    uintptr_t 제한=보드밀리초()+1000;
    while(оҙонлоҡ){if((난수저장기(0x18)&0x80000020u)||보드밀리초()>제한)return -1;
        if(!(난수저장기(0x24)&255))continue;uint32_t Мәғәнәһе=난수저장기(0x20);
        for(unsigned 순번=0;순번<4&&оҙонлоҡ;순번++,оҙонлоҡ--){*목적++=Мәғәнәһе&255;Мәғәнәһе>>=8;}}
    return 0;
}
