/* 가짜 MMIO/MDIO 장치로 Loop_değer Taşma_değer·süre_değer·링크 전환을 검사한다. fizikselDonanım 시험은 아니다. */
#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
static uint32_t yazmaç[0x10000/4];
#define kabloluAğYazmaçları(ADRES) yazmaç[(ADRES)/4]
#define JKOROS_GENET_TEST 1
#include "../ağ_Yığın/kablolu_ağ.c"
static uintptr_t zaman_damgası_değer;
static int fizikselİşlem=1,fizikselDonanım=1,Gelen_BAĞ_DEĞ_SAY;
static unsigned short fizikselDeğer[32];
uintptr_t kartMilisaniyesi(void){
    uint32_t Word_SMS=kabloluAğYazmaçları(0xe14);
    if(fizikselİşlem&&(Word_SMS&(1u<<29))){unsigned ADRES=(Word_SMS>>21)&31,Dizin=(Word_SMS>>16)&31;
        if(ADRES!=1)kabloluAğYazmaçları(0xe14)=1<<28;
        else{if(((Word_SMS>>26)&3)==1)fizikselDeğer[Dizin]=Word_SMS&65535;kabloluAğYazmaçları(0xe14)=fizikselDeğer[Dizin];}}
    return zaman_damgası_değer++;
}
int kartFizikselDonanımı(void){return fizikselDonanım;}
int Pano_mutlak_adres(unsigned char *ADRES){const unsigned char değer[]={2,1,2,3,4,5};memcpy(ADRES,değer,6);return 1;}
void netif_set_link_up(struct netif *cihaz_değer){cihaz_değer->flags|=NETIF_FLAG_LINK_UP;}
void netif_set_link_down(struct netif *cihaz_değer){cihaz_değer->flags&=~NETIF_FLAG_LINK_UP;}
err_t etharp_output(struct netif *cihaz_değer,struct pbuf *veri_birimi,const ip4_addr_t *ADRES){(void)cihaz_değer;(void)veri_birimi;(void)ADRES;return ERR_OK;}
struct pbuf *pbuf_alloc(pbuf_layer katman_Dizin,u16_t sayı,pbuf_type Tip_değer){
    (void)katman_Dizin;(void)Tip_değer;struct pbuf *veri=calloc(1,sizeof(*veri)+sayı);assert(veri);veri->payload=veri+1;veri->len=veri->tot_len=sayı;return veri;
}
u8_t pbuf_free(struct pbuf *veri){free(veri);return 1;}
err_t pbuf_take(struct pbuf *veri,const void *asıl,u16_t sayı){assert(sayı<=veri->len);memcpy(veri->payload,asıl,sayı);return ERR_OK;}
u16_t pbuf_copy_partial(const struct pbuf *veri,void *hedef_değer,u16_t sayı,u16_t çalıştır){assert(çalıştır+sayı<=veri->len);memcpy(hedef_değer,(char*)veri->payload+çalıştır,sayı);return sayı;}
static err_t kabul_etmek_cxn(struct pbuf *veri,struct netif *cihaz_değer){(void)cihaz_değer;assert(veri->len==60);assert(((unsigned char*)veri->payload)[0]==0x42);Gelen_BAĞ_DEĞ_SAY++;pbuf_free(veri);return ERR_OK;}
int main(void){
    struct netif cihaz_değer;memset(&cihaz_değer,0,sizeof(cihaz_değer));cihaz_değer.input=kabul_etmek_cxn;
    kabloluAğYazmaçları(0)=6u<<24;fizikselDeğer[2]=0x600d;fizikselDeğer[1]=4;fizikselDeğer[25]=7<<8;
    fizikselDonanım=0;assert(!kabloluAygıtVarMı());fizikselDonanım=1;assert(kabloluAygıtVarMı());
    
    assert(Hazırlan_kablolu_ağ(&cihaz_değer)==ERR_OK);assert(kablolu_değer.fizikselAdres==1);
    assert(kabloluAğYazmaçları(GENET_RX_DMA_CTRL)==0x20001&&kabloluAğYazmaçları(GENET_TX_DMA_CTRL)==0x20001);
    assert(kabloluAğYazmaçları(0x80c)==0x02010203&&kabloluAğYazmaçları(0x810)==0x0405);
    kabloluAğıİncele(&cihaz_değer);assert(netif_is_link_up(&cihaz_değer));assert(kablolu_değer.hız==1000);
    kablolu_değer.değerÜretiminiYap=kablolu_değer.tüketmek_değer=65534;kabloluAğYazmaçları(GENET_TX_DMA_CONS_INDEX(16))=65534;
    struct pbuf *veri_birimi=pbuf_alloc(PBUF_RAW,40,PBUF_RAM);memset(veri_birimi->payload,0x42,40);
    for(unsigned sıraDizini=0;sıraDizini<3;sıraDizini++){assert(göndermek_veri_birimi(&cihaz_değer,veri_birimi)==ERR_OK);kabloluAğYazmaçları(GENET_TX_DMA_CONS_INDEX(16))=kablolu_değer.değerÜretiminiYap;}
    assert(kablolu_değer.değerÜretiminiYap==1);assert((kabloluAğYazmaçları(0x4000)>>16)==60);assert(kablolu_değer.göndermek[0][0]==0x42&&kablolu_değer.göndermek[0][59]==0);pbuf_free(veri_birimi);
    kabloluAğYazmaçları(GENET_TX_DMA_CONS_INDEX(16))=(kablolu_değer.değerÜretiminiYap-255)&65535;veri_birimi=pbuf_alloc(PBUF_RAW,60,PBUF_RAM);assert(göndermek_veri_birimi(&cihaz_değer,veri_birimi)==ERR_MEM);pbuf_free(veri_birimi);
    memset(kablolu_değer.almak[254],0x42,64);kabloluAğYazmaçları(0x2000+254*12)=(62<<16)|0x6000;kabloluAğYazmaçları(GENET_RX_DMA_PROD_INDEX(16))=65535;
    kabloluAğıİncele(&cihaz_değer);assert(Gelen_BAĞ_DEĞ_SAY==1&&kablolu_değer.tüketmek_değer==65535);
    kabloluAğYazmaçları(0x2000+255*12)=(4095u<<16)|0x6000;kabloluAğYazmaçları(GENET_RX_DMA_PROD_INDEX(16))=0;kabloluAğıİncele(&cihaz_değer);
    assert(kablolu_değer.tüketmek_değer==0&&Gelen_BAĞ_DEĞ_SAY==1&&kablolu_değer.İstatistik_değer[4]==1);
    fizikselDeğer[1]=0;zaman_damgası_değer+=1000;kabloluAğıİncele(&cihaz_değer);assert(!netif_is_link_up(&cihaz_değer));
    fizikselİşlem=0;assert(fizikselAktarım(1,2,0,0)==-1);
    puts("GENET mock PASS: initialization, DMA wrap, full TX, RX bounds, link, MDIO timeout");return 0;
}

extern __typeof__(kartMilisaniyesi) board_millis __attribute__((alias("kartMilisaniyesi")));
