#include "InterfacciaBinariaDiEsempio.h"
int main(void) {
    if(Disegno_rettangolo(600,400,28,20,0x0000ff)<0)return 1;
    if(Disegno_rettangolo(600,425,28,20,0x00ff00)<0)return 2;
    if(Disegno_rettangolo(600,450,28,20,0xff0000)<0)return 3;
    uscitaTesto("C 그래픽: RGB\nEnter\n");
    return attendiIlDisegno()<0?4:0;
}
