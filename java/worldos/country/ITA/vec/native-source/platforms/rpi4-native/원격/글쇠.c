#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,mèzo,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Vałore){
    unsigned char 글[4];unsigned nùmaro;
    if(Vałore<128){글[0]=Vałore;nùmaro=1;}else if(Vałore<2048){글[0]=0xc0|(Vałore>>6);글[1]=0x80|(Vałore&63);nùmaro=2;}
    else if(Vałore<65536){글[0]=0xe0|(Vałore>>12);글[1]=0x80|((Vałore>>6)&63);글[2]=0x80|(Vałore&63);nùmaro=3;}
    else{글[0]=0xf0|(Vałore>>18);글[1]=0x80|((Vałore>>12)&63);글[2]=0x80|((Vałore>>6)&63);글[3]=0x80|(Vałore&63);nùmaro=4;}
    원격입력넣기(글,nùmaro);
}
static int 찾기(const unsigned *Łista,unsigned nùmaro,unsigned Vałore){for(unsigned 순번=0;순번<nùmaro;순번++)if(Łista[순번]==Vałore)return 순번;return -1;}
static unsigned 겹찾기(const unsigned Tabeła[][3],unsigned nùmaro,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<nùmaro;순번++)if(Tabeła[순번][0]==가&&Tabeła[순번][1]==나)return Tabeła[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.mèzo)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.mèzo))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.mèzo;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==글쇠)자모=글쇠배열[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.mèzo&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned sinistro=0,destro=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){sinistro=겹끝소리[순번][0];destro=겹끝소리[순번][1];break;}
        조합.끝=sinistro;확정=조합글();원격글쇠확정();조합.첫=destro;조합.mèzo=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=destro;
    }else if(조합.mèzo){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.mèzo,자모);
        if(겹)조합.mèzo=겹;else{확정=이전;원격글쇠확정();조합.mèzo=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.mèzo=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned sinboło,int 누름){
    if(sinboło==0xffe3||sinboło==0xffe4){제어=누름;return;}
    if(sinboło==0xffe1||sinboło==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(sinboło==0xffc6||sinboło==0xff31||(sinboło==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(sinboło==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned 글=조합글();if(글)글넣기(글);return;}
    if(한글&&!제어&&sinboło<128&&한글넣기(sinboło))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(sinboło=='t'||sinboło=='T'))||sinboło==0xffc3||sinboło==0xffc9){unsigned char 사건[]={30,2,sinboło==0xffc3?2:sinboło==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *Spesiałe=sinboło==0xff08?"\177":sinboło==0xff09?"\t":sinboło==0xff0d?"\r":sinboło==0xff1b?"\033":
        sinboło==0xffff?"\033[3~":sinboło==0xff50?"\033[H":sinboło==0xff57?"\033[F":sinboło==0xff51?"\033[D":
        sinboło==0xff52?"\033[A":sinboło==0xff53?"\033[C":sinboło==0xff54?"\033[B":sinboło==0xff55?"\033[5~":sinboło==0xff56?"\033[6~":0;
    if(Spesiałe){원격입력넣기((const unsigned char*)Spesiałe,strlen(Spesiałe));return;}
    unsigned Vałore=(sinboło&0xff000000)==0x01000000?sinboło&0xffffff:sinboło;
    if(Vałore>0x10ffff||(Vałore>=0xd800&&Vałore<=0xdfff)||(sinboło>=0xff00&&sinboło<0x1000000))return;
    if(제어){if(Vałore>='a'&&Vałore<='z')Vałore-=96;else if(Vałore>='A'&&Vałore<='Z')Vałore-=64;}
    글넣기(Vałore);
}
