// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int koristiti() {
        int prvi = korisnik.otvoren_Mreža(45000);
        if (prvi < 0) { korisnik.쓰기("NETWORK UNAVAILABLE\n"); return 3; }
        int[] podaci = new int[8];
        boolean prebaciti_VALUE = korisnik.otvoren_Mreža(45000) == -98
            && korisnik.primiti_podaci(prvi, podaci, 0) == -11
            && korisnik.primiti_podaci(prvi, podaci, 50) == -110
            && korisnik.primiti_podaci(prvi, podaci, 3000) == -22
            && korisnik.poslati_podaci(prvi, 0x0a000202, 9, podaci, 9) == -90
            && korisnik.primiti_podaci(prvi, null, 0) == -14
            && korisnik.Zatvori_Mreža(prvi) == 0 && korisnik.Zatvori_Mreža(prvi) == -9;
        korisnik.쓰기(prebaciti_VALUE ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return prebaciti_VALUE ? 0 : 1;
    }
}
