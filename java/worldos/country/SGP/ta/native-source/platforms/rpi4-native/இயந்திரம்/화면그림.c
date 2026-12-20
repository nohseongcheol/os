/* அசல்_தரவு திரை 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 மூலக்_கோப்பு/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t வெர்டிகல்_நிலை){
    return 화소들&&가로<화면너비&&வெர்டிகல்_நிலை<화면높이?화소들[வெர்டிகல்_நிலை*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t வெர்டிகல்_நிலை,uintptr_t நிறம்){
    if(화소들&&가로<화면너비&&வெர்டிகல்_நிலை<화면높이)화소들[வெர்டிகல்_நிலை*화면줄낱말수+가로]=(uint32_t)நிறம்;
}
void போர்டு_தயார்படுத்த_வரைதல்(volatile uint32_t *தரவு,unsigned 폭,unsigned நீளம்_மதிப்பு,unsigned அதிகமானது_மதிப்பு){
    화소들=தரவு;화면너비=폭;화면높이=நீளம்_மதிப்பு;화면줄낱말수=அதிகமானது_மதிப்பு/4;자바그림준비((int)폭,(int)நீளம்_மதிப்பு);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned வெர்டிகல்_நிலை){return (uint32_t)보드표시화소읽기(가로,வெர்டிகல்_நிலை);}
int 보드그림범위(int *가로,int *வெர்டிகல்_நிலை,int *폭,int *நீளம்_மதிப்பு){
    if(!자바그림범위(*가로,*வெர்டிகல்_நிலை,*폭,*நீளம்_மதிப்பு))return 0;
    *가로=자바그림범위값(0);*வெர்டிகல்_நிலை=자바그림범위값(1);*폭=자바그림범위값(2);*நீளம்_மதிப்பு=자바그림범위값(3);return 1;
}
int போர்டு_தொடங்கு_வரைதல்(int 가로,int வெர்டிகல்_நிலை,int 폭,int நீளம்_மதிப்பு){return 자바그림시작(가로,வெர்டிகல்_நிலை,폭,நீளம்_மதிப்பு);}
void போர்டு_முடிப்பு_வரைதல்(void){자바그림마침();}
uintptr_t போர்டு_படக்_கூறு(uintptr_t 가로,uintptr_t வெர்டிகல்_நிலை,uintptr_t நிறம்){return (unsigned)자바그림화소((int)가로,(int)வெர்டிகல்_நிலை,(int)நிறம்);}
void 보드사각그림(int 가로,int வெர்டிகல்_நிலை,int 폭,int நீளம்_மதிப்பு,uint32_t நிறம்){자바사각그림(가로,வெர்டிகல்_நிலை,폭,நீளம்_மதிப்பு,(int)நிறம்);}
void போர்டு_குறிப்பான்(int 가로,int வெர்டிகல்_நிலை,unsigned வடிவம்_மதிப்பு){자바포인터(가로,வெர்டிகல்_நிலை,(int)வடிவம்_மதிப்பு);}

extern __typeof__(போர்டு_படக்_கூறு) board_pixel __attribute__((alias("போர்டு_படக்_கூறு")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
