#include "../명명/기계연결이름.h"
#include "화면정보.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t 보드화소(uintptr_t,uintptr_t,uintptr_t),보드터미널(uintptr_t);
extern void 터미널글자그림(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int 분류,부모항목,가로좌표,세로좌표,너비값,높이값,보이는지,수동배치,배치정책;unsigned Testu[128],llonxitú; } 화면요소상태;
static 화면요소상태 요소들[4][32];
static int 초점요소[4],사건목록[4][16];static unsigned 첫항목[4],항목수[4],부호없는결과[4],긴부호없는값[4];
static void Eventu(int propietariu,int Valor){if(항목수[propietariu]<16){사건목록[propietariu][(첫항목[propietariu]+항목수[propietariu])%16]=Valor;항목수[propietariu]++;}}
static 화면요소상태 *Elementu(int propietariu,int 식별자){return propietariu>=0&&propietariu<4&&식별자>0&&식별자<=32&&요소들[propietariu][식별자-1].분류?&요소들[propietariu][식별자-1]:0;}
static void 사각영역(int 가로좌표,int 세로좌표,int 너비값,int 높이값,unsigned 색상){보드사각그림(가로좌표,세로좌표,너비값,높이값,색상);}
int 화면보임(int propietariu){if(propietariu<0||propietariu>=4)return 0;for(int 순번=0;순번<32;순번++)if(요소들[propietariu][순번].분류==1&&요소들[propietariu][순번].보이는지)return 1;return 0;}
void 화면초기화(int propietariu){memset(요소들[propietariu],0,sizeof(요소들[propietariu]));항목수[propietariu]=첫항목[propietariu]=초점요소[propietariu]=긴부호없는값[propietariu]=0;}
static void Posición(int propietariu,화면요소상태 *너비값,int *가로좌표,int *세로좌표){*가로좌표=너비값->가로좌표;*세로좌표=너비값->세로좌표;int 자료위치=너비값->부모항목;for(int 개수=0;자료위치&&개수<32;개수++){화면요소상태 *위쪽=Elementu(propietariu,자료위치);if(!위쪽)break;*가로좌표+=위쪽->가로좌표;*세로좌표+=위쪽->세로좌표+(위쪽->분류==1?30:0);자료위치=위쪽->부모항목;}}
static int 표시됨(int propietariu,화면요소상태 *너비값){for(int 개수=0;개수<32;개수++){if(!너비값->보이는지)return 0;if(너비값->분류==1)return 1;너비값=Elementu(propietariu,너비값->부모항목);if(!너비값)return 0;}return 0;}
static void Testu(int 가로좌표,int 세로좌표,화면요소상태 *너비값,int 최대값,unsigned 색상,unsigned 배경색){int 현재위치=0;for(unsigned 순번=0;순번<너비값->llonxitú;순번++){unsigned 글자부호=너비값->Testu[순번],anchor=글자부호>=256?16:8;if(현재위치+(int)anchor>최대값)break;터미널글자그림(가로좌표+현재위치,세로좌표,글자부호,색상,배경색);현재위치+=anchor;}}
void 화면다시그림(int propietariu){
    if(!화면보임(propietariu))return;
    for(int 처리차례=1;처리차례<=5;처리차례++)for(int 순번=0;순번<32;순번++){
        화면요소상태 *너비값=&요소들[propietariu][순번];if(너비값->분류!=처리차례||!표시됨(propietariu,너비값))continue;int 가로좌표,세로좌표;Posición(propietariu,너비값,&가로좌표,&세로좌표);
        if(처리차례==1){사각영역(가로좌표,세로좌표,너비값->너비값,너비값->높이값,0xeee9e0);사각영역(가로좌표,세로좌표,너비값->너비값,30,0x905020);Testu(가로좌표+10,세로좌표+7,너비값,너비값->너비값-50,0xffffff,0x905020);사각영역(가로좌표+너비값->너비값-28,세로좌표+4,24,22,0x5555b8);터미널글자그림(가로좌표+너비값->너비값-20,세로좌표+7,'X',0xffffff,0x5555b8);}
        if(처리차례==2)사각영역(가로좌표,세로좌표,너비값->너비값,너비값->높이값,0xeee9e0);
        if(처리차례>=3){unsigned 배경색=처리차례==4?0xc0ab86:처리차례==5?0xffffff:0xeee9e0;if(처리차례!=3)사각영역(가로좌표,세로좌표,너비값->너비값,너비값->높이값,배경색);Testu(가로좌표+4,세로좌표+4,너비값,너비값->너비값-8,0x201a15,배경색);if(처리차례==5&&초점요소[propietariu]==순번+1)사각영역(가로좌표,세로좌표+너비값->높이값-2,너비값->너비값,2,0x905020);}
    }
}
int 화면덮음(int propietariu,int 가로좌표,int 세로좌표){
    if(!화면보임(propietariu))return 0;
    for(int 순번=0;순번<32;순번++){
        화면요소상태 *Ventana=&요소들[propietariu][순번];
        if(Ventana->분류==1&&Ventana->보이는지&&가로좌표>=Ventana->가로좌표&&세로좌표>=Ventana->세로좌표&&
           가로좌표<Ventana->가로좌표+Ventana->너비값&&세로좌표<Ventana->세로좌표+Ventana->높이값)return 1;
    }return 0;
}
int 화면가리킴(int propietariu,unsigned 눌림,int 가로좌표,int 세로좌표){
    if(!화면보임(propietariu))return 0;
    if(눌림&1)for(int 순번=31;순번>=0;순번--){화면요소상태 *너비값=&요소들[propietariu][순번];if(!너비값->분류||!표시됨(propietariu,너비값))continue;int 창가로,창세로;Posición(propietariu,너비값,&창가로,&창세로);
        if(가로좌표<창가로||세로좌표<창세로||가로좌표>=창가로+너비값->너비값||세로좌표>=창세로+너비값->높이값)continue;
        if(너비값->분류==1&&세로좌표<창세로+30&&가로좌표>=창가로+너비값->너비값-28){if(너비값->배치정책!=0)너비값->보이는지=0;Eventu(propietariu,0x10000+순번+1);보드터미널(3);return 1;}
        if(너비값->분류==4){Eventu(propietariu,순번+1);return 1;}if(너비값->분류==5){초점요소[propietariu]=순번+1;보드터미널(3);return 1;}
        if(너비값->분류==1)return 1;
    }return 0;
}
void 화면누름(int propietariu,unsigned 둘째값){
    화면요소상태 *너비값=Elementu(propietariu,초점요소[propietariu]);if(!너비값||너비값->분류!=5)return;
    if(둘째값==13||둘째값==10){Eventu(propietariu,초점요소[propietariu]);return;}
    if(둘째값==8||둘째값==127){if(너비값->llonxitú)너비값->llonxitú--;긴부호없는값[propietariu]=0;}
    else{
        unsigned 글자부호=둘째값;
        if(긴부호없는값[propietariu]){if((둘째값&192)!=128){긴부호없는값[propietariu]=0;return;}부호없는결과[propietariu]=(부호없는결과[propietariu]<<6)|(둘째값&63);if(--긴부호없는값[propietariu])return;글자부호=부호없는결과[propietariu];}
        else if(둘째값>=0xc2&&둘째값<=0xf4){긴부호없는값[propietariu]=둘째값<0xe0?1:둘째값<0xf0?2:3;부호없는결과[propietariu]=둘째값&((1u<<(6-긴부호없는값[propietariu]))-1);return;}
        else if(둘째값<32||둘째값>=128)return;
        if(글자부호>0x10ffff||(글자부호>=0xd800&&글자부호<=0xdfff))return;if(너비값->llonxitú<127)너비값->Testu[너비값->llonxitú++]=글자부호;
    }
    보드터미널(3);
}
int 화면호출(int propietariu,unsigned Aición,int 식별자,int 첫째값,int 둘째값,int 문자값,int 목적자료){
    if(propietariu<0||propietariu>=4)return -22;화면요소상태 *너비값=Elementu(propietariu,식별자);
    if(Aición==0){if(식별자<1||식별자>5)return -22;for(int 순번=0;순번<32;순번++)if(요소들[propietariu][순번].분류==0){너비값=&요소들[propietariu][순번];memset(너비값,0,sizeof(*너비값));너비값->분류=식별자;너비값->보이는지=식별자!=1;너비값->너비값=식별자==1?380:220;너비값->높이값=식별자==1?240:28;너비값->배치정책=1;너비값->가로좌표=식별자==1?130:16;너비값->세로좌표=식별자==1?110:16;return 순번+1;}return -28;}
    if(Aición==5){if(!항목수[propietariu])return 0;int 반환값=사건목록[propietariu][첫항목[propietariu]];첫항목[propietariu]=(첫항목[propietariu]+1)%16;항목수[propietariu]--;return 반환값;}
    if(Aición==6)return 화면보임(propietariu);
    if(!너비값)return -9;
    int 이전표시=표시됨(propietariu,너비값);
    if(Aición==1){int 바탕너비=보드화면너비(),바탕높이=보드화면높이();if(첫째값<0||둘째값<0||문자값<1||목적자료<1||첫째값>바탕너비||둘째값>바탕높이||문자값>바탕너비-첫째값||목적자료>바탕높이-둘째값)return -22;너비값->가로좌표=첫째값;너비값->세로좌표=둘째값;너비값->너비값=문자값;너비값->높이값=목적자료;너비값->수동배치=1;}
    else if(Aición==2){화면요소상태 *자식요소=Elementu(propietariu,첫째값);if(!자식요소||자식요소==너비값||자식요소->분류==1)return -22;int 자료위치=식별자;for(int Fondura=0;자료위치&&Fondura<32;Fondura++){if(자료위치==첫째값)return -22;화면요소상태 *위쪽=Elementu(propietariu,자료위치);자료위치=위쪽?위쪽->부모항목:0;}자식요소->부모항목=식별자;if(!자식요소->수동배치){int 형제요소=0;for(int 순번=0;순번<32;순번++)if(&요소들[propietariu][순번]!=자식요소&&요소들[propietariu][순번].부모항목==식별자)형제요소++;자식요소->세로좌표=16+형제요소*36;}}
    else if(Aición==3)너비값->보이는지=첫째값!=0;
    else if(Aición==4)너비값->보이는지=0;
    else if(Aición==7)너비값->배치정책=첫째값;
    else if(Aición==8)return 너비값->llonxitú;
    else if(Aición==9)return 첫째값>=0&&(unsigned)첫째값<너비값->llonxitú?너비값->Testu[첫째값]:-22;
    else return -22;
    if(이전표시||표시됨(propietariu,너비값))보드터미널(3);return 0;
}
int 화면글(int propietariu,int 식별자,const uint32_t *자료,unsigned 개수){화면요소상태 *너비값=Elementu(propietariu,식별자);if(!너비값)return -9;if(개수>127)return -22;for(unsigned 순번=0;순번<개수;순번++){unsigned 글자부호=자료[순번];if(글자부호>0x10ffff||(글자부호>=0xd800&&글자부호<=0xdfff))return -22;}for(unsigned 순번=0;순번<개수;순번++)너비값->Testu[순번]=자료[순번];너비값->llonxitú=개수;if(표시됨(propietariu,너비값))보드터미널(3);return 0;}

extern __typeof__(화면가리킴) gui_pointer __attribute__((alias("화면가리킴")));
extern __typeof__(화면글) gui_text __attribute__((alias("화면글")));
extern __typeof__(화면누름) gui_key __attribute__((alias("화면누름")));
extern __typeof__(화면다시그림) gui_redraw __attribute__((alias("화면다시그림")));
extern __typeof__(화면보임) gui_visible __attribute__((alias("화면보임")));
extern __typeof__(화면초기화) gui_reset __attribute__((alias("화면초기화")));
extern __typeof__(화면호출) gui_call __attribute__((alias("화면호출")));
