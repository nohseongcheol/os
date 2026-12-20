// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Wužiwar 과정의 파일서술자와 열린 Dataja 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Cil = new int[서술자한도];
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Nastajenja) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Nastajenja & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Cil[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Nastajenja & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Cil[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Začinić(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 byteow 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Adresa) {
        if (!실행관리.범위(Adresa, 1)) return -14;
        int Pozicija = grat.기억읽기(Adresa) == '/' ? 1 : 0;
        for (int dołhota = 0; dołhota < 64; dołhota++) {
            if (!실행관리.범위(Adresa + Pozicija + dołhota, 1)) return -14;
            int Hódnota = grat.기억읽기(Adresa + Pozicija + dołhota);
            경로이름[dołhota] = Hódnota;
            if (Hódnota == 0) return dołhota == 0 ? -2 : (주기억파일체계.이름검사(경로이름, dołhota) ? dołhota : -22);
            if (Hódnota == '/') return -20;
        }
        return -36;
    }
    static int Dataju_wočinić(int 이름주소, int Nastajenja, int 허가) {
        int dołhota = 경로읽기(이름주소);
        if (dołhota < 0) return dołhota;
        if ((Nastajenja & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Nastajenja & 3) == 3 || ((Nastajenja & 비우기) != 0 && (Nastajenja & 3) == 0)) return -22;
        int Dataja = 주기억파일체계.Pytać(경로이름, dołhota);
        if (Dataja >= 0 && (Nastajenja & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Dataja == -2 && (Nastajenja & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Dataja == -2) {
            int Wuslědk = 주기억파일체계.Składować(경로이름, dołhota, 경로이름, 0);
            if (Wuslědk < 0) return Wuslědk;
            Dataja = 주기억파일체계.Pytać(경로이름, dołhota);
            주기억파일체계.허가들[Dataja] = 허가 & 511;
        }
        if (Dataja < 0) return Dataja;
        if ((Nastajenja & 비우기) != 0) 주기억파일체계.크기들[Dataja] = 0;
        주기억파일체계.열림수[Dataja]++;
        return 연결(서술자, 기술, 2, Dataja, Nastajenja);
    }
    static int 파일읽기(int 서술자, int 자료주소, int dołhota) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (dołhota < 0) return -22;
        if (dołhota == 0) return 0;
        if (!실행관리.범위(자료주소, dołhota)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, dołhota, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < dołhota) {
                int Hódnota = 문자단말.직렬읽기();
                if (Hódnota < 0) Hódnota = tastatura.Čitać();
                if (Hódnota < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (grat.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); grat.잠시양보();
                } else {
                    grat.기억쓰기(자료주소 + 받은수, Hódnota); 받은수++;
                }
            }
            return 받은수;
        }
        int Dataja = Cil[기술], Pozicija = 파일위치[기술];
        if (Pozicija >= 주기억파일체계.크기들[Dataja]) return 0;
        if (dołhota > 주기억파일체계.크기들[Dataja] - Pozicija) dołhota = 주기억파일체계.크기들[Dataja] - Pozicija;
        int 원본주소 = grat.파일기억() + Dataja * 주기억파일체계.최대크기 + Pozicija;
        for (int 번호 = 0; 번호 < dołhota; 번호++) grat.기억쓰기(자료주소 + 번호, grat.기억읽기(원본주소 + 번호));
        파일위치[기술] += dołhota;
        return dołhota;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int dołhota) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (dołhota < 0) return -22;
        if (dołhota == 0) return 0;
        if (!실행관리.범위(자료주소, dołhota)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (dołhota > 16384) dołhota = 16384;
            for (int 번호 = 0; 번호 < dołhota; 번호++) {
                int Hódnota = grat.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Hódnota); 문자단말.화면문자(Hódnota);
            }
            return dołhota;
        }
        int Dataja = Cil[기술], wulkosć_byte = 주기억파일체계.크기들[Dataja];
        int Pozicija = (열기설정[기술] & 이어쓰기) != 0 ? wulkosć_byte : 파일위치[기술];
        if (Pozicija >= 주기억파일체계.최대크기) return -27;
        if (dołhota > 주기억파일체계.최대크기 - Pozicija) dołhota = 주기억파일체계.최대크기 - Pozicija;
        int 목적주소 = grat.파일기억() + Dataja * 주기억파일체계.최대크기;
        for (int 번호 = wulkosć_byte; 번호 < Pozicija; 번호++) grat.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < dołhota; 번호++) grat.기억쓰기(목적주소 + Pozicija + 번호, grat.기억읽기(자료주소 + 번호));
        파일위치[기술] = Pozicija + dołhota;
        if (Pozicija + dołhota > wulkosć_byte) 주기억파일체계.크기들[Dataja] = Pozicija + dołhota;
        return dołhota;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Cil[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Nastajenja) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Nastajenja; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int dołhota = 경로읽기(이름주소);
        if (dołhota < 0) return dołhota;
        int Dataja = 주기억파일체계.Pytać(경로이름, dołhota);
        if (Dataja < 0) return Dataja;
        주기억파일체계.이름들[Dataja * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int dołhota) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || dołhota < 0) return -22;
        if (dołhota > 주기억파일체계.최대크기) return -27;
        int Dataja = Cil[기술], Adresa = grat.파일기억() + Dataja * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Dataja]; 번호 < dołhota; 번호++) grat.기억쓰기(Adresa + 번호, 0);
        주기억파일체계.크기들[Dataja] = dołhota;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Adresa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Adresa, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Adresa + 번호 * 4, 0);
        int Dataja = Cil[기술], wulkosć_byte = 종류[기술] == 2 ? 주기억파일체계.크기들[Dataja] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Dataja] : 438;
        실행관리.수쓰기(Adresa, 1);
        실행관리.수쓰기(Adresa + 4, 종류[기술] == 2 ? Dataja + 1 : 100 + 기술);
        실행관리.수쓰기(Adresa + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Adresa + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Dataja * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Adresa + 28, wulkosć_byte); 실행관리.수쓰기(Adresa + 32, 512);
        실행관리.수쓰기(Adresa + 36, (wulkosć_byte + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Hódnota) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Hódnota, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Hódnota & ~1) != 0) return -22; 서술자설정[서술자] = Hódnota; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Hódnota & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Hódnota & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소32(int Adresa) {
        return grat.기억읽기(Adresa) << 24 | grat.기억읽기(Adresa + 1) << 16
            | grat.기억읽기(Adresa + 2) << 8 | grat.기억읽기(Adresa + 3);
    }
    static int 주소검사(int Adresa, int dołhota) {
        if (dołhota < 16) return -22;
        if (!실행관리.범위(Adresa, 16)) return -14;
        return 실행관리.짧은수(Adresa) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Adresa, int dołhota) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int Wuslědk = 주소검사(Adresa, dołhota);
        if (Wuslědk < 0) return Wuslědk;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Adresa + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Portowe_čisło = grat.기억읽기(Adresa + 2) << 8 | grat.기억읽기(Adresa + 3);
        Wuslědk = 통신망.Wočinić(Portowe_čisło);
        if (Wuslědk < 0) return Wuslědk;
        통신손잡이[기술] = Wuslědk; Cil[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int Wuslědk = 통신망.Wočinić(0);
        if (Wuslědk < 0) return Wuslědk;
        통신손잡이[기술] = Wuslědk;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int dołhota, int Nastajenja, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Nastajenja != 0) return -95;
        if (dołhota < 0 || dołhota > 1024) return -90;
        if (dołhota != 0 && !실행관리.범위(자료주소, dołhota)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Adresa = 실행관리.čisło(요청주소);
        int Wuslědk = 주소검사(Adresa, 실행관리.čisło(요청주소 + 4));
        if (Wuslědk < 0) return Wuslědk;
        int Portowe_čisło = grat.기억읽기(Adresa + 2) << 8 | grat.기억읽기(Adresa + 3);
        if (Portowe_čisło == 0) return -22;
        Wuslědk = 자동묶기(기술);
        if (Wuslědk < 0) return Wuslědk;
        for (int 번호 = 0; 번호 < dołhota; 번호++) 전송자료[번호] = grat.기억읽기(자료주소 + 번호);
        return 통신망.Pósłać(통신손잡이[기술], 주소32(Adresa + 4), Portowe_čisło, 전송자료, dołhota);
    }
    static void 주소쓰기(int Adresa, int dołhota, int 망주소, int Portowe_čisło) {
        for (int 번호 = 0; 번호 < dołhota && 번호 < 16; 번호++) {
            int Hódnota = 0;
            if (번호 == 0) Hódnota = 2;
            if (번호 == 2) Hódnota = Portowe_čisło >>> 8;
            if (번호 == 3) Hódnota = Portowe_čisło;
            if (번호 >= 4 && 번호 < 8) Hódnota = 망주소 >>> (56 - 번호 * 8);
            grat.기억쓰기(Adresa + 번호, Hódnota & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int dołhota, int Nastajenja, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Nastajenja & ~64) != 0) return -95;
        if (dołhota < 0) return -22;
        if (dołhota != 0 && !실행관리.범위(자료주소, dołhota)) return -14;
        int Adresa = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Adresa = 실행관리.čisło(요청주소); 주소길이주소 = 실행관리.čisło(요청주소 + 4);
            if (Adresa != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.čisło(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Adresa, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int Wuslědk = 자동묶기(기술);
        if (Wuslědk < 0) return Wuslědk;
        int 시작 = grat.milisekunda();
        while (true) {
            Wuslědk = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (Wuslědk != -11) break;
            if ((Nastajenja & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && grat.milisekunda() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (grat.사용자남은밀리초() <= 10) return -11;
            grat.잠시양보();
        }
        if (Wuslědk < 0) return Wuslědk;
        if (Wuslědk > dołhota) Wuslědk = dołhota;
        for (int 번호 = 0; 번호 < Wuslědk; 번호++) grat.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Adresa != 0) {
            주소쓰기(Adresa, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return Wuslědk;
    }
    static int 통신주소읽기(int 서술자, int Adresa, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int dołhota = 실행관리.čisło(길이주소);
        if (dołhota < 0) return -22;
        if (!실행관리.범위(Adresa, dołhota < 16 ? dołhota : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Adresa, dołhota, Cil[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milisekunda) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milisekunda < 0 || milisekunda > 2000) return -22;
        수신대기밀리초[기술] = milisekunda;
        return 0;
    }
}
