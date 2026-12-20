/* актуалдуу_берилмелер экран 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 Булак/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t 세로){
    return 화소들&&가로<화면너비&&세로<화면높이?화소들[세로*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t 세로,uintptr_t түс){
    if(화소들&&가로<화면너비&&세로<화면높이)화소들[세로*화면줄낱말수+가로]=(uint32_t)түс;
}
void 보드그림준비(volatile uint32_t *берилмелер,unsigned 폭,unsigned узундук_маани,unsigned сап_аралыгы_маани){
    화소들=берилмелер;화면너비=폭;화면높이=узундук_маани;화면줄낱말수=сап_аралыгы_маани/4;자바그림준비((int)폭,(int)узундук_маани);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned 세로){return (uint32_t)보드표시화소읽기(가로,세로);}
int 보드그림범위(int *가로,int *세로,int *폭,int *узундук_маани){
    if(!자바그림범위(*가로,*세로,*폭,*узундук_маани))return 0;
    *가로=자바그림범위값(0);*세로=자바그림범위값(1);*폭=자바그림범위값(2);*узундук_маани=자바그림범위값(3);return 1;
}
int 보드그림시작(int 가로,int 세로,int 폭,int узундук_маани){return 자바그림시작(가로,세로,폭,узундук_маани);}
void 보드그림마침(void){자바그림마침();}
uintptr_t 보드화소(uintptr_t 가로,uintptr_t 세로,uintptr_t түс){return (unsigned)자바그림화소((int)가로,(int)세로,(int)түс);}
void 보드사각그림(int 가로,int 세로,int 폭,int узундук_маани,uint32_t түс){자바사각그림(가로,세로,폭,узундук_маани,(int)түс);}
void 보드포인터(int 가로,int 세로,unsigned форма_маани){자바포인터(가로,세로,(int)форма_маани);}

extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
extern __typeof__(보드화소) board_pixel __attribute__((alias("보드화소")));
