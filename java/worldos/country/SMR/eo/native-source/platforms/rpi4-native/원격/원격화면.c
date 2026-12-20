/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Konekti, 제한된 Enigo longo, 비동기 송신, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 ekrano datumo 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "원격.h"
#include "암호기반.h"
#include "접속설정.h"
#include "../통신망/통신망.h"
#include "../maŝino/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t 보드터미널(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,상대=-1,ŝtupo,닫을예정;
static uintptr_t 접속시각,다시받을때;
static unsigned char Enigo[8192],Eligo[4096],도전[16];
static unsigned 입력수,출력수,보낸수;
static unsigned larĝeco,alteco,화소크기=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned 타일수,타일자리,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *자료위치){return(unsigned)자료위치[0]*256+자료위치[1];}
static uint32_t 읽기32(const unsigned char *자료위치){return(uint32_t)자료위치[0]<<24|(uint32_t)자료위치[1]<<16|(uint32_t)자료위치[2]<<8|자료위치[3];}
static void 쓰기16(unsigned char *자료위치,unsigned Valoro){자료위치[0]=Valoro>>8;자료위치[1]=Valoro;}
static void 쓰기32(unsigned char *자료위치,uint32_t Valoro){자료위치[0]=Valoro>>24;자료위치[1]=Valoro>>16;자료위치[2]=Valoro>>8;자료위치[3]=Valoro;}
static void Fermu(void){if(상대>=0)통신닫기(상대);상대=-1;ŝtupo=0;입력수=출력수=보낸수=0;타일수=타일자리=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *datumo,unsigned nombro){memcpy(Eligo,datumo,nombro);출력수=nombro;보낸수=0;}
static void 소비(unsigned nombro){입력수-=nombro;memmove(Enigo,Enigo+nombro,입력수);}
int 원격화면제어(unsigned Ago){
    if(Ago==0){Fermu();if(듣는곳>=0)통신닫기(듣는곳);듣는곳=-1;return 0;}
    if(Ago!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int 창구=통신끝점만들기(1);if(창구<0)return 창구;통신주소재사용(창구);
    int rezulto=망주소묶기(창구,0,5900);if(!rezulto)rezulto=연결기다리기(창구);
    if(rezulto<0){통신닫기(창구);return rezulto;}듣는곳=창구;return 0;
}
static uint32_t 타일요약(unsigned 가로,unsigned 세로){
    uint32_t Valoro=2166136261u;
    for(unsigned 세로좌표=세로;세로좌표<세로+16&&세로좌표<alteco;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<가로+32&&가로좌표<larĝeco;가로좌표++)Valoro=(Valoro^보드화면읽기(가로좌표,세로좌표))*16777619u;
    return Valoro;
}
static void 화면요청(const unsigned char *자료위치){
    요청가로=읽기16(자료위치+2);요청세로=읽기16(자료위치+4);요청폭=읽기16(자료위치+6);요청높이=읽기16(자료위치+8);
    if(요청가로>=larĝeco||요청세로>=alteco)요청폭=요청높이=0;
    if(요청폭>larĝeco-요청가로&&요청가로<larĝeco)요청폭=larĝeco-요청가로;
    if(요청높이>alteco-요청세로&&요청세로<alteco)요청높이=alteco-요청세로;
    타일수=타일자리=0;
    if(요청폭&&요청높이)for(unsigned 세로좌표=요청세로/16;세로좌표<=(요청세로+요청높이-1)/16;세로좌표++)for(unsigned 가로좌표=요청가로/32;가로좌표<=(요청가로+요청폭-1)/32;가로좌표++){
        unsigned 자리=세로좌표*60+가로좌표;uint32_t Resumo=타일요약(가로좌표*32,세로좌표*16);
        if(!자료위치[1]||지난요약[자리]!=Resumo)바뀐타일[타일수++]=자리;
    }
    Eligo[0]=Eligo[1]=0;쓰기16(Eligo+2,타일수);출력수=4;보낸수=0;
}
static void 타일보내기(void){
    unsigned 자리=바뀐타일[타일자리++],가로=(자리%60)*32,세로=(자리/60)*16;
    unsigned 끝가로=가로+32,끝세로=세로+16;if(끝가로>larĝeco)끝가로=larĝeco;if(끝세로>alteco)끝세로=alteco;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&세로>=요청세로&&끝가로<=요청가로+요청폭&&끝세로<=요청세로+요청높이;
    if(전부)지난요약[자리]=타일요약(가로,세로);
    if(가로<요청가로)가로=요청가로;if(세로<요청세로)세로=요청세로;
    if(끝가로>요청가로+요청폭)끝가로=요청가로+요청폭;if(끝세로>요청세로+요청높이)끝세로=요청세로+요청높이;
    쓰기16(Eligo,가로);쓰기16(Eligo+2,세로);쓰기16(Eligo+4,끝가로-가로);쓰기16(Eligo+6,끝세로-세로);쓰기32(Eligo+8,0);
    출력수=12;보낸수=0;
    for(unsigned 세로좌표=세로;세로좌표<끝세로;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<끝가로;가로좌표++){
        uint32_t koloro=보드화면읽기(가로좌표,세로좌표),Valoro=(((koloro>>16)&255)*빨강최대/255)<<빨강이동|
            (((koloro>>8)&255)*초록최대/255)<<초록이동|((koloro&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<화소크기;순번++)Eligo[출력수++]=Valoro>>(8*(큰끝?화소크기-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(상대<0){if(보드밀리초()<다시받을때)return;상대=망연결받기(듣는곳);if(상대<0)return;
        접속시각=보드밀리초();ŝtupo=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        화소크기=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(ŝtupo<5&&보드밀리초()-접속시각>15000){Fermu();return;}
    if(출력수){int nombro=통신쓰기(상대,Eligo+보낸수,출력수-보낸수);if(nombro>0){보낸수+=nombro;if(보낸수==출력수)출력수=보낸수=0;}else if(nombro!=-11){Fermu();return;}}
    if(!출력수&&닫을예정){Fermu();return;}
    if(!출력수&&타일자리<타일수)타일보내기();
    if(입력수==sizeof(Enigo)){Fermu();return;}
    int 받은수=통신읽기(상대,Enigo+입력수,sizeof(Enigo)-입력수);
    if(받은수==0||(받은수<0&&받은수!=-11)){Fermu();return;}if(받은수>0)입력수+=받은수;
    if(출력수||타일자리<타일수)return;
    if(ŝtupo==1&&입력수>=12){if(memcmp(Enigo,"RFB 003.008\n",12)){Fermu();return;}소비(12);const unsigned char 인증방식[]={1,2};내보내기(인증방식,2);ŝtupo=2;return;}
    if(ŝtupo==2&&입력수){if(Enigo[0]!=2||원격난수(도전,16)){Fermu();return;}소비(1);내보내기(도전,16);ŝtupo=3;return;}
    if(ŝtupo==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys Pasvorto;
        for(unsigned 순번=0;순번<8;순번++){unsigned Valoro=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(Valoro&1);Valoro>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&Pasvorto,열쇠,8);memcpy(정답,도전,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char 벡터[8]={0};br_des_ct_cbcenc_run(&Pasvorto,벡터,정답+순번,8);memset(벡터,0,8);}
        unsigned diferenco=0;for(unsigned 순번=0;순번<16;순번++)diferenco|=정답[순번]^Enigo[순번];소비(16);memset(&Pasvorto,0,sizeof(Pasvorto));memset(열쇠,0,8);memset(정답,0,16);memset(도전,0,16);
        쓰기32(Eligo,diferenco?1:0);출력수=4;보낸수=0;
        if(diferenco){쓰기32(Eligo+4,19);memcpy(Eligo+8,"Authentication fail",19);출력수=27;닫을예정=1;}else ŝtupo=4;return;}
    if(ŝtupo==4&&입력수){소비(1);larĝeco=보드화면너비();alteco=보드화면높이();if(!larĝeco||!alteco||larĝeco>1920||alteco>1080){Fermu();return;}
        if(!보드터미널(7)){const unsigned char 사건[]={30,2,1,0,0,0,0};원격입력넣기(사건,7);}
        memset(Eligo,0,40);쓰기16(Eligo,larĝeco);쓰기16(Eligo+2,alteco);Eligo[4]=32;Eligo[5]=24;Eligo[7]=1;
        쓰기16(Eligo+8,255);쓰기16(Eligo+10,255);쓰기16(Eligo+12,255);Eligo[14]=16;Eligo[15]=8;
        const char *Nomo="jkoros native";쓰기32(Eligo+20,strlen(Nomo));memcpy(Eligo+24,Nomo,strlen(Nomo));출력수=24+strlen(Nomo);보낸수=0;ŝtupo=5;return;}
    if(ŝtupo!=5||!입력수)return;
    unsigned 유형=Enigo[0],필요=유형==0?20:유형==2?4:유형==3?10:유형==4?8:유형==5?6:유형==6?8:0;
    if(!필요){Fermu();return;}if(입력수<필요)return;
    if(유형==2){unsigned nombro=읽기16(Enigo+2);if(nombro>128){Fermu();return;}필요+=nombro*4;}
    if(유형==6){unsigned nombro=읽기32(Enigo+4);if(nombro>4096){Fermu();return;}필요+=nombro;}
    if(입력수<필요)return;
    if(유형==0){unsigned bito=Enigo[4],빨=읽기16(Enigo+8),sekundo=읽기16(Enigo+10),파=읽기16(Enigo+12),빨이=Enigo[14],초이=Enigo[15],파이=Enigo[16];
        if((bito!=16&&bito!=32)||!Enigo[7]||Enigo[6]>1||!빨||!sekundo||!파||빨>255||sekundo>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bito)-1)||((uint64_t)sekundo<<초이)>((1ull<<bito)-1)||((uint64_t)파<<파이)>((1ull<<bito)-1)){Fermu();return;}
        화소크기=bito/8;큰끝=Enigo[6];빨강최대=빨;초록최대=sekundo;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(유형==3)화면요청(Enigo);
    else if(유형==4)원격글쇠(읽기32(Enigo+4),Enigo[1]!=0);
    else if(유형==5){unsigned 가로좌표=읽기16(Enigo+2),세로좌표=읽기16(Enigo+4);if(가로좌표>=larĝeco)가로좌표=larĝeco-1;if(세로좌표>=alteco)세로좌표=alteco-1;
        if(Enigo[1])원격글쇠확정();
        unsigned char 사건[]={30,1,Enigo[1],가로좌표&255,가로좌표>>8,세로좌표&255,세로좌표>>8};원격입력넣기(사건,sizeof(사건));}
    소비(필요);
}
