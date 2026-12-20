// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Раҫҫей.JRusOS.파일체계;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 файл 저장소의 관리 모델이다. */
public final class 파일체계 {
    static final class 열린파일 {
        final byte[] панӑлӑхсем;
        int вырӑн;
        int 참조수 = 1;

        열린파일(byte[] панӑлӑхсем) {
            this.панӑлӑхсем = панӑлӑхсем;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Ят, byte[] панӑлӑхсем) {
        파일들.put(정규이름(Ят), Arrays.copyOf(панӑлӑхсем, панӑлӑхсем.length));
    }

    열린파일 열기(String Ят) {
        byte[] панӑлӑхсем = 파일들.get(정규이름(Ят));
        if (панӑлӑхсем == null) {
            return null;
        }
        return new 열린파일(панӑлӑхсем);
    }

    public boolean 존재함(String Ят) {
        return 파일들.containsKey(정규이름(Ят));
    }

    public 파일정보 정보(String Ят) {
        byte[] панӑлӑхсем = 파일들.get(정규이름(Ят));
        if (панӑлӑхсем == null) {
            return null;
        }
        return new 파일정보(панӑлӑхсем.length, 0100444);
    }

    private String 정규이름(String Ят) {
        if (Ят == null) {
            throw new NullPointerException("файл 이름이 없습니다.");
        }
        String 결과 = Ят.startsWith("/") ? Ят.substring(1) : Ят;
        return 결과.toUpperCase(Locale.ROOT);
    }
}
