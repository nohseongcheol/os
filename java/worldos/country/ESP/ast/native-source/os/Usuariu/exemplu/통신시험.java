// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Executar_2() {
        int primeru = Usuariu.통신열기(45000);
        if (primeru < 0) { Usuariu.Escritura("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Usuariu.통신열기(45000) == -98
            && Usuariu.자료받기(primeru, 자료, 0) == -11
            && Usuariu.자료받기(primeru, 자료, 50) == -110
            && Usuariu.자료받기(primeru, 자료, 3000) == -22
            && Usuariu.자료보내기(primeru, 0x0a000202, 9, 자료, 9) == -90
            && Usuariu.자료받기(primeru, null, 0) == -14
            && Usuariu.통신닫기(primeru) == 0 && Usuariu.통신닫기(primeru) == -9;
        Usuariu.Escritura(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
