/* vi-style UTF-8 editor, a protected EL0 program using only JKOROS syscalls. */
#include "invocarRotina.h"
#include "Arquivo_ABI.h"
#define Editor_capacidade 16384
static unsigned char texto[Editor_capacidade],desfazer_dados[Editor_capacidade],dadosCopiados[Editor_capacidade],RC_dados[1024];
static int duração_VALOR,ÍNDICE_VALOR,entradaDoTopo,ladoEsquerdo,foiAlterado,Inserir,desfazer_duração,ladoSuperior,desfazer_Alterações,permiteDesfazer,copiar_duração,capacidadeUsada,COLS=68,LIN_CONT_NÚM=19;
static char Arquivo_entrada_nome[64],comando[128],PROCURAR_entrada[128];
static const char *aviso_SMS="NORMAL  i:insert  :w:save  :q:quit";
static unsigned Pendente_Chave;
static int ajuda_área,Estado_foto,Estado_Fila;
static void liberar(void){if(capacidadeUsada){invocarCódigoDoUtilizador(1,1,(uintptr_t)RC_dados,capacidadeUsada,0,0,0);capacidadeUsada=0;}}
static void byte_dados(unsigned ponto_de_código){if(Estado_foto){if((ponto_de_código&192)!=128){Estado_Fila+=ponto_de_código>=196?2:1;}if(Estado_Fila>=COLS)return;}if(capacidadeUsada==(int)sizeof(RC_dados))liberar();RC_dados[capacidadeUsada++]=ponto_de_código;}
static void emitirTexto(const char *cadeia_dados){while(*cadeia_dados)byte_dados((unsigned char)*cadeia_dados++);}
static void valorNumérico(unsigned item_CONT_NÚM){char SEGUNDO_VALOR[12];int índiceOrdinal=0;do{SEGUNDO_VALOR[índiceOrdinal++]='0'+item_CONT_NÚM%10;item_CONT_NÚM/=10;}while(item_CONT_NÚM);while(índiceOrdinal)byte_dados(SEGUNDO_VALOR[--índiceOrdinal]);}
static void mover_VALOR(int LIN_cargo,int COL_cargo){emitirTexto("\033[");valorNumérico(LIN_cargo);byte_dados(';');valorNumérico(COL_cargo);byte_dados('H');}
static int Anterior(int dados_cargo){if(dados_cargo){dados_cargo--;while(dados_cargo>0&&(texto[dados_cargo]&192)==128)dados_cargo--;}return dados_cargo;}
static int Avançar_item(int dados_cargo){if(dados_cargo<duração_VALOR){dados_cargo++;while(dados_cargo<duração_VALOR&&(texto[dados_cargo]&192)==128)dados_cargo++;}return dados_cargo;}
static int iniciar(int dados_cargo){while(dados_cargo>0&&texto[dados_cargo-1]!='\n')dados_cargo--;return dados_cargo;}
static int encerrar_DESLOC(int dados_cargo){while(dados_cargo<duração_VALOR&&texto[dados_cargo]!='\n')dados_cargo++;return dados_cargo;}
static int valorDaLargura(unsigned ponto_de_código){return ponto_de_código>=196?2:1;}
static int COL(int dados_cargo){int ponto_de_código=0;for(int índiceOrdinal=iniciar(dados_cargo);índiceOrdinal<dados_cargo;índiceOrdinal=Avançar_item(índiceOrdinal))ponto_de_código+=texto[índiceOrdinal]=='\t'?4-ponto_de_código%4:valorDaLargura(texto[índiceOrdinal]);return ponto_de_código;}
static void ponto_de_verificação(void){for(int índiceOrdinal=0;índiceOrdinal<duração_VALOR;índiceOrdinal++)desfazer_dados[índiceOrdinal]=texto[índiceOrdinal];desfazer_duração=duração_VALOR;ladoSuperior=ÍNDICE_VALOR;desfazer_Alterações=foiAlterado;permiteDesfazer=1;}
static void limparBytes(int posiçãoDePartida,int posiçãoDeChegada){ponto_de_verificação();for(int índiceOrdinal=posiçãoDeChegada;índiceOrdinal<duração_VALOR;índiceOrdinal++)texto[posiçãoDePartida+índiceOrdinal-posiçãoDeChegada]=texto[índiceOrdinal];duração_VALOR-=posiçãoDeChegada-posiçãoDePartida;ÍNDICE_VALOR=posiçãoDePartida;foiAlterado=1;}
static int Acrescentar_VALOR(const unsigned char *cadeia_dados,int item_CONT_NÚM){if(item_CONT_NÚM>Editor_capacidade-duração_VALOR){aviso_SMS="File full (16384 bytes)";return 0;}ponto_de_verificação();for(int índiceOrdinal=duração_VALOR-1;índiceOrdinal>=ÍNDICE_VALOR;índiceOrdinal--)texto[índiceOrdinal+item_CONT_NÚM]=texto[índiceOrdinal];for(int índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)texto[ÍNDICE_VALOR+índiceOrdinal]=cadeia_dados[índiceOrdinal];duração_VALOR+=item_CONT_NÚM;ÍNDICE_VALOR+=item_CONT_NÚM;foiAlterado=1;return 1;}
static void Vertical(int valorDaDiferença){int COL_cargo=COL(ÍNDICE_VALOR),dados_cargo=iniciar(ÍNDICE_VALOR);if(valorDaDiferença<0){if(!dados_cargo)return;dados_cargo=iniciar(dados_cargo-1);}else{dados_cargo=encerrar_DESLOC(dados_cargo);if(dados_cargo==duração_VALOR)return;dados_cargo++;}int ponto_de_código=0;while(dados_cargo<duração_VALOR&&texto[dados_cargo]!='\n'&&ponto_de_código<COL_cargo){ponto_de_código+=texto[dados_cargo]=='\t'?4-ponto_de_código%4:valorDaLargura(texto[dados_cargo]);dados_cargo=Avançar_item(dados_cargo);}ÍNDICE_VALOR=dados_cargo;}
static void emitir_tela(void){
    if(ÍNDICE_VALOR>duração_VALOR)ÍNDICE_VALOR=duração_VALOR;if(entradaDoTopo>ÍNDICE_VALOR)entradaDoTopo=iniciar(ÍNDICE_VALOR);entradaDoTopo=iniciar(entradaDoTopo);
    int LIN_cargo=0;for(int índiceOrdinal=entradaDoTopo;índiceOrdinal<ÍNDICE_VALOR;índiceOrdinal++)if(texto[índiceOrdinal]=='\n')LIN_cargo++;
    while(LIN_cargo>=LIN_CONT_NÚM-1){entradaDoTopo=encerrar_DESLOC(entradaDoTopo);if(entradaDoTopo<duração_VALOR)entradaDoTopo++;LIN_cargo--;}
    int COL_cargo=COL(ÍNDICE_VALOR);if(COL_cargo<ladoEsquerdo)ladoEsquerdo=COL_cargo;if(COL_cargo-ladoEsquerdo>=COLS-1)ladoEsquerdo=COL_cargo-COLS+2;
    emitirTexto("\033[?25l");int dados_cargo=entradaDoTopo;
    for(int valorDevolvido=0;valorDevolvido<LIN_CONT_NÚM-1;valorDevolvido++){
        mover_VALOR(valorDevolvido+1,1);emitirTexto("\033[0m\033[2K");int ponto_de_código=0,jáDesenhado=0;
        if(dados_cargo>=duração_VALOR&&valorDevolvido>LIN_cargo){emitirTexto("\033[90m~\033[0m");continue;}
        while(dados_cargo<duração_VALOR&&texto[dados_cargo]!='\n'){
            int Avançar_DESLOC=Avançar_item(dados_cargo),larguraPedida=texto[dados_cargo]=='\t'?4-ponto_de_código%4:valorDaLargura(texto[dados_cargo]);
            if(ponto_de_código>=ladoEsquerdo&&ponto_de_código-ladoEsquerdo+larguraPedida<COLS){
                if(texto[dados_cargo]=='\t'){for(int ordinalInterno=0;ordinalInterno<larguraPedida;ordinalInterno++)byte_dados(' ');}else if(texto[dados_cargo]<32||texto[dados_cargo]==127){byte_dados('?');}else for(int ordinalInterno=dados_cargo;ordinalInterno<Avançar_DESLOC;ordinalInterno++)byte_dados(texto[ordinalInterno]);jáDesenhado+=larguraPedida;
            }ponto_de_código+=larguraPedida;dados_cargo=Avançar_DESLOC;
        }
        (void)jáDesenhado;if(dados_cargo<duração_VALOR)dados_cargo++;
    }
    mover_VALOR(LIN_CONT_NÚM,1);emitirTexto("\033[7m\033[2K");Estado_foto=1;Estado_Fila=0;emitirTexto(Inserir?"INSERT ":"NORMAL ");
    int númeroDeBytesDoNome=0;while(Arquivo_entrada_nome[númeroDeBytesDoNome]&&númeroDeBytesDoNome<30)byte_dados(Arquivo_entrada_nome[númeroDeBytesDoNome++]);emitirTexto(foiAlterado?" [+] ":" ");
    emitirTexto("L");int linha_de_entrada=1;for(int índiceOrdinal=0;índiceOrdinal<ÍNDICE_VALOR;índiceOrdinal++)if(texto[índiceOrdinal]=='\n')linha_de_entrada++;valorNumérico(linha_de_entrada);emitirTexto(" ");
    // A second status is printed only when it fits; command/message is ASCII.
    if(aviso_SMS){int item_CONT_NÚM=0;emitirTexto(" | ");while(aviso_SMS[item_CONT_NÚM]&&item_CONT_NÚM<20)byte_dados(aviso_SMS[item_CONT_NÚM++]);}
    Estado_foto=0;emitirTexto("\033[0m");mover_VALOR(LIN_cargo+1,COL_cargo-ladoEsquerdo+1);emitirTexto("\033[?25h");liberar();
}
static int valorDaTeclaPremida(void){
    if(Pendente_Chave){int terceiroÍndice=Pendente_Chave;Pendente_Chave=0;return terceiroÍndice;}
    for(;;){
        int terceiroÍndice=invocarCódigoDoUtilizador(16,1,0,0,0,0,0);
        unsigned Tamanho=invocarCódigoDoUtilizador(16,3,0,0,0,0,0);
        if(COLS!=(int)(Tamanho&65535)||LIN_CONT_NÚM!=(int)(Tamanho>>16)){
            COLS=Tamanho&65535;LIN_CONT_NÚM=Tamanho>>16;emitir_tela();
            if(ajuda_área){mover_VALOR(LIN_CONT_NÚM,1);emitirTexto("\033[0m\033[2K");byte_dados(ajuda_área);emitirTexto(comando);liberar();}
        }
        if(terceiroÍndice>=0)return terceiroÍndice;
    }
}
static int jáEscapado(void){
    unsigned em_dia_cargo=invocarCódigoDoUtilizador(7,0,0,0,0,0,0);int terceiroÍndice=-1;
    while((unsigned)invocarCódigoDoUtilizador(7,0,0,0,0,0,0)-em_dia_cargo<100){terceiroÍndice=invocarCódigoDoUtilizador(16,1,0,0,0,0,0);if(terceiroÍndice>=0)break;}
    if(terceiroÍndice<0)return 27;if(terceiroÍndice!='['&&terceiroÍndice!='O'){Pendente_Chave=terceiroÍndice;return 27;}
    int item_CONT_NÚM=0;for(int índiceOrdinal=0;índiceOrdinal<12;índiceOrdinal++){terceiroÍndice=valorDaTeclaPremida();if(terceiroÍndice>='0'&&terceiroÍndice<='9'){item_CONT_NÚM=item_CONT_NÚM*10+terceiroÍndice-'0';continue;}if(terceiroÍndice=='A')return 1001;if(terceiroÍndice=='B')return 1002;if(terceiroÍndice=='C')return 1003;if(terceiroÍndice=='D')return 1004;if(terceiroÍndice=='H')return 1005;if(terceiroÍndice=='F')return 1006;if(terceiroÍndice=='~')return item_CONT_NÚM==3?1007:item_CONT_NÚM==5?1008:item_CONT_NÚM==6?1009:item_CONT_NÚM==1?1005:item_CONT_NÚM==4?1006:27;return 27;}return 27;
}
static int Store_VALOR(void){
    int identificador_de_arquivo=abrir_Arquivo(Arquivo_entrada_nome,de_leitura_gravação|CriarSeAusente|cortar_Sumário,0600);if(identificador_de_arquivo<0){aviso_SMS="Cannot open for save";return 0;}
    intptr_t item_CONT_NÚM=gravar_Arquivo_dados(identificador_de_arquivo,texto,duração_VALOR);Close_Arquivo(identificador_de_arquivo);if(item_CONT_NÚM!=duração_VALOR){aviso_SMS="Write failed";return 0;}foiAlterado=0;aviso_SMS="Saved (RAM)";return 1;
}
static int têmIgualValor(const char *primeiroValor,const char *SEGUNDO_VALOR){while(*primeiroValor&&*primeiroValor==*SEGUNDO_VALOR){primeiroValor++;SEGUNDO_VALOR++;}return *primeiroValor==*SEGUNDO_VALOR;}
static void PROCURAR_Avançar(void){int item_CONT_NÚM=0;while(PROCURAR_entrada[item_CONT_NÚM])item_CONT_NÚM++;if(!item_CONT_NÚM){aviso_SMS="No search pattern";return;}for(int índiceOrdinal=1;índiceOrdinal<=duração_VALOR;índiceOrdinal++){int dados_cargo=(ÍNDICE_VALOR+índiceOrdinal)%(duração_VALOR?duração_VALOR:1),ordinalInterno=0;while(ordinalInterno<item_CONT_NÚM&&dados_cargo+ordinalInterno<duração_VALOR&&texto[dados_cargo+ordinalInterno]==(unsigned char)PROCURAR_entrada[ordinalInterno])ordinalInterno++;if(ordinalInterno==item_CONT_NÚM){ÍNDICE_VALOR=dados_cargo;aviso_SMS="Match";return;}}aviso_SMS="Pattern not found";}
static int aviso_1dd14da4(int área_VALOR){
    int item_CONT_NÚM=0;comando[0]=0;
    for(;;){mover_VALOR(LIN_CONT_NÚM,1);emitirTexto("\033[0m\033[2K");byte_dados(área_VALOR);emitirTexto(comando);liberar();ajuda_área=área_VALOR;int terceiroÍndice=valorDaTeclaPremida();ajuda_área=0;
        if(terceiroÍndice==27||terceiroÍndice==3)return 0;if(terceiroÍndice==13||terceiroÍndice==10)break;
        if(terceiroÍndice==127||terceiroÍndice==8){if(item_CONT_NÚM){item_CONT_NÚM--;while(item_CONT_NÚM>0&&((unsigned char)comando[item_CONT_NÚM]&192)==128)item_CONT_NÚM--;comando[item_CONT_NÚM]=0;}continue;}
        if(terceiroÍndice>=32&&terceiroÍndice<256&&item_CONT_NÚM<120){comando[item_CONT_NÚM++]=terceiroÍndice;comando[item_CONT_NÚM]=0;}
    }
    if(área_VALOR=='/'){for(int índiceOrdinal=0;índiceOrdinal<=item_CONT_NÚM;índiceOrdinal++)PROCURAR_entrada[índiceOrdinal]=comando[índiceOrdinal];PROCURAR_Avançar();return 0;}
    if(têmIgualValor(comando,"q!"))return 1;
    if(têmIgualValor(comando,"q")){if(!foiAlterado)return 1;aviso_SMS="Unsaved: :w or :q!";return 0;}
    if(têmIgualValor(comando,"wq")||têmIgualValor(comando,"x"))return Store_VALOR();
    if(têmIgualValor(comando,"w")){Store_VALOR();return 0;}
    if(comando[0]=='w'&&comando[1]==' '){int índiceOrdinal=2;while(comando[índiceOrdinal]==' ')índiceOrdinal++;int Tamanho=item_CONT_NÚM-índiceOrdinal;if(Tamanho<1||Tamanho>63){aviso_SMS="Invalid file name";return 0;}for(int ordinalInterno=0;ordinalInterno<Tamanho;ordinalInterno++)Arquivo_entrada_nome[ordinalInterno]=comando[índiceOrdinal+ordinalInterno];Arquivo_entrada_nome[Tamanho]=0;Store_VALOR();return 0;}
    int linha_de_entrada=0;for(int índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++){if(comando[índiceOrdinal]<'0'||comando[índiceOrdinal]>'9'){linha_de_entrada=0;break;}linha_de_entrada=linha_de_entrada*10+comando[índiceOrdinal]-'0';if(linha_de_entrada>16384){linha_de_entrada=0;break;}}
    if(linha_de_entrada){ÍNDICE_VALOR=0;while(--linha_de_entrada&&ÍNDICE_VALOR<duração_VALOR){ÍNDICE_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);if(ÍNDICE_VALOR<duração_VALOR)ÍNDICE_VALOR++;}return 0;}
    aviso_SMS="Unknown vi command";return 0;
}
int START_usuário_app(int valorIgnorado){
    (void)valorIgnorado;if(usuário_argumento_CONT_NÚM()!=1||usuário_argumento(0,Arquivo_entrada_nome,sizeof(Arquivo_entrada_nome))<0){emitirTexto("Usage: vi FILE\n");liberar();return 2;}
    int identificador_de_arquivo=abrir_Arquivo(Arquivo_entrada_nome,somente_leitura_VALOR,0);
    if(identificador_de_arquivo>=0){int item_CONT_NÚM=tamanho_do_arquivo(identificador_de_arquivo);if(item_CONT_NÚM<0||item_CONT_NÚM>Editor_capacidade){Close_Arquivo(identificador_de_arquivo);return 1;}duração_VALOR=leitura_Arquivo_dados(identificador_de_arquivo,texto,item_CONT_NÚM);Close_Arquivo(identificador_de_arquivo);if(duração_VALOR!=item_CONT_NÚM)return 1;for(int índiceOrdinal=0;índiceOrdinal<duração_VALOR;índiceOrdinal++)if(!texto[índiceOrdinal]){emitirTexto("vi: NUL byte in text file\n");liberar();return 1;}}
    else if(número_do_erro!=2){emitirTexto("vi: cannot read file\n");liberar();return 1;}
    int corAtenuada=invocarCódigoDoUtilizador(16,0,0,0,0,0,0);if(corAtenuada<0){emitirTexto("vi: use a standalone interactive command\n");liberar();return 1;}COLS=corAtenuada&65535;LIN_CONT_NÚM=(unsigned)corAtenuada>>16;
    emitirTexto("\033[2J\033[H");liberar();
    int entrelinhamento_bloco=0,encerrar_app=0;
    while(!encerrar_app){emitir_tela();int terceiroÍndice=valorDaTeclaPremida();if(terceiroÍndice==27)terceiroÍndice=jáEscapado();aviso_SMS=0;
        if(terceiroÍndice==1001){Vertical(-1);continue;}if(terceiroÍndice==1002){Vertical(1);continue;}if(terceiroÍndice==1003){ÍNDICE_VALOR=Avançar_item(ÍNDICE_VALOR);continue;}if(terceiroÍndice==1004){ÍNDICE_VALOR=Anterior(ÍNDICE_VALOR);continue;}
        if(terceiroÍndice==1005){ÍNDICE_VALOR=iniciar(ÍNDICE_VALOR);continue;}if(terceiroÍndice==1006){ÍNDICE_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);continue;}
        if(terceiroÍndice==1008||terceiroÍndice==1009){for(int índiceOrdinal=0;índiceOrdinal<LIN_CONT_NÚM-2;índiceOrdinal++)Vertical(terceiroÍndice==1008?-1:1);continue;}
        if(Inserir){
            if(terceiroÍndice==27||terceiroÍndice==3){Inserir=0;continue;}
            if(terceiroÍndice==127||terceiroÍndice==8){if(ÍNDICE_VALOR)limparBytes(Anterior(ÍNDICE_VALOR),ÍNDICE_VALOR);continue;}
            if(terceiroÍndice==1007){if(ÍNDICE_VALOR<duração_VALOR)limparBytes(ÍNDICE_VALOR,Avançar_item(ÍNDICE_VALOR));continue;}
            if(terceiroÍndice==13)terceiroÍndice=10;if(terceiroÍndice==10||terceiroÍndice==9||(terceiroÍndice>=32&&terceiroÍndice<256)){
                unsigned char SEGUNDO_VALOR[4];SEGUNDO_VALOR[0]=terceiroÍndice;int item_CONT_NÚM=terceiroÍndice<128?1:terceiroÍndice>=0xc2&&terceiroÍndice<0xe0?2:terceiroÍndice<0xf0?3:terceiroÍndice<=0xf4?4:0;
                if(!item_CONT_NÚM){aviso_SMS="Invalid UTF-8";continue;}int válido=1;for(int índiceOrdinal=1;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++){int ponto_de_código=valorDaTeclaPremida();if(ponto_de_código<128||ponto_de_código>191){Pendente_Chave=ponto_de_código;válido=0;break;}SEGUNDO_VALOR[índiceOrdinal]=ponto_de_código;}
                if(válido)Acrescentar_VALOR(SEGUNDO_VALOR,item_CONT_NÚM);
            }continue;
        }
        if(entrelinhamento_bloco){int dados_cargo=entrelinhamento_bloco;entrelinhamento_bloco=0;if(dados_cargo=='g'&&terceiroÍndice=='g'){ÍNDICE_VALOR=0;continue;}if(dados_cargo=='Z'&&terceiroÍndice=='Z'){encerrar_app=Store_VALOR();continue;}if((dados_cargo=='d'&&terceiroÍndice=='d')||(dados_cargo=='y'&&terceiroÍndice=='y')){int primeiroValor=iniciar(ÍNDICE_VALOR),SEGUNDO_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);if(SEGUNDO_VALOR<duração_VALOR)SEGUNDO_VALOR++;copiar_duração=SEGUNDO_VALOR-primeiroValor;for(int índiceOrdinal=0;índiceOrdinal<copiar_duração;índiceOrdinal++)dadosCopiados[índiceOrdinal]=texto[primeiroValor+índiceOrdinal];if(dados_cargo=='d')limparBytes(primeiroValor,SEGUNDO_VALOR);continue;}}
        if(terceiroÍndice=='i'){Inserir=1;continue;}if(terceiroÍndice=='a'){if(ÍNDICE_VALOR<encerrar_DESLOC(ÍNDICE_VALOR))ÍNDICE_VALOR=Avançar_item(ÍNDICE_VALOR);Inserir=1;continue;}
        if(terceiroÍndice=='I'){ÍNDICE_VALOR=iniciar(ÍNDICE_VALOR);Inserir=1;continue;}if(terceiroÍndice=='A'){ÍNDICE_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);Inserir=1;continue;}
        if(terceiroÍndice=='o'||terceiroÍndice=='O'){unsigned char linha_encerrar='\n';ÍNDICE_VALOR=terceiroÍndice=='o'?encerrar_DESLOC(ÍNDICE_VALOR):iniciar(ÍNDICE_VALOR);if(Acrescentar_VALOR(&linha_encerrar,1)){if(terceiroÍndice=='O')ÍNDICE_VALOR--;Inserir=1;}continue;}
        if(terceiroÍndice=='h'){ÍNDICE_VALOR=Anterior(ÍNDICE_VALOR);continue;}if(terceiroÍndice=='l'){ÍNDICE_VALOR=Avançar_item(ÍNDICE_VALOR);continue;}if(terceiroÍndice=='j'){Vertical(1);continue;}if(terceiroÍndice=='k'){Vertical(-1);continue;}
        if(terceiroÍndice=='0'){ÍNDICE_VALOR=iniciar(ÍNDICE_VALOR);continue;}if(terceiroÍndice=='$'){ÍNDICE_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);continue;}if(terceiroÍndice=='G'){ÍNDICE_VALOR=iniciar(duração_VALOR);continue;}
        if(terceiroÍndice=='g'||terceiroÍndice=='d'||terceiroÍndice=='y'||terceiroÍndice=='Z'){entrelinhamento_bloco=terceiroÍndice;continue;}
        if(terceiroÍndice=='x'||terceiroÍndice==1007){if(ÍNDICE_VALOR<duração_VALOR)limparBytes(ÍNDICE_VALOR,Avançar_item(ÍNDICE_VALOR));continue;}
        if(terceiroÍndice=='p'&&copiar_duração){ÍNDICE_VALOR=encerrar_DESLOC(ÍNDICE_VALOR);if(ÍNDICE_VALOR<duração_VALOR)ÍNDICE_VALOR++;Acrescentar_VALOR(dadosCopiados,copiar_duração);continue;}
        if(terceiroÍndice=='u'&&permiteDesfazer){for(int índiceOrdinal=0;índiceOrdinal<Editor_capacidade;índiceOrdinal++){unsigned char SEGUNDO_VALOR=texto[índiceOrdinal];texto[índiceOrdinal]=desfazer_dados[índiceOrdinal];desfazer_dados[índiceOrdinal]=SEGUNDO_VALOR;}int item_CONT_NÚM=duração_VALOR;duração_VALOR=desfazer_duração;desfazer_duração=item_CONT_NÚM;item_CONT_NÚM=ÍNDICE_VALOR;ÍNDICE_VALOR=ladoSuperior;ladoSuperior=item_CONT_NÚM;item_CONT_NÚM=foiAlterado;foiAlterado=desfazer_Alterações;desfazer_Alterações=item_CONT_NÚM;continue;}
        if(terceiroÍndice==':'||terceiroÍndice=='/'){encerrar_app=aviso_1dd14da4(terceiroÍndice);continue;}if(terceiroÍndice=='n'){PROCURAR_Avançar();continue;}
    }
    emitirTexto("\033[0m\033[?25h\033[2J\033[H");liberar();invocarCódigoDoUtilizador(16,2,0,0,0,0,0);return 0;
}
