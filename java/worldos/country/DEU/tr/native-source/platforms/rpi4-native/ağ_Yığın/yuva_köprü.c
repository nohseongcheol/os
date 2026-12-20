#include "../adlandırma/makineBağlantıAdları.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "ağ_Yığın.h"
extern int32_t çevrimAğıSoketi(int32_t,int32_t,int32_t), çevrimAğınıBağla(int32_t,int32_t,int32_t);
extern int32_t çevrimAğınaGönder(int32_t,int32_t,int32_t,int32_t), çevrimAğındanAl(int32_t,int32_t);
extern int32_t çevrimAğıPortu(int32_t), çevrimAğıAdresi(int32_t), çevrimAğıEşi(int32_t), çevrimAğınıKapat(int32_t);
extern int32_t javaAğınaYaz(int32_t,int32_t),javaAğındanOku(int32_t);
extern int32_t çevrimAkışıOluştur(void),çevrimAkışınıAdreseBağla(int32_t,int32_t,int32_t),çevrimAkışınıDinle(int32_t,int32_t);
extern int32_t çevrimAkışınaBağlan(int32_t,int32_t,int32_t),çevrimAkışınıKabulEt(int32_t),çevrimAkışınıOku(int32_t,int32_t),çevrimAkışınaYaz(int32_t,int32_t);
extern int32_t çevrimAkışıPortu(int32_t),çevrimAkışıEşi(int32_t),çevrimAkışınıKapat(int32_t);
static int dış[24];
static int herhangiBirAdres[24], çiftDinleyici[24], UDP_dış_eş[8], sınır_ADRES[8];
static int dışNumara(int dosya_tanıtıcısı) { return dosya_tanıtıcısı>=32 && dosya_tanıtıcısı<56 ? dış[dosya_tanıtıcısı-32]-1 : -1; }
static int yapıştırmak_SMS(int dosya_tanıtıcısı,int TÜR_alan) {
    if(dosya_tanıtıcısı<32||dosya_tanıtıcısı>=56)return -9;int Önceki_öğe=dışNumara(dosya_tanıtıcısı);if(Önceki_öğe>=0)return Önceki_öğe;
    int öğe_BAĞ_DEĞ_SAY=açmak_yuva_uç_nokta(TÜR_alan);if(öğe_BAĞ_DEĞ_SAY>=0)dış[dosya_tanıtıcısı-32]=öğe_BAĞ_DEĞ_SAY+1;return öğe_BAĞ_DEĞ_SAY;
}
int32_t javaAğSoketi(int32_t ilkDeğer,int32_t SANİYE_değer,int32_t kod_noktası){return çevrimAğıSoketi(ilkDeğer,SANİYE_değer,kod_noktası);}
int32_t javaAğınıAdreseBağla(int32_t dosya_tanıtıcısı,int32_t İnternet_adresi,int32_t bağlantı_noktası_numarası){
    if(İnternet_adresi==0x7f000001)return çevrimAğınıBağla(dosya_tanıtıcısı,İnternet_adresi,bağlantı_noktası_numarası);
    if(İnternet_adresi!=0&&İnternet_adresi!=ağDurumunuOku(0,0))return -99;
    int dönenDeğer=çevrimAğınıBağla(dosya_tanıtıcısı,0,bağlantı_noktası_numarası);if(dönenDeğer<0)return dönenDeğer;
    int öğe_BAĞ_DEĞ_SAY=yapıştırmak_SMS(dosya_tanıtıcısı,2);if(öğe_BAĞ_DEĞ_SAY<0)return öğe_BAĞ_DEĞ_SAY;dönenDeğer=NET_BIND(öğe_BAĞ_DEĞ_SAY,ağDurumunuOku(0,0),çevrimAğıPortu(dosya_tanıtıcısı));if(!dönenDeğer)sınır_ADRES[dosya_tanıtıcısı-32]=İnternet_adresi;return dönenDeğer;
}
int32_t javaAğınaGönder(int32_t dosya_tanıtıcısı,int32_t İnternet_adresi,int32_t bağlantı_noktası_numarası,int32_t Boyut){
    if(İnternet_adresi==0x7f000001)return çevrimAğınaGönder(dosya_tanıtıcısı,İnternet_adresi,bağlantı_noktası_numarası,Boyut);
    if(Boyut<0||Boyut>512)return -90;if(bağlantı_noktası_numarası<1||bağlantı_noktası_numarası>65535)return -22;
    if(çevrimAğıPortu(dosya_tanıtıcısı)<0)return -9;
    if(çevrimAğıAdresi(dosya_tanıtıcısı)==0x7f000001)return -101;
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0){int dönenDeğer=0;if(çevrimAğıPortu(dosya_tanıtıcısı)==0)dönenDeğer=çevrimAğınıBağla(dosya_tanıtıcısı,0,0);if(dönenDeğer<0)return dönenDeğer;öğe_BAĞ_DEĞ_SAY=yapıştırmak_SMS(dosya_tanıtıcısı,2);if(öğe_BAĞ_DEĞ_SAY<0)return öğe_BAĞ_DEĞ_SAY;dönenDeğer=NET_BIND(öğe_BAĞ_DEĞ_SAY,ağDurumunuOku(0,0),çevrimAğıPortu(dosya_tanıtıcısı));if(dönenDeğer<0)return dönenDeğer;}
    unsigned char veri[512];for(int sıraDizini=0;sıraDizini<Boyut;sıraDizini++)veri[sıraDizini]=javaAğındanOku(sıraDizini);return göndermek_veri_birimi(öğe_BAĞ_DEĞ_SAY,veri,Boyut,İnternet_adresi,bağlantı_noktası_numarası);
}
int32_t javaAğındanAl(int32_t dosya_tanıtıcısı,int32_t Boyut){
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0)return çevrimAğındanAl(dosya_tanıtıcısı,Boyut);if(Boyut<0||Boyut>512)return -22;
    int yerel=çevrimAğındanAl(dosya_tanıtıcısı,Boyut);if(yerel!=-11){UDP_dış_eş[dosya_tanıtıcısı-32]=0;return yerel;}
    unsigned char veri[512];int dönenDeğer=almak_veri_birimi(öğe_BAĞ_DEĞ_SAY,veri,Boyut);if(dönenDeğer>=0)UDP_dış_eş[dosya_tanıtıcısı-32]=1;for(int sıraDizini=0;sıraDizini<dönenDeğer;sıraDizini++)javaAğınaYaz(sıraDizini,veri[sıraDizini]);return dönenDeğer;
}
int32_t javaAğPortu(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);return öğe_BAĞ_DEĞ_SAY<0?çevrimAğıPortu(dosya_tanıtıcısı):(int32_t)ağ_bağlantı_noktası_numarası(öğe_BAĞ_DEĞ_SAY);}
int32_t javaAğAdresi(int32_t dosya_tanıtıcısı){return dışNumara(dosya_tanıtıcısı)<0?çevrimAğıAdresi(dosya_tanıtıcısı):sınır_ADRES[dosya_tanıtıcısı-32];}
int32_t javaAğıEşi(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);return öğe_BAĞ_DEĞ_SAY<0||!UDP_dış_eş[dosya_tanıtıcısı-32]?çevrimAğıEşi(dosya_tanıtıcısı):(int32_t)eş_bağlantı_noktası_numarası(öğe_BAĞ_DEĞ_SAY);}
int32_t javaUzakAğUcu(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);return öğe_BAĞ_DEĞ_SAY<0||!UDP_dış_eş[dosya_tanıtıcısı-32]?0x7f000001:(int32_t)NET_eş_ADRES(öğe_BAĞ_DEĞ_SAY);}
int32_t javaAğınıKapat(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY>=0){Kapat_ağ(öğe_BAĞ_DEĞ_SAY);dış[dosya_tanıtıcısı-32]=0;}if(dosya_tanıtıcısı>=32&&dosya_tanıtıcısı<40)UDP_dış_eş[dosya_tanıtıcısı-32]=sınır_ADRES[dosya_tanıtıcısı-32]=0;return çevrimAğınıKapat(dosya_tanıtıcısı);}
int32_t javaAkışıOluştur(void){return çevrimAkışıOluştur();}
int32_t javaAkışınıAdreseBağla(int32_t dosya_tanıtıcısı,int32_t İnternet_adresi,int32_t bağlantı_noktası_numarası){
    if(İnternet_adresi==0||İnternet_adresi==0x7f000001){int dönenDeğer=çevrimAkışınıAdreseBağla(dosya_tanıtıcısı,İnternet_adresi,bağlantı_noktası_numarası);if(!dönenDeğer)herhangiBirAdres[dosya_tanıtıcısı-32]=İnternet_adresi==0;return dönenDeğer;}
    if(İnternet_adresi!=ağDurumunuOku(0,0))return -99;int dönenDeğer=çevrimAkışınıAdreseBağla(dosya_tanıtıcısı,0,bağlantı_noktası_numarası);if(dönenDeğer<0)return dönenDeğer;
    int öğe_BAĞ_DEĞ_SAY=yapıştırmak_SMS(dosya_tanıtıcısı,1);return öğe_BAĞ_DEĞ_SAY<0?öğe_BAĞ_DEĞ_SAY:NET_BIND(öğe_BAĞ_DEĞ_SAY,İnternet_adresi,çevrimAkışıPortu(dosya_tanıtıcısı));
}
int32_t javaAkışınıDinle(int32_t dosya_tanıtıcısı,int32_t Kapsam){
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0){int dönenDeğer=çevrimAkışınıDinle(dosya_tanıtıcısı,Kapsam);if(dönenDeğer<0||!herhangiBirAdres[dosya_tanıtıcısı-32])return dönenDeğer;
        öğe_BAĞ_DEĞ_SAY=yapıştırmak_SMS(dosya_tanıtıcısı,1);if(öğe_BAĞ_DEĞ_SAY<0)return öğe_BAĞ_DEĞ_SAY;dönenDeğer=NET_BIND(öğe_BAĞ_DEĞ_SAY,ağDurumunuOku(0,0),çevrimAkışıPortu(dosya_tanıtıcısı));if(dönenDeğer<0)return dönenDeğer;çiftDinleyici[dosya_tanıtıcısı-32]=1;
    }return Kapsam<1?-22:NET_dinlemek(öğe_BAĞ_DEĞ_SAY);
}
int32_t javaAkışınaBağlan(int32_t dosya_tanıtıcısı,int32_t İnternet_adresi,int32_t bağlantı_noktası_numarası){
    if(İnternet_adresi==0x7f000001 && dışNumara(dosya_tanıtıcısı)<0)return çevrimAkışınaBağlan(dosya_tanıtıcısı,İnternet_adresi,bağlantı_noktası_numarası);
    if(çevrimAkışıPortu(dosya_tanıtıcısı)<0)return -9;int öğe_BAĞ_DEĞ_SAY=yapıştırmak_SMS(dosya_tanıtıcısı,1);return öğe_BAĞ_DEĞ_SAY<0?öğe_BAĞ_DEĞ_SAY:NET_bağla(öğe_BAĞ_DEĞ_SAY,İnternet_adresi,bağlantı_noktası_numarası);
}
int32_t javaAkışınıKabulEt(int32_t dosya_tanıtıcısı){
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0)return çevrimAkışınıKabulEt(dosya_tanıtıcısı);
    if(çiftDinleyici[dosya_tanıtıcısı-32]){int yerel=çevrimAkışınıKabulEt(dosya_tanıtıcısı);if(yerel!=-11)return yerel;}
    int eş_değer=NET_kabul_etmek(öğe_BAĞ_DEĞ_SAY);if(eş_değer<0)return eş_değer;
    int hedef=çevrimAkışıOluştur();if(hedef<0){Kapat_ağ(eş_değer);return hedef;}dış[hedef-32]=eş_değer+1;return hedef;
}
int32_t javaAkışınıOku(int32_t dosya_tanıtıcısı,int32_t Boyut){
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0)return çevrimAkışınıOku(dosya_tanıtıcısı,Boyut);if(Boyut<0||Boyut>512)return -22;
    unsigned char veri[512];int dönenDeğer=ağdanOku(öğe_BAĞ_DEĞ_SAY,veri,Boyut);for(int sıraDizini=0;sıraDizini<dönenDeğer;sıraDizini++)javaAğınaYaz(sıraDizini,veri[sıraDizini]);return dönenDeğer;
}
int32_t javaAkışınaYaz(int32_t dosya_tanıtıcısı,int32_t Boyut){
    int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0)return çevrimAkışınaYaz(dosya_tanıtıcısı,Boyut);if(Boyut<0||Boyut>512)return -22;
    unsigned char veri[512];for(int sıraDizini=0;sıraDizini<Boyut;sıraDizini++)veri[sıraDizini]=javaAğındanOku(sıraDizini);return NET_yazma(öğe_BAĞ_DEĞ_SAY,veri,Boyut);
}
int32_t javaAkışıPortu(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);return öğe_BAĞ_DEĞ_SAY<0?çevrimAkışıPortu(dosya_tanıtıcısı):(int32_t)ağ_bağlantı_noktası_numarası(öğe_BAĞ_DEĞ_SAY);}
int32_t javaAkışıEşi(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);return öğe_BAĞ_DEĞ_SAY<0?çevrimAkışıEşi(dosya_tanıtıcısı):(int32_t)eş_bağlantı_noktası_numarası(öğe_BAĞ_DEĞ_SAY);}
int32_t javaAkışıAdresi(int32_t dosya_tanıtıcısı){return dışNumara(dosya_tanıtıcısı)<0?0x7f000001:çiftDinleyici[dosya_tanıtıcısı-32]?0:ağDurumunuOku(0,0);}
int32_t javaAkışınıKapat(int32_t dosya_tanıtıcısı){int öğe_BAĞ_DEĞ_SAY=dışNumara(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY>=0){Kapat_ağ(öğe_BAĞ_DEĞ_SAY);dış[dosya_tanıtıcısı-32]=0;}if(dosya_tanıtıcısı>=40&&dosya_tanıtıcısı<56)herhangiBirAdres[dosya_tanıtıcısı-32]=çiftDinleyici[dosya_tanıtıcısı-32]=0;return çevrimAkışınıKapat(dosya_tanıtıcısı);}

