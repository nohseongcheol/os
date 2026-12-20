#include "../adlandırma/makineBağlantıAdları.h"
#include "../makine/ekranBilgisi.h"
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <time.h>
#include <stdlib.h>
void çekirdekPaniği(const char *Açıklama){fputs(Açıklama,stderr);abort();}
extern uintptr_t Pano_Terminal(uintptr_t),Pano_piksel(uintptr_t,uintptr_t,uintptr_t);
extern void Terminal_işaretçi(unsigned,int,int),Terminal_bayt(unsigned);
extern int ekranıÇağır(int,unsigned,int,int,int,int,int);
static uint32_t ekran[1080][1936],Karşılaştırma_RESİM[1080][1936];
uintptr_t kartEkranArabelleği(void){return 1;}
static void tümünüKarşılaştır(void){
    Pano_işaretçi(0,0,0);memcpy(Karşılaştırma_RESİM,ekran,sizeof(ekran));
    uint64_t Önceki_öğe=Pano_çizim_BAĞ_DEĞ_SAY();Pano_Terminal(3);
    assert(memcmp(Karşılaştırma_RESİM,ekran,sizeof(ekran))==0);
    assert(Pano_çizim_BAĞ_DEĞ_SAY()==Önceki_öğe); /* 같은 화면을 yeniden_denemek_değer 그려도 şov_değer 메모리에 쓰지 않는다. */
}
static void yazma_SMS(const char *metin){while(*metin)Terminal_bayt((unsigned char)*metin++);}
int main(void){
    Pano_Hazırlan_çizim(&ekran[0][0],1920,1080,sizeof(ekran[0]));
    Pano_Terminal(300);yazma_SMS("ilkÖge 창의 한글 veri\n");
    for(int Dizin=1;Dizin<4;Dizin++){Pano_Terminal(1);Pano_Terminal(100+Dizin);yazma_SMS("겹친 창의 한글 veri\n\033[41m색칠한 빈칸     \033[0m\n");}
    tümünüKarşılaştır();
    int yatayKonum=60,Dikey_konum=102,genişlikAralığı=568,boyu=360;
    uint64_t taşımak_LOG=0;double hareketZamanı=0;
    for(int dizi_değer=0;dizi_değer<80;dizi_değer++){
        Terminal_işaretçi(1,yatayKonum+100,Dikey_konum+15);
        int yeniYatayKonum=80+(dizi_değer*37)%850,yeniDikeyKonum=50+(dizi_değer*13)%450;
        Pano_piksel(1900,1050,0x123456); /* yenilemek bölge_değer 밖의 kullanıcı_alanı çizim_değer */
        uint64_t Önceki_öğe=Pano_çizim_BAĞ_DEĞ_SAY();clock_t çalıştır=clock();
        Terminal_işaretçi(1,yeniYatayKonum+100,yeniDikeyKonum+15);
        hareketZamanı+=(double)(clock()-çalıştır)/CLOCKS_PER_SEC;
        taşımak_LOG+=Pano_çizim_BAĞ_DEĞ_SAY()-Önceki_öğe;
        assert(Pano_çizim_BAĞ_DEĞ_SAY()-Önceki_öğe<=2u*genişlikAralığı*boyu);
        assert(ekran[1050][1900]==0x123456);
        Pano_piksel(1900,1050,0x302018);
        Terminal_işaretçi(0,yeniYatayKonum+100,yeniDikeyKonum+15);yatayKonum=yeniYatayKonum;Dikey_konum=yeniDikeyKonum;
        tümünüKarşılaştır();
    }
    for(int dizi_değer=0;dizi_değer<40;dizi_değer++){
        int yeniGenişlik=360+(dizi_değer*29)%700,yeniYükseklik=216+(dizi_değer*17)%350;
        if(yeniGenişlik>1920-yatayKonum)yeniGenişlik=1920-yatayKonum;if(yeniYükseklik>1080-Dikey_konum)yeniYükseklik=1080-Dikey_konum;
        Terminal_işaretçi(1,yatayKonum+genişlikAralığı-4,Dikey_konum+boyu-4);
        Terminal_işaretçi(1,yatayKonum+yeniGenişlik-4,Dikey_konum+yeniYükseklik-4);
        uint64_t Önceki_öğe=Pano_çizim_BAĞ_DEĞ_SAY();
        Terminal_işaretçi(1,yatayKonum+yeniGenişlik-4,Dikey_konum+yeniYükseklik-4);
        assert(Pano_çizim_BAĞ_DEĞ_SAY()==Önceki_öğe); /* 같은 좌표의 중복 Olay */
        Terminal_işaretçi(0,yatayKonum+yeniGenişlik-4,Dikey_konum+yeniYükseklik-4);genişlikAralığı=yeniGenişlik;boyu=yeniYükseklik;
        tümünüKarşılaştır();
    }
    /* 잘린 범위와 fiili_veri girdi_satırı 간격을 지킨다. */
    for(int girdi_satırı=0;girdi_satırı<1080;girdi_satırı++)for(int yuva_girdi=1920;yuva_girdi<1936;yuva_girdi++)assert(ekran[girdi_satırı][yuva_girdi]==0);
    assert(!Pano_Start_çizim(0,0,1920,33));
    printf("PASS: 80 moves, 40 resizes, 4 overlapping windows; %.3f ms/move; %llu framebuffer writes/move\n",hareketZamanı*1000/80,(unsigned long long)(taşımak_LOG/80));
    return 0;
}

extern __typeof__(kartEkranArabelleği) board_framebuffer __attribute__((alias("kartEkranArabelleği")));
extern __typeof__(çekirdekPaniği) kernel_panic __attribute__((alias("çekirdekPaniği")));
