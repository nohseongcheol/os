#include "../adlandırma/makineBağlantıAdları.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "çağrıYap.h"
#include "paket_iş.h"
#include "uzlib.h"
static unsigned char Arşiv[16384], pakettenÇıkarılan[16385];
static unsigned Boyut, merkez, girdiListesi;
static char girdi_Sınıf[256];
static unsigned ikiBaytOku(unsigned geçerli_konum) { return Arşiv[geçerli_konum] | Arşiv[geçerli_konum+1] << 8; }
static uint32_t dörtBaytOku(unsigned geçerli_konum) { return ikiBaytOku(geçerli_konum) | (uint32_t)ikiBaytOku(geçerli_konum+2) << 16; }
static int klip(unsigned geçerli_konum, unsigned öğe_BAĞ_DEĞ_SAY, unsigned kapasiteSınırı) { return geçerli_konum <= kapasiteSınırı && öğe_BAĞ_DEĞ_SAY <= kapasiteSınırı-geçerli_konum; }
static size_t süre_değer(const char *dize_veri) { size_t öğe_BAĞ_DEĞ_SAY=0; while(dize_veri[öğe_BAĞ_DEĞ_SAY]) öğe_BAĞ_DEĞ_SAY++; return öğe_BAĞ_DEĞ_SAY; }
static int eşitMetin(const unsigned char *ilkDeğer, const unsigned char *SANİYE_değer, unsigned öğe_BAĞ_DEĞ_SAY) { for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)if(ilkDeğer[sıraDizini]!=SANİYE_değer[sıraDizini])return 0;return 1; }
static int Dosya_Bitiş(void *kullanılmayan) { (void)kullanılmayan; return -1; }
static int öznitelik_veri(const char *girdi_satırı,unsigned kullanılanKapasite,int *girişNoktasıMevcut) {
    if(kullanılanKapasite>=12 && eşitMetin((const unsigned char*)girdi_satırı,(const unsigned char*)"Class-Path: ",12))return -95;
    if(kullanılanKapasite>=12 && eşitMetin((const unsigned char*)girdi_satırı,(const unsigned char*)"Main-Class: ",12)) {
        unsigned değer=kullanılanKapasite-12;if(*girişNoktasıMevcut||!değer||değer>=sizeof(girdi_Sınıf))return -8;
        for(unsigned sıraDizini=0;sıraDizini<değer;sıraDizini++){unsigned char kod_noktası=girdi_satırı[12+sıraDizini];if(kod_noktası<=32||kod_noktası=='/'||kod_noktası=='\\')return -8;girdi_Sınıf[sıraDizini]=kod_noktası;}
        girdi_Sınıf[değer]=0;*girişNoktasıMevcut=1;
    }
    return 0;
}
static int üye(unsigned geçerli_konum, unsigned char *KR_veri, unsigned kapasiteÜstSınırı) {
    unsigned metot_girdi=ikiBaytOku(geçerli_konum+10), Yapılandırma_BITS=ikiBaytOku(geçerli_konum+8), sıkıştırılmış=dörtBaytOku(geçerli_konum+20), sürüm_boyutlandırmak=dörtBaytOku(geçerli_konum+24), yerel=dörtBaytOku(geçerli_konum+42);
    unsigned İsim=ikiBaytOku(geçerli_konum+28);
    if(sürüm_boyutlandırmak>kapasiteÜstSınırı || sürüm_boyutlandırmak>16384 || (metot_girdi!=0 && metot_girdi!=8) || (Yapılandırma_BITS&~0x80e))return -8;
    if(!klip(yerel,30,merkez) || dörtBaytOku(yerel)!=0x04034b50 || ikiBaytOku(yerel+8)!=metot_girdi || ikiBaytOku(yerel+6)!=Yapılandırma_BITS || ikiBaytOku(yerel+26)!=İsim)return -8;
    unsigned Start_Ofset=yerel+30, ekBölge=ikiBaytOku(yerel+28);
    if(!klip(Start_Ofset,İsim,merkez) || !eşitMetin(Arşiv+Start_Ofset,Arşiv+geçerli_konum+46,İsim))return -8;
    Start_Ofset+=İsim;if(!klip(Start_Ofset,ekBölge,merkez))return -8;Start_Ofset+=ekBölge;
    if(!klip(Start_Ofset,sıkıştırılmış,merkez))return -8;
    if(!(Yapılandırma_BITS&8) && (dörtBaytOku(yerel+14)!=dörtBaytOku(geçerli_konum+16) || dörtBaytOku(yerel+18)!=sıkıştırılmış || dörtBaytOku(yerel+22)!=sürüm_boyutlandırmak))return -8;
    if(metot_girdi==0) { if(sıkıştırılmış!=sürüm_boyutlandırmak)return -8; for(unsigned sıraDizini=0;sıraDizini<sürüm_boyutlandırmak;sıraDizini++)KR_veri[sıraDizini]=Arşiv[Start_Ofset+sıraDizini]; }
    else {
        uzlib_uncomp_t hedef_veri={0};uzlib_uncompress_init(&hedef_veri,0,0);
        hedef_veri.source=Arşiv+Start_Ofset;hedef_veri.source_limit=hedef_veri.source+sıkıştırılmış;hedef_veri.source_read_cb=Dosya_Bitiş;
        /* One extra output byte lets inflate consume/check the end marker. */
        hedef_veri.dest_start=hedef_veri.dest=pakettenÇıkarılan;hedef_veri.dest_limit=pakettenÇıkarılan+sürüm_boyutlandırmak+1;
        int dönenDeğer=uzlib_uncompress(&hedef_veri);
        if(dönenDeğer!=UZLIB_DONE || hedef_veri.eof || hedef_veri.dest!=pakettenÇıkarılan+sürüm_boyutlandırmak || hedef_veri.source!=hedef_veri.source_limit)return -8;
        for(unsigned sıraDizini=0;sıraDizini<sürüm_boyutlandırmak;sıraDizini++)KR_veri[sıraDizini]=pakettenÇıkarılan[sıraDizini];
    }
    if((uzlib_crc32(KR_veri,sürüm_boyutlandırmak,0xffffffffu)^0xffffffffu)!=dörtBaytOku(geçerli_konum+16))return -8;
    return sürüm_boyutlandırmak;
}
int jarOku(const char *İsim, unsigned char *KR_veri, unsigned tampon_kapasite) {
    if(!girdiListesi)return -2;unsigned öğe_BAĞ_DEĞ_SAY=süre_değer(İsim),geçerli_konum=merkez;
    for(unsigned sıraDizini=0;sıraDizini<girdiListesi;sıraDizini++) {
        unsigned adUzunluğu=ikiBaytOku(geçerli_konum+28);
        if(adUzunluğu==öğe_BAĞ_DEĞ_SAY && eşitMetin(Arşiv+geçerli_konum+46,(const unsigned char*)İsim,öğe_BAĞ_DEĞ_SAY))return üye(geçerli_konum,KR_veri,tampon_kapasite);
        geçerli_konum+=46+adUzunluğu+ikiBaytOku(geçerli_konum+30)+ikiBaytOku(geçerli_konum+32);
    }
    return -2;
}
const char *jarAna(void) { return girdi_Sınıf; }
int jarAç(const char *Dosya_girdi_ad) {
    girdiListesi=0;girdi_Sınıf[0]=0;
    intptr_t dosya_tanıtıcısı=kullanıcıÇağrısı(3,(uintptr_t)Dosya_girdi_ad,0,0,0,0,0);if(dosya_tanıtıcısı<0)return dosya_tanıtıcısı;
    intptr_t öğe_BAĞ_DEĞ_SAY=kullanıcıÇağrısı(9,dosya_tanıtıcısı,0,0,0,0,0);
    if(öğe_BAĞ_DEĞ_SAY<22 || öğe_BAĞ_DEĞ_SAY>(intptr_t)sizeof(Arşiv)) { kullanıcıÇağrısı(4,dosya_tanıtıcısı,0,0,0,0,0);return -8; }
    intptr_t GETİRİ_BAĞ_DEĞ_SAY=kullanıcıÇağrısı(2,dosya_tanıtıcısı,(uintptr_t)Arşiv,öğe_BAĞ_DEĞ_SAY,0,0,0);kullanıcıÇağrısı(4,dosya_tanıtıcısı,0,0,0,0,0);
    if(GETİRİ_BAĞ_DEĞ_SAY!=öğe_BAĞ_DEĞ_SAY)return -5;Boyut=öğe_BAĞ_DEĞ_SAY;
    unsigned Bitiş_Ofset=Boyut-22;
    for(;;) { if(dörtBaytOku(Bitiş_Ofset)==0x06054b50 && Bitiş_Ofset+22+ikiBaytOku(Bitiş_Ofset+20)==Boyut)break; if(!Bitiş_Ofset)return -8;Bitiş_Ofset--; }
    unsigned girdi_BAĞ_DEĞ_SAY=ikiBaytOku(Bitiş_Ofset+10);merkez=dörtBaytOku(Bitiş_Ofset+16);
    if(ikiBaytOku(Bitiş_Ofset+4)||ikiBaytOku(Bitiş_Ofset+6)||ikiBaytOku(Bitiş_Ofset+8)!=girdi_BAĞ_DEĞ_SAY||!girdi_BAĞ_DEĞ_SAY||girdi_BAĞ_DEĞ_SAY>256||!klip(merkez,dörtBaytOku(Bitiş_Ofset+12),Bitiş_Ofset)||merkez+dörtBaytOku(Bitiş_Ofset+12)!=Bitiş_Ofset)return -8;
    unsigned geçerli_konum=merkez;
    for(unsigned sıraDizini=0;sıraDizini<girdi_BAĞ_DEĞ_SAY;sıraDizini++) {
        if(!klip(geçerli_konum,46,Bitiş_Ofset)||dörtBaytOku(geçerli_konum)!=0x02014b50||ikiBaytOku(geçerli_konum+34))return -8;
        unsigned adUzunluğu=ikiBaytOku(geçerli_konum+28),Sonraki_öğe=46+adUzunluğu+ikiBaytOku(geçerli_konum+30)+ikiBaytOku(geçerli_konum+32);
        if(!adUzunluğu||adUzunluğu>511||!klip(geçerli_konum,Sonraki_öğe,Bitiş_Ofset)||dörtBaytOku(geçerli_konum+24)>16384)return -8;
        for(unsigned içSıra=0;içSıra<adUzunluğu;içSıra++)if(!Arşiv[geçerli_konum+46+içSıra])return -8;
        unsigned Diğer_girdi=merkez;
        for(unsigned içSıra=0;içSıra<sıraDizini;içSıra++){unsigned süre_veri=ikiBaytOku(Diğer_girdi+28);if(süre_veri==adUzunluğu&&eşitMetin(Arşiv+Diğer_girdi+46,Arşiv+geçerli_konum+46,süre_veri))return -8;Diğer_girdi+=46+süre_veri+ikiBaytOku(Diğer_girdi+30)+ikiBaytOku(Diğer_girdi+32);}
        geçerli_konum+=Sonraki_öğe;
    }
    if(geçerli_konum!=Bitiş_Ofset)return -8;girdiListesi=girdi_BAĞ_DEĞ_SAY;
    unsigned char paket_iş_bildirim[4096];int Grup_boyutlandırmak=jarOku("META-INF/MANIFEST.MF",paket_iş_bildirim,sizeof(paket_iş_bildirim)-1);if(Grup_boyutlandırmak<0){girdiListesi=0;return -8;}
    paket_iş_bildirim[Grup_boyutlandırmak]=0;
    char mantıksalDeğer[512];unsigned kullanılanKapasite=0,Dizin_değer=0;int girişNoktasıMevcut=0;
    while(Dizin_değer<(unsigned)Grup_boyutlandırmak) {
        unsigned çalıştır=Dizin_değer;while(Dizin_değer<(unsigned)Grup_boyutlandırmak && paket_iş_bildirim[Dizin_değer]!='\n')Dizin_değer++;
        unsigned süre_veri=Dizin_değer-çalıştır;if(Dizin_değer<(unsigned)Grup_boyutlandırmak)Dizin_değer++;if(süre_veri && paket_iş_bildirim[çalıştır+süre_veri-1]=='\r')süre_veri--;
        if(kullanılanKapasite && süre_veri && paket_iş_bildirim[çalıştır]==' ') {çalıştır++;süre_veri--;}
        else {
            int sonuç=öznitelik_veri(mantıksalDeğer,kullanılanKapasite,&girişNoktasıMevcut);if(sonuç)return sonuç;
            kullanılanKapasite=0;if(!süre_veri)break;
        }
        if(süre_veri>sizeof(mantıksalDeğer)-kullanılanKapasite)return -8;
        for(unsigned sıraDizini=0;sıraDizini<süre_veri;sıraDizini++)mantıksalDeğer[kullanılanKapasite++]=paket_iş_bildirim[çalıştır+sıraDizini];
    }
    /* The last attribute may be followed by only one newline. */
    int sonuç=öznitelik_veri(mantıksalDeğer,kullanılanKapasite,&girişNoktasıMevcut);if(sonuç)return sonuç;
    return girişNoktasıMevcut?0:-8;
}

extern __typeof__(jarAç) jar_open __attribute__((alias("jarAç")));
extern __typeof__(jarOku) jar_read __attribute__((alias("jarOku")));
extern __typeof__(jarAna) jar_main __attribute__((alias("jarAna")));
