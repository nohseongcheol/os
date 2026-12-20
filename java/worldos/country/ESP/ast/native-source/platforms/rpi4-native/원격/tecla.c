#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,mediu,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Valor){
    unsigned char Testu[4];unsigned 수;
    if(Valor<128){Testu[0]=Valor;수=1;}else if(Valor<2048){Testu[0]=0xc0|(Valor>>6);Testu[1]=0x80|(Valor&63);수=2;}
    else if(Valor<65536){Testu[0]=0xe0|(Valor>>12);Testu[1]=0x80|((Valor>>6)&63);Testu[2]=0x80|(Valor&63);수=3;}
    else{Testu[0]=0xf0|(Valor>>18);Testu[1]=0x80|((Valor>>12)&63);Testu[2]=0x80|((Valor>>6)&63);Testu[3]=0x80|(Valor&63);수=4;}
    원격입력넣기(Testu,수);
}
static int 찾기(const unsigned *llista,unsigned 수,unsigned Valor){for(unsigned 순번=0;순번<수;순번++)if(llista[순번]==Valor)return 순번;return -1;}
static unsigned 겹찾기(const unsigned Tabla[][3],unsigned 수,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<수;순번++)if(Tabla[순번][0]==가&&Tabla[순번][1]==나)return Tabla[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.mediu)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.mediu))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.mediu;
}
static int 한글넣기(unsigned tecla){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==tecla)자모=글쇠배열[순번][1];
    if(!자모&&tecla>='A'&&tecla<='Z')return 한글넣기(tecla+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.mediu&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned izquierdu=0,derechu=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){izquierdu=겹끝소리[순번][0];derechu=겹끝소리[순번][1];break;}
        조합.끝=izquierdu;확정=조합글();원격글쇠확정();조합.첫=derechu;조합.mediu=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=derechu;
    }else if(조합.mediu){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.mediu,자모);
        if(겹)조합.mediu=겹;else{확정=이전;원격글쇠확정();조합.mediu=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.mediu=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned Agora=조합글();if(Agora)글넣기(Agora);return 1;
}
void 원격글쇠(unsigned símbolu,int 누름){
    if(símbolu==0xffe3||símbolu==0xffe4){제어=누름;return;}
    if(símbolu==0xffe1||símbolu==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(símbolu==0xffc6||símbolu==0xff31||(símbolu==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char Eventu[]={30,3,한글,0,0,0,0};원격입력넣기(Eventu,7);return;
    }
    if(símbolu==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned Testu=조합글();if(Testu)글넣기(Testu);return;}
    if(한글&&!제어&&símbolu<128&&한글넣기(símbolu))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(símbolu=='t'||símbolu=='T'))||símbolu==0xffc3||símbolu==0xffc9){unsigned char Eventu[]={30,2,símbolu==0xffc3?2:símbolu==0xffc9?3:1,0,0,0,0};원격입력넣기(Eventu,7);return;}
    const char *Especial=símbolu==0xff08?"\177":símbolu==0xff09?"\t":símbolu==0xff0d?"\r":símbolu==0xff1b?"\033":
        símbolu==0xffff?"\033[3~":símbolu==0xff50?"\033[H":símbolu==0xff57?"\033[F":símbolu==0xff51?"\033[D":
        símbolu==0xff52?"\033[A":símbolu==0xff53?"\033[C":símbolu==0xff54?"\033[B":símbolu==0xff55?"\033[5~":símbolu==0xff56?"\033[6~":0;
    if(Especial){원격입력넣기((const unsigned char*)Especial,strlen(Especial));return;}
    unsigned Valor=(símbolu&0xff000000)==0x01000000?símbolu&0xffffff:símbolu;
    if(Valor>0x10ffff||(Valor>=0xd800&&Valor<=0xdfff)||(símbolu>=0xff00&&símbolu<0x1000000))return;
    if(제어){if(Valor>='a'&&Valor<='z')Valor-=96;else if(Valor>='A'&&Valor<='Z')Valor-=64;}
    글넣기(Valor);
}
