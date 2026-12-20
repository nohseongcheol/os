/* rzeczywisty_dane ekran 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 plik_źródłowy/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t gałąź_stanowisko){
    return 화소들&&가로<화면너비&&gałąź_stanowisko<화면높이?화소들[gałąź_stanowisko*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t gałąź_stanowisko,uintptr_t barwa){
    if(화소들&&가로<화면너비&&gałąź_stanowisko<화면높이)화소들[gałąź_stanowisko*화면줄낱말수+가로]=(uint32_t)barwa;
}
void Tablica_Przygotuj_rysunek(volatile uint32_t *dane,unsigned 폭,unsigned długość_WARTOŚĆ,unsigned interlinia_WARTOŚĆ){
    화소들=dane;화면너비=폭;화면높이=długość_WARTOŚĆ;화면줄낱말수=interlinia_WARTOŚĆ/4;자바그림준비((int)폭,(int)długość_WARTOŚĆ);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t Tablica_rysunek_ILE_LICZB(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned gałąź_stanowisko){return (uint32_t)보드표시화소읽기(가로,gałąź_stanowisko);}
int 보드그림범위(int *가로,int *gałąź_stanowisko,int *폭,int *długość_WARTOŚĆ){
    if(!자바그림범위(*가로,*gałąź_stanowisko,*폭,*długość_WARTOŚĆ))return 0;
    *가로=자바그림범위값(0);*gałąź_stanowisko=자바그림범위값(1);*폭=자바그림범위값(2);*długość_WARTOŚĆ=자바그림범위값(3);return 1;
}
int Tablica_START_rysunek(int 가로,int gałąź_stanowisko,int 폭,int długość_WARTOŚĆ){return 자바그림시작(가로,gałąź_stanowisko,폭,długość_WARTOŚĆ);}
void Tablica_Zakończ_rysunek(void){자바그림마침();}
uintptr_t Tablica_piksel(uintptr_t 가로,uintptr_t gałąź_stanowisko,uintptr_t barwa){return (unsigned)자바그림화소((int)가로,(int)gałąź_stanowisko,(int)barwa);}
void Tablica_prostokąt_Wypełnij(int 가로,int gałąź_stanowisko,int 폭,int długość_WARTOŚĆ,uint32_t barwa){자바사각그림(가로,gałąź_stanowisko,폭,długość_WARTOŚĆ,(int)barwa);}
void Tablica_wskaźnik(int 가로,int gałąź_stanowisko,unsigned kształt_WARTOŚĆ){자바포인터(가로,gałąź_stanowisko,(int)kształt_WARTOŚĆ);}

extern __typeof__(Tablica_piksel) board_pixel __attribute__((alias("Tablica_piksel")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
