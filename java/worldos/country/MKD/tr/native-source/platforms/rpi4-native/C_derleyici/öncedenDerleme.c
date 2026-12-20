#include "../adlandırma/makineBağlantıAdları.h"
/* Static Java 8 bytecode -> C -> TinyCC ARM64 code, entirely inside EL0.
 * This is not a complete JVM. Unsupported instructions/APIs stop compilation.
 */
#include "çağrıYap.h"
#include "paket_iş.h"
#include "stdio.h"
#include <stdarg.h>
#include <string.h>
#include <stdint.h>
static unsigned char veri[16384];static unsigned süre_değer,geçerli_konum;static int bilgi_teknolojisi_geçersiz;
static unsigned Etiketler_Liste[512],ilkDeğer[512],SANİYE_değer[512],sabit_havuz,geçerli_Sınıf;
static char metin[65536];static unsigned Metin_boyutu;
typedef struct {unsigned Yapılandırma_BITS,İsim,tanımlayıcı_veri,komutDizisi,Boyut,yerelDeğişkenler,yığın_belleği;} metot_girdi;
static metot_girdi bildirilenYöntemler[64];static unsigned bildirilenYöntemSayısı;
static unsigned alan_adı[64],Alan_tanımlayıcı[64],Alan_sabit[64],bildirilenAlanSayısı;
static unsigned AL_değer(unsigned öğe_BAĞ_DEĞ_SAY){if(geçerli_konum>süre_değer||öğe_BAĞ_DEĞ_SAY>süre_değer-geçerli_konum){bilgi_teknolojisi_geçersiz=1;return 0;}unsigned veri_konum=geçerli_konum;geçerli_konum+=öğe_BAĞ_DEĞ_SAY;return veri_konum;}
static unsigned bayt_veri(void){unsigned veri_konum=AL_değer(1);return bilgi_teknolojisi_geçersiz?0:veri[veri_konum];}
static unsigned yarımDeğer(void){unsigned x_koordinatı=bayt_veri();return x_koordinatı<<8|bayt_veri();}
static uint32_t doluMu(void){uint32_t x_koordinatı=yarımDeğer();return x_koordinatı<<16|yarımDeğer();}
static int utf8SabitiyleEşleşir(unsigned sıraDizini,const char*dize_veri){return sıraDizini>0&&sıraDizini<sabit_havuz&&Etiketler_Liste[sıraDizini]==1&&strlen(dize_veri)==SANİYE_değer[sıraDizini]&&!memcmp(veri+ilkDeğer[sıraDizini],dize_veri,SANİYE_değer[sıraDizini]);}
static int eşitMetin(unsigned x_koordinatı,unsigned Y_koordinat){return x_koordinatı>0&&x_koordinatı<sabit_havuz&&Y_koordinat>0&&Y_koordinat<sabit_havuz&&Etiketler_Liste[x_koordinatı]==1&&Etiketler_Liste[Y_koordinat]==1&&SANİYE_değer[x_koordinatı]==SANİYE_değer[Y_koordinat]&&!memcmp(veri+ilkDeğer[x_koordinatı],veri+ilkDeğer[Y_koordinat],SANİYE_değer[x_koordinatı]);}
static void değerÜret(const char*Dosya_girdi,...){if(bilgi_teknolojisi_geçersiz)return;va_list bağımsız_değişken_DİZİ;va_start(bağımsız_değişken_DİZİ,Dosya_girdi);int öğe_BAĞ_DEĞ_SAY=vsnprintf(metin+Metin_boyutu,sizeof(metin)-Metin_boyutu,Dosya_girdi,bağımsız_değişken_DİZİ);va_end(bağımsız_değişken_DİZİ);if(öğe_BAĞ_DEĞ_SAY<0||(unsigned)öğe_BAĞ_DEĞ_SAY>=sizeof(metin)-Metin_boyutu){bilgi_teknolojisi_geçersiz=1;return;}Metin_boyutu+=öğe_BAĞ_DEĞ_SAY;}
static int tanımlayıcı_girdi(unsigned tanımlayıcı_değer,int*sonuç){
    if(tanımlayıcı_değer<1||tanımlayıcı_değer>=sabit_havuz||Etiketler_Liste[tanımlayıcı_değer]!=1)return -1;unsigned veri_konum=ilkDeğer[tanımlayıcı_değer],Bitiş_Ofset=veri_konum+SANİYE_değer[tanımlayıcı_değer];if(veri_konum>=Bitiş_Ofset||veri[veri_konum++]!='(')return -1;int girdi_BAĞ_DEĞ_SAY=0;
    while(veri_konum<Bitiş_Ofset&&veri[veri_konum]!=')'){
        unsigned kod_noktası=veri[veri_konum++];while(kod_noktası=='['&&veri_konum<Bitiş_Ofset)kod_noktası=veri[veri_konum++];
        if(kod_noktası=='L'){while(veri_konum<Bitiş_Ofset&&veri[veri_konum]!=';')veri_konum++;if(veri_konum==Bitiş_Ofset)return -1;veri_konum++;}
        else if(kod_noktası!='I'&&kod_noktası!='Z'&&kod_noktası!='B'&&kod_noktası!='C'&&kod_noktası!='S')return -1;
        if(++girdi_BAĞ_DEĞ_SAY>16)return -1;
    }
    if(veri_konum+1>=Bitiş_Ofset||veri[veri_konum++]!=')')return -1;*sonuç=veri[veri_konum]=='V'?0:1;
    if(veri[veri_konum]=='J'||veri[veri_konum]=='D'||veri[veri_konum]=='F')return -1;return girdi_BAĞ_DEĞ_SAY;
}
static void özellikler(void){unsigned öğe_BAĞ_DEĞ_SAY=yarımDeğer();for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY&&!bilgi_teknolojisi_geçersiz;sıraDizini++){yarımDeğer();unsigned Boyut=doluMu();AL_değer(Boyut);}}
static int ayrıştırmak_artış(void){
    if(doluMu()!=0xcafebabe)return -1;unsigned ikincil_sürüm=yarımDeğer(),sürüm_numarası=yarımDeğer();if(ikincil_sürüm||sürüm_numarası<45||sürüm_numarası>52)return -1;
    sabit_havuz=yarımDeğer();if(sabit_havuz<1||sabit_havuz>512)return -1;
    for(unsigned sıraDizini=1;sıraDizini<sabit_havuz&&!bilgi_teknolojisi_geçersiz;sıraDizini++){
        Etiketler_Liste[sıraDizini]=bayt_veri();switch(Etiketler_Liste[sıraDizini]){
        case 1:SANİYE_değer[sıraDizini]=yarımDeğer();ilkDeğer[sıraDizini]=AL_değer(SANİYE_değer[sıraDizini]);break;case 3:case 4:ilkDeğer[sıraDizini]=doluMu();break;
        case 5:case 6:AL_değer(8);if(++sıraDizini>=sabit_havuz)return -1;break;
        case 7:case 8:case 16:ilkDeğer[sıraDizini]=yarımDeğer();break;
        case 9:case 10:case 11:case 12:case 18:ilkDeğer[sıraDizini]=yarımDeğer();SANİYE_değer[sıraDizini]=yarımDeğer();break;
        case 15:ilkDeğer[sıraDizini]=bayt_veri();SANİYE_değer[sıraDizini]=yarımDeğer();break;default:return -1;
        }
    }
    yarımDeğer();geçerli_Sınıf=yarımDeğer();yarımDeğer();if(geçerli_Sınıf<1||geçerli_Sınıf>=sabit_havuz||Etiketler_Liste[geçerli_Sınıf]!=7||ilkDeğer[geçerli_Sınıf]<1||ilkDeğer[geçerli_Sınıf]>=sabit_havuz||Etiketler_Liste[ilkDeğer[geçerli_Sınıf]]!=1)return -1;unsigned arayüzler=yarımDeğer();AL_değer(arayüzler*2);
    bildirilenAlanSayısı=yarımDeğer();if(bildirilenAlanSayısı>64)return -1;
    for(unsigned sıraDizini=0;sıraDizini<bildirilenAlanSayısı&&!bilgi_teknolojisi_geçersiz;sıraDizini++){
        unsigned Yapılandırma_BITS=yarımDeğer();alan_adı[sıraDizini]=yarımDeğer();Alan_tanımlayıcı[sıraDizini]=yarımDeğer();
        if(!(Yapılandırma_BITS&8))return -1;
        unsigned girdi_BAĞ_DEĞ_SAY=yarımDeğer();for(unsigned içSıra=0;içSıra<girdi_BAĞ_DEĞ_SAY&&!bilgi_teknolojisi_geçersiz;içSıra++){
            unsigned İsim=yarımDeğer(),Boyut=doluMu();
            if(utf8SabitiyleEşleşir(İsim,"ConstantValue")){if(Boyut!=2)return -1;Alan_sabit[sıraDizini]=yarımDeğer();}
            else AL_değer(Boyut);
        }
    }
    bildirilenYöntemSayısı=yarımDeğer();if(bildirilenYöntemSayısı>64)return -1;
    for(unsigned sıraDizini=0;sıraDizini<bildirilenYöntemSayısı&&!bilgi_teknolojisi_geçersiz;sıraDizini++){
        metot_girdi*Grup_boyutlandırmak=bildirilenYöntemler+sıraDizini;Grup_boyutlandırmak->Yapılandırma_BITS=yarımDeğer();Grup_boyutlandırmak->İsim=yarımDeğer();Grup_boyutlandırmak->tanımlayıcı_veri=yarımDeğer();unsigned girdi_BAĞ_DEĞ_SAY=yarımDeğer();
        for(unsigned içSıra=0;içSıra<girdi_BAĞ_DEĞ_SAY&&!bilgi_teknolojisi_geçersiz;içSıra++){
            unsigned İsim=yarımDeğer(),Boyut=doluMu(),çalıştır=geçerli_konum;
            if(Boyut>süre_değer-geçerli_konum)return -1;
            if(utf8SabitiyleEşleşir(İsim,"Code")){
                Grup_boyutlandırmak->yığın_belleği=yarımDeğer();Grup_boyutlandırmak->yerelDeğişkenler=yarımDeğer();Grup_boyutlandırmak->Boyut=doluMu();Grup_boyutlandırmak->komutDizisi=AL_değer(Grup_boyutlandırmak->Boyut);
                if(Grup_boyutlandırmak->yığın_belleği>128||Grup_boyutlandırmak->yerelDeğişkenler>128||Grup_boyutlandırmak->Boyut>8192||yarımDeğer())return -1;özellikler();
            }else AL_değer(Boyut);
            if(geçerli_konum!=çalıştır+Boyut)return -1;
        }
        if(!utf8SabitiyleEşleşir(Grup_boyutlandırmak->İsim,"<init>")&&(!(Grup_boyutlandırmak->Yapılandırma_BITS&8)||(Grup_boyutlandırmak->Yapılandırma_BITS&(0x100|0x20))||!Grup_boyutlandırmak->Boyut))return -1;
    }
    özellikler();return bilgi_teknolojisi_geçersiz||geçerli_konum!=süre_değer?-1:0;
}
static void sabit_değer(unsigned tanımlayıcı_değer){
    if(!tanımlayıcı_değer||tanımlayıcı_değer>=sabit_havuz){bilgi_teknolojisi_geçersiz=1;return;}
    if(Etiketler_Liste[tanımlayıcı_değer]==3)değerÜret("P(%uU);",ilkDeğer[tanımlayıcı_değer]);
    else if(Etiketler_Liste[tanımlayıcı_değer]==8)değerÜret("P((W)k%u);",tanımlayıcı_değer);else bilgi_teknolojisi_geçersiz=1;
}
static void çağrıYap(unsigned tanımlayıcı_değer,int sanal_Ara){
    if(tanımlayıcı_değer<1||tanımlayıcı_değer>=sabit_havuz||(Etiketler_Liste[tanımlayıcı_değer]!=10&&Etiketler_Liste[tanımlayıcı_değer]!=11)||ilkDeğer[tanımlayıcı_değer]<1||ilkDeğer[tanımlayıcı_değer]>=sabit_havuz||Etiketler_Liste[ilkDeğer[tanımlayıcı_değer]]!=7||SANİYE_değer[tanımlayıcı_değer]<1||SANİYE_değer[tanımlayıcı_değer]>=sabit_havuz||Etiketler_Liste[SANİYE_değer[tanımlayıcı_değer]]!=12){bilgi_teknolojisi_geçersiz=1;return;}
    unsigned sahip_nesne=ilkDeğer[ilkDeğer[tanımlayıcı_değer]],İsim=ilkDeğer[SANİYE_değer[tanımlayıcı_değer]],tanımlayıcı_veri=SANİYE_değer[SANİYE_değer[tanımlayıcı_değer]];int sonuç=0,öğe_BAĞ_DEĞ_SAY=tanımlayıcı_girdi(tanımlayıcı_veri,&sonuç);if(öğe_BAĞ_DEĞ_SAY<0){bilgi_teknolojisi_geçersiz=1;return;}
    for(int sıraDizini=öğe_BAĞ_DEĞ_SAY;sıraDizini>0;sıraDizini--)değerÜret("x[%d]=Q();",sıraDizini-1);if(sanal_Ara)değerÜret("Q();");
    if(!sanal_Ara&&eşitMetin(sahip_nesne,ilkDeğer[geçerli_Sınıf])){
        unsigned Grup_boyutlandırmak=0;for(;Grup_boyutlandırmak<bildirilenYöntemSayısı;Grup_boyutlandırmak++)if(eşitMetin(İsim,bildirilenYöntemler[Grup_boyutlandırmak].İsim)&&eşitMetin(tanımlayıcı_veri,bildirilenYöntemler[Grup_boyutlandırmak].tanımlayıcı_veri))break;
        if(Grup_boyutlandırmak==bildirilenYöntemSayısı||!(bildirilenYöntemler[Grup_boyutlandırmak].Yapılandırma_BITS&8)){bilgi_teknolojisi_geçersiz=1;return;}
        if(sonuç)değerÜret("P(");değerÜret("m%u(",Grup_boyutlandırmak);for(int sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)değerÜret(sıraDizini?",x[%d]":"x[%d]",sıraDizini);değerÜret(sonuç?"));":" );");return;
    }
    if((sanal_Ara&&utf8SabitiyleEşleşir(sahip_nesne,"java/io/PrintStream")&& (utf8SabitiyleEşleşir(İsim,"print")||utf8SabitiyleEşleşir(İsim,"println")))||(!sanal_Ara&&utf8SabitiyleEşleşir(sahip_nesne,"Türkçe/Öz/metinÇıktısı"))){
        if(utf8SabitiyleEşleşir(tanımlayıcı_veri,"(I)V")&&(utf8SabitiyleEşleşir(İsim,"print")||utf8SabitiyleEşleşir(İsim,"println")||utf8SabitiyleEşleşir(İsim,"sayıYaz"))){değerÜret("jprint(x[0],1,%d);",utf8SabitiyleEşleşir(İsim,"print")?0:1);return;}
        if(utf8SabitiyleEşleşir(tanımlayıcı_veri,"(Ljava/lang/String;)V")&&(utf8SabitiyleEşleşir(İsim,"print")||utf8SabitiyleEşleşir(İsim,"println")||utf8SabitiyleEşleşir(İsim,"Yazma")||utf8SabitiyleEşleşir(İsim,"yazma_hat"))){değerÜret("jprint(x[0],0,%d);",utf8SabitiyleEşleşir(İsim,"print")||utf8SabitiyleEşleşir(İsim,"Yazma")?0:1);return;}
        if(utf8SabitiyleEşleşir(tanımlayıcı_veri,"()V")&&utf8SabitiyleEşleşir(İsim,"println")){değerÜret("jprint((W)\"\",0,1);");return;}
    }
    if(!sanal_Ara&&utf8SabitiyleEşleşir(sahip_nesne,"Türkçe/Öz/dosya")){
        if(utf8SabitiyleEşleşir(İsim,"Yazma")&&utf8SabitiyleEşleşir(tanımlayıcı_veri,"(Ljava/lang/String;Ljava/lang/String;)V")){değerÜret("jfwrite(x[0],x[1]);");return;}
        if(utf8SabitiyleEşleşir(İsim,"Okuma")&&utf8SabitiyleEşleşir(tanımlayıcı_veri,"(Ljava/lang/String;)Ljava/lang/String;")){değerÜret("P(jfread(x[0]));");return;}
    }
    bilgi_teknolojisi_geçersiz=1;
}
static void derlemek_metot(unsigned ARA_Dizin){
    metot_girdi*Grup_boyutlandırmak=bildirilenYöntemler+ARA_Dizin;if(utf8SabitiyleEşleşir(Grup_boyutlandırmak->İsim,"<init>"))return;int sonuç,öğe_BAĞ_DEĞ_SAY=tanımlayıcı_girdi(Grup_boyutlandırmak->tanımlayıcı_veri,&sonuç);if(öğe_BAĞ_DEĞ_SAY<0){bilgi_teknolojisi_geçersiz=1;return;}
    değerÜret("static W m%u(",ARA_Dizin);for(int sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)değerÜret(sıraDizini?",W a%d":"W a%d",sıraDizini);if(!öğe_BAĞ_DEĞ_SAY)değerÜret("void");
    if((unsigned)öğe_BAĞ_DEĞ_SAY>Grup_boyutlandırmak->yerelDeğişkenler){bilgi_teknolojisi_geçersiz=1;return;}
    değerÜret("){W v[%u]={0},s[128],x[16];int sp=0;W q,r;\n",Grup_boyutlandırmak->yerelDeğişkenler?Grup_boyutlandırmak->yerelDeğişkenler:1);for(int sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)değerÜret("v[%d]=a%d;",sıraDizini,sıraDizini);
    unsigned kaydedildi=süre_değer;süre_değer=Grup_boyutlandırmak->komutDizisi+Grup_boyutlandırmak->Boyut;geçerli_konum=Grup_boyutlandırmak->komutDizisi;
    while(geçerli_konum<süre_değer&&!bilgi_teknolojisi_geçersiz){unsigned komut_konum=geçerli_konum-Grup_boyutlandırmak->komutDizisi,işlem_değer_c96707fb=bayt_veri();değerÜret("L%u:;",komut_konum);
        if(işlem_değer_c96707fb==0){}
        else if(işlem_değer_c96707fb==1)değerÜret("P(0);");
        else if(işlem_değer_c96707fb>=2&&işlem_değer_c96707fb<=8)değerÜret("P(%uU);",işlem_değer_c96707fb-3);
        else if(işlem_değer_c96707fb==16){int değer=(int8_t)bayt_veri();değerÜret("P(%uU);",(unsigned)değer);}
        else if(işlem_değer_c96707fb==17){int değer=(int16_t)yarımDeğer();değerÜret("P(%uU);",(unsigned)değer);}
        else if(işlem_değer_c96707fb==18||işlem_değer_c96707fb==19)sabit_değer(işlem_değer_c96707fb==18?bayt_veri():yarımDeğer());
        else if(işlem_değer_c96707fb==21||işlem_değer_c96707fb==25){unsigned sıraDizini=bayt_veri();if(sıraDizini>=Grup_boyutlandırmak->yerelDeğişkenler)bilgi_teknolojisi_geçersiz=1;değerÜret("P(v[%u]);",sıraDizini);}
        else if((işlem_değer_c96707fb>=26&&işlem_değer_c96707fb<=29)||(işlem_değer_c96707fb>=42&&işlem_değer_c96707fb<=45)){unsigned sıraDizini=işlem_değer_c96707fb>=42?işlem_değer_c96707fb-42:işlem_değer_c96707fb-26;if(sıraDizini>=Grup_boyutlandırmak->yerelDeğişkenler)bilgi_teknolojisi_geçersiz=1;değerÜret("P(v[%u]);",sıraDizini);}
        else if(işlem_değer_c96707fb==54||işlem_değer_c96707fb==58){unsigned sıraDizini=bayt_veri();if(sıraDizini>=Grup_boyutlandırmak->yerelDeğişkenler)bilgi_teknolojisi_geçersiz=1;değerÜret("v[%u]=Q();",sıraDizini);}
        else if((işlem_değer_c96707fb>=59&&işlem_değer_c96707fb<=62)||(işlem_değer_c96707fb>=75&&işlem_değer_c96707fb<=78)){unsigned sıraDizini=işlem_değer_c96707fb>=75?işlem_değer_c96707fb-75:işlem_değer_c96707fb-59;if(sıraDizini>=Grup_boyutlandırmak->yerelDeğişkenler)bilgi_teknolojisi_geçersiz=1;değerÜret("v[%u]=Q();",sıraDizini);}
        else if(işlem_değer_c96707fb==46||işlem_değer_c96707fb==50||işlem_değer_c96707fb==51||işlem_değer_c96707fb==52||işlem_değer_c96707fb==53)değerÜret("q=Q();r=Q();P(*jindex(r,(int)q));");
        else if(işlem_değer_c96707fb==79||işlem_değer_c96707fb==83||işlem_değer_c96707fb==84||işlem_değer_c96707fb==85||işlem_değer_c96707fb==86)değerÜret("q=Q();r=Q();*jindex(Q(),(int)r)=%s;",işlem_değer_c96707fb==84?"(unsigned)(signed char)q":işlem_değer_c96707fb==85?"(unsigned short)q":işlem_değer_c96707fb==86?"(unsigned)(short)q":"q");
        else if(işlem_değer_c96707fb==87)değerÜret("Q();");
        else if(işlem_değer_c96707fb==89)değerÜret("q=Q();P(q);P(q);");
        else if(işlem_değer_c96707fb==90)değerÜret("q=Q();r=Q();P(q);P(r);P(q);");
        else if(işlem_değer_c96707fb==95)değerÜret("q=Q();r=Q();P(q);P(r);");
        else if(işlem_değer_c96707fb==96||işlem_değer_c96707fb==100||işlem_değer_c96707fb==104||işlem_değer_c96707fb==120||işlem_değer_c96707fb==124||işlem_değer_c96707fb==126||işlem_değer_c96707fb==128||işlem_değer_c96707fb==130){const char*kodlama_değer=işlem_değer_c96707fb==96?"+":işlem_değer_c96707fb==100?"-":işlem_değer_c96707fb==104?"*":işlem_değer_c96707fb==120?"<<":işlem_değer_c96707fb==124?">>":işlem_değer_c96707fb==126?"&":işlem_değer_c96707fb==128?"|":"^";değerÜret("q=Q();r=Q();P((unsigned)r%s(unsigned)q%s);",kodlama_değer,işlem_değer_c96707fb==120||işlem_değer_c96707fb==124?"%32":"");}
        else if(işlem_değer_c96707fb==108||işlem_değer_c96707fb==112)değerÜret("q=Q();r=Q();P((unsigned)jdivide((int)r,(int)q,%d));",işlem_değer_c96707fb==112);
        else if(işlem_değer_c96707fb==116)değerÜret("P(0U-(unsigned)Q());");
        else if(işlem_değer_c96707fb==122)değerÜret("q=Q();r=Q();P((unsigned)((int)r>>((unsigned)q&31)));");
        else if(işlem_değer_c96707fb==132){unsigned sıraDizini=bayt_veri();int fark=(int8_t)bayt_veri();if(sıraDizini>=Grup_boyutlandırmak->yerelDeğişkenler)bilgi_teknolojisi_geçersiz=1;değerÜret("v[%u]=(unsigned)v[%u]+%uU;",sıraDizini,sıraDizini,(unsigned)fark);}
        else if(işlem_değer_c96707fb>=145&&işlem_değer_c96707fb<=147)değerÜret("P((unsigned)(%s)Q());",işlem_değer_c96707fb==145?"signed char":işlem_değer_c96707fb==146?"unsigned short":"short");
        else if(işlem_değer_c96707fb>=153&&işlem_değer_c96707fb<=166){int hedef=(int)komut_konum+(int16_t)yarımDeğer();const char*Karşılaştırma_değer[]={"==","!=","<",">=",">","<="};if(hedef<0||hedef>=(int)Grup_boyutlandırmak->Boyut){bilgi_teknolojisi_geçersiz=1;break;}if(işlem_değer_c96707fb<159)değerÜret("if((int)Q()%s0)goto L%d;",Karşılaştırma_değer[işlem_değer_c96707fb-153],hedef);else if(işlem_değer_c96707fb<165)değerÜret("q=Q();r=Q();if((int)r%s(int)q)goto L%d;",Karşılaştırma_değer[işlem_değer_c96707fb-159],hedef);else değerÜret("q=Q();r=Q();if(r%sq)goto L%d;",işlem_değer_c96707fb==165?"==":"!=",hedef);}
        else if(işlem_değer_c96707fb==167){int hedef=(int)komut_konum+(int16_t)yarımDeğer();if(hedef<0||hedef>=(int)Grup_boyutlandırmak->Boyut)bilgi_teknolojisi_geçersiz=1;değerÜret("goto L%d;",hedef);}
        else if(işlem_değer_c96707fb==172||işlem_değer_c96707fb==176)değerÜret("return Q();");else if(işlem_değer_c96707fb==177)değerÜret("return 0;");
        else if(işlem_değer_c96707fb==178||işlem_değer_c96707fb==179){unsigned tanımlayıcı_değer=yarımDeğer();if(tanımlayıcı_değer<1||tanımlayıcı_değer>=sabit_havuz||Etiketler_Liste[tanımlayıcı_değer]!=9||ilkDeğer[tanımlayıcı_değer]>=sabit_havuz||SANİYE_değer[tanımlayıcı_değer]>=sabit_havuz||Etiketler_Liste[ilkDeğer[tanımlayıcı_değer]]!=7||Etiketler_Liste[SANİYE_değer[tanımlayıcı_değer]]!=12){bilgi_teknolojisi_geçersiz=1;break;}unsigned sahip_nesne=ilkDeğer[ilkDeğer[tanımlayıcı_değer]],İsim=ilkDeğer[SANİYE_değer[tanımlayıcı_değer]],tanımlayıcı_veri=SANİYE_değer[SANİYE_değer[tanımlayıcı_değer]];
            if(işlem_değer_c96707fb==178&&utf8SabitiyleEşleşir(sahip_nesne,"java/lang/System")&&utf8SabitiyleEşleşir(İsim,"out")&&utf8SabitiyleEşleşir(tanımlayıcı_veri,"Ljava/io/PrintStream;"))değerÜret("P(1);");
            else {unsigned Dosya_girdi=0;while(Dosya_girdi<bildirilenAlanSayısı&&(!eşitMetin(İsim,alan_adı[Dosya_girdi])||!eşitMetin(tanımlayıcı_veri,Alan_tanımlayıcı[Dosya_girdi])))Dosya_girdi++;if(!eşitMetin(sahip_nesne,ilkDeğer[geçerli_Sınıf])||Dosya_girdi==bildirilenAlanSayısı){bilgi_teknolojisi_geçersiz=1;break;}değerÜret(işlem_değer_c96707fb==178?"P(fields[%u]);":"fields[%u]=Q();",Dosya_girdi);}}
        else if(işlem_değer_c96707fb==182||işlem_değer_c96707fb==184)çağrıYap(yarımDeğer(),işlem_değer_c96707fb==182);
        else if(işlem_değer_c96707fb==188){unsigned TÜR_alan=bayt_veri();if(TÜR_alan!=4&&TÜR_alan!=5&&TÜR_alan!=8&&TÜR_alan!=9&&TÜR_alan!=10)bilgi_teknolojisi_geçersiz=1;değerÜret("P(jarray((int)Q()));");}
        else if(işlem_değer_c96707fb==190)değerÜret("P(jlength(Q()));");
        else if(işlem_değer_c96707fb==198||işlem_değer_c96707fb==199){int hedef=(int)komut_konum+(int16_t)yarımDeğer();if(hedef<0||hedef>=(int)Grup_boyutlandırmak->Boyut)bilgi_teknolojisi_geçersiz=1;değerÜret("if(Q()%s0)goto L%d;",işlem_değer_c96707fb==198?"==":"!=",hedef);}
        else bilgi_teknolojisi_geçersiz=1;
        if(bilgi_teknolojisi_geçersiz)printf("jaot: method %u bytecode %u at %u unsupported or malformed\n",ARA_Dizin,işlem_değer_c96707fb,komut_konum);
        değerÜret("\n");
    }
    süre_değer=kaydedildi;değerÜret("jfail();return 0;}\n");
}
static unsigned dize_ders(unsigned *veri_konum,unsigned Bitiş_Ofset){
    if(*veri_konum>=Bitiş_Ofset){bilgi_teknolojisi_geçersiz=1;return 0;}unsigned kod_noktası=veri[(*veri_konum)++];
    if(kod_noktası<128)return kod_noktası;
    unsigned öğe_BAĞ_DEĞ_SAY=kod_noktası>=0xc0&&kod_noktası<=0xdf?1:kod_noktası>=0xe0&&kod_noktası<=0xef?2:3;
    if(öğe_BAĞ_DEĞ_SAY==3||öğe_BAĞ_DEĞ_SAY>Bitiş_Ofset-*veri_konum){bilgi_teknolojisi_geçersiz=1;return 0;}unsigned değer=kod_noktası&((1u<<(6-öğe_BAĞ_DEĞ_SAY))-1);
    for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++){unsigned Sonraki_öğe=veri[(*veri_konum)++];if((Sonraki_öğe&0xc0)!=0x80)bilgi_teknolojisi_geçersiz=1;değer=değer<<6|(Sonraki_öğe&63);}
    if((öğe_BAĞ_DEĞ_SAY==1&&değer<128&&değer!=0)||(öğe_BAĞ_DEĞ_SAY==2&&değer<2048))bilgi_teknolojisi_geçersiz=1;return değer;
}
static void dize_sabit(unsigned tanımlayıcı_değer){
    unsigned işaretsizDeğer=ilkDeğer[tanımlayıcı_değer];if(işaretsizDeğer<1||işaretsizDeğer>=sabit_havuz||Etiketler_Liste[işaretsizDeğer]!=1){bilgi_teknolojisi_geçersiz=1;return;}değerÜret("static const unsigned char k%u[]={",tanımlayıcı_değer);
    unsigned veri_konum=ilkDeğer[işaretsizDeğer],Bitiş_Ofset=veri_konum+SANİYE_değer[işaretsizDeğer];
    while(veri_konum<Bitiş_Ofset&&!bilgi_teknolojisi_geçersiz){unsigned kod_noktası=dize_ders(&veri_konum,Bitiş_Ofset);
        if(kod_noktası>=0xd800&&kod_noktası<=0xdbff){unsigned altKısım=dize_ders(&veri_konum,Bitiş_Ofset);if(altKısım<0xdc00||altKısım>0xdfff){bilgi_teknolojisi_geçersiz=1;break;}kod_noktası=0x10000+((kod_noktası-0xd800)<<10)+altKısım-0xdc00;}
        else if(kod_noktası>=0xdc00&&kod_noktası<=0xdfff){bilgi_teknolojisi_geçersiz=1;break;}
        if(!kod_noktası){printf("jaot: embedded NUL string needs JVM mode\n");bilgi_teknolojisi_geçersiz=1;break;}
        if(kod_noktası<128)değerÜret("%u,",kod_noktası);
        else{unsigned öğe_BAĞ_DEĞ_SAY=kod_noktası<2048?2:kod_noktası<65536?3:4;değerÜret("%u,",(öğe_BAĞ_DEĞ_SAY==2?0xc0:öğe_BAĞ_DEĞ_SAY==3?0xe0:0xf0)|(kod_noktası>>(6*(öğe_BAĞ_DEĞ_SAY-1))));for(unsigned sıraDizini=öğe_BAĞ_DEĞ_SAY-1;sıraDizini;sıraDizini--)değerÜret("%u,",0x80|((kod_noktası>>(6*(sıraDizini-1)))&63));}
    }değerÜret("0};\n");
}
const char *javaÖnDerlemeKaynağı(const char*İsim){
    size_t öğe_BAĞ_DEĞ_SAY=strlen(İsim);
    if(öğe_BAĞ_DEĞ_SAY>4&&!strcmp(İsim+öğe_BAĞ_DEĞ_SAY-4,".jar")){
        if(jarAç(İsim)<0){printf("jaot: invalid JAR/Main-Class\n");return 0;}char yol[256];const char*girdi_metot=jarAna();öğe_BAĞ_DEĞ_SAY=strlen(girdi_metot);if(öğe_BAĞ_DEĞ_SAY+6>=sizeof(yol))return 0;
        for(unsigned sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)yol[sıraDizini]=girdi_metot[sıraDizini]=='.'?'/':girdi_metot[sıraDizini];strcpy(yol+öğe_BAĞ_DEĞ_SAY,".class");int girdi_BAĞ_DEĞ_SAY=jarOku(yol,veri,sizeof(veri));if(girdi_BAĞ_DEĞ_SAY<0)return 0;süre_değer=girdi_BAĞ_DEĞ_SAY;
    }else{intptr_t dosya_tanıtıcısı=kullanıcıÇağrısı(3,(uintptr_t)İsim,0,0,0,0,0);if(dosya_tanıtıcısı<0)return 0;intptr_t girdi_BAĞ_DEĞ_SAY=kullanıcıÇağrısı(9,dosya_tanıtıcısı,0,0,0,0,0);if(girdi_BAĞ_DEĞ_SAY<0||girdi_BAĞ_DEĞ_SAY>sizeof(veri)){kullanıcıÇağrısı(4,dosya_tanıtıcısı,0,0,0,0,0);return 0;}intptr_t GETİRİ_BAĞ_DEĞ_SAY=kullanıcıÇağrısı(2,dosya_tanıtıcısı,(uintptr_t)veri,girdi_BAĞ_DEĞ_SAY,0,0,0);kullanıcıÇağrısı(4,dosya_tanıtıcısı,0,0,0,0,0);if(GETİRİ_BAĞ_DEĞ_SAY!=girdi_BAĞ_DEĞ_SAY)return 0;süre_değer=girdi_BAĞ_DEĞ_SAY;}
    if(ayrıştırmak_artış()<0){printf("jaot: requires static Java 8 int/reference subset without exceptions\n");return 0;}
    değerÜret("typedef unsigned long W; extern void jfail(void);extern void jpush(W*,int*,W);extern W jpop(W*,int*);extern W jarray(int);extern W*jindex(W,int);extern int jlength(W),jdivide(int,int,int);extern void jprint(W,int,int);extern W jfread(W),jfwrite(W,W);static W fields[64];\n#define P(x) jpush(s,&sp,(W)(x))\n#define Q() jpop(s,&sp)\n");
    for(unsigned sıraDizini=1;sıraDizini<sabit_havuz&&!bilgi_teknolojisi_geçersiz;sıraDizini++)if(Etiketler_Liste[sıraDizini]==8)dize_sabit(sıraDizini);
    if(bilgi_teknolojisi_geçersiz)return 0;
    int giriş_noktası=-1,başlangıçDeğeri=-1;
    for(unsigned sıraDizini=0;sıraDizini<bildirilenYöntemSayısı;sıraDizini++)if(!utf8SabitiyleEşleşir(bildirilenYöntemler[sıraDizini].İsim,"<init>")){
        int sonuç,girdi_BAĞ_DEĞ_SAY=tanımlayıcı_girdi(bildirilenYöntemler[sıraDizini].tanımlayıcı_veri,&sonuç);if(girdi_BAĞ_DEĞ_SAY<0)return 0;değerÜret("static W m%u(",sıraDizini);for(int içSıra=0;içSıra<girdi_BAĞ_DEĞ_SAY;içSıra++)değerÜret(içSıra?",W":"W");if(!girdi_BAĞ_DEĞ_SAY)değerÜret("void");değerÜret(");\n");
        if(utf8SabitiyleEşleşir(bildirilenYöntemler[sıraDizini].İsim,"main")&&utf8SabitiyleEşleşir(bildirilenYöntemler[sıraDizini].tanımlayıcı_veri,"([Ljava/lang/String;)V")&&(bildirilenYöntemler[sıraDizini].Yapılandırma_BITS&9)==9)giriş_noktası=sıraDizini;
        if(utf8SabitiyleEşleşir(bildirilenYöntemler[sıraDizini].İsim,"<clinit>"))başlangıçDeğeri=sıraDizini;
    }
    if(giriş_noktası<0)return 0;for(unsigned sıraDizini=0;sıraDizini<bildirilenYöntemSayısı&&!bilgi_teknolojisi_geçersiz;sıraDizini++)derlemek_metot(sıraDizini);
    değerÜret("int main(int argc,char**argv){W a[9]={0};a[0]=argc>0?argc-1:0;for(int i=1;i<argc&&i<9;i++)a[i]=(W)argv[i];");
    for(unsigned sıraDizini=0;sıraDizini<bildirilenAlanSayısı;sıraDizini++)if(Alan_sabit[sıraDizini]){
        unsigned kod_noktası=Alan_sabit[sıraDizini];if(kod_noktası>=sabit_havuz)return 0;
        if(Etiketler_Liste[kod_noktası]==3)değerÜret("fields[%u]=%uU;",sıraDizini,ilkDeğer[kod_noktası]);else if(Etiketler_Liste[kod_noktası]==8)değerÜret("fields[%u]=(W)k%u;",sıraDizini,kod_noktası);else return 0;
    }
    if(başlangıçDeğeri>=0)değerÜret("m%d();",başlangıçDeğeri);değerÜret("m%d((W)a);return 0;}\n",giriş_noktası);
    return bilgi_teknolojisi_geçersiz?0:metin;
}

extern __typeof__(javaÖnDerlemeKaynağı) jaot_source __attribute__((alias("javaÖnDerlemeKaynağı")));
