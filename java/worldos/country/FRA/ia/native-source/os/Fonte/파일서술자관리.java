// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 사용자 과정의 파일서술자와 열린 File 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] typo = new int[서술자한도], 대상 = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int Exeque) {
        for (int 번호 = Exeque; 번호 < 서술자한도; 번호++) if (열린기술[번호] == 0) return 번호;
        return -24;
    }
    static int 빈기술() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (참조수[번호] == 0) return 번호;
        return -24;
    }
    static int Connecter(int 서술자, int 기술, int 파일종류, int 파일대상, int Configuration) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Configuration & 실행시닫기) != 0 ? 1 : 0;
        typo[기술] = 파일종류; 대상[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Configuration & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
        통신손잡이[기술] = 0; 수신대기밀리초[기술] = 0;
        return 서술자;
    }
    static void 과정시작() {
        과정정리();
        for (int 번호 = 0; 번호 < 3; 번호++) Connecter(번호, 번호, 1, 번호, 번호 == 0 ? 0 : 1);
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
            if (typo[기술] == 2) 주기억파일체계.열림수[대상[기술]]--;
            if (typo[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Clauder(통신손잡이[기술]);
            typo[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int 주소) {
        if (!실행관리.범위(주소, 1)) return -14;
        int 위치 = 장치.기억읽기(주소) == '/' ? 1 : 0;
        for (int longitude = 0; longitude < 64; longitude++) {
            if (!실행관리.범위(주소 + 위치 + longitude, 1)) return -14;
            int Valor = 장치.기억읽기(주소 + 위치 + longitude);
            경로이름[longitude] = Valor;
            if (Valor == 0) return longitude == 0 ? -2 : (주기억파일체계.이름검사(경로이름, longitude) ? longitude : -22);
            if (Valor == '/') return -20;
        }
        return -36;
    }
    static int 파일열기(int 이름주소, int Configuration, int 허가) {
        int longitude = 경로읽기(이름주소);
        if (longitude < 0) return longitude;
        if ((Configuration & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Configuration & 3) == 3 || ((Configuration & 비우기) != 0 && (Configuration & 3) == 0)) return -22;
        int File = 주기억파일체계.Cercar(경로이름, longitude);
        if (File >= 0 && (Configuration & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (File == -2 && (Configuration & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (File == -2) {
            int resultato = 주기억파일체계.Salvar(경로이름, longitude, 경로이름, 0);
            if (resultato < 0) return resultato;
            File = 주기억파일체계.Cercar(경로이름, longitude);
            주기억파일체계.허가들[File] = 허가 & 511;
        }
        if (File < 0) return File;
        if ((Configuration & 비우기) != 0) 주기억파일체계.크기들[File] = 0;
        주기억파일체계.열림수[File]++;
        return Connecter(서술자, 기술, 2, File, Configuration);
    }
    static int 파일읽기(int 서술자, int 자료주소, int longitude) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (longitude < 0) return -22;
        if (longitude == 0) return 0;
        if (!실행관리.범위(자료주소, longitude)) return -14;
        if (typo[기술] == 3) return 자료전문받기(서술자, 자료주소, longitude, 0, 0);
        if (typo[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < longitude) {
                int Valor = 문자단말.직렬읽기();
                if (Valor < 0) Valor = 글쇠판.Lege();
                if (Valor < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (장치.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); 장치.잠시양보();
                } else {
                    장치.기억쓰기(자료주소 + 받은수, Valor); 받은수++;
                }
            }
            return 받은수;
        }
        int File = 대상[기술], 위치 = 파일위치[기술];
        if (위치 >= 주기억파일체계.크기들[File]) return 0;
        if (longitude > 주기억파일체계.크기들[File] - 위치) longitude = 주기억파일체계.크기들[File] - 위치;
        int 원본주소 = 장치.파일기억() + File * 주기억파일체계.최대크기 + 위치;
        for (int 번호 = 0; 번호 < longitude; 번호++) 장치.기억쓰기(자료주소 + 번호, 장치.기억읽기(원본주소 + 번호));
        파일위치[기술] += longitude;
        return longitude;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int longitude) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (longitude < 0) return -22;
        if (longitude == 0) return 0;
        if (!실행관리.범위(자료주소, longitude)) return -14;
        if (typo[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (typo[기술] == 1) {
            if (longitude > 16384) longitude = 16384;
            for (int 번호 = 0; 번호 < longitude; 번호++) {
                int Valor = 장치.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Valor); 문자단말.화면문자(Valor);
            }
            return longitude;
        }
        int File = 대상[기술], Grandor = 주기억파일체계.크기들[File];
        int 위치 = (열기설정[기술] & 이어쓰기) != 0 ? Grandor : 파일위치[기술];
        if (위치 >= 주기억파일체계.최대크기) return -27;
        if (longitude > 주기억파일체계.최대크기 - 위치) longitude = 주기억파일체계.최대크기 - 위치;
        int 목적주소 = 장치.파일기억() + File * 주기억파일체계.최대크기;
        for (int 번호 = Grandor; 번호 < 위치; 번호++) 장치.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < longitude; 번호++) 장치.기억쓰기(목적주소 + 위치 + 번호, 장치.기억읽기(자료주소 + 번호));
        파일위치[기술] = 위치 + longitude;
        if (위치 + longitude > Grandor) 주기억파일체계.크기들[File] = 위치 + longitude;
        return longitude;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (typo[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[대상[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Configuration) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Configuration; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int longitude = 경로읽기(이름주소);
        if (longitude < 0) return longitude;
        int File = 주기억파일체계.Cercar(경로이름, longitude);
        if (File < 0) return File;
        주기억파일체계.이름들[File * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int longitude) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (typo[기술] != 2 || (열기설정[기술] & 3) == 0 || longitude < 0) return -22;
        if (longitude > 주기억파일체계.최대크기) return -27;
        int File = 대상[기술], 주소 = 장치.파일기억() + File * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[File]; 번호 < longitude; 번호++) 장치.기억쓰기(주소 + 번호, 0);
        주기억파일체계.크기들[File] = longitude;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int 주소) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(주소, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(주소 + 번호 * 4, 0);
        int File = 대상[기술], Grandor = typo[기술] == 2 ? 주기억파일체계.크기들[File] : 0;
        int 허가 = typo[기술] == 2 ? 주기억파일체계.허가들[File] : 438;
        실행관리.수쓰기(주소, 1);
        실행관리.수쓰기(주소 + 4, typo[기술] == 2 ? File + 1 : 100 + 기술);
        실행관리.수쓰기(주소 + 8, (typo[기술] == 2 ? 32768 : (typo[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(주소 + 12, typo[기술] == 2 && 주기억파일체계.이름들[File * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(주소 + 28, Grandor); 실행관리.수쓰기(주소 + 32, 512);
        실행관리.수쓰기(주소 + 36, (Grandor + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Commando, int Valor) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Commando == 0 || Commando == 1030) return 서술자복제(서술자, Valor, false, Commando == 1030 ? 1 : 0);
        if (Commando == 1) return 서술자설정[서술자];
        if (Commando == 2) { if ((Valor & ~1) != 0) return -22; 서술자설정[서술자] = Valor; return 0; }
        if (Commando == 3) return 열기설정[기술];
        if (Commando == 4) {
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
        return Connecter(서술자, 기술, 3, 0, 읽기쓰기);
    }
    static int 종단점기술(int 서술자) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        return typo[기술] == 3 ? 기술 : -88;
    }
    static int 주소32(int 주소) {
        return 장치.기억읽기(주소) << 24 | 장치.기억읽기(주소 + 1) << 16
            | 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
    }
    static int 주소검사(int 주소, int longitude) {
        if (longitude < 16) return -22;
        if (!실행관리.범위(주소, 16)) return -14;
        return 실행관리.짧은수(주소) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int 주소, int longitude) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int resultato = 주소검사(주소, longitude);
        if (resultato < 0) return resultato;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(주소 + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        resultato = 통신망.Aperir(접속번호);
        if (resultato < 0) return resultato;
        통신손잡이[기술] = resultato; 대상[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int resultato = 통신망.Aperir(0);
        if (resultato < 0) return resultato;
        통신손잡이[기술] = resultato;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int longitude, int Configuration, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Configuration != 0) return -95;
        if (longitude < 0 || longitude > 1024) return -90;
        if (longitude != 0 && !실행관리.범위(자료주소, longitude)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int 주소 = 실행관리.numero(요청주소);
        int resultato = 주소검사(주소, 실행관리.numero(요청주소 + 4));
        if (resultato < 0) return resultato;
        int 접속번호 = 장치.기억읽기(주소 + 2) << 8 | 장치.기억읽기(주소 + 3);
        if (접속번호 == 0) return -22;
        resultato = 자동묶기(기술);
        if (resultato < 0) return resultato;
        for (int 번호 = 0; 번호 < longitude; 번호++) 전송자료[번호] = 장치.기억읽기(자료주소 + 번호);
        return 통신망.보내기(통신손잡이[기술], 주소32(주소 + 4), 접속번호, 전송자료, longitude);
    }
    static void 주소쓰기(int 주소, int longitude, int 망주소, int 접속번호) {
        for (int 번호 = 0; 번호 < longitude && 번호 < 16; 번호++) {
            int Valor = 0;
            if (번호 == 0) Valor = 2;
            if (번호 == 2) Valor = 접속번호 >>> 8;
            if (번호 == 3) Valor = 접속번호;
            if (번호 >= 4 && 번호 < 8) Valor = 망주소 >>> (56 - 번호 * 8);
            장치.기억쓰기(주소 + 번호, Valor & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int longitude, int Configuration, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Configuration & ~64) != 0) return -95;
        if (longitude < 0) return -22;
        if (longitude != 0 && !실행관리.범위(자료주소, longitude)) return -14;
        int 주소 = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            주소 = 실행관리.numero(요청주소); 주소길이주소 = 실행관리.numero(요청주소 + 4);
            if (주소 != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.numero(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(주소, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int resultato = 자동묶기(기술);
        if (resultato < 0) return resultato;
        int Exeque = 장치.millisecunda();
        while (true) {
            resultato = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (resultato != -11) break;
            if ((Configuration & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && 장치.millisecunda() - Exeque >= 수신대기밀리초[기술]) return -11;
            if (장치.사용자남은밀리초() <= 10) return -11;
            장치.잠시양보();
        }
        if (resultato < 0) return resultato;
        if (resultato > longitude) resultato = longitude;
        for (int 번호 = 0; 번호 < resultato; 번호++) 장치.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (주소 != 0) {
            주소쓰기(주소, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return resultato;
    }
    static int 통신주소읽기(int 서술자, int 주소, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int longitude = 실행관리.numero(길이주소);
        if (longitude < 0) return -22;
        if (!실행관리.범위(주소, longitude < 16 ? longitude : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(주소, longitude, 대상[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int millisecunda) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (millisecunda < 0 || millisecunda > 2000) return -22;
        수신대기밀리초[기술] = millisecunda;
        return 0;
    }
}
