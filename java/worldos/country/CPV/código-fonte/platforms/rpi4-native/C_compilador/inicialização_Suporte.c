#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "invocarRotina.h"
extern int main(int,char **);
static char argumento_MATRIZ[8][256];
int usuário_START(int semUtilização){
    (void)semUtilização;char *argumento_Lista[9];int contagemDeArgumentos=invocarCódigoDoUtilizador(15,UINTPTR_MAX,0,0,0,0,0);
    if(contagemDeArgumentos<0||contagemDeArgumentos>8)return 126;
    for(int índiceOrdinal=0;índiceOrdinal<contagemDeArgumentos;índiceOrdinal++){if(invocarCódigoDoUtilizador(15,índiceOrdinal,(uintptr_t)argumento_MATRIZ[índiceOrdinal],256,0,0,0)<0)return 126;argumento_Lista[índiceOrdinal]=argumento_MATRIZ[índiceOrdinal];}argumento_Lista[contagemDeArgumentos]=0;
    return main(contagemDeArgumentos,argumento_Lista);
}
void *memset(void*dados_cargo,int ponto_de_código,size_t item_CONT_NÚM){unsigned char*destino_dados=dados_cargo;while(item_CONT_NÚM--)*destino_dados++=ponto_de_código;return dados_cargo;}
void *memcpy(void*destino_dados,const void*cadeia_dados,size_t item_CONT_NÚM){unsigned char*primeiroValor=destino_dados;const unsigned char*SEGUNDO_VALOR=cadeia_dados;while(item_CONT_NÚM--)*primeiroValor++=*SEGUNDO_VALOR++;return destino_dados;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned coordenada_X,unsigned Y_coordenada,unsigned valorDaLargura,unsigned altura_VALOR,unsigned corDoPíxel){return tela_retângulo(coordenada_X,Y_coordenada,valorDaLargura,altura_VALOR,corDoPíxel);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return invocarCódigoDoUtilizador(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return aguardarTeclaDoEcrã();}
int emitir_retângulo(unsigned posiçãoHorizontal,unsigned Vertical_cargo,unsigned valorDaLargura,unsigned altura_VALOR,unsigned corDoPíxel){return pk_rectangle(posiçãoHorizontal,Vertical_cargo,valorDaLargura,altura_VALOR,corDoPíxel);}
unsigned milissegundos(void){return pk_ticks_ms();}
int aguardarPeloDesenho(void){return pk_graphics_wait();}
int larguraDoEcrã(void){return lerLarguraDoEcrã();}
int tela_altura(void){return leitura_tela_altura();}

extern __typeof__(usuário_START) user_start __attribute__((alias("usuário_START")));
