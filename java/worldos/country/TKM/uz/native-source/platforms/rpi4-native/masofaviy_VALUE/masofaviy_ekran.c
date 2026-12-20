/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Ulanish, 제한된 Kiritish uzunlik_VALUE, 비동기 yuborish_VALUE, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 화면 ma_lumotlar 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "masofaviy_VALUE.h"
#include "암호기반.h"
#include "Profil.h"
#include "../Tarmoq_Stack/Tarmoq_Stack.h"
#include "../mashina/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t yozuv_taxtasi_Terminal(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,bir_rangli_VALUE=-1,bosqich_VALUE,닫을예정;
static uintptr_t aloqa_TIME,다시받을때;
static unsigned char Kiritish[8192],출력[4096],chaqiruv_VALUE[16];
static unsigned 입력수,출력수,보낸수;
static unsigned kenglik,balandlik,piksel_o_lcham=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned plitka_COUNT,plitka_holat,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *ma_lumotlar_holat){return(unsigned)ma_lumotlar_holat[0]*256+ma_lumotlar_holat[1];}
static uint32_t 읽기32(const unsigned char *ma_lumotlar_holat){return(uint32_t)ma_lumotlar_holat[0]<<24|(uint32_t)ma_lumotlar_holat[1]<<16|(uint32_t)ma_lumotlar_holat[2]<<8|ma_lumotlar_holat[3];}
static void yozmoq_16(unsigned char *ma_lumotlar_holat,unsigned VALUE){ma_lumotlar_holat[0]=VALUE>>8;ma_lumotlar_holat[1]=VALUE;}
static void yozmoq_32(unsigned char *ma_lumotlar_holat,uint32_t VALUE){ma_lumotlar_holat[0]=VALUE>>24;ma_lumotlar_holat[1]=VALUE>>16;ma_lumotlar_holat[2]=VALUE>>8;ma_lumotlar_holat[3]=VALUE;}
static void Yopish(void){if(bir_rangli_VALUE>=0)yopmoq_Tarmoq(bir_rangli_VALUE);bir_rangli_VALUE=-1;bosqich_VALUE=0;입력수=출력수=보낸수=0;plitka_COUNT=plitka_holat=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *ma_lumotlar,unsigned 수){memcpy(출력,ma_lumotlar,수);출력수=수;보낸수=0;}
static void 소비(unsigned 수){입력수-=수;memmove(Kiritish,Kiritish+수,입력수);}
int boshqaruv_masofaviy_ekran(unsigned Amal){
    if(Amal==0){Yopish();if(듣는곳>=0)yopmoq_Tarmoq(듣는곳);듣는곳=-1;return 0;}
    if(Amal!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int port_VALUE=통신끝점만들기(1);if(port_VALUE<0)return port_VALUE;통신주소재사용(port_VALUE);
    int o_lchov=망주소묶기(port_VALUE,0,5900);if(!o_lchov)o_lchov=연결기다리기(port_VALUE);
    if(o_lchov<0){yopmoq_Tarmoq(port_VALUE);return o_lchov;}듣는곳=port_VALUE;return 0;
}
static uint32_t plitka_xulosa(unsigned 가로,unsigned Vertikal_holat){
    uint32_t VALUE=2166136261u;
    for(unsigned Y_tugmasi_koordinat=Vertikal_holat;Y_tugmasi_koordinat<Vertikal_holat+16&&Y_tugmasi_koordinat<balandlik;Y_tugmasi_koordinat++)for(unsigned x_koordinata=가로;x_koordinata<가로+32&&x_koordinata<kenglik;x_koordinata++)VALUE=(VALUE^보드화면읽기(x_koordinata,Y_tugmasi_koordinat))*16777619u;
    return VALUE;
}
static void 화면요청(const unsigned char *ma_lumotlar_holat){
    요청가로=읽기16(ma_lumotlar_holat+2);요청세로=읽기16(ma_lumotlar_holat+4);요청폭=읽기16(ma_lumotlar_holat+6);요청높이=읽기16(ma_lumotlar_holat+8);
    if(요청가로>=kenglik||요청세로>=balandlik)요청폭=요청높이=0;
    if(요청폭>kenglik-요청가로&&요청가로<kenglik)요청폭=kenglik-요청가로;
    if(요청높이>balandlik-요청세로&&요청세로<balandlik)요청높이=balandlik-요청세로;
    plitka_COUNT=plitka_holat=0;
    if(요청폭&&요청높이)for(unsigned Y_tugmasi_koordinat=요청세로/16;Y_tugmasi_koordinat<=(요청세로+요청높이-1)/16;Y_tugmasi_koordinat++)for(unsigned x_koordinata=요청가로/32;x_koordinata<=(요청가로+요청폭-1)/32;x_koordinata++){
        unsigned holat_INDEX=Y_tugmasi_koordinat*60+x_koordinata;uint32_t xulosa_VALUE=plitka_xulosa(x_koordinata*32,Y_tugmasi_koordinat*16);
        if(!ma_lumotlar_holat[1]||지난요약[holat_INDEX]!=xulosa_VALUE)바뀐타일[plitka_COUNT++]=holat_INDEX;
    }
    출력[0]=출력[1]=0;yozmoq_16(출력+2,plitka_COUNT);출력수=4;보낸수=0;
}
static void yuborish_plitka(void){
    unsigned holat_INDEX=바뀐타일[plitka_holat++],가로=(holat_INDEX%60)*32,Vertikal_holat=(holat_INDEX/60)*16;
    unsigned to_xtatmoq_X_tugmasi=가로+32,to_xtatmoq_Y_tugmasi=Vertikal_holat+16;if(to_xtatmoq_X_tugmasi>kenglik)to_xtatmoq_X_tugmasi=kenglik;if(to_xtatmoq_Y_tugmasi>balandlik)to_xtatmoq_Y_tugmasi=balandlik;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&Vertikal_holat>=요청세로&&to_xtatmoq_X_tugmasi<=요청가로+요청폭&&to_xtatmoq_Y_tugmasi<=요청세로+요청높이;
    if(전부)지난요약[holat_INDEX]=plitka_xulosa(가로,Vertikal_holat);
    if(가로<요청가로)가로=요청가로;if(Vertikal_holat<요청세로)Vertikal_holat=요청세로;
    if(to_xtatmoq_X_tugmasi>요청가로+요청폭)to_xtatmoq_X_tugmasi=요청가로+요청폭;if(to_xtatmoq_Y_tugmasi>요청세로+요청높이)to_xtatmoq_Y_tugmasi=요청세로+요청높이;
    yozmoq_16(출력,가로);yozmoq_16(출력+2,Vertikal_holat);yozmoq_16(출력+4,to_xtatmoq_X_tugmasi-가로);yozmoq_16(출력+6,to_xtatmoq_Y_tugmasi-Vertikal_holat);yozmoq_32(출력+8,0);
    출력수=12;보낸수=0;
    for(unsigned Y_tugmasi_koordinat=Vertikal_holat;Y_tugmasi_koordinat<to_xtatmoq_Y_tugmasi;Y_tugmasi_koordinat++)for(unsigned x_koordinata=가로;x_koordinata<to_xtatmoq_X_tugmasi;x_koordinata++){
        uint32_t rang=보드화면읽기(x_koordinata,Y_tugmasi_koordinat),VALUE=(((rang>>16)&255)*빨강최대/255)<<빨강이동|
            (((rang>>8)&255)*초록최대/255)<<초록이동|((rang&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<piksel_o_lcham;순번++)출력[출력수++]=VALUE>>(8*(큰끝?piksel_o_lcham-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(bir_rangli_VALUE<0){if(보드밀리초()<다시받을때)return;bir_rangli_VALUE=망연결받기(듣는곳);if(bir_rangli_VALUE<0)return;
        aloqa_TIME=보드밀리초();bosqich_VALUE=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        piksel_o_lcham=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(bosqich_VALUE<5&&보드밀리초()-aloqa_TIME>15000){Yopish();return;}
    if(출력수){int 수=통신쓰기(bir_rangli_VALUE,출력+보낸수,출력수-보낸수);if(수>0){보낸수+=수;if(보낸수==출력수)출력수=보낸수=0;}else if(수!=-11){Yopish();return;}}
    if(!출력수&&닫을예정){Yopish();return;}
    if(!출력수&&plitka_holat<plitka_COUNT)yuborish_plitka();
    if(입력수==sizeof(Kiritish)){Yopish();return;}
    int RECEIVED_COUNT=통신읽기(bir_rangli_VALUE,Kiritish+입력수,sizeof(Kiritish)-입력수);
    if(RECEIVED_COUNT==0||(RECEIVED_COUNT<0&&RECEIVED_COUNT!=-11)){Yopish();return;}if(RECEIVED_COUNT>0)입력수+=RECEIVED_COUNT;
    if(출력수||plitka_holat<plitka_COUNT)return;
    if(bosqich_VALUE==1&&입력수>=12){if(memcmp(Kiritish,"RFB 003.008\n",12)){Yopish();return;}소비(12);const unsigned char haqiqiyligini_tekshirish_tarzi[]={1,2};내보내기(haqiqiyligini_tekshirish_tarzi,2);bosqich_VALUE=2;return;}
    if(bosqich_VALUE==2&&입력수){if(Kiritish[0]!=2||원격난수(chaqiruv_VALUE,16)){Yopish();return;}소비(1);내보내기(chaqiruv_VALUE,16);bosqich_VALUE=3;return;}
    if(bosqich_VALUE==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys parol_VALUE;
        for(unsigned 순번=0;순번<8;순번++){unsigned VALUE=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(VALUE&1);VALUE>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&parol_VALUE,열쇠,8);memcpy(정답,chaqiruv_VALUE,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char vektor_VALUE[8]={0};br_des_ct_cbcenc_run(&parol_VALUE,vektor_VALUE,정답+순번,8);memset(vektor_VALUE,0,8);}
        unsigned 차이=0;for(unsigned 순번=0;순번<16;순번++)차이|=정답[순번]^Kiritish[순번];소비(16);memset(&parol_VALUE,0,sizeof(parol_VALUE));memset(열쇠,0,8);memset(정답,0,16);memset(chaqiruv_VALUE,0,16);
        yozmoq_32(출력,차이?1:0);출력수=4;보낸수=0;
        if(차이){yozmoq_32(출력+4,19);memcpy(출력+8,"Authentication fail",19);출력수=27;닫을예정=1;}else bosqich_VALUE=4;return;}
    if(bosqich_VALUE==4&&입력수){소비(1);kenglik=보드화면너비();balandlik=보드화면높이();if(!kenglik||!balandlik||kenglik>1920||balandlik>1080){Yopish();return;}
        if(!yozuv_taxtasi_Terminal(7)){const unsigned char hodisa[]={30,2,1,0,0,0,0};원격입력넣기(hodisa,7);}
        memset(출력,0,40);yozmoq_16(출력,kenglik);yozmoq_16(출력+2,balandlik);출력[4]=32;출력[5]=24;출력[7]=1;
        yozmoq_16(출력+8,255);yozmoq_16(출력+10,255);yozmoq_16(출력+12,255);출력[14]=16;출력[15]=8;
        const char *Nomi="jkoros native";yozmoq_32(출력+20,strlen(Nomi));memcpy(출력+24,Nomi,strlen(Nomi));출력수=24+strlen(Nomi);보낸수=0;bosqich_VALUE=5;return;}
    if(bosqich_VALUE!=5||!입력수)return;
    unsigned TYPE_toifa=Kiritish[0],필요=TYPE_toifa==0?20:TYPE_toifa==2?4:TYPE_toifa==3?10:TYPE_toifa==4?8:TYPE_toifa==5?6:TYPE_toifa==6?8:0;
    if(!필요){Yopish();return;}if(입력수<필요)return;
    if(TYPE_toifa==2){unsigned 수=읽기16(Kiritish+2);if(수>128){Yopish();return;}필요+=수*4;}
    if(TYPE_toifa==6){unsigned 수=읽기32(Kiritish+4);if(수>4096){Yopish();return;}필요+=수;}
    if(입력수<필요)return;
    if(TYPE_toifa==0){unsigned bit_VALUE=Kiritish[4],빨=읽기16(Kiritish+8),soniya=읽기16(Kiritish+10),파=읽기16(Kiritish+12),빨이=Kiritish[14],초이=Kiritish[15],파이=Kiritish[16];
        if((bit_VALUE!=16&&bit_VALUE!=32)||!Kiritish[7]||Kiritish[6]>1||!빨||!soniya||!파||빨>255||soniya>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bit_VALUE)-1)||((uint64_t)soniya<<초이)>((1ull<<bit_VALUE)-1)||((uint64_t)파<<파이)>((1ull<<bit_VALUE)-1)){Yopish();return;}
        piksel_o_lcham=bit_VALUE/8;큰끝=Kiritish[6];빨강최대=빨;초록최대=soniya;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(TYPE_toifa==3)화면요청(Kiritish);
    else if(TYPE_toifa==4)원격글쇠(읽기32(Kiritish+4),Kiritish[1]!=0);
    else if(TYPE_toifa==5){unsigned x_koordinata=읽기16(Kiritish+2),Y_tugmasi_koordinat=읽기16(Kiritish+4);if(x_koordinata>=kenglik)x_koordinata=kenglik-1;if(Y_tugmasi_koordinat>=balandlik)Y_tugmasi_koordinat=balandlik-1;
        if(Kiritish[1])원격글쇠확정();
        unsigned char hodisa[]={30,1,Kiritish[1],x_koordinata&255,x_koordinata>>8,Y_tugmasi_koordinat&255,Y_tugmasi_koordinat>>8};원격입력넣기(hodisa,sizeof(hodisa));}
    소비(필요);
}
