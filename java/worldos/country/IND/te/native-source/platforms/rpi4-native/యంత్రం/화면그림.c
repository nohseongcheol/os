/* వాస్తవ_డేటా తెర 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 వనరు/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t నిలువు_స్థాయి){
    return 화소들&&가로<화면너비&&నిలువు_స్థాయి<화면높이?화소들[నిలువు_స్థాయి*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t నిలువు_స్థాయి,uintptr_t రంగు){
    if(화소들&&가로<화면너비&&నిలువు_స్థాయి<화면높이)화소들[నిలువు_స్థాయి*화면줄낱말수+가로]=(uint32_t)రంగు;
}
void బోర్డు_సిద్ధం_చేయు_రేఖాచిత్రణ(volatile uint32_t *డేటా,unsigned 폭,unsigned పొడవు_మూల్యం,unsigned లీడింగ్_మూల్యం){
    화소들=డేటా;화면너비=폭;화면높이=పొడవు_మూల్యం;화면줄낱말수=లీడింగ్_మూల్యం/4;자바그림준비((int)폭,(int)పొడవు_మూల్యం);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned నిలువు_స్థాయి){return (uint32_t)보드표시화소읽기(가로,నిలువు_స్థాయి);}
int 보드그림범위(int *가로,int *నిలువు_స్థాయి,int *폭,int *పొడవు_మూల్యం){
    if(!자바그림범위(*가로,*నిలువు_స్థాయి,*폭,*పొడవు_మూల్యం))return 0;
    *가로=자바그림범위값(0);*నిలువు_స్థాయి=자바그림범위값(1);*폭=자바그림범위값(2);*పొడవు_మూల్యం=자바그림범위값(3);return 1;
}
int బోర్డు_ప్రారంభం_రేఖాచిత్రణ(int 가로,int నిలువు_స్థాయి,int 폭,int పొడవు_మూల్యం){return 자바그림시작(가로,నిలువు_స్థాయి,폭,పొడవు_మూల్యం);}
void బోర్డు_ముగింపు_రేఖాచిత్రణ(void){자바그림마침();}
uintptr_t బోర్డు_పెల్(uintptr_t 가로,uintptr_t నిలువు_స్థాయి,uintptr_t రంగు){return (unsigned)자바그림화소((int)가로,(int)నిలువు_స్థాయి,(int)రంగు);}
void 보드사각그림(int 가로,int నిలువు_స్థాయి,int 폭,int పొడవు_మూల్యం,uint32_t రంగు){자바사각그림(가로,నిలువు_స్థాయి,폭,పొడవు_మూల్యం,(int)రంగు);}
void బోర్డు_పాయింటర్(int 가로,int నిలువు_స్థాయి,unsigned ఆకృతి_మూల్యం_f1cd655a){자바포인터(가로,నిలువు_స్థాయి,(int)ఆకృతి_మూల్యం_f1cd655a);}

extern __typeof__(బోర్డు_పెల్) board_pixel __attribute__((alias("బోర్డు_పెల్")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