extern __typeof__(javaAğınıKapat) jnet_close __attribute__((alias("javaAğınıKapat")));
extern __typeof__(javaAğSoketi) jnet_socket __attribute__((alias("javaAğSoketi")));
extern __typeof__(javaAğınıAdreseBağla) jnet_bind __attribute__((alias("javaAğınıAdreseBağla")));
extern __typeof__(javaAğındanAl) jnet_recv __attribute__((alias("javaAğındanAl")));
extern __typeof__(javaAğınaGönder) jnet_send __attribute__((alias("javaAğınaGönder")));
extern __typeof__(javaAğıEşi) jnet_peer __attribute__((alias("javaAğıEşi")));
extern __typeof__(javaUzakAğUcu) jnet_remote __attribute__((alias("javaUzakAğUcu")));
extern __typeof__(javaAğPortu) jnet_port __attribute__((alias("javaAğPortu")));
extern __typeof__(javaAğAdresi) jnet_address __attribute__((alias("javaAğAdresi")));
extern __typeof__(javaAkışınıKapat) jstream_close __attribute__((alias("javaAkışınıKapat")));
extern __typeof__(javaAkışınıDinle) jstream_listen __attribute__((alias("javaAkışınıDinle")));
extern __typeof__(javaAkışıOluştur) jstream_create __attribute__((alias("javaAkışıOluştur")));
extern __typeof__(javaAkışınıAdreseBağla) jstream_bind __attribute__((alias("javaAkışınıAdreseBağla")));
extern __typeof__(javaAkışıEşi) jstream_peer __attribute__((alias("javaAkışıEşi")));
extern __typeof__(javaAkışınaYaz) jstream_write __attribute__((alias("javaAkışınaYaz")));
extern __typeof__(javaAkışınaBağlan) jstream_connect __attribute__((alias("javaAkışınaBağlan")));
extern __typeof__(javaAkışınıKabulEt) jstream_accept __attribute__((alias("javaAkışınıKabulEt")));
extern __typeof__(javaAkışınıOku) jstream_read __attribute__((alias("javaAkışınıOku")));
extern __typeof__(javaAkışıPortu) jstream_port __attribute__((alias("javaAkışıPortu")));
extern __typeof__(javaAkışıAdresi) jstream_address __attribute__((alias("javaAkışıAdresi")));
