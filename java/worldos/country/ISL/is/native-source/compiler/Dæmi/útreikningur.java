// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class útreikningur {
    static int samtala_VALUE(int 끝) {
        int NIÐURSTAÐA = 0;
        for (int INDEX = 1; INDEX <= 끝; INDEX++) NIÐURSTAÐA += INDEX;
        return NIÐURSTAÐA;
    }

    public static int Keyra_2() {
        int[] 값들 = new int[3];
        값들[0] = samtala_VALUE(10);
        값들[1] = -7 / 3;
        값들[2] = "한글".length();
        return 값들[0] == 55 && 값들[1] == -2 && 값들[2] == 2 ? 0 : 1;
    }
}
