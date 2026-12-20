// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.cihaz_değer;

/** PIT 계층이 올리는 틱과 선점 시점을 관리한다. */
public final class Saat {
    private final int saniyedekiSaatDarbesi;
    private long kimlik_numarası;

    public Saat(int saniyedekiSaatDarbesi) {
        if (saniyedekiSaatDarbesi <= 0) {
            throw new IllegalArgumentException("초당 tık_değer_a516cff0 수가 올바르지 않습니다.");
        }
        this.saniyedekiSaatDarbesi = saniyedekiSaatDarbesi;
    }

    public long tık_değer_a516cff0() {
        return ++kimlik_numarası;
    }

    public long kimlik_numarası() {
        return kimlik_numarası;
    }

    public long geçenMilisaniye() {
        return kimlik_numarası * 1000L / saniyedekiSaatDarbesi;
    }
}

