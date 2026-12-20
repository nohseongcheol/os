// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class Cálculo {
    static int total_VALOR(int extremidadeFinal) {
        int resultado = 0;
        for (int ÍNDICE = 1; ÍNDICE <= extremidadeFinal; ÍNDICE++) resultado += ÍNDICE;
        return resultado;
    }

    public static int iniciar() {
        int[] conjuntoDeValores = new int[3];
        conjuntoDeValores[0] = total_VALOR(10);
        conjuntoDeValores[1] = -7 / 3;
        conjuntoDeValores[2] = "한글".length();
        return conjuntoDeValores[0] == 55 && conjuntoDeValores[1] == -2 && conjuntoDeValores[2] == 2 ? 0 : 1;
    }
}
