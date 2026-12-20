// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class hesap {
    static int toplam_değer(int sonlanış) {
        int sonuç = 0;
        for (int Dizin = 1; Dizin <= sonlanış; Dizin++) sonuç += Dizin;
        return sonuç;
    }

    public static int çalıştır() {
        int[] değerDizisi = new int[3];
        değerDizisi[0] = toplam_değer(10);
        değerDizisi[1] = -7 / 3;
        değerDizisi[2] = "한글".length();
        return değerDizisi[0] == 55 && değerDizisi[1] == -2 && değerDizisi[2] == 2 ? 0 : 1;
    }
}
