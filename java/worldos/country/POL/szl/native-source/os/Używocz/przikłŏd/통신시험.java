// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int 시작() {
        int piyrszy = Używocz.통신열기(45000);
        if (piyrszy < 0) { Używocz.쓰기("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Używocz.통신열기(45000) == -98
            && Używocz.자료받기(piyrszy, 자료, 0) == -11
            && Używocz.자료받기(piyrszy, 자료, 50) == -110
            && Używocz.자료받기(piyrszy, 자료, 3000) == -22
            && Używocz.자료보내기(piyrszy, 0x0a000202, 9, 자료, 9) == -90
            && Używocz.자료받기(piyrszy, null, 0) == -14
            && Używocz.통신닫기(piyrszy) == 0 && Używocz.통신닫기(piyrszy) == -9;
        Używocz.쓰기(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
