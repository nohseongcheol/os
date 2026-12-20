#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,가운데,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Wert){
    unsigned char Text[4];unsigned Nummer;
    if(Wert<128){Text[0]=Wert;Nummer=1;}else if(Wert<2048){Text[0]=0xc0|(Wert>>6);Text[1]=0x80|(Wert&63);Nummer=2;}
    else if(Wert<65536){Text[0]=0xe0|(Wert>>12);Text[1]=0x80|((Wert>>6)&63);Text[2]=0x80|(Wert&63);Nummer=3;}
    else{Text[0]=0xf0|(Wert>>18);Text[1]=0x80|((Wert>>12)&63);Text[2]=0x80|((Wert>>6)&63);Text[3]=0x80|(Wert&63);Nummer=4;}
    원격입력넣기(Text,Nummer);
}
static int 찾기(const unsigned *목록,unsigned Nummer,unsigned Wert){for(unsigned 순번=0;순번<Nummer;순번++)if(목록[순번]==Wert)return 순번;return -1;}
static unsigned 겹찾기(const unsigned 표[][3],unsigned Nummer,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<Nummer;순번++)if(표[순번][0]==가&&표[순번][1]==나)return 표[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.가운데)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.가운데))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.가운데;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==글쇠)자모=글쇠배열[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.가운데&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned links=0,rechts=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){links=겹끝소리[순번][0];rechts=겹끝소리[순번][1];break;}
        조합.끝=links;확정=조합글();원격글쇠확정();조합.첫=rechts;조합.가운데=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=rechts;
    }else if(조합.가운데){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.가운데,자모);
        if(겹)조합.가운데=겹;else{확정=이전;원격글쇠확정();조합.가운데=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.가운데=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned Nu=조합글();if(Nu)글넣기(Nu);return 1;
}
void 원격글쇠(unsigned Teken,int 누름){
    if(Teken==0xffe3||Teken==0xffe4){제어=누름;return;}
    if(Teken==0xffe1||Teken==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(Teken==0xffc6||Teken==0xff31||(Teken==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(Teken==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned Text=조합글();if(Text)글넣기(Text);return;}
    if(한글&&!제어&&Teken<128&&한글넣기(Teken))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(Teken=='t'||Teken=='T'))||Teken==0xffc3||Teken==0xffc9){unsigned char 사건[]={30,2,Teken==0xffc3?2:Teken==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *특수=Teken==0xff08?"\177":Teken==0xff09?"\t":Teken==0xff0d?"\r":Teken==0xff1b?"\033":
        Teken==0xffff?"\033[3~":Teken==0xff50?"\033[H":Teken==0xff57?"\033[F":Teken==0xff51?"\033[D":
        Teken==0xff52?"\033[A":Teken==0xff53?"\033[C":Teken==0xff54?"\033[B":Teken==0xff55?"\033[5~":Teken==0xff56?"\033[6~":0;
    if(특수){원격입력넣기((const unsigned char*)특수,strlen(특수));return;}
    unsigned Wert=(Teken&0xff000000)==0x01000000?Teken&0xffffff:Teken;
    if(Wert>0x10ffff||(Wert>=0xd800&&Wert<=0xdfff)||(Teken>=0xff00&&Teken<0x1000000))return;
    if(제어){if(Wert>='a'&&Wert<='z')Wert-=96;else if(Wert>='A'&&Wert<='Z')Wert-=64;}
    글넣기(Wert);
}
