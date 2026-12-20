#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "invocarRotina.h"
#include "libtcc.h"
#include "stdio.h"
#include <string.h>
#include <stdint.h>
extern const unsigned char *C_saída(size_t *);
extern const char *fonteDaCompilaçãoAntecipadaJava(const char *);
typedef struct { unsigned char identificador_VALOR[16];uint16_t TIPO_área,computador_TIPO;uint32_t número_de_versão;uint64_t ponto_de_entrada,app_Cabeçalho_DESLOC,cabeçalho_da_seção_DESLOC;uint32_t Configuração_BITS;uint16_t Tamanho,app_Cabeçalho_dimensionar,app_Cabeçalho_CONT_NÚM,cabeçalho_da_seção_dimensionar,cabeçalho_da_seção_CONT_NÚM,seção_nome_tabela; } Cabeçalho_VALOR;
typedef struct {uint32_t TIPO_área,Configuração_BITS;uint64_t DESLOC_VALOR,Endereço,endereçoFísico,tamanhoNoFicheiro,tamanhoEmMemória,alinhar_limite;} segmento_VALOR;
static unsigned char foto[16384];
static int publicar_entrada(const char *Nome){
    size_t item_CONT_NÚM;const unsigned char*dadosDeOrigem=C_saída(&item_CONT_NÚM);if(item_CONT_NÚM<sizeof(Cabeçalho_VALOR))return -1;
    Cabeçalho_VALOR executável_Cabeçalho;memcpy(&executável_Cabeçalho,dadosDeOrigem,sizeof(executável_Cabeçalho));
    if(executável_Cabeçalho.TIPO_área!=2||executável_Cabeçalho.computador_TIPO!=183||executável_Cabeçalho.app_Cabeçalho_dimensionar!=sizeof(segmento_VALOR)||!executável_Cabeçalho.app_Cabeçalho_CONT_NÚM||executável_Cabeçalho.app_Cabeçalho_CONT_NÚM>16||executável_Cabeçalho.app_Cabeçalho_DESLOC>item_CONT_NÚM||executável_Cabeçalho.app_Cabeçalho_CONT_NÚM*sizeof(segmento_VALOR)>item_CONT_NÚM-executável_Cabeçalho.app_Cabeçalho_DESLOC)return -1;
    executável_Cabeçalho.app_Cabeçalho_DESLOC=sizeof(executável_Cabeçalho);executável_Cabeçalho.cabeçalho_da_seção_DESLOC=executável_Cabeçalho.cabeçalho_da_seção_CONT_NÚM=executável_Cabeçalho.cabeçalho_da_seção_dimensionar=executável_Cabeçalho.seção_nome_tabela=0;memcpy(foto,&executável_Cabeçalho,sizeof(executável_Cabeçalho));
    size_t informaçãoAuxiliar=sizeof(executável_Cabeçalho)+executável_Cabeçalho.app_Cabeçalho_CONT_NÚM*sizeof(segmento_VALOR),Avançar_item=4096;unsigned char página_Lista[3072]={0};int válido_ponto_de_entrada=0;
    for(unsigned índiceOrdinal=0;índiceOrdinal<executável_Cabeçalho.app_Cabeçalho_CONT_NÚM;índiceOrdinal++){
        segmento_VALOR dados_cargo;Cabeçalho_VALOR original;memcpy(&original,dadosDeOrigem,sizeof(original));memcpy(&dados_cargo,dadosDeOrigem+original.app_Cabeçalho_DESLOC+índiceOrdinal*sizeof(dados_cargo),sizeof(dados_cargo));
        if(dados_cargo.DESLOC_VALOR>item_CONT_NÚM||dados_cargo.tamanhoNoFicheiro>item_CONT_NÚM-dados_cargo.DESLOC_VALOR||dados_cargo.tamanhoNoFicheiro>dados_cargo.tamanhoEmMemória)return -1;
        if(dados_cargo.TIPO_área==1){
            if((dados_cargo.Configuração_BITS&~7u)||!(dados_cargo.Configuração_BITS&4)||(dados_cargo.Configuração_BITS&3)==3||dados_cargo.Endereço<0x02000000||dados_cargo.Endereço>0x02c00000||dados_cargo.tamanhoEmMemória>0x02c00000-dados_cargo.Endereço)return -1;
            if((dados_cargo.Configuração_BITS&1)&&executável_Cabeçalho.ponto_de_entrada>=dados_cargo.Endereço&&executável_Cabeçalho.ponto_de_entrada-dados_cargo.Endereço<dados_cargo.tamanhoNoFicheiro&&!(executável_Cabeçalho.ponto_de_entrada&3))válido_ponto_de_entrada=1;
            size_t valorPrecedente=dados_cargo.Endereço&4095,valoresDeBytes=dados_cargo.tamanhoNoFicheiro?valorPrecedente+dados_cargo.tamanhoNoFicheiro:0;
            if(Avançar_item>sizeof(foto)||valoresDeBytes>sizeof(foto)-Avançar_item){printf("cc: ELF load data needs %u bytes; file limit is %u\n",(unsigned)(Avançar_item+valoresDeBytes),(unsigned)sizeof(foto));return -1;}
            if(valoresDeBytes)memcpy(foto+Avançar_item+valorPrecedente,dadosDeOrigem+dados_cargo.DESLOC_VALOR,dados_cargo.tamanhoNoFicheiro);
            dados_cargo.Endereço-=valorPrecedente;dados_cargo.endereçoFísico=dados_cargo.Endereço;dados_cargo.tamanhoEmMemória+=valorPrecedente;dados_cargo.tamanhoNoFicheiro=valoresDeBytes;dados_cargo.DESLOC_VALOR=Avançar_item;dados_cargo.alinhar_limite=4096;
            for(uint64_t página_VALOR=dados_cargo.Endereço;página_VALOR<dados_cargo.Endereço+dados_cargo.tamanhoEmMemória;página_VALOR+=4096){unsigned PROC_ÍNDICE=(página_VALOR-0x02000000)/4096;if(PROC_ÍNDICE>=sizeof(página_Lista)||página_Lista[PROC_ÍNDICE]){printf("cc: ELF load segments overlap or leave user memory\n");return -1;}página_Lista[PROC_ÍNDICE]=1;}
            Avançar_item+=(valoresDeBytes+4095)&~(size_t)4095;
        }else if(dados_cargo.TIPO_área==4){if(dados_cargo.tamanhoNoFicheiro>4096-informaçãoAuxiliar)return -1;memcpy(foto+informaçãoAuxiliar,dadosDeOrigem+dados_cargo.DESLOC_VALOR,dados_cargo.tamanhoNoFicheiro);dados_cargo.DESLOC_VALOR=informaçãoAuxiliar;informaçãoAuxiliar+=dados_cargo.tamanhoNoFicheiro;}
        else if(dados_cargo.TIPO_área!=0&&dados_cargo.TIPO_área!=6&&dados_cargo.TIPO_área!=0x6474e551)return -1;
        memcpy(foto+executável_Cabeçalho.app_Cabeçalho_DESLOC+índiceOrdinal*sizeof(dados_cargo),&dados_cargo,sizeof(dados_cargo));
    }
    if(!válido_ponto_de_entrada)return -1;
    intptr_t identificador_de_arquivo=invocarCódigoDoUtilizador(3,(uintptr_t)Nome,577,0600,0,0,0);if(identificador_de_arquivo<0){printf("cc: cannot create output file, error %d\n",(int)identificador_de_arquivo);return -1;}
    intptr_t jáEscrito=invocarCódigoDoUtilizador(1,identificador_de_arquivo,(uintptr_t)foto,Avançar_item,0,0,0);invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);return jáEscrito==(intptr_t)Avançar_item?0:-1;
}
int START_usuário_app(int método_MODO){
    char entrada[256],entradaSelecionada[256],saída[256]="a.elf";
    int contagemDeArgumentos=invocarCódigoDoUtilizador(15,UINTPTR_MAX,0,0,0,0,0);
    if(contagemDeArgumentos!=1&&contagemDeArgumentos!=3){printf(método_MODO?"Usage: jaot FILE.class|FILE.jar [-o FILE.elf]\n":"Usage: cc FILE.c [-o FILE.elf] (TinyCC/native ABI)\n");return 2;}
    if(invocarCódigoDoUtilizador(15,0,(uintptr_t)entrada,sizeof(entrada),0,0,0)<0)return 2;
    if(contagemDeArgumentos==1&&(!strcmp(entrada,"--version")||!strcmp(entrada,"-version"))){printf(método_MODO?"jkoros jaot 0.1: static Java subset -> native ARM64 ELF\n":"jkoros TinyCC ARM64: freestanding C, native ABI v1\n");return 0;}
    if(contagemDeArgumentos==3){invocarCódigoDoUtilizador(15,1,(uintptr_t)entradaSelecionada,sizeof(entradaSelecionada),0,0,0);if(strcmp(entradaSelecionada,"-o")||invocarCódigoDoUtilizador(15,2,(uintptr_t)saída,sizeof(saída),0,0,0)<0)return 2;}
    if(!strcmp(entrada,saída)){printf("cc: input and output must differ\n");return 2;}
    TCCState*cadeia_dados=tcc_new();if(!cadeia_dados)return 1;
    tcc_undefine_symbol(cadeia_dados,"__linux__");tcc_undefine_symbol(cadeia_dados,"__linux");tcc_undefine_symbol(cadeia_dados,"linux");
    tcc_undefine_symbol(cadeia_dados,"__unix__");tcc_undefine_symbol(cadeia_dados,"__unix");tcc_undefine_symbol(cadeia_dados,"unix");
    tcc_undefine_symbol(cadeia_dados,"__STDC_HOSTED__");tcc_define_symbol(cadeia_dados,"__STDC_HOSTED__","0");tcc_define_symbol(cadeia_dados,"__JKOROS__","1");
    tcc_set_options(cadeia_dados,"-nostdlib -nostdinc -static -Wl,-Ttext=0x02000000,-section-alignment=0x1000");
    tcc_add_include_path(cadeia_dados,"/sdk/include");
    int valorDevolvido=tcc_set_output_type(cadeia_dados,TCC_OUTPUT_EXE);
    if(!valorDevolvido){if(método_MODO){const char*dadosDeOrigem=fonteDaCompilaçãoAntecipadaJava(entrada);valorDevolvido=dadosDeOrigem?tcc_compile_string(cadeia_dados,dadosDeOrigem):-1;}else valorDevolvido=tcc_add_file(cadeia_dados,entrada);}
    if(!valorDevolvido)valorDevolvido=tcc_add_file(cadeia_dados,"/sdk/lib/start.o");
    if(!valorDevolvido)valorDevolvido=tcc_add_file(cadeia_dados,"/sdk/lib/crt.o");
    if(!valorDevolvido&&método_MODO)valorDevolvido=tcc_add_file(cadeia_dados,"/sdk/lib/aot-runtime.o");
    if(!valorDevolvido)valorDevolvido=tcc_add_file(cadeia_dados,"/sdk/lib/libposix-kor-user.a");
    if(!valorDevolvido)valorDevolvido=tcc_output_file(cadeia_dados,"/@cc-output");
    if(!valorDevolvido)valorDevolvido=publicar_entrada(saída);
    tcc_delete(cadeia_dados);
    if(valorDevolvido){printf("cc: failed; output requires native ABI and <=16384 bytes\n");return 1;}
    printf(método_MODO?"AOT compiled native ARM64 ELF: %s\n":"Compiled native ARM64 ELF: %s\n",saída);return 0;
}
