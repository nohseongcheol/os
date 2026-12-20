#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Static Java 8 bytecode -> C -> TinyCC ARM64 code, entirely inside EL0.
 * This is not a complete JVM. Unsupported instructions/APIs stop compilation.
 */
#include "invocarRotina.h"
#include "grupo.h"
#include "stdio.h"
#include <stdarg.h>
#include <string.h>
#include <stdint.h>
static unsigned char dados[16384];static unsigned duração_VALOR,em_dia_cargo;static int TI_inválido;
static unsigned Rótulos_Lista[512],primeiroValor[512],SEGUNDO_VALOR[512],constante_pool,em_dia_aula;
static char texto[65536];static unsigned Tamanho_do_texto;
typedef struct {unsigned Configuração_BITS,Nome,descritor_dados,instrução_SEQUÊNCIA,Tamanho,variáveisLocais,memória_de_pilha;} método_entrada;
static método_entrada métodosDeclarados[64];static unsigned númeroDeMétodosDeclarados;
static unsigned nome_de_campo[64],Campo_descritor[64],Campo_constante[64],númeroDeCamposDeclarados;
static unsigned PEGAR_VALOR(unsigned item_CONT_NÚM){if(em_dia_cargo>duração_VALOR||item_CONT_NÚM>duração_VALOR-em_dia_cargo){TI_inválido=1;return 0;}unsigned dados_cargo=em_dia_cargo;em_dia_cargo+=item_CONT_NÚM;return dados_cargo;}
static unsigned byte_dados(void){unsigned dados_cargo=PEGAR_VALOR(1);return TI_inválido?0:dados[dados_cargo];}
static unsigned metadeDoValor(void){unsigned coordenada_X=byte_dados();return coordenada_X<<8|byte_dados();}
static uint32_t estáCheio(void){uint32_t coordenada_X=metadeDoValor();return coordenada_X<<16|metadeDoValor();}
static int correspondeÀConstanteUTF8(unsigned índiceOrdinal,const char*cadeia_dados){return índiceOrdinal>0&&índiceOrdinal<constante_pool&&Rótulos_Lista[índiceOrdinal]==1&&strlen(cadeia_dados)==SEGUNDO_VALOR[índiceOrdinal]&&!memcmp(dados+primeiroValor[índiceOrdinal],cadeia_dados,SEGUNDO_VALOR[índiceOrdinal]);}
static int textoDeIgualdade(unsigned coordenada_X,unsigned Y_coordenada){return coordenada_X>0&&coordenada_X<constante_pool&&Y_coordenada>0&&Y_coordenada<constante_pool&&Rótulos_Lista[coordenada_X]==1&&Rótulos_Lista[Y_coordenada]==1&&SEGUNDO_VALOR[coordenada_X]==SEGUNDO_VALOR[Y_coordenada]&&!memcmp(dados+primeiroValor[coordenada_X],dados+primeiroValor[Y_coordenada],SEGUNDO_VALOR[coordenada_X]);}
static void emitirValor(const char*Arquivo_entrada,...){if(TI_inválido)return;va_list argumento_MATRIZ;va_start(argumento_MATRIZ,Arquivo_entrada);int item_CONT_NÚM=vsnprintf(texto+Tamanho_do_texto,sizeof(texto)-Tamanho_do_texto,Arquivo_entrada,argumento_MATRIZ);va_end(argumento_MATRIZ);if(item_CONT_NÚM<0||(unsigned)item_CONT_NÚM>=sizeof(texto)-Tamanho_do_texto){TI_inválido=1;return;}Tamanho_do_texto+=item_CONT_NÚM;}
static int descritor_entrada(unsigned identificador_VALOR,int*resultado){
    if(identificador_VALOR<1||identificador_VALOR>=constante_pool||Rótulos_Lista[identificador_VALOR]!=1)return -1;unsigned dados_cargo=primeiroValor[identificador_VALOR],encerrar_DESLOC=dados_cargo+SEGUNDO_VALOR[identificador_VALOR];if(dados_cargo>=encerrar_DESLOC||dados[dados_cargo++]!='(')return -1;int entrada_CONT_NÚM_8f7753a1=0;
    while(dados_cargo<encerrar_DESLOC&&dados[dados_cargo]!=')'){
        unsigned ponto_de_código=dados[dados_cargo++];while(ponto_de_código=='['&&dados_cargo<encerrar_DESLOC)ponto_de_código=dados[dados_cargo++];
        if(ponto_de_código=='L'){while(dados_cargo<encerrar_DESLOC&&dados[dados_cargo]!=';')dados_cargo++;if(dados_cargo==encerrar_DESLOC)return -1;dados_cargo++;}
        else if(ponto_de_código!='I'&&ponto_de_código!='Z'&&ponto_de_código!='B'&&ponto_de_código!='C'&&ponto_de_código!='S')return -1;
        if(++entrada_CONT_NÚM_8f7753a1>16)return -1;
    }
    if(dados_cargo+1>=encerrar_DESLOC||dados[dados_cargo++]!=')')return -1;*resultado=dados[dados_cargo]=='V'?0:1;
    if(dados[dados_cargo]=='J'||dados[dados_cargo]=='D'||dados[dados_cargo]=='F')return -1;return entrada_CONT_NÚM_8f7753a1;
}
static void características(void){unsigned item_CONT_NÚM=metadeDoValor();for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM&&!TI_inválido;índiceOrdinal++){metadeDoValor();unsigned Tamanho=estáCheio();PEGAR_VALOR(Tamanho);}}
static int analisar_entrada(void){
    if(estáCheio()!=0xcafebabe)return -1;unsigned versão_secundária=metadeDoValor(),número_de_versão=metadeDoValor();if(versão_secundária||número_de_versão<45||número_de_versão>52)return -1;
    constante_pool=metadeDoValor();if(constante_pool<1||constante_pool>512)return -1;
    for(unsigned índiceOrdinal=1;índiceOrdinal<constante_pool&&!TI_inválido;índiceOrdinal++){
        Rótulos_Lista[índiceOrdinal]=byte_dados();switch(Rótulos_Lista[índiceOrdinal]){
        case 1:SEGUNDO_VALOR[índiceOrdinal]=metadeDoValor();primeiroValor[índiceOrdinal]=PEGAR_VALOR(SEGUNDO_VALOR[índiceOrdinal]);break;case 3:case 4:primeiroValor[índiceOrdinal]=estáCheio();break;
        case 5:case 6:PEGAR_VALOR(8);if(++índiceOrdinal>=constante_pool)return -1;break;
        case 7:case 8:case 16:primeiroValor[índiceOrdinal]=metadeDoValor();break;
        case 9:case 10:case 11:case 12:case 18:primeiroValor[índiceOrdinal]=metadeDoValor();SEGUNDO_VALOR[índiceOrdinal]=metadeDoValor();break;
        case 15:primeiroValor[índiceOrdinal]=byte_dados();SEGUNDO_VALOR[índiceOrdinal]=metadeDoValor();break;default:return -1;
        }
    }
    metadeDoValor();em_dia_aula=metadeDoValor();metadeDoValor();if(em_dia_aula<1||em_dia_aula>=constante_pool||Rótulos_Lista[em_dia_aula]!=7||primeiroValor[em_dia_aula]<1||primeiroValor[em_dia_aula]>=constante_pool||Rótulos_Lista[primeiroValor[em_dia_aula]]!=1)return -1;unsigned interfacesImplementadas=metadeDoValor();PEGAR_VALOR(interfacesImplementadas*2);
    númeroDeCamposDeclarados=metadeDoValor();if(númeroDeCamposDeclarados>64)return -1;
    for(unsigned índiceOrdinal=0;índiceOrdinal<númeroDeCamposDeclarados&&!TI_inválido;índiceOrdinal++){
        unsigned Configuração_BITS=metadeDoValor();nome_de_campo[índiceOrdinal]=metadeDoValor();Campo_descritor[índiceOrdinal]=metadeDoValor();
        if(!(Configuração_BITS&8))return -1;
        unsigned entrada_CONT_NÚM_8f7753a1=metadeDoValor();for(unsigned ordinalInterno=0;ordinalInterno<entrada_CONT_NÚM_8f7753a1&&!TI_inválido;ordinalInterno++){
            unsigned Nome=metadeDoValor(),Tamanho=estáCheio();
            if(correspondeÀConstanteUTF8(Nome,"ConstantValue")){if(Tamanho!=2)return -1;Campo_constante[índiceOrdinal]=metadeDoValor();}
            else PEGAR_VALOR(Tamanho);
        }
    }
    númeroDeMétodosDeclarados=metadeDoValor();if(númeroDeMétodosDeclarados>64)return -1;
    for(unsigned índiceOrdinal=0;índiceOrdinal<númeroDeMétodosDeclarados&&!TI_inválido;índiceOrdinal++){
        método_entrada*Grupo_dimensionar=métodosDeclarados+índiceOrdinal;Grupo_dimensionar->Configuração_BITS=metadeDoValor();Grupo_dimensionar->Nome=metadeDoValor();Grupo_dimensionar->descritor_dados=metadeDoValor();unsigned entrada_CONT_NÚM_8f7753a1=metadeDoValor();
        for(unsigned ordinalInterno=0;ordinalInterno<entrada_CONT_NÚM_8f7753a1&&!TI_inválido;ordinalInterno++){
            unsigned Nome=metadeDoValor(),Tamanho=estáCheio(),iniciar=em_dia_cargo;
            if(Tamanho>duração_VALOR-em_dia_cargo)return -1;
            if(correspondeÀConstanteUTF8(Nome,"Code")){
                Grupo_dimensionar->memória_de_pilha=metadeDoValor();Grupo_dimensionar->variáveisLocais=metadeDoValor();Grupo_dimensionar->Tamanho=estáCheio();Grupo_dimensionar->instrução_SEQUÊNCIA=PEGAR_VALOR(Grupo_dimensionar->Tamanho);
                if(Grupo_dimensionar->memória_de_pilha>128||Grupo_dimensionar->variáveisLocais>128||Grupo_dimensionar->Tamanho>8192||metadeDoValor())return -1;características();
            }else PEGAR_VALOR(Tamanho);
            if(em_dia_cargo!=iniciar+Tamanho)return -1;
        }
        if(!correspondeÀConstanteUTF8(Grupo_dimensionar->Nome,"<init>")&&(!(Grupo_dimensionar->Configuração_BITS&8)||(Grupo_dimensionar->Configuração_BITS&(0x100|0x20))||!Grupo_dimensionar->Tamanho))return -1;
    }
    características();return TI_inválido||em_dia_cargo!=duração_VALOR?-1:0;
}
static void constante_VALOR(unsigned identificador_VALOR){
    if(!identificador_VALOR||identificador_VALOR>=constante_pool){TI_inválido=1;return;}
    if(Rótulos_Lista[identificador_VALOR]==3)emitirValor("P(%uU);",primeiroValor[identificador_VALOR]);
    else if(Rótulos_Lista[identificador_VALOR]==8)emitirValor("P((W)k%u);",identificador_VALOR);else TI_inválido=1;
}
static void invocarRotina(unsigned identificador_VALOR,int virtual_Ligar){
    if(identificador_VALOR<1||identificador_VALOR>=constante_pool||(Rótulos_Lista[identificador_VALOR]!=10&&Rótulos_Lista[identificador_VALOR]!=11)||primeiroValor[identificador_VALOR]<1||primeiroValor[identificador_VALOR]>=constante_pool||Rótulos_Lista[primeiroValor[identificador_VALOR]]!=7||SEGUNDO_VALOR[identificador_VALOR]<1||SEGUNDO_VALOR[identificador_VALOR]>=constante_pool||Rótulos_Lista[SEGUNDO_VALOR[identificador_VALOR]]!=12){TI_inválido=1;return;}
    unsigned proprietário_objeto=primeiroValor[primeiroValor[identificador_VALOR]],Nome=primeiroValor[SEGUNDO_VALOR[identificador_VALOR]],descritor_dados=SEGUNDO_VALOR[SEGUNDO_VALOR[identificador_VALOR]];int resultado=0,item_CONT_NÚM=descritor_entrada(descritor_dados,&resultado);if(item_CONT_NÚM<0){TI_inválido=1;return;}
    for(int índiceOrdinal=item_CONT_NÚM;índiceOrdinal>0;índiceOrdinal--)emitirValor("x[%d]=Q();",índiceOrdinal-1);if(virtual_Ligar)emitirValor("Q();");
    if(!virtual_Ligar&&textoDeIgualdade(proprietário_objeto,primeiroValor[em_dia_aula])){
        unsigned Grupo_dimensionar=0;for(;Grupo_dimensionar<númeroDeMétodosDeclarados;Grupo_dimensionar++)if(textoDeIgualdade(Nome,métodosDeclarados[Grupo_dimensionar].Nome)&&textoDeIgualdade(descritor_dados,métodosDeclarados[Grupo_dimensionar].descritor_dados))break;
        if(Grupo_dimensionar==númeroDeMétodosDeclarados||!(métodosDeclarados[Grupo_dimensionar].Configuração_BITS&8)){TI_inválido=1;return;}
        if(resultado)emitirValor("P(");emitirValor("m%u(",Grupo_dimensionar);for(int índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)emitirValor(índiceOrdinal?",x[%d]":"x[%d]",índiceOrdinal);emitirValor(resultado?"));":" );");return;
    }
    if((virtual_Ligar&&correspondeÀConstanteUTF8(proprietário_objeto,"java/io/PrintStream")&& (correspondeÀConstanteUTF8(Nome,"print")||correspondeÀConstanteUTF8(Nome,"println")))||(!virtual_Ligar&&correspondeÀConstanteUTF8(proprietário_objeto,"Português/nativo/saídaTexto"))){
        if(correspondeÀConstanteUTF8(descritor_dados,"(I)V")&&(correspondeÀConstanteUTF8(Nome,"print")||correspondeÀConstanteUTF8(Nome,"println")||correspondeÀConstanteUTF8(Nome,"gravar_número"))){emitirValor("jprint(x[0],1,%d);",correspondeÀConstanteUTF8(Nome,"print")?0:1);return;}
        if(correspondeÀConstanteUTF8(descritor_dados,"(Ljava/lang/String;)V")&&(correspondeÀConstanteUTF8(Nome,"print")||correspondeÀConstanteUTF8(Nome,"println")||correspondeÀConstanteUTF8(Nome,"Escrita")||correspondeÀConstanteUTF8(Nome,"gravar_linha"))){emitirValor("jprint(x[0],0,%d);",correspondeÀConstanteUTF8(Nome,"print")||correspondeÀConstanteUTF8(Nome,"Escrita")?0:1);return;}
        if(correspondeÀConstanteUTF8(descritor_dados,"()V")&&correspondeÀConstanteUTF8(Nome,"println")){emitirValor("jprint((W)\"\",0,1);");return;}
    }
    if(!virtual_Ligar&&correspondeÀConstanteUTF8(proprietário_objeto,"Português/nativo/ficheiro")){
        if(correspondeÀConstanteUTF8(Nome,"Escrita")&&correspondeÀConstanteUTF8(descritor_dados,"(Ljava/lang/String;Ljava/lang/String;)V")){emitirValor("jfwrite(x[0],x[1]);");return;}
        if(correspondeÀConstanteUTF8(Nome,"Leitura")&&correspondeÀConstanteUTF8(descritor_dados,"(Ljava/lang/String;)Ljava/lang/String;")){emitirValor("P(jfread(x[0]));");return;}
    }
    TI_inválido=1;
}
static void compilar_método(unsigned PROC_ÍNDICE){
    método_entrada*Grupo_dimensionar=métodosDeclarados+PROC_ÍNDICE;if(correspondeÀConstanteUTF8(Grupo_dimensionar->Nome,"<init>"))return;int resultado,item_CONT_NÚM=descritor_entrada(Grupo_dimensionar->descritor_dados,&resultado);if(item_CONT_NÚM<0){TI_inválido=1;return;}
    emitirValor("static W m%u(",PROC_ÍNDICE);for(int índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)emitirValor(índiceOrdinal?",W a%d":"W a%d",índiceOrdinal);if(!item_CONT_NÚM)emitirValor("void");
    if((unsigned)item_CONT_NÚM>Grupo_dimensionar->variáveisLocais){TI_inválido=1;return;}
    emitirValor("){W v[%u]={0},s[128],x[16];int sp=0;W q,r;\n",Grupo_dimensionar->variáveisLocais?Grupo_dimensionar->variáveisLocais:1);for(int índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)emitirValor("v[%d]=a%d;",índiceOrdinal,índiceOrdinal);
    unsigned foiGuardado=duração_VALOR;duração_VALOR=Grupo_dimensionar->instrução_SEQUÊNCIA+Grupo_dimensionar->Tamanho;em_dia_cargo=Grupo_dimensionar->instrução_SEQUÊNCIA;
    while(em_dia_cargo<duração_VALOR&&!TI_inválido){unsigned comando_cargo=em_dia_cargo-Grupo_dimensionar->instrução_SEQUÊNCIA,cirurgia_VALOR=byte_dados();emitirValor("L%u:;",comando_cargo);
        if(cirurgia_VALOR==0){}
        else if(cirurgia_VALOR==1)emitirValor("P(0);");
        else if(cirurgia_VALOR>=2&&cirurgia_VALOR<=8)emitirValor("P(%uU);",cirurgia_VALOR-3);
        else if(cirurgia_VALOR==16){int VALOR=(int8_t)byte_dados();emitirValor("P(%uU);",(unsigned)VALOR);}
        else if(cirurgia_VALOR==17){int VALOR=(int16_t)metadeDoValor();emitirValor("P(%uU);",(unsigned)VALOR);}
        else if(cirurgia_VALOR==18||cirurgia_VALOR==19)constante_VALOR(cirurgia_VALOR==18?byte_dados():metadeDoValor());
        else if(cirurgia_VALOR==21||cirurgia_VALOR==25){unsigned índiceOrdinal=byte_dados();if(índiceOrdinal>=Grupo_dimensionar->variáveisLocais)TI_inválido=1;emitirValor("P(v[%u]);",índiceOrdinal);}
        else if((cirurgia_VALOR>=26&&cirurgia_VALOR<=29)||(cirurgia_VALOR>=42&&cirurgia_VALOR<=45)){unsigned índiceOrdinal=cirurgia_VALOR>=42?cirurgia_VALOR-42:cirurgia_VALOR-26;if(índiceOrdinal>=Grupo_dimensionar->variáveisLocais)TI_inválido=1;emitirValor("P(v[%u]);",índiceOrdinal);}
        else if(cirurgia_VALOR==54||cirurgia_VALOR==58){unsigned índiceOrdinal=byte_dados();if(índiceOrdinal>=Grupo_dimensionar->variáveisLocais)TI_inválido=1;emitirValor("v[%u]=Q();",índiceOrdinal);}
        else if((cirurgia_VALOR>=59&&cirurgia_VALOR<=62)||(cirurgia_VALOR>=75&&cirurgia_VALOR<=78)){unsigned índiceOrdinal=cirurgia_VALOR>=75?cirurgia_VALOR-75:cirurgia_VALOR-59;if(índiceOrdinal>=Grupo_dimensionar->variáveisLocais)TI_inválido=1;emitirValor("v[%u]=Q();",índiceOrdinal);}
        else if(cirurgia_VALOR==46||cirurgia_VALOR==50||cirurgia_VALOR==51||cirurgia_VALOR==52||cirurgia_VALOR==53)emitirValor("q=Q();r=Q();P(*jindex(r,(int)q));");
        else if(cirurgia_VALOR==79||cirurgia_VALOR==83||cirurgia_VALOR==84||cirurgia_VALOR==85||cirurgia_VALOR==86)emitirValor("q=Q();r=Q();*jindex(Q(),(int)r)=%s;",cirurgia_VALOR==84?"(unsigned)(signed char)q":cirurgia_VALOR==85?"(unsigned short)q":cirurgia_VALOR==86?"(unsigned)(short)q":"q");
        else if(cirurgia_VALOR==87)emitirValor("Q();");
        else if(cirurgia_VALOR==89)emitirValor("q=Q();P(q);P(q);");
        else if(cirurgia_VALOR==90)emitirValor("q=Q();r=Q();P(q);P(r);P(q);");
        else if(cirurgia_VALOR==95)emitirValor("q=Q();r=Q();P(q);P(r);");
        else if(cirurgia_VALOR==96||cirurgia_VALOR==100||cirurgia_VALOR==104||cirurgia_VALOR==120||cirurgia_VALOR==124||cirurgia_VALOR==126||cirurgia_VALOR==128||cirurgia_VALOR==130){const char*Codificação_VALOR=cirurgia_VALOR==96?"+":cirurgia_VALOR==100?"-":cirurgia_VALOR==104?"*":cirurgia_VALOR==120?"<<":cirurgia_VALOR==124?">>":cirurgia_VALOR==126?"&":cirurgia_VALOR==128?"|":"^";emitirValor("q=Q();r=Q();P((unsigned)r%s(unsigned)q%s);",Codificação_VALOR,cirurgia_VALOR==120||cirurgia_VALOR==124?"%32":"");}
        else if(cirurgia_VALOR==108||cirurgia_VALOR==112)emitirValor("q=Q();r=Q();P((unsigned)jdivide((int)r,(int)q,%d));",cirurgia_VALOR==112);
        else if(cirurgia_VALOR==116)emitirValor("P(0U-(unsigned)Q());");
        else if(cirurgia_VALOR==122)emitirValor("q=Q();r=Q();P((unsigned)((int)r>>((unsigned)q&31)));");
        else if(cirurgia_VALOR==132){unsigned índiceOrdinal=byte_dados();int valorDaDiferença=(int8_t)byte_dados();if(índiceOrdinal>=Grupo_dimensionar->variáveisLocais)TI_inválido=1;emitirValor("v[%u]=(unsigned)v[%u]+%uU;",índiceOrdinal,índiceOrdinal,(unsigned)valorDaDiferença);}
        else if(cirurgia_VALOR>=145&&cirurgia_VALOR<=147)emitirValor("P((unsigned)(%s)Q());",cirurgia_VALOR==145?"signed char":cirurgia_VALOR==146?"unsigned short":"short");
        else if(cirurgia_VALOR>=153&&cirurgia_VALOR<=166){int meta=(int)comando_cargo+(int16_t)metadeDoValor();const char*Comparação_VALOR[]={"==","!=","<",">=",">","<="};if(meta<0||meta>=(int)Grupo_dimensionar->Tamanho){TI_inválido=1;break;}if(cirurgia_VALOR<159)emitirValor("if((int)Q()%s0)goto L%d;",Comparação_VALOR[cirurgia_VALOR-153],meta);else if(cirurgia_VALOR<165)emitirValor("q=Q();r=Q();if((int)r%s(int)q)goto L%d;",Comparação_VALOR[cirurgia_VALOR-159],meta);else emitirValor("q=Q();r=Q();if(r%sq)goto L%d;",cirurgia_VALOR==165?"==":"!=",meta);}
        else if(cirurgia_VALOR==167){int meta=(int)comando_cargo+(int16_t)metadeDoValor();if(meta<0||meta>=(int)Grupo_dimensionar->Tamanho)TI_inválido=1;emitirValor("goto L%d;",meta);}
        else if(cirurgia_VALOR==172||cirurgia_VALOR==176)emitirValor("return Q();");else if(cirurgia_VALOR==177)emitirValor("return 0;");
        else if(cirurgia_VALOR==178||cirurgia_VALOR==179){unsigned identificador_VALOR=metadeDoValor();if(identificador_VALOR<1||identificador_VALOR>=constante_pool||Rótulos_Lista[identificador_VALOR]!=9||primeiroValor[identificador_VALOR]>=constante_pool||SEGUNDO_VALOR[identificador_VALOR]>=constante_pool||Rótulos_Lista[primeiroValor[identificador_VALOR]]!=7||Rótulos_Lista[SEGUNDO_VALOR[identificador_VALOR]]!=12){TI_inválido=1;break;}unsigned proprietário_objeto=primeiroValor[primeiroValor[identificador_VALOR]],Nome=primeiroValor[SEGUNDO_VALOR[identificador_VALOR]],descritor_dados=SEGUNDO_VALOR[SEGUNDO_VALOR[identificador_VALOR]];
            if(cirurgia_VALOR==178&&correspondeÀConstanteUTF8(proprietário_objeto,"java/lang/System")&&correspondeÀConstanteUTF8(Nome,"out")&&correspondeÀConstanteUTF8(descritor_dados,"Ljava/io/PrintStream;"))emitirValor("P(1);");
            else {unsigned Arquivo_entrada=0;while(Arquivo_entrada<númeroDeCamposDeclarados&&(!textoDeIgualdade(Nome,nome_de_campo[Arquivo_entrada])||!textoDeIgualdade(descritor_dados,Campo_descritor[Arquivo_entrada])))Arquivo_entrada++;if(!textoDeIgualdade(proprietário_objeto,primeiroValor[em_dia_aula])||Arquivo_entrada==númeroDeCamposDeclarados){TI_inválido=1;break;}emitirValor(cirurgia_VALOR==178?"P(fields[%u]);":"fields[%u]=Q();",Arquivo_entrada);}}
        else if(cirurgia_VALOR==182||cirurgia_VALOR==184)invocarRotina(metadeDoValor(),cirurgia_VALOR==182);
        else if(cirurgia_VALOR==188){unsigned TIPO_área=byte_dados();if(TIPO_área!=4&&TIPO_área!=5&&TIPO_área!=8&&TIPO_área!=9&&TIPO_área!=10)TI_inválido=1;emitirValor("P(jarray((int)Q()));");}
        else if(cirurgia_VALOR==190)emitirValor("P(jlength(Q()));");
        else if(cirurgia_VALOR==198||cirurgia_VALOR==199){int meta=(int)comando_cargo+(int16_t)metadeDoValor();if(meta<0||meta>=(int)Grupo_dimensionar->Tamanho)TI_inválido=1;emitirValor("if(Q()%s0)goto L%d;",cirurgia_VALOR==198?"==":"!=",meta);}
        else TI_inválido=1;
        if(TI_inválido)printf("jaot: method %u bytecode %u at %u unsupported or malformed\n",PROC_ÍNDICE,cirurgia_VALOR,comando_cargo);
        emitirValor("\n");
    }
    duração_VALOR=foiGuardado;emitirValor("jfail();return 0;}\n");
}
static unsigned cadeia_lição(unsigned *dados_cargo,unsigned encerrar_DESLOC){
    if(*dados_cargo>=encerrar_DESLOC){TI_inválido=1;return 0;}unsigned ponto_de_código=dados[(*dados_cargo)++];
    if(ponto_de_código<128)return ponto_de_código;
    unsigned item_CONT_NÚM=ponto_de_código>=0xc0&&ponto_de_código<=0xdf?1:ponto_de_código>=0xe0&&ponto_de_código<=0xef?2:3;
    if(item_CONT_NÚM==3||item_CONT_NÚM>encerrar_DESLOC-*dados_cargo){TI_inválido=1;return 0;}unsigned VALOR=ponto_de_código&((1u<<(6-item_CONT_NÚM))-1);
    for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++){unsigned Avançar_item=dados[(*dados_cargo)++];if((Avançar_item&0xc0)!=0x80)TI_inválido=1;VALOR=VALOR<<6|(Avançar_item&63);}
    if((item_CONT_NÚM==1&&VALOR<128&&VALOR!=0)||(item_CONT_NÚM==2&&VALOR<2048))TI_inválido=1;return VALOR;
}
static void cadeia_constante(unsigned identificador_VALOR){
    unsigned valorSemSinal=primeiroValor[identificador_VALOR];if(valorSemSinal<1||valorSemSinal>=constante_pool||Rótulos_Lista[valorSemSinal]!=1){TI_inválido=1;return;}emitirValor("static const unsigned char k%u[]={",identificador_VALOR);
    unsigned dados_cargo=primeiroValor[valorSemSinal],encerrar_DESLOC=dados_cargo+SEGUNDO_VALOR[valorSemSinal];
    while(dados_cargo<encerrar_DESLOC&&!TI_inválido){unsigned ponto_de_código=cadeia_lição(&dados_cargo,encerrar_DESLOC);
        if(ponto_de_código>=0xd800&&ponto_de_código<=0xdbff){unsigned parteBaixa=cadeia_lição(&dados_cargo,encerrar_DESLOC);if(parteBaixa<0xdc00||parteBaixa>0xdfff){TI_inválido=1;break;}ponto_de_código=0x10000+((ponto_de_código-0xd800)<<10)+parteBaixa-0xdc00;}
        else if(ponto_de_código>=0xdc00&&ponto_de_código<=0xdfff){TI_inválido=1;break;}
        if(!ponto_de_código){printf("jaot: embedded NUL string needs JVM mode\n");TI_inválido=1;break;}
        if(ponto_de_código<128)emitirValor("%u,",ponto_de_código);
        else{unsigned item_CONT_NÚM=ponto_de_código<2048?2:ponto_de_código<65536?3:4;emitirValor("%u,",(item_CONT_NÚM==2?0xc0:item_CONT_NÚM==3?0xe0:0xf0)|(ponto_de_código>>(6*(item_CONT_NÚM-1))));for(unsigned índiceOrdinal=item_CONT_NÚM-1;índiceOrdinal;índiceOrdinal--)emitirValor("%u,",0x80|((ponto_de_código>>(6*(índiceOrdinal-1)))&63));}
    }emitirValor("0};\n");
}
const char *fonteDaCompilaçãoAntecipadaJava(const char*Nome){
    size_t item_CONT_NÚM=strlen(Nome);
    if(item_CONT_NÚM>4&&!strcmp(Nome+item_CONT_NÚM-4,".jar")){
        if(abrirPacoteJar(Nome)<0){printf("jaot: invalid JAR/Main-Class\n");return 0;}char caminho[256];const char*entrada_método=classePrincipalDoPacote();item_CONT_NÚM=strlen(entrada_método);if(item_CONT_NÚM+6>=sizeof(caminho))return 0;
        for(unsigned índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)caminho[índiceOrdinal]=entrada_método[índiceOrdinal]=='.'?'/':entrada_método[índiceOrdinal];strcpy(caminho+item_CONT_NÚM,".class");int entrada_CONT_NÚM_8f7753a1=lerPacoteJar(caminho,dados,sizeof(dados));if(entrada_CONT_NÚM_8f7753a1<0)return 0;duração_VALOR=entrada_CONT_NÚM_8f7753a1;
    }else{intptr_t identificador_de_arquivo=invocarCódigoDoUtilizador(3,(uintptr_t)Nome,0,0,0,0,0);if(identificador_de_arquivo<0)return 0;intptr_t entrada_CONT_NÚM_8f7753a1=invocarCódigoDoUtilizador(9,identificador_de_arquivo,0,0,0,0,0);if(entrada_CONT_NÚM_8f7753a1<0||entrada_CONT_NÚM_8f7753a1>sizeof(dados)){invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);return 0;}intptr_t RECEBER_CONT_NÚM=invocarCódigoDoUtilizador(2,identificador_de_arquivo,(uintptr_t)dados,entrada_CONT_NÚM_8f7753a1,0,0,0);invocarCódigoDoUtilizador(4,identificador_de_arquivo,0,0,0,0,0);if(RECEBER_CONT_NÚM!=entrada_CONT_NÚM_8f7753a1)return 0;duração_VALOR=entrada_CONT_NÚM_8f7753a1;}
    if(analisar_entrada()<0){printf("jaot: requires static Java 8 int/reference subset without exceptions\n");return 0;}
    emitirValor("typedef unsigned long W; extern void jfail(void);extern void jpush(W*,int*,W);extern W jpop(W*,int*);extern W jarray(int);extern W*jindex(W,int);extern int jlength(W),jdivide(int,int,int);extern void jprint(W,int,int);extern W jfread(W),jfwrite(W,W);static W fields[64];\n#define P(x) jpush(s,&sp,(W)(x))\n#define Q() jpop(s,&sp)\n");
    for(unsigned índiceOrdinal=1;índiceOrdinal<constante_pool&&!TI_inválido;índiceOrdinal++)if(Rótulos_Lista[índiceOrdinal]==8)cadeia_constante(índiceOrdinal);
    if(TI_inválido)return 0;
    int ponto_de_entrada=-1,valorInicial=-1;
    for(unsigned índiceOrdinal=0;índiceOrdinal<númeroDeMétodosDeclarados;índiceOrdinal++)if(!correspondeÀConstanteUTF8(métodosDeclarados[índiceOrdinal].Nome,"<init>")){
        int resultado,entrada_CONT_NÚM_8f7753a1=descritor_entrada(métodosDeclarados[índiceOrdinal].descritor_dados,&resultado);if(entrada_CONT_NÚM_8f7753a1<0)return 0;emitirValor("static W m%u(",índiceOrdinal);for(int ordinalInterno=0;ordinalInterno<entrada_CONT_NÚM_8f7753a1;ordinalInterno++)emitirValor(ordinalInterno?",W":"W");if(!entrada_CONT_NÚM_8f7753a1)emitirValor("void");emitirValor(");\n");
        if(correspondeÀConstanteUTF8(métodosDeclarados[índiceOrdinal].Nome,"main")&&correspondeÀConstanteUTF8(métodosDeclarados[índiceOrdinal].descritor_dados,"([Ljava/lang/String;)V")&&(métodosDeclarados[índiceOrdinal].Configuração_BITS&9)==9)ponto_de_entrada=índiceOrdinal;
        if(correspondeÀConstanteUTF8(métodosDeclarados[índiceOrdinal].Nome,"<clinit>"))valorInicial=índiceOrdinal;
    }
    if(ponto_de_entrada<0)return 0;for(unsigned índiceOrdinal=0;índiceOrdinal<númeroDeMétodosDeclarados&&!TI_inválido;índiceOrdinal++)compilar_método(índiceOrdinal);
    emitirValor("int main(int argc,char**argv){W a[9]={0};a[0]=argc>0?argc-1:0;for(int i=1;i<argc&&i<9;i++)a[i]=(W)argv[i];");
    for(unsigned índiceOrdinal=0;índiceOrdinal<númeroDeCamposDeclarados;índiceOrdinal++)if(Campo_constante[índiceOrdinal]){
        unsigned ponto_de_código=Campo_constante[índiceOrdinal];if(ponto_de_código>=constante_pool)return 0;
        if(Rótulos_Lista[ponto_de_código]==3)emitirValor("fields[%u]=%uU;",índiceOrdinal,primeiroValor[ponto_de_código]);else if(Rótulos_Lista[ponto_de_código]==8)emitirValor("fields[%u]=(W)k%u;",índiceOrdinal,ponto_de_código);else return 0;
    }
    if(valorInicial>=0)emitirValor("m%d();",valorInicial);emitirValor("m%d((W)a);return 0;}\n",ponto_de_entrada);
    return TI_inválido?0:texto;
}

extern __typeof__(fonteDaCompilaçãoAntecipadaJava) jaot_source __attribute__((alias("fonteDaCompilaçãoAntecipadaJava")));
