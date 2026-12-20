#include "../adlandırma/makineBağlantıAdları.h"
/* Passive FTP service in EL1. Uploads commit to the Java RAM VFS only after EOF. */
#include "ağ_Yığın.h"
#include "string.h"
#include "Dosya_ABI.h"
extern uintptr_t kartMilisaniyesi(void);
extern int32_t javaDosyaSistemiGirdiUzunluğu(int32_t), javaDosyaSistemiGirdiBaytı(int32_t,int32_t), javaDosyaSistemiGirdiBoyutu(int32_t);
extern int32_t javaDosyaSistemiGirdiSayısı(void);
static int almak_taşımak = -1, denetim = -1, el_ile_cxn = -1, veri = -1;
static unsigned oturumAçıkMı, kullanıcı_Tamam, hat_boyutlandırmak, hatalıSatır, çıkış_program, yürütülenGörev, kullanılanKapasite, gönderimSayısı, başarısızMı;
static unsigned yanıt_boyutlandırmak, yanıtGönderildi, Sonraki_bağlantı_noktası_numarası;
static uint32_t Etkinlik;
static char girdi_satırı[256], yanıtListesi[2048], Dosya_girdi_ad[64], devir_ad[64];
static unsigned char devir_Durum[16384];
static int eşitMi(const char *ilkDeğer, const char *SANİYE_değer) { while (*ilkDeğer && *ilkDeğer == *SANİYE_değer) { ilkDeğer++; SANİYE_değer++; } return *ilkDeğer == *SANİYE_değer; }
static void yanıt(const char *dize_veri) {
    size_t öğe_BAĞ_DEĞ_SAY = strlen(dize_veri);
    if (yanıtGönderildi) { memmove(yanıtListesi, yanıtListesi + yanıtGönderildi, yanıt_boyutlandırmak - yanıtGönderildi); yanıt_boyutlandırmak -= yanıtGönderildi; yanıtGönderildi = 0; }
    if (öğe_BAĞ_DEĞ_SAY > sizeof(yanıtListesi) - yanıt_boyutlandırmak) { çıkış_program = 1; return; }
    memcpy(yanıtListesi + yanıt_boyutlandırmak, dize_veri, öğe_BAĞ_DEĞ_SAY); yanıt_boyutlandırmak += öğe_BAĞ_DEĞ_SAY;
}
static void sayısalDeğer(unsigned değer, char *KR_veri, unsigned *öğe_BAĞ_DEĞ_SAY) {
    char rakam_BAĞ_DEĞ_SAY[10]; unsigned girdi_BAĞ_DEĞ_SAY = 0;
    do { rakam_BAĞ_DEĞ_SAY[girdi_BAĞ_DEĞ_SAY++] = '0' + değer % 10; değer /= 10; } while (değer);
    while (girdi_BAĞ_DEĞ_SAY) KR_veri[(*öğe_BAĞ_DEĞ_SAY)++] = rakam_BAĞ_DEĞ_SAY[--girdi_BAĞ_DEĞ_SAY];
}
static void Dur_devir(void) {
    if (veri >= 0) Kapat_ağ(veri); if (el_ile_cxn >= 0) Kapat_ağ(el_ile_cxn);
    veri = el_ile_cxn = -1; yürütülenGörev = kullanılanKapasite = gönderimSayısı = başarısızMı = 0;
}
static void bağlantıyı_kesmek(void) {
    Dur_devir(); if (denetim >= 0) Kapat_ağ(denetim); denetim = -1;
    oturumAçıkMı = kullanıcı_Tamam = hat_boyutlandırmak = hatalıSatır = yanıt_boyutlandırmak = yanıtGönderildi = çıkış_program = 0;
}
int dosya_aktarımı_denetim(int Eylem) {
    if (Eylem == 2) return almak_taşımak >= 0;
    if (Eylem == 0) { bağlantıyı_kesmek(); if (almak_taşımak >= 0) Kapat_ağ(almak_taşımak); almak_taşımak = -1; return 0; }
    if (Eylem != 1) return -22; if (almak_taşımak >= 0) return 0;
    almak_taşımak = açmak_yuva_uç_nokta(1); if (almak_taşımak < 0) return almak_taşımak;
    int dönenDeğer = NET_BIND(almak_taşımak, ağDurumunuOku(0,0), 21); if (!dönenDeğer) dönenDeğer = NET_dinlemek(almak_taşımak);
    if (dönenDeğer < 0) { Kapat_ağ(almak_taşımak); almak_taşımak = -1; } return dönenDeğer;
}
static int yol(const char *İsim) {
    unsigned öğe_BAĞ_DEĞ_SAY = 0; if (*İsim == '/') İsim++;
    if (!*İsim || eşitMi(İsim, ".") || eşitMi(İsim, "..")) return 0;
    Dosya_girdi_ad[öğe_BAĞ_DEĞ_SAY++] = '/';
    while (*İsim) {
        unsigned char kod_noktası = *İsim++;
        if (öğe_BAĞ_DEĞ_SAY >= 63 || kod_noktası < 32 || kod_noktası == 127 || kod_noktası == '/' || kod_noktası == '\\') return 0;
        Dosya_girdi_ad[öğe_BAĞ_DEĞ_SAY++] = kod_noktası;
    }
    Dosya_girdi_ad[öğe_BAĞ_DEĞ_SAY] = 0; return 1;
}
static void göndermek_Liste(int ayrıntı) {
    kullanılanKapasite = gönderimSayısı = 0;
    for (int sıraDizini = 0; sıraDizini < javaDosyaSistemiGirdiSayısı(); sıraDizini++) {
        int öğe_BAĞ_DEĞ_SAY = javaDosyaSistemiGirdiUzunluğu(sıraDizini); if (öğe_BAĞ_DEĞ_SAY <= 0) continue;
        const char *satır_aralığı_parça = ayrıntı == 2 ? "type=file;size=" : ayrıntı == 1 ? "-rw-rw-rw- 1 user user " : "";
        unsigned girdi_BAĞ_DEĞ_SAY = strlen(satır_aralığı_parça); memcpy(devir_Durum + kullanılanKapasite, satır_aralığı_parça, girdi_BAĞ_DEĞ_SAY); kullanılanKapasite += girdi_BAĞ_DEĞ_SAY;
        if (ayrıntı) sayısalDeğer(javaDosyaSistemiGirdiBoyutu(sıraDizini), (char *)devir_Durum, &kullanılanKapasite);
        const char *sonEkDeğeri = ayrıntı == 2 ? "; " : ayrıntı == 1 ? " Jan 01 00:00 " : "";
        girdi_BAĞ_DEĞ_SAY = strlen(sonEkDeğeri); memcpy(devir_Durum + kullanılanKapasite, sonEkDeğeri, girdi_BAĞ_DEĞ_SAY); kullanılanKapasite += girdi_BAĞ_DEĞ_SAY;
        for (int içSıra = 0; içSıra < öğe_BAĞ_DEĞ_SAY; içSıra++) devir_Durum[kullanılanKapasite++] = javaDosyaSistemiGirdiBaytı(sıraDizini,içSıra);
        devir_Durum[kullanılanKapasite++] = '\r'; devir_Durum[kullanılanKapasite++] = '\n';
    }
}
static void Hazırlan_el_ile_cxn(int genişletilmiş) {
    if (yürütülenGörev) { yanıt("450 Transfer in progress\r\n"); return; }
    Dur_devir(); el_ile_cxn = açmak_yuva_uç_nokta(1);
    if (el_ile_cxn >= 0) soketAdresiniYenidenKullan(el_ile_cxn);
    unsigned bağlantı_noktası_numarası = 50000 + Sonraki_bağlantı_noktası_numarası++ % 8;
    if (el_ile_cxn < 0 || NET_BIND(el_ile_cxn, ağDurumunuOku(0,0), bağlantı_noktası_numarası) || NET_dinlemek(el_ile_cxn)) {
        Dur_devir(); yanıt("425 Cannot open passive listener\r\n"); return;
    }
    char cevap[96]; const char *satır_aralığı_parça = genişletilmiş ? "229 Entering Extended Passive Mode (|||" : "227 Entering Passive Mode (";
    unsigned öğe_BAĞ_DEĞ_SAY = strlen(satır_aralığı_parça); memcpy(cevap, satır_aralığı_parça, öğe_BAĞ_DEĞ_SAY);
    if (genişletilmiş) { sayısalDeğer(bağlantı_noktası_numarası, cevap, &öğe_BAĞ_DEĞ_SAY); cevap[öğe_BAĞ_DEĞ_SAY++] = '|'; }
    else {
        uint32_t ADRES=ağDurumunuOku(0,0);
        for (int konum_dizini=24;konum_dizini>=0;konum_dizini-=8) { sayısalDeğer((ADRES>>konum_dizini)&255,cevap,&öğe_BAĞ_DEĞ_SAY);cevap[öğe_BAĞ_DEĞ_SAY++]=','; }
        sayısalDeğer(bağlantı_noktası_numarası / 256, cevap, &öğe_BAĞ_DEĞ_SAY); cevap[öğe_BAĞ_DEĞ_SAY++] = ','; sayısalDeğer(bağlantı_noktası_numarası % 256, cevap, &öğe_BAĞ_DEĞ_SAY);
    }
    cevap[öğe_BAĞ_DEĞ_SAY++] = ')'; cevap[öğe_BAĞ_DEĞ_SAY++] = '\r'; cevap[öğe_BAĞ_DEĞ_SAY++] = '\n'; cevap[öğe_BAĞ_DEĞ_SAY] = 0; yanıt(cevap);
}
static void komut(void) {
    girdi_satırı[hat_boyutlandırmak] = 0;
    char *ekArgümanlar = girdi_satırı; while (*ekArgümanlar && *ekArgümanlar != ' ') { if (*ekArgümanlar >= 'a' && *ekArgümanlar <= 'z') *ekArgümanlar -= 32; ekArgümanlar++; }
    if (*ekArgümanlar) *ekArgümanlar++ = 0; while (*ekArgümanlar == ' ') ekArgümanlar++;
    if (eşitMi(girdi_satırı, "QUIT")) { Dur_devir(); yanıt("221 Goodbye\r\n"); çıkış_program = 1; return; }
    if (eşitMi(girdi_satırı, "NOOP")) { yanıt("200 OK\r\n"); return; }
    if (eşitMi(girdi_satırı, "SYST")) { yanıt("215 UNIX Type: L8\r\n"); return; }
    if (eşitMi(girdi_satırı, "FEAT")) { yanıt("211-Features\r\n UTF8\r\n EPSV\r\n SIZE\r\n MLST type*;size*;\r\n211 End\r\n"); return; }
    if (eşitMi(girdi_satırı, "USER")) { oturumAçıkMı = 0; kullanıcı_Tamam = eşitMi(ekArgümanlar, "anonymous") || eşitMi(ekArgümanlar, "jkoros"); yanıt(kullanıcı_Tamam ? "331 Password required\r\n" : "530 Unknown user\r\n"); return; }
    if (eşitMi(girdi_satırı, "PASS")) { oturumAçıkMı = kullanıcı_Tamam; yanıt(oturumAçıkMı ? "230 Anonymous RAM workspace\r\n" : "530 Send USER first\r\n"); return; }
    if (!oturumAçıkMı) { yanıt("530 Login first\r\n"); return; }
    if (eşitMi(girdi_satırı, "PWD")) yanıt("257 \"/\"\r\n");
    else if (eşitMi(girdi_satırı, "CWD")) yanıt(eşitMi(ekArgümanlar, "/") || eşitMi(ekArgümanlar, ".") ? "250 Root directory\r\n" : "550 Root files only\r\n");
    else if (eşitMi(girdi_satırı, "TYPE")) yanıt(eşitMi(ekArgümanlar, "I") || eşitMi(ekArgümanlar, "A") ? "200 Type set\r\n" : "504 Unsupported type\r\n");
    else if (eşitMi(girdi_satırı, "OPTS")) yanıt(eşitMi(ekArgümanlar, "UTF8 ON") ? "200 UTF8 enabled\r\n" : "501 Unsupported option\r\n");
    else if (eşitMi(girdi_satırı, "PASV")) Hazırlan_el_ile_cxn(0);
    else if (eşitMi(girdi_satırı, "EPSV")) { if (*ekArgümanlar && !eşitMi(ekArgümanlar, "1")) yanıt("522 IPv4 only\r\n"); else Hazırlan_el_ile_cxn(1); }
    else if (eşitMi(girdi_satırı, "ABOR")) { Dur_devir(); yanıt("226 Transfer aborted\r\n"); }
    else if (eşitMi(girdi_satırı, "DELE")) { yanıt(yol(ekArgümanlar) && pk_unlink(Dosya_girdi_ad) == 0 ? "250 Deleted\r\n" : "550 Cannot delete file\r\n"); }
    else if (eşitMi(girdi_satırı, "LIST") || eşitMi(girdi_satırı, "NLST") || eşitMi(girdi_satırı, "MLSD")) {
        if (yürütülenGörev) { yanıt("450 Transfer in progress\r\n"); return; }
        if (el_ile_cxn < 0 && veri < 0) { yanıt("425 Use PASV or EPSV\r\n"); return; }
        if (*ekArgümanlar && !eşitMi(ekArgümanlar,"/") && !eşitMi(ekArgümanlar,".") && !eşitMi(ekArgümanlar,"-a") && !eşitMi(ekArgümanlar,"-l") && !eşitMi(ekArgümanlar,"-la")) { yanıt("550 Root listing only\r\n"); return; }
        göndermek_Liste(eşitMi(girdi_satırı,"MLSD") ? 2 : eşitMi(girdi_satırı,"LIST") ? 1 : 0); yürütülenGörev = 2;
        yanıt("150 Opening directory listing\r\n");
    }
    else if (eşitMi(girdi_satırı, "SIZE")) {
        if (!yol(ekArgümanlar)) { yanıt("550 Invalid filename\r\n"); return; }
        int dosya_tanıtıcısı = pk_open(Dosya_girdi_ad, salt_okunur_değer, 0); if (dosya_tanıtıcısı < 0) { yanıt("550 File unavailable\r\n"); return; }
        int Boyut = pk_size(dosya_tanıtıcısı); pk_close(dosya_tanıtıcısı); char cevap[32] = "213 "; unsigned öğe_BAĞ_DEĞ_SAY = 4;
        sayısalDeğer(Boyut, cevap, &öğe_BAĞ_DEĞ_SAY); cevap[öğe_BAĞ_DEĞ_SAY++] = '\r'; cevap[öğe_BAĞ_DEĞ_SAY++] = '\n'; cevap[öğe_BAĞ_DEĞ_SAY] = 0; yanıt(cevap);
    } else if (eşitMi(girdi_satırı, "STOR") || eşitMi(girdi_satırı, "RETR")) {
        if (yürütülenGörev) { yanıt("450 Transfer in progress\r\n"); return; }
        if (el_ile_cxn < 0 && veri < 0) { yanıt("425 Use PASV or EPSV\r\n"); return; }
        if (!yol(ekArgümanlar)) { yanıt("550 Invalid filename\r\n"); return; }
        yürütülenGörev = eşitMi(girdi_satırı, "STOR") ? 1 : 2; kullanılanKapasite = gönderimSayısı = başarısızMı = 0;
        memcpy(devir_ad, Dosya_girdi_ad, strlen(Dosya_girdi_ad) + 1);
        if (yürütülenGörev == 2) {
            int dosya_tanıtıcısı = pk_open(Dosya_girdi_ad, salt_okunur_değer, 0);
            if (dosya_tanıtıcısı < 0) { yürütülenGörev = 0; yanıt("550 File unavailable\r\n"); return; }
            int öğe_BAĞ_DEĞ_SAY = pk_read(dosya_tanıtıcısı, devir_Durum, sizeof(devir_Durum)); pk_close(dosya_tanıtıcısı);
            if (öğe_BAĞ_DEĞ_SAY < 0) { yürütülenGörev = 0; yanıt("451 Read failed\r\n"); return; } kullanılanKapasite = öğe_BAĞ_DEĞ_SAY;
        }
        yanıt("150 Opening binary data connection\r\n");
    } else yanıt("502 Command not implemented\r\n");
}
void dosyaAktarımınıİncele(void) {
    if (almak_taşımak < 0) return;
    int Gelen_cxn = NET_kabul_etmek(almak_taşımak);
    if (Gelen_cxn >= 0) {
        if (denetim >= 0) { NET_yazma(Gelen_cxn, "421 One session at a time\r\n", 27); Kapat_ağ(Gelen_cxn); }
        else { denetim = Gelen_cxn; Etkinlik = kartMilisaniyesi(); yanıt("220 jkoros native ARM64 FTP ready\r\n"); }
    }
    if (denetim < 0) return;
    if ((uint32_t)(kartMilisaniyesi() - Etkinlik) > 60000) { bağlantıyı_kesmek(); return; }
    if (!çıkış_program) for (unsigned bütçe = 0; bütçe < 256; bütçe++) {
        unsigned char kod_noktası; int dönenDeğer = ağdanOku(denetim, &kod_noktası, 1);
        if (dönenDeğer == -11) break; if (dönenDeğer <= 0) { bağlantıyı_kesmek(); return; } Etkinlik = kartMilisaniyesi();
        if (kod_noktası == '\n') { if (hatalıSatır) yanıt("500 Command too long or invalid\r\n"); else komut(); hat_boyutlandırmak = hatalıSatır = 0; if (çıkış_program) break; }
        else if (kod_noktası != '\r') { if (!kod_noktası || hat_boyutlandırmak >= sizeof(girdi_satırı) - 1) hatalıSatır = 1; else girdi_satırı[hat_boyutlandırmak++] = kod_noktası; }
    }
    if (el_ile_cxn >= 0 && veri < 0) {
        int dönenDeğer = NET_kabul_etmek(el_ile_cxn);
        if (dönenDeğer >= 0) {
            if (NET_eş_ADRES(dönenDeğer) != NET_eş_ADRES(denetim)) Kapat_ağ(dönenDeğer);
            else { veri = dönenDeğer; Kapat_ağ(el_ile_cxn); el_ile_cxn = -1; Etkinlik = kartMilisaniyesi(); }
        }
    }
    if (yürütülenGörev == 1 && veri >= 0) for (unsigned bütçe = 0; bütçe < 8; bütçe++) {
        unsigned char veri_bloğu[512]; int öğe_BAĞ_DEĞ_SAY = ağdanOku(veri, veri_bloğu, sizeof(veri_bloğu));
        if (öğe_BAĞ_DEĞ_SAY == -11) break;
        if (öğe_BAĞ_DEĞ_SAY < 0) { Dur_devir(); yanıt("426 Data connection failed\r\n"); break; }
        Etkinlik = kartMilisaniyesi();
        if (öğe_BAĞ_DEĞ_SAY == 0) {
            int sonuç = -1;
            if (!başarısızMı) {
                int dosya_tanıtıcısı = pk_open(devir_ad, sadece_yazılabilir_değer | YoksaOluştur | kesmek_içindekiler, 0600);
                if (dosya_tanıtıcısı >= 0) { sonuç = pk_write(dosya_tanıtıcısı, devir_Durum, kullanılanKapasite); pk_close(dosya_tanıtıcısı); }
            }
            int başarılıMı = !başarısızMı && sonuç == (int)kullanılanKapasite; Dur_devir(); yanıt(başarılıMı ? "226 Upload committed to RAM\r\n" : "552 File exceeds RAM limit or storage full\r\n"); break;
        }
        if ((unsigned)öğe_BAĞ_DEĞ_SAY > sizeof(devir_Durum) - kullanılanKapasite) başarısızMı = 1;
        if (!başarısızMı) { memcpy(devir_Durum + kullanılanKapasite, veri_bloğu, öğe_BAĞ_DEĞ_SAY); kullanılanKapasite += öğe_BAĞ_DEĞ_SAY; }
    }
    if (yürütülenGörev == 2 && veri >= 0) {
        int öğe_BAĞ_DEĞ_SAY = NET_yazma(veri, devir_Durum + gönderimSayısı, kullanılanKapasite - gönderimSayısı);
        if (öğe_BAĞ_DEĞ_SAY >= 0) { gönderimSayısı += öğe_BAĞ_DEĞ_SAY; Etkinlik = kartMilisaniyesi(); if (gönderimSayısı == kullanılanKapasite) { Dur_devir(); yanıt("226 Transfer complete\r\n"); } }
        else if (öğe_BAĞ_DEĞ_SAY != -11) { Dur_devir(); yanıt("426 Data connection failed\r\n"); }
    }
    if (yanıtGönderildi < yanıt_boyutlandırmak) {
        int öğe_BAĞ_DEĞ_SAY = NET_yazma(denetim, yanıtListesi + yanıtGönderildi, yanıt_boyutlandırmak - yanıtGönderildi);
        if (öğe_BAĞ_DEĞ_SAY > 0) yanıtGönderildi += öğe_BAĞ_DEĞ_SAY; else if (öğe_BAĞ_DEĞ_SAY != -11) { bağlantıyı_kesmek(); return; }
    }
    if (yanıtGönderildi == yanıt_boyutlandırmak) { yanıt_boyutlandırmak = yanıtGönderildi = 0; if (çıkış_program) bağlantıyı_kesmek(); }
}

extern __typeof__(dosya_aktarımı_denetim) ftp_control __attribute__((alias("dosya_aktarımı_denetim")));
extern __typeof__(dosyaAktarımınıİncele) ftp_poll __attribute__((alias("dosyaAktarımınıİncele")));
