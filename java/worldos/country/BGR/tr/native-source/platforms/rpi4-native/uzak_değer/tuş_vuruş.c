#include "uzak_değer.h"
#include <string.h>
#include "ikiTakımlıKlavyeTablosu.h"
static unsigned denetim_değer,SHIFT_tuşu,hangılMetni;
typedef struct {unsigned ilkÖge,orta,sonlanış;} bileşimDurumu;
static bileşimDurumu bileşimDeğeri,LOG_KAYIT[16];
static unsigned LOG_BAĞ_DEĞ_SAY;
void commit_uzak_tuş(void){memset(&bileşimDeğeri,0,sizeof(bileşimDeğeri));LOG_BAĞ_DEĞ_SAY=0;}
void uzakTuşGirişiniBaşlat(void){denetim_değer=SHIFT_tuşu=hangılMetni=0;commit_uzak_tuş();}
static void metinYaz(unsigned değer){
    unsigned char metin[4];unsigned sayı;
    if(değer<128){metin[0]=değer;sayı=1;}else if(değer<2048){metin[0]=0xc0|(değer>>6);metin[1]=0x80|(değer&63);sayı=2;}
    else if(değer<65536){metin[0]=0xe0|(değer>>12);metin[1]=0x80|((değer>>6)&63);metin[2]=0x80|(değer&63);sayı=3;}
    else{metin[0]=0xf0|(değer>>18);metin[1]=0x80|((değer>>12)&63);metin[2]=0x80|((değer>>6)&63);metin[3]=0x80|(değer&63);sayı=4;}
    akış_uzak_artış(metin,sayı);
}
static int BUL_girdi(const unsigned *girdi_Liste,unsigned sayı,unsigned değer){for(unsigned sıraDizini=0;sıraDizini<sayı;sıraDizini++)if(girdi_Liste[sıraDizini]==değer)return sıraDizini;return -1;}
static unsigned BUL_kopya(const unsigned arama_tablosu[][3],unsigned sayı,unsigned birinciİşlenen,unsigned SANİYE_işlenen){for(unsigned sıraDizini=0;sıraDizini<sayı;sıraDizini++)if(arama_tablosu[sıraDizini][0]==birinciİşlenen&&arama_tablosu[sıraDizini][1]==SANİYE_işlenen)return arama_tablosu[sıraDizini][2];return 0;}
static unsigned bileşikMetin(void){
    if(bileşimDeğeri.ilkÖge&&bileşimDeğeri.orta)return 0xac00+(BUL_girdi(başJamoTablosu,19,bileşimDeğeri.ilkÖge)*21+BUL_girdi(ortaJamoTablosu,21,bileşimDeğeri.orta))*28+(bileşimDeğeri.sonlanış?BUL_girdi(sonJamoTablosu,28,bileşimDeğeri.sonlanış):0);
    return bileşimDeğeri.ilkÖge?bileşimDeğeri.ilkÖge:bileşimDeğeri.orta;
}
static int hangılGir(unsigned tuş_vuruş){
    unsigned jamoDeğeri=0;for(unsigned sıraDizini=0;sıraDizini<sizeof(tuş_Düzen)/sizeof(tuş_Düzen[0]);sıraDizini++)if(tuş_Düzen[sıraDizini][0]==tuş_vuruş)jamoDeğeri=tuş_Düzen[sıraDizini][1];
    if(!jamoDeğeri&&tuş_vuruş>='A'&&tuş_vuruş<='Z')return hangılGir(tuş_vuruş+32);if(!jamoDeğeri)return 0;
    unsigned Önceki_öğe=bileşikMetin(),commit_değer=0;bileşimDurumu öncekiDeğer=bileşimDeğeri;
    if(LOG_BAĞ_DEĞ_SAY<16)LOG_KAYIT[LOG_BAĞ_DEĞ_SAY++]=öncekiDeğer;
    if(BUL_girdi(başJamoTablosu,19,jamoDeğeri)>=0){
        if(bileşimDeğeri.ilkÖge&&bileşimDeğeri.orta&&!bileşimDeğeri.sonlanış&&BUL_girdi(sonJamoTablosu,28,jamoDeğeri)>=0)bileşimDeğeri.sonlanış=jamoDeğeri;
        else{unsigned katman_değer=BUL_kopya(bileşikSonJamo,11,bileşimDeğeri.sonlanış,jamoDeğeri);if(bileşimDeğeri.sonlanış&&katman_değer)bileşimDeğeri.sonlanış=katman_değer;
            else{commit_değer=Önceki_öğe;commit_uzak_tuş();bileşimDeğeri.ilkÖge=jamoDeğeri;LOG_BAĞ_DEĞ_SAY=1;memset(LOG_KAYIT,0,sizeof(bileşimDurumu));}}
    }else if(bileşimDeğeri.sonlanış){
        unsigned sol=0,hak=bileşimDeğeri.sonlanış;for(unsigned sıraDizini=0;sıraDizini<11;sıraDizini++)if(bileşikSonJamo[sıraDizini][2]==bileşimDeğeri.sonlanış){sol=bileşikSonJamo[sıraDizini][0];hak=bileşikSonJamo[sıraDizini][1];break;}
        bileşimDeğeri.sonlanış=sol;commit_değer=bileşikMetin();commit_uzak_tuş();bileşimDeğeri.ilkÖge=hak;bileşimDeğeri.orta=jamoDeğeri;LOG_BAĞ_DEĞ_SAY=2;
        memset(LOG_KAYIT,0,2*sizeof(bileşimDurumu));LOG_KAYIT[1].ilkÖge=hak;
    }else if(bileşimDeğeri.orta){unsigned katman_değer=BUL_kopya(bileşikOrtaJamo,7,bileşimDeğeri.orta,jamoDeğeri);
        if(katman_değer)bileşimDeğeri.orta=katman_değer;else{commit_değer=Önceki_öğe;commit_uzak_tuş();bileşimDeğeri.orta=jamoDeğeri;LOG_BAĞ_DEĞ_SAY=1;memset(LOG_KAYIT,0,sizeof(bileşimDurumu));}
    }else bileşimDeğeri.orta=jamoDeğeri;
    if(Önceki_öğe)metinYaz(127);if(commit_değer)metinYaz(commit_değer);unsigned ŞİMDİ_değer=bileşikMetin();if(ŞİMDİ_değer)metinYaz(ŞİMDİ_değer);return 1;
}
void uzak_tuş_vuruş(unsigned simge,int bas_değer){
    if(simge==0xffe3||simge==0xffe4){denetim_değer=bas_değer;return;}
    if(simge==0xffe1||simge==0xffe2){SHIFT_tuşu=bas_değer;return;}
    if(!bas_değer)return;
    if(simge==0xffc6||simge==0xff31||(simge==32&&SHIFT_tuşu&&!denetim_değer)){
        commit_uzak_tuş();hangılMetni=!hangılMetni;unsigned char Olay[]={30,3,hangılMetni,0,0,0,0};akış_uzak_artış(Olay,7);return;
    }
    if(simge==0xff08&&hangılMetni&&!denetim_değer&&LOG_BAĞ_DEĞ_SAY){bileşimDeğeri=LOG_KAYIT[--LOG_BAĞ_DEĞ_SAY];metinYaz(127);unsigned metin=bileşikMetin();if(metin)metinYaz(metin);return;}
    if(hangılMetni&&!denetim_değer&&simge<128&&hangılGir(simge))return;
    commit_uzak_tuş();
    if((denetim_değer&&SHIFT_tuşu&&(simge=='t'||simge=='T'))||simge==0xffc3||simge==0xffc9){unsigned char Olay[]={30,2,simge==0xffc3?2:simge==0xffc9?3:1,0,0,0,0};akış_uzak_artış(Olay,7);return;}
    const char *özelDeğer=simge==0xff08?"\177":simge==0xff09?"\t":simge==0xff0d?"\r":simge==0xff1b?"\033":
        simge==0xffff?"\033[3~":simge==0xff50?"\033[H":simge==0xff57?"\033[F":simge==0xff51?"\033[D":
        simge==0xff52?"\033[A":simge==0xff53?"\033[C":simge==0xff54?"\033[B":simge==0xff55?"\033[5~":simge==0xff56?"\033[6~":0;
    if(özelDeğer){akış_uzak_artış((const unsigned char*)özelDeğer,strlen(özelDeğer));return;}
    unsigned değer=(simge&0xff000000)==0x01000000?simge&0xffffff:simge;
    if(değer>0x10ffff||(değer>=0xd800&&değer<=0xdfff)||(simge>=0xff00&&simge<0x1000000))return;
    if(denetim_değer){if(değer>='a'&&değer<='z')değer-=96;else if(değer>='A'&&değer<='Z')değer-=64;}
    metinYaz(değer);
}
