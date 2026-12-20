/* 가짜 MMIO/MDIO 장치로 Loop_VALOR estouro_VALOR·duração_VALOR·링크 전환을 검사한다. hardwareFísico 시험은 아니다. */
#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
static uint32_t registo[0x10000/4];
#define registrosDaRedePorCabo(Endereço) registo[(Endereço)/4]
#define JKOROS_GENET_TEST 1
#include "../rede_pilha/com_fio_rede.c"
static uintptr_t carimbo_de_data_hora_VALOR;
static int operaçãoFísica=1,hardwareFísico=1,recebida_CONT_NÚM;
static unsigned short valorFísico[32];
uintptr_t milissegundosDaPlaca(void){
    uint32_t Word_SMS=registrosDaRedePorCabo(0xe14);
    if(operaçãoFísica&&(Word_SMS&(1u<<29))){unsigned Endereço=(Word_SMS>>21)&31,ÍNDICE=(Word_SMS>>16)&31;
        if(Endereço!=1)registrosDaRedePorCabo(0xe14)=1<<28;
        else{if(((Word_SMS>>26)&3)==1)valorFísico[ÍNDICE]=Word_SMS&65535;registrosDaRedePorCabo(0xe14)=valorFísico[ÍNDICE];}}
    return carimbo_de_data_hora_VALOR++;
}
int hardwareFísicoDaPlaca(void){return hardwareFísico;}
int Quadro_endereço_real(unsigned char *Endereço){const unsigned char VALOR[]={2,1,2,3,4,5};memcpy(Endereço,VALOR,6);return 1;}
void netif_set_link_up(struct netif *celular_VALOR){celular_VALOR->flags|=NETIF_FLAG_LINK_UP;}
void netif_set_link_down(struct netif *celular_VALOR){celular_VALOR->flags&=~NETIF_FLAG_LINK_UP;}
err_t etharp_output(struct netif *celular_VALOR,struct pbuf *datagrama,const ip4_addr_t *Endereço){(void)celular_VALOR;(void)datagrama;(void)Endereço;return ERR_OK;}
struct pbuf *pbuf_alloc(pbuf_layer camada_ÍNDICE,u16_t número,pbuf_type Tipo_VALOR){
    (void)camada_ÍNDICE;(void)Tipo_VALOR;struct pbuf *dados=calloc(1,sizeof(*dados)+número);assert(dados);dados->payload=dados+1;dados->len=dados->tot_len=número;return dados;
}
u8_t pbuf_free(struct pbuf *dados){free(dados);return 1;}
err_t pbuf_take(struct pbuf *dados,const void *original,u16_t número){assert(número<=dados->len);memcpy(dados->payload,original,número);return ERR_OK;}
u16_t pbuf_copy_partial(const struct pbuf *dados,void *destino_VALOR,u16_t número,u16_t iniciar){assert(iniciar+número<=dados->len);memcpy(destino_VALOR,(char*)dados->payload+iniciar,número);return número;}
static err_t aceitar_conexão(struct pbuf *dados,struct netif *celular_VALOR){(void)celular_VALOR;assert(dados->len==60);assert(((unsigned char*)dados->payload)[0]==0x42);recebida_CONT_NÚM++;pbuf_free(dados);return ERR_OK;}
int main(void){
    struct netif celular_VALOR;memset(&celular_VALOR,0,sizeof(celular_VALOR));celular_VALOR.input=aceitar_conexão;
    registrosDaRedePorCabo(0)=6u<<24;valorFísico[2]=0x600d;valorFísico[1]=4;valorFísico[25]=7<<8;
    hardwareFísico=0;assert(!temDispositivoComCabo());hardwareFísico=1;assert(temDispositivoComCabo());
    
    assert(Preparar_com_fio_rede(&celular_VALOR)==ERR_OK);assert(com_fio_VALOR.endereçoFísico==1);
    assert(registrosDaRedePorCabo(GENET_RX_DMA_CTRL)==0x20001&&registrosDaRedePorCabo(GENET_TX_DMA_CTRL)==0x20001);
    assert(registrosDaRedePorCabo(0x80c)==0x02010203&&registrosDaRedePorCabo(0x810)==0x0405);
    inspecionarRedePorCabo(&celular_VALOR);assert(netif_is_link_up(&celular_VALOR));assert(com_fio_VALOR.valorDaVelocidade==1000);
    com_fio_VALOR.produzirValor=com_fio_VALOR.consumir_VALOR=65534;registrosDaRedePorCabo(GENET_TX_DMA_CONS_INDEX(16))=65534;
    struct pbuf *datagrama=pbuf_alloc(PBUF_RAW,40,PBUF_RAM);memset(datagrama->payload,0x42,40);
    for(unsigned índiceOrdinal=0;índiceOrdinal<3;índiceOrdinal++){assert(enviar_datagrama(&celular_VALOR,datagrama)==ERR_OK);registrosDaRedePorCabo(GENET_TX_DMA_CONS_INDEX(16))=com_fio_VALOR.produzirValor;}
    assert(com_fio_VALOR.produzirValor==1);assert((registrosDaRedePorCabo(0x4000)>>16)==60);assert(com_fio_VALOR.enviar[0][0]==0x42&&com_fio_VALOR.enviar[0][59]==0);pbuf_free(datagrama);
    registrosDaRedePorCabo(GENET_TX_DMA_CONS_INDEX(16))=(com_fio_VALOR.produzirValor-255)&65535;datagrama=pbuf_alloc(PBUF_RAW,60,PBUF_RAM);assert(enviar_datagrama(&celular_VALOR,datagrama)==ERR_MEM);pbuf_free(datagrama);
    memset(com_fio_VALOR.receber[254],0x42,64);registrosDaRedePorCabo(0x2000+254*12)=(62<<16)|0x6000;registrosDaRedePorCabo(GENET_RX_DMA_PROD_INDEX(16))=65535;
    inspecionarRedePorCabo(&celular_VALOR);assert(recebida_CONT_NÚM==1&&com_fio_VALOR.consumir_VALOR==65535);
    registrosDaRedePorCabo(0x2000+255*12)=(4095u<<16)|0x6000;registrosDaRedePorCabo(GENET_RX_DMA_PROD_INDEX(16))=0;inspecionarRedePorCabo(&celular_VALOR);
    assert(com_fio_VALOR.consumir_VALOR==0&&recebida_CONT_NÚM==1&&com_fio_VALOR.Estatísticas_VALOR[4]==1);
    valorFísico[1]=0;carimbo_de_data_hora_VALOR+=1000;inspecionarRedePorCabo(&celular_VALOR);assert(!netif_is_link_up(&celular_VALOR));
    operaçãoFísica=0;assert(transferênciaFísica(1,2,0,0)==-1);
    puts("GENET mock PASS: initialization, DMA wrap, full TX, RX bounds, link, MDIO timeout");return 0;
}

extern __typeof__(milissegundosDaPlaca) board_millis __attribute__((alias("milissegundosDaPlaca")));
