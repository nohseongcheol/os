// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package פֿאַראייניגטע_שטאַטן.JUsaOS.통신망;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 בײַט 순서와 검사합 도구다. */
public final class 통신망도구 {
    private 통신망도구() {
    }

    public static int 큰순서짧은정수(byte[] דאַטן, int פּאָזיציע) {
        범위확인(דאַטן, פּאָזיציע, 2);
        return ((דאַטן[פּאָזיציע] & 0xff) << 8) | (דאַטן[פּאָזיציע + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] דאַטן, int פּאָזיציע) {
        범위확인(דאַטן, פּאָזיציע, 4);
        return ((long) (דאַטן[פּאָזיציע] & 0xff) << 24)
                | ((long) (דאַטן[פּאָזיציע + 1] & 0xff) << 16)
                | ((long) (דאַטן[פּאָזיציע + 2] & 0xff) << 8)
                | (דאַטן[פּאָזיציע + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] דאַטן, int 시작, int לענג) {
        범위확인(דאַטן, 시작, לענג);
        long 합 = 0;
        int 끝 = 시작 + לענג;
        int פּאָזיציע = 시작;
        while (פּאָזיציע + 1 < 끝) {
            합 += 큰순서짧은정수(דאַטן, פּאָזיציע);
            פּאָזיציע += 2;
        }
        if (פּאָזיציע < 끝) {
            합 += (דאַטן[פּאָזיציע] & 0xff) << 8;
        }
        while ((합 >>> 16) != 0) {
            합 = (합 & 0xffff) + (합 >>> 16);
        }
        return (int) (~합) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] דאַטן) {
        return דאַטן != null && דאַטן.length >= 14;
    }

    public static int 이더넷상위규약(byte[] דאַטן) {
        if (!이더넷틀인가(דאַטן)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(דאַטן, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] דאַטן, int פּאָזיציע) {
        if (דאַטן == null || פּאָזיציע < 0 || דאַטן.length - פּאָזיציע < 20) {
            return false;
        }
        int 판 = (דאַטן[פּאָזיציע] >>> 4) & 0xf;
        int 머리길이 = (דאַטן[פּאָזיציע] & 0xf) * 4;
        return 판 == 4 && 머리길이 >= 20 && דאַטן.length - פּאָזיציע >= 머리길이;
    }

    private static void 범위확인(byte[] דאַטן, int 시작, int לענג) {
        if (דאַטן == null || 시작 < 0 || לענג < 0 || 시작 > דאַטן.length - לענג) {
            throw new IllegalArgumentException("통신망 דאַטן 범위를 벗어났습니다.");
        }
    }
}

