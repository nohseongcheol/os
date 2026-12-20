// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Aforika_Borwa.JZafOS.Neteweke_kokoanyodinepe;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 baete_Boleng 순서와 검사합 도구다. */
public final class Neteweke_Thuluse {
    private Neteweke_Thuluse() {
    }

    public static int 큰순서짧은정수(byte[] tshedimosetso, int felo) {
        범위확인(tshedimosetso, felo, 2);
        return ((tshedimosetso[felo] & 0xff) << 8) | (tshedimosetso[felo + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] tshedimosetso, int felo) {
        범위확인(tshedimosetso, felo, 4);
        return ((long) (tshedimosetso[felo] & 0xff) << 24)
                | ((long) (tshedimosetso[felo + 1] & 0xff) << 16)
                | ((long) (tshedimosetso[felo + 2] & 0xff) << 8)
                | (tshedimosetso[felo + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] tshedimosetso, int dirisa, int boleele_Boleng) {
        범위확인(tshedimosetso, dirisa, boleele_Boleng);
        long Palo = 0;
        int 끝 = dirisa + boleele_Boleng;
        int felo = dirisa;
        while (felo + 1 < 끝) {
            Palo += 큰순서짧은정수(tshedimosetso, felo);
            felo += 2;
        }
        if (felo < 끝) {
            Palo += (tshedimosetso[felo] & 0xff) << 8;
        }
        while ((Palo >>> 16) != 0) {
            Palo = (Palo & 0xffff) + (Palo >>> 16);
        }
        return (int) (~Palo) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] tshedimosetso) {
        return tshedimosetso != null && tshedimosetso.length >= 14;
    }

    public static int 이더넷상위규약(byte[] tshedimosetso) {
        if (!이더넷틀인가(tshedimosetso)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(tshedimosetso, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] tshedimosetso, int felo) {
        if (tshedimosetso == null || felo < 0 || tshedimosetso.length - felo < 20) {
            return false;
        }
        int kgaolo_Boleng = (tshedimosetso[felo] >>> 4) & 0xf;
        int setlhogo_boleele = (tshedimosetso[felo] & 0xf) * 4;
        return kgaolo_Boleng == 4 && setlhogo_boleele >= 20 && tshedimosetso.length - felo >= setlhogo_boleele;
    }

    private static void 범위확인(byte[] tshedimosetso, int dirisa, int boleele_Boleng) {
        if (tshedimosetso == null || dirisa < 0 || boleele_Boleng < 0 || dirisa > tshedimosetso.length - boleele_Boleng) {
            throw new IllegalArgumentException("Neteweke_kokoanyodinepe tshedimosetso 범위를 벗어났습니다.");
        }
    }
}

