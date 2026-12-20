// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int 시작() {
        int primo = Utente.통신열기(45000);
        if (primo < 0) { Utente.쓰기("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Utente.통신열기(45000) == -98
            && Utente.자료받기(primo, 자료, 0) == -11
            && Utente.자료받기(primo, 자료, 50) == -110
            && Utente.자료받기(primo, 자료, 3000) == -22
            && Utente.자료보내기(primo, 0x0a000202, 9, 자료, 9) == -90
            && Utente.자료받기(primo, null, 0) == -14
            && Utente.통신닫기(primo) == 0 && Utente.통신닫기(primo) == -9;
        Utente.쓰기(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
