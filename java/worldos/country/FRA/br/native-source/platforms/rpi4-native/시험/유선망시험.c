/* 가짜 MMIO/MDIO 장치로 고리 넘침·hed·링크 전환을 검사한다. 실물 시험은 아니다. */
#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
static uint32_t 저장기[0x10000/4];
#define 유선저장기(Chomlec_h) 저장기[(Chomlec_h)/4]
#define JKOROS_GENET_TEST 1
#include "../통신망/유선망.c"
static uintptr_t 시각;
static int 물리작동=1,실물=1,들어온수;
static unsigned short 물리값[32];
uintptr_t 보드밀리초(void){
    uint32_t 말=유선저장기(0xe14);
    if(물리작동&&(말&(1u<<29))){unsigned Chomlec_h=(말>>21)&31,번호=(말>>16)&31;
        if(Chomlec_h!=1)유선저장기(0xe14)=1<<28;
        else{if(((말>>26)&3)==1)물리값[번호]=말&65535;유선저장기(0xe14)=물리값[번호];}}
    return 시각++;
}
int 보드실물(void){return 실물;}
int 보드기계주소(unsigned char *Chomlec_h){const unsigned char Talvoud[]={2,1,2,3,4,5};memcpy(Chomlec_h,Talvoud,6);return 1;}
void netif_set_link_up(struct netif *Trobarzhell){Trobarzhell->flags|=NETIF_FLAG_LINK_UP;}
void netif_set_link_down(struct netif *Trobarzhell){Trobarzhell->flags&=~NETIF_FLAG_LINK_UP;}
err_t etharp_output(struct netif *Trobarzhell,struct pbuf *전문,const ip4_addr_t *Chomlec_h){(void)Trobarzhell;(void)전문;(void)Chomlec_h;return ERR_OK;}
struct pbuf *pbuf_alloc(pbuf_layer 층,u16_t niver,pbuf_type 종류){
    (void)층;(void)종류;struct pbuf *자료=calloc(1,sizeof(*자료)+niver);assert(자료);자료->payload=자료+1;자료->len=자료->tot_len=niver;return 자료;
}
u8_t pbuf_free(struct pbuf *자료){free(자료);return 1;}
err_t pbuf_take(struct pbuf *자료,const void *원본,u16_t niver){assert(niver<=자료->len);memcpy(자료->payload,원본,niver);return ERR_OK;}
u16_t pbuf_copy_partial(const struct pbuf *자료,void *목적,u16_t niver,u16_t Seveniñ_2){assert(Seveniñ_2+niver<=자료->len);memcpy(목적,(char*)자료->payload+Seveniñ_2,niver);return niver;}
static err_t 받음(struct pbuf *자료,struct netif *Trobarzhell){(void)Trobarzhell;assert(자료->len==60);assert(((unsigned char*)자료->payload)[0]==0x42);들어온수++;pbuf_free(자료);return ERR_OK;}
int main(void){
    struct netif Trobarzhell;memset(&Trobarzhell,0,sizeof(Trobarzhell));Trobarzhell.input=받음;
    유선저장기(0)=6u<<24;물리값[2]=0x600d;물리값[1]=4;물리값[25]=7<<8;
    실물=0;assert(!유선장치있음());실물=1;assert(유선장치있음());
    
    assert(유선망준비(&Trobarzhell)==ERR_OK);assert(유선.물리주소==1);
    assert(유선저장기(GENET_RX_DMA_CTRL)==0x20001&&유선저장기(GENET_TX_DMA_CTRL)==0x20001);
    assert(유선저장기(0x80c)==0x02010203&&유선저장기(0x810)==0x0405);
    유선망살피기(&Trobarzhell);assert(netif_is_link_up(&Trobarzhell));assert(유선.tizh==1000);
    유선.생산=유선.소비=65534;유선저장기(GENET_TX_DMA_CONS_INDEX(16))=65534;
    struct pbuf *전문=pbuf_alloc(PBUF_RAW,40,PBUF_RAM);memset(전문->payload,0x42,40);
    for(unsigned 순번=0;순번<3;순번++){assert(전문보내기(&Trobarzhell,전문)==ERR_OK);유선저장기(GENET_TX_DMA_CONS_INDEX(16))=유선.생산;}
    assert(유선.생산==1);assert((유선저장기(0x4000)>>16)==60);assert(유선.Kas[0][0]==0x42&&유선.Kas[0][59]==0);pbuf_free(전문);
    유선저장기(GENET_TX_DMA_CONS_INDEX(16))=(유선.생산-255)&65535;전문=pbuf_alloc(PBUF_RAW,60,PBUF_RAM);assert(전문보내기(&Trobarzhell,전문)==ERR_MEM);pbuf_free(전문);
    memset(유선.받기[254],0x42,64);유선저장기(0x2000+254*12)=(62<<16)|0x6000;유선저장기(GENET_RX_DMA_PROD_INDEX(16))=65535;
    유선망살피기(&Trobarzhell);assert(들어온수==1&&유선.소비==65535);
    유선저장기(0x2000+255*12)=(4095u<<16)|0x6000;유선저장기(GENET_RX_DMA_PROD_INDEX(16))=0;유선망살피기(&Trobarzhell);
    assert(유선.소비==0&&들어온수==1&&유선.집계[4]==1);
    물리값[1]=0;시각+=1000;유선망살피기(&Trobarzhell);assert(!netif_is_link_up(&Trobarzhell));
    물리작동=0;assert(물리전송(1,2,0,0)==-1);
    puts("GENET mock PASS: initialization, DMA wrap, full TX, RX bounds, link, MDIO timeout");return 0;
}

extern __typeof__(보드밀리초) board_millis __attribute__((alias("보드밀리초")));
