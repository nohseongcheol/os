// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package CHL.JChlOS.파일체계;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 Eltukawün 저장소의 관리 모델이다. */
public final class 파일체계 {
    static final class 열린파일 {
        final byte[] 자료;
        int 위치;
        int 참조수 = 1;

        열린파일(byte[] 자료) {
            this.자료 = 자료;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String vy, byte[] 자료) {
        파일들.put(정규이름(vy), Arrays.copyOf(자료, 자료.length));
    }

    열린파일 열기(String vy) {
        byte[] 자료 = 파일들.get(정규이름(vy));
        if (자료 == null) {
            return null;
        }
        return new 열린파일(자료);
    }

    public boolean 존재함(String vy) {
        return 파일들.containsKey(정규이름(vy));
    }

    public 파일정보 정보(String vy) {
        byte[] 자료 = 파일들.get(정규이름(vy));
        if (자료 == null) {
            return null;
        }
        return new 파일정보(자료.length, 0100444);
    }

    private String 정규이름(String vy) {
        if (vy == null) {
            throw new NullPointerException("Eltukawün 이름이 없습니다.");
        }
        String 결과 = vy.startsWith("/") ? vy.substring(1) : vy;
        return 결과.toUpperCase(Locale.ROOT);
    }
}
