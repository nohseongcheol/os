// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Civitas_Vaticana.JVatOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 octetus 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] 자료, int positiō) {
        범위확인(자료, positiō, 2);
        return ((자료[positiō] & 0xff) << 8) | (자료[positiō + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] 자료, int positiō) {
        범위확인(자료, positiō, 4);
        return ((long) (자료[positiō] & 0xff) << 24)
                | ((long) (자료[positiō + 1] & 0xff) << 16)
                | ((long) (자료[positiō + 2] & 0xff) << 8)
                | (자료[positiō + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] 자료, int 시작, int longitūdō) {
        범위확인(자료, 시작, longitūdō);
        long summa = 0;
        int 끝 = 시작 + longitūdō;
        int positiō = 시작;
        while (positiō + 1 < 끝) {
            summa += 큰순서짧은정수(자료, positiō);
            positiō += 2;
        }
        if (positiō < 끝) {
            summa += (자료[positiō] & 0xff) << 8;
        }
        while ((summa >>> 16) != 0) {
            summa = (summa & 0xffff) + (summa >>> 16);
        }
        return (int) (~summa) & 0xffff;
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

    public static boolean 상호통신망규약사판인가(byte[] 자료, int positiō) {
        if (자료 == null || positiō < 0 || 자료.length - positiō < 20) {
            return false;
        }
        int 판 = (자료[positiō] >>> 4) & 0xf;
        int 머리길이 = (자료[positiō] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && 자료.length - positiō >= 머리길이;
    }

    private static void 범위확인(byte[] 자료, int 시작, int longitūdō) {
        if (자료 == null || 시작 < 0 || longitūdō < 0 || 시작 > 자료.length - longitūdō) {
            throw new IllegalArgumentException("통신망 자료 범위를 벗어났습니다.");
        }
    }
}

