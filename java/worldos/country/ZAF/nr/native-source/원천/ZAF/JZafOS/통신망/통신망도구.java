// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ZAF.JZafOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 바이트 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] 자료, int Ijamo) {
        범위확인(자료, Ijamo, 2);
        return ((자료[Ijamo] & 0xff) << 8) | (자료[Ijamo + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] 자료, int Ijamo) {
        범위확인(자료, Ijamo, 4);
        return ((long) (자료[Ijamo] & 0xff) << 24)
                | ((long) (자료[Ijamo + 1] & 0xff) << 16)
                | ((long) (자료[Ijamo + 2] & 0xff) << 8)
                | (자료[Ijamo + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] 자료, int 시작, int Ubude) {
        범위확인(자료, 시작, Ubude);
        long Samba = 0;
        int 끝 = 시작 + Ubude;
        int Ijamo = 시작;
        while (Ijamo + 1 < 끝) {
            Samba += 큰순서짧은정수(자료, Ijamo);
            Ijamo += 2;
        }
        if (Ijamo < 끝) {
            Samba += (자료[Ijamo] & 0xff) << 8;
        }
        while ((Samba >>> 16) != 0) {
            Samba = (Samba & 0xffff) + (Samba >>> 16);
        }
        return (int) (~Samba) & 0xffff;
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

    public static boolean 상호통신망규약사판인가(byte[] 자료, int Ijamo) {
        if (자료 == null || Ijamo < 0 || 자료.length - Ijamo < 20) {
            return false;
        }
        int 판 = (자료[Ijamo] >>> 4) & 0xf;
        int 머리길이 = (자료[Ijamo] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && 자료.length - Ijamo >= 머리길이;
    }

    private static void 범위확인(byte[] 자료, int 시작, int Ubude) {
        if (자료 == null || 시작 < 0 || Ubude < 0 || 시작 > 자료.length - Ubude) {
            throw new IllegalArgumentException("통신망 자료 범위를 벗어났습니다.");
        }
    }
}

