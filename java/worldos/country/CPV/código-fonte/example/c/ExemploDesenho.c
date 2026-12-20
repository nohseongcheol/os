#include "InterfaceBináriaDeExemplo.h"
int main(void) {
    if(emitir_retângulo(600,400,28,20,0x0000ff)<0)return 1;
    if(emitir_retângulo(600,425,28,20,0x00ff00)<0)return 2;
    if(emitir_retângulo(600,450,28,20,0xff0000)<0)return 3;
    saídaTexto("C 그래픽: RGB\nEnter\n");
    return aguardarPeloDesenho()<0?4:0;
}
