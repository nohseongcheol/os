// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Босна_и_Херцеговина.JBihOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 бајт 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] податак, int Положај) {
        범위확인(податак, Положај, 2);
        return ((податак[Положај] & 0xff) << 8) | (податак[Положај + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] податак, int Положај) {
        범위확인(податак, Положај, 4);
        return ((long) (податак[Положај] & 0xff) << 24)
                | ((long) (податак[Положај + 1] & 0xff) << 16)
                | ((long) (податак[Положај + 2] & 0xff) << 8)
                | (податак[Положај + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] податак, int Покрени, int дужина) {
        범위확인(податак, Покрени, дужина);
        long Збир = 0;
        int 끝 = Покрени + дужина;
        int Положај = Покрени;
        while (Положај + 1 < 끝) {
            Збир += 큰순서짧은정수(податак, Положај);
            Положај += 2;
        }
        if (Положај < 끝) {
            Збир += (податак[Положај] & 0xff) << 8;
        }
        while ((Збир >>> 16) != 0) {
            Збир = (Збир & 0xffff) + (Збир >>> 16);
        }
        return (int) (~Збир) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] податак) {
        return податак != null && податак.length >= 14;
    }

    public static int 이더넷상위규약(byte[] податак) {
        if (!이더넷틀인가(податак)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(податак, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] податак, int Положај) {
        if (податак == null || Положај < 0 || податак.length - Положај < 20) {
            return false;
        }
        int 판 = (податак[Положај] >>> 4) & 0xf;
        int 머리길이 = (податак[Положај] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && податак.length - Положај >= 머리길이;
    }

    private static void 범위확인(byte[] податак, int Покрени, int дужина) {
        if (податак == null || Покрени < 0 || дужина < 0 || Покрени > податак.length - дужина) {
            throw new IllegalArgumentException("통신망 податак 범위를 벗어났습니다.");
        }
    }
}

