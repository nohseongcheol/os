// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class test_Netværk {
    public static int Kør_2() {
        int første = bruger.åben_netværk(45000);
        if (første < 0) { bruger.Skrive("NETWORK UNAVAILABLE\n"); return 3; }
        int[] data = new int[8];
        boolean videregive_VÆRDI = bruger.åben_netværk(45000) == -98
            && bruger.modtage_data(første, data, 0) == -11
            && bruger.modtage_data(første, data, 50) == -110
            && bruger.modtage_data(første, data, 3000) == -22
            && bruger.maile_data(første, 0x0a000202, 9, data, 9) == -90
            && bruger.modtage_data(første, null, 0) == -14
            && bruger.Luk_netværk(første) == 0 && bruger.Luk_netværk(første) == -9;
        bruger.Skrive(videregive_VÆRDI ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return videregive_VÆRDI ? 0 : 1;
    }
}
