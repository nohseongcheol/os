/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Bağlan, 제한된 artış_değer süre_değer, 비동기 göndermek_değer, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 ekran veri 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "uzak_değer.h"
#include "şifreleme_Destek.h"
#include "Profil.h"
#include "../ağ_Yığın/ağ_Yığın.h"
#include "../makine/ekranBilgisi.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(ekranParolası)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t kartMilisaniyesi(void);
extern uintptr_t Pano_Terminal(uintptr_t);
void uzak_tuş_vuruş(unsigned,int);
void uzakTuşGirişiniBaşlat(void);
void commit_uzak_tuş(void);
static int Dinleniyor_uç_nokta=-1,eş_değer=-1,aşama_değer,kapanacakMı;
static uintptr_t cxn_saat,yenidenAlındığında;
static unsigned char artış_değer[8192],metinÇıktısı[4096],görev_değer[16];
static unsigned artış_BAĞ_DEĞ_SAY,çıktı_BAĞ_DEĞ_SAY,gönderimSayısı;
static unsigned genişliği,boyu,piksel_boyutlandırmak=4,big_endian_değer,enBüyükKırmızı=255,yeşilÜstSınırı=255,maviÜstSınırı=255,kırmızı_kaydırmak=16,yeşil_kaydırmak=8,mavi_kaydırmak;
static uint32_t Önceki_özet[60*68];
static unsigned short değişenKaro[60*68];
static unsigned parça_BAĞ_DEĞ_SAY,parça_konum,istendi_X,istendi_Y,istenenAralık,istenenYükseklik;
static unsigned onAltıBitOku(const unsigned char *veri_konum){return(unsigned)veri_konum[0]*256+veri_konum[1];}
static uint32_t otuzİkiBitOku(const unsigned char *veri_konum){return(uint32_t)veri_konum[0]<<24|(uint32_t)veri_konum[1]<<16|(uint32_t)veri_konum[2]<<8|veri_konum[3];}
static void yazma_16(unsigned char *veri_konum,unsigned değer){veri_konum[0]=değer>>8;veri_konum[1]=değer;}
static void yazma_32(unsigned char *veri_konum,uint32_t değer){veri_konum[0]=değer>>24;veri_konum[1]=değer>>16;veri_konum[2]=değer>>8;veri_konum[3]=değer;}
static void Kapat(void){if(eş_değer>=0)Kapat_ağ(eş_değer);eş_değer=-1;aşama_değer=0;artış_BAĞ_DEĞ_SAY=çıktı_BAĞ_DEĞ_SAY=gönderimSayısı=0;parça_BAĞ_DEĞ_SAY=parça_konum=0;kapanacakMı=0;uzakTuşGirişiniBaşlat();yenidenAlındığında=kartMilisaniyesi()+500;}
static void değerÜret(const void *veri,unsigned sayı){memcpy(metinÇıktısı,veri,sayı);çıktı_BAĞ_DEĞ_SAY=sayı;gönderimSayısı=0;}
static void tüketmek_değer(unsigned sayı){artış_BAĞ_DEĞ_SAY-=sayı;memmove(artış_değer,artış_değer+sayı,artış_BAĞ_DEĞ_SAY);}
int denetim_uzak_monitör(unsigned Eylem){
    if(Eylem==0){Kapat();if(Dinleniyor_uç_nokta>=0)Kapat_ağ(Dinleniyor_uç_nokta);Dinleniyor_uç_nokta=-1;return 0;}
    if(Eylem!=1)return Dinleniyor_uç_nokta>=0;
    if(Dinleniyor_uç_nokta>=0)return 0;
    int taşımak_değer=açmak_yuva_uç_nokta(1);if(taşımak_değer<0)return taşımak_değer;soketAdresiniYenidenKullan(taşımak_değer);
    int sonuç=NET_BIND(taşımak_değer,0,5900);if(!sonuç)sonuç=NET_dinlemek(taşımak_değer);
    if(sonuç<0){Kapat_ağ(taşımak_değer);return sonuç;}Dinleniyor_uç_nokta=taşımak_değer;return 0;
}
static uint32_t parça_özet(unsigned yatayKonum,unsigned Dikey_konum){
    uint32_t değer=2166136261u;
    for(unsigned Y_koordinat=Dikey_konum;Y_koordinat<Dikey_konum+16&&Y_koordinat<boyu;Y_koordinat++)for(unsigned x_koordinatı=yatayKonum;x_koordinatı<yatayKonum+32&&x_koordinatı<genişliği;x_koordinatı++)değer=(değer^kartEkranınıOku(x_koordinatı,Y_koordinat))*16777619u;
    return değer;
}
static void ekranİsteği(const unsigned char *veri_konum){
    istendi_X=onAltıBitOku(veri_konum+2);istendi_Y=onAltıBitOku(veri_konum+4);istenenAralık=onAltıBitOku(veri_konum+6);istenenYükseklik=onAltıBitOku(veri_konum+8);
    if(istendi_X>=genişliği||istendi_Y>=boyu)istenenAralık=istenenYükseklik=0;
    if(istenenAralık>genişliği-istendi_X&&istendi_X<genişliği)istenenAralık=genişliği-istendi_X;
    if(istenenYükseklik>boyu-istendi_Y&&istendi_Y<boyu)istenenYükseklik=boyu-istendi_Y;
    parça_BAĞ_DEĞ_SAY=parça_konum=0;
    if(istenenAralık&&istenenYükseklik)for(unsigned Y_koordinat=istendi_Y/16;Y_koordinat<=(istendi_Y+istenenYükseklik-1)/16;Y_koordinat++)for(unsigned x_koordinatı=istendi_X/32;x_koordinatı<=(istendi_X+istenenAralık-1)/32;x_koordinatı++){
        unsigned konum_dizini=Y_koordinat*60+x_koordinatı;uint32_t özet_değer=parça_özet(x_koordinatı*32,Y_koordinat*16);
        if(!veri_konum[1]||Önceki_özet[konum_dizini]!=özet_değer)değişenKaro[parça_BAĞ_DEĞ_SAY++]=konum_dizini;
    }
    metinÇıktısı[0]=metinÇıktısı[1]=0;yazma_16(metinÇıktısı+2,parça_BAĞ_DEĞ_SAY);çıktı_BAĞ_DEĞ_SAY=4;gönderimSayısı=0;
}
static void göndermek_parça(void){
    unsigned konum_dizini=değişenKaro[parça_konum++],yatayKonum=(konum_dizini%60)*32,Dikey_konum=(konum_dizini/60)*16;
    unsigned Bitiş_X=yatayKonum+32,Bitiş_Y=Dikey_konum+16;if(Bitiş_X>genişliği)Bitiş_X=genişliği;if(Bitiş_Y>boyu)Bitiş_Y=boyu;
    /* altParçaDeğeri 타일 istek 뒤에도 kalanDeğeri 화소를 보낸 것으로 처리하지 않는다. */
    int tümDeğerler=yatayKonum>=istendi_X&&Dikey_konum>=istendi_Y&&Bitiş_X<=istendi_X+istenenAralık&&Bitiş_Y<=istendi_Y+istenenYükseklik;
    if(tümDeğerler)Önceki_özet[konum_dizini]=parça_özet(yatayKonum,Dikey_konum);
    if(yatayKonum<istendi_X)yatayKonum=istendi_X;if(Dikey_konum<istendi_Y)Dikey_konum=istendi_Y;
    if(Bitiş_X>istendi_X+istenenAralık)Bitiş_X=istendi_X+istenenAralık;if(Bitiş_Y>istendi_Y+istenenYükseklik)Bitiş_Y=istendi_Y+istenenYükseklik;
    yazma_16(metinÇıktısı,yatayKonum);yazma_16(metinÇıktısı+2,Dikey_konum);yazma_16(metinÇıktısı+4,Bitiş_X-yatayKonum);yazma_16(metinÇıktısı+6,Bitiş_Y-Dikey_konum);yazma_32(metinÇıktısı+8,0);
    çıktı_BAĞ_DEĞ_SAY=12;gönderimSayısı=0;
    for(unsigned Y_koordinat=Dikey_konum;Y_koordinat<Bitiş_Y;Y_koordinat++)for(unsigned x_koordinatı=yatayKonum;x_koordinatı<Bitiş_X;x_koordinatı++){
        uint32_t renk=kartEkranınıOku(x_koordinatı,Y_koordinat),değer=(((renk>>16)&255)*enBüyükKırmızı/255)<<kırmızı_kaydırmak|
            (((renk>>8)&255)*yeşilÜstSınırı/255)<<yeşil_kaydırmak|((renk&255)*maviÜstSınırı/255)<<mavi_kaydırmak;
        for(unsigned sıraDizini=0;sıraDizini<piksel_boyutlandırmak;sıraDizini++)metinÇıktısı[çıktı_BAĞ_DEĞ_SAY++]=değer>>(8*(big_endian_değer?piksel_boyutlandırmak-1-sıraDizini:sıraDizini));
    }
}
void uzakEkranıİncele(void){
    if(Dinleniyor_uç_nokta<0)return;
    if(eş_değer<0){if(kartMilisaniyesi()<yenidenAlındığında)return;eş_değer=NET_kabul_etmek(Dinleniyor_uç_nokta);if(eş_değer<0)return;
        cxn_saat=kartMilisaniyesi();aşama_değer=1;değerÜret("RFB 003.008\n",12);memset(Önceki_özet,0,sizeof(Önceki_özet));
        piksel_boyutlandırmak=4;big_endian_değer=0;enBüyükKırmızı=yeşilÜstSınırı=maviÜstSınırı=255;kırmızı_kaydırmak=16;yeşil_kaydırmak=8;mavi_kaydırmak=0;}
    if(aşama_değer<5&&kartMilisaniyesi()-cxn_saat>15000){Kapat();return;}
    if(çıktı_BAĞ_DEĞ_SAY){int sayı=NET_yazma(eş_değer,metinÇıktısı+gönderimSayısı,çıktı_BAĞ_DEĞ_SAY-gönderimSayısı);if(sayı>0){gönderimSayısı+=sayı;if(gönderimSayısı==çıktı_BAĞ_DEĞ_SAY)çıktı_BAĞ_DEĞ_SAY=gönderimSayısı=0;}else if(sayı!=-11){Kapat();return;}}
    if(!çıktı_BAĞ_DEĞ_SAY&&kapanacakMı){Kapat();return;}
    if(!çıktı_BAĞ_DEĞ_SAY&&parça_konum<parça_BAĞ_DEĞ_SAY)göndermek_parça();
    if(artış_BAĞ_DEĞ_SAY==sizeof(artış_değer)){Kapat();return;}
    int GETİRİ_BAĞ_DEĞ_SAY=ağdanOku(eş_değer,artış_değer+artış_BAĞ_DEĞ_SAY,sizeof(artış_değer)-artış_BAĞ_DEĞ_SAY);
    if(GETİRİ_BAĞ_DEĞ_SAY==0||(GETİRİ_BAĞ_DEĞ_SAY<0&&GETİRİ_BAĞ_DEĞ_SAY!=-11)){Kapat();return;}if(GETİRİ_BAĞ_DEĞ_SAY>0)artış_BAĞ_DEĞ_SAY+=GETİRİ_BAĞ_DEĞ_SAY;
    if(çıktı_BAĞ_DEĞ_SAY||parça_konum<parça_BAĞ_DEĞ_SAY)return;
    if(aşama_değer==1&&artış_BAĞ_DEĞ_SAY>=12){if(memcmp(artış_değer,"RFB 003.008\n",12)){Kapat();return;}tüketmek_değer(12);const unsigned char kimlik_doğrulama_yöntemi[]={1,2};değerÜret(kimlik_doğrulama_yöntemi,2);aşama_değer=2;return;}
    if(aşama_değer==2&&artış_BAĞ_DEĞ_SAY){if(artış_değer[0]!=2||uzak_rastgele(görev_değer,16)){Kapat();return;}tüketmek_değer(1);değerÜret(görev_değer,16);aşama_değer=3;return;}
    if(aşama_değer==3&&artış_BAĞ_DEĞ_SAY>=16){unsigned char tuş_malzeme[8],doğruYanıt[16];br_des_ct_cbcenc_keys parola_değer;
        for(unsigned sıraDizini=0;sıraDizini<8;sıraDizini++){unsigned değer=ekranParolası[sıraDizini],terslenmişMi=0;for(unsigned içSıra=0;içSıra<8;içSıra++){terslenmişMi=(terslenmişMi<<1)|(değer&1);değer>>=1;}tuş_malzeme[sıraDizini]=terslenmişMi;}
        br_des_ct_cbcenc_init(&parola_değer,tuş_malzeme,8);memcpy(doğruYanıt,görev_değer,16);
        for(unsigned sıraDizini=0;sıraDizini<16;sıraDizini+=8){unsigned char vektör_değer[8]={0};br_des_ct_cbcenc_run(&parola_değer,vektör_değer,doğruYanıt+sıraDizini,8);memset(vektör_değer,0,8);}
        unsigned fark=0;for(unsigned sıraDizini=0;sıraDizini<16;sıraDizini++)fark|=doğruYanıt[sıraDizini]^artış_değer[sıraDizini];tüketmek_değer(16);memset(&parola_değer,0,sizeof(parola_değer));memset(tuş_malzeme,0,8);memset(doğruYanıt,0,16);memset(görev_değer,0,16);
        yazma_32(metinÇıktısı,fark?1:0);çıktı_BAĞ_DEĞ_SAY=4;gönderimSayısı=0;
        if(fark){yazma_32(metinÇıktısı+4,19);memcpy(metinÇıktısı+8,"Authentication fail",19);çıktı_BAĞ_DEĞ_SAY=27;kapanacakMı=1;}else aşama_değer=4;return;}
    if(aşama_değer==4&&artış_BAĞ_DEĞ_SAY){tüketmek_değer(1);genişliği=kartEkranGenişliği();boyu=kartEkranYüksekliği();if(!genişliği||!boyu||genişliği>1920||boyu>1080){Kapat();return;}
        if(!Pano_Terminal(7)){const unsigned char Olay[]={30,2,1,0,0,0,0};akış_uzak_artış(Olay,7);}
        memset(metinÇıktısı,0,40);yazma_16(metinÇıktısı,genişliği);yazma_16(metinÇıktısı+2,boyu);metinÇıktısı[4]=32;metinÇıktısı[5]=24;metinÇıktısı[7]=1;
        yazma_16(metinÇıktısı+8,255);yazma_16(metinÇıktısı+10,255);yazma_16(metinÇıktısı+12,255);metinÇıktısı[14]=16;metinÇıktısı[15]=8;
        const char *İsim="jkoros native";yazma_32(metinÇıktısı+20,strlen(İsim));memcpy(metinÇıktısı+24,İsim,strlen(İsim));çıktı_BAĞ_DEĞ_SAY=24+strlen(İsim);gönderimSayısı=0;aşama_değer=5;return;}
    if(aşama_değer!=5||!artış_BAĞ_DEĞ_SAY)return;
    unsigned TÜR_alan=artış_değer[0],gerekenDeğer=TÜR_alan==0?20:TÜR_alan==2?4:TÜR_alan==3?10:TÜR_alan==4?8:TÜR_alan==5?6:TÜR_alan==6?8:0;
    if(!gerekenDeğer){Kapat();return;}if(artış_BAĞ_DEĞ_SAY<gerekenDeğer)return;
    if(TÜR_alan==2){unsigned sayı=onAltıBitOku(artış_değer+2);if(sayı>128){Kapat();return;}gerekenDeğer+=sayı*4;}
    if(TÜR_alan==6){unsigned sayı=otuzİkiBitOku(artış_değer+4);if(sayı>4096){Kapat();return;}gerekenDeğer+=sayı;}
    if(artış_BAĞ_DEĞ_SAY<gerekenDeğer)return;
    if(TÜR_alan==0){unsigned bit_değer=artış_değer[4],kırmızıKanalÜstSınırı=onAltıBitOku(artış_değer+8),saniye=onAltıBitOku(artış_değer+10),maviKanalÜstSınırı=onAltıBitOku(artış_değer+12),kırmızı_Kanal_kaydırmak=artış_değer[14],yeşil_Kanal_kaydırmak=artış_değer[15],mavi_Kanal_kaydırmak=artış_değer[16];
        if((bit_değer!=16&&bit_değer!=32)||!artış_değer[7]||artış_değer[6]>1||!kırmızıKanalÜstSınırı||!saniye||!maviKanalÜstSınırı||kırmızıKanalÜstSınırı>255||saniye>255||maviKanalÜstSınırı>255||kırmızı_Kanal_kaydırmak>24||yeşil_Kanal_kaydırmak>24||mavi_Kanal_kaydırmak>24||
           ((uint64_t)kırmızıKanalÜstSınırı<<kırmızı_Kanal_kaydırmak)>((1ull<<bit_değer)-1)||((uint64_t)saniye<<yeşil_Kanal_kaydırmak)>((1ull<<bit_değer)-1)||((uint64_t)maviKanalÜstSınırı<<mavi_Kanal_kaydırmak)>((1ull<<bit_değer)-1)){Kapat();return;}
        piksel_boyutlandırmak=bit_değer/8;big_endian_değer=artış_değer[6];enBüyükKırmızı=kırmızıKanalÜstSınırı;yeşilÜstSınırı=saniye;maviÜstSınırı=maviKanalÜstSınırı;kırmızı_kaydırmak=kırmızı_Kanal_kaydırmak;yeşil_kaydırmak=yeşil_Kanal_kaydırmak;mavi_kaydırmak=mavi_Kanal_kaydırmak;memset(Önceki_özet,0,sizeof(Önceki_özet));
    }else if(TÜR_alan==3)ekranİsteği(artış_değer);
    else if(TÜR_alan==4)uzak_tuş_vuruş(otuzİkiBitOku(artış_değer+4),artış_değer[1]!=0);
    else if(TÜR_alan==5){unsigned x_koordinatı=onAltıBitOku(artış_değer+2),Y_koordinat=onAltıBitOku(artış_değer+4);if(x_koordinatı>=genişliği)x_koordinatı=genişliği-1;if(Y_koordinat>=boyu)Y_koordinat=boyu-1;
        if(artış_değer[1])commit_uzak_tuş();
        unsigned char Olay[]={30,1,artış_değer[1],x_koordinatı&255,x_koordinatı>>8,Y_koordinat&255,Y_koordinat>>8};akış_uzak_artış(Olay,sizeof(Olay));}
    tüketmek_değer(gerekenDeğer);
}
