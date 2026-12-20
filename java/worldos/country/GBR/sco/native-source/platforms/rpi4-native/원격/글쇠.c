#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,가운데,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Value){
    unsigned char 글[4];unsigned nummer;
    if(Value<128){글[0]=Value;nummer=1;}else if(Value<2048){글[0]=0xc0|(Value>>6);글[1]=0x80|(Value&63);nummer=2;}
    else if(Value<65536){글[0]=0xe0|(Value>>12);글[1]=0x80|((Value>>6)&63);글[2]=0x80|(Value&63);nummer=3;}
    else{글[0]=0xf0|(Value>>18);글[1]=0x80|((Value>>12)&63);글[2]=0x80|((Value>>6)&63);글[3]=0x80|(Value&63);nummer=4;}
    원격입력넣기(글,nummer);
}
static int 찾기(const unsigned *leet,unsigned nummer,unsigned Value){for(unsigned 순번=0;순번<nummer;순번++)if(leet[순번]==Value)return 순번;return -1;}
static unsigned 겹찾기(const unsigned 표[][3],unsigned nummer,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<nummer;순번++)if(표[순번][0]==가&&표[순번][1]==나)return 표[순번][2];return 0;}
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
        unsigned left=0,richt=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){left=겹끝소리[순번][0];richt=겹끝소리[순번][1];break;}
        조합.끝=left;확정=조합글();원격글쇠확정();조합.첫=richt;조합.가운데=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=richt;
    }else if(조합.가운데){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.가운데,자모);
        if(겹)조합.가운데=겹;else{확정=이전;원격글쇠확정();조합.가운데=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.가운데=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned seembol,int 누름){
    if(seembol==0xffe3||seembol==0xffe4){제어=누름;return;}
    if(seembol==0xffe1||seembol==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(seembol==0xffc6||seembol==0xff31||(seembol==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(seembol==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned 글=조합글();if(글)글넣기(글);return;}
    if(한글&&!제어&&seembol<128&&한글넣기(seembol))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(seembol=='t'||seembol=='T'))||seembol==0xffc3||seembol==0xffc9){unsigned char 사건[]={30,2,seembol==0xffc3?2:seembol==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *특수=seembol==0xff08?"\177":seembol==0xff09?"\t":seembol==0xff0d?"\r":seembol==0xff1b?"\033":
        seembol==0xffff?"\033[3~":seembol==0xff50?"\033[H":seembol==0xff57?"\033[F":seembol==0xff51?"\033[D":
        seembol==0xff52?"\033[A":seembol==0xff53?"\033[C":seembol==0xff54?"\033[B":seembol==0xff55?"\033[5~":seembol==0xff56?"\033[6~":0;
    if(특수){원격입력넣기((const unsigned char*)특수,strlen(특수));return;}
    unsigned Value=(seembol&0xff000000)==0x01000000?seembol&0xffffff:seembol;
    if(Value>0x10ffff||(Value>=0xd800&&Value<=0xdfff)||(seembol>=0xff00&&seembol<0x1000000))return;
    if(제어){if(Value>='a'&&Value<='z')Value-=96;else if(Value>='A'&&Value<='Z')Value-=64;}
    글넣기(Value);
}
