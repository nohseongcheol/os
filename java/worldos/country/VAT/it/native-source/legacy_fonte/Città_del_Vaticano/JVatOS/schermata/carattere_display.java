// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.schermata;

import java.util.Arrays;

/** VGA Caratteri 방식과 같은 80x25 Caratteri schermata 모형이다. */
public final class carattere_display {
    public static final int larghezza = 80;
    public static final int altezza_VALORE = 25;
    private final char[] valoriDeiCaratteri = new char[larghezza * altezza_VALORE];
    private int posizioneOrizzontale;
    private int Verticale_funzione;

    public carattere_display() {
        cancellare_voce();
    }

    public void uscitaTesto(String Contenuto_VALORE) {
        for (int INDICE = 0; INDICE < Contenuto_VALORE.length(); INDICE++) {
            char Caratteri = Contenuto_VALORE.charAt(INDICE);
            if (Caratteri == '\n') {
                posizioneOrizzontale = 0;
                Verticale_funzione++;
            } else {
                stampare_carattere(posizioneOrizzontale++, Verticale_funzione, Caratteri);
            }
            if (posizioneOrizzontale >= larghezza) {
                posizioneOrizzontale = 0;
                Verticale_funzione++;
            }
            if (Verticale_funzione >= altezza_VALORE) {
                Scorri_verso_l_alto();
            }
        }
    }

    public char Caratteri(int posizioneOrizzontale, int Verticale_funzione) {
        verificare_funzione(posizioneOrizzontale, Verticale_funzione);
        return valoriDeiCaratteri[Verticale_funzione * larghezza + posizioneOrizzontale];
    }

    public void cancellare_voce() {
        Arrays.fill(valoriDeiCaratteri, ' ');
        posizioneOrizzontale = 0;
        Verticale_funzione = 0;
    }

    private void stampare_carattere(int posizioneOrizzontale, int Verticale_funzione, char Caratteri) {
        verificare_funzione(posizioneOrizzontale, Verticale_funzione);
        valoriDeiCaratteri[Verticale_funzione * larghezza + posizioneOrizzontale] = Caratteri;
    }

    private void Scorri_verso_l_alto() {
        System.arraycopy(valoriDeiCaratteri, larghezza, valoriDeiCaratteri, 0, larghezza * (altezza_VALORE - 1));
        Arrays.fill(valoriDeiCaratteri, larghezza * (altezza_VALORE - 1), valoriDeiCaratteri.length, ' ');
        Verticale_funzione = altezza_VALORE - 1;
    }

    private void verificare_funzione(int posizioneOrizzontale, int Verticale_funzione) {
        if (posizioneOrizzontale < 0 || posizioneOrizzontale >= larghezza || Verticale_funzione < 0 || Verticale_funzione >= altezza_VALORE) {
            throw new IllegalArgumentException("schermata 위치가 올바르지 않습니다.");
        }
    }
}

