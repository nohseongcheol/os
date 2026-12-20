/* действителен_данни екран 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ИЗТОЧНИК/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t вертикал_позиция){
    return 화소들&&가로<화면너비&&вертикал_позиция<화면높이?화소들[вертикал_позиция*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t вертикал_позиция,uintptr_t цвят){
    if(화소들&&가로<화면너비&&вертикал_позиция<화면높이)화소들[вертикал_позиция*화면줄낱말수+가로]=(uint32_t)цвят;
}
void Табло_Подготвяне_чертеж(volatile uint32_t *данни,unsigned 폭,unsigned дължина,unsigned редова_разредка_стойност){
    화소들=данни;화면너비=폭;화면높이=дължина;화면줄낱말수=редова_разредка_стойност/4;자바그림준비((int)폭,(int)дължина);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned вертикал_позиция){return (uint32_t)보드표시화소읽기(가로,вертикал_позиция);}
int 보드그림범위(int *가로,int *вертикал_позиция,int *폭,int *дължина){
    if(!자바그림범위(*가로,*вертикал_позиция,*폭,*дължина))return 0;
    *가로=자바그림범위값(0);*вертикал_позиция=자바그림범위값(1);*폭=자바그림범위값(2);*дължина=자바그림범위값(3);return 1;
}
int Табло_Старт_чертеж(int 가로,int вертикал_позиция,int 폭,int дължина){return 자바그림시작(가로,вертикал_позиция,폭,дължина);}
void Табло_Готово_чертеж(void){자바그림마침();}
uintptr_t Табло_пиксел(uintptr_t 가로,uintptr_t вертикал_позиция,uintptr_t цвят){return (unsigned)자바그림화소((int)가로,(int)вертикал_позиция,(int)цвят);}
void Табло_правоъгълник_запълване(int 가로,int вертикал_позиция,int 폭,int дължина,uint32_t цвят){자바사각그림(가로,вертикал_позиция,폭,дължина,(int)цвят);}
void Табло_показалец(int 가로,int вертикал_позиция,unsigned фигура_стойност){자바포인터(가로,вертикал_позиция,(int)фигура_стойност);}

extern __typeof__(Табло_пиксел) board_pixel __attribute__((alias("Табло_пиксел")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
