// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class kalkulado {
    static int 합계(int 끝) {
        int rezulto = 0;
        for (int indekso = 1; indekso <= 끝; indekso++) rezulto += indekso;
        return rezulto;
    }

    public static int Ruli() {
        int[] 값들 = new int[3];
        값들[0] = 합계(10);
        값들[1] = -7 / 3;
        값들[2] = "한글".length();
        return 값들[0] == 55 && 값들[1] == -2 && 값들[2] == 2 ? 0 : 1;
    }
}
