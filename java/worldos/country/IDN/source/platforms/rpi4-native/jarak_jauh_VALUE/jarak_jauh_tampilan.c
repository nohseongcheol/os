/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Sambung, 제한된 Masukan panjang_VALUE, 비동기 kirim_VALUE, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 layar data 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "jarak_jauh_VALUE.h"
#include "암호기반.h"
#include "Profil.h"
#include "../jaringan_tumpuk/jaringan_tumpuk.h"
#include "../mesin/화면정보.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(화면암호)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t 보드밀리초(void);
extern uintptr_t Papan_Terminal(uintptr_t);
void 원격글쇠(unsigned,int);
void 원격글쇠초기화(void);
void penerapan_jarak_jauh_Kunci(void);
static int Mendengarkan_peserta=-1,serekan_VALUE=-1,tahap_VALUE,닫을예정;
static uintptr_t koneksi_TIME,다시받을때;
static unsigned char Masukan[8192],keluaranTeks[4096],tantangan_VALUE[16];
static unsigned 입력수,출력수,보낸수;
static unsigned lebar,tinggi,elgam_ukuran=4,큰끝,빨강최대=255,초록최대=255,파랑최대=255,빨강이동=16,초록이동=8,파랑이동;
static uint32_t 지난요약[60*68];
static unsigned short 바뀐타일[60*68];
static unsigned ubin_COUNT,ubin_posisi,요청가로,요청세로,요청폭,요청높이;
static unsigned 읽기16(const unsigned char *data_posisi){return(unsigned)data_posisi[0]*256+data_posisi[1];}
static uint32_t 읽기32(const unsigned char *data_posisi){return(uint32_t)data_posisi[0]<<24|(uint32_t)data_posisi[1]<<16|(uint32_t)data_posisi[2]<<8|data_posisi[3];}
static void tulis_16(unsigned char *data_posisi,unsigned VALUE){data_posisi[0]=VALUE>>8;data_posisi[1]=VALUE;}
static void tulis_32(unsigned char *data_posisi,uint32_t VALUE){data_posisi[0]=VALUE>>24;data_posisi[1]=VALUE>>16;data_posisi[2]=VALUE>>8;data_posisi[3]=VALUE;}
static void Tutup(void){if(serekan_VALUE>=0)Tutup_jaringan(serekan_VALUE);serekan_VALUE=-1;tahap_VALUE=0;입력수=출력수=보낸수=0;ubin_COUNT=ubin_posisi=0;닫을예정=0;원격글쇠초기화();다시받을때=보드밀리초()+500;}
static void 내보내기(const void *data,unsigned 수){memcpy(keluaranTeks,data,수);출력수=수;보낸수=0;}
static void konsumsi_VALUE(unsigned 수){입력수-=수;memmove(Masukan,Masukan+수,입력수);}
int kontrol_jarak_jauh_tampilan(unsigned Aksi){
    if(Aksi==0){Tutup();if(Mendengarkan_peserta>=0)Tutup_jaringan(Mendengarkan_peserta);Mendengarkan_peserta=-1;return 0;}
    if(Aksi!=1)return Mendengarkan_peserta>=0;
    if(Mendengarkan_peserta>=0)return 0;
    int port_VALUE=통신끝점만들기(1);if(port_VALUE<0)return port_VALUE;통신주소재사용(port_VALUE);
    int hasil=망주소묶기(port_VALUE,0,5900);if(!hasil)hasil=연결기다리기(port_VALUE);
    if(hasil<0){Tutup_jaringan(port_VALUE);return hasil;}Mendengarkan_peserta=port_VALUE;return 0;
}
static uint32_t ubin_ringkasan(unsigned 가로,unsigned Vertikal_posisi){
    uint32_t VALUE=2166136261u;
    for(unsigned Y_koordinat=Vertikal_posisi;Y_koordinat<Vertikal_posisi+16&&Y_koordinat<tinggi;Y_koordinat++)for(unsigned koordinat_x=가로;koordinat_x<가로+32&&koordinat_x<lebar;koordinat_x++)VALUE=(VALUE^보드화면읽기(koordinat_x,Y_koordinat))*16777619u;
    return VALUE;
}
static void 화면요청(const unsigned char *data_posisi){
    요청가로=읽기16(data_posisi+2);요청세로=읽기16(data_posisi+4);요청폭=읽기16(data_posisi+6);요청높이=읽기16(data_posisi+8);
    if(요청가로>=lebar||요청세로>=tinggi)요청폭=요청높이=0;
    if(요청폭>lebar-요청가로&&요청가로<lebar)요청폭=lebar-요청가로;
    if(요청높이>tinggi-요청세로&&요청세로<tinggi)요청높이=tinggi-요청세로;
    ubin_COUNT=ubin_posisi=0;
    if(요청폭&&요청높이)for(unsigned Y_koordinat=요청세로/16;Y_koordinat<=(요청세로+요청높이-1)/16;Y_koordinat++)for(unsigned koordinat_x=요청가로/32;koordinat_x<=(요청가로+요청폭-1)/32;koordinat_x++){
        unsigned posisi_INDEX=Y_koordinat*60+koordinat_x;uint32_t ringkasan_VALUE=ubin_ringkasan(koordinat_x*32,Y_koordinat*16);
        if(!data_posisi[1]||지난요약[posisi_INDEX]!=ringkasan_VALUE)바뀐타일[ubin_COUNT++]=posisi_INDEX;
    }
    keluaranTeks[0]=keluaranTeks[1]=0;tulis_16(keluaranTeks+2,ubin_COUNT);출력수=4;보낸수=0;
}
static void kirim_ubin(void){
    unsigned posisi_INDEX=바뀐타일[ubin_posisi++],가로=(posisi_INDEX%60)*32,Vertikal_posisi=(posisi_INDEX/60)*16;
    unsigned mengakhiri_X=가로+32,mengakhiri_Y=Vertikal_posisi+16;if(mengakhiri_X>lebar)mengakhiri_X=lebar;if(mengakhiri_Y>tinggi)mengakhiri_Y=tinggi;
    /* 부분 타일 permintaan 뒤에도 나머지 화소를 보낸 것으로 처리하지 않는다. */
    int 전부=가로>=요청가로&&Vertikal_posisi>=요청세로&&mengakhiri_X<=요청가로+요청폭&&mengakhiri_Y<=요청세로+요청높이;
    if(전부)지난요약[posisi_INDEX]=ubin_ringkasan(가로,Vertikal_posisi);
    if(가로<요청가로)가로=요청가로;if(Vertikal_posisi<요청세로)Vertikal_posisi=요청세로;
    if(mengakhiri_X>요청가로+요청폭)mengakhiri_X=요청가로+요청폭;if(mengakhiri_Y>요청세로+요청높이)mengakhiri_Y=요청세로+요청높이;
    tulis_16(keluaranTeks,가로);tulis_16(keluaranTeks+2,Vertikal_posisi);tulis_16(keluaranTeks+4,mengakhiri_X-가로);tulis_16(keluaranTeks+6,mengakhiri_Y-Vertikal_posisi);tulis_32(keluaranTeks+8,0);
    출력수=12;보낸수=0;
    for(unsigned Y_koordinat=Vertikal_posisi;Y_koordinat<mengakhiri_Y;Y_koordinat++)for(unsigned koordinat_x=가로;koordinat_x<mengakhiri_X;koordinat_x++){
        uint32_t warna=보드화면읽기(koordinat_x,Y_koordinat),VALUE=(((warna>>16)&255)*빨강최대/255)<<빨강이동|
            (((warna>>8)&255)*초록최대/255)<<초록이동|((warna&255)*파랑최대/255)<<파랑이동;
        for(unsigned 순번=0;순번<elgam_ukuran;순번++)keluaranTeks[출력수++]=VALUE>>(8*(큰끝?elgam_ukuran-1-순번:순번));
    }
}
void 원격화면살피기(void){
    if(Mendengarkan_peserta<0)return;
    if(serekan_VALUE<0){if(보드밀리초()<다시받을때)return;serekan_VALUE=망연결받기(Mendengarkan_peserta);if(serekan_VALUE<0)return;
        koneksi_TIME=보드밀리초();tahap_VALUE=1;내보내기("RFB 003.008\n",12);memset(지난요약,0,sizeof(지난요약));
        elgam_ukuran=4;큰끝=0;빨강최대=초록최대=파랑최대=255;빨강이동=16;초록이동=8;파랑이동=0;}
    if(tahap_VALUE<5&&보드밀리초()-koneksi_TIME>15000){Tutup();return;}
    if(출력수){int 수=통신쓰기(serekan_VALUE,keluaranTeks+보낸수,출력수-보낸수);if(수>0){보낸수+=수;if(보낸수==출력수)출력수=보낸수=0;}else if(수!=-11){Tutup();return;}}
    if(!출력수&&닫을예정){Tutup();return;}
    if(!출력수&&ubin_posisi<ubin_COUNT)kirim_ubin();
    if(입력수==sizeof(Masukan)){Tutup();return;}
    int RECEIVED_COUNT=통신읽기(serekan_VALUE,Masukan+입력수,sizeof(Masukan)-입력수);
    if(RECEIVED_COUNT==0||(RECEIVED_COUNT<0&&RECEIVED_COUNT!=-11)){Tutup();return;}if(RECEIVED_COUNT>0)입력수+=RECEIVED_COUNT;
    if(출력수||ubin_posisi<ubin_COUNT)return;
    if(tahap_VALUE==1&&입력수>=12){if(memcmp(Masukan,"RFB 003.008\n",12)){Tutup();return;}konsumsi_VALUE(12);const unsigned char metode_aut[]={1,2};내보내기(metode_aut,2);tahap_VALUE=2;return;}
    if(tahap_VALUE==2&&입력수){if(Masukan[0]!=2||jarak_jauh_acak(tantangan_VALUE,16)){Tutup();return;}konsumsi_VALUE(1);내보내기(tantangan_VALUE,16);tahap_VALUE=3;return;}
    if(tahap_VALUE==3&&입력수>=16){unsigned char 열쇠[8],정답[16];br_des_ct_cbcenc_keys sandi_VALUE;
        for(unsigned 순번=0;순번<8;순번++){unsigned VALUE=화면암호[순번],뒤집음=0;for(unsigned 안쪽순번=0;안쪽순번<8;안쪽순번++){뒤집음=(뒤집음<<1)|(VALUE&1);VALUE>>=1;}열쇠[순번]=뒤집음;}
        br_des_ct_cbcenc_init(&sandi_VALUE,열쇠,8);memcpy(정답,tantangan_VALUE,16);
        for(unsigned 순번=0;순번<16;순번+=8){unsigned char vektor_VALUE[8]={0};br_des_ct_cbcenc_run(&sandi_VALUE,vektor_VALUE,정답+순번,8);memset(vektor_VALUE,0,8);}
        unsigned selisih=0;for(unsigned 순번=0;순번<16;순번++)selisih|=정답[순번]^Masukan[순번];konsumsi_VALUE(16);memset(&sandi_VALUE,0,sizeof(sandi_VALUE));memset(열쇠,0,8);memset(정답,0,16);memset(tantangan_VALUE,0,16);
        tulis_32(keluaranTeks,selisih?1:0);출력수=4;보낸수=0;
        if(selisih){tulis_32(keluaranTeks+4,19);memcpy(keluaranTeks+8,"Authentication fail",19);출력수=27;닫을예정=1;}else tahap_VALUE=4;return;}
    if(tahap_VALUE==4&&입력수){konsumsi_VALUE(1);lebar=보드화면너비();tinggi=보드화면높이();if(!lebar||!tinggi||lebar>1920||tinggi>1080){Tutup();return;}
        if(!Papan_Terminal(7)){const unsigned char Even[]={30,2,1,0,0,0,0};원격입력넣기(Even,7);}
        memset(keluaranTeks,0,40);tulis_16(keluaranTeks,lebar);tulis_16(keluaranTeks+2,tinggi);keluaranTeks[4]=32;keluaranTeks[5]=24;keluaranTeks[7]=1;
        tulis_16(keluaranTeks+8,255);tulis_16(keluaranTeks+10,255);tulis_16(keluaranTeks+12,255);keluaranTeks[14]=16;keluaranTeks[15]=8;
        const char *Nama_2="jkoros native";tulis_32(keluaranTeks+20,strlen(Nama_2));memcpy(keluaranTeks+24,Nama_2,strlen(Nama_2));출력수=24+strlen(Nama_2);보낸수=0;tahap_VALUE=5;return;}
    if(tahap_VALUE!=5||!입력수)return;
    unsigned TYPE_area=Masukan[0],필요=TYPE_area==0?20:TYPE_area==2?4:TYPE_area==3?10:TYPE_area==4?8:TYPE_area==5?6:TYPE_area==6?8:0;
    if(!필요){Tutup();return;}if(입력수<필요)return;
    if(TYPE_area==2){unsigned 수=읽기16(Masukan+2);if(수>128){Tutup();return;}필요+=수*4;}
    if(TYPE_area==6){unsigned 수=읽기32(Masukan+4);if(수>4096){Tutup();return;}필요+=수;}
    if(입력수<필요)return;
    if(TYPE_area==0){unsigned bit_VALUE=Masukan[4],빨=읽기16(Masukan+8),detik=읽기16(Masukan+10),파=읽기16(Masukan+12),빨이=Masukan[14],초이=Masukan[15],파이=Masukan[16];
        if((bit_VALUE!=16&&bit_VALUE!=32)||!Masukan[7]||Masukan[6]>1||!빨||!detik||!파||빨>255||detik>255||파>255||빨이>24||초이>24||파이>24||
           ((uint64_t)빨<<빨이)>((1ull<<bit_VALUE)-1)||((uint64_t)detik<<초이)>((1ull<<bit_VALUE)-1)||((uint64_t)파<<파이)>((1ull<<bit_VALUE)-1)){Tutup();return;}
        elgam_ukuran=bit_VALUE/8;큰끝=Masukan[6];빨강최대=빨;초록최대=detik;파랑최대=파;빨강이동=빨이;초록이동=초이;파랑이동=파이;memset(지난요약,0,sizeof(지난요약));
    }else if(TYPE_area==3)화면요청(Masukan);
    else if(TYPE_area==4)원격글쇠(읽기32(Masukan+4),Masukan[1]!=0);
    else if(TYPE_area==5){unsigned koordinat_x=읽기16(Masukan+2),Y_koordinat=읽기16(Masukan+4);if(koordinat_x>=lebar)koordinat_x=lebar-1;if(Y_koordinat>=tinggi)Y_koordinat=tinggi-1;
        if(Masukan[1])penerapan_jarak_jauh_Kunci();
        unsigned char Even[]={30,1,Masukan[1],koordinat_x&255,koordinat_x>>8,Y_koordinat&255,Y_koordinat>>8};원격입력넣기(Even,sizeof(Even));}
    konsumsi_VALUE(필요);
}
