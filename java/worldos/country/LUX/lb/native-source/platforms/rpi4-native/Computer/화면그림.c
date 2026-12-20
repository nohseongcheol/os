/* aktuell_Daten Ecran 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 Quell/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t Vertikal_positionéieren){
    return 화소들&&가로<화면너비&&Vertikal_positionéieren<화면높이?화소들[Vertikal_positionéieren*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t Vertikal_positionéieren,uintptr_t Faarf){
    if(화소들&&가로<화면너비&&Vertikal_positionéieren<화면높이)화소들[Vertikal_positionéieren*화면줄낱말수+가로]=(uint32_t)Faarf;
}
void Board_Préparéieren_Zeechnung(volatile uint32_t *Daten,unsigned 폭,unsigned Längt_VALUE,unsigned Anzuch_VALUE){
    화소들=Daten;화면너비=폭;화면높이=Längt_VALUE;화면줄낱말수=Anzuch_VALUE/4;자바그림준비((int)폭,(int)Längt_VALUE);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t Board_Zeechnung_COUNT(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned Vertikal_positionéieren){return (uint32_t)보드표시화소읽기(가로,Vertikal_positionéieren);}
int 보드그림범위(int *가로,int *Vertikal_positionéieren,int *폭,int *Längt_VALUE){
    if(!자바그림범위(*가로,*Vertikal_positionéieren,*폭,*Längt_VALUE))return 0;
    *가로=자바그림범위값(0);*Vertikal_positionéieren=자바그림범위값(1);*폭=자바그림범위값(2);*Längt_VALUE=자바그림범위값(3);return 1;
}
int Board_Start_Zeechnung(int 가로,int Vertikal_positionéieren,int 폭,int Längt_VALUE){return 자바그림시작(가로,Vertikal_positionéieren,폭,Längt_VALUE);}
void Board_Ofschléissen_Zeechnung(void){자바그림마침();}
uintptr_t Board_Pel(uintptr_t 가로,uintptr_t Vertikal_positionéieren,uintptr_t Faarf){return (unsigned)자바그림화소((int)가로,(int)Vertikal_positionéieren,(int)Faarf);}
void 보드사각그림(int 가로,int Vertikal_positionéieren,int 폭,int Längt_VALUE,uint32_t Faarf){자바사각그림(가로,Vertikal_positionéieren,폭,Längt_VALUE,(int)Faarf);}
void Board_Uweiser(int 가로,int Vertikal_positionéieren,unsigned Form_VALUE){자바포인터(가로,Vertikal_positionéieren,(int)Form_VALUE);}

extern __typeof__(Board_Pel) board_pixel __attribute__((alias("Board_Pel")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
