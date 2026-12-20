// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class test_Nettverk {
    public static int Kjør_2() {
        int første = bruker.åpen_nettverk(45000);
        if (første < 0) { bruker.Skriv("NETWORK UNAVAILABLE\n"); return 3; }
        int[] data = new int[8];
        boolean sende_VERDI = bruker.åpen_nettverk(45000) == -98
            && bruker.motta_data(første, data, 0) == -11
            && bruker.motta_data(første, data, 50) == -110
            && bruker.motta_data(første, data, 3000) == -22
            && bruker.sende_data(første, 0x0a000202, 9, data, 9) == -90
            && bruker.motta_data(første, null, 0) == -14
            && bruker.Lukk_nettverk(første) == 0 && bruker.Lukk_nettverk(første) == -9;
        bruker.Skriv(sende_VERDI ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return sende_VERDI ? 0 : 1;
    }
}
