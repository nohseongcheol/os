#include "../adlandırma/makineBağlantıAdları.h"
#include "ekranBilgisi.h"
// EL0 yürütmek_komut makine katman_değer_e65604ef. dosya veri/정책은 기존 AOT Java 커널에 위임한다.
#include "kullanıcı_alanı.h"
#include "Dosya_ABI.h"
#include "ağ_ABI.h"
#include "../ağ_Yığın/ağ_Yığın.h"
extern int32_t javaUzakAğUcu(int32_t), javaAkışıAdresi(int32_t);
#define makine_yazmaç(ilkDeğer) (*(volatile uint32_t *)(uintptr_t)(ilkDeğer))
#define IRQ_dağıtımcı 0xff841000ul
#define IRQ_CPU_arabirim 0xff842000ul
#define sayfa_boyutu 4096ul
#define erişim_işaret (1ul << 10)
#define hayır_yürütmek_izin (1ul << 53)
#define kullanıcı_hayır_yürütmek (1ul << 54)
#define normal_Bellek ((1ul << 2) | (3ul << 8) | erişim_işaret)
#define çekirdek_sayfa (3ul | normal_Bellek | hayır_yürütmek_izin | kullanıcı_hayır_yürütmek)
#define kullanıcı_R_W (3ul | normal_Bellek | (1ul << 6) | hayır_yürütmek_izin | kullanıcı_hayır_yürütmek)
#define kullanıcı_salt_okunur (3ul | normal_Bellek | (3ul << 6) | hayır_yürütmek_izin | kullanıcı_hayır_yürütmek)
#define kullanıcıOkumaÇalıştırma (3ul | normal_Bellek | (3ul << 6) | hayır_yürütmek_izin)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t kartKarakterYaz(uintptr_t), kartKarakterOku(void), kartMilisaniyesi(void);
extern uintptr_t Pano_piksel(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t kartEkranArabelleği(void);
extern uintptr_t Pano_Terminal(uintptr_t);
extern int Terminal_Beklemede(void);
extern int32_t javaEtkileşimliKabuk(void);
extern int32_t javaYoluBaşlangıcı(int32_t), javaYoluBaytı(int32_t,int32_t);
extern int32_t javaDizinOluştur(void), javaDizinKaldır(void), javaGirdiTürü(void);
extern int ekranıÇağır(int,unsigned,int,int,int,int,int),ekranMetni(int,int,const uint32_t *,unsigned);
extern void ekranıBaşlat(int),ekranaBasma(int,unsigned);
extern int kullanıcı_özgeçmiş(kullanıcı_kare *,void *);
extern void kullanıcıKayanNoktaDurumunuSakla(void *);
extern int kullanıcı_girmek(uintptr_t giriş_noktası, uintptr_t yığın_belleği, uintptr_t iletilenDeğer);
extern void kullanıcı_İade(void);
extern void çekirdekPaniği(const char *) __attribute__((noreturn));
static uint64_t kök_ADRES[512] __attribute__((aligned(4096)));
static uint64_t orta[4][512] __attribute__((aligned(4096)));
static uint64_t sayfa_Liste[kullanıcı_sayfa_BAĞ_DEĞ_SAY] __attribute__((aligned(4096)));
static uint8_t izinler_Liste[kullanıcı_sayfa_BAĞ_DEĞ_SAY];
static int Aktif, dosya_listesi[16], linuxÇağrıArayüzü;
static unsigned soketUçNoktaları[24];
extern int32_t javaAğSoketi(int32_t, int32_t, int32_t), javaAğınıAdreseBağla(int32_t, int32_t, int32_t);
extern int32_t javaAğınaYaz(int32_t, int32_t), javaAğındanOku(int32_t), javaAğınaGönder(int32_t, int32_t, int32_t, int32_t);
extern int32_t javaAğındanAl(int32_t, int32_t), javaAğPortu(int32_t), javaAğAdresi(int32_t), javaAğıEşi(int32_t), javaAğınıKapat(int32_t);
extern int32_t javaAkışıOluştur(void),javaAkışınıAdreseBağla(int32_t,int32_t,int32_t),javaAkışınıDinle(int32_t,int32_t),javaAkışınaBağlan(int32_t,int32_t,int32_t),javaAkışınıKabulEt(int32_t),javaAkışınıOku(int32_t,int32_t),javaAkışınaYaz(int32_t,int32_t),javaAkışıPortu(int32_t),javaAkışıEşi(int32_t),javaAkışınıKapat(int32_t);
static int Kapat_yuva_uç_nokta(unsigned dosya_tanıtıcısı){return dosya_tanıtıcısı<40?javaAğınıKapat(dosya_tanıtıcısı):javaAkışınıKapat(dosya_tanıtıcısı);}
static uint64_t SIKLIK, son_tarih_saat;
static uintptr_t yığın_Bitiş;
// çekirdek_değer 셸이 준비한 UTF-8 bağımsız_değişkenler. EL0에는 örnek_değer 호출만 제공한다.
static unsigned iletilenArgümanSayısı, iletilenArgümanUzunluğu[8];
static unsigned char iletilenArgüman[8][256];
typedef struct {
    int duraklatılmış_Durum,devralmak,linuxÇağrıArayüzü,dosya_listesi[16]; unsigned soketUçNoktaları[24],argümanAdedi,argümanUzunluğu[8];
    unsigned char bağımsız_değişken_DİZİ[8][256],izinler_Liste[kullanıcı_sayfa_BAĞ_DEĞ_SAY];
    uintptr_t dinamik_bellek; kullanıcı_kare yürütme_kare;
    unsigned char kayan_nokta_Durum[528] __attribute__((aligned(16)));
} saklananSüreç;
static saklananSüreç kaydedildi[4];
static int sahip_nesne,devralmak;
static uint32_t kullanıcı_numarası[4], kullanıcı_Start_saat[4], kullanıcınınBirikimliSüresi[4], kullanıcı_yürütme_saat[4], Sonraki_kullanıcı_numarası=10;
static unsigned char kullanıcı_komut_ad[4][288];
uint32_t kullanıcıDurumunuOku(unsigned girdi_değer, unsigned Dizin) {
    unsigned konum_dizini=Dizin&3;
    int Durum_değer=(Aktif && sahip_nesne==(int)konum_dizini) ? 1 : kaydedildi[konum_dizini].duraklatılmış_Durum ? 2 : 0;
    if (girdi_değer==0) return Durum_değer;
    if (!Durum_değer) return 0;
    if (girdi_değer==1) return kullanıcı_numarası[konum_dizini];
    if (girdi_değer==2) {
        unsigned char *sayfaListesi=Durum_değer==1?izinler_Liste:kaydedildi[konum_dizini].izinler_Liste;
        unsigned sayfa_BAĞ_DEĞ_SAY=0; for (unsigned sıraDizini=0; sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY; sıraDizini++) if(sayfaListesi[sıraDizini]) sayfa_BAĞ_DEĞ_SAY++;
        return sayfa_BAĞ_DEĞ_SAY*4;
    }
    if (girdi_değer==3) return (uint32_t)kartMilisaniyesi()-kullanıcı_Start_saat[konum_dizini];
    if (girdi_değer==4) return kullanıcınınBirikimliSüresi[konum_dizini]+(Durum_değer==1?(uint32_t)kartMilisaniyesi()-kullanıcı_yürütme_saat[konum_dizini]:0);
    if (girdi_değer==5) return Dizin/4<sizeof(kullanıcı_komut_ad[0])?kullanıcı_komut_ad[konum_dizini][Dizin/4]:0;
    return 0;
}
uintptr_t kartArgümanBaşlangıcı(uintptr_t girdi_BAĞ_DEĞ_SAY) {
    if (Aktif || girdi_BAĞ_DEĞ_SAY > 8) return (uint32_t)-22;
    iletilenArgümanSayısı = girdi_BAĞ_DEĞ_SAY;
    memset(iletilenArgümanUzunluğu, 0, sizeof(iletilenArgümanUzunluğu));
    memset(iletilenArgüman, 0, sizeof(iletilenArgüman));
    return 0;
}
uintptr_t kartArgümanBaytı(uintptr_t ARA_Dizin, uintptr_t geçerli_konum, uintptr_t bayt_veri) {
    if (Aktif || ARA_Dizin >= iletilenArgümanSayısı || geçerli_konum >= 255 || geçerli_konum != iletilenArgümanUzunluğu[ARA_Dizin] || !bayt_veri || bayt_veri > 255)
        return (uint32_t)-22;
    iletilenArgüman[ARA_Dizin][geçerli_konum] = bayt_veri;
    iletilenArgümanUzunluğu[ARA_Dizin] = geçerli_konum + 1;
    return 0;
}
static void tablolarıEşitle(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t Saat_değer(void) { uint64_t geçiciVeri; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(geçiciVeri)); return geçiciVeri; }
static void Dur_ZAMANAŞIMI(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    makine_yazmaç(IRQ_dağıtımcı + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void Start_ZAMANAŞIMI(void) {
    uint64_t Aralıklar = SIKLIK * 2, açmak = 1;
    son_tarih_saat = Saat_değer() + Aralıklar;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(Aralıklar), "r"(açmak) : "memory");
}
void kullanıcıSisteminiBaşlat(void) {
    for (unsigned veri_bloğu = 0; veri_bloğu < 4; veri_bloğu++) {
        kök_ADRES[veri_bloğu] = (uintptr_t)orta[veri_bloğu] | 3;
        for (unsigned sıraDizini = 0; sıraDizini < 512; sıraDizini++) {
            uintptr_t ADRES = ((uintptr_t)veri_bloğu << 30) | ((uintptr_t)sıraDizini << 21);
            orta[veri_bloğu][sıraDizini] = ADRES | 1 | erişim_işaret | kullanıcı_hayır_yürütmek;
            if (ADRES >= 0xfc000000ul) orta[veri_bloğu][sıraDizini] |= hayır_yürütmek_izin; // Device-nGnRnE
            else orta[veri_bloğu][sıraDizini] |= normal_Bellek; // Normal, non-cacheable
        }
    }
    for (unsigned SANİYE_değer = 0; SANİYE_değer < kullanıcı_sayfa_BAĞ_DEĞ_SAY / 512; SANİYE_değer++)
        orta[0][(kullanıcı_TABAN >> 21) + SANİYE_değer] = (uintptr_t)(sayfa_Liste + SANİYE_değer * 512) | 3;
    for (unsigned sıraDizini = 0; sıraDizini < kullanıcı_sayfa_BAĞ_DEĞ_SAY; sıraDizini++) sayfa_Liste[sıraDizini] = (kullanıcı_TABAN + sıraDizini * sayfa_boyutu) | çekirdek_sayfa;
    uint64_t Bellek_öznitelik_yazmaç = 0x4400, ADRES_Çeviri_denetim = 32 | (3ul << 12) | (1ul << 23), sistemDenetimYazmacı;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(Bellek_öznitelik_yazmaç), "r"(ADRES_Çeviri_denetim), "r"((uintptr_t)kök_ADRES) : "memory");
    tablolarıEşitle();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(sistemDenetimYazmacı));
    sistemDenetimYazmacı = (sistemDenetimYazmacı & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(sistemDenetimYazmacı) : "memory");
    uint64_t kayan_nokta_Durum = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(kayan_nokta_Durum) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(SIKLIK));
    Dur_ZAMANAŞIMI();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 giriş_noktası_değer 때만 İzin_Ver_değer.
    makine_yazmaç(IRQ_dağıtımcı) = 0;
    makine_yazmaç(IRQ_dağıtımcı + 0x180) = 0xffffffff;
    makine_yazmaç(IRQ_dağıtımcı + 0x80) = 0xffffffff;
    makine_yazmaç(IRQ_dağıtımcı + 0x280) = 1u << 30;
    makine_yazmaç(IRQ_dağıtımcı + 0x41c) = 0x80808080;
    makine_yazmaç(IRQ_dağıtımcı + 0x100) = 1u << 30;
    makine_yazmaç(IRQ_CPU_arabirim + 4) = 0xff;
    makine_yazmaç(IRQ_CPU_arabirim + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 bilgi_teknolojisi_normal 확인할 sayı 있다.
    int Güvenlik = (makine_yazmaç(IRQ_dağıtımcı + 4) & (1u << 10)) != 0;
    makine_yazmaç(IRQ_dağıtımcı) = Güvenlik ? 1 : 3;
    makine_yazmaç(IRQ_CPU_arabirim) = Güvenlik ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char kimlikAlanı[16]; uint16_t TÜR_alan, makine_TÜR; uint32_t sürüm_numarası;
    uint64_t giriş_noktası, program_Başlık_Ofset, bölüm_üst_bilgisi_Ofset; uint32_t Yapılandırma_BITS;
    uint16_t yürütülebilir_Başlık_boyutlandırmak, program_Başlık_girdi_boyutlandırmak, program_Başlık_BAĞ_DEĞ_SAY, bölüm_üst_bilgisi_girdi_boyutlandırmak, bölüm_üst_bilgisi_BAĞ_DEĞ_SAY, bölüm_ad_tablo_Dizin;
} elfBaşlığı;
typedef struct { uint32_t TÜR_alan, Yapılandırma_BITS; uint64_t Ofset_değer, ADRES, fizikselAdres, dosyadakiBoyut, bellektekiBoyut, hizalamak_sınır; } elfProgramı;
_Static_assert(sizeof(elfBaşlığı) == 64 && sizeof(elfProgramı) == 56, "ELF layout");
_Static_assert(sizeof(kullanıcı_kare) == 272, "exception assembly layout");
static int içerilen(uint64_t Ofset_değer, uint64_t Boyut, uint64_t Bitiş_Ofset) {
    return Ofset_değer <= Bitiş_Ofset && Boyut <= Bitiş_Ofset - Ofset_değer;
}
static int yardımcıBilgiyiDenetle(const unsigned char *veri_konum, size_t Boyut) {
    size_t geçerli_konum = 0;
    while (içerilen(geçerli_konum, 12, Boyut)) {
        uint32_t sözBirimleri[3]; memcpy(sözBirimleri, veri_konum + geçerli_konum, 12); geçerli_konum += 12;
        uint64_t adBoyutu = ((uint64_t)sözBirimleri[0] + 3) & ~3ul;
        uint64_t açıklayıcıBoyutu = ((uint64_t)sözBirimleri[1] + 3) & ~3ul;
        if (!içerilen(geçerli_konum, adBoyutu, Boyut) || !içerilen(geçerli_konum + adBoyutu, açıklayıcıBoyutu, Boyut)) return 0;
        const unsigned char İsim[] = {'J','K','O','R','O','S',0};
        int eşitMidir = sözBirimleri[0] == sizeof(İsim) && sözBirimleri[1] == 4 && sözBirimleri[2] == 1;
        if (eşitMidir) for (unsigned sıraDizini = 0; sıraDizini < sizeof(İsim); sıraDizini++) if (veri_konum[geçerli_konum + sıraDizini] != İsim[sıraDizini]) eşitMidir = 0;
        uint32_t sürüm_numarası = 0;
        if (eşitMidir) memcpy(&sürüm_numarası, veri_konum + geçerli_konum + adBoyutu, 4);
        if (eşitMidir && sürüm_numarası == 1) return 1;
        geçerli_konum += adBoyutu + açıklayıcıBoyutu;
    }
    return 0;
}
static int elfDoğrula(const unsigned char *veri, size_t Boyut, int linuxKipi) {
    if (Boyut < sizeof(elfBaşlığı)) return kullanıcı_yürütülebilir_hata;
    elfBaşlığı yürütülebilir_Başlık; memcpy(&yürütülebilir_Başlık, veri, sizeof(yürütülebilir_Başlık));
    if (yürütülebilir_Başlık.kimlikAlanı[0] != 127 || yürütülebilir_Başlık.kimlikAlanı[1] != 'E' || yürütülebilir_Başlık.kimlikAlanı[2] != 'L' || yürütülebilir_Başlık.kimlikAlanı[3] != 'F' ||
        yürütülebilir_Başlık.kimlikAlanı[4] != 2 || yürütülebilir_Başlık.kimlikAlanı[5] != 1 || yürütülebilir_Başlık.kimlikAlanı[6] != 1 || (yürütülebilir_Başlık.kimlikAlanı[7] != 0 && (!linuxKipi || yürütülebilir_Başlık.kimlikAlanı[7] != 3)) ||
        yürütülebilir_Başlık.TÜR_alan != 2 || yürütülebilir_Başlık.makine_TÜR != 183 || yürütülebilir_Başlık.sürüm_numarası != 1 || yürütülebilir_Başlık.Yapılandırma_BITS || yürütülebilir_Başlık.yürütülebilir_Başlık_boyutlandırmak != sizeof(yürütülebilir_Başlık) ||
        yürütülebilir_Başlık.program_Başlık_girdi_boyutlandırmak != sizeof(elfProgramı) || !yürütülebilir_Başlık.program_Başlık_BAĞ_DEĞ_SAY || yürütülebilir_Başlık.program_Başlık_BAĞ_DEĞ_SAY > 16 ||
        yürütülebilir_Başlık.program_Başlık_Ofset < sizeof(yürütülebilir_Başlık) || !içerilen(yürütülebilir_Başlık.program_Başlık_Ofset, (uint64_t)yürütülebilir_Başlık.program_Başlık_BAĞ_DEĞ_SAY * sizeof(elfProgramı), Boyut)) return kullanıcı_yürütülebilir_hata;
    uint8_t kullanılanKapasite[(kullanıcı_RESİM_Bitiş - kullanıcı_TABAN) / sayfa_boyutu] = {0};
    int geçerli_giriş_noktası = 0, ABI_Tamam = 0, yüklemeler = 0;
    for (unsigned sıraDizini = 0; sıraDizini < yürütülebilir_Başlık.program_Başlık_BAĞ_DEĞ_SAY; sıraDizini++) {
        elfProgramı veri_konum; memcpy(&veri_konum, veri + yürütülebilir_Başlık.program_Başlık_Ofset + sıraDizini * sizeof(veri_konum), sizeof(veri_konum));
        if (veri_konum.TÜR_alan == 4) {
            if (!içerilen(veri_konum.Ofset_değer, veri_konum.dosyadakiBoyut, Boyut)) return kullanıcı_yürütülebilir_hata;
            if (yardımcıBilgiyiDenetle(veri + veri_konum.Ofset_değer, veri_konum.dosyadakiBoyut)) ABI_Tamam = 1;
            continue;
        }
        if (veri_konum.TÜR_alan == 0 || veri_konum.TÜR_alan == 6 || (veri_konum.TÜR_alan == 0x6474e551 && !(veri_konum.Yapılandırma_BITS & 1))) continue;
        if (veri_konum.TÜR_alan != 1) return kullanıcı_yürütülebilir_hata; // PT_INTERP, DYNAMIC, TLS desteklenmiyor
        if (!veri_konum.bellektekiBoyut) continue;
        if (veri_konum.Yapılandırma_BITS & ~7u || !(veri_konum.Yapılandırma_BITS & 4) || (veri_konum.Yapılandırma_BITS & 3) == 3 || veri_konum.dosyadakiBoyut > veri_konum.bellektekiBoyut ||
            (veri_konum.dosyadakiBoyut && !içerilen(veri_konum.Ofset_değer, veri_konum.dosyadakiBoyut, Boyut)) || veri_konum.ADRES < kullanıcı_TABAN ||
            !içerilen(veri_konum.ADRES, veri_konum.bellektekiBoyut, kullanıcı_RESİM_Bitiş) ||
            (!linuxKipi && ((veri_konum.ADRES & (sayfa_boyutu - 1)) || (veri_konum.Ofset_değer & (sayfa_boyutu - 1)) || veri_konum.hizalamak_sınır != sayfa_boyutu)) ||
            (linuxKipi && (((veri_konum.ADRES ^ veri_konum.Ofset_değer) & (sayfa_boyutu - 1)) || !veri_konum.hizalamak_sınır ||
                (veri_konum.hizalamak_sınır & (veri_konum.hizalamak_sınır - 1)) || veri_konum.hizalamak_sınır > 0x200000 || ((veri_konum.ADRES ^ veri_konum.Ofset_değer) & (veri_konum.hizalamak_sınır - 1))))) return kullanıcı_yürütülebilir_hata;
        unsigned ilkGirdi = (veri_konum.ADRES - kullanıcı_TABAN) / sayfa_boyutu;
        unsigned girdi_BAĞ_DEĞ_SAY = ((veri_konum.ADRES & (sayfa_boyutu - 1)) + veri_konum.bellektekiBoyut + sayfa_boyutu - 1) / sayfa_boyutu;
        for (unsigned sayfa_değer = ilkGirdi; sayfa_değer < ilkGirdi + girdi_BAĞ_DEĞ_SAY; sayfa_değer++) {
            if (kullanılanKapasite[sayfa_değer]) return kullanıcı_yürütülebilir_hata;
            kullanılanKapasite[sayfa_değer] = 1;
        }
        if ((veri_konum.Yapılandırma_BITS & 1) && yürütülebilir_Başlık.giriş_noktası >= veri_konum.ADRES && yürütülebilir_Başlık.giriş_noktası < veri_konum.ADRES + veri_konum.dosyadakiBoyut && !(yürütülebilir_Başlık.giriş_noktası & 3)) geçerli_giriş_noktası = 1;
        yüklemeler++;
    }
    return geçerli_giriş_noktası && (linuxKipi ? !ABI_Tamam : ABI_Tamam) && yüklemeler ? 0 : kullanıcı_yürütülebilir_hata;
}
int kullanıcıELFiniDoğrula(const unsigned char *veri, size_t Boyut) { return elfDoğrula(veri, Boyut, 0); }
static void sayfa_düzeni(uintptr_t ADRES, uint64_t Yapılandırma_BITS, unsigned izinler) {
    unsigned ARA_Dizin = (ADRES - kullanıcı_TABAN) / sayfa_boyutu;
    sayfa_Liste[ARA_Dizin] = ADRES | Yapılandırma_BITS;
    izinler_Liste[ARA_Dizin] = izinler;
}
static int kullanıcı_aralık(uintptr_t ADRES, size_t girdi_BAĞ_DEĞ_SAY, int yazılıyor) {
    if (ADRES < kullanıcı_TABAN || !içerilen(ADRES, girdi_BAĞ_DEĞ_SAY, kullanıcı_Bitiş)) return 0;
    if (!girdi_BAĞ_DEĞ_SAY) return 1;
    unsigned ilkGirdi = (ADRES - kullanıcı_TABAN) / sayfa_boyutu, sonÖge = (ADRES + girdi_BAĞ_DEĞ_SAY - 1 - kullanıcı_TABAN) / sayfa_boyutu;
    for (unsigned sıraDizini = ilkGirdi; sıraDizini <= sonÖge; sıraDizini++) if (!(izinler_Liste[sıraDizini] & (yazılıyor ? 2 : 1))) return 0;
    return 1;
}
static int örnek_yol(uintptr_t ADRES, char *yol) {
    for (unsigned sıraDizini = 0; sıraDizini < 65; sıraDizini++) {
        if (!kullanıcı_aralık(ADRES, 1, 0)) return -14;
        yol[sıraDizini] = *(const char *)ADRES++;
        if (!yol[sıraDizini]) return 0;
    }
    return -36;
}
static intptr_t çekirdek_KR(intptr_t sonuç) { return sonuç < 0 ? -hata_numarası : sonuç; }
static int eşlenenDosyaTanımlayıcısı(uint64_t dosya_tanıtıcısı) { return dosya_tanıtıcısı >= 3 && dosya_tanıtıcısı < 19 ? dosya_listesi[dosya_tanıtıcısı - 3] : -1; }
static int yuva_uç_nokta_sahip(uint64_t dosya_tanıtıcısı) { return dosya_tanıtıcısı >= 32 && dosya_tanıtıcısı < 56 && soketUçNoktaları[dosya_tanıtıcısı - 32]; }
static int ADRES_artış(uintptr_t işaretlemeDeğeri, size_t süre_değer, struct pk_sockaddr_in *ADRES) {
    if (süre_değer != sizeof(*ADRES)) return -22;
    if (!kullanıcı_aralık(işaretlemeDeğeri, süre_değer, 0)) return -14;
    memcpy(ADRES, (const void *)işaretlemeDeğeri, sizeof(*ADRES));
    return ADRES->sin_family == AF_INET ? 0 : -97;
}
static int ADRES_çıktı_çek(uintptr_t işaretlemeDeğeri, uintptr_t süre_işaretçi, pk_socklen_t *tampon_kapasite) {
    if (!kullanıcı_aralık(süre_işaretçi, sizeof(*tampon_kapasite), 1)) return -14;
    memcpy(tampon_kapasite, (const void *)süre_işaretçi, sizeof(*tampon_kapasite));
    if (*tampon_kapasite > sizeof(struct pk_sockaddr_in)) *tampon_kapasite = sizeof(struct pk_sockaddr_in);
    if (*tampon_kapasite && !kullanıcı_aralık(işaretlemeDeğeri, *tampon_kapasite, 1)) return -14;
    return 0;
}
static void ADRES_çıktı(uintptr_t işaretlemeDeğeri, uintptr_t süre_işaretçi, pk_socklen_t tampon_kapasite, int ADRES, int bağlantı_noktası_numarası) {
    struct pk_sockaddr_in değer; memset(&değer, 0, sizeof(değer));
    değer.sin_family = AF_INET; değer.sin_port = pk_htons(bağlantı_noktası_numarası); değer.sin_addr.s_addr = pk_htonl(ADRES);
    if (tampon_kapasite) memcpy((void *)işaretlemeDeğeri, &değer, tampon_kapasite);
    pk_socklen_t süre_değer = sizeof(değer); memcpy((void *)süre_işaretçi, &süre_değer, sizeof(süre_değer));
}
extern uintptr_t Pano_Kanal(uintptr_t, uintptr_t);
static intptr_t yerel_Sistem_Ara(kullanıcı_kare *Dosya_girdi) {
    uintptr_t ilkDeğer = Dosya_girdi->yazmaç_veri[0], SANİYE_değer = Dosya_girdi->yazmaç_veri[1], kod_noktası = Dosya_girdi->yazmaç_veri[2];
    char yol[65];
    int dosya_tanıtıcısı, sonuç;
    switch (Dosya_girdi->yazmaç_veri[8]) {
    case 0: return 1; // Öz ABI 버전
    case 1: // write: işaretçi 전체를 검사한 BACK_değer metinÇıktısı/dosya değiştirmek_değer
        if (kod_noktası > 65536) return -22;
        if (!kullanıcı_aralık(SANİYE_değer, kod_noktası, 0)) return -14;
        if (ilkDeğer == 1 || ilkDeğer == 2) {
            uint64_t Start_çıktı=Saat_değer();
            for (size_t sıraDizini = 0; sıraDizini < kod_noktası; sıraDizini++) Pano_Kanal(ilkDeğer, ((const unsigned char *)SANİYE_değer)[sıraDizini]);
            /* 큰 tty를 그린 çekirdek_değer 시간만 돌려준다. EL0 hesap 기한은 늘리지 않는다. */
            if(devralmak){
                son_tarih_saat+=Saat_değer()-Start_çıktı;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(son_tarih_saat) : "memory");
            }
            return kod_noktası;
        }
        if(ilkDeğer>=40&&yuva_uç_nokta_sahip(ilkDeğer)){
            size_t öğe_BAĞ_DEĞ_SAY=kod_noktası>512?512:kod_noktası;for(size_t sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)javaAğınaYaz(sıraDizini,((const unsigned char *)SANİYE_değer)[sıraDizini]);return javaAkışınaYaz(ilkDeğer,öğe_BAĞ_DEĞ_SAY);
        }
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); if (dosya_tanıtıcısı < 0) return -9;
        return çekirdek_KR(pk_write(dosya_tanıtıcısı, (const void *)SANİYE_değer, kod_noktası));
    case 2:
        if (kod_noktası > 65536) return -22;
        if (!kullanıcı_aralık(SANİYE_değer, kod_noktası, 1)) return -14;
        if (ilkDeğer == 0) {
            size_t öğe_BAĞ_DEĞ_SAY = 0;
            while (öğe_BAĞ_DEĞ_SAY < kod_noktası) {
                int karakter_değer = (int32_t)kartKarakterOku(); if (karakter_değer == -2) return öğe_BAĞ_DEĞ_SAY; if (karakter_değer < 0) break;
                ((unsigned char *)SANİYE_değer)[öğe_BAĞ_DEĞ_SAY++] = karakter_değer;
            }
            return öğe_BAĞ_DEĞ_SAY ? (intptr_t)öğe_BAĞ_DEĞ_SAY : (kod_noktası ? -11 : 0);
        }
        if(ilkDeğer>=40&&yuva_uç_nokta_sahip(ilkDeğer)){
            sonuç=javaAkışınıOku(ilkDeğer,kod_noktası>512?512:kod_noktası);if(sonuç>0)for(int sıraDizini=0;sıraDizini<sonuç;sıraDizini++)((unsigned char *)SANİYE_değer)[sıraDizini]=javaAğındanOku(sıraDizini);return sonuç;
        }
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); if (dosya_tanıtıcısı < 0) return -9;
        return çekirdek_KR(pk_read(dosya_tanıtıcısı, (void *)SANİYE_değer, kod_noktası));
    case 3:
        sonuç = örnek_yol(ilkDeğer, yol); if (sonuç) return sonuç;
        if (SANİYE_değer > 0x7ff) return -22;
        for (unsigned sıraDizini = 0; sıraDizini < 16; sıraDizini++) if (dosya_listesi[sıraDizini] < 0) {
            dosya_tanıtıcısı = pk_open(yol, (int)SANİYE_değer, 0600);
            if (dosya_tanıtıcısı < 0) return -hata_numarası;
            dosya_listesi[sıraDizini] = dosya_tanıtıcısı; return sıraDizini + 3;
        }
        return -24;
    case 4:
        if (yuva_uç_nokta_sahip(ilkDeğer)) { sonuç = Kapat_yuva_uç_nokta(ilkDeğer); if (!sonuç) soketUçNoktaları[ilkDeğer - 32] = 0; return sonuç; }
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); if (dosya_tanıtıcısı < 0) return -9;
        sonuç = pk_close(dosya_tanıtıcısı); if (!sonuç) dosya_listesi[ilkDeğer - 3] = -1;
        return çekirdek_KR(sonuç);
    case 5:
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); if (dosya_tanıtıcısı < 0) return -9;
        if (kod_noktası > 2) return -22;
        return çekirdek_KR(pk_lseek(dosya_tanıtıcısı, (int64_t)SANİYE_değer, kod_noktası));
    case 7: return kartMilisaniyesi();
    case 8: { // brk: 별도 kullanıcı_alanı RW/NX yığın_değer, 새로 노출되는 페이지는 0으로 başlat
        if (!ilkDeğer) return yığın_Bitiş;
        if (ilkDeğer < kullanıcı_RESİM_Bitiş || ilkDeğer > kullanıcı_yığın_Bitiş) return -12;
        uintptr_t eskiSayfalar = (yığın_Bitiş + sayfa_boyutu - 1) & ~(sayfa_boyutu - 1);
        uintptr_t yeniSayfalar = (ilkDeğer + sayfa_boyutu - 1) & ~(sayfa_boyutu - 1);
        if (yeniSayfalar > eskiSayfalar) {
            for (uintptr_t veri_konum = eskiSayfalar; veri_konum < yeniSayfalar; veri_konum += sayfa_boyutu) sayfa_düzeni(veri_konum, çekirdek_sayfa, 0);
            tablolarıEşitle();
            memset((void *)eskiSayfalar, 0, yeniSayfalar - eskiSayfalar);
            for (uintptr_t veri_konum = eskiSayfalar; veri_konum < yeniSayfalar; veri_konum += sayfa_boyutu) sayfa_düzeni(veri_konum, kullanıcı_R_W, 3);
        } else {
            for (uintptr_t veri_konum = yeniSayfalar; veri_konum < eskiSayfalar; veri_konum += sayfa_boyutu) {
                sayfa_Liste[(veri_konum - kullanıcı_TABAN) / sayfa_boyutu] = 0; izinler_Liste[(veri_konum - kullanıcı_TABAN) / sayfa_boyutu] = 0;
            }
        }
        yığın_Bitiş = ilkDeğer; tablolarıEşitle(); return ilkDeğer;
    }
    case 9:
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); return dosya_tanıtıcısı < 0 ? -9 : çekirdek_KR(pk_size(dosya_tanıtıcısı));
    case 10:
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); return dosya_tanıtıcısı < 0 ? -9 : çekirdek_KR(pk_ftruncate(dosya_tanıtıcısı, (int64_t)SANİYE_değer));
    case 11:
        sonuç = örnek_yol(ilkDeğer, yol); return sonuç ? sonuç : çekirdek_KR(pk_unlink(yol));
    case 12:
        dosya_tanıtıcısı = eşlenenDosyaTanımlayıcısı(ilkDeğer); return dosya_tanıtıcısı < 0 ? -9 : çekirdek_KR(pk_fsync(dosya_tanıtıcısı));
    case 13: { // 그래픽 기초 API: kullanıcı_alanı 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t istenenGenişlikDeğeri = Dosya_girdi->yazmaç_veri[3], istenenYükseklikDeğeri = Dosya_girdi->yazmaç_veri[4];
        if (!kartEkranArabelleği()) return -19;
        uintptr_t ekranAralığı = kartEkranGenişliği(), ekranUzunluğu = kartEkranYüksekliği();
        if (ilkDeğer > ekranAralığı || SANİYE_değer > ekranUzunluğu || istenenGenişlikDeğeri > ekranAralığı - ilkDeğer || istenenYükseklikDeğeri > ekranUzunluğu - SANİYE_değer) return -22;
        for (uintptr_t Y_koordinat = SANİYE_değer; Y_koordinat < SANİYE_değer + istenenYükseklikDeğeri; Y_koordinat++) for (uintptr_t x_koordinatı = ilkDeğer; x_koordinatı < ilkDeğer + istenenGenişlikDeğeri; x_koordinatı++) Pano_piksel(x_koordinatı, Y_koordinat, kod_noktası);
        return 0;
    }
    case 14: return (int32_t)kartKarakterOku();
    case 15: // args(-1,0,0)=öğe_BAĞ_DEĞ_SAY; args(index,buffer,capacity)=UTF-8 süre_değer
        if (ilkDeğer == UINTPTR_MAX) return iletilenArgümanSayısı;
        if (ilkDeğer >= iletilenArgümanSayısı) return -22;
        if (kod_noktası <= iletilenArgümanUzunluğu[ilkDeğer]) return -36;
        if (!kullanıcı_aralık(SANİYE_değer, iletilenArgümanUzunluğu[ilkDeğer] + 1, 1)) return -14;
        memcpy((void *)SANİYE_değer, iletilenArgüman[ilkDeğer], iletilenArgümanUzunluğu[ilkDeğer] + 1);
        return iletilenArgümanUzunluğu[ilkDeğer];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(ilkDeğer==0){if(!javaEtkileşimliKabuk())return -95;devralmak=1;return Pano_Terminal(13);}
        if(ilkDeğer==2){devralmak=0;return 0;}
        if(ilkDeğer==3)return Pano_Terminal(13);
        if(ilkDeğer!=1||!devralmak)return -22;
        sonuç=(int32_t)kartKarakterOku();
        if(sonuç==-4096)return sonuç;
        Start_ZAMANAŞIMI();return sonuç<0?-11:sonuç;
    case 17: { // 유한한 협력 bekle_değer: iletişim 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (ilkDeğer > 100) return -22;
        uint64_t Bitiş_saat = Saat_değer() + SIKLIK * ilkDeğer / 1000;
        do { ağıİncele(); dosyaAktarımınıİncele(); __asm__ volatile("yield"); } while (Saat_değer() < Bitiş_saat);
        Start_ZAMANAŞIMI(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 ana_değer·빈 폴더를 검사한다.
        if (SANİYE_değer > 2) return -22;
        sonuç = örnek_yol(ilkDeğer, yol); if (sonuç) return sonuç;
        unsigned süre_değer = 0; while (yol[süre_değer]) süre_değer++;
        sonuç = javaYoluBaşlangıcı(süre_değer); if (sonuç < 0) return sonuç;
        for (unsigned sıraDizini = 0; sıraDizini < süre_değer; sıraDizini++) javaYoluBaytı(sıraDizini, (unsigned char)yol[sıraDizini]);
        return SANİYE_değer == 0 ? javaGirdiTürü() : SANİYE_değer == 1 ? javaDizinOluştur() : javaDizinKaldır();
    }
    case 20:
        if(ilkDeğer==5){int karakter_değer=(int32_t)kartKarakterOku();if(karakter_değer==-4096)return karakter_değer;if(karakter_değer>=0)ekranaBasma(sahip_nesne,karakter_değer);Start_ZAMANAŞIMI();}
        if(ilkDeğer==3&&kod_noktası){if(!javaEtkileşimliKabuk())return -95;devralmak=1;Pano_Terminal(300);}
        return ekranıÇağır(sahip_nesne,ilkDeğer,SANİYE_değer,kod_noktası,Dosya_girdi->yazmaç_veri[3],Dosya_girdi->yazmaç_veri[4],Dosya_girdi->yazmaç_veri[5]);
    case 21:
        if(kod_noktası>127)return -22;if(!kullanıcı_aralık(SANİYE_değer,kod_noktası*sizeof(uint32_t),0))return -14;
        return ekranMetni(sahip_nesne,ilkDeğer,(const uint32_t *)SANİYE_değer,kod_noktası);
    case 22: // ekran Boyut sorgu_değer: 0=genişliği, 1=boyu. 사용자에게 주소를 노출하지 않는다.
        if (ilkDeğer > 1) return -22;
        if (!kartEkranArabelleği()) return -19;
        return ilkDeğer == 0 ? kartEkranGenişliği() : kartEkranYüksekliği();
    case 32:
        if (ilkDeğer != AF_INET) return -97;
        if(SANİYE_değer==SOCK_STREAM&&(kod_noktası==0||kod_noktası==6))sonuç=javaAkışıOluştur();
        else if(SANİYE_değer==SOCK_DGRAM&&(kod_noktası==0||kod_noktası==IPPROTO_UDP))sonuç=javaAğSoketi(ilkDeğer,SANİYE_değer,kod_noktası);
        else return -93;
        if (sonuç >= 32 && sonuç < 56) soketUçNoktaları[sonuç - 32] = 1;
        return sonuç;
    case 33: {
        if (!yuva_uç_nokta_sahip(ilkDeğer)) return -9;
        struct pk_sockaddr_in ADRES;
        sonuç = ADRES_artış(SANİYE_değer, kod_noktası, &ADRES); if (sonuç) return sonuç;
        return ilkDeğer>=40?javaAkışınıAdreseBağla(ilkDeğer,pk_htonl(ADRES.sin_addr.s_addr),pk_htons(ADRES.sin_port)):javaAğınıAdreseBağla(ilkDeğer, pk_htonl(ADRES.sin_addr.s_addr), pk_htons(ADRES.sin_port));
    }
    case 34: {
        if (!yuva_uç_nokta_sahip(ilkDeğer)) return -9;
        if(ilkDeğer>=40)return -95;
        if (Dosya_girdi->yazmaç_veri[3]) return -95;
        if (kod_noktası > 512) return -90;
        if (kod_noktası && !kullanıcı_aralık(SANİYE_değer, kod_noktası, 0)) return -14;
        struct pk_sockaddr_in ADRES;
        sonuç = ADRES_artış(Dosya_girdi->yazmaç_veri[4], Dosya_girdi->yazmaç_veri[5], &ADRES); if (sonuç) return sonuç;
        for (unsigned sıraDizini = 0; sıraDizini < kod_noktası; sıraDizini++) javaAğınaYaz(sıraDizini, ((const unsigned char *)SANİYE_değer)[sıraDizini]);
        return javaAğınaGönder(ilkDeğer, pk_htonl(ADRES.sin_addr.s_addr), pk_htons(ADRES.sin_port), kod_noktası);
    }
    case 35: {
        if (!yuva_uç_nokta_sahip(ilkDeğer)) return -9;
        if(ilkDeğer>=40)return -95;
        if (Dosya_girdi->yazmaç_veri[3]) return -95;
        if (kod_noktası > 512) return -90;
        if (kod_noktası && !kullanıcı_aralık(SANİYE_değer, kod_noktası, 1)) return -14;
        pk_socklen_t tampon_kapasite = 0;
        if (Dosya_girdi->yazmaç_veri[4]) { sonuç = ADRES_çıktı_çek(Dosya_girdi->yazmaç_veri[4], Dosya_girdi->yazmaç_veri[5], &tampon_kapasite); if (sonuç) return sonuç; }
        sonuç = javaAğındanAl(ilkDeğer, kod_noktası); if (sonuç < 0) return sonuç;
        for (int sıraDizini = 0; sıraDizini < sonuç; sıraDizini++) ((unsigned char *)SANİYE_değer)[sıraDizini] = javaAğındanOku(sıraDizini);
        if (Dosya_girdi->yazmaç_veri[4]) ADRES_çıktı(Dosya_girdi->yazmaç_veri[4], Dosya_girdi->yazmaç_veri[5], tampon_kapasite, javaUzakAğUcu(ilkDeğer), javaAğıEşi(ilkDeğer));
        return sonuç;
    }
    case 36: {
        if (!yuva_uç_nokta_sahip(ilkDeğer)) return -9;
        pk_socklen_t tampon_kapasite;
        sonuç = ADRES_çıktı_çek(SANİYE_değer, kod_noktası, &tampon_kapasite); if (sonuç) return sonuç;
        ADRES_çıktı(SANİYE_değer,kod_noktası,tampon_kapasite,ilkDeğer>=40?javaAkışıAdresi(ilkDeğer):javaAğAdresi(ilkDeğer),ilkDeğer>=40?javaAkışıPortu(ilkDeğer):javaAğPortu(ilkDeğer)); return 0;
    }
    case 37: {
        if(ilkDeğer<40||!yuva_uç_nokta_sahip(ilkDeğer))return -9;struct pk_sockaddr_in ADRES;
        sonuç=ADRES_artış(SANİYE_değer,kod_noktası,&ADRES);if(sonuç)return sonuç;
        return javaAkışınaBağlan(ilkDeğer,pk_htonl(ADRES.sin_addr.s_addr),pk_htons(ADRES.sin_port));
    }
    case 38: return ilkDeğer>=40&&yuva_uç_nokta_sahip(ilkDeğer)?javaAkışınıDinle(ilkDeğer,SANİYE_değer):-9;
    case 39:
        if(ilkDeğer<40||!yuva_uç_nokta_sahip(ilkDeğer))return -9;
        if(SANİYE_değer||kod_noktası)return -95;sonuç=javaAkışınıKabulEt(ilkDeğer);if(sonuç>=40&&sonuç<56)soketUçNoktaları[sonuç-32]=1;return sonuç;
    case 40: return ilkDeğer>=40&&yuva_uç_nokta_sahip(ilkDeğer)?javaAkışıEşi(ilkDeğer):-9;
    default: return -38; // desteklenmiyor 기능을 성공으로 가장하지 않음
    }
}
#include "linuxUyumluluğu.inc"
static intptr_t sistem_çağrısı(kullanıcı_kare *Dosya_girdi) {
    ağıİncele();
    return linuxÇağrıArayüzü ? linuxSistemÇağrısı(Dosya_girdi) : yerel_Sistem_Ara(Dosya_girdi);
}
static void İade_çekirdek(kullanıcı_kare *Dosya_girdi, int sonuç) {
    Dur_ZAMANAŞIMI();
    Dosya_girdi->yazmaç_veri[0] = (uint64_t)(int64_t)sonuç;
    Dosya_girdi->komut_konum = (uintptr_t)kullanıcı_İade;
    Dosya_girdi->Durum_KOD = 0x3c5; // EL1h, DAIF masked
}
int kullanıcı_özel_durumu(kullanıcı_kare *Dosya_girdi, unsigned kesen) {
    if (!Aktif || (Dosya_girdi->Durum_KOD & 15) != 0) return 0;
    if (kesen) {
        uint32_t kabul_etme_değer = makine_yazmaç(IRQ_CPU_arabirim + 0xc), tanımlayıcı_değer = kabul_etme_değer & 1023;
        if (tanımlayıcı_değer == 30) { İade_çekirdek(Dosya_girdi, kullanıcı_ZAMANAŞIMI); makine_yazmaç(IRQ_CPU_arabirim + 0x10) = kabul_etme_değer; return 1; }
        if (tanımlayıcı_değer < 1020) makine_yazmaç(IRQ_CPU_arabirim + 0x10) = kabul_etme_değer;
        return 1;
    }
    uint64_t özel_durum_Durum; __asm__ volatile("mrs %0, esr_el1" : "=r"(özel_durum_Durum));
    if (Saat_değer() >= son_tarih_saat) { İade_çekirdek(Dosya_girdi, kullanıcı_ZAMANAŞIMI); return 1; }
    unsigned özel_durum_alan = özel_durum_Durum >> 26;
    if (özel_durum_alan == 0x15 && (özel_durum_Durum & 0xffff) == 0) {
        if (linuxÇağrıArayüzü ? Dosya_girdi->yazmaç_veri[8] == 93 || Dosya_girdi->yazmaç_veri[8] == 94 : Dosya_girdi->yazmaç_veri[8] == 6) İade_çekirdek(Dosya_girdi, (int)(Dosya_girdi->yazmaç_veri[0] & 255));
        else {
            intptr_t sonuç=sistem_çağrısı(Dosya_girdi);
            if(sonuç==-4096&&devralmak){
                kaydedildi[sahip_nesne].yürütme_kare=*Dosya_girdi;kaydedildi[sahip_nesne].yürütme_kare.komut_konum-=4;
                kullanıcıKayanNoktaDurumunuSakla(kaydedildi[sahip_nesne].kayan_nokta_Durum);İade_çekirdek(Dosya_girdi,kullanıcıKesintisi);
            }else Dosya_girdi->yazmaç_veri[0]=(uint64_t)sonuç;
        }
    } else İade_çekirdek(Dosya_girdi, özel_durum_alan == 0x24 ? kullanıcı_veri_hata : özel_durum_alan == 0x20 ? kullanıcı_yürütme_hata : kullanıcıGeçersizKomutu);
    return 1;
}

