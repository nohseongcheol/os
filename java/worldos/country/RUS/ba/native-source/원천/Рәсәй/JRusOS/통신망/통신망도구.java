// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Рәсәй.JRusOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 байт 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] мәғлүмәт, int вазифа) {
        범위확인(мәғлүмәт, вазифа, 2);
        return ((мәғлүмәт[вазифа] & 0xff) << 8) | (мәғлүмәт[вазифа + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] мәғлүмәт, int вазифа) {
        범위확인(мәғлүмәт, вазифа, 4);
        return ((long) (мәғлүмәт[вазифа] & 0xff) << 24)
                | ((long) (мәғлүмәт[вазифа + 1] & 0xff) << 16)
                | ((long) (мәғлүмәт[вазифа + 2] & 0xff) << 8)
                | (мәғлүмәт[вазифа + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] мәғлүмәт, int 시작, int оҙонлоҡ) {
        범위확인(мәғлүмәт, 시작, оҙонлоҡ);
        long нәтижә = 0;
        int 끝 = 시작 + оҙонлоҡ;
        int вазифа = 시작;
        while (вазифа + 1 < 끝) {
            нәтижә += 큰순서짧은정수(мәғлүмәт, вазифа);
            вазифа += 2;
        }
        if (вазифа < 끝) {
            нәтижә += (мәғлүмәт[вазифа] & 0xff) << 8;
        }
        while ((нәтижә >>> 16) != 0) {
            нәтижә = (нәтижә & 0xffff) + (нәтижә >>> 16);
        }
        return (int) (~нәтижә) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] мәғлүмәт) {
        return мәғлүмәт != null && мәғлүмәт.length >= 14;
    }

    public static int 이더넷상위규약(byte[] мәғлүмәт) {
        if (!이더넷틀인가(мәғлүмәт)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(мәғлүмәт, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] мәғлүмәт, int вазифа) {
        if (мәғлүмәт == null || вазифа < 0 || мәғлүмәт.length - вазифа < 20) {
            return false;
        }
        int 판 = (мәғлүмәт[вазифа] >>> 4) & 0xf;
        int 머리길이 = (мәғлүмәт[вазифа] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && мәғлүмәт.length - вазифа >= 머리길이;
    }

    private static void 범위확인(byte[] мәғлүмәт, int 시작, int оҙонлоҡ) {
        if (мәғлүмәт == null || 시작 < 0 || оҙонлоҡ < 0 || 시작 > мәғлүмәт.length - оҙонлоҡ) {
            throw new IllegalArgumentException("통신망 мәғлүмәт 범위를 벗어났습니다.");
        }
    }
}

