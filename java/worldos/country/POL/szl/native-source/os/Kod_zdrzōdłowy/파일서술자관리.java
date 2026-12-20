// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Używocz 과정의 파일서술자와 열린 Zbiōr 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Cyl = new int[서술자한도];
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
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Sztelōnki) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Sztelōnki & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Cyl[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Sztelōnki & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Cyl[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Zawrzij(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 bajta 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Adresa) {
        if (!실행관리.범위(Adresa, 1)) return -14;
        int Położynie = Maszina.기억읽기(Adresa) == '/' ? 1 : 0;
        for (int dugość = 0; dugość < 64; dugość++) {
            if (!실행관리.범위(Adresa + Położynie + dugość, 1)) return -14;
            int Werta = Maszina.기억읽기(Adresa + Położynie + dugość);
            경로이름[dugość] = Werta;
            if (Werta == 0) return dugość == 0 ? -2 : (주기억파일체계.이름검사(경로이름, dugość) ? dugość : -22);
            if (Werta == '/') return -20;
        }
        return -36;
    }
    static int Ôtwōrz_zbiōr(int 이름주소, int Sztelōnki, int 허가) {
        int dugość = 경로읽기(이름주소);
        if (dugość < 0) return dugość;
        if ((Sztelōnki & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Sztelōnki & 3) == 3 || ((Sztelōnki & 비우기) != 0 && (Sztelōnki & 3) == 0)) return -22;
        int Zbiōr = 주기억파일체계.찾기(경로이름, dugość);
        if (Zbiōr >= 0 && (Sztelōnki & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Zbiōr == -2 && (Sztelōnki & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Zbiōr == -2) {
            int Wynik = 주기억파일체계.저장(경로이름, dugość, 경로이름, 0);
            if (Wynik < 0) return Wynik;
            Zbiōr = 주기억파일체계.찾기(경로이름, dugość);
            주기억파일체계.허가들[Zbiōr] = 허가 & 511;
        }
        if (Zbiōr < 0) return Zbiōr;
        if ((Sztelōnki & 비우기) != 0) 주기억파일체계.크기들[Zbiōr] = 0;
        주기억파일체계.열림수[Zbiōr]++;
        return 연결(서술자, 기술, 2, Zbiōr, Sztelōnki);
    }
    static int 파일읽기(int 서술자, int 자료주소, int dugość) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (dugość < 0) return -22;
        if (dugość == 0) return 0;
        if (!실행관리.범위(자료주소, dugość)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, dugość, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < dugość) {
                int Werta = 문자단말.직렬읽기();
                if (Werta < 0) Werta = tastatura.읽기();
                if (Werta < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Maszina.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Maszina.잠시양보();
                } else {
                    Maszina.기억쓰기(자료주소 + 받은수, Werta); 받은수++;
                }
            }
            return 받은수;
        }
        int Zbiōr = Cyl[기술], Położynie = 파일위치[기술];
        if (Położynie >= 주기억파일체계.크기들[Zbiōr]) return 0;
        if (dugość > 주기억파일체계.크기들[Zbiōr] - Położynie) dugość = 주기억파일체계.크기들[Zbiōr] - Położynie;
        int 원본주소 = Maszina.파일기억() + Zbiōr * 주기억파일체계.최대크기 + Położynie;
        for (int 번호 = 0; 번호 < dugość; 번호++) Maszina.기억쓰기(자료주소 + 번호, Maszina.기억읽기(원본주소 + 번호));
        파일위치[기술] += dugość;
        return dugość;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int dugość) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (dugość < 0) return -22;
        if (dugość == 0) return 0;
        if (!실행관리.범위(자료주소, dugość)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (dugość > 16384) dugość = 16384;
            for (int 번호 = 0; 번호 < dugość; 번호++) {
                int Werta = Maszina.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Werta); 문자단말.화면문자(Werta);
            }
            return dugość;
        }
        int Zbiōr = Cyl[기술], Rozmior_bajty = 주기억파일체계.크기들[Zbiōr];
        int Położynie = (열기설정[기술] & 이어쓰기) != 0 ? Rozmior_bajty : 파일위치[기술];
        if (Położynie >= 주기억파일체계.최대크기) return -27;
        if (dugość > 주기억파일체계.최대크기 - Położynie) dugość = 주기억파일체계.최대크기 - Położynie;
        int 목적주소 = Maszina.파일기억() + Zbiōr * 주기억파일체계.최대크기;
        for (int 번호 = Rozmior_bajty; 번호 < Położynie; 번호++) Maszina.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < dugość; 번호++) Maszina.기억쓰기(목적주소 + Położynie + 번호, Maszina.기억읽기(자료주소 + 번호));
        파일위치[기술] = Położynie + dugość;
        if (Położynie + dugość > Rozmior_bajty) 주기억파일체계.크기들[Zbiōr] = Położynie + dugość;
        return dugość;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Cyl[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Sztelōnki) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Sztelōnki; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int dugość = 경로읽기(이름주소);
        if (dugość < 0) return dugość;
        int Zbiōr = 주기억파일체계.찾기(경로이름, dugość);
        if (Zbiōr < 0) return Zbiōr;
        주기억파일체계.이름들[Zbiōr * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int dugość) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || dugość < 0) return -22;
        if (dugość > 주기억파일체계.최대크기) return -27;
        int Zbiōr = Cyl[기술], Adresa = Maszina.파일기억() + Zbiōr * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Zbiōr]; 번호 < dugość; 번호++) Maszina.기억쓰기(Adresa + 번호, 0);
        주기억파일체계.크기들[Zbiōr] = dugość;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Adresa) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Adresa, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Adresa + 번호 * 4, 0);
        int Zbiōr = Cyl[기술], Rozmior_bajty = 종류[기술] == 2 ? 주기억파일체계.크기들[Zbiōr] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Zbiōr] : 438;
        실행관리.수쓰기(Adresa, 1);
        실행관리.수쓰기(Adresa + 4, 종류[기술] == 2 ? Zbiōr + 1 : 100 + 기술);
        실행관리.수쓰기(Adresa + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Adresa + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Zbiōr * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Adresa + 28, Rozmior_bajty); 실행관리.수쓰기(Adresa + 32, 512);
        실행관리.수쓰기(Adresa + 36, (Rozmior_bajty + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int 명령, int Werta) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (명령 == 0 || 명령 == 1030) return 서술자복제(서술자, Werta, false, 명령 == 1030 ? 1 : 0);
        if (명령 == 1) return 서술자설정[서술자];
        if (명령 == 2) { if ((Werta & ~1) != 0) return -22; 서술자설정[서술자] = Werta; return 0; }
        if (명령 == 3) return 열기설정[기술];
        if (명령 == 4) {
            if ((Werta & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Werta & (이어쓰기 | 기다리지않기)); return 0;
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
        return Maszina.기억읽기(Adresa) << 24 | Maszina.기억읽기(Adresa + 1) << 16
            | Maszina.기억읽기(Adresa + 2) << 8 | Maszina.기억읽기(Adresa + 3);
    }
    static int 주소검사(int Adresa, int dugość) {
        if (dugość < 16) return -22;
        if (!실행관리.범위(Adresa, 16)) return -14;
        return 실행관리.짧은수(Adresa) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Adresa, int dugość) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int Wynik = 주소검사(Adresa, dugość);
        if (Wynik < 0) return Wynik;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Adresa + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Numer_portu = Maszina.기억읽기(Adresa + 2) << 8 | Maszina.기억읽기(Adresa + 3);
        Wynik = 통신망.Ôtwōrz(Numer_portu);
        if (Wynik < 0) return Wynik;
        통신손잡이[기술] = Wynik; Cyl[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int Wynik = 통신망.Ôtwōrz(0);
        if (Wynik < 0) return Wynik;
        통신손잡이[기술] = Wynik;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int dugość, int Sztelōnki, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Sztelōnki != 0) return -95;
        if (dugość < 0 || dugość > 1024) return -90;
        if (dugość != 0 && !실행관리.범위(자료주소, dugość)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Adresa = 실행관리.ličba(요청주소);
        int Wynik = 주소검사(Adresa, 실행관리.ličba(요청주소 + 4));
        if (Wynik < 0) return Wynik;
        int Numer_portu = Maszina.기억읽기(Adresa + 2) << 8 | Maszina.기억읽기(Adresa + 3);
        if (Numer_portu == 0) return -22;
        Wynik = 자동묶기(기술);
        if (Wynik < 0) return Wynik;
        for (int 번호 = 0; 번호 < dugość; 번호++) 전송자료[번호] = Maszina.기억읽기(자료주소 + 번호);
        return 통신망.Wyślij(통신손잡이[기술], 주소32(Adresa + 4), Numer_portu, 전송자료, dugość);
    }
    static void 주소쓰기(int Adresa, int dugość, int 망주소, int Numer_portu) {
        for (int 번호 = 0; 번호 < dugość && 번호 < 16; 번호++) {
            int Werta = 0;
            if (번호 == 0) Werta = 2;
            if (번호 == 2) Werta = Numer_portu >>> 8;
            if (번호 == 3) Werta = Numer_portu;
            if (번호 >= 4 && 번호 < 8) Werta = 망주소 >>> (56 - 번호 * 8);
            Maszina.기억쓰기(Adresa + 번호, Werta & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int dugość, int Sztelōnki, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Sztelōnki & ~64) != 0) return -95;
        if (dugość < 0) return -22;
        if (dugość != 0 && !실행관리.범위(자료주소, dugość)) return -14;
        int Adresa = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Adresa = 실행관리.ličba(요청주소); 주소길이주소 = 실행관리.ličba(요청주소 + 4);
            if (Adresa != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.ličba(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Adresa, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int Wynik = 자동묶기(기술);
        if (Wynik < 0) return Wynik;
        int 시작 = Maszina.milisekundy();
        while (true) {
            Wynik = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (Wynik != -11) break;
            if ((Sztelōnki & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Maszina.milisekundy() - 시작 >= 수신대기밀리초[기술]) return -11;
            if (Maszina.사용자남은밀리초() <= 10) return -11;
            Maszina.잠시양보();
        }
        if (Wynik < 0) return Wynik;
        if (Wynik > dugość) Wynik = dugość;
        for (int 번호 = 0; 번호 < Wynik; 번호++) Maszina.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Adresa != 0) {
            주소쓰기(Adresa, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return Wynik;
    }
    static int 통신주소읽기(int 서술자, int Adresa, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int dugość = 실행관리.ličba(길이주소);
        if (dugość < 0) return -22;
        if (!실행관리.범위(Adresa, dugość < 16 ? dugość : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Adresa, dugość, Cyl[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int milisekundy) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (milisekundy < 0 || milisekundy > 2000) return -22;
        수신대기밀리초[기술] = milisekundy;
        return 0;
    }
}
