// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.tela;

import java.util.Arrays;

/** VGA Caracteres 방식과 같은 80x25 Caracteres tela 모형이다. */
public final class caractere_visor {
    public static final int valorDaLargura = 80;
    public static final int altura_VALOR = 25;
    private final char[] valoresDeCaracteres = new char[valorDaLargura * altura_VALOR];
    private int posiçãoHorizontal;
    private int Vertical_cargo;

    public caractere_visor() {
        apagar_entrada();
    }

    public void saídaTexto(String Conteúdo_VALOR) {
        for (int ÍNDICE = 0; ÍNDICE < Conteúdo_VALOR.length(); ÍNDICE++) {
            char Caracteres = Conteúdo_VALOR.charAt(ÍNDICE);
            if (Caracteres == '\n') {
                posiçãoHorizontal = 0;
                Vertical_cargo++;
            } else {
                imprimir_caractere(posiçãoHorizontal++, Vertical_cargo, Caracteres);
            }
            if (posiçãoHorizontal >= valorDaLargura) {
                posiçãoHorizontal = 0;
                Vertical_cargo++;
            }
            if (Vertical_cargo >= altura_VALOR) {
                Scroll_up();
            }
        }
    }

    public char Caracteres(int posiçãoHorizontal, int Vertical_cargo) {
        verificar_cargo(posiçãoHorizontal, Vertical_cargo);
        return valoresDeCaracteres[Vertical_cargo * valorDaLargura + posiçãoHorizontal];
    }

    public void apagar_entrada() {
        Arrays.fill(valoresDeCaracteres, ' ');
        posiçãoHorizontal = 0;
        Vertical_cargo = 0;
    }

    private void imprimir_caractere(int posiçãoHorizontal, int Vertical_cargo, char Caracteres) {
        verificar_cargo(posiçãoHorizontal, Vertical_cargo);
        valoresDeCaracteres[Vertical_cargo * valorDaLargura + posiçãoHorizontal] = Caracteres;
    }

    private void Scroll_up() {
        System.arraycopy(valoresDeCaracteres, valorDaLargura, valoresDeCaracteres, 0, valorDaLargura * (altura_VALOR - 1));
        Arrays.fill(valoresDeCaracteres, valorDaLargura * (altura_VALOR - 1), valoresDeCaracteres.length, ' ');
        Vertical_cargo = altura_VALOR - 1;
    }

    private void verificar_cargo(int posiçãoHorizontal, int Vertical_cargo) {
        if (posiçãoHorizontal < 0 || posiçãoHorizontal >= valorDaLargura || Vertical_cargo < 0 || Vertical_cargo >= altura_VALOR) {
            throw new IllegalArgumentException("tela 위치가 올바르지 않습니다.");
        }
    }
}

