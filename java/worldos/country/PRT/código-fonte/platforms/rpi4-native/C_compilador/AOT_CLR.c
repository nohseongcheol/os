#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "invocarRotina.h"
#include "Arquivo_ABI.h"
typedef unsigned long computador_Word;
static computador_Word memória_dinâmica[8192];static unsigned capacidadeUsada;
void sinalizarFalhaJava(void){const char texto[]="AOT runtime error\n";gravar_Arquivo_dados(2,texto,sizeof(texto)-1);invocarCódigoDoUtilizador(6,1,0,0,0,0,0);for(;;){}}
void empilharEmJava(computador_Word *memória_de_pilha,int *valorDaProfundidade,computador_Word VALOR){if(*valorDaProfundidade<0||*valorDaProfundidade>=128)sinalizarFalhaJava();memória_de_pilha[(*valorDaProfundidade)++]=VALOR;}
computador_Word retirarDaPilhaJava(computador_Word *memória_de_pilha,int *valorDaProfundidade){if(*valorDaProfundidade<=0||*valorDaProfundidade>128)sinalizarFalhaJava();return memória_de_pilha[--*valorDaProfundidade];}
computador_Word vetorJava(int item_CONT_NÚM){if(item_CONT_NÚM<0||(unsigned)item_CONT_NÚM+1>8192-capacidadeUsada)sinalizarFalhaJava();computador_Word*dados_cargo=memória_dinâmica+capacidadeUsada;capacidadeUsada+=item_CONT_NÚM+1;dados_cargo[0]=item_CONT_NÚM;return (computador_Word)dados_cargo;}
computador_Word *índiceEmJava(computador_Word objeto_Referência,int item_CONT_NÚM){computador_Word*dados_cargo=(computador_Word*)objeto_Referência;if(!dados_cargo||item_CONT_NÚM<0||(computador_Word)item_CONT_NÚM>=dados_cargo[0])sinalizarFalhaJava();return dados_cargo+item_CONT_NÚM+1;}
int comprimentoEmJava(computador_Word objeto_Referência){if(!objeto_Referência)sinalizarFalhaJava();return *(computador_Word*)objeto_Referência;}
int dividirEmJava(int coordenada_X,int Y_coordenada,int valorDoResto){if(!Y_coordenada)sinalizarFalhaJava();if(coordenada_X==(-2147483647-1)&&Y_coordenada==-1)return valorDoResto?0:coordenada_X;return valorDoResto?coordenada_X%Y_coordenada:coordenada_X/Y_coordenada;}
static unsigned duração_VALOR(const char*cadeia_dados){unsigned item_CONT_NÚM=0;if(!cadeia_dados)sinalizarFalhaJava();while(cadeia_dados[item_CONT_NÚM])item_CONT_NÚM++;return item_CONT_NÚM;}
void imprimirEmJava(computador_Word dados_cargo,int valorNumérico,int mudançaDeLinha){
    if(valorNumérico){char SEGUNDO_VALOR[16];unsigned item_CONT_NÚM=0;int VALOR=(int)dados_cargo;unsigned valorSemSinal=VALOR<0?0-(unsigned)VALOR:VALOR;do{SEGUNDO_VALOR[item_CONT_NÚM++]='0'+valorSemSinal%10;valorSemSinal/=10;}while(valorSemSinal);if(VALOR<0)SEGUNDO_VALOR[item_CONT_NÚM++]='-';while(item_CONT_NÚM)gravar_Arquivo_dados(1,SEGUNDO_VALOR+--item_CONT_NÚM,1);}
    else{const char*cadeia_dados=dados_cargo?(const char*)dados_cargo:"null";gravar_Arquivo_dados(1,cadeia_dados,duração_VALOR(cadeia_dados));}if(mudançaDeLinha)gravar_Arquivo_dados(1,"\n",1);
}
computador_Word escreverFicheiroJava(computador_Word caminho,computador_Word VALOR){const char*cadeia_dados=(const char*)VALOR;unsigned item_CONT_NÚM=duração_VALOR(cadeia_dados);int identificador_de_arquivo=abrir_Arquivo((const char*)caminho,somente_gravação_VALOR|CriarSeAusente|cortar_Sumário,0600);if(identificador_de_arquivo<0)sinalizarFalhaJava();int valorDevolvido=gravar_Arquivo_dados(identificador_de_arquivo,cadeia_dados,item_CONT_NÚM);Close_Arquivo(identificador_de_arquivo);if(valorDevolvido!=(int)item_CONT_NÚM)sinalizarFalhaJava();return 0;}
computador_Word lerFicheiroJava(computador_Word caminho){int identificador_de_arquivo=abrir_Arquivo((const char*)caminho,somente_leitura_VALOR,0);if(identificador_de_arquivo<0)sinalizarFalhaJava();int item_CONT_NÚM=tamanho_do_arquivo(identificador_de_arquivo);if(item_CONT_NÚM<0||item_CONT_NÚM>16384||(unsigned)(item_CONT_NÚM+8)/8>8192-capacidadeUsada)sinalizarFalhaJava();char*dados_cargo=(char*)(memória_dinâmica+capacidadeUsada);capacidadeUsada+=(item_CONT_NÚM+8)/8;int valorDevolvido=leitura_Arquivo_dados(identificador_de_arquivo,dados_cargo,item_CONT_NÚM);Close_Arquivo(identificador_de_arquivo);if(valorDevolvido!=item_CONT_NÚM)sinalizarFalhaJava();dados_cargo[item_CONT_NÚM]=0;return (computador_Word)dados_cargo;}

extern __typeof__(comprimentoEmJava) jlength __attribute__((alias("comprimentoEmJava")));
extern __typeof__(retirarDaPilhaJava) jpop __attribute__((alias("retirarDaPilhaJava")));
extern __typeof__(dividirEmJava) jdivide __attribute__((alias("dividirEmJava")));
extern __typeof__(vetorJava) jarray __attribute__((alias("vetorJava")));
extern __typeof__(índiceEmJava) jindex __attribute__((alias("índiceEmJava")));
extern __typeof__(sinalizarFalhaJava) jfail __attribute__((alias("sinalizarFalhaJava")));
extern __typeof__(empilharEmJava) jpush __attribute__((alias("empilharEmJava")));
extern __typeof__(imprimirEmJava) jprint __attribute__((alias("imprimirEmJava")));
extern __typeof__(escreverFicheiroJava) jfwrite __attribute__((alias("escreverFicheiroJava")));
extern __typeof__(lerFicheiroJava) jfread __attribute__((alias("lerFicheiroJava")));
