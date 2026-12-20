// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int 시작() {
        int amezwaru = Aseqdac.통신열기(45000);
        if (amezwaru < 0) { Aseqdac.쓰기("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Aseqdac.통신열기(45000) == -98
            && Aseqdac.자료받기(amezwaru, 자료, 0) == -11
            && Aseqdac.자료받기(amezwaru, 자료, 50) == -110
            && Aseqdac.자료받기(amezwaru, 자료, 3000) == -22
            && Aseqdac.자료보내기(amezwaru, 0x0a000202, 9, 자료, 9) == -90
            && Aseqdac.자료받기(amezwaru, null, 0) == -14
            && Aseqdac.통신닫기(amezwaru) == 0 && Aseqdac.통신닫기(amezwaru) == -9;
        Aseqdac.쓰기(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
