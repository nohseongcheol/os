#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "tela_informações.h"
/* nativo 네 Janela 합성과 UTF-8 terminal. 바뀐 영역의 concluído_VALOR 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t computador_Word;
extern computador_Word Quadro_pixel(computador_Word,computador_Word,computador_Word),memóriaDeVídeoDaPlaca(void);
extern void *memset(void *,int,size_t);
extern const unsigned char Terminal_fonte[];
#define máximoDeColunas 237
#define Histórico_linha_CONT_NÚM 160
typedef struct {
    uint32_t célulasDeCaracteres[Histórico_linha_CONT_NÚM][máximoDeColunas]; uint8_t listaDeFormas[Histórico_linha_CONT_NÚM][máximoDeColunas];
    unsigned valorDaLargura,altura_VALOR,COLS,LIN_CONT_NÚM,tamanhoAlterado;
    unsigned tarefaViva,coordenada_X,Y_coordenada,LIN_cargo,COL_cargo,entradaDoTopo,rolar,corDoPrimeiroPlano,corDeFundo,sequênciaDeEscape,parâmetro_VALOR[4],parâmetro_ÍNDICE,linhaGuardada,colunaGuardada;
    unsigned resultadoSemSinal,inteiroLongoSemSinal,MENOR_VALOR,alternativo,cursorDeTextoVisível;
} Terminal;
static Terminal Windows_Lista[4];
static int Foco=-1,saída,ordem_VALOR[4],entrada_CONT_NÚM_8f7753a1,arrastar_VALOR=-1,arrastar_X,arrastar_Y;
static unsigned TI_Pendente,listaDeBotões,desktop_Exibir,EntradaEmHangul;
static const uint32_t coresDosPixels[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int telaVisível(int),tela_ponteiro(int,unsigned,int,int);
extern void redesenharTela(int);
static Terminal *Terminal_entrada;
static unsigned caractere_largo(unsigned ponto_de_código){return ponto_de_código>=256?2:1;}
static void regiãoRetangular(unsigned coordenada_X,unsigned Y_coordenada,unsigned larguraPedida,unsigned solicitado_altura_VALOR,unsigned corDoPixel){
    Quadro_retângulo_preencher(coordenada_X,Y_coordenada,larguraPedida,solicitado_altura_VALOR,corDoPixel);
}
void Terminal_glifo(unsigned coordenada_X,unsigned Y_coordenada,unsigned ponto_de_código,unsigned corDoPrimeiroPlano,unsigned corDeFundo){
    unsigned valorDaLargura=caractere_largo(ponto_de_código)*8;if(ponto_de_código==0xffffffffu)return;
    int ladoEsquerdo=coordenada_X,ladoSuperior=Y_coordenada,extensãoEmLargura=valorDaLargura,duração_VALOR=16;
    if(!limitesDeDesenhoDaPlaca(&ladoEsquerdo,&ladoSuperior,&extensãoEmLargura,&duração_VALOR))return;
    if(ponto_de_código==' '){Quadro_retângulo_preencher(ladoEsquerdo,ladoSuperior,extensãoEmLargura,duração_VALOR,corDeFundo);return;}
    unsigned PROC_ÍNDICE=ponto_de_código<65536?ponto_de_código:ponto_de_código>=0x1f600&&ponto_de_código<0x1f650?65536+ponto_de_código-0x1f600:0xfffd;
    const unsigned char *fonte_VALOR=Terminal_fonte+PROC_ÍNDICE*32;
    for(int linha_de_entrada=ladoSuperior;linha_de_entrada<ladoSuperior+duração_VALOR;linha_de_entrada++){unsigned BITS_Lista=fonte_VALOR[(linha_de_entrada-Y_coordenada)*2]*256+fonte_VALOR[(linha_de_entrada-Y_coordenada)*2+1];for(int slot_entrada=ladoEsquerdo;slot_entrada<ladoEsquerdo+extensãoEmLargura;slot_entrada++)Quadro_pixel(slot_entrada,linha_de_entrada,(BITS_Lista&(0x8000>>(slot_entrada-coordenada_X)))?corDoPrimeiroPlano:corDeFundo);}
}
static void nome_tabela(unsigned coordenada_X,unsigned Y_coordenada,const char *cadeia_dados,unsigned corDoPrimeiroPlano,unsigned corDeFundo){while(*cadeia_dados){unsigned ponto_de_código=(unsigned char)*cadeia_dados++, quantidadeRestante=0;if(ponto_de_código>=0xc0){quantidadeRestante=ponto_de_código<0xe0?1:ponto_de_código<0xf0?2:3;ponto_de_código&=(1u<<(6-quantidadeRestante))-1;while(quantidadeRestante--&&*cadeia_dados)ponto_de_código=(ponto_de_código<<6)|((unsigned char)*cadeia_dados++&63);}Terminal_glifo(coordenada_X,Y_coordenada,ponto_de_código,corDoPrimeiroPlano,corDeFundo);coordenada_X+=caractere_largo(ponto_de_código)*8;}}
static unsigned primeiraEntrada(void){return Terminal_entrada->entradaDoTopo;}
static int estáEmExibição(void){return Terminal_entrada->tarefaViva&&Foco>=0&&Terminal_entrada==&Windows_Lista[Foco]&&!telaVisível(Foco);}
static void Paint_tela(unsigned LIN_cargo,unsigned COL_cargo){
    if(!estáEmExibição()||LIN_cargo<primeiraEntrada()-Terminal_entrada->rolar||LIN_cargo>=primeiraEntrada()-Terminal_entrada->rolar+Terminal_entrada->LIN_CONT_NÚM||COL_cargo>=Terminal_entrada->COLS)return;
    unsigned ponto_de_código=Terminal_entrada->célulasDeCaracteres[LIN_cargo%Histórico_linha_CONT_NÚM][COL_cargo],cadeia_dados=Terminal_entrada->listaDeFormas[LIN_cargo%Histórico_linha_CONT_NÚM][COL_cargo];
    if(caractere_largo(ponto_de_código)==2&&COL_cargo+1>=Terminal_entrada->COLS)ponto_de_código=' ';
    Terminal_glifo(Terminal_entrada->coordenada_X+12+COL_cargo*8,Terminal_entrada->Y_coordenada+36+(LIN_cargo-primeiraEntrada()+Terminal_entrada->rolar)*16,ponto_de_código?ponto_de_código:' ',coresDosPixels[cadeia_dados&15],coresDosPixels[cadeia_dados>>4]);
}
static void circunflexo_VALOR(int mostrar_janela){if(!estáEmExibição()||Terminal_entrada->rolar||Terminal_entrada->COL_cargo>=Terminal_entrada->COLS||Terminal_entrada->LIN_cargo<Terminal_entrada->entradaDoTopo||Terminal_entrada->LIN_cargo>=Terminal_entrada->entradaDoTopo+Terminal_entrada->LIN_CONT_NÚM)return;
    if(!mostrar_janela||!Terminal_entrada->cursorDeTextoVisível)Paint_tela(Terminal_entrada->LIN_cargo,Terminal_entrada->COL_cargo);else regiãoRetangular(Terminal_entrada->coordenada_X+12+Terminal_entrada->COL_cargo*8,Terminal_entrada->Y_coordenada+36+(Terminal_entrada->LIN_cargo-Terminal_entrada->entradaDoTopo)*16+14,8,2,coresDosPixels[Terminal_entrada->corDoPrimeiroPlano]);}
static void Conteúdo_VALOR(void){
    regiãoRetangular(Terminal_entrada->coordenada_X+12,Terminal_entrada->Y_coordenada+36,Terminal_entrada->COLS*8,Terminal_entrada->LIN_CONT_NÚM*16,coresDosPixels[0]);
    int posiçãoHorizontal=Terminal_entrada->coordenada_X+12,Vertical_cargo=Terminal_entrada->Y_coordenada+36,extensãoEmLargura=Terminal_entrada->COLS*8,duração_VALOR=Terminal_entrada->LIN_CONT_NÚM*16;
    if(limitesDeDesenhoDaPlaca(&posiçãoHorizontal,&Vertical_cargo,&extensãoEmLargura,&duração_VALOR)){
    unsigned primeiraLinha=(Vertical_cargo-Terminal_entrada->Y_coordenada-36)/16,últimaLinha=(Vertical_cargo+duração_VALOR-Terminal_entrada->Y_coordenada-36+15)/16;
    unsigned primeiraPosiçãoLivre=(posiçãoHorizontal-Terminal_entrada->coordenada_X-12)/8,últimaPosiçãoDisponível=(posiçãoHorizontal+extensãoEmLargura-Terminal_entrada->coordenada_X-12+7)/8;
    if(primeiraPosiçãoLivre)primeiraPosiçãoLivre--; /* 잘림 limite_VALOR 왼쪽에서 시작한 두 slot_entrada 글자도 그린다. */
    for(unsigned valorDevolvido=primeiraLinha;valorDevolvido<últimaLinha;valorDevolvido++)for(unsigned ponto_de_código=primeiraPosiçãoLivre;ponto_de_código<últimaPosiçãoDisponível;ponto_de_código++){
        unsigned LIN_cargo=primeiraEntrada()-Terminal_entrada->rolar+valorDevolvido,caractere_VALOR=Terminal_entrada->célulasDeCaracteres[LIN_cargo%Histórico_linha_CONT_NÚM][ponto_de_código],cadeia_dados=Terminal_entrada->listaDeFormas[LIN_cargo%Histórico_linha_CONT_NÚM][ponto_de_código];
        if(caractere_largo(caractere_VALOR)==2&&ponto_de_código+1>=Terminal_entrada->COLS)caractere_VALOR=' ';
        if((caractere_VALOR==0||caractere_VALOR==' ')&&(cadeia_dados>>4)==0)continue;
        Terminal_glifo(Terminal_entrada->coordenada_X+12+ponto_de_código*8,Terminal_entrada->Y_coordenada+36+valorDevolvido*16,caractere_VALOR?caractere_VALOR:' ',coresDosPixels[cadeia_dados&15],coresDosPixels[cadeia_dados>>4]);
    }}
    nome_tabela(Terminal_entrada->coordenada_X+12,Terminal_entrada->Y_coordenada+Terminal_entrada->altura_VALOR-18,Terminal_entrada->rolar?"PgDn: recent output":Terminal_entrada->valorDaLargura>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);circunflexo_VALOR(1);
}
static void execução_quadro(int identificador_VALOR){
    Terminal_entrada=&Windows_Lista[identificador_VALOR];
    int posiçãoHorizontal=Terminal_entrada->coordenada_X,Vertical_cargo=Terminal_entrada->Y_coordenada,extensãoEmLargura=Terminal_entrada->valorDaLargura,duração_VALOR=Terminal_entrada->altura_VALOR;
    if(!limitesDeDesenhoDaPlaca(&posiçãoHorizontal,&Vertical_cargo,&extensãoEmLargura,&duração_VALOR))return;
    regiãoRetangular(Terminal_entrada->coordenada_X,Terminal_entrada->Y_coordenada,Terminal_entrada->valorDaLargura,Terminal_entrada->altura_VALOR,0x403127);
    unsigned corDoPixel=identificador_VALOR==Foco?0x905020:0x604438;regiãoRetangular(Terminal_entrada->coordenada_X,Terminal_entrada->Y_coordenada,Terminal_entrada->valorDaLargura,30,corDoPixel);
    nome_tabela(Terminal_entrada->coordenada_X+12,Terminal_entrada->Y_coordenada+7,"JKOROS Terminal",0xffffff,corDoPixel);
    char valorNumérico[2]={(char)('1'+identificador_VALOR),0};nome_tabela(Terminal_entrada->coordenada_X+148,Terminal_entrada->Y_coordenada+7,valorNumérico,0xffffff,corDoPixel);
    nome_tabela(Terminal_entrada->coordenada_X+240,Terminal_entrada->Y_coordenada+7,Terminal_entrada->valorDaLargura>=500?(EntradaEmHangul?"[PT] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(EntradaEmHangul?"[PT]":"[EN]"),0xffffff,corDoPixel);
    regiãoRetangular(Terminal_entrada->coordenada_X+Terminal_entrada->valorDaLargura-32,Terminal_entrada->Y_coordenada+4,26,22,0x5555b8);nome_tabela(Terminal_entrada->coordenada_X+Terminal_entrada->valorDaLargura-24,Terminal_entrada->Y_coordenada+7,"X",0xffffff,0x5555b8);
    Conteúdo_VALOR();
}
static void emitir_cena(void){
    if(!desktop_Exibir)return;regiãoRetangular(0,0,larguraDaTelaDaPlaca(),Quadro_tela_altura(),0x302018);regiãoRetangular(0,0,larguraDaTelaDaPlaca(),32,0x403127);
    regiãoRetangular(6,4,136,24,0x905020);nome_tabela(14,8,"+ New terminal",0xffffff,0x905020);
    for(int índiceOrdinal=0;índiceOrdinal<4;índiceOrdinal++)if(Windows_Lista[índiceOrdinal].tarefaViva){unsigned ponto_de_código=Foco==índiceOrdinal?0x905020:0x604438;regiãoRetangular(154+índiceOrdinal*112,4,106,24,ponto_de_código);nome_tabela(160+índiceOrdinal*112,8,"Terminal",0xffffff,ponto_de_código);char cadeia_dados[2]={(char)('1'+índiceOrdinal),0};nome_tabela(232+índiceOrdinal*112,8,cadeia_dados,0xffffff,ponto_de_código);}
    if(!entrada_CONT_NÚM_8f7753a1)nome_tabela(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int índiceOrdinal=0;índiceOrdinal<entrada_CONT_NÚM_8f7753a1;índiceOrdinal++)execução_quadro(ordem_VALOR[índiceOrdinal]);redesenharTela(Foco);Terminal_entrada=&Windows_Lista[saída];
}
static void Paint_região(int posiçãoHorizontal,int Vertical_cargo,int extensãoEmLargura,int duração_VALOR){
    if(!desktop_Exibir||!limitesDeDesenhoDaPlaca(&posiçãoHorizontal,&Vertical_cargo,&extensãoEmLargura,&duração_VALOR))return;
    for(int linha_de_entrada=Vertical_cargo;linha_de_entrada<Vertical_cargo+duração_VALOR;linha_de_entrada+=32){
        int banda_altura=Vertical_cargo+duração_VALOR-linha_de_entrada;if(banda_altura>32)banda_altura=32;
        if(Quadro_START_desenho(posiçãoHorizontal,linha_de_entrada,extensãoEmLargura,banda_altura)){emitir_cena();Quadro_fim_desenho();}
    }
}
static void redesenharAgora(void){Paint_região(0,0,larguraDaTelaDaPlaca(),Quadro_tela_altura());}
/* 서로 겹치지 않는 새 Janela 영역과 Anterior_item 자리의 네 띠를 복구한다. */
static void pintarLimitesDaJanela(int posiçãoHorizontal,int Vertical_cargo,int extensãoEmLargura,int duração_VALOR,Terminal *Janela){
    int ladoEsquerdo=posiçãoHorizontal>(int)Janela->coordenada_X?posiçãoHorizontal:(int)Janela->coordenada_X;
    int ladoSuperior=Vertical_cargo>(int)Janela->Y_coordenada?Vertical_cargo:(int)Janela->Y_coordenada;
    int DIREITA=posiçãoHorizontal+extensãoEmLargura<(int)(Janela->coordenada_X+Janela->valorDaLargura)?posiçãoHorizontal+extensãoEmLargura:(int)(Janela->coordenada_X+Janela->valorDaLargura);
    int ladoInferior=Vertical_cargo+duração_VALOR<(int)(Janela->Y_coordenada+Janela->altura_VALOR)?Vertical_cargo+duração_VALOR:(int)(Janela->Y_coordenada+Janela->altura_VALOR);
    Paint_região(Janela->coordenada_X,Janela->Y_coordenada,Janela->valorDaLargura,Janela->altura_VALOR);
    if(ladoEsquerdo>=DIREITA||ladoSuperior>=ladoInferior){Paint_região(posiçãoHorizontal,Vertical_cargo,extensãoEmLargura,duração_VALOR);return;}
    Paint_região(posiçãoHorizontal,Vertical_cargo,extensãoEmLargura,ladoSuperior-Vertical_cargo);
    Paint_região(posiçãoHorizontal,ladoInferior,extensãoEmLargura,Vertical_cargo+duração_VALOR-ladoInferior);
    Paint_região(posiçãoHorizontal,ladoSuperior,ladoEsquerdo-posiçãoHorizontal,ladoInferior-ladoSuperior);
    Paint_região(DIREITA,ladoSuperior,posiçãoHorizontal+extensãoEmLargura-DIREITA,ladoInferior-ladoSuperior);
}
static void sinal_Foco(void){TI_Pendente=(TI_Pendente&~15u)|(unsigned)(Foco+1)|0x10000;}
void Terminal_entrada_MODO(unsigned idiomaCoreano){
    EntradaEmHangul=idiomaCoreano!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Foco>=0){
        Terminal *janela_entrada=&Windows_Lista[Foco];
        nome_tabela(janela_entrada->coordenada_X+240,janela_entrada->Y_coordenada+7,janela_entrada->valorDaLargura>=500?(EntradaEmHangul?"[PT] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(EntradaEmHangul?"[PT]":"[EN]"),0xffffff,0x905020);
    }
}
static void trazerParaAFrente(int identificador_VALOR){if(identificador_VALOR<0||identificador_VALOR>=4||!Windows_Lista[identificador_VALOR].tarefaViva)return;int em_dia_cargo=0;while(em_dia_cargo<entrada_CONT_NÚM_8f7753a1&&ordem_VALOR[em_dia_cargo]!=identificador_VALOR)em_dia_cargo++;for(;em_dia_cargo+1<entrada_CONT_NÚM_8f7753a1;em_dia_cargo++)ordem_VALOR[em_dia_cargo]=ordem_VALOR[em_dia_cargo+1];ordem_VALOR[entrada_CONT_NÚM_8f7753a1-1]=identificador_VALOR;Foco=identificador_VALOR;sinal_Foco();redesenharAgora();}
static void em_branco(unsigned LIN_cargo){for(unsigned ponto_de_código=0;ponto_de_código<máximoDeColunas;ponto_de_código++){Terminal_entrada->célulasDeCaracteres[LIN_cargo%Histórico_linha_CONT_NÚM][ponto_de_código]=0;Terminal_entrada->listaDeFormas[LIN_cargo%Histórico_linha_CONT_NÚM][ponto_de_código]=Terminal_entrada->corDoPrimeiroPlano|(Terminal_entrada->corDeFundo<<4);}}
static void limpar_Sumário(void){Terminal_entrada->LIN_cargo=Terminal_entrada->COL_cargo=Terminal_entrada->entradaDoTopo=Terminal_entrada->rolar=0;for(unsigned valorDevolvido=0;valorDevolvido<Histórico_linha_CONT_NÚM;valorDevolvido++)em_branco(valorDevolvido);if(estáEmExibição())Conteúdo_VALOR();}
static int Criar_entrada(void){
    if(!memóriaDeVídeoDaPlaca())return -19;int identificador_VALOR=0;while(identificador_VALOR<4&&Windows_Lista[identificador_VALOR].tarefaViva)identificador_VALOR++;if(identificador_VALOR==4)return -28;
    desktop_Exibir=1;Terminal_entrada=&Windows_Lista[identificador_VALOR];memset(Terminal_entrada,0,sizeof(*Terminal_entrada));Terminal_entrada->tarefaViva=1;Terminal_entrada->valorDaLargura=568;Terminal_entrada->altura_VALOR=360;Terminal_entrada->COLS=68;Terminal_entrada->LIN_CONT_NÚM=19;Terminal_entrada->coordenada_X=12+identificador_VALOR*16;Terminal_entrada->Y_coordenada=48+identificador_VALOR*18;Terminal_entrada->corDoPrimeiroPlano=7;Terminal_entrada->cursorDeTextoVisível=1;
    for(unsigned valorDevolvido=0;valorDevolvido<Histórico_linha_CONT_NÚM;valorDevolvido++)em_branco(valorDevolvido);ordem_VALOR[entrada_CONT_NÚM_8f7753a1++]=identificador_VALOR;Foco=identificador_VALOR;TI_Pendente|=1u<<(4+identificador_VALOR);sinal_Foco();redesenharAgora();return identificador_VALOR+1;
}
static void Close_janela(int identificador_VALOR){
    if(identificador_VALOR<0||identificador_VALOR>=4||!Windows_Lista[identificador_VALOR].tarefaViva)return;Windows_Lista[identificador_VALOR].tarefaViva=0;TI_Pendente|=1u<<(8+identificador_VALOR);
    int em_dia_cargo=0;while(em_dia_cargo<entrada_CONT_NÚM_8f7753a1&&ordem_VALOR[em_dia_cargo]!=identificador_VALOR)em_dia_cargo++;for(;em_dia_cargo+1<entrada_CONT_NÚM_8f7753a1;em_dia_cargo++)ordem_VALOR[em_dia_cargo]=ordem_VALOR[em_dia_cargo+1];entrada_CONT_NÚM_8f7753a1--;
    if(Foco==identificador_VALOR)Foco=entrada_CONT_NÚM_8f7753a1?ordem_VALOR[entrada_CONT_NÚM_8f7753a1-1]:-1;sinal_Foco();redesenharAgora();
}
static void mudançaDeLinha(void){Terminal_entrada->COL_cargo=0;Terminal_entrada->LIN_cargo++;if(Terminal_entrada->LIN_cargo>=Terminal_entrada->entradaDoTopo+Terminal_entrada->LIN_CONT_NÚM){Terminal_entrada->entradaDoTopo++;em_branco(Terminal_entrada->LIN_cargo);if(estáEmExibição())Conteúdo_VALOR();}}
static void ponto_de_código_451f2815(unsigned ponto_de_código){
    if(ponto_de_código==13){Terminal_entrada->COL_cargo=0;return;}if(ponto_de_código==10){mudançaDeLinha();return;}if(ponto_de_código==8){if(Terminal_entrada->COL_cargo)Terminal_entrada->COL_cargo--;return;}
    if(ponto_de_código==9){unsigned item_CONT_NÚM=8-Terminal_entrada->COL_cargo%8;while(item_CONT_NÚM--)ponto_de_código_451f2815(' ');return;}if(ponto_de_código<32||ponto_de_código==127)return;
    unsigned larguraPedida=caractere_largo(ponto_de_código);if(Terminal_entrada->COL_cargo+larguraPedida>Terminal_entrada->COLS)mudançaDeLinha();
    if(Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo]==0xffffffffu&&Terminal_entrada->COL_cargo){Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo-1]=' ';Paint_tela(Terminal_entrada->LIN_cargo,Terminal_entrada->COL_cargo-1);}
    if(caractere_largo(Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo])==2&&Terminal_entrada->COL_cargo+1<Terminal_entrada->COLS){Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo+1]=' ';Paint_tela(Terminal_entrada->LIN_cargo,Terminal_entrada->COL_cargo+1);}
    Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo]=ponto_de_código;Terminal_entrada->listaDeFormas[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo]=Terminal_entrada->corDoPrimeiroPlano|(Terminal_entrada->corDeFundo<<4);
    if(larguraPedida==2)Terminal_entrada->célulasDeCaracteres[Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM][Terminal_entrada->COL_cargo+1]=0xffffffffu;
    Paint_tela(Terminal_entrada->LIN_cargo,Terminal_entrada->COL_cargo);Terminal_entrada->COL_cargo+=larguraPedida;
}
static void alça_código_de_controle(unsigned ponto_de_código){
    unsigned item_CONT_NÚM=Terminal_entrada->parâmetro_VALOR[0]?Terminal_entrada->parâmetro_VALOR[0]:1;
    if(ponto_de_código=='m')for(unsigned índiceOrdinal=0;índiceOrdinal<=Terminal_entrada->parâmetro_ÍNDICE;índiceOrdinal++){unsigned dados_cargo=Terminal_entrada->parâmetro_VALOR[índiceOrdinal];if(!dados_cargo){Terminal_entrada->corDoPrimeiroPlano=7;Terminal_entrada->corDeFundo=0;}if(dados_cargo==1&&Terminal_entrada->corDoPrimeiroPlano<8)Terminal_entrada->corDoPrimeiroPlano+=8;if(dados_cargo==7){unsigned reter_VALOR=Terminal_entrada->corDoPrimeiroPlano;Terminal_entrada->corDoPrimeiroPlano=Terminal_entrada->corDeFundo;Terminal_entrada->corDeFundo=reter_VALOR;}if(dados_cargo>=30&&dados_cargo<=37)Terminal_entrada->corDoPrimeiroPlano=dados_cargo-30;if(dados_cargo>=90&&dados_cargo<=97)Terminal_entrada->corDoPrimeiroPlano=dados_cargo-90+8;if(dados_cargo>=40&&dados_cargo<=47)Terminal_entrada->corDeFundo=dados_cargo-40;if(dados_cargo>=100&&dados_cargo<=107)Terminal_entrada->corDeFundo=dados_cargo-100+8;if(dados_cargo==39)Terminal_entrada->corDoPrimeiroPlano=7;if(dados_cargo==49)Terminal_entrada->corDeFundo=0;}
    if(ponto_de_código=='J'&&(Terminal_entrada->parâmetro_VALOR[0]==2||Terminal_entrada->parâmetro_VALOR[0]==3))limpar_Sumário();
    if(ponto_de_código=='K'){unsigned posiçãoDePartida=Terminal_entrada->parâmetro_VALOR[0]==2?0:Terminal_entrada->COL_cargo,posiçãoDeChegada=Terminal_entrada->parâmetro_VALOR[0]==1?Terminal_entrada->COL_cargo+1:Terminal_entrada->COLS;if(Terminal_entrada->parâmetro_VALOR[0]==1)posiçãoDePartida=0;for(unsigned índiceOrdinal=posiçãoDePartida;índiceOrdinal<posiçãoDeChegada&&índiceOrdinal<Terminal_entrada->COLS;índiceOrdinal++){
        unsigned LIN_VALOR=Terminal_entrada->LIN_cargo%Histórico_linha_CONT_NÚM,caractere_VALOR=Terminal_entrada->célulasDeCaracteres[LIN_VALOR][índiceOrdinal],forma_VALOR=Terminal_entrada->corDoPrimeiroPlano|(Terminal_entrada->corDeFundo<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 fonte_VALOR 화소를 되풀이해 칠하지 않는다. */
        int estáModificado=(caractere_VALOR!=0&&caractere_VALOR!=' ')||Terminal_entrada->listaDeFormas[LIN_VALOR][índiceOrdinal]!=forma_VALOR;
        Terminal_entrada->célulasDeCaracteres[LIN_VALOR][índiceOrdinal]=' ';Terminal_entrada->listaDeFormas[LIN_VALOR][índiceOrdinal]=forma_VALOR;
        if(estáModificado)Paint_tela(Terminal_entrada->LIN_cargo,índiceOrdinal);
    }}
    if(ponto_de_código=='D')Terminal_entrada->COL_cargo=item_CONT_NÚM>Terminal_entrada->COL_cargo?0:Terminal_entrada->COL_cargo-item_CONT_NÚM;if(ponto_de_código=='C')Terminal_entrada->COL_cargo=Terminal_entrada->COL_cargo+item_CONT_NÚM>=Terminal_entrada->COLS?Terminal_entrada->COLS-1:Terminal_entrada->COL_cargo+item_CONT_NÚM;
    if(ponto_de_código=='G')Terminal_entrada->COL_cargo=item_CONT_NÚM>Terminal_entrada->COLS?Terminal_entrada->COLS-1:item_CONT_NÚM-1;if(ponto_de_código=='A')Terminal_entrada->LIN_cargo=item_CONT_NÚM>Terminal_entrada->LIN_cargo-Terminal_entrada->entradaDoTopo?Terminal_entrada->entradaDoTopo:Terminal_entrada->LIN_cargo-item_CONT_NÚM;
    if(ponto_de_código=='B')Terminal_entrada->LIN_cargo=Terminal_entrada->LIN_cargo+item_CONT_NÚM>=Terminal_entrada->entradaDoTopo+Terminal_entrada->LIN_CONT_NÚM?Terminal_entrada->entradaDoTopo+Terminal_entrada->LIN_CONT_NÚM-1:Terminal_entrada->LIN_cargo+item_CONT_NÚM;
    if(ponto_de_código=='H'||ponto_de_código=='f'){Terminal_entrada->LIN_cargo=Terminal_entrada->entradaDoTopo+(item_CONT_NÚM>Terminal_entrada->LIN_CONT_NÚM?Terminal_entrada->LIN_CONT_NÚM:item_CONT_NÚM)-1;unsigned coordenada_X=Terminal_entrada->parâmetro_VALOR[1]?Terminal_entrada->parâmetro_VALOR[1]:1;Terminal_entrada->COL_cargo=(coordenada_X>Terminal_entrada->COLS?Terminal_entrada->COLS:coordenada_X)-1;}
    if(ponto_de_código=='s'){Terminal_entrada->linhaGuardada=Terminal_entrada->LIN_cargo;Terminal_entrada->colunaGuardada=Terminal_entrada->COL_cargo;}if(ponto_de_código=='u'){Terminal_entrada->LIN_cargo=Terminal_entrada->linhaGuardada;Terminal_entrada->COL_cargo=Terminal_entrada->colunaGuardada<Terminal_entrada->COLS?Terminal_entrada->colunaGuardada:Terminal_entrada->COLS-1;}
    if((ponto_de_código=='h'||ponto_de_código=='l')&&Terminal_entrada->parâmetro_VALOR[0]==25)Terminal_entrada->cursorDeTextoVisível=ponto_de_código=='h';
}
void Terminal_byte(unsigned SEGUNDO_VALOR){
    Terminal_entrada=&Windows_Lista[saída];if(!Terminal_entrada->tarefaViva)return;circunflexo_VALOR(0);if(Terminal_entrada->rolar){Terminal_entrada->rolar=0;if(estáEmExibição())Conteúdo_VALOR();}
    if(Terminal_entrada->sequênciaDeEscape==1){Terminal_entrada->sequênciaDeEscape=SEGUNDO_VALOR=='['?2:0;Terminal_entrada->parâmetro_ÍNDICE=0;for(unsigned índiceOrdinal=0;índiceOrdinal<4;índiceOrdinal++)Terminal_entrada->parâmetro_VALOR[índiceOrdinal]=0;}
    else if(Terminal_entrada->sequênciaDeEscape==2){if(SEGUNDO_VALOR=='?'){}else if(SEGUNDO_VALOR>='0'&&SEGUNDO_VALOR<='9'){if(Terminal_entrada->parâmetro_VALOR[Terminal_entrada->parâmetro_ÍNDICE]<10000)Terminal_entrada->parâmetro_VALOR[Terminal_entrada->parâmetro_ÍNDICE]=Terminal_entrada->parâmetro_VALOR[Terminal_entrada->parâmetro_ÍNDICE]*10+SEGUNDO_VALOR-'0';}else if(SEGUNDO_VALOR==';'&&Terminal_entrada->parâmetro_ÍNDICE<3)Terminal_entrada->parâmetro_ÍNDICE++;else{alça_código_de_controle(SEGUNDO_VALOR);Terminal_entrada->sequênciaDeEscape=0;}}
    else if(SEGUNDO_VALOR==27){Terminal_entrada->inteiroLongoSemSinal=0;Terminal_entrada->sequênciaDeEscape=1;}else{
        if(Terminal_entrada->inteiroLongoSemSinal&&(SEGUNDO_VALOR&0xc0)!=0x80){Terminal_entrada->inteiroLongoSemSinal=0;ponto_de_código_451f2815(0xfffd);}
        if(Terminal_entrada->inteiroLongoSemSinal){Terminal_entrada->resultadoSemSinal=Terminal_entrada->resultadoSemSinal*64+(SEGUNDO_VALOR&63);if(--Terminal_entrada->inteiroLongoSemSinal==0)ponto_de_código_451f2815(Terminal_entrada->resultadoSemSinal<Terminal_entrada->MENOR_VALOR||Terminal_entrada->resultadoSemSinal>0x10ffff||(Terminal_entrada->resultadoSemSinal>=0xd800&&Terminal_entrada->resultadoSemSinal<=0xdfff)?0xfffd:Terminal_entrada->resultadoSemSinal);}
        else if(SEGUNDO_VALOR<128)ponto_de_código_451f2815(SEGUNDO_VALOR);else if(SEGUNDO_VALOR>=0xc2&&SEGUNDO_VALOR<=0xf4){Terminal_entrada->inteiroLongoSemSinal=SEGUNDO_VALOR<0xe0?1:SEGUNDO_VALOR<0xf0?2:3;Terminal_entrada->resultadoSemSinal=SEGUNDO_VALOR&((1u<<(6-Terminal_entrada->inteiroLongoSemSinal))-1);Terminal_entrada->MENOR_VALOR=Terminal_entrada->inteiroLongoSemSinal==1?128:Terminal_entrada->inteiroLongoSemSinal==2?2048:65536;}else ponto_de_código_451f2815(0xfffd);
    }circunflexo_VALOR(1);
}
int Terminal_Pendente(void){return TI_Pendente!=0;}
/* valorDoCanto ÍNDICE: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int redimensionar_arrastar=-1,cantoAgarrado,coordenadaHorizontalAgarrada,coordenadaVerticalAgarrada,posiçãoHorizontalInicial,posiçãoVerticalInicial,larguraInicial,alturaInicial;
static int janelaApontada(int posiçãoHorizontal,int Vertical_cargo) {
    for(int SEQUÊNCIA_VALOR=entrada_CONT_NÚM_8f7753a1-1;SEQUÊNCIA_VALOR>=0;SEQUÊNCIA_VALOR--){
        int identificador_VALOR=ordem_VALOR[SEQUÊNCIA_VALOR];Terminal *Janela=&Windows_Lista[identificador_VALOR];
        if(posiçãoHorizontal>=(int)Janela->coordenada_X&&Vertical_cargo>=(int)Janela->Y_coordenada&&
           posiçãoHorizontal<(int)(Janela->coordenada_X+Janela->valorDaLargura)&&Vertical_cargo<(int)(Janela->Y_coordenada+Janela->altura_VALOR))return identificador_VALOR;
    }return -1;
}
static int encontrarCanto(int identificador_VALOR,int posiçãoHorizontal,int Vertical_cargo) {
    if(identificador_VALOR<0)return 0;Terminal *Janela=&Windows_Lista[identificador_VALOR];
    int ladoEsquerdo=posiçãoHorizontal<(int)Janela->coordenada_X+8,DIREITA=posiçãoHorizontal>=(int)(Janela->coordenada_X+Janela->valorDaLargura)-8;
    int ladoSuperior=Vertical_cargo<(int)Janela->Y_coordenada+8,ladoInferior=Vertical_cargo>=(int)(Janela->Y_coordenada+Janela->altura_VALOR)-8;
    return (ladoEsquerdo||DIREITA)&&(ladoSuperior||ladoInferior)?1+DIREITA+ladoInferior*2:0;
}
static int separador_VALOR(int VALOR,int valorMínimo,int valorMáximo){return VALOR<valorMínimo?valorMínimo:VALOR>valorMáximo?valorMáximo:VALOR;}
static void mover_redimensionar(int posiçãoHorizontal,int Vertical_cargo) {
    Terminal *Janela=&Windows_Lista[redimensionar_arrastar];int ladoEsquerdo=posiçãoHorizontalInicial,ladoSuperior=posiçãoVerticalInicial,DIREITA=posiçãoHorizontalInicial+larguraInicial,ladoInferior=posiçãoVerticalInicial+alturaInicial;
    if(cantoAgarrado==1||cantoAgarrado==3)ladoEsquerdo=separador_VALOR(posiçãoHorizontalInicial+posiçãoHorizontal-coordenadaHorizontalAgarrada,0,DIREITA-360);
    else DIREITA=separador_VALOR(posiçãoHorizontalInicial+larguraInicial+posiçãoHorizontal-coordenadaHorizontalAgarrada,ladoEsquerdo+360,larguraDaTelaDaPlaca());
    if(cantoAgarrado<=2)ladoSuperior=separador_VALOR(posiçãoVerticalInicial+Vertical_cargo-coordenadaVerticalAgarrada,34,ladoInferior-216);
    else ladoInferior=separador_VALOR(posiçãoVerticalInicial+alturaInicial+Vertical_cargo-coordenadaVerticalAgarrada,ladoSuperior+216,Quadro_tela_altura());
    unsigned COLS=(DIREITA-ladoEsquerdo-24)/8,LIN_CONT_NÚM=(ladoInferior-ladoSuperior-56)/16;
    if(Janela->COLS!=COLS||Janela->LIN_CONT_NÚM!=LIN_CONT_NÚM){
        Janela->tamanhoAlterado=1;Janela->COLS=COLS;Janela->LIN_CONT_NÚM=LIN_CONT_NÚM;
        if(Janela->COL_cargo>=COLS)Janela->COL_cargo=COLS-1;
        if(Janela->LIN_cargo>=Janela->entradaDoTopo+LIN_CONT_NÚM)Janela->entradaDoTopo=Janela->LIN_cargo-LIN_CONT_NÚM+1;
        unsigned limiteDeCapacidade=Janela->entradaDoTopo;if(limiteDeCapacidade>Histórico_linha_CONT_NÚM-LIN_CONT_NÚM)limiteDeCapacidade=Histórico_linha_CONT_NÚM-LIN_CONT_NÚM;
        if(Janela->rolar>limiteDeCapacidade)Janela->rolar=limiteDeCapacidade;
    }
    int posiçãoHorizontalAnterior=Janela->coordenada_X,posiçãoVerticalAnterior=Janela->Y_coordenada,larguraAnterior=Janela->valorDaLargura,comprimentoAnterior=Janela->altura_VALOR;
    if(posiçãoHorizontalAnterior==ladoEsquerdo&&posiçãoVerticalAnterior==ladoSuperior&&larguraAnterior==DIREITA-ladoEsquerdo&&comprimentoAnterior==ladoInferior-ladoSuperior)return;
    Janela->coordenada_X=ladoEsquerdo;Janela->Y_coordenada=ladoSuperior;Janela->valorDaLargura=DIREITA-ladoEsquerdo;Janela->altura_VALOR=ladoInferior-ladoSuperior;
    pintarLimitesDaJanela(posiçãoHorizontalAnterior,posiçãoVerticalAnterior,larguraAnterior,comprimentoAnterior,Janela);
}
void Terminal_ponteiro(unsigned Avançar_item,int coordenada_X,int Y_coordenada){
    unsigned estáPressionada=Avançar_item&~listaDeBotões;listaDeBotões=Avançar_item;
    if(!desktop_Exibir){arrastar_VALOR=-1;redimensionar_arrastar=-1;Quadro_ponteiro(coordenada_X,Y_coordenada,1);return;}
    if(!(Avançar_item&1)){arrastar_VALOR=-1;redimensionar_arrastar=-1;}
    if(redimensionar_arrastar>=0&&!Windows_Lista[redimensionar_arrastar].tarefaViva)redimensionar_arrastar=-1;
    if(arrastar_VALOR>=0&&!Windows_Lista[arrastar_VALOR].tarefaViva)arrastar_VALOR=-1;
    if(redimensionar_arrastar>=0){
        mover_redimensionar(coordenada_X,Y_coordenada);Quadro_ponteiro(coordenada_X,Y_coordenada,cantoAgarrado==1||cantoAgarrado==4?2:3);return;
    }
    Quadro_ponteiro(coordenada_X,Y_coordenada,1);
    if(arrastar_VALOR>=0){
        Terminal *Janela=&Windows_Lista[arrastar_VALOR];
        int posiçãoHorizontalAnterior=Janela->coordenada_X,posiçãoVerticalAnterior=Janela->Y_coordenada;
        Janela->coordenada_X=separador_VALOR(coordenada_X-arrastar_X,0,larguraDaTelaDaPlaca()-Janela->valorDaLargura);
        Janela->Y_coordenada=separador_VALOR(Y_coordenada-arrastar_Y,34,Quadro_tela_altura()-Janela->altura_VALOR);
        if(posiçãoHorizontalAnterior!=(int)Janela->coordenada_X||posiçãoVerticalAnterior!=(int)Janela->Y_coordenada)pintarLimitesDaJanela(posiçãoHorizontalAnterior,posiçãoVerticalAnterior,Janela->valorDaLargura,Janela->altura_VALOR,Janela);
        return;
    }
    extern int tela_sobreposição(int,int,int);
    if(tela_sobreposição(Foco,coordenada_X,Y_coordenada)){tela_ponteiro(Foco,estáPressionada,coordenada_X,Y_coordenada);return;}
    int identificador_VALOR=janelaApontada(coordenada_X,Y_coordenada),valorDoCanto=encontrarCanto(identificador_VALOR,coordenada_X,Y_coordenada);
    if(valorDoCanto)Quadro_ponteiro(coordenada_X,Y_coordenada,valorDoCanto==1||valorDoCanto==4?2:3);
    if(estáPressionada&1){
        if(valorDoCanto){
            Terminal *Janela=&Windows_Lista[identificador_VALOR];redimensionar_arrastar=identificador_VALOR;cantoAgarrado=valorDoCanto;coordenadaHorizontalAgarrada=coordenada_X;coordenadaVerticalAgarrada=Y_coordenada;
            posiçãoHorizontalInicial=Janela->coordenada_X;posiçãoVerticalInicial=Janela->Y_coordenada;larguraInicial=Janela->valorDaLargura;alturaInicial=Janela->altura_VALOR;
            if(identificador_VALOR!=Foco)trazerParaAFrente(identificador_VALOR);return;
        }
        if(Y_coordenada<32&&coordenada_X>=6&&coordenada_X<142){Criar_entrada();return;}
        if(Y_coordenada<32&&coordenada_X>=154&&coordenada_X<602){trazerParaAFrente((coordenada_X-154)/112);return;}
        if(identificador_VALOR>=0){
            Terminal *Janela=&Windows_Lista[identificador_VALOR];
            if(Y_coordenada<(int)Janela->Y_coordenada+30&&coordenada_X>=(int)(Janela->coordenada_X+Janela->valorDaLargura)-32){Close_janela(identificador_VALOR);return;}
            if(identificador_VALOR!=Foco)trazerParaAFrente(identificador_VALOR);
            if(Y_coordenada<(int)Janela->Y_coordenada+30){arrastar_VALOR=identificador_VALOR;arrastar_X=coordenada_X-Janela->coordenada_X;arrastar_Y=Y_coordenada-Janela->Y_coordenada;}return;
        }
    }
    if(Foco>=0&&(estáPressionada&(8|16))){Terminal_entrada=&Windows_Lista[Foco];if(estáPressionada&8){unsigned limiteDeCapacidade=Terminal_entrada->entradaDoTopo;if(limiteDeCapacidade>Histórico_linha_CONT_NÚM-Terminal_entrada->LIN_CONT_NÚM)limiteDeCapacidade=Histórico_linha_CONT_NÚM-Terminal_entrada->LIN_CONT_NÚM;Terminal_entrada->rolar=Terminal_entrada->rolar+9>limiteDeCapacidade?limiteDeCapacidade:Terminal_entrada->rolar+9;}else Terminal_entrada->rolar=Terminal_entrada->rolar<9?0:Terminal_entrada->rolar-9;redesenharAgora();}
}
void atalhoDoTerminal(unsigned valorDaTeclaPressionada){if(valorDaTeclaPressionada==1)Criar_entrada();if(valorDaTeclaPressionada==2&&entrada_CONT_NÚM_8f7753a1)trazerParaAFrente(ordem_VALOR[0]);if(valorDaTeclaPressionada==3)Close_janela(Foco);}
computador_Word Quadro_Terminal(computador_Word Acção){
    if(Acção==300){if(!Windows_Lista[saída].tarefaViva)return Criar_entrada();desktop_Exibir=1;redesenharAgora();return 0;}
    if(Acção==0){Close_janela(Foco);return 0;}if(Acção==1)return (uint32_t)Criar_entrada();if(Acção==2)return Foco>=0;
    if(Acção==9){desktop_Exibir=0;return 0;}if(Acção==7)return entrada_CONT_NÚM_8f7753a1;if(Acção==10)return Foco+1;if(Acção==11)return saída;
    if(Acção==13){Terminal *Janela=&Windows_Lista[saída];return Janela->tarefaViva?(Janela->LIN_CONT_NÚM<<16)|Janela->COLS:(19<<16)|68;}
    if(Acção==14){unsigned VALOR=Windows_Lista[saída].tamanhoAlterado;Windows_Lista[saída].tamanhoAlterado=0;return VALOR;}
    if(Acção==12){unsigned VALOR=TI_Pendente;TI_Pendente=0;return VALOR;}
    if(Acção>=20&&Acção<24)return Windows_Lista[Acção-20].tarefaViva;
    if(Acção>=100&&Acção<104){saída=Acção-100;Terminal_entrada=&Windows_Lista[saída];return 0;}
    if(Acção>=200&&Acção<204){trazerParaAFrente(Acção-200);return 0;}
    if(Acção==3){redesenharAgora();return 0;}Terminal_entrada=&Windows_Lista[saída];if(!Terminal_entrada->tarefaViva)return 0;
    if(Acção==4)limpar_Sumário();if(Acção==5||Acção==6){unsigned Anterior_item=listaDeBotões;Terminal_ponteiro(Acção==5?8:16,0,0);listaDeBotões=Anterior_item;}return 1;
}

extern __typeof__(Quadro_Terminal) board_terminal __attribute__((alias("Quadro_Terminal")));
extern __typeof__(Terminal_Pendente) terminal_pending __attribute__((alias("Terminal_Pendente")));
extern __typeof__(Terminal_byte) terminal_byte __attribute__((alias("Terminal_byte")));
extern __typeof__(Terminal_entrada_MODO) terminal_input_mode __attribute__((alias("Terminal_entrada_MODO")));
extern __typeof__(Terminal_glifo) terminal_glyph __attribute__((alias("Terminal_glifo")));
extern __typeof__(Terminal_ponteiro) terminal_pointer __attribute__((alias("Terminal_ponteiro")));
extern __typeof__(atalhoDoTerminal) terminal_hotkey __attribute__((alias("atalhoDoTerminal")));
