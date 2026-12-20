#include "../adlandırma/makineBağlantıAdları.h"
#include "çağrıYap.h"
extern int main(int,char **);
static char bağımsız_değişken_DİZİ[8][256];
int kullanıcı_Start(int kullanılmayan){
    (void)kullanılmayan;char *bağımsız_değişken_Liste[9];int argümanAdedi=kullanıcıÇağrısı(15,UINTPTR_MAX,0,0,0,0,0);
    if(argümanAdedi<0||argümanAdedi>8)return 126;
    for(int sıraDizini=0;sıraDizini<argümanAdedi;sıraDizini++){if(kullanıcıÇağrısı(15,sıraDizini,(uintptr_t)bağımsız_değişken_DİZİ[sıraDizini],256,0,0,0)<0)return 126;bağımsız_değişken_Liste[sıraDizini]=bağımsız_değişken_DİZİ[sıraDizini];}bağımsız_değişken_Liste[argümanAdedi]=0;
    return main(argümanAdedi,bağımsız_değişken_Liste);
}
void *memset(void*veri_konum,int kod_noktası,size_t öğe_BAĞ_DEĞ_SAY){unsigned char*hedef_veri=veri_konum;while(öğe_BAĞ_DEĞ_SAY--)*hedef_veri++=kod_noktası;return veri_konum;}
void *memcpy(void*hedef_veri,const void*dize_veri,size_t öğe_BAĞ_DEĞ_SAY){unsigned char*ilkDeğer=hedef_veri;const unsigned char*SANİYE_değer=dize_veri;while(öğe_BAĞ_DEĞ_SAY--)*ilkDeğer++=*SANİYE_değer++;return hedef_veri;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_koordinatı,unsigned Y_koordinat,unsigned genişliği,unsigned boyu,unsigned pikselRengi){return ekranDikdörtgeni(x_koordinatı,Y_koordinat,genişliği,boyu,pikselRengi);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return kullanıcıÇağrısı(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return ekranTuşunuBekle();}
int Çizim_dikdörtgen(unsigned yatayKonum,unsigned Dikey_konum,unsigned genişliği,unsigned boyu,unsigned pikselRengi){return pk_rectangle(yatayKonum,Dikey_konum,genişliği,boyu,pikselRengi);}
unsigned milisaniye(void){return pk_ticks_ms();}
int çizimiBekle(void){return pk_graphics_wait();}
int ekranGenişliği(void){return ekranGenişliğiniOku();}
int ekranYüksekliği(void){return ekranYüksekliğiniOku();}

extern __typeof__(kullanıcı_Start) user_start __attribute__((alias("kullanıcı_Start")));
