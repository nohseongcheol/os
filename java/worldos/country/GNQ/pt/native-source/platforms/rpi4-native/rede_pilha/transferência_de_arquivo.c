#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Passive FTP service in EL1. Uploads commit to the Java RAM VFS only after EOF. */
#include "rede_pilha.h"
#include "string.h"
#include "Arquivo_ABI.h"
extern uintptr_t milissegundosDaPlaca(void);
extern int32_t comprimentoDaEntradaJava(int32_t), byteDaEntradaJava(int32_t,int32_t), tamanhoDaEntradaJava(int32_t);
extern int32_t contagemDeEntradasJava(void);
static int porta_de_recepção = -1, visual = -1, manual_conexão = -1, dados = -1;
static unsigned sessãoIniciada, usuário_OK, linha_dimensionar, linhaInválida, encerrar_app, tarefaEmExecução, capacidadeUsada, quantidadeEnviada, falhou;
static unsigned resposta_dimensionar, quantidadeDaRespostaEnviada, Avançar_número_da_porta;
static uint32_t Atividade;
static char linha_de_entrada[256], respostasEnviadas[2048], Arquivo_entrada_nome[64], Transferir_nome[64];
static unsigned char Transferir_Estado[16384];
static int têmIgualValor(const char *primeiroValor, const char *SEGUNDO_VALOR) { while (*primeiroValor && *primeiroValor == *SEGUNDO_VALOR) { primeiroValor++; SEGUNDO_VALOR++; } return *primeiroValor == *SEGUNDO_VALOR; }
static void resposta(const char *cadeia_dados) {
    size_t item_CONT_NÚM = strlen(cadeia_dados);
    if (quantidadeDaRespostaEnviada) { memmove(respostasEnviadas, respostasEnviadas + quantidadeDaRespostaEnviada, resposta_dimensionar - quantidadeDaRespostaEnviada); resposta_dimensionar -= quantidadeDaRespostaEnviada; quantidadeDaRespostaEnviada = 0; }
    if (item_CONT_NÚM > sizeof(respostasEnviadas) - resposta_dimensionar) { encerrar_app = 1; return; }
    memcpy(respostasEnviadas + resposta_dimensionar, cadeia_dados, item_CONT_NÚM); resposta_dimensionar += item_CONT_NÚM;
}
static void valorNumérico(unsigned VALOR, char *RC_dados, unsigned *item_CONT_NÚM) {
    char dígito_CONT_NÚM[10]; unsigned entrada_CONT_NÚM_8f7753a1 = 0;
    do { dígito_CONT_NÚM[entrada_CONT_NÚM_8f7753a1++] = '0' + VALOR % 10; VALOR /= 10; } while (VALOR);
    while (entrada_CONT_NÚM_8f7753a1) RC_dados[(*item_CONT_NÚM)++] = dígito_CONT_NÚM[--entrada_CONT_NÚM_8f7753a1];
}
static void Pare_Transferir(void) {
    if (dados >= 0) Close_rede(dados); if (manual_conexão >= 0) Close_rede(manual_conexão);
    dados = manual_conexão = -1; tarefaEmExecução = capacidadeUsada = quantidadeEnviada = falhou = 0;
}
static void desconectar(void) {
    Pare_Transferir(); if (visual >= 0) Close_rede(visual); visual = -1;
    sessãoIniciada = usuário_OK = linha_dimensionar = linhaInválida = resposta_dimensionar = quantidadeDaRespostaEnviada = encerrar_app = 0;
}
int transferência_de_arquivo_visual(int Acção) {
    if (Acção == 2) return porta_de_recepção >= 0;
    if (Acção == 0) { desconectar(); if (porta_de_recepção >= 0) Close_rede(porta_de_recepção); porta_de_recepção = -1; return 0; }
    if (Acção != 1) return -22; if (porta_de_recepção >= 0) return 0;
    porta_de_recepção = Criar_soquete_empresa(1); if (porta_de_recepção < 0) return porta_de_recepção;
    int valorDevolvido = NET_BIND(porta_de_recepção, leitura_rede_Status(0,0), 21); if (!valorDevolvido) valorDevolvido = NET_escutar(porta_de_recepção);
    if (valorDevolvido < 0) { Close_rede(porta_de_recepção); porta_de_recepção = -1; } return valorDevolvido;
}
static int caminho(const char *Nome) {
    unsigned item_CONT_NÚM = 0; if (*Nome == '/') Nome++;
    if (!*Nome || têmIgualValor(Nome, ".") || têmIgualValor(Nome, "..")) return 0;
    Arquivo_entrada_nome[item_CONT_NÚM++] = '/';
    while (*Nome) {
        unsigned char ponto_de_código = *Nome++;
        if (item_CONT_NÚM >= 63 || ponto_de_código < 32 || ponto_de_código == 127 || ponto_de_código == '/' || ponto_de_código == '\\') return 0;
        Arquivo_entrada_nome[item_CONT_NÚM++] = ponto_de_código;
    }
    Arquivo_entrada_nome[item_CONT_NÚM] = 0; return 1;
}
static void enviar_Lista(int pormenor) {
    capacidadeUsada = quantidadeEnviada = 0;
    for (int índiceOrdinal = 0; índiceOrdinal < contagemDeEntradasJava(); índiceOrdinal++) {
        int item_CONT_NÚM = comprimentoDaEntradaJava(índiceOrdinal); if (item_CONT_NÚM <= 0) continue;
        const char *entrelinhamento_bloco = pormenor == 2 ? "type=file;size=" : pormenor == 1 ? "-rw-rw-rw- 1 user user " : "";
        unsigned entrada_CONT_NÚM_8f7753a1 = strlen(entrelinhamento_bloco); memcpy(Transferir_Estado + capacidadeUsada, entrelinhamento_bloco, entrada_CONT_NÚM_8f7753a1); capacidadeUsada += entrada_CONT_NÚM_8f7753a1;
        if (pormenor) valorNumérico(tamanhoDaEntradaJava(índiceOrdinal), (char *)Transferir_Estado, &capacidadeUsada);
        const char *valorDoSufixo = pormenor == 2 ? "; " : pormenor == 1 ? " Jan 01 00:00 " : "";
        entrada_CONT_NÚM_8f7753a1 = strlen(valorDoSufixo); memcpy(Transferir_Estado + capacidadeUsada, valorDoSufixo, entrada_CONT_NÚM_8f7753a1); capacidadeUsada += entrada_CONT_NÚM_8f7753a1;
        for (int ordinalInterno = 0; ordinalInterno < item_CONT_NÚM; ordinalInterno++) Transferir_Estado[capacidadeUsada++] = byteDaEntradaJava(índiceOrdinal,ordinalInterno);
        Transferir_Estado[capacidadeUsada++] = '\r'; Transferir_Estado[capacidadeUsada++] = '\n';
    }
}
static void Preparar_manual_conexão(int foiEstendido) {
    if (tarefaEmExecução) { resposta("450 Transfer in progress\r\n"); return; }
    Pare_Transferir(); manual_conexão = Criar_soquete_empresa(1);
    if (manual_conexão >= 0) reutilizarEndereçoDoSocket(manual_conexão);
    unsigned número_da_porta = 50000 + Avançar_número_da_porta++ % 8;
    if (manual_conexão < 0 || NET_BIND(manual_conexão, leitura_rede_Status(0,0), número_da_porta) || NET_escutar(manual_conexão)) {
        Pare_Transferir(); resposta("425 Cannot open passive listener\r\n"); return;
    }
    char réplica[96]; const char *entrelinhamento_bloco = foiEstendido ? "229 Entering Extended Passive Mode (|||" : "227 Entering Passive Mode (";
    unsigned item_CONT_NÚM = strlen(entrelinhamento_bloco); memcpy(réplica, entrelinhamento_bloco, item_CONT_NÚM);
    if (foiEstendido) { valorNumérico(número_da_porta, réplica, &item_CONT_NÚM); réplica[item_CONT_NÚM++] = '|'; }
    else {
        uint32_t Endereço=leitura_rede_Status(0,0);
        for (int cargo_ÍNDICE=24;cargo_ÍNDICE>=0;cargo_ÍNDICE-=8) { valorNumérico((Endereço>>cargo_ÍNDICE)&255,réplica,&item_CONT_NÚM);réplica[item_CONT_NÚM++]=','; }
        valorNumérico(número_da_porta / 256, réplica, &item_CONT_NÚM); réplica[item_CONT_NÚM++] = ','; valorNumérico(número_da_porta % 256, réplica, &item_CONT_NÚM);
    }
    réplica[item_CONT_NÚM++] = ')'; réplica[item_CONT_NÚM++] = '\r'; réplica[item_CONT_NÚM++] = '\n'; réplica[item_CONT_NÚM] = 0; resposta(réplica);
}
static void comando(void) {
    linha_de_entrada[linha_dimensionar] = 0;
    char *argumentosAdicionais = linha_de_entrada; while (*argumentosAdicionais && *argumentosAdicionais != ' ') { if (*argumentosAdicionais >= 'a' && *argumentosAdicionais <= 'z') *argumentosAdicionais -= 32; argumentosAdicionais++; }
    if (*argumentosAdicionais) *argumentosAdicionais++ = 0; while (*argumentosAdicionais == ' ') argumentosAdicionais++;
    if (têmIgualValor(linha_de_entrada, "QUIT")) { Pare_Transferir(); resposta("221 Goodbye\r\n"); encerrar_app = 1; return; }
    if (têmIgualValor(linha_de_entrada, "NOOP")) { resposta("200 OK\r\n"); return; }
    if (têmIgualValor(linha_de_entrada, "SYST")) { resposta("215 UNIX Type: L8\r\n"); return; }
    if (têmIgualValor(linha_de_entrada, "FEAT")) { resposta("211-Features\r\n UTF8\r\n EPSV\r\n SIZE\r\n MLST type*;size*;\r\n211 End\r\n"); return; }
    if (têmIgualValor(linha_de_entrada, "USER")) { sessãoIniciada = 0; usuário_OK = têmIgualValor(argumentosAdicionais, "anonymous") || têmIgualValor(argumentosAdicionais, "jkoros"); resposta(usuário_OK ? "331 Password required\r\n" : "530 Unknown user\r\n"); return; }
    if (têmIgualValor(linha_de_entrada, "PASS")) { sessãoIniciada = usuário_OK; resposta(sessãoIniciada ? "230 Anonymous RAM workspace\r\n" : "530 Send USER first\r\n"); return; }
    if (!sessãoIniciada) { resposta("530 Login first\r\n"); return; }
    if (têmIgualValor(linha_de_entrada, "PWD")) resposta("257 \"/\"\r\n");
    else if (têmIgualValor(linha_de_entrada, "CWD")) resposta(têmIgualValor(argumentosAdicionais, "/") || têmIgualValor(argumentosAdicionais, ".") ? "250 Root directory\r\n" : "550 Root files only\r\n");
    else if (têmIgualValor(linha_de_entrada, "TYPE")) resposta(têmIgualValor(argumentosAdicionais, "I") || têmIgualValor(argumentosAdicionais, "A") ? "200 Type set\r\n" : "504 Unsupported type\r\n");
    else if (têmIgualValor(linha_de_entrada, "OPTS")) resposta(têmIgualValor(argumentosAdicionais, "UTF8 ON") ? "200 UTF8 enabled\r\n" : "501 Unsupported option\r\n");
    else if (têmIgualValor(linha_de_entrada, "PASV")) Preparar_manual_conexão(0);
    else if (têmIgualValor(linha_de_entrada, "EPSV")) { if (*argumentosAdicionais && !têmIgualValor(argumentosAdicionais, "1")) resposta("522 IPv4 only\r\n"); else Preparar_manual_conexão(1); }
    else if (têmIgualValor(linha_de_entrada, "ABOR")) { Pare_Transferir(); resposta("226 Transfer aborted\r\n"); }
    else if (têmIgualValor(linha_de_entrada, "DELE")) { resposta(caminho(argumentosAdicionais) && pk_unlink(Arquivo_entrada_nome) == 0 ? "250 Deleted\r\n" : "550 Cannot delete file\r\n"); }
    else if (têmIgualValor(linha_de_entrada, "LIST") || têmIgualValor(linha_de_entrada, "NLST") || têmIgualValor(linha_de_entrada, "MLSD")) {
        if (tarefaEmExecução) { resposta("450 Transfer in progress\r\n"); return; }
        if (manual_conexão < 0 && dados < 0) { resposta("425 Use PASV or EPSV\r\n"); return; }
        if (*argumentosAdicionais && !têmIgualValor(argumentosAdicionais,"/") && !têmIgualValor(argumentosAdicionais,".") && !têmIgualValor(argumentosAdicionais,"-a") && !têmIgualValor(argumentosAdicionais,"-l") && !têmIgualValor(argumentosAdicionais,"-la")) { resposta("550 Root listing only\r\n"); return; }
        enviar_Lista(têmIgualValor(linha_de_entrada,"MLSD") ? 2 : têmIgualValor(linha_de_entrada,"LIST") ? 1 : 0); tarefaEmExecução = 2;
        resposta("150 Opening directory listing\r\n");
    }
    else if (têmIgualValor(linha_de_entrada, "SIZE")) {
        if (!caminho(argumentosAdicionais)) { resposta("550 Invalid filename\r\n"); return; }
        int identificador_de_arquivo = pk_open(Arquivo_entrada_nome, somente_leitura_VALOR, 0); if (identificador_de_arquivo < 0) { resposta("550 File unavailable\r\n"); return; }
        int Tamanho = pk_size(identificador_de_arquivo); pk_close(identificador_de_arquivo); char réplica[32] = "213 "; unsigned item_CONT_NÚM = 4;
        valorNumérico(Tamanho, réplica, &item_CONT_NÚM); réplica[item_CONT_NÚM++] = '\r'; réplica[item_CONT_NÚM++] = '\n'; réplica[item_CONT_NÚM] = 0; resposta(réplica);
    } else if (têmIgualValor(linha_de_entrada, "STOR") || têmIgualValor(linha_de_entrada, "RETR")) {
        if (tarefaEmExecução) { resposta("450 Transfer in progress\r\n"); return; }
        if (manual_conexão < 0 && dados < 0) { resposta("425 Use PASV or EPSV\r\n"); return; }
        if (!caminho(argumentosAdicionais)) { resposta("550 Invalid filename\r\n"); return; }
        tarefaEmExecução = têmIgualValor(linha_de_entrada, "STOR") ? 1 : 2; capacidadeUsada = quantidadeEnviada = falhou = 0;
        memcpy(Transferir_nome, Arquivo_entrada_nome, strlen(Arquivo_entrada_nome) + 1);
        if (tarefaEmExecução == 2) {
            int identificador_de_arquivo = pk_open(Arquivo_entrada_nome, somente_leitura_VALOR, 0);
            if (identificador_de_arquivo < 0) { tarefaEmExecução = 0; resposta("550 File unavailable\r\n"); return; }
            int item_CONT_NÚM = pk_read(identificador_de_arquivo, Transferir_Estado, sizeof(Transferir_Estado)); pk_close(identificador_de_arquivo);
            if (item_CONT_NÚM < 0) { tarefaEmExecução = 0; resposta("451 Read failed\r\n"); return; } capacidadeUsada = item_CONT_NÚM;
        }
        resposta("150 Opening binary data connection\r\n");
    } else resposta("502 Command not implemented\r\n");
}
void inspecionarTransferênciaDeFicheiros(void) {
    if (porta_de_recepção < 0) return;
    int recebida_conexão = NET_aceitar(porta_de_recepção);
    if (recebida_conexão >= 0) {
        if (visual >= 0) { NET_gravar(recebida_conexão, "421 One session at a time\r\n", 27); Close_rede(recebida_conexão); }
        else { visual = recebida_conexão; Atividade = milissegundosDaPlaca(); resposta("220 jkoros native ARM64 FTP ready\r\n"); }
    }
    if (visual < 0) return;
    if ((uint32_t)(milissegundosDaPlaca() - Atividade) > 60000) { desconectar(); return; }
    if (!encerrar_app) for (unsigned orçamento = 0; orçamento < 256; orçamento++) {
        unsigned char ponto_de_código; int valorDevolvido = NET_leitura(visual, &ponto_de_código, 1);
        if (valorDevolvido == -11) break; if (valorDevolvido <= 0) { desconectar(); return; } Atividade = milissegundosDaPlaca();
        if (ponto_de_código == '\n') { if (linhaInválida) resposta("500 Command too long or invalid\r\n"); else comando(); linha_dimensionar = linhaInválida = 0; if (encerrar_app) break; }
        else if (ponto_de_código != '\r') { if (!ponto_de_código || linha_dimensionar >= sizeof(linha_de_entrada) - 1) linhaInválida = 1; else linha_de_entrada[linha_dimensionar++] = ponto_de_código; }
    }
    if (manual_conexão >= 0 && dados < 0) {
        int valorDevolvido = NET_aceitar(manual_conexão);
        if (valorDevolvido >= 0) {
            if (NET_par_email(valorDevolvido) != NET_par_email(visual)) Close_rede(valorDevolvido);
            else { dados = valorDevolvido; Close_rede(manual_conexão); manual_conexão = -1; Atividade = milissegundosDaPlaca(); }
        }
    }
    if (tarefaEmExecução == 1 && dados >= 0) for (unsigned orçamento = 0; orçamento < 8; orçamento++) {
        unsigned char bloco_de_dados[512]; int item_CONT_NÚM = NET_leitura(dados, bloco_de_dados, sizeof(bloco_de_dados));
        if (item_CONT_NÚM == -11) break;
        if (item_CONT_NÚM < 0) { Pare_Transferir(); resposta("426 Data connection failed\r\n"); break; }
        Atividade = milissegundosDaPlaca();
        if (item_CONT_NÚM == 0) {
            int resultado = -1;
            if (!falhou) {
                int identificador_de_arquivo = pk_open(Transferir_nome, somente_gravação_VALOR | CriarSeAusente | cortar_Sumário, 0600);
                if (identificador_de_arquivo >= 0) { resultado = pk_write(identificador_de_arquivo, Transferir_Estado, capacidadeUsada); pk_close(identificador_de_arquivo); }
            }
            int teveÊxito = !falhou && resultado == (int)capacidadeUsada; Pare_Transferir(); resposta(teveÊxito ? "226 Upload committed to RAM\r\n" : "552 File exceeds RAM limit or storage full\r\n"); break;
        }
        if ((unsigned)item_CONT_NÚM > sizeof(Transferir_Estado) - capacidadeUsada) falhou = 1;
        if (!falhou) { memcpy(Transferir_Estado + capacidadeUsada, bloco_de_dados, item_CONT_NÚM); capacidadeUsada += item_CONT_NÚM; }
    }
    if (tarefaEmExecução == 2 && dados >= 0) {
        int item_CONT_NÚM = NET_gravar(dados, Transferir_Estado + quantidadeEnviada, capacidadeUsada - quantidadeEnviada);
        if (item_CONT_NÚM >= 0) { quantidadeEnviada += item_CONT_NÚM; Atividade = milissegundosDaPlaca(); if (quantidadeEnviada == capacidadeUsada) { Pare_Transferir(); resposta("226 Transfer complete\r\n"); } }
        else if (item_CONT_NÚM != -11) { Pare_Transferir(); resposta("426 Data connection failed\r\n"); }
    }
    if (quantidadeDaRespostaEnviada < resposta_dimensionar) {
        int item_CONT_NÚM = NET_gravar(visual, respostasEnviadas + quantidadeDaRespostaEnviada, resposta_dimensionar - quantidadeDaRespostaEnviada);
        if (item_CONT_NÚM > 0) quantidadeDaRespostaEnviada += item_CONT_NÚM; else if (item_CONT_NÚM != -11) { desconectar(); return; }
    }
    if (quantidadeDaRespostaEnviada == resposta_dimensionar) { resposta_dimensionar = quantidadeDaRespostaEnviada = 0; if (encerrar_app) desconectar(); }
}

extern __typeof__(transferência_de_arquivo_visual) ftp_control __attribute__((alias("transferência_de_arquivo_visual")));
extern __typeof__(inspecionarTransferênciaDeFicheiros) ftp_poll __attribute__((alias("inspecionarTransferênciaDeFicheiros")));
