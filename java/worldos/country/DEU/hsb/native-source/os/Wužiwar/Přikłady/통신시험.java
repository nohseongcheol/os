// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int 시작() {
        int prěni = Wužiwar.통신열기(45000);
        if (prěni < 0) { Wužiwar.Pisać("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Wužiwar.통신열기(45000) == -98
            && Wužiwar.자료받기(prěni, 자료, 0) == -11
            && Wužiwar.자료받기(prěni, 자료, 50) == -110
            && Wužiwar.자료받기(prěni, 자료, 3000) == -22
            && Wužiwar.자료보내기(prěni, 0x0a000202, 9, 자료, 9) == -90
            && Wužiwar.자료받기(prěni, null, 0) == -14
            && Wužiwar.통신닫기(prěni) == 0 && Wužiwar.통신닫기(prěni) == -9;
        Wužiwar.Pisać(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
