// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Ruli() {
        int unua = Uzanto.통신열기(45000);
        if (unua < 0) { Uzanto.Skribo("NETWORK UNAVAILABLE\n"); return 3; }
        int[] datumo = new int[8];
        boolean 통과 = Uzanto.통신열기(45000) == -98
            && Uzanto.자료받기(unua, datumo, 0) == -11
            && Uzanto.자료받기(unua, datumo, 50) == -110
            && Uzanto.자료받기(unua, datumo, 3000) == -22
            && Uzanto.자료보내기(unua, 0x0a000202, 9, datumo, 9) == -90
            && Uzanto.자료받기(unua, null, 0) == -14
            && Uzanto.통신닫기(unua) == 0 && Uzanto.통신닫기(unua) == -9;
        Uzanto.Skribo(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
