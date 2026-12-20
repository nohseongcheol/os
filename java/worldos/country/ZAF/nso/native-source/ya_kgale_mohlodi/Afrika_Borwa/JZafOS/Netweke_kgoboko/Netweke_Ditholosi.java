// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Afrika_Borwa.JZafOS.Netweke_kgoboko;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 paete_boleng 순서와 검사합 도구다. */
public final class Netweke_Ditholosi {
    private Netweke_Ditholosi() {
    }

    public static int 큰순서짧은정수(byte[] data, int Boemo) {
        범위확인(data, Boemo, 2);
        return ((data[Boemo] & 0xff) << 8) | (data[Boemo + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] data, int Boemo) {
        범위확인(data, Boemo, 4);
        return ((long) (data[Boemo] & 0xff) << 24)
                | ((long) (data[Boemo + 1] & 0xff) << 16)
                | ((long) (data[Boemo + 2] & 0xff) << 8)
                | (data[Boemo + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] data, int Diriša, int botelele_boleng) {
        범위확인(data, Diriša, botelele_boleng);
        long Palomoka = 0;
        int 끝 = Diriša + botelele_boleng;
        int Boemo = Diriša;
        while (Boemo + 1 < 끝) {
            Palomoka += 큰순서짧은정수(data, Boemo);
            Boemo += 2;
        }
        if (Boemo < 끝) {
            Palomoka += (data[Boemo] & 0xff) << 8;
        }
        while ((Palomoka >>> 16) != 0) {
            Palomoka = (Palomoka & 0xffff) + (Palomoka >>> 16);
        }
        return (int) (~Palomoka) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] data) {
        return data != null && data.length >= 14;
    }

    public static int 이더넷상위규약(byte[] data) {
        if (!이더넷틀인가(data)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(data, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] data, int Boemo) {
        if (data == null || Boemo < 0 || data.length - Boemo < 20) {
            return false;
        }
        int bešene_boleng = (data[Boemo] >>> 4) & 0xf;
        int Hlogo_botelele = (data[Boemo] & 0xf) * 4;
        return bešene_boleng == 4 && Hlogo_botelele >= 20 && data.length - Boemo >= Hlogo_botelele;
    }

    private static void 범위확인(byte[] data, int Diriša, int botelele_boleng) {
        if (data == null || Diriša < 0 || botelele_boleng < 0 || Diriša > data.length - botelele_boleng) {
            throw new IllegalArgumentException("Netweke_kgoboko data 범위를 벗어났습니다.");
        }
    }
}

