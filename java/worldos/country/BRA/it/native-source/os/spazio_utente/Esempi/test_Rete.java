// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class test_Rete {
    public static int avvia() {
        int primo = spazio_utente.aperto_rete(45000);
        if (primo < 0) { spazio_utente.Scrittura("NETWORK UNAVAILABLE\n"); return 3; }
        int[] dati = new int[8];
        boolean passare_VALORE = spazio_utente.aperto_rete(45000) == -98
            && spazio_utente.ricevere_dati(primo, dati, 0) == -11
            && spazio_utente.ricevere_dati(primo, dati, 50) == -110
            && spazio_utente.ricevere_dati(primo, dati, 3000) == -22
            && spazio_utente.inviare_dati(primo, 0x0a000202, 9, dati, 9) == -90
            && spazio_utente.ricevere_dati(primo, null, 0) == -14
            && spazio_utente.Chiudi_rete(primo) == 0 && spazio_utente.Chiudi_rete(primo) == -9;
        spazio_utente.Scrittura(passare_VALORE ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return passare_VALORE ? 0 : 1;
    }
}
