// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Somaaliyaa.JSomOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 바이트 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] 자료, int Qubannoo) {
        범위확인(자료, Qubannoo, 2);
        return ((자료[Qubannoo] & 0xff) << 8) | (자료[Qubannoo + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] 자료, int Qubannoo) {
        범위확인(자료, Qubannoo, 4);
        return ((long) (자료[Qubannoo] & 0xff) << 24)
                | ((long) (자료[Qubannoo + 1] & 0xff) << 16)
                | ((long) (자료[Qubannoo + 2] & 0xff) << 8)
                | (자료[Qubannoo + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] 자료, int 시작, int dheerina) {
        범위확인(자료, 시작, dheerina);
        long ida_ama = 0;
        int 끝 = 시작 + dheerina;
        int Qubannoo = 시작;
        while (Qubannoo + 1 < 끝) {
            ida_ama += 큰순서짧은정수(자료, Qubannoo);
            Qubannoo += 2;
        }
        if (Qubannoo < 끝) {
            ida_ama += (자료[Qubannoo] & 0xff) << 8;
        }
        while ((ida_ama >>> 16) != 0) {
            ida_ama = (ida_ama & 0xffff) + (ida_ama >>> 16);
        }
        return (int) (~ida_ama) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] 자료) {
        return 자료 != null && 자료.length >= 14;
    }

    public static int 이더넷상위규약(byte[] 자료) {
        if (!이더넷틀인가(자료)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(자료, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] 자료, int Qubannoo) {
        if (자료 == null || Qubannoo < 0 || 자료.length - Qubannoo < 20) {
            return false;
        }
        int 판 = (자료[Qubannoo] >>> 4) & 0xf;
        int 머리길이 = (자료[Qubannoo] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && 자료.length - Qubannoo >= 머리길이;
    }

    private static void 범위확인(byte[] 자료, int 시작, int dheerina) {
        if (자료 == null || 시작 < 0 || dheerina < 0 || 시작 > 자료.length - dheerina) {
            throw new IllegalArgumentException("통신망 자료 범위를 벗어났습니다.");
        }
    }
}

