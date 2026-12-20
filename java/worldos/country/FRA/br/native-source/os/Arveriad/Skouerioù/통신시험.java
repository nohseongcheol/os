// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Seveniñ_2() {
        int kentañ = Arveriad.통신열기(45000);
        if (kentañ < 0) { Arveriad.Skrivañ("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Arveriad.통신열기(45000) == -98
            && Arveriad.자료받기(kentañ, 자료, 0) == -11
            && Arveriad.자료받기(kentañ, 자료, 50) == -110
            && Arveriad.자료받기(kentañ, 자료, 3000) == -22
            && Arveriad.자료보내기(kentañ, 0x0a000202, 9, 자료, 9) == -90
            && Arveriad.자료받기(kentañ, null, 0) == -14
            && Arveriad.통신닫기(kentañ) == 0 && Arveriad.통신닫기(kentañ) == -9;
        Arveriad.Skrivañ(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
