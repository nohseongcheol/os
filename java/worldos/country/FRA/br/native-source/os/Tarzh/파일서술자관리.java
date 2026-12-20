// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Arveriad 과정의 파일서술자와 열린 Restr 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Bukenn = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int Seveniñ_2) {
        for (int 번호 = Seveniñ_2; 번호 < 서술자한도; 번호++) if (열린기술[번호] == 0) return 번호;
        return -24;
    }
    static int 빈기술() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (참조수[번호] == 0) return 번호;
        return -24;
    }
    static int Kennaskañ(int 서술자, int 기술, int 파일종류, int 파일대상, int Arventennoù_2) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Arventennoù_2 & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Bukenn[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Arventennoù_2 & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) Kennaskañ(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Bukenn[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Serriñ(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 okted 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Chomlec_h) {
        if (!실행관리.범위(Chomlec_h, 1)) return -14;
        int Lec_hiadur = Trobarzhell.기억읽기(Chomlec_h) == '/' ? 1 : 0;
        for (int hed = 0; hed < 64; hed++) {
            if (!실행관리.범위(Chomlec_h + Lec_hiadur + hed, 1)) return -14;
            int Talvoud = Trobarzhell.기억읽기(Chomlec_h + Lec_hiadur + hed);
            경로이름[hed] = Talvoud;
            if (Talvoud == 0) return hed == 0 ? -2 : (주기억파일체계.이름검사(경로이름, hed) ? hed : -22);
            if (Talvoud == '/') return -20;
        }
        return -36;
    }
    static int Digeriñ_ur_restr(int 이름주소, int Arventennoù_2, int 허가) {
        int hed = 경로읽기(이름주소);
        if (hed < 0) return hed;
        if ((Arventennoù_2 & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Arventennoù_2 & 3) == 3 || ((Arventennoù_2 & 비우기) != 0 && (Arventennoù_2 & 3) == 0)) return -22;
        int Restr = 주기억파일체계.찾기(경로이름, hed);
        if (Restr >= 0 && (Arventennoù_2 & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Restr == -2 && (Arventennoù_2 & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Restr == -2) {
            int disoc_h = 주기억파일체계.저장(경로이름, hed, 경로이름, 0);
            if (disoc_h < 0) return disoc_h;
            Restr = 주기억파일체계.찾기(경로이름, hed);
            주기억파일체계.허가들[Restr] = 허가 & 511;
        }
        if (Restr < 0) return Restr;
        if ((Arventennoù_2 & 비우기) != 0) 주기억파일체계.크기들[Restr] = 0;
        주기억파일체계.열림수[Restr]++;
        return Kennaskañ(서술자, 기술, 2, Restr, Arventennoù_2);
    }
    static int 파일읽기(int 서술자, int 자료주소, int hed) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (hed < 0) return -22;
        if (hed == 0) return 0;
        if (!실행관리.범위(자료주소, hed)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, hed, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < hed) {
                int Talvoud = 문자단말.직렬읽기();
                if (Talvoud < 0) Talvoud = klavier.Lenn();
                if (Talvoud < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Trobarzhell.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Trobarzhell.잠시양보();
                } else {
                    Trobarzhell.기억쓰기(자료주소 + 받은수, Talvoud); 받은수++;
                }
            }
            return 받은수;
        }
        int Restr = Bukenn[기술], Lec_hiadur = 파일위치[기술];
        if (Lec_hiadur >= 주기억파일체계.크기들[Restr]) return 0;
        if (hed > 주기억파일체계.크기들[Restr] - Lec_hiadur) hed = 주기억파일체계.크기들[Restr] - Lec_hiadur;
        int 원본주소 = Trobarzhell.파일기억() + Restr * 주기억파일체계.최대크기 + Lec_hiadur;
        for (int 번호 = 0; 번호 < hed; 번호++) Trobarzhell.기억쓰기(자료주소 + 번호, Trobarzhell.기억읽기(원본주소 + 번호));
        파일위치[기술] += hed;
        return hed;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int hed) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (hed < 0) return -22;
        if (hed == 0) return 0;
        if (!실행관리.범위(자료주소, hed)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (hed > 16384) hed = 16384;
            for (int 번호 = 0; 번호 < hed; 번호++) {
                int Talvoud = Trobarzhell.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Talvoud); 문자단말.화면문자(Talvoud);
            }
            return hed;
        }
        int Restr = Bukenn[기술], Ment = 주기억파일체계.크기들[Restr];
        int Lec_hiadur = (열기설정[기술] & 이어쓰기) != 0 ? Ment : 파일위치[기술];
        if (Lec_hiadur >= 주기억파일체계.최대크기) return -27;
        if (hed > 주기억파일체계.최대크기 - Lec_hiadur) hed = 주기억파일체계.최대크기 - Lec_hiadur;
        int 목적주소 = Trobarzhell.파일기억() + Restr * 주기억파일체계.최대크기;
        for (int 번호 = Ment; 번호 < Lec_hiadur; 번호++) Trobarzhell.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < hed; 번호++) Trobarzhell.기억쓰기(목적주소 + Lec_hiadur + 번호, Trobarzhell.기억읽기(자료주소 + 번호));
        파일위치[기술] = Lec_hiadur + hed;
        if (Lec_hiadur + hed > Ment) 주기억파일체계.크기들[Restr] = Lec_hiadur + hed;
        return hed;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Bukenn[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Arventennoù_2) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Arventennoù_2; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int hed = 경로읽기(이름주소);
        if (hed < 0) return hed;
        int Restr = 주기억파일체계.찾기(경로이름, hed);
        if (Restr < 0) return Restr;
        주기억파일체계.이름들[Restr * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int hed) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || hed < 0) return -22;
        if (hed > 주기억파일체계.최대크기) return -27;
        int Restr = Bukenn[기술], Chomlec_h = Trobarzhell.파일기억() + Restr * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Restr]; 번호 < hed; 번호++) Trobarzhell.기억쓰기(Chomlec_h + 번호, 0);
        주기억파일체계.크기들[Restr] = hed;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Chomlec_h) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Chomlec_h, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Chomlec_h + 번호 * 4, 0);
        int Restr = Bukenn[기술], Ment = 종류[기술] == 2 ? 주기억파일체계.크기들[Restr] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Restr] : 438;
        실행관리.수쓰기(Chomlec_h, 1);
        실행관리.수쓰기(Chomlec_h + 4, 종류[기술] == 2 ? Restr + 1 : 100 + 기술);
        실행관리.수쓰기(Chomlec_h + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Chomlec_h + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Restr * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Chomlec_h + 28, Ment); 실행관리.수쓰기(Chomlec_h + 32, 512);
        실행관리.수쓰기(Chomlec_h + 36, (Ment + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Arc_had, int Talvoud) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Arc_had == 0 || Arc_had == 1030) return 서술자복제(서술자, Talvoud, false, Arc_had == 1030 ? 1 : 0);
        if (Arc_had == 1) return 서술자설정[서술자];
        if (Arc_had == 2) { if ((Talvoud & ~1) != 0) return -22; 서술자설정[서술자] = Talvoud; return 0; }
        if (Arc_had == 3) return 열기설정[기술];
        if (Arc_had == 4) {
            if ((Talvoud & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Talvoud & (이어쓰기 | 기다리지않기)); return 0;
        }
        return -95;
    }
    static int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
        if (주소체계 != 2) return -97;
        if (통신종류 != 2) return -93;
        if (규약번호 != 0 && 규약번호 != 17) return -93;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        return Kennaskañ(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return 종류[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int Chomlec_h) {
        return Trobarzhell.기억읽기(Chomlec_h) << 24 | Trobarzhell.기억읽기(Chomlec_h + 1) << 16
            | Trobarzhell.기억읽기(Chomlec_h + 2) << 8 | Trobarzhell.기억읽기(Chomlec_h + 3);
    }
    static int 주소검사(int Chomlec_h, int hed) {
        if (hed < 16) return -22;
        if (!실행관리.범위(Chomlec_h, 16)) return -14;
        return 실행관리.짧은수(Chomlec_h) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Chomlec_h, int hed) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int disoc_h = 주소검사(Chomlec_h, hed);
        if (disoc_h < 0) return disoc_h;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Chomlec_h + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Niverenn_borzh = Trobarzhell.기억읽기(Chomlec_h + 2) << 8 | Trobarzhell.기억읽기(Chomlec_h + 3);
        disoc_h = 통신망.Digeriñ(Niverenn_borzh);
        if (disoc_h < 0) return disoc_h;
        통신손잡이[기술] = disoc_h; Bukenn[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int disoc_h = 통신망.Digeriñ(0);
        if (disoc_h < 0) return disoc_h;
        통신손잡이[기술] = disoc_h;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int hed, int Arventennoù_2, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Arventennoù_2 != 0) return -95;
        if (hed < 0 || hed > 1024) return -90;
        if (hed != 0 && !실행관리.범위(자료주소, hed)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Chomlec_h = 실행관리.niver(요청주소);
        int disoc_h = 주소검사(Chomlec_h, 실행관리.niver(요청주소 + 4));
        if (disoc_h < 0) return disoc_h;
        int Niverenn_borzh = Trobarzhell.기억읽기(Chomlec_h + 2) << 8 | Trobarzhell.기억읽기(Chomlec_h + 3);
        if (Niverenn_borzh == 0) return -22;
        disoc_h = 자동묶기(기술);
        if (disoc_h < 0) return disoc_h;
        for (int 번호 = 0; 번호 < hed; 번호++) 전송자료[번호] = Trobarzhell.기억읽기(자료주소 + 번호);
        return 통신망.Kas(통신손잡이[기술], 주소32(Chomlec_h + 4), Niverenn_borzh, 전송자료, hed);
    }
    static void 주소쓰기(int Chomlec_h, int hed, int 망주소, int Niverenn_borzh) {
        for (int 번호 = 0; 번호 < hed && 번호 < 16; 번호++) {
            int Talvoud = 0;
            if (번호 == 0) Talvoud = 2;
            if (번호 == 2) Talvoud = Niverenn_borzh >>> 8;
            if (번호 == 3) Talvoud = Niverenn_borzh;
            if (번호 >= 4 && 번호 < 8) Talvoud = 망주소 >>> (56 - 번호 * 8);
            Trobarzhell.기억쓰기(Chomlec_h + 번호, Talvoud & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int hed, int Arventennoù_2, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Arventennoù_2 & ~64) != 0) return -95;
        if (hed < 0) return -22;
        if (hed != 0 && !실행관리.범위(자료주소, hed)) return -14;
        int Chomlec_h = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Chomlec_h = 실행관리.niver(요청주소); 주소길이주소 = 실행관리.niver(요청주소 + 4);
            if (Chomlec_h != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.niver(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Chomlec_h, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int disoc_h = 자동묶기(기술);
        if (disoc_h < 0) return disoc_h;
        int Seveniñ_2 = Trobarzhell.milieilenn();
        while (true) {
            disoc_h = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (disoc_h != -11) break;
            if ((Arventennoù_2 & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Trobarzhell.milieilenn() - Seveniñ_2 >= 수신대기밀리초[기술]) return -11;
            if (Trobarzhell.사용자남은밀리초() <= 10) return -11;
            Trobarzhell.잠시양보();
        }
        if (disoc_h < 0) return disoc_h;
        if (disoc_h > hed) disoc_h = hed;
        for (int 번호 = 0; 번호 < disoc_h; 번호++) Trobarzhell.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Chomlec_h != 0) {
            주소쓰기(Chomlec_h, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return disoc_h;
    }
    static int 통신주소읽기(int 서술자, int Chomlec_h, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int hed = 실행관리.niver(길이주소);
        if (hed < 0) return -22;
        if (!실행관리.범위(Chomlec_h, hed < 16 ? hed : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Chomlec_h, hed, Bukenn[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milieilenn) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milieilenn < 0 || milieilenn > 2000) return -22;
        수신대기밀리초[기술] = milieilenn;
        return 0;
    }
}
