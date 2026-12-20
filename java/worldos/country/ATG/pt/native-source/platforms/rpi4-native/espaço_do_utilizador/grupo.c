#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "invocarRotina.h"
#include "grupo.h"
#include "uzlib.h"
static unsigned char arquivo[16384], foiDesempacotado[16385];
static unsigned Tamanho, centroDaLista, listaDeEntradas;
static char entrada_aula[256];
static unsigned lerDoisBytes(unsigned em_dia_cargo) { return arquivo[em_dia_cargo] | arquivo[em_dia_cargo+1] << 8; }
static uint32_t lerQuatroBytes(unsigned em_dia_cargo) { return lerDoisBytes(em_dia_cargo) | (uint32_t)lerDoisBytes(em_dia_cargo+2) << 16; }
static int recortar(unsigned em_dia_cargo, unsigned item_CONT_NÚM, unsigned limiteDeCapacidade) { return em_dia_cargo <= limiteDeCapacidade && item_CONT_NÚM <= limiteDeCapacidade-em_dia_cargo; }
static size_t duração_VALOR(const char *cadeia_dados) { size_t item_CONT_NÚM=0; while(cadeia_dados[item_CONT_NÚM]) item_CONT_NÚM++; return item_CONT_NÚM; }
static int textoDeIgualdade(const unsigned char *primeiroValor, const unsigned char *SEGUNDO_VALOR, unsigned item_CONT_NÚM) { for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)if(primeiroValor[índiceOrdinal]!=SEGUNDO_VALOR[índiceOrdinal])return 0;return 1; }
static int Arquivo_encerrar(void *semUtilização) { (void)semUtilização; return -1; }
static int atributo_dados(const char *linha_de_entrada,unsigned capacidadeUsada,int *existePontoDeEntrada) {
    if(capacidadeUsada>=12 && textoDeIgualdade((const unsigned char*)linha_de_entrada,(const unsigned char*)"Class-Path: ",12))return -95;
    if(capacidadeUsada>=12 && textoDeIgualdade((const unsigned char*)linha_de_entrada,(const unsigned char*)"Main-Class: ",12)) {
        unsigned VALOR=capacidadeUsada-12;if(*existePontoDeEntrada||!VALOR||VALOR>=sizeof(entrada_aula))return -8;
        for(unsigned índiceOrdinal=0;índiceOrdinal<VALOR;índiceOrdinal++){unsigned char ponto_de_código=linha_de_entrada[12+índiceOrdinal];if(ponto_de_código<=32||ponto_de_código=='/'||ponto_de_código=='\\')return -8;entrada_aula[índiceOrdinal]=ponto_de_código;}
        entrada_aula[VALOR]=0;*existePontoDeEntrada=1;
    }
    return 0;
}
static int membro(unsigned em_dia_cargo, unsigned char *RC_dados, unsigned capacidadeMáxima) {
    unsigned método_entrada=lerDoisBytes(em_dia_cargo+10), Configuração_BITS=lerDoisBytes(em_dia_cargo+8), foiComprimido=lerQuatroBytes(em_dia_cargo+20), lançar_dimensionar=lerQuatroBytes(em_dia_cargo+24), local=lerQuatroBytes(em_dia_cargo+42);
    unsigned Nome=lerDoisBytes(em_dia_cargo+28);
    if(lançar_dimensionar>capacidadeMáxima || lançar_dimensionar>16384 || (método_entrada!=0 && método_entrada!=8) || (Configuração_BITS&~0x80e))return -8;
    if(!recortar(local,30,centroDaLista) || lerQuatroBytes(local)!=0x04034b50 || lerDoisBytes(local+8)!=método_entrada || lerDoisBytes(local+6)!=Configuração_BITS || lerDoisBytes(local+26)!=Nome)return -8;
    unsigned START_DESLOC=local+30, regiãoAdicional=lerDoisBytes(local+28);
    if(!recortar(START_DESLOC,Nome,centroDaLista) || !textoDeIgualdade(arquivo+START_DESLOC,arquivo+em_dia_cargo+46,Nome))return -8;
    START_DESLOC+=Nome;if(!recortar(START_DESLOC,regiãoAdicional,centroDaLista))return -8;START_DESLOC+=regiãoAdicional;
    if(!recortar(START_DESLOC,foiComprimido,centroDaLista))return -8;
    if(!(Configuração_BITS&8) && (lerQuatroBytes(local+14)!=lerQuatroBytes(em_dia_cargo+16) || lerQuatroBytes(local+18)!=foiComprimido || lerQuatroBytes(local+22)!=lançar_dimensionar))return -8;
    if(método_entrada==0) { if(foiComprimido!=lançar_dimensionar)return -8; for(unsigned índiceOrdinal=0;índiceOrdinal<lançar_dimensionar;índiceOrdinal++)RC_dados[índiceOrdinal]=arquivo[START_DESLOC+índiceOrdinal]; }
    else {
        uzlib_uncomp_t destino_dados={0};uzlib_uncompress_init(&destino_dados,0,0);
        destino_dados.source=arquivo+START_DESLOC;destino_dados.source_limit=destino_dados.source+foiComprimido;destino_dados.source_read_cb=Arquivo_encerrar;
        /* One extra output byte lets inflate consume/check the end marker. */
        destino_dados.dest_start=destino_dados.dest=foiDesempacotado;destino_dados.dest_limit=foiDesempacotado+lançar_dimensionar+1;
        int valorDevolvido=uzlib_uncompress(&destino_dados);
        if(valorDevolvido!=UZLIB_DONE || destino_dados.eof || destino_dados.dest!=foiDesempacotado+lançar_dimensionar || destino_dados.source!=destino_dados.source_limit)return -8;
        for(unsigned índiceOrdinal=0;índiceOrdinal<lançar_dimensionar;índiceOrdinal++)RC_dados[índiceOrdinal]=foiDesempacotado[índiceOrdinal];
    }
    if((uzlib_crc32(RC_dados,lançar_dimensionar,0xffffffffu)^0xffffffffu)!=lerQuatroBytes(em_dia_cargo+16))return -8;
    return lançar_dimensionar;
}
int lerPacoteJar(const char *Nome, unsigned char *RC_dados, unsigned buffer_capacidade) {
    if(!listaDeEntradas)return -2;unsigned item_CONT_NÚM=duração_VALOR(Nome),em_dia_cargo=centroDaLista;
    for(unsigned índiceOrdinal=0;índiceOrdinal<listaDeEntradas;índiceOrdinal++) {
        unsigned comprimentoDoNome=lerDoisBytes(em_dia_cargo+28);
        if(comprimentoDoNome==item_CONT_NÚM && textoDeIgualdade(arquivo+em_dia_cargo+46,(const unsigned char*)Nome,item_CONT_NÚM))return membro(em_dia_cargo,RC_dados,buffer_capacidade);
        em_dia_cargo+=46+comprimentoDoNome+lerDoisBytes(em_dia_cargo+30)+lerDoisBytes(em_dia_cargo+32);
    }
    return -2;
}
const char *classePrincipalDoPacote(void) { return entrada_aula; }
int abrirPacoteJar(const char *Arquivo_entrada_nome) {
    listaDeEntradas=0;entrada_aula[0]=0;
    intptr_t identificador_de_arquivo=invocarCódigoDoUtilizador(3,(uintptr_t)Arquivo_entrada_nome,0,0,0,0,0);if(identificador_de_arquivo<0)return identificador_de_arquivo;
    intptr_t item_CONT_NÚM=invocarCódigoDoUtilizador(9,identificador_de_arquivo,0,0,0,0,0);
    if(item_CONT_NÚM<22 || item_CONT_NÚM>(intptr_t)sizeof(arquivo)) { invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);return -8; }
    intptr_t RECEBER_CONT_NÚM=invocarCódigoDoUtilizador(2,identificador_de_arquivo,(uintptr_t)arquivo,item_CONT_NÚM,0,0,0);invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);
    if(RECEBER_CONT_NÚM!=item_CONT_NÚM)return -5;Tamanho=item_CONT_NÚM;
    unsigned encerrar_DESLOC=Tamanho-22;
    for(;;) { if(lerQuatroBytes(encerrar_DESLOC)==0x06054b50 && encerrar_DESLOC+22+lerDoisBytes(encerrar_DESLOC+20)==Tamanho)break; if(!encerrar_DESLOC)return -8;encerrar_DESLOC--; }
    unsigned entrada_CONT_NÚM_8f7753a1=lerDoisBytes(encerrar_DESLOC+10);centroDaLista=lerQuatroBytes(encerrar_DESLOC+16);
    if(lerDoisBytes(encerrar_DESLOC+4)||lerDoisBytes(encerrar_DESLOC+6)||lerDoisBytes(encerrar_DESLOC+8)!=entrada_CONT_NÚM_8f7753a1||!entrada_CONT_NÚM_8f7753a1||entrada_CONT_NÚM_8f7753a1>256||!recortar(centroDaLista,lerQuatroBytes(encerrar_DESLOC+12),encerrar_DESLOC)||centroDaLista+lerQuatroBytes(encerrar_DESLOC+12)!=encerrar_DESLOC)return -8;
    unsigned em_dia_cargo=centroDaLista;
    for(unsigned índiceOrdinal=0;índiceOrdinal<entrada_CONT_NÚM_8f7753a1;índiceOrdinal++) {
        if(!recortar(em_dia_cargo,46,encerrar_DESLOC)||lerQuatroBytes(em_dia_cargo)!=0x02014b50||lerDoisBytes(em_dia_cargo+34))return -8;
        unsigned comprimentoDoNome=lerDoisBytes(em_dia_cargo+28),Avançar_item=46+comprimentoDoNome+lerDoisBytes(em_dia_cargo+30)+lerDoisBytes(em_dia_cargo+32);
        if(!comprimentoDoNome||comprimentoDoNome>511||!recortar(em_dia_cargo,Avançar_item,encerrar_DESLOC)||lerQuatroBytes(em_dia_cargo+24)>16384)return -8;
        for(unsigned ordinalInterno=0;ordinalInterno<comprimentoDoNome;ordinalInterno++)if(!arquivo[em_dia_cargo+46+ordinalInterno])return -8;
        unsigned Outros_entrada=centroDaLista;
        for(unsigned ordinalInterno=0;ordinalInterno<índiceOrdinal;ordinalInterno++){unsigned duração_dados=lerDoisBytes(Outros_entrada+28);if(duração_dados==comprimentoDoNome&&textoDeIgualdade(arquivo+Outros_entrada+46,arquivo+em_dia_cargo+46,duração_dados))return -8;Outros_entrada+=46+duração_dados+lerDoisBytes(Outros_entrada+30)+lerDoisBytes(Outros_entrada+32);}
        em_dia_cargo+=Avançar_item;
    }
    if(em_dia_cargo!=encerrar_DESLOC)return -8;listaDeEntradas=entrada_CONT_NÚM_8f7753a1;
    unsigned char grupo_manifesto[4096];int Grupo_dimensionar=lerPacoteJar("META-INF/MANIFEST.MF",grupo_manifesto,sizeof(grupo_manifesto)-1);if(Grupo_dimensionar<0){listaDeEntradas=0;return -8;}
    grupo_manifesto[Grupo_dimensionar]=0;
    char tamanhoLógico[512];unsigned capacidadeUsada=0,ÍNDICE_VALOR=0;int existePontoDeEntrada=0;
    while(ÍNDICE_VALOR<(unsigned)Grupo_dimensionar) {
        unsigned iniciar=ÍNDICE_VALOR;while(ÍNDICE_VALOR<(unsigned)Grupo_dimensionar && grupo_manifesto[ÍNDICE_VALOR]!='\n')ÍNDICE_VALOR++;
        unsigned duração_dados=ÍNDICE_VALOR-iniciar;if(ÍNDICE_VALOR<(unsigned)Grupo_dimensionar)ÍNDICE_VALOR++;if(duração_dados && grupo_manifesto[iniciar+duração_dados-1]=='\r')duração_dados--;
        if(capacidadeUsada && duração_dados && grupo_manifesto[iniciar]==' ') {iniciar++;duração_dados--;}
        else {
            int resultado=atributo_dados(tamanhoLógico,capacidadeUsada,&existePontoDeEntrada);if(resultado)return resultado;
            capacidadeUsada=0;if(!duração_dados)break;
        }
        if(duração_dados>sizeof(tamanhoLógico)-capacidadeUsada)return -8;
        for(unsigned índiceOrdinal=0;índiceOrdinal<duração_dados;índiceOrdinal++)tamanhoLógico[capacidadeUsada++]=grupo_manifesto[iniciar+índiceOrdinal];
    }
    /* The last attribute may be followed by only one newline. */
    int resultado=atributo_dados(tamanhoLógico,capacidadeUsada,&existePontoDeEntrada);if(resultado)return resultado;
    return existePontoDeEntrada?0:-8;
}

extern __typeof__(abrirPacoteJar) jar_open __attribute__((alias("abrirPacoteJar")));
extern __typeof__(lerPacoteJar) jar_read __attribute__((alias("lerPacoteJar")));
extern __typeof__(classePrincipalDoPacote) jar_main __attribute__((alias("classePrincipalDoPacote")));
