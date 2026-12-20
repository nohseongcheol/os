#include "ÖrnekÇağrıArayüzü.h"
int main(void) {
    if(Çizim_dikdörtgen(600,400,28,20,0x0000ff)<0)return 1;
    if(Çizim_dikdörtgen(600,425,28,20,0x00ff00)<0)return 2;
    if(Çizim_dikdörtgen(600,450,28,20,0xff0000)<0)return 3;
    metinÇıktısı("C 그래픽: RGB\nEnter\n");
    return çizimiBekle()<0?4:0;
}
