// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package RUS.JRusOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 тямысо 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] тодэт, int 위치) {
        범위확인(тодэт, 위치, 2);
        return ((тодэт[위치] & 0xff) << 8) | (тодэт[위치 + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] тодэт, int 위치) {
        범위확인(тодэт, 위치, 4);
        return ((long) (тодэт[위치] & 0xff) << 24)
                | ((long) (тодэт[위치 + 1] & 0xff) << 16)
                | ((long) (тодэт[위치 + 2] & 0xff) << 8)
                | (тодэт[위치 + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] тодэт, int 시작, int кузьдалаез) {
        범위확인(тодэт, 시작, кузьдалаез);
        long 합 = 0;
        int 끝 = 시작 + кузьдалаез;
        int 위치 = 시작;
        while (위치 + 1 < 끝) {
            합 += 큰순서짧은정수(тодэт, 위치);
            위치 += 2;
        }
        if (위치 < 끝) {
            합 += (тодэт[위치] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] тодэт) {
        return тодэт != null && тодэт.length >= 14;
    }

    public static int 이더넷상위규약(byte[] тодэт) {
        if (!이더넷틀인가(тодэт)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(тодэт, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] тодэт, int 위치) {
        if (тодэт == null || 위치 < 0 || тодэт.length - 위치 < 20) {
            return false;
        }
        int 판 = (тодэт[위치] >>> 4) & 0xf;
        int 머리길이 = (тодэт[위치] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && тодэт.length - 위치 >= 머리길이;
    }

    private static void 범위확인(byte[] тодэт, int 시작, int кузьдалаез) {
        if (тодэт == null || 시작 < 0 || кузьдалаез < 0 || 시작 > тодэт.length - кузьдалаез) {
            throw new IllegalArgumentException("통신망 тодэт 범위를 벗어났습니다.");
        }
    }
}

