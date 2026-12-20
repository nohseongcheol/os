// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол_Улс.JMngOS.Сүлжээ_давхцал;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 байт_утга 순서와 검사합 도구다. */
public final class Сүлжээ_Хэрэгслүүд {
    private Сүлжээ_Хэрэгслүүд() {
    }

    public static int 큰순서짧은정수(byte[] өгөгдөл, int Байрлал) {
        범위확인(өгөгдөл, Байрлал, 2);
        return ((өгөгдөл[Байрлал] & 0xff) << 8) | (өгөгдөл[Байрлал + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] өгөгдөл, int Байрлал) {
        범위확인(өгөгдөл, Байрлал, 4);
        return ((long) (өгөгдөл[Байрлал] & 0xff) << 24)
                | ((long) (өгөгдөл[Байрлал + 1] & 0xff) << 16)
                | ((long) (өгөгдөл[Байрлал + 2] & 0xff) << 8)
                | (өгөгдөл[Байрлал + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] өгөгдөл, int Ажиллуулах, int урт_утга) {
        범위확인(өгөгдөл, Ажиллуулах, урт_утга);
        long Нийлбэр = 0;
        int 끝 = Ажиллуулах + урт_утга;
        int Байрлал = Ажиллуулах;
        while (Байрлал + 1 < 끝) {
            Нийлбэр += 큰순서짧은정수(өгөгдөл, Байрлал);
            Байрлал += 2;
        }
        if (Байрлал < 끝) {
            Нийлбэр += (өгөгдөл[Байрлал] & 0xff) << 8;
        }
        while ((Нийлбэр >>> 16) != 0) {
            Нийлбэр = (Нийлбэр & 0xffff) + (Нийлбэр >>> 16);
        }
        return (int) (~Нийлбэр) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] өгөгдөл) {
        return өгөгдөл != null && өгөгдөл.length >= 14;
    }

    public static int 이더넷상위규약(byte[] өгөгдөл) {
        if (!이더넷틀인가(өгөгдөл)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(өгөгдөл, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] өгөгдөл, int Байрлал) {
        if (өгөгдөл == null || Байрлал < 0 || өгөгдөл.length - Байрлал < 20) {
            return false;
        }
        int хувилбар_утга = (өгөгдөл[Байрлал] >>> 4) & 0xf;
        int Толгой_урт = (өгөгдөл[Байрлал] & 0xf) * 4;
        return хувилбар_утга == 4 && Толгой_урт >= 20 && өгөгдөл.length - Байрлал >= Толгой_урт;
    }

    private static void 범위확인(byte[] өгөгдөл, int Ажиллуулах, int урт_утга) {
        if (өгөгдөл == null || Ажиллуулах < 0 || урт_утга < 0 || Ажиллуулах > өгөгдөл.length - урт_утга) {
            throw new IllegalArgumentException("Сүлжээ_давхцал өгөгдөл 범위를 벗어났습니다.");
        }
    }
}

