// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 bitoko 순서와 kontrolsumo 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] datumo, int pozicio) {
        범위확인(datumo, pozicio, 2);
        return ((datumo[pozicio] & 0xff) << 8) | (datumo[pozicio + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] datumo, int pozicio) {
        범위확인(datumo, pozicio, 4);
        return ((long) (datumo[pozicio] & 0xff) << 24)
                | ((long) (datumo[pozicio + 1] & 0xff) << 16)
                | ((long) (datumo[pozicio + 2] & 0xff) << 8)
                | (datumo[pozicio + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] datumo, int Ruli, int longo) {
        범위확인(datumo, Ruli, longo);
        long Sumo = 0;
        int 끝 = Ruli + longo;
        int pozicio = Ruli;
        while (pozicio + 1 < 끝) {
            Sumo += 큰순서짧은정수(datumo, pozicio);
            pozicio += 2;
        }
        if (pozicio < 끝) {
            Sumo += (datumo[pozicio] & 0xff) << 8;
        }
        while ((Sumo >>> 16) != 0) {
            Sumo = (Sumo & 0xffff) + (Sumo >>> 16);
        }
        return (int) (~Sumo) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] datumo) {
        return datumo != null && datumo.length >= 14;
    }

    public static int 이더넷상위규약(byte[] datumo) {
        if (!이더넷틀인가(datumo)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(datumo, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] datumo, int pozicio) {
        if (datumo == null || pozicio < 0 || datumo.length - pozicio < 20) {
            return false;
        }
        int versio = (datumo[pozicio] >>> 4) & 0xf;
        int 머리길이 = (datumo[pozicio] & 0xf) * 4;
        return versio == 4 && 머리길이 >= 20 && datumo.length - pozicio >= 머리길이;
    }

    private static void 범위확인(byte[] datumo, int Ruli, int longo) {
        if (datumo == null || Ruli < 0 || longo < 0 || Ruli > datumo.length - longo) {
            throw new IllegalArgumentException("통신망 datumo 범위를 벗어났습니다.");
        }
    }
}

