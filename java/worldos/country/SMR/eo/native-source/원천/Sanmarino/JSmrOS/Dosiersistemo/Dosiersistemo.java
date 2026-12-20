// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.Dosiersistemo;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT Lego 계층과 같은 Lego 전용 Dosiero 저장소의 관리 모델이다. */
public final class Dosiersistemo {
    static final class 열린파일 {
        final byte[] datumo;
        int pozicio;
        int 참조수 = 1;

        열린파일(byte[] datumo) {
            this.datumo = datumo;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Nomo, byte[] datumo) {
        파일들.put(정규이름(Nomo), Arrays.copyOf(datumo, datumo.length));
    }

    열린파일 Malfermu(String Nomo) {
        byte[] datumo = 파일들.get(정규이름(Nomo));
        if (datumo == null) {
            return null;
        }
        return new 열린파일(datumo);
    }

    public boolean 존재함(String Nomo) {
        return 파일들.containsKey(정규이름(Nomo));
    }

    public 파일정보 정보(String Nomo) {
        byte[] datumo = 파일들.get(정규이름(Nomo));
        if (datumo == null) {
            return null;
        }
        return new 파일정보(datumo.length, 0100444);
    }

    private String 정규이름(String Nomo) {
        if (Nomo == null) {
            throw new NullPointerException("Dosiero 이름이 없습니다.");
        }
        String rezulto = Nomo.startsWith("/") ? Nomo.substring(1) : Nomo;
        return rezulto.toUpperCase(Locale.ROOT);
    }
}
