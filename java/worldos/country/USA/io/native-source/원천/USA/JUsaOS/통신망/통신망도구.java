// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package USA.JUsaOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 bicoko 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] datumi, int poziciono) {
        범위확인(datumi, poziciono, 2);
        return ((datumi[poziciono] & 0xff) << 8) | (datumi[poziciono + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] datumi, int poziciono) {
        범위확인(datumi, poziciono, 4);
        return ((long) (datumi[poziciono] & 0xff) << 24)
                | ((long) (datumi[poziciono + 1] & 0xff) << 16)
                | ((long) (datumi[poziciono + 2] & 0xff) << 8)
                | (datumi[poziciono + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] datumi, int 시작, int longeso) {
        범위확인(datumi, 시작, longeso);
        long 합 = 0;
        int 끝 = 시작 + longeso;
        int poziciono = 시작;
        while (poziciono + 1 < 끝) {
            합 += 큰순서짧은정수(datumi, poziciono);
            poziciono += 2;
        }
        if (poziciono < 끝) {
            합 += (datumi[poziciono] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] datumi) {
        return datumi != null && datumi.length >= 14;
    }

    public static int 이더넷상위규약(byte[] datumi) {
        if (!이더넷틀인가(datumi)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(datumi, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] datumi, int poziciono) {
        if (datumi == null || poziciono < 0 || datumi.length - poziciono < 20) {
            return false;
        }
        int 판 = (datumi[poziciono] >>> 4) & 0xf;
        int 머리길이 = (datumi[poziciono] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && datumi.length - poziciono >= 머리길이;
    }

    private static void 범위확인(byte[] datumi, int 시작, int longeso) {
        if (datumi == null || 시작 < 0 || longeso < 0 || 시작 > datumi.length - longeso) {
            throw new IllegalArgumentException("통신망 datumi 범위를 벗어났습니다.");
        }
    }
}

