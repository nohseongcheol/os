// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 첫 komputila_reto 계층: 단일 커널 안의 IPv4/UDP 루프백 전송.
 * 외부 IP는 ENETUNREACH. Ethernet/IP 패킷 드라이버를 대신한다고 표시하지 않는다.
 * 끝점 8개, 끝점당 전문 4개, 전문당 512바이트. 모든 호출은 비차단이다.
 */
public final class 되돌림망 {
    static int[] 사용 = new int[8];
    static int[] 창구 = new int[8];
    static int[] adreso = new int[8];
    static int[] 앞 = new int[8];
    static int[] 개수 = new int[8];
    static int[] 받은창구 = new int[8];
    static int[] longo = new int[32];
    static int[] 보낸창구 = new int[32];
    static int[] datumo = new int[32 * 512];
    static int[] 전달 = new int[512];
    static int 다음창구 = 49152;
    static int 확인(int indekso) { return indekso >= 32 && indekso < 40 && 사용[indekso - 32] != 0 ? indekso - 32 : -1; }
    static boolean 겹침(int indekso) {
        for (int 칸 = 0; 칸 < 8; 칸++) if (사용[칸] != 0 && 창구[칸] == indekso) return true;
        return false;
    }
    static int 임시창구() {
        for (int 시도 = 0; 시도 < 16; 시도++) {
            int kandidato = 다음창구++;
            if (다음창구 > 65535) 다음창구 = 49152;
            if (!겹침(kandidato)) return kandidato;
        }
        return -98;
    }
    public static int 만들기(int 영역, int 종류, int 규약) {
        if (영역 != 2) return -97;
        if (종류 != 2 || (규약 != 0 && 규약 != 17)) return -93;
        for (int 칸 = 0; 칸 < 8; 칸++) if (사용[칸] == 0) {
            사용[칸] = 1; 창구[칸] = 0; adreso[칸] = 0; 앞[칸] = 0; 개수[칸] = 0; 받은창구[칸] = 0;
            return 칸 + 32;
        }
        return -24;
    }
    public static int 묶기(int indekso, int 망주소, int 창구번호) {
        int 칸 = 확인(indekso);
        if (칸 < 0) return -9;
        if (망주소 != 0 && 망주소 != 0x7f000001) return -99;
        if (창구[칸] != 0 || 창구번호 < 0 || 창구번호 > 65535) return -22;
        if (창구번호 == 0) 창구번호 = 임시창구();
        if (창구번호 < 0) return 창구번호;
        if (겹침(창구번호)) return -98;
        창구[칸] = 창구번호; adreso[칸] = 망주소; return 0;
    }
    public static int 자료넣기(int indekso, int Valoro) {
        if (indekso < 0 || indekso >= 512) return -22;
        전달[indekso] = Valoro & 255; return 0;
    }
    public static int 자료읽기(int indekso) { return indekso >= 0 && indekso < 512 ? 전달[indekso] : -22; }
    public static int Sendi(int indekso, int 망주소, int 창구번호, int Amplekso) {
        int 칸 = 확인(indekso);
        if (칸 < 0) return -9;
        if (망주소 != 0x7f000001) return -101;
        if (창구번호 < 1 || 창구번호 > 65535) return -22;
        if (Amplekso < 0 || Amplekso > 512) return -90;
        if (창구[칸] == 0) {
            int rezulto = 묶기(indekso, 0x7f000001, 0);
            if (rezulto < 0) return rezulto;
        }
        int 목적 = -1;
        for (int kandidato = 0; kandidato < 8; kandidato++) if (사용[kandidato] != 0 && 창구[kandidato] == 창구번호) 목적 = kandidato;
        if (목적 < 0) return -111;
        if (개수[목적] == 4) return -11;
        int 자리 = 목적 * 4 + (앞[목적] + 개수[목적]) % 4;
        for (int bitoko = 0; bitoko < Amplekso; bitoko++) datumo[자리 * 512 + bitoko] = 전달[bitoko];
        longo[자리] = Amplekso; 보낸창구[자리] = 창구[칸]; 개수[목적]++;
        return Amplekso;
    }
    public static int 받기(int indekso, int 용량) {
        int 칸 = 확인(indekso);
        if (칸 < 0) return -9;
        if (용량 < 0 || 용량 > 512) return -22;
        if (개수[칸] == 0) return -11;
        int 자리 = 칸 * 4 + 앞[칸];
        int Amplekso = longo[자리] < 용량 ? longo[자리] : 용량;
        for (int bitoko = 0; bitoko < Amplekso; bitoko++) 전달[bitoko] = datumo[자리 * 512 + bitoko];
        받은창구[칸] = 보낸창구[자리]; 앞[칸] = (앞[칸] + 1) % 4; 개수[칸]--;
        return Amplekso;
    }
    public static int 창구읽기(int indekso) { int 칸 = 확인(indekso); return 칸 < 0 ? -9 : 창구[칸]; }
    public static int 주소읽기(int indekso) { int 칸 = 확인(indekso); return 칸 < 0 ? -9 : adreso[칸]; }
    public static int 보낸곳(int indekso) { int 칸 = 확인(indekso); return 칸 < 0 ? -9 : 받은창구[칸]; }
    public static int Fermu(int indekso) {
        int 칸 = 확인(indekso); if (칸 < 0) return -9;
        사용[칸] = 0; 개수[칸] = 0; 창구[칸] = 0; return 0;
    }
}
