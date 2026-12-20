// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class cónto {
    static int 합계(int 끝) {
        int rexultà = 0;
        for (int 번호 = 1; 번호 <= 끝; 번호++) rexultà += 번호;
        return rexultà;
    }

    public static int 시작() {
        int[] 값들 = new int[3];
        값들[0] = 합계(10);
        값들[1] = -7 / 3;
        값들[2] = "한글".length();
        return 값들[0] == 55 && 값들[1] == -2 && 값들[2] == 2 ? 0 : 1;
    }
}
