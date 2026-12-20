// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.Dosiersistemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ELF32 little-endian 실행 파일의 머리부와 적재 구역을 검증한다. */
public final class 실행파일적재기 {
    public static final class 구역 {
        private final int 종류;
        private final int 깃발;
        private final int adreso;
        private final int 파일위치;
        private final int Amplekso;

        구역(int 종류, int 깃발, int adreso, int 파일위치, int Amplekso) {
            this.종류 = 종류;
            this.깃발 = 깃발;
            this.adreso = adreso;
            this.파일위치 = 파일위치;
            this.Amplekso = Amplekso;
        }

        public int 종류() {
            return 종류;
        }

        public int 깃발() {
            return 깃발;
        }

        public int adreso() {
            return adreso;
        }

        public int 파일위치() {
            return 파일위치;
        }

        public int Amplekso() {
            return Amplekso;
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

    public 실행영상 검사(byte[] datumo) {
        if (datumo == null || datumo.length < 52
                || datumo[0] != 0x7f || datumo[1] != 'E' || datumo[2] != 'L' || datumo[3] != 'F') {
            throw new IllegalArgumentException("ELF 마법값이 올바르지 않습니다.");
        }
        if (datumo[4] != 1 || datumo[5] != 1) {
            throw new IllegalArgumentException("ELF32 little-endian 형식이 아닙니다.");
        }
        int 시작주소 = 정수읽기(datumo, 24);
        int 구역표위치 = 정수읽기(datumo, 32);
        int 구역항목크기 = 짧은정수읽기(datumo, 46);
        int 구역수 = 짧은정수읽기(datumo, 48);
        if (구역항목크기 < 40 || 구역표위치 < 0
                || (long) 구역표위치 + (long) 구역항목크기 * 구역수 > datumo.length) {
            throw new IllegalArgumentException("ELF 구역표 범위가 올바르지 않습니다.");
        }
        List<구역> 구역들 = new ArrayList<구역>();
        for (int indekso = 0; indekso < 구역수; indekso++) {
            int pozicio = 구역표위치 + indekso * 구역항목크기;
            int 종류 = 정수읽기(datumo, pozicio + 4);
            int 깃발 = 정수읽기(datumo, pozicio + 8);
            int adreso = 정수읽기(datumo, pozicio + 12);
            int 파일위치 = 정수읽기(datumo, pozicio + 16);
            int Amplekso = 정수읽기(datumo, pozicio + 20);
            if (Amplekso < 0 || (종류 != 8 && ((long) 파일위치 + Amplekso > datumo.length || 파일위치 < 0))) {
                throw new IllegalArgumentException("ELF 구역 datumo 범위가 올바르지 않습니다.");
            }
            구역들.add(new 구역(종류, 깃발, adreso, 파일위치, Amplekso));
        }
        return new 실행영상(시작주소, 구역들);
    }

    private int 정수읽기(byte[] datumo, int pozicio) {
        if (pozicio < 0 || pozicio > datumo.length - 4) {
            throw new IllegalArgumentException("ELF entjero 범위를 벗어났습니다.");
        }
        return (datumo[pozicio] & 0xff)
                | ((datumo[pozicio + 1] & 0xff) << 8)
                | ((datumo[pozicio + 2] & 0xff) << 16)
                | ((datumo[pozicio + 3] & 0xff) << 24);
    }

    private int 짧은정수읽기(byte[] datumo, int pozicio) {
        if (pozicio < 0 || pozicio > datumo.length - 2) {
            throw new IllegalArgumentException("ELF 짧은 entjero 범위를 벗어났습니다.");
        }
        return (datumo[pozicio] & 0xff) | ((datumo[pozicio + 1] & 0xff) << 8);
    }
}
