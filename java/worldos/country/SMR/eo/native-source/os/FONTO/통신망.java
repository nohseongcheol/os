// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 정적 IPv4/ARP/UDP. Maximum 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class 통신망 {
    static final int 내주소 = 0xc0a80064; /* ip.conf:IP */
    static final int 망경계 = 0xffffff00; /* ip.conf:NETMASK */
    static final int 관문 = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] 입력틀 = new int[1536], 출력틀 = new int[1536];
    static int[] 접속번호들 = new int[4], 받은길이 = new int[4], 받은주소 = new int[4], 받은접속번호 = new int[4];
    static int[] 받은자료 = new int[4096], 찾은장치 = new int[6];
    static int 찾을주소 = 0, 찾은주소 = 0, 식별자 = 0, 폐기수 = 0;

    static int 수16(int[] 틀, int pozicio) { return (틀[pozicio] << 8) | 틀[pozicio + 1]; }
    static int 수32(int[] 틀, int pozicio) { return (수16(틀, pozicio) << 16) | 수16(틀, pozicio + 2); }
    static void 넣기16(int[] 틀, int pozicio, int Valoro) { 틀[pozicio] = (Valoro >>> 8) & 255; 틀[pozicio + 1] = Valoro & 255; }
    static void 넣기32(int[] 틀, int pozicio, int Valoro) { 넣기16(틀, pozicio, Valoro >>> 16); 넣기16(틀, pozicio + 2, Valoro); }
    static int Sumo(int[] 틀, int Ruli, int longo, int Valoro) {
        for (int indekso = 0; indekso < longo; indekso += 2)
            Valoro += (틀[Ruli + indekso] << 8) | (indekso + 1 < longo ? 틀[Ruli + indekso + 1] : 0);
        while ((Valoro >>> 16) != 0) Valoro = (Valoro & 65535) + (Valoro >>> 16);
        return Valoro;
    }
    static int 가상머리합(int 출발, int 도착, int longo) {
        return (출발 >>> 16) + (출발 & 65535) + (도착 >>> 16) + (도착 & 65535) + 17 + longo;
    }

    static void 과정정리() {
        for (int indekso = 0; indekso < 4; indekso++) {
            접속번호들[indekso] = 0; 받은길이[indekso] = -1; 받은주소[indekso] = 0; 받은접속번호[indekso] = 0;
        }
        for (int indekso = 0; indekso < 64; indekso++) if (망장치구동기.받기(입력틀) == 0) break;
    }
    static int indekso(int 손잡이) { return 손잡이 >= 3 && 손잡이 < 7 && 접속번호들[손잡이 - 3] != 0 ? 손잡이 - 3 : -1; }
    static int Malfermu(int Porda_numero) {
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Porda_numero < 0 || Porda_numero > 65535) return -22;
        if (Porda_numero != 0) for (int indekso = 0; indekso < 4; indekso++) if (접속번호들[indekso] == Porda_numero) return -98;
        for (int indekso = 0; indekso < 4; indekso++) if (접속번호들[indekso] == 0) {
            if (Porda_numero == 0) {
                Porda_numero = 49152;
                boolean 겹침 = true;
                while (겹침) {
                    겹침 = false;
                    for (int 앞 = 0; 앞 < 4; 앞++) if (접속번호들[앞] == Porda_numero) 겹침 = true;
                    if (겹침) Porda_numero++;
                }
            }
            접속번호들[indekso] = Porda_numero; 받은길이[indekso] = -1;
            return indekso + 3;
        }
        return -24;
    }
    static int Fermu(int 손잡이) {
        int 칸 = indekso(손잡이);
        if (칸 < 0) return -9;
        접속번호들[칸] = 0; 받은길이[칸] = -1;
        return 0;
    }
    static int 상대주소(int 손잡이) { int 칸 = indekso(손잡이); return 칸 < 0 ? -9 : 받은주소[칸]; }
    static int 상대접속번호(int 손잡이) { int 칸 = indekso(손잡이); return 칸 < 0 ? -9 : 받은접속번호[칸]; }

    static void 바깥머리(int 종류, boolean 방송) {
        for (int indekso = 0; indekso < 6; indekso++) {
            출력틀[indekso] = 방송 ? 255 : 찾은장치[indekso];
            출력틀[6 + indekso] = 망장치구동기.장치주소[indekso];
        }
        넣기16(출력틀, 12, 종류);
    }
    static void 주소요청(int 목적) {
        바깥머리(0x0806, true);
        넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
        출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 1);
        for (int indekso = 0; indekso < 6; indekso++) {
            출력틀[22 + indekso] = 망장치구동기.장치주소[indekso]; 출력틀[32 + indekso] = 0;
        }
        넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 목적);
        망장치구동기.Sendi(출력틀, 42);
    }
    static void 주소처리(int longo) {
        if (longo < 42 || 수16(입력틀, 14) != 1 || 수16(입력틀, 16) != 0x0800
            || 입력틀[18] != 6 || 입력틀[19] != 4 || 수32(입력틀, 38) != 내주소) { 폐기수++; return; }
        int 종류 = 수16(입력틀, 20), 상대 = 수32(입력틀, 28);
        if (종류 == 2 && 상대 == 찾을주소) {
            for (int indekso = 0; indekso < 6; indekso++) {
                if (입력틀[6 + indekso] != 입력틀[22 + indekso] || 입력틀[32 + indekso] != 망장치구동기.장치주소[indekso]) return;
            }
            for (int indekso = 0; indekso < 6; indekso++) 찾은장치[indekso] = 입력틀[22 + indekso];
            찾은주소 = 상대;
        } else if (종류 == 1) {
            바깥머리(0x0806, false);
            넣기16(출력틀, 14, 1); 넣기16(출력틀, 16, 0x0800);
            출력틀[18] = 6; 출력틀[19] = 4; 넣기16(출력틀, 20, 2);
            for (int indekso = 0; indekso < 6; indekso++) {
                출력틀[indekso] = 입력틀[22 + indekso]; 출력틀[32 + indekso] = 입력틀[22 + indekso];
                출력틀[22 + indekso] = 망장치구동기.장치주소[indekso];
            }
            넣기32(출력틀, 28, 내주소); 넣기32(출력틀, 38, 상대);
            망장치구동기.Sendi(출력틀, 42);
        }
    }

    static void 틀처리(int longo) {
        if (longo < 14 || longo > 입력틀.length) { 폐기수++; return; }
        boolean 자기 = true, 방송 = true;
        for (int indekso = 0; indekso < 6; indekso++) {
            if (입력틀[indekso] != 망장치구동기.장치주소[indekso]) 자기 = false;
            if (입력틀[indekso] != 255) 방송 = false;
        }
        if (!자기 && !방송) return;
        if (수16(입력틀, 12) == 0x0806) { 주소처리(longo); return; }
        if (수16(입력틀, 12) != 0x0800) return;
        if (longo < 34 || (입력틀[14] >>> 4) != 4) { 폐기수++; return; }
        int 머리길이 = (입력틀[14] & 15) * 4, 전체길이 = 수16(입력틀, 16);
        if (머리길이 < 20 || 머리길이 > 60 || 전체길이 < 머리길이 + 8 || 전체길이 > longo - 14
            || (수16(입력틀, 20) & 0x3fff) != 0 || 입력틀[23] != 17
            || 수32(입력틀, 30) != 내주소 || Sumo(입력틀, 14, 머리길이, 0) != 65535) { 폐기수++; return; }
        int Ruli = 14 + 머리길이, 자료길이 = 수16(입력틀, Ruli + 4);
        if (자료길이 < 8 || 자료길이 != 전체길이 - 머리길이 || 자료길이 > 1032) { 폐기수++; return; }
        int 출발 = 수32(입력틀, 26);
        if (수16(입력틀, Ruli + 6) != 0 && Sumo(입력틀, Ruli, 자료길이, 가상머리합(출발, 내주소, 자료길이)) != 65535) {
            폐기수++; return;
        }
        int 목적 = 수16(입력틀, Ruli + 2);
        for (int 칸 = 0; 칸 < 4; 칸++) if (접속번호들[칸] != 0 && 접속번호들[칸] == 목적) {
            if (받은길이[칸] >= 0) { 폐기수++; return; }
            받은길이[칸] = 자료길이 - 8; 받은주소[칸] = 출발; 받은접속번호[칸] = 수16(입력틀, Ruli);
            for (int indekso = 0; indekso < 자료길이 - 8; indekso++) 받은자료[칸 * 1024 + indekso] = 입력틀[Ruli + 8 + indekso];
            return;
        }
    }

    static void 확인() {
        for (int indekso = 0; indekso < 16; indekso++) {
            int longo = 망장치구동기.받기(입력틀);
            if (longo == 0) return;
            틀처리(longo);
        }
    }
    static int 주소찾기(int adreso) {
        if (adreso == 0 || adreso == -1 || (adreso >>> 28) >= 14 || (adreso >>> 24) == 127 || adreso == 내주소) return -101;
        int Antaŭen = (adreso & 망경계) == (내주소 & 망경계) ? adreso : 관문;
        if (Antaŭen == 찾은주소) return 0;
        찾을주소 = Antaŭen;
        int Ruli = aparato.milisekundo(), 다음요청 = Ruli;
        while (aparato.milisekundo() - Ruli < 1000) {
            if (aparato.milisekundo() - 다음요청 >= 0) { 주소요청(Antaŭen); 다음요청 += 300; }
            확인();
            if (찾은주소 == Antaŭen) return 0;
            aparato.잠시양보();
        }
        return -110;
    }
    static int Sendi(int 손잡이, int adreso, int Porda_numero, int[] datumo, int longo) {
        int 칸 = indekso(손잡이);
        if (칸 < 0) return -9;
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Porda_numero < 1 || Porda_numero > 65535 || longo < 0 || longo > 1024) return -22;
        int rezulto = 주소찾기(adreso);
        if (rezulto < 0) return rezulto;
        바깥머리(0x0800, false);
        출력틀[14] = 0x45; 출력틀[15] = 0; 넣기16(출력틀, 16, 28 + longo);
        넣기16(출력틀, 18, 식별자++); 넣기16(출력틀, 20, 0x4000);
        출력틀[22] = 64; 출력틀[23] = 17; 넣기16(출력틀, 24, 0);
        넣기32(출력틀, 26, 내주소); 넣기32(출력틀, 30, adreso);
        넣기16(출력틀, 24, ~Sumo(출력틀, 14, 20, 0));
        넣기16(출력틀, 34, 접속번호들[칸]); 넣기16(출력틀, 36, Porda_numero);
        넣기16(출력틀, 38, longo + 8); 넣기16(출력틀, 40, 0);
        for (int indekso = 0; indekso < longo; indekso++) 출력틀[42 + indekso] = datumo[indekso] & 255;
        int kontrolsumo = (~Sumo(출력틀, 34, longo + 8, 가상머리합(내주소, adreso, longo + 8))) & 65535;
        넣기16(출력틀, 40, kontrolsumo == 0 ? 65535 : kontrolsumo);
        rezulto = 망장치구동기.Sendi(출력틀, longo + 42);
        return rezulto < 0 ? rezulto : longo;
    }
    static int 받기(int 손잡이, int[] datumo, int 용량, int Limo) {
        int 칸 = indekso(손잡이);
        if (칸 < 0) return -9;
        int Ruli = aparato.milisekundo();
        while (true) {
            확인();
            int longo = 받은길이[칸];
            if (longo >= 0) {
                받은길이[칸] = -1;
                if (longo > 용량) return -90;
                for (int indekso = 0; indekso < longo; indekso++) datumo[indekso] = 받은자료[칸 * 1024 + indekso];
                return longo;
            }
            if (Limo == 0) return -11;
            if (aparato.milisekundo() - Ruli >= Limo) return -110;
            aparato.잠시양보();
        }
    }
    static void Stato() {
        문자단말.Skribo(망장치구동기.입출력기준주소 == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        문자단말.Skribo("TX: "); 문자단말.수쓰기(망장치구동기.송신수);
        문자단말.Skribo(" RX: "); 문자단말.수쓰기(망장치구동기.수신수);
        문자단말.Skribo(" DROP: "); 문자단말.수쓰기(폐기수);
        문자단말.Skribo("\n");
    }
}
