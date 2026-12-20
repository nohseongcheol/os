#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,Mittn,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned 값){
    unsigned char 글[4];unsigned 수;
    if(값<128){글[0]=값;수=1;}else if(값<2048){글[0]=0xc0|(값>>6);글[1]=0x80|(값&63);수=2;}
    else if(값<65536){글[0]=0xe0|(값>>12);글[1]=0x80|((값>>6)&63);글[2]=0x80|(값&63);수=3;}
    else{글[0]=0xf0|(값>>18);글[1]=0x80|((값>>12)&63);글[2]=0x80|((값>>6)&63);글[3]=0x80|(값&63);수=4;}
    원격입력넣기(글,수);
}
static int 찾기(const unsigned *목록,unsigned 수,unsigned 값){for(unsigned 순번=0;순번<수;순번++)if(목록[순번]==값)return 순번;return -1;}
static unsigned 겹찾기(const unsigned 표[][3],unsigned 수,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<수;순번++)if(표[순번][0]==가&&표[순번][1]==나)return 표[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.Mittn)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.Mittn))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.Mittn;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==글쇠)자모=글쇠배열[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.Mittn&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned 왼쪽=0,오른쪽=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){왼쪽=겹끝소리[순번][0];오른쪽=겹끝소리[순번][1];break;}
        조합.끝=왼쪽;확정=조합글();원격글쇠확정();조합.첫=오른쪽;조합.Mittn=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=오른쪽;
    }else if(조합.Mittn){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.Mittn,자모);
        if(겹)조합.Mittn=겹;else{확정=이전;원격글쇠확정();조합.Mittn=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.Mittn=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned Sümbol,int 누름){
    if(Sümbol==0xffe3||Sümbol==0xffe4){제어=누름;return;}
    if(Sümbol==0xffe1||Sümbol==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(Sümbol==0xffc6||Sümbol==0xff31||(Sümbol==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(Sümbol==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned 글=조합글();if(글)글넣기(글);return;}
    if(한글&&!제어&&Sümbol<128&&한글넣기(Sümbol))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(Sümbol=='t'||Sümbol=='T'))||Sümbol==0xffc3||Sümbol==0xffc9){unsigned char 사건[]={30,2,Sümbol==0xffc3?2:Sümbol==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *특수=Sümbol==0xff08?"\177":Sümbol==0xff09?"\t":Sümbol==0xff0d?"\r":Sümbol==0xff1b?"\033":
        Sümbol==0xffff?"\033[3~":Sümbol==0xff50?"\033[H":Sümbol==0xff57?"\033[F":Sümbol==0xff51?"\033[D":
        Sümbol==0xff52?"\033[A":Sümbol==0xff53?"\033[C":Sümbol==0xff54?"\033[B":Sümbol==0xff55?"\033[5~":Sümbol==0xff56?"\033[6~":0;
    if(특수){원격입력넣기((const unsigned char*)특수,strlen(특수));return;}
    unsigned 값=(Sümbol&0xff000000)==0x01000000?Sümbol&0xffffff:Sümbol;
    if(값>0x10ffff||(값>=0xd800&&값<=0xdfff)||(Sümbol>=0xff00&&Sümbol<0x1000000))return;
    if(제어){if(값>='a'&&값<='z')값-=96;else if(값>='A'&&값<='Z')값-=64;}
    글넣기(값);
}
