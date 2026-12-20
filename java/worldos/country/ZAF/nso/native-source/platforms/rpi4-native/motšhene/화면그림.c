/* kgonthe_data Sekirini 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 mohlodi/화면합성.java. */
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
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t 세로,uintptr_t mmala){
    if(화소들&&가로<화면너비&&세로<화면높이)화소들[세로*화면줄낱말수+가로]=(uint32_t)mmala;
}
void 보드그림준비(volatile uint32_t *data,unsigned 폭,unsigned botelele_boleng,unsigned sekgoba_sa_methalo_boleng){
    화소들=data;화면너비=폭;화면높이=botelele_boleng;화면줄낱말수=sekgoba_sa_methalo_boleng/4;자바그림준비((int)폭,(int)botelele_boleng);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned 세로){return (uint32_t)보드표시화소읽기(가로,세로);}
int 보드그림범위(int *가로,int *세로,int *폭,int *botelele_boleng){
    if(!자바그림범위(*가로,*세로,*폭,*botelele_boleng))return 0;
    *가로=자바그림범위값(0);*세로=자바그림범위값(1);*폭=자바그림범위값(2);*botelele_boleng=자바그림범위값(3);return 1;
}
int 보드그림시작(int 가로,int 세로,int 폭,int botelele_boleng){return 자바그림시작(가로,세로,폭,botelele_boleng);}
void 보드그림마침(void){자바그림마침();}
uintptr_t 보드화소(uintptr_t 가로,uintptr_t 세로,uintptr_t mmala){return (unsigned)자바그림화소((int)가로,(int)세로,(int)mmala);}
void 보드사각그림(int 가로,int 세로,int 폭,int botelele_boleng,uint32_t mmala){자바사각그림(가로,세로,폭,botelele_boleng,(int)mmala);}
void 보드포인터(int 가로,int 세로,unsigned sebopego_boleng){자바포인터(가로,세로,(int)sebopego_boleng);}

extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
extern __typeof__(보드화소) board_pixel __attribute__((alias("보드화소")));
