// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 shell 내장 ferramentas. */
public final class shell_Ferramentas {
    static int[] dados = new int[16384];
    static int arquivo_de_entrada = -1;
    static int abrir_Arquivo(int argumento_ÍNDICE, int Processo_MODO) {
        int valorProcessado = InterpretadorComandos.caminho(argumento_ÍNDICE); return valorProcessado < 0 ? valorProcessado : FicheirosMemória.Abrir(Processo_MODO);
    }
    static boolean Preparar_entrada(int argumento_ÍNDICE) {
        arquivo_de_entrada = -1;
        if (argumento_ÍNDICE < InterpretadorComandos.token_CONT_NÚM) {
            arquivo_de_entrada = abrir_Arquivo(argumento_ÍNDICE, 0);
            if (arquivo_de_entrada < 0) { InterpretadorComandos.erro(arquivo_de_entrada); return false; }
        }
        return true;
    }
    static int Leitura() {
        if (arquivo_de_entrada >= 3) return FicheirosMemória.Leitura(arquivo_de_entrada);
        while (true) {
            int byte_dados = Quadro.lerDaPortaSérie(); if (byte_dados == -2 || byte_dados == 4) return 256;
            if (byte_dados == 3) { InterpretadorComandos.resultado = 130; return 256; }
            if (byte_dados >= 0) return byte_dados; Quadro.LUCRO_CPU();
        }
    }
    static void Fechar() { if (arquivo_de_entrada >= 3) FicheirosMemória.Fechar(arquivo_de_entrada); arquivo_de_entrada = -1; }
    static void Exibir_VALOR() {
        int últimaPosição = InterpretadorComandos.token_CONT_NÚM == 1 ? 2 : InterpretadorComandos.token_CONT_NÚM;
        for (int argumento_ÍNDICE = 1; argumento_ÍNDICE < últimaPosição; argumento_ÍNDICE++) {
            if (!Preparar_entrada(argumento_ÍNDICE)) continue;
            int byte_dados; while ((byte_dados = Leitura()) != 256 && byte_dados >= 0) Quadro.escreverNaPortaSérie(byte_dados);
            if (byte_dados < 0) InterpretadorComandos.erro(byte_dados); Fechar();
        }
    }
    static void Arquivo_cargo(String Ação_número) {
        if (InterpretadorComandos.token_CONT_NÚM != 2) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: mkdir/rmdir/touch ficheiro\n"); return; }
        int valorProcessado = InterpretadorComandos.caminho(1);
        if (valorProcessado >= 0) {
            if (Ação_número.charAt(0) == 'm') valorProcessado = FicheirosMemória.Criar_Diretório();
            else if (Ação_número.charAt(0) == 'r') valorProcessado = FicheirosMemória.remover_Diretório();
            else { valorProcessado = FicheirosMemória.Abrir(65); if (valorProcessado >= 3) valorProcessado = FicheirosMemória.Fechar(valorProcessado); }
        }
        if (valorProcessado < 0) InterpretadorComandos.erro(valorProcessado);
    }
    static void copiar_VALOR(boolean houveMovimento) {
        if (InterpretadorComandos.token_CONT_NÚM != 3) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: cp/mv original destino_empresa (ficheiro)\n"); return; }
        int valorProcessado = InterpretadorComandos.caminho(1); if (valorProcessado >= 0) valorProcessado = FicheirosMemória.normalizar_VALOR();
        if (valorProcessado < 0) { InterpretadorComandos.erro(valorProcessado); return; }
        int númeroDeOrigem = FicheirosMemória.PROCURAR_entrada(); if (númeroDeOrigem < 0) { InterpretadorComandos.erro(-2); return; }
        int entrada_CONT_NÚM_8f7753a1 = FicheirosMemória.duração_VALOR[númeroDeOrigem]; for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_CONT_NÚM_8f7753a1; Loop_ÍNDICE++) dados[Loop_ÍNDICE] = FicheirosMemória.leitura_dados(númeroDeOrigem, Loop_ÍNDICE);
        valorProcessado = InterpretadorComandos.caminho(2); if (valorProcessado >= 0) valorProcessado = FicheirosMemória.normalizar_VALOR();
        if (valorProcessado < 0) { InterpretadorComandos.erro(valorProcessado); return; }
        if (FicheirosMemória.PROCURAR_entrada() == númeroDeOrigem) { if (!houveMovimento) InterpretadorComandos.erro(-22); return; }
        if (houveMovimento) { valorProcessado = FicheirosMemória.Renomear_entrada(númeroDeOrigem); if (valorProcessado < 0) InterpretadorComandos.erro(valorProcessado); return; }
        int númeroDoFicheiroAberto = FicheirosMemória.Abrir(577); if (númeroDoFicheiroAberto < 0) { InterpretadorComandos.erro(númeroDoFicheiroAberto); return; }
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_CONT_NÚM_8f7753a1; Loop_ÍNDICE++) { valorProcessado = FicheirosMemória.Escrita(númeroDoFicheiroAberto, dados[Loop_ÍNDICE]); if (valorProcessado < 0) { InterpretadorComandos.erro(valorProcessado); break; } }
        FicheirosMemória.Fechar(númeroDoFicheiroAberto);
    }
    static int dígito_VALOR(int argumento_ÍNDICE) {
        if (argumento_ÍNDICE >= InterpretadorComandos.token_CONT_NÚM) return -1;
        int entrada_CONT_NÚM_8f7753a1 = 0; for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < InterpretadorComandos.duração_VALOR[argumento_ÍNDICE]; Loop_ÍNDICE++) { int ponto_de_código = InterpretadorComandos.token_VALOR[InterpretadorComandos.pontoInicial[argumento_ÍNDICE] + Loop_ÍNDICE]; if (ponto_de_código < '0' || ponto_de_código > '9' || entrada_CONT_NÚM_8f7753a1 > 10000) return -1; entrada_CONT_NÚM_8f7753a1 = entrada_CONT_NÚM_8f7753a1 * 10 + ponto_de_código - '0'; } return entrada_CONT_NÚM_8f7753a1;
    }
    static void valorDaContagem() {
        int argumento_ÍNDICE = 1, opçãoEscolhida = 0;
        if (InterpretadorComandos.textoDeIgualdade(1, "-c") || InterpretadorComandos.textoDeIgualdade(1, "-l") || InterpretadorComandos.textoDeIgualdade(1, "-w")) { opçãoEscolhida = InterpretadorComandos.textoDeIgualdade(1, "-c") ? 1 : InterpretadorComandos.textoDeIgualdade(1, "-l") ? 2 : 3; argumento_ÍNDICE++; }
        if (InterpretadorComandos.token_CONT_NÚM > argumento_ÍNDICE + 1) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: wc [-c|-l|-w] [ficheiro]\n"); return; }
        if (!Preparar_entrada(argumento_ÍNDICE)) return;
        int byte_CONT_NÚM = 0, linhasDeTexto = 0, númeroDePalavrasLéxicas = 0, byte_dados; boolean palavraLéxica = false;
        while ((byte_dados = Leitura()) >= 0 && byte_dados != 256) { byte_CONT_NÚM++; if (byte_dados == 10) linhasDeTexto++; boolean ESPAÇO = byte_dados == 32 || byte_dados >= 9 && byte_dados <= 13; if (!ESPAÇO && !palavraLéxica) númeroDePalavrasLéxicas++; palavraLéxica = !ESPAÇO; }
        Fechar(); if (byte_dados < 0) { InterpretadorComandos.erro(byte_dados); return; }
        if (opçãoEscolhida != 0) EntradaSaídaDoTerminal.número(opçãoEscolhida == 1 ? byte_CONT_NÚM : opçãoEscolhida == 2 ? linhasDeTexto : númeroDePalavrasLéxicas);
        else { EntradaSaídaDoTerminal.número(linhasDeTexto); EntradaSaídaDoTerminal.Caracteres(' '); EntradaSaídaDoTerminal.número(númeroDePalavrasLéxicas); EntradaSaídaDoTerminal.Caracteres(' '); EntradaSaídaDoTerminal.número(byte_CONT_NÚM); } EntradaSaídaDoTerminal.Caracteres(10);
    }
    static void PROCURAR_entrada() {
        if (InterpretadorComandos.token_CONT_NÚM < 2 || InterpretadorComandos.token_CONT_NÚM > 3) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: grep 찾을문구 [ficheiro]\n"); return; }
        if (!Preparar_entrada(2)) return;
        int entrada_CONT_NÚM_8f7753a1 = 0, byte_dados, corresponde = 0;
        while (true) {
            byte_dados = Leitura();
            if (byte_dados == 10 || byte_dados == 256 || byte_dados < 0) {
                boolean foiEncontrado = false;
                for (int Loop_ÍNDICE = 0; Loop_ÍNDICE <= entrada_CONT_NÚM_8f7753a1 - InterpretadorComandos.duração_VALOR[1]; Loop_ÍNDICE++) {
                    boolean éOMesmo = true; for (int interna_cargo = 0; interna_cargo < InterpretadorComandos.duração_VALOR[1]; interna_cargo++) if (dados[Loop_ÍNDICE + interna_cargo] != InterpretadorComandos.token_VALOR[InterpretadorComandos.pontoInicial[1] + interna_cargo]) éOMesmo = false;
                    if (éOMesmo) foiEncontrado = true;
                }
                if (foiEncontrado && (entrada_CONT_NÚM_8f7753a1 > 0 || byte_dados == 10)) { for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_CONT_NÚM_8f7753a1; Loop_ÍNDICE++) Quadro.escreverNaPortaSérie(dados[Loop_ÍNDICE]); EntradaSaídaDoTerminal.Caracteres(10); corresponde++; }
                entrada_CONT_NÚM_8f7753a1 = 0; if (byte_dados != 10) break;
            } else if (entrada_CONT_NÚM_8f7753a1 < dados.length) dados[entrada_CONT_NÚM_8f7753a1++] = byte_dados;
            else { InterpretadorComandos.erro(-28); Fechar(); return; }
        }
        Fechar(); if (byte_dados < 0) InterpretadorComandos.erro(byte_dados); else if (InterpretadorComandos.resultado == 0) InterpretadorComandos.resultado = corresponde == 0 ? 1 : 0;
    }
    static void HEAD_VALOR(boolean posiçãoTraseira) {
        int argumento_ÍNDICE = 1, linhasDeTexto = 10;
        if (InterpretadorComandos.textoDeIgualdade(1, "-n")) { linhasDeTexto = dígito_VALOR(2); argumento_ÍNDICE = 3; }
        if (linhasDeTexto < 0 || InterpretadorComandos.token_CONT_NÚM > argumento_ÍNDICE + 1) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: head/tail [-n linhasDeTexto] [ficheiro]\n"); return; }
        if (!Preparar_entrada(argumento_ÍNDICE)) return;
        int entrada_CONT_NÚM_8f7753a1 = 0, byte_dados;
        while ((byte_dados = Leitura()) != 256 && byte_dados >= 0) { if (entrada_CONT_NÚM_8f7753a1 == dados.length) { InterpretadorComandos.erro(-28); Fechar(); return; } dados[entrada_CONT_NÚM_8f7753a1++] = byte_dados; }
        Fechar(); if (byte_dados < 0) { InterpretadorComandos.erro(byte_dados); return; }
        int local_START = 0, encerrar_cargo = entrada_CONT_NÚM_8f7753a1;
        if (linhasDeTexto == 0) return;
        if (posiçãoTraseira) { int total_CONT_NÚM = 0; for (int Loop_ÍNDICE = entrada_CONT_NÚM_8f7753a1 - 2; Loop_ÍNDICE >= 0; Loop_ÍNDICE--) if (dados[Loop_ÍNDICE] == 10 && ++total_CONT_NÚM == linhasDeTexto) { local_START = Loop_ÍNDICE + 1; break; } }
        else { int total_CONT_NÚM = 0; for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_CONT_NÚM_8f7753a1; Loop_ÍNDICE++) if (dados[Loop_ÍNDICE] == 10 && ++total_CONT_NÚM == linhasDeTexto) { encerrar_cargo = Loop_ÍNDICE + 1; break; } }
        for (int Loop_ÍNDICE = local_START; Loop_ÍNDICE < encerrar_cargo; Loop_ÍNDICE++) Quadro.escreverNaPortaSérie(dados[Loop_ÍNDICE]);
    }
    static void gravar_Juntos() {
        boolean Acrescentar = InterpretadorComandos.textoDeIgualdade(1, "-a"); int argumento_ÍNDICE = Acrescentar ? 2 : 1;
        if (InterpretadorComandos.token_CONT_NÚM != argumento_ÍNDICE + 1) { InterpretadorComandos.resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: tee [-a] ficheiro\n"); return; }
        int númeroDoFicheiroAberto = abrir_Arquivo(argumento_ÍNDICE, Acrescentar ? 1089 : 577); if (númeroDoFicheiroAberto < 0) { InterpretadorComandos.erro(númeroDoFicheiroAberto); return; }
        arquivo_de_entrada = -1; int byte_dados;
        while ((byte_dados = Leitura()) != 256 && byte_dados >= 0) { int valorProcessado = FicheirosMemória.Escrita(númeroDoFicheiroAberto, byte_dados); if (valorProcessado < 0) { InterpretadorComandos.erro(valorProcessado); break; } Quadro.escreverNaPortaSérie(byte_dados); }
        FicheirosMemória.Fechar(númeroDoFicheiroAberto);
    }
}
