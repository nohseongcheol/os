/* tegelik_andmed 화면 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ALLIKAS/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t vertikaal_ametikoht){
    return 화소들&&가로<화면너비&&vertikaal_ametikoht<화면높이?화소들[vertikaal_ametikoht*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t vertikaal_ametikoht,uintptr_t värvus){
    if(화소들&&가로<화면너비&&vertikaal_ametikoht<화면높이)화소들[vertikaal_ametikoht*화면줄낱말수+가로]=(uint32_t)värvus;
}
void Tahvel_Ettevalmistamine_joonis(volatile uint32_t *andmed,unsigned 폭,unsigned pikkus,unsigned reasamm_VALUE){
    화소들=andmed;화면너비=폭;화면높이=pikkus;화면줄낱말수=reasamm_VALUE/4;자바그림준비((int)폭,(int)pikkus);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t Tahvel_joonis_COUNT(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned vertikaal_ametikoht){return (uint32_t)보드표시화소읽기(가로,vertikaal_ametikoht);}
int 보드그림범위(int *가로,int *vertikaal_ametikoht,int *폭,int *pikkus){
    if(!자바그림범위(*가로,*vertikaal_ametikoht,*폭,*pikkus))return 0;
    *가로=자바그림범위값(0);*vertikaal_ametikoht=자바그림범위값(1);*폭=자바그림범위값(2);*pikkus=자바그림범위값(3);return 1;
}
int Tahvel_START_joonis(int 가로,int vertikaal_ametikoht,int 폭,int pikkus){return 자바그림시작(가로,vertikaal_ametikoht,폭,pikkus);}
void Tahvel_lõpp_joonis(void){자바그림마침();}
uintptr_t Tahvel_piksel(uintptr_t 가로,uintptr_t vertikaal_ametikoht,uintptr_t värvus){return (unsigned)자바그림화소((int)가로,(int)vertikaal_ametikoht,(int)värvus);}
void Tahvel_ristkülik_täide(int 가로,int vertikaal_ametikoht,int 폭,int pikkus,uint32_t värvus){자바사각그림(가로,vertikaal_ametikoht,폭,pikkus,(int)värvus);}
void Tahvel_kursor(int 가로,int vertikaal_ametikoht,unsigned kujund_VALUE){자바포인터(가로,vertikaal_ametikoht,(int)kujund_VALUE);}

extern __typeof__(Tahvel_piksel) board_pixel __attribute__((alias("Tahvel_piksel")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
