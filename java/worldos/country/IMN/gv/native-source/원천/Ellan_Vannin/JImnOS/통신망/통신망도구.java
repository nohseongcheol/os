// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ellan_Vannin.JImnOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 바이트 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] nheeghyn, int 위치) {
        범위확인(nheeghyn, 위치, 2);
        return ((nheeghyn[위치] & 0xff) << 8) | (nheeghyn[위치 + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] nheeghyn, int 위치) {
        범위확인(nheeghyn, 위치, 4);
        return ((long) (nheeghyn[위치] & 0xff) << 24)
                | ((long) (nheeghyn[위치 + 1] & 0xff) << 16)
                | ((long) (nheeghyn[위치 + 2] & 0xff) << 8)
                | (nheeghyn[위치 + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] nheeghyn, int Roie, int 길이) {
        범위확인(nheeghyn, Roie, 길이);
        long 합 = 0;
        int 끝 = Roie + 길이;
        int 위치 = Roie;
        while (위치 + 1 < 끝) {
            합 += 큰순서짧은정수(nheeghyn, 위치);
            위치 += 2;
        }
        if (위치 < 끝) {
            합 += (nheeghyn[위치] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] nheeghyn) {
        return nheeghyn != null && nheeghyn.length >= 14;
    }

    public static int 이더넷상위규약(byte[] nheeghyn) {
        if (!이더넷틀인가(nheeghyn)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(nheeghyn, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] nheeghyn, int 위치) {
        if (nheeghyn == null || 위치 < 0 || nheeghyn.length - 위치 < 20) {
            return false;
        }
        int 판 = (nheeghyn[위치] >>> 4) & 0xf;
        int 머리길이 = (nheeghyn[위치] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && nheeghyn.length - 위치 >= 머리길이;
    }

    private static void 범위확인(byte[] nheeghyn, int Roie, int 길이) {
        if (nheeghyn == null || Roie < 0 || 길이 < 0 || Roie > nheeghyn.length - 길이) {
            throw new IllegalArgumentException("통신망 nheeghyn 범위를 벗어났습니다.");
        }
    }
}

