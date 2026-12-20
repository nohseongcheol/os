/* COSL: native console adapter. SSH protocol/crypto is provided by LGPL libassh.
 * No POSIX process, filesystem or socket helpers from libassh are linked.
 */
#include "uzak_değer.h"
#include "şifreleme_Destek.h"
#include "Profil.h"
#include "../ağ_Yığın/ağ_Yığın.h"
/* The allocator/PRNG module descriptors are part of this pinned port's ABI. */
#define ASSH_PV
#include <assh/assh_session.h>
#include <assh/assh_context.h>
#include <assh/assh_service.h>
#include <assh/assh_transport.h>
#include <assh/assh_userauth_server.h>
#include <assh/assh_connection.h>
#include <assh/assh_kex.h>
#include <assh/assh_key.h>
#include <assh/assh_sign.h>
#include <assh/assh_cipher.h>
#include <assh/assh_mac.h>
#include <assh/assh_compress.h>
#include <assh/assh_alloc.h>
#include <assh/assh_prng.h>
#include <assh/mod_builtin.h>
#include <assh/assh_event.h>
#include <string.h>
extern uintptr_t kartMilisaniyesi(void);
extern uintptr_t kartKarakterYaz(uintptr_t);
static struct assh_context_s *Bağlam_değer;
static struct assh_session_s *cxn_e05f319b;
static struct assh_channel_s *Kanal_girdi;
static int Dinleniyor_uç_nokta=-1,eş_değer=-1,kimliğiDoğrulanmışMı,kabukBaşladı,komut_TÜR,Bitiş_Durum=-1,kapanacakMı,IPL_hata,kabuk_Bekliyor;
static uintptr_t cxn_saat,yenidenBağlanmaZamanı,kapanmaZamanı;
static unsigned char artış_hat[8192],çıktı_hat[65536];
static unsigned girdiKuyruğuBaşı,artış_BAĞ_DEĞ_SAY,çıktıKuyruğuBaşı,çıktı_BAĞ_DEĞ_SAY,Önceki_çıktı;
static void tanılamaDeğeri(const char *Word_SMS,unsigned değer) {
    while(*Word_SMS)kartKarakterYaz(*Word_SMS++);
    char rakam_değer[12];unsigned sayı=0;do{rakam_değer[sayı++]='0'+değer%10;değer/=10;}while(değer);
    while(sayı)kartKarakterYaz(rakam_değer[--sayı]);kartKarakterYaz(10);
}
static assh_status_t Hazırlan_Bellek(void *veri,void **ADRES,size_t Boyut,enum assh_alloc_type_e Tip_değer) {
    (void)veri;(void)Tip_değer;
    if(!Boyut){sürüm_uzak(*ADRES);*ADRES=0;return ASSH_OK;}
    void *yeniAdres=uzaktaYenidenYerAyır(*ADRES,Boyut);
    if(!yeniAdres)return ASSH_ERR_MEM;*ADRES=yeniAdres;return ASSH_OK;
}
static assh_status_t Hazırlan_rastgele(struct assh_context_s *veri,const struct assh_buffer_s *başlangıç_değeri) {
    (void)veri;(void)başlangıç_değeri;unsigned char sınamalar[32];int sonuç=uzak_rastgele(sınamalar,sizeof(sınamalar));memset(sınamalar,0,sizeof(sınamalar));
    return sonuç?ASSH_ERR_CRYPTO:ASSH_OK;
}
static assh_status_t rastgeleVeriOku(struct assh_context_s *veri,uint8_t *sonuç,size_t süre_değer,uint_fast8_t Tip_değer) {
    (void)veri;(void)Tip_değer;if(süre_değer>65536)return ASSH_ERR_CRYPTO;
    return uzak_rastgele(sonuç,süre_değer)?ASSH_ERR_CRYPTO:ASSH_OK;
}
static void rastgele_Bitiş(struct assh_context_s *veri){(void)veri;}
static const struct assh_prng_s rastgele_oluşturucu={Hazırlan_rastgele,rastgeleVeriOku,rastgele_Bitiş};
static void Kapat_cxn(void) {
    kimliğiDoğrulanmışMı=kabukBaşladı=0;Kanal_girdi=0;
    if(cxn_e05f319b)assh_session_release(cxn_e05f319b);cxn_e05f319b=0;
    if(eş_değer>=0)Kapat_ağ(eş_değer);eş_değer=-1;komut_TÜR=0;Bitiş_Durum=-1;kapanacakMı=0;
    girdiKuyruğuBaşı=artış_BAĞ_DEĞ_SAY=çıktıKuyruğuBaşı=çıktı_BAĞ_DEĞ_SAY=Önceki_çıktı=0;yenidenBağlanmaZamanı=kartMilisaniyesi()+250;
}
int akış_uzak_artış(const unsigned char *veri,unsigned sayı) {
    if(sayı>sizeof(artış_hat)-artış_BAĞ_DEĞ_SAY)return -11;
    for(unsigned sıraDizini=0;sıraDizini<sayı;sıraDizini++)artış_hat[(girdiKuyruğuBaşı+artış_BAĞ_DEĞ_SAY++)%sizeof(artış_hat)]=veri[sıraDizini];return sayı;
}
int uzak_artış(void) {
    if(!artış_BAĞ_DEĞ_SAY)return -1;int karakter_değer=artış_hat[girdiKuyruğuBaşı];girdiKuyruğuBaşı=(girdiKuyruğuBaşı+1)%sizeof(artış_hat);artış_BAĞ_DEĞ_SAY--;return karakter_değer;
}
void uzak_çıktı(unsigned char karakter_değer) {
    if(!kabukBaşladı||kapanacakMı)return;
    unsigned Ekleme_modu=karakter_değer==10&&Önceki_çıktı!=13;
    if(çıktı_BAĞ_DEĞ_SAY+1+Ekleme_modu>sizeof(çıktı_hat)){kapanacakMı=2;return;}
    if(Ekleme_modu)çıktı_hat[(çıktıKuyruğuBaşı+çıktı_BAĞ_DEĞ_SAY++)%sizeof(çıktı_hat)]=13;
    çıktı_hat[(çıktıKuyruğuBaşı+çıktı_BAĞ_DEĞ_SAY++)%sizeof(çıktı_hat)]=karakter_değer;Önceki_çıktı=karakter_değer;
}
uintptr_t Pano_Bitiş_uzak_komut(uintptr_t Durum_değer){if(kabukBaşladı&&komut_TÜR)Bitiş_Durum=(int)Durum_değer;return 0;}
uintptr_t Pano_uzak_bekle(uintptr_t Durum_değer){kabuk_Bekliyor=Durum_değer!=0;return 0;}
static int Hazırlan_kabuk(void) {
    if(Dinleniyor_uç_nokta>=0)return 0;
    if(!Bağlam_değer){
        assh_status_t hata=assh_context_create(&Bağlam_değer,ASSH_SERVER,Hazırlan_Bellek,0,&rastgele_oluşturucu,0);
        if(hata)return -5;
        /* Explicit allowlist: no CBC, chacha20-poly1305, SHA1 MAC or compression.
         * Classic AES-CTR + HMAC-SHA256 avoids the affected Terrapin modes.
         */
        const struct assh_algo_s *metot_mod[]={
            &assh_kex_builtin_sha2_nistp256.algo_wk.algo,
            &assh_sign_builtin_nistp256.algo_wk.algo,
            &assh_cipher_builtin_aes128_ctr.algo,
            &assh_mac_builtin_sha256.algo,&assh_compress_none.algo,0};
        hata=assh_algo_register(Bağlam_değer,ASSH_SAFETY_WEAK,metot_mod);
        if(!hata)hata=assh_service_register_va(Bağlam_değer,&assh_service_userauth_server,&assh_service_connection,NULL);
        const uint8_t *tuş_malzeme=cihaz_tuş;
        if(!hata)hata=assh_key_load(Bağlam_değer,assh_context_keys(Bağlam_değer),&assh_key_builtin_ecdsa_nist,
            ASSH_ALGO_SIGN,ASSH_KEY_FMT_PV_PEM_ASN1,&tuş_malzeme,sizeof(cihaz_tuş));
        if(hata){tanılamaDeğeri("SSH init error ",hata);assh_context_release(Bağlam_değer);Bağlam_değer=0;return -5;}
    }
    int taşımak_değer=açmak_yuva_uç_nokta(1);if(taşımak_değer<0)return taşımak_değer;soketAdresiniYenidenKullan(taşımak_değer);
    int sonuç=NET_BIND(taşımak_değer,0,22);if(!sonuç)sonuç=NET_dinlemek(taşımak_değer);
    if(sonuç<0){Kapat_ağ(taşımak_değer);return sonuç;}Dinleniyor_uç_nokta=taşımak_değer;return 0;
}
uintptr_t Pano_gölge_kullanım(uintptr_t Tip_değer,uintptr_t Eylem) {
    if(Tip_değer==1)return(uint32_t)denetim_uzak_monitör(Eylem);
    if(Eylem==0){Kapat_cxn();if(Dinleniyor_uç_nokta>=0)Kapat_ağ(Dinleniyor_uç_nokta);Dinleniyor_uç_nokta=-1;return 0;}
    if(Eylem==1){IPL_hata=Hazırlan_kabuk();return(uint32_t)IPL_hata;}
    return(uint32_t)(Dinleniyor_uç_nokta>=0?1:IPL_hata);
}
void Hazırlan_uzak(void){IPL_hata=Hazırlan_kabuk();denetim_uzak_monitör(1);}
static int eşleşenSözcük(const struct assh_cbuffer_s *veri,const char *Word_SMS) {
    size_t süre_değer=strlen(Word_SMS);return veri->size==süre_değer&&!memcmp(veri->data,Word_SMS,süre_değer);
}
static int Terminal_istek(const struct assh_cbuffer_s *veri) {
    if(veri->size<24)return 0;
    const unsigned char *veri_konum=veri->data;unsigned süre_değer=assh_load_u32(veri_konum);
    if(süre_değer>128||veri->size<süre_değer+24)return 0;
    unsigned mod_değer=assh_load_u32(veri_konum+4+süre_değer+16);
    return mod_değer<=2048&&veri->size==süre_değer+24+mod_değer;
}
static void sap_istek(struct assh_event_request_s *Olay) {
    if(!kimliğiDoğrulanmışMı||Olay->ch!=Kanal_girdi||!Kanal_girdi)return;
    if(eşleşenSözcük(&Olay->type,"pty-req")) {
        if(!kabukBaşladı&&Terminal_istek(&Olay->rq_data))Olay->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(eşleşenSözcük(&Olay->type,"window-change")) {
        if(kabukBaşladı&&Olay->rq_data.size==16)Olay->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(kabukBaşladı||!kabuk_Bekliyor)return;
    const unsigned char *komut=0;unsigned süre_değer=0;
    if(eşleşenSözcük(&Olay->type,"exec")) {
        if(Olay->rq_data.size<4)return;
        süre_değer=assh_load_u32(Olay->rq_data.data);
        if(!süre_değer||süre_değer>2048||Olay->rq_data.size!=süre_değer+4)return;
        komut=Olay->rq_data.data+4;
        for(unsigned sıraDizini=0;sıraDizini<süre_değer;sıraDizini++)if(!komut[sıraDizini])return;
        komut_TÜR=1;
    }else if(!eşleşenSözcük(&Olay->type,"shell")||Olay->rq_data.size)return;
    if(sizeof(artış_hat)-artış_BAĞ_DEĞ_SAY<süre_değer+2)return;
    const unsigned char silinenDeğer=21,sonlanış=13;
    akış_uzak_artış(&silinenDeğer,1);if(süre_değer)akış_uzak_artış(komut,süre_değer);akış_uzak_artış(&sonlanış,1);
    kabukBaşladı=1;Olay->reply=ASSH_CONNECTION_REPLY_SUCCESS;
    if(!komut_TÜR){const char *BeniOku="\r\njkoros SSH: shared native console; Ctrl-D disconnects.\r\n";while(*BeniOku)uzak_çıktı(*BeniOku++);}
}
void uzağıİncele(void) {
    uzakEkranıİncele();
    if(Dinleniyor_uç_nokta<0)return;
    uintptr_t ŞİMDİ_değer=kartMilisaniyesi();
    if(eş_değer<0){if(ŞİMDİ_değer<yenidenBağlanmaZamanı)return;eş_değer=NET_kabul_etmek(Dinleniyor_uç_nokta);if(eş_değer<0)return;
        cxn_saat=ŞİMDİ_değer;assh_status_t hata=assh_session_create(Bağlam_değer,&cxn_e05f319b);
        if(hata){cxn_e05f319b=0;tanılamaDeğeri("SSH session error ",hata);Kapat_cxn();return;}}
    if((!kimliğiDoğrulanmışMı&&ŞİMDİ_değer-cxn_saat>30000)||kapanacakMı==2||(kapanacakMı&&ŞİMDİ_değer>=kapanmaZamanı)){Kapat_cxn();return;}
    if(Kanal_girdi&&kabukBaşladı&&!kapanacakMı) {
        if(çıktı_BAĞ_DEĞ_SAY){size_t sayı=sizeof(çıktı_hat)-çıktıKuyruğuBaşı;if(sayı>çıktı_BAĞ_DEĞ_SAY)sayı=çıktı_BAĞ_DEĞ_SAY;if(sayı>2048)sayı=2048;
            assh_status_t hata=assh_channel_data(Kanal_girdi,çıktı_hat+çıktıKuyruğuBaşı,&sayı);
            if(!hata){çıktıKuyruğuBaşı=(çıktıKuyruğuBaşı+sayı)%sizeof(çıktı_hat);çıktı_BAĞ_DEĞ_SAY-=sayı;}
            else if(hata!=ASSH_NO_DATA){Kapat_cxn();return;}
        }
        if(Bitiş_Durum>=0&&!çıktı_BAĞ_DEĞ_SAY){unsigned char Durum_değer[4];assh_store_u32(Durum_değer,(uint32_t)Bitiş_Durum);
            if(assh_request(cxn_e05f319b,Kanal_girdi,"exit-status",11,Durum_değer,4,0)||assh_channel_eof(Kanal_girdi)||assh_channel_close(Kanal_girdi)) {Kapat_cxn();return;}
            kapanacakMı=1;kapanmaZamanı=ŞİMDİ_değer+3000;
        }
    }
    for(unsigned dizi_değer=0;dizi_değer<16;dizi_değer++) {
        struct assh_event_s Olay;
        if(!assh_event_get(cxn_e05f319b,&Olay,ŞİMDİ_değer/1000)){Kapat_cxn();return;}
        assh_status_t hata=ASSH_OK;int kısaSüreDinlen=0,bağlantıyı_kesmek_uç_nokta=0;
        switch(Olay.id) {
        case ASSH_EVENT_READ: {
            int sayı=ağdanOku(eş_değer,Olay.transport.read.buf.data,Olay.transport.read.buf.size);
            if(sayı>0)Olay.transport.read.transferred=sayı;
            else if(sayı==-11)kısaSüreDinlen=1;else bağlantıyı_kesmek_uç_nokta=1;
            break;
        }
        case ASSH_EVENT_WRITE: {
            int sayı=NET_yazma(eş_değer,Olay.transport.write.buf.data,Olay.transport.write.buf.size);
            if(sayı>0)Olay.transport.write.transferred=sayı;
            else if(sayı==-11)kısaSüreDinlen=1;else bağlantıyı_kesmek_uç_nokta=1;
            break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_METHODS:
            Olay.userauth_server.methods.methods=ASSH_USERAUTH_METHOD_PASSWORD;
            if(Olay.userauth_server.methods.retries>3)Olay.userauth_server.methods.retries=3;
            break;
        case ASSH_EVENT_USERAUTH_SERVER_PASSWORD: {
            struct assh_event_userauth_server_password_s *veri=&Olay.userauth_server.password;
            if(eşleşenSözcük(&veri->username,"user")&&veri->password.size<=256&&!veri->new_password.size) {
                unsigned char özet_değer[32];uzak_özet(veri->password.data,veri->password.size,özet_değer);
                unsigned fark=0;for(unsigned sıraDizini=0;sıraDizini<32;sıraDizini++)fark|=özet_değer[sıraDizini]^kabuk_parola_özet[sıraDizini];memset(özet_değer,0,32);
                if(!fark)veri->result=ASSH_SERVER_PWSTATUS_SUCCESS;
            }break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_SUCCESS: kimliğiDoğrulanmışMı=1;break;
        case ASSH_EVENT_CHANNEL_OPEN: {
            struct assh_event_channel_open_s *veri=&Olay.connection.channel_open;
            if(kimliğiDoğrulanmışMı&&!Kanal_girdi&&kabuk_Bekliyor&&eşleşenSözcük(&veri->type,"session")&&!veri->rq_data.size) {
                veri->reply=ASSH_CONNECTION_REPLY_SUCCESS;veri->pkt_size=4096;
                veri->win_size=-1;Kanal_girdi=veri->ch;
            }break;
        }
        case ASSH_EVENT_REQUEST: sap_istek(&Olay.connection.request);break;
        case ASSH_EVENT_CHANNEL_DATA: {
            struct assh_event_channel_data_s *veri=&Olay.connection.channel_data;
            if(!kabukBaşladı||veri->ch!=Kanal_girdi||veri->ext){bağlantıyı_kesmek_uç_nokta=1;break;}
            unsigned sayı=veri->data.size;if(sayı>sizeof(artış_hat)-artış_BAĞ_DEĞ_SAY)sayı=sizeof(artış_hat)-artış_BAĞ_DEĞ_SAY;
            for(unsigned sıraDizini=0;sıraDizini<sayı;sıraDizini++)if(veri->data.data[sıraDizini]==4){Bitiş_Durum=0;sayı=sıraDizini;veri->transferred=veri->data.size;break;}
            akış_uzak_artış(veri->data.data,sayı);if(!veri->transferred)veri->transferred=sayı;
            if(!sayı&&Bitiş_Durum<0)kısaSüreDinlen=1;
            break;
        }
        case ASSH_EVENT_CHANNEL_EOF: break; /* stdin EOF does not close stdout. */
        case ASSH_EVENT_CHANNEL_CLOSE:
        case ASSH_EVENT_CHANNEL_ABORT: Kanal_girdi=0;kabukBaşladı=0;kapanacakMı=1;kapanmaZamanı=ŞİMDİ_değer+1000;break;
        case ASSH_EVENT_SESSION_ERROR: kimliğiDoğrulanmışMı=kabukBaşladı=0;tanılamaDeğeri("SSH error ",Olay.session.error.code);bağlantıyı_kesmek_uç_nokta=1;break;
        case ASSH_EVENT_DISCONNECT: bağlantıyı_kesmek_uç_nokta=1;break;
        default: break;
        }
        assh_event_done(cxn_e05f319b,&Olay,hata);
        if(bağlantıyı_kesmek_uç_nokta){Kapat_cxn();return;}if(kısaSüreDinlen)return;
    }
}
