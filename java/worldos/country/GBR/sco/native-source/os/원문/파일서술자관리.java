// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 Eemage 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Settins) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Settins & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; 대상[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Settins & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int 주소) {
        if (!실행관리.범위(주소, 1)) return -14;
        int 위치 = 장치.기억읽기(주소) == '/' ? 1 : 0;
        for (int lenth = 0; lenth < 64; lenth++) {
            if (!실행관리.범위(주소 + 위치 + lenth, 1)) return -14;
            int Value = 장치.기억읽기(주소 + 위치 + lenth);
            경로이름[lenth] = Value;
            if (Value == 0) return lenth == 0 ? -2 : (주기억파일체계.이름검사(경로이름, lenth) ? lenth : -22);
            if (Value == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Settins, int 허가) {
        int lenth = 경로읽기(이름주소);
        if (lenth < 0) return lenth;
        if ((Settins & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Settins & 3) == 3 || ((Settins & 비우기) != 0 && (Settins & 3) == 0)) return -22;
        int Eemage = 주기억파일체계.찾기(경로이름, lenth);
        if (Eemage >= 0 && (Settins & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Eemage == -2 && (Settins & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Eemage == -2) {
            int ootcome = 주기억파일체계.저장(경로이름, lenth, 경로이름, 0);
            if (ootcome < 0) return ootcome;
            Eemage = 주기억파일체계.찾기(경로이름, lenth);
            주기억파일체계.허가들[Eemage] = 허가 & 511;
        }
        if (Eemage < 0) return Eemage;
        if ((Settins & 비우기) != 0) 주기억파일체계.크기들[Eemage] = 0;
        주기억파일체계.열림수[Eemage]++;
        return 연결(서술자, 기술, 2, Eemage, Settins);
    }
    static int 파일읽기(int 서술자, int 자료주소, int lenth) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (lenth < 0) return -22;
        if (lenth == 0) return 0;
        if (!실행관리.범위(자료주소, lenth)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, lenth, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < lenth) {
                int Value = 문자단말.직렬읽기();
                if (Value < 0) Value = 글쇠판.읽기();
                if (Value < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, Value); 받은수++;
                }
            }
            return 받은수;
        }
        int Eemage = 대상[기술], 위치 = 파일위치[기술];
        if (위치 >= 주기억파일체계.크기들[Eemage]) return 0;
        if (lenth > 주기억파일체계.크기들[Eemage] - 위치) lenth = 주기억파일체계.크기들[Eemage] - 위치;
        int 원본주소 = 장치.파일기억() + Eemage * 주기억파일체계.최대크기 + 위치;
        for (int 번호 = 0; 번호 < lenth; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += lenth;
        return lenth;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int lenth) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (lenth < 0) return -22;
        if (lenth == 0) return 0;
        if (!실행관리.범위(자료주소, lenth)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (lenth > 16384) lenth = 16384;
            for (int 번호 = 0; 번호 < lenth; 번호++) {
                int Value = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Value); 문자단말.화면문자(Value);
            }
            return lenth;
        }
        int Eemage = 대상[기술], 크기 = 주기억파일체계.크기들[Eemage];
        int 위치 = (열기설정[기술] & 이어쓰기) != 0 ? 크기 : 파일위치[기술];
        if (위치 >= 주기억파일체계.최대크기) return -27;
        if (lenth > 주기억파일체계.최대크기 - 위치) lenth = 주기억파일체계.최대크기 - 위치;
        int 목적주소 = 장치.파일기억() + Eemage * 주기억파일체계.최대크기;
        for (int 번호 = 크기; 번호 < 위치; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < lenth; 번호++) 장치.기억쓰기(목적주소 + 위치 + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = 위치 + lenth;
        if (위치 + lenth > 크기) 주기억파일체계.크기들[Eemage] = 위치 + lenth;
        return lenth;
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
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Settins) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Settins; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int lenth = 경로읽기(이름주소);
        if (lenth < 0) return lenth;
        int Eemage = 주기억파일체계.찾기(경로이름, lenth);
        if (Eemage < 0) return Eemage;
        주기억파일체계.이름들[Eemage * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int lenth) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || lenth < 0) return -22;
        if (lenth > 주기억파일체계.최대크기) return -27;
        int Eemage = 대상[기술], 주소 = 장치.파일기억() + Eemage * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Eemage]; 번호 < lenth; 번호++) 장치.기억쓰기(주소 + 번호, 0);
        주기억파일체계.크기들[Eemage] = lenth;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int 주소) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(주소, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(주소 + 번호 * 4, 0);
        int Eemage = 대상[기술], 크기 = 종류[기술] == 2 ? 주기억파일체계.크기들[Eemage] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Eemage] : 438;
        실행관리.수쓰기(주소, 1);
        실행관리.수쓰기(주소 + 4, 종류[기술] == 2 ? Eemage + 1 : 100 + 기술);
        실행관리.수쓰기(주소 + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(주소 + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Eemage * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(주소 + 28, 크기); 실행관리.수쓰기(주소 + 32, 512);
        실행관리.수쓰기(주소 + 36, (크기 + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Value) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Value, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Value & ~1) != 0) return -22; 서술자설정[서술자] = Value; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Value & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Value & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소검사(int 주소, int lenth) {
        if (lenth < 16) return -22;
        if (!실행관리.범위(주소, 16)) return -14;
        return 실행관리.짧은수(주소) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int 주소, int lenth) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int ootcome = 주소검사(주소, lenth);
        if (ootcome < 0) return ootcome;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(주소 + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        ootcome = 통신망.열기(접속번호);
        if (ootcome < 0) return ootcome;
        통신손잡이[기술] = ootcome; 대상[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int ootcome = 통신망.열기(0);
        if (ootcome < 0) return ootcome;
        통신손잡이[기술] = ootcome;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int lenth, int Settins, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Settins != 0) return -95;
        if (lenth < 0 || lenth > 1024) return -90;
        if (lenth != 0 && !실행관리.범위(자료주소, lenth)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int 주소 = 실행관리.nummer(요청주소);
        int ootcome = 주소검사(주소, 실행관리.nummer(요청주소 + 4));
        if (ootcome < 0) return ootcome;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        if (접속번호 == 0) return -22;
        ootcome = 자동묶기(기술);
        if (ootcome < 0) return ootcome;
        for (int 번호 = 0; 번호 < lenth; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.보내기(통신손잡이[기술], 주소32(주소 + 4), 접속번호, 전송자료, lenth);
    }
    static void 주소쓰기(int 주소, int lenth, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < lenth && 번호 < 16; 번호++) {
            int Value = 0;
            if (번호 == 0) Value = 2;
            if (번호 == 2) Value = 접속번호 >>> 8;
            if (번호 == 3) Value = 접속번호;
            if (번호 >= 4 && 번호 < 8) Value = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(주소 + 번호, Value & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int lenth, int Settins, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Settins & ~64) != 0) return -95;
        if (lenth < 0) return -22;
        if (lenth != 0 && !실행관리.범위(자료주소, lenth)) return -14;
        int 주소 = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            주소 = 실행관리.nummer(요청주소); 주소길이주소 = 실행관리.nummer(요청주소 + 4);
            if (주소 != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.nummer(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(주소, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int ootcome = 자동묶기(기술);
        if (ootcome < 0) return ootcome;
        int 시작 = 장치.밀리초();
        while (true) {
            ootcome = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (ootcome != -11) break;
            if ((Settins & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.밀리초() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (ootcome < 0) return ootcome;
        if (ootcome > lenth) ootcome = lenth;
        for (int 번호 = 0; 번호 < ootcome; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (주소 != 0) {
            주소쓰기(주소, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return ootcome;
    }
    static int 통신주소읽기(int 서술자, int 주소, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int lenth = 실행관리.nummer(길이주소);
        if (lenth < 0) return -22;
        if (!실행관리.범위(주소, lenth < 16 ? lenth : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(주소, lenth, 대상[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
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
