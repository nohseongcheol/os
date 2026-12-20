// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Uzanto 과정의 파일서술자와 열린 Dosiero 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Celo = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int Ruli) {
        for (int indekso = Ruli; indekso < 서술자한도; indekso++) if (열린기술[indekso] == 0) return indekso;
        return -24;
    }
    static int 빈기술() {
        for (int indekso = 0; indekso < 서술자한도; indekso++) if (참조수[indekso] == 0) return indekso;
        return -24;
    }
    static int Konekti(int 서술자, int 기술, int 파일종류, int 파일대상, int Agordoj) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Agordoj & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Celo[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Agordoj & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int indekso = 0; indekso < 3; indekso++) Konekti(indekso, indekso, 1, indekso, indekso == 0 ? 0 : 1);
    }
    static void 과정정리() {
        for (int indekso = 0; indekso < 서술자한도; indekso++) if (열린기술[indekso] != 0) 파일닫기(indekso);
    }
    static int 파일닫기(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        열린기술[서술자] = 0; 서술자설정[서술자] = 0;
        참조수[기술]--;
        if (참조수[기술] == 0) {
            if (종류[기술] == 2) 주기억파일체계.열림수[Celo[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Fermu(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 bitoko 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int adreso) {
        if (!실행관리.범위(adreso, 1)) return -14;
        int pozicio = aparato.기억읽기(adreso) == '/' ? 1 : 0;
        for (int longo = 0; longo < 64; longo++) {
            if (!실행관리.범위(adreso + pozicio + longo, 1)) return -14;
            int Valoro = aparato.기억읽기(adreso + pozicio + longo);
            경로이름[longo] = Valoro;
            if (Valoro == 0) return longo == 0 ? -2 : (주기억파일체계.이름검사(경로이름, longo) ? longo : -22);
            if (Valoro == '/') return -20;
        }
        return -36;
    }
    static int Malfermi_dosieron(int 이름주소, int Agordoj, int 허가) {
        int longo = 경로읽기(이름주소);
        if (longo < 0) return longo;
        if ((Agordoj & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Agordoj & 3) == 3 || ((Agordoj & 비우기) != 0 && (Agordoj & 3) == 0)) return -22;
        int Dosiero = 주기억파일체계.찾기(경로이름, longo);
        if (Dosiero >= 0 && (Agordoj & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Dosiero == -2 && (Agordoj & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Dosiero == -2) {
            int rezulto = 주기억파일체계.저장(경로이름, longo, 경로이름, 0);
            if (rezulto < 0) return rezulto;
            Dosiero = 주기억파일체계.찾기(경로이름, longo);
            주기억파일체계.허가들[Dosiero] = 허가 & 511;
        }
        if (Dosiero < 0) return Dosiero;
        if ((Agordoj & 비우기) != 0) 주기억파일체계.크기들[Dosiero] = 0;
        주기억파일체계.열림수[Dosiero]++;
        return Konekti(서술자, 기술, 2, Dosiero, Agordoj);
    }
    static int 파일읽기(int 서술자, int 자료주소, int longo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (longo < 0) return -22;
        if (longo == 0) return 0;
        if (!실행관리.범위(자료주소, longo)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, longo, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < longo) {
                int Valoro = 문자단말.직렬읽기();
                if (Valoro < 0) Valoro = komputila_klavaro.Lego();
                if (Valoro < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (aparato.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); aparato.잠시양보();
                } else {
                    aparato.기억쓰기(자료주소 + 받은수, Valoro); 받은수++;
                }
            }
            return 받은수;
        }
        int Dosiero = Celo[기술], pozicio = 파일위치[기술];
        if (pozicio >= 주기억파일체계.크기들[Dosiero]) return 0;
        if (longo > 주기억파일체계.크기들[Dosiero] - pozicio) longo = 주기억파일체계.크기들[Dosiero] - pozicio;
        int 원본주소 = aparato.파일기억() + Dosiero * 주기억파일체계.최대크기 + pozicio;
        for (int indekso = 0; indekso < longo; indekso++) aparato.기억쓰기(자료주소 + indekso, aparato.기억읽기(원본주소 + indekso));
        파일위치[기술] += longo;
        return longo;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int longo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (longo < 0) return -22;
        if (longo == 0) return 0;
        if (!실행관리.범위(자료주소, longo)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (longo > 16384) longo = 16384;
            for (int indekso = 0; indekso < longo; indekso++) {
                int Valoro = aparato.기억읽기(자료주소 + indekso);
                문자단말.직렬바이트(Valoro); 문자단말.화면문자(Valoro);
            }
            return longo;
        }
        int Dosiero = Celo[기술], Amplekso = 주기억파일체계.크기들[Dosiero];
        int pozicio = (열기설정[기술] & 이어쓰기) != 0 ? Amplekso : 파일위치[기술];
        if (pozicio >= 주기억파일체계.최대크기) return -27;
        if (longo > 주기억파일체계.최대크기 - pozicio) longo = 주기억파일체계.최대크기 - pozicio;
        int 목적주소 = aparato.파일기억() + Dosiero * 주기억파일체계.최대크기;
        for (int indekso = Amplekso; indekso < pozicio; indekso++) aparato.기억쓰기(목적주소 + indekso, 0);
        for (int indekso = 0; indekso < longo; indekso++) aparato.기억쓰기(목적주소 + pozicio + indekso, aparato.기억읽기(자료주소 + indekso));
        파일위치[기술] = pozicio + longo;
        if (pozicio + longo > Amplekso) 주기억파일체계.크기들[Dosiero] = pozicio + longo;
        return longo;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int fono = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Celo[기술]]);
        if (변위 > 0 && fono > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -fono) return -22;
        파일위치[기술] = fono + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Agordoj) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Agordoj; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int longo = 경로읽기(이름주소);
        if (longo < 0) return longo;
        int Dosiero = 주기억파일체계.찾기(경로이름, longo);
        if (Dosiero < 0) return Dosiero;
        주기억파일체계.이름들[Dosiero * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int longo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || longo < 0) return -22;
        if (longo > 주기억파일체계.최대크기) return -27;
        int Dosiero = Celo[기술], adreso = aparato.파일기억() + Dosiero * 주기억파일체계.최대크기;
        for (int indekso = 주기억파일체계.크기들[Dosiero]; indekso < longo; indekso++) aparato.기억쓰기(adreso + indekso, 0);
        주기억파일체계.크기들[Dosiero] = longo;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int adreso) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(adreso, 48)) return -14;
        for (int indekso = 0; indekso < 12; indekso++) 실행관리.수쓰기(adreso + indekso * 4, 0);
        int Dosiero = Celo[기술], Amplekso = 종류[기술] == 2 ? 주기억파일체계.크기들[Dosiero] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Dosiero] : 438;
        실행관리.수쓰기(adreso, 1);
        실행관리.수쓰기(adreso + 4, 종류[기술] == 2 ? Dosiero + 1 : 100 + 기술);
        실행관리.수쓰기(adreso + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(adreso + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Dosiero * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(adreso + 28, Amplekso); 실행관리.수쓰기(adreso + 32, 512);
        실행관리.수쓰기(adreso + 36, (Amplekso + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Komando, int Valoro) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Komando == 0 || Komando == 1030) return 서술자복제(서술자, Valoro, false, Komando == 1030 ? 1 : 0);
        if (Komando == 1) return 서술자설정[서술자];
        if (Komando == 2) { if ((Valoro & ~1) != 0) return -22; 서술자설정[서술자] = Valoro; return 0; }
        if (Komando == 3) return 열기설정[기술];
        if (Komando == 4) {
            if ((Valoro & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Valoro & (이어쓰기 | 기다리지않기)); return 0;
        }
        return -95;
    }
    static int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
        if (주소체계 != 2) return -97;
        if (통신종류 != 2) return -93;
        if (규약번호 != 0 && 규약번호 != 17) return -93;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        return Konekti(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return 종류[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int adreso) {
        return aparato.기억읽기(adreso) << 24 | aparato.기억읽기(adreso + 1) << 16
            | aparato.기억읽기(adreso + 2) << 8 | aparato.기억읽기(adreso + 3);
    }
    static int 주소검사(int adreso, int longo) {
        if (longo < 16) return -22;
        if (!실행관리.범위(adreso, 16)) return -14;
        return 실행관리.짧은수(adreso) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int adreso, int longo) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int rezulto = 주소검사(adreso, longo);
        if (rezulto < 0) return rezulto;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(adreso + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Porda_numero = aparato.기억읽기(adreso + 2) << 8 | aparato.기억읽기(adreso + 3);
        rezulto = 통신망.Malfermu(Porda_numero);
        if (rezulto < 0) return rezulto;
        통신손잡이[기술] = rezulto; Celo[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int rezulto = 통신망.Malfermu(0);
        if (rezulto < 0) return rezulto;
        통신손잡이[기술] = rezulto;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int longo, int Agordoj, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Agordoj != 0) return -95;
        if (longo < 0 || longo > 1024) return -90;
        if (longo != 0 && !실행관리.범위(자료주소, longo)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int adreso = 실행관리.nombro(요청주소);
        int rezulto = 주소검사(adreso, 실행관리.nombro(요청주소 + 4));
        if (rezulto < 0) return rezulto;
        int Porda_numero = aparato.기억읽기(adreso + 2) << 8 | aparato.기억읽기(adreso + 3);
        if (Porda_numero == 0) return -22;
        rezulto = 자동묶기(기술);
        if (rezulto < 0) return rezulto;
        for (int indekso = 0; indekso < longo; indekso++) 전송자료[indekso] = aparato.기억읽기(자료주소 + indekso);
        return 통신망.Sendi(통신손잡이[기술], 주소32(adreso + 4), Porda_numero, 전송자료, longo);
    }
    static void 주소쓰기(int adreso, int longo, int 망주소, int Porda_numero) {
        for (int indekso = 0; indekso < longo && indekso < 16; indekso++) {
            int Valoro = 0;
            if (indekso == 0) Valoro = 2;
            if (indekso == 2) Valoro = Porda_numero >>> 8;
            if (indekso == 3) Valoro = Porda_numero;
            if (indekso >= 4 && indekso < 8) Valoro = 망주소 >>> (56 - indekso * 8);
            aparato.기억쓰기(adreso + indekso, Valoro & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int longo, int Agordoj, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Agordoj & ~64) != 0) return -95;
        if (longo < 0) return -22;
        if (longo != 0 && !실행관리.범위(자료주소, longo)) return -14;
        int adreso = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            adreso = 실행관리.nombro(요청주소); 주소길이주소 = 실행관리.nombro(요청주소 + 4);
            if (adreso != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.nombro(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(adreso, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int rezulto = 자동묶기(기술);
        if (rezulto < 0) return rezulto;
        int Ruli = aparato.milisekundo();
        while (true) {
            rezulto = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (rezulto != -11) break;
            if ((Agordoj & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && aparato.milisekundo() - Ruli >= 수신대기밀리초[기술]) return -11;
            if (aparato.사용자남은밀리초() <= 10) return -11;
            aparato.잠시양보();
        }
        if (rezulto < 0) return rezulto;
        if (rezulto > longo) rezulto = longo;
        for (int indekso = 0; indekso < rezulto; indekso++) aparato.기억쓰기(자료주소 + indekso, 전송자료[indekso]);
        if (adreso != 0) {
            주소쓰기(adreso, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return rezulto;
    }
    static int 통신주소읽기(int 서술자, int adreso, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int longo = 실행관리.nombro(길이주소);
        if (longo < 0) return -22;
        if (!실행관리.범위(adreso, longo < 16 ? longo : 16)) return -14;
        int 칸 = 통신망.indekso(통신손잡이[기술]);
        주소쓰기(adreso, longo, Celo[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milisekundo) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milisekundo < 0 || milisekundo > 2000) return -22;
        수신대기밀리초[기술] = milisekundo;
        return 0;
    }
}
