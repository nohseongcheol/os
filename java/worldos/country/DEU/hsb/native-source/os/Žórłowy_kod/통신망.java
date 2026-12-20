// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 정적 IPv4/ARP/UDP. Maksimum 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class 통신망 {
    static final int 내주소 = 0xc0a80064; /* ip.conf:IP */
    static final int 망경계 = 0xffffff00; /* ip.conf:NETMASK */
    static final int 관문 = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] 입력틀 = new int[1536], 출력틀 = new int[1536];
    static int[] 접속번호들 = new int[4], 받은길이 = new int[4], 받은주소 = new int[4], 받은접속번호 = new int[4];
    static int[] 받은자료 = new int[4096], 찾은장치 = new int[6];
    static int 찾을주소 = 0, 찾은주소 = 0, 식별자 = 0, 폐기수 = 0;

    static int 수16(int[] 틀, int Pozicija) { return (틀[Pozicija] << 8) | 틀[Pozicija + 1]; }
    static int 수32(int[] 틀, int Pozicija) { return (수16(틀, Pozicija) << 16) | 수16(틀, Pozicija + 2); }
    static void 넣기16(int[] 틀, int Pozicija, int Hódnota) { 틀[Pozicija] = (Hódnota >>> 8) & 255; 틀[Pozicija + 1] = Hódnota & 255; }
    static void 넣기32(int[] 틀, int Pozicija, int Hódnota) { 넣기16(틀, Pozicija, Hódnota >>> 16); 넣기16(틀, Pozicija + 2, Hódnota); }
    static int Suma(int[] 틀, int 시작, int dołhota, int Hódnota) {
        for (int 번호 = 0; 번호 < dołhota; 번호 += 2)
            Hódnota += (틀[시작 + 번호] << 8) | (번호 + 1 < dołhota ? 틀[시작 + 번호 + 1] : 0);
        while ((Hódnota >>> 16) != 0) Hódnota = (Hódnota & 65535) + (Hódnota >>> 16);
        return Hódnota;
    }
    static int 가상머리합(int 출발, int 도착, int dołhota) {
        return (출발 >>> 16) + (출발 & 65535) + (도착 >>> 16) + (도착 & 65535) + 17 + dołhota;
    }

    static void 과정정리() {
        for (int 번호 = 0; 번호 < 4; 번호++) {
            접속번호들[번호] = 0; 받은길이[번호] = -1; 받은주소[번호] = 0; 받은접속번호[번호] = 0;
        }
        for (int 번호 = 0; 번호 < 64; 번호++) if (망장치구동기.받기(입력틀) == 0) break;
    }
    static int 번호(int 손잡이) { return 손잡이 >= 3 && 손잡이 < 7 && 접속번호들[손잡이 - 3] != 0 ? 손잡이 - 3 : -1; }
    static int Wočinić(int Portowe_čisło) {
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Portowe_čisło < 0 || Portowe_čisło > 65535) return -22;
        if (Portowe_čisło != 0) for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == Portowe_čisło) return -98;
        for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == 0) {
            if (Portowe_čisło == 0) {
                Portowe_čisło = 49152;
                boolean 겹침 = true;
                while (겹침) {
                    겹침 = false;
                    for (int 앞 = 0; 앞 < 4; 앞++) if (접속번호들[앞] == Portowe_čisło) 겹침 = true;
                    if (겹침) Portowe_čisło++;
                }
            }
            접속번호들[번호] = Portowe_čisło; 받은길이[번호] = -1;
            return 번호 + 3;
        }
        return -24;
    }
    static int Začinić(int 손잡이) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        접속번호들[칸] = 0; 받은길이[칸] = -1;
        return 0;
    }
    static int 상대주소(int 손잡이) { int 칸 = 번호(손잡이); return 칸 < 0 ? -9 : 받은주소[칸]; }
    static int 상대접속번호(int 손잡이) { int 칸 = 번호(손잡이); return 칸 < 0 ? -9 : 받은접속번호[칸]; }

    static void 바깥머리(int 종류, boolean 방송) {
        for (int 번호 = 0; 번호 < 6; 번호++) {
            출력틀[번호] = 방송 ? 255 : 찾은장치[번호];
            출력틀[6 + 번호] = 망장치구동기.장치주소[번호];
        }
        넣기16(출력틀, 12, 종류);
    }
    static void 주소요청(int 목적) {
        바깥머리(0x0806, true);
        넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
        출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 1);
        for (int 번호 = 0; 번호 < 6; 번호++) {
            출력틀[22 + 번호] = 망장치구동기.장치주소[번호]; 출력틀[32 + 번호] = 0;
        }
        넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 목적);
        망장치구동기.Pósłać(출력틀, 42);
    }
    static void 주소처리(int dołhota) {
        if (dołhota < 42 || 수16(입력틀, 14) != 1 || 수16(입력틀, 16) != 0x0800
            || 입력틀[18] != 6 || 입력틀[19] != 4 || 수32(입력틀, 38) != 내주소) { 폐기수++; return; }
        int 종류 = 수16(입력틀, 20), 상대 = 수32(입력틀, 28);
        if (종류 == 2 && 상대 == 찾을주소) {
            for (int 번호 = 0; 번호 < 6; 번호++) {
                if (입력틀[6 + 번호] != 입력틀[22 + 번호] || 입력틀[32 + 번호] != 망장치구동기.장치주소[번호]) return;
            }
            for (int 번호 = 0; 번호 < 6; 번호++) 찾은장치[번호] = 입력틀[22 + 번호];
            찾은주소 = 상대;
        } else if (종류 == 1) {
            바깥머리(0x0806, false);
            넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
            출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 2);
            for (int 번호 = 0; 번호 < 6; 번호++) {
                출력틀[번호] = 입력틀[22 + 번호]; 출력틀[32 + 번호] = 입력틀[22 + 번호];
                출력틀[22 + 번호] = 망장치구동기.장치주소[번호];
            }
            넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 상대);
            망장치구동기.Pósłać(출력틀, 42);
        }
    }

    static void 틀처리(int dołhota) {
        if (dołhota < 14 || dołhota > 입력틀.length) { 폐기수++; return; }
        boolean 자기 = true, 방송 = true;
        for (int 번호 = 0; 번호 < 6; 번호++) {
            if (입력틀[번호] != 망장치구동기.장치주소[번호]) 자기 = false;
            if (입력틀[번호] != 255) 방송 = false;
        }
        if (!자기 && !방송) return;
        if (수16(입력틀, 12) == 0x0806) { 주소처리(dołhota); return; }
        if (수16(입력틀, 12) != 0x0800) return;
        if (dołhota < 34 || (입력틀[14] >>> 4) != 4) { 폐기수++; return; }
        int 머리길이 = (입력틀[14] & 15) * 4, 전체길이 = 수16(입력틀, 16);
        if (머리길이 < 20 || 머리길이 > 60 || 전체길이 < 머리길이 + 8 || 전체길이 > dołhota - 14
            || (수16(입력틀, 20) & 0x3fff) != 0 || 입력틀[23] != 17
            || 수32(입력틀, 30) != 내주소 || Suma(입력틀, 14, 머리길이, 0) != 65535) { 폐기수++; return; }
        int 시작 = 14 + 머리길이, 자료길이 = 수16(입력틀, 시작 + 4);
        if (자료길이 < 8 || 자료길이 != 전체길이 - 머리길이 || 자료길이 > 1032) { 폐기수++; return; }
        int 출발 = 수32(입력틀, 26);
        if (수16(입력틀, 시작 + 6) != 0 && Suma(입력틀, 시작, 자료길이, 가상머리합(출발, 내주소, 자료길이)) != 65535) {
            폐기수++; return;
        }
        int 목적 = 수16(입력틀, 시작 + 2);
        for (int 칸 = 0; 칸 < 4; 칸++) if (접속번호들[칸] != 0 && 접속번호들[칸] == 목적) {
            if (받은길이[칸] >= 0) { 폐기수++; return; }
            받은길이[칸] = 자료길이 - 8; 받은주소[칸] = 출발; 받은접속번호[칸] = 수16(입력틀, 시작);
            for (int 번호 = 0; 번호 < 자료길이 - 8; 번호++) 받은자료[칸 * 1024 + 번호] = 입력틀[시작 + 8 + 번호];
            return;
        }
    }

    static void 확인() {
        for (int 번호 = 0; 번호 < 16; 번호++) {
            int dołhota = 망장치구동기.받기(입력틀);
            if (dołhota == 0) return;
            틀처리(dołhota);
        }
    }
    static int 주소찾기(int Adresa) {
        if (Adresa == 0 || Adresa == -1 || (Adresa >>> 28) >= 14 || (Adresa >>> 24) == 127 || Adresa == 내주소) return -101;
        int 다음 = (Adresa & 망경계) == (내주소 & 망경계) ? Adresa : 관문;
        if (다음 == 찾은주소) return 0;
        찾을주소 = 다음;
        int 시작 = grat.milisekunda(), 다음요청 = 시작;
        while (grat.milisekunda() - 시작 < 1000) {
            if (grat.milisekunda() - 다음요청 >= 0) { 주소요청(다음); 다음요청 += 300; }
            확인();
            if (찾은주소 == 다음) return 0;
            grat.잠시양보();
        }
        return -110;
    }
    static int Pósłać(int 손잡이, int Adresa, int Portowe_čisło, int[] 자료, int dołhota) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Portowe_čisło < 1 || Portowe_čisło > 65535 || dołhota < 0 || dołhota > 1024) return -22;
        int Wuslědk = 주소찾기(Adresa);
        if (Wuslědk < 0) return Wuslědk;
        바깥머리(0x0800, false);
        출력틀[14] = 0x45; 출력틀[15] = 0; 넣기16(출력틀, 16, 28 + dołhota);
        넣기16(출력틀, 18, 식별자++); 넣기16(출력틀, 20, 0x4000);
        출력틀[22] = 64; 출력틀[23] = 17; 넣기16(출력틀, 24, 0);
        넣기32(출력틀, 26, 내주소); 넣기32(출력틀, 30, Adresa);
        넣기16(출력틀, 24, ~Suma(출력틀, 14, 20, 0));
        넣기16(출력틀, 34, 접속번호들[칸]); 넣기16(출력틀, 36, Portowe_čisło);
        넣기16(출력틀, 38, dołhota + 8); 넣기16(출력틀, 40, 0);
        for (int 번호 = 0; 번호 < dołhota; 번호++) 출력틀[42 + 번호] = 자료[번호] & 255;
        int 검사합 = (~Suma(출력틀, 34, dołhota + 8, 가상머리합(내주소, Adresa, dołhota + 8))) & 65535;
        넣기16(출력틀, 40, 검사합 == 0 ? 65535 : 검사합);
        Wuslědk = 망장치구동기.Pósłać(출력틀, dołhota + 42);
        return Wuslědk < 0 ? Wuslědk : dołhota;
    }
    static int 받기(int 손잡이, int[] 자료, int 용량, int Limit) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        int 시작 = grat.milisekunda();
        while (true) {
            확인();
            int dołhota = 받은길이[칸];
            if (dołhota >= 0) {
                받은길이[칸] = -1;
                if (dołhota > 용량) return -90;
                for (int 번호 = 0; 번호 < dołhota; 번호++) 자료[번호] = 받은자료[칸 * 1024 + 번호];
                return dołhota;
            }
            if (Limit == 0) return -11;
            if (grat.milisekunda() - 시작 >= Limit) return -110;
            grat.잠시양보();
        }
    }
    static void 상태() {
        문자단말.Pisać(망장치구동기.입출력기준주소 == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        문자단말.Pisać("TX: "); 문자단말.수쓰기(망장치구동기.송신수);
        문자단말.Pisać(" RX: "); 문자단말.수쓰기(망장치구동기.수신수);
        문자단말.Pisać(" DROP: "); 문자단말.수쓰기(폐기수);
        문자단말.Pisać("\n");
    }
}
