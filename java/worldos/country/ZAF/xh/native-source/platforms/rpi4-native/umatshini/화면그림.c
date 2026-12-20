/* eyona_yenzekileyo_iingcombolo Iskrini 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 UMTHOMBO/화면합성.java. */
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
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t 세로,uintptr_t umbala){
    if(화소들&&가로<화면너비&&세로<화면높이)화소들[세로*화면줄낱말수+가로]=(uint32_t)umbala;
}
void 보드그림준비(volatile uint32_t *iingcombolo,unsigned 폭,unsigned ubude_ixabiso,unsigned isikhokeli_ixabiso){
    화소들=iingcombolo;화면너비=폭;화면높이=ubude_ixabiso;화면줄낱말수=isikhokeli_ixabiso/4;자바그림준비((int)폭,(int)ubude_ixabiso);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned 세로){return (uint32_t)보드표시화소읽기(가로,세로);}
int 보드그림범위(int *가로,int *세로,int *폭,int *ubude_ixabiso){
    if(!자바그림범위(*가로,*세로,*폭,*ubude_ixabiso))return 0;
    *가로=자바그림범위값(0);*세로=자바그림범위값(1);*폭=자바그림범위값(2);*ubude_ixabiso=자바그림범위값(3);return 1;
}
int 보드그림시작(int 가로,int 세로,int 폭,int ubude_ixabiso){return 자바그림시작(가로,세로,폭,ubude_ixabiso);}
void 보드그림마침(void){자바그림마침();}
uintptr_t 보드화소(uintptr_t 가로,uintptr_t 세로,uintptr_t umbala){return (unsigned)자바그림화소((int)가로,(int)세로,(int)umbala);}
void 보드사각그림(int 가로,int 세로,int 폭,int ubude_ixabiso,uint32_t umbala){자바사각그림(가로,세로,폭,ubude_ixabiso,(int)umbala);}
void 보드포인터(int 가로,int 세로,unsigned imilo_ixabiso){자바포인터(가로,세로,(int)imilo_ixabiso);}

extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
extern __typeof__(보드화소) board_pixel __attribute__((alias("보드화소")));
