// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class berekening {
    static int totaal_WAARDE(int einde) {
        int resultaat = 0;
        for (int INDEX = 1; INDEX <= einde; INDEX++) resultaat += INDEX;
        return resultaat;
    }

    public static int starten() {
        int[] waardenreeks = new int[3];
        waardenreeks[0] = totaal_WAARDE(10);
        waardenreeks[1] = -7 / 3;
        waardenreeks[2] = "한글".length();
        return waardenreeks[0] == 55 && waardenreeks[1] == -2 && waardenreeks[2] == 2 ? 0 : 1;
    }
}
