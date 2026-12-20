/* stvaran_podaci Zaslon 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 IZVOR/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t Okomito_položaj){
    return 화소들&&가로<화면너비&&Okomito_položaj<화면높이?화소들[Okomito_položaj*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t Okomito_položaj,uintptr_t boja){
    if(화소들&&가로<화면너비&&Okomito_položaj<화면높이)화소들[Okomito_položaj*화면줄낱말수+가로]=(uint32_t)boja;
}
void pano_Pripremi_crtež(volatile uint32_t *podaci,unsigned 폭,unsigned duljina,unsigned prored_VALUE){
    화소들=podaci;화면너비=폭;화면높이=duljina;화면줄낱말수=prored_VALUE/4;자바그림준비((int)폭,(int)duljina);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t pano_crtež_COUNT(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned Okomito_položaj){return (uint32_t)보드표시화소읽기(가로,Okomito_položaj);}
int 보드그림범위(int *가로,int *Okomito_položaj,int *폭,int *duljina){
    if(!자바그림범위(*가로,*Okomito_položaj,*폭,*duljina))return 0;
    *가로=자바그림범위값(0);*Okomito_položaj=자바그림범위값(1);*폭=자바그림범위값(2);*duljina=자바그림범위값(3);return 1;
}
int pano_START_crtež(int 가로,int Okomito_položaj,int 폭,int duljina){return 자바그림시작(가로,Okomito_položaj,폭,duljina);}
void pano_Završi_crtež(void){자바그림마침();}
uintptr_t pano_slikovni_element(uintptr_t 가로,uintptr_t Okomito_položaj,uintptr_t boja){return (unsigned)자바그림화소((int)가로,(int)Okomito_položaj,(int)boja);}
void pano_pravokutnik_ispuna(int 가로,int Okomito_položaj,int 폭,int duljina,uint32_t boja){자바사각그림(가로,Okomito_položaj,폭,duljina,(int)boja);}
void pano_pokazivač(int 가로,int Okomito_položaj,unsigned oblik_VALUE_f1cd655a){자바포인터(가로,Okomito_položaj,(int)oblik_VALUE_f1cd655a);}

extern __typeof__(pano_slikovni_element) board_pixel __attribute__((alias("pano_slikovni_element")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
