// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class Calcolo {
    static int totale_VALORE(int estremoFinale) {
        int risultato = 0;
        for (int INDICE = 1; INDICE <= estremoFinale; INDICE++) risultato += INDICE;
        return risultato;
    }

    public static int avvia() {
        int[] insiemeDiValori = new int[3];
        insiemeDiValori[0] = totale_VALORE(10);
        insiemeDiValori[1] = -7 / 3;
        insiemeDiValori[2] = "한글".length();
        return insiemeDiValori[0] == 55 && insiemeDiValori[1] == -2 && insiemeDiValori[2] == 2 ? 0 : 1;
    }
}
