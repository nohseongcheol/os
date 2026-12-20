#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,mezo,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Valoro){
    unsigned char 글[4];unsigned 수;
    if(Valoro<128){글[0]=Valoro;수=1;}else if(Valoro<2048){글[0]=0xc0|(Valoro>>6);글[1]=0x80|(Valoro&63);수=2;}
    else if(Valoro<65536){글[0]=0xe0|(Valoro>>12);글[1]=0x80|((Valoro>>6)&63);글[2]=0x80|(Valoro&63);수=3;}
    else{글[0]=0xf0|(Valoro>>18);글[1]=0x80|((Valoro>>12)&63);글[2]=0x80|((Valoro>>6)&63);글[3]=0x80|(Valoro&63);수=4;}
    원격입력넣기(글,수);
}
static int 찾기(const unsigned *listo,unsigned 수,unsigned Valoro){for(unsigned 순번=0;순번<수;순번++)if(listo[순번]==Valoro)return 순번;return -1;}
static unsigned 겹찾기(const unsigned 표[][3],unsigned 수,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<수;순번++)if(표[순번][0]==가&&표[순번][1]==나)return 표[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.mezo)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.mezo))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.mezo;
}
static int 한글넣기(unsigned klavo){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==klavo)자모=글쇠배열[순번][1];
    if(!자모&&klavo>='A'&&klavo<='Z')return 한글넣기(klavo+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.mezo&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned sinistra=0,dextra=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){sinistra=겹끝소리[순번][0];dextra=겹끝소리[순번][1];break;}
        조합.끝=sinistra;확정=조합글();원격글쇠확정();조합.첫=dextra;조합.mezo=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=dextra;
    }else if(조합.mezo){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.mezo,자모);
        if(겹)조합.mezo=겹;else{확정=이전;원격글쇠확정();조합.mezo=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.mezo=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned Nun=조합글();if(Nun)글넣기(Nun);return 1;
}
void 원격글쇠(unsigned simbolo,int 누름){
    if(simbolo==0xffe3||simbolo==0xffe4){제어=누름;return;}
    if(simbolo==0xffe1||simbolo==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(simbolo==0xffc6||simbolo==0xff31||(simbolo==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(simbolo==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned 글=조합글();if(글)글넣기(글);return;}
    if(한글&&!제어&&simbolo<128&&한글넣기(simbolo))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(simbolo=='t'||simbolo=='T'))||simbolo==0xffc3||simbolo==0xffc9){unsigned char 사건[]={30,2,simbolo==0xffc3?2:simbolo==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *특수=simbolo==0xff08?"\177":simbolo==0xff09?"\t":simbolo==0xff0d?"\r":simbolo==0xff1b?"\033":
        simbolo==0xffff?"\033[3~":simbolo==0xff50?"\033[H":simbolo==0xff57?"\033[F":simbolo==0xff51?"\033[D":
        simbolo==0xff52?"\033[A":simbolo==0xff53?"\033[C":simbolo==0xff54?"\033[B":simbolo==0xff55?"\033[5~":simbolo==0xff56?"\033[6~":0;
    if(특수){원격입력넣기((const unsigned char*)특수,strlen(특수));return;}
    unsigned Valoro=(simbolo&0xff000000)==0x01000000?simbolo&0xffffff:simbolo;
    if(Valoro>0x10ffff||(Valoro>=0xd800&&Valoro<=0xdfff)||(simbolo>=0xff00&&simbolo<0x1000000))return;
    if(제어){if(Valoro>='a'&&Valoro<='z')Valoro-=96;else if(Valoro>='A'&&Valoro<='Z')Valoro-=64;}
    글넣기(Valoro);
}
