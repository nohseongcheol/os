#include "원격.h"
#include <string.h>
#include "두벌식표.h"
static unsigned 제어,윗글쇠,한글;
typedef struct {unsigned 첫,Srjedźna_hódnota,끝;} 조합상태;
static 조합상태 조합,기록[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){제어=윗글쇠=한글=0;원격글쇠확정();}
static void 글넣기(unsigned Hódnota){
    unsigned char 글[4];unsigned čisło;
    if(Hódnota<128){글[0]=Hódnota;čisło=1;}else if(Hódnota<2048){글[0]=0xc0|(Hódnota>>6);글[1]=0x80|(Hódnota&63);čisło=2;}
    else if(Hódnota<65536){글[0]=0xe0|(Hódnota>>12);글[1]=0x80|((Hódnota>>6)&63);글[2]=0x80|(Hódnota&63);čisło=3;}
    else{글[0]=0xf0|(Hódnota>>18);글[1]=0x80|((Hódnota>>12)&63);글[2]=0x80|((Hódnota>>6)&63);글[3]=0x80|(Hódnota&63);čisło=4;}
    원격입력넣기(글,čisło);
}
static int Pytać(const unsigned *Lisćina,unsigned čisło,unsigned Hódnota){for(unsigned 순번=0;순번<čisło;순번++)if(Lisćina[순번]==Hódnota)return 순번;return -1;}
static unsigned 겹찾기(const unsigned Tabela[][3],unsigned čisło,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<čisło;순번++)if(Tabela[순번][0]==가&&Tabela[순번][1]==나)return Tabela[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.Srjedźna_hódnota)return 0xac00+(Pytać(첫소리목록,19,조합.첫)*21+Pytać(가운뎃소리목록,21,조합.Srjedźna_hódnota))*28+(조합.끝?Pytać(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.Srjedźna_hódnota;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(글쇠배열)/sizeof(글쇠배열[0]);순번++)if(글쇠배열[순번][0]==글쇠)자모=글쇠배열[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)기록[기록수++]=전;
    if(Pytać(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.Srjedźna_hódnota&&!조합.끝&&Pytać(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(기록,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned lěwy=0,Naprawo=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){lěwy=겹끝소리[순번][0];Naprawo=겹끝소리[순번][1];break;}
        조합.끝=lěwy;확정=조합글();원격글쇠확정();조합.첫=Naprawo;조합.Srjedźna_hódnota=자모;기록수=2;
        memset(기록,0,2*sizeof(조합상태));기록[1].첫=Naprawo;
    }else if(조합.Srjedźna_hódnota){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.Srjedźna_hódnota,자모);
        if(겹)조합.Srjedźna_hódnota=겹;else{확정=이전;원격글쇠확정();조합.Srjedźna_hódnota=자모;기록수=1;memset(기록,0,sizeof(조합상태));}
    }else 조합.Srjedźna_hódnota=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned 기호,int 누름){
    if(기호==0xffe3||기호==0xffe4){제어=누름;return;}
    if(기호==0xffe1||기호==0xffe2){윗글쇠=누름;return;}
    if(!누름)return;
    if(기호==0xffc6||기호==0xff31||(기호==32&&윗글쇠&&!제어)){
        원격글쇠확정();한글=!한글;unsigned char 사건[]={30,3,한글,0,0,0,0};원격입력넣기(사건,7);return;
    }
    if(기호==0xff08&&한글&&!제어&&기록수){조합=기록[--기록수];글넣기(127);unsigned 글=조합글();if(글)글넣기(글);return;}
    if(한글&&!제어&&기호<128&&한글넣기(기호))return;
    원격글쇠확정();
    if((제어&&윗글쇠&&(기호=='t'||기호=='T'))||기호==0xffc3||기호==0xffc9){unsigned char 사건[]={30,2,기호==0xffc3?2:기호==0xffc9?3:1,0,0,0,0};원격입력넣기(사건,7);return;}
    const char *Specialny=기호==0xff08?"\177":기호==0xff09?"\t":기호==0xff0d?"\r":기호==0xff1b?"\033":
        기호==0xffff?"\033[3~":기호==0xff50?"\033[H":기호==0xff57?"\033[F":기호==0xff51?"\033[D":
        기호==0xff52?"\033[A":기호==0xff53?"\033[C":기호==0xff54?"\033[B":기호==0xff55?"\033[5~":기호==0xff56?"\033[6~":0;
    if(Specialny){원격입력넣기((const unsigned char*)Specialny,strlen(Specialny));return;}
    unsigned Hódnota=(기호&0xff000000)==0x01000000?기호&0xffffff:기호;
    if(Hódnota>0x10ffff||(Hódnota>=0xd800&&Hódnota<=0xdfff)||(기호>=0xff00&&기호<0x1000000))return;
    if(제어){if(Hódnota>='a'&&Hódnota<='z')Hódnota-=96;else if(Hódnota>='A'&&Hódnota<='Z')Hódnota-=64;}
    글넣기(Hódnota);
}
