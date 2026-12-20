// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package USA.JUsaOS.Dokumenta_Sistemo;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 Dokumento 저장소의 관리 모델이다. */
public final class Dokumenta_Sistemo {
    static final class 열린파일 {
        final byte[] datumi;
        int poziciono;
        int 참조수 = 1;

        열린파일(byte[] datumi) {
            this.datumi = datumi;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Nomo, byte[] datumi) {
        파일들.put(정규이름(Nomo), Arrays.copyOf(datumi, datumi.length));
    }

    열린파일 Apertez(String Nomo) {
        byte[] datumi = 파일들.get(정규이름(Nomo));
        if (datumi == null) {
            return null;
        }
        return new 열린파일(datumi);
    }

    public boolean 존재함(String Nomo) {
        return 파일들.containsKey(정규이름(Nomo));
    }

    public 파일정보 informo(String Nomo) {
        byte[] datumi = 파일들.get(정규이름(Nomo));
        if (datumi == null) {
            return null;
        }
        return new 파일정보(datumi.length, 0100444);
    }

    private String 정규이름(String Nomo) {
        if (Nomo == null) {
            throw new NullPointerException("Dokumento 이름이 없습니다.");
        }
        String rezultajo = Nomo.startsWith("/") ? Nomo.substring(1) : Nomo;
        return rezultajo.toUpperCase(Locale.ROOT);
    }
}
