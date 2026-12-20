#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Freestanding compiler support. All file I/O goes through the native SVC ABI. */
#include "invocarRotina.h"
#include "stdio.h"
#include <stdarg.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include "resources.h"
static int erro;
int *__errno_location(void){return &erro;}
void exit(int Estado_VALOR){invocarCódigoDoUtilizador(6,Estado_VALOR,0,0,0,0,0);for(;;){}}
void __assert_fail(const char *cheque_expressão,const char *ficheiro,unsigned linha_de_entrada,const char *método_entrada_nome){fprintf(stderr,"cc assertion: %s %s:%u %s\n",cheque_expressão,ficheiro,linha_de_entrada,método_entrada_nome);exit(1);}
size_t strlen(const char*cadeia_dados){const char*dados_cargo=cadeia_dados;while(*dados_cargo)dados_cargo++;return dados_cargo-cadeia_dados;}
int strcmp(const char*primeiroValor,const char*SEGUNDO_VALOR){while(*primeiroValor&&*primeiroValor==*SEGUNDO_VALOR){primeiroValor++;SEGUNDO_VALOR++;}return (unsigned char)*primeiroValor-(unsigned char)*SEGUNDO_VALOR;}
int strncmp(const char*primeiroValor,const char*SEGUNDO_VALOR,size_t item_CONT_NÚM){while(item_CONT_NÚM--){unsigned char coordenada_X=*primeiroValor++,Y_coordenada=*SEGUNDO_VALOR++;if(coordenada_X!=Y_coordenada)return coordenada_X-Y_coordenada;if(!coordenada_X)return 0;}return 0;}
char *strcpy(char*destino_dados,const char*cadeia_dados){char*valorDevolvido=destino_dados;while((*destino_dados++=*cadeia_dados++)){}return valorDevolvido;}
char *strchr(const char*cadeia_dados,int ponto_de_código){do{if(*cadeia_dados==(char)ponto_de_código)return (char*)cadeia_dados;}while(*cadeia_dados++);return 0;}
char *strrchr(const char*cadeia_dados,int ponto_de_código){const char*valorDevolvido=0;do{if(*cadeia_dados==(char)ponto_de_código)valorDevolvido=cadeia_dados;}while(*cadeia_dados++);return (char*)valorDevolvido;}
char *strstr(const char*cadeia_dados,const char*Terminal_entrada){size_t item_CONT_NÚM=strlen(Terminal_entrada);for(;*cadeia_dados;cadeia_dados++)if(!strncmp(cadeia_dados,Terminal_entrada,item_CONT_NÚM))return (char*)cadeia_dados;return item_CONT_NÚM?0:(char*)cadeia_dados;}
int memcmp(const void*primeiroValor,const void*SEGUNDO_VALOR,size_t item_CONT_NÚM){const unsigned char*coordenada_X=primeiroValor,*Y_coordenada=SEGUNDO_VALOR;while(item_CONT_NÚM--){if(*coordenada_X!=*Y_coordenada)return *coordenada_X-*Y_coordenada;coordenada_X++;Y_coordenada++;}return 0;}
void *memmove(void*destino_dados,const void*cadeia_dados,size_t item_CONT_NÚM){unsigned char*coordenada_X=destino_dados;const unsigned char*Y_coordenada=cadeia_dados;if(coordenada_X<Y_coordenada){for(size_t índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)coordenada_X[índiceOrdinal]=Y_coordenada[índiceOrdinal];}else while(item_CONT_NÚM){item_CONT_NÚM--;coordenada_X[item_CONT_NÚM]=Y_coordenada[item_CONT_NÚM];}return destino_dados;}
static unsigned char alocação_Arena[6*1024*1024] __attribute__((aligned(16)));
typedef struct bloco_de_dados {size_t Tamanho;struct bloco_de_dados*Avançar_item;int capacidadeLivre;int preenchimento;uint64_t alinhamento_lição;} bloco_de_dados;
static bloco_de_dados *primeiraEntrada;
void free(void*dados_cargo){if(!dados_cargo)return;bloco_de_dados*SEGUNDO_VALOR=(bloco_de_dados*)dados_cargo-1;SEGUNDO_VALOR->capacidadeLivre=1;for(bloco_de_dados*Avançar_DESLOC=primeiraEntrada;Avançar_DESLOC&&Avançar_DESLOC->Avançar_item;){if(Avançar_DESLOC->capacidadeLivre&&Avançar_DESLOC->Avançar_item->capacidadeLivre){Avançar_DESLOC->Tamanho+=sizeof(bloco_de_dados)+Avançar_DESLOC->Avançar_item->Tamanho;Avançar_DESLOC->Avançar_item=Avançar_DESLOC->Avançar_item->Avançar_item;}else Avançar_DESLOC=Avançar_DESLOC->Avançar_item;}}
void *realloc(void*dados_cargo,size_t item_CONT_NÚM){
    if(!item_CONT_NÚM){free(dados_cargo);return 0;}if(item_CONT_NÚM>sizeof(alocação_Arena)-sizeof(bloco_de_dados))return 0;item_CONT_NÚM=(item_CONT_NÚM+15)&~(size_t)15;
    if(!primeiraEntrada){primeiraEntrada=(bloco_de_dados*)alocação_Arena;primeiraEntrada->Tamanho=sizeof(alocação_Arena)-sizeof(bloco_de_dados);primeiraEntrada->capacidadeLivre=1;primeiraEntrada->Avançar_item=0;}
    bloco_de_dados*Anterior_item=dados_cargo?(bloco_de_dados*)dados_cargo-1:0;if(Anterior_item&&Anterior_item->Tamanho>=item_CONT_NÚM)return dados_cargo;
    for(bloco_de_dados*SEGUNDO_VALOR=primeiraEntrada;SEGUNDO_VALOR;SEGUNDO_VALOR=SEGUNDO_VALOR->Avançar_item)if(SEGUNDO_VALOR->capacidadeLivre&&SEGUNDO_VALOR->Tamanho>=item_CONT_NÚM){
        if(SEGUNDO_VALOR->Tamanho>=item_CONT_NÚM+sizeof(bloco_de_dados)+16){bloco_de_dados*parteRestante=(bloco_de_dados*)((unsigned char*)(SEGUNDO_VALOR+1)+item_CONT_NÚM);parteRestante->Tamanho=SEGUNDO_VALOR->Tamanho-item_CONT_NÚM-sizeof(bloco_de_dados);parteRestante->Avançar_item=SEGUNDO_VALOR->Avançar_item;parteRestante->capacidadeLivre=1;SEGUNDO_VALOR->Avançar_item=parteRestante;SEGUNDO_VALOR->Tamanho=item_CONT_NÚM;}
        SEGUNDO_VALOR->capacidadeLivre=0;void*valorDevolvido=SEGUNDO_VALOR+1;if(Anterior_item){memcpy(valorDevolvido,dados_cargo,Anterior_item->Tamanho);free(dados_cargo);}return valorDevolvido;
    }erro=12;return 0;
}
void *malloc(size_t item_CONT_NÚM){return realloc(0,item_CONT_NÚM);}
void *calloc(size_t item_CONT_NÚM,size_t cadeia_dados){if(cadeia_dados&&item_CONT_NÚM>SIZE_MAX/cadeia_dados)return 0;void*dados_cargo=malloc(item_CONT_NÚM*cadeia_dados);if(dados_cargo)memset(dados_cargo,0,item_CONT_NÚM*cadeia_dados);return dados_cargo;}
unsigned long long strtoull(const char*cadeia_dados,char**encerrar_DESLOC,int Tela_de_fundo_VALOR){
    const char*START_DESLOC=cadeia_dados;while(*cadeia_dados==' '||(*cadeia_dados>=9&&*cadeia_dados<=13))cadeia_dados++;int TI_negativo=0;if(*cadeia_dados=='-'||*cadeia_dados=='+')TI_negativo=*cadeia_dados++=='-';
    if((!Tela_de_fundo_VALOR||Tela_de_fundo_VALOR==16)&&cadeia_dados[0]=='0'&&(cadeia_dados[1]=='x'||cadeia_dados[1]=='X')){Tela_de_fundo_VALOR=16;cadeia_dados+=2;}if(!Tela_de_fundo_VALOR)Tela_de_fundo_VALOR=*cadeia_dados=='0'?8:10;
    unsigned long long dadosTemporários=0;int qualquerValor=0;for(;;){unsigned ponto_de_código=*cadeia_dados,destino_dados=ponto_de_código>='0'&&ponto_de_código<='9'?ponto_de_código-'0':ponto_de_código>='a'&&ponto_de_código<='z'?ponto_de_código-'a'+10:ponto_de_código>='A'&&ponto_de_código<='Z'?ponto_de_código-'A'+10:99;if(destino_dados>=(unsigned)Tela_de_fundo_VALOR)break;qualquerValor=1;cadeia_dados++;if(dadosTemporários>(~0ull-destino_dados)/(unsigned)Tela_de_fundo_VALOR){dadosTemporários=~0ull;erro=34;}else dadosTemporários=dadosTemporários*Tela_de_fundo_VALOR+destino_dados;}
    if(encerrar_DESLOC)*encerrar_DESLOC=(char*)(qualquerValor?cadeia_dados:START_DESLOC);return TI_negativo?0-dadosTemporários:dadosTemporários;
}
unsigned long strtoul(const char*cadeia_dados,char**entradaAuxiliar,int SEGUNDO_VALOR){return strtoull(cadeia_dados,entradaAuxiliar,SEGUNDO_VALOR);}
long strtol(const char*cadeia_dados,char**entradaAuxiliar,int SEGUNDO_VALOR){return (long)strtoull(cadeia_dados,entradaAuxiliar,SEGUNDO_VALOR);}
int atoi(const char*cadeia_dados){return (int)strtol(cadeia_dados,0,10);}
long double ldexpl(long double coordenada_X,int item_CONT_NÚM){while(item_CONT_NÚM>0){coordenada_X*=2;item_CONT_NÚM--;}while(item_CONT_NÚM<0){coordenada_X/=2;item_CONT_NÚM++;}return coordenada_X;}
long double strtold(const char*cadeia_dados,char**encerrar_DESLOC){
    const char*START_DESLOC=cadeia_dados;while(*cadeia_dados==' '||(*cadeia_dados>=9&&*cadeia_dados<=13))cadeia_dados++;int TI_negativo=0;if(*cadeia_dados=='-'||*cadeia_dados=='+')TI_negativo=*cadeia_dados++=='-';
    int Tela_de_fundo_VALOR=10;if(cadeia_dados[0]=='0'&&(cadeia_dados[1]=='x'||cadeia_dados[1]=='X')){Tela_de_fundo_VALOR=16;cadeia_dados+=2;}long double dadosTemporários=0,escala=1;int parteFracionária=0,qualquerValor=0;
    for(;;){int ponto_de_código=*cadeia_dados,destino_dados=ponto_de_código>='0'&&ponto_de_código<='9'?ponto_de_código-'0':ponto_de_código>='a'&&ponto_de_código<='f'?ponto_de_código-'a'+10:ponto_de_código>='A'&&ponto_de_código<='F'?ponto_de_código-'A'+10:99;
        if(ponto_de_código=='.'&&!parteFracionária){parteFracionária=1;cadeia_dados++;continue;}if(destino_dados>=Tela_de_fundo_VALOR)break;qualquerValor=1;cadeia_dados++;dadosTemporários=dadosTemporários*Tela_de_fundo_VALOR+destino_dados;if(parteFracionária)escala*=Tela_de_fundo_VALOR;
    }dadosTemporários/=escala;
    if((Tela_de_fundo_VALOR==10&&(*cadeia_dados=='e'||*cadeia_dados=='E'))||(Tela_de_fundo_VALOR==16&&(*cadeia_dados=='p'||*cadeia_dados=='P'))){const char*mostrar_VALOR=cadeia_dados++;int subtrairOperandos=0;if(*cadeia_dados=='-'||*cadeia_dados=='+')subtrairOperandos=*cadeia_dados++=='-';int item_CONT_NÚM=0,entrada_CONT_NÚM_8f7753a1=0;while(*cadeia_dados>='0'&&*cadeia_dados<='9'){entrada_CONT_NÚM_8f7753a1++;if(item_CONT_NÚM<20000)item_CONT_NÚM=item_CONT_NÚM*10+*cadeia_dados-'0';cadeia_dados++;}if(!entrada_CONT_NÚM_8f7753a1)cadeia_dados=mostrar_VALOR;else{long double fator=Tela_de_fundo_VALOR==16?2:10;while(item_CONT_NÚM-->0&&item_CONT_NÚM<200000)dadosTemporários=subtrairOperandos?dadosTemporários/fator:dadosTemporários*fator;}}
    if(encerrar_DESLOC)*encerrar_DESLOC=(char*)(qualquerValor?cadeia_dados:START_DESLOC);return TI_negativo?-dadosTemporários:dadosTemporários;
}
double strtod(const char*cadeia_dados,char**entradaAuxiliar){return (double)strtold(cadeia_dados,entradaAuxiliar);}float strtof(const char*cadeia_dados,char**entradaAuxiliar){return (float)strtold(cadeia_dados,entradaAuxiliar);}
void qsort(void*Tela_de_fundo_VALOR,size_t item_CONT_NÚM,size_t Tamanho,int(*Comparar)(const void*,const void*)){
    unsigned char*dados_cargo=Tela_de_fundo_VALOR;for(size_t índiceOrdinal=1;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)for(size_t ordinalInterno=índiceOrdinal;ordinalInterno&&Comparar(dados_cargo+(ordinalInterno-1)*Tamanho,dados_cargo+ordinalInterno*Tamanho)>0;ordinalInterno--)for(size_t terceiroÍndice=0;terceiroÍndice<Tamanho;terceiroÍndice++){unsigned char ponto_de_código=dados_cargo[(ordinalInterno-1)*Tamanho+terceiroÍndice];dados_cargo[(ordinalInterno-1)*Tamanho+terceiroÍndice]=dados_cargo[ordinalInterno*Tamanho+terceiroÍndice];dados_cargo[ordinalInterno*Tamanho+terceiroÍndice]=ponto_de_código;}
}
static struct {int capacidadeUsada,PROC_ÍNDICE;size_t posição;} foiAberto[24];
static unsigned char saída[32768];static size_t saída_dimensionar,saída_cargo;static int saída_abrir;
const unsigned char *C_saída(size_t *item_CONT_NÚM){*item_CONT_NÚM=saída_dimensionar;return saída;}
int open(const char*Nome,int Configuração_BITS,...){
    if(!strcmp(Nome,"/@cc-output")){if(saída_abrir){erro=16;return -1;}saída_abrir=1;saída_dimensionar=saída_cargo=0;return 100;}
    for(unsigned índiceOrdinal=0;índiceOrdinal<sizeof(compilador_Recursos)/sizeof(compilador_Recursos[0]);índiceOrdinal++)if(!strcmp(Nome,compilador_Recursos[índiceOrdinal].Nome)){
        if(Configuração_BITS&3){erro=30;return -1;}for(int ordinalInterno=0;ordinalInterno<24;ordinalInterno++)if(!foiAberto[ordinalInterno].capacidadeUsada){foiAberto[ordinalInterno].capacidadeUsada=1;foiAberto[ordinalInterno].PROC_ÍNDICE=índiceOrdinal;foiAberto[ordinalInterno].posição=0;return 128+ordinalInterno;}erro=24;return -1;
    }
    intptr_t valorDevolvido=invocarCódigoDoUtilizador(3,(uintptr_t)Nome,Configuração_BITS,0,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return valorDevolvido;
}
int close(int identificador_de_arquivo){if(identificador_de_arquivo==100){saída_abrir=0;return 0;}if(identificador_de_arquivo>=128&&identificador_de_arquivo<152){foiAberto[identificador_de_arquivo-128].capacidadeUsada=0;return 0;}intptr_t valorDevolvido=invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return 0;}
long read(int identificador_de_arquivo,void*dados,size_t item_CONT_NÚM){
    if(identificador_de_arquivo>=128&&identificador_de_arquivo<152&&foiAberto[identificador_de_arquivo-128].capacidadeUsada){int índiceOrdinal=identificador_de_arquivo-128;const compilador_recurso*valorDevolvido=&compilador_Recursos[foiAberto[índiceOrdinal].PROC_ÍNDICE];size_t ladoEsquerdo=valorDevolvido->Tamanho-foiAberto[índiceOrdinal].posição;if(item_CONT_NÚM>ladoEsquerdo)item_CONT_NÚM=ladoEsquerdo;memcpy(dados,valorDevolvido->dados+foiAberto[índiceOrdinal].posição,item_CONT_NÚM);foiAberto[índiceOrdinal].posição+=item_CONT_NÚM;return item_CONT_NÚM;}
    intptr_t valorDevolvido=invocarCódigoDoUtilizador(2,identificador_de_arquivo,(uintptr_t)dados,item_CONT_NÚM,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return valorDevolvido;
}
long write(int identificador_de_arquivo,const void*dados,size_t item_CONT_NÚM){
    if(identificador_de_arquivo==100){if(item_CONT_NÚM>sizeof(saída)-saída_cargo){erro=28;return -1;}memcpy(saída+saída_cargo,dados,item_CONT_NÚM);saída_cargo+=item_CONT_NÚM;if(saída_dimensionar<saída_cargo)saída_dimensionar=saída_cargo;return item_CONT_NÚM;}
    intptr_t valorDevolvido=invocarCódigoDoUtilizador(1,identificador_de_arquivo,(uintptr_t)dados,item_CONT_NÚM,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return valorDevolvido;
}
long lseek(int identificador_de_arquivo,long DESLOC_VALOR,int busca_origem){
    if(identificador_de_arquivo==100){long dados_cargo=DESLOC_VALOR+(busca_origem==0?0:busca_origem==1?saída_cargo:saída_dimensionar);if(dados_cargo<0||(size_t)dados_cargo>sizeof(saída)){erro=22;return -1;}saída_cargo=dados_cargo;return dados_cargo;}
    if(identificador_de_arquivo>=128&&identificador_de_arquivo<152&&foiAberto[identificador_de_arquivo-128].capacidadeUsada){int índiceOrdinal=identificador_de_arquivo-128;long dados_cargo=DESLOC_VALOR+(busca_origem==0?0:busca_origem==1?foiAberto[índiceOrdinal].posição:compilador_Recursos[foiAberto[índiceOrdinal].PROC_ÍNDICE].Tamanho);if(dados_cargo<0||(size_t)dados_cargo>compilador_Recursos[foiAberto[índiceOrdinal].PROC_ÍNDICE].Tamanho){erro=22;return -1;}foiAberto[índiceOrdinal].posição=dados_cargo;return dados_cargo;}
    intptr_t valorDevolvido=invocarCódigoDoUtilizador(5,identificador_de_arquivo,DESLOC_VALOR,busca_origem,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return valorDevolvido;
}
int unlink(const char*Nome){intptr_t valorDevolvido=invocarCódigoDoUtilizador(11,(uintptr_t)Nome,0,0,0,0,0);if(valorDevolvido<0){erro=-valorDevolvido;return -1;}return valorDevolvido;}
char *realpath(const char*Nome,char*RC_dados){if(!RC_dados){RC_dados=malloc(strlen(Nome)+1);if(!RC_dados)return 0;}return strcpy(RC_dados,Nome);}
char *getcwd(char*dados_cargo,size_t item_CONT_NÚM){if(item_CONT_NÚM<2){erro=34;return 0;}dados_cargo[0]='/';dados_cargo[1]=0;return dados_cargo;}
char *strerror(int entradaAuxiliar){(void)entradaAuxiliar;return "native compiler I/O error";}
time_t time(time_t*Terminal_entrada){time_t dadosTemporários=0;if(Terminal_entrada)*Terminal_entrada=dadosTemporários;return dadosTemporários;}
struct tm *localtime(const time_t*Terminal_entrada){(void)Terminal_entrada;static struct tm dadosTemporários={.tm_year=126,.tm_mon=0,.tm_mday=1};return &dadosTemporários;}
static FILE Fluxos[18]={{1,0,1},{2,0,1}};FILE*stdout=&Fluxos[0],*stderr=&Fluxos[1];
FILE*fdopen(int identificador_de_arquivo,const char*método_MODO){(void)método_MODO;for(unsigned índiceOrdinal=2;índiceOrdinal<18;índiceOrdinal++)if(!Fluxos[índiceOrdinal].capacidadeUsada){Fluxos[índiceOrdinal].capacidadeUsada=1;Fluxos[índiceOrdinal].erro=0;Fluxos[índiceOrdinal].identificador_de_arquivo=identificador_de_arquivo;return &Fluxos[índiceOrdinal];}erro=24;return 0;}
int fflush(FILE*Arquivo_entrada){return Arquivo_entrada&&Arquivo_entrada->erro?-1:0;}
int fclose(FILE*Arquivo_entrada){int valorDevolvido=close(Arquivo_entrada->identificador_de_arquivo);if(Arquivo_entrada->erro)valorDevolvido=-1;Arquivo_entrada->capacidadeUsada=0;return valorDevolvido;}
size_t fwrite(const void*dados_cargo,size_t cadeia_dados,size_t item_CONT_NÚM,FILE*Arquivo_entrada){if(!cadeia_dados)return 0;if(item_CONT_NÚM>SIZE_MAX/cadeia_dados){Arquivo_entrada->erro=1;return 0;}long valorDevolvido=write(Arquivo_entrada->identificador_de_arquivo,dados_cargo,cadeia_dados*item_CONT_NÚM);if(valorDevolvido<0){Arquivo_entrada->erro=1;return 0;}return (size_t)valorDevolvido/cadeia_dados;}
int fputc(int ponto_de_código,FILE*Arquivo_entrada){unsigned char SEGUNDO_VALOR=ponto_de_código;return fwrite(&SEGUNDO_VALOR,1,1,Arquivo_entrada)==1?SEGUNDO_VALOR:EOF;}
int fputs(const char*cadeia_dados,FILE*Arquivo_entrada){return fwrite(cadeia_dados,1,strlen(cadeia_dados),Arquivo_entrada)==strlen(cadeia_dados)?0:EOF;}
static void inserirValor(char*RC_dados,size_t capacidadeMáxima,size_t*em_dia_cargo,char ponto_de_código){if(*em_dia_cargo+1<capacidadeMáxima)RC_dados[*em_dia_cargo]=ponto_de_código;(*em_dia_cargo)++;}
int vsnprintf(char*RC_dados,size_t capacidadeMáxima,const char*formato,va_list argumentosVariádicos){
    size_t em_dia_cargo=0;while(*formato){if(*formato!='%'){inserirValor(RC_dados,capacidadeMáxima,&em_dia_cargo,*formato++);continue;}formato++;
        int ladoEsquerdo=0,valor_zero=0,valorAlternativo=0;while(*formato=='-'||*formato=='0'||*formato=='#'||*formato=='+'||*formato==' '){if(*formato=='-')ladoEsquerdo=1;if(*formato=='0')valor_zero=1;if(*formato=='#')valorAlternativo=1;formato++;}
        int valorDaLargura=0,precisão_VALOR=-1;if(*formato=='*'){valorDaLargura=va_arg(argumentosVariádicos,int);formato++;}else while(*formato>='0'&&*formato<='9')valorDaLargura=valorDaLargura*10+*formato++-'0';
        if(*formato=='.'){formato++;precisão_VALOR=0;if(*formato=='*'){precisão_VALOR=va_arg(argumentosVariádicos,int);formato++;}else while(*formato>='0'&&*formato<='9')precisão_VALOR=precisão_VALOR*10+*formato++-'0';}
        int caractere_largo=0;while(*formato=='l'||*formato=='z'||*formato=='t'||*formato=='j'||*formato=='h'){if(*formato!='h')caractere_largo=1;formato++;}
        char TIPO_área=*formato?*formato++:0,armazenamento_em_buffer[80];const char*cadeia_dados=armazenamento_em_buffer;size_t item_CONT_NÚM=0;
        if(TIPO_área=='s'){cadeia_dados=va_arg(argumentosVariádicos,const char*);if(!cadeia_dados)cadeia_dados="(null)";item_CONT_NÚM=strlen(cadeia_dados);if(precisão_VALOR>=0&&item_CONT_NÚM>(size_t)precisão_VALOR)item_CONT_NÚM=precisão_VALOR;}
        else if(TIPO_área=='c'){armazenamento_em_buffer[0]=va_arg(argumentosVariádicos,int);item_CONT_NÚM=1;}
        else if(TIPO_área=='%'){armazenamento_em_buffer[0]='%';item_CONT_NÚM=1;}
        else if(TIPO_área=='d'||TIPO_área=='i'||TIPO_área=='u'||TIPO_área=='x'||TIPO_área=='X'||TIPO_área=='o'||TIPO_área=='p'){
            unsigned long long VALOR;int negativo=0;
            if(TIPO_área=='d'||TIPO_área=='i'){long long dadosTemporários=caractere_largo?va_arg(argumentosVariádicos,long long):va_arg(argumentosVariádicos,int);negativo=dadosTemporários<0;VALOR=negativo?0-(unsigned long long)dadosTemporários:dadosTemporários;}
            else VALOR=TIPO_área=='p'?(uintptr_t)va_arg(argumentosVariádicos,void*):caractere_largo?va_arg(argumentosVariádicos,unsigned long long):va_arg(argumentosVariádicos,unsigned);
            unsigned Tela_de_fundo_VALOR=TIPO_área=='x'||TIPO_área=='X'||TIPO_área=='p'?16:TIPO_área=='o'?8:10;char dígito_CONT_NÚM[64];unsigned capacidadeUsada=0;
            do{dígito_CONT_NÚM[capacidadeUsada++]="0123456789abcdef"[VALOR%Tela_de_fundo_VALOR];VALOR/=Tela_de_fundo_VALOR;}while(VALOR);
            if(negativo)armazenamento_em_buffer[item_CONT_NÚM++]='-';if(TIPO_área=='p'||(valorAlternativo&&Tela_de_fundo_VALOR==16)){armazenamento_em_buffer[item_CONT_NÚM++]='0';armazenamento_em_buffer[item_CONT_NÚM++]='x';}
            for(int preencher_VALOR=(int)capacidadeUsada;precisão_VALOR>preencher_VALOR&&item_CONT_NÚM<sizeof(armazenamento_em_buffer)-capacidadeUsada;preencher_VALOR++)armazenamento_em_buffer[item_CONT_NÚM++]='0';
            if(valor_zero&&!ladoEsquerdo&&precisão_VALOR<0)while(valorDaLargura>(int)(item_CONT_NÚM+capacidadeUsada)&&item_CONT_NÚM<sizeof(armazenamento_em_buffer)-capacidadeUsada)armazenamento_em_buffer[item_CONT_NÚM++]='0';
            while(capacidadeUsada)armazenamento_em_buffer[item_CONT_NÚM++]=dígito_CONT_NÚM[--capacidadeUsada];
        }else{armazenamento_em_buffer[0]='?';item_CONT_NÚM=1;}
        if(valorDaLargura>4096)valorDaLargura=4096;while(!ladoEsquerdo&&valorDaLargura>(int)item_CONT_NÚM){inserirValor(RC_dados,capacidadeMáxima,&em_dia_cargo,' ');valorDaLargura--;}
        for(size_t índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)inserirValor(RC_dados,capacidadeMáxima,&em_dia_cargo,cadeia_dados[índiceOrdinal]);while(ladoEsquerdo&&valorDaLargura>(int)item_CONT_NÚM){inserirValor(RC_dados,capacidadeMáxima,&em_dia_cargo,' ');valorDaLargura--;}
    }if(capacidadeMáxima)RC_dados[em_dia_cargo<capacidadeMáxima?em_dia_cargo:capacidadeMáxima-1]=0;return em_dia_cargo;
}
int snprintf(char*RC_dados,size_t capacidadeMáxima,const char*Arquivo_entrada,...){va_list primeiroValor;va_start(primeiroValor,Arquivo_entrada);int valorDevolvido=vsnprintf(RC_dados,capacidadeMáxima,Arquivo_entrada,primeiroValor);va_end(primeiroValor);return valorDevolvido;}
int sprintf(char*RC_dados,const char*Arquivo_entrada,...){va_list primeiroValor;va_start(primeiroValor,Arquivo_entrada);int valorDevolvido=vsnprintf(RC_dados,SIZE_MAX,Arquivo_entrada,primeiroValor);va_end(primeiroValor);return valorDevolvido;}
int vfprintf(FILE*fluxo_VALOR,const char*Arquivo_entrada,va_list primeiroValor){char SEGUNDO_VALOR[2048];int item_CONT_NÚM=vsnprintf(SEGUNDO_VALOR,sizeof(SEGUNDO_VALOR),Arquivo_entrada,primeiroValor);if(item_CONT_NÚM>2047)item_CONT_NÚM=2047;return fwrite(SEGUNDO_VALOR,1,item_CONT_NÚM,fluxo_VALOR)==(size_t)item_CONT_NÚM?item_CONT_NÚM:-1;}
int fprintf(FILE*fluxo_VALOR,const char*Arquivo_entrada,...){va_list primeiroValor;va_start(primeiroValor,Arquivo_entrada);int valorDevolvido=vfprintf(fluxo_VALOR,Arquivo_entrada,primeiroValor);va_end(primeiroValor);return valorDevolvido;}
int printf(const char*Arquivo_entrada,...){va_list primeiroValor;va_start(primeiroValor,Arquivo_entrada);int valorDevolvido=vfprintf(stdout,Arquivo_entrada,primeiroValor);va_end(primeiroValor);return valorDevolvido;}

extern __typeof__(C_saída) cc_output __attribute__((alias("C_saída")));
