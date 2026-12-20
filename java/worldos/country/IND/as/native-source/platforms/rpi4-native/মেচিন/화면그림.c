/* প্ৰকৃত_ডাটা ইস্ক্ৰিন 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 উৎস/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t উলম্ব_স্থান_সলনি_কৰক){
    return 화소들&&가로<화면너비&&উলম্ব_স্থান_সলনি_কৰক<화면높이?화소들[উলম্ব_স্থান_সলনি_কৰক*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t উলম্ব_স্থান_সলনি_কৰক,uintptr_t ৰং){
    if(화소들&&가로<화면너비&&উলম্ব_স্থান_সলনি_কৰক<화면높이)화소들[উলম্ব_স্থান_সলনি_কৰক*화면줄낱말수+가로]=(uint32_t)ৰং;
}
void ব_ৰ্ড_প্ৰস্তুত_কৰক_অংকন(volatile uint32_t *ডাটা,unsigned 폭,unsigned দৈর্ঘ্য_মান,unsigned আগশাৰীৰ_মান){
    화소들=ডাটা;화면너비=폭;화면높이=দৈর্ঘ্য_মান;화면줄낱말수=আগশাৰীৰ_মান/4;자바그림준비((int)폭,(int)দৈর্ঘ্য_মান);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned উলম্ব_স্থান_সলনি_কৰক){return (uint32_t)보드표시화소읽기(가로,উলম্ব_স্থান_সলনি_কৰক);}
int 보드그림범위(int *가로,int *উলম্ব_স্থান_সলনি_কৰক,int *폭,int *দৈর্ঘ্য_মান){
    if(!자바그림범위(*가로,*উলম্ব_স্থান_সলনি_কৰক,*폭,*দৈর্ঘ্য_মান))return 0;
    *가로=자바그림범위값(0);*উলম্ব_স্থান_সলনি_কৰক=자바그림범위값(1);*폭=자바그림범위값(2);*দৈর্ঘ্য_মান=자바그림범위값(3);return 1;
}
int ব_ৰ্ড_আৰম্ভ_অংকন(int 가로,int উলম্ব_স্থান_সলনি_কৰক,int 폭,int দৈর্ঘ্য_মান){return 자바그림시작(가로,উলম্ব_স্থান_সলনি_কৰক,폭,দৈর্ঘ্য_মান);}
void ব_ৰ্ড_সমাপ্ত_কৰক_অংকন(void){자바그림마침();}
uintptr_t ব_ৰ্ড_পিক্সেল(uintptr_t 가로,uintptr_t উলম্ব_স্থান_সলনি_কৰক,uintptr_t ৰং){return (unsigned)자바그림화소((int)가로,(int)উলম্ব_স্থান_সলনি_কৰক,(int)ৰং);}
void 보드사각그림(int 가로,int উলম্ব_স্থান_সলনি_কৰক,int 폭,int দৈর্ঘ্য_মান,uint32_t ৰং){자바사각그림(가로,উলম্ব_স্থান_সলনি_কৰক,폭,দৈর্ঘ্য_মান,(int)ৰং);}
void ব_ৰ্ড_পইণ্টাৰ(int 가로,int উলম্ব_স্থান_সলনি_কৰক,unsigned আকৃতি_মান){자바포인터(가로,উলম্ব_স্থান_সলনি_কৰক,(int)আকৃতি_মান);}

extern __typeof__(ব_ৰ্ড_পিক্সেল) board_pixel __attribute__((alias("ব_ৰ্ড_পিক্সেল")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
