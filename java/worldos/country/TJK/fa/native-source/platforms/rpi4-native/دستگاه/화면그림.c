/* واقعی_داده_ها اکران 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 مبداء/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t عمودی_مرتب_کردن){
    return 화소들&&가로<화면너비&&عمودی_مرتب_کردن<화면높이?화소들[عمودی_مرتب_کردن*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t عمودی_مرتب_کردن,uintptr_t رنگ){
    if(화소들&&가로<화면너비&&عمودی_مرتب_کردن<화면높이)화소들[عمودی_مرتب_کردن*화면줄낱말수+가로]=(uint32_t)رنگ;
}
void تخته_ای_آماده_کردن_نقاشی(volatile uint32_t *داده_ها,unsigned 폭,unsigned طول_مقدار,unsigned فاصله_خطوط_مقدار){
    화소들=داده_ها;화면너비=폭;화면높이=طول_مقدار;화면줄낱말수=فاصله_خطوط_مقدار/4;자바그림준비((int)폭,(int)طول_مقدار);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned عمودی_مرتب_کردن){return (uint32_t)보드표시화소읽기(가로,عمودی_مرتب_کردن);}
int 보드그림범위(int *가로,int *عمودی_مرتب_کردن,int *폭,int *طول_مقدار){
    if(!자바그림범위(*가로,*عمودی_مرتب_کردن,*폭,*طول_مقدار))return 0;
    *가로=자바그림범위값(0);*عمودی_مرتب_کردن=자바그림범위값(1);*폭=자바그림범위값(2);*طول_مقدار=자바그림범위값(3);return 1;
}
int تخته_ای_شروع_نقاشی(int 가로,int عمودی_مرتب_کردن,int 폭,int طول_مقدار){return 자바그림시작(가로,عمودی_مرتب_کردن,폭,طول_مقدار);}
void تخته_ای_خاتمه_نقاشی(void){자바그림마침();}
uintptr_t تخته_ای_پیکسل(uintptr_t 가로,uintptr_t عمودی_مرتب_کردن,uintptr_t رنگ){return (unsigned)자바그림화소((int)가로,(int)عمودی_مرتب_کردن,(int)رنگ);}
void 보드사각그림(int 가로,int عمودی_مرتب_کردن,int 폭,int طول_مقدار,uint32_t رنگ){자바사각그림(가로,عمودی_مرتب_کردن,폭,طول_مقدار,(int)رنگ);}
void تخته_ای_اشاره_گر(int 가로,int عمودی_مرتب_کردن,unsigned شکل_مقدار){자바포인터(가로,عمودی_مرتب_کردن,(int)شکل_مقدار);}

extern __typeof__(تخته_ای_پیکسل) board_pixel __attribute__((alias("تخته_ای_پیکسل")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
