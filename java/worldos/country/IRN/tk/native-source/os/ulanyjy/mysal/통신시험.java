// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Bitir() {
        int birinji = ulanyjy.aç_Tor(45000);
        if (birinji < 0) { ulanyjy.Ýaz("NETWORK UNAVAILABLE\n"); return 3; }
        int[] maglumat = new int[8];
        boolean 통과 = ulanyjy.aç_Tor(45000) == -98
            && ulanyjy.자료받기(birinji, maglumat, 0) == -11
            && ulanyjy.자료받기(birinji, maglumat, 50) == -110
            && ulanyjy.자료받기(birinji, maglumat, 3000) == -22
            && ulanyjy.iber_maglumat(birinji, 0x0a000202, 9, maglumat, 9) == -90
            && ulanyjy.자료받기(birinji, null, 0) == -14
            && ulanyjy.ýap_Tor(birinji) == 0 && ulanyjy.ýap_Tor(birinji) == -9;
        ulanyjy.Ýaz(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
