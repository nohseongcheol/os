/* 가짜 MMIO/MDIO 장치로 يكرر_قيمة تجاوز_قيمة·الطُّول·링크 전환을 검사한다. العتاد_الفعلي 시험은 아니다. */
#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
static uint32_t مسجل[0x10000/4];
#define مسجلات_الشبكة_السلكية(عنوان) مسجل[(عنوان)/4]
#define JKOROS_GENET_TEST 1
#include "../شبكة_رمز/سلكي_شبكة.c"
static uintptr_t طابع_زمني_قيمة;
static int عملية_الذاكرة_المادية=1,العتاد_الفعلي=1,عدد_الوارد;
static unsigned short قيمة_مادية[32];
uintptr_t ملي_ثانية_اللوحة(void){
    uint32_t الكلمات_نص=مسجلات_الشبكة_السلكية(0xe14);
    if(عملية_الذاكرة_المادية&&(الكلمات_نص&(1u<<29))){unsigned عنوان=(الكلمات_نص>>21)&31,فهرس=(الكلمات_نص>>16)&31;
        if(عنوان!=1)مسجلات_الشبكة_السلكية(0xe14)=1<<28;
        else{if(((الكلمات_نص>>26)&3)==1)قيمة_مادية[فهرس]=الكلمات_نص&65535;مسجلات_الشبكة_السلكية(0xe14)=قيمة_مادية[فهرس];}}
    return طابع_زمني_قيمة++;
}
int عتاد_اللوحة_الفعلي(void){return العتاد_الفعلي;}
int لوحة_عنوان_حقيقي(unsigned char *عنوان){const unsigned char قيمة[]={2,1,2,3,4,5};memcpy(عنوان,قيمة,6);return 1;}
void netif_set_link_up(struct netif *جهاز_قيمة){جهاز_قيمة->flags|=NETIF_FLAG_LINK_UP;}
void netif_set_link_down(struct netif *جهاز_قيمة){جهاز_قيمة->flags&=~NETIF_FLAG_LINK_UP;}
err_t etharp_output(struct netif *جهاز_قيمة,struct pbuf *رزمةمستقلة,const ip4_addr_t *عنوان){(void)جهاز_قيمة;(void)رزمةمستقلة;(void)عنوان;return ERR_OK;}
struct pbuf *pbuf_alloc(pbuf_layer طبقة_فهرس,u16_t رقم,pbuf_type قيمة_النوع){
    (void)طبقة_فهرس;(void)قيمة_النوع;struct pbuf *بيانات=calloc(1,sizeof(*بيانات)+رقم);assert(بيانات);بيانات->payload=بيانات+1;بيانات->len=بيانات->tot_len=رقم;return بيانات;
}
u8_t pbuf_free(struct pbuf *بيانات){free(بيانات);return 1;}
err_t pbuf_take(struct pbuf *بيانات,const void *الأصل,u16_t رقم){assert(رقم<=بيانات->len);memcpy(بيانات->payload,الأصل,رقم);return ERR_OK;}
u16_t pbuf_copy_partial(const struct pbuf *بيانات,void *وجهة_قيمة,u16_t رقم,u16_t تشغيل){assert(تشغيل+رقم<=بيانات->len);memcpy(وجهة_قيمة,(char*)بيانات->payload+تشغيل,رقم);return رقم;}
static err_t قبول_صديق(struct pbuf *بيانات,struct netif *جهاز_قيمة){(void)جهاز_قيمة;assert(بيانات->len==60);assert(((unsigned char*)بيانات->payload)[0]==0x42);عدد_الوارد++;pbuf_free(بيانات);return ERR_OK;}
int main(void){
    struct netif جهاز_قيمة;memset(&جهاز_قيمة,0,sizeof(جهاز_قيمة));جهاز_قيمة.input=قبول_صديق;
    مسجلات_الشبكة_السلكية(0)=6u<<24;قيمة_مادية[2]=0x600d;قيمة_مادية[1]=4;قيمة_مادية[25]=7<<8;
    العتاد_الفعلي=0;assert(!يوجد_جهاز_سلكي());العتاد_الفعلي=1;assert(يوجد_جهاز_سلكي());
    
    assert(إعداد_سلكي_شبكة(&جهاز_قيمة)==ERR_OK);assert(سلكي_قيمة.العنوان_المادي==1);
    assert(مسجلات_الشبكة_السلكية(GENET_RX_DMA_CTRL)==0x20001&&مسجلات_الشبكة_السلكية(GENET_TX_DMA_CTRL)==0x20001);
    assert(مسجلات_الشبكة_السلكية(0x80c)==0x02010203&&مسجلات_الشبكة_السلكية(0x810)==0x0405);
    فحص_الشبكة_السلكية(&جهاز_قيمة);assert(netif_is_link_up(&جهاز_قيمة));assert(سلكي_قيمة.سُرْعَة==1000);
    سلكي_قيمة.إنتاج_قيمة=سلكي_قيمة.يستخدم_قيمة_84aa75c8=65534;مسجلات_الشبكة_السلكية(GENET_TX_DMA_CONS_INDEX(16))=65534;
    struct pbuf *رزمةمستقلة=pbuf_alloc(PBUF_RAW,40,PBUF_RAM);memset(رزمةمستقلة->payload,0x42,40);
    for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<3;الفهرس_الترتيبي++){assert(يرسل_مخطط_بيانات(&جهاز_قيمة,رزمةمستقلة)==ERR_OK);مسجلات_الشبكة_السلكية(GENET_TX_DMA_CONS_INDEX(16))=سلكي_قيمة.إنتاج_قيمة;}
    assert(سلكي_قيمة.إنتاج_قيمة==1);assert((مسجلات_الشبكة_السلكية(0x4000)>>16)==60);assert(سلكي_قيمة.يرسل[0][0]==0x42&&سلكي_قيمة.يرسل[0][59]==0);pbuf_free(رزمةمستقلة);
    مسجلات_الشبكة_السلكية(GENET_TX_DMA_CONS_INDEX(16))=(سلكي_قيمة.إنتاج_قيمة-255)&65535;رزمةمستقلة=pbuf_alloc(PBUF_RAW,60,PBUF_RAM);assert(يرسل_مخطط_بيانات(&جهاز_قيمة,رزمةمستقلة)==ERR_MEM);pbuf_free(رزمةمستقلة);
    memset(سلكي_قيمة.يستلم[254],0x42,64);مسجلات_الشبكة_السلكية(0x2000+254*12)=(62<<16)|0x6000;مسجلات_الشبكة_السلكية(GENET_RX_DMA_PROD_INDEX(16))=65535;
    فحص_الشبكة_السلكية(&جهاز_قيمة);assert(عدد_الوارد==1&&سلكي_قيمة.يستخدم_قيمة_84aa75c8==65535);
    مسجلات_الشبكة_السلكية(0x2000+255*12)=(4095u<<16)|0x6000;مسجلات_الشبكة_السلكية(GENET_RX_DMA_PROD_INDEX(16))=0;فحص_الشبكة_السلكية(&جهاز_قيمة);
    assert(سلكي_قيمة.يستخدم_قيمة_84aa75c8==0&&عدد_الوارد==1&&سلكي_قيمة.قيمة_إحصائية[4]==1);
    قيمة_مادية[1]=0;طابع_زمني_قيمة+=1000;فحص_الشبكة_السلكية(&جهاز_قيمة);assert(!netif_is_link_up(&جهاز_قيمة));
    عملية_الذاكرة_المادية=0;assert(نقل_في_الذاكرة_المادية(1,2,0,0)==-1);
    puts("GENET mock PASS: initialization, DMA wrap, full TX, RX bounds, link, MDIO timeout");return 0;
}

extern __typeof__(ملي_ثانية_اللوحة) board_millis __attribute__((alias("ملي_ثانية_اللوحة")));
