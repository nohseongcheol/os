// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** real_dados arranque_da_máquina estadoPosterior 호출되는 Java ponto_de_entrada. JVM과 host 운영체제에 의존하지 않는다. */
public final class Núcleo {
    static int total_VALOR(int extremidadeFinal) {
        int SUM_VALOR = 0;
        for (int ÍNDICE = 1; ÍNDICE <= extremidadeFinal; ÍNDICE++) SUM_VALOR += ÍNDICE;
        return SUM_VALOR;
    }

    static boolean testes() {
        int[] conjuntoDeValores = new int[4];
        conjuntoDeValores[2] = total_VALOR(10);
        int negativo_VALOR = -7;
        int valorMínimo = 0x80000000;
        int Divisão_RC = -1;
        int ÍNDICE = Memória_região.alocar_Armazenamento();
        boolean valorDaPassagem = conjuntoDeValores[0] == 0 && conjuntoDeValores[2] == 55 && conjuntoDeValores.length == 4
            && negativo_VALOR / 3 == -2 && negativo_VALOR % 3 == -1 && valorMínimo / Divisão_RC == valorMínimo
            && valorMínimo % Divisão_RC == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && ÍNDICE >= 0 && Memória_região.devolver_RC(ÍNDICE) && !Memória_região.devolver_RC(ÍNDICE);
        SMS_Terminal.Escrita(valorDaPassagem ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return valorDaPassagem;
    }

    public static void iniciar() {
        SMS_Terminal.Preparar();
        SMS_Terminal.Escrita("JKOROS NATIVE JAVA\n");
        SMS_Terminal.Escrita("Java 기계어 kernel_VALOR iniciar\n");
        if (celular_VALOR.marcaDeInicialização() != 0x2badb002) {
            SMS_Terminal.Escrita("BAD MULTIBOOT MAGIC\n");
            celular_VALOR.pararExecução();
        }
        if (!testes()) celular_VALOR.pararExecução();
        if (Memória_região.MAIÚSCULA_Memória_dimensionar() < 15360) {
            SMS_Terminal.Escrita("At least 16 MiB RAM required\n");
            celular_VALOR.pararExecução();
        }
        celular_VALOR.Preparar_usuário_app();
        SMS_Terminal.Escrita("USER ELF: ring 3 / paging / int 0x80\n");
        rede_driver.Preparar();
        rede_pilha.TIRAR_Processo();
        Memória_sistema_de_arquivos.Preparar();
        preservarArquivo.Preparar();
        InterpretadorComandos.iniciar();
    }
}
