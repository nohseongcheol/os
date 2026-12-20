// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 tabularium_informaticum 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Modi) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Modi & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; 대상[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Modi & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.닫기(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 octetus 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int 주소) {
        if (!실행관리.범위(주소, 1)) return -14;
        int positiō = 장치.기억읽기(주소) == '/' ? 1 : 0;
        for (int longitūdō = 0; longitūdō < 64; longitūdō++) {
            if (!실행관리.범위(주소 + positiō + longitūdō, 1)) return -14;
            int 값 = 장치.기억읽기(주소 + positiō + longitūdō);
            경로이름[longitūdō] = 값;
            if (값 == 0) return longitūdō == 0 ? -2 : (주기억파일체계.이름검사(경로이름, longitūdō) ? longitūdō : -22);
            if (값 == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Modi, int 허가) {
        int longitūdō = 경로읽기(이름주소);
        if (longitūdō < 0) return longitūdō;
        if ((Modi & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Modi & 3) == 3 || ((Modi & 비우기) != 0 && (Modi & 3) == 0)) return -22;
        int tabularium_informaticum = 주기억파일체계.찾기(경로이름, longitūdō);
        if (tabularium_informaticum >= 0 && (Modi & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (tabularium_informaticum == -2 && (Modi & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (tabularium_informaticum == -2) {
            int frūctus = 주기억파일체계.저장(경로이름, longitūdō, 경로이름, 0);
            if (frūctus < 0) return frūctus;
            tabularium_informaticum = 주기억파일체계.찾기(경로이름, longitūdō);
            주기억파일체계.허가들[tabularium_informaticum] = 허가 & 511;
        }
        if (tabularium_informaticum < 0) return tabularium_informaticum;
        if ((Modi & 비우기) != 0) 주기억파일체계.크기들[tabularium_informaticum] = 0;
        주기억파일체계.열림수[tabularium_informaticum]++;
        return 연결(서술자, 기술, 2, tabularium_informaticum, Modi);
    }
    static int 파일읽기(int 서술자, int 자료주소, int longitūdō) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (longitūdō < 0) return -22;
        if (longitūdō == 0) return 0;
        if (!실행관리.범위(자료주소, longitūdō)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, longitūdō, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < longitūdō) {
                int 값 = 문자단말.직렬읽기();
                if (값 < 0) 값 = claviatura.읽기();
                if (값 < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, 값); 받은수++;
                }
            }
            return 받은수;
        }
        int tabularium_informaticum = 대상[기술], positiō = 파일위치[기술];
        if (positiō >= 주기억파일체계.크기들[tabularium_informaticum]) return 0;
        if (longitūdō > 주기억파일체계.크기들[tabularium_informaticum] - positiō) longitūdō = 주기억파일체계.크기들[tabularium_informaticum] - positiō;
        int 원본주소 = 장치.파일기억() + tabularium_informaticum * 주기억파일체계.최대크기 + positiō;
        for (int 번호 = 0; 번호 < longitūdō; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += longitūdō;
        return longitūdō;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int longitūdō) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (longitūdō < 0) return -22;
        if (longitūdō == 0) return 0;
        if (!실행관리.범위(자료주소, longitūdō)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (longitūdō > 16384) longitūdō = 16384;
            for (int 번호 = 0; 번호 < longitūdō; 번호++) {
                int 값 = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(값); 문자단말.화면문자(값);
            }
            return longitūdō;
        }
        int tabularium_informaticum = 대상[기술], Magnitudo = 주기억파일체계.크기들[tabularium_informaticum];
        int positiō = (열기설정[기술] & 이어쓰기) != 0 ? Magnitudo : 파일위치[기술];
        if (positiō >= 주기억파일체계.최대크기) return -27;
        if (longitūdō > 주기억파일체계.최대크기 - positiō) longitūdō = 주기억파일체계.최대크기 - positiō;
        int 목적주소 = 장치.파일기억() + tabularium_informaticum * 주기억파일체계.최대크기;
        for (int 번호 = Magnitudo; 번호 < positiō; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < longitūdō; 번호++) 장치.기억쓰기(목적주소 + positiō + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = positiō + longitūdō;
        if (positiō + longitūdō > Magnitudo) 주기억파일체계.크기들[tabularium_informaticum] = positiō + longitūdō;
        return longitūdō;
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
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Modi) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Modi; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int longitūdō = 경로읽기(이름주소);
        if (longitūdō < 0) return longitūdō;
        int tabularium_informaticum = 주기억파일체계.찾기(경로이름, longitūdō);
        if (tabularium_informaticum < 0) return tabularium_informaticum;
        주기억파일체계.이름들[tabularium_informaticum * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int longitūdō) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || longitūdō < 0) return -22;
        if (longitūdō > 주기억파일체계.최대크기) return -27;
        int tabularium_informaticum = 대상[기술], 주소 = 장치.파일기억() + tabularium_informaticum * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[tabularium_informaticum]; 번호 < longitūdō; 번호++) 장치.기억쓰기(주소 + 번호, 0);
        주기억파일체계.크기들[tabularium_informaticum] = longitūdō;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int 주소) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(주소, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(주소 + 번호 * 4, 0);
        int tabularium_informaticum = 대상[기술], Magnitudo = 종류[기술] == 2 ? 주기억파일체계.크기들[tabularium_informaticum] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[tabularium_informaticum] : 438;
        실행관리.수쓰기(주소, 1);
        실행관리.수쓰기(주소 + 4, 종류[기술] == 2 ? tabularium_informaticum + 1 : 100 + 기술);
        실행관리.수쓰기(주소 + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(주소 + 12, 종류[기술] == 2 && 주기억파일체계.이름들[tabularium_informaticum * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(주소 + 28, Magnitudo); 실행관리.수쓰기(주소 + 32, 512);
        실행관리.수쓰기(주소 + 36, (Magnitudo + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int 값) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, 값, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((값 & ~1) != 0) return -22; 서술자설정[서술자] = 값; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((값 & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (값 & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소검사(int 주소, int longitūdō) {
        if (longitūdō < 16) return -22;
        if (!실행관리.범위(주소, 16)) return -14;
        return 실행관리.짧은수(주소) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int 주소, int longitūdō) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int frūctus = 주소검사(주소, longitūdō);
        if (frūctus < 0) return frūctus;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(주소 + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        frūctus = 통신망.열기(접속번호);
        if (frūctus < 0) return frūctus;
        통신손잡이[기술] = frūctus; 대상[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int frūctus = 통신망.열기(0);
        if (frūctus < 0) return frūctus;
        통신손잡이[기술] = frūctus;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int longitūdō, int Modi, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Modi != 0) return -95;
        if (longitūdō < 0 || longitūdō > 1024) return -90;
        if (longitūdō != 0 && !실행관리.범위(자료주소, longitūdō)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int 주소 = 실행관리.numerus(요청주소);
        int frūctus = 주소검사(주소, 실행관리.numerus(요청주소 + 4));
        if (frūctus < 0) return frūctus;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        if (접속번호 == 0) return -22;
        frūctus = 자동묶기(기술);
        if (frūctus < 0) return frūctus;
        for (int 번호 = 0; 번호 < longitūdō; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.보내기(통신손잡이[기술], 주소32(주소 + 4), 접속번호, 전송자료, longitūdō);
    }
    static void 주소쓰기(int 주소, int longitūdō, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < longitūdō && 번호 < 16; 번호++) {
            int 값 = 0;
            if (번호 == 0) 값 = 2;
            if (번호 == 2) 값 = 접속번호 >>> 8;
            if (번호 == 3) 값 = 접속번호;
            if (번호 >= 4 && 번호 < 8) 값 = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(주소 + 번호, 값 & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int longitūdō, int Modi, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Modi & ~64) != 0) return -95;
        if (longitūdō < 0) return -22;
        if (longitūdō != 0 && !실행관리.범위(자료주소, longitūdō)) return -14;
        int 주소 = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            주소 = 실행관리.numerus(요청주소); 주소길이주소 = 실행관리.numerus(요청주소 + 4);
            if (주소 != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.numerus(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(주소, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int frūctus = 자동묶기(기술);
        if (frūctus < 0) return frūctus;
        int 시작 = 장치.밀리초();
        while (true) {
            frūctus = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (frūctus != -11) break;
            if ((Modi & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.밀리초() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (frūctus < 0) return frūctus;
        if (frūctus > longitūdō) frūctus = longitūdō;
        for (int 번호 = 0; 번호 < frūctus; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (주소 != 0) {
            주소쓰기(주소, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return frūctus;
    }
    static int 통신주소읽기(int 서술자, int 주소, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int longitūdō = 실행관리.numerus(길이주소);
        if (longitūdō < 0) return -22;
        if (!실행관리.범위(주소, longitūdō < 16 ? longitūdō : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(주소, longitūdō, 대상[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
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
