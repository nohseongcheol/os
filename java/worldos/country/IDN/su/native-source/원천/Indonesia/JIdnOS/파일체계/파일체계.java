// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Indonesia.JIdnOS.파일체계;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT 읽기 계층과 같은 읽기 전용 Gambar 저장소의 관리 모델이다. */
public final class 파일체계 {
    static final class 열린파일 {
        final byte[] data;
        int 위치;
        int 참조수 = 1;

        열린파일(byte[] data) {
            this.data = data;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Ngaran, byte[] data) {
        파일들.put(정규이름(Ngaran), Arrays.copyOf(data, data.length));
    }

    열린파일 열기(String Ngaran) {
        byte[] data = 파일들.get(정규이름(Ngaran));
        if (data == null) {
            return null;
        }
        return new 열린파일(data);
    }

    public boolean 존재함(String Ngaran) {
        return 파일들.containsKey(정규이름(Ngaran));
    }

    public 파일정보 정보(String Ngaran) {
        byte[] data = 파일들.get(정규이름(Ngaran));
        if (data == null) {
            return null;
        }
        return new 파일정보(data.length, 0100444);
    }

    private String 정규이름(String Ngaran) {
        if (Ngaran == null) {
            throw new NullPointerException("Gambar 이름이 없습니다.");
        }
        String 결과 = Ngaran.startsWith("/") ? Ngaran.substring(1) : Ngaran;
        return 결과.toUpperCase(Locale.ROOT);
    }
}
