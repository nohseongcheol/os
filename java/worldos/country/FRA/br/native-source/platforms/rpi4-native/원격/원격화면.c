/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Kennaskañ, 제한된 Enankañ hed, 비동기 송신, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 Skramm 자료 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "원격.h"
#include "암호기반.h"
#include "접속설정.h"
#include "../통신망/통신망.h"
#include "../기계/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t 보드터미널(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,상대=-1,단계,닫을예정;
static uintptr_t 접속시각,다시받을때;
static unsigned char Enankañ[8192],Ec_hankad[4096],도전[16];
static unsigned 입력수,출력수,보낸수;
static unsigned led,uhelded,화소크기=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned 타일수,타일자리,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *자료위치){return(unsigned)자료위치[0]*256+자료위치[1];}
static uint32_t 읽기32(const unsigned char *자료위치){return(uint32_t)자료위치[0]<<24|(uint32_t)자료위치[1]<<16|(uint32_t)자료위치[2]<<8|자료위치[3];}
static void 쓰기16(unsigned char *자료위치,unsigned Talvoud){자료위치[0]=Talvoud>>8;자료위치[1]=Talvoud;}
static void 쓰기32(unsigned char *자료위치,uint32_t Talvoud){자료위치[0]=Talvoud>>24;자료위치[1]=Talvoud>>16;자료위치[2]=Talvoud>>8;자료위치[3]=Talvoud;}
static void Serriñ(void){if(상대>=0)통신닫기(상대);상대=-1;단계=0;입력수=출력수=보낸수=0;타일수=타일자리=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *자료,unsigned niver){memcpy(Ec_hankad,자료,niver);출력수=niver;보낸수=0;}
static void 소비(unsigned niver){입력수-=niver;memmove(Enankañ,Enankañ+niver,입력수);}
int 원격화면제어(unsigned Gwezhiad){
    if(Gwezhiad==0){Serriñ();if(듣는곳>=0)통신닫기(듣는곳);듣는곳=-1;return 0;}
    if(Gwezhiad!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int 창구=통신끝점만들기(1);if(창구<0)return 창구;통신주소재사용(창구);
    int disoc_h=망주소묶기(창구,0,5900);if(!disoc_h)disoc_h=연결기다리기(창구);
    if(disoc_h<0){통신닫기(창구);return disoc_h;}듣는곳=창구;return 0;
}
static uint32_t 타일요약(unsigned 가로,unsigned 세로){
    uint32_t Talvoud=2166136261u;
    for(unsigned 세로좌표=세로;세로좌표<세로+16&&세로좌표<uhelded;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<가로+32&&가로좌표<led;가로좌표++)Talvoud=(Talvoud^보드화면읽기(가로좌표,세로좌표))*16777619u;
    return Talvoud;
}
static void 화면요청(const unsigned char *자료위치){
    요청가로=읽기16(자료위치+2);요청세로=읽기16(자료위치+4);요청폭=읽기16(자료위치+6);요청높이=읽기16(자료위치+8);
    if(요청가로>=led||요청세로>=uhelded)요청폭=요청높이=0;
    if(요청폭>led-요청가로&&요청가로<led)요청폭=led-요청가로;
    if(요청높이>uhelded-요청세로&&요청세로<uhelded)요청높이=uhelded-요청세로;
    타일수=타일자리=0;
    if(요청폭&&요청높이)for(unsigned 세로좌표=요청세로/16;세로좌표<=(요청세로+요청높이-1)/16;세로좌표++)for(unsigned 가로좌표=요청가로/32;가로좌표<=(요청가로+요청폭-1)/32;가로좌표++){
        unsigned 자리=세로좌표*60+가로좌표;uint32_t 요약=타일요약(가로좌표*32,세로좌표*16);
        if(!자료위치[1]||지난요약[자리]!=요약)바뀐타일[타일수++]=자리;
    }
    Ec_hankad[0]=Ec_hankad[1]=0;쓰기16(Ec_hankad+2,타일수);출력수=4;보낸수=0;
}
static void 타일보내기(void){
    unsigned 자리=바뀐타일[타일자리++],가로=(자리%60)*32,세로=(자리/60)*16;
    unsigned 끝가로=가로+32,끝세로=세로+16;if(끝가로>led)끝가로=led;if(끝세로>uhelded)끝세로=uhelded;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&세로>=요청세로&&끝가로<=요청가로+요청폭&&끝세로<=요청세로+요청높이;
    if(전부)지난요약[자리]=타일요약(가로,세로);
    if(가로<요청가로)가로=요청가로;if(세로<요청세로)세로=요청세로;
    if(끝가로>요청가로+요청폭)끝가로=요청가로+요청폭;if(끝세로>요청세로+요청높이)끝세로=요청세로+요청높이;
    쓰기16(Ec_hankad,가로);쓰기16(Ec_hankad+2,세로);쓰기16(Ec_hankad+4,끝가로-가로);쓰기16(Ec_hankad+6,끝세로-세로);쓰기32(Ec_hankad+8,0);
    출력수=12;보낸수=0;
    for(unsigned 세로좌표=세로;세로좌표<끝세로;세로좌표++)for(unsigned 가로좌표=가로;가로좌표<끝가로;가로좌표++){
        uint32_t liv=보드화면읽기(가로좌표,세로좌표),Talvoud=(((liv>>16)&255)*빨강최대/255)<<빨강이동|
            (((liv>>8)&255)*초록최대/255)<<초록이동|((liv&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<화소크기;순번++)Ec_hankad[출력수++]=Talvoud>>(8*(큰끝?화소크기-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(상대<0){if(보드밀리초()<다시받을때)return;상대=망연결받기(듣는곳);if(상대<0)return;
        접속시각=보드밀리초();단계=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        화소크기=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(단계<5&&보드밀리초()-접속시각>15000){Serriñ();return;}
    if(출력수){int niver=통신쓰기(상대,Ec_hankad+보낸수,출력수-보낸수);if(niver>0){보낸수+=niver;if(보낸수==출력수)출력수=보낸수=0;}else if(niver!=-11){Serriñ();return;}}
    if(!출력수&&닫을예정){Serriñ();return;}
    if(!출력수&&타일자리<타일수)타일보내기();
    if(입력수==sizeof(Enankañ)){Serriñ();return;}
    int 받은수=통신읽기(상대,Enankañ+입력수,sizeof(Enankañ)-입력수);
    if(받은수==0||(받은수<0&&받은수!=-11)){Serriñ();return;}if(받은수>0)입력수+=받은수;
    if(출력수||타일자리<타일수)return;
    if(단계==1&&입력수>=12){if(memcmp(Enankañ,"RFB 003.008\n",12)){Serriñ();return;}소비(12);const unsigned char 인증방식[]={1,2};내보내기(인증방식,2);단계=2;return;}
    if(단계==2&&입력수){if(Enankañ[0]!=2||원격난수(도전,16)){Serriñ();return;}소비(1);내보내기(도전,16);단계=3;return;}
    if(단계==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys Ger_tremen;
        for(unsigned 순번=0;순번<8;순번++){unsigned Talvoud=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(Talvoud&1);Talvoud>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&Ger_tremen,열쇠,8);memcpy(정답,도전,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char 벡터[8]={0};br_des_ct_cbcenc_run(&Ger_tremen,벡터,정답+순번,8);memset(벡터,0,8);}
        unsigned 차이=0;for(unsigned 순번=0;순번<16;순번++)차이|=정답[순번]^Enankañ[순번];소비(16);memset(&Ger_tremen,0,sizeof(Ger_tremen));memset(열쇠,0,8);memset(정답,0,16);memset(도전,0,16);
        쓰기32(Ec_hankad,차이?1:0);출력수=4;보낸수=0;
        if(차이){쓰기32(Ec_hankad+4,19);memcpy(Ec_hankad+8,"Authentication fail",19);출력수=27;닫을예정=1;}else 단계=4;return;}
    if(단계==4&&입력수){소비(1);led=보드화면너비();uhelded=보드화면높이();if(!led||!uhelded||led>1920||uhelded>1080){Serriñ();return;}
        if(!보드터미널(7)){const unsigned char 사건[]={30,2,1,0,0,0,0};원격입력넣기(사건,7);}
        memset(Ec_hankad,0,40);쓰기16(Ec_hankad,led);쓰기16(Ec_hankad+2,uhelded);Ec_hankad[4]=32;Ec_hankad[5]=24;Ec_hankad[7]=1;
        쓰기16(Ec_hankad+8,255);쓰기16(Ec_hankad+10,255);쓰기16(Ec_hankad+12,255);Ec_hankad[14]=16;Ec_hankad[15]=8;
        const char *Anv="jkoros native";쓰기32(Ec_hankad+20,strlen(Anv));memcpy(Ec_hankad+24,Anv,strlen(Anv));출력수=24+strlen(Anv);보낸수=0;단계=5;return;}
    if(단계!=5||!입력수)return;
    unsigned 유형=Enankañ[0],필요=유형==0?20:유형==2?4:유형==3?10:유형==4?8:유형==5?6:유형==6?8:0;
    if(!필요){Serriñ();return;}if(입력수<필요)return;
    if(유형==2){unsigned niver=읽기16(Enankañ+2);if(niver>128){Serriñ();return;}필요+=niver*4;}
    if(유형==6){unsigned niver=읽기32(Enankañ+4);if(niver>4096){Serriñ();return;}필요+=niver;}
    if(입력수<필요)return;
    if(유형==0){unsigned bit=Enankañ[4],빨=읽기16(Enankañ+8),eilenn=읽기16(Enankañ+10),파=읽기16(Enankañ+12),빨이=Enankañ[14],초이=Enankañ[15],파이=Enankañ[16];
        if((bit!=16&&bit!=32)||!Enankañ[7]||Enankañ[6]>1||!빨||!eilenn||!파||빨>255||eilenn>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bit)-1)||((uint64_t)eilenn<<초이)>((1ull<<bit)-1)||((uint64_t)파<<파이)>((1ull<<bit)-1)){Serriñ();return;}
        화소크기=bit/8;큰끝=Enankañ[6];빨강최대=빨;초록최대=eilenn;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(유형==3)화면요청(Enankañ);
    else if(유형==4)원격글쇠(읽기32(Enankañ+4),Enankañ[1]!=0);
    else if(유형==5){unsigned 가로좌표=읽기16(Enankañ+2),세로좌표=읽기16(Enankañ+4);if(가로좌표>=led)가로좌표=led-1;if(세로좌표>=uhelded)세로좌표=uhelded-1;
        if(Enankañ[1])원격글쇠확정();
        unsigned char 사건[]={30,1,Enankañ[1],가로좌표&255,가로좌표>>8,세로좌표&255,세로좌표>>8};원격입력넣기(사건,sizeof(사건));}
    소비(필요);
}
