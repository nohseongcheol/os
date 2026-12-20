#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "tela_informações.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t Quadro_pixel(uintptr_t,uintptr_t,uintptr_t),Quadro_Terminal(uintptr_t);
extern void Terminal_glifo(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int área_VALOR,pai,coordenada_X,Y_coordenada,larguraPedida,solicitado_altura_VALOR,estáEmExibição,manual_Layout,Layout_Policy;unsigned texto[128],duração_VALOR; } Widget_Estado;
static Widget_Estado nósDaEstrutura[4][32];
static int Destaques[4],Evento_Lista[4][16];static unsigned primeiraEntrada[4],entrada_CONT_NÚM_8f7753a1[4],resultadoSemSinal[4],inteiroLongoSemSinal[4];
static void Evento(int proprietário_objeto,int VALOR){if(entrada_CONT_NÚM_8f7753a1[proprietário_objeto]<16){Evento_Lista[proprietário_objeto][(primeiraEntrada[proprietário_objeto]+entrada_CONT_NÚM_8f7753a1[proprietário_objeto])%16]=VALOR;entrada_CONT_NÚM_8f7753a1[proprietário_objeto]++;}}
static Widget_Estado *elemento_VALOR(int proprietário_objeto,int identificador_VALOR){return proprietário_objeto>=0&&proprietário_objeto<4&&identificador_VALOR>0&&identificador_VALOR<=32&&nósDaEstrutura[proprietário_objeto][identificador_VALOR-1].área_VALOR?&nósDaEstrutura[proprietário_objeto][identificador_VALOR-1]:0;}
static void regiãoRetangular(int coordenada_X,int Y_coordenada,int larguraPedida,int solicitado_altura_VALOR,unsigned corDoPixel){Quadro_retângulo_preencher(coordenada_X,Y_coordenada,larguraPedida,solicitado_altura_VALOR,corDoPixel);}
int telaVisível(int proprietário_objeto){if(proprietário_objeto<0||proprietário_objeto>=4)return 0;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(nósDaEstrutura[proprietário_objeto][índiceOrdinal].área_VALOR==1&&nósDaEstrutura[proprietário_objeto][índiceOrdinal].estáEmExibição)return 1;return 0;}
void inicializar_tela(int proprietário_objeto){memset(nósDaEstrutura[proprietário_objeto],0,sizeof(nósDaEstrutura[proprietário_objeto]));entrada_CONT_NÚM_8f7753a1[proprietário_objeto]=primeiraEntrada[proprietário_objeto]=Destaques[proprietário_objeto]=inteiroLongoSemSinal[proprietário_objeto]=0;}
static void posição(int proprietário_objeto,Widget_Estado *larguraPedida,int *coordenada_X,int *Y_coordenada){*coordenada_X=larguraPedida->coordenada_X;*Y_coordenada=larguraPedida->Y_coordenada;int dados_cargo=larguraPedida->pai;for(int item_CONT_NÚM=0;dados_cargo&&item_CONT_NÚM<32;item_CONT_NÚM++){Widget_Estado *ladoSuperior=elemento_VALOR(proprietário_objeto,dados_cargo);if(!ladoSuperior)break;*coordenada_X+=ladoSuperior->coordenada_X;*Y_coordenada+=ladoSuperior->Y_coordenada+(ladoSuperior->área_VALOR==1?30:0);dados_cargo=ladoSuperior->pai;}}
static int estáApresentado(int proprietário_objeto,Widget_Estado *larguraPedida){for(int item_CONT_NÚM=0;item_CONT_NÚM<32;item_CONT_NÚM++){if(!larguraPedida->estáEmExibição)return 0;if(larguraPedida->área_VALOR==1)return 1;larguraPedida=elemento_VALOR(proprietário_objeto,larguraPedida->pai);if(!larguraPedida)return 0;}return 0;}
static void texto(int coordenada_X,int Y_coordenada,Widget_Estado *larguraPedida,int dadosMáximos,unsigned corDoPixel,unsigned corDeFundo){int em_dia_cargo=0;for(unsigned índiceOrdinal=0;índiceOrdinal<larguraPedida->duração_VALOR;índiceOrdinal++){unsigned codificação_de_caracteres=larguraPedida->texto[índiceOrdinal],valorDaLargura=codificação_de_caracteres>=256?16:8;if(em_dia_cargo+(int)valorDaLargura>dadosMáximos)break;Terminal_glifo(coordenada_X+em_dia_cargo,Y_coordenada,codificação_de_caracteres,corDoPixel,corDeFundo);em_dia_cargo+=valorDaLargura;}}
void redesenharTela(int proprietário_objeto){
    if(!telaVisível(proprietário_objeto))return;
    for(int processamento_ordem=1;processamento_ordem<=5;processamento_ordem++)for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++){
        Widget_Estado *larguraPedida=&nósDaEstrutura[proprietário_objeto][índiceOrdinal];if(larguraPedida->área_VALOR!=processamento_ordem||!estáApresentado(proprietário_objeto,larguraPedida))continue;int coordenada_X,Y_coordenada;posição(proprietário_objeto,larguraPedida,&coordenada_X,&Y_coordenada);
        if(processamento_ordem==1){regiãoRetangular(coordenada_X,Y_coordenada,larguraPedida->larguraPedida,larguraPedida->solicitado_altura_VALOR,0xeee9e0);regiãoRetangular(coordenada_X,Y_coordenada,larguraPedida->larguraPedida,30,0x905020);texto(coordenada_X+10,Y_coordenada+7,larguraPedida,larguraPedida->larguraPedida-50,0xffffff,0x905020);regiãoRetangular(coordenada_X+larguraPedida->larguraPedida-28,Y_coordenada+4,24,22,0x5555b8);Terminal_glifo(coordenada_X+larguraPedida->larguraPedida-20,Y_coordenada+7,'X',0xffffff,0x5555b8);}
        if(processamento_ordem==2)regiãoRetangular(coordenada_X,Y_coordenada,larguraPedida->larguraPedida,larguraPedida->solicitado_altura_VALOR,0xeee9e0);
        if(processamento_ordem>=3){unsigned corDeFundo=processamento_ordem==4?0xc0ab86:processamento_ordem==5?0xffffff:0xeee9e0;if(processamento_ordem!=3)regiãoRetangular(coordenada_X,Y_coordenada,larguraPedida->larguraPedida,larguraPedida->solicitado_altura_VALOR,corDeFundo);texto(coordenada_X+4,Y_coordenada+4,larguraPedida,larguraPedida->larguraPedida-8,0x201a15,corDeFundo);if(processamento_ordem==5&&Destaques[proprietário_objeto]==índiceOrdinal+1)regiãoRetangular(coordenada_X,Y_coordenada+larguraPedida->solicitado_altura_VALOR-2,larguraPedida->larguraPedida,2,0x905020);}
    }
}
int tela_sobreposição(int proprietário_objeto,int coordenada_X,int Y_coordenada){
    if(!telaVisível(proprietário_objeto))return 0;
    for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++){
        Widget_Estado *Janela=&nósDaEstrutura[proprietário_objeto][índiceOrdinal];
        if(Janela->área_VALOR==1&&Janela->estáEmExibição&&coordenada_X>=Janela->coordenada_X&&Y_coordenada>=Janela->Y_coordenada&&
           coordenada_X<Janela->coordenada_X+Janela->larguraPedida&&Y_coordenada<Janela->Y_coordenada+Janela->solicitado_altura_VALOR)return 1;
    }return 0;
}
int tela_ponteiro(int proprietário_objeto,unsigned estáPressionada,int coordenada_X,int Y_coordenada){
    if(!telaVisível(proprietário_objeto))return 0;
    if(estáPressionada&1)for(int índiceOrdinal=31;índiceOrdinal>=0;índiceOrdinal--){Widget_Estado *larguraPedida=&nósDaEstrutura[proprietário_objeto][índiceOrdinal];if(!larguraPedida->área_VALOR||!estáApresentado(proprietário_objeto,larguraPedida))continue;int janela_X,janela_Y;posição(proprietário_objeto,larguraPedida,&janela_X,&janela_Y);
        if(coordenada_X<janela_X||Y_coordenada<janela_Y||coordenada_X>=janela_X+larguraPedida->larguraPedida||Y_coordenada>=janela_Y+larguraPedida->solicitado_altura_VALOR)continue;
        if(larguraPedida->área_VALOR==1&&Y_coordenada<janela_Y+30&&coordenada_X>=janela_X+larguraPedida->larguraPedida-28){if(larguraPedida->Layout_Policy!=0)larguraPedida->estáEmExibição=0;Evento(proprietário_objeto,0x10000+índiceOrdinal+1);Quadro_Terminal(3);return 1;}
        if(larguraPedida->área_VALOR==4){Evento(proprietário_objeto,índiceOrdinal+1);return 1;}if(larguraPedida->área_VALOR==5){Destaques[proprietário_objeto]=índiceOrdinal+1;Quadro_Terminal(3);return 1;}
        if(larguraPedida->área_VALOR==1)return 1;
    }return 0;
}
void pressionarNaTela(int proprietário_objeto,unsigned SEGUNDO_VALOR){
    Widget_Estado *larguraPedida=elemento_VALOR(proprietário_objeto,Destaques[proprietário_objeto]);if(!larguraPedida||larguraPedida->área_VALOR!=5)return;
    if(SEGUNDO_VALOR==13||SEGUNDO_VALOR==10){Evento(proprietário_objeto,Destaques[proprietário_objeto]);return;}
    if(SEGUNDO_VALOR==8||SEGUNDO_VALOR==127){if(larguraPedida->duração_VALOR)larguraPedida->duração_VALOR--;inteiroLongoSemSinal[proprietário_objeto]=0;}
    else{
        unsigned codificação_de_caracteres=SEGUNDO_VALOR;
        if(inteiroLongoSemSinal[proprietário_objeto]){if((SEGUNDO_VALOR&192)!=128){inteiroLongoSemSinal[proprietário_objeto]=0;return;}resultadoSemSinal[proprietário_objeto]=(resultadoSemSinal[proprietário_objeto]<<6)|(SEGUNDO_VALOR&63);if(--inteiroLongoSemSinal[proprietário_objeto])return;codificação_de_caracteres=resultadoSemSinal[proprietário_objeto];}
        else if(SEGUNDO_VALOR>=0xc2&&SEGUNDO_VALOR<=0xf4){inteiroLongoSemSinal[proprietário_objeto]=SEGUNDO_VALOR<0xe0?1:SEGUNDO_VALOR<0xf0?2:3;resultadoSemSinal[proprietário_objeto]=SEGUNDO_VALOR&((1u<<(6-inteiroLongoSemSinal[proprietário_objeto]))-1);return;}
        else if(SEGUNDO_VALOR<32||SEGUNDO_VALOR>=128)return;
        if(codificação_de_caracteres>0x10ffff||(codificação_de_caracteres>=0xd800&&codificação_de_caracteres<=0xdfff))return;if(larguraPedida->duração_VALOR<127)larguraPedida->texto[larguraPedida->duração_VALOR++]=codificação_de_caracteres;
    }
    Quadro_Terminal(3);
}
int invocarTela(int proprietário_objeto,unsigned Acção,int identificador_VALOR,int primeiroValor,int SEGUNDO_VALOR,int ponto_de_código,int destino_dados){
    if(proprietário_objeto<0||proprietário_objeto>=4)return -22;Widget_Estado *larguraPedida=elemento_VALOR(proprietário_objeto,identificador_VALOR);
    if(Acção==0){if(identificador_VALOR<1||identificador_VALOR>5)return -22;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(nósDaEstrutura[proprietário_objeto][índiceOrdinal].área_VALOR==0){larguraPedida=&nósDaEstrutura[proprietário_objeto][índiceOrdinal];memset(larguraPedida,0,sizeof(*larguraPedida));larguraPedida->área_VALOR=identificador_VALOR;larguraPedida->estáEmExibição=identificador_VALOR!=1;larguraPedida->larguraPedida=identificador_VALOR==1?380:220;larguraPedida->solicitado_altura_VALOR=identificador_VALOR==1?240:28;larguraPedida->Layout_Policy=1;larguraPedida->coordenada_X=identificador_VALOR==1?130:16;larguraPedida->Y_coordenada=identificador_VALOR==1?110:16;return índiceOrdinal+1;}return -28;}
    if(Acção==5){if(!entrada_CONT_NÚM_8f7753a1[proprietário_objeto])return 0;int valorDevolvido=Evento_Lista[proprietário_objeto][primeiraEntrada[proprietário_objeto]];primeiraEntrada[proprietário_objeto]=(primeiraEntrada[proprietário_objeto]+1)%16;entrada_CONT_NÚM_8f7753a1[proprietário_objeto]--;return valorDevolvido;}
    if(Acção==6)return telaVisível(proprietário_objeto);
    if(!larguraPedida)return -9;
    int jáFoiMostrado=estáApresentado(proprietário_objeto,larguraPedida);
    if(Acção==1){int larguraDoFundo=larguraDaTelaDaPlaca(),Tela_de_fundo_altura=Quadro_tela_altura();if(primeiroValor<0||SEGUNDO_VALOR<0||ponto_de_código<1||destino_dados<1||primeiroValor>larguraDoFundo||SEGUNDO_VALOR>Tela_de_fundo_altura||ponto_de_código>larguraDoFundo-primeiroValor||destino_dados>Tela_de_fundo_altura-SEGUNDO_VALOR)return -22;larguraPedida->coordenada_X=primeiroValor;larguraPedida->Y_coordenada=SEGUNDO_VALOR;larguraPedida->larguraPedida=ponto_de_código;larguraPedida->solicitado_altura_VALOR=destino_dados;larguraPedida->manual_Layout=1;}
    else if(Acção==2){Widget_Estado *filho=elemento_VALOR(proprietário_objeto,primeiroValor);if(!filho||filho==larguraPedida||filho->área_VALOR==1)return -22;int dados_cargo=identificador_VALOR;for(int valorDaProfundidade=0;dados_cargo&&valorDaProfundidade<32;valorDaProfundidade++){if(dados_cargo==primeiroValor)return -22;Widget_Estado *ladoSuperior=elemento_VALOR(proprietário_objeto,dados_cargo);dados_cargo=ladoSuperior?ladoSuperior->pai:0;}filho->pai=identificador_VALOR;if(!filho->manual_Layout){int nósIrmãos=0;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(&nósDaEstrutura[proprietário_objeto][índiceOrdinal]!=filho&&nósDaEstrutura[proprietário_objeto][índiceOrdinal].pai==identificador_VALOR)nósIrmãos++;filho->Y_coordenada=16+nósIrmãos*36;}}
    else if(Acção==3)larguraPedida->estáEmExibição=primeiroValor!=0;
    else if(Acção==4)larguraPedida->estáEmExibição=0;
    else if(Acção==7)larguraPedida->Layout_Policy=primeiroValor;
    else if(Acção==8)return larguraPedida->duração_VALOR;
    else if(Acção==9)return primeiroValor>=0&&(unsigned)primeiroValor<larguraPedida->duração_VALOR?larguraPedida->texto[primeiroValor]:-22;
    else return -22;
    if(jáFoiMostrado||estáApresentado(proprietário_objeto,larguraPedida))Quadro_Terminal(3);return 0;
}
int tela_SMS(int proprietário_objeto,int identificador_VALOR,const uint32_t *dados,unsigned item_CONT_NÚM){Widget_Estado *larguraPedida=elemento_VALOR(proprietário_objeto,identificador_VALOR);if(!larguraPedida)return -9;if(item_CONT_NÚM>127)return -22;for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++){unsigned codificação_de_caracteres=dados[índiceOrdinal];if(codificação_de_caracteres>0x10ffff||(codificação_de_caracteres>=0xd800&&codificação_de_caracteres<=0xdfff))return -22;}for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)larguraPedida->texto[índiceOrdinal]=dados[índiceOrdinal];larguraPedida->duração_VALOR=item_CONT_NÚM;if(estáApresentado(proprietário_objeto,larguraPedida))Quadro_Terminal(3);return 0;}

extern __typeof__(inicializar_tela) gui_reset __attribute__((alias("inicializar_tela")));
extern __typeof__(tela_SMS) gui_text __attribute__((alias("tela_SMS")));
extern __typeof__(tela_ponteiro) gui_pointer __attribute__((alias("tela_ponteiro")));
extern __typeof__(pressionarNaTela) gui_key __attribute__((alias("pressionarNaTela")));
extern __typeof__(redesenharTela) gui_redraw __attribute__((alias("redesenharTela")));
extern __typeof__(telaVisível) gui_visible __attribute__((alias("telaVisível")));
extern __typeof__(invocarTela) gui_call __attribute__((alias("invocarTela")));
