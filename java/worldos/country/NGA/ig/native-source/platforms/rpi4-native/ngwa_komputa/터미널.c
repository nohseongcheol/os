#include "../명명/기계연결이름.h"
#include "화면정보.h"
/* 자체 네 windò 합성과 UTF-8 터미널. 바뀐 영역의 완성 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t ngwa_komputa_Mkpụrụokwu;
extern ngwa_komputa_Mkpụrụokwu 보드화소(ngwa_komputa_Mkpụrụokwu,ngwa_komputa_Mkpụrụokwu,ngwa_komputa_Mkpụrụokwu),보드화면기억공간(void);
extern void *memset(void *,int,size_t);
extern const unsigned char 터미널글꼴자료[];
#define 최대열수 237
#define 기록줄수 160
typedef struct {
    uint32_t 글자칸들[기록줄수][최대열수]; uint8_t 모양들[기록줄수][최대열수];
    unsigned obosara,Ogo_Ogologo,열수,행수,크기바뀜;
    unsigned 살아있음,ngakọrịta_x,세로좌표,행위치,열위치,맨위,kpụgharịa,전경색,배경색,탈출상태,매개값[4],매개색인,저장행,저장열;
    unsigned 부호없는결과,긴부호없는값,작은값,대체화면,가리개보임;
} 터미널상태;
static 터미널상태 창들[4];
static int Mgbadoanya=-1,출력결과,ùsòrò_valuu[4],항목수,dọkpụrụ_valuu=-1,끌기가로,끌기세로;
static unsigned 대기중,단추들,desktọpụ_lèe,한글입력;
static const uint32_t 색상들[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int 화면보임(int),화면가리킴(int,unsigned,int,int);
extern void 화면다시그림(int);
static 터미널상태 *터미널항목;
static unsigned 넓은글자(unsigned koòdù_nkeakàrà){return koòdù_nkeakàrà>=256?2:1;}
static void 사각영역(unsigned ngakọrịta_x,unsigned 세로좌표,unsigned 너비값,unsigned 높이값,unsigned 색상){
    보드사각그림(ngakọrịta_x,세로좌표,너비값,높이값,색상);
}
void 터미널글자그림(unsigned ngakọrịta_x,unsigned 세로좌표,unsigned koòdù_nkeakàrà,unsigned 전경색,unsigned 배경색){
    unsigned obosara=넓은글자(koòdù_nkeakàrà)*8;if(koòdù_nkeakàrà==0xffffffffu)return;
    int 왼쪽=ngakọrịta_x,위쪽=세로좌표,폭=obosara,ogologo_valuu=16;
    if(!보드그림범위(&왼쪽,&위쪽,&폭,&ogologo_valuu))return;
    if(koòdù_nkeakàrà==' '){보드사각그림(왼쪽,위쪽,폭,ogologo_valuu,배경색);return;}
    unsigned 색인=koòdù_nkeakàrà<65536?koòdù_nkeakàrà:koòdù_nkeakàrà>=0x1f600&&koòdù_nkeakàrà<0x1f650?65536+koòdù_nkeakàrà-0x1f600:0xfffd;
    const unsigned char *ọnụndèe_valuu=터미널글꼴자료+색인*32;
    for(int ahịrī=위쪽;ahịrī<위쪽+ogologo_valuu;ahịrī++){unsigned 비트들=ọnụndèe_valuu[(ahịrī-세로좌표)*2]*256+ọnụndèe_valuu[(ahịrī-세로좌표)*2+1];for(int oghere_ndebà=왼쪽;oghere_ndebà<왼쪽+폭;oghere_ndebà++)보드화소(oghere_ndebà,ahịrī,(비트들&(0x8000>>(oghere_ndebà-ngakọrịta_x)))?전경색:배경색);}
}
static void akara_ahà_tebùl(unsigned ngakọrịta_x,unsigned 세로좌표,const char *ùsòròokwū_datà,unsigned 전경색,unsigned 배경색){while(*ùsòròokwū_datà){unsigned koòdù_nkeakàrà=(unsigned char)*ùsòròokwū_datà++, 남은수=0;if(koòdù_nkeakàrà>=0xc0){남은수=koòdù_nkeakàrà<0xe0?1:koòdù_nkeakàrà<0xf0?2:3;koòdù_nkeakàrà&=(1u<<(6-남은수))-1;while(남은수--&&*ùsòròokwū_datà)koòdù_nkeakàrà=(koòdù_nkeakàrà<<6)|((unsigned char)*ùsòròokwū_datà++&63);}터미널글자그림(ngakọrịta_x,세로좌표,koòdù_nkeakàrà,전경색,배경색);ngakọrịta_x+=넓은글자(koòdù_nkeakàrà)*8;}}
static unsigned 첫항목(void){return 터미널항목->맨위;}
static int 보이는지(void){return 터미널항목->살아있음&&Mgbadoanya>=0&&터미널항목==&창들[Mgbadoanya]&&!화면보임(Mgbadoanya);}
static void 그리기(unsigned 행위치,unsigned 열위치){
    if(!보이는지()||행위치<첫항목()-터미널항목->kpụgharịa||행위치>=첫항목()-터미널항목->kpụgharịa+터미널항목->행수||열위치>=터미널항목->열수)return;
    unsigned koòdù_nkeakàrà=터미널항목->글자칸들[행위치%기록줄수][열위치],ùsòròokwū_datà=터미널항목->모양들[행위치%기록줄수][열위치];
    if(넓은글자(koòdù_nkeakàrà)==2&&열위치+1>=터미널항목->열수)koòdù_nkeakàrà=' ';
    터미널글자그림(터미널항목->ngakọrịta_x+12+열위치*8,터미널항목->세로좌표+36+(행위치-첫항목()+터미널항목->kpụgharịa)*16,koòdù_nkeakàrà?koòdù_nkeakàrà:' ',색상들[ùsòròokwū_datà&15],색상들[ùsòròokwū_datà>>4]);
}
static void akàràntibànye_valuu(int gòsi_windò){if(!보이는지()||터미널항목->kpụgharịa||터미널항목->열위치>=터미널항목->열수||터미널항목->행위치<터미널항목->맨위||터미널항목->행위치>=터미널항목->맨위+터미널항목->행수)return;
    if(!gòsi_windò||!터미널항목->가리개보임)그리기(터미널항목->행위치,터미널항목->열위치);else 사각영역(터미널항목->ngakọrịta_x+12+터미널항목->열위치*8,터미널항목->세로좌표+36+(터미널항목->행위치-터미널항목->맨위)*16+14,8,2,색상들[터미널항목->전경색]);}
static void ndịnà_valuu(void){
    사각영역(터미널항목->ngakọrịta_x+12,터미널항목->세로좌표+36,터미널항목->열수*8,터미널항목->행수*16,색상들[0]);
    int 가로=터미널항목->ngakọrịta_x+12,세로=터미널항목->세로좌표+36,폭=터미널항목->열수*8,ogologo_valuu=터미널항목->행수*16;
    if(보드그림범위(&가로,&세로,&폭,&ogologo_valuu)){
    unsigned 첫줄=(세로-터미널항목->세로좌표-36)/16,끝줄=(세로+ogologo_valuu-터미널항목->세로좌표-36+15)/16;
    unsigned 첫칸=(가로-터미널항목->ngakọrịta_x-12)/8,끝칸=(가로+폭-터미널항목->ngakọrịta_x-12+7)/8;
    if(첫칸)첫칸--; /* 잘림 경계 왼쪽에서 시작한 두 oghere_ndebà 글자도 그린다. */
    for(unsigned 반환값=첫줄;반환값<끝줄;반환값++)for(unsigned koòdù_nkeakàrà=첫칸;koòdù_nkeakàrà<끝칸;koòdù_nkeakàrà++){
        unsigned 행위치=첫항목()-터미널항목->kpụgharịa+반환값,mkpụrụedemede_valuu=터미널항목->글자칸들[행위치%기록줄수][koòdù_nkeakàrà],ùsòròokwū_datà=터미널항목->모양들[행위치%기록줄수][koòdù_nkeakàrà];
        if(넓은글자(mkpụrụedemede_valuu)==2&&koòdù_nkeakàrà+1>=터미널항목->열수)mkpụrụedemede_valuu=' ';
        if((mkpụrụedemede_valuu==0||mkpụrụedemede_valuu==' ')&&(ùsòròokwū_datà>>4)==0)continue;
        터미널글자그림(터미널항목->ngakọrịta_x+12+koòdù_nkeakàrà*8,터미널항목->세로좌표+36+반환값*16,mkpụrụedemede_valuu?mkpụrụedemede_valuu:' ',색상들[ùsòròokwū_datà&15],색상들[ùsòròokwū_datà>>4]);
    }}
    akara_ahà_tebùl(터미널항목->ngakọrịta_x+12,터미널항목->세로좌표+터미널항목->Ogo_Ogologo-18,터미널항목->kpụgharịa?"PgDn: recent output":터미널항목->obosara>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);akàràntibànye_valuu(1);
}
static void 실행틀(int ihe_nkọwapụta_valuu){
    터미널항목=&창들[ihe_nkọwapụta_valuu];
    int 가로=터미널항목->ngakọrịta_x,세로=터미널항목->세로좌표,폭=터미널항목->obosara,ogologo_valuu=터미널항목->Ogo_Ogologo;
    if(!보드그림범위(&가로,&세로,&폭,&ogologo_valuu))return;
    사각영역(터미널항목->ngakọrịta_x,터미널항목->세로좌표,터미널항목->obosara,터미널항목->Ogo_Ogologo,0x403127);
    unsigned 색상=ihe_nkọwapụta_valuu==Mgbadoanya?0x905020:0x604438;사각영역(터미널항목->ngakọrịta_x,터미널항목->세로좌표,터미널항목->obosara,30,색상);
    akara_ahà_tebùl(터미널항목->ngakọrịta_x+12,터미널항목->세로좌표+7,"JKOROS Terminal",0xffffff,색상);
    char 수치[2]={(char)('1'+ihe_nkọwapụta_valuu),0};akara_ahà_tebùl(터미널항목->ngakọrịta_x+148,터미널항목->세로좌표+7,수치,0xffffff,색상);
    akara_ahà_tebùl(터미널항목->ngakọrịta_x+240,터미널항목->세로좌표+7,터미널항목->obosara>=500?(한글입력?"[IG] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[IG]":"[EN]"),0xffffff,색상);
    사각영역(터미널항목->ngakọrịta_x+터미널항목->obosara-32,터미널항목->세로좌표+4,26,22,0x5555b8);akara_ahà_tebùl(터미널항목->ngakọrịta_x+터미널항목->obosara-24,터미널항목->세로좌표+7,"X",0xffffff,0x5555b8);
    ndịnà_valuu();
}
static void 장면그리기(void){
    if(!desktọpụ_lèe)return;사각영역(0,0,보드화면너비(),보드화면높이(),0x302018);사각영역(0,0,보드화면너비(),32,0x403127);
    사각영역(6,4,136,24,0x905020);akara_ahà_tebùl(14,8,"+ New terminal",0xffffff,0x905020);
    for(int 순번=0;순번<4;순번++)if(창들[순번].살아있음){unsigned koòdù_nkeakàrà=Mgbadoanya==순번?0x905020:0x604438;사각영역(154+순번*112,4,106,24,koòdù_nkeakàrà);akara_ahà_tebùl(160+순번*112,8,"Terminal",0xffffff,koòdù_nkeakàrà);char ùsòròokwū_datà[2]={(char)('1'+순번),0};akara_ahà_tebùl(232+순번*112,8,ùsòròokwū_datà,0xffffff,koòdù_nkeakàrà);}
    if(!항목수)akara_ahà_tebùl(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int 순번=0;순번<항목수;순번++)실행틀(ùsòrò_valuu[순번]);화면다시그림(Mgbadoanya);터미널항목=&창들[출력결과];
}
static void 영역그리기(int 가로,int 세로,int 폭,int ogologo_valuu){
    if(!desktọpụ_lèe||!보드그림범위(&가로,&세로,&폭,&ogologo_valuu))return;
    for(int ahịrī=세로;ahịrī<세로+ogologo_valuu;ahịrī+=32){
        int 띠높이=세로+ogologo_valuu-ahịrī;if(띠높이>32)띠높이=32;
        if(보드그림시작(가로,ahịrī,폭,띠높이)){장면그리기();보드그림마침();}
    }
}
static void 다시그리기(void){영역그리기(0,0,보드화면너비(),보드화면높이());}
/* 서로 겹치지 않는 새 windò 영역과 이전 자리의 네 띠를 복구한다. */
static void 창자리그리기(int 가로,int 세로,int 폭,int ogologo_valuu,터미널상태 *windò){
    int 왼쪽=가로>(int)windò->ngakọrịta_x?가로:(int)windò->ngakọrịta_x;
    int 위쪽=세로>(int)windò->세로좌표?세로:(int)windò->세로좌표;
    int 오른쪽=가로+폭<(int)(windò->ngakọrịta_x+windò->obosara)?가로+폭:(int)(windò->ngakọrịta_x+windò->obosara);
    int 아래쪽=세로+ogologo_valuu<(int)(windò->세로좌표+windò->Ogo_Ogologo)?세로+ogologo_valuu:(int)(windò->세로좌표+windò->Ogo_Ogologo);
    영역그리기(windò->ngakọrịta_x,windò->세로좌표,windò->obosara,windò->Ogo_Ogologo);
    if(왼쪽>=오른쪽||위쪽>=아래쪽){영역그리기(가로,세로,폭,ogologo_valuu);return;}
    영역그리기(가로,세로,폭,위쪽-세로);
    영역그리기(가로,아래쪽,폭,세로+ogologo_valuu-아래쪽);
    영역그리기(가로,위쪽,왼쪽-가로,아래쪽-위쪽);
    영역그리기(오른쪽,위쪽,가로+폭-오른쪽,아래쪽-위쪽);
}
static void 초점알리기(void){대기중=(대기중&~15u)|(unsigned)(Mgbadoanya+1)|0x10000;}
void 터미널입력방식(unsigned 한글여부){
    한글입력=한글여부!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Mgbadoanya>=0){
        터미널상태 *windò_ndebà=&창들[Mgbadoanya];
        akara_ahà_tebùl(windò_ndebà->ngakọrịta_x+240,windò_ndebà->세로좌표+7,windò_ndebà->obosara>=500?(한글입력?"[IG] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(한글입력?"[IG]":"[EN]"),0xffffff,0x905020);
    }
}
static void 앞으로올리기(int ihe_nkọwapụta_valuu){if(ihe_nkọwapụta_valuu<0||ihe_nkọwapụta_valuu>=4||!창들[ihe_nkọwapụta_valuu].살아있음)return;int 현재위치=0;while(현재위치<항목수&&ùsòrò_valuu[현재위치]!=ihe_nkọwapụta_valuu)현재위치++;for(;현재위치+1<항목수;현재위치++)ùsòrò_valuu[현재위치]=ùsòrò_valuu[현재위치+1];ùsòrò_valuu[항목수-1]=ihe_nkọwapụta_valuu;Mgbadoanya=ihe_nkọwapụta_valuu;초점알리기();다시그리기();}
static void 빈칸채우기(unsigned 행위치){for(unsigned koòdù_nkeakàrà=0;koòdù_nkeakàrà<최대열수;koòdù_nkeakàrà++){터미널항목->글자칸들[행위치%기록줄수][koòdù_nkeakàrà]=0;터미널항목->모양들[행위치%기록줄수][koòdù_nkeakàrà]=터미널항목->전경색|(터미널항목->배경색<<4);}}
static void hichaa_TOC(void){터미널항목->행위치=터미널항목->열위치=터미널항목->맨위=터미널항목->kpụgharịa=0;for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);if(보이는지())ndịnà_valuu();}
static int mepụta_ndebà(void){
    if(!보드화면기억공간())return -19;int ihe_nkọwapụta_valuu=0;while(ihe_nkọwapụta_valuu<4&&창들[ihe_nkọwapụta_valuu].살아있음)ihe_nkọwapụta_valuu++;if(ihe_nkọwapụta_valuu==4)return -28;
    desktọpụ_lèe=1;터미널항목=&창들[ihe_nkọwapụta_valuu];memset(터미널항목,0,sizeof(*터미널항목));터미널항목->살아있음=1;터미널항목->obosara=568;터미널항목->Ogo_Ogologo=360;터미널항목->열수=68;터미널항목->행수=19;터미널항목->ngakọrịta_x=12+ihe_nkọwapụta_valuu*16;터미널항목->세로좌표=48+ihe_nkọwapụta_valuu*18;터미널항목->전경색=7;터미널항목->가리개보임=1;
    for(unsigned 반환값=0;반환값<기록줄수;반환값++)빈칸채우기(반환값);ùsòrò_valuu[항목수++]=ihe_nkọwapụta_valuu;Mgbadoanya=ihe_nkọwapụta_valuu;대기중|=1u<<(4+ihe_nkọwapụta_valuu);초점알리기();다시그리기();return ihe_nkọwapụta_valuu+1;
}
static void mmechi_windò(int ihe_nkọwapụta_valuu){
    if(ihe_nkọwapụta_valuu<0||ihe_nkọwapụta_valuu>=4||!창들[ihe_nkọwapụta_valuu].살아있음)return;창들[ihe_nkọwapụta_valuu].살아있음=0;대기중|=1u<<(8+ihe_nkọwapụta_valuu);
    int 현재위치=0;while(현재위치<항목수&&ùsòrò_valuu[현재위치]!=ihe_nkọwapụta_valuu)현재위치++;for(;현재위치+1<항목수;현재위치++)ùsòrò_valuu[현재위치]=ùsòrò_valuu[현재위치+1];항목수--;
    if(Mgbadoanya==ihe_nkọwapụta_valuu)Mgbadoanya=항목수?ùsòrò_valuu[항목수-1]:-1;초점알리기();다시그리기();
}
static void 줄바꿈(void){터미널항목->열위치=0;터미널항목->행위치++;if(터미널항목->행위치>=터미널항목->맨위+터미널항목->행수){터미널항목->맨위++;빈칸채우기(터미널항목->행위치);if(보이는지())ndịnà_valuu();}}
static void koòdù_nkeakàrà_451f2815(unsigned koòdù_nkeakàrà){
    if(koòdù_nkeakàrà==13){터미널항목->열위치=0;return;}if(koòdù_nkeakàrà==10){줄바꿈();return;}if(koòdù_nkeakàrà==8){if(터미널항목->열위치)터미널항목->열위치--;return;}
    if(koòdù_nkeakàrà==9){unsigned 개수=8-터미널항목->열위치%8;while(개수--)koòdù_nkeakàrà_451f2815(' ');return;}if(koòdù_nkeakàrà<32||koòdù_nkeakàrà==127)return;
    unsigned 너비값=넓은글자(koòdù_nkeakàrà);if(터미널항목->열위치+너비값>터미널항목->열수)줄바꿈();
    if(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]==0xffffffffu&&터미널항목->열위치){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치-1]=' ';그리기(터미널항목->행위치,터미널항목->열위치-1);}
    if(넓은글자(터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치])==2&&터미널항목->열위치+1<터미널항목->열수){터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=' ';그리기(터미널항목->행위치,터미널항목->열위치+1);}
    터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치]=koòdù_nkeakàrà;터미널항목->모양들[터미널항목->행위치%기록줄수][터미널항목->열위치]=터미널항목->전경색|(터미널항목->배경색<<4);
    if(너비값==2)터미널항목->글자칸들[터미널항목->행위치%기록줄수][터미널항목->열위치+1]=0xffffffffu;
    그리기(터미널항목->행위치,터미널항목->열위치);터미널항목->열위치+=너비값;
}
static void ebenjìaka_njizi_NSOTANSO(unsigned koòdù_nkeakàrà){
    unsigned 개수=터미널항목->매개값[0]?터미널항목->매개값[0]:1;
    if(koòdù_nkeakàrà=='m')for(unsigned 순번=0;순번<=터미널항목->매개색인;순번++){unsigned 자료위치=터미널항목->매개값[순번];if(!자료위치){터미널항목->전경색=7;터미널항목->배경색=0;}if(자료위치==1&&터미널항목->전경색<8)터미널항목->전경색+=8;if(자료위치==7){unsigned 유지=터미널항목->전경색;터미널항목->전경색=터미널항목->배경색;터미널항목->배경색=유지;}if(자료위치>=30&&자료위치<=37)터미널항목->전경색=자료위치-30;if(자료위치>=90&&자료위치<=97)터미널항목->전경색=자료위치-90+8;if(자료위치>=40&&자료위치<=47)터미널항목->배경색=자료위치-40;if(자료위치>=100&&자료위치<=107)터미널항목->배경색=자료위치-100+8;if(자료위치==39)터미널항목->전경색=7;if(자료위치==49)터미널항목->배경색=0;}
    if(koòdù_nkeakàrà=='J'&&(터미널항목->매개값[0]==2||터미널항목->매개값[0]==3))hichaa_TOC();
    if(koòdù_nkeakàrà=='K'){unsigned 출발위치=터미널항목->매개값[0]==2?0:터미널항목->열위치,도착위치=터미널항목->매개값[0]==1?터미널항목->열위치+1:터미널항목->열수;if(터미널항목->매개값[0]==1)출발위치=0;for(unsigned 순번=출발위치;순번<도착위치&&순번<터미널항목->열수;순번++){
        unsigned ihendekọta_valuu=터미널항목->행위치%기록줄수,mkpụrụedemede_valuu=터미널항목->글자칸들[ihendekọta_valuu][순번],ụdị_valuu_f1cd655a=터미널항목->전경색|(터미널항목->배경색<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 ọnụndèe_valuu 화소를 되풀이해 칠하지 않는다. */
        int 바뀜=(mkpụrụedemede_valuu!=0&&mkpụrụedemede_valuu!=' ')||터미널항목->모양들[ihendekọta_valuu][순번]!=ụdị_valuu_f1cd655a;
        터미널항목->글자칸들[ihendekọta_valuu][순번]=' ';터미널항목->모양들[ihendekọta_valuu][순번]=ụdị_valuu_f1cd655a;
        if(바뀜)그리기(터미널항목->행위치,순번);
    }}
    if(koòdù_nkeakàrà=='D')터미널항목->열위치=개수>터미널항목->열위치?0:터미널항목->열위치-개수;if(koòdù_nkeakàrà=='C')터미널항목->열위치=터미널항목->열위치+개수>=터미널항목->열수?터미널항목->열수-1:터미널항목->열위치+개수;
    if(koòdù_nkeakàrà=='G')터미널항목->열위치=개수>터미널항목->열수?터미널항목->열수-1:개수-1;if(koòdù_nkeakàrà=='A')터미널항목->행위치=개수>터미널항목->행위치-터미널항목->맨위?터미널항목->맨위:터미널항목->행위치-개수;
    if(koòdù_nkeakàrà=='B')터미널항목->행위치=터미널항목->행위치+개수>=터미널항목->맨위+터미널항목->행수?터미널항목->맨위+터미널항목->행수-1:터미널항목->행위치+개수;
    if(koòdù_nkeakàrà=='H'||koòdù_nkeakàrà=='f'){터미널항목->행위치=터미널항목->맨위+(개수>터미널항목->행수?터미널항목->행수:개수)-1;unsigned ngakọrịta_x=터미널항목->매개값[1]?터미널항목->매개값[1]:1;터미널항목->열위치=(ngakọrịta_x>터미널항목->열수?터미널항목->열수:ngakọrịta_x)-1;}
    if(koòdù_nkeakàrà=='s'){터미널항목->저장행=터미널항목->행위치;터미널항목->저장열=터미널항목->열위치;}if(koòdù_nkeakàrà=='u'){터미널항목->행위치=터미널항목->저장행;터미널항목->열위치=터미널항목->저장열<터미널항목->열수?터미널항목->저장열:터미널항목->열수-1;}
    if((koòdù_nkeakàrà=='h'||koòdù_nkeakàrà=='l')&&터미널항목->매개값[0]==25)터미널항목->가리개보임=koòdù_nkeakàrà=='h';
}
void 터미널바이트(unsigned 둘째값){
    터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return;akàràntibànye_valuu(0);if(터미널항목->kpụgharịa){터미널항목->kpụgharịa=0;if(보이는지())ndịnà_valuu();}
    if(터미널항목->탈출상태==1){터미널항목->탈출상태=둘째값=='['?2:0;터미널항목->매개색인=0;for(unsigned 순번=0;순번<4;순번++)터미널항목->매개값[순번]=0;}
    else if(터미널항목->탈출상태==2){if(둘째값=='?'){}else if(둘째값>='0'&&둘째값<='9'){if(터미널항목->매개값[터미널항목->매개색인]<10000)터미널항목->매개값[터미널항목->매개색인]=터미널항목->매개값[터미널항목->매개색인]*10+둘째값-'0';}else if(둘째값==';'&&터미널항목->매개색인<3)터미널항목->매개색인++;else{ebenjìaka_njizi_NSOTANSO(둘째값);터미널항목->탈출상태=0;}}
    else if(둘째값==27){터미널항목->긴부호없는값=0;터미널항목->탈출상태=1;}else{
        if(터미널항목->긴부호없는값&&(둘째값&0xc0)!=0x80){터미널항목->긴부호없는값=0;koòdù_nkeakàrà_451f2815(0xfffd);}
        if(터미널항목->긴부호없는값){터미널항목->부호없는결과=터미널항목->부호없는결과*64+(둘째값&63);if(--터미널항목->긴부호없는값==0)koòdù_nkeakàrà_451f2815(터미널항목->부호없는결과<터미널항목->작은값||터미널항목->부호없는결과>0x10ffff||(터미널항목->부호없는결과>=0xd800&&터미널항목->부호없는결과<=0xdfff)?0xfffd:터미널항목->부호없는결과);}
        else if(둘째값<128)koòdù_nkeakàrà_451f2815(둘째값);else if(둘째값>=0xc2&&둘째값<=0xf4){터미널항목->긴부호없는값=둘째값<0xe0?1:둘째값<0xf0?2:3;터미널항목->부호없는결과=둘째값&((1u<<(6-터미널항목->긴부호없는값))-1);터미널항목->작은값=터미널항목->긴부호없는값==1?128:터미널항목->긴부호없는값==2?2048:65536;}else koòdù_nkeakàrà_451f2815(0xfffd);
    }akàràntibànye_valuu(1);
}
int 터미널대기(void){return 대기중!=0;}
/* 모서리 indèks: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int mmegharị_nhà_dọkpụrụ=-1,잡은모서리,잡은가로,잡은세로,처음가로,처음세로,처음너비,처음높이;
static int 가리킨창(int 가로,int 세로) {
    for(int NSOTANSO_valuu=항목수-1;NSOTANSO_valuu>=0;NSOTANSO_valuu--){
        int ihe_nkọwapụta_valuu=ùsòrò_valuu[NSOTANSO_valuu];터미널상태 *windò=&창들[ihe_nkọwapụta_valuu];
        if(가로>=(int)windò->ngakọrịta_x&&세로>=(int)windò->세로좌표&&
           가로<(int)(windò->ngakọrịta_x+windò->obosara)&&세로<(int)(windò->세로좌표+windò->Ogo_Ogologo))return ihe_nkọwapụta_valuu;
    }return -1;
}
static int 모서리찾기(int ihe_nkọwapụta_valuu,int 가로,int 세로) {
    if(ihe_nkọwapụta_valuu<0)return 0;터미널상태 *windò=&창들[ihe_nkọwapụta_valuu];
    int 왼쪽=가로<(int)windò->ngakọrịta_x+8,오른쪽=가로>=(int)(windò->ngakọrịta_x+windò->obosara)-8;
    int 위쪽=세로<(int)windò->세로좌표+8,아래쪽=세로>=(int)(windò->세로좌표+windò->Ogo_Ogologo)-8;
    return (왼쪽||오른쪽)&&(위쪽||아래쪽)?1+오른쪽+아래쪽*2:0;
}
static int nkewa_valuu(int valuu,int 최소,int 최대){return valuu<최소?최소:valuu>최대?최대:valuu;}
static void gàa_mmegharị_nhà(int 가로,int 세로) {
    터미널상태 *windò=&창들[mmegharị_nhà_dọkpụrụ];int 왼쪽=처음가로,위쪽=처음세로,오른쪽=처음가로+처음너비,아래쪽=처음세로+처음높이;
    if(잡은모서리==1||잡은모서리==3)왼쪽=nkewa_valuu(처음가로+가로-잡은가로,0,오른쪽-360);
    else 오른쪽=nkewa_valuu(처음가로+처음너비+가로-잡은가로,왼쪽+360,보드화면너비());
    if(잡은모서리<=2)위쪽=nkewa_valuu(처음세로+세로-잡은세로,34,아래쪽-216);
    else 아래쪽=nkewa_valuu(처음세로+처음높이+세로-잡은세로,위쪽+216,보드화면높이());
    unsigned 열수=(오른쪽-왼쪽-24)/8,행수=(아래쪽-위쪽-56)/16;
    if(windò->열수!=열수||windò->행수!=행수){
        windò->크기바뀜=1;windò->열수=열수;windò->행수=행수;
        if(windò->열위치>=열수)windò->열위치=열수-1;
        if(windò->행위치>=windò->맨위+행수)windò->맨위=windò->행위치-행수+1;
        unsigned 한도=windò->맨위;if(한도>기록줄수-행수)한도=기록줄수-행수;
        if(windò->kpụgharịa>한도)windò->kpụgharịa=한도;
    }
    int 옛가로=windò->ngakọrịta_x,옛세로=windò->세로좌표,옛폭=windò->obosara,옛길이=windò->Ogo_Ogologo;
    if(옛가로==왼쪽&&옛세로==위쪽&&옛폭==오른쪽-왼쪽&&옛길이==아래쪽-위쪽)return;
    windò->ngakọrịta_x=왼쪽;windò->세로좌표=위쪽;windò->obosara=오른쪽-왼쪽;windò->Ogo_Ogologo=아래쪽-위쪽;
    창자리그리기(옛가로,옛세로,옛폭,옛길이,windò);
}
void 터미널가리킴(unsigned Òsòtè,int ngakọrịta_x,int 세로좌표){
    unsigned 눌림=Òsòtè&~단추들;단추들=Òsòtè;
    if(!desktọpụ_lèe){dọkpụrụ_valuu=-1;mmegharị_nhà_dọkpụrụ=-1;보드포인터(ngakọrịta_x,세로좌표,1);return;}
    if(!(Òsòtè&1)){dọkpụrụ_valuu=-1;mmegharị_nhà_dọkpụrụ=-1;}
    if(mmegharị_nhà_dọkpụrụ>=0&&!창들[mmegharị_nhà_dọkpụrụ].살아있음)mmegharị_nhà_dọkpụrụ=-1;
    if(dọkpụrụ_valuu>=0&&!창들[dọkpụrụ_valuu].살아있음)dọkpụrụ_valuu=-1;
    if(mmegharị_nhà_dọkpụrụ>=0){
        gàa_mmegharị_nhà(ngakọrịta_x,세로좌표);보드포인터(ngakọrịta_x,세로좌표,잡은모서리==1||잡은모서리==4?2:3);return;
    }
    보드포인터(ngakọrịta_x,세로좌표,1);
    if(dọkpụrụ_valuu>=0){
        터미널상태 *windò=&창들[dọkpụrụ_valuu];
        int 옛가로=windò->ngakọrịta_x,옛세로=windò->세로좌표;
        windò->ngakọrịta_x=nkewa_valuu(ngakọrịta_x-끌기가로,0,보드화면너비()-windò->obosara);
        windò->세로좌표=nkewa_valuu(세로좌표-끌기세로,34,보드화면높이()-windò->Ogo_Ogologo);
        if(옛가로!=(int)windò->ngakọrịta_x||옛세로!=(int)windò->세로좌표)창자리그리기(옛가로,옛세로,windò->obosara,windò->Ogo_Ogologo,windò);
        return;
    }
    extern int 화면덮음(int,int,int);
    if(화면덮음(Mgbadoanya,ngakọrịta_x,세로좌표)){화면가리킴(Mgbadoanya,눌림,ngakọrịta_x,세로좌표);return;}
    int ihe_nkọwapụta_valuu=가리킨창(ngakọrịta_x,세로좌표),모서리=모서리찾기(ihe_nkọwapụta_valuu,ngakọrịta_x,세로좌표);
    if(모서리)보드포인터(ngakọrịta_x,세로좌표,모서리==1||모서리==4?2:3);
    if(눌림&1){
        if(모서리){
            터미널상태 *windò=&창들[ihe_nkọwapụta_valuu];mmegharị_nhà_dọkpụrụ=ihe_nkọwapụta_valuu;잡은모서리=모서리;잡은가로=ngakọrịta_x;잡은세로=세로좌표;
            처음가로=windò->ngakọrịta_x;처음세로=windò->세로좌표;처음너비=windò->obosara;처음높이=windò->Ogo_Ogologo;
            if(ihe_nkọwapụta_valuu!=Mgbadoanya)앞으로올리기(ihe_nkọwapụta_valuu);return;
        }
        if(세로좌표<32&&ngakọrịta_x>=6&&ngakọrịta_x<142){mepụta_ndebà();return;}
        if(세로좌표<32&&ngakọrịta_x>=154&&ngakọrịta_x<602){앞으로올리기((ngakọrịta_x-154)/112);return;}
        if(ihe_nkọwapụta_valuu>=0){
            터미널상태 *windò=&창들[ihe_nkọwapụta_valuu];
            if(세로좌표<(int)windò->세로좌표+30&&ngakọrịta_x>=(int)(windò->ngakọrịta_x+windò->obosara)-32){mmechi_windò(ihe_nkọwapụta_valuu);return;}
            if(ihe_nkọwapụta_valuu!=Mgbadoanya)앞으로올리기(ihe_nkọwapụta_valuu);
            if(세로좌표<(int)windò->세로좌표+30){dọkpụrụ_valuu=ihe_nkọwapụta_valuu;끌기가로=ngakọrịta_x-windò->ngakọrịta_x;끌기세로=세로좌표-windò->세로좌표;}return;
        }
    }
    if(Mgbadoanya>=0&&(눌림&(8|16))){터미널항목=&창들[Mgbadoanya];if(눌림&8){unsigned 한도=터미널항목->맨위;if(한도>기록줄수-터미널항목->행수)한도=기록줄수-터미널항목->행수;터미널항목->kpụgharịa=터미널항목->kpụgharịa+9>한도?한도:터미널항목->kpụgharịa+9;}else 터미널항목->kpụgharịa=터미널항목->kpụgharịa<9?0:터미널항목->kpụgharịa-9;다시그리기();}
}
void 터미널바로가기키(unsigned 누름값){if(누름값==1)mepụta_ndebà();if(누름값==2&&항목수)앞으로올리기(ùsòrò_valuu[0]);if(누름값==3)mmechi_windò(Mgbadoanya);}
ngwa_komputa_Mkpụrụokwu 보드터미널(ngwa_komputa_Mkpụrụokwu mmèm){
    if(mmèm==300){if(!창들[출력결과].살아있음)return mepụta_ndebà();desktọpụ_lèe=1;다시그리기();return 0;}
    if(mmèm==0){mmechi_windò(Mgbadoanya);return 0;}if(mmèm==1)return (uint32_t)mepụta_ndebà();if(mmèm==2)return Mgbadoanya>=0;
    if(mmèm==9){desktọpụ_lèe=0;return 0;}if(mmèm==7)return 항목수;if(mmèm==10)return Mgbadoanya+1;if(mmèm==11)return 출력결과;
    if(mmèm==13){터미널상태 *windò=&창들[출력결과];return windò->살아있음?(windò->행수<<16)|windò->열수:(19<<16)|68;}
    if(mmèm==14){unsigned valuu=창들[출력결과].크기바뀜;창들[출력결과].크기바뀜=0;return valuu;}
    if(mmèm==12){unsigned valuu=대기중;대기중=0;return valuu;}
    if(mmèm>=20&&mmèm<24)return 창들[mmèm-20].살아있음;
    if(mmèm>=100&&mmèm<104){출력결과=mmèm-100;터미널항목=&창들[출력결과];return 0;}
    if(mmèm>=200&&mmèm<204){앞으로올리기(mmèm-200);return 0;}
    if(mmèm==3){다시그리기();return 0;}터미널항목=&창들[출력결과];if(!터미널항목->살아있음)return 0;
    if(mmèm==4)hichaa_TOC();if(mmèm==5||mmèm==6){unsigned 이전=단추들;터미널가리킴(mmèm==5?8:16,0,0);단추들=이전;}return 1;
}

extern __typeof__(보드터미널) board_terminal __attribute__((alias("보드터미널")));
extern __typeof__(터미널가리킴) terminal_pointer __attribute__((alias("터미널가리킴")));
extern __typeof__(터미널글자그림) terminal_glyph __attribute__((alias("터미널글자그림")));
extern __typeof__(터미널대기) terminal_pending __attribute__((alias("터미널대기")));
extern __typeof__(터미널바로가기키) terminal_hotkey __attribute__((alias("터미널바로가기키")));
extern __typeof__(터미널바이트) terminal_byte __attribute__((alias("터미널바이트")));
extern __typeof__(터미널입력방식) terminal_input_mode __attribute__((alias("터미널입력방식")));
