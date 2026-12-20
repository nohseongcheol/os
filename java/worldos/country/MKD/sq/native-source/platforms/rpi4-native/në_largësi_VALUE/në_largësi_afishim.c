/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Lidhu, 제한된 Hyrje gjatësi_VALUE, 비동기 dërgoj_VALUE, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 ekran të_dhëna 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "në_largësi_VALUE.h"
#include "암호기반.h"
#include "profil.h"
#include "../rrjet_Stivë/rrjet_Stivë.h"
#include "../makinë/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t panel_Terminali(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void 원격글쇠확정(void);
static int 듣는곳=-1,homolog_VALUE=-1,fazë_VALUE,닫을예정;
static uintptr_t lidhje_Ora,다시받을때;
static unsigned char Hyrje[8192],출력[4096],sfidë_VALUE[16];
static unsigned 입력수,출력수,보낸수;
static unsigned gjerësia,lartësia,pikëz_ndryshoj_përmasat=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned kuadrat_COUNT,kuadrat_pozicioni,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *të_dhëna_pozicioni){return(unsigned)të_dhëna_pozicioni[0]*256+të_dhëna_pozicioni[1];}
static uint32_t 읽기32(const unsigned char *të_dhëna_pozicioni){return(uint32_t)të_dhëna_pozicioni[0]<<24|(uint32_t)të_dhëna_pozicioni[1]<<16|(uint32_t)të_dhëna_pozicioni[2]<<8|të_dhëna_pozicioni[3];}
static void shkruaj_16(unsigned char *të_dhëna_pozicioni,unsigned VALUE){të_dhëna_pozicioni[0]=VALUE>>8;të_dhëna_pozicioni[1]=VALUE;}
static void shkruaj_32(unsigned char *të_dhëna_pozicioni,uint32_t VALUE){të_dhëna_pozicioni[0]=VALUE>>24;të_dhëna_pozicioni[1]=VALUE>>16;të_dhëna_pozicioni[2]=VALUE>>8;të_dhëna_pozicioni[3]=VALUE;}
static void Mbyll(void){if(homolog_VALUE>=0)mbyll_rrjet(homolog_VALUE);homolog_VALUE=-1;fazë_VALUE=0;입력수=출력수=보낸수=0;kuadrat_COUNT=kuadrat_pozicioni=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *të_dhëna,unsigned 수){memcpy(출력,të_dhëna,수);출력수=수;보낸수=0;}
static void 소비(unsigned 수){입력수-=수;memmove(Hyrje,Hyrje+수,입력수);}
int kontroll_në_largësi_afishim(unsigned Veprim){
    if(Veprim==0){Mbyll();if(듣는곳>=0)mbyll_rrjet(듣는곳);듣는곳=-1;return 0;}
    if(Veprim!=1)return 듣는곳>=0;
    if(듣는곳>=0)return 0;
    int portë_VALUE=통신끝점만들기(1);if(portë_VALUE<0)return portë_VALUE;통신주소재사용(portë_VALUE);
    int llogaritje=망주소묶기(portë_VALUE,0,5900);if(!llogaritje)llogaritje=연결기다리기(portë_VALUE);
    if(llogaritje<0){mbyll_rrjet(portë_VALUE);return llogaritje;}듣는곳=portë_VALUE;return 0;
}
static uint32_t kuadrat_përmbledhje(unsigned 가로,unsigned Vertikal_pozicioni){
    uint32_t VALUE=2166136261u;
    for(unsigned Y_koordinatë=Vertikal_pozicioni;Y_koordinatë<Vertikal_pozicioni+16&&Y_koordinatë<lartësia;Y_koordinatë++)for(unsigned koordinata_x=가로;koordinata_x<가로+32&&koordinata_x<gjerësia;koordinata_x++)VALUE=(VALUE^보드화면읽기(koordinata_x,Y_koordinatë))*16777619u;
    return VALUE;
}
static void 화면요청(const unsigned char *të_dhëna_pozicioni){
    요청가로=읽기16(të_dhëna_pozicioni+2);요청세로=읽기16(të_dhëna_pozicioni+4);요청폭=읽기16(të_dhëna_pozicioni+6);요청높이=읽기16(të_dhëna_pozicioni+8);
    if(요청가로>=gjerësia||요청세로>=lartësia)요청폭=요청높이=0;
    if(요청폭>gjerësia-요청가로&&요청가로<gjerësia)요청폭=gjerësia-요청가로;
    if(요청높이>lartësia-요청세로&&요청세로<lartësia)요청높이=lartësia-요청세로;
    kuadrat_COUNT=kuadrat_pozicioni=0;
    if(요청폭&&요청높이)for(unsigned Y_koordinatë=요청세로/16;Y_koordinatë<=(요청세로+요청높이-1)/16;Y_koordinatë++)for(unsigned koordinata_x=요청가로/32;koordinata_x<=(요청가로+요청폭-1)/32;koordinata_x++){
        unsigned pozicioni_INDEX=Y_koordinatë*60+koordinata_x;uint32_t përmbledhje_VALUE=kuadrat_përmbledhje(koordinata_x*32,Y_koordinatë*16);
        if(!të_dhëna_pozicioni[1]||지난요약[pozicioni_INDEX]!=përmbledhje_VALUE)바뀐타일[kuadrat_COUNT++]=pozicioni_INDEX;
    }
    출력[0]=출력[1]=0;shkruaj_16(출력+2,kuadrat_COUNT);출력수=4;보낸수=0;
}
static void dërgoj_kuadrat(void){
    unsigned pozicioni_INDEX=바뀐타일[kuadrat_pozicioni++],가로=(pozicioni_INDEX%60)*32,Vertikal_pozicioni=(pozicioni_INDEX/60)*16;
    unsigned mbaroj_X=가로+32,mbaroj_Y=Vertikal_pozicioni+16;if(mbaroj_X>gjerësia)mbaroj_X=gjerësia;if(mbaroj_Y>lartësia)mbaroj_Y=lartësia;
    /* 부분 타일 요청 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&Vertikal_pozicioni>=요청세로&&mbaroj_X<=요청가로+요청폭&&mbaroj_Y<=요청세로+요청높이;
    if(전부)지난요약[pozicioni_INDEX]=kuadrat_përmbledhje(가로,Vertikal_pozicioni);
    if(가로<요청가로)가로=요청가로;if(Vertikal_pozicioni<요청세로)Vertikal_pozicioni=요청세로;
    if(mbaroj_X>요청가로+요청폭)mbaroj_X=요청가로+요청폭;if(mbaroj_Y>요청세로+요청높이)mbaroj_Y=요청세로+요청높이;
    shkruaj_16(출력,가로);shkruaj_16(출력+2,Vertikal_pozicioni);shkruaj_16(출력+4,mbaroj_X-가로);shkruaj_16(출력+6,mbaroj_Y-Vertikal_pozicioni);shkruaj_32(출력+8,0);
    출력수=12;보낸수=0;
    for(unsigned Y_koordinatë=Vertikal_pozicioni;Y_koordinatë<mbaroj_Y;Y_koordinatë++)for(unsigned koordinata_x=가로;koordinata_x<mbaroj_X;koordinata_x++){
        uint32_t ngjyrë=보드화면읽기(koordinata_x,Y_koordinatë),VALUE=(((ngjyrë>>16)&255)*빨강최대/255)<<빨강이동|
            (((ngjyrë>>8)&255)*초록최대/255)<<초록이동|((ngjyrë&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<pikëz_ndryshoj_përmasat;순번++)출력[출력수++]=VALUE>>(8*(큰끝?pikëz_ndryshoj_përmasat-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(듣는곳<0)return;
    if(homolog_VALUE<0){if(보드밀리초()<다시받을때)return;homolog_VALUE=망연결받기(듣는곳);if(homolog_VALUE<0)return;
        lidhje_Ora=보드밀리초();fazë_VALUE=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        pikëz_ndryshoj_përmasat=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(fazë_VALUE<5&&보드밀리초()-lidhje_Ora>15000){Mbyll();return;}
    if(출력수){int 수=통신쓰기(homolog_VALUE,출력+보낸수,출력수-보낸수);if(수>0){보낸수+=수;if(보낸수==출력수)출력수=보낸수=0;}else if(수!=-11){Mbyll();return;}}
    if(!출력수&&닫을예정){Mbyll();return;}
    if(!출력수&&kuadrat_pozicioni<kuadrat_COUNT)dërgoj_kuadrat();
    if(입력수==sizeof(Hyrje)){Mbyll();return;}
    int RECEIVED_COUNT=통신읽기(homolog_VALUE,Hyrje+입력수,sizeof(Hyrje)-입력수);
    if(RECEIVED_COUNT==0||(RECEIVED_COUNT<0&&RECEIVED_COUNT!=-11)){Mbyll();return;}if(RECEIVED_COUNT>0)입력수+=RECEIVED_COUNT;
    if(출력수||kuadrat_pozicioni<kuadrat_COUNT)return;
    if(fazë_VALUE==1&&입력수>=12){if(memcmp(Hyrje,"RFB 003.008\n",12)){Mbyll();return;}소비(12);const unsigned char metoda_e_vërtetimit[]={1,2};내보내기(metoda_e_vërtetimit,2);fazë_VALUE=2;return;}
    if(fazë_VALUE==2&&입력수){if(Hyrje[0]!=2||원격난수(sfidë_VALUE,16)){Mbyll();return;}소비(1);내보내기(sfidë_VALUE,16);fazë_VALUE=3;return;}
    if(fazë_VALUE==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys fjalëkalim_VALUE;
        for(unsigned 순번=0;순번<8;순번++){unsigned VALUE=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(VALUE&1);VALUE>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&fjalëkalim_VALUE,열쇠,8);memcpy(정답,sfidë_VALUE,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char vektor_VALUE[8]={0};br_des_ct_cbcenc_run(&fjalëkalim_VALUE,vektor_VALUE,정답+순번,8);memset(vektor_VALUE,0,8);}
        unsigned 차이=0;for(unsigned 순번=0;순번<16;순번++)차이|=정답[순번]^Hyrje[순번];소비(16);memset(&fjalëkalim_VALUE,0,sizeof(fjalëkalim_VALUE));memset(열쇠,0,8);memset(정답,0,16);memset(sfidë_VALUE,0,16);
        shkruaj_32(출력,차이?1:0);출력수=4;보낸수=0;
        if(차이){shkruaj_32(출력+4,19);memcpy(출력+8,"Authentication fail",19);출력수=27;닫을예정=1;}else fazë_VALUE=4;return;}
    if(fazë_VALUE==4&&입력수){소비(1);gjerësia=보드화면너비();lartësia=보드화면높이();if(!gjerësia||!lartësia||gjerësia>1920||lartësia>1080){Mbyll();return;}
        if(!panel_Terminali(7)){const unsigned char Ngjarje[]={30,2,1,0,0,0,0};원격입력넣기(Ngjarje,7);}
        memset(출력,0,40);shkruaj_16(출력,gjerësia);shkruaj_16(출력+2,lartësia);출력[4]=32;출력[5]=24;출력[7]=1;
        shkruaj_16(출력+8,255);shkruaj_16(출력+10,255);shkruaj_16(출력+12,255);출력[14]=16;출력[15]=8;
        const char *Emër="jkoros native";shkruaj_32(출력+20,strlen(Emër));memcpy(출력+24,Emër,strlen(Emër));출력수=24+strlen(Emër);보낸수=0;fazë_VALUE=5;return;}
    if(fazë_VALUE!=5||!입력수)return;
    unsigned TYPE_kategori=Hyrje[0],필요=TYPE_kategori==0?20:TYPE_kategori==2?4:TYPE_kategori==3?10:TYPE_kategori==4?8:TYPE_kategori==5?6:TYPE_kategori==6?8:0;
    if(!필요){Mbyll();return;}if(입력수<필요)return;
    if(TYPE_kategori==2){unsigned 수=읽기16(Hyrje+2);if(수>128){Mbyll();return;}필요+=수*4;}
    if(TYPE_kategori==6){unsigned 수=읽기32(Hyrje+4);if(수>4096){Mbyll();return;}필요+=수;}
    if(입력수<필요)return;
    if(TYPE_kategori==0){unsigned bit_VALUE=Hyrje[4],빨=읽기16(Hyrje+8),sekondë=읽기16(Hyrje+10),파=읽기16(Hyrje+12),빨이=Hyrje[14],초이=Hyrje[15],파이=Hyrje[16];
        if((bit_VALUE!=16&&bit_VALUE!=32)||!Hyrje[7]||Hyrje[6]>1||!빨||!sekondë||!파||빨>255||sekondë>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bit_VALUE)-1)||((uint64_t)sekondë<<초이)>((1ull<<bit_VALUE)-1)||((uint64_t)파<<파이)>((1ull<<bit_VALUE)-1)){Mbyll();return;}
        pikëz_ndryshoj_përmasat=bit_VALUE/8;큰끝=Hyrje[6];빨강최대=빨;초록최대=sekondë;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(TYPE_kategori==3)화면요청(Hyrje);
    else if(TYPE_kategori==4)원격글쇠(읽기32(Hyrje+4),Hyrje[1]!=0);
    else if(TYPE_kategori==5){unsigned koordinata_x=읽기16(Hyrje+2),Y_koordinatë=읽기16(Hyrje+4);if(koordinata_x>=gjerësia)koordinata_x=gjerësia-1;if(Y_koordinatë>=lartësia)Y_koordinatë=lartësia-1;
        if(Hyrje[1])원격글쇠확정();
        unsigned char Ngjarje[]={30,1,Hyrje[1],koordinata_x&255,koordinata_x>>8,Y_koordinatë&255,Y_koordinatë>>8};원격입력넣기(Ngjarje,sizeof(Ngjarje));}
    소비(필요);
}
