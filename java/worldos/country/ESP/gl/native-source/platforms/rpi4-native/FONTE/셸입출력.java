// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 파이프는 16 KiB씩 순서대로 실행한다. 프로세스/동시 파이프를 흉내 내지 않는다. */
public final class 셸입출력 {
    static int[] 입력자료 = new int[16384], 출력자료 = new int[16384];
    static int 입력길이, 입력위치, 출력길이, ficheiro_de_entrada = -1, Ficheiro_de_saída = -1;
    static boolean 파이프입력, 파이프출력;
    static int erro_VALOR;
    static boolean Permitir_interactivo = true;
    public static int Tecnoloxía_da_información_TI_interactivo() { return Permitir_interactivo && ficheiro_de_entrada < 3 && Ficheiro_de_saída < 3 && !파이프입력 && !파이프출력 ? 1 : 0; }
    public static int Saída(int Canle_VALOR, int VALOR) {
        if (Canle_VALOR != 1) return 0;
        if (Ficheiro_de_saída >= 3) { int 처리값 = Memoria_Ficheiros.Escritura(Ficheiro_de_saída, VALOR); if (처리값 < 0) erro_VALOR = 처리값; return 1; }
        if (!파이프출력) return 0;
        if (출력길이 == 출력자료.length) erro_VALOR = -28;
        else 출력자료[출력길이++] = VALOR;
        return 1;
    }
    public static int Entrada() {
        if (ficheiro_de_entrada >= 3) { int 처리값 = Memoria_Ficheiros.Lectura(ficheiro_de_entrada); return 처리값 == 256 ? -2 : 처리값; }
        if (파이프입력) return 입력위치 < 입력길이 ? 입력자료[입력위치++] : -2;
        return -3; // UART로 Adiante_VALOR
    }
    static void Executar_2(boolean espazamento_entre_liñas_barra_vertical, boolean 뒤파이프) {
        파이프입력 = espazamento_entre_liñas_barra_vertical; 파이프출력 = 뒤파이프;
        입력위치 = 0; 출력길이 = 0; ficheiro_de_entrada = -1; Ficheiro_de_saída = -1; erro_VALOR = 0;
    }
    static void 끝() {
        Panel.입출력전환(0);
        if (ficheiro_de_entrada >= 3) Memoria_Ficheiros.Pechar(ficheiro_de_entrada);
        if (Ficheiro_de_saída >= 3) Memoria_Ficheiros.Pechar(Ficheiro_de_saída);
        if (파이프출력) { 입력길이 = 출력길이; for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < 출력길이; Loop_ÍNDICE++) 입력자료[Loop_ÍNDICE] = 출력자료[Loop_ÍNDICE]; }
        ficheiro_de_entrada = -1; Ficheiro_de_saída = -1; 파이프입력 = false; 파이프출력 = false;
    }
}
