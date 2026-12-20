// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int Executar_2() {
        int primièr = Utilizaire.통신열기(45000);
        if (primièr < 0) { Utilizaire.Escritura("NETWORK UNAVAILABLE\n"); return 3; }
        int[] 자료 = new int[8];
        boolean 통과 = Utilizaire.통신열기(45000) == -98
            && Utilizaire.자료받기(primièr, 자료, 0) == -11
            && Utilizaire.자료받기(primièr, 자료, 50) == -110
            && Utilizaire.자료받기(primièr, 자료, 3000) == -22
            && Utilizaire.자료보내기(primièr, 0x0a000202, 9, 자료, 9) == -90
            && Utilizaire.자료받기(primièr, null, 0) == -14
            && Utilizaire.통신닫기(primièr) == 0 && Utilizaire.통신닫기(primièr) == -9;
        Utilizaire.Escritura(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
