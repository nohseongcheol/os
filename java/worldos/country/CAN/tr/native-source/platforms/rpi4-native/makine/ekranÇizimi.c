/* fiili_veri ekran 메모리와 기존 C çağrıYap 규약만 연결한다. 합성 구현은 kaynakKod/EkranArabelleğiBirleştiricisi.java. */
#include "../adlandırma/makineBağlantıAdları.h"
#include "ekranBilgisi.h"
static volatile uint32_t *pikselListesi;
static unsigned ekranSatırındakiSözcükSayısı, ekranGenişliği, ekranYüksekliği;
extern void javaÇiziminiHazırla(int,int),javaÇiziminiBitir(void),javaDikdörtgenÇiz(int,int,int,int,int),javaÇizimİşaretçisi(int,int,int);
extern int javaÇizimGenişliği(void),javaÇizimYüksekliği(void),javaÇizimSayacıAlt(void),javaÇizimSayacıÜst(void);
extern int javaÇiziminiKırp(int,int,int,int),javaÇizimKırpmaDeğeri(int),javaÇiziminiBaşlat(int,int,int,int),javaÇizimPikseli(int,int,int);
uintptr_t kartEkranArabelleğiniOku(uintptr_t yatayKonum,uintptr_t Dikey_konum){
    return pikselListesi&&yatayKonum<ekranGenişliği&&Dikey_konum<ekranYüksekliği?pikselListesi[Dikey_konum*ekranSatırındakiSözcükSayısı+yatayKonum]:0;
}
void kartEkranArabelleğineYaz(uintptr_t yatayKonum,uintptr_t Dikey_konum,uintptr_t renk){
    if(pikselListesi&&yatayKonum<ekranGenişliği&&Dikey_konum<ekranYüksekliği)pikselListesi[Dikey_konum*ekranSatırındakiSözcükSayısı+yatayKonum]=(uint32_t)renk;
}
void Pano_Hazırlan_çizim(volatile uint32_t *veri,unsigned genişlikAralığı,unsigned süre_değer,unsigned satır_aralığı_değer){
    pikselListesi=veri;ekranGenişliği=genişlikAralığı;ekranYüksekliği=süre_değer;ekranSatırındakiSözcükSayısı=satır_aralığı_değer/4;javaÇiziminiHazırla((int)genişlikAralığı,(int)süre_değer);
}
uintptr_t kartEkranGenişliği(void){return (unsigned)javaÇizimGenişliği();}
uintptr_t kartEkranYüksekliği(void){return (unsigned)javaÇizimYüksekliği();}
uint64_t Pano_çizim_BAĞ_DEĞ_SAY(void){return ((uint64_t)(uint32_t)javaÇizimSayacıÜst()<<32)|(uint32_t)javaÇizimSayacıAlt();}
uint32_t kartEkranınıOku(unsigned yatayKonum,unsigned Dikey_konum){return (uint32_t)kartEkranArabelleğiniOku(yatayKonum,Dikey_konum);}
int kartÇizimSınırları(int *yatayKonum,int *Dikey_konum,int *genişlikAralığı,int *süre_değer){
    if(!javaÇiziminiKırp(*yatayKonum,*Dikey_konum,*genişlikAralığı,*süre_değer))return 0;
    *yatayKonum=javaÇizimKırpmaDeğeri(0);*Dikey_konum=javaÇizimKırpmaDeğeri(1);*genişlikAralığı=javaÇizimKırpmaDeğeri(2);*süre_değer=javaÇizimKırpmaDeğeri(3);return 1;
}
int Pano_Start_çizim(int yatayKonum,int Dikey_konum,int genişlikAralığı,int süre_değer){return javaÇiziminiBaşlat(yatayKonum,Dikey_konum,genişlikAralığı,süre_değer);}
void Pano_Son_çizim(void){javaÇiziminiBitir();}
uintptr_t Pano_piksel(uintptr_t yatayKonum,uintptr_t Dikey_konum,uintptr_t renk){return (unsigned)javaÇizimPikseli((int)yatayKonum,(int)Dikey_konum,(int)renk);}
void Pano_dikdörtgen_dolgu(int yatayKonum,int Dikey_konum,int genişlikAralığı,int süre_değer,uint32_t renk){javaDikdörtgenÇiz(yatayKonum,Dikey_konum,genişlikAralığı,süre_değer,(int)renk);}
void Pano_işaretçi(int yatayKonum,int Dikey_konum,unsigned şekil_değer){javaÇizimİşaretçisi(yatayKonum,Dikey_konum,(int)şekil_değer);}

extern __typeof__(Pano_piksel) board_pixel __attribute__((alias("Pano_piksel")));
extern __typeof__(kartEkranArabelleğineYaz) board_framebuffer_write __attribute__((alias("kartEkranArabelleğineYaz")));
extern __typeof__(kartEkranArabelleğiniOku) board_framebuffer_read __attribute__((alias("kartEkranArabelleğiniOku")));
