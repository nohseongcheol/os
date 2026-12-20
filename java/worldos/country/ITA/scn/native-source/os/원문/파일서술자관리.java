// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 파일 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], 대상 = new int[서술자한도];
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Cunfijurazzioni) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Cunfijurazzioni & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; 대상[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Cunfijurazzioni & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[대상[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Chiuji(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int 주소) {
        if (!실행관리.범위(주소, 1)) return -14;
        int 위치 = 장치.기억읽기(주소) == '/' ? 1 : 0;
        for (int lunghizza = 0; lunghizza < 64; lunghizza++) {
            if (!실행관리.범위(주소 + 위치 + lunghizza, 1)) return -14;
            int Cu_valuri = 장치.기억읽기(주소 + 위치 + lunghizza);
            경로이름[lunghizza] = Cu_valuri;
            if (Cu_valuri == 0) return lunghizza == 0 ? -2 : (주기억파일체계.이름검사(경로이름, lunghizza) ? lunghizza : -22);
            if (Cu_valuri == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Cunfijurazzioni, int 허가) {
        int lunghizza = 경로읽기(이름주소);
        if (lunghizza < 0) return lunghizza;
        if ((Cunfijurazzioni & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Cunfijurazzioni & 3) == 3 || ((Cunfijurazzioni & 비우기) != 0 && (Cunfijurazzioni & 3) == 0)) return -22;
        int 파일 = 주기억파일체계.찾기(경로이름, lunghizza);
        if (파일 >= 0 && (Cunfijurazzioni & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (파일 == -2 && (Cunfijurazzioni & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (파일 == -2) {
            int dicisioni = 주기억파일체계.Sarba(경로이름, lunghizza, 경로이름, 0);
            if (dicisioni < 0) return dicisioni;
            파일 = 주기억파일체계.찾기(경로이름, lunghizza);
            주기억파일체계.허가들[파일] = 허가 & 511;
        }
        if (파일 < 0) return 파일;
        if ((Cunfijurazzioni & 비우기) != 0) 주기억파일체계.크기들[파일] = 0;
        주기억파일체계.열림수[파일]++;
        return 연결(서술자, 기술, 2, 파일, Cunfijurazzioni);
    }
    static int 파일읽기(int 서술자, int 자료주소, int lunghizza) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (lunghizza < 0) return -22;
        if (lunghizza == 0) return 0;
        if (!실행관리.범위(자료주소, lunghizza)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, lunghizza, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < lunghizza) {
                int Cu_valuri = 문자단말.직렬읽기();
                if (Cu_valuri < 0) Cu_valuri = 글쇠판.읽기();
                if (Cu_valuri < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, Cu_valuri); 받은수++;
                }
            }
            return 받은수;
        }
        int 파일 = 대상[기술], 위치 = 파일위치[기술];
        if (위치 >= 주기억파일체계.크기들[파일]) return 0;
        if (lunghizza > 주기억파일체계.크기들[파일] - 위치) lunghizza = 주기억파일체계.크기들[파일] - 위치;
        int 원본주소 = 장치.파일기억() + 파일 * 주기억파일체계.최대크기 + 위치;
        for (int 번호 = 0; 번호 < lunghizza; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += lunghizza;
        return lunghizza;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int lunghizza) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (lunghizza < 0) return -22;
        if (lunghizza == 0) return 0;
        if (!실행관리.범위(자료주소, lunghizza)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (lunghizza > 16384) lunghizza = 16384;
            for (int 번호 = 0; 번호 < lunghizza; 번호++) {
                int Cu_valuri = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Cu_valuri); 문자단말.화면문자(Cu_valuri);
            }
            return lunghizza;
        }
        int 파일 = 대상[기술], Grannizza = 주기억파일체계.크기들[파일];
        int 위치 = (열기설정[기술] & 이어쓰기) != 0 ? Grannizza : 파일위치[기술];
        if (위치 >= 주기억파일체계.최대크기) return -27;
        if (lunghizza > 주기억파일체계.최대크기 - 위치) lunghizza = 주기억파일체계.최대크기 - 위치;
        int 목적주소 = 장치.파일기억() + 파일 * 주기억파일체계.최대크기;
        for (int 번호 = Grannizza; 번호 < 위치; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < lunghizza; 번호++) 장치.기억쓰기(목적주소 + 위치 + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = 위치 + lunghizza;
        if (위치 + lunghizza > Grannizza) 주기억파일체계.크기들[파일] = 위치 + lunghizza;
        return lunghizza;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[대상[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Cunfijurazzioni) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Cunfijurazzioni; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int lunghizza = 경로읽기(이름주소);
        if (lunghizza < 0) return lunghizza;
        int 파일 = 주기억파일체계.찾기(경로이름, lunghizza);
        if (파일 < 0) return 파일;
        주기억파일체계.이름들[파일 * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int lunghizza) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || lunghizza < 0) return -22;
        if (lunghizza > 주기억파일체계.최대크기) return -27;
        int 파일 = 대상[기술], 주소 = 장치.파일기억() + 파일 * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[파일]; 번호 < lunghizza; 번호++) 장치.기억쓰기(주소 + 번호, 0);
        주기억파일체계.크기들[파일] = lunghizza;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int 주소) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(주소, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(주소 + 번호 * 4, 0);
        int 파일 = 대상[기술], Grannizza = 종류[기술] == 2 ? 주기억파일체계.크기들[파일] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[파일] : 438;
        실행관리.수쓰기(주소, 1);
        실행관리.수쓰기(주소 + 4, 종류[기술] == 2 ? 파일 + 1 : 100 + 기술);
        실행관리.수쓰기(주소 + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(주소 + 12, 종류[기술] == 2 && 주기억파일체계.이름들[파일 * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(주소 + 28, Grannizza); 실행관리.수쓰기(주소 + 32, 512);
        실행관리.수쓰기(주소 + 36, (Grannizza + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Cu_valuri) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Cu_valuri, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Cu_valuri & ~1) != 0) return -22; 서술자설정[서술자] = Cu_valuri; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Cu_valuri & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Cu_valuri & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소32(int 주소) {
        return 장치.기억읽기(주소) << 24 | 장치.기억읽기(주소 + 1) << 16
            | 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
    }
    static int 주소검사(int 주소, int lunghizza) {
        if (lunghizza < 16) return -22;
        if (!실행관리.범위(주소, 16)) return -14;
        return 실행관리.짧은수(주소) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int 주소, int lunghizza) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int dicisioni = 주소검사(주소, lunghizza);
        if (dicisioni < 0) return dicisioni;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(주소 + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        dicisioni = 통신망.열기(접속번호);
        if (dicisioni < 0) return dicisioni;
        통신손잡이[기술] = dicisioni; 대상[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int dicisioni = 통신망.열기(0);
        if (dicisioni < 0) return dicisioni;
        통신손잡이[기술] = dicisioni;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int lunghizza, int Cunfijurazzioni, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Cunfijurazzioni != 0) return -95;
        if (lunghizza < 0 || lunghizza > 1024) return -90;
        if (lunghizza != 0 && !실행관리.범위(자료주소, lunghizza)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int 주소 = 실행관리.nummuru(요청주소);
        int dicisioni = 주소검사(주소, 실행관리.nummuru(요청주소 + 4));
        if (dicisioni < 0) return dicisioni;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        if (접속번호 == 0) return -22;
        dicisioni = 자동묶기(기술);
        if (dicisioni < 0) return dicisioni;
        for (int 번호 = 0; 번호 < lunghizza; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.보내기(통신손잡이[기술], 주소32(주소 + 4), 접속번호, 전송자료, lunghizza);
    }
    static void 주소쓰기(int 주소, int lunghizza, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < lunghizza && 번호 < 16; 번호++) {
            int Cu_valuri = 0;
            if (번호 == 0) Cu_valuri = 2;
            if (번호 == 2) Cu_valuri = 접속번호 >>> 8;
            if (번호 == 3) Cu_valuri = 접속번호;
            if (번호 >= 4 && 번호 < 8) Cu_valuri = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(주소 + 번호, Cu_valuri & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int lunghizza, int Cunfijurazzioni, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Cunfijurazzioni & ~64) != 0) return -95;
        if (lunghizza < 0) return -22;
        if (lunghizza != 0 && !실행관리.범위(자료주소, lunghizza)) return -14;
        int 주소 = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            주소 = 실행관리.nummuru(요청주소); 주소길이주소 = 실행관리.nummuru(요청주소 + 4);
            if (주소 != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.nummuru(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(주소, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int dicisioni = 자동묶기(기술);
        if (dicisioni < 0) return dicisioni;
        int 시작 = 장치.Millisecunnu();
        while (true) {
            dicisioni = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (dicisioni != -11) break;
            if ((Cunfijurazzioni & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.Millisecunnu() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (dicisioni < 0) return dicisioni;
        if (dicisioni > lunghizza) dicisioni = lunghizza;
        for (int 번호 = 0; 번호 < dicisioni; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (주소 != 0) {
            주소쓰기(주소, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return dicisioni;
    }
    static int 통신주소읽기(int 서술자, int 주소, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int lunghizza = 실행관리.nummuru(길이주소);
        if (lunghizza < 0) return -22;
        if (!실행관리.범위(주소, lunghizza < 16 ? lunghizza : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(주소, lunghizza, 대상[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int Millisecunnu) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Millisecunnu < 0 || Millisecunnu > 2000) return -22;
        수신대기밀리초[기술] = Millisecunnu;
        return 0;
    }
}
