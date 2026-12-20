/* വാസ്തവമായ_ഡാറ്റാ 화면 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ഉറവിടം/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t ലംബം_പദവി){
    return 화소들&&가로<화면너비&&ലംബം_പദവി<화면높이?화소들[ലംബം_പദവി*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t ലംബം_പദവി,uintptr_t നിറം){
    if(화소들&&가로<화면너비&&ലംബം_പദവി<화면높이)화소들[ലംബം_പദവി*화면줄낱말수+가로]=(uint32_t)നിറം;
}
void ബോർഡ്_തയ്യാറാക്കുക_ഡ്രോയിംഗ്(volatile uint32_t *ഡാറ്റാ,unsigned 폭,unsigned ദൈര്_ഘ്യം_മൂല്യം,unsigned ലീഡിംഗ്_മൂല്യം){
    화소들=ഡാറ്റാ;화면너비=폭;화면높이=ദൈര്_ഘ്യം_മൂല്യം;화면줄낱말수=ലീഡിംഗ്_മൂല്യം/4;자바그림준비((int)폭,(int)ദൈര്_ഘ്യം_മൂല്യം);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned ലംബം_പദവി){return (uint32_t)보드표시화소읽기(가로,ലംബം_പദവി);}
int 보드그림범위(int *가로,int *ലംബം_പദവി,int *폭,int *ദൈര്_ഘ്യം_മൂല്യം){
    if(!자바그림범위(*가로,*ലംബം_പദവി,*폭,*ദൈര്_ഘ്യം_മൂല്യം))return 0;
    *가로=자바그림범위값(0);*ലംബം_പദവി=자바그림범위값(1);*폭=자바그림범위값(2);*ദൈര്_ഘ്യം_മൂല്യം=자바그림범위값(3);return 1;
}
int ബോർഡ്_ആരംഭം_ഡ്രോയിംഗ്(int 가로,int ലംബം_പദവി,int 폭,int ദൈര്_ഘ്യം_മൂല്യം){return 자바그림시작(가로,ലംബം_പദവി,폭,ദൈര്_ഘ്യം_മൂല്യം);}
void ബോർഡ്_പൂർത്തിയാക്കുക_ഡ്രോയിംഗ്(void){자바그림마침();}
uintptr_t ബോർഡ്_പെല്(uintptr_t 가로,uintptr_t ലംബം_പദവി,uintptr_t നിറം){return (unsigned)자바그림화소((int)가로,(int)ലംബം_പദവി,(int)നിറം);}
void 보드사각그림(int 가로,int ലംബം_പദവി,int 폭,int ദൈര്_ഘ്യം_മൂല്യം,uint32_t നിറം){자바사각그림(가로,ലംബം_പദവി,폭,ദൈര്_ഘ്യം_മൂല്യം,(int)നിറം);}
void ബോർഡ്_പോയിന്_റര്(int 가로,int ലംബം_പദവി,unsigned ആകാരം_മൂല്യം){자바포인터(가로,ലംബം_പദവി,(int)ആകാരം_മൂല്യം);}

extern __typeof__(ബോർഡ്_പെല്) board_pixel __attribute__((alias("ബോർഡ്_പെല്")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
