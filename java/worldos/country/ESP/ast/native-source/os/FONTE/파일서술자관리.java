// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Usuariu 과정의 파일서술자와 열린 Ficheru 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] clas = new int[서술자한도], Oxetivu = new int[서술자한도];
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
    static int Coneutar(int 서술자, int 기술, int 파일종류, int 파일대상, int Axustes) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Axustes & 실행시닫기) != 0 ? 1 : 0;
        clas[기술] = 파일종류; Oxetivu[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Axustes & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) Coneutar(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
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
            if (clas[기술] == 2) 주기억파일체계.열림수[Oxetivu[기술]]--;
            if (clas[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Zarrar(통신손잡이[기술]);
            clas[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Señes) {
        if (!실행관리.범위(Señes, 1)) return -14;
        int Posición = Preséu.기억읽기(Señes) == '/' ? 1 : 0;
        for (int llonxitú = 0; llonxitú < 64; llonxitú++) {
            if (!실행관리.범위(Señes + Posición + llonxitú, 1)) return -14;
            int Valor = Preséu.기억읽기(Señes + Posición + llonxitú);
            경로이름[llonxitú] = Valor;
            if (Valor == 0) return llonxitú == 0 ? -2 : (주기억파일체계.이름검사(경로이름, llonxitú) ? llonxitú : -22);
            if (Valor == '/') return -20;
        }
        return -36;
    }
    static int Abrir_un_ficheru(int 이름주소, int Axustes, int 허가) {
        int llonxitú = 경로읽기(이름주소);
        if (llonxitú < 0) return llonxitú;
        if ((Axustes & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Axustes & 3) == 3 || ((Axustes & 비우기) != 0 && (Axustes & 3) == 0)) return -22;
        int Ficheru = 주기억파일체계.찾기(경로이름, llonxitú);
        if (Ficheru >= 0 && (Axustes & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Ficheru == -2 && (Axustes & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Ficheru == -2) {
            int resultáu = 주기억파일체계.저장(경로이름, llonxitú, 경로이름, 0);
            if (resultáu < 0) return resultáu;
            Ficheru = 주기억파일체계.찾기(경로이름, llonxitú);
            주기억파일체계.허가들[Ficheru] = 허가 & 511;
        }
        if (Ficheru < 0) return Ficheru;
        if ((Axustes & 비우기) != 0) 주기억파일체계.크기들[Ficheru] = 0;
        주기억파일체계.열림수[Ficheru]++;
        return Coneutar(서술자, 기술, 2, Ficheru, Axustes);
    }
    static int 파일읽기(int 서술자, int 자료주소, int llonxitú) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (llonxitú < 0) return -22;
        if (llonxitú == 0) return 0;
        if (!실행관리.범위(자료주소, llonxitú)) return -14;
        if (clas[기술] == 3) return 자료전문받기(서술자, 자료주소, llonxitú, 0, 0);
        if (clas[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < llonxitú) {
                int Valor = 문자단말.직렬읽기();
                if (Valor < 0) Valor = tecláu.Llectura();
                if (Valor < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Preséu.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Preséu.잠시양보();
                } else {
                    Preséu.기억쓰기(자료주소 + 받은수, Valor); 받은수++;
                }
            }
            return 받은수;
        }
        int Ficheru = Oxetivu[기술], Posición = 파일위치[기술];
        if (Posición >= 주기억파일체계.크기들[Ficheru]) return 0;
        if (llonxitú > 주기억파일체계.크기들[Ficheru] - Posición) llonxitú = 주기억파일체계.크기들[Ficheru] - Posición;
        int 원본주소 = Preséu.파일기억() + Ficheru * 주기억파일체계.최대크기 + Posición;
        for (int 번호 = 0; 번호 < llonxitú; 번호++) Preséu.기억쓰기(자료주소 + 번호, Preséu.기억읽기(원본주소 + 번호));
        파일위치[기술] += llonxitú;
        return llonxitú;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int llonxitú) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (llonxitú < 0) return -22;
        if (llonxitú == 0) return 0;
        if (!실행관리.범위(자료주소, llonxitú)) return -14;
        if (clas[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (clas[기술] == 1) {
            if (llonxitú > 16384) llonxitú = 16384;
            for (int 번호 = 0; 번호 < llonxitú; 번호++) {
                int Valor = Preséu.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Valor); 문자단말.화면문자(Valor);
            }
            return llonxitú;
        }
        int Ficheru = Oxetivu[기술], Tamañu = 주기억파일체계.크기들[Ficheru];
        int Posición = (열기설정[기술] & 이어쓰기) != 0 ? Tamañu : 파일위치[기술];
        if (Posición >= 주기억파일체계.최대크기) return -27;
        if (llonxitú > 주기억파일체계.최대크기 - Posición) llonxitú = 주기억파일체계.최대크기 - Posición;
        int 목적주소 = Preséu.파일기억() + Ficheru * 주기억파일체계.최대크기;
        for (int 번호 = Tamañu; 번호 < Posición; 번호++) Preséu.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < llonxitú; 번호++) Preséu.기억쓰기(목적주소 + Posición + 번호, Preséu.기억읽기(자료주소 + 번호));
        파일위치[기술] = Posición + llonxitú;
        if (Posición + llonxitú > Tamañu) 주기억파일체계.크기들[Ficheru] = Posición + llonxitú;
        return llonxitú;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (clas[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Oxetivu[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Axustes) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Axustes; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int llonxitú = 경로읽기(이름주소);
        if (llonxitú < 0) return llonxitú;
        int Ficheru = 주기억파일체계.찾기(경로이름, llonxitú);
        if (Ficheru < 0) return Ficheru;
        주기억파일체계.이름들[Ficheru * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int llonxitú) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (clas[기술] != 2 || (열기설정[기술] & 3) == 0 || llonxitú < 0) return -22;
        if (llonxitú > 주기억파일체계.최대크기) return -27;
        int Ficheru = Oxetivu[기술], Señes = Preséu.파일기억() + Ficheru * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Ficheru]; 번호 < llonxitú; 번호++) Preséu.기억쓰기(Señes + 번호, 0);
        주기억파일체계.크기들[Ficheru] = llonxitú;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Señes) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Señes, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Señes + 번호 * 4, 0);
        int Ficheru = Oxetivu[기술], Tamañu = clas[기술] == 2 ? 주기억파일체계.크기들[Ficheru] : 0;
        int 허가 = clas[기술] == 2 ? 주기억파일체계.허가들[Ficheru] : 438;
        실행관리.수쓰기(Señes, 1);
        실행관리.수쓰기(Señes + 4, clas[기술] == 2 ? Ficheru + 1 : 100 + 기술);
        실행관리.수쓰기(Señes + 8, (clas[기술] == 2 ? 32768 : (clas[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Señes + 12, clas[기술] == 2 && 주기억파일체계.이름들[Ficheru * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Señes + 28, Tamañu); 실행관리.수쓰기(Señes + 32, 512);
        실행관리.수쓰기(Señes + 36, (Tamañu + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Comandu, int Valor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Comandu == 0 || Comandu == 1030) return 서술자복제(서술자, Valor, false, Comandu == 1030 ? 1 : 0);
        if (Comandu == 1) return 서술자설정[서술자];
        if (Comandu == 2) { if ((Valor & ~1) != 0) return -22; 서술자설정[서술자] = Valor; return 0; }
        if (Comandu == 3) return 열기설정[기술];
        if (Comandu == 4) {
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
        return Coneutar(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return clas[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int Señes) {
        return Preséu.기억읽기(Señes) << 24 | Preséu.기억읽기(Señes + 1) << 16
            | Preséu.기억읽기(Señes + 2) << 8 | Preséu.기억읽기(Señes + 3);
    }
    static int 주소검사(int Señes, int llonxitú) {
        if (llonxitú < 16) return -22;
        if (!실행관리.범위(Señes, 16)) return -14;
        return 실행관리.짧은수(Señes) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Señes, int llonxitú) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int resultáu = 주소검사(Señes, llonxitú);
        if (resultáu < 0) return resultáu;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Señes + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Númberu_de_puertu = Preséu.기억읽기(Señes + 2) << 8 | Preséu.기억읽기(Señes + 3);
        resultáu = 통신망.Abrir(Númberu_de_puertu);
        if (resultáu < 0) return resultáu;
        통신손잡이[기술] = resultáu; Oxetivu[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int resultáu = 통신망.Abrir(0);
        if (resultáu < 0) return resultáu;
        통신손잡이[기술] = resultáu;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int llonxitú, int Axustes, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Axustes != 0) return -95;
        if (llonxitú < 0 || llonxitú > 1024) return -90;
        if (llonxitú != 0 && !실행관리.범위(자료주소, llonxitú)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Señes = 실행관리.수(요청주소);
        int resultáu = 주소검사(Señes, 실행관리.수(요청주소 + 4));
        if (resultáu < 0) return resultáu;
        int Númberu_de_puertu = Preséu.기억읽기(Señes + 2) << 8 | Preséu.기억읽기(Señes + 3);
        if (Númberu_de_puertu == 0) return -22;
        resultáu = 자동묶기(기술);
        if (resultáu < 0) return resultáu;
        for (int 번호 = 0; 번호 < llonxitú; 번호++) 전송자료[번호] = Preséu.기억읽기(자료주소 + 번호);
        return 통신망.Unviar(통신손잡이[기술], 주소32(Señes + 4), Númberu_de_puertu, 전송자료, llonxitú);
    }
    static void 주소쓰기(int Señes, int llonxitú, int 망주소, int Númberu_de_puertu) {
        for (int 번호 = 0; 번호 < llonxitú && 번호 < 16; 번호++) {
            int Valor = 0;
            if (번호 == 0) Valor = 2;
            if (번호 == 2) Valor = Númberu_de_puertu >>> 8;
            if (번호 == 3) Valor = Númberu_de_puertu;
            if (번호 >= 4 && 번호 < 8) Valor = 망주소 >>> (56 - 번호 * 8);
            Preséu.기억쓰기(Señes + 번호, Valor & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int llonxitú, int Axustes, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Axustes & ~64) != 0) return -95;
        if (llonxitú < 0) return -22;
        if (llonxitú != 0 && !실행관리.범위(자료주소, llonxitú)) return -14;
        int Señes = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Señes = 실행관리.수(요청주소); 주소길이주소 = 실행관리.수(요청주소 + 4);
            if (Señes != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.수(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Señes, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int resultáu = 자동묶기(기술);
        if (resultáu < 0) return resultáu;
        int Executar_2 = Preséu.milisegundu();
        while (true) {
            resultáu = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (resultáu != -11) break;
            if ((Axustes & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Preséu.milisegundu() - Executar_2 >= 수신대기밀리초[기술]) return -11;
            if (Preséu.사용자남은밀리초() <= 10) return -11;
            Preséu.잠시양보();
        }
        if (resultáu < 0) return resultáu;
        if (resultáu > llonxitú) resultáu = llonxitú;
        for (int 번호 = 0; 번호 < resultáu; 번호++) Preséu.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Señes != 0) {
            주소쓰기(Señes, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return resultáu;
    }
    static int 통신주소읽기(int 서술자, int Señes, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int llonxitú = 실행관리.수(길이주소);
        if (llonxitú < 0) return -22;
        if (!실행관리.범위(Señes, llonxitú < 16 ? llonxitú : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Señes, llonxitú, Oxetivu[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milisegundu) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milisegundu < 0 || milisegundu > 2000) return -22;
        수신대기밀리초[기술] = milisegundu;
        return 0;
    }
}
