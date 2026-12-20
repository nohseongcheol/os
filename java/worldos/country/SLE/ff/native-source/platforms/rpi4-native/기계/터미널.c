#include "../명명/기계연결이름.h"
#include "화면정보.h"
/* 자체 네 falanteere 합성과 UTF-8 터미널. 바뀐 영역의 완성 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t 기계낱말;
extern 기계낱말 보드화소(기계낱말,기계낱말,기계낱말),보드화면기억공간(void);
extern void *memset(void *,int,size_t);
extern const unsigned char 터미널글꼴자료[];
#define 최대열수 237
#define 기록줄수 160
typedef struct {
    uint32_t 글자칸들[기록줄수][최대열수]; uint8_t 모양들[기록줄수][최대열수];
    unsigned 너비,높이,열수,행수,크기바뀜;
    unsigned 살아있음,가로좌표,세로좌표,행위치,열위치,맨위,siirtinde_kelle,전경색,배경색,탈출상태,매개값[4],매개색인,저장행,저장열;
    unsigned 부호없는결과,긴부호없는값,작은값,대체화면,가리개보임;
} 터미널상태;
static 터미널상태 창들[4];
static int 초점=-1,출력결과,deggondiral_njaru[4],항목수,daasde_njaru=-1,끌기가로,끌기세로;
static unsigned 대기중,단추들,biro_kollal,한글입력;
static const uint32_t 색상들[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int 화면보임(int),화면가리킴(int,unsigned,int,int);
extern void 화면다시그림(int);
static 터미널상태 *터미널항목;
static unsigned 넓은글자(unsigned 문자값){return 문자값>=256?2:1;}
static void 사각영역(unsigned 가로좌표,unsigned 세로좌표,unsigned 너비값,unsigned 높이값,unsigned 색상){
    보드사각그림(가로좌표,세로좌표,너비값,높이값,색상);
}
void 터미널글자그림(unsigned 가로좌표,unsigned 세로좌표,unsigned 문자값,unsigned 전경색,unsigned 배경색){
    unsigned 너비=넓은글자(문자값)*8;if(문자값==0xffffffffu)return;
    int 왼쪽=가로좌표,위쪽=세로좌표,폭=너비,njuuteendi_njaru=16;
    if(!보드그림범위(&왼쪽,&위쪽,&폭,&njuuteendi_njaru))return;
    if(문자값==' '){보드사각그림(왼쪽,위쪽,폭,njuuteendi_njaru,배경색);return;}
    unsigned 색인=문자값<65536?문자값:문자값>=0x1f600&&문자값<0x1f650?65536+문자값-0x1f600:0xfffd;
    const unsigned char *fontere_njaru=터미널글꼴자료+색인*32;
    for(int diidol=위쪽;diidol<위쪽+njuuteendi_njaru;diidol++){unsigned 비트들=fontere_njaru[(diidol-세로좌표)*2]*256+fontere_njaru[(diidol-세로좌표)*2+1];for(int 칸=왼쪽;칸<왼쪽+폭;칸++)보드화소(칸,diidol,(비트들&(0x8000>>(칸-가로좌표)))?전경색:배경색);}
}
static void innde_taabal(unsigned 가로좌표,unsigned 세로좌표,const char *ɓoggol_keɓe,unsigned 전경색,unsigned 배경색){while(*ɓoggol_keɓe){unsigned 문자값=(unsigned char)*ɓoggol_keɓe++, 남은수=0;if(문자값>=0xc0){남은수=문자값<0xe0?1:문자값<0xf0?2:3;문자값&=(1u<<(6-남은수))-1;while(남은수--&&*ɓoggol_keɓe)문자값=(문자값<<6)|((unsigned char)*ɓoggol_keɓe++&63);}터미널글자그림(가로좌표,세로좌표,문자값,전경색,배경색);가로좌표+=넓은글자(문자값)*8;}}
static unsigned 첫항목(void){return 터미널항목->맨위;}
static int 보이는지(void){return 터미널항목->살아있음&&초점>=0&&터미널항목==&창들[초점]&&!화면보임(초점);}
static void 그리기(unsigned 행위치,unsigned 열위치){
    if(!보이는지()||행위치<첫항목()-터미널항목->siirtinde_kelle||행위치>=첫항목()-터미널항목->siirtinde_kelle+터미널항목->행수||열위치>=터미널항목->열수)return;
    unsigned 문자값=터미널항목->글자칸들[행위치%기록줄수][열위치],ɓoggol_keɓe=터미널항목->모양들[행위치%기록줄수][열위치];
    if(넓은글자(문자값)==2&&열위치+1>=터미널항목->열수)문자값=' ';
    터미널글자그림(터미널항목->가로좌표+12+열위치*8,터미널항목->세로좌표+36+(행위치-첫항목()+터미널항목->siirtinde_kelle)*16,문자값?문자값:' ',색상들[ɓoggol_keɓe&15],색상들[ɓoggol_keɓe>>4]);
}
static void tural_farayse_njaru(int hollirde_falanteere){if(!보이는지()||터미널항목->siirtinde_kelle||터미널항목->열위치>=터미널항목->열수||터미널항목->행위치<터미널항목->맨위||터미널항목->행위치>=터미널항목->맨위+터미널항목->행수)return;
    if(!hollirde_falanteere||!터미널항목->가리개보임)그리기(터미널항목->행위치,터미널항목->열위치);else 사각영역(터미널항목->가로좌표+12+터미널항목->열위치*8,터미널항목->세로좌표+36+(터미널항목->행위치-터미널항목->맨위)*16+14,8,2,색상들[터미널항목->전경색]);}
static void loowdi_njaru(void){
    사각영역(터미널항목->가로좌표+12,터미널항목->세로좌표+36,터미널항목->열수*8,터미널항목->행수*16,색상들[0]);
    int 가로=터미널항목->가로좌표+12,세로=터미널항목->세로좌표+36,폭=터미널항목->열수*8,njuuteendi_njaru=터미널항목->행수*16;
    if(보드그림범위(&가로,&세로,&폭,&njuuteendi_njaru)){
    unsigned 첫줄=(세로-터미널항목->세로좌표-36)/16,끝줄=(세로+njuuteendi_njaru-터미널항목->세로좌표-36+15)/16;
    unsigned 첫칸=(가로-터미널항목->가로좌표-12)/8,끝칸=(가로+폭-터미널항목->가로좌표-12+7)/8;
    if(첫칸)첫칸--; /* 잘림 경계 왼쪽에서 시작한 두 칸 글자도 그린다. */
    for(unsigned 반환값=첫줄;반환값<끝줄;반환값++)for(unsigned 문자값=첫칸;문자값<끝칸;문자값++){
        unsigned 행위치=첫항목()-터미널항목->siirtinde_kelle+반환값,alkulal_njaru=터미널항목->글자칸들[행위치%기록줄수][문자값],ɓoggol_keɓe=터미널항목->모양들[행위치%기록줄수][문자값];
        if(넓은글자(alkulal_njaru)==2&&문자값+1>=터미널항목->열수)alkulal_njaru=' ';
        if((alkulal_njaru==0||alkulal_njaru==' ')&&(ɓoggol_keɓe>>4)==0)continue;
        터미널글자그림(터미널항목->가로좌표+12+문자값*8,터미널항목->세로좌표+36+반환값*16,alkulal_njaru?alkulal_njaru:' ',색상들[ɓoggol_keɓe&15],색상들[ɓoggol_keɓe>>4]);
    }}
    innde_taabal(터미널항목->가로좌표+12,터미널항목->세로좌표+터미널항목->높이-18,터미널항목->siirtinde_kelle?"PgDn: recent output":터미널항목->너비>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);tural_farayse_njaru(1);
}
static void 실행틀(int 식별자){
    터미널항목=&창들[식별자];
    int 가로=터미널항목->가로좌표,세로=터미널항목->세로좌표,폭=터미널항목->너비,njuuteendi_njaru=터미널항목->높이;
    if(!보드그림범위(&가로,&세로,&폭,&njuuteendi_njaru))return;
    사각영역(터미널항목->가로좌표,터미널항목->세로좌표,터미널항목->너비,터미널항목->높이,0x403127);
    unsigned 색상=식별자==초점?0x905020:0x604438;사각영역(터미널항목->가로좌표,터미널항목->세로좌표,터미널항목->너비,30,색상);
    innde_taabal(터미널항목->가로좌표+12,터미널항목->세로좌표+7,"JKOROS Terminal",0xffffff,색상);
    char 수치[2]={(char)('1'+식별자),0};innde_taabal(터미널항목->가로좌표+148,터미널항목->세로좌표+7,수치,0xffffff,색상);
    innde_taabal(터미널항목->가로좌표+240,터미널항목->세로좌표+7,터미널항목->너비>=500?(한글입력?"[FF] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[FF]":"[EN]"),0xffffff,색상);
    사각영역(터미널항목->가로좌표+터미널항목->너비-32,터미널항목->세로좌표+4,26,22,0x5555b8);innde_taabal(터미널항목->가로좌표+터미널항목->너비-24,터미널항목->세로좌표+7,"X",0xffffff,0x5555b8);
    loowdi_njaru();
}
static void 장면그리기(void){
    if(!biro_kollal)return;사각영역(0,0,보드화면너비(),보드화면높이(),0x302018);사각영역(0,0,보드화면너비(),32,0x403127);
    사각영역(6,4,136,24,0x905020);innde_taabal(14,8,"+ New terminal",0xffffff,0x905020);
    for(int 순번=0;순번<4;순번++)if(창들[순번].살아있음){unsigned 문자값=초점==순번?0x905020:0x604438;사각영역(154+순번*112,4,106,24,문자값);innde_taabal(160+순번*112,8,"Terminal",0xffffff,문자값);char ɓoggol_keɓe[2]={(char)('1'+순번),0};innde_taabal(232+순번*112,8,ɓoggol_keɓe,0xffffff,문자값);}
    if(!항목수)innde_taabal(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int 순번=0;순번<항목수;순번++)실행틀(deggondiral_njaru[순번]);화면다시그림(초점);터미널항목=&창들[출력결과];
}
static void 영역그리기(int 가로,int 세로,int 폭,int njuuteendi_njaru){
    if(!biro_kollal||!보드그림범위(&가로,&세로,&폭,&njuuteendi_njaru))return;
    for(int diidol=세로;diidol<세로+njuuteendi_njaru;diidol+=32){
        int 띠높이=세로+njuuteendi_njaru-diidol;if(띠높이>32)띠높이=32;
        if(보드그림시작(가로,diidol,폭,띠높이)){장면그리기();보드그림마침();}
    }
}
static void 다시그리기(void){영역그리기(0,0,보드화면너비(),보드화면높이());}
/* 서로 겹치지 않는 새 falanteere 영역과 이전 자리의 네 띠를 복구한다. */
static void 창자리그리기(int 가로,int 세로,int 폭,int njuuteendi_njaru,터미널상태 *falanteere){
    int 왼쪽=가로>(int)falanteere->가로좌표?가로:(int)falanteere->가로좌표;
    int 위쪽=세로>(int)falanteere->세로좌표?세로:(int)falanteere->세로좌표;
    int 오른쪽=가로+폭<(int)(falanteere->가로좌표+falanteere->너비)?가로+폭:(int)(falanteere->가로좌표+falanteere->너비);
    int 아래쪽=세로+njuuteendi_njaru<(int)(falanteere->세로좌표+falanteere->높이)?세로+njuuteendi_njaru:(int)(falanteere->세로좌표+falanteere->높이);
    영역그리기(falanteere->가로좌표,falanteere->세로좌표,falanteere->너비,falanteere->높이);
    if(왼쪽>=오른쪽||위쪽>=아래쪽){영역그리기(가로,세로,폭,njuuteendi_njaru);return;}
    영역그리기(가로,세로,폭,위쪽-세로);
    영역그리기(가로,아래쪽,폭,세로+njuuteendi_njaru-아래쪽);
    영역그리기(가로,위쪽,왼쪽-가로,아래쪽-위쪽);
    영역그리기(오른쪽,위쪽,가로+폭-오른쪽,아래쪽-위쪽);
}
static void 초점알리기(void){대기중=(대기중&~15u)|(unsigned)(초점+1)|0x10000;}
void 터미널입력방식(unsigned 한글여부){
    한글입력=한글여부!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(초점>=0){
        터미널상태 *falanteere_naatnugol=&창들[초점];
        innde_taabal(falanteere_naatnugol->가로좌표+240,falanteere_naatnugol->세로좌표+7,falanteere_naatnugol->너비>=500?(한글입력?"[FF] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[FF]":"[EN]"),0xffffff,0x905020);
    }
}
static void 앞으로올리기(int 식별자){if(식별자<0||식별자>=4||!창들[식별자].살아있음)return;int 현재위치=0;while(현재위치<항목수&&deggondiral_njaru[현재위치]!=식별자)현재위치++;for(;현재위치+1<항목수;현재위치++)deggondiral_njaru[현재위치]=deggondiral_njaru[현재위치+1];deggondiral_njaru[항목수-1]=식별자;초점=식별자;초점알리기();다시그리기();}
static void 빈칸채우기(unsigned 행위치){for(unsigned 문자값=0;문자값<최대열수;문자값++){터미널항목->글자칸들[행위치%기록줄수][문자값]=0;터미널항목->모양들[행위치%기록줄수][문자값]=터미널항목->전경색|(터미널항목->배경색<<4);}}
static void festude_Haatumeere_loowdi(void){터미널항목->행위치=터미널항목->열위치=터미널항목->맨위=터미널항목->siirtinde_kelle=0;for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);if(보이는지())loowdi_njaru();}
static int 만들기(void){
    if(!보드화면기억공간())return -19;int 식별자=0;while(식별자<4&&창들[식별자].살아있음)식별자++;if(식별자==4)return -28;
    biro_kollal=1;터미널항목=&창들[식별자];memset(터미널항목,0,sizeof(*터미널항목));터미널항목->살아있음=1;터미널항목->너비=568;터미널항목->높이=360;터미널항목->열수=68;터미널항목->행수=19;터미널항목->가로좌표=12+식별자*16;터미널항목->세로좌표=48+식별자*18;터미널항목->전경색=7;터미널항목->가리개보임=1;
    for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);deggondiral_njaru[항목수++]=식별자;초점=식별자;대기중|=1u<<(4+식별자);초점알리기();다시그리기();return 식별자+1;
}
static void uddude_falanteere(int 식별자){
    if(식별자<0||식별자>=4||!창들[식별자].살아있음)return;창들[식별자].살아있음=0;대기중|=1u<<(8+식별자);
    int 현재위치=0;while(현재위치<항목수&&deggondiral_njaru[현재위치]!=식별자)현재위치++;for(;현재위치+1<항목수;현재위치++)deggondiral_njaru[현재위치]=deggondiral_njaru[현재위치+1];항목수--;
    if(초점==식별자)초점=항목수?deggondiral_njaru[항목수-1]:-1;초점알리기();다시그리기();
}
static void 줄바꿈(void){터미널항목->열위치=0;터미널항목->행위치++;if(터미널항목->행위치>=터미널항목->맨위+터미널항목->행수){터미널항목->맨위++;빈칸채우기(터미널항목->행위치);if(보이는지())loowdi_njaru();}}
static void 글자번호(unsigned 문자값){
    if(문자값==13){터미널항목->열위치=0;return;}if(문자값==10){줄바꿈();return;}if(문자값==8){if(터미널항목->열위치)터미널항목->열위치--;return;}
    if(문자값==9){unsigned 개수=8-터미널항목->열위치%8;while(개수--)글자번호(' ');return;}if(문자값<32||문자값==127)return;
    unsigned 너비값=넓은글자(문자값);if(터미널항목->열위치+너비값>터미널항목->열수)줄바꿈();
    if(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]==0xffffffffu&&터미널항목->열위치){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치-1]=' ';그리기(터미널항목->행위치,터미널항목->열위치-1);}
    if(넓은글자(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치])==2&&터미널항목->열위치+1<터미널항목->열수){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=' ';그리기(터미널항목->행위치,터미널항목->열위치+1);}
    터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]=문자값;터미널항목->모양들[터미널항목->행위치%기록줄수][터미널항목->열위치]=터미널항목->전경색|(터미널항목->배경색<<4);
    if(너비값==2)터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=0xffffffffu;
    그리기(터미널항목->행위치,터미널항목->열위치);터미널항목->열위치+=너비값;
}
static void 제어열처리(unsigned 문자값){
    unsigned 개수=터미널항목->매개값[0]?터미널항목->매개값[0]:1;
    if(문자값=='m')for(unsigned 순번=0;순번<=터미널항목->매개색인;순번++){unsigned 자료위치=터미널항목->매개값[순번];if(!자료위치){터미널항목->전경색=7;터미널항목->배경색=0;}if(자료위치==1&&터미널항목->전경색<8)터미널항목->전경색+=8;if(자료위치==7){unsigned 유지=터미널항목->전경색;터미널항목->전경색=터미널항목->배경색;터미널항목->배경색=유지;}if(자료위치>=30&&자료위치<=37)터미널항목->전경색=자료위치-30;if(자료위치>=90&&자료위치<=97)터미널항목->전경색=자료위치-90+8;if(자료위치>=40&&자료위치<=47)터미널항목->배경색=자료위치-40;if(자료위치>=100&&자료위치<=107)터미널항목->배경색=자료위치-100+8;if(자료위치==39)터미널항목->전경색=7;if(자료위치==49)터미널항목->배경색=0;}
    if(문자값=='J'&&(터미널항목->매개값[0]==2||터미널항목->매개값[0]==3))festude_Haatumeere_loowdi();
    if(문자값=='K'){unsigned 출발위치=터미널항목->매개값[0]==2?0:터미널항목->열위치,도착위치=터미널항목->매개값[0]==1?터미널항목->열위치+1:터미널항목->열수;if(터미널항목->매개값[0]==1)출발위치=0;for(unsigned 순번=출발위치;순번<도착위치&&순번<터미널항목->열수;순번++){
        unsigned winndande_njaru=터미널항목->행위치%기록줄수,alkulal_njaru=터미널항목->글자칸들[winndande_njaru][순번],tagoodi_njaru=터미널항목->전경색|(터미널항목->배경색<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 fontere_njaru 화소를 되풀이해 칠하지 않는다. */
        int 바뀜=(alkulal_njaru!=0&&alkulal_njaru!=' ')||터미널항목->모양들[winndande_njaru][순번]!=tagoodi_njaru;
        터미널항목->글자칸들[winndande_njaru][순번]=' ';터미널항목->모양들[winndande_njaru][순번]=tagoodi_njaru;
        if(바뀜)그리기(터미널항목->행위치,순번);
    }}
    if(문자값=='D')터미널항목->열위치=개수>터미널항목->열위치?0:터미널항목->열위치-개수;if(문자값=='C')터미널항목->열위치=터미널항목->열위치+개수>=터미널항목->열수?터미널항목->열수-1:터미널항목->열위치+개수;
    if(문자값=='G')터미널항목->열위치=개수>터미널항목->열수?터미널항목->열수-1:개수-1;if(문자값=='A')터미널항목->행위치=개수>터미널항목->행위치-터미널항목->맨위?터미널항목->맨위:터미널항목->행위치-개수;
    if(문자값=='B')터미널항목->행위치=터미널항목->행위치+개수>=터미널항목->맨위+터미널항목->행수?터미널항목->맨위+터미널항목->행수-1:터미널항목->행위치+개수;
    if(문자값=='H'||문자값=='f'){터미널항목->행위치=터미널항목->맨위+(개수>터미널항목->행수?터미널항목->행수:개수)-1;unsigned 가로좌표=터미널항목->매개값[1]?터미널항목->매개값[1]:1;터미널항목->열위치=(가로좌표>터미널항목->열수?터미널항목->열수:가로좌표)-1;}
    if(문자값=='s'){터미널항목->저장행=터미널항목->행위치;터미널항목->저장열=터미널항목->열위치;}if(문자값=='u'){터미널항목->행위치=터미널항목->저장행;터미널항목->열위치=터미널항목->저장열<터미널항목->열수?터미널항목->저장열:터미널항목->열수-1;}
    if((문자값=='h'||문자값=='l')&&터미널항목->매개값[0]==25)터미널항목->가리개보임=문자값=='h';
}
void 터미널바이트(unsigned 둘째값){
    터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return;tural_farayse_njaru(0);if(터미널항목->siirtinde_kelle){터미널항목->siirtinde_kelle=0;if(보이는지())loowdi_njaru();}
    if(터미널항목->탈출상태==1){터미널항목->탈출상태=둘째값=='['?2:0;터미널항목->매개색인=0;for(unsigned 순번=0;순번<4;순번++)터미널항목->매개값[순번]=0;}
    else if(터미널항목->탈출상태==2){if(둘째값=='?'){}else if(둘째값>='0'&&둘째값<='9'){if(터미널항목->매개값[터미널항목->매개색인]<10000)터미널항목->매개값[터미널항목->매개색인]=터미널항목->매개값[터미널항목->매개색인]*10+둘째값-'0';}else if(둘째값==';'&&터미널항목->매개색인<3)터미널항목->매개색인++;else{제어열처리(둘째값);터미널항목->탈출상태=0;}}
    else if(둘째값==27){터미널항목->긴부호없는값=0;터미널항목->탈출상태=1;}else{
        if(터미널항목->긴부호없는값&&(둘째값&0xc0)!=0x80){터미널항목->긴부호없는값=0;글자번호(0xfffd);}
        if(터미널항목->긴부호없는값){터미널항목->부호없는결과=터미널항목->부호없는결과*64+(둘째값&63);if(--터미널항목->긴부호없는값==0)글자번호(터미널항목->부호없는결과<터미널항목->작은값||터미널항목->부호없는결과>0x10ffff||(터미널항목->부호없는결과>=0xd800&&터미널항목->부호없는결과<=0xdfff)?0xfffd:터미널항목->부호없는결과);}
        else if(둘째값<128)글자번호(둘째값);else if(둘째값>=0xc2&&둘째값<=0xf4){터미널항목->긴부호없는값=둘째값<0xe0?1:둘째값<0xf0?2:3;터미널항목->부호없는결과=둘째값&((1u<<(6-터미널항목->긴부호없는값))-1);터미널항목->작은값=터미널항목->긴부호없는값==1?128:터미널항목->긴부호없는값==2?2048:65536;}else 글자번호(0xfffd);
    }tural_farayse_njaru(1);
}
int 터미널대기(void){return 대기중!=0;}
/* 모서리 joopirdu: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int fonnditde_daasde=-1,잡은모서리,잡은가로,잡은세로,처음가로,처음세로,처음너비,처음높이;
static int 가리킨창(int 가로,int 세로) {
    for(int 차례=항목수-1;차례>=0;차례--){
        int 식별자=deggondiral_njaru[차례];터미널상태 *falanteere=&창들[식별자];
        if(가로>=(int)falanteere->가로좌표&&세로>=(int)falanteere->세로좌표&&
           가로<(int)(falanteere->가로좌표+falanteere->너비)&&세로<(int)(falanteere->세로좌표+falanteere->높이))return 식별자;
    }return -1;
}
static int 모서리찾기(int 식별자,int 가로,int 세로) {
    if(식별자<0)return 0;터미널상태 *falanteere=&창들[식별자];
    int 왼쪽=가로<(int)falanteere->가로좌표+8,오른쪽=가로>=(int)(falanteere->가로좌표+falanteere->너비)-8;
    int 위쪽=세로<(int)falanteere->세로좌표+8,아래쪽=세로>=(int)(falanteere->세로좌표+falanteere->높이)-8;
    return (왼쪽||오른쪽)&&(위쪽||아래쪽)?1+오른쪽+아래쪽*2:0;
}
static int 사이값(int njaru,int 최소,int 최대){return njaru<최소?최소:njaru>최대?최대:njaru;}
static void dirtinde_fonnditde(int 가로,int 세로) {
    터미널상태 *falanteere=&창들[fonnditde_daasde];int 왼쪽=처음가로,위쪽=처음세로,오른쪽=처음가로+처음너비,아래쪽=처음세로+처음높이;
    if(잡은모서리==1||잡은모서리==3)왼쪽=사이값(처음가로+가로-잡은가로,0,오른쪽-360);
    else 오른쪽=사이값(처음가로+처음너비+가로-잡은가로,왼쪽+360,보드화면너비());
    if(잡은모서리<=2)위쪽=사이값(처음세로+세로-잡은세로,34,아래쪽-216);
    else 아래쪽=사이값(처음세로+처음높이+세로-잡은세로,위쪽+216,보드화면높이());
    unsigned 열수=(오른쪽-왼쪽-24)/8,행수=(아래쪽-위쪽-56)/16;
    if(falanteere->열수!=열수||falanteere->행수!=행수){
        falanteere->크기바뀜=1;falanteere->열수=열수;falanteere->행수=행수;
        if(falanteere->열위치>=열수)falanteere->열위치=열수-1;
        if(falanteere->행위치>=falanteere->맨위+행수)falanteere->맨위=falanteere->행위치-행수+1;
        unsigned 한도=falanteere->맨위;if(한도>기록줄수-행수)한도=기록줄수-행수;
        if(falanteere->siirtinde_kelle>한도)falanteere->siirtinde_kelle=한도;
    }
    int 옛가로=falanteere->가로좌표,옛세로=falanteere->세로좌표,옛폭=falanteere->너비,옛길이=falanteere->높이;
    if(옛가로==왼쪽&&옛세로==위쪽&&옛폭==오른쪽-왼쪽&&옛길이==아래쪽-위쪽)return;
    falanteere->가로좌표=왼쪽;falanteere->세로좌표=위쪽;falanteere->너비=오른쪽-왼쪽;falanteere->높이=아래쪽-위쪽;
    창자리그리기(옛가로,옛세로,옛폭,옛길이,falanteere);
}
void 터미널가리킴(unsigned Yeeso,int 가로좌표,int 세로좌표){
    unsigned 눌림=Yeeso&~단추들;단추들=Yeeso;
    if(!biro_kollal){daasde_njaru=-1;fonnditde_daasde=-1;보드포인터(가로좌표,세로좌표,1);return;}
    if(!(Yeeso&1)){daasde_njaru=-1;fonnditde_daasde=-1;}
    if(fonnditde_daasde>=0&&!창들[fonnditde_daasde].살아있음)fonnditde_daasde=-1;
    if(daasde_njaru>=0&&!창들[daasde_njaru].살아있음)daasde_njaru=-1;
    if(fonnditde_daasde>=0){
        dirtinde_fonnditde(가로좌표,세로좌표);보드포인터(가로좌표,세로좌표,잡은모서리==1||잡은모서리==4?2:3);return;
    }
    보드포인터(가로좌표,세로좌표,1);
    if(daasde_njaru>=0){
        터미널상태 *falanteere=&창들[daasde_njaru];
        int 옛가로=falanteere->가로좌표,옛세로=falanteere->세로좌표;
        falanteere->가로좌표=사이값(가로좌표-끌기가로,0,보드화면너비()-falanteere->너비);
        falanteere->세로좌표=사이값(세로좌표-끌기세로,34,보드화면높이()-falanteere->높이);
        if(옛가로!=(int)falanteere->가로좌표||옛세로!=(int)falanteere->세로좌표)창자리그리기(옛가로,옛세로,falanteere->너비,falanteere->높이,falanteere);
        return;
    }
    extern int 화면덮음(int,int,int);
    if(화면덮음(초점,가로좌표,세로좌표)){화면가리킴(초점,눌림,가로좌표,세로좌표);return;}
    int 식별자=가리킨창(가로좌표,세로좌표),모서리=모서리찾기(식별자,가로좌표,세로좌표);
    if(모서리)보드포인터(가로좌표,세로좌표,모서리==1||모서리==4?2:3);
    if(눌림&1){
        if(모서리){
            터미널상태 *falanteere=&창들[식별자];fonnditde_daasde=식별자;잡은모서리=모서리;잡은가로=가로좌표;잡은세로=세로좌표;
            처음가로=falanteere->가로좌표;처음세로=falanteere->세로좌표;처음너비=falanteere->너비;처음높이=falanteere->높이;
            if(식별자!=초점)앞으로올리기(식별자);return;
        }
        if(세로좌표<32&&가로좌표>=6&&가로좌표<142){만들기();return;}
        if(세로좌표<32&&가로좌표>=154&&가로좌표<602){앞으로올리기((가로좌표-154)/112);return;}
        if(식별자>=0){
            터미널상태 *falanteere=&창들[식별자];
            if(세로좌표<(int)falanteere->세로좌표+30&&가로좌표>=(int)(falanteere->가로좌표+falanteere->너비)-32){uddude_falanteere(식별자);return;}
            if(식별자!=초점)앞으로올리기(식별자);
            if(세로좌표<(int)falanteere->세로좌표+30){daasde_njaru=식별자;끌기가로=가로좌표-falanteere->가로좌표;끌기세로=세로좌표-falanteere->세로좌표;}return;
        }
    }
    if(초점>=0&&(눌림&(8|16))){터미널항목=&창들[초점];if(눌림&8){unsigned 한도=터미널항목->맨위;if(한도>기록줄수-터미널항목->행수)한도=기록줄수-터미널항목->행수;터미널항목->siirtinde_kelle=터미널항목->siirtinde_kelle+9>한도?한도:터미널항목->siirtinde_kelle+9;}else 터미널항목->siirtinde_kelle=터미널항목->siirtinde_kelle<9?0:터미널항목->siirtinde_kelle-9;다시그리기();}
}
void 터미널바로가기키(unsigned 누름값){if(누름값==1)만들기();if(누름값==2&&항목수)앞으로올리기(deggondiral_njaru[0]);if(누름값==3)uddude_falanteere(초점);}
기계낱말 보드터미널(기계낱말 gollal){
    if(gollal==300){if(!창들[출력결과].살아있음)return 만들기();biro_kollal=1;다시그리기();return 0;}
    if(gollal==0){uddude_falanteere(초점);return 0;}if(gollal==1)return (uint32_t)만들기();if(gollal==2)return 초점>=0;
    if(gollal==9){biro_kollal=0;return 0;}if(gollal==7)return 항목수;if(gollal==10)return 초점+1;if(gollal==11)return 출력결과;
    if(gollal==13){터미널상태 *falanteere=&창들[출력결과];return falanteere->살아있음?(falanteere->행수<<16)|falanteere->열수:(19<<16)|68;}
    if(gollal==14){unsigned njaru=창들[출력결과].크기바뀜;창들[출력결과].크기바뀜=0;return njaru;}
    if(gollal==12){unsigned njaru=대기중;대기중=0;return njaru;}
    if(gollal>=20&&gollal<24)return 창들[gollal-20].살아있음;
    if(gollal>=100&&gollal<104){출력결과=gollal-100;터미널항목=&창들[출력결과];return 0;}
    if(gollal>=200&&gollal<204){앞으로올리기(gollal-200);return 0;}
    if(gollal==3){다시그리기();return 0;}터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return 0;
    if(gollal==4)festude_Haatumeere_loowdi();if(gollal==5||gollal==6){unsigned 이전=단추들;터미널가리킴(gollal==5?8:16,0,0);단추들=이전;}return 1;
}

extern __typeof__(보드터미널) board_terminal __attribute__((alias("보드터미널")));
extern __typeof__(터미널가리킴) terminal_pointer __attribute__((alias("터미널가리킴")));
extern __typeof__(터미널글자그림) terminal_glyph __attribute__((alias("터미널글자그림")));
extern __typeof__(터미널대기) terminal_pending __attribute__((alias("터미널대기")));
extern __typeof__(터미널바로가기키) terminal_hotkey __attribute__((alias("터미널바로가기키")));
extern __typeof__(터미널바이트) terminal_byte __attribute__((alias("터미널바이트")));
extern __typeof__(터미널입력방식) terminal_input_mode __attribute__((alias("터미널입력방식")));
