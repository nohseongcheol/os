// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int whakahaere() {
        int tuatahi = kaiwhakamahi.tiwhikete_whatunga(45000);
        if (tuatahi < 0) { kaiwhakamahi.Tuhia("NETWORK UNAVAILABLE\n"); return 3; }
        int[] raraunga = new int[8];
        boolean whakawhiti_uara = kaiwhakamahi.tiwhikete_whatunga(45000) == -98
            && kaiwhakamahi.자료받기(tuatahi, raraunga, 0) == -11
            && kaiwhakamahi.자료받기(tuatahi, raraunga, 50) == -110
            && kaiwhakamahi.자료받기(tuatahi, raraunga, 3000) == -22
            && kaiwhakamahi.tuku_raraunga(tuatahi, 0x0a000202, 9, raraunga, 9) == -90
            && kaiwhakamahi.자료받기(tuatahi, null, 0) == -14
            && kaiwhakamahi.kati_whatunga(tuatahi) == 0 && kaiwhakamahi.kati_whatunga(tuatahi) == -9;
        kaiwhakamahi.Tuhia(whakawhiti_uara ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return whakawhiti_uara ? 0 : 1;
    }
}
