/* اصل_کوائف سْکْرِین 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ماخذ_فائل/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t عمودی_پوزیشن_ٹھیک_کریں){
    return 화소들&&가로<화면너비&&عمودی_پوزیشن_ٹھیک_کریں<화면높이?화소들[عمودی_پوزیشن_ٹھیک_کریں*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t عمودی_پوزیشن_ٹھیک_کریں,uintptr_t رنگ){
    if(화소들&&가로<화면너비&&عمودی_پوزیشن_ٹھیک_کریں<화면높이)화소들[عمودی_پوزیشن_ٹھیک_کریں*화면줄낱말수+가로]=(uint32_t)رنگ;
}
void بورڈ_تیار_کریں_ڈرائنگ(volatile uint32_t *کوائف,unsigned 폭,unsigned لمبا_ئی_قدر,unsigned بین_السطور_قدر){
    화소들=کوائف;화면너비=폭;화면높이=لمبا_ئی_قدر;화면줄낱말수=بین_السطور_قدر/4;자바그림준비((int)폭,(int)لمبا_ئی_قدر);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned عمودی_پوزیشن_ٹھیک_کریں){return (uint32_t)보드표시화소읽기(가로,عمودی_پوزیشن_ٹھیک_کریں);}
int 보드그림범위(int *가로,int *عمودی_پوزیشن_ٹھیک_کریں,int *폭,int *لمبا_ئی_قدر){
    if(!자바그림범위(*가로,*عمودی_پوزیشن_ٹھیک_کریں,*폭,*لمبا_ئی_قدر))return 0;
    *가로=자바그림범위값(0);*عمودی_پوزیشن_ٹھیک_کریں=자바그림범위값(1);*폭=자바그림범위값(2);*لمبا_ئی_قدر=자바그림범위값(3);return 1;
}
int بورڈ_ابتدا_ڈرائنگ(int 가로,int عمودی_پوزیشن_ٹھیک_کریں,int 폭,int لمبا_ئی_قدر){return 자바그림시작(가로,عمودی_پوزیشن_ٹھیک_کریں,폭,لمبا_ئی_قدر);}
void بورڈ_تکمیل_ڈرائنگ(void){자바그림마침();}
uintptr_t بورڈ_پکسل(uintptr_t 가로,uintptr_t عمودی_پوزیشن_ٹھیک_کریں,uintptr_t رنگ){return (unsigned)자바그림화소((int)가로,(int)عمودی_پوزیشن_ٹھیک_کریں,(int)رنگ);}
void 보드사각그림(int 가로,int عمودی_پوزیشن_ٹھیک_کریں,int 폭,int لمبا_ئی_قدر,uint32_t رنگ){자바사각그림(가로,عمودی_پوزیشن_ٹھیک_کریں,폭,لمبا_ئی_قدر,(int)رنگ);}
void بورڈ_پوائنٹر(int 가로,int عمودی_پوزیشن_ٹھیک_کریں,unsigned شکل_قدر){자바포인터(가로,عمودی_پوزیشن_ٹھیک_کریں,(int)شکل_قدر);}

extern __typeof__(بورڈ_پکسل) board_pixel __attribute__((alias("بورڈ_پکسل")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
