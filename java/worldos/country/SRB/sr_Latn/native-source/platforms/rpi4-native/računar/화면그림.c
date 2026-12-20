/* stvarni_podaci Ekran 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 izvor/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t vertikala_pozicija){
    return 화소들&&가로<화면너비&&vertikala_pozicija<화면높이?화소들[vertikala_pozicija*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t vertikala_pozicija,uintptr_t Boja){
    if(화소들&&가로<화면너비&&vertikala_pozicija<화면높이)화소들[vertikala_pozicija*화면줄낱말수+가로]=(uint32_t)Boja;
}
void Tabla_Pripremi_crtež(volatile uint32_t *podaci,unsigned 폭,unsigned 길이,unsigned prored_VALUE){
    화소들=podaci;화면너비=폭;화면높이=길이;화면줄낱말수=prored_VALUE/4;자바그림준비((int)폭,(int)길이);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t Tabla_crtež_COUNT(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned vertikala_pozicija){return (uint32_t)보드표시화소읽기(가로,vertikala_pozicija);}
int 보드그림범위(int *가로,int *vertikala_pozicija,int *폭,int *길이){
    if(!자바그림범위(*가로,*vertikala_pozicija,*폭,*길이))return 0;
    *가로=자바그림범위값(0);*vertikala_pozicija=자바그림범위값(1);*폭=자바그림범위값(2);*길이=자바그림범위값(3);return 1;
}
int Tabla_START_crtež(int 가로,int vertikala_pozicija,int 폭,int 길이){return 자바그림시작(가로,vertikala_pozicija,폭,길이);}
void Tabla_kraj_crtež(void){자바그림마침();}
uintptr_t Tabla_piksel(uintptr_t 가로,uintptr_t vertikala_pozicija,uintptr_t Boja){return (unsigned)자바그림화소((int)가로,(int)vertikala_pozicija,(int)Boja);}
void 보드사각그림(int 가로,int vertikala_pozicija,int 폭,int 길이,uint32_t Boja){자바사각그림(가로,vertikala_pozicija,폭,길이,(int)Boja);}
void Tabla_pokazivač(int 가로,int vertikala_pozicija,unsigned oblik_VALUE){자바포인터(가로,vertikala_pozicija,(int)oblik_VALUE);}

extern __typeof__(Tabla_piksel) board_pixel __attribute__((alias("Tabla_piksel")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
