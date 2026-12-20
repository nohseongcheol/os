#include "../adlandırma/makineBağlantıAdları.h"
/* Freestanding compiler support. All file I/O goes through the native SVC ABI. */
#include "çağrıYap.h"
#include "stdio.h"
#include <stdarg.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include "resources.h"
static int hata;
int *__errno_location(void){return &hata;}
void exit(int Durum_değer){kullanıcıÇağrısı(6,Durum_değer,0,0,0,0,0);for(;;){}}
void __assert_fail(const char *çek_ifade,const char *dosya,unsigned girdi_satırı,const char *metot_girdi_ad){fprintf(stderr,"cc assertion: %s %s:%u %s\n",çek_ifade,dosya,girdi_satırı,metot_girdi_ad);exit(1);}
size_t strlen(const char*dize_veri){const char*veri_konum=dize_veri;while(*veri_konum)veri_konum++;return veri_konum-dize_veri;}
int strcmp(const char*ilkDeğer,const char*SANİYE_değer){while(*ilkDeğer&&*ilkDeğer==*SANİYE_değer){ilkDeğer++;SANİYE_değer++;}return (unsigned char)*ilkDeğer-(unsigned char)*SANİYE_değer;}
int strncmp(const char*ilkDeğer,const char*SANİYE_değer,size_t öğe_BAĞ_DEĞ_SAY){while(öğe_BAĞ_DEĞ_SAY--){unsigned char x_koordinatı=*ilkDeğer++,Y_koordinat=*SANİYE_değer++;if(x_koordinatı!=Y_koordinat)return x_koordinatı-Y_koordinat;if(!x_koordinatı)return 0;}return 0;}
char *strcpy(char*hedef_veri,const char*dize_veri){char*dönenDeğer=hedef_veri;while((*hedef_veri++=*dize_veri++)){}return dönenDeğer;}
char *strchr(const char*dize_veri,int kod_noktası){do{if(*dize_veri==(char)kod_noktası)return (char*)dize_veri;}while(*dize_veri++);return 0;}
char *strrchr(const char*dize_veri,int kod_noktası){const char*dönenDeğer=0;do{if(*dize_veri==(char)kod_noktası)dönenDeğer=dize_veri;}while(*dize_veri++);return (char*)dönenDeğer;}
char *strstr(const char*dize_veri,const char*Terminal_girdi){size_t öğe_BAĞ_DEĞ_SAY=strlen(Terminal_girdi);for(;*dize_veri;dize_veri++)if(!strncmp(dize_veri,Terminal_girdi,öğe_BAĞ_DEĞ_SAY))return (char*)dize_veri;return öğe_BAĞ_DEĞ_SAY?0:(char*)dize_veri;}
int memcmp(const void*ilkDeğer,const void*SANİYE_değer,size_t öğe_BAĞ_DEĞ_SAY){const unsigned char*x_koordinatı=ilkDeğer,*Y_koordinat=SANİYE_değer;while(öğe_BAĞ_DEĞ_SAY--){if(*x_koordinatı!=*Y_koordinat)return *x_koordinatı-*Y_koordinat;x_koordinatı++;Y_koordinat++;}return 0;}
void *memmove(void*hedef_veri,const void*dize_veri,size_t öğe_BAĞ_DEĞ_SAY){unsigned char*x_koordinatı=hedef_veri;const unsigned char*Y_koordinat=dize_veri;if(x_koordinatı<Y_koordinat){for(size_t sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)x_koordinatı[sıraDizini]=Y_koordinat[sıraDizini];}else while(öğe_BAĞ_DEĞ_SAY){öğe_BAĞ_DEĞ_SAY--;x_koordinatı[öğe_BAĞ_DEĞ_SAY]=Y_koordinat[öğe_BAĞ_DEĞ_SAY];}return hedef_veri;}
static unsigned char ayırma_Alan[6*1024*1024] __attribute__((aligned(16)));
typedef struct veri_bloğu {size_t Boyut;struct veri_bloğu*Sonraki_öğe;int kalanKapasite;int doldurma;uint64_t hizalama_ders;} veri_bloğu;
static veri_bloğu *ilkGirdi;
void free(void*veri_konum){if(!veri_konum)return;veri_bloğu*SANİYE_değer=(veri_bloğu*)veri_konum-1;SANİYE_değer->kalanKapasite=1;for(veri_bloğu*Sonraki_Ofset=ilkGirdi;Sonraki_Ofset&&Sonraki_Ofset->Sonraki_öğe;){if(Sonraki_Ofset->kalanKapasite&&Sonraki_Ofset->Sonraki_öğe->kalanKapasite){Sonraki_Ofset->Boyut+=sizeof(veri_bloğu)+Sonraki_Ofset->Sonraki_öğe->Boyut;Sonraki_Ofset->Sonraki_öğe=Sonraki_Ofset->Sonraki_öğe->Sonraki_öğe;}else Sonraki_Ofset=Sonraki_Ofset->Sonraki_öğe;}}
void *realloc(void*veri_konum,size_t öğe_BAĞ_DEĞ_SAY){
    if(!öğe_BAĞ_DEĞ_SAY){free(veri_konum);return 0;}if(öğe_BAĞ_DEĞ_SAY>sizeof(ayırma_Alan)-sizeof(veri_bloğu))return 0;öğe_BAĞ_DEĞ_SAY=(öğe_BAĞ_DEĞ_SAY+15)&~(size_t)15;
    if(!ilkGirdi){ilkGirdi=(veri_bloğu*)ayırma_Alan;ilkGirdi->Boyut=sizeof(ayırma_Alan)-sizeof(veri_bloğu);ilkGirdi->kalanKapasite=1;ilkGirdi->Sonraki_öğe=0;}
    veri_bloğu*Önceki_öğe=veri_konum?(veri_bloğu*)veri_konum-1:0;if(Önceki_öğe&&Önceki_öğe->Boyut>=öğe_BAĞ_DEĞ_SAY)return veri_konum;
    for(veri_bloğu*SANİYE_değer=ilkGirdi;SANİYE_değer;SANİYE_değer=SANİYE_değer->Sonraki_öğe)if(SANİYE_değer->kalanKapasite&&SANİYE_değer->Boyut>=öğe_BAĞ_DEĞ_SAY){
        if(SANİYE_değer->Boyut>=öğe_BAĞ_DEĞ_SAY+sizeof(veri_bloğu)+16){veri_bloğu*kalanParça=(veri_bloğu*)((unsigned char*)(SANİYE_değer+1)+öğe_BAĞ_DEĞ_SAY);kalanParça->Boyut=SANİYE_değer->Boyut-öğe_BAĞ_DEĞ_SAY-sizeof(veri_bloğu);kalanParça->Sonraki_öğe=SANİYE_değer->Sonraki_öğe;kalanParça->kalanKapasite=1;SANİYE_değer->Sonraki_öğe=kalanParça;SANİYE_değer->Boyut=öğe_BAĞ_DEĞ_SAY;}
        SANİYE_değer->kalanKapasite=0;void*dönenDeğer=SANİYE_değer+1;if(Önceki_öğe){memcpy(dönenDeğer,veri_konum,Önceki_öğe->Boyut);free(veri_konum);}return dönenDeğer;
    }hata=12;return 0;
}
void *malloc(size_t öğe_BAĞ_DEĞ_SAY){return realloc(0,öğe_BAĞ_DEĞ_SAY);}
void *calloc(size_t öğe_BAĞ_DEĞ_SAY,size_t dize_veri){if(dize_veri&&öğe_BAĞ_DEĞ_SAY>SIZE_MAX/dize_veri)return 0;void*veri_konum=malloc(öğe_BAĞ_DEĞ_SAY*dize_veri);if(veri_konum)memset(veri_konum,0,öğe_BAĞ_DEĞ_SAY*dize_veri);return veri_konum;}
unsigned long long strtoull(const char*dize_veri,char**Bitiş_Ofset,int Arka_Plan_değer){
    const char*Start_Ofset=dize_veri;while(*dize_veri==' '||(*dize_veri>=9&&*dize_veri<=13))dize_veri++;int bilgi_teknolojisi_Negatif=0;if(*dize_veri=='-'||*dize_veri=='+')bilgi_teknolojisi_Negatif=*dize_veri++=='-';
    if((!Arka_Plan_değer||Arka_Plan_değer==16)&&dize_veri[0]=='0'&&(dize_veri[1]=='x'||dize_veri[1]=='X')){Arka_Plan_değer=16;dize_veri+=2;}if(!Arka_Plan_değer)Arka_Plan_değer=*dize_veri=='0'?8:10;
    unsigned long long geçiciVeri=0;int herhangiBirDeğer=0;for(;;){unsigned kod_noktası=*dize_veri,hedef_veri=kod_noktası>='0'&&kod_noktası<='9'?kod_noktası-'0':kod_noktası>='a'&&kod_noktası<='z'?kod_noktası-'a'+10:kod_noktası>='A'&&kod_noktası<='Z'?kod_noktası-'A'+10:99;if(hedef_veri>=(unsigned)Arka_Plan_değer)break;herhangiBirDeğer=1;dize_veri++;if(geçiciVeri>(~0ull-hedef_veri)/(unsigned)Arka_Plan_değer){geçiciVeri=~0ull;hata=34;}else geçiciVeri=geçiciVeri*Arka_Plan_değer+hedef_veri;}
    if(Bitiş_Ofset)*Bitiş_Ofset=(char*)(herhangiBirDeğer?dize_veri:Start_Ofset);return bilgi_teknolojisi_Negatif?0-geçiciVeri:geçiciVeri;
}
unsigned long strtoul(const char*dize_veri,char**yardımcıGirdi,int SANİYE_değer){return strtoull(dize_veri,yardımcıGirdi,SANİYE_değer);}
long strtol(const char*dize_veri,char**yardımcıGirdi,int SANİYE_değer){return (long)strtoull(dize_veri,yardımcıGirdi,SANİYE_değer);}
int atoi(const char*dize_veri){return (int)strtol(dize_veri,0,10);}
long double ldexpl(long double x_koordinatı,int öğe_BAĞ_DEĞ_SAY){while(öğe_BAĞ_DEĞ_SAY>0){x_koordinatı*=2;öğe_BAĞ_DEĞ_SAY--;}while(öğe_BAĞ_DEĞ_SAY<0){x_koordinatı/=2;öğe_BAĞ_DEĞ_SAY++;}return x_koordinatı;}
long double strtold(const char*dize_veri,char**Bitiş_Ofset){
    const char*Start_Ofset=dize_veri;while(*dize_veri==' '||(*dize_veri>=9&&*dize_veri<=13))dize_veri++;int bilgi_teknolojisi_Negatif=0;if(*dize_veri=='-'||*dize_veri=='+')bilgi_teknolojisi_Negatif=*dize_veri++=='-';
    int Arka_Plan_değer=10;if(dize_veri[0]=='0'&&(dize_veri[1]=='x'||dize_veri[1]=='X')){Arka_Plan_değer=16;dize_veri+=2;}long double geçiciVeri=0,ölçek=1;int kesirliKısım=0,herhangiBirDeğer=0;
    for(;;){int kod_noktası=*dize_veri,hedef_veri=kod_noktası>='0'&&kod_noktası<='9'?kod_noktası-'0':kod_noktası>='a'&&kod_noktası<='f'?kod_noktası-'a'+10:kod_noktası>='A'&&kod_noktası<='F'?kod_noktası-'A'+10:99;
        if(kod_noktası=='.'&&!kesirliKısım){kesirliKısım=1;dize_veri++;continue;}if(hedef_veri>=Arka_Plan_değer)break;herhangiBirDeğer=1;dize_veri++;geçiciVeri=geçiciVeri*Arka_Plan_değer+hedef_veri;if(kesirliKısım)ölçek*=Arka_Plan_değer;
    }geçiciVeri/=ölçek;
    if((Arka_Plan_değer==10&&(*dize_veri=='e'||*dize_veri=='E'))||(Arka_Plan_değer==16&&(*dize_veri=='p'||*dize_veri=='P'))){const char*şov_değer=dize_veri++;int eksi=0;if(*dize_veri=='-'||*dize_veri=='+')eksi=*dize_veri++=='-';int öğe_BAĞ_DEĞ_SAY=0,girdi_BAĞ_DEĞ_SAY=0;while(*dize_veri>='0'&&*dize_veri<='9'){girdi_BAĞ_DEĞ_SAY++;if(öğe_BAĞ_DEĞ_SAY<20000)öğe_BAĞ_DEĞ_SAY=öğe_BAĞ_DEĞ_SAY*10+*dize_veri-'0';dize_veri++;}if(!girdi_BAĞ_DEĞ_SAY)dize_veri=şov_değer;else{long double faktör=Arka_Plan_değer==16?2:10;while(öğe_BAĞ_DEĞ_SAY-->0&&öğe_BAĞ_DEĞ_SAY<200000)geçiciVeri=eksi?geçiciVeri/faktör:geçiciVeri*faktör;}}
    if(Bitiş_Ofset)*Bitiş_Ofset=(char*)(herhangiBirDeğer?dize_veri:Start_Ofset);return bilgi_teknolojisi_Negatif?-geçiciVeri:geçiciVeri;
}
double strtod(const char*dize_veri,char**yardımcıGirdi){return (double)strtold(dize_veri,yardımcıGirdi);}float strtof(const char*dize_veri,char**yardımcıGirdi){return (float)strtold(dize_veri,yardımcıGirdi);}
void qsort(void*Arka_Plan_değer,size_t öğe_BAĞ_DEĞ_SAY,size_t Boyut,int(*Karşılaştır)(const void*,const void*)){
    unsigned char*veri_konum=Arka_Plan_değer;for(size_t sıraDizini=1;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)for(size_t içSıra=sıraDizini;içSıra&&Karşılaştır(veri_konum+(içSıra-1)*Boyut,veri_konum+içSıra*Boyut)>0;içSıra--)for(size_t üçüncüDizin=0;üçüncüDizin<Boyut;üçüncüDizin++){unsigned char kod_noktası=veri_konum[(içSıra-1)*Boyut+üçüncüDizin];veri_konum[(içSıra-1)*Boyut+üçüncüDizin]=veri_konum[içSıra*Boyut+üçüncüDizin];veri_konum[içSıra*Boyut+üçüncüDizin]=kod_noktası;}
}
static struct {int kullanılanKapasite,ARA_Dizin;size_t konum;} açıldı[24];
static unsigned char çıktı[32768];static size_t çıktı_boyutlandırmak,çıktı_konum;static int çıktı_açık;
const unsigned char *C_çıktı(size_t *öğe_BAĞ_DEĞ_SAY){*öğe_BAĞ_DEĞ_SAY=çıktı_boyutlandırmak;return çıktı;}
int open(const char*İsim,int Yapılandırma_BITS,...){
    if(!strcmp(İsim,"/@cc-output")){if(çıktı_açık){hata=16;return -1;}çıktı_açık=1;çıktı_boyutlandırmak=çıktı_konum=0;return 100;}
    for(unsigned sıraDizini=0;sıraDizini<sizeof(derleyici_Kaynaklar)/sizeof(derleyici_Kaynaklar[0]);sıraDizini++)if(!strcmp(İsim,derleyici_Kaynaklar[sıraDizini].İsim)){
        if(Yapılandırma_BITS&3){hata=30;return -1;}for(int içSıra=0;içSıra<24;içSıra++)if(!açıldı[içSıra].kullanılanKapasite){açıldı[içSıra].kullanılanKapasite=1;açıldı[içSıra].ARA_Dizin=sıraDizini;açıldı[içSıra].konum=0;return 128+içSıra;}hata=24;return -1;
    }
    intptr_t dönenDeğer=kullanıcıÇağrısı(3,(uintptr_t)İsim,Yapılandırma_BITS,0,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return dönenDeğer;
}
int close(int dosya_tanıtıcısı){if(dosya_tanıtıcısı==100){çıktı_açık=0;return 0;}if(dosya_tanıtıcısı>=128&&dosya_tanıtıcısı<152){açıldı[dosya_tanıtıcısı-128].kullanılanKapasite=0;return 0;}intptr_t dönenDeğer=kullanıcıÇağrısı(4,dosya_tanıtıcısı,0,0,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return 0;}
long read(int dosya_tanıtıcısı,void*veri,size_t öğe_BAĞ_DEĞ_SAY){
    if(dosya_tanıtıcısı>=128&&dosya_tanıtıcısı<152&&açıldı[dosya_tanıtıcısı-128].kullanılanKapasite){int sıraDizini=dosya_tanıtıcısı-128;const derleyici_kaynak*dönenDeğer=&derleyici_Kaynaklar[açıldı[sıraDizini].ARA_Dizin];size_t sol=dönenDeğer->Boyut-açıldı[sıraDizini].konum;if(öğe_BAĞ_DEĞ_SAY>sol)öğe_BAĞ_DEĞ_SAY=sol;memcpy(veri,dönenDeğer->veri+açıldı[sıraDizini].konum,öğe_BAĞ_DEĞ_SAY);açıldı[sıraDizini].konum+=öğe_BAĞ_DEĞ_SAY;return öğe_BAĞ_DEĞ_SAY;}
    intptr_t dönenDeğer=kullanıcıÇağrısı(2,dosya_tanıtıcısı,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return dönenDeğer;
}
long write(int dosya_tanıtıcısı,const void*veri,size_t öğe_BAĞ_DEĞ_SAY){
    if(dosya_tanıtıcısı==100){if(öğe_BAĞ_DEĞ_SAY>sizeof(çıktı)-çıktı_konum){hata=28;return -1;}memcpy(çıktı+çıktı_konum,veri,öğe_BAĞ_DEĞ_SAY);çıktı_konum+=öğe_BAĞ_DEĞ_SAY;if(çıktı_boyutlandırmak<çıktı_konum)çıktı_boyutlandırmak=çıktı_konum;return öğe_BAĞ_DEĞ_SAY;}
    intptr_t dönenDeğer=kullanıcıÇağrısı(1,dosya_tanıtıcısı,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return dönenDeğer;
}
long lseek(int dosya_tanıtıcısı,long Ofset_değer,int arama_origin){
    if(dosya_tanıtıcısı==100){long veri_konum=Ofset_değer+(arama_origin==0?0:arama_origin==1?çıktı_konum:çıktı_boyutlandırmak);if(veri_konum<0||(size_t)veri_konum>sizeof(çıktı)){hata=22;return -1;}çıktı_konum=veri_konum;return veri_konum;}
    if(dosya_tanıtıcısı>=128&&dosya_tanıtıcısı<152&&açıldı[dosya_tanıtıcısı-128].kullanılanKapasite){int sıraDizini=dosya_tanıtıcısı-128;long veri_konum=Ofset_değer+(arama_origin==0?0:arama_origin==1?açıldı[sıraDizini].konum:derleyici_Kaynaklar[açıldı[sıraDizini].ARA_Dizin].Boyut);if(veri_konum<0||(size_t)veri_konum>derleyici_Kaynaklar[açıldı[sıraDizini].ARA_Dizin].Boyut){hata=22;return -1;}açıldı[sıraDizini].konum=veri_konum;return veri_konum;}
    intptr_t dönenDeğer=kullanıcıÇağrısı(5,dosya_tanıtıcısı,Ofset_değer,arama_origin,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return dönenDeğer;
}
int unlink(const char*İsim){intptr_t dönenDeğer=kullanıcıÇağrısı(11,(uintptr_t)İsim,0,0,0,0,0);if(dönenDeğer<0){hata=-dönenDeğer;return -1;}return dönenDeğer;}
char *realpath(const char*İsim,char*KR_veri){if(!KR_veri){KR_veri=malloc(strlen(İsim)+1);if(!KR_veri)return 0;}return strcpy(KR_veri,İsim);}
char *getcwd(char*veri_konum,size_t öğe_BAĞ_DEĞ_SAY){if(öğe_BAĞ_DEĞ_SAY<2){hata=34;return 0;}veri_konum[0]='/';veri_konum[1]=0;return veri_konum;}
char *strerror(int yardımcıGirdi){(void)yardımcıGirdi;return "native compiler I/O error";}
time_t time(time_t*Terminal_girdi){time_t geçiciVeri=0;if(Terminal_girdi)*Terminal_girdi=geçiciVeri;return geçiciVeri;}
struct tm *localtime(const time_t*Terminal_girdi){(void)Terminal_girdi;static struct tm geçiciVeri={.tm_year=126,.tm_mon=0,.tm_mday=1};return &geçiciVeri;}
static FILE Akışlar[18]={{1,0,1},{2,0,1}};FILE*stdout=&Akışlar[0],*stderr=&Akışlar[1];
FILE*fdopen(int dosya_tanıtıcısı,const char*metot_mod){(void)metot_mod;for(unsigned sıraDizini=2;sıraDizini<18;sıraDizini++)if(!Akışlar[sıraDizini].kullanılanKapasite){Akışlar[sıraDizini].kullanılanKapasite=1;Akışlar[sıraDizini].hata=0;Akışlar[sıraDizini].dosya_tanıtıcısı=dosya_tanıtıcısı;return &Akışlar[sıraDizini];}hata=24;return 0;}
int fflush(FILE*Dosya_girdi){return Dosya_girdi&&Dosya_girdi->hata?-1:0;}
int fclose(FILE*Dosya_girdi){int dönenDeğer=close(Dosya_girdi->dosya_tanıtıcısı);if(Dosya_girdi->hata)dönenDeğer=-1;Dosya_girdi->kullanılanKapasite=0;return dönenDeğer;}
size_t fwrite(const void*veri_konum,size_t dize_veri,size_t öğe_BAĞ_DEĞ_SAY,FILE*Dosya_girdi){if(!dize_veri)return 0;if(öğe_BAĞ_DEĞ_SAY>SIZE_MAX/dize_veri){Dosya_girdi->hata=1;return 0;}long dönenDeğer=write(Dosya_girdi->dosya_tanıtıcısı,veri_konum,dize_veri*öğe_BAĞ_DEĞ_SAY);if(dönenDeğer<0){Dosya_girdi->hata=1;return 0;}return (size_t)dönenDeğer/dize_veri;}
int fputc(int kod_noktası,FILE*Dosya_girdi){unsigned char SANİYE_değer=kod_noktası;return fwrite(&SANİYE_değer,1,1,Dosya_girdi)==1?SANİYE_değer:EOF;}
int fputs(const char*dize_veri,FILE*Dosya_girdi){return fwrite(dize_veri,1,strlen(dize_veri),Dosya_girdi)==strlen(dize_veri)?0:EOF;}
static void değerYaz(char*KR_veri,size_t kapasiteÜstSınırı,size_t*geçerli_konum,char kod_noktası){if(*geçerli_konum+1<kapasiteÜstSınırı)KR_veri[*geçerli_konum]=kod_noktası;(*geçerli_konum)++;}
int vsnprintf(char*KR_veri,size_t kapasiteÜstSınırı,const char*biçim,va_list değişkenSayıdaArgüman){
    size_t geçerli_konum=0;while(*biçim){if(*biçim!='%'){değerYaz(KR_veri,kapasiteÜstSınırı,&geçerli_konum,*biçim++);continue;}biçim++;
        int sol=0,sıfır_değer=0,yedekDeğer=0;while(*biçim=='-'||*biçim=='0'||*biçim=='#'||*biçim=='+'||*biçim==' '){if(*biçim=='-')sol=1;if(*biçim=='0')sıfır_değer=1;if(*biçim=='#')yedekDeğer=1;biçim++;}
        int genişliği=0,duyarlık_değer=-1;if(*biçim=='*'){genişliği=va_arg(değişkenSayıdaArgüman,int);biçim++;}else while(*biçim>='0'&&*biçim<='9')genişliği=genişliği*10+*biçim++-'0';
        if(*biçim=='.'){biçim++;duyarlık_değer=0;if(*biçim=='*'){duyarlık_değer=va_arg(değişkenSayıdaArgüman,int);biçim++;}else while(*biçim>='0'&&*biçim<='9')duyarlık_değer=duyarlık_değer*10+*biçim++-'0';}
        int geniş_karakter=0;while(*biçim=='l'||*biçim=='z'||*biçim=='t'||*biçim=='j'||*biçim=='h'){if(*biçim!='h')geniş_karakter=1;biçim++;}
        char TÜR_alan=*biçim?*biçim++:0,arabellek_depolama_alanı[80];const char*dize_veri=arabellek_depolama_alanı;size_t öğe_BAĞ_DEĞ_SAY=0;
        if(TÜR_alan=='s'){dize_veri=va_arg(değişkenSayıdaArgüman,const char*);if(!dize_veri)dize_veri="(null)";öğe_BAĞ_DEĞ_SAY=strlen(dize_veri);if(duyarlık_değer>=0&&öğe_BAĞ_DEĞ_SAY>(size_t)duyarlık_değer)öğe_BAĞ_DEĞ_SAY=duyarlık_değer;}
        else if(TÜR_alan=='c'){arabellek_depolama_alanı[0]=va_arg(değişkenSayıdaArgüman,int);öğe_BAĞ_DEĞ_SAY=1;}
        else if(TÜR_alan=='%'){arabellek_depolama_alanı[0]='%';öğe_BAĞ_DEĞ_SAY=1;}
        else if(TÜR_alan=='d'||TÜR_alan=='i'||TÜR_alan=='u'||TÜR_alan=='x'||TÜR_alan=='X'||TÜR_alan=='o'||TÜR_alan=='p'){
            unsigned long long değer;int Negatif=0;
            if(TÜR_alan=='d'||TÜR_alan=='i'){long long geçiciVeri=geniş_karakter?va_arg(değişkenSayıdaArgüman,long long):va_arg(değişkenSayıdaArgüman,int);Negatif=geçiciVeri<0;değer=Negatif?0-(unsigned long long)geçiciVeri:geçiciVeri;}
            else değer=TÜR_alan=='p'?(uintptr_t)va_arg(değişkenSayıdaArgüman,void*):geniş_karakter?va_arg(değişkenSayıdaArgüman,unsigned long long):va_arg(değişkenSayıdaArgüman,unsigned);
            unsigned Arka_Plan_değer=TÜR_alan=='x'||TÜR_alan=='X'||TÜR_alan=='p'?16:TÜR_alan=='o'?8:10;char rakam_BAĞ_DEĞ_SAY[64];unsigned kullanılanKapasite=0;
            do{rakam_BAĞ_DEĞ_SAY[kullanılanKapasite++]="0123456789abcdef"[değer%Arka_Plan_değer];değer/=Arka_Plan_değer;}while(değer);
            if(Negatif)arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]='-';if(TÜR_alan=='p'||(yedekDeğer&&Arka_Plan_değer==16)){arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]='0';arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]='x';}
            for(int dolgu_değer=(int)kullanılanKapasite;duyarlık_değer>dolgu_değer&&öğe_BAĞ_DEĞ_SAY<sizeof(arabellek_depolama_alanı)-kullanılanKapasite;dolgu_değer++)arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]='0';
            if(sıfır_değer&&!sol&&duyarlık_değer<0)while(genişliği>(int)(öğe_BAĞ_DEĞ_SAY+kullanılanKapasite)&&öğe_BAĞ_DEĞ_SAY<sizeof(arabellek_depolama_alanı)-kullanılanKapasite)arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]='0';
            while(kullanılanKapasite)arabellek_depolama_alanı[öğe_BAĞ_DEĞ_SAY++]=rakam_BAĞ_DEĞ_SAY[--kullanılanKapasite];
        }else{arabellek_depolama_alanı[0]='?';öğe_BAĞ_DEĞ_SAY=1;}
        if(genişliği>4096)genişliği=4096;while(!sol&&genişliği>(int)öğe_BAĞ_DEĞ_SAY){değerYaz(KR_veri,kapasiteÜstSınırı,&geçerli_konum,' ');genişliği--;}
        for(size_t sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)değerYaz(KR_veri,kapasiteÜstSınırı,&geçerli_konum,dize_veri[sıraDizini]);while(sol&&genişliği>(int)öğe_BAĞ_DEĞ_SAY){değerYaz(KR_veri,kapasiteÜstSınırı,&geçerli_konum,' ');genişliği--;}
    }if(kapasiteÜstSınırı)KR_veri[geçerli_konum<kapasiteÜstSınırı?geçerli_konum:kapasiteÜstSınırı-1]=0;return geçerli_konum;
}
int snprintf(char*KR_veri,size_t kapasiteÜstSınırı,const char*Dosya_girdi,...){va_list ilkDeğer;va_start(ilkDeğer,Dosya_girdi);int dönenDeğer=vsnprintf(KR_veri,kapasiteÜstSınırı,Dosya_girdi,ilkDeğer);va_end(ilkDeğer);return dönenDeğer;}
int sprintf(char*KR_veri,const char*Dosya_girdi,...){va_list ilkDeğer;va_start(ilkDeğer,Dosya_girdi);int dönenDeğer=vsnprintf(KR_veri,SIZE_MAX,Dosya_girdi,ilkDeğer);va_end(ilkDeğer);return dönenDeğer;}
int vfprintf(FILE*akış_değer,const char*Dosya_girdi,va_list ilkDeğer){char SANİYE_değer[2048];int öğe_BAĞ_DEĞ_SAY=vsnprintf(SANİYE_değer,sizeof(SANİYE_değer),Dosya_girdi,ilkDeğer);if(öğe_BAĞ_DEĞ_SAY>2047)öğe_BAĞ_DEĞ_SAY=2047;return fwrite(SANİYE_değer,1,öğe_BAĞ_DEĞ_SAY,akış_değer)==(size_t)öğe_BAĞ_DEĞ_SAY?öğe_BAĞ_DEĞ_SAY:-1;}
int fprintf(FILE*akış_değer,const char*Dosya_girdi,...){va_list ilkDeğer;va_start(ilkDeğer,Dosya_girdi);int dönenDeğer=vfprintf(akış_değer,Dosya_girdi,ilkDeğer);va_end(ilkDeğer);return dönenDeğer;}
int printf(const char*Dosya_girdi,...){va_list ilkDeğer;va_start(ilkDeğer,Dosya_girdi);int dönenDeğer=vfprintf(stdout,Dosya_girdi,ilkDeğer);va_end(ilkDeğer);return dönenDeğer;}

extern __typeof__(C_çıktı) cc_output __attribute__((alias("C_çıktı")));
