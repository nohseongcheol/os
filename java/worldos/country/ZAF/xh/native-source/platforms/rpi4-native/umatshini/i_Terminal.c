#include "../명명/기계연결이름.h"
#include "화면정보.h"
/* 자체 네 i_window 합성과 UTF-8 i_Terminal. 바뀐 영역의 완성 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t umatshini_Igama;
extern umatshini_Igama 보드화소(umatshini_Igama,umatshini_Igama,umatshini_Igama),보드화면기억공간(void);
extern void *memset(void *,int,size_t);
extern const unsigned char 터미널글꼴자료[];
#define 최대열수 237
#define 기록줄수 160
typedef struct {
    uint32_t 글자칸들[기록줄수][최대열수]; uint8_t 모양들[기록줄수][최대열수];
    unsigned Ububanzi,Umphakamo,열수,행수,크기바뀜;
    unsigned 살아있음,isilungelelanisi_x,세로좌표,행위치,열위치,맨위,ukuhambahamba_kokubhaliweyo,전경색,배경색,탈출상태,매개값[4],매개색인,저장행,저장열;
    unsigned 부호없는결과,긴부호없는값,작은값,대체화면,가리개보임;
} 터미널상태;
static 터미널상태 창들[4];
static int Ingqalelo=-1,출력결과,ulandelelwano_ixabiso[4],항목수,tsala_ixabiso=-1,끌기가로,끌기세로;
static unsigned 대기중,단추들,idesktophu_bona,한글입력;
static const uint32_t 색상들[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int 화면보임(int),화면가리킴(int,unsigned,int,int);
extern void 화면다시그림(int);
static 터미널상태 *터미널항목;
static unsigned 넓은글자(unsigned ikhowudi_yekharakhtha){return ikhowudi_yekharakhtha>=256?2:1;}
static void 사각영역(unsigned isilungelelanisi_x,unsigned 세로좌표,unsigned 너비값,unsigned 높이값,unsigned 색상){
    보드사각그림(isilungelelanisi_x,세로좌표,너비값,높이값,색상);
}
void 터미널글자그림(unsigned isilungelelanisi_x,unsigned 세로좌표,unsigned ikhowudi_yekharakhtha,unsigned 전경색,unsigned 배경색){
    unsigned Ububanzi=넓은글자(ikhowudi_yekharakhtha)*8;if(ikhowudi_yekharakhtha==0xffffffffu)return;
    int Ekhohlo=isilungelelanisi_x,위쪽=세로좌표,폭=Ububanzi,ubude_ixabiso=16;
    if(!보드그림범위(&Ekhohlo,&위쪽,&폭,&ubude_ixabiso))return;
    if(ikhowudi_yekharakhtha==' '){보드사각그림(Ekhohlo,위쪽,폭,ubude_ixabiso,배경색);return;}
    unsigned 색인=ikhowudi_yekharakhtha<65536?ikhowudi_yekharakhtha:ikhowudi_yekharakhtha>=0x1f600&&ikhowudi_yekharakhtha<0x1f650?65536+ikhowudi_yekharakhtha-0x1f600:0xfffd;
    const unsigned char *ifonti_ixabiso=터미널글꼴자료+색인*32;
    for(int umgca=위쪽;umgca<위쪽+ubude_ixabiso;umgca++){unsigned 비트들=ifonti_ixabiso[(umgca-세로좌표)*2]*256+ifonti_ixabiso[(umgca-세로좌표)*2+1];for(int isithuba_ufako_nkcukacha=Ekhohlo;isithuba_ufako_nkcukacha<Ekhohlo+폭;isithuba_ufako_nkcukacha++)보드화소(isithuba_ufako_nkcukacha,umgca,(비트들&(0x8000>>(isithuba_ufako_nkcukacha-isilungelelanisi_x)))?전경색:배경색);}
}
static void igama_itheyibhile(unsigned isilungelelanisi_x,unsigned 세로좌표,const char *uluhlu_lweekharektha_iingcombolo,unsigned 전경색,unsigned 배경색){while(*uluhlu_lweekharektha_iingcombolo){unsigned ikhowudi_yekharakhtha=(unsigned char)*uluhlu_lweekharektha_iingcombolo++, 남은수=0;if(ikhowudi_yekharakhtha>=0xc0){남은수=ikhowudi_yekharakhtha<0xe0?1:ikhowudi_yekharakhtha<0xf0?2:3;ikhowudi_yekharakhtha&=(1u<<(6-남은수))-1;while(남은수--&&*uluhlu_lweekharektha_iingcombolo)ikhowudi_yekharakhtha=(ikhowudi_yekharakhtha<<6)|((unsigned char)*uluhlu_lweekharektha_iingcombolo++&63);}터미널글자그림(isilungelelanisi_x,세로좌표,ikhowudi_yekharakhtha,전경색,배경색);isilungelelanisi_x+=넓은글자(ikhowudi_yekharakhtha)*8;}}
static unsigned 첫항목(void){return 터미널항목->맨위;}
static int 보이는지(void){return 터미널항목->살아있음&&Ingqalelo>=0&&터미널항목==&창들[Ingqalelo]&&!화면보임(Ingqalelo);}
static void 그리기(unsigned 행위치,unsigned 열위치){
    if(!보이는지()||행위치<첫항목()-터미널항목->ukuhambahamba_kokubhaliweyo||행위치>=첫항목()-터미널항목->ukuhambahamba_kokubhaliweyo+터미널항목->행수||열위치>=터미널항목->열수)return;
    unsigned ikhowudi_yekharakhtha=터미널항목->글자칸들[행위치%기록줄수][열위치],uluhlu_lweekharektha_iingcombolo=터미널항목->모양들[행위치%기록줄수][열위치];
    if(넓은글자(ikhowudi_yekharakhtha)==2&&열위치+1>=터미널항목->열수)ikhowudi_yekharakhtha=' ';
    터미널글자그림(터미널항목->isilungelelanisi_x+12+열위치*8,터미널항목->세로좌표+36+(행위치-첫항목()+터미널항목->ukuhambahamba_kokubhaliweyo)*16,ikhowudi_yekharakhtha?ikhowudi_yekharakhtha:' ',색상들[uluhlu_lweekharektha_iingcombolo&15],색상들[uluhlu_lweekharektha_iingcombolo>>4]);
}
static void ikharethi_ixabiso(int bonisa_i_window){if(!보이는지()||터미널항목->ukuhambahamba_kokubhaliweyo||터미널항목->열위치>=터미널항목->열수||터미널항목->행위치<터미널항목->맨위||터미널항목->행위치>=터미널항목->맨위+터미널항목->행수)return;
    if(!bonisa_i_window||!터미널항목->가리개보임)그리기(터미널항목->행위치,터미널항목->열위치);else 사각영역(터미널항목->isilungelelanisi_x+12+터미널항목->열위치*8,터미널항목->세로좌표+36+(터미널항목->행위치-터미널항목->맨위)*16+14,8,2,색상들[터미널항목->전경색]);}
static void Isiqulatho_ixabiso(void){
    사각영역(터미널항목->isilungelelanisi_x+12,터미널항목->세로좌표+36,터미널항목->열수*8,터미널항목->행수*16,색상들[0]);
    int 가로=터미널항목->isilungelelanisi_x+12,세로=터미널항목->세로좌표+36,폭=터미널항목->열수*8,ubude_ixabiso=터미널항목->행수*16;
    if(보드그림범위(&가로,&세로,&폭,&ubude_ixabiso)){
    unsigned 첫줄=(세로-터미널항목->세로좌표-36)/16,끝줄=(세로+ubude_ixabiso-터미널항목->세로좌표-36+15)/16;
    unsigned 첫칸=(가로-터미널항목->isilungelelanisi_x-12)/8,끝칸=(가로+폭-터미널항목->isilungelelanisi_x-12+7)/8;
    if(첫칸)첫칸--; /* 잘림 경계 왼쪽에서 시작한 두 isithuba_ufako_nkcukacha 글자도 그린다. */
    for(unsigned 반환값=첫줄;반환값<끝줄;반환값++)for(unsigned ikhowudi_yekharakhtha=첫칸;ikhowudi_yekharakhtha<끝칸;ikhowudi_yekharakhtha++){
        unsigned 행위치=첫항목()-터미널항목->ukuhambahamba_kokubhaliweyo+반환값,ikharakhtha_ixabiso=터미널항목->글자칸들[행위치%기록줄수][ikhowudi_yekharakhtha],uluhlu_lweekharektha_iingcombolo=터미널항목->모양들[행위치%기록줄수][ikhowudi_yekharakhtha];
        if(넓은글자(ikharakhtha_ixabiso)==2&&ikhowudi_yekharakhtha+1>=터미널항목->열수)ikharakhtha_ixabiso=' ';
        if((ikharakhtha_ixabiso==0||ikharakhtha_ixabiso==' ')&&(uluhlu_lweekharektha_iingcombolo>>4)==0)continue;
        터미널글자그림(터미널항목->isilungelelanisi_x+12+ikhowudi_yekharakhtha*8,터미널항목->세로좌표+36+반환값*16,ikharakhtha_ixabiso?ikharakhtha_ixabiso:' ',색상들[uluhlu_lweekharektha_iingcombolo&15],색상들[uluhlu_lweekharektha_iingcombolo>>4]);
    }}
    igama_itheyibhile(터미널항목->isilungelelanisi_x+12,터미널항목->세로좌표+터미널항목->Umphakamo-18,터미널항목->ukuhambahamba_kokubhaliweyo?"PgDn: recent output":터미널항목->Ububanzi>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);ikharethi_ixabiso(1);
}
static void 실행틀(int isalathisi_ixabiso){
    터미널항목=&창들[isalathisi_ixabiso];
    int 가로=터미널항목->isilungelelanisi_x,세로=터미널항목->세로좌표,폭=터미널항목->Ububanzi,ubude_ixabiso=터미널항목->Umphakamo;
    if(!보드그림범위(&가로,&세로,&폭,&ubude_ixabiso))return;
    사각영역(터미널항목->isilungelelanisi_x,터미널항목->세로좌표,터미널항목->Ububanzi,터미널항목->Umphakamo,0x403127);
    unsigned 색상=isalathisi_ixabiso==Ingqalelo?0x905020:0x604438;사각영역(터미널항목->isilungelelanisi_x,터미널항목->세로좌표,터미널항목->Ububanzi,30,색상);
    igama_itheyibhile(터미널항목->isilungelelanisi_x+12,터미널항목->세로좌표+7,"JKOROS Terminal",0xffffff,색상);
    char 수치[2]={(char)('1'+isalathisi_ixabiso),0};igama_itheyibhile(터미널항목->isilungelelanisi_x+148,터미널항목->세로좌표+7,수치,0xffffff,색상);
    igama_itheyibhile(터미널항목->isilungelelanisi_x+240,터미널항목->세로좌표+7,터미널항목->Ububanzi>=500?(한글입력?"[XH] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[XH]":"[EN]"),0xffffff,색상);
    사각영역(터미널항목->isilungelelanisi_x+터미널항목->Ububanzi-32,터미널항목->세로좌표+4,26,22,0x5555b8);igama_itheyibhile(터미널항목->isilungelelanisi_x+터미널항목->Ububanzi-24,터미널항목->세로좌표+7,"X",0xffffff,0x5555b8);
    Isiqulatho_ixabiso();
}
static void 장면그리기(void){
    if(!idesktophu_bona)return;사각영역(0,0,보드화면너비(),보드화면높이(),0x302018);사각영역(0,0,보드화면너비(),32,0x403127);
    사각영역(6,4,136,24,0x905020);igama_itheyibhile(14,8,"+ New terminal",0xffffff,0x905020);
    for(int 순번=0;순번<4;순번++)if(창들[순번].살아있음){unsigned ikhowudi_yekharakhtha=Ingqalelo==순번?0x905020:0x604438;사각영역(154+순번*112,4,106,24,ikhowudi_yekharakhtha);igama_itheyibhile(160+순번*112,8,"Terminal",0xffffff,ikhowudi_yekharakhtha);char uluhlu_lweekharektha_iingcombolo[2]={(char)('1'+순번),0};igama_itheyibhile(232+순번*112,8,uluhlu_lweekharektha_iingcombolo,0xffffff,ikhowudi_yekharakhtha);}
    if(!항목수)igama_itheyibhile(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int 순번=0;순번<항목수;순번++)실행틀(ulandelelwano_ixabiso[순번]);화면다시그림(Ingqalelo);터미널항목=&창들[출력결과];
}
static void 영역그리기(int 가로,int 세로,int 폭,int ubude_ixabiso){
    if(!idesktophu_bona||!보드그림범위(&가로,&세로,&폭,&ubude_ixabiso))return;
    for(int umgca=세로;umgca<세로+ubude_ixabiso;umgca+=32){
        int 띠높이=세로+ubude_ixabiso-umgca;if(띠높이>32)띠높이=32;
        if(보드그림시작(가로,umgca,폭,띠높이)){장면그리기();보드그림마침();}
    }
}
static void 다시그리기(void){영역그리기(0,0,보드화면너비(),보드화면높이());}
/* 서로 겹치지 않는 새 i_window 영역과 이전 자리의 네 띠를 복구한다. */
static void 창자리그리기(int 가로,int 세로,int 폭,int ubude_ixabiso,터미널상태 *i_window){
    int Ekhohlo=가로>(int)i_window->isilungelelanisi_x?가로:(int)i_window->isilungelelanisi_x;
    int 위쪽=세로>(int)i_window->세로좌표?세로:(int)i_window->세로좌표;
    int Ekunene=가로+폭<(int)(i_window->isilungelelanisi_x+i_window->Ububanzi)?가로+폭:(int)(i_window->isilungelelanisi_x+i_window->Ububanzi);
    int 아래쪽=세로+ubude_ixabiso<(int)(i_window->세로좌표+i_window->Umphakamo)?세로+ubude_ixabiso:(int)(i_window->세로좌표+i_window->Umphakamo);
    영역그리기(i_window->isilungelelanisi_x,i_window->세로좌표,i_window->Ububanzi,i_window->Umphakamo);
    if(Ekhohlo>=Ekunene||위쪽>=아래쪽){영역그리기(가로,세로,폭,ubude_ixabiso);return;}
    영역그리기(가로,세로,폭,위쪽-세로);
    영역그리기(가로,아래쪽,폭,세로+ubude_ixabiso-아래쪽);
    영역그리기(가로,위쪽,Ekhohlo-가로,아래쪽-위쪽);
    영역그리기(Ekunene,위쪽,가로+폭-Ekunene,아래쪽-위쪽);
}
static void 초점알리기(void){대기중=(대기중&~15u)|(unsigned)(Ingqalelo+1)|0x10000;}
void 터미널입력방식(unsigned 한글여부){
    한글입력=한글여부!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Ingqalelo>=0){
        터미널상태 *i_window_ufako_nkcukacha=&창들[Ingqalelo];
        igama_itheyibhile(i_window_ufako_nkcukacha->isilungelelanisi_x+240,i_window_ufako_nkcukacha->세로좌표+7,i_window_ufako_nkcukacha->Ububanzi>=500?(한글입력?"[XH] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[XH]":"[EN]"),0xffffff,0x905020);
    }
}
static void 앞으로올리기(int isalathisi_ixabiso){if(isalathisi_ixabiso<0||isalathisi_ixabiso>=4||!창들[isalathisi_ixabiso].살아있음)return;int 현재위치=0;while(현재위치<항목수&&ulandelelwano_ixabiso[현재위치]!=isalathisi_ixabiso)현재위치++;for(;현재위치+1<항목수;현재위치++)ulandelelwano_ixabiso[현재위치]=ulandelelwano_ixabiso[현재위치+1];ulandelelwano_ixabiso[항목수-1]=isalathisi_ixabiso;Ingqalelo=isalathisi_ixabiso;초점알리기();다시그리기();}
static void 빈칸채우기(unsigned 행위치){for(unsigned ikhowudi_yekharakhtha=0;ikhowudi_yekharakhtha<최대열수;ikhowudi_yekharakhtha++){터미널항목->글자칸들[행위치%기록줄수][ikhowudi_yekharakhtha]=0;터미널항목->모양들[행위치%기록줄수][ikhowudi_yekharakhtha]=터미널항목->전경색|(터미널항목->배경색<<4);}}
static void susa_i_TOC(void){터미널항목->행위치=터미널항목->열위치=터미널항목->맨위=터미널항목->ukuhambahamba_kokubhaliweyo=0;for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);if(보이는지())Isiqulatho_ixabiso();}
static int yila_ufako_nkcukacha(void){
    if(!보드화면기억공간())return -19;int isalathisi_ixabiso=0;while(isalathisi_ixabiso<4&&창들[isalathisi_ixabiso].살아있음)isalathisi_ixabiso++;if(isalathisi_ixabiso==4)return -28;
    idesktophu_bona=1;터미널항목=&창들[isalathisi_ixabiso];memset(터미널항목,0,sizeof(*터미널항목));터미널항목->살아있음=1;터미널항목->Ububanzi=568;터미널항목->Umphakamo=360;터미널항목->열수=68;터미널항목->행수=19;터미널항목->isilungelelanisi_x=12+isalathisi_ixabiso*16;터미널항목->세로좌표=48+isalathisi_ixabiso*18;터미널항목->전경색=7;터미널항목->가리개보임=1;
    for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);ulandelelwano_ixabiso[항목수++]=isalathisi_ixabiso;Ingqalelo=isalathisi_ixabiso;대기중|=1u<<(4+isalathisi_ixabiso);초점알리기();다시그리기();return isalathisi_ixabiso+1;
}
static void vala_i_window(int isalathisi_ixabiso){
    if(isalathisi_ixabiso<0||isalathisi_ixabiso>=4||!창들[isalathisi_ixabiso].살아있음)return;창들[isalathisi_ixabiso].살아있음=0;대기중|=1u<<(8+isalathisi_ixabiso);
    int 현재위치=0;while(현재위치<항목수&&ulandelelwano_ixabiso[현재위치]!=isalathisi_ixabiso)현재위치++;for(;현재위치+1<항목수;현재위치++)ulandelelwano_ixabiso[현재위치]=ulandelelwano_ixabiso[현재위치+1];항목수--;
    if(Ingqalelo==isalathisi_ixabiso)Ingqalelo=항목수?ulandelelwano_ixabiso[항목수-1]:-1;초점알리기();다시그리기();
}
static void 줄바꿈(void){터미널항목->열위치=0;터미널항목->행위치++;if(터미널항목->행위치>=터미널항목->맨위+터미널항목->행수){터미널항목->맨위++;빈칸채우기(터미널항목->행위치);if(보이는지())Isiqulatho_ixabiso();}}
static void ikhowudi_yekharakhtha_451f2815(unsigned ikhowudi_yekharakhtha){
    if(ikhowudi_yekharakhtha==13){터미널항목->열위치=0;return;}if(ikhowudi_yekharakhtha==10){줄바꿈();return;}if(ikhowudi_yekharakhtha==8){if(터미널항목->열위치)터미널항목->열위치--;return;}
    if(ikhowudi_yekharakhtha==9){unsigned 개수=8-터미널항목->열위치%8;while(개수--)ikhowudi_yekharakhtha_451f2815(' ');return;}if(ikhowudi_yekharakhtha<32||ikhowudi_yekharakhtha==127)return;
    unsigned 너비값=넓은글자(ikhowudi_yekharakhtha);if(터미널항목->열위치+너비값>터미널항목->열수)줄바꿈();
    if(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]==0xffffffffu&&터미널항목->열위치){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치-1]=' ';그리기(터미널항목->행위치,터미널항목->열위치-1);}
    if(넓은글자(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치])==2&&터미널항목->열위치+1<터미널항목->열수){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=' ';그리기(터미널항목->행위치,터미널항목->열위치+1);}
    터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]=ikhowudi_yekharakhtha;터미널항목->모양들[터미널항목->행위치%기록줄수][터미널항목->열위치]=터미널항목->전경색|(터미널항목->배경색<<4);
    if(너비값==2)터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=0xffffffffu;
    그리기(터미널항목->행위치,터미널항목->열위치);터미널항목->열위치+=너비값;
}
static void isibambi_isilawuli_ULANDELELWANO(unsigned ikhowudi_yekharakhtha){
    unsigned 개수=터미널항목->매개값[0]?터미널항목->매개값[0]:1;
    if(ikhowudi_yekharakhtha=='m')for(unsigned 순번=0;순번<=터미널항목->매개색인;순번++){unsigned 자료위치=터미널항목->매개값[순번];if(!자료위치){터미널항목->전경색=7;터미널항목->배경색=0;}if(자료위치==1&&터미널항목->전경색<8)터미널항목->전경색+=8;if(자료위치==7){unsigned 유지=터미널항목->전경색;터미널항목->전경색=터미널항목->배경색;터미널항목->배경색=유지;}if(자료위치>=30&&자료위치<=37)터미널항목->전경색=자료위치-30;if(자료위치>=90&&자료위치<=97)터미널항목->전경색=자료위치-90+8;if(자료위치>=40&&자료위치<=47)터미널항목->배경색=자료위치-40;if(자료위치>=100&&자료위치<=107)터미널항목->배경색=자료위치-100+8;if(자료위치==39)터미널항목->전경색=7;if(자료위치==49)터미널항목->배경색=0;}
    if(ikhowudi_yekharakhtha=='J'&&(터미널항목->매개값[0]==2||터미널항목->매개값[0]==3))susa_i_TOC();
    if(ikhowudi_yekharakhtha=='K'){unsigned 출발위치=터미널항목->매개값[0]==2?0:터미널항목->열위치,도착위치=터미널항목->매개값[0]==1?터미널항목->열위치+1:터미널항목->열수;if(터미널항목->매개값[0]==1)출발위치=0;for(unsigned 순번=출발위치;순번<도착위치&&순번<터미널항목->열수;순번++){
        unsigned umqolo_ixabiso=터미널항목->행위치%기록줄수,ikharakhtha_ixabiso=터미널항목->글자칸들[umqolo_ixabiso][순번],imilo_ixabiso=터미널항목->전경색|(터미널항목->배경색<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 ifonti_ixabiso 화소를 되풀이해 칠하지 않는다. */
        int 바뀜=(ikharakhtha_ixabiso!=0&&ikharakhtha_ixabiso!=' ')||터미널항목->모양들[umqolo_ixabiso][순번]!=imilo_ixabiso;
        터미널항목->글자칸들[umqolo_ixabiso][순번]=' ';터미널항목->모양들[umqolo_ixabiso][순번]=imilo_ixabiso;
        if(바뀜)그리기(터미널항목->행위치,순번);
    }}
    if(ikhowudi_yekharakhtha=='D')터미널항목->열위치=개수>터미널항목->열위치?0:터미널항목->열위치-개수;if(ikhowudi_yekharakhtha=='C')터미널항목->열위치=터미널항목->열위치+개수>=터미널항목->열수?터미널항목->열수-1:터미널항목->열위치+개수;
    if(ikhowudi_yekharakhtha=='G')터미널항목->열위치=개수>터미널항목->열수?터미널항목->열수-1:개수-1;if(ikhowudi_yekharakhtha=='A')터미널항목->행위치=개수>터미널항목->행위치-터미널항목->맨위?터미널항목->맨위:터미널항목->행위치-개수;
    if(ikhowudi_yekharakhtha=='B')터미널항목->행위치=터미널항목->행위치+개수>=터미널항목->맨위+터미널항목->행수?터미널항목->맨위+터미널항목->행수-1:터미널항목->행위치+개수;
    if(ikhowudi_yekharakhtha=='H'||ikhowudi_yekharakhtha=='f'){터미널항목->행위치=터미널항목->맨위+(개수>터미널항목->행수?터미널항목->행수:개수)-1;unsigned isilungelelanisi_x=터미널항목->매개값[1]?터미널항목->매개값[1]:1;터미널항목->열위치=(isilungelelanisi_x>터미널항목->열수?터미널항목->열수:isilungelelanisi_x)-1;}
    if(ikhowudi_yekharakhtha=='s'){터미널항목->저장행=터미널항목->행위치;터미널항목->저장열=터미널항목->열위치;}if(ikhowudi_yekharakhtha=='u'){터미널항목->행위치=터미널항목->저장행;터미널항목->열위치=터미널항목->저장열<터미널항목->열수?터미널항목->저장열:터미널항목->열수-1;}
    if((ikhowudi_yekharakhtha=='h'||ikhowudi_yekharakhtha=='l')&&터미널항목->매개값[0]==25)터미널항목->가리개보임=ikhowudi_yekharakhtha=='h';
}
void 터미널바이트(unsigned 둘째값){
    터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return;ikharethi_ixabiso(0);if(터미널항목->ukuhambahamba_kokubhaliweyo){터미널항목->ukuhambahamba_kokubhaliweyo=0;if(보이는지())Isiqulatho_ixabiso();}
    if(터미널항목->탈출상태==1){터미널항목->탈출상태=둘째값=='['?2:0;터미널항목->매개색인=0;for(unsigned 순번=0;순번<4;순번++)터미널항목->매개값[순번]=0;}
    else if(터미널항목->탈출상태==2){if(둘째값=='?'){}else if(둘째값>='0'&&둘째값<='9'){if(터미널항목->매개값[터미널항목->매개색인]<10000)터미널항목->매개값[터미널항목->매개색인]=터미널항목->매개값[터미널항목->매개색인]*10+둘째값-'0';}else if(둘째값==';'&&터미널항목->매개색인<3)터미널항목->매개색인++;else{isibambi_isilawuli_ULANDELELWANO(둘째값);터미널항목->탈출상태=0;}}
    else if(둘째값==27){터미널항목->긴부호없는값=0;터미널항목->탈출상태=1;}else{
        if(터미널항목->긴부호없는값&&(둘째값&0xc0)!=0x80){터미널항목->긴부호없는값=0;ikhowudi_yekharakhtha_451f2815(0xfffd);}
        if(터미널항목->긴부호없는값){터미널항목->부호없는결과=터미널항목->부호없는결과*64+(둘째값&63);if(--터미널항목->긴부호없는값==0)ikhowudi_yekharakhtha_451f2815(터미널항목->부호없는결과<터미널항목->작은값||터미널항목->부호없는결과>0x10ffff||(터미널항목->부호없는결과>=0xd800&&터미널항목->부호없는결과<=0xdfff)?0xfffd:터미널항목->부호없는결과);}
        else if(둘째값<128)ikhowudi_yekharakhtha_451f2815(둘째값);else if(둘째값>=0xc2&&둘째값<=0xf4){터미널항목->긴부호없는값=둘째값<0xe0?1:둘째값<0xf0?2:3;터미널항목->부호없는결과=둘째값&((1u<<(6-터미널항목->긴부호없는값))-1);터미널항목->작은값=터미널항목->긴부호없는값==1?128:터미널항목->긴부호없는값==2?2048:65536;}else ikhowudi_yekharakhtha_451f2815(0xfffd);
    }ikharethi_ixabiso(1);
}
int 터미널대기(void){return 대기중!=0;}
/* 모서리 indeksa: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int khangela_kwakhona_ubungakanani_tsala=-1,잡은모서리,잡은가로,잡은세로,처음가로,처음세로,처음너비,처음높이;
static int 가리킨창(int 가로,int 세로) {
    for(int ULANDELELWANO_ixabiso=항목수-1;ULANDELELWANO_ixabiso>=0;ULANDELELWANO_ixabiso--){
        int isalathisi_ixabiso=ulandelelwano_ixabiso[ULANDELELWANO_ixabiso];터미널상태 *i_window=&창들[isalathisi_ixabiso];
        if(가로>=(int)i_window->isilungelelanisi_x&&세로>=(int)i_window->세로좌표&&
           가로<(int)(i_window->isilungelelanisi_x+i_window->Ububanzi)&&세로<(int)(i_window->세로좌표+i_window->Umphakamo))return isalathisi_ixabiso;
    }return -1;
}
static int 모서리찾기(int isalathisi_ixabiso,int 가로,int 세로) {
    if(isalathisi_ixabiso<0)return 0;터미널상태 *i_window=&창들[isalathisi_ixabiso];
    int Ekhohlo=가로<(int)i_window->isilungelelanisi_x+8,Ekunene=가로>=(int)(i_window->isilungelelanisi_x+i_window->Ububanzi)-8;
    int 위쪽=세로<(int)i_window->세로좌표+8,아래쪽=세로>=(int)(i_window->세로좌표+i_window->Umphakamo)-8;
    return (Ekhohlo||Ekunene)&&(위쪽||아래쪽)?1+Ekunene+아래쪽*2:0;
}
static int umahluli_ixabiso(int ixabiso,int Okona_kuncinci,int Okona_kuninzi){return ixabiso<Okona_kuncinci?Okona_kuncinci:ixabiso>Okona_kuninzi?Okona_kuninzi:ixabiso;}
static void fudusa_khangela_kwakhona_ubungakanani(int 가로,int 세로) {
    터미널상태 *i_window=&창들[khangela_kwakhona_ubungakanani_tsala];int Ekhohlo=처음가로,위쪽=처음세로,Ekunene=처음가로+처음너비,아래쪽=처음세로+처음높이;
    if(잡은모서리==1||잡은모서리==3)Ekhohlo=umahluli_ixabiso(처음가로+가로-잡은가로,0,Ekunene-360);
    else Ekunene=umahluli_ixabiso(처음가로+처음너비+가로-잡은가로,Ekhohlo+360,보드화면너비());
    if(잡은모서리<=2)위쪽=umahluli_ixabiso(처음세로+세로-잡은세로,34,아래쪽-216);
    else 아래쪽=umahluli_ixabiso(처음세로+처음높이+세로-잡은세로,위쪽+216,보드화면높이());
    unsigned 열수=(Ekunene-Ekhohlo-24)/8,행수=(아래쪽-위쪽-56)/16;
    if(i_window->열수!=열수||i_window->행수!=행수){
        i_window->크기바뀜=1;i_window->열수=열수;i_window->행수=행수;
        if(i_window->열위치>=열수)i_window->열위치=열수-1;
        if(i_window->행위치>=i_window->맨위+행수)i_window->맨위=i_window->행위치-행수+1;
        unsigned 한도=i_window->맨위;if(한도>기록줄수-행수)한도=기록줄수-행수;
        if(i_window->ukuhambahamba_kokubhaliweyo>한도)i_window->ukuhambahamba_kokubhaliweyo=한도;
    }
    int 옛가로=i_window->isilungelelanisi_x,옛세로=i_window->세로좌표,옛폭=i_window->Ububanzi,옛길이=i_window->Umphakamo;
    if(옛가로==Ekhohlo&&옛세로==위쪽&&옛폭==Ekunene-Ekhohlo&&옛길이==아래쪽-위쪽)return;
    i_window->isilungelelanisi_x=Ekhohlo;i_window->세로좌표=위쪽;i_window->Ububanzi=Ekunene-Ekhohlo;i_window->Umphakamo=아래쪽-위쪽;
    창자리그리기(옛가로,옛세로,옛폭,옛길이,i_window);
}
void 터미널가리킴(unsigned Elandelayo,int isilungelelanisi_x,int 세로좌표){
    unsigned 눌림=Elandelayo&~단추들;단추들=Elandelayo;
    if(!idesktophu_bona){tsala_ixabiso=-1;khangela_kwakhona_ubungakanani_tsala=-1;보드포인터(isilungelelanisi_x,세로좌표,1);return;}
    if(!(Elandelayo&1)){tsala_ixabiso=-1;khangela_kwakhona_ubungakanani_tsala=-1;}
    if(khangela_kwakhona_ubungakanani_tsala>=0&&!창들[khangela_kwakhona_ubungakanani_tsala].살아있음)khangela_kwakhona_ubungakanani_tsala=-1;
    if(tsala_ixabiso>=0&&!창들[tsala_ixabiso].살아있음)tsala_ixabiso=-1;
    if(khangela_kwakhona_ubungakanani_tsala>=0){
        fudusa_khangela_kwakhona_ubungakanani(isilungelelanisi_x,세로좌표);보드포인터(isilungelelanisi_x,세로좌표,잡은모서리==1||잡은모서리==4?2:3);return;
    }
    보드포인터(isilungelelanisi_x,세로좌표,1);
    if(tsala_ixabiso>=0){
        터미널상태 *i_window=&창들[tsala_ixabiso];
        int 옛가로=i_window->isilungelelanisi_x,옛세로=i_window->세로좌표;
        i_window->isilungelelanisi_x=umahluli_ixabiso(isilungelelanisi_x-끌기가로,0,보드화면너비()-i_window->Ububanzi);
        i_window->세로좌표=umahluli_ixabiso(세로좌표-끌기세로,34,보드화면높이()-i_window->Umphakamo);
        if(옛가로!=(int)i_window->isilungelelanisi_x||옛세로!=(int)i_window->세로좌표)창자리그리기(옛가로,옛세로,i_window->Ububanzi,i_window->Umphakamo,i_window);
        return;
    }
    extern int 화면덮음(int,int,int);
    if(화면덮음(Ingqalelo,isilungelelanisi_x,세로좌표)){화면가리킴(Ingqalelo,눌림,isilungelelanisi_x,세로좌표);return;}
    int isalathisi_ixabiso=가리킨창(isilungelelanisi_x,세로좌표),모서리=모서리찾기(isalathisi_ixabiso,isilungelelanisi_x,세로좌표);
    if(모서리)보드포인터(isilungelelanisi_x,세로좌표,모서리==1||모서리==4?2:3);
    if(눌림&1){
        if(모서리){
            터미널상태 *i_window=&창들[isalathisi_ixabiso];khangela_kwakhona_ubungakanani_tsala=isalathisi_ixabiso;잡은모서리=모서리;잡은가로=isilungelelanisi_x;잡은세로=세로좌표;
            처음가로=i_window->isilungelelanisi_x;처음세로=i_window->세로좌표;처음너비=i_window->Ububanzi;처음높이=i_window->Umphakamo;
            if(isalathisi_ixabiso!=Ingqalelo)앞으로올리기(isalathisi_ixabiso);return;
        }
        if(세로좌표<32&&isilungelelanisi_x>=6&&isilungelelanisi_x<142){yila_ufako_nkcukacha();return;}
        if(세로좌표<32&&isilungelelanisi_x>=154&&isilungelelanisi_x<602){앞으로올리기((isilungelelanisi_x-154)/112);return;}
        if(isalathisi_ixabiso>=0){
            터미널상태 *i_window=&창들[isalathisi_ixabiso];
            if(세로좌표<(int)i_window->세로좌표+30&&isilungelelanisi_x>=(int)(i_window->isilungelelanisi_x+i_window->Ububanzi)-32){vala_i_window(isalathisi_ixabiso);return;}
            if(isalathisi_ixabiso!=Ingqalelo)앞으로올리기(isalathisi_ixabiso);
            if(세로좌표<(int)i_window->세로좌표+30){tsala_ixabiso=isalathisi_ixabiso;끌기가로=isilungelelanisi_x-i_window->isilungelelanisi_x;끌기세로=세로좌표-i_window->세로좌표;}return;
        }
    }
    if(Ingqalelo>=0&&(눌림&(8|16))){터미널항목=&창들[Ingqalelo];if(눌림&8){unsigned 한도=터미널항목->맨위;if(한도>기록줄수-터미널항목->행수)한도=기록줄수-터미널항목->행수;터미널항목->ukuhambahamba_kokubhaliweyo=터미널항목->ukuhambahamba_kokubhaliweyo+9>한도?한도:터미널항목->ukuhambahamba_kokubhaliweyo+9;}else 터미널항목->ukuhambahamba_kokubhaliweyo=터미널항목->ukuhambahamba_kokubhaliweyo<9?0:터미널항목->ukuhambahamba_kokubhaliweyo-9;다시그리기();}
}
void 터미널바로가기키(unsigned 누름값){if(누름값==1)yila_ufako_nkcukacha();if(누름값==2&&항목수)앞으로올리기(ulandelelwano_ixabiso[0]);if(누름값==3)vala_i_window(Ingqalelo);}
umatshini_Igama 보드터미널(umatshini_Igama Intshukumo){
    if(Intshukumo==300){if(!창들[출력결과].살아있음)return yila_ufako_nkcukacha();idesktophu_bona=1;다시그리기();return 0;}
    if(Intshukumo==0){vala_i_window(Ingqalelo);return 0;}if(Intshukumo==1)return (uint32_t)yila_ufako_nkcukacha();if(Intshukumo==2)return Ingqalelo>=0;
    if(Intshukumo==9){idesktophu_bona=0;return 0;}if(Intshukumo==7)return 항목수;if(Intshukumo==10)return Ingqalelo+1;if(Intshukumo==11)return 출력결과;
    if(Intshukumo==13){터미널상태 *i_window=&창들[출력결과];return i_window->살아있음?(i_window->행수<<16)|i_window->열수:(19<<16)|68;}
    if(Intshukumo==14){unsigned ixabiso=창들[출력결과].크기바뀜;창들[출력결과].크기바뀜=0;return ixabiso;}
    if(Intshukumo==12){unsigned ixabiso=대기중;대기중=0;return ixabiso;}
    if(Intshukumo>=20&&Intshukumo<24)return 창들[Intshukumo-20].살아있음;
    if(Intshukumo>=100&&Intshukumo<104){출력결과=Intshukumo-100;터미널항목=&창들[출력결과];return 0;}
    if(Intshukumo>=200&&Intshukumo<204){앞으로올리기(Intshukumo-200);return 0;}
    if(Intshukumo==3){다시그리기();return 0;}터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return 0;
    if(Intshukumo==4)susa_i_TOC();if(Intshukumo==5||Intshukumo==6){unsigned 이전=단추들;터미널가리킴(Intshukumo==5?8:16,0,0);단추들=이전;}return 1;
}

extern __typeof__(보드터미널) board_terminal __attribute__((alias("보드터미널")));
extern __typeof__(터미널가리킴) terminal_pointer __attribute__((alias("터미널가리킴")));
extern __typeof__(터미널글자그림) terminal_glyph __attribute__((alias("터미널글자그림")));
extern __typeof__(터미널대기) terminal_pending __attribute__((alias("터미널대기")));
extern __typeof__(터미널바로가기키) terminal_hotkey __attribute__((alias("터미널바로가기키")));
extern __typeof__(터미널바이트) terminal_byte __attribute__((alias("터미널바이트")));
extern __typeof__(터미널입력방식) terminal_input_mode __attribute__((alias("터미널입력방식")));
