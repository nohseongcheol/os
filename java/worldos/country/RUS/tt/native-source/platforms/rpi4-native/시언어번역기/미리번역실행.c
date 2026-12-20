#include "../명명/기계연결이름.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "호출.h"
#include "파일규약.h"
typedef unsigned long машина_Word;
static машина_Word 동적기억공간[8192];static unsigned 사용량;
void 자바실패(void){const char Mäten[]="AOT runtime error\n";язу_файл_мәгълүмат(2,Mäten,sizeof(Mäten)-1);사용자호출(6,1,0,0,0,0,0);for(;;){}}
void 자바쌓기(машина_Word *Стәк_Саклагыч,int *Тирәнлек,машина_Word VALUE){if(*Тирәнлек<0||*Тирәнлек>=128)자바실패();Стәк_Саклагыч[(*Тирәнлек)++]=VALUE;}
машина_Word 자바꺼내기(машина_Word *Стәк_Саклагыч,int *Тирәнлек){if(*Тирәнлек<=0||*Тирәнлек>128)자바실패();return Стәк_Саклагыч[--*Тирәнлек];}
машина_Word 자바배열(int элемент_COUNT){if(элемент_COUNT<0||(unsigned)элемент_COUNT+1>8192-사용량)자바실패();машина_Word*мәгълүмат_урнаштыру=동적기억공간+사용량;사용량+=элемент_COUNT+1;мәгълүмат_урнаштыру[0]=элемент_COUNT;return (машина_Word)мәгълүмат_урнаштыру;}
машина_Word *자바색인(машина_Word объект_Белешмәлекләр,int элемент_COUNT){машина_Word*мәгълүмат_урнаштыру=(машина_Word*)объект_Белешмәлекләр;if(!мәгълүмат_урнаштыру||элемент_COUNT<0||(машина_Word)элемент_COUNT>=мәгълүмат_урнаштыру[0])자바실패();return мәгълүмат_урнаштыру+элемент_COUNT+1;}
int 자바길이(машина_Word объект_Белешмәлекләр){if(!объект_Белешмәлекләр)자바실패();return *(машина_Word*)объект_Белешмәлекләр;}
int 자바나누기(int X_координатасы,int 세로좌표,int 나머지){if(!세로좌표)자바실패();if(X_координатасы==(-2147483647-1)&&세로좌표==-1)return 나머지?0:X_координатасы;return 나머지?X_координатасы%세로좌표:X_координатасы/세로좌표;}
static unsigned озынлык_VALUE(const char*юл_мәгълүмат){unsigned элемент_COUNT=0;if(!юл_мәгълүмат)자바실패();while(юл_мәгълүмат[элемент_COUNT])элемент_COUNT++;return элемент_COUNT;}
void 자바출력(машина_Word мәгълүмат_урнаштыру,int 수치,int 줄바꿈){
    if(수치){char SECOND_VALUE[16];unsigned элемент_COUNT=0;int VALUE=(int)мәгълүмат_урнаштыру;unsigned 부호없는값=VALUE<0?0-(unsigned)VALUE:VALUE;do{SECOND_VALUE[элемент_COUNT++]='0'+부호없는값%10;부호없는값/=10;}while(부호없는값);if(VALUE<0)SECOND_VALUE[элемент_COUNT++]='-';while(элемент_COUNT)язу_файл_мәгълүмат(1,SECOND_VALUE+--элемент_COUNT,1);}
    else{const char*юл_мәгълүмат=мәгълүмат_урнаштыру?(const char*)мәгълүмат_урнаштыру:"null";язу_файл_мәгълүмат(1,юл_мәгълүмат,озынлык_VALUE(юл_мәгълүмат));}if(줄바꿈)язу_файл_мәгълүмат(1,"\n",1);
}
машина_Word 자바파일쓰기(машина_Word Yul,машина_Word VALUE){const char*юл_мәгълүмат=(const char*)VALUE;unsigned элемент_COUNT=озынлык_VALUE(юл_мәгълүмат);int файл_дескриптор=ачу_файл((const char*)Yul,쓰기전용|없으면만들기|내용비우기,0600);if(файл_дескриптор<0)자바실패();int 반환값=язу_файл_мәгълүмат(файл_дескриптор,юл_мәгълүмат,элемент_COUNT);чик_файл(файл_дескриптор);if(반환값!=(int)элемент_COUNT)자바실패();return 0;}
машина_Word 자바파일읽기(машина_Word Yul){int файл_дескриптор=ачу_файл((const char*)Yul,укымалы_гына_VALUE,0);if(файл_дескриптор<0)자바실패();int элемент_COUNT=файл_үлчәмен_үзгәртү(файл_дескриптор);if(элемент_COUNT<0||элемент_COUNT>16384||(unsigned)(элемент_COUNT+8)/8>8192-사용량)자바실패();char*мәгълүмат_урнаштыру=(char*)(동적기억공간+사용량);사용량+=(элемент_COUNT+8)/8;int 반환값=파일자료읽기(файл_дескриптор,мәгълүмат_урнаштыру,элемент_COUNT);чик_файл(файл_дескриптор);if(반환값!=элемент_COUNT)자바실패();мәгълүмат_урнаштыру[элемент_COUNT]=0;return (машина_Word)мәгълүмат_урнаштыру;}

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
