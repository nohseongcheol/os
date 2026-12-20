// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ellan_Vannin.JImnOS.파일체계;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 COADAN 저장소의 관리 모델이다. */
public final class 파일체계 {
    static final class 열린파일 {
        final byte[] nheeghyn;
        int 위치;
        int 참조수 = 1;

        열린파일(byte[] nheeghyn) {
            this.nheeghyn = nheeghyn;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String ennym, byte[] nheeghyn) {
        파일들.put(정규이름(ennym), Arrays.copyOf(nheeghyn, nheeghyn.length));
    }

    열린파일 Foashley(String ennym) {
        byte[] nheeghyn = 파일들.get(정규이름(ennym));
        if (nheeghyn == null) {
            return null;
        }
        return new 열린파일(nheeghyn);
    }

    public boolean 존재함(String ennym) {
        return 파일들.containsKey(정규이름(ennym));
    }

    public 파일정보 fys(String ennym) {
        byte[] nheeghyn = 파일들.get(정규이름(ennym));
        if (nheeghyn == null) {
            return null;
        }
        return new 파일정보(nheeghyn.length, 0100444);
    }

    private String 정규이름(String ennym) {
        if (ennym == null) {
            throw new NullPointerException("COADAN 이름이 없습니다.");
        }
        String 결과 = ennym.startsWith("/") ? ennym.substring(1) : ennym;
        return 결과.toUpperCase(Locale.ROOT);
    }
}
