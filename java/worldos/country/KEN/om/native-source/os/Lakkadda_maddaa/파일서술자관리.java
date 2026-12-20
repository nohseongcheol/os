// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 Faayila 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Galtee = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int 시작) {
        for (int 번호 = 시작; 번호 < 서술자한도; 번호++) if (열린기술[번호] == 0) return 번호;
        return -24;
    }
    static int 빈기술() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (참조수[번호] == 0) return 번호;
        return -24;
    }
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Qindaa_inoota) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Qindaa_inoota & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Galtee[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Qindaa_inoota & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) 연결(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Galtee[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Cufi(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Teessoo) {
        if (!실행관리.범위(Teessoo, 1)) return -14;
        int Qubannoo = 장치.기억읽기(Teessoo) == '/' ? 1 : 0;
        for (int dheerina = 0; dheerina < 64; dheerina++) {
            if (!실행관리.범위(Teessoo + Qubannoo + dheerina, 1)) return -14;
            int Duudhaa = 장치.기억읽기(Teessoo + Qubannoo + dheerina);
            경로이름[dheerina] = Duudhaa;
            if (Duudhaa == 0) return dheerina == 0 ? -2 : (주기억파일체계.이름검사(경로이름, dheerina) ? dheerina : -22);
            if (Duudhaa == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Qindaa_inoota, int 허가) {
        int dheerina = 경로읽기(이름주소);
        if (dheerina < 0) return dheerina;
        if ((Qindaa_inoota & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Qindaa_inoota & 3) == 3 || ((Qindaa_inoota & 비우기) != 0 && (Qindaa_inoota & 3) == 0)) return -22;
        int Faayila = 주기억파일체계.Barbaadi(경로이름, dheerina);
        if (Faayila >= 0 && (Qindaa_inoota & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Faayila == -2 && (Qindaa_inoota & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Faayila == -2) {
            int Bu_aa = 주기억파일체계.Olkaa_i(경로이름, dheerina, 경로이름, 0);
            if (Bu_aa < 0) return Bu_aa;
            Faayila = 주기억파일체계.Barbaadi(경로이름, dheerina);
            주기억파일체계.허가들[Faayila] = 허가 & 511;
        }
        if (Faayila < 0) return Faayila;
        if ((Qindaa_inoota & 비우기) != 0) 주기억파일체계.크기들[Faayila] = 0;
        주기억파일체계.열림수[Faayila]++;
        return 연결(서술자, 기술, 2, Faayila, Qindaa_inoota);
    }
    static int 파일읽기(int 서술자, int 자료주소, int dheerina) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (dheerina < 0) return -22;
        if (dheerina == 0) return 0;
        if (!실행관리.범위(자료주소, dheerina)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, dheerina, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < dheerina) {
                int Duudhaa = 문자단말.직렬읽기();
                if (Duudhaa < 0) Duudhaa = Kiiboordii.읽기();
                if (Duudhaa < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, Duudhaa); 받은수++;
                }
            }
            return 받은수;
        }
        int Faayila = Galtee[기술], Qubannoo = 파일위치[기술];
        if (Qubannoo >= 주기억파일체계.크기들[Faayila]) return 0;
        if (dheerina > 주기억파일체계.크기들[Faayila] - Qubannoo) dheerina = 주기억파일체계.크기들[Faayila] - Qubannoo;
        int 원본주소 = 장치.파일기억() + Faayila * 주기억파일체계.최대크기 + Qubannoo;
        for (int 번호 = 0; 번호 < dheerina; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += dheerina;
        return dheerina;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int dheerina) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (dheerina < 0) return -22;
        if (dheerina == 0) return 0;
        if (!실행관리.범위(자료주소, dheerina)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (dheerina > 16384) dheerina = 16384;
            for (int 번호 = 0; 번호 < dheerina; 번호++) {
                int Duudhaa = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Duudhaa); 문자단말.화면문자(Duudhaa);
            }
            return dheerina;
        }
        int Faayila = Galtee[기술], hammamaa = 주기억파일체계.크기들[Faayila];
        int Qubannoo = (열기설정[기술] & 이어쓰기) != 0 ? hammamaa : 파일위치[기술];
        if (Qubannoo >= 주기억파일체계.최대크기) return -27;
        if (dheerina > 주기억파일체계.최대크기 - Qubannoo) dheerina = 주기억파일체계.최대크기 - Qubannoo;
        int 목적주소 = 장치.파일기억() + Faayila * 주기억파일체계.최대크기;
        for (int 번호 = hammamaa; 번호 < Qubannoo; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < dheerina; 번호++) 장치.기억쓰기(목적주소 + Qubannoo + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = Qubannoo + dheerina;
        if (Qubannoo + dheerina > hammamaa) 주기억파일체계.크기들[Faayila] = Qubannoo + dheerina;
        return dheerina;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Galtee[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Qindaa_inoota) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Qindaa_inoota; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int dheerina = 경로읽기(이름주소);
        if (dheerina < 0) return dheerina;
        int Faayila = 주기억파일체계.Barbaadi(경로이름, dheerina);
        if (Faayila < 0) return Faayila;
        주기억파일체계.이름들[Faayila * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int dheerina) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || dheerina < 0) return -22;
        if (dheerina > 주기억파일체계.최대크기) return -27;
        int Faayila = Galtee[기술], Teessoo = 장치.파일기억() + Faayila * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Faayila]; 번호 < dheerina; 번호++) 장치.기억쓰기(Teessoo + 번호, 0);
        주기억파일체계.크기들[Faayila] = dheerina;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Teessoo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Teessoo, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Teessoo + 번호 * 4, 0);
        int Faayila = Galtee[기술], hammamaa = 종류[기술] == 2 ? 주기억파일체계.크기들[Faayila] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Faayila] : 438;
        실행관리.수쓰기(Teessoo, 1);
        실행관리.수쓰기(Teessoo + 4, 종류[기술] == 2 ? Faayila + 1 : 100 + 기술);
        실행관리.수쓰기(Teessoo + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Teessoo + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Faayila * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Teessoo + 28, hammamaa); 실행관리.수쓰기(Teessoo + 32, 512);
        실행관리.수쓰기(Teessoo + 36, (hammamaa + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Duudhaa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Duudhaa, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Duudhaa & ~1) != 0) return -22; 서술자설정[서술자] = Duudhaa; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Duudhaa & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Duudhaa & (이어쓰기 | 기다리지않기)); return 0;
        }
        return -95;
    }
    static int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
        if (주소체계 != 2) return -97;
        if (통신종류 != 2) return -93;
        if (규약번호 != 0 && 규약번호 != 17) return -93;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        return 연결(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return 종류[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int Teessoo) {
        return 장치.기억읽기(Teessoo) << 24 | 장치.기억읽기(Teessoo + 1) << 16
            | 장치.기억읽기(Teessoo + 2) << 8 | 장치.기억읽기(Teessoo + 3);
    }
    static int 주소검사(int Teessoo, int dheerina) {
        if (dheerina < 16) return -22;
        if (!실행관리.범위(Teessoo, 16)) return -14;
        return 실행관리.짧은수(Teessoo) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Teessoo, int dheerina) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int Bu_aa = 주소검사(Teessoo, dheerina);
        if (Bu_aa < 0) return Bu_aa;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Teessoo + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(Teessoo + 2) << 8 | 장치.기억읽기(Teessoo + 3);
        Bu_aa = 통신망.Bani(접속번호);
        if (Bu_aa < 0) return Bu_aa;
        통신손잡이[기술] = Bu_aa; Galtee[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int Bu_aa = 통신망.Bani(0);
        if (Bu_aa < 0) return Bu_aa;
        통신손잡이[기술] = Bu_aa;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int dheerina, int Qindaa_inoota, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Qindaa_inoota != 0) return -95;
        if (dheerina < 0 || dheerina > 1024) return -90;
        if (dheerina != 0 && !실행관리.범위(자료주소, dheerina)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Teessoo = 실행관리.수(요청주소);
        int Bu_aa = 주소검사(Teessoo, 실행관리.수(요청주소 + 4));
        if (Bu_aa < 0) return Bu_aa;
        int 접속번호 = 장치.기억읽기(Teessoo + 2) << 8 | 장치.기억읽기(Teessoo + 3);
        if (접속번호 == 0) return -22;
        Bu_aa = 자동묶기(기술);
        if (Bu_aa < 0) return Bu_aa;
        for (int 번호 = 0; 번호 < dheerina; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.Ergi(통신손잡이[기술], 주소32(Teessoo + 4), 접속번호, 전송자료, dheerina);
    }
    static void 주소쓰기(int Teessoo, int dheerina, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < dheerina && 번호 < 16; 번호++) {
            int Duudhaa = 0;
            if (번호 == 0) Duudhaa = 2;
            if (번호 == 2) Duudhaa = 접속번호 >>> 8;
            if (번호 == 3) Duudhaa = 접속번호;
            if (번호 >= 4 && 번호 < 8) Duudhaa = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(Teessoo + 번호, Duudhaa & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int dheerina, int Qindaa_inoota, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Qindaa_inoota & ~64) != 0) return -95;
        if (dheerina < 0) return -22;
        if (dheerina != 0 && !실행관리.범위(자료주소, dheerina)) return -14;
        int Teessoo = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Teessoo = 실행관리.수(요청주소); 주소길이주소 = 실행관리.수(요청주소 + 4);
            if (Teessoo != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.수(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Teessoo, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int Bu_aa = 자동묶기(기술);
        if (Bu_aa < 0) return Bu_aa;
        int 시작 = 장치.밀리초();
        while (true) {
            Bu_aa = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (Bu_aa != -11) break;
            if ((Qindaa_inoota & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.밀리초() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (Bu_aa < 0) return Bu_aa;
        if (Bu_aa > dheerina) Bu_aa = dheerina;
        for (int 번호 = 0; 번호 < Bu_aa; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Teessoo != 0) {
            주소쓰기(Teessoo, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return Bu_aa;
    }
    static int 통신주소읽기(int 서술자, int Teessoo, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int dheerina = 실행관리.수(길이주소);
        if (dheerina < 0) return -22;
        if (!실행관리.범위(Teessoo, dheerina < 16 ? dheerina : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Teessoo, dheerina, Galtee[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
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
