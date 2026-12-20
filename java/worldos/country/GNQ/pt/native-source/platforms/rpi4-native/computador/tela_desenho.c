/* real_dados tela 메모리와 기존 C invocarRotina 규약만 연결한다. 합성 구현은 códigoFonte/ComposiçãoEcrã.java. */
#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "tela_informações.h"
static volatile uint32_t *listaDePíxeis;
static unsigned tela_LIN_Contagem_de_Palavras, larguraDoEcrã, tela_altura;
extern void prepararDesenhoJava(int,int),terminarDesenhoJava(void),desenharRetânguloJava(int,int,int,int,int),desenharPonteiroJava(int,int,int);
extern int larguraDoDesenhoJava(void),alturaDoDesenhoJava(void),parteBaixaDoContadorGráficoJava(void),parteAltaDoContadorGráficoJava(void);
extern int recortarDesenhoJava(int,int,int,int),valorDoRecorteJava(int),iniciarDesenhoJava(int,int,int,int),desenharPíxelJava(int,int,int);
uintptr_t lerDaMemóriaDeVídeoDaPlaca(uintptr_t posiçãoHorizontal,uintptr_t Vertical_cargo){
    return listaDePíxeis&&posiçãoHorizontal<larguraDoEcrã&&Vertical_cargo<tela_altura?listaDePíxeis[Vertical_cargo*tela_LIN_Contagem_de_Palavras+posiçãoHorizontal]:0;
}
void escreverNaMemóriaDeVídeoDaPlaca(uintptr_t posiçãoHorizontal,uintptr_t Vertical_cargo,uintptr_t valorDaCor){
    if(listaDePíxeis&&posiçãoHorizontal<larguraDoEcrã&&Vertical_cargo<tela_altura)listaDePíxeis[Vertical_cargo*tela_LIN_Contagem_de_Palavras+posiçãoHorizontal]=(uint32_t)valorDaCor;
}
void Quadro_Preparar_desenho(volatile uint32_t *dados,unsigned extensãoEmLargura,unsigned duração_VALOR,unsigned entrelinhamento_VALOR){
    listaDePíxeis=dados;larguraDoEcrã=extensãoEmLargura;tela_altura=duração_VALOR;tela_LIN_Contagem_de_Palavras=entrelinhamento_VALOR/4;prepararDesenhoJava((int)extensãoEmLargura,(int)duração_VALOR);
}
uintptr_t larguraDoEcrãDaPlaca(void){return (unsigned)larguraDoDesenhoJava();}
uintptr_t Quadro_tela_altura(void){return (unsigned)alturaDoDesenhoJava();}
uint64_t Quadro_desenho_CONT_NÚM(void){return ((uint64_t)(uint32_t)parteAltaDoContadorGráficoJava()<<32)|(uint32_t)parteBaixaDoContadorGráficoJava();}
uint32_t Quadro_leitura_tela(unsigned posiçãoHorizontal,unsigned Vertical_cargo){return (uint32_t)lerDaMemóriaDeVídeoDaPlaca(posiçãoHorizontal,Vertical_cargo);}
int limitesDeDesenhoDaPlaca(int *posiçãoHorizontal,int *Vertical_cargo,int *extensãoEmLargura,int *duração_VALOR){
    if(!recortarDesenhoJava(*posiçãoHorizontal,*Vertical_cargo,*extensãoEmLargura,*duração_VALOR))return 0;
    *posiçãoHorizontal=valorDoRecorteJava(0);*Vertical_cargo=valorDoRecorteJava(1);*extensãoEmLargura=valorDoRecorteJava(2);*duração_VALOR=valorDoRecorteJava(3);return 1;
}
int Quadro_START_desenho(int posiçãoHorizontal,int Vertical_cargo,int extensãoEmLargura,int duração_VALOR){return iniciarDesenhoJava(posiçãoHorizontal,Vertical_cargo,extensãoEmLargura,duração_VALOR);}
void Quadro_fim_desenho(void){terminarDesenhoJava();}
uintptr_t Quadro_pixel(uintptr_t posiçãoHorizontal,uintptr_t Vertical_cargo,uintptr_t valorDaCor){return (unsigned)desenharPíxelJava((int)posiçãoHorizontal,(int)Vertical_cargo,(int)valorDaCor);}
void Quadro_retângulo_preencher(int posiçãoHorizontal,int Vertical_cargo,int extensãoEmLargura,int duração_VALOR,uint32_t valorDaCor){desenharRetânguloJava(posiçãoHorizontal,Vertical_cargo,extensãoEmLargura,duração_VALOR,(int)valorDaCor);}
void Quadro_ponteiro(int posiçãoHorizontal,int Vertical_cargo,unsigned forma_VALOR){desenharPonteiroJava(posiçãoHorizontal,Vertical_cargo,(int)forma_VALOR);}

extern __typeof__(Quadro_pixel) board_pixel __attribute__((alias("Quadro_pixel")));
extern __typeof__(escreverNaMemóriaDeVídeoDaPlaca) board_framebuffer_write __attribute__((alias("escreverNaMemóriaDeVídeoDaPlaca")));
extern __typeof__(lerDaMemóriaDeVídeoDaPlaca) board_framebuffer_read __attribute__((alias("lerDaMemóriaDeVídeoDaPlaca")));
