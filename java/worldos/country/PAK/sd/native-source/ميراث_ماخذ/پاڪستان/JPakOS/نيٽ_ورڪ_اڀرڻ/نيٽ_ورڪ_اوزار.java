// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package پاڪستان.JPakOS.نيٽ_ورڪ_اڀرڻ;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 بائٽ_قدر 순서와 검사합 도구다. */
public final class نيٽ_ورڪ_اوزار {
    private نيٽ_ورڪ_اوزار() {
    }

    public static int 큰순서짧은정수(byte[] ڪوائف, int بيهڪ) {
        범위확인(ڪوائف, بيهڪ, 2);
        return ((ڪوائف[بيهڪ] & 0xff) << 8) | (ڪوائف[بيهڪ + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] ڪوائف, int بيهڪ) {
        범위확인(ڪوائف, بيهڪ, 4);
        return ((long) (ڪوائف[بيهڪ] & 0xff) << 24)
                | ((long) (ڪوائف[بيهڪ + 1] & 0xff) << 16)
                | ((long) (ڪوائف[بيهڪ + 2] & 0xff) << 8)
                | (ڪوائف[بيهڪ + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] ڪوائف, int هلائڻ, int لمبائي_قدر) {
        범위확인(ڪوائف, هلائڻ, لمبائي_قدر);
        long جوڙ = 0;
        int 끝 = هلائڻ + لمبائي_قدر;
        int بيهڪ = هلائڻ;
        while (بيهڪ + 1 < 끝) {
            جوڙ += 큰순서짧은정수(ڪوائف, بيهڪ);
            بيهڪ += 2;
        }
        if (بيهڪ < 끝) {
            جوڙ += (ڪوائف[بيهڪ] & 0xff) << 8;
        }
        while ((جوڙ >>> 16) != 0) {
            جوڙ = (جوڙ & 0xffff) + (جوڙ >>> 16);
        }
        return (int) (~جوڙ) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] ڪوائف) {
        return ڪوائف != null && ڪوائف.length >= 14;
    }

    public static int 이더넷상위규약(byte[] ڪوائف) {
        if (!이더넷틀인가(ڪوائف)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(ڪوائف, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] ڪوائف, int بيهڪ) {
        if (ڪوائف == null || بيهڪ < 0 || ڪوائف.length - بيهڪ < 20) {
            return false;
        }
        int ورزين_قدر = (ڪوائف[بيهڪ] >>> 4) & 0xf;
        int هيڊر_لمبائي = (ڪوائف[بيهڪ] & 0xf) * 4;
        return ورزين_قدر == 4 && هيڊر_لمبائي >= 20 && ڪوائف.length - بيهڪ >= هيڊر_لمبائي;
    }

    private static void 범위확인(byte[] ڪوائف, int هلائڻ, int لمبائي_قدر) {
        if (ڪوائف == null || هلائڻ < 0 || لمبائي_قدر < 0 || هلائڻ > ڪوائف.length - لمبائي_قدر) {
            throw new IllegalArgumentException("نيٽ_ورڪ_اڀرڻ ڪوائف 범위를 벗어났습니다.");
        }
    }
}

