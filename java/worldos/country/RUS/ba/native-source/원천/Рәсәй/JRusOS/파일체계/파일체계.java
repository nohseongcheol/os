// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Рәсәй.JRusOS.파일체계;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 Файл 저장소의 관리 모델이다. */
public final class 파일체계 {
    static final class 열린파일 {
        final byte[] мәғлүмәт;
        int вазифа;
        int 참조수 = 1;

        열린파일(byte[] мәғлүмәт) {
            this.мәғлүмәт = мәғлүмәт;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Исеме, byte[] мәғлүмәт) {
        파일들.put(정규이름(Исеме), Arrays.copyOf(мәғлүмәт, мәғлүмәт.length));
    }

    열린파일 열기(String Исеме) {
        byte[] мәғлүмәт = 파일들.get(정규이름(Исеме));
        if (мәғлүмәт == null) {
            return null;
        }
        return new 열린파일(мәғлүмәт);
    }

    public boolean 존재함(String Исеме) {
        return 파일들.containsKey(정규이름(Исеме));
    }

    public 파일정보 정보(String Исеме) {
        byte[] мәғлүмәт = 파일들.get(정규이름(Исеме));
        if (мәғлүмәт == null) {
            return null;
        }
        return new 파일정보(мәғлүмәт.length, 0100444);
    }

    private String 정규이름(String Исеме) {
        if (Исеме == null) {
            throw new NullPointerException("Файл 이름이 없습니다.");
        }
        String һөҙөмтә = Исеме.startsWith("/") ? Исеме.substring(1) : Исеме;
        return һөҙөмтә.toUpperCase(Locale.ROOT);
    }
}
