// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Utilizaire 과정의 파일서술자와 열린 Fichièr 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Cibla = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int Executar_2) {
        for (int 번호 = Executar_2; 번호 < 서술자한도; 번호++) if (열린기술[번호] == 0) return 번호;
        return -24;
    }
    static int 빈기술() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (참조수[번호] == 0) return 번호;
        return -24;
    }
    static int Se_connectar(int 서술자, int 기술, int 파일종류, int 파일대상, int Paramètres) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Paramètres & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Cibla[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Paramètres & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) Se_connectar(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
    }
    static void 과정정리() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (열린기술[번호] != 0) 파일닫기(번호);
    }
    static int 파일닫기(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        열린기술[서술자] = 0; 서술자설정[서술자] = 0;
        참조수[기술]--;
        if (참조수[기술] == 0) {
            if (종류[기술] == 2) 주기억파일체계.열림수[Cibla[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Tampar(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 octets 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Adreça) {
        if (!실행관리.범위(Adreça, 1)) return -14;
        int Posicion = Aparelh.기억읽기(Adreça) == '/' ? 1 : 0;
        for (int longor = 0; longor < 64; longor++) {
            if (!실행관리.범위(Adreça + Posicion + longor, 1)) return -14;
            int Valor = Aparelh.기억읽기(Adreça + Posicion + longor);
            경로이름[longor] = Valor;
            if (Valor == 0) return longor == 0 ? -2 : (주기억파일체계.이름검사(경로이름, longor) ? longor : -22);
            if (Valor == '/') return -20;
        }
        return -36;
    }
    static int Dobrir_lo_fichièr(int 이름주소, int Paramètres, int 허가) {
        int longor = 경로읽기(이름주소);
        if (longor < 0) return longor;
        if ((Paramètres & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Paramètres & 3) == 3 || ((Paramètres & 비우기) != 0 && (Paramètres & 3) == 0)) return -22;
        int Fichièr = 주기억파일체계.찾기(경로이름, longor);
        if (Fichièr >= 0 && (Paramètres & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Fichièr == -2 && (Paramètres & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Fichièr == -2) {
            int resultat = 주기억파일체계.Sauva(경로이름, longor, 경로이름, 0);
            if (resultat < 0) return resultat;
            Fichièr = 주기억파일체계.찾기(경로이름, longor);
            주기억파일체계.허가들[Fichièr] = 허가 & 511;
        }
        if (Fichièr < 0) return Fichièr;
        if ((Paramètres & 비우기) != 0) 주기억파일체계.크기들[Fichièr] = 0;
        주기억파일체계.열림수[Fichièr]++;
        return Se_connectar(서술자, 기술, 2, Fichièr, Paramètres);
    }
    static int 파일읽기(int 서술자, int 자료주소, int longor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (longor < 0) return -22;
        if (longor == 0) return 0;
        if (!실행관리.범위(자료주소, longor)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, longor, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < longor) {
                int Valor = 문자단말.직렬읽기();
                if (Valor < 0) Valor = clavièr.Lectura();
                if (Valor < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Aparelh.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Aparelh.잠시양보();
                } else {
                    Aparelh.기억쓰기(자료주소 + 받은수, Valor); 받은수++;
                }
            }
            return 받은수;
        }
        int Fichièr = Cibla[기술], Posicion = 파일위치[기술];
        if (Posicion >= 주기억파일체계.크기들[Fichièr]) return 0;
        if (longor > 주기억파일체계.크기들[Fichièr] - Posicion) longor = 주기억파일체계.크기들[Fichièr] - Posicion;
        int 원본주소 = Aparelh.파일기억() + Fichièr * 주기억파일체계.최대크기 + Posicion;
        for (int 번호 = 0; 번호 < longor; 번호++) Aparelh.기억쓰기(자료주소 + 번호, Aparelh.기억읽기(원본주소 + 번호));
        파일위치[기술] += longor;
        return longor;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int longor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (longor < 0) return -22;
        if (longor == 0) return 0;
        if (!실행관리.범위(자료주소, longor)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (longor > 16384) longor = 16384;
            for (int 번호 = 0; 번호 < longor; 번호++) {
                int Valor = Aparelh.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Valor); 문자단말.화면문자(Valor);
            }
            return longor;
        }
        int Fichièr = Cibla[기술], Talha = 주기억파일체계.크기들[Fichièr];
        int Posicion = (열기설정[기술] & 이어쓰기) != 0 ? Talha : 파일위치[기술];
        if (Posicion >= 주기억파일체계.최대크기) return -27;
        if (longor > 주기억파일체계.최대크기 - Posicion) longor = 주기억파일체계.최대크기 - Posicion;
        int 목적주소 = Aparelh.파일기억() + Fichièr * 주기억파일체계.최대크기;
        for (int 번호 = Talha; 번호 < Posicion; 번호++) Aparelh.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < longor; 번호++) Aparelh.기억쓰기(목적주소 + Posicion + 번호, Aparelh.기억읽기(자료주소 + 번호));
        파일위치[기술] = Posicion + longor;
        if (Posicion + longor > Talha) 주기억파일체계.크기들[Fichièr] = Posicion + longor;
        return longor;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Cibla[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Paramètres) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Paramètres; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int longor = 경로읽기(이름주소);
        if (longor < 0) return longor;
        int Fichièr = 주기억파일체계.찾기(경로이름, longor);
        if (Fichièr < 0) return Fichièr;
        주기억파일체계.이름들[Fichièr * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int longor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || longor < 0) return -22;
        if (longor > 주기억파일체계.최대크기) return -27;
        int Fichièr = Cibla[기술], Adreça = Aparelh.파일기억() + Fichièr * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Fichièr]; 번호 < longor; 번호++) Aparelh.기억쓰기(Adreça + 번호, 0);
        주기억파일체계.크기들[Fichièr] = longor;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Adreça) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Adreça, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Adreça + 번호 * 4, 0);
        int Fichièr = Cibla[기술], Talha = 종류[기술] == 2 ? 주기억파일체계.크기들[Fichièr] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Fichièr] : 438;
        실행관리.수쓰기(Adreça, 1);
        실행관리.수쓰기(Adreça + 4, 종류[기술] == 2 ? Fichièr + 1 : 100 + 기술);
        실행관리.수쓰기(Adreça + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Adreça + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Fichièr * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Adreça + 28, Talha); 실행관리.수쓰기(Adreça + 32, 512);
        실행관리.수쓰기(Adreça + 36, (Talha + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Comanda, int Valor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Comanda == 0 || Comanda == 1030) return 서술자복제(서술자, Valor, false, Comanda == 1030 ? 1 : 0);
        if (Comanda == 1) return 서술자설정[서술자];
        if (Comanda == 2) { if ((Valor & ~1) != 0) return -22; 서술자설정[서술자] = Valor; return 0; }
        if (Comanda == 3) return 열기설정[기술];
        if (Comanda == 4) {
            if ((Valor & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Valor & (이어쓰기 | 기다리지않기)); return 0;
        }
        return -95;
    }
    static int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
        if (주소체계 != 2) return -97;
        if (통신종류 != 2) return -93;
        if (규약번호 != 0 && 규약번호 != 17) return -93;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        return Se_connectar(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return 종류[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int Adreça) {
        return Aparelh.기억읽기(Adreça) << 24 | Aparelh.기억읽기(Adreça + 1) << 16
            | Aparelh.기억읽기(Adreça + 2) << 8 | Aparelh.기억읽기(Adreça + 3);
    }
    static int 주소검사(int Adreça, int longor) {
        if (longor < 16) return -22;
        if (!실행관리.범위(Adreça, 16)) return -14;
        return 실행관리.짧은수(Adreça) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Adreça, int longor) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int resultat = 주소검사(Adreça, longor);
        if (resultat < 0) return resultat;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Adreça + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Numèro_de_pòrt = Aparelh.기억읽기(Adreça + 2) << 8 | Aparelh.기억읽기(Adreça + 3);
        resultat = 통신망.Dobrir(Numèro_de_pòrt);
        if (resultat < 0) return resultat;
        통신손잡이[기술] = resultat; Cibla[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int resultat = 통신망.Dobrir(0);
        if (resultat < 0) return resultat;
        통신손잡이[기술] = resultat;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int longor, int Paramètres, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Paramètres != 0) return -95;
        if (longor < 0 || longor > 1024) return -90;
        if (longor != 0 && !실행관리.범위(자료주소, longor)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Adreça = 실행관리.수(요청주소);
        int resultat = 주소검사(Adreça, 실행관리.수(요청주소 + 4));
        if (resultat < 0) return resultat;
        int Numèro_de_pòrt = Aparelh.기억읽기(Adreça + 2) << 8 | Aparelh.기억읽기(Adreça + 3);
        if (Numèro_de_pòrt == 0) return -22;
        resultat = 자동묶기(기술);
        if (resultat < 0) return resultat;
        for (int 번호 = 0; 번호 < longor; 번호++) 전송자료[번호] = Aparelh.기억읽기(자료주소 + 번호);
        return 통신망.Mandar(통신손잡이[기술], 주소32(Adreça + 4), Numèro_de_pòrt, 전송자료, longor);
    }
    static void 주소쓰기(int Adreça, int longor, int 망주소, int Numèro_de_pòrt) {
        for (int 번호 = 0; 번호 < longor && 번호 < 16; 번호++) {
            int Valor = 0;
            if (번호 == 0) Valor = 2;
            if (번호 == 2) Valor = Numèro_de_pòrt >>> 8;
            if (번호 == 3) Valor = Numèro_de_pòrt;
            if (번호 >= 4 && 번호 < 8) Valor = 망주소 >>> (56 - 번호 * 8);
            Aparelh.기억쓰기(Adreça + 번호, Valor & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int longor, int Paramètres, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Paramètres & ~64) != 0) return -95;
        if (longor < 0) return -22;
        if (longor != 0 && !실행관리.범위(자료주소, longor)) return -14;
        int Adreça = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Adreça = 실행관리.수(요청주소); 주소길이주소 = 실행관리.수(요청주소 + 4);
            if (Adreça != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.수(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Adreça, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int resultat = 자동묶기(기술);
        if (resultat < 0) return resultat;
        int Executar_2 = Aparelh.밀리초();
        while (true) {
            resultat = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (resultat != -11) break;
            if ((Paramètres & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Aparelh.밀리초() - Executar_2 >= 수신대기밀리초[기술]) return -11;
            if (Aparelh.사용자남은밀리초() <= 10) return -11;
            Aparelh.잠시양보();
        }
        if (resultat < 0) return resultat;
        if (resultat > longor) resultat = longor;
        for (int 번호 = 0; 번호 < resultat; 번호++) Aparelh.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Adreça != 0) {
            주소쓰기(Adreça, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return resultat;
    }
    static int 통신주소읽기(int 서술자, int Adreça, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int longor = 실행관리.수(길이주소);
        if (longor < 0) return -22;
        if (!실행관리.범위(Adreça, longor < 16 ? longor : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Adreça, longor, Cibla[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int 밀리초) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (밀리초 < 0 || 밀리초 > 2000) return -22;
        수신대기밀리초[기술] = 밀리초;
        return 0;
    }
}
