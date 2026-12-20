/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 연결, 제한된 biebman guhkkodat, 비동기 송신, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 šearbma 자료 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "원격.h"
#include "암호기반.h"
#include "접속설정.h"
#include "../통신망/통신망.h"
#include "../mašiidna/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t 보드터미널(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,상대=-1,dássi,닫을예정;
static uintptr_t 접속시각,다시받을때;
static unsigned char biebman[8192],출력[4096],도전[16];
static unsigned 입력수,출력수,보낸수;
static unsigned govdodat,allatvuohta,화소크기=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned 타일수,타일자리,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *자료위치){return(unsigned)자료위치[0]*256+자료위치[1];}
static uint32_t 읽기32(const unsigned char *자료위치){return(uint32_t)자료위치[0]<<24|(uint32_t)자료위치[1]<<16|(uint32_t)자료위치[2]<<8|자료위치[3];}
static void 쓰기16(unsigned char *자료위치,unsigned Árvu){자료위치[0]=Árvu>>8;자료위치[1]=Árvu;}
static void 쓰기32(unsigned char *자료위치,uint32_t Árvu){자료위치[0]=Árvu>>24;자료위치[1]=Árvu>>16;자료위치[2]=Árvu>>8;자료위치[3]=Árvu;}
static void Gidde(void){if(상대>=0)통신닫기(상대);상대=-1;dássi=0;입력수=출력수=보낸수=0;타일수=타일자리=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *자료,unsigned nummar){memcpy(출력,자료,nummar);출력수=nummar;보낸수=0;}
static void 소비(unsigned nummar){입력수-=nummar;memmove(biebman,biebman+nummar,입력수);}
int 원격화면제어(unsigned Doaibma){
    if(Doaibma==0){Gidde();if(듣는곳>=0)통신닫기(듣는곳);듣는곳=-1;return 0;}
    if(Doaibma!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int 창구=통신끝점만들기(1);if(창구<0)return 창구;통신주소재사용(창구);
    int boađus=망주소묶기(창구,0,5900);if(!boađus)boađus=연결기다리기(창구);
    if(boađus<0){통신닫기(창구);return boađus;}듣는곳=창구;return 0;
}
static uint32_t 타일요약(unsigned 가로,unsigned 세로){
    uint32_t Árvu=2166136261u;
    for(unsigned 세로좌표=세로;세로좌표<세로+16&&세로좌표<allatvuohta;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<가로+32&&가로좌표<govdodat;가로좌표++)Árvu=(Árvu^보드화면읽기(가로좌표,세로좌표))*16777619u;
    return Árvu;
}
static void 화면요청(const unsigned char *자료위치){
    요청가로=읽기16(자료위치+2);요청세로=읽기16(자료위치+4);요청폭=읽기16(자료위치+6);요청높이=읽기16(자료위치+8);
    if(요청가로>=govdodat||요청세로>=allatvuohta)요청폭=요청높이=0;
    if(요청폭>govdodat-요청가로&&요청가로<govdodat)요청폭=govdodat-요청가로;
    if(요청높이>allatvuohta-요청세로&&요청세로<allatvuohta)요청높이=allatvuohta-요청세로;
    타일수=타일자리=0;
    if(요청폭&&요청높이)for(unsigned 세로좌표=요청세로/16;세로좌표<=(요청세로+요청높이-1)/16;세로좌표++)for(unsigned 가로좌표=요청가로/32;가로좌표<=(요청가로+요청폭-1)/32;가로좌표++){
        unsigned 자리=세로좌표*60+가로좌표;uint32_t 요약=타일요약(가로좌표*32,세로좌표*16);
        if(!자료위치[1]||지난요약[자리]!=요약)바뀐타일[타일수++]=자리;
    }
    출력[0]=출력[1]=0;쓰기16(출력+2,타일수);출력수=4;보낸수=0;
}
static void 타일보내기(void){
    unsigned 자리=바뀐타일[타일자리++],가로=(자리%60)*32,세로=(자리/60)*16;
    unsigned 끝가로=가로+32,끝세로=세로+16;if(끝가로>govdodat)끝가로=govdodat;if(끝세로>allatvuohta)끝세로=allatvuohta;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&세로>=요청세로&&끝가로<=요청가로+요청폭&&끝세로<=요청세로+요청높이;
    if(전부)지난요약[자리]=타일요약(가로,세로);
    if(가로<요청가로)가로=요청가로;if(세로<요청세로)세로=요청세로;
    if(끝가로>요청가로+요청폭)끝가로=요청가로+요청폭;if(끝세로>요청세로+요청높이)끝세로=요청세로+요청높이;
    쓰기16(출력,가로);쓰기16(출력+2,세로);쓰기16(출력+4,끝가로-가로);쓰기16(출력+6,끝세로-세로);쓰기32(출력+8,0);
    출력수=12;보낸수=0;
    for(unsigned 세로좌표=세로;세로좌표<끝세로;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<끝가로;가로좌표++){
        uint32_t ivdni=보드화면읽기(가로좌표,세로좌표),Árvu=(((ivdni>>16)&255)*빨강최대/255)<<빨강이동|
            (((ivdni>>8)&255)*초록최대/255)<<초록이동|((ivdni&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<화소크기;순번++)출력[출력수++]=Árvu>>(8*(큰끝?화소크기-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(상대<0){if(보드밀리초()<다시받을때)return;상대=망연결받기(듣는곳);if(상대<0)return;
        접속시각=보드밀리초();dássi=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        화소크기=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(dássi<5&&보드밀리초()-접속시각>15000){Gidde();return;}
    if(출력수){int nummar=통신쓰기(상대,출력+보낸수,출력수-보낸수);if(nummar>0){보낸수+=nummar;if(보낸수==출력수)출력수=보낸수=0;}else if(nummar!=-11){Gidde();return;}}
    if(!출력수&&닫을예정){Gidde();return;}
    if(!출력수&&타일자리<타일수)타일보내기();
    if(입력수==sizeof(biebman)){Gidde();return;}
    int 받은수=통신읽기(상대,biebman+입력수,sizeof(biebman)-입력수);
    if(받은수==0||(받은수<0&&받은수!=-11)){Gidde();return;}if(받은수>0)입력수+=받은수;
    if(출력수||타일자리<타일수)return;
    if(dássi==1&&입력수>=12){if(memcmp(biebman,"RFB 003.008\n",12)){Gidde();return;}소비(12);const unsigned char 인증방식[]={1,2};내보내기(인증방식,2);dássi=2;return;}
    if(dássi==2&&입력수){if(biebman[0]!=2||원격난수(도전,16)){Gidde();return;}소비(1);내보내기(도전,16);dássi=3;return;}
    if(dássi==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys Beassansátni;
        for(unsigned 순번=0;순번<8;순번++){unsigned Árvu=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(Árvu&1);Árvu>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&Beassansátni,열쇠,8);memcpy(정답,도전,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char 벡터[8]={0};br_des_ct_cbcenc_run(&Beassansátni,벡터,정답+순번,8);memset(벡터,0,8);}
        unsigned 차이=0;for(unsigned 순번=0;순번<16;순번++)차이|=정답[순번]^biebman[순번];소비(16);memset(&Beassansátni,0,sizeof(Beassansátni));memset(열쇠,0,8);memset(정답,0,16);memset(도전,0,16);
        쓰기32(출력,차이?1:0);출력수=4;보낸수=0;
        if(차이){쓰기32(출력+4,19);memcpy(출력+8,"Authentication fail",19);출력수=27;닫을예정=1;}else dássi=4;return;}
    if(dássi==4&&입력수){소비(1);govdodat=보드화면너비();allatvuohta=보드화면높이();if(!govdodat||!allatvuohta||govdodat>1920||allatvuohta>1080){Gidde();return;}
        if(!보드터미널(7)){const unsigned char 사건[]={30,2,1,0,0,0,0};원격입력넣기(사건,7);}
        memset(출력,0,40);쓰기16(출력,govdodat);쓰기16(출력+2,allatvuohta);출력[4]=32;출력[5]=24;출력[7]=1;
        쓰기16(출력+8,255);쓰기16(출력+10,255);쓰기16(출력+12,255);출력[14]=16;출력[15]=8;
        const char *Namma="jkoros native";쓰기32(출력+20,strlen(Namma));memcpy(출력+24,Namma,strlen(Namma));출력수=24+strlen(Namma);보낸수=0;dássi=5;return;}
    if(dássi!=5||!입력수)return;
    unsigned 유형=biebman[0],필요=유형==0?20:유형==2?4:유형==3?10:유형==4?8:유형==5?6:유형==6?8:0;
    if(!필요){Gidde();return;}if(입력수<필요)return;
    if(유형==2){unsigned nummar=읽기16(biebman+2);if(nummar>128){Gidde();return;}필요+=nummar*4;}
    if(유형==6){unsigned nummar=읽기32(biebman+4);if(nummar>4096){Gidde();return;}필요+=nummar;}
    if(입력수<필요)return;
    if(유형==0){unsigned 비트=biebman[4],빨=읽기16(biebman+8),sekunda=읽기16(biebman+10),파=읽기16(biebman+12),빨이=biebman[14],초이=biebman[15],파이=biebman[16];
        if((비트!=16&&비트!=32)||!biebman[7]||biebman[6]>1||!빨||!sekunda||!파||빨>255||sekunda>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<비트)-1)||((uint64_t)sekunda<<초이)>((1ull<<비트)-1)||((uint64_t)파<<파이)>((1ull<<비트)-1)){Gidde();return;}
        화소크기=비트/8;큰끝=biebman[6];빨강최대=빨;초록최대=sekunda;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(유형==3)화면요청(biebman);
    else if(유형==4)원격글쇠(읽기32(biebman+4),biebman[1]!=0);
    else if(유형==5){unsigned 가로좌표=읽기16(biebman+2),세로좌표=읽기16(biebman+4);if(가로좌표>=govdodat)가로좌표=govdodat-1;if(세로좌표>=allatvuohta)세로좌표=allatvuohta-1;
        if(biebman[1])원격글쇠확정();
        unsigned char 사건[]={30,1,biebman[1],가로좌표&255,가로좌표>>8,세로좌표&255,세로좌표>>8};원격입력넣기(사건,sizeof(사건));}
    소비(필요);
}
