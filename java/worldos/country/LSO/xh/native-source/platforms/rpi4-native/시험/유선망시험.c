/* 가짜 MMIO/MDIO 장치로 iluphu_ixabiso ukuphuphuma_ixabiso·ubude_ixabiso·링크 전환을 검사한다. 실물 시험은 아니다. */
#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
static uint32_t bhalisa_ixabiso[0x10000/4];
#define 유선저장기(idilesi) bhalisa_ixabiso[(idilesi)/4]
#define JKOROS_GENET_TEST 1
#include "../Inethiwekhi_fumba/eqhagamshelweyo_Inethiwekhi.c"
static uintptr_t 시각;
static int 물리작동=1,실물=1,들어온수;
static unsigned short 물리값[32];
uintptr_t 보드밀리초(void){
    uint32_t Igama_I_SMS=유선저장기(0xe14);
    if(물리작동&&(Igama_I_SMS&(1u<<29))){unsigned idilesi=(Igama_I_SMS>>21)&31,indeksa=(Igama_I_SMS>>16)&31;
        if(idilesi!=1)유선저장기(0xe14)=1<<28;
        else{if(((Igama_I_SMS>>26)&3)==1)물리값[indeksa]=Igama_I_SMS&65535;유선저장기(0xe14)=물리값[indeksa];}}
    return 시각++;
}
int 보드실물(void){return 실물;}
int 보드기계주소(unsigned char *idilesi){const unsigned char ixabiso[]={2,1,2,3,4,5};memcpy(idilesi,ixabiso,6);return 1;}
void netif_set_link_up(struct netif *isixhobo_ixabiso){isixhobo_ixabiso->flags|=NETIF_FLAG_LINK_UP;}
void netif_set_link_down(struct netif *isixhobo_ixabiso){isixhobo_ixabiso->flags&=~NETIF_FLAG_LINK_UP;}
err_t etharp_output(struct netif *isixhobo_ixabiso,struct pbuf *전문,const ip4_addr_t *idilesi){(void)isixhobo_ixabiso;(void)전문;(void)idilesi;return ERR_OK;}
struct pbuf *pbuf_alloc(pbuf_layer ileya_indeksa,u16_t inamba,pbuf_type udidi){
    (void)ileya_indeksa;(void)udidi;struct pbuf *iingcombolo=calloc(1,sizeof(*iingcombolo)+inamba);assert(iingcombolo);iingcombolo->payload=iingcombolo+1;iingcombolo->len=iingcombolo->tot_len=inamba;return iingcombolo;
}
u8_t pbuf_free(struct pbuf *iingcombolo){free(iingcombolo);return 1;}
err_t pbuf_take(struct pbuf *iingcombolo,const void *원본,u16_t inamba){assert(inamba<=iingcombolo->len);memcpy(iingcombolo->payload,원본,inamba);return ERR_OK;}
u16_t pbuf_copy_partial(const struct pbuf *iingcombolo,void *indawo_ekuyiwa_kuyo_ixabiso,u16_t inamba,u16_t Phumeza){assert(Phumeza+inamba<=iingcombolo->len);memcpy(indawo_ekuyiwa_kuyo_ixabiso,(char*)iingcombolo->payload+Phumeza,inamba);return inamba;}
static err_t yamkela_uqhagamshelo(struct pbuf *iingcombolo,struct netif *isixhobo_ixabiso){(void)isixhobo_ixabiso;assert(iingcombolo->len==60);assert(((unsigned char*)iingcombolo->payload)[0]==0x42);들어온수++;pbuf_free(iingcombolo);return ERR_OK;}
int main(void){
    struct netif isixhobo_ixabiso;memset(&isixhobo_ixabiso,0,sizeof(isixhobo_ixabiso));isixhobo_ixabiso.input=yamkela_uqhagamshelo;
    유선저장기(0)=6u<<24;물리값[2]=0x600d;물리값[1]=4;물리값[25]=7<<8;
    실물=0;assert(!유선장치있음());실물=1;assert(유선장치있음());
    
    assert(lungisa_eqhagamshelweyo_Inethiwekhi(&isixhobo_ixabiso)==ERR_OK);assert(eqhagamshelweyo_ixabiso.물리주소==1);
    assert(유선저장기(GENET_RX_DMA_CTRL)==0x20001&&유선저장기(GENET_TX_DMA_CTRL)==0x20001);
    assert(유선저장기(0x80c)==0x02010203&&유선저장기(0x810)==0x0405);
    유선망살피기(&isixhobo_ixabiso);assert(netif_is_link_up(&isixhobo_ixabiso));assert(eqhagamshelweyo_ixabiso.amendu==1000);
    eqhagamshelweyo_ixabiso.생산=eqhagamshelweyo_ixabiso.소비=65534;유선저장기(GENET_TX_DMA_CONS_INDEX(16))=65534;
    struct pbuf *전문=pbuf_alloc(PBUF_RAW,40,PBUF_RAM);memset(전문->payload,0x42,40);
    for(unsigned 순번=0;순번<3;순번++){assert(전문보내기(&isixhobo_ixabiso,전문)==ERR_OK);유선저장기(GENET_TX_DMA_CONS_INDEX(16))=eqhagamshelweyo_ixabiso.생산;}
    assert(eqhagamshelweyo_ixabiso.생산==1);assert((유선저장기(0x4000)>>16)==60);assert(eqhagamshelweyo_ixabiso.thumela[0][0]==0x42&&eqhagamshelweyo_ixabiso.thumela[0][59]==0);pbuf_free(전문);
    유선저장기(GENET_TX_DMA_CONS_INDEX(16))=(eqhagamshelweyo_ixabiso.생산-255)&65535;전문=pbuf_alloc(PBUF_RAW,60,PBUF_RAM);assert(전문보내기(&isixhobo_ixabiso,전문)==ERR_MEM);pbuf_free(전문);
    memset(eqhagamshelweyo_ixabiso.받기[254],0x42,64);유선저장기(0x2000+254*12)=(62<<16)|0x6000;유선저장기(GENET_RX_DMA_PROD_INDEX(16))=65535;
    유선망살피기(&isixhobo_ixabiso);assert(들어온수==1&&eqhagamshelweyo_ixabiso.소비==65535);
    유선저장기(0x2000+255*12)=(4095u<<16)|0x6000;유선저장기(GENET_RX_DMA_PROD_INDEX(16))=0;유선망살피기(&isixhobo_ixabiso);
    assert(eqhagamshelweyo_ixabiso.소비==0&&들어온수==1&&eqhagamshelweyo_ixabiso.집계[4]==1);
    물리값[1]=0;시각+=1000;유선망살피기(&isixhobo_ixabiso);assert(!netif_is_link_up(&isixhobo_ixabiso));
    물리작동=0;assert(물리전송(1,2,0,0)==-1);
    puts("GENET mock PASS: initialization, DMA wrap, full TX, RX bounds, link, MDIO timeout");return 0;
}

extern __typeof__(보드밀리초) board_millis __attribute__((alias("보드밀리초")));
