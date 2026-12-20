/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Haɗi, 제한된 입력 Tsawo_Daraja, 비동기 Aika_Daraja, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 화면 Tarin_bayani 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "na_nesa_Daraja.h"
#include "암호기반.h"
#include "furofayil.h"
#include "../Hanyar_sadarwa_tara/Hanyar_sadarwa_tara.h"
#include "../na_ura_mai_kwakwalwa/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t 보드터미널(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,Fiya_Daraja=-1,mumbari_Daraja,닫을예정;
static uintptr_t haɗi_lokaci,다시받을때;
static unsigned char 입력[8192],출력[4096],ƙalubale_Daraja[16];
static unsigned 입력수,출력수,보낸수;
static unsigned 너비,높이,pel_girma=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned 타일수,타일자리,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *자료위치){return(unsigned)자료위치[0]*256+자료위치[1];}
static uint32_t 읽기32(const unsigned char *자료위치){return(uint32_t)자료위치[0]<<24|(uint32_t)자료위치[1]<<16|(uint32_t)자료위치[2]<<8|자료위치[3];}
static void Rubuta_16(unsigned char *자료위치,unsigned Daraja){자료위치[0]=Daraja>>8;자료위치[1]=Daraja;}
static void Rubuta_32(unsigned char *자료위치,uint32_t Daraja){자료위치[0]=Daraja>>24;자료위치[1]=Daraja>>16;자료위치[2]=Daraja>>8;자료위치[3]=Daraja;}
static void Rufe(void){if(Fiya_Daraja>=0)Rufe_Hanyar_sadarwa(Fiya_Daraja);Fiya_Daraja=-1;mumbari_Daraja=0;입력수=출력수=보낸수=0;타일수=타일자리=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *Tarin_bayani,unsigned 수){memcpy(출력,Tarin_bayani,수);출력수=수;보낸수=0;}
static void 소비(unsigned 수){입력수-=수;memmove(입력,입력+수,입력수);}
int masarrafa_na_nesa_Nuna(unsigned Aiki){
    if(Aiki==0){Rufe();if(듣는곳>=0)Rufe_Hanyar_sadarwa(듣는곳);듣는곳=-1;return 0;}
    if(Aiki!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int fot_Daraja=통신끝점만들기(1);if(fot_Daraja<0)return fot_Daraja;통신주소재사용(fot_Daraja);
    int 결과=망주소묶기(fot_Daraja,0,5900);if(!결과)결과=연결기다리기(fot_Daraja);
    if(결과<0){Rufe_Hanyar_sadarwa(fot_Daraja);return 결과;}듣는곳=fot_Daraja;return 0;
}
static uint32_t tayil_taƙaitawa(unsigned 가로,unsigned 세로){
    uint32_t Daraja=2166136261u;
    for(unsigned Maɓallin_Y_Mai_tsarawa=세로;Maɓallin_Y_Mai_tsarawa<세로+16&&Maɓallin_Y_Mai_tsarawa<높이;Maɓallin_Y_Mai_tsarawa++)for(unsigned gamayyar_x=가로;gamayyar_x<가로+32&&gamayyar_x<너비;gamayyar_x++)Daraja=(Daraja^보드화면읽기(gamayyar_x,Maɓallin_Y_Mai_tsarawa))*16777619u;
    return Daraja;
}
static void 화면요청(const unsigned char *자료위치){
    요청가로=읽기16(자료위치+2);요청세로=읽기16(자료위치+4);요청폭=읽기16(자료위치+6);요청높이=읽기16(자료위치+8);
    if(요청가로>=너비||요청세로>=높이)요청폭=요청높이=0;
    if(요청폭>너비-요청가로&&요청가로<너비)요청폭=너비-요청가로;
    if(요청높이>높이-요청세로&&요청세로<높이)요청높이=높이-요청세로;
    타일수=타일자리=0;
    if(요청폭&&요청높이)for(unsigned Maɓallin_Y_Mai_tsarawa=요청세로/16;Maɓallin_Y_Mai_tsarawa<=(요청세로+요청높이-1)/16;Maɓallin_Y_Mai_tsarawa++)for(unsigned gamayyar_x=요청가로/32;gamayyar_x<=(요청가로+요청폭-1)/32;gamayyar_x++){
        unsigned 자리=Maɓallin_Y_Mai_tsarawa*60+gamayyar_x;uint32_t taƙaitawa_Daraja=tayil_taƙaitawa(gamayyar_x*32,Maɓallin_Y_Mai_tsarawa*16);
        if(!자료위치[1]||지난요약[자리]!=taƙaitawa_Daraja)바뀐타일[타일수++]=자리;
    }
    출력[0]=출력[1]=0;Rubuta_16(출력+2,타일수);출력수=4;보낸수=0;
}
static void Aika_tayil(void){
    unsigned 자리=바뀐타일[타일자리++],가로=(자리%60)*32,세로=(자리/60)*16;
    unsigned Ƙarshe_Maɓallin_X=가로+32,Ƙarshe_Maɓallin_Y=세로+16;if(Ƙarshe_Maɓallin_X>너비)Ƙarshe_Maɓallin_X=너비;if(Ƙarshe_Maɓallin_Y>높이)Ƙarshe_Maɓallin_Y=높이;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&세로>=요청세로&&Ƙarshe_Maɓallin_X<=요청가로+요청폭&&Ƙarshe_Maɓallin_Y<=요청세로+요청높이;
    if(전부)지난요약[자리]=tayil_taƙaitawa(가로,세로);
    if(가로<요청가로)가로=요청가로;if(세로<요청세로)세로=요청세로;
    if(Ƙarshe_Maɓallin_X>요청가로+요청폭)Ƙarshe_Maɓallin_X=요청가로+요청폭;if(Ƙarshe_Maɓallin_Y>요청세로+요청높이)Ƙarshe_Maɓallin_Y=요청세로+요청높이;
    Rubuta_16(출력,가로);Rubuta_16(출력+2,세로);Rubuta_16(출력+4,Ƙarshe_Maɓallin_X-가로);Rubuta_16(출력+6,Ƙarshe_Maɓallin_Y-세로);Rubuta_32(출력+8,0);
    출력수=12;보낸수=0;
    for(unsigned Maɓallin_Y_Mai_tsarawa=세로;Maɓallin_Y_Mai_tsarawa<Ƙarshe_Maɓallin_Y;Maɓallin_Y_Mai_tsarawa++)for(unsigned gamayyar_x=가로;gamayyar_x<Ƙarshe_Maɓallin_X;gamayyar_x++){
        uint32_t launi=보드화면읽기(gamayyar_x,Maɓallin_Y_Mai_tsarawa),Daraja=(((launi>>16)&255)*빨강최대/255)<<빨강이동|
            (((launi>>8)&255)*초록최대/255)<<초록이동|((launi&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<pel_girma;순번++)출력[출력수++]=Daraja>>(8*(큰끝?pel_girma-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(Fiya_Daraja<0){if(보드밀리초()<다시받을때)return;Fiya_Daraja=망연결받기(듣는곳);if(Fiya_Daraja<0)return;
        haɗi_lokaci=보드밀리초();mumbari_Daraja=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        pel_girma=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(mumbari_Daraja<5&&보드밀리초()-haɗi_lokaci>15000){Rufe();return;}
    if(출력수){int 수=통신쓰기(Fiya_Daraja,출력+보낸수,출력수-보낸수);if(수>0){보낸수+=수;if(보낸수==출력수)출력수=보낸수=0;}else if(수!=-11){Rufe();return;}}
    if(!출력수&&닫을예정){Rufe();return;}
    if(!출력수&&타일자리<타일수)Aika_tayil();
    if(입력수==sizeof(입력)){Rufe();return;}
    int 받은수=통신읽기(Fiya_Daraja,입력+입력수,sizeof(입력)-입력수);
    if(받은수==0||(받은수<0&&받은수!=-11)){Rufe();return;}if(받은수>0)입력수+=받은수;
    if(출력수||타일자리<타일수)return;
    if(mumbari_Daraja==1&&입력수>=12){if(memcmp(입력,"RFB 003.008\n",12)){Rufe();return;}소비(12);const unsigned char Dabarar_ingantawas[]={1,2};내보내기(Dabarar_ingantawas,2);mumbari_Daraja=2;return;}
    if(mumbari_Daraja==2&&입력수){if(입력[0]!=2||원격난수(ƙalubale_Daraja,16)){Rufe();return;}소비(1);내보내기(ƙalubale_Daraja,16);mumbari_Daraja=3;return;}
    if(mumbari_Daraja==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys kalmar_sirri_Daraja;
        for(unsigned 순번=0;순번<8;순번++){unsigned Daraja=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(Daraja&1);Daraja>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&kalmar_sirri_Daraja,열쇠,8);memcpy(정답,ƙalubale_Daraja,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char zanen_bekta_Daraja[8]={0};br_des_ct_cbcenc_run(&kalmar_sirri_Daraja,zanen_bekta_Daraja,정답+순번,8);memset(zanen_bekta_Daraja,0,8);}
        unsigned 차이=0;for(unsigned 순번=0;순번<16;순번++)차이|=정답[순번]^입력[순번];소비(16);memset(&kalmar_sirri_Daraja,0,sizeof(kalmar_sirri_Daraja));memset(열쇠,0,8);memset(정답,0,16);memset(ƙalubale_Daraja,0,16);
        Rubuta_32(출력,차이?1:0);출력수=4;보낸수=0;
        if(차이){Rubuta_32(출력+4,19);memcpy(출력+8,"Authentication fail",19);출력수=27;닫을예정=1;}else mumbari_Daraja=4;return;}
    if(mumbari_Daraja==4&&입력수){소비(1);너비=보드화면너비();높이=보드화면높이();if(!너비||!높이||너비>1920||높이>1080){Rufe();return;}
        if(!보드터미널(7)){const unsigned char Faruwa[]={30,2,1,0,0,0,0};원격입력넣기(Faruwa,7);}
        memset(출력,0,40);Rubuta_16(출력,너비);Rubuta_16(출력+2,높이);출력[4]=32;출력[5]=24;출력[7]=1;
        Rubuta_16(출력+8,255);Rubuta_16(출력+10,255);Rubuta_16(출력+12,255);출력[14]=16;출력[15]=8;
        const char *Suna="jkoros native";Rubuta_32(출력+20,strlen(Suna));memcpy(출력+24,Suna,strlen(Suna));출력수=24+strlen(Suna);보낸수=0;mumbari_Daraja=5;return;}
    if(mumbari_Daraja!=5||!입력수)return;
    unsigned rubuta_ɓangare=입력[0],필요=rubuta_ɓangare==0?20:rubuta_ɓangare==2?4:rubuta_ɓangare==3?10:rubuta_ɓangare==4?8:rubuta_ɓangare==5?6:rubuta_ɓangare==6?8:0;
    if(!필요){Rufe();return;}if(입력수<필요)return;
    if(rubuta_ɓangare==2){unsigned 수=읽기16(입력+2);if(수>128){Rufe();return;}필요+=수*4;}
    if(rubuta_ɓangare==6){unsigned 수=읽기32(입력+4);if(수>4096){Rufe();return;}필요+=수;}
    if(입력수<필요)return;
    if(rubuta_ɓangare==0){unsigned bit_Daraja=입력[4],빨=읽기16(입력+8),daƙiƙa=읽기16(입력+10),파=읽기16(입력+12),빨이=입력[14],초이=입력[15],파이=입력[16];
        if((bit_Daraja!=16&&bit_Daraja!=32)||!입력[7]||입력[6]>1||!빨||!daƙiƙa||!파||빨>255||daƙiƙa>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bit_Daraja)-1)||((uint64_t)daƙiƙa<<초이)>((1ull<<bit_Daraja)-1)||((uint64_t)파<<파이)>((1ull<<bit_Daraja)-1)){Rufe();return;}
        pel_girma=bit_Daraja/8;큰끝=입력[6];빨강최대=빨;초록최대=daƙiƙa;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(rubuta_ɓangare==3)화면요청(입력);
    else if(rubuta_ɓangare==4)원격글쇠(읽기32(입력+4),입력[1]!=0);
    else if(rubuta_ɓangare==5){unsigned gamayyar_x=읽기16(입력+2),Maɓallin_Y_Mai_tsarawa=읽기16(입력+4);if(gamayyar_x>=너비)gamayyar_x=너비-1;if(Maɓallin_Y_Mai_tsarawa>=높이)Maɓallin_Y_Mai_tsarawa=높이-1;
        if(입력[1])원격글쇠확정();
        unsigned char Faruwa[]={30,1,입력[1],gamayyar_x&255,gamayyar_x>>8,Maɓallin_Y_Mai_tsarawa&255,Maɓallin_Y_Mai_tsarawa>>8};원격입력넣기(Faruwa,sizeof(Faruwa));}
    소비(필요);
}
