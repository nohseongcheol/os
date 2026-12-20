// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 Brûker 과정의 파일서술자와 열린 Bestân 기술을 분리한다. 호출 번호는 POSIX ABI 문서에 기록한다. */
public final class 파일서술자관리 {
    static final int 서술자한도 = 32;
    static final int 읽기쓰기 = 2, 만들기 = 64, 독점생성 = 128, 비우기 = 512;
    static final int 이어쓰기 = 1024, 기다리지않기 = 2048, 실행시닫기 = 524288;
    static int[] 열린기술 = new int[서술자한도], 서술자설정 = new int[서술자한도];
    static int[] 종류 = new int[서술자한도], Doel = new int[서술자한도];
    static int[] 파일위치 = new int[서술자한도], 열기설정 = new int[서술자한도], 참조수 = new int[서술자한도];
    static int[] 통신손잡이 = new int[서술자한도], 수신대기밀리초 = new int[서술자한도];
    static int[] 경로이름 = new int[64], 전송자료 = new int[1024];

    static int 기술찾기(int 파일서술자) {
        if (파일서술자 < 0 || 파일서술자 >= 서술자한도) return -9;
        return 열린기술[파일서술자] - 1;
    }
    static int 빈서술자(int Start) {
        for (int 번호 = Start; 번호 < 서술자한도; 번호++) if (열린기술[번호] == 0) return 번호;
        return -24;
    }
    static int 빈기술() {
        for (int 번호 = 0; 번호 < 서술자한도; 번호++) if (참조수[번호] == 0) return 번호;
        return -24;
    }
    static int 연결(int 서술자, int 기술, int 파일종류, int 파일대상, int Ynstellings) {
        열린기술[서술자] = 기술 + 1; 서술자설정[서술자] = (Ynstellings & 실행시닫기) != 0 ? 1 : 0;
        종류[기술] = 파일종류; Doel[기술] = 파일대상; 참조수[기술] = 1;
        열기설정[기술] = Ynstellings & (3 | 이어쓰기 | 기다리지않기); 파일위치[기술] = 0;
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
            if (종류[기술] == 2) 주기억파일체계.열림수[Doel[기술]]--;
            if (종류[기술] == 3 && 통신손잡이[기술] != 0) 통신망.Slute(통신손잡이[기술]);
            종류[기술] = 0;
        }
        return 0;
    }
    // C 경로는 NUL 끝 바이트 문자열이다. 루트의 한 이름만 지원한다.
    static int 경로읽기(int Adres) {
        if (!실행관리.범위(Adres, 1)) return -14;
        int plak = Apparaat.기억읽기(Adres) == '/' ? 1 : 0;
        for (int lingtemaat = 0; lingtemaat < 64; lingtemaat++) {
            if (!실행관리.범위(Adres + plak + lingtemaat, 1)) return -14;
            int Wearde = Apparaat.기억읽기(Adres + plak + lingtemaat);
            경로이름[lingtemaat] = Wearde;
            if (Wearde == 0) return lingtemaat == 0 ? -2 : (주기억파일체계.이름검사(경로이름, lingtemaat) ? lingtemaat : -22);
            if (Wearde == '/') return -20;
        }
        return -36;
    }
    static int Iepenje_triem(int 이름주소, int Ynstellings, int 허가) {
        int lingtemaat = 경로읽기(이름주소);
        if (lingtemaat < 0) return lingtemaat;
        if ((Ynstellings & ~(3 | 만들기 | 독점생성 | 비우기 | 이어쓰기 | 기다리지않기 | 실행시닫기)) != 0) return -95;
        if ((Ynstellings & 3) == 3 || ((Ynstellings & 비우기) != 0 && (Ynstellings & 3) == 0)) return -22;
        int Bestân = 주기억파일체계.찾기(경로이름, lingtemaat);
        if (Bestân >= 0 && (Ynstellings & (만들기 | 독점생성)) == (만들기 | 독점생성)) return -17;
        if (Bestân == -2 && (Ynstellings & 만들기) == 0) return -2;
        int 서술자 = 빈서술자(0), 기술 = 빈기술();
        if (서술자 < 0 || 기술 < 0) return -24;
        if (Bestân == -2) {
            int ôfrin = 주기억파일체계.저장(경로이름, lingtemaat, 경로이름, 0);
            if (ôfrin < 0) return ôfrin;
            Bestân = 주기억파일체계.찾기(경로이름, lingtemaat);
            주기억파일체계.허가들[Bestân] = 허가 & 511;
        }
        if (Bestân < 0) return Bestân;
        if ((Ynstellings & 비우기) != 0) 주기억파일체계.크기들[Bestân] = 0;
        주기억파일체계.열림수[Bestân]++;
        return 연결(서술자, 기술, 2, Bestân, Ynstellings);
    }
    static int 파일읽기(int 서술자, int 자료주소, int lingtemaat) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 1) return -9;
        if (lingtemaat < 0) return -22;
        if (lingtemaat == 0) return 0;
        if (!실행관리.범위(자료주소, lingtemaat)) return -14;
        if (종류[기술] == 3) return 자료전문받기(서술자, 자료주소, lingtemaat, 0, 0);
        if (종류[기술] == 1) {
            int 받은수 = 0;
            while (받은수 < lingtemaat) {
                int Wearde = 문자단말.직렬읽기();
                if (Wearde < 0) Wearde = kaaiboerd.Lêze();
                if (Wearde < 0) {
                    if (받은수 > 0) return 받은수;
                    if ((열기설정[기술] & 기다리지않기) != 0) return -11;
                    if (Apparaat.사용자남은밀리초() <= 10) return -11;
                    통신망.확인(); Apparaat.잠시양보();
                } else {
                    Apparaat.기억쓰기(자료주소 + 받은수, Wearde); 받은수++;
                }
            }
            return 받은수;
        }
        int Bestân = Doel[기술], plak = 파일위치[기술];
        if (plak >= 주기억파일체계.크기들[Bestân]) return 0;
        if (lingtemaat > 주기억파일체계.크기들[Bestân] - plak) lingtemaat = 주기억파일체계.크기들[Bestân] - plak;
        int 원본주소 = Apparaat.파일기억() + Bestân * 주기억파일체계.최대크기 + plak;
        for (int 번호 = 0; 번호 < lingtemaat; 번호++) Apparaat.기억쓰기(자료주소 + 번호, Apparaat.기억읽기(원본주소 + 번호));
        파일위치[기술] += lingtemaat;
        return lingtemaat;
    }
    static int 파일쓰기(int 서술자, int 자료주소, int lingtemaat) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0 || (열기설정[기술] & 3) == 0) return -9;
        if (lingtemaat < 0) return -22;
        if (lingtemaat == 0) return 0;
        if (!실행관리.범위(자료주소, lingtemaat)) return -14;
        if (종류[기술] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 목적 주소가 필요하다.
        if (종류[기술] == 1) {
            if (lingtemaat > 16384) lingtemaat = 16384;
            for (int 번호 = 0; 번호 < lingtemaat; 번호++) {
                int Wearde = Apparaat.기억읽기(자료주소 + 번호);
                문자단말.직렬바이트(Wearde); 문자단말.화면문자(Wearde);
            }
            return lingtemaat;
        }
        int Bestân = Doel[기술], Grutte = 주기억파일체계.크기들[Bestân];
        int plak = (열기설정[기술] & 이어쓰기) != 0 ? Grutte : 파일위치[기술];
        if (plak >= 주기억파일체계.최대크기) return -27;
        if (lingtemaat > 주기억파일체계.최대크기 - plak) lingtemaat = 주기억파일체계.최대크기 - plak;
        int 목적주소 = Apparaat.파일기억() + Bestân * 주기억파일체계.최대크기;
        for (int 번호 = Grutte; 번호 < plak; 번호++) Apparaat.기억쓰기(목적주소 + 번호, 0);
        for (int 번호 = 0; 번호 < lingtemaat; 번호++) Apparaat.기억쓰기(목적주소 + plak + 번호, Apparaat.기억읽기(자료주소 + 번호));
        파일위치[기술] = plak + lingtemaat;
        if (plak + lingtemaat > Grutte) 주기억파일체계.크기들[Bestân] = plak + lingtemaat;
        return lingtemaat;
    }
    static int 파일위치옮기기(int 서술자, int 변위, int 기준) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2) return -29;
        if (기준 < 0 || 기준 > 2) return -22;
        int 바탕 = 기준 == 0 ? 0 : (기준 == 1 ? 파일위치[기술] : 주기억파일체계.크기들[Doel[기술]]);
        if (변위 > 0 && 바탕 > 2147483647 - 변위) return -75;
        if (변위 < 0 && 변위 < -바탕) return -22;
        파일위치[기술] = 바탕 + 변위;
        return 파일위치[기술];
    }
    static int 서술자복제(int 서술자, int 새서술자, boolean 지정, int Ynstellings) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (새서술자 < 0 || 새서술자 >= 서술자한도) return 지정 ? -9 : -22;
        if (지정 && 서술자 == 새서술자) return 새서술자;
        if (지정) { if (열린기술[새서술자] != 0) 파일닫기(새서술자); }
        else { 새서술자 = 빈서술자(새서술자); if (새서술자 < 0) return 새서술자; }
        열린기술[새서술자] = 기술 + 1; 서술자설정[새서술자] = Ynstellings; 참조수[기술]++;
        return 새서술자;
    }
    static int 파일이름지우기(int 이름주소) {
        int lingtemaat = 경로읽기(이름주소);
        if (lingtemaat < 0) return lingtemaat;
        int Bestân = 주기억파일체계.찾기(경로이름, lingtemaat);
        if (Bestân < 0) return Bestân;
        주기억파일체계.이름들[Bestân * 64] = 0;
        return 0;
    }
    static int 파일길이정하기(int 서술자, int lingtemaat) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (종류[기술] != 2 || (열기설정[기술] & 3) == 0 || lingtemaat < 0) return -22;
        if (lingtemaat > 주기억파일체계.최대크기) return -27;
        int Bestân = Doel[기술], Adres = Apparaat.파일기억() + Bestân * 주기억파일체계.최대크기;
        for (int 번호 = 주기억파일체계.크기들[Bestân]; 번호 < lingtemaat; 번호++) Apparaat.기억쓰기(Adres + 번호, 0);
        주기억파일체계.크기들[Bestân] = lingtemaat;
        return 0;
    }
    static int 파일상태읽기(int 서술자, int Adres) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (!실행관리.범위(Adres, 48)) return -14;
        for (int 번호 = 0; 번호 < 12; 번호++) 실행관리.수쓰기(Adres + 번호 * 4, 0);
        int Bestân = Doel[기술], Grutte = 종류[기술] == 2 ? 주기억파일체계.크기들[Bestân] : 0;
        int 허가 = 종류[기술] == 2 ? 주기억파일체계.허가들[Bestân] : 438;
        실행관리.수쓰기(Adres, 1);
        실행관리.수쓰기(Adres + 4, 종류[기술] == 2 ? Bestân + 1 : 100 + 기술);
        실행관리.수쓰기(Adres + 8, (종류[기술] == 2 ? 32768 : (종류[기술] == 1 ? 8192 : 49152)) | 허가);
        실행관리.수쓰기(Adres + 12, 종류[기술] == 2 && 주기억파일체계.이름들[Bestân * 64] == 0 ? 0 : 1);
        실행관리.수쓰기(Adres + 28, Grutte); 실행관리.수쓰기(Adres + 32, 512);
        실행관리.수쓰기(Adres + 36, (Grutte + 511) / 512);
        return 0;
    }
    static int 서술자제어(int 서술자, int Kommando, int Wearde) {
        int 기술 = 기술찾기(서술자);
        if (기술 < 0) return -9;
        if (Kommando == 0 || Kommando == 1030) return 서술자복제(서술자, Wearde, false, Kommando == 1030 ? 1 : 0);
        if (Kommando == 1) return 서술자설정[서술자];
        if (Kommando == 2) { if ((Wearde & ~1) != 0) return -22; 서술자설정[서술자] = Wearde; return 0; }
        if (Kommando == 3) return 열기설정[기술];
        if (Kommando == 4) {
            if ((Wearde & ~(3 | 이어쓰기 | 기다리지않기)) != 0) return -95;
            열기설정[기술] = (열기설정[기술] & 3) | (Wearde & (이어쓰기 | 기다리지않기)); return 0;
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
    static int 주소32(int Adres) {
        return Apparaat.기억읽기(Adres) << 24 | Apparaat.기억읽기(Adres + 1) << 16
            | Apparaat.기억읽기(Adres + 2) << 8 | Apparaat.기억읽기(Adres + 3);
    }
    static int 주소검사(int Adres, int lingtemaat) {
        if (lingtemaat < 16) return -22;
        if (!실행관리.범위(Adres, 16)) return -14;
        return 실행관리.짧은수(Adres) == 2 ? 0 : -97;
    }
    static int 통신주소묶기(int 서술자, int Adres, int lingtemaat) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        int ôfrin = 주소검사(Adres, lingtemaat);
        if (ôfrin < 0) return ôfrin;
        if (통신손잡이[기술] != 0) return -22;
        int 망주소 = 주소32(Adres + 4);
        if (망주소 != 0 && 망주소 != 통신망.내주소) return -99;
        int Poartenûmer = Apparaat.기억읽기(Adres + 2) << 8 | Apparaat.기억읽기(Adres + 3);
        ôfrin = 통신망.Iepenje(Poartenûmer);
        if (ôfrin < 0) return ôfrin;
        통신손잡이[기술] = ôfrin; Doel[기술] = 망주소;
        return 0;
    }
    static int 자동묶기(int 기술) {
        if (통신손잡이[기술] != 0) return 0;
        int ôfrin = 통신망.Iepenje(0);
        if (ôfrin < 0) return ôfrin;
        통신손잡이[기술] = ôfrin;
        return 0;
    }
    // sendto/recvfrom의 마지막 두 인자는 8바이트 요청 구조체로 전달한다.
    static int 자료전문보내기(int 서술자, int 자료주소, int lingtemaat, int Ynstellings, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (Ynstellings != 0) return -95;
        if (lingtemaat < 0 || lingtemaat > 1024) return -90;
        if (lingtemaat != 0 && !실행관리.범위(자료주소, lingtemaat)) return -14;
        if (!실행관리.범위(요청주소, 8)) return -14;
        int Adres = 실행관리.nûmer(요청주소);
        int ôfrin = 주소검사(Adres, 실행관리.nûmer(요청주소 + 4));
        if (ôfrin < 0) return ôfrin;
        int Poartenûmer = Apparaat.기억읽기(Adres + 2) << 8 | Apparaat.기억읽기(Adres + 3);
        if (Poartenûmer == 0) return -22;
        ôfrin = 자동묶기(기술);
        if (ôfrin < 0) return ôfrin;
        for (int 번호 = 0; 번호 < lingtemaat; 번호++) 전송자료[번호] = Apparaat.기억읽기(자료주소 + 번호);
        return 통신망.Ferstjoere(통신손잡이[기술], 주소32(Adres + 4), Poartenûmer, 전송자료, lingtemaat);
    }
    static void 주소쓰기(int Adres, int lingtemaat, int 망주소, int Poartenûmer) {
        for (int 번호 = 0; 번호 < lingtemaat && 번호 < 16; 번호++) {
            int Wearde = 0;
            if (번호 == 0) Wearde = 2;
            if (번호 == 2) Wearde = Poartenûmer >>> 8;
            if (번호 == 3) Wearde = Poartenûmer;
            if (번호 >= 4 && 번호 < 8) Wearde = 망주소 >>> (56 - 번호 * 8);
            Apparaat.기억쓰기(Adres + 번호, Wearde & 255);
        }
    }
    static int 자료전문받기(int 서술자, int 자료주소, int lingtemaat, int Ynstellings, int 요청주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if ((Ynstellings & ~64) != 0) return -95;
        if (lingtemaat < 0) return -22;
        if (lingtemaat != 0 && !실행관리.범위(자료주소, lingtemaat)) return -14;
        int Adres = 0, 주소길이주소 = 0, 주소길이 = 0;
        if (요청주소 != 0) {
            if (!실행관리.범위(요청주소, 8)) return -14;
            Adres = 실행관리.nûmer(요청주소); 주소길이주소 = 실행관리.nûmer(요청주소 + 4);
            if (Adres != 0) {
                if (!실행관리.범위(주소길이주소, 4)) return -14;
                주소길이 = 실행관리.nûmer(주소길이주소);
                if (주소길이 < 0) return -22;
                if (!실행관리.범위(Adres, 주소길이 < 16 ? 주소길이 : 16)) return -14;
            }
        }
        int ôfrin = 자동묶기(기술);
        if (ôfrin < 0) return ôfrin;
        int Start = Apparaat.millisekonde();
        while (true) {
            ôfrin = 통신망.받기(통신손잡이[기술], 전송자료, 1024, 0);
            if (ôfrin != -11) break;
            if ((Ynstellings & 64) != 0 || (열기설정[기술] & 기다리지않기) != 0) return -11;
            if (수신대기밀리초[기술] > 0 && Apparaat.millisekonde() - Start >= 수신대기밀리초[기술]) return -11;
            if (Apparaat.사용자남은밀리초() <= 10) return -11;
            Apparaat.잠시양보();
        }
        if (ôfrin < 0) return ôfrin;
        if (ôfrin > lingtemaat) ôfrin = lingtemaat;
        for (int 번호 = 0; 번호 < ôfrin; 번호++) Apparaat.기억쓰기(자료주소 + 번호, 전송자료[번호]);
        if (Adres != 0) {
            주소쓰기(Adres, 주소길이, 통신망.상대주소(통신손잡이[기술]), 통신망.상대접속번호(통신손잡이[기술]));
            실행관리.수쓰기(주소길이주소, 16);
        }
        return ôfrin;
    }
    static int 통신주소읽기(int 서술자, int Adres, int 길이주소) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (!실행관리.범위(길이주소, 4)) return -14;
        int lingtemaat = 실행관리.nûmer(길이주소);
        if (lingtemaat < 0) return -22;
        if (!실행관리.범위(Adres, lingtemaat < 16 ? lingtemaat : 16)) return -14;
        int 칸 = 통신망.번호(통신손잡이[기술]);
        주소쓰기(Adres, lingtemaat, Doel[기술], 칸 < 0 ? 0 : 통신망.접속번호들[칸]);
        실행관리.수쓰기(길이주소, 16);
        return 0;
    }
    static int 수신대기정하기(int 서술자, int millisekonde) {
        int 기술 = 종단점기술(서술자);
        if (기술 < 0) return 기술;
        if (millisekonde < 0 || millisekonde > 2000) return -22;
        수신대기밀리초[기술] = millisekonde;
        return 0;
    }
}
