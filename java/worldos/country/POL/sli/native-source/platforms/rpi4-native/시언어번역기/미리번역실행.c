#include "../명명/기계연결이름.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "호출.h"
#include "파일규약.h"
typedef unsigned long 기계낱말;
static 기계낱말 동적기억공간[8192];static unsigned 사용량;
void 자바실패(void){const char 글[]="AOT runtime error\n";파일자료쓰기(2,글,sizeof(글)-1);사용자호출(6,1,0,0,0,0,0);for(;;){}}
void 자바쌓기(기계낱말 *쌓임공간,int *깊이,기계낱말 Kennung_oder_Dateinoame){if(*깊이<0||*깊이>=128)자바실패();쌓임공간[(*깊이)++]=Kennung_oder_Dateinoame;}
기계낱말 자바꺼내기(기계낱말 *쌓임공간,int *깊이){if(*깊이<=0||*깊이>128)자바실패();return 쌓임공간[--*깊이];}
기계낱말 자바배열(int 개수){if(개수<0||(unsigned)개수+1>8192-사용량)자바실패();기계낱말*자료위치=동적기억공간+사용량;사용량+=개수+1;자료위치[0]=개수;return (기계낱말)자료위치;}
기계낱말 *자바색인(기계낱말 객체참조,int 개수){기계낱말*자료위치=(기계낱말*)객체참조;if(!자료위치||개수<0||(기계낱말)개수>=자료위치[0])자바실패();return 자료위치+개수+1;}
int 자바길이(기계낱말 객체참조){if(!객체참조)자바실패();return *(기계낱말*)객체참조;}
int 자바나누기(int 가로좌표,int 세로좌표,int 나머지){if(!세로좌표)자바실패();if(가로좌표==(-2147483647-1)&&세로좌표==-1)return 나머지?0:가로좌표;return 나머지?가로좌표%세로좌표:가로좌표/세로좌표;}
static unsigned 길이(const char*문자열값){unsigned 개수=0;if(!문자열값)자바실패();while(문자열값[개수])개수++;return 개수;}
void 자바출력(기계낱말 자료위치,int 수치,int 줄바꿈){
    if(수치){char 둘째값[16];unsigned 개수=0;int Kennung_oder_Dateinoame=(int)자료위치;unsigned 부호없는값=Kennung_oder_Dateinoame<0?0-(unsigned)Kennung_oder_Dateinoame:Kennung_oder_Dateinoame;do{둘째값[개수++]='0'+부호없는값%10;부호없는값/=10;}while(부호없는값);if(Kennung_oder_Dateinoame<0)둘째값[개수++]='-';while(개수)파일자료쓰기(1,둘째값+--개수,1);}
    else{const char*문자열값=자료위치?(const char*)자료위치:"null";파일자료쓰기(1,문자열값,길이(문자열값));}if(줄바꿈)파일자료쓰기(1,"\n",1);
}
기계낱말 자바파일쓰기(기계낱말 경로,기계낱말 Kennung_oder_Dateinoame){const char*문자열값=(const char*)Kennung_oder_Dateinoame;unsigned 개수=길이(문자열값);int 파일기술자=파일열기((const char*)경로,쓰기전용|없으면만들기|내용비우기,0600);if(파일기술자<0)자바실패();int 반환값=파일자료쓰기(파일기술자,문자열값,개수);파일닫기(파일기술자);if(반환값!=(int)개수)자바실패();return 0;}
기계낱말 자바파일읽기(기계낱말 경로){int 파일기술자=파일열기((const char*)경로,읽기전용,0);if(파일기술자<0)자바실패();int 개수=파일크기(파일기술자);if(개수<0||개수>16384||(unsigned)(개수+8)/8>8192-사용량)자바실패();char*자료위치=(char*)(동적기억공간+사용량);사용량+=(개수+8)/8;int 반환값=파일자료읽기(파일기술자,자료위치,개수);파일닫기(파일기술자);if(반환값!=개수)자바실패();자료위치[개수]=0;return (기계낱말)자료위치;}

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
