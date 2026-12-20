// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class EntradaSaídaDoTerminal {
    static void Caracteres(int VALOR) {
        if (VALOR < 0x80) Quadro.escreverNaPortaSérie(VALOR);
        else if (VALOR < 0x800) {
            Quadro.escreverNaPortaSérie(0xc0 | (VALOR >> 6)); Quadro.escreverNaPortaSérie(0x80 | (VALOR & 63));
        } else if (VALOR < 0x10000) {
            Quadro.escreverNaPortaSérie(0xe0 | (VALOR >> 12)); Quadro.escreverNaPortaSérie(0x80 | ((VALOR >> 6) & 63)); Quadro.escreverNaPortaSérie(0x80 | (VALOR & 63));
        } else {
            Quadro.escreverNaPortaSérie(0xf0 | (VALOR >> 18)); Quadro.escreverNaPortaSérie(0x80 | ((VALOR >> 12) & 63));
            Quadro.escreverNaPortaSérie(0x80 | ((VALOR >> 6) & 63)); Quadro.escreverNaPortaSérie(0x80 | (VALOR & 63));
        }
    }
    static void Escrita(String texto) {
        for (int ÍNDICE = 0; ÍNDICE < texto.length(); ÍNDICE++) {
            int VALOR = texto.charAt(ÍNDICE);
            if (VALOR >= 0xd800 && VALOR <= 0xdbff && ÍNDICE + 1 < texto.length()) {
                int valorDoFundo = texto.charAt(ÍNDICE + 1);
                if (valorDoFundo >= 0xdc00 && valorDoFundo <= 0xdfff) {
                    VALOR = 0x10000 + ((VALOR - 0xd800) << 10) + valorDoFundo - 0xdc00; ÍNDICE++;
                }
            }
            if (VALOR >= 0xd800 && VALOR <= 0xdfff) VALOR = 0xfffd;
            Caracteres(VALOR);
        }
    }
    static void número(int VALOR) {
        if (VALOR < 0) Caracteres('-'); else VALOR = -VALOR;
        int cargo_ÍNDICE = 1000000000;
        boolean iniciar = false;
        while (cargo_ÍNDICE > 0) {
            int dígito_VALOR = -(VALOR / cargo_ÍNDICE);
            if (dígito_VALOR != 0 || iniciar || cargo_ÍNDICE == 1) { Caracteres('0' + dígito_VALOR); iniciar = true; }
            VALOR %= cargo_ÍNDICE; cargo_ÍNDICE /= 10;
        }
    }
}
