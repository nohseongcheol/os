/* իրական_տվյալ էկրան 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ԱՂԲՅՈՒՐ/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t Ուղղահայաց_դիրք){
    return 화소들&&가로<화면너비&&Ուղղահայաց_դիրք<화면높이?화소들[Ուղղահայաց_դիրք*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t Ուղղահայաց_դիրք,uintptr_t գույն){
    if(화소들&&가로<화면너비&&Ուղղահայաց_դիրք<화면높이)화소들[Ուղղահայաց_դիրք*화면줄낱말수+가로]=(uint32_t)գույն;
}
void տախտակ_Պատրաստել_նկար(volatile uint32_t *տվյալ,unsigned 폭,unsigned տեւողություն_արժեք,unsigned տողամիջոց_արժեք){
    화소들=տվյալ;화면너비=폭;화면높이=տեւողություն_արժեք;화면줄낱말수=տողամիջոց_արժեք/4;자바그림준비((int)폭,(int)տեւողություն_արժեք);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned Ուղղահայաց_դիրք){return (uint32_t)보드표시화소읽기(가로,Ուղղահայաց_դիրք);}
int 보드그림범위(int *가로,int *Ուղղահայաց_դիրք,int *폭,int *տեւողություն_արժեք){
    if(!자바그림범위(*가로,*Ուղղահայաց_դիրք,*폭,*տեւողություն_արժեք))return 0;
    *가로=자바그림범위값(0);*Ուղղահայաց_դիրք=자바그림범위값(1);*폭=자바그림범위값(2);*տեւողություն_արժեք=자바그림범위값(3);return 1;
}
int տախտակ_Մեկնարկ_նկար(int 가로,int Ուղղահայաց_դիրք,int 폭,int տեւողություն_արժեք){return 자바그림시작(가로,Ուղղահայաց_դիրք,폭,տեւողություն_արժեք);}
void տախտակ_Ավարտ_նկար(void){자바그림마침();}
uintptr_t տախտակ_փիքսել(uintptr_t 가로,uintptr_t Ուղղահայաց_դիրք,uintptr_t գույն){return (unsigned)자바그림화소((int)가로,(int)Ուղղահայաց_դիրք,(int)գույն);}
void 보드사각그림(int 가로,int Ուղղահայաց_դիրք,int 폭,int տեւողություն_արժեք,uint32_t գույն){자바사각그림(가로,Ուղղահայաց_դիրք,폭,տեւողություն_արժեք,(int)գույն);}
void տախտակ_նշորդ(int 가로,int Ուղղահայաց_դիրք,unsigned պատկեր_արժեք){자바포인터(가로,Ուղղահայաց_դիրք,(int)պատկեր_արժեք);}

extern __typeof__(տախտակ_փիքսել) board_pixel __attribute__((alias("տախտակ_փիքսել")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
