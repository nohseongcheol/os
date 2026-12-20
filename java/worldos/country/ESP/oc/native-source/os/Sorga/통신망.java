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

    static int 수16(int[] 틀, int Posicion) { return (틀[Posicion] << 8) | 틀[Posicion + 1]; }
    static int 수32(int[] 틀, int Posicion) { return (수16(틀, Posicion) << 16) | 수16(틀, Posicion + 2); }
    static void 넣기16(int[] 틀, int Posicion, int Valor) { 틀[Posicion] = (Valor >>> 8) & 255; 틀[Posicion + 1] = Valor & 255; }
    static void 넣기32(int[] 틀, int Posicion, int Valor) { 넣기16(틀, Posicion, Valor >>> 16); 넣기16(틀, Posicion + 2, Valor); }
    static int Soma(int[] 틀, int Executar_2, int longor, int Valor) {
        for (int 번호 = 0; 번호 < longor; 번호 += 2)
            Valor += (틀[Executar_2 + 번호] << 8) | (번호 + 1 < longor ? 틀[Executar_2 + 번호 + 1] : 0);
        while ((Valor >>> 16) != 0) Valor = (Valor & 65535) + (Valor >>> 16);
        return Valor;
    }
    static int 가상머리합(int 출발, int 도착, int longor) {
        return (출발 >>> 16) + (출발 & 65535) + (도착 >>> 16) + (도착 & 65535) + 17 + longor;
    }

    static void 과정정리() {
        for (int 번호 = 0; 번호 < 4; 번호++) {
            접속번호들[번호] = 0; 받은길이[번호] = -1; 받은주소[번호] = 0; 받은접속번호[번호] = 0;
        }
        for (int 번호 = 0; 번호 < 64; 번호++) if (망장치구동기.받기(입력틀) == 0) break;
    }
    static int 번호(int 손잡이) { return 손잡이 >= 3 && 손잡이 < 7 && 접속번호들[손잡이 - 3] != 0 ? 손잡이 - 3 : -1; }
    static int Dobrir(int Numèro_de_pòrt) {
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Numèro_de_pòrt < 0 || Numèro_de_pòrt > 65535) return -22;
        if (Numèro_de_pòrt != 0) for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == Numèro_de_pòrt) return -98;
        for (int 번호 = 0; 번호 < 4; 번호++) if (접속번호들[번호] == 0) {
            if (Numèro_de_pòrt == 0) {
                Numèro_de_pòrt = 49152;
                boolean 겹침 = true;
                while (겹침) {
                    겹침 = false;
                    for (int 앞 = 0; 앞 < 4; 앞++) if (접속번호들[앞] == Numèro_de_pòrt) 겹침 = true;
                    if (겹침) Numèro_de_pòrt++;
                }
            }
            접속번호들[번호] = Numèro_de_pòrt; 받은길이[번호] = -1;
            return 번호 + 3;
        }
        return -24;
    }
    static int Tampar(int 손잡이) {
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
        망장치구동기.Mandar(출력틀, 42);
    }
    static void 주소처리(int longor) {
        if (longor < 42 || 수16(입력틀, 14) != 1 || 수16(입력틀, 16) != 0x0800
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
            망장치구동기.Mandar(출력틀, 42);
        }
    }

    static void 틀처리(int longor) {
        if (longor < 14 || longor > 입력틀.length) { 폐기수++; return; }
        boolean 자기 = true, 방송 = true;
        for (int 번호 = 0; 번호 < 6; 번호++) {
            if (입력틀[번호] != 망장치구동기.장치주소[번호]) 자기 = false;
            if (입력틀[번호] != 255) 방송 = false;
        }
        if (!자기 && !방송) return;
        if (수16(입력틀, 12) == 0x0806) { 주소처리(longor); return; }
        if (수16(입력틀, 12) != 0x0800) return;
        if (longor < 34 || (입력틀[14] >>> 4) != 4) { 폐기수++; return; }
        int 머리길이 = (입력틀[14] & 15) * 4, 전체길이 = 수16(입력틀, 16);
        if (머리길이 < 20 || 머리길이 > 60 || 전체길이 < 머리길이 + 8 || 전체길이 > longor - 14
            || (수16(입력틀, 20) & 0x3fff) != 0 || 입력틀[23] != 17
            || 수32(입력틀, 30) != 내주소 || Soma(입력틀, 14, 머리길이, 0) != 65535) { 폐기수++; return; }
        int Executar_2 = 14 + 머리길이, 자료길이 = 수16(입력틀, Executar_2 + 4);
        if (자료길이 < 8 || 자료길이 != 전체길이 - 머리길이 || 자료길이 > 1032) { 폐기수++; return; }
        int 출발 = 수32(입력틀, 26);
        if (수16(입력틀, Executar_2 + 6) != 0 && Soma(입력틀, Executar_2, 자료길이, 가상머리합(출발, 내주소, 자료길이)) != 65535) {
            폐기수++; return;
        }
        int 목적 = 수16(입력틀, Executar_2 + 2);
        for (int 칸 = 0; 칸 < 4; 칸++) if (접속번호들[칸] != 0 && 접속번호들[칸] == 목적) {
            if (받은길이[칸] >= 0) { 폐기수++; return; }
            받은길이[칸] = 자료길이 - 8; 받은주소[칸] = 출발; 받은접속번호[칸] = 수16(입력틀, Executar_2);
            for (int 번호 = 0; 번호 < 자료길이 - 8; 번호++) 받은자료[칸 * 1024 + 번호] = 입력틀[Executar_2 + 8 + 번호];
            return;
        }
    }

    static void 확인() {
        for (int 번호 = 0; 번호 < 16; 번호++) {
            int longor = 망장치구동기.받기(입력틀);
            if (longor == 0) return;
            틀처리(longor);
        }
    }
    static int 주소찾기(int Adreça) {
        if (Adreça == 0 || Adreça == -1 || (Adreça >>> 28) >= 14 || (Adreça >>> 24) == 127 || Adreça == 내주소) return -101;
        int Següent = (Adreça & 망경계) == (내주소 & 망경계) ? Adreça : 관문;
        if (Següent == 찾은주소) return 0;
        찾을주소 = Següent;
        int Executar_2 = Aparelh.밀리초(), 다음요청 = Executar_2;
        while (Aparelh.밀리초() - Executar_2 < 1000) {
            if (Aparelh.밀리초() - 다음요청 >= 0) { 주소요청(Següent); 다음요청 += 300; }
            확인();
            if (찾은주소 == Següent) return 0;
            Aparelh.잠시양보();
        }
        return -110;
    }
    static int Mandar(int 손잡이, int Adreça, int Numèro_de_pòrt, int[] 자료, int longor) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        if (망장치구동기.입출력기준주소 == 0) return -19;
        if (Numèro_de_pòrt < 1 || Numèro_de_pòrt > 65535 || longor < 0 || longor > 1024) return -22;
        int resultat = 주소찾기(Adreça);
        if (resultat < 0) return resultat;
        바깥머리(0x0800, false);
        출력틀[14] = 0x45; 출력틀[15] = 0; 넣기16(출력틀, 16, 28 + longor);
        넣기16(출력틀, 18, 식별자++); 넣기16(출력틀, 20, 0x4000);
        출력틀[22] = 64; 출력틀[23] = 17; 넣기16(출력틀, 24, 0);
        넣기32(출력틀, 26, 내주소); 넣기32(출력틀, 30, Adreça);
        넣기16(출력틀, 24, ~Soma(출력틀, 14, 20, 0));
        넣기16(출력틀, 34, 접속번호들[칸]); 넣기16(출력틀, 36, Numèro_de_pòrt);
        넣기16(출력틀, 38, longor + 8); 넣기16(출력틀, 40, 0);
        for (int 번호 = 0; 번호 < longor; 번호++) 출력틀[42 + 번호] = 자료[번호] & 255;
        int 검사합 = (~Soma(출력틀, 34, longor + 8, 가상머리합(내주소, Adreça, longor + 8))) & 65535;
        넣기16(출력틀, 40, 검사합 == 0 ? 65535 : 검사합);
        resultat = 망장치구동기.Mandar(출력틀, longor + 42);
        return resultat < 0 ? resultat : longor;
    }
    static int 받기(int 손잡이, int[] 자료, int capacitat, int Limit) {
        int 칸 = 번호(손잡이);
        if (칸 < 0) return -9;
        int Executar_2 = Aparelh.밀리초();
        while (true) {
            확인();
            int longor = 받은길이[칸];
            if (longor >= 0) {
                받은길이[칸] = -1;
                if (longor > capacitat) return -90;
                for (int 번호 = 0; 번호 < longor; 번호++) 자료[번호] = 받은자료[칸 * 1024 + 번호];
                return longor;
            }
            if (Limit == 0) return -11;
            if (Aparelh.밀리초() - Executar_2 >= Limit) return -110;
            Aparelh.잠시양보();
        }
    }
    static void Estat() {
        문자단말.Escritura(망장치구동기.입출력기준주소 == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        문자단말.Escritura("TX: "); 문자단말.수쓰기(망장치구동기.송신수);
        문자단말.Escritura(" RX: "); 문자단말.수쓰기(망장치구동기.수신수);
        문자단말.Escritura(" DROP: "); 문자단말.수쓰기(폐기수);
        문자단말.Escritura("\n");
    }
}
