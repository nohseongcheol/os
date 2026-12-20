#include "remoto_VALOR.h"
#include <string.h>
#include "TabelaDoTecladoDubeolsik.h"
static unsigned visual_VALOR,tecla_SHIFT,textoEmHangul;
typedef struct {unsigned primeiroElemento,centro,extremidadeFinal;} composição_Estado;
static composição_Estado composição_VALOR,LOG_linha[16];
static unsigned LOG_CONT_NÚM;
void commit_remoto_Chave(void){memset(&composição_VALOR,0,sizeof(composição_VALOR));LOG_CONT_NÚM=0;}
void inicializar_remoto_Chave_traço(void){visual_VALOR=tecla_SHIFT=textoEmHangul=0;commit_remoto_Chave();}
static void inserirTexto(unsigned VALOR){
    unsigned char texto[4];unsigned número;
    if(VALOR<128){texto[0]=VALOR;número=1;}else if(VALOR<2048){texto[0]=0xc0|(VALOR>>6);texto[1]=0x80|(VALOR&63);número=2;}
    else if(VALOR<65536){texto[0]=0xe0|(VALOR>>12);texto[1]=0x80|((VALOR>>6)&63);texto[2]=0x80|(VALOR&63);número=3;}
    else{texto[0]=0xf0|(VALOR>>18);texto[1]=0x80|((VALOR>>12)&63);texto[2]=0x80|((VALOR>>6)&63);texto[3]=0x80|(VALOR&63);número=4;}
    feed_remoto_entrada(texto,número);
}
static int PROCURAR_entrada(const unsigned *entrada_Lista_f07b3200,unsigned número,unsigned VALOR){for(unsigned índiceOrdinal=0;índiceOrdinal<número;índiceOrdinal++)if(entrada_Lista_f07b3200[índiceOrdinal]==VALOR)return índiceOrdinal;return -1;}
static unsigned PROCURAR_Duplicar(const unsigned tabela_de_pesquisa[][3],unsigned número,unsigned primeiroOperando,unsigned SEGUNDO_operando){for(unsigned índiceOrdinal=0;índiceOrdinal<número;índiceOrdinal++)if(tabela_de_pesquisa[índiceOrdinal][0]==primeiroOperando&&tabela_de_pesquisa[índiceOrdinal][1]==SEGUNDO_operando)return tabela_de_pesquisa[índiceOrdinal][2];return 0;}
static unsigned textoComposto(void){
    if(composição_VALOR.primeiroElemento&&composição_VALOR.centro)return 0xac00+(PROCURAR_entrada(tabelaDeConsoantesIniciaisHangul,19,composição_VALOR.primeiroElemento)*21+PROCURAR_entrada(tabelaDeVogaisMediaisHangul,21,composição_VALOR.centro))*28+(composição_VALOR.extremidadeFinal?PROCURAR_entrada(tabelaDeConsoantesFinaisHangul,28,composição_VALOR.extremidadeFinal):0);
    return composição_VALOR.primeiroElemento?composição_VALOR.primeiroElemento:composição_VALOR.centro;
}
static int introduzirHangul(unsigned Chave_traço){
    unsigned valorDoJamo=0;for(unsigned índiceOrdinal=0;índiceOrdinal<sizeof(Chave_Layout)/sizeof(Chave_Layout[0]);índiceOrdinal++)if(Chave_Layout[índiceOrdinal][0]==Chave_traço)valorDoJamo=Chave_Layout[índiceOrdinal][1];
    if(!valorDoJamo&&Chave_traço>='A'&&Chave_traço<='Z')return introduzirHangul(Chave_traço+32);if(!valorDoJamo)return 0;
    unsigned Anterior_item=textoComposto(),commit_VALOR=0;composição_Estado valorAnterior=composição_VALOR;
    if(LOG_CONT_NÚM<16)LOG_linha[LOG_CONT_NÚM++]=valorAnterior;
    if(PROCURAR_entrada(tabelaDeConsoantesIniciaisHangul,19,valorDoJamo)>=0){
        if(composição_VALOR.primeiroElemento&&composição_VALOR.centro&&!composição_VALOR.extremidadeFinal&&PROCURAR_entrada(tabelaDeConsoantesFinaisHangul,28,valorDoJamo)>=0)composição_VALOR.extremidadeFinal=valorDoJamo;
        else{unsigned sobreposição_VALOR=PROCURAR_Duplicar(consoanteFinalCompostaHangul,11,composição_VALOR.extremidadeFinal,valorDoJamo);if(composição_VALOR.extremidadeFinal&&sobreposição_VALOR)composição_VALOR.extremidadeFinal=sobreposição_VALOR;
            else{commit_VALOR=Anterior_item;commit_remoto_Chave();composição_VALOR.primeiroElemento=valorDoJamo;LOG_CONT_NÚM=1;memset(LOG_linha,0,sizeof(composição_Estado));}}
    }else if(composição_VALOR.extremidadeFinal){
        unsigned ladoEsquerdo=0,DIREITA=composição_VALOR.extremidadeFinal;for(unsigned índiceOrdinal=0;índiceOrdinal<11;índiceOrdinal++)if(consoanteFinalCompostaHangul[índiceOrdinal][2]==composição_VALOR.extremidadeFinal){ladoEsquerdo=consoanteFinalCompostaHangul[índiceOrdinal][0];DIREITA=consoanteFinalCompostaHangul[índiceOrdinal][1];break;}
        composição_VALOR.extremidadeFinal=ladoEsquerdo;commit_VALOR=textoComposto();commit_remoto_Chave();composição_VALOR.primeiroElemento=DIREITA;composição_VALOR.centro=valorDoJamo;LOG_CONT_NÚM=2;
        memset(LOG_linha,0,2*sizeof(composição_Estado));LOG_linha[1].primeiroElemento=DIREITA;
    }else if(composição_VALOR.centro){unsigned sobreposição_VALOR=PROCURAR_Duplicar(vogalMedialCompostaHangul,7,composição_VALOR.centro,valorDoJamo);
        if(sobreposição_VALOR)composição_VALOR.centro=sobreposição_VALOR;else{commit_VALOR=Anterior_item;commit_remoto_Chave();composição_VALOR.centro=valorDoJamo;LOG_CONT_NÚM=1;memset(LOG_linha,0,sizeof(composição_Estado));}
    }else composição_VALOR.centro=valorDoJamo;
    if(Anterior_item)inserirTexto(127);if(commit_VALOR)inserirTexto(commit_VALOR);unsigned AGORA_VALOR=textoComposto();if(AGORA_VALOR)inserirTexto(AGORA_VALOR);return 1;
}
void remoto_Chave_traço(unsigned símbolo,int pressãoDaTecla){
    if(símbolo==0xffe3||símbolo==0xffe4){visual_VALOR=pressãoDaTecla;return;}
    if(símbolo==0xffe1||símbolo==0xffe2){tecla_SHIFT=pressãoDaTecla;return;}
    if(!pressãoDaTecla)return;
    if(símbolo==0xffc6||símbolo==0xff31||(símbolo==32&&tecla_SHIFT&&!visual_VALOR)){
        commit_remoto_Chave();textoEmHangul=!textoEmHangul;unsigned char Evento[]={30,3,textoEmHangul,0,0,0,0};feed_remoto_entrada(Evento,7);return;
    }
    if(símbolo==0xff08&&textoEmHangul&&!visual_VALOR&&LOG_CONT_NÚM){composição_VALOR=LOG_linha[--LOG_CONT_NÚM];inserirTexto(127);unsigned texto=textoComposto();if(texto)inserirTexto(texto);return;}
    if(textoEmHangul&&!visual_VALOR&&símbolo<128&&introduzirHangul(símbolo))return;
    commit_remoto_Chave();
    if((visual_VALOR&&tecla_SHIFT&&(símbolo=='t'||símbolo=='T'))||símbolo==0xffc3||símbolo==0xffc9){unsigned char Evento[]={30,2,símbolo==0xffc3?2:símbolo==0xffc9?3:1,0,0,0,0};feed_remoto_entrada(Evento,7);return;}
    const char *valorEspecial=símbolo==0xff08?"\177":símbolo==0xff09?"\t":símbolo==0xff0d?"\r":símbolo==0xff1b?"\033":
        símbolo==0xffff?"\033[3~":símbolo==0xff50?"\033[H":símbolo==0xff57?"\033[F":símbolo==0xff51?"\033[D":
        símbolo==0xff52?"\033[A":símbolo==0xff53?"\033[C":símbolo==0xff54?"\033[B":símbolo==0xff55?"\033[5~":símbolo==0xff56?"\033[6~":0;
    if(valorEspecial){feed_remoto_entrada((const unsigned char*)valorEspecial,strlen(valorEspecial));return;}
    unsigned VALOR=(símbolo&0xff000000)==0x01000000?símbolo&0xffffff:símbolo;
    if(VALOR>0x10ffff||(VALOR>=0xd800&&VALOR<=0xdfff)||(símbolo>=0xff00&&símbolo<0x1000000))return;
    if(visual_VALOR){if(VALOR>='a'&&VALOR<='z')VALOR-=96;else if(VALOR>='A'&&VALOR<='Z')VALOR-=64;}
    inserirTexto(VALOR);
}
