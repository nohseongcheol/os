#include "jarak_jauh_VALUE.h"
#include <string.h>
#include "두벌식표.h"
static unsigned kontrol_VALUE,tombol_SHIFT,한글;
typedef struct {unsigned 첫,tengah,끝;} 조합상태;
static 조합상태 조합,LOG_baris[16];
static unsigned LOG_COUNT;
void penerapan_jarak_jauh_Kunci(void){memset(&조합,0,sizeof(조합));LOG_COUNT=0;}
void 원격글쇠초기화(void){kontrol_VALUE=tombol_SHIFT=한글=0;penerapan_jarak_jauh_Kunci();}
static void 글넣기(unsigned VALUE){
    unsigned char teks[4];unsigned 수;
    if(VALUE<128){teks[0]=VALUE;수=1;}else if(VALUE<2048){teks[0]=0xc0|(VALUE>>6);teks[1]=0x80|(VALUE&63);수=2;}
    else if(VALUE<65536){teks[0]=0xe0|(VALUE>>12);teks[1]=0x80|((VALUE>>6)&63);teks[2]=0x80|(VALUE&63);수=3;}
    else{teks[0]=0xf0|(VALUE>>18);teks[1]=0x80|((VALUE>>12)&63);teks[2]=0x80|((VALUE>>6)&63);teks[3]=0x80|(VALUE&63);수=4;}
    원격입력넣기(teks,수);
}
static int FIND_entri(const unsigned *entri_Daftar,unsigned 수,unsigned VALUE){for(unsigned 순번=0;순번<수;순번++)if(entri_Daftar[순번]==VALUE)return 순번;return -1;}
static unsigned FIND_Duplikat(const unsigned LOOKUP_tabel[][3],unsigned 수,unsigned 가,unsigned SECOND_operand){for(unsigned 순번=0;순번<수;순번++)if(LOOKUP_tabel[순번][0]==가&&LOOKUP_tabel[순번][1]==SECOND_operand)return LOOKUP_tabel[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.tengah)return 0xac00+(FIND_entri(첫소리목록,19,조합.첫)*21+FIND_entri(가운뎃소리목록,21,조합.tengah))*28+(조합.끝?FIND_entri(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.tengah;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(Kunci_Navigasi)/sizeof(Kunci_Navigasi[0]);순번++)if(Kunci_Navigasi[순번][0]==글쇠)자모=Kunci_Navigasi[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),penerapan_VALUE=0;조합상태 전=조합;
    if(LOG_COUNT<16)LOG_baris[LOG_COUNT++]=전;
    if(FIND_entri(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.tengah&&!조합.끝&&FIND_entri(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned overlay_VALUE=FIND_Duplikat(겹끝소리,11,조합.끝,자모);if(조합.끝&&overlay_VALUE)조합.끝=overlay_VALUE;
            else{penerapan_VALUE=이전;penerapan_jarak_jauh_Kunci();조합.첫=자모;LOG_COUNT=1;memset(LOG_baris,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned kiri=0,RIGHT=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){kiri=겹끝소리[순번][0];RIGHT=겹끝소리[순번][1];break;}
        조합.끝=kiri;penerapan_VALUE=조합글();penerapan_jarak_jauh_Kunci();조합.첫=RIGHT;조합.tengah=자모;LOG_COUNT=2;
        memset(LOG_baris,0,2*sizeof(조합상태));LOG_baris[1].첫=RIGHT;
    }else if(조합.tengah){unsigned overlay_VALUE=FIND_Duplikat(겹가운뎃소리,7,조합.tengah,자모);
        if(overlay_VALUE)조합.tengah=overlay_VALUE;else{penerapan_VALUE=이전;penerapan_jarak_jauh_Kunci();조합.tengah=자모;LOG_COUNT=1;memset(LOG_baris,0,sizeof(조합상태));}
    }else 조합.tengah=자모;
    if(이전)글넣기(127);if(penerapan_VALUE)글넣기(penerapan_VALUE);unsigned NOW_VALUE=조합글();if(NOW_VALUE)글넣기(NOW_VALUE);return 1;
}
void 원격글쇠(unsigned simbol,int tekan_VALUE){
    if(simbol==0xffe3||simbol==0xffe4){kontrol_VALUE=tekan_VALUE;return;}
    if(simbol==0xffe1||simbol==0xffe2){tombol_SHIFT=tekan_VALUE;return;}
    if(!tekan_VALUE)return;
    if(simbol==0xffc6||simbol==0xff31||(simbol==32&&tombol_SHIFT&&!kontrol_VALUE)){
        penerapan_jarak_jauh_Kunci();한글=!한글;unsigned char Even[]={30,3,한글,0,0,0,0};원격입력넣기(Even,7);return;
    }
    if(simbol==0xff08&&한글&&!kontrol_VALUE&&LOG_COUNT){조합=LOG_baris[--LOG_COUNT];글넣기(127);unsigned teks=조합글();if(teks)글넣기(teks);return;}
    if(한글&&!kontrol_VALUE&&simbol<128&&한글넣기(simbol))return;
    penerapan_jarak_jauh_Kunci();
    if((kontrol_VALUE&&tombol_SHIFT&&(simbol=='t'||simbol=='T'))||simbol==0xffc3||simbol==0xffc9){unsigned char Even[]={30,2,simbol==0xffc3?2:simbol==0xffc9?3:1,0,0,0,0};원격입력넣기(Even,7);return;}
    const char *Khusus=simbol==0xff08?"\177":simbol==0xff09?"\t":simbol==0xff0d?"\r":simbol==0xff1b?"\033":
        simbol==0xffff?"\033[3~":simbol==0xff50?"\033[H":simbol==0xff57?"\033[F":simbol==0xff51?"\033[D":
        simbol==0xff52?"\033[A":simbol==0xff53?"\033[C":simbol==0xff54?"\033[B":simbol==0xff55?"\033[5~":simbol==0xff56?"\033[6~":0;
    if(Khusus){원격입력넣기((const unsigned char*)Khusus,strlen(Khusus));return;}
    unsigned VALUE=(simbol&0xff000000)==0x01000000?simbol&0xffffff:simbol;
    if(VALUE>0x10ffff||(VALUE>=0xd800&&VALUE<=0xdfff)||(simbol>=0xff00&&simbol<0x1000000))return;
    if(kontrol_VALUE){if(VALUE>='a'&&VALUE<='z')VALUE-=96;else if(VALUE>='A'&&VALUE<='Z')VALUE-=64;}
    글넣기(VALUE);
}
