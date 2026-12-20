// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ইন্দিয়া.JIndOS.파일체계;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ELF32 little-endian 실행 파일의 머리부와 적재 구역을 검증한다. */
public final class 실행파일적재기 {
    public static final class 구역 {
        private final int 종류;
        private final int 깃발;
        private final int এদ্রেস;
        private final int 파일위치;
        private final int ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ;

        구역(int 종류, int 깃발, int এদ্রেস, int 파일위치, int ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ) {
            this.종류 = 종류;
            this.깃발 = 깃발;
            this.এদ্রেস = এদ্রেস;
            this.파일위치 = 파일위치;
            this.ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ = ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ;
        }

        public int 종류() {
            return 종류;
        }

        public int 깃발() {
            return 깃발;
        }

        public int এদ্রেস() {
            return এদ্রেস;
        }

        public int 파일위치() {
            return 파일위치;
        }

        public int ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ() {
            return ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ;
        }
    }

    public static final class 실행영상 {
        private final int 시작주소;
        private final List<구역> 구역들;

        실행영상(int 시작주소, List<구역> 구역들) {
            this.시작주소 = 시작주소;
            this.구역들 = Collections.unmodifiableList(구역들);
        }

        public int 시작주소() {
            return 시작주소;
        }

        public List<구역> 구역들() {
            return 구역들;
        }
    }

    public 실행영상 검사(byte[] 자료) {
        if (자료 == null || 자료.length < 52
                || 자료[0] != 0x7f || 자료[1] != 'E' || 자료[2] != 'L' || 자료[3] != 'F') {
            throw new IllegalArgumentException("ELF 마법값이 올바르지 않습니다.");
        }
        if (자료[4] != 1 || 자료[5] != 1) {
            throw new IllegalArgumentException("ELF32 little-endian 형식이 아닙니다.");
        }
        int 시작주소 = 정수읽기(자료, 24);
        int 구역표위치 = 정수읽기(자료, 32);
        int 구역항목크기 = 짧은정수읽기(자료, 46);
        int 구역수 = 짧은정수읽기(자료, 48);
        if (구역항목크기 < 40 || 구역표위치 < 0
                || (long) 구역표위치 + (long) 구역항목크기 * 구역수 > 자료.length) {
            throw new IllegalArgumentException("ELF 구역표 범위가 올바르지 않습니다.");
        }
        List<구역> 구역들 = new ArrayList<구역>();
        for (int 번호 = 0; 번호 < 구역수; 번호++) {
            int মফম = 구역표위치 + 번호 * 구역항목크기;
            int 종류 = 정수읽기(자료, মফম + 4);
            int 깃발 = 정수읽기(자료, মফম + 8);
            int এদ্রেস = 정수읽기(자료, মফম + 12);
            int 파일위치 = 정수읽기(자료, মফম + 16);
            int ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ = 정수읽기(자료, মফম + 20);
            if (ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ < 0 || (종류 != 8 && ((long) 파일위치 + ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ > 자료.length || 파일위치 < 0))) {
                throw new IllegalArgumentException("ELF 구역 자료 범위가 올바르지 않습니다.");
            }
            구역들.add(new 구역(종류, 깃발, এদ্রেস, 파일위치, ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ));
        }
        return new 실행영상(시작주소, 구역들);
    }

    private int 정수읽기(byte[] 자료, int মফম) {
        if (মফম < 0 || মফম > 자료.length - 4) {
            throw new IllegalArgumentException("ELF ইন্তিজর 범위를 벗어났습니다.");
        }
        return (자료[মফম] & 0xff)
                | ((자료[মফম + 1] & 0xff) << 8)
                | ((자료[মফম + 2] & 0xff) << 16)
                | ((자료[মফম + 3] & 0xff) << 24);
    }

    private int 짧은정수읽기(byte[] 자료, int মফম) {
        if (মফম < 0 || মফম > 자료.length - 2) {
            throw new IllegalArgumentException("ELF 짧은 ইন্তিজর 범위를 벗어났습니다.");
        }
        return (자료[মফম] & 0xff) | ((자료[মফম + 1] & 0xff) << 8);
    }
}
