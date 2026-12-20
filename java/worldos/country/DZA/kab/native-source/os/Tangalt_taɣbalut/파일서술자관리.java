// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Aseqdac 과정의 파일서술자와 열린 Afaylu 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Asaḍas = new int[서술자한도];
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
    static int Qqen(int 서술자, int 기술, int 파일종류, int 파일대상, int Iɣewwaṛen) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Iɣewwaṛen & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Asaḍas[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Iɣewwaṛen & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) Qqen(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Asaḍas[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Mdel(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 aṭamdan 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Tansa) {
        if (!실행관리.범위(Tansa, 1)) return -14;
        int Adeg = Ibenk.기억읽기(Tansa) == '/' ? 1 : 0;
        for (int Tanzagt = 0; Tanzagt < 64; Tanzagt++) {
            if (!실행관리.범위(Tansa + Adeg + Tanzagt, 1)) return -14;
            int Azal = Ibenk.기억읽기(Tansa + Adeg + Tanzagt);
            경로이름[Tanzagt] = Azal;
            if (Azal == 0) return Tanzagt == 0 ? -2 : (주기억파일체계.이름검사(경로이름, Tanzagt) ? Tanzagt : -22);
            if (Azal == '/') return -20;
        }
        return -36;
    }
    static int Ldi_afaylu(int 이름주소, int Iɣewwaṛen, int 허가) {
        int Tanzagt = 경로읽기(이름주소);
        if (Tanzagt < 0) return Tanzagt;
        if ((Iɣewwaṛen & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Iɣewwaṛen & 3) == 3 || ((Iɣewwaṛen & 비우기) != 0 && (Iɣewwaṛen & 3) == 0)) return -22;
        int Afaylu = 주기억파일체계.Nadi(경로이름, Tanzagt);
        if (Afaylu >= 0 && (Iɣewwaṛen & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Afaylu == -2 && (Iɣewwaṛen & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Afaylu == -2) {
            int Agmuḍ = 주기억파일체계.Sekles(경로이름, Tanzagt, 경로이름, 0);
            if (Agmuḍ < 0) return Agmuḍ;
            Afaylu = 주기억파일체계.Nadi(경로이름, Tanzagt);
            주기억파일체계.허가들[Afaylu] = 허가 & 511;
        }
        if (Afaylu < 0) return Afaylu;
        if ((Iɣewwaṛen & 비우기) != 0) 주기억파일체계.크기들[Afaylu] = 0;
        주기억파일체계.열림수[Afaylu]++;
        return Qqen(서술자, 기술, 2, Afaylu, Iɣewwaṛen);
    }
    static int 파일읽기(int 서술자, int 자료주소, int Tanzagt) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (Tanzagt < 0) return -22;
        if (Tanzagt == 0) return 0;
        if (!실행관리.범위(자료주소, Tanzagt)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, Tanzagt, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < Tanzagt) {
                int Azal = 문자단말.직렬읽기();
                if (Azal < 0) Azal = anasiw.읽기();
                if (Azal < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Ibenk.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Ibenk.잠시양보();
                } else {
                    Ibenk.기억쓰기(자료주소 + 받은수, Azal); 받은수++;
                }
            }
            return 받은수;
        }
        int Afaylu = Asaḍas[기술], Adeg = 파일위치[기술];
        if (Adeg >= 주기억파일체계.크기들[Afaylu]) return 0;
        if (Tanzagt > 주기억파일체계.크기들[Afaylu] - Adeg) Tanzagt = 주기억파일체계.크기들[Afaylu] - Adeg;
        int 원본주소 = Ibenk.파일기억() + Afaylu * 주기억파일체계.최대크기 + Adeg;
        for (int 번호 = 0; 번호 < Tanzagt; 번호++) Ibenk.기억쓰기(자료주소 + 번호, Ibenk.기억읽기(원본주소 + 번호));
        파일위치[기술] += Tanzagt;
        return Tanzagt;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int Tanzagt) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (Tanzagt < 0) return -22;
        if (Tanzagt == 0) return 0;
        if (!실행관리.범위(자료주소, Tanzagt)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (Tanzagt > 16384) Tanzagt = 16384;
            for (int 번호 = 0; 번호 < Tanzagt; 번호++) {
                int Azal = Ibenk.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Azal); 문자단말.화면문자(Azal);
            }
            return Tanzagt;
        }
        int Afaylu = Asaḍas[기술], Teɣzi = 주기억파일체계.크기들[Afaylu];
        int Adeg = (열기설정[기술] & 이어쓰기) != 0 ? Teɣzi : 파일위치[기술];
        if (Adeg >= 주기억파일체계.최대크기) return -27;
        if (Tanzagt > 주기억파일체계.최대크기 - Adeg) Tanzagt = 주기억파일체계.최대크기 - Adeg;
        int 목적주소 = Ibenk.파일기억() + Afaylu * 주기억파일체계.최대크기;
        for (int 번호 = Teɣzi; 번호 < Adeg; 번호++) Ibenk.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < Tanzagt; 번호++) Ibenk.기억쓰기(목적주소 + Adeg + 번호, Ibenk.기억읽기(자료주소 + 번호));
        파일위치[기술] = Adeg + Tanzagt;
        if (Adeg + Tanzagt > Teɣzi) 주기억파일체계.크기들[Afaylu] = Adeg + Tanzagt;
        return Tanzagt;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Asaḍas[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Iɣewwaṛen) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Iɣewwaṛen; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int Tanzagt = 경로읽기(이름주소);
        if (Tanzagt < 0) return Tanzagt;
        int Afaylu = 주기억파일체계.Nadi(경로이름, Tanzagt);
        if (Afaylu < 0) return Afaylu;
        주기억파일체계.이름들[Afaylu * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int Tanzagt) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || Tanzagt < 0) return -22;
        if (Tanzagt > 주기억파일체계.최대크기) return -27;
        int Afaylu = Asaḍas[기술], Tansa = Ibenk.파일기억() + Afaylu * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Afaylu]; 번호 < Tanzagt; 번호++) Ibenk.기억쓰기(Tansa + 번호, 0);
        주기억파일체계.크기들[Afaylu] = Tanzagt;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Tansa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Tansa, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Tansa + 번호 * 4, 0);
        int Afaylu = Asaḍas[기술], Teɣzi = 종류[기술] == 2 ? 주기억파일체계.크기들[Afaylu] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Afaylu] : 438;
        실행관리.수쓰기(Tansa, 1);
        실행관리.수쓰기(Tansa + 4, 종류[기술] == 2 ? Afaylu + 1 : 100 + 기술);
        실행관리.수쓰기(Tansa + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Tansa + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Afaylu * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Tansa + 28, Teɣzi); 실행관리.수쓰기(Tansa + 32, 512);
        실행관리.수쓰기(Tansa + 36, (Teɣzi + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Azal) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Azal, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Azal & ~1) != 0) return -22; 서술자설정[서술자] = Azal; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Azal & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Azal & (이어쓰기 | 기다리지않기)); return 0;
        }
        return -95;
    }
    static int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
        if (주소체계 != 2) return -97;
        if (통신종류 != 2) return -93;
        if (규약번호 != 0 && 규약번호 != 17) return -93;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        return Qqen(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return 종류[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int Tansa) {
        return Ibenk.기억읽기(Tansa) << 24 | Ibenk.기억읽기(Tansa + 1) << 16
            | Ibenk.기억읽기(Tansa + 2) << 8 | Ibenk.기억읽기(Tansa + 3);
    }
    static int 주소검사(int Tansa, int Tanzagt) {
        if (Tanzagt < 16) return -22;
        if (!실행관리.범위(Tansa, 16)) return -14;
        return 실행관리.짧은수(Tansa) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Tansa, int Tanzagt) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int Agmuḍ = 주소검사(Tansa, Tanzagt);
        if (Agmuḍ < 0) return Agmuḍ;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Tansa + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Uṭṭun_n_tewwurt = Ibenk.기억읽기(Tansa + 2) << 8 | Ibenk.기억읽기(Tansa + 3);
        Agmuḍ = 통신망.Ldi(Uṭṭun_n_tewwurt);
        if (Agmuḍ < 0) return Agmuḍ;
        통신손잡이[기술] = Agmuḍ; Asaḍas[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int Agmuḍ = 통신망.Ldi(0);
        if (Agmuḍ < 0) return Agmuḍ;
        통신손잡이[기술] = Agmuḍ;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int Tanzagt, int Iɣewwaṛen, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Iɣewwaṛen != 0) return -95;
        if (Tanzagt < 0 || Tanzagt > 1024) return -90;
        if (Tanzagt != 0 && !실행관리.범위(자료주소, Tanzagt)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Tansa = 실행관리.수(요청주소);
        int Agmuḍ = 주소검사(Tansa, 실행관리.수(요청주소 + 4));
        if (Agmuḍ < 0) return Agmuḍ;
        int Uṭṭun_n_tewwurt = Ibenk.기억읽기(Tansa + 2) << 8 | Ibenk.기억읽기(Tansa + 3);
        if (Uṭṭun_n_tewwurt == 0) return -22;
        Agmuḍ = 자동묶기(기술);
        if (Agmuḍ < 0) return Agmuḍ;
        for (int 번호 = 0; 번호 < Tanzagt; 번호++) 전송자료[번호] = Ibenk.기억읽기(자료주소 + 번호);
        return 통신망.Azen(통신손잡이[기술], 주소32(Tansa + 4), Uṭṭun_n_tewwurt, 전송자료, Tanzagt);
    }
    static void 주소쓰기(int Tansa, int Tanzagt, int 망주소, int Uṭṭun_n_tewwurt) {
        for (int 번호 = 0; 번호 < Tanzagt && 번호 < 16; 번호++) {
            int Azal = 0;
            if (번호 == 0) Azal = 2;
            if (번호 == 2) Azal = Uṭṭun_n_tewwurt >>> 8;
            if (번호 == 3) Azal = Uṭṭun_n_tewwurt;
            if (번호 >= 4 && 번호 < 8) Azal = 망주소 >>> (56 - 번호 * 8);
            Ibenk.기억쓰기(Tansa + 번호, Azal & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int Tanzagt, int Iɣewwaṛen, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Iɣewwaṛen & ~64) != 0) return -95;
        if (Tanzagt < 0) return -22;
        if (Tanzagt != 0 && !실행관리.범위(자료주소, Tanzagt)) return -14;
        int Tansa = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Tansa = 실행관리.수(요청주소); 주소길이주소 = 실행관리.수(요청주소 + 4);
            if (Tansa != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.수(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Tansa, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int Agmuḍ = 자동묶기(기술);
        if (Agmuḍ < 0) return Agmuḍ;
        int 시작 = Ibenk.n_tmilisint();
        while (true) {
            Agmuḍ = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (Agmuḍ != -11) break;
            if ((Iɣewwaṛen & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Ibenk.n_tmilisint() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (Ibenk.사용자남은밀리초() <= 10) return -11;
            Ibenk.잠시양보();
        }
        if (Agmuḍ < 0) return Agmuḍ;
        if (Agmuḍ > Tanzagt) Agmuḍ = Tanzagt;
        for (int 번호 = 0; 번호 < Agmuḍ; 번호++) Ibenk.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Tansa != 0) {
            주소쓰기(Tansa, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return Agmuḍ;
    }
    static int 통신주소읽기(int 서술자, int Tansa, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int Tanzagt = 실행관리.수(길이주소);
        if (Tanzagt < 0) return -22;
        if (!실행관리.범위(Tansa, Tanzagt < 16 ? Tanzagt : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Tansa, Tanzagt, Asaḍas[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int n_tmilisint) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (n_tmilisint < 0 || n_tmilisint > 2000) return -22;
        수신대기밀리초[기술] = n_tmilisint;
        return 0;
    }
}
