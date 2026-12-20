// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Danmark.JDnkOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 바이트 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] dáta, int støða) {
        범위확인(dáta, støða, 2);
        return ((dáta[støða] & 0xff) << 8) | (dáta[støða + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] dáta, int støða) {
        범위확인(dáta, støða, 4);
        return ((long) (dáta[støða] & 0xff) << 24)
                | ((long) (dáta[støða + 1] & 0xff) << 16)
                | ((long) (dáta[støða + 2] & 0xff) << 8)
                | (dáta[støða + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] dáta, int Koyr, int longd) {
        범위확인(dáta, Koyr, longd);
        long 합 = 0;
        int 끝 = Koyr + longd;
        int støða = Koyr;
        while (støða + 1 < 끝) {
            합 += 큰순서짧은정수(dáta, støða);
            støða += 2;
        }
        if (støða < 끝) {
            합 += (dáta[støða] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] dáta) {
        return dáta != null && dáta.length >= 14;
    }

    public static int 이더넷상위규약(byte[] dáta) {
        if (!이더넷틀인가(dáta)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(dáta, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] dáta, int støða) {
        if (dáta == null || støða < 0 || dáta.length - støða < 20) {
            return false;
        }
        int útgáva = (dáta[støða] >>> 4) & 0xf;
        int 머리길이 = (dáta[støða] & 0xf) * 4;
        return útgáva == 4 && 머리길이 >= 20 && dáta.length - støða >= 머리길이;
    }

    private static void 범위확인(byte[] dáta, int Koyr, int longd) {
        if (dáta == null || Koyr < 0 || longd < 0 || Koyr > dáta.length - longd) {
            throw new IllegalArgumentException("통신망 dáta 범위를 벗어났습니다.");
        }
    }
}

