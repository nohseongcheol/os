// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Utente 과정의 파일서술자와 열린 File 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Destinasion = new int[서술자한도];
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Inpostasion) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Inpostasion & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Destinasion[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Inpostasion & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Destinasion[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Sara_sù(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Indariso) {
        if (!실행관리.범위(Indariso, 1)) return -14;
        int posision = Dispozidivo.기억읽기(Indariso) == '/' ? 1 : 0;
        for (int longhesa = 0; longhesa < 64; longhesa++) {
            if (!실행관리.범위(Indariso + posision + longhesa, 1)) return -14;
            int Vałore = Dispozidivo.기억읽기(Indariso + posision + longhesa);
            경로이름[longhesa] = Vałore;
            if (Vałore == 0) return longhesa == 0 ? -2 : (주기억파일체계.이름검사(경로이름, longhesa) ? longhesa : -22);
            if (Vałore == '/') return -20;
        }
        return -36;
    }
    static int Verzi_file(int 이름주소, int Inpostasion, int 허가) {
        int longhesa = 경로읽기(이름주소);
        if (longhesa < 0) return longhesa;
        if ((Inpostasion & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Inpostasion & 3) == 3 || ((Inpostasion & 비우기) != 0 && (Inpostasion & 3) == 0)) return -22;
        int File = 주기억파일체계.찾기(경로이름, longhesa);
        if (File >= 0 && (Inpostasion & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (File == -2 && (Inpostasion & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (File == -2) {
            int rexultà = 주기억파일체계.Salva(경로이름, longhesa, 경로이름, 0);
            if (rexultà < 0) return rexultà;
            File = 주기억파일체계.찾기(경로이름, longhesa);
            주기억파일체계.허가들[File] = 허가 & 511;
        }
        if (File < 0) return File;
        if ((Inpostasion & 비우기) != 0) 주기억파일체계.크기들[File] = 0;
        주기억파일체계.열림수[File]++;
        return 연결(서술자, 기술, 2, File, Inpostasion);
    }
    static int 파일읽기(int 서술자, int 자료주소, int longhesa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (longhesa < 0) return -22;
        if (longhesa == 0) return 0;
        if (!실행관리.범위(자료주소, longhesa)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, longhesa, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < longhesa) {
                int Vałore = 문자단말.직렬읽기();
                if (Vałore < 0) Vałore = tastiera.읽기();
                if (Vałore < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Dispozidivo.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Dispozidivo.잠시양보();
                } else {
                    Dispozidivo.기억쓰기(자료주소 + 받은수, Vałore); 받은수++;
                }
            }
            return 받은수;
        }
        int File = Destinasion[기술], posision = 파일위치[기술];
        if (posision >= 주기억파일체계.크기들[File]) return 0;
        if (longhesa > 주기억파일체계.크기들[File] - posision) longhesa = 주기억파일체계.크기들[File] - posision;
        int 원본주소 = Dispozidivo.파일기억() + File * 주기억파일체계.최대크기 + posision;
        for (int 번호 = 0; 번호 < longhesa; 번호++) Dispozidivo.기억쓰기(자료주소 + 번호, Dispozidivo.기억읽기(원본주소 + 번호));
        파일위치[기술] += longhesa;
        return longhesa;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int longhesa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (longhesa < 0) return -22;
        if (longhesa == 0) return 0;
        if (!실행관리.범위(자료주소, longhesa)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (longhesa > 16384) longhesa = 16384;
            for (int 번호 = 0; 번호 < longhesa; 번호++) {
                int Vałore = Dispozidivo.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Vałore); 문자단말.화면문자(Vałore);
            }
            return longhesa;
        }
        int File = Destinasion[기술], Dimension_in_byte = 주기억파일체계.크기들[File];
        int posision = (열기설정[기술] & 이어쓰기) != 0 ? Dimension_in_byte : 파일위치[기술];
        if (posision >= 주기억파일체계.최대크기) return -27;
        if (longhesa > 주기억파일체계.최대크기 - posision) longhesa = 주기억파일체계.최대크기 - posision;
        int 목적주소 = Dispozidivo.파일기억() + File * 주기억파일체계.최대크기;
        for (int 번호 = Dimension_in_byte; 번호 < posision; 번호++) Dispozidivo.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < longhesa; 번호++) Dispozidivo.기억쓰기(목적주소 + posision + 번호, Dispozidivo.기억읽기(자료주소 + 번호));
        파일위치[기술] = posision + longhesa;
        if (posision + longhesa > Dimension_in_byte) 주기억파일체계.크기들[File] = posision + longhesa;
        return longhesa;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Destinasion[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Inpostasion) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Inpostasion; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int longhesa = 경로읽기(이름주소);
        if (longhesa < 0) return longhesa;
        int File = 주기억파일체계.찾기(경로이름, longhesa);
        if (File < 0) return File;
        주기억파일체계.이름들[File * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int longhesa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || longhesa < 0) return -22;
        if (longhesa > 주기억파일체계.최대크기) return -27;
        int File = Destinasion[기술], Indariso = Dispozidivo.파일기억() + File * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[File]; 번호 < longhesa; 번호++) Dispozidivo.기억쓰기(Indariso + 번호, 0);
        주기억파일체계.크기들[File] = longhesa;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Indariso) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Indariso, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Indariso + 번호 * 4, 0);
        int File = Destinasion[기술], Dimension_in_byte = 종류[기술] == 2 ? 주기억파일체계.크기들[File] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[File] : 438;
        실행관리.수쓰기(Indariso, 1);
        실행관리.수쓰기(Indariso + 4, 종류[기술] == 2 ? File + 1 : 100 + 기술);
        실행관리.수쓰기(Indariso + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Indariso + 12, 종류[기술] == 2 && 주기억파일체계.이름들[File * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Indariso + 28, Dimension_in_byte); 실행관리.수쓰기(Indariso + 32, 512);
        실행관리.수쓰기(Indariso + 36, (Dimension_in_byte + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Vałore) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Vałore, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Vałore & ~1) != 0) return -22; 서술자설정[서술자] = Vałore; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Vałore & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Vałore & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소32(int Indariso) {
        return Dispozidivo.기억읽기(Indariso) << 24 | Dispozidivo.기억읽기(Indariso + 1) << 16
            | Dispozidivo.기억읽기(Indariso + 2) << 8 | Dispozidivo.기억읽기(Indariso + 3);
    }
    static int 주소검사(int Indariso, int longhesa) {
        if (longhesa < 16) return -22;
        if (!실행관리.범위(Indariso, 16)) return -14;
        return 실행관리.짧은수(Indariso) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Indariso, int longhesa) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int rexultà = 주소검사(Indariso, longhesa);
        if (rexultà < 0) return rexultà;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Indariso + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Nùmaro_porta = Dispozidivo.기억읽기(Indariso + 2) << 8 | Dispozidivo.기억읽기(Indariso + 3);
        rexultà = 통신망.Verzi(Nùmaro_porta);
        if (rexultà < 0) return rexultà;
        통신손잡이[기술] = rexultà; Destinasion[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int rexultà = 통신망.Verzi(0);
        if (rexultà < 0) return rexultà;
        통신손잡이[기술] = rexultà;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int longhesa, int Inpostasion, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Inpostasion != 0) return -95;
        if (longhesa < 0 || longhesa > 1024) return -90;
        if (longhesa != 0 && !실행관리.범위(자료주소, longhesa)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Indariso = 실행관리.nùmaro(요청주소);
        int rexultà = 주소검사(Indariso, 실행관리.nùmaro(요청주소 + 4));
        if (rexultà < 0) return rexultà;
        int Nùmaro_porta = Dispozidivo.기억읽기(Indariso + 2) << 8 | Dispozidivo.기억읽기(Indariso + 3);
        if (Nùmaro_porta == 0) return -22;
        rexultà = 자동묶기(기술);
        if (rexultà < 0) return rexultà;
        for (int 번호 = 0; 번호 < longhesa; 번호++) 전송자료[번호] = Dispozidivo.기억읽기(자료주소 + 번호);
        return 통신망.Invia(통신손잡이[기술], 주소32(Indariso + 4), Nùmaro_porta, 전송자료, longhesa);
    }
    static void 주소쓰기(int Indariso, int longhesa, int 망주소, int Nùmaro_porta) {
        for (int 번호 = 0; 번호 < longhesa && 번호 < 16; 번호++) {
            int Vałore = 0;
            if (번호 == 0) Vałore = 2;
            if (번호 == 2) Vałore = Nùmaro_porta >>> 8;
            if (번호 == 3) Vałore = Nùmaro_porta;
            if (번호 >= 4 && 번호 < 8) Vałore = 망주소 >>> (56 - 번호 * 8);
            Dispozidivo.기억쓰기(Indariso + 번호, Vałore & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int longhesa, int Inpostasion, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Inpostasion & ~64) != 0) return -95;
        if (longhesa < 0) return -22;
        if (longhesa != 0 && !실행관리.범위(자료주소, longhesa)) return -14;
        int Indariso = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Indariso = 실행관리.nùmaro(요청주소); 주소길이주소 = 실행관리.nùmaro(요청주소 + 4);
            if (Indariso != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.nùmaro(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Indariso, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int rexultà = 자동묶기(기술);
        if (rexultà < 0) return rexultà;
        int 시작 = Dispozidivo.milisegondo();
        while (true) {
            rexultà = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (rexultà != -11) break;
            if ((Inpostasion & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Dispozidivo.milisegondo() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (Dispozidivo.사용자남은밀리초() <= 10) return -11;
            Dispozidivo.잠시양보();
        }
        if (rexultà < 0) return rexultà;
        if (rexultà > longhesa) rexultà = longhesa;
        for (int 번호 = 0; 번호 < rexultà; 번호++) Dispozidivo.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Indariso != 0) {
            주소쓰기(Indariso, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return rexultà;
    }
    static int 통신주소읽기(int 서술자, int Indariso, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int longhesa = 실행관리.nùmaro(길이주소);
        if (longhesa < 0) return -22;
        if (!실행관리.범위(Indariso, longhesa < 16 ? longhesa : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Indariso, longhesa, Destinasion[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milisegondo) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milisegondo < 0 || milisegondo > 2000) return -22;
        수신대기밀리초[기술] = milisegondo;
        return 0;
    }
}
