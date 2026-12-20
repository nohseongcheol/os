/* ਅਸਲ_ਸਮੱਗਰੀ ਸਕਰੀਨ 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ਸਰੋਤ/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ){
    return 화소들&&가로<화면너비&&ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ<화면높이?화소들[ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,uintptr_t ਰੰਗ){
    if(화소들&&가로<화면너비&&ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ<화면높이)화소들[ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ*화면줄낱말수+가로]=(uint32_t)ਰੰਗ;
}
void ਬੋਰਡ_ਤਿਆਰ_ਕਰੋ_ਚਿੱਤਰ_ਬਨਾਉਣਾ(volatile uint32_t *ਸਮੱਗਰੀ,unsigned 폭,unsigned ਲੰਬਾਈ_ਕੀਮਤ,unsigned ਲੀਡਿੰਗ_ਕੀਮਤ){
    화소들=ਸਮੱਗਰੀ;화면너비=폭;화면높이=ਲੰਬਾਈ_ਕੀਮਤ;화면줄낱말수=ਲੀਡਿੰਗ_ਕੀਮਤ/4;자바그림준비((int)폭,(int)ਲੰਬਾਈ_ਕੀਮਤ);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ){return (uint32_t)보드표시화소읽기(가로,ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ);}
int 보드그림범위(int *가로,int *ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,int *폭,int *ਲੰਬਾਈ_ਕੀਮਤ){
    if(!자바그림범위(*가로,*ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,*폭,*ਲੰਬਾਈ_ਕੀਮਤ))return 0;
    *가로=자바그림범위값(0);*ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ=자바그림범위값(1);*폭=자바그림범위값(2);*ਲੰਬਾਈ_ਕੀਮਤ=자바그림범위값(3);return 1;
}
int ਬੋਰਡ_ਸੁਰੂ_ਚਿੱਤਰ_ਬਨਾਉਣਾ(int 가로,int ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,int 폭,int ਲੰਬਾਈ_ਕੀਮਤ){return 자바그림시작(가로,ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,폭,ਲੰਬਾਈ_ਕੀਮਤ);}
void ਬੋਰਡ_ਖਤਮ_ਕਰਨਾ_ਚਿੱਤਰ_ਬਨਾਉਣਾ(void){자바그림마침();}
uintptr_t ਬੋਰਡ_ਬਿੰਦੂ(uintptr_t 가로,uintptr_t ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,uintptr_t ਰੰਗ){return (unsigned)자바그림화소((int)가로,(int)ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,(int)ਰੰਗ);}
void 보드사각그림(int 가로,int ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,int 폭,int ਲੰਬਾਈ_ਕੀਮਤ,uint32_t ਰੰਗ){자바사각그림(가로,ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,폭,ਲੰਬਾਈ_ਕੀਮਤ,(int)ਰੰਗ);}
void ਬੋਰਡ_ਪੌਇੰਟਰ(int 가로,int ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,unsigned ਆਕ੍ਰਿਤੀ_ਕੀਮਤ){자바포인터(가로,ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ,(int)ਆਕ੍ਰਿਤੀ_ਕੀਮਤ);}

extern __typeof__(ਬੋਰਡ_ਬਿੰਦੂ) board_pixel __attribute__((alias("ਬੋਰਡ_ਬਿੰਦੂ")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
