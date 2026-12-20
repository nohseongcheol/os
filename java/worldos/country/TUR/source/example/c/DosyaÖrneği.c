#include "ÖrnekÇağrıArayüzü.h"
int main(void) {
    const char veri[]="C dosya: Türkçe 😀\n";
    int dosya=açık_Dosya("c.txt",R_W|YoksaOluştur|kesmek_içindekiler,0600);
    if(dosya<0)return 1;
    if(yazma_Dosya_veri(dosya,veri,sizeof(veri)-1)!=sizeof(veri)-1)return 2;
    if(arama_Dosya(dosya,0,Baştan)!=0)return 3;
    char metinDeğeriniOku[128]={0};int süre_değer=dosyaVerisiniOku(dosya,metinDeğeriniOku,sizeof(metinDeğeriniOku)-1);
    Kapat_Dosya(dosya);
    if(süre_değer!=sizeof(veri)-1)return 4;
    for(int sayı=0;sayı<süre_değer;sayı++)if(veri[sayı]!=metinDeğeriniOku[sayı])return 5;
    return metinÇıktısı(metinDeğeriniOku);
}
