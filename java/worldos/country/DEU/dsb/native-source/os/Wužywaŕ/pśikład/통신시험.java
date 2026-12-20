// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int 시작() {
        int prědny = Wužywaŕ.통신열기(45000);
        if (prědny < 0) { Wužywaŕ.쓰기("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Wužywaŕ.통신열기(45000) == -98
            && Wužywaŕ.자료받기(prědny, 자료, 0) == -11
            && Wužywaŕ.자료받기(prědny, 자료, 50) == -110
            && Wužywaŕ.자료받기(prědny, 자료, 3000) == -22
            && Wužywaŕ.자료보내기(prědny, 0x0a000202, 9, 자료, 9) == -90
            && Wužywaŕ.자료받기(prědny, null, 0) == -14
            && Wužywaŕ.통신닫기(prědny) == 0 && Wužywaŕ.통신닫기(prědny) == -9;
        Wužywaŕ.쓰기(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
