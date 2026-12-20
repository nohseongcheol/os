// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ҭырқәтәыла.JTurOS.Афаилтә_система;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 Афаил 저장소의 관리 모델이다. */
public final class Афаилтә_система {
    static final class 열린파일 {
        final byte[] 자료;
        int Аҭагылазаашьа;
        int 참조수 = 1;

        열린파일(byte[] 자료) {
            this.자료 = 자료;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Ахьӡ, byte[] 자료) {
        파일들.put(정규이름(Ахьӡ), Arrays.copyOf(자료, 자료.length));
    }

    열린파일 Аартра(String Ахьӡ) {
        byte[] 자료 = 파일들.get(정규이름(Ахьӡ));
        if (자료 == null) {
            return null;
        }
        return new 열린파일(자료);
    }

    public boolean 존재함(String Ахьӡ) {
        return 파일들.containsKey(정규이름(Ахьӡ));
    }

    public 파일정보 정보(String Ахьӡ) {
        byte[] 자료 = 파일들.get(정규이름(Ахьӡ));
        if (자료 == null) {
            return null;
        }
        return new 파일정보(자료.length, 0100444);
    }

    private String 정규이름(String Ахьӡ) {
        if (Ахьӡ == null) {
            throw new NullPointerException("Афаил 이름이 없습니다.");
        }
        String Алҵшәа = Ахьӡ.startsWith("/") ? Ахьӡ.substring(1) : Ахьӡ;
        return Алҵшәа.toUpperCase(Locale.ROOT);
    }
}
