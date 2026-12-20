// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Раҫҫей.JRusOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 바이트 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] панӑлӑхсем, int вырӑн) {
        범위확인(панӑлӑхсем, вырӑн, 2);
        return ((панӑлӑхсем[вырӑн] & 0xff) << 8) | (панӑлӑхсем[вырӑн + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] панӑлӑхсем, int вырӑн) {
        범위확인(панӑлӑхсем, вырӑн, 4);
        return ((long) (панӑлӑхсем[вырӑн] & 0xff) << 24)
                | ((long) (панӑлӑхсем[вырӑн + 1] & 0xff) << 16)
                | ((long) (панӑлӑхсем[вырӑн + 2] & 0xff) << 8)
                | (панӑлӑхсем[вырӑн + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] панӑлӑхсем, int 시작, int тӑршшӗ) {
        범위확인(панӑлӑхсем, 시작, тӑршшӗ);
        long 합 = 0;
        int 끝 = 시작 + тӑршшӗ;
        int вырӑн = 시작;
        while (вырӑн + 1 < 끝) {
            합 += 큰순서짧은정수(панӑлӑхсем, вырӑн);
            вырӑн += 2;
        }
        if (вырӑн < 끝) {
            합 += (панӑлӑхсем[вырӑн] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] панӑлӑхсем) {
        return панӑлӑхсем != null && панӑлӑхсем.length >= 14;
    }

    public static int 이더넷상위규약(byte[] панӑлӑхсем) {
        if (!이더넷틀인가(панӑлӑхсем)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(панӑлӑхсем, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] панӑлӑхсем, int вырӑн) {
        if (панӑлӑхсем == null || вырӑн < 0 || панӑлӑхсем.length - вырӑн < 20) {
            return false;
        }
        int 판 = (панӑлӑхсем[вырӑн] >>> 4) & 0xf;
        int 머리길이 = (панӑлӑхсем[вырӑн] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && панӑлӑхсем.length - вырӑн >= 머리길이;
    }

    private static void 범위확인(byte[] панӑлӑхсем, int 시작, int тӑршшӗ) {
        if (панӑлӑхсем == null || 시작 < 0 || тӑршшӗ < 0 || 시작 > панӑлӑхсем.length - тӑршшӗ) {
            throw new IllegalArgumentException("통신망 панӑлӑхсем 범위를 벗어났습니다.");
        }
    }
}

