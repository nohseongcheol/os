#include "../adlandırma/makineBağlantıAdları.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "çağrıYap.h"
#include "Dosya_ABI.h"
typedef unsigned long makine_Word;
static makine_Word dinamik_bellek[8192];static unsigned kullanılanKapasite;
void javaBaşarısızlığı(void){const char metin[]="AOT runtime error\n";yazma_Dosya_veri(2,metin,sizeof(metin)-1);kullanıcıÇağrısı(6,1,0,0,0,0,0);for(;;){}}
void javaYığınınaEkle(makine_Word *yığın_belleği,int *derinlikDeğeri,makine_Word değer){if(*derinlikDeğeri<0||*derinlikDeğeri>=128)javaBaşarısızlığı();yığın_belleği[(*derinlikDeğeri)++]=değer;}
makine_Word javaYığınındanÇıkar(makine_Word *yığın_belleği,int *derinlikDeğeri){if(*derinlikDeğeri<=0||*derinlikDeğeri>128)javaBaşarısızlığı();return yığın_belleği[--*derinlikDeğeri];}
makine_Word javaDizisi(int öğe_BAĞ_DEĞ_SAY){if(öğe_BAĞ_DEĞ_SAY<0||(unsigned)öğe_BAĞ_DEĞ_SAY+1>8192-kullanılanKapasite)javaBaşarısızlığı();makine_Word*veri_konum=dinamik_bellek+kullanılanKapasite;kullanılanKapasite+=öğe_BAĞ_DEĞ_SAY+1;veri_konum[0]=öğe_BAĞ_DEĞ_SAY;return (makine_Word)veri_konum;}
makine_Word *javaDizini(makine_Word nesne_Başvuru,int öğe_BAĞ_DEĞ_SAY){makine_Word*veri_konum=(makine_Word*)nesne_Başvuru;if(!veri_konum||öğe_BAĞ_DEĞ_SAY<0||(makine_Word)öğe_BAĞ_DEĞ_SAY>=veri_konum[0])javaBaşarısızlığı();return veri_konum+öğe_BAĞ_DEĞ_SAY+1;}
int javaUzunluğu(makine_Word nesne_Başvuru){if(!nesne_Başvuru)javaBaşarısızlığı();return *(makine_Word*)nesne_Başvuru;}
int javaBöl(int x_koordinatı,int Y_koordinat,int kalanDeğeri){if(!Y_koordinat)javaBaşarısızlığı();if(x_koordinatı==(-2147483647-1)&&Y_koordinat==-1)return kalanDeğeri?0:x_koordinatı;return kalanDeğeri?x_koordinatı%Y_koordinat:x_koordinatı/Y_koordinat;}
static unsigned süre_değer(const char*dize_veri){unsigned öğe_BAĞ_DEĞ_SAY=0;if(!dize_veri)javaBaşarısızlığı();while(dize_veri[öğe_BAĞ_DEĞ_SAY])öğe_BAĞ_DEĞ_SAY++;return öğe_BAĞ_DEĞ_SAY;}
void javaYazdır(makine_Word veri_konum,int sayısalDeğer,int satırSonu){
    if(sayısalDeğer){char SANİYE_değer[16];unsigned öğe_BAĞ_DEĞ_SAY=0;int değer=(int)veri_konum;unsigned işaretsizDeğer=değer<0?0-(unsigned)değer:değer;do{SANİYE_değer[öğe_BAĞ_DEĞ_SAY++]='0'+işaretsizDeğer%10;işaretsizDeğer/=10;}while(işaretsizDeğer);if(değer<0)SANİYE_değer[öğe_BAĞ_DEĞ_SAY++]='-';while(öğe_BAĞ_DEĞ_SAY)yazma_Dosya_veri(1,SANİYE_değer+--öğe_BAĞ_DEĞ_SAY,1);}
    else{const char*dize_veri=veri_konum?(const char*)veri_konum:"null";yazma_Dosya_veri(1,dize_veri,süre_değer(dize_veri));}if(satırSonu)yazma_Dosya_veri(1,"\n",1);
}
makine_Word javaDosyayaYaz(makine_Word yol,makine_Word değer){const char*dize_veri=(const char*)değer;unsigned öğe_BAĞ_DEĞ_SAY=süre_değer(dize_veri);int dosya_tanıtıcısı=açık_Dosya((const char*)yol,sadece_yazılabilir_değer|YoksaOluştur|kesmek_içindekiler,0600);if(dosya_tanıtıcısı<0)javaBaşarısızlığı();int dönenDeğer=yazma_Dosya_veri(dosya_tanıtıcısı,dize_veri,öğe_BAĞ_DEĞ_SAY);Kapat_Dosya(dosya_tanıtıcısı);if(dönenDeğer!=(int)öğe_BAĞ_DEĞ_SAY)javaBaşarısızlığı();return 0;}
makine_Word javaDosyadanOku(makine_Word yol){int dosya_tanıtıcısı=açık_Dosya((const char*)yol,salt_okunur_değer,0);if(dosya_tanıtıcısı<0)javaBaşarısızlığı();int öğe_BAĞ_DEĞ_SAY=dosya_boyutu(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0||öğe_BAĞ_DEĞ_SAY>16384||(unsigned)(öğe_BAĞ_DEĞ_SAY+8)/8>8192-kullanılanKapasite)javaBaşarısızlığı();char*veri_konum=(char*)(dinamik_bellek+kullanılanKapasite);kullanılanKapasite+=(öğe_BAĞ_DEĞ_SAY+8)/8;int dönenDeğer=dosyaVerisiniOku(dosya_tanıtıcısı,veri_konum,öğe_BAĞ_DEĞ_SAY);Kapat_Dosya(dosya_tanıtıcısı);if(dönenDeğer!=öğe_BAĞ_DEĞ_SAY)javaBaşarısızlığı();veri_konum[öğe_BAĞ_DEĞ_SAY]=0;return (makine_Word)veri_konum;}

extern __typeof__(javaUzunluğu) jlength __attribute__((alias("javaUzunluğu")));
extern __typeof__(javaYığınındanÇıkar) jpop __attribute__((alias("javaYığınındanÇıkar")));
extern __typeof__(javaBöl) jdivide __attribute__((alias("javaBöl")));
extern __typeof__(javaDizisi) jarray __attribute__((alias("javaDizisi")));
extern __typeof__(javaDizini) jindex __attribute__((alias("javaDizini")));
extern __typeof__(javaBaşarısızlığı) jfail __attribute__((alias("javaBaşarısızlığı")));
extern __typeof__(javaYığınınaEkle) jpush __attribute__((alias("javaYığınınaEkle")));
extern __typeof__(javaYazdır) jprint __attribute__((alias("javaYazdır")));
extern __typeof__(javaDosyayaYaz) jfwrite __attribute__((alias("javaDosyayaYaz")));
extern __typeof__(javaDosyadanOku) jfread __attribute__((alias("javaDosyadanOku")));
