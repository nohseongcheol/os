// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 정적 IPv4/ARP/UDP. ambony_indrindra 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class 통신망 {
    static final int 내주소 = 0xc0a80064; /* ip.conf:IP */
    static final int 망경계 = 0xffffff00; /* ip.conf:NETMASK */
    static final int 관문 = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] 입력틀 = new int[1536], 출력틀 = new int[1536];
    static int[] 접속번호들 = new int[4], 받은길이 = new int[4], 받은주소 = new int[4], 받은접속번호 = new int[4];
    static int[] 받은자료 = new int[4096], 찾은장치 = new int[6];
    static int 찾을주소 = 0, 찾은주소 = 0, 식별자 = 0, 폐기수 = 0;

    static int 수16(int[] 틀, int petraka) { return (틀[petraka] << 8) | 틀[petraka + 1]; }
    static int 수32(int[] 틀, int petraka) { return (수16(틀, petraka) << 16) | 수16(틀, petraka + 2); }
    static void 넣기16(int[] 틀, int petraka, int Sanda) { 틀[petraka] = (Sanda >>> 8) & 255; 틀[petraka + 1] = Sanda & 255; }
    static void 넣기32(int[] 틀, int petraka, int Sanda) { 넣기16(틀, petraka, Sanda >>> 16); 넣기16(틀, petraka + 2, Sanda); }
    static int 합(int[] 틀, int Alefaso, int halavana, int Sanda) {
        for (int 번호 = 0; 번호 < halavana; 번호 += 2)
            Sanda += (틀[Alefaso + 번호] << 8) | (번호 + 1 < halavana ? 틀[Alefaso + 번호 + 1] : 0);
        while ((Sanda >>> 16) != 0) Sanda = (Sanda & 65535) + (Sanda >>> 16);
        return Sanda;
    }
    static int 가상머리합(int 출발, int 도착, int halavana) {
        return (출발 >>> 16) + (출발 & 65535) + (도착 >>> 16) + (도착 & 65535) + 17 + halavana;
    }

    static void 과정정리() {
        for (int 번호 = 0; 번호 < 4; 번호++) {
            접속번호들[번호] = 0; 받은길이[번호] = -1; 받은주소[번호] = 0; 받은접속번호[번호] = 0;
        }
        for (int 번호 = 0; 번호 < 64; 번호++) if (망장치구동기.받기(입력틀) == 0) break;
    }
    static int 번호(int 손잡이) { return 손잡이 >= 3 && 손잡이 < 7 && 접속번호들[손잡이 - 3] != 0 ? 손잡이 - 3 : -1; }
    static int Sokafy(int 접속번호) {
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (접속번호 < 0 || 접속번호 > 65535) return -22;
        if (접속번호 != 0) for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == 접속번호) return -98;
        for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == 0) {
            if (접속번호 == 0) {
                접속번호 = 49152;
                boolean 겹침 = true;
                while (겹침) {
                    겹침 = false;
                    for (int 앞 = 0; 앞 < 4; 앞++) if (접속번호들[앞] == 접속번호) 겹침 = true;
                    if (겹침) 접속번호++;
                }
            }
            접속번호들[번호] = 접속번호; 받은길이[번호] = -1;
            return 번호 + 3;
        }
        return -24;
    }
    static int hidio(int 손잡이) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        접속번호들[칸] = 0; 받은길이[칸] = -1;
        return 0;
    }
    static int 상대주소(int 손잡이) { int 칸 = 번호(손잡이); return 칸 < 0 ? -9 : 받은주소[칸]; }
    static int 상대접속번호(int 손잡이) { int 칸 = 번호(손잡이); return 칸 < 0 ? -9 : 받은접속번호[칸]; }

    static void 바깥머리(int lohavy, boolean 방송) {
        for (int 번호 = 0; 번호 < 6; 번호++) {
            출력틀[번호] = 방송 ? 255 : 찾은장치[번호];
            출력틀[6 + 번호] = 망장치구동기.장치주소[번호];
        }
        넣기16(출력틀, 12, lohavy);
    }
    static void 주소요청(int 목적) {
        바깥머리(0x0806, true);
        넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
        출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 1);
        for (int 번호 = 0; 번호 < 6; 번호++) {
            출력틀[22 + 번호] = 망장치구동기.장치주소[번호]; 출력틀[32 + 번호] = 0;
        }
        넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 목적);
        망장치구동기.보내기(출력틀, 42);
    }
    static void 주소처리(int halavana) {
        if (halavana < 42 || 수16(입력틀, 14) != 1 || 수16(입력틀, 16) != 0x0800
            || 입력틀[18] != 6 || 입력틀[19] != 4 || 수32(입력틀, 38) != 내주소) { 폐기수++; return; }
        int lohavy = 수16(입력틀, 20), 상대 = 수32(입력틀, 28);
        if (lohavy == 2 && 상대 == 찾을주소) {
            for (int 번호 = 0; 번호 < 6; 번호++) {
                if (입력틀[6 + 번호] != 입력틀[22 + 번호] || 입력틀[32 + 번호] != 망장치구동기.장치주소[번호]) return;
            }
            for (int 번호 = 0; 번호 < 6; 번호++) 찾은장치[번호] = 입력틀[22 + 번호];
            찾은주소 = 상대;
        } else if (lohavy == 1) {
            바깥머리(0x0806, false);
            넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
            출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 2);
            for (int 번호 = 0; 번호 < 6; 번호++) {
                출력틀[번호] = 입력틀[22 + 번호]; 출력틀[32 + 번호] = 입력틀[22 + 번호];
                출력틀[22 + 번호] = 망장치구동기.장치주소[번호];
            }
            넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 상대);
            망장치구동기.보내기(출력틀, 42);
        }
    }

    static void 틀처리(int halavana) {
        if (halavana < 14 || halavana > 입력틀.length) { 폐기수++; return; }
        boolean 자기 = true, 방송 = true;
        for (int 번호 = 0; 번호 < 6; 번호++) {
            if (입력틀[번호] != 망장치구동기.장치주소[번호]) 자기 = false;
            if (입력틀[번호] != 255) 방송 = false;
        }
        if (!자기 && !방송) return;
        if (수16(입력틀, 12) == 0x0806) { 주소처리(halavana); return; }
        if (수16(입력틀, 12) != 0x0800) return;
        if (halavana < 34 || (입력틀[14] >>> 4) != 4) { 폐기수++; return; }
        int 머리길이 = (입력틀[14] & 15) * 4, 전체길이 = 수16(입력틀, 16);
        if (머리길이 < 20 || 머리길이 > 60 || 전체길이 < 머리길이 + 8 || 전체길이 > halavana - 14
            || (수16(입력틀, 20) & 0x3fff) != 0 || 입력틀[23] != 17
            || 수32(입력틀, 30) != 내주소 || 합(입력틀, 14, 머리길이, 0) != 65535) { 폐기수++; return; }
        int Alefaso = 14 + 머리길이, 자료길이 = 수16(입력틀, Alefaso + 4);
        if (자료길이 < 8 || 자료길이 != 전체길이 - 머리길이 || 자료길이 > 1032) { 폐기수++; return; }
        int 출발 = 수32(입력틀, 26);
        if (수16(입력틀, Alefaso + 6) != 0 && 합(입력틀, Alefaso, 자료길이, 가상머리합(출발, 내주소, 자료길이)) != 65535) {
            폐기수++; return;
        }
        int 목적 = 수16(입력틀, Alefaso + 2);
        for (int 칸 = 0; 칸 < 4; 칸++) if (접속번호들[칸] != 0 && 접속번호들[칸] == 목적) {
            if (받은길이[칸] >= 0) { 폐기수++; return; }
            받은길이[칸] = 자료길이 - 8; 받은주소[칸] = 출발; 받은접속번호[칸] = 수16(입력틀, Alefaso);
            for (int 번호 = 0; 번호 < 자료길이 - 8; 번호++) 받은자료[칸 * 1024 + 번호] = 입력틀[Alefaso + 8 + 번호];
            return;
        }
    }

    static void 확인() {
        for (int 번호 = 0; 번호 < 16; 번호++) {
            int halavana = 망장치구동기.받기(입력틀);
            if (halavana == 0) return;
            틀처리(halavana);
        }
    }
    static int 주소찾기(int 주소) {
        if (주소 == 0 || 주소 == -1 || (주소 >>> 28) >= 14 || (주소 >>> 24) == 127 || 주소 == 내주소) return -101;
        int 다음 = (주소 & 망경계) == (내주소 & 망경계) ? 주소 : 관문;
        if (다음 == 찾은주소) return 0;
        찾을주소 = 다음;
        int Alefaso = 장치.밀리초(), 다음요청 = Alefaso;
        while (장치.밀리초() - Alefaso < 1000) {
            if (장치.밀리초() - 다음요청 >= 0) { 주소요청(다음); 다음요청 += 300; }
            확인();
            if (찾은주소 == 다음) return 0;
            장치.잠시양보();
        }
        return -110;
    }
    static int 보내기(int 손잡이, int 주소, int 접속번호, int[] 자료, int halavana) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (접속번호 < 1 || 접속번호 > 65535 || halavana < 0 || halavana > 1024) return -22;
        int vokatra = 주소찾기(주소);
        if (vokatra < 0) return vokatra;
        바깥머리(0x0800, false);
        출력틀[14] = 0x45; 출력틀[15] = 0; 넣기16(출력틀, 16, 28 + halavana);
        넣기16(출력틀, 18, 식별자++); 넣기16(출력틀, 20, 0x4000);
        출력틀[22] = 64; 출력틀[23] = 17; 넣기16(출력틀, 24, 0);
        넣기32(출력틀, 26, 내주소); 넣기32(출력틀, 30, 주소);
        넣기16(출력틀, 24, ~합(출력틀, 14, 20, 0));
        넣기16(출력틀, 34, 접속번호들[칸]); 넣기16(출력틀, 36, 접속번호);
        넣기16(출력틀, 38, halavana + 8); 넣기16(출력틀, 40, 0);
        for (int 번호 = 0; 번호 < halavana; 번호++) 출력틀[42 + 번호] = 자료[번호] & 255;
        int 검사합 = (~합(출력틀, 34, halavana + 8, 가상머리합(내주소, 주소, halavana + 8))) & 65535;
        넣기16(출력틀, 40, 검사합 == 0 ? 65535 : 검사합);
        vokatra = 망장치구동기.보내기(출력틀, halavana + 42);
        return vokatra < 0 ? vokatra : halavana;
    }
    static int 받기(int 손잡이, int[] 자료, int 용량, int 제한) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        int Alefaso = 장치.밀리초();
        while (true) {
            확인();
            int halavana = 받은길이[칸];
            if (halavana >= 0) {
                받은길이[칸] = -1;
                if (halavana > 용량) return -90;
                for (int 번호 = 0; 번호 < halavana; 번호++) 자료[번호] = 받은자료[칸 * 1024 + 번호];
                return halavana;
            }
            if (제한 == 0) return -11;
            if (장치.밀리초() - Alefaso >= 제한) return -110;
            장치.잠시양보();
        }
    }
    static void 상태() {
        문자단말.Manoratra(망장치구동기.입출력기준주소 == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        문자단말.Manoratra("TX: "); 문자단말.수쓰기(망장치구동기.송신수);
        문자단말.Manoratra(" RX: "); 문자단말.수쓰기(망장치구동기.수신수);
        문자단말.Manoratra(" DROP: "); 문자단말.수쓰기(폐기수);
        문자단말.Manoratra("\n");
    }
}
