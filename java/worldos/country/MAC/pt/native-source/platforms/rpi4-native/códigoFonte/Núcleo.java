// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** nativo Java 커널의 Pi4 estado_inicial 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class Núcleo {
    static int[] iteraçõesDaTarefa = new int[3];
    static int[] Tarefa_SUM = new int[3];
    static int Tarefa_ordem;
    static int Tarefa_erro;
    static int aleatório_semente = 17;

    static void verificar(boolean doença, int ÍNDICE) {
        if (!doença) { EntradaSaídaDoTerminal.Escrita("FAIL "); EntradaSaídaDoTerminal.número(ÍNDICE); Quadro.Parar(ÍNDICE); }
    }
    static int branch(int VALOR) {
        switch (VALOR) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int seleçãoDensa(int VALOR) {
        switch (VALOR) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] devolver_MATRIZ(int[] MATRIZ_VALOR) { return MATRIZ_VALOR; }
    static void testarAritmética() {
        int VALOR = aleatório_semente;
        verificar(VALOR * 7 - VALOR == 102 && VALOR / 3 == 5 && VALOR % 3 == 2, 1);
        int mínimoInteiro = 0x80000000, menosUm = -1;
        verificar(mínimoInteiro / menosUm == mínimoInteiro && mínimoInteiro % menosUm == 0, 2);
        verificar(mínimoInteiro + mínimoInteiro == 0 && -mínimoInteiro == mínimoInteiro, 3);
        verificar((-VALOR >> 2) == -5 && (-VALOR >>> 2) == 1073741819 && (VALOR << 33) == 34, 4);
        verificar((byte)(VALOR * 16) == 16 && (short)65535 == -1 && (char)menosUm == 65535, 5);
        int[] MATRIZ_VALOR = new int[5];
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < MATRIZ_VALOR.length; Loop_ÍNDICE++) MATRIZ_VALOR[Loop_ÍNDICE] = Loop_ÍNDICE * VALOR;
        MATRIZ_VALOR[2]++;
        verificar(devolver_MATRIZ(MATRIZ_VALOR) == MATRIZ_VALOR && MATRIZ_VALOR[2] == 35 && MATRIZ_VALOR[4] == 68, 6);
        verificar(branch(VALOR - 117) == 7 && branch(VALOR - 15) == 9 && branch(VALOR) == 3 && seleçãoDensa(VALOR - 15) == 17, 7);
        String texto = "한글 😀";
        verificar(texto.length() == 5 && texto.charAt(0) == '한' && texto.charAt(3) == 0xd83d, 8);
        verificar(Quadro.CPU_permissão_nível() == 1, 9);
        EntradaSaídaDoTerminal.Escrita("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void Tarefas(int ÍNDICE) {
        // LUCRO_CPU 전후 local_Scope 변수가 보존되는지 Verificações: 각 작업은 독립된 computador 스택을 쓴다.
        int local_VALOR = ÍNDICE * 100;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < 10; Loop_ÍNDICE++) {
            if (Tarefa_ordem % 2 + 1 != ÍNDICE) Tarefa_erro++;
            Tarefa_ordem++;
            local_VALOR += Loop_ÍNDICE + ÍNDICE;
            Tarefa_SUM[ÍNDICE] = local_VALOR;
            iteraçõesDaTarefa[ÍNDICE]++;
            Quadro.LUCRO_CPU();
            if (local_VALOR != Tarefa_SUM[ÍNDICE]) Tarefa_erro++;
        }
    }
    static void teste_Tasks() {
        Tarefa_ordem = 0; Tarefa_erro = 0;
        iteraçõesDaTarefa[1] = 0; iteraçõesDaTarefa[2] = 0;
        verificar(Quadro.Criar_Tarefa(1) == 0 && Quadro.Criar_Tarefa(2) == 0, 20);
        int rotação_CONT_NÚM = 0;
        while (Quadro.Tarefa_Estado(1) != 0 || Quadro.Tarefa_Estado(2) != 0) {
            Quadro.LUCRO_CPU();
            verificar(++rotação_CONT_NÚM < 100, 21);
        }
        verificar(iteraçõesDaTarefa[1] == 10 && iteraçõesDaTarefa[2] == 10 && Tarefa_ordem == 20 && Tarefa_erro == 0, 22);
        verificar(Tarefa_SUM[1] == 155 && Tarefa_SUM[2] == 265, 23);
        EntradaSaídaDoTerminal.Escrita("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void retângulo(int posiçãoHorizontal, int Vertical_cargo, int valorDaLargura, int altura_VALOR, int valorDaCor) {
        for (int Y_coordenada = Vertical_cargo; Y_coordenada < Vertical_cargo + altura_VALOR; Y_coordenada++)
            for (int coordenada_X = posiçãoHorizontal; coordenada_X < posiçãoHorizontal + valorDaLargura; coordenada_X++) Quadro.escreverPíxelNoEcrã(coordenada_X, Y_coordenada, valorDaCor);
    }
    static void tela() {
        if (Quadro.Preparar_tela() == 0) { EntradaSaídaDoTerminal.Escrita("FRAMEBUFFER unavailable\n"); return; }
        retângulo(0, 0, Quadro.larguraDoEcrã(), Quadro.tela_altura(), 0x302018);
        retângulo(40, 40, 560, 400, 0xefe8e2);
        retângulo(40, 40, 560, 40, 0x905020);
        retângulo(60, 110, 240, 140, 0x90b050);
        retângulo(320, 110, 260, 140, 0xd0a040);
        retângulo(60, 290, 520, 120, 0xd8d0c8);
        EntradaSaídaDoTerminal.Escrita("FRAMEBUFFER PASS "); EntradaSaídaDoTerminal.número(Quadro.larguraDoEcrã()); EntradaSaídaDoTerminal.Caracteres('x');
        EntradaSaídaDoTerminal.número(Quadro.tela_altura()); EntradaSaídaDoTerminal.Escrita(" RGB32 (drawing only)\n");
    }
    static void teste_C() {
        int resultado = Quadro.testarCpp();
        verificar(resultado == 0, 100 + resultado);
        EntradaSaídaDoTerminal.Escrita("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void testarProgramasDoUtilizador() {
        verificar(Quadro.cheque_usuário_app() == 0, 200);
        EntradaSaídaDoTerminal.Escrita("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int resultadoInicial = Quadro.executar_usuário_app(0);
        if (resultadoInicial != 0) { EntradaSaídaDoTerminal.Escrita("USER DEMO RESULT "); EntradaSaídaDoTerminal.número(resultadoInicial); EntradaSaídaDoTerminal.Caracteres(10); }
        verificar(resultadoInicial == 0, 201);
        EntradaSaídaDoTerminal.Escrita("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] valoresEsperados = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int ÍNDICE = 0; ÍNDICE < valoresEsperados.length; ÍNDICE++) {
            EntradaSaídaDoTerminal.Escrita("USER CHECK "); EntradaSaídaDoTerminal.número(ÍNDICE); EntradaSaídaDoTerminal.Caracteres(10);
            int resultado = Quadro.executar_usuário_app(ÍNDICE + 1);
            if (resultado != valoresEsperados[ÍNDICE]) { EntradaSaídaDoTerminal.Escrita("USER RESULT "); EntradaSaídaDoTerminal.número(resultado); EntradaSaídaDoTerminal.Caracteres(10); }
            verificar(resultado == valoresEsperados[ÍNDICE], 210 + ÍNDICE);
        }
        verificar(Quadro.executar_usuário_app(0) == 0, 220);
        EntradaSaídaDoTerminal.Escrita("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void teste_Rede() {
        int resultado = Quadro.executar_usuário_app(9);
        if (resultado != 0) { EntradaSaídaDoTerminal.Escrita("UDP RESULT "); EntradaSaídaDoTerminal.número(resultado); EntradaSaídaDoTerminal.Caracteres(10); }
        verificar(resultado == 0, 230);
    }
    static void msinfo32_exe() {
        EntradaSaídaDoTerminal.Escrita("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        EntradaSaídaDoTerminal.Escrita("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        EntradaSaídaDoTerminal.Escrita("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        EntradaSaídaDoTerminal.Escrita("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        EntradaSaídaDoTerminal.Escrita("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void iniciar() {
        EntradaSaídaDoTerminal.Escrita("WorldOS pt · Olá · 😀\n");
        testarAritmética();
        teste_C();
        teste_Tasks();
        tela();
        testarProgramasDoUtilizador();
        teste_Rede();
        EntradaSaídaDoTerminal.Escrita("NATIVE READY\n");
        InterpretadorComandos.Executar_comando();
    }
}