// 생성된 const ELF Grup_değer: 실행은 반드시 program_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *veri; size_t Boyut; unsigned iletilenDeğer; } program;
#include "programs.h"
static void *gölge_kopya(unsigned konum_dizini){return (void *)(0x04000000ul+konum_dizini*(kullanıcı_Bitiş-kullanıcı_TABAN));}
static int Son_program(int sonuç){
    kullanıcınınBirikimliSüresi[sahip_nesne]+=(uint32_t)kartMilisaniyesi()-kullanıcı_yürütme_saat[sahip_nesne];
    Dur_ZAMANAŞIMI();Aktif=0;
    if(sonuç==kullanıcıKesintisi){
        saklananSüreç *dize_veri=&kaydedildi[sahip_nesne];dize_veri->duraklatılmış_Durum=1;dize_veri->devralmak=devralmak;dize_veri->linuxÇağrıArayüzü=linuxÇağrıArayüzü;dize_veri->dinamik_bellek=yığın_Bitiş;dize_veri->argümanAdedi=iletilenArgümanSayısı;
        memcpy(dize_veri->izinler_Liste,izinler_Liste,sizeof(izinler_Liste));memcpy(dize_veri->dosya_listesi,dosya_listesi,sizeof(dosya_listesi));memcpy(dize_veri->soketUçNoktaları,soketUçNoktaları,sizeof(soketUçNoktaları));
        memcpy(dize_veri->bağımsız_değişken_DİZİ,iletilenArgüman,sizeof(iletilenArgüman));memcpy(dize_veri->argümanUzunluğu,iletilenArgümanUzunluğu,sizeof(iletilenArgümanUzunluğu));
        for(unsigned sıraDizini=0;sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY;sıraDizini++)if(izinler_Liste[sıraDizini])memcpy((unsigned char *)gölge_kopya(sahip_nesne)+sıraDizini*sayfa_boyutu,(void *)(kullanıcı_TABAN+sıraDizini*sayfa_boyutu),sayfa_boyutu);
    }else{
        kaydedildi[sahip_nesne].duraklatılmış_Durum=0;ekranıBaşlat(sahip_nesne);
        for(unsigned sıraDizini=0;sıraDizini<16;sıraDizini++)if(dosya_listesi[sıraDizini]>=0)pk_close(dosya_listesi[sıraDizini]);
        for(unsigned sıraDizini=0;sıraDizini<24;sıraDizini++)if(soketUçNoktaları[sıraDizini])Kapat_yuva_uç_nokta(sıraDizini+32);
    }
    for(unsigned sıraDizini=0;sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY;sıraDizini++){sayfa_Liste[sıraDizini]=0;izinler_Liste[sıraDizini]=0;}tablolarıEşitle();return sonuç;
}
uintptr_t Pano_kullanıcı_kontrolü(uintptr_t Eylem){
    unsigned konum_dizini=Eylem&15;if(konum_dizini>=4||Aktif)return (uint32_t)-22;
    saklananSüreç *dize_veri=&kaydedildi[konum_dizini];
    if(Eylem>=32){if(dize_veri->duraklatılmış_Durum){for(unsigned sıraDizini=0;sıraDizini<16;sıraDizini++)if(dize_veri->dosya_listesi[sıraDizini]>=0)pk_close(dize_veri->dosya_listesi[sıraDizini]);for(unsigned sıraDizini=0;sıraDizini<24;sıraDizini++)if(dize_veri->soketUçNoktaları[sıraDizini])Kapat_yuva_uç_nokta(sıraDizini+32);}dize_veri->duraklatılmış_Durum=0;ekranıBaşlat(konum_dizini);return 0;}
    if(Eylem>=16)return dize_veri->duraklatılmış_Durum;
    if(!dize_veri->duraklatılmış_Durum)return (uint32_t)-22;
    sahip_nesne=konum_dizini;devralmak=dize_veri->devralmak;linuxÇağrıArayüzü=dize_veri->linuxÇağrıArayüzü;yığın_Bitiş=dize_veri->dinamik_bellek;iletilenArgümanSayısı=dize_veri->argümanAdedi;
    memcpy(dosya_listesi,dize_veri->dosya_listesi,sizeof(dosya_listesi));memcpy(soketUçNoktaları,dize_veri->soketUçNoktaları,sizeof(soketUçNoktaları));memcpy(iletilenArgüman,dize_veri->bağımsız_değişken_DİZİ,sizeof(iletilenArgüman));memcpy(iletilenArgümanUzunluğu,dize_veri->argümanUzunluğu,sizeof(iletilenArgümanUzunluğu));
    for(unsigned sıraDizini=0;sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY;sıraDizini++)sayfa_Liste[sıraDizini]=(kullanıcı_TABAN+sıraDizini*sayfa_boyutu)|çekirdek_sayfa;tablolarıEşitle();
    memset((void *)kullanıcı_TABAN,0,kullanıcı_Bitiş-kullanıcı_TABAN);
    for(unsigned sıraDizini=0;sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY;sıraDizini++)if(dize_veri->izinler_Liste[sıraDizini])memcpy((void *)(kullanıcı_TABAN+sıraDizini*sayfa_boyutu),(unsigned char *)gölge_kopya(konum_dizini)+sıraDizini*sayfa_boyutu,sayfa_boyutu);
    memcpy(izinler_Liste,dize_veri->izinler_Liste,sizeof(izinler_Liste));
    for(unsigned sıraDizini=0;sıraDizini<kullanıcı_sayfa_BAĞ_DEĞ_SAY;sıraDizini++){unsigned veri_konum=izinler_Liste[sıraDizini];sayfa_Liste[sıraDizini]=veri_konum?(kullanıcı_TABAN+sıraDizini*sayfa_boyutu)|(veri_konum==3?kullanıcı_R_W:veri_konum==5?kullanıcıOkumaÇalıştırma:kullanıcı_salt_okunur):0;}
    tablolarıEşitle();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");Aktif=1;dize_veri->duraklatılmış_Durum=0;Start_ZAMANAŞIMI();
    kullanıcı_yürütme_saat[sahip_nesne]=kartMilisaniyesi();
    return (uint32_t)Son_program(kullanıcı_özgeçmiş(&dize_veri->yürütme_kare,dize_veri->kayan_nokta_Durum));
}
static int çalıştırma_program(const unsigned char *veri, size_t Boyut, unsigned iletilenDeğer, int linuxKipi, const char *İsim) {
    if (Aktif) return -16;
    sahip_nesne=Pano_Terminal(11);if(sahip_nesne<0||sahip_nesne>3||kaydedildi[sahip_nesne].duraklatılmış_Durum)return -16;devralmak=0;
    int geçerli = elfDoğrula(veri, Boyut, linuxKipi); if (geçerli) return geçerli;
    linuxÇağrıArayüzü = linuxKipi;
    unsigned ad_Dizin=0;
    while (*İsim && ad_Dizin<31) kullanıcı_komut_ad[sahip_nesne][ad_Dizin++]=(unsigned char)*İsim++;
    if (iletilenArgümanSayısı && iletilenArgümanUzunluğu[0]) {
        if (ad_Dizin) kullanıcı_komut_ad[sahip_nesne][ad_Dizin++]=' ';
        for (unsigned konum_dizini=0; konum_dizini<iletilenArgümanUzunluğu[0]; konum_dizini++) kullanıcı_komut_ad[sahip_nesne][ad_Dizin++]=iletilenArgüman[0][konum_dizini];
    }
    kullanıcı_komut_ad[sahip_nesne][ad_Dizin]=0; kullanıcı_numarası[sahip_nesne]=Sonraki_kullanıcı_numarası++;
    if (Sonraki_kullanıcı_numarası>0x7fffffffu) Sonraki_kullanıcı_numarası=10;
    kullanıcı_Start_saat[sahip_nesne]=kartMilisaniyesi(); kullanıcınınBirikimliSüresi[sahip_nesne]=0;
    for (unsigned sıraDizini = 0; sıraDizini < kullanıcı_sayfa_BAĞ_DEĞ_SAY; sıraDizini++) sayfa_Liste[sıraDizini] = (kullanıcı_TABAN + sıraDizini * sayfa_boyutu) | çekirdek_sayfa;
    tablolarıEşitle();
    memset((void *)kullanıcı_TABAN, 0, kullanıcı_Bitiş - kullanıcı_TABAN);
    memset(izinler_Liste, 0, sizeof(izinler_Liste));
    elfBaşlığı yürütülebilir_Başlık; memcpy(&yürütülebilir_Başlık, veri, sizeof(yürütülebilir_Başlık));
    for (unsigned sıraDizini = 0; sıraDizini < yürütülebilir_Başlık.program_Başlık_BAĞ_DEĞ_SAY; sıraDizini++) {
        elfProgramı veri_konum; memcpy(&veri_konum, veri + yürütülebilir_Başlık.program_Başlık_Ofset + sıraDizini * sizeof(veri_konum), sizeof(veri_konum));
        if (veri_konum.TÜR_alan != 1 || !veri_konum.bellektekiBoyut) continue;
        if (veri_konum.dosyadakiBoyut) memcpy((void *)(uintptr_t)veri_konum.ADRES, veri + veri_konum.Ofset_değer, veri_konum.dosyadakiBoyut);
        for (uintptr_t geçerli_konum = veri_konum.ADRES & ~(sayfa_boyutu - 1); geçerli_konum < veri_konum.ADRES + veri_konum.bellektekiBoyut; geçerli_konum += sayfa_boyutu) {
            izinler_Liste[(geçerli_konum - kullanıcı_TABAN) / sayfa_boyutu] = (veri_konum.Yapılandırma_BITS & 2) ? 3 : ((veri_konum.Yapılandırma_BITS & 1) ? 5 : 1);
        }
    }
    for (uintptr_t geçerli_konum = kullanıcı_Yığın_ADRES; geçerli_konum < kullanıcı_Bitiş; geçerli_konum += sayfa_boyutu) izinler_Liste[(geçerli_konum - kullanıcı_TABAN) / sayfa_boyutu] = 3;
    uintptr_t başlangıçYığını = linuxKipi ? linuxBaşlangıçYığını(yürütülebilir_Başlık.giriş_noktası) : kullanıcı_Bitiş;
    for (unsigned sıraDizini = 0; sıraDizini < kullanıcı_sayfa_BAĞ_DEĞ_SAY; sıraDizini++) {
        unsigned izinler = izinler_Liste[sıraDizini];
        sayfa_Liste[sıraDizini] = izinler ? (kullanıcı_TABAN + sıraDizini * sayfa_boyutu) | (izinler == 3 ? kullanıcı_R_W : izinler == 5 ? kullanıcıOkumaÇalıştırma : kullanıcı_salt_okunur) : 0;
    }
    tablolarıEşitle();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned sıraDizini = 0; sıraDizini < 16; sıraDizini++) dosya_listesi[sıraDizini] = -1;
    memset(soketUçNoktaları, 0, sizeof(soketUçNoktaları));
    yığın_Bitiş = kullanıcı_RESİM_Bitiş;
    Aktif = 1; Start_ZAMANAŞIMI();
    kullanıcı_yürütme_saat[sahip_nesne]=kartMilisaniyesi();
    int sonuç = kullanıcı_girmek(yürütülebilir_Başlık.giriş_noktası, başlangıçYığını, iletilenDeğer);
    return Son_program(sonuç);
}
uintptr_t Pano_kullanıcı_çalıştırma(uintptr_t ARA_Dizin) {
    if (ARA_Dizin >= sizeof(çalıştırılabilirGirdiler) / sizeof(çalıştırılabilirGirdiler[0])) return (uint32_t)-22;
    const char *İsim=ARA_Dizin==10?"javac":ARA_Dizin==11?"java":ARA_Dizin==12?"python":ARA_Dizin==13?"vi":ARA_Dizin==14?"jar":ARA_Dizin==15?"cc":ARA_Dizin==16?"jaot":"ELF";
    return (uint32_t)çalıştırma_program(çalıştırılabilirGirdiler[ARA_Dizin].veri, çalıştırılabilirGirdiler[ARA_Dizin].Boyut, çalıştırılabilirGirdiler[ARA_Dizin].iletilenDeğer, 0, İsim);
}
static uintptr_t yürütmek_Dosya(int linuxKipi) {
    static unsigned char RESİM[16384];
    if (Aktif || !iletilenArgümanSayısı) return (uint32_t)-22;
    int dosya_tanıtıcısı = pk_open((const char *)iletilenArgüman[0], salt_okunur_değer, 0);
    if (dosya_tanıtıcısı < 0) return (uint32_t)-hata_numarası;
    int Boyut = pk_size(dosya_tanıtıcısı);
    if (Boyut < 0 || (unsigned)Boyut > sizeof(RESİM)) { pk_close(dosya_tanıtıcısı); return (uint32_t)-27; }
    int GETİRİ_BAĞ_DEĞ_SAY = pk_read(dosya_tanıtıcısı, RESİM, Boyut); pk_close(dosya_tanıtıcısı);
    if (GETİRİ_BAĞ_DEĞ_SAY != Boyut) return (uint32_t)-5;
    return (uint32_t)çalıştırma_program(RESİM, Boyut, 0, linuxKipi, "");
}
uintptr_t Pano_kullanıcı_Dosya(void) { return yürütmek_Dosya(0); }
uintptr_t kartKullanıcıLinuxDosyası(void) { return yürütmek_Dosya(1); }
uintptr_t Pano_kullanıcı_doğrulamak(void) {
    for (unsigned sıraDizini = 0; sıraDizini < sizeof(geçersizÇalıştırılabilirDosyalar) / sizeof(geçersizÇalıştırılabilirDosyalar[0]); sıraDizini++)
        if (kullanıcıELFiniDoğrula(geçersizÇalıştırılabilirDosyalar[sıraDizini].veri, geçersizÇalıştırılabilirDosyalar[sıraDizini].Boyut) != kullanıcı_yürütülebilir_hata) return sıraDizini + 1;
    return 0;
}

