// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ئێران.JIrnOS.تۆڕ_ستاك;

/** Ethernet/ARP/IPv4/ICMP/UDP 계층이 공유하는 بایت_نرخ 순서와 검사합 도구다. */
public final class تۆڕ_ئامرازەکان {
    private تۆڕ_ئامرازەکان() {
    }

    public static int 큰순서짧은정수(byte[] دەیتا, int شوێن) {
        범위확인(دەیتا, شوێن, 2);
        return ((دەیتا[شوێن] & 0xff) << 8) | (دەیتا[شوێن + 1] & 0xff);
    }

    public static long 큰순서정수(byte[] دەیتا, int شوێن) {
        범위확인(دەیتا, شوێن, 4);
        return ((long) (دەیتا[شوێن] & 0xff) << 24)
                | ((long) (دەیتا[شوێن + 1] & 0xff) << 16)
                | ((long) (دەیتا[شوێن + 2] & 0xff) << 8)
                | (دەیتا[شوێن + 3] & 0xffL);
    }

    public static int 인터넷검사합(byte[] دەیتا, int ڕادان, int درێژی_نرخ) {
        범위확인(دەیتا, ڕادان, درێژی_نرخ);
        long کۆ = 0;
        int 끝 = ڕادان + درێژی_نرخ;
        int شوێن = ڕادان;
        while (شوێن + 1 < 끝) {
            کۆ += 큰순서짧은정수(دەیتا, شوێن);
            شوێن += 2;
        }
        if (شوێن < 끝) {
            کۆ += (دەیتا[شوێن] & 0xff) << 8;
        }
        while ((کۆ >>> 16) != 0) {
            کۆ = (کۆ & 0xffff) + (کۆ >>> 16);
        }
        return (int) (~کۆ) & 0xffff;
    }

    public static boolean 이더넷틀인가(byte[] دەیتا) {
        return دەیتا != null && دەیتا.length >= 14;
    }

    public static int 이더넷상위규약(byte[] دەیتا) {
        if (!이더넷틀인가(دەیتا)) {
            throw new IllegalArgumentException("이더넷 틀이 너무 짧습니다.");
        }
        return 큰순서짧은정수(دەیتا, 12);
    }

    public static boolean 상호통신망규약사판인가(byte[] دەیتا, int شوێن) {
        if (دەیتا == null || شوێن < 0 || دەیتا.length - شوێن < 20) {
            return false;
        }
        int وەشان_نرخ = (دەیتا[شوێن] >>> 4) & 0xf;
        int سەرپەڕ_درێژی = (دەیتا[شوێن] & 0xf) * 4;
        return وەشان_نرخ == 4 && سەرپەڕ_درێژی >= 20 && دەیتا.length - شوێن >= سەرپەڕ_درێژی;
    }

    private static void 범위확인(byte[] دەیتا, int ڕادان, int درێژی_نرخ) {
        if (دەیتا == null || ڕادان < 0 || درێژی_نرخ < 0 || ڕادان > دەیتا.length - درێژی_نرخ) {
            throw new IllegalArgumentException("تۆڕ_ستاك دەیتا 범위를 벗어났습니다.");
        }
    }
}

