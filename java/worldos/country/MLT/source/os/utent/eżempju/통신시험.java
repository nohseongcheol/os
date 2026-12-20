// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int serje() {
        int l_ewwel = utent.fetaħ_netwerk(45000);
        if (l_ewwel < 0) { utent.kiteb("NETWORK UNAVAILABLE\n"); return 3; }
        int[] data = new int[8];
        boolean għadda_VALUE = utent.fetaħ_netwerk(45000) == -98
            && utent.자료받기(l_ewwel, data, 0) == -11
            && utent.자료받기(l_ewwel, data, 50) == -110
            && utent.자료받기(l_ewwel, data, 3000) == -22
            && utent.bagħat_data(l_ewwel, 0x0a000202, 9, data, 9) == -90
            && utent.자료받기(l_ewwel, null, 0) == -14
            && utent.agħlaq_netwerk(l_ewwel) == 0 && utent.agħlaq_netwerk(l_ewwel) == -9;
        utent.kiteb(għadda_VALUE ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return għadda_VALUE ? 0 : 1;
    }
}
