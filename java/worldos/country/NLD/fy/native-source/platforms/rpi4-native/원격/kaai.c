#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,middel,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Wearde){
    unsigned char Tekst[4];unsigned nûmer;
    if(Wearde<128){Tekst[0]=Wearde;nûmer=1;}else if(Wearde<2048){Tekst[0]=0xc0|(Wearde>>6);Tekst[1]=0x80|(Wearde&63);nûmer=2;}
    else if(Wearde<65536){Tekst[0]=0xe0|(Wearde>>12);Tekst[1]=0x80|((Wearde>>6)&63);Tekst[2]=0x80|(Wearde&63);nûmer=3;}
    else{Tekst[0]=0xf0|(Wearde>>18);Tekst[1]=0x80|((Wearde>>12)&63);Tekst[2]=0x80|((Wearde>>6)&63);Tekst[3]=0x80|(Wearde&63);nûmer=4;}
    원격입력넣기(Tekst,nûmer);
}
static int 찾기(const unsigned *List,unsigned nûmer,unsigned Wearde){for(unsigned 순번=0;순번<nûmer;순번++)if(List[순번]==Wearde)return 순번;return -1;}
static unsigned 겹찾기(const unsigned Tabel[][3],unsigned nûmer,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<nûmer;순번++)if(Tabel[순번][0]==가&&Tabel[순번][1]==나)return Tabel[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.middel)return 0xac00+(찾기(첫소리목록,19,조합.첫)*21+찾기(가운뎃소리목록,21,조합.middel))*28+(조합.끝?찾기(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.middel;
}
static int 한글넣기(unsigned kaai){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==kaai)자모=글쇠배열[순번][1];
    if(!자모&&kaai>='A'&&kaai<='Z')return 한글넣기(kaai+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(찾기(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.middel&&!조합.끝&&찾기(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned lofts=0,rjochts=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){lofts=겹끝소리[순번][0];rjochts=겹끝소리[순번][1];break;}
        조합.끝=lofts;확정=조합글();원격글쇠확정();조합.첫=rjochts;조합.middel=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=rjochts;
    }else if(조합.middel){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.middel,자모);
        if(겹)조합.middel=겹;else{확정=이전;원격글쇠확정();조합.middel=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.middel=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned teken,int 누름){
    if(teken==0xffe3||teken==0xffe4){제어=누름;return;}
    if(teken==0xffe1||teken==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(teken==0xffc6||teken==0xff31||(teken==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(teken==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned Tekst=조합글();if(Tekst)글넣기(Tekst);return;}
    if(한글&&!제어&&teken<128&&한글넣기(teken))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(teken=='t'||teken=='T'))||teken==0xffc3||teken==0xffc9){unsigned char 사건[]={30,2,teken==0xffc3?2:teken==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *Spesjaal=teken==0xff08?"\177":teken==0xff09?"\t":teken==0xff0d?"\r":teken==0xff1b?"\033":
        teken==0xffff?"\033[3~":teken==0xff50?"\033[H":teken==0xff57?"\033[F":teken==0xff51?"\033[D":
        teken==0xff52?"\033[A":teken==0xff53?"\033[C":teken==0xff54?"\033[B":teken==0xff55?"\033[5~":teken==0xff56?"\033[6~":0;
    if(Spesjaal){원격입력넣기((const unsigned char*)Spesjaal,strlen(Spesjaal));return;}
    unsigned Wearde=(teken&0xff000000)==0x01000000?teken&0xffffff:teken;
    if(Wearde>0x10ffff||(Wearde>=0xd800&&Wearde<=0xdfff)||(teken>=0xff00&&teken<0x1000000))return;
    if(제어){if(Wearde>='a'&&Wearde<='z')Wearde-=96;else if(Wearde>='A'&&Wearde<='Z')Wearde-=64;}
    글넣기(Wearde);
}
