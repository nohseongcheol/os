#include "../명명/기계연결이름.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "호출.h"
#include "파일규약.h"
typedef unsigned long 기계낱말;
static 기계낱말 동적기억공간[8192];static unsigned 사용량;
void 자바실패(void){const char ᎠᎪᎵᏰᏗ[]="AOT runtime error\n";ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(2,ᎠᎪᎵᏰᏗ,sizeof(ᎠᎪᎵᏰᏗ)-1);사용자호출(6,1,0,0,0,0,0);for(;;){}}
void 자바쌓기(기계낱말 *쌓임공간,int *깊이,기계낱말 ᏧᎬᏩᎶᏗᏯ){if(*깊이<0||*깊이>=128)자바실패();쌓임공간[(*깊이)++]=ᏧᎬᏩᎶᏗᏯ;}
기계낱말 자바꺼내기(기계낱말 *쌓임공간,int *깊이){if(*깊이<=0||*깊이>128)자바실패();return 쌓임공간[--*깊이];}
기계낱말 자바배열(int 개수){if(개수<0||(unsigned)개수+1>8192-사용량)자바실패();기계낱말*자료위치=동적기억공간+사용량;사용량+=개수+1;자료위치[0]=개수;return (기계낱말)자료위치;}
기계낱말 *자바색인(기계낱말 객체참조,int 개수){기계낱말*자료위치=(기계낱말*)객체참조;if(!자료위치||개수<0||(기계낱말)개수>=자료위치[0])자바실패();return 자료위치+개수+1;}
int 자바길이(기계낱말 객체참조){if(!객체참조)자바실패();return *(기계낱말*)객체참조;}
int 자바나누기(int 가로좌표,int 세로좌표,int 나머지){if(!세로좌표)자바실패();if(가로좌표==(-2147483647-1)&&세로좌표==-1)return 나머지?0:가로좌표;return 나머지?가로좌표%세로좌표:가로좌표/세로좌표;}
static unsigned ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ(const char*ᎠᏍᏘ_ᎦᏟᏌᏅᎯ){unsigned 개수=0;if(!ᎠᏍᏘ_ᎦᏟᏌᏅᎯ)자바실패();while(ᎠᏍᏘ_ᎦᏟᏌᏅᎯ[개수])개수++;return 개수;}
void 자바출력(기계낱말 자료위치,int 수치,int 줄바꿈){
    if(수치){char 둘째값[16];unsigned 개수=0;int ᏧᎬᏩᎶᏗᏯ=(int)자료위치;unsigned 부호없는값=ᏧᎬᏩᎶᏗᏯ<0?0-(unsigned)ᏧᎬᏩᎶᏗᏯ:ᏧᎬᏩᎶᏗᏯ;do{둘째값[개수++]='0'+부호없는값%10;부호없는값/=10;}while(부호없는값);if(ᏧᎬᏩᎶᏗᏯ<0)둘째값[개수++]='-';while(개수)ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(1,둘째값+--개수,1);}
    else{const char*ᎠᏍᏘ_ᎦᏟᏌᏅᎯ=자료위치?(const char*)자료위치:"null";ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(1,ᎠᏍᏘ_ᎦᏟᏌᏅᎯ,ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ(ᎠᏍᏘ_ᎦᏟᏌᏅᎯ));}if(줄바꿈)ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(1,"\n",1);
}
기계낱말 자바파일쓰기(기계낱말 ᎠᏍᏓᏩᏛᏍᏗ,기계낱말 ᏧᎬᏩᎶᏗᏯ){const char*ᎠᏍᏘ_ᎦᏟᏌᏅᎯ=(const char*)ᏧᎬᏩᎶᏗᏯ;unsigned 개수=ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ(ᎠᏍᏘ_ᎦᏟᏌᏅᎯ);int ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ=ᎯᏍᏚᎢ_ᎠᏍᏆᏂᎪᏙᏗ((const char*)ᎠᏍᏓᏩᏛᏍᏗ,쓰기전용|없으면만들기|내용비우기,0600);if(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ<0)자바실패();int 반환값=ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ,ᎠᏍᏘ_ᎦᏟᏌᏅᎯ,개수);ᎯᏍᏚᎲᎦ_ᎠᏍᏆᏂᎪᏙᏗ(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ);if(반환값!=(int)개수)자바실패();return 0;}
기계낱말 자바파일읽기(기계낱말 ᎠᏍᏓᏩᏛᏍᏗ){int ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ=ᎯᏍᏚᎢ_ᎠᏍᏆᏂᎪᏙᏗ((const char*)ᎠᏍᏓᏩᏛᏍᏗ,ᎠᎪᎵᏰᏗᏊ_ᎢᎦᎢ_ᏧᎬᏩᎶᏗᏯ,0);if(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ<0)자바실패();int 개수=ᎠᏍᏆᏂᎪᏙᏗ_ᎢᎩᏓ(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ);if(개수<0||개수>16384||(unsigned)(개수+8)/8>8192-사용량)자바실패();char*자료위치=(char*)(동적기억공간+사용량);사용량+=(개수+8)/8;int 반환값=파일자료읽기(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ,자료위치,개수);ᎯᏍᏚᎲᎦ_ᎠᏍᏆᏂᎪᏙᏗ(ᎠᏍᏆᏂᎪᏙᏗ_ᎫᎭᏢ);if(반환값!=개수)자바실패();자료위치[개수]=0;return (기계낱말)자료위치;}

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
