// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 shell Estado_VALOR. ficheiro 저장소는 공유하고 caminho/variável_VALOR/LOG_linha/입력은 분리한다. */
public final class janela_sessão {
    static int[] preservarValor = new int[4 * 30000], Preparar = new int[4];
    static int em_dia_item, posição;
    static boolean lerContinuação;
    static void MATRIZ_VALOR(int[] dados, boolean Store_VALOR) {
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < dados.length; Loop_ÍNDICE++) { if (Store_VALOR) preservarValor[posição++] = dados[Loop_ÍNDICE]; else dados[Loop_ÍNDICE] = preservarValor[posição++]; }
    }
    static int VALOR(int dados_VALOR, boolean jáArmazenado) { if (jáArmazenado) { preservarValor[posição++] = dados_VALOR; return dados_VALOR; } return preservarValor[posição++]; }
    static void busca_cargo(int posiçãoPreservada, boolean jáArmazenado) {
        posição = posiçãoPreservada * 30000;
        MATRIZ_VALOR(FicheirosMemória.em_dia_item, jáArmazenado); FicheirosMemória.em_dia_duração = VALOR(FicheirosMemória.em_dia_duração, jáArmazenado);
        MATRIZ_VALOR(shell_sintaxe.variável_nome, jáArmazenado); MATRIZ_VALOR(shell_sintaxe.variável_dados, jáArmazenado); MATRIZ_VALOR(shell_sintaxe.comprimentoDoNome, jáArmazenado); MATRIZ_VALOR(shell_sintaxe.VALOR_duração, jáArmazenado);
        shell_sintaxe.Estado_VALOR = VALOR(shell_sintaxe.Estado_VALOR, jáArmazenado);
        MATRIZ_VALOR(editor_de_linha.LOG_linha, jáArmazenado); MATRIZ_VALOR(editor_de_linha.LOG_duração, jáArmazenado); MATRIZ_VALOR(editor_de_linha.Store_VALOR, jáArmazenado); MATRIZ_VALOR(InterpretadorComandos.linha_de_entrada, jáArmazenado);
        editor_de_linha.LOG_CONT_NÚM = VALOR(editor_de_linha.LOG_CONT_NÚM, jáArmazenado); editor_de_linha.LOG_linha_encerrar = VALOR(editor_de_linha.LOG_linha_encerrar, jáArmazenado);
        editor_de_linha.busca_VALOR = VALOR(editor_de_linha.busca_VALOR, jáArmazenado); editor_de_linha.comprimentoGuardado = VALOR(editor_de_linha.comprimentoGuardado, jáArmazenado);
        editor_de_linha.Tamanho = VALOR(editor_de_linha.Tamanho, jáArmazenado); editor_de_linha.cursor_VALOR = VALOR(editor_de_linha.cursor_VALOR, jáArmazenado); editor_de_linha.START_janela = VALOR(editor_de_linha.START_janela, jáArmazenado);
        Preparar[posiçãoPreservada] = 1;
    }
    static void Processo_VALOR_entrada() {
        int Evento_número = Quadro.terminal(12); if (Evento_número == 0) return;
        busca_cargo(em_dia_item, true);
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < 4; Loop_ÍNDICE++) {
            if ((Evento_número & (1 << (8 + Loop_ÍNDICE))) != 0) { Quadro.visual_usuário_app(32 + Loop_ÍNDICE); Preparar[Loop_ÍNDICE] = 0; }
            if ((Evento_número & (1 << (4 + Loop_ÍNDICE))) != 0 && Loop_ÍNDICE != em_dia_item) Preparar[Loop_ÍNDICE] = 0;
        }
        int Avançar_cargo = (Evento_número & 15) - 1; if (Avançar_cargo < 0) Avançar_cargo = 0;
        if (Preparar[Avançar_cargo] == 0) for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < 30000; Loop_ÍNDICE++) preservarValor[Avançar_cargo * 30000 + Loop_ÍNDICE] = 0;
        em_dia_item = Avançar_cargo; busca_cargo(em_dia_item, false); Quadro.terminal(100 + em_dia_item); lerContinuação = true;
        EntradaSaídaDoTerminal.Escrita("\nTERMINAL FOCUS "); EntradaSaídaDoTerminal.número(em_dia_item + 1); EntradaSaídaDoTerminal.Caracteres(10);
    }
    static boolean CV_execução() {
        if (Quadro.visual_usuário_app(16 + em_dia_item) == 0) return false;
        EntradaSaídaDaShell.Permitir_interativo = true; EntradaSaídaDaShell.iniciar(false, false); Quadro.comutarEntradaSaída(1);
        int valorProcessado = Quadro.visual_usuário_app(em_dia_item); EntradaSaídaDaShell.extremidadeFinal();
        if (valorProcessado != -1005) { lerContinuação = false; shell_sintaxe.Estado_VALOR = valorProcessado < 0 ? 126 : valorProcessado; EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); Quadro.terminal(3); }
        return true;
    }
}
