#include "../adlandırma/makineBağlantıAdları.h"
#include "ekranBilgisi.h"
/* Öz 네 Pencere 합성과 UTF-8 uçbirim. 바뀐 영역의 Bitenler_değer 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t makine_Word;
extern makine_Word Pano_piksel(makine_Word,makine_Word,makine_Word),kartEkranArabelleği(void);
extern void *memset(void *,int,size_t);
extern const unsigned char Terminal_yazı_tipi[];
#define enÇokSütun 237
#define Geçmiş_hat_BAĞ_DEĞ_SAY 160
typedef struct {
    uint32_t karakterHücreleri[Geçmiş_hat_BAĞ_DEĞ_SAY][enÇokSütun]; uint8_t şekilListesi[Geçmiş_hat_BAĞ_DEĞ_SAY][enÇokSütun];
    unsigned genişliği,boyu,SÜTUNSAY,SATIR_BAĞ_DEĞ_SAY,boyutDeğiştiMi;
    unsigned yaşamayıSürdürüyorMu,x_koordinatı,Y_koordinat,SATIR_konum,SÜTUN_konum,tepeGirdisi,kaydırmak_6486617f,önPlanRengi,arkaPlanRengi,kaçış,parametre_değer[4],parametre_Dizin,saklananSatır,saklananSütun;
    unsigned işaretsizSonuç,işaretsizUzunDeğer,KÜÇÜK_değer,alternatif,metinİmleciGörünür;
} Terminal;
static Terminal Windows_Liste[4];
static int Odak=-1,çıktı,düzen_değer[4],girdi_BAĞ_DEĞ_SAY,sürüklemek_değer=-1,sürüklemek_X,sürüklemek_Y;
static unsigned bilgi_teknolojisi_Beklemede,düğmeler,Masaüstü_Görünüm,hangılGirdisi;
static const uint32_t pikselRenkleri[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int ekranGörünür(int),ekranİşaretçisi(int,unsigned,int,int);
extern void ekranıYenidenÇiz(int);
static Terminal *Terminal_girdi;
static unsigned geniş_karakter(unsigned kod_noktası){return kod_noktası>=256?2:1;}
static void dikdörtgenBölge(unsigned x_koordinatı,unsigned Y_koordinat,unsigned istenenGenişlikDeğeri,unsigned istenenYükseklikDeğeri,unsigned pikselRengi){
    Pano_dikdörtgen_dolgu(x_koordinatı,Y_koordinat,istenenGenişlikDeğeri,istenenYükseklikDeğeri,pikselRengi);
}
void Terminal_karakter(unsigned x_koordinatı,unsigned Y_koordinat,unsigned kod_noktası,unsigned önPlanRengi,unsigned arkaPlanRengi){
    unsigned genişliği=geniş_karakter(kod_noktası)*8;if(kod_noktası==0xffffffffu)return;
    int sol=x_koordinatı,üstTaraf=Y_koordinat,genişlikAralığı=genişliği,süre_değer=16;
    if(!kartÇizimSınırları(&sol,&üstTaraf,&genişlikAralığı,&süre_değer))return;
    if(kod_noktası==' '){Pano_dikdörtgen_dolgu(sol,üstTaraf,genişlikAralığı,süre_değer,arkaPlanRengi);return;}
    unsigned ARA_Dizin=kod_noktası<65536?kod_noktası:kod_noktası>=0x1f600&&kod_noktası<0x1f650?65536+kod_noktası-0x1f600:0xfffd;
    const unsigned char *yazı_tipi_değer=Terminal_yazı_tipi+ARA_Dizin*32;
    for(int girdi_satırı=üstTaraf;girdi_satırı<üstTaraf+süre_değer;girdi_satırı++){unsigned BITS_Liste=yazı_tipi_değer[(girdi_satırı-Y_koordinat)*2]*256+yazı_tipi_değer[(girdi_satırı-Y_koordinat)*2+1];for(int yuva_girdi=sol;yuva_girdi<sol+genişlikAralığı;yuva_girdi++)Pano_piksel(yuva_girdi,girdi_satırı,(BITS_Liste&(0x8000>>(yuva_girdi-x_koordinatı)))?önPlanRengi:arkaPlanRengi);}
}
static void ad_tablo(unsigned x_koordinatı,unsigned Y_koordinat,const char *dize_veri,unsigned önPlanRengi,unsigned arkaPlanRengi){while(*dize_veri){unsigned kod_noktası=(unsigned char)*dize_veri++, kalanÖgeSayısı=0;if(kod_noktası>=0xc0){kalanÖgeSayısı=kod_noktası<0xe0?1:kod_noktası<0xf0?2:3;kod_noktası&=(1u<<(6-kalanÖgeSayısı))-1;while(kalanÖgeSayısı--&&*dize_veri)kod_noktası=(kod_noktası<<6)|((unsigned char)*dize_veri++&63);}Terminal_karakter(x_koordinatı,Y_koordinat,kod_noktası,önPlanRengi,arkaPlanRengi);x_koordinatı+=geniş_karakter(kod_noktası)*8;}}
static unsigned ilkGirdi(void){return Terminal_girdi->tepeGirdisi;}
static int gösteriliyorMu(void){return Terminal_girdi->yaşamayıSürdürüyorMu&&Odak>=0&&Terminal_girdi==&Windows_Liste[Odak]&&!ekranGörünür(Odak);}
static void ekranıBoya(unsigned SATIR_konum,unsigned SÜTUN_konum){
    if(!gösteriliyorMu()||SATIR_konum<ilkGirdi()-Terminal_girdi->kaydırmak_6486617f||SATIR_konum>=ilkGirdi()-Terminal_girdi->kaydırmak_6486617f+Terminal_girdi->SATIR_BAĞ_DEĞ_SAY||SÜTUN_konum>=Terminal_girdi->SÜTUNSAY)return;
    unsigned kod_noktası=Terminal_girdi->karakterHücreleri[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][SÜTUN_konum],dize_veri=Terminal_girdi->şekilListesi[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][SÜTUN_konum];
    if(geniş_karakter(kod_noktası)==2&&SÜTUN_konum+1>=Terminal_girdi->SÜTUNSAY)kod_noktası=' ';
    Terminal_karakter(Terminal_girdi->x_koordinatı+12+SÜTUN_konum*8,Terminal_girdi->Y_koordinat+36+(SATIR_konum-ilkGirdi()+Terminal_girdi->kaydırmak_6486617f)*16,kod_noktası?kod_noktası:' ',pikselRenkleri[dize_veri&15],pikselRenkleri[dize_veri>>4]);
}
static void şapka_karakteri_değer(int şov_pencere){if(!gösteriliyorMu()||Terminal_girdi->kaydırmak_6486617f||Terminal_girdi->SÜTUN_konum>=Terminal_girdi->SÜTUNSAY||Terminal_girdi->SATIR_konum<Terminal_girdi->tepeGirdisi||Terminal_girdi->SATIR_konum>=Terminal_girdi->tepeGirdisi+Terminal_girdi->SATIR_BAĞ_DEĞ_SAY)return;
    if(!şov_pencere||!Terminal_girdi->metinİmleciGörünür)ekranıBoya(Terminal_girdi->SATIR_konum,Terminal_girdi->SÜTUN_konum);else dikdörtgenBölge(Terminal_girdi->x_koordinatı+12+Terminal_girdi->SÜTUN_konum*8,Terminal_girdi->Y_koordinat+36+(Terminal_girdi->SATIR_konum-Terminal_girdi->tepeGirdisi)*16+14,8,2,pikselRenkleri[Terminal_girdi->önPlanRengi]);}
static void içerik_değer(void){
    dikdörtgenBölge(Terminal_girdi->x_koordinatı+12,Terminal_girdi->Y_koordinat+36,Terminal_girdi->SÜTUNSAY*8,Terminal_girdi->SATIR_BAĞ_DEĞ_SAY*16,pikselRenkleri[0]);
    int yatayKonum=Terminal_girdi->x_koordinatı+12,Dikey_konum=Terminal_girdi->Y_koordinat+36,genişlikAralığı=Terminal_girdi->SÜTUNSAY*8,süre_değer=Terminal_girdi->SATIR_BAĞ_DEĞ_SAY*16;
    if(kartÇizimSınırları(&yatayKonum,&Dikey_konum,&genişlikAralığı,&süre_değer)){
    unsigned ilkSatır=(Dikey_konum-Terminal_girdi->Y_koordinat-36)/16,sonSatır=(Dikey_konum+süre_değer-Terminal_girdi->Y_koordinat-36+15)/16;
    unsigned ilkYuva=(yatayKonum-Terminal_girdi->x_koordinatı-12)/8,sonYuva=(yatayKonum+genişlikAralığı-Terminal_girdi->x_koordinatı-12+7)/8;
    if(ilkYuva)ilkYuva--; /* 잘림 sınır_değer 왼쪽에서 시작한 두 yuva_girdi 글자도 그린다. */
    for(unsigned dönenDeğer=ilkSatır;dönenDeğer<sonSatır;dönenDeğer++)for(unsigned kod_noktası=ilkYuva;kod_noktası<sonYuva;kod_noktası++){
        unsigned SATIR_konum=ilkGirdi()-Terminal_girdi->kaydırmak_6486617f+dönenDeğer,karakter_değer=Terminal_girdi->karakterHücreleri[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][kod_noktası],dize_veri=Terminal_girdi->şekilListesi[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][kod_noktası];
        if(geniş_karakter(karakter_değer)==2&&kod_noktası+1>=Terminal_girdi->SÜTUNSAY)karakter_değer=' ';
        if((karakter_değer==0||karakter_değer==' ')&&(dize_veri>>4)==0)continue;
        Terminal_karakter(Terminal_girdi->x_koordinatı+12+kod_noktası*8,Terminal_girdi->Y_koordinat+36+dönenDeğer*16,karakter_değer?karakter_değer:' ',pikselRenkleri[dize_veri&15],pikselRenkleri[dize_veri>>4]);
    }}
    ad_tablo(Terminal_girdi->x_koordinatı+12,Terminal_girdi->Y_koordinat+Terminal_girdi->boyu-18,Terminal_girdi->kaydırmak_6486617f?"PgDn: recent output":Terminal_girdi->genişliği>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);şapka_karakteri_değer(1);
}
static void yürütme_kare(int tanımlayıcı_değer){
    Terminal_girdi=&Windows_Liste[tanımlayıcı_değer];
    int yatayKonum=Terminal_girdi->x_koordinatı,Dikey_konum=Terminal_girdi->Y_koordinat,genişlikAralığı=Terminal_girdi->genişliği,süre_değer=Terminal_girdi->boyu;
    if(!kartÇizimSınırları(&yatayKonum,&Dikey_konum,&genişlikAralığı,&süre_değer))return;
    dikdörtgenBölge(Terminal_girdi->x_koordinatı,Terminal_girdi->Y_koordinat,Terminal_girdi->genişliği,Terminal_girdi->boyu,0x403127);
    unsigned pikselRengi=tanımlayıcı_değer==Odak?0x905020:0x604438;dikdörtgenBölge(Terminal_girdi->x_koordinatı,Terminal_girdi->Y_koordinat,Terminal_girdi->genişliği,30,pikselRengi);
    ad_tablo(Terminal_girdi->x_koordinatı+12,Terminal_girdi->Y_koordinat+7,"JKOROS Terminal",0xffffff,pikselRengi);
    char sayısalDeğer[2]={(char)('1'+tanımlayıcı_değer),0};ad_tablo(Terminal_girdi->x_koordinatı+148,Terminal_girdi->Y_koordinat+7,sayısalDeğer,0xffffff,pikselRengi);
    ad_tablo(Terminal_girdi->x_koordinatı+240,Terminal_girdi->Y_koordinat+7,Terminal_girdi->genişliği>=500?(hangılGirdisi?"[TR] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(hangılGirdisi?"[TR]":"[EN]"),0xffffff,pikselRengi);
    dikdörtgenBölge(Terminal_girdi->x_koordinatı+Terminal_girdi->genişliği-32,Terminal_girdi->Y_koordinat+4,26,22,0x5555b8);ad_tablo(Terminal_girdi->x_koordinatı+Terminal_girdi->genişliği-24,Terminal_girdi->Y_koordinat+7,"X",0xffffff,0x5555b8);
    içerik_değer();
}
static void Çizim_sahne(void){
    if(!Masaüstü_Görünüm)return;dikdörtgenBölge(0,0,kartEkranGenişliği(),kartEkranYüksekliği(),0x302018);dikdörtgenBölge(0,0,kartEkranGenişliği(),32,0x403127);
    dikdörtgenBölge(6,4,136,24,0x905020);ad_tablo(14,8,"+ New terminal",0xffffff,0x905020);
    for(int sıraDizini=0;sıraDizini<4;sıraDizini++)if(Windows_Liste[sıraDizini].yaşamayıSürdürüyorMu){unsigned kod_noktası=Odak==sıraDizini?0x905020:0x604438;dikdörtgenBölge(154+sıraDizini*112,4,106,24,kod_noktası);ad_tablo(160+sıraDizini*112,8,"Terminal",0xffffff,kod_noktası);char dize_veri[2]={(char)('1'+sıraDizini),0};ad_tablo(232+sıraDizini*112,8,dize_veri,0xffffff,kod_noktası);}
    if(!girdi_BAĞ_DEĞ_SAY)ad_tablo(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int sıraDizini=0;sıraDizini<girdi_BAĞ_DEĞ_SAY;sıraDizini++)yürütme_kare(düzen_değer[sıraDizini]);ekranıYenidenÇiz(Odak);Terminal_girdi=&Windows_Liste[çıktı];
}
static void Paint_bölge(int yatayKonum,int Dikey_konum,int genişlikAralığı,int süre_değer){
    if(!Masaüstü_Görünüm||!kartÇizimSınırları(&yatayKonum,&Dikey_konum,&genişlikAralığı,&süre_değer))return;
    for(int girdi_satırı=Dikey_konum;girdi_satırı<Dikey_konum+süre_değer;girdi_satırı+=32){
        int şeritYüksekliği=Dikey_konum+süre_değer-girdi_satırı;if(şeritYüksekliği>32)şeritYüksekliği=32;
        if(Pano_Start_çizim(yatayKonum,girdi_satırı,genişlikAralığı,şeritYüksekliği)){Çizim_sahne();Pano_Son_çizim();}
    }
}
static void yenidenÇiz(void){Paint_bölge(0,0,kartEkranGenişliği(),kartEkranYüksekliği());}
/* 서로 겹치지 않는 새 Pencere 영역과 Önceki_öğe 자리의 네 띠를 복구한다. */
static void pencereSınırlarınıBoya(int yatayKonum,int Dikey_konum,int genişlikAralığı,int süre_değer,Terminal *Pencere){
    int sol=yatayKonum>(int)Pencere->x_koordinatı?yatayKonum:(int)Pencere->x_koordinatı;
    int üstTaraf=Dikey_konum>(int)Pencere->Y_koordinat?Dikey_konum:(int)Pencere->Y_koordinat;
    int hak=yatayKonum+genişlikAralığı<(int)(Pencere->x_koordinatı+Pencere->genişliği)?yatayKonum+genişlikAralığı:(int)(Pencere->x_koordinatı+Pencere->genişliği);
    int altTaraf=Dikey_konum+süre_değer<(int)(Pencere->Y_koordinat+Pencere->boyu)?Dikey_konum+süre_değer:(int)(Pencere->Y_koordinat+Pencere->boyu);
    Paint_bölge(Pencere->x_koordinatı,Pencere->Y_koordinat,Pencere->genişliği,Pencere->boyu);
    if(sol>=hak||üstTaraf>=altTaraf){Paint_bölge(yatayKonum,Dikey_konum,genişlikAralığı,süre_değer);return;}
    Paint_bölge(yatayKonum,Dikey_konum,genişlikAralığı,üstTaraf-Dikey_konum);
    Paint_bölge(yatayKonum,altTaraf,genişlikAralığı,Dikey_konum+süre_değer-altTaraf);
    Paint_bölge(yatayKonum,üstTaraf,sol-yatayKonum,altTaraf-üstTaraf);
    Paint_bölge(hak,üstTaraf,yatayKonum+genişlikAralığı-hak,altTaraf-üstTaraf);
}
static void sinyal_Odak(void){bilgi_teknolojisi_Beklemede=(bilgi_teknolojisi_Beklemede&~15u)|(unsigned)(Odak+1)|0x10000;}
void Terminal_artış_mod(unsigned korece){
    hangılGirdisi=korece!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Odak>=0){
        Terminal *pencere_girdi=&Windows_Liste[Odak];
        ad_tablo(pencere_girdi->x_koordinatı+240,pencere_girdi->Y_koordinat+7,pencere_girdi->genişliği>=500?(hangılGirdisi?"[TR] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(hangılGirdisi?"[TR]":"[EN]"),0xffffff,0x905020);
    }
}
static void öneGetir(int tanımlayıcı_değer){if(tanımlayıcı_değer<0||tanımlayıcı_değer>=4||!Windows_Liste[tanımlayıcı_değer].yaşamayıSürdürüyorMu)return;int geçerli_konum=0;while(geçerli_konum<girdi_BAĞ_DEĞ_SAY&&düzen_değer[geçerli_konum]!=tanımlayıcı_değer)geçerli_konum++;for(;geçerli_konum+1<girdi_BAĞ_DEĞ_SAY;geçerli_konum++)düzen_değer[geçerli_konum]=düzen_değer[geçerli_konum+1];düzen_değer[girdi_BAĞ_DEĞ_SAY-1]=tanımlayıcı_değer;Odak=tanımlayıcı_değer;sinyal_Odak();yenidenÇiz();}
static void boşluk(unsigned SATIR_konum){for(unsigned kod_noktası=0;kod_noktası<enÇokSütun;kod_noktası++){Terminal_girdi->karakterHücreleri[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][kod_noktası]=0;Terminal_girdi->şekilListesi[SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][kod_noktası]=Terminal_girdi->önPlanRengi|(Terminal_girdi->arkaPlanRengi<<4);}}
static void takas_içindekiler(void){Terminal_girdi->SATIR_konum=Terminal_girdi->SÜTUN_konum=Terminal_girdi->tepeGirdisi=Terminal_girdi->kaydırmak_6486617f=0;for(unsigned dönenDeğer=0;dönenDeğer<Geçmiş_hat_BAĞ_DEĞ_SAY;dönenDeğer++)boşluk(dönenDeğer);if(gösteriliyorMu())içerik_değer();}
static int açmak_girdi(void){
    if(!kartEkranArabelleği())return -19;int tanımlayıcı_değer=0;while(tanımlayıcı_değer<4&&Windows_Liste[tanımlayıcı_değer].yaşamayıSürdürüyorMu)tanımlayıcı_değer++;if(tanımlayıcı_değer==4)return -28;
    Masaüstü_Görünüm=1;Terminal_girdi=&Windows_Liste[tanımlayıcı_değer];memset(Terminal_girdi,0,sizeof(*Terminal_girdi));Terminal_girdi->yaşamayıSürdürüyorMu=1;Terminal_girdi->genişliği=568;Terminal_girdi->boyu=360;Terminal_girdi->SÜTUNSAY=68;Terminal_girdi->SATIR_BAĞ_DEĞ_SAY=19;Terminal_girdi->x_koordinatı=12+tanımlayıcı_değer*16;Terminal_girdi->Y_koordinat=48+tanımlayıcı_değer*18;Terminal_girdi->önPlanRengi=7;Terminal_girdi->metinİmleciGörünür=1;
    for(unsigned dönenDeğer=0;dönenDeğer<Geçmiş_hat_BAĞ_DEĞ_SAY;dönenDeğer++)boşluk(dönenDeğer);düzen_değer[girdi_BAĞ_DEĞ_SAY++]=tanımlayıcı_değer;Odak=tanımlayıcı_değer;bilgi_teknolojisi_Beklemede|=1u<<(4+tanımlayıcı_değer);sinyal_Odak();yenidenÇiz();return tanımlayıcı_değer+1;
}
static void Kapat_pencere(int tanımlayıcı_değer){
    if(tanımlayıcı_değer<0||tanımlayıcı_değer>=4||!Windows_Liste[tanımlayıcı_değer].yaşamayıSürdürüyorMu)return;Windows_Liste[tanımlayıcı_değer].yaşamayıSürdürüyorMu=0;bilgi_teknolojisi_Beklemede|=1u<<(8+tanımlayıcı_değer);
    int geçerli_konum=0;while(geçerli_konum<girdi_BAĞ_DEĞ_SAY&&düzen_değer[geçerli_konum]!=tanımlayıcı_değer)geçerli_konum++;for(;geçerli_konum+1<girdi_BAĞ_DEĞ_SAY;geçerli_konum++)düzen_değer[geçerli_konum]=düzen_değer[geçerli_konum+1];girdi_BAĞ_DEĞ_SAY--;
    if(Odak==tanımlayıcı_değer)Odak=girdi_BAĞ_DEĞ_SAY?düzen_değer[girdi_BAĞ_DEĞ_SAY-1]:-1;sinyal_Odak();yenidenÇiz();
}
static void satırSonu(void){Terminal_girdi->SÜTUN_konum=0;Terminal_girdi->SATIR_konum++;if(Terminal_girdi->SATIR_konum>=Terminal_girdi->tepeGirdisi+Terminal_girdi->SATIR_BAĞ_DEĞ_SAY){Terminal_girdi->tepeGirdisi++;boşluk(Terminal_girdi->SATIR_konum);if(gösteriliyorMu())içerik_değer();}}
static void kod_öğesi(unsigned kod_noktası){
    if(kod_noktası==13){Terminal_girdi->SÜTUN_konum=0;return;}if(kod_noktası==10){satırSonu();return;}if(kod_noktası==8){if(Terminal_girdi->SÜTUN_konum)Terminal_girdi->SÜTUN_konum--;return;}
    if(kod_noktası==9){unsigned öğe_BAĞ_DEĞ_SAY=8-Terminal_girdi->SÜTUN_konum%8;while(öğe_BAĞ_DEĞ_SAY--)kod_öğesi(' ');return;}if(kod_noktası<32||kod_noktası==127)return;
    unsigned istenenGenişlikDeğeri=geniş_karakter(kod_noktası);if(Terminal_girdi->SÜTUN_konum+istenenGenişlikDeğeri>Terminal_girdi->SÜTUNSAY)satırSonu();
    if(Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum]==0xffffffffu&&Terminal_girdi->SÜTUN_konum){Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum-1]=' ';ekranıBoya(Terminal_girdi->SATIR_konum,Terminal_girdi->SÜTUN_konum-1);}
    if(geniş_karakter(Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum])==2&&Terminal_girdi->SÜTUN_konum+1<Terminal_girdi->SÜTUNSAY){Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum+1]=' ';ekranıBoya(Terminal_girdi->SATIR_konum,Terminal_girdi->SÜTUN_konum+1);}
    Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum]=kod_noktası;Terminal_girdi->şekilListesi[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum]=Terminal_girdi->önPlanRengi|(Terminal_girdi->arkaPlanRengi<<4);
    if(istenenGenişlikDeğeri==2)Terminal_girdi->karakterHücreleri[Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY][Terminal_girdi->SÜTUN_konum+1]=0xffffffffu;
    ekranıBoya(Terminal_girdi->SATIR_konum,Terminal_girdi->SÜTUN_konum);Terminal_girdi->SÜTUN_konum+=istenenGenişlikDeğeri;
}
static void sap_denetim_dizi(unsigned kod_noktası){
    unsigned öğe_BAĞ_DEĞ_SAY=Terminal_girdi->parametre_değer[0]?Terminal_girdi->parametre_değer[0]:1;
    if(kod_noktası=='m')for(unsigned sıraDizini=0;sıraDizini<=Terminal_girdi->parametre_Dizin;sıraDizini++){unsigned veri_konum=Terminal_girdi->parametre_değer[sıraDizini];if(!veri_konum){Terminal_girdi->önPlanRengi=7;Terminal_girdi->arkaPlanRengi=0;}if(veri_konum==1&&Terminal_girdi->önPlanRengi<8)Terminal_girdi->önPlanRengi+=8;if(veri_konum==7){unsigned değeriSakla=Terminal_girdi->önPlanRengi;Terminal_girdi->önPlanRengi=Terminal_girdi->arkaPlanRengi;Terminal_girdi->arkaPlanRengi=değeriSakla;}if(veri_konum>=30&&veri_konum<=37)Terminal_girdi->önPlanRengi=veri_konum-30;if(veri_konum>=90&&veri_konum<=97)Terminal_girdi->önPlanRengi=veri_konum-90+8;if(veri_konum>=40&&veri_konum<=47)Terminal_girdi->arkaPlanRengi=veri_konum-40;if(veri_konum>=100&&veri_konum<=107)Terminal_girdi->arkaPlanRengi=veri_konum-100+8;if(veri_konum==39)Terminal_girdi->önPlanRengi=7;if(veri_konum==49)Terminal_girdi->arkaPlanRengi=0;}
    if(kod_noktası=='J'&&(Terminal_girdi->parametre_değer[0]==2||Terminal_girdi->parametre_değer[0]==3))takas_içindekiler();
    if(kod_noktası=='K'){unsigned çıkışKonumu=Terminal_girdi->parametre_değer[0]==2?0:Terminal_girdi->SÜTUN_konum,varışKonumu=Terminal_girdi->parametre_değer[0]==1?Terminal_girdi->SÜTUN_konum+1:Terminal_girdi->SÜTUNSAY;if(Terminal_girdi->parametre_değer[0]==1)çıkışKonumu=0;for(unsigned sıraDizini=çıkışKonumu;sıraDizini<varışKonumu&&sıraDizini<Terminal_girdi->SÜTUNSAY;sıraDizini++){
        unsigned SATIR_değer=Terminal_girdi->SATIR_konum%Geçmiş_hat_BAĞ_DEĞ_SAY,karakter_değer=Terminal_girdi->karakterHücreleri[SATIR_değer][sıraDizini],şekil_değer=Terminal_girdi->önPlanRengi|(Terminal_girdi->arkaPlanRengi<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 yazı_tipi_değer 화소를 되풀이해 칠하지 않는다. */
        int değiştirildiMi=(karakter_değer!=0&&karakter_değer!=' ')||Terminal_girdi->şekilListesi[SATIR_değer][sıraDizini]!=şekil_değer;
        Terminal_girdi->karakterHücreleri[SATIR_değer][sıraDizini]=' ';Terminal_girdi->şekilListesi[SATIR_değer][sıraDizini]=şekil_değer;
        if(değiştirildiMi)ekranıBoya(Terminal_girdi->SATIR_konum,sıraDizini);
    }}
    if(kod_noktası=='D')Terminal_girdi->SÜTUN_konum=öğe_BAĞ_DEĞ_SAY>Terminal_girdi->SÜTUN_konum?0:Terminal_girdi->SÜTUN_konum-öğe_BAĞ_DEĞ_SAY;if(kod_noktası=='C')Terminal_girdi->SÜTUN_konum=Terminal_girdi->SÜTUN_konum+öğe_BAĞ_DEĞ_SAY>=Terminal_girdi->SÜTUNSAY?Terminal_girdi->SÜTUNSAY-1:Terminal_girdi->SÜTUN_konum+öğe_BAĞ_DEĞ_SAY;
    if(kod_noktası=='G')Terminal_girdi->SÜTUN_konum=öğe_BAĞ_DEĞ_SAY>Terminal_girdi->SÜTUNSAY?Terminal_girdi->SÜTUNSAY-1:öğe_BAĞ_DEĞ_SAY-1;if(kod_noktası=='A')Terminal_girdi->SATIR_konum=öğe_BAĞ_DEĞ_SAY>Terminal_girdi->SATIR_konum-Terminal_girdi->tepeGirdisi?Terminal_girdi->tepeGirdisi:Terminal_girdi->SATIR_konum-öğe_BAĞ_DEĞ_SAY;
    if(kod_noktası=='B')Terminal_girdi->SATIR_konum=Terminal_girdi->SATIR_konum+öğe_BAĞ_DEĞ_SAY>=Terminal_girdi->tepeGirdisi+Terminal_girdi->SATIR_BAĞ_DEĞ_SAY?Terminal_girdi->tepeGirdisi+Terminal_girdi->SATIR_BAĞ_DEĞ_SAY-1:Terminal_girdi->SATIR_konum+öğe_BAĞ_DEĞ_SAY;
    if(kod_noktası=='H'||kod_noktası=='f'){Terminal_girdi->SATIR_konum=Terminal_girdi->tepeGirdisi+(öğe_BAĞ_DEĞ_SAY>Terminal_girdi->SATIR_BAĞ_DEĞ_SAY?Terminal_girdi->SATIR_BAĞ_DEĞ_SAY:öğe_BAĞ_DEĞ_SAY)-1;unsigned x_koordinatı=Terminal_girdi->parametre_değer[1]?Terminal_girdi->parametre_değer[1]:1;Terminal_girdi->SÜTUN_konum=(x_koordinatı>Terminal_girdi->SÜTUNSAY?Terminal_girdi->SÜTUNSAY:x_koordinatı)-1;}
    if(kod_noktası=='s'){Terminal_girdi->saklananSatır=Terminal_girdi->SATIR_konum;Terminal_girdi->saklananSütun=Terminal_girdi->SÜTUN_konum;}if(kod_noktası=='u'){Terminal_girdi->SATIR_konum=Terminal_girdi->saklananSatır;Terminal_girdi->SÜTUN_konum=Terminal_girdi->saklananSütun<Terminal_girdi->SÜTUNSAY?Terminal_girdi->saklananSütun:Terminal_girdi->SÜTUNSAY-1;}
    if((kod_noktası=='h'||kod_noktası=='l')&&Terminal_girdi->parametre_değer[0]==25)Terminal_girdi->metinİmleciGörünür=kod_noktası=='h';
}
void Terminal_bayt(unsigned SANİYE_değer){
    Terminal_girdi=&Windows_Liste[çıktı];if(!Terminal_girdi->yaşamayıSürdürüyorMu)return;şapka_karakteri_değer(0);if(Terminal_girdi->kaydırmak_6486617f){Terminal_girdi->kaydırmak_6486617f=0;if(gösteriliyorMu())içerik_değer();}
    if(Terminal_girdi->kaçış==1){Terminal_girdi->kaçış=SANİYE_değer=='['?2:0;Terminal_girdi->parametre_Dizin=0;for(unsigned sıraDizini=0;sıraDizini<4;sıraDizini++)Terminal_girdi->parametre_değer[sıraDizini]=0;}
    else if(Terminal_girdi->kaçış==2){if(SANİYE_değer=='?'){}else if(SANİYE_değer>='0'&&SANİYE_değer<='9'){if(Terminal_girdi->parametre_değer[Terminal_girdi->parametre_Dizin]<10000)Terminal_girdi->parametre_değer[Terminal_girdi->parametre_Dizin]=Terminal_girdi->parametre_değer[Terminal_girdi->parametre_Dizin]*10+SANİYE_değer-'0';}else if(SANİYE_değer==';'&&Terminal_girdi->parametre_Dizin<3)Terminal_girdi->parametre_Dizin++;else{sap_denetim_dizi(SANİYE_değer);Terminal_girdi->kaçış=0;}}
    else if(SANİYE_değer==27){Terminal_girdi->işaretsizUzunDeğer=0;Terminal_girdi->kaçış=1;}else{
        if(Terminal_girdi->işaretsizUzunDeğer&&(SANİYE_değer&0xc0)!=0x80){Terminal_girdi->işaretsizUzunDeğer=0;kod_öğesi(0xfffd);}
        if(Terminal_girdi->işaretsizUzunDeğer){Terminal_girdi->işaretsizSonuç=Terminal_girdi->işaretsizSonuç*64+(SANİYE_değer&63);if(--Terminal_girdi->işaretsizUzunDeğer==0)kod_öğesi(Terminal_girdi->işaretsizSonuç<Terminal_girdi->KÜÇÜK_değer||Terminal_girdi->işaretsizSonuç>0x10ffff||(Terminal_girdi->işaretsizSonuç>=0xd800&&Terminal_girdi->işaretsizSonuç<=0xdfff)?0xfffd:Terminal_girdi->işaretsizSonuç);}
        else if(SANİYE_değer<128)kod_öğesi(SANİYE_değer);else if(SANİYE_değer>=0xc2&&SANİYE_değer<=0xf4){Terminal_girdi->işaretsizUzunDeğer=SANİYE_değer<0xe0?1:SANİYE_değer<0xf0?2:3;Terminal_girdi->işaretsizSonuç=SANİYE_değer&((1u<<(6-Terminal_girdi->işaretsizUzunDeğer))-1);Terminal_girdi->KÜÇÜK_değer=Terminal_girdi->işaretsizUzunDeğer==1?128:Terminal_girdi->işaretsizUzunDeğer==2?2048:65536;}else kod_öğesi(0xfffd);
    }şapka_karakteri_değer(1);
}
int Terminal_Beklemede(void){return bilgi_teknolojisi_Beklemede!=0;}
/* köşeDeğeri Dizin: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int yeniden_boyutlandırmak_sürüklemek=-1,tutulanKöşe,tutulanX,tutulanY,ilkYatayKonum,ilkDikeyKonum,baştakiGenişlikDeğeri,baştakiYükseklikDeğeri;
static int işaretEdilenPencere(int yatayKonum,int Dikey_konum) {
    for(int dizi_değer=girdi_BAĞ_DEĞ_SAY-1;dizi_değer>=0;dizi_değer--){
        int tanımlayıcı_değer=düzen_değer[dizi_değer];Terminal *Pencere=&Windows_Liste[tanımlayıcı_değer];
        if(yatayKonum>=(int)Pencere->x_koordinatı&&Dikey_konum>=(int)Pencere->Y_koordinat&&
           yatayKonum<(int)(Pencere->x_koordinatı+Pencere->genişliği)&&Dikey_konum<(int)(Pencere->Y_koordinat+Pencere->boyu))return tanımlayıcı_değer;
    }return -1;
}
static int köşeyiBul(int tanımlayıcı_değer,int yatayKonum,int Dikey_konum) {
    if(tanımlayıcı_değer<0)return 0;Terminal *Pencere=&Windows_Liste[tanımlayıcı_değer];
    int sol=yatayKonum<(int)Pencere->x_koordinatı+8,hak=yatayKonum>=(int)(Pencere->x_koordinatı+Pencere->genişliği)-8;
    int üstTaraf=Dikey_konum<(int)Pencere->Y_koordinat+8,altTaraf=Dikey_konum>=(int)(Pencere->Y_koordinat+Pencere->boyu)-8;
    return (sol||hak)&&(üstTaraf||altTaraf)?1+hak+altTaraf*2:0;
}
static int ayıraç_değer(int değer,int en_az,int enBüyükDeğer){return değer<en_az?en_az:değer>enBüyükDeğer?enBüyükDeğer:değer;}
static void taşımak_yeniden_boyutlandırmak(int yatayKonum,int Dikey_konum) {
    Terminal *Pencere=&Windows_Liste[yeniden_boyutlandırmak_sürüklemek];int sol=ilkYatayKonum,üstTaraf=ilkDikeyKonum,hak=ilkYatayKonum+baştakiGenişlikDeğeri,altTaraf=ilkDikeyKonum+baştakiYükseklikDeğeri;
    if(tutulanKöşe==1||tutulanKöşe==3)sol=ayıraç_değer(ilkYatayKonum+yatayKonum-tutulanX,0,hak-360);
    else hak=ayıraç_değer(ilkYatayKonum+baştakiGenişlikDeğeri+yatayKonum-tutulanX,sol+360,kartEkranGenişliği());
    if(tutulanKöşe<=2)üstTaraf=ayıraç_değer(ilkDikeyKonum+Dikey_konum-tutulanY,34,altTaraf-216);
    else altTaraf=ayıraç_değer(ilkDikeyKonum+baştakiYükseklikDeğeri+Dikey_konum-tutulanY,üstTaraf+216,kartEkranYüksekliği());
    unsigned SÜTUNSAY=(hak-sol-24)/8,SATIR_BAĞ_DEĞ_SAY=(altTaraf-üstTaraf-56)/16;
    if(Pencere->SÜTUNSAY!=SÜTUNSAY||Pencere->SATIR_BAĞ_DEĞ_SAY!=SATIR_BAĞ_DEĞ_SAY){
        Pencere->boyutDeğiştiMi=1;Pencere->SÜTUNSAY=SÜTUNSAY;Pencere->SATIR_BAĞ_DEĞ_SAY=SATIR_BAĞ_DEĞ_SAY;
        if(Pencere->SÜTUN_konum>=SÜTUNSAY)Pencere->SÜTUN_konum=SÜTUNSAY-1;
        if(Pencere->SATIR_konum>=Pencere->tepeGirdisi+SATIR_BAĞ_DEĞ_SAY)Pencere->tepeGirdisi=Pencere->SATIR_konum-SATIR_BAĞ_DEĞ_SAY+1;
        unsigned kapasiteSınırı=Pencere->tepeGirdisi;if(kapasiteSınırı>Geçmiş_hat_BAĞ_DEĞ_SAY-SATIR_BAĞ_DEĞ_SAY)kapasiteSınırı=Geçmiş_hat_BAĞ_DEĞ_SAY-SATIR_BAĞ_DEĞ_SAY;
        if(Pencere->kaydırmak_6486617f>kapasiteSınırı)Pencere->kaydırmak_6486617f=kapasiteSınırı;
    }
    int eskiYatayKonum=Pencere->x_koordinatı,eskiDikeyKonum=Pencere->Y_koordinat,eskiGenişlik=Pencere->genişliği,eskiUzunluk=Pencere->boyu;
    if(eskiYatayKonum==sol&&eskiDikeyKonum==üstTaraf&&eskiGenişlik==hak-sol&&eskiUzunluk==altTaraf-üstTaraf)return;
    Pencere->x_koordinatı=sol;Pencere->Y_koordinat=üstTaraf;Pencere->genişliği=hak-sol;Pencere->boyu=altTaraf-üstTaraf;
    pencereSınırlarınıBoya(eskiYatayKonum,eskiDikeyKonum,eskiGenişlik,eskiUzunluk,Pencere);
}
void Terminal_işaretçi(unsigned Sonraki_öğe,int x_koordinatı,int Y_koordinat){
    unsigned basılıMı=Sonraki_öğe&~düğmeler;düğmeler=Sonraki_öğe;
    if(!Masaüstü_Görünüm){sürüklemek_değer=-1;yeniden_boyutlandırmak_sürüklemek=-1;Pano_işaretçi(x_koordinatı,Y_koordinat,1);return;}
    if(!(Sonraki_öğe&1)){sürüklemek_değer=-1;yeniden_boyutlandırmak_sürüklemek=-1;}
    if(yeniden_boyutlandırmak_sürüklemek>=0&&!Windows_Liste[yeniden_boyutlandırmak_sürüklemek].yaşamayıSürdürüyorMu)yeniden_boyutlandırmak_sürüklemek=-1;
    if(sürüklemek_değer>=0&&!Windows_Liste[sürüklemek_değer].yaşamayıSürdürüyorMu)sürüklemek_değer=-1;
    if(yeniden_boyutlandırmak_sürüklemek>=0){
        taşımak_yeniden_boyutlandırmak(x_koordinatı,Y_koordinat);Pano_işaretçi(x_koordinatı,Y_koordinat,tutulanKöşe==1||tutulanKöşe==4?2:3);return;
    }
    Pano_işaretçi(x_koordinatı,Y_koordinat,1);
    if(sürüklemek_değer>=0){
        Terminal *Pencere=&Windows_Liste[sürüklemek_değer];
        int eskiYatayKonum=Pencere->x_koordinatı,eskiDikeyKonum=Pencere->Y_koordinat;
        Pencere->x_koordinatı=ayıraç_değer(x_koordinatı-sürüklemek_X,0,kartEkranGenişliği()-Pencere->genişliği);
        Pencere->Y_koordinat=ayıraç_değer(Y_koordinat-sürüklemek_Y,34,kartEkranYüksekliği()-Pencere->boyu);
        if(eskiYatayKonum!=(int)Pencere->x_koordinatı||eskiDikeyKonum!=(int)Pencere->Y_koordinat)pencereSınırlarınıBoya(eskiYatayKonum,eskiDikeyKonum,Pencere->genişliği,Pencere->boyu,Pencere);
        return;
    }
    extern int ekranKaplaması(int,int,int);
    if(ekranKaplaması(Odak,x_koordinatı,Y_koordinat)){ekranİşaretçisi(Odak,basılıMı,x_koordinatı,Y_koordinat);return;}
    int tanımlayıcı_değer=işaretEdilenPencere(x_koordinatı,Y_koordinat),köşeDeğeri=köşeyiBul(tanımlayıcı_değer,x_koordinatı,Y_koordinat);
    if(köşeDeğeri)Pano_işaretçi(x_koordinatı,Y_koordinat,köşeDeğeri==1||köşeDeğeri==4?2:3);
    if(basılıMı&1){
        if(köşeDeğeri){
            Terminal *Pencere=&Windows_Liste[tanımlayıcı_değer];yeniden_boyutlandırmak_sürüklemek=tanımlayıcı_değer;tutulanKöşe=köşeDeğeri;tutulanX=x_koordinatı;tutulanY=Y_koordinat;
            ilkYatayKonum=Pencere->x_koordinatı;ilkDikeyKonum=Pencere->Y_koordinat;baştakiGenişlikDeğeri=Pencere->genişliği;baştakiYükseklikDeğeri=Pencere->boyu;
            if(tanımlayıcı_değer!=Odak)öneGetir(tanımlayıcı_değer);return;
        }
        if(Y_koordinat<32&&x_koordinatı>=6&&x_koordinatı<142){açmak_girdi();return;}
        if(Y_koordinat<32&&x_koordinatı>=154&&x_koordinatı<602){öneGetir((x_koordinatı-154)/112);return;}
        if(tanımlayıcı_değer>=0){
            Terminal *Pencere=&Windows_Liste[tanımlayıcı_değer];
            if(Y_koordinat<(int)Pencere->Y_koordinat+30&&x_koordinatı>=(int)(Pencere->x_koordinatı+Pencere->genişliği)-32){Kapat_pencere(tanımlayıcı_değer);return;}
            if(tanımlayıcı_değer!=Odak)öneGetir(tanımlayıcı_değer);
            if(Y_koordinat<(int)Pencere->Y_koordinat+30){sürüklemek_değer=tanımlayıcı_değer;sürüklemek_X=x_koordinatı-Pencere->x_koordinatı;sürüklemek_Y=Y_koordinat-Pencere->Y_koordinat;}return;
        }
    }
    if(Odak>=0&&(basılıMı&(8|16))){Terminal_girdi=&Windows_Liste[Odak];if(basılıMı&8){unsigned kapasiteSınırı=Terminal_girdi->tepeGirdisi;if(kapasiteSınırı>Geçmiş_hat_BAĞ_DEĞ_SAY-Terminal_girdi->SATIR_BAĞ_DEĞ_SAY)kapasiteSınırı=Geçmiş_hat_BAĞ_DEĞ_SAY-Terminal_girdi->SATIR_BAĞ_DEĞ_SAY;Terminal_girdi->kaydırmak_6486617f=Terminal_girdi->kaydırmak_6486617f+9>kapasiteSınırı?kapasiteSınırı:Terminal_girdi->kaydırmak_6486617f+9;}else Terminal_girdi->kaydırmak_6486617f=Terminal_girdi->kaydırmak_6486617f<9?0:Terminal_girdi->kaydırmak_6486617f-9;yenidenÇiz();}
}
void uçbirimKısayolu(unsigned basılanDeğer){if(basılanDeğer==1)açmak_girdi();if(basılanDeğer==2&&girdi_BAĞ_DEĞ_SAY)öneGetir(düzen_değer[0]);if(basılanDeğer==3)Kapat_pencere(Odak);}
makine_Word Pano_Terminal(makine_Word Eylem){
    if(Eylem==300){if(!Windows_Liste[çıktı].yaşamayıSürdürüyorMu)return açmak_girdi();Masaüstü_Görünüm=1;yenidenÇiz();return 0;}
    if(Eylem==0){Kapat_pencere(Odak);return 0;}if(Eylem==1)return (uint32_t)açmak_girdi();if(Eylem==2)return Odak>=0;
    if(Eylem==9){Masaüstü_Görünüm=0;return 0;}if(Eylem==7)return girdi_BAĞ_DEĞ_SAY;if(Eylem==10)return Odak+1;if(Eylem==11)return çıktı;
    if(Eylem==13){Terminal *Pencere=&Windows_Liste[çıktı];return Pencere->yaşamayıSürdürüyorMu?(Pencere->SATIR_BAĞ_DEĞ_SAY<<16)|Pencere->SÜTUNSAY:(19<<16)|68;}
    if(Eylem==14){unsigned değer=Windows_Liste[çıktı].boyutDeğiştiMi;Windows_Liste[çıktı].boyutDeğiştiMi=0;return değer;}
    if(Eylem==12){unsigned değer=bilgi_teknolojisi_Beklemede;bilgi_teknolojisi_Beklemede=0;return değer;}
    if(Eylem>=20&&Eylem<24)return Windows_Liste[Eylem-20].yaşamayıSürdürüyorMu;
    if(Eylem>=100&&Eylem<104){çıktı=Eylem-100;Terminal_girdi=&Windows_Liste[çıktı];return 0;}
    if(Eylem>=200&&Eylem<204){öneGetir(Eylem-200);return 0;}
    if(Eylem==3){yenidenÇiz();return 0;}Terminal_girdi=&Windows_Liste[çıktı];if(!Terminal_girdi->yaşamayıSürdürüyorMu)return 0;
    if(Eylem==4)takas_içindekiler();if(Eylem==5||Eylem==6){unsigned Önceki_öğe=düğmeler;Terminal_işaretçi(Eylem==5?8:16,0,0);düğmeler=Önceki_öğe;}return 1;
}

extern __typeof__(Pano_Terminal) board_terminal __attribute__((alias("Pano_Terminal")));
extern __typeof__(Terminal_Beklemede) terminal_pending __attribute__((alias("Terminal_Beklemede")));
extern __typeof__(Terminal_artış_mod) terminal_input_mode __attribute__((alias("Terminal_artış_mod")));
extern __typeof__(Terminal_bayt) terminal_byte __attribute__((alias("Terminal_bayt")));
extern __typeof__(Terminal_işaretçi) terminal_pointer __attribute__((alias("Terminal_işaretçi")));
extern __typeof__(Terminal_karakter) terminal_glyph __attribute__((alias("Terminal_karakter")));
extern __typeof__(uçbirimKısayolu) terminal_hotkey __attribute__((alias("uçbirimKısayolu")));
