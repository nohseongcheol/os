// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Босна_и_Херцеговина.JBihOS.Систем_датотека;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ELF32 little-endian 실행 파일의 머리부와 적재 구역을 검증한다. */
public final class 실행파일적재기 {
    public static final class 구역 {
        private final int 종류;
        private final int 깃발;
        private final int Адреса;
        private final int 파일위치;
        private final int Величина;

        구역(int 종류, int 깃발, int Адреса, int 파일위치, int Величина) {
            this.종류 = 종류;
            this.깃발 = 깃발;
            this.Адреса = Адреса;
            this.파일위치 = 파일위치;
            this.Величина = Величина;
        }

        public int 종류() {
            return 종류;
        }

        public int 깃발() {
            return 깃발;
        }

        public int Адреса() {
            return Адреса;
        }

        public int 파일위치() {
            return 파일위치;
        }

        public int Величина() {
            return Величина;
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

    public 실행영상 검사(byte[] податак) {
        if (податак == null || податак.length < 52
                || податак[0] != 0x7f || податак[1] != 'E' || податак[2] != 'L' || податак[3] != 'F') {
            throw new IllegalArgumentException("ELF 마법값이 올바르지 않습니다.");
        }
        if (податак[4] != 1 || податак[5] != 1) {
            throw new IllegalArgumentException("ELF32 little-endian 형식이 아닙니다.");
        }
        int 시작주소 = 정수읽기(податак, 24);
        int 구역표위치 = 정수읽기(податак, 32);
        int 구역항목크기 = 짧은정수읽기(податак, 46);
        int 구역수 = 짧은정수읽기(податак, 48);
        if (구역항목크기 < 40 || 구역표위치 < 0
                || (long) 구역표위치 + (long) 구역항목크기 * 구역수 > податак.length) {
            throw new IllegalArgumentException("ELF 구역표 범위가 올바르지 않습니다.");
        }
        List<구역> 구역들 = new ArrayList<구역>();
        for (int 번호 = 0; 번호 < 구역수; 번호++) {
            int Положај = 구역표위치 + 번호 * 구역항목크기;
            int 종류 = 정수읽기(податак, Положај + 4);
            int 깃발 = 정수읽기(податак, Положај + 8);
            int Адреса = 정수읽기(податак, Положај + 12);
            int 파일위치 = 정수읽기(податак, Положај + 16);
            int Величина = 정수읽기(податак, Положај + 20);
            if (Величина < 0 || (종류 != 8 && ((long) 파일위치 + Величина > податак.length || 파일위치 < 0))) {
                throw new IllegalArgumentException("ELF 구역 податак 범위가 올바르지 않습니다.");
            }
            구역들.add(new 구역(종류, 깃발, Адреса, 파일위치, Величина));
        }
        return new 실행영상(시작주소, 구역들);
    }

    private int 정수읽기(byte[] податак, int Положај) {
        if (Положај < 0 || Положај > податак.length - 4) {
            throw new IllegalArgumentException("ELF цео_број 범위를 벗어났습니다.");
        }
        return (податак[Положај] & 0xff)
                | ((податак[Положај + 1] & 0xff) << 8)
                | ((податак[Положај + 2] & 0xff) << 16)
                | ((податак[Положај + 3] & 0xff) << 24);
    }

    private int 짧은정수읽기(byte[] податак, int Положај) {
        if (Положај < 0 || Положај > податак.length - 2) {
            throw new IllegalArgumentException("ELF 짧은 цео_број 범위를 벗어났습니다.");
        }
        return (податак[Положај] & 0xff) | ((податак[Положај + 1] & 0xff) << 8);
    }
}
