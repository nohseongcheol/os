// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 Fayili 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Xikongomelo = new int[서술자한도];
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Matshamelo) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Matshamelo & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Xikongomelo[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Matshamelo & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Xikongomelo[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Pfala(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int 주소) {
        if (!실행관리.범위(주소, 1)) return -14;
        int Xiyimo = 장치.기억읽기(주소) == '/' ? 1 : 0;
        for (int Ku_leha = 0; Ku_leha < 64; Ku_leha++) {
            if (!실행관리.범위(주소 + Xiyimo + Ku_leha, 1)) return -14;
            int Ntikelo = 장치.기억읽기(주소 + Xiyimo + Ku_leha);
            경로이름[Ku_leha] = Ntikelo;
            if (Ntikelo == 0) return Ku_leha == 0 ? -2 : (주기억파일체계.이름검사(경로이름, Ku_leha) ? Ku_leha : -22);
            if (Ntikelo == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Matshamelo, int 허가) {
        int Ku_leha = 경로읽기(이름주소);
        if (Ku_leha < 0) return Ku_leha;
        if ((Matshamelo & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Matshamelo & 3) == 3 || ((Matshamelo & 비우기) != 0 && (Matshamelo & 3) == 0)) return -22;
        int Fayili = 주기억파일체계.찾기(경로이름, Ku_leha);
        if (Fayili >= 0 && (Matshamelo & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Fayili == -2 && (Matshamelo & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Fayili == -2) {
            int 결과 = 주기억파일체계.Hlayisa(경로이름, Ku_leha, 경로이름, 0);
            if (결과 < 0) return 결과;
            Fayili = 주기억파일체계.찾기(경로이름, Ku_leha);
            주기억파일체계.허가들[Fayili] = 허가 & 511;
        }
        if (Fayili < 0) return Fayili;
        if ((Matshamelo & 비우기) != 0) 주기억파일체계.크기들[Fayili] = 0;
        주기억파일체계.열림수[Fayili]++;
        return 연결(서술자, 기술, 2, Fayili, Matshamelo);
    }
    static int 파일읽기(int 서술자, int 자료주소, int Ku_leha) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (Ku_leha < 0) return -22;
        if (Ku_leha == 0) return 0;
        if (!실행관리.범위(자료주소, Ku_leha)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, Ku_leha, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < Ku_leha) {
                int Ntikelo = 문자단말.직렬읽기();
                if (Ntikelo < 0) Ntikelo = 글쇠판.읽기();
                if (Ntikelo < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, Ntikelo); 받은수++;
                }
            }
            return 받은수;
        }
        int Fayili = Xikongomelo[기술], Xiyimo = 파일위치[기술];
        if (Xiyimo >= 주기억파일체계.크기들[Fayili]) return 0;
        if (Ku_leha > 주기억파일체계.크기들[Fayili] - Xiyimo) Ku_leha = 주기억파일체계.크기들[Fayili] - Xiyimo;
        int 원본주소 = 장치.파일기억() + Fayili * 주기억파일체계.최대크기 + Xiyimo;
        for (int 번호 = 0; 번호 < Ku_leha; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += Ku_leha;
        return Ku_leha;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int Ku_leha) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (Ku_leha < 0) return -22;
        if (Ku_leha == 0) return 0;
        if (!실행관리.범위(자료주소, Ku_leha)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (Ku_leha > 16384) Ku_leha = 16384;
            for (int 번호 = 0; 번호 < Ku_leha; 번호++) {
                int Ntikelo = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Ntikelo); 문자단말.화면문자(Ntikelo);
            }
            return Ku_leha;
        }
        int Fayili = Xikongomelo[기술], Sayizi = 주기억파일체계.크기들[Fayili];
        int Xiyimo = (열기설정[기술] & 이어쓰기) != 0 ? Sayizi : 파일위치[기술];
        if (Xiyimo >= 주기억파일체계.최대크기) return -27;
        if (Ku_leha > 주기억파일체계.최대크기 - Xiyimo) Ku_leha = 주기억파일체계.최대크기 - Xiyimo;
        int 목적주소 = 장치.파일기억() + Fayili * 주기억파일체계.최대크기;
        for (int 번호 = Sayizi; 번호 < Xiyimo; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < Ku_leha; 번호++) 장치.기억쓰기(목적주소 + Xiyimo + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = Xiyimo + Ku_leha;
        if (Xiyimo + Ku_leha > Sayizi) 주기억파일체계.크기들[Fayili] = Xiyimo + Ku_leha;
        return Ku_leha;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Xikongomelo[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Matshamelo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Matshamelo; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int Ku_leha = 경로읽기(이름주소);
        if (Ku_leha < 0) return Ku_leha;
        int Fayili = 주기억파일체계.찾기(경로이름, Ku_leha);
        if (Fayili < 0) return Fayili;
        주기억파일체계.이름들[Fayili * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int Ku_leha) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || Ku_leha < 0) return -22;
        if (Ku_leha > 주기억파일체계.최대크기) return -27;
        int Fayili = Xikongomelo[기술], 주소 = 장치.파일기억() + Fayili * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Fayili]; 번호 < Ku_leha; 번호++) 장치.기억쓰기(주소 + 번호, 0);
        주기억파일체계.크기들[Fayili] = Ku_leha;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int 주소) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(주소, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(주소 + 번호 * 4, 0);
        int Fayili = Xikongomelo[기술], Sayizi = 종류[기술] == 2 ? 주기억파일체계.크기들[Fayili] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Fayili] : 438;
        실행관리.수쓰기(주소, 1);
        실행관리.수쓰기(주소 + 4, 종류[기술] == 2 ? Fayili + 1 : 100 + 기술);
        실행관리.수쓰기(주소 + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(주소 + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Fayili * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(주소 + 28, Sayizi); 실행관리.수쓰기(주소 + 32, 512);
        실행관리.수쓰기(주소 + 36, (Sayizi + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Ntikelo) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Ntikelo, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Ntikelo & ~1) != 0) return -22; 서술자설정[서술자] = Ntikelo; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Ntikelo & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Ntikelo & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소검사(int 주소, int Ku_leha) {
        if (Ku_leha < 16) return -22;
        if (!실행관리.범위(주소, 16)) return -14;
        return 실행관리.짧은수(주소) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int 주소, int Ku_leha) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int 결과 = 주소검사(주소, Ku_leha);
        if (결과 < 0) return 결과;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(주소 + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        결과 = 통신망.Pfula(접속번호);
        if (결과 < 0) return 결과;
        통신손잡이[기술] = 결과; Xikongomelo[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int 결과 = 통신망.Pfula(0);
        if (결과 < 0) return 결과;
        통신손잡이[기술] = 결과;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int Ku_leha, int Matshamelo, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Matshamelo != 0) return -95;
        if (Ku_leha < 0 || Ku_leha > 1024) return -90;
        if (Ku_leha != 0 && !실행관리.범위(자료주소, Ku_leha)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int 주소 = 실행관리.수(요청주소);
        int 결과 = 주소검사(주소, 실행관리.수(요청주소 + 4));
        if (결과 < 0) return 결과;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        if (접속번호 == 0) return -22;
        결과 = 자동묶기(기술);
        if (결과 < 0) return 결과;
        for (int 번호 = 0; 번호 < Ku_leha; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.보내기(통신손잡이[기술], 주소32(주소 + 4), 접속번호, 전송자료, Ku_leha);
    }
    static void 주소쓰기(int 주소, int Ku_leha, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < Ku_leha && 번호 < 16; 번호++) {
            int Ntikelo = 0;
            if (번호 == 0) Ntikelo = 2;
            if (번호 == 2) Ntikelo = 접속번호 >>> 8;
            if (번호 == 3) Ntikelo = 접속번호;
            if (번호 >= 4 && 번호 < 8) Ntikelo = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(주소 + 번호, Ntikelo & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int Ku_leha, int Matshamelo, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Matshamelo & ~64) != 0) return -95;
        if (Ku_leha < 0) return -22;
        if (Ku_leha != 0 && !실행관리.범위(자료주소, Ku_leha)) return -14;
        int 주소 = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            주소 = 실행관리.수(요청주소); 주소길이주소 = 실행관리.수(요청주소 + 4);
            if (주소 != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.수(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(주소, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int 결과 = 자동묶기(기술);
        if (결과 < 0) return 결과;
        int 시작 = 장치.밀리초();
        while (true) {
            결과 = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (결과 != -11) break;
            if ((Matshamelo & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.밀리초() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (결과 < 0) return 결과;
        if (결과 > Ku_leha) 결과 = Ku_leha;
        for (int 번호 = 0; 번호 < 결과; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (주소 != 0) {
            주소쓰기(주소, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return 결과;
    }
    static int 통신주소읽기(int 서술자, int 주소, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int Ku_leha = 실행관리.수(길이주소);
        if (Ku_leha < 0) return -22;
        if (!실행관리.범위(주소, Ku_leha < 16 ? Ku_leha : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(주소, Ku_leha, Xikongomelo[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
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
