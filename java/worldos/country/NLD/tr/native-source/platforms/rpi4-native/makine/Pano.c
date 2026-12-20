#include "../adlandırma/makineBağlantıAdları.h"
#include "ekranBilgisi.h"
#include <stdint.h>
#include <stddef.h>
#include "kullanıcı_alanı.h"
#include "../ağ_Yığın/ağ_Yığın.h"
typedef uintptr_t makine_Word;
#define makine_yazmaç(ilkDeğer) (*(volatile uint32_t *)(uintptr_t)(ilkDeğer))
#define seriAygıt 0xfe201000u
#define genelAmaçlıGirdiÇıktı 0xfe200000u
#define posta_kutusu_ADRES 0xfe00b880u
static inline void bellekEngeli(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t Saat_BAĞ_DEĞ_SAY(void) { uint64_t geçiciVeri; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(geçiciVeri)); return geçiciVeri; }
static uint64_t SIKLIK;
static volatile uint32_t posta_kutusu_veri[64] __attribute__((aligned(16)));
static unsigned ekranHazır;
static uint32_t kibibaytCinsindenARMBelleği;

void *bellekBaytlarınıDoldur(void *hedefAdres, int dolguDeğeri, size_t baytSayısı) {
    for (size_t baytDizini = 0; baytDizini < baytSayısı; ++baytDizini) {
        ((unsigned char *)hedefAdres)[baytDizini] = (unsigned char)dolguDeğeri;
    }
    return hedefAdres;
}
void *bellekBaytlarınıKopyala(void *hedefAdres, const void *kaynakAdres, size_t baytSayısı) {
    for (size_t baytDizini = 0; baytDizini < baytSayısı; ++baytDizini) {
        ((unsigned char *)hedefAdres)[baytDizini] = ((const unsigned char *)kaynakAdres)[baytDizini];
    }
    return hedefAdres;
}

static int posta_kutusu(void) {
    uint32_t istek = (uint32_t)(uintptr_t)posta_kutusu_veri | 8;
    uint64_t çalıştır = Saat_BAĞ_DEĞ_SAY();
    bellekEngeli();
    while (makine_yazmaç(posta_kutusu_ADRES + 0x38) & 0x80000000u)
        if (Saat_BAĞ_DEĞ_SAY() - çalıştır > SIKLIK) return 0;
    makine_yazmaç(posta_kutusu_ADRES + 0x20) = istek;
    for (;;) {
        if (!(makine_yazmaç(posta_kutusu_ADRES + 0x18) & 0x40000000u)) {
            uint32_t yanıt = makine_yazmaç(posta_kutusu_ADRES);
            if (yanıt == istek) { bellekEngeli(); return posta_kutusu_veri[1] == 0x80000000u; }
        }
        if (Saat_BAĞ_DEĞ_SAY() - çalıştır > SIKLIK) return 0;
    }
}

