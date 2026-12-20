/* בפועל_נתונים מָסָךְ 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 קודמקור/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t אנכי_עמדה){
    return 화소들&&가로<화면너비&&אנכי_עמדה<화면높이?화소들[אנכי_עמדה*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t אנכי_עמדה,uintptr_t צבע){
    if(화소들&&가로<화면너비&&אנכי_עמדה<화면높이)화소들[אנכי_עמדה*화면줄낱말수+가로]=(uint32_t)צבע;
}
void לוח_להכין_ציור(volatile uint32_t *נתונים,unsigned 폭,unsigned אורך,unsigned מוביל_ערך){
    화소들=נתונים;화면너비=폭;화면높이=אורך;화면줄낱말수=מוביל_ערך/4;자바그림준비((int)폭,(int)אורך);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned אנכי_עמדה){return (uint32_t)보드표시화소읽기(가로,אנכי_עמדה);}
int 보드그림범위(int *가로,int *אנכי_עמדה,int *폭,int *אורך){
    if(!자바그림범위(*가로,*אנכי_עמדה,*폭,*אורך))return 0;
    *가로=자바그림범위값(0);*אנכי_עמדה=자바그림범위값(1);*폭=자바그림범위값(2);*אורך=자바그림범위값(3);return 1;
}
int לוח_התחל_ציור(int 가로,int אנכי_עמדה,int 폭,int אורך){return 자바그림시작(가로,אנכי_עמדה,폭,אורך);}
void לוח_סיום_ציור(void){자바그림마침();}
uintptr_t לוח_פיקסל(uintptr_t 가로,uintptr_t אנכי_עמדה,uintptr_t צבע){return (unsigned)자바그림화소((int)가로,(int)אנכי_עמדה,(int)צבע);}
void לוח_מלבן_למלא(int 가로,int אנכי_עמדה,int 폭,int אורך,uint32_t צבע){자바사각그림(가로,אנכי_עמדה,폭,אורך,(int)צבע);}
void לוח_מצביע(int 가로,int אנכי_עמדה,unsigned צורה_ערך){자바포인터(가로,אנכי_עמדה,(int)צורה_ערך);}

extern __typeof__(לוח_פיקסל) board_pixel __attribute__((alias("לוח_פיקסל")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