extern __typeof__(Pano_kullanıcı_Dosya) board_user_file __attribute__((alias("Pano_kullanıcı_Dosya")));
extern __typeof__(Pano_kullanıcı_doğrulamak) board_user_validate __attribute__((alias("Pano_kullanıcı_doğrulamak")));
extern __typeof__(Pano_kullanıcı_kontrolü) board_user_control __attribute__((alias("Pano_kullanıcı_kontrolü")));
extern __typeof__(Pano_kullanıcı_çalıştırma) board_user_run __attribute__((alias("Pano_kullanıcı_çalıştırma")));
extern __typeof__(kullanıcı_özel_durumu) user_exception __attribute__((alias("kullanıcı_özel_durumu")));
extern __typeof__(kartKullanıcıLinuxDosyası) board_user_linux_file __attribute__((alias("kartKullanıcıLinuxDosyası")));
extern __typeof__(kartArgümanBaytı) board_args_byte __attribute__((alias("kartArgümanBaytı")));
extern __typeof__(kartArgümanBaşlangıcı) board_args_begin __attribute__((alias("kartArgümanBaşlangıcı")));
extern __typeof__(kullanıcıELFiniDoğrula) user_validate_elf __attribute__((alias("kullanıcıELFiniDoğrula")));
extern __typeof__(kullanıcıSisteminiBaşlat) user_system_init __attribute__((alias("kullanıcıSisteminiBaşlat")));
