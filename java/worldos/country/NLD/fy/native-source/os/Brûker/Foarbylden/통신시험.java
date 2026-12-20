// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Start() {
        int earst = Brûker.통신열기(45000);
        if (earst < 0) { Brûker.Skriuwe("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Brûker.통신열기(45000) == -98
            && Brûker.자료받기(earst, 자료, 0) == -11
            && Brûker.자료받기(earst, 자료, 50) == -110
            && Brûker.자료받기(earst, 자료, 3000) == -22
            && Brûker.자료보내기(earst, 0x0a000202, 9, 자료, 9) == -90
            && Brûker.자료받기(earst, null, 0) == -14
            && Brûker.통신닫기(earst) == 0 && Brûker.통신닫기(earst) == -9;
        Brûker.Skriuwe(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