extern int32_t javaKabukÇıktısı(int32_t, int32_t), javaKabukGirdisi(void);
extern void Terminal_bayt(unsigned);
extern int Terminal_Beklemede(void);
extern void Terminal_işaretçi(unsigned,int,int),uçbirimKısayolu(unsigned);
extern void Terminal_artış_mod(unsigned);
#include "../uzak_değer/uzak_değer.h"
static int Akışlar;
static unsigned uartÖncekiDeğer;
makine_Word Pano_Akışlar(makine_Word kullanılmışMı) { Akışlar=kullanılmışMı!=0; return 0; }
makine_Word Pano_Kanal(makine_Word Kanal, makine_Word kod_noktası) {
    if(Akışlar && javaKabukÇıktısı((int32_t)Kanal,(int32_t)(kod_noktası&255))) return 0;
    Terminal_bayt(kod_noktası&255);
    uzak_çıktı(kod_noktası&255);
    if ((kod_noktası&255)==10 && uartÖncekiDeğer!=13) {
        while (makine_yazmaç(seriAygıt + 0x18) & 0x20) __asm__ volatile("yield");
        makine_yazmaç(seriAygıt)=13;
    }
    uartÖncekiDeğer=kod_noktası&255;
    while (makine_yazmaç(seriAygıt + 0x18) & 0x20) __asm__ volatile("yield");
    makine_yazmaç(seriAygıt) = (uint32_t)kod_noktası & 255;
    return 0;
}
makine_Word kartKarakterYaz(makine_Word kod_noktası) { return Pano_Kanal(1,kod_noktası); }
makine_Word kartHamKarakterOku(void) {
    int uzak_karakter=uzak_artış();if(uzak_karakter>=0)return uzak_karakter;
    if (makine_yazmaç(seriAygıt + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t değer = makine_yazmaç(seriAygıt);
    if (değer & 0xf00) { makine_yazmaç(seriAygıt + 4) = 0; return (uint32_t)-1; }
    return değer & 255;
}
makine_Word kartKarakterOku(void) {
    ağıİncele();
    static unsigned gelenPaket,kullanılanKapasite; static unsigned char paket_veri[6];
    if(Terminal_Beklemede())return (uint32_t)-4096;
    if(Akışlar){int32_t kod_noktası=javaKabukGirdisi();if(kod_noktası!=-3)return (uint32_t)kod_noktası;}
    for(;;){
        int kod_noktası=(int32_t)kartHamKarakterOku();if(kod_noktası<0)return (uint32_t)kod_noktası;
        if(!gelenPaket){if(kod_noktası!=30)return kod_noktası;gelenPaket=1;kullanılanKapasite=0;continue;}
        paket_veri[kullanılanKapasite++]=kod_noktası;if(kullanılanKapasite<6)continue;gelenPaket=0;
        if(paket_veri[0]==1)Terminal_işaretçi(paket_veri[1],paket_veri[2]+paket_veri[3]*256,paket_veri[4]+paket_veri[5]*256);
        if(paket_veri[0]==2)uçbirimKısayolu(paket_veri[1]);
        if(paket_veri[0]==3)Terminal_artış_mod(paket_veri[1]);
        if(Terminal_Beklemede())return (uint32_t)-4096;
    }
}
makine_Word kartMilisaniyesi(void) { return (uint32_t)(Saat_BAĞ_DEĞ_SAY() / (SIKLIK / 1000)); }
makine_Word kartİstisnaDüzeyi(void) { uint64_t geçiciVeri; __asm__ volatile("mrs %0, CurrentEL" : "=r"(geçiciVeri)); return geçiciVeri >> 2; }
static void uartDizgesiYaz(const char *dize_veri) { while (*dize_veri) kartKarakterYaz((unsigned char)*dize_veri++); }
static void uartOnaltılıkYaz(makine_Word öğe_BAĞ_DEĞ_SAY) { const char *onaltılıkRakamlar = "0123456789abcdef"; for (int dize_veri = 60; dize_veri >= 0; dize_veri -= 4) kartKarakterYaz(onaltılıkRakamlar[(öğe_BAĞ_DEĞ_SAY >> dize_veri) & 15]); }
makine_Word Pano_Dur(makine_Word Durum_değer) {
    uartDizgesiYaz("\r\nHALTED "); uartOnaltılıkYaz(Durum_değer); uartDizgesiYaz("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void çekirdekPaniği(const char *sebep) __attribute__((noreturn));
void çekirdekPaniği(const char *sebep) { uartDizgesiYaz("\r\nPANIC: "); uartDizgesiYaz(sebep); Pano_Dur(1); __builtin_unreachable(); }
void Pano_özel_durum(makine_Word özel_durum_Durum, makine_Word komut_konum, makine_Word geçersiz_ADRES) {
    uartDizgesiYaz("\r\nEXCEPTION ESR="); uartOnaltılıkYaz(özel_durum_Durum);
    uartDizgesiYaz(" PC="); uartOnaltılıkYaz(komut_konum); uartDizgesiYaz(" FAR="); uartOnaltılıkYaz(geçersiz_ADRES);
    Pano_Dur(2);
}
int kartFizikselDonanımı(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    posta_kutusu_veri[0]=32;posta_kutusu_veri[1]=0;posta_kutusu_veri[2]=0x10004;posta_kutusu_veri[3]=8;posta_kutusu_veri[4]=0;
    posta_kutusu_veri[5]=posta_kutusu_veri[6]=posta_kutusu_veri[7]=0;
    return posta_kutusu()&&posta_kutusu_veri[4]==0x80000008u&&(posta_kutusu_veri[5]||posta_kutusu_veri[6]);
}
int Pano_mutlak_adres(unsigned char *ADRES) {
    posta_kutusu_veri[0]=32;posta_kutusu_veri[1]=0;posta_kutusu_veri[2]=0x10003;posta_kutusu_veri[3]=8;posta_kutusu_veri[4]=0;
    posta_kutusu_veri[5]=posta_kutusu_veri[6]=posta_kutusu_veri[7]=0;
    if(!posta_kutusu()||(posta_kutusu_veri[4]&0x80000000u)==0||(posta_kutusu_veri[4]&0xffff)!=6)return 0;
    const unsigned char *veri=(const unsigned char*)&posta_kutusu_veri[5];unsigned SUM_değer=0;
    for(unsigned sıraDizini=0;sıraDizini<6;sıraDizini++){ADRES[sıraDizini]=veri[sıraDizini];SUM_değer|=veri[sıraDizini];}return SUM_değer&&!(ADRES[0]&1);
}
void kartıBaşlat(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(SIKLIK));
    makine_yazmaç(seriAygıt + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    makine_yazmaç(genelAmaçlıGirdiÇıktı + 4) = (makine_yazmaç(genelAmaçlıGirdiÇıktı + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    makine_yazmaç(genelAmaçlıGirdiÇıktı + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. hata_değer 시 config.txt의 48MHz를 사용한다.
    posta_kutusu_veri[0] = 36; posta_kutusu_veri[1] = 0; posta_kutusu_veri[2] = 0x38002; posta_kutusu_veri[3] = 12;
    posta_kutusu_veri[4] = 0; posta_kutusu_veri[5] = 2; posta_kutusu_veri[6] = 48000000; posta_kutusu_veri[7] = 0; posta_kutusu_veri[8] = 0;
    int Saat_iyi_durumda = posta_kutusu();
    uint32_t hız = Saat_iyi_durumda && posta_kutusu_veri[6] >= 1843200 ? posta_kutusu_veri[6] : 48000000;
    posta_kutusu_veri[0]=32; posta_kutusu_veri[1]=0; posta_kutusu_veri[2]=0x10005; posta_kutusu_veri[3]=8; posta_kutusu_veri[4]=0;
    posta_kutusu_veri[5]=posta_kutusu_veri[6]=posta_kutusu_veri[7]=0;
    if (posta_kutusu() && posta_kutusu_veri[4]==0x80000008u) kibibaytCinsindenARMBelleği=posta_kutusu_veri[6]/1024;
    uint32_t altmışDörtBitBölen = (uint32_t)(((uint64_t)hız * 4 + 57600) / 115200);
    makine_yazmaç(seriAygıt + 0x44) = 0x7ff;
    makine_yazmaç(seriAygıt + 0x24) = altmışDörtBitBölen / 64;
    makine_yazmaç(seriAygıt + 0x28) = altmışDörtBitBölen % 64;
    makine_yazmaç(seriAygıt + 0x2c) = (3u << 5) | (1u << 4);
    makine_yazmaç(seriAygıt + 0x38) = 0;
    makine_yazmaç(seriAygıt + 0x30) = 0x301;
    bellekEngeli();
    uartDizgesiYaz("JKOROS AARCH64 BARE METAL\r\n");
    kullanıcıSisteminiBaşlat();
    Hazırlan_ağ();
}
makine_Word Pano_FTP(makine_Word Eylem) { return (uint32_t)dosya_aktarımı_denetim((int)Eylem); }
makine_Word Pano_ağ_Durum(makine_Word girdi_değer, makine_Word Dizin) { return ağDurumunuOku(girdi_değer, Dizin); }
makine_Word Pano_ağ_Ayarlar(makine_Word Eylem, makine_Word ADRES, makine_Word maske_değer, makine_Word ağ_geçidi_değer) { return (uint32_t)yapılandırmak_ağ(Eylem, ADRES, maske_değer, ağ_geçidi_değer); }
makine_Word Pano_göndermek_cevap(makine_Word ADRES, makine_Word düzen_değer) { return (uint32_t)Start_cevap_test(ADRES, düzen_değer); }
makine_Word kartYanıtOku(makine_Word girdi_değer) { return (uint32_t)yanıtOkumayıSına(girdi_değer); }
makine_Word kartGücünüKapat(void) {
    dosya_aktarımı_denetim(0);
    for (unsigned Dizin=0; Dizin<32; Dizin++) Kapat_ağ(Dizin);
    for (unsigned Dizin=0; Dizin<4; Dizin++) Pano_kullanıcı_kontrolü(32+Dizin);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    uartDizgesiYaz("\r\nPOWER OFF\r\n");
    while (makine_yazmaç(seriAygıt+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    makine_yazmaç(0xfe100020ul)=0x5a000000u | (makine_yazmaç(0xfe100020ul)&~0xfffu) | 0x555;
    makine_yazmaç(0xfe100024ul)=0x5a000000u | 10;
    makine_yazmaç(0xfe10001cul)=0x5a000000u | (makine_yazmaç(0xfe10001cul)&~0x30u) | 0x20;
    bellekEngeli();
    for (;;) __asm__ volatile("wfe");
}

makine_Word kartEkranArabelleği(void) {
    if (ekranHazır) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 geçerli_öğe 크기를 읽는다. */
    const uint32_t sorgu_değer[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t istenenGenişlik = 640, istenenYükseklik = 480;
    for (size_t sıraDizini = 0; sıraDizini < sizeof(sorgu_değer)/4; sıraDizini++) posta_kutusu_veri[sıraDizini] = sorgu_değer[sıraDizini];
    if (posta_kutusu() && posta_kutusu_veri[4] == 0x80000008u &&
        posta_kutusu_veri[5] >= 640 && posta_kutusu_veri[5] <= 1920 &&
        posta_kutusu_veri[6] >= 480 && posta_kutusu_veri[6] <= 1080) {
        istenenGenişlik = posta_kutusu_veri[5]; istenenYükseklik = posta_kutusu_veri[6];
    }
    const uint32_t istek[] = {
        35 * 4, 0,
        0x48003, 8, 0, istenenGenişlik, istenenYükseklik,
        0x48004, 8, 0, istenenGenişlik, istenenYükseklik,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t sıraDizini = 0; sıraDizini < sizeof(istek)/4; sıraDizini++) posta_kutusu_veri[sıraDizini] = istek[sıraDizini];
    // tepeDeğeri 메시지의 fiili_veri 길이를 kullanmak_değer: 태그 Ekleme_girdi 시 süre_değer 불일치를 방지한다.
    posta_kutusu_veri[0] = sizeof(istek);
    if (!posta_kutusu()) return 0;
    const unsigned yanıtDizisi[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned cevap_süre[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned sıraDizini = 0; sıraDizini < sizeof(yanıtDizisi)/sizeof(yanıtDizisi[0]); sıraDizini++)
        if (posta_kutusu_veri[yanıtDizisi[sıraDizini]] != (0x80000000u | cevap_süre[sıraDizini])) return 0;
    uint32_t Arka_Plan_değer = posta_kutusu_veri[28] & 0x3fffffffu;
    uint32_t Boyut = posta_kutusu_veri[29];
    uint32_t alınanGenişlik = posta_kutusu_veri[5], alınanYükseklik = posta_kutusu_veri[6], GETİRİ_satır_aralığı = posta_kutusu_veri[33];
    if (posta_kutusu_veri[15] != 32 || posta_kutusu_veri[19] != 1 ||
        alınanGenişlik < 640 || alınanGenişlik > 1920 || alınanYükseklik < 480 || alınanYükseklik > 1080 ||
        posta_kutusu_veri[10] < alınanGenişlik || posta_kutusu_veri[11] < alınanYükseklik || posta_kutusu_veri[23] || posta_kutusu_veri[24] ||
        !Arka_Plan_değer || Arka_Plan_değer < 0x1000000 || (Arka_Plan_değer & 3) || GETİRİ_satır_aralığı < alınanGenişlik * 4 || (GETİRİ_satır_aralığı & 3) ||
        (uint64_t)GETİRİ_satır_aralığı * alınanYükseklik > Boyut || (uint64_t)Arka_Plan_değer + Boyut > 0x40000000u)
        return 0;
    Pano_Hazırlan_çizim((volatile uint32_t *)(uintptr_t)Arka_Plan_değer, alınanGenişlik, alınanYükseklik, GETİRİ_satır_aralığı);
    ekranHazır = 1;
    return 1;
}

// 단일 코어의 협력식 yazışma_değer. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t kaydedildi[13]; } Bağlam;
static Bağlam bağlamlar[3];
static unsigned char yığınlar[2][65536] __attribute__((aligned(16)));
static int bilgi_teknolojisi_Koşu[3] = {1, 0, 0};
static int geçerli_Görev;
extern void bağlam_değiştirme(Bağlam *, Bağlam *);
extern void javaGörevi(int32_t);
makine_Word Pano_ÖDEME(void) {
    ağıİncele();
    int Önceki_öğe = geçerli_Görev, Sonraki_öğe = (Önceki_öğe + 1) % 3;
    while (Sonraki_öğe != Önceki_öğe && !bilgi_teknolojisi_Koşu[Sonraki_öğe]) Sonraki_öğe = (Sonraki_öğe + 1) % 3;
    if (Sonraki_öğe != Önceki_öğe) {
        for (unsigned sıraDizini = 0; sıraDizini < 2; sıraDizini++)
            if (bilgi_teknolojisi_Koşu[sıraDizini + 1] && *(uint64_t *)yığınlar[sıraDizini] != 0x6b6f726f7373746bull)
                çekirdekPaniği("task stack guard");
        geçerli_Görev = Sonraki_öğe;
        bağlam_değiştirme(&bağlamlar[Önceki_öğe], &bağlamlar[Sonraki_öğe]);
    }
    return 0;
}
static void Görev_IPL(void) {
    javaGörevi(geçerli_Görev);
    bilgi_teknolojisi_Koşu[geçerli_Görev] = 0;
    Pano_ÖDEME();
    çekirdekPaniği("finished task resumed");
}
makine_Word Pano_Görev_açmak(makine_Word tanımlayıcı_değer) {
    if (tanımlayıcı_değer < 1 || tanımlayıcı_değer > 2 || bilgi_teknolojisi_Koşu[tanımlayıcı_değer]) return (uint32_t)-1;
    bellekBaytlarınıDoldur(&bağlamlar[tanımlayıcı_değer], 0, sizeof(Bağlam));
    *(uint64_t *)yığınlar[tanımlayıcı_değer - 1] = 0x6b6f726f7373746bull;
    bağlamlar[tanımlayıcı_değer].kaydedildi[11] = (uintptr_t)Görev_IPL;
    bağlamlar[tanımlayıcı_değer].kaydedildi[12] = (uintptr_t)(yığınlar[tanımlayıcı_değer - 1] + sizeof(yığınlar[0]));
    bilgi_teknolojisi_Koşu[tanımlayıcı_değer] = 1;
    return 0;
}
makine_Word Pano_Görev_Durum(makine_Word tanımlayıcı_değer) { return tanımlayıcı_değer < 3 ? bilgi_teknolojisi_Koşu[tanımlayıcı_değer] : (uint32_t)-1; }
extern makine_Word AOT_Bellek_ARA(makine_Word);
extern uint32_t kullanıcıDurumunuOku(unsigned, unsigned);
extern unsigned char YığınTepesi[];
makine_Word Pano_sorgu_Sistem(makine_Word girdi_değer, makine_Word Dizin) {
    if (girdi_değer==0) return kibibaytCinsindenARMBelleği;
    if (girdi_değer==1) return ((uintptr_t)YığınTepesi-0x80000+1023)/1024;
    if (girdi_değer==2 || girdi_değer==3) return AOT_Bellek_ARA(girdi_değer==3);
    if (girdi_değer==4) return ekranHazır ? (kartEkranGenişliği()*kartEkranYüksekliği()*4+1023)/1024 : 0;
    if (girdi_değer==5) return 80*1024; /* yürütmek_komut ADRES_bölge 16 MiB + 네 세션 değeriKoru ADRES_bölge. */
    if (girdi_değer>=20) return kullanıcıDurumunuOku(girdi_değer-20, Dizin);
    return 0;
}
int *pk_errno_location(void) { static int hatalar[3]; return &hatalar[geçerli_Görev]; }

extern __typeof__(Pano_Akışlar) board_streams __attribute__((alias("Pano_Akışlar")));
extern __typeof__(Pano_Dur) board_stop __attribute__((alias("Pano_Dur")));
extern __typeof__(Pano_FTP) board_ftp __attribute__((alias("Pano_FTP")));
extern __typeof__(Pano_Görev_Durum) board_task_state __attribute__((alias("Pano_Görev_Durum")));
extern __typeof__(Pano_Görev_açmak) board_task_create __attribute__((alias("Pano_Görev_açmak")));
extern __typeof__(Pano_Kanal) board_channel __attribute__((alias("Pano_Kanal")));
extern __typeof__(Pano_ÖDEME) board_yield __attribute__((alias("Pano_ÖDEME")));
extern __typeof__(Pano_özel_durum) board_exception __attribute__((alias("Pano_özel_durum")));
extern __typeof__(kartKarakterYaz) board_putc __attribute__((alias("kartKarakterYaz")));
extern __typeof__(kartKarakterOku) board_getc __attribute__((alias("kartKarakterOku")));
extern __typeof__(kartMilisaniyesi) board_millis __attribute__((alias("kartMilisaniyesi")));
extern __typeof__(kartİstisnaDüzeyi) board_el __attribute__((alias("kartİstisnaDüzeyi")));
extern __typeof__(kartHamKarakterOku) board_raw_getc __attribute__((alias("kartHamKarakterOku")));
extern __typeof__(kartıBaşlat) board_init __attribute__((alias("kartıBaşlat")));
extern __typeof__(kartEkranArabelleği) board_framebuffer __attribute__((alias("kartEkranArabelleği")));
extern __typeof__(çekirdekPaniği) kernel_panic __attribute__((alias("çekirdekPaniği")));
extern __typeof__(bellekBaytlarınıDoldur) memset __attribute__((alias("bellekBaytlarınıDoldur")));
extern __typeof__(bellekBaytlarınıKopyala) memcpy __attribute__((alias("bellekBaytlarınıKopyala")));
