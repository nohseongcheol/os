/* стваран_подаци Екран 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ИЗВОР/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t вертикала_позиција){
    return 화소들&&가로<화면너비&&вертикала_позиција<화면높이?화소들[вертикала_позиција*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t вертикала_позиција,uintptr_t боја){
    if(화소들&&가로<화면너비&&вертикала_позиција<화면높이)화소들[вертикала_позиција*화면줄낱말수+가로]=(uint32_t)боја;
}
void Табла_Припремити_цртеж(volatile uint32_t *подаци,unsigned 폭,unsigned дужина_вриједност,unsigned проред_вриједност){
    화소들=подаци;화면너비=폭;화면높이=дужина_вриједност;화면줄낱말수=проред_вриједност/4;자바그림준비((int)폭,(int)дужина_вриједност);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned вертикала_позиција){return (uint32_t)보드표시화소읽기(가로,вертикала_позиција);}
int 보드그림범위(int *가로,int *вертикала_позиција,int *폭,int *дужина_вриједност){
    if(!자바그림범위(*가로,*вертикала_позиција,*폭,*дужина_вриједност))return 0;
    *가로=자바그림범위값(0);*вертикала_позиција=자바그림범위값(1);*폭=자바그림범위값(2);*дужина_вриједност=자바그림범위값(3);return 1;
}
int Табла_Старт_цртеж(int 가로,int вертикала_позиција,int 폭,int дужина_вриједност){return 자바그림시작(가로,вертикала_позиција,폭,дужина_вриједност);}
void Табла_Крај_цртеж(void){자바그림마침();}
uintptr_t Табла_пиксел(uintptr_t 가로,uintptr_t вертикала_позиција,uintptr_t боја){return (unsigned)자바그림화소((int)가로,(int)вертикала_позиција,(int)боја);}
void 보드사각그림(int 가로,int вертикала_позиција,int 폭,int дужина_вриједност,uint32_t боја){자바사각그림(가로,вертикала_позиција,폭,дужина_вриједност,(int)боја);}
void Табла_показивач(int 가로,int вертикала_позиција,unsigned облик_вриједност){자바포인터(가로,вертикала_позиција,(int)облик_вриједност);}

extern __typeof__(Табла_пиксел) board_pixel __attribute__((alias("Табла_пиксел")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
