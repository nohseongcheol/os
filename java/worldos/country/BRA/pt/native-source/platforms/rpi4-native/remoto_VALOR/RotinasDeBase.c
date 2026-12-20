/* kernel_VALOR 전용 할당기와 senha_VALOR 난수 공급. espaço_do_utilizador ELF의 libc와 별개이다. */
#include "criptografia_Suporte.h"
#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t milissegundosDaPlaca(void);
typedef struct Memória_bloco { size_t duração_VALOR; struct Memória_bloco *Avançar_item; int uso_VALOR; } Memória_bloco;
static unsigned char Memória_Arena[2*1024*1024] __attribute__((aligned(16)));
static Memória_bloco *primeiroFragmento;
void *alocar_remoto(size_t duração_VALOR) {
    if (!duração_VALOR || duração_VALOR>sizeof(Memória_Arena)-64) return 0;
    duração_VALOR=(duração_VALOR+15)&~(size_t)15;
    if(!primeiroFragmento){primeiroFragmento=(void*)Memória_Arena;primeiroFragmento->duração_VALOR=sizeof(Memória_Arena)-32;}
    for(Memória_bloco *fragmento_VALOR=primeiroFragmento;fragmento_VALOR;fragmento_VALOR=fragmento_VALOR->Avançar_item)if(!fragmento_VALOR->uso_VALOR&&fragmento_VALOR->duração_VALOR>=duração_VALOR){
        if(fragmento_VALOR->duração_VALOR>=duração_VALOR+64){Memória_bloco *novoFragmento=(void*)((char*)fragmento_VALOR+32+duração_VALOR);
            novoFragmento->duração_VALOR=fragmento_VALOR->duração_VALOR-duração_VALOR-32;novoFragmento->Avançar_item=fragmento_VALOR->Avançar_item;novoFragmento->uso_VALOR=0;fragmento_VALOR->Avançar_item=novoFragmento;fragmento_VALOR->duração_VALOR=duração_VALOR;}
        fragmento_VALOR->uso_VALOR=1;return(char*)fragmento_VALOR+32;
    }return 0;
}
void lançar_remoto(void *Endereço) {
    if(!Endereço)return;Memória_bloco *fragmento_VALOR=(void*)((char*)Endereço-32);
    volatile unsigned char *valorApagado=Endereço;for(size_t índiceOrdinal=0;índiceOrdinal<fragmento_VALOR->duração_VALOR;índiceOrdinal++)valorApagado[índiceOrdinal]=0;
    fragmento_VALOR->uso_VALOR=0;
    for(fragmento_VALOR=primeiroFragmento;fragmento_VALOR&&fragmento_VALOR->Avançar_item;){if(!fragmento_VALOR->uso_VALOR&&!fragmento_VALOR->Avançar_item->uso_VALOR){fragmento_VALOR->duração_VALOR+=32+fragmento_VALOR->Avançar_item->duração_VALOR;fragmento_VALOR->Avançar_item=fragmento_VALOR->Avançar_item->Avançar_item;}else fragmento_VALOR=fragmento_VALOR->Avançar_item;}
}
void *realocarNaMáquinaRemota(void *Endereço,size_t duração_VALOR){
    if(!Endereço)return alocar_remoto(duração_VALOR);if(!duração_VALOR){lançar_remoto(Endereço);return 0;}
    Memória_bloco *fragmento_VALOR=(void*)((char*)Endereço-32);void *novoEndereço=alocar_remoto(duração_VALOR);
    if(novoEndereço){memcpy(novoEndereço,Endereço,duração_VALOR<fragmento_VALOR->duração_VALOR?duração_VALOR:fragmento_VALOR->duração_VALOR);lançar_remoto(Endereço);}return novoEndereço;
}
int strcmp(const char *primeiroOperando,const char *SEGUNDO_operando){while(*primeiroOperando&&*primeiroOperando==*SEGUNDO_operando){primeiroOperando++;SEGUNDO_operando++;}return(unsigned char)*primeiroOperando-(unsigned char)*SEGUNDO_operando;}
char *strchr(const char *Word_SMS,int caractere_VALOR){for(;;Word_SMS++){if(*Word_SMS==(char)caractere_VALOR)return(char*)Word_SMS;if(!*Word_SMS)return 0;}}
char *strstr(const char *Word_SMS,const char *valorEncontrado){size_t duração_VALOR=strlen(valorEncontrado);for(;*Word_SMS;Word_SMS++)if(!strncmp(Word_SMS,valorEncontrado,duração_VALOR))return(char*)Word_SMS;return duração_VALOR?0:(char*)Word_SMS;}
char *strncpy(char *destino_VALOR,const char *original,size_t duração_VALOR){size_t índiceOrdinal=0;for(;índiceOrdinal<duração_VALOR&&original[índiceOrdinal];índiceOrdinal++)destino_VALOR[índiceOrdinal]=original[índiceOrdinal];for(;índiceOrdinal<duração_VALOR;índiceOrdinal++)destino_VALOR[índiceOrdinal]=0;return destino_VALOR;}
char *strncat(char *destino_VALOR,const char *original,size_t duração_VALOR){char *extremidadeFinal=destino_VALOR+strlen(destino_VALOR);while(duração_VALOR--&&*original)*extremidadeFinal++=*original++;*extremidadeFinal=0;return destino_VALOR;}
int strncasecmp(const char *primeiroOperando,const char *SEGUNDO_operando,size_t duração_VALOR){while(duração_VALOR--){unsigned primeiroCaractere=*primeiroOperando++,SEGUNDO_caractere=*SEGUNDO_operando++;if(primeiroCaractere>='A'&&primeiroCaractere<='Z')primeiroCaractere+=32;if(SEGUNDO_caractere>='A'&&SEGUNDO_caractere<='Z')SEGUNDO_caractere+=32;if(primeiroCaractere!=SEGUNDO_caractere)return(int)primeiroCaractere-(int)SEGUNDO_caractere;if(!primeiroCaractere)break;}return 0;}
int strcasecmp(const char *primeiroOperando,const char *SEGUNDO_operando){return strncasecmp(primeiroOperando,SEGUNDO_operando,(size_t)-1);}
char *strtok_r(char *Word_SMS,const char *delimitador_VALOR,char **Avançar_item){if(!Word_SMS)Word_SMS=*Avançar_item;while(*Word_SMS&&strchr(delimitador_VALOR,*Word_SMS))Word_SMS++;if(!*Word_SMS){*Avançar_item=Word_SMS;return 0;}char *elementoInicial=Word_SMS;while(*Word_SMS&&!strchr(delimitador_VALOR,*Word_SMS))Word_SMS++;if(*Word_SMS)*Word_SMS++=0;*Avançar_item=Word_SMS;return elementoInicial;}
unsigned long strtoul(const char *Word_SMS, char **extremidadeFinal, int BASE_VALOR) {
    const char *códigoFonte=Word_SMS;unsigned long VALOR=0;int negativo_VALOR=0,estouro_VALOR=0;
    while(*Word_SMS==' '||(*Word_SMS>=9&&*Word_SMS<=13))Word_SMS++;
    if(*Word_SMS=='-'||*Word_SMS=='+')negativo_VALOR=*Word_SMS++=='-';
    if((BASE_VALOR==0||BASE_VALOR==16)&&Word_SMS[0]=='0'&&(Word_SMS[1]=='x'||Word_SMS[1]=='X')&&
       ((Word_SMS[2]>='0'&&Word_SMS[2]<='9')||(Word_SMS[2]>='a'&&Word_SMS[2]<='f')||(Word_SMS[2]>='A'&&Word_SMS[2]<='F'))) {BASE_VALOR=16;Word_SMS+=2;}
    if(!BASE_VALOR)BASE_VALOR=*Word_SMS=='0'?8:10;
    if(BASE_VALOR<2||BASE_VALOR>36){if(extremidadeFinal)*extremidadeFinal=(char*)códigoFonte;return 0;}
    const char *elementoInicial=Word_SMS;
    for(;;Word_SMS++) {
        unsigned caractere_VALOR=(unsigned char)*Word_SMS;
        unsigned número=caractere_VALOR>='0'&&caractere_VALOR<='9'?caractere_VALOR-'0':caractere_VALOR>='a'&&caractere_VALOR<='z'?caractere_VALOR-'a'+10:caractere_VALOR>='A'&&caractere_VALOR<='Z'?caractere_VALOR-'A'+10:36;
        if(número>=(unsigned)BASE_VALOR)break;
        if(VALOR>(~0ul-número)/(unsigned)BASE_VALOR)estouro_VALOR=1;
        if(!estouro_VALOR)VALOR=VALOR*(unsigned)BASE_VALOR+número;
    }
    if(extremidadeFinal)*extremidadeFinal=(char*)(Word_SMS==elementoInicial?códigoFonte:Word_SMS);
    return estouro_VALOR?~0ul:negativo_VALOR?0ul-VALOR:VALOR;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char sementeSimulada[32];
static int semente_Estado;
void remoto_resumo(const void *dados, size_t duração_VALOR, unsigned char resultado[32]) {
    br_sha256_context contexto_VALOR;
    br_sha256_init(&contexto_VALOR); br_sha256_update(&contexto_VALOR, dados, duração_VALOR); br_sha256_out(&contexto_VALOR, resultado);
    memset(&contexto_VALOR, 0, sizeof(contexto_VALOR));
}
#define registrosDeAleatoriedade(posição) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(posição)))
int remoto_aleatório(unsigned char *destino_VALOR,unsigned duração_VALOR){
    if(!semente_Estado){volatile unsigned char *dados=(void*)0x01ff0000ul;const char *favorito_VALOR="JKRENRG1";unsigned valorDaDiferença=0;
        for(unsigned índiceOrdinal=0;índiceOrdinal<8;índiceOrdinal++)valorDaDiferença|=dados[índiceOrdinal]^(unsigned char)favorito_VALOR[índiceOrdinal];
        if(!valorDaDiferença){for(unsigned índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)sementeSimulada[índiceOrdinal]=dados[8+índiceOrdinal];for(unsigned índiceOrdinal=0;índiceOrdinal<40;índiceOrdinal++)dados[índiceOrdinal]=0;semente_Estado=2;}
        else {semente_Estado=1;registrosDeAleatoriedade(0)=(registrosDeAleatoriedade(0)&~0x1fffu)|1;}
    }
    if(semente_Estado==2){while(duração_VALOR){unsigned char Avançar_item[32],entrada_VALOR[33];memcpy(entrada_VALOR,sementeSimulada,32);entrada_VALOR[32]=0;remoto_resumo(entrada_VALOR,33,Avançar_item);
        entrada_VALOR[32]=1;remoto_resumo(entrada_VALOR,33,sementeSimulada);memset(entrada_VALOR,0,33);
        unsigned número=duração_VALOR<32?duração_VALOR:32;memcpy(destino_VALOR,Avançar_item,número);memset(Avançar_item,0,32);destino_VALOR+=número;duração_VALOR-=número;}return 0;}
    uintptr_t valorLimite=milissegundosDaPlaca()+1000;
    while(duração_VALOR){if((registrosDeAleatoriedade(0x18)&0x80000020u)||milissegundosDaPlaca()>valorLimite)return -1;
        if(!(registrosDeAleatoriedade(0x24)&255))continue;uint32_t VALOR=registrosDeAleatoriedade(0x20);
        for(unsigned índiceOrdinal=0;índiceOrdinal<4&&duração_VALOR;índiceOrdinal++,duração_VALOR--){*destino_VALOR++=VALOR&255;VALOR>>=8;}}
    return 0;
}
