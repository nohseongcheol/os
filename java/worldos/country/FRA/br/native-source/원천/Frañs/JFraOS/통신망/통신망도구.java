// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Frañs.JFraOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 okted 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] 자료, int Lec_hiadur) {
        범위확인(자료, Lec_hiadur, 2);
        return ((자료[Lec_hiadur] & 0xff) << 8) | (자료[Lec_hiadur + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] 자료, int Lec_hiadur) {
        범위확인(자료, Lec_hiadur, 4);
        return ((long) (자료[Lec_hiadur] & 0xff) << 24)
                | ((long) (자료[Lec_hiadur + 1] & 0xff) << 16)
                | ((long) (자료[Lec_hiadur + 2] & 0xff) << 8)
                | (자료[Lec_hiadur + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] 자료, int Seveniñ_2, int hed) {
        범위확인(자료, Seveniñ_2, hed);
        long Sammad = 0;
        int 끝 = Seveniñ_2 + hed;
        int Lec_hiadur = Seveniñ_2;
        while (Lec_hiadur + 1 < 끝) {
            Sammad += 큰순서짧은정수(자료, Lec_hiadur);
            Lec_hiadur += 2;
        }
        if (Lec_hiadur < 끝) {
            Sammad += (자료[Lec_hiadur] & 0xff) << 8;
        }
        while ((Sammad >>> 16) != 0) {
            Sammad = (Sammad & 0xffff) + (Sammad >>> 16);
        }
        return (int) (~Sammad) & 0xffff;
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

    public static boolean 상호통신망규약사판인가(byte[] 자료, int Lec_hiadur) {
        if (자료 == null || Lec_hiadur < 0 || 자료.length - Lec_hiadur < 20) {
            return false;
        }
        int stumm = (자료[Lec_hiadur] >>> 4) & 0xf;
        int 머리길이 = (자료[Lec_hiadur] & 0xf) * 4;
        return stumm == 4 && 머리길이 >= 20 && 자료.length - Lec_hiadur >= 머리길이;
    }

    private static void 범위확인(byte[] 자료, int Seveniñ_2, int hed) {
        if (자료 == null || Seveniñ_2 < 0 || hed < 0 || Seveniñ_2 > 자료.length - hed) {
            throw new IllegalArgumentException("통신망 자료 범위를 벗어났습니다.");
        }
    }
}

