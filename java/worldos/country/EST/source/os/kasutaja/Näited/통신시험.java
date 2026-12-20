// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Käivita_2() {
        int esimene = kasutaja.avama_võrk(45000);
        if (esimene < 0) { kasutaja.Kirjutamine("NETWORK UNAVAILABLE\n"); return 3; }
        int[] andmed = new int[8];
        boolean edastama_VALUE = kasutaja.avama_võrk(45000) == -98
            && kasutaja.saama_andmed(esimene, andmed, 0) == -11
            && kasutaja.saama_andmed(esimene, andmed, 50) == -110
            && kasutaja.saama_andmed(esimene, andmed, 3000) == -22
            && kasutaja.saatma_andmed(esimene, 0x0a000202, 9, andmed, 9) == -90
            && kasutaja.saama_andmed(esimene, null, 0) == -14
            && kasutaja.Sule_võrk(esimene) == 0 && kasutaja.Sule_võrk(esimene) == -9;
        kasutaja.Kirjutamine(edastama_VALUE ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return edastama_VALUE ? 0 : 1;
    }
}
