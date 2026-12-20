/* real_datos 화면 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 FONTE/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t Vertical_cargo){
    return 화소들&&가로<화면너비&&Vertical_cargo<화면높이?화소들[Vertical_cargo*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t Vertical_cargo,uintptr_t cor){
    if(화소들&&가로<화면너비&&Vertical_cargo<화면높이)화소들[Vertical_cargo*화면줄낱말수+가로]=(uint32_t)cor;
}
void 보드그림준비(volatile uint32_t *datos,unsigned 폭,unsigned duración_VALOR,unsigned espazamento_entre_liñas_VALOR){
    화소들=datos;화면너비=폭;화면높이=duración_VALOR;화면줄낱말수=espazamento_entre_liñas_VALOR/4;자바그림준비((int)폭,(int)duración_VALOR);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned Vertical_cargo){return (uint32_t)보드표시화소읽기(가로,Vertical_cargo);}
int 보드그림범위(int *가로,int *Vertical_cargo,int *폭,int *duración_VALOR){
    if(!자바그림범위(*가로,*Vertical_cargo,*폭,*duración_VALOR))return 0;
    *가로=자바그림범위값(0);*Vertical_cargo=자바그림범위값(1);*폭=자바그림범위값(2);*duración_VALOR=자바그림범위값(3);return 1;
}
int 보드그림시작(int 가로,int Vertical_cargo,int 폭,int duración_VALOR){return 자바그림시작(가로,Vertical_cargo,폭,duración_VALOR);}
void 보드그림마침(void){자바그림마침();}
uintptr_t Panel_píxel(uintptr_t 가로,uintptr_t Vertical_cargo,uintptr_t cor){return (unsigned)자바그림화소((int)가로,(int)Vertical_cargo,(int)cor);}
void 보드사각그림(int 가로,int Vertical_cargo,int 폭,int duración_VALOR,uint32_t cor){자바사각그림(가로,Vertical_cargo,폭,duración_VALOR,(int)cor);}
void Panel_punteiro(int 가로,int Vertical_cargo,unsigned forma_VALOR){자바포인터(가로,Vertical_cargo,(int)forma_VALOR);}

extern __typeof__(Panel_píxel) board_pixel __attribute__((alias("Panel_píxel")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
