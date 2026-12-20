#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "../computador/tela_informações.h"
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <time.h>
#include <stdlib.h>
void falhaFatalDoNúcleo(const char *descrição){fputs(descrição,stderr);abort();}
extern uintptr_t Quadro_Terminal(uintptr_t),Quadro_pixel(uintptr_t,uintptr_t,uintptr_t);
extern void Terminal_ponteiro(unsigned,int,int),Terminal_byte(unsigned);
extern int invocarEcrã(int,unsigned,int,int,int,int,int);
static uint32_t tela[1080][1936],Comparação_foto[1080][1936];
uintptr_t memóriaDeVídeoDaPlaca(void){return 1;}
static void compararTudo(void){
    Quadro_ponteiro(0,0,0);memcpy(Comparação_foto,tela,sizeof(tela));
    uint64_t Anterior_item=Quadro_desenho_CONT_NÚM();Quadro_Terminal(3);
    assert(memcmp(Comparação_foto,tela,sizeof(tela))==0);
    assert(Quadro_desenho_CONT_NÚM()==Anterior_item); /* 같은 화면을 repetir_VALOR 그려도 mostrar_VALOR 메모리에 쓰지 않는다. */
}
static void gravar_SMS(const char *texto){while(*texto)Terminal_byte((unsigned char)*texto++);}
int main(void){
    Quadro_Preparar_desenho(&tela[0][0],1920,1080,sizeof(tela[0]));
    Quadro_Terminal(300);gravar_SMS("primeiroElemento 창의 한글 dados\n");
    for(int ÍNDICE=1;ÍNDICE<4;ÍNDICE++){Quadro_Terminal(1);Quadro_Terminal(100+ÍNDICE);gravar_SMS("겹친 창의 한글 dados\n\033[41m색칠한 빈칸     \033[0m\n");}
    compararTudo();
    int posiçãoHorizontal=60,Vertical_cargo=102,extensãoEmLargura=568,altura_VALOR=360;
    uint64_t mover_LOG=0;double duraçãoDoMovimento=0;
    for(int SEQUÊNCIA_VALOR=0;SEQUÊNCIA_VALOR<80;SEQUÊNCIA_VALOR++){
        Terminal_ponteiro(1,posiçãoHorizontal+100,Vertical_cargo+15);
        int novaPosiçãoHorizontal=80+(SEQUÊNCIA_VALOR*37)%850,novaPosiçãoVertical=50+(SEQUÊNCIA_VALOR*13)%450;
        Quadro_pixel(1900,1050,0x123456); /* renovar região_VALOR 밖의 espaço_do_utilizador desenho_VALOR */
        uint64_t Anterior_item=Quadro_desenho_CONT_NÚM();clock_t iniciar=clock();
        Terminal_ponteiro(1,novaPosiçãoHorizontal+100,novaPosiçãoVertical+15);
        duraçãoDoMovimento+=(double)(clock()-iniciar)/CLOCKS_PER_SEC;
        mover_LOG+=Quadro_desenho_CONT_NÚM()-Anterior_item;
        assert(Quadro_desenho_CONT_NÚM()-Anterior_item<=2u*extensãoEmLargura*altura_VALOR);
        assert(tela[1050][1900]==0x123456);
        Quadro_pixel(1900,1050,0x302018);
        Terminal_ponteiro(0,novaPosiçãoHorizontal+100,novaPosiçãoVertical+15);posiçãoHorizontal=novaPosiçãoHorizontal;Vertical_cargo=novaPosiçãoVertical;
        compararTudo();
    }
    for(int SEQUÊNCIA_VALOR=0;SEQUÊNCIA_VALOR<40;SEQUÊNCIA_VALOR++){
        int novaLargura=360+(SEQUÊNCIA_VALOR*29)%700,novaAltura=216+(SEQUÊNCIA_VALOR*17)%350;
        if(novaLargura>1920-posiçãoHorizontal)novaLargura=1920-posiçãoHorizontal;if(novaAltura>1080-Vertical_cargo)novaAltura=1080-Vertical_cargo;
        Terminal_ponteiro(1,posiçãoHorizontal+extensãoEmLargura-4,Vertical_cargo+altura_VALOR-4);
        Terminal_ponteiro(1,posiçãoHorizontal+novaLargura-4,Vertical_cargo+novaAltura-4);
        uint64_t Anterior_item=Quadro_desenho_CONT_NÚM();
        Terminal_ponteiro(1,posiçãoHorizontal+novaLargura-4,Vertical_cargo+novaAltura-4);
        assert(Quadro_desenho_CONT_NÚM()==Anterior_item); /* 같은 좌표의 중복 Evento */
        Terminal_ponteiro(0,posiçãoHorizontal+novaLargura-4,Vertical_cargo+novaAltura-4);extensãoEmLargura=novaLargura;altura_VALOR=novaAltura;
        compararTudo();
    }
    /* 잘린 범위와 real_dados linha_de_entrada 간격을 지킨다. */
    for(int linha_de_entrada=0;linha_de_entrada<1080;linha_de_entrada++)for(int slot_entrada=1920;slot_entrada<1936;slot_entrada++)assert(tela[linha_de_entrada][slot_entrada]==0);
    assert(!Quadro_START_desenho(0,0,1920,33));
    printf("PASS: 80 moves, 40 resizes, 4 overlapping windows; %.3f ms/move; %llu framebuffer writes/move\n",duraçãoDoMovimento*1000/80,(unsigned long long)(mover_LOG/80));
    return 0;
}

extern __typeof__(memóriaDeVídeoDaPlaca) board_framebuffer __attribute__((alias("memóriaDeVídeoDaPlaca")));
extern __typeof__(falhaFatalDoNúcleo) kernel_panic __attribute__((alias("falhaFatalDoNúcleo")));
