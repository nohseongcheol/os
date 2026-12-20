#include "../명명/기계연결이름.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "호출.h"
#include "파일규약.h"
typedef unsigned long машина_Word;
static машина_Word 동적기억공간[8192];static unsigned 사용량;
void 자바실패(void){const char Текст[]="AOT runtime error\n";запиши_датотека_податоци(2,Текст,sizeof(Текст)-1);사용자호출(6,1,0,0,0,0,0);for(;;){}}
void 자바쌓기(машина_Word *Купче_Склад,int *Длабочина,машина_Word VALUE){if(*Длабочина<0||*Длабочина>=128)자바실패();Купче_Склад[(*Длабочина)++]=VALUE;}
машина_Word 자바꺼내기(машина_Word *Купче_Склад,int *Длабочина){if(*Длабочина<=0||*Длабочина>128)자바실패();return Купче_Склад[--*Длабочина];}
машина_Word 자바배열(int ставка_COUNT){if(ставка_COUNT<0||(unsigned)ставка_COUNT+1>8192-사용량)자바실패();машина_Word*податоци_позиционирање=동적기억공간+사용량;사용량+=ставка_COUNT+1;податоци_позиционирање[0]=ставка_COUNT;return (машина_Word)податоци_позиционирање;}
машина_Word *자바색인(машина_Word објект_Референци,int ставка_COUNT){машина_Word*податоци_позиционирање=(машина_Word*)објект_Референци;if(!податоци_позиционирање||ставка_COUNT<0||(машина_Word)ставка_COUNT>=податоци_позиционирање[0])자바실패();return податоци_позиционирање+ставка_COUNT+1;}
int 자바길이(машина_Word објект_Референци){if(!објект_Референци)자바실패();return *(машина_Word*)објект_Референци;}
int 자바나누기(int координата_х,int 세로좌표,int 나머지){if(!세로좌표)자바실패();if(координата_х==(-2147483647-1)&&세로좌표==-1)return 나머지?0:координата_х;return 나머지?координата_х%세로좌표:координата_х/세로좌표;}
static unsigned должина_VALUE(const char*низа_податоци){unsigned ставка_COUNT=0;if(!низа_податоци)자바실패();while(низа_податоци[ставка_COUNT])ставка_COUNT++;return ставка_COUNT;}
void 자바출력(машина_Word податоци_позиционирање,int 수치,int 줄바꿈){
    if(수치){char SECOND_VALUE[16];unsigned ставка_COUNT=0;int VALUE=(int)податоци_позиционирање;unsigned 부호없는값=VALUE<0?0-(unsigned)VALUE:VALUE;do{SECOND_VALUE[ставка_COUNT++]='0'+부호없는값%10;부호없는값/=10;}while(부호없는값);if(VALUE<0)SECOND_VALUE[ставка_COUNT++]='-';while(ставка_COUNT)запиши_датотека_податоци(1,SECOND_VALUE+--ставка_COUNT,1);}
    else{const char*низа_податоци=податоци_позиционирање?(const char*)податоци_позиционирање:"null";запиши_датотека_податоци(1,низа_податоци,должина_VALUE(низа_податоци));}if(줄바꿈)запиши_датотека_податоци(1,"\n",1);
}
машина_Word 자바파일쓰기(машина_Word ПАТЕКА,машина_Word VALUE){const char*низа_податоци=(const char*)VALUE;unsigned ставка_COUNT=должина_VALUE(низа_податоци);int датотека_рачка=отвори_датотека((const char*)ПАТЕКА,쓰기전용|없으면만들기|내용비우기,0600);if(датотека_рачка<0)자바실패();int 반환값=запиши_датотека_податоци(датотека_рачка,низа_податоци,ставка_COUNT);затвори_датотека(датотека_рачка);if(반환값!=(int)ставка_COUNT)자바실패();return 0;}
машина_Word 자바파일읽기(машина_Word ПАТЕКА){int датотека_рачка=отвори_датотека((const char*)ПАТЕКА,само_за_читање_VALUE,0);if(датотека_рачка<0)자바실패();int ставка_COUNT=датотека_големина(датотека_рачка);if(ставка_COUNT<0||ставка_COUNT>16384||(unsigned)(ставка_COUNT+8)/8>8192-사용량)자바실패();char*податоци_позиционирање=(char*)(동적기억공간+사용량);사용량+=(ставка_COUNT+8)/8;int 반환값=파일자료읽기(датотека_рачка,податоци_позиционирање,ставка_COUNT);затвори_датотека(датотека_рачка);if(반환값!=ставка_COUNT)자바실패();податоци_позиционирање[ставка_COUNT]=0;return (машина_Word)податоци_позиционирање;}

extern __typeof__(자바길이) jlength __attribute__((alias("자바길이")));
extern __typeof__(자바꺼내기) jpop __attribute__((alias("자바꺼내기")));
extern __typeof__(자바나누기) jdivide __attribute__((alias("자바나누기")));
extern __typeof__(자바배열) jarray __attribute__((alias("자바배열")));
extern __typeof__(자바색인) jindex __attribute__((alias("자바색인")));
extern __typeof__(자바실패) jfail __attribute__((alias("자바실패")));
extern __typeof__(자바쌓기) jpush __attribute__((alias("자바쌓기")));
extern __typeof__(자바출력) jprint __attribute__((alias("자바출력")));
extern __typeof__(자바파일쓰기) jfwrite __attribute__((alias("자바파일쓰기")));
extern __typeof__(자바파일읽기) jfread __attribute__((alias("자바파일읽기")));
