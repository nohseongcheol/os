#include "../adlandırma/makineBağlantıAdları.h"
#include "ekranBilgisi.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t Pano_piksel(uintptr_t,uintptr_t,uintptr_t),Pano_Terminal(uintptr_t);
extern void Terminal_karakter(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int alan_değer,ana,x_koordinatı,Y_koordinat,istenenGenişlikDeğeri,istenenYükseklikDeğeri,gösteriliyorMu,el_ile_Düzen,Düzen_ilke;unsigned metin[128],süre_değer; } widget_Durum;
static widget_Durum düğümler[4][32];
static int Odaklanmış[4],olay_Liste[4][16];static unsigned ilkGirdi[4],girdi_BAĞ_DEĞ_SAY[4],işaretsizSonuç[4],işaretsizUzunDeğer[4];
static void Olay(int sahip_nesne,int değer){if(girdi_BAĞ_DEĞ_SAY[sahip_nesne]<16){olay_Liste[sahip_nesne][(ilkGirdi[sahip_nesne]+girdi_BAĞ_DEĞ_SAY[sahip_nesne])%16]=değer;girdi_BAĞ_DEĞ_SAY[sahip_nesne]++;}}
static widget_Durum *öğe_değer(int sahip_nesne,int tanımlayıcı_değer){return sahip_nesne>=0&&sahip_nesne<4&&tanımlayıcı_değer>0&&tanımlayıcı_değer<=32&&düğümler[sahip_nesne][tanımlayıcı_değer-1].alan_değer?&düğümler[sahip_nesne][tanımlayıcı_değer-1]:0;}
static void dikdörtgenBölge(int x_koordinatı,int Y_koordinat,int istenenGenişlikDeğeri,int istenenYükseklikDeğeri,unsigned pikselRengi){Pano_dikdörtgen_dolgu(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri,istenenYükseklikDeğeri,pikselRengi);}
int ekranGörünür(int sahip_nesne){if(sahip_nesne<0||sahip_nesne>=4)return 0;for(int sıraDizini=0;sıraDizini<32;sıraDizini++)if(düğümler[sahip_nesne][sıraDizini].alan_değer==1&&düğümler[sahip_nesne][sıraDizini].gösteriliyorMu)return 1;return 0;}
void ekranıBaşlat(int sahip_nesne){memset(düğümler[sahip_nesne],0,sizeof(düğümler[sahip_nesne]));girdi_BAĞ_DEĞ_SAY[sahip_nesne]=ilkGirdi[sahip_nesne]=Odaklanmış[sahip_nesne]=işaretsizUzunDeğer[sahip_nesne]=0;}
static void konum(int sahip_nesne,widget_Durum *istenenGenişlikDeğeri,int *x_koordinatı,int *Y_koordinat){*x_koordinatı=istenenGenişlikDeğeri->x_koordinatı;*Y_koordinat=istenenGenişlikDeğeri->Y_koordinat;int veri_konum=istenenGenişlikDeğeri->ana;for(int öğe_BAĞ_DEĞ_SAY=0;veri_konum&&öğe_BAĞ_DEĞ_SAY<32;öğe_BAĞ_DEĞ_SAY++){widget_Durum *üstTaraf=öğe_değer(sahip_nesne,veri_konum);if(!üstTaraf)break;*x_koordinatı+=üstTaraf->x_koordinatı;*Y_koordinat+=üstTaraf->Y_koordinat+(üstTaraf->alan_değer==1?30:0);veri_konum=üstTaraf->ana;}}
static int ekranGösteriliyorMu(int sahip_nesne,widget_Durum *istenenGenişlikDeğeri){for(int öğe_BAĞ_DEĞ_SAY=0;öğe_BAĞ_DEĞ_SAY<32;öğe_BAĞ_DEĞ_SAY++){if(!istenenGenişlikDeğeri->gösteriliyorMu)return 0;if(istenenGenişlikDeğeri->alan_değer==1)return 1;istenenGenişlikDeğeri=öğe_değer(sahip_nesne,istenenGenişlikDeğeri->ana);if(!istenenGenişlikDeğeri)return 0;}return 0;}
static void metin(int x_koordinatı,int Y_koordinat,widget_Durum *istenenGenişlikDeğeri,int enBüyükVeri,unsigned pikselRengi,unsigned arkaPlanRengi){int geçerli_konum=0;for(unsigned sıraDizini=0;sıraDizini<istenenGenişlikDeğeri->süre_değer;sıraDizini++){unsigned karakter_kodlaması=istenenGenişlikDeğeri->metin[sıraDizini],genişliği=karakter_kodlaması>=256?16:8;if(geçerli_konum+(int)genişliği>enBüyükVeri)break;Terminal_karakter(x_koordinatı+geçerli_konum,Y_koordinat,karakter_kodlaması,pikselRengi,arkaPlanRengi);geçerli_konum+=genişliği;}}
void ekranıYenidenÇiz(int sahip_nesne){
    if(!ekranGörünür(sahip_nesne))return;
    for(int işleniyor_düzen=1;işleniyor_düzen<=5;işleniyor_düzen++)for(int sıraDizini=0;sıraDizini<32;sıraDizini++){
        widget_Durum *istenenGenişlikDeğeri=&düğümler[sahip_nesne][sıraDizini];if(istenenGenişlikDeğeri->alan_değer!=işleniyor_düzen||!ekranGösteriliyorMu(sahip_nesne,istenenGenişlikDeğeri))continue;int x_koordinatı,Y_koordinat;konum(sahip_nesne,istenenGenişlikDeğeri,&x_koordinatı,&Y_koordinat);
        if(işleniyor_düzen==1){dikdörtgenBölge(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri->istenenGenişlikDeğeri,istenenGenişlikDeğeri->istenenYükseklikDeğeri,0xeee9e0);dikdörtgenBölge(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri->istenenGenişlikDeğeri,30,0x905020);metin(x_koordinatı+10,Y_koordinat+7,istenenGenişlikDeğeri,istenenGenişlikDeğeri->istenenGenişlikDeğeri-50,0xffffff,0x905020);dikdörtgenBölge(x_koordinatı+istenenGenişlikDeğeri->istenenGenişlikDeğeri-28,Y_koordinat+4,24,22,0x5555b8);Terminal_karakter(x_koordinatı+istenenGenişlikDeğeri->istenenGenişlikDeğeri-20,Y_koordinat+7,'X',0xffffff,0x5555b8);}
        if(işleniyor_düzen==2)dikdörtgenBölge(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri->istenenGenişlikDeğeri,istenenGenişlikDeğeri->istenenYükseklikDeğeri,0xeee9e0);
        if(işleniyor_düzen>=3){unsigned arkaPlanRengi=işleniyor_düzen==4?0xc0ab86:işleniyor_düzen==5?0xffffff:0xeee9e0;if(işleniyor_düzen!=3)dikdörtgenBölge(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri->istenenGenişlikDeğeri,istenenGenişlikDeğeri->istenenYükseklikDeğeri,arkaPlanRengi);metin(x_koordinatı+4,Y_koordinat+4,istenenGenişlikDeğeri,istenenGenişlikDeğeri->istenenGenişlikDeğeri-8,0x201a15,arkaPlanRengi);if(işleniyor_düzen==5&&Odaklanmış[sahip_nesne]==sıraDizini+1)dikdörtgenBölge(x_koordinatı,Y_koordinat+istenenGenişlikDeğeri->istenenYükseklikDeğeri-2,istenenGenişlikDeğeri->istenenGenişlikDeğeri,2,0x905020);}
    }
}
int ekranKaplaması(int sahip_nesne,int x_koordinatı,int Y_koordinat){
    if(!ekranGörünür(sahip_nesne))return 0;
    for(int sıraDizini=0;sıraDizini<32;sıraDizini++){
        widget_Durum *Pencere=&düğümler[sahip_nesne][sıraDizini];
        if(Pencere->alan_değer==1&&Pencere->gösteriliyorMu&&x_koordinatı>=Pencere->x_koordinatı&&Y_koordinat>=Pencere->Y_koordinat&&
           x_koordinatı<Pencere->x_koordinatı+Pencere->istenenGenişlikDeğeri&&Y_koordinat<Pencere->Y_koordinat+Pencere->istenenYükseklikDeğeri)return 1;
    }return 0;
}
int ekranİşaretçisi(int sahip_nesne,unsigned basılıMı,int x_koordinatı,int Y_koordinat){
    if(!ekranGörünür(sahip_nesne))return 0;
    if(basılıMı&1)for(int sıraDizini=31;sıraDizini>=0;sıraDizini--){widget_Durum *istenenGenişlikDeğeri=&düğümler[sahip_nesne][sıraDizini];if(!istenenGenişlikDeğeri->alan_değer||!ekranGösteriliyorMu(sahip_nesne,istenenGenişlikDeğeri))continue;int pencere_X,pencere_Y;konum(sahip_nesne,istenenGenişlikDeğeri,&pencere_X,&pencere_Y);
        if(x_koordinatı<pencere_X||Y_koordinat<pencere_Y||x_koordinatı>=pencere_X+istenenGenişlikDeğeri->istenenGenişlikDeğeri||Y_koordinat>=pencere_Y+istenenGenişlikDeğeri->istenenYükseklikDeğeri)continue;
        if(istenenGenişlikDeğeri->alan_değer==1&&Y_koordinat<pencere_Y+30&&x_koordinatı>=pencere_X+istenenGenişlikDeğeri->istenenGenişlikDeğeri-28){if(istenenGenişlikDeğeri->Düzen_ilke!=0)istenenGenişlikDeğeri->gösteriliyorMu=0;Olay(sahip_nesne,0x10000+sıraDizini+1);Pano_Terminal(3);return 1;}
        if(istenenGenişlikDeğeri->alan_değer==4){Olay(sahip_nesne,sıraDizini+1);return 1;}if(istenenGenişlikDeğeri->alan_değer==5){Odaklanmış[sahip_nesne]=sıraDizini+1;Pano_Terminal(3);return 1;}
        if(istenenGenişlikDeğeri->alan_değer==1)return 1;
    }return 0;
}
void ekranaBasma(int sahip_nesne,unsigned SANİYE_değer){
    widget_Durum *istenenGenişlikDeğeri=öğe_değer(sahip_nesne,Odaklanmış[sahip_nesne]);if(!istenenGenişlikDeğeri||istenenGenişlikDeğeri->alan_değer!=5)return;
    if(SANİYE_değer==13||SANİYE_değer==10){Olay(sahip_nesne,Odaklanmış[sahip_nesne]);return;}
    if(SANİYE_değer==8||SANİYE_değer==127){if(istenenGenişlikDeğeri->süre_değer)istenenGenişlikDeğeri->süre_değer--;işaretsizUzunDeğer[sahip_nesne]=0;}
    else{
        unsigned karakter_kodlaması=SANİYE_değer;
        if(işaretsizUzunDeğer[sahip_nesne]){if((SANİYE_değer&192)!=128){işaretsizUzunDeğer[sahip_nesne]=0;return;}işaretsizSonuç[sahip_nesne]=(işaretsizSonuç[sahip_nesne]<<6)|(SANİYE_değer&63);if(--işaretsizUzunDeğer[sahip_nesne])return;karakter_kodlaması=işaretsizSonuç[sahip_nesne];}
        else if(SANİYE_değer>=0xc2&&SANİYE_değer<=0xf4){işaretsizUzunDeğer[sahip_nesne]=SANİYE_değer<0xe0?1:SANİYE_değer<0xf0?2:3;işaretsizSonuç[sahip_nesne]=SANİYE_değer&((1u<<(6-işaretsizUzunDeğer[sahip_nesne]))-1);return;}
        else if(SANİYE_değer<32||SANİYE_değer>=128)return;
        if(karakter_kodlaması>0x10ffff||(karakter_kodlaması>=0xd800&&karakter_kodlaması<=0xdfff))return;if(istenenGenişlikDeğeri->süre_değer<127)istenenGenişlikDeğeri->metin[istenenGenişlikDeğeri->süre_değer++]=karakter_kodlaması;
    }
    Pano_Terminal(3);
}
int ekranıÇağır(int sahip_nesne,unsigned Eylem,int tanımlayıcı_değer,int ilkDeğer,int SANİYE_değer,int kod_noktası,int hedef_veri){
    if(sahip_nesne<0||sahip_nesne>=4)return -22;widget_Durum *istenenGenişlikDeğeri=öğe_değer(sahip_nesne,tanımlayıcı_değer);
    if(Eylem==0){if(tanımlayıcı_değer<1||tanımlayıcı_değer>5)return -22;for(int sıraDizini=0;sıraDizini<32;sıraDizini++)if(düğümler[sahip_nesne][sıraDizini].alan_değer==0){istenenGenişlikDeğeri=&düğümler[sahip_nesne][sıraDizini];memset(istenenGenişlikDeğeri,0,sizeof(*istenenGenişlikDeğeri));istenenGenişlikDeğeri->alan_değer=tanımlayıcı_değer;istenenGenişlikDeğeri->gösteriliyorMu=tanımlayıcı_değer!=1;istenenGenişlikDeğeri->istenenGenişlikDeğeri=tanımlayıcı_değer==1?380:220;istenenGenişlikDeğeri->istenenYükseklikDeğeri=tanımlayıcı_değer==1?240:28;istenenGenişlikDeğeri->Düzen_ilke=1;istenenGenişlikDeğeri->x_koordinatı=tanımlayıcı_değer==1?130:16;istenenGenişlikDeğeri->Y_koordinat=tanımlayıcı_değer==1?110:16;return sıraDizini+1;}return -28;}
    if(Eylem==5){if(!girdi_BAĞ_DEĞ_SAY[sahip_nesne])return 0;int dönenDeğer=olay_Liste[sahip_nesne][ilkGirdi[sahip_nesne]];ilkGirdi[sahip_nesne]=(ilkGirdi[sahip_nesne]+1)%16;girdi_BAĞ_DEĞ_SAY[sahip_nesne]--;return dönenDeğer;}
    if(Eylem==6)return ekranGörünür(sahip_nesne);
    if(!istenenGenişlikDeğeri)return -9;
    int dahaÖnceGösterildiMi=ekranGösteriliyorMu(sahip_nesne,istenenGenişlikDeğeri);
    if(Eylem==1){int arkaPlanGenişliği=kartEkranGenişliği(),arkaPlanYüksekliği=kartEkranYüksekliği();if(ilkDeğer<0||SANİYE_değer<0||kod_noktası<1||hedef_veri<1||ilkDeğer>arkaPlanGenişliği||SANİYE_değer>arkaPlanYüksekliği||kod_noktası>arkaPlanGenişliği-ilkDeğer||hedef_veri>arkaPlanYüksekliği-SANİYE_değer)return -22;istenenGenişlikDeğeri->x_koordinatı=ilkDeğer;istenenGenişlikDeğeri->Y_koordinat=SANİYE_değer;istenenGenişlikDeğeri->istenenGenişlikDeğeri=kod_noktası;istenenGenişlikDeğeri->istenenYükseklikDeğeri=hedef_veri;istenenGenişlikDeğeri->el_ile_Düzen=1;}
    else if(Eylem==2){widget_Durum *alt_öğe=öğe_değer(sahip_nesne,ilkDeğer);if(!alt_öğe||alt_öğe==istenenGenişlikDeğeri||alt_öğe->alan_değer==1)return -22;int veri_konum=tanımlayıcı_değer;for(int derinlikDeğeri=0;veri_konum&&derinlikDeğeri<32;derinlikDeğeri++){if(veri_konum==ilkDeğer)return -22;widget_Durum *üstTaraf=öğe_değer(sahip_nesne,veri_konum);veri_konum=üstTaraf?üstTaraf->ana:0;}alt_öğe->ana=tanımlayıcı_değer;if(!alt_öğe->el_ile_Düzen){int kardeşÖgeler=0;for(int sıraDizini=0;sıraDizini<32;sıraDizini++)if(&düğümler[sahip_nesne][sıraDizini]!=alt_öğe&&düğümler[sahip_nesne][sıraDizini].ana==tanımlayıcı_değer)kardeşÖgeler++;alt_öğe->Y_koordinat=16+kardeşÖgeler*36;}}
    else if(Eylem==3)istenenGenişlikDeğeri->gösteriliyorMu=ilkDeğer!=0;
    else if(Eylem==4)istenenGenişlikDeğeri->gösteriliyorMu=0;
    else if(Eylem==7)istenenGenişlikDeğeri->Düzen_ilke=ilkDeğer;
    else if(Eylem==8)return istenenGenişlikDeğeri->süre_değer;
    else if(Eylem==9)return ilkDeğer>=0&&(unsigned)ilkDeğer<istenenGenişlikDeğeri->süre_değer?istenenGenişlikDeğeri->metin[ilkDeğer]:-22;
    else return -22;
    if(dahaÖnceGösterildiMi||ekranGösteriliyorMu(sahip_nesne,istenenGenişlikDeğeri))Pano_Terminal(3);return 0;
}
int ekranMetni(int sahip_nesne,int tanımlayıcı_değer,const uint32_t *veri,unsigned öğe_BAĞ_DEĞ_SAY){widget_Durum *istenenGenişlikDeğeri=öğe_değer(sahip_nesne,tanımlayıcı_değer);if(!istenenGenişlikDeğeri)return -9;if(öğe_BAĞ_DEĞ_SAY>127)return -22;for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++){unsigned karakter_kodlaması=veri[sıraDizini];if(karakter_kodlaması>0x10ffff||(karakter_kodlaması>=0xd800&&karakter_kodlaması<=0xdfff))return -22;}for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)istenenGenişlikDeğeri->metin[sıraDizini]=veri[sıraDizini];istenenGenişlikDeğeri->süre_değer=öğe_BAĞ_DEĞ_SAY;if(ekranGösteriliyorMu(sahip_nesne,istenenGenişlikDeğeri))Pano_Terminal(3);return 0;}

extern __typeof__(ekranİşaretçisi) gui_pointer __attribute__((alias("ekranİşaretçisi")));
extern __typeof__(ekranMetni) gui_text __attribute__((alias("ekranMetni")));
extern __typeof__(ekranaBasma) gui_key __attribute__((alias("ekranaBasma")));
extern __typeof__(ekranıYenidenÇiz) gui_redraw __attribute__((alias("ekranıYenidenÇiz")));
extern __typeof__(ekranGörünür) gui_visible __attribute__((alias("ekranGörünür")));
extern __typeof__(ekranıBaşlat) gui_reset __attribute__((alias("ekranıBaşlat")));
extern __typeof__(ekranıÇağır) gui_call __attribute__((alias("ekranıÇağır")));
