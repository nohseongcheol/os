// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Frañs.JFraOS.Reizhiad_restroù;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT Lenn 계층과 같은 Lenn 전용 Restr 저장소의 관리 모델이다. */
public final class Reizhiad_restroù {
    static final class 열린파일 {
        final byte[] 자료;
        int Lec_hiadur;
        int 참조수 = 1;

        열린파일(byte[] 자료) {
            this.자료 = 자료;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Anv, byte[] 자료) {
        파일들.put(정규이름(Anv), Arrays.copyOf(자료, 자료.length));
    }

    열린파일 Digeriñ(String Anv) {
        byte[] 자료 = 파일들.get(정규이름(Anv));
        if (자료 == null) {
            return null;
        }
        return new 열린파일(자료);
    }

    public boolean 존재함(String Anv) {
        return 파일들.containsKey(정규이름(Anv));
    }

    public 파일정보 titour(String Anv) {
        byte[] 자료 = 파일들.get(정규이름(Anv));
        if (자료 == null) {
            return null;
        }
        return new 파일정보(자료.length, 0100444);
    }

    private String 정규이름(String Anv) {
        if (Anv == null) {
            throw new NullPointerException("Restr 이름이 없습니다.");
        }
        String disoc_h = Anv.startsWith("/") ? Anv.substring(1) : Anv;
        return disoc_h.toUpperCase(Locale.ROOT);
    }
}
