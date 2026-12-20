// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Pokreni() {
        int prvi = korisnik.kreirati_Mreža(45000);
        if (prvi < 0) { korisnik.Piši("NETWORK UNAVAILABLE\n"); return 3; }
        int[] podaci = new int[8];
        boolean proslijediti_VALUE = korisnik.kreirati_Mreža(45000) == -98
            && korisnik.자료받기(prvi, podaci, 0) == -11
            && korisnik.자료받기(prvi, podaci, 50) == -110
            && korisnik.자료받기(prvi, podaci, 3000) == -22
            && korisnik.poslati_podaci(prvi, 0x0a000202, 9, podaci, 9) == -90
            && korisnik.자료받기(prvi, null, 0) == -14
            && korisnik.zatvoriti_Mreža(prvi) == 0 && korisnik.zatvoriti_Mreža(prvi) == -9;
        korisnik.Piši(proslijediti_VALUE ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return proslijediti_VALUE ? 0 : 1;
    }
}
