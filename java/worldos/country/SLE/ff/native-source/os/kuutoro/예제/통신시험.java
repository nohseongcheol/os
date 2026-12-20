// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int huutoraade() {
        int arande = kuutoro.udditde_laylaytol(45000);
        if (arande < 0) { kuutoro.winndude("NETWORK UNAVAILABLE\n"); return 3; }
        int[] keɓe = new int[8];
        boolean 통과 = kuutoro.udditde_laylaytol(45000) == -98
            && kuutoro.자료받기(arande, keɓe, 0) == -11
            && kuutoro.자료받기(arande, keɓe, 50) == -110
            && kuutoro.자료받기(arande, keɓe, 3000) == -22
            && kuutoro.neldude_keɓe(arande, 0x0a000202, 9, keɓe, 9) == -90
            && kuutoro.자료받기(arande, null, 0) == -14
            && kuutoro.uddude_laylaytol(arande) == 0 && kuutoro.uddude_laylaytol(arande) == -9;
        kuutoro.winndude(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
