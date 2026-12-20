// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] Tarzh = new int[16384], Ec_hankad = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Anv_ar_restr = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, Lec_hiadur, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Fazi;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, Donder, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void 실패(String Abeg) {
        if (!Fazi) {
            Arveriad.Skrivañ("javac error: "); Arveriad.Skrivañ(Abeg);
            Arveriad.Skrivañ(" at line ");
            int 줄 = 1, 끝 = Lec_hiadur < 토큰수 ? 토큰위치[Lec_hiadur] : 원문크기;
            for (int niver = 0; niver < 끝; niver++) if (Tarzh[niver] == 10) 줄++;
            자바도구.수쓰기(줄); Arveriad.문자쓰기(10);
        }
        Fazi = true;
    }
    static boolean Arouezennoù(int Talvoud) { return 문자이름규칙.첫글자(Talvoud); }
    static boolean 숫자(int Talvoud) { return Talvoud >= '0' && Talvoud <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int niver = 0; niver < 토큰길이[가]; niver++) if (Tarzh[토큰위치[가] + niver] != Tarzh[토큰위치[나] + niver]) return false;
        return true;
    }
    static boolean ger(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int niver = 0; niver < 말.length(); niver++) if (Tarzh[토큰위치[토큰] + niver] != 말.charAt(niver)) return false;
        return true;
    }
    static int 종류() { return Lec_hiadur < 토큰수 ? 토큰종류[Lec_hiadur] : 0; }
    static boolean 받기(int Talvoud) { if (종류() != Talvoud) return false; Lec_hiadur++; return true; }
    static void 요구(int Talvoud) { if (!받기(Talvoud)) 실패("unexpected token"); }
    static boolean 말받기(String 말) { if (!ger(Lec_hiadur, 말)) return false; Lec_hiadur++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) 실패(말); }
    static int 식별자() {
        int disoc_h = Lec_hiadur;
        if (종류() != 256) 실패("identifier required"); else Lec_hiadur++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Seveniñ_2 = 0;
        for (int niver = 0; niver <= 예약어.length(); niver++) {
            if (niver == 예약어.length() || 예약어.charAt(niver) == ' ') {
                boolean 같음 = niver - Seveniñ_2 == 토큰길이[disoc_h];
                for (int 칸 = Seveniñ_2; 같음 && 칸 < niver; 칸++) if (예약어.charAt(칸) != Tarzh[토큰위치[disoc_h] + 칸 - Seveniñ_2]) 같음 = false;
                if (같음) 실패("reserved word cannot be an identifier");
                Seveniñ_2 = niver + 1;
            }
        }
        return disoc_h;
    }
    static void 자르기() {
        int niver = 0;
        while (niver < 원문크기 && !Fazi) {
            int Talvoud = Tarzh[niver], Seveniñ_2 = niver, 종류 = Talvoud;
            if (Talvoud == 32 || Talvoud == 9 || Talvoud == 10 || Talvoud == 13) { niver++; continue; }
            if (Talvoud == '/' && niver + 1 < 원문크기 && Tarzh[niver + 1] == '/') {
                while (niver < 원문크기 && Tarzh[niver] != 10) niver++;
                continue;
            }
            if (Talvoud == '/' && niver + 1 < 원문크기 && Tarzh[niver + 1] == '*') {
                niver += 2;
                while (niver + 1 < 원문크기 && !(Tarzh[niver] == '*' && Tarzh[niver + 1] == '/')) niver++;
                if (niver + 1 >= 원문크기) { 실패("unterminated comment"); break; }
                niver += 2; continue;
            }
            if (Arouezennoù(Talvoud)) { 종류 = 256; while (niver < 원문크기 && 문자이름규칙.이어진글자(Tarzh[niver])) niver++; }
            else if (숫자(Talvoud)) { 종류 = 257; while (niver < 원문크기 && 숫자(Tarzh[niver])) niver++; }
            else if (Talvoud == '"' || Talvoud == '\'') {
                종류 = Talvoud == '"' ? 258 : 259; niver++;
                while (niver < 원문크기 && Tarzh[niver] != Talvoud && Tarzh[niver] != 10 && Tarzh[niver] != 13) {
                    if (Tarzh[niver] == '\\') niver++;
                    niver++;
                }
                if (niver >= 원문크기 || Tarzh[niver] != Talvoud) { 실패("unterminated literal"); break; }
                niver++;
            } else {
                niver++;
                if (niver < 원문크기) {
                    int War_lerc_h = Tarzh[niver];
                    if (Talvoud == '=' && War_lerc_h == '=') 종류 = 300;
                    if (Talvoud == '!' && War_lerc_h == '=') 종류 = 301;
                    if (Talvoud == '<' && War_lerc_h == '=') 종류 = 302;
                    if (Talvoud == '>' && War_lerc_h == '=') 종류 = 303;
                    if (Talvoud == '&' && War_lerc_h == '&') 종류 = 304;
                    if (Talvoud == '|' && War_lerc_h == '|') 종류 = 305;
                    if (Talvoud == '+' && War_lerc_h == '+') 종류 = 306;
                    if (Talvoud == '-' && War_lerc_h == '-') 종류 = 307;
                    if (Talvoud == '+' && War_lerc_h == '=') 종류 = 308;
                    if (Talvoud == '-' && War_lerc_h == '=') 종류 = 309;
                    if (Talvoud == '*' && War_lerc_h == '=') 종류 = 310;
                    if (Talvoud == '/' && War_lerc_h == '=') 종류 = 311;
                    if (Talvoud == '%' && War_lerc_h == '=') 종류 = 312;
                    if (종류 >= 300) niver++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { 실패("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = Seveniñ_2; 토큰길이[토큰수++] = niver - Seveniñ_2;
        }
    }
    static void 상바(int Talvoud) {
        if (상수크기 == 상수.length) { 실패("constant pool too large"); return; }
        상수[상수크기++] = Talvoud & 255;
    }
    static void 상짧(int Talvoud) { 상바(Talvoud >> 8); 상바(Talvoud); }
    static int 상등록(int Seveniñ_2) {
        for (int niver = 1; niver < 상수수; niver++) {
            int 앞 = 상수위치[niver], hed = (niver + 1 < 상수수 ? 상수위치[niver + 1] : Seveniñ_2) - 앞;
            if (hed != 상수크기 - Seveniñ_2) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < hed; 칸++) if (상수[앞 + 칸] != 상수[Seveniñ_2 + 칸]) 같음 = false;
            if (같음) { 상수크기 = Seveniñ_2; return niver; }
        }
        if (상수수 == 상수위치.length) { 실패("too many constants"); return 0; }
        상수위치[상수수] = Seveniñ_2;
        return 상수수++;
    }
    static void 글추가(int Talvoud) {
        if (문자수 == 문자.length) { 실패("text too long"); return; }
        문자[문자수++] = Talvoud;
    }
    static void 말추가(String 말) { for (int niver = 0; niver < 말.length(); niver++) 글추가(말.charAt(niver)); }
    static int 문자상수() {
        int Seveniñ_2 = 상수크기; 상바(1); 상짧(0);
        for (int niver = 0; niver < 문자수; niver++) {
            int Talvoud = 문자[niver];
            if (Talvoud > 0 && Talvoud < 128) 상바(Talvoud);
            else if (Talvoud < 2048) { 상바(192 | Talvoud >> 6); 상바(128 | Talvoud & 63); }
            else { 상바(224 | Talvoud >> 12); 상바(128 | Talvoud >> 6 & 63); 상바(128 | Talvoud & 63); }
        }
        if (Fazi) return 0;
        int hed = 상수크기 - Seveniñ_2 - 3;
        상수[Seveniñ_2 + 1] = hed >> 8; 상수[Seveniñ_2 + 2] = hed & 255;
        return 상등록(Seveniñ_2);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int niver = 0; niver < 토큰길이[토큰]; niver++) 글추가(Tarzh[토큰위치[토큰] + niver]);
        return 문자상수();
    }
    static int Dave(int 종류, int 가, int 나) {
        int Seveniñ_2 = 상수크기; 상바(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(Seveniñ_2);
    }
    static int 외부참조(int 종류, String 소유, String Anv, String 서술) {
        int 주인 = Dave(7, 말상수(소유), 0);
        int 이름수 = 말상수(Anv), 형식수 = 말상수(서술);
        return Dave(종류, 주인, Dave(12, 이름수, 형식수));
    }
    static void 내보내기(int Talvoud) {
        if (코드크기 == 코드.length) { 실패("bytecode too large"); return; }
        코드[코드크기++] = Talvoud & 255;
    }
    static void Arc_had(int Talvoud, int Arventennoù) { 내보내기(Talvoud); 내보내기(Arventennoù >> 8); 내보내기(Arventennoù); }
    static void 수상수(int Talvoud) {
        if (Talvoud >= -1 && Talvoud <= 5) { 내보내기(Talvoud + 3); return; }
        int Seveniñ_2 = 상수크기; 상바(3); 상짧(Talvoud >>> 16); 상짧(Talvoud);
        Arc_had(19, 상등록(Seveniñ_2));
    }
    static int 분기(int Arc_had) { int disoc_h = 코드크기; Arc_had(Arc_had, 0); return disoc_h; }
    static void 잇기(int 분기, int 목표) {
        if (Fazi) return;
        int pellder = 목표 - 분기;
        if (pellder < -32768 || pellder > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { 실패("invalid branch"); return; }
        코드[분기 + 1] = pellder >> 8 & 255; 코드[분기 + 2] = pellder & 255;
    }
    static void 비교값(int Arc_had) {
        int Gwir = 분기(Arc_had); 내보내기(3); int 끝 = 분기(167);
        잇기(Gwir, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
    }
    static int 형식() {
        if (말받기("void")) return 0;
        if (말받기("int")) return 1;
        if (말받기("boolean")) return 2;
        if (말받기("char")) return 5;
        if (말받기("FileInputStream")) return 6;
        if (말받기("FileOutputStream")) return 7;
        if (말받기("String")) { if (받기('[')) { 요구(']'); return 4; } return 3; }
        실패("supported types: int, boolean, String, String[] and void"); return 0;
    }
    static void 형식추가(int 형) {
        if (형 == 0) 글추가('V');
        if (형 == 1) 글추가('I');
        if (형 == 2) 글추가('Z');
        if (형 == 3) 말추가("Ljava/lang/String;");
        if (형 == 4) 말추가("[Ljava/lang/String;");
        if (형 == 5) 글추가('C');
        if (형 == 6) 말추가("Ljava/io/FileInputStream;");
        if (형 == 7) 말추가("Ljava/io/FileOutputStream;");
    }
    // 제한형 컴파일러의 throws 선언. 예외 처리 본문은 Ostiz javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        실패("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (ger(Lec_hiadur, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) 실패("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = Dave(7, 토큰상수(클래스토큰), 0);
        부모상수 = Dave(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Fazi && 종류() != '}') {
            if (함수수 == 32) { 실패("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int Kevreizhenn = 함수수++;
            함수권한[Kevreizhenn] = 접근 | 8;
            함수반환[Kevreizhenn] = 형식(); 함수이름[Kevreizhenn] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < Kevreizhenn; 앞++) if (이름같음(함수이름[앞], 함수이름[Kevreizhenn])) 실패("duplicate method (overloading unsupported)");
            while (!Fazi && 종류() != ')') {
                int niver = 함수인수수[Kevreizhenn];
                if (niver == 16) { 실패("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) 실패("void parameter");
                함수인수형[Kevreizhenn * 16 + niver] = 형; 함수인수이름[Kevreizhenn * 16 + niver] = 식별자();
                함수인수수[Kevreizhenn]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Fazi && 받기(','));
            }
            함수본문[Kevreizhenn] = Lec_hiadur; 요구('{');
            int 중첩 = 1;
            while (Lec_hiadur < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                Lec_hiadur++;
            }
            if (중첩 != 0) 실패("unclosed method body");
            함수끝[Kevreizhenn] = Lec_hiadur;
            함수명상수[Kevreizhenn] = 토큰상수(함수이름[Kevreizhenn]);
            문자수 = 0; 글추가('(');
            for (int niver = 0; niver < 함수인수수[Kevreizhenn]; niver++) 형식추가(함수인수형[Kevreizhenn * 16 + niver]);
            글추가(')'); 형식추가(함수반환[Kevreizhenn]); 함수서술[Kevreizhenn] = 문자상수();
        }
        요구('}'); if (Lec_hiadur != 토큰수) 실패("extra input after class");
    }
    static int 지역찾기(int Anv) {
        for (int niver = 지역수 - 1; niver >= 0; niver--) if (지역깊이[niver] >= 0 && 이름같음(지역이름[niver], Anv)) return niver;
        실패("unknown variable"); return 0;
    }
    static int 지역추가(int Anv, int 형) {
        for (int niver = 0; niver < 지역수; niver++) if (지역깊이[niver] >= 0 && 이름같음(지역이름[niver], Anv)) 실패("duplicate local variable");
        if (지역수 == 128) { 실패("too many locals"); return 0; }
        지역이름[지역수] = Anv; 지역형[지역수] = 형; 지역깊이[지역수] = Donder;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int niver) { 내보내기(지역형[niver] <= 2 || 지역형[niver] == 5 ? 21 : 25); 내보내기(niver); }
    static void 지역쓰기(int niver) { 내보내기(지역형[niver] <= 2 || 지역형[niver] == 5 ? 54 : 58); 내보내기(niver); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) 실패("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Seveniñ_2 = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Seveniñ_2 < 끝 && !Fazi) {
            int Talvoud = Tarzh[Seveniñ_2++];
            if (Talvoud == '\\') {
                if (Seveniñ_2 == 끝) { 실패("invalid escape"); break; }
                Talvoud = Tarzh[Seveniñ_2++];
                if (Talvoud == 'n') Talvoud = 10;
                else if (Talvoud == 'r') Talvoud = 13;
                else if (Talvoud == 't') Talvoud = 9;
                else if (Talvoud == 'b') Talvoud = 8;
                else if (Talvoud == 'f') Talvoud = 12;
                else if (Talvoud != '\\' && Talvoud != '"' && Talvoud != '\'') 실패("unsupported escape");
            }
            글추가(Talvoud);
        }
    }
    static int 정수읽기(int 토큰, boolean Leiel) {
        if (토큰길이[토큰] > 1 && Tarzh[토큰위치[토큰]] == '0') 실패("octal literals unsupported");
        int Talvoud = 0;
        for (int niver = 0; niver < 토큰길이[토큰]; niver++) {
            int 숫 = Tarzh[토큰위치[토큰] + niver] - '0';
            if (Talvoud < -214748364 || Talvoud == -214748364 && 숫 > (Leiel ? 8 : 7)) 실패("integer literal out of range");
            Talvoud = Talvoud * 10 - 숫;
        }
        return Leiel ? Talvoud : -Talvoud;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { 실패("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Arc_had(187, Dave(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) 실패("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Arc_had(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(정수읽기(Lec_hiadur++, false)); return 1; }
        if (종류() == 258) { 문자읽기(Lec_hiadur++); Arc_had(19, Dave(8, 문자상수(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(Lec_hiadur++); if (문자수 != 1) 실패("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, disoc_h = 0;
            if (말받기("Ec_hankad")) {
                소유 = "한국어/자체/Ec_hankad"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Skrivañ")) { 메서드 = "Skrivañ"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else 실패("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("hed")) { 메서드 = "hed"; 서술 = "(Ljava/lang/String;)I"; disoc_h = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; disoc_h = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; disoc_h = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; disoc_h = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; disoc_h = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; disoc_h = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; disoc_h = 3; }
                else 실패("unknown Korean text method");
            } else if (말받기("Restr")) {
                소유 = "한국어/자체/Restr"; 요구('.'); 가 = 3;
                if (말받기("Lenn")) { 메서드 = "Lenn"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; disoc_h = 3; }
                else if (말받기("Skrivañ")) { 메서드 = "Skrivañ"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else 실패("unknown Korean file method");
            } else if (말받기("Skramm")) {
                소유 = "한국어/자체/Skramm"; 요구('.');
                if (말받기("led")) { 메서드 = "led"; 서술 = "()I"; disoc_h = 1; }
                else if (말받기("uhelded")) { 메서드 = "uhelded"; 서술 = "()I"; disoc_h = 1; }
                else if (말받기("skouergorneg")) { 메서드 = "skouergorneg"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("Dilemel")) { 메서드 = "Dilemel"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else 실패("unknown Korean framebuffer method");
            } else 실패("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Arc_had(184, 외부참조(10, 소유, 메서드, 서술)); return disoc_h;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Arc_had(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Anv = 식별자();
        if (받기('(')) {
            int Kevreizhenn = -1;
            for (int niver = 0; niver < 함수수; niver++) if (이름같음(Anv, 함수이름[niver])) Kevreizhenn = niver;
            if (Kevreizhenn < 0) { 실패("unknown static method"); return 0; }
            int niver = 0;
            while (!Fazi && 종류() != ')') {
                if (niver >= 함수인수수[Kevreizhenn]) { 실패("too many arguments"); break; }
                형확인(식(), 함수인수형[Kevreizhenn * 16 + niver++]); if (!받기(',')) break;
            }
            요구(')'); if (niver != 함수인수수[Kevreizhenn]) 실패("argument count mismatch");
            Arc_had(184, Dave(10, 클래스상수, Dave(12, 함수명상수[Kevreizhenn], 함수서술[Kevreizhenn])));
            return 함수반환[Kevreizhenn];
        }
        int 지역 = 지역찾기(Anv), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Fazi) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Arc_had(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Arc_had(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Arc_had(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { 실패("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Arc_had(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { 실패("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (종류() == 257) 수상수(정수읽기(Lec_hiadur++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Fazi && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int 부호 = 종류(); Lec_hiadur++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Fazi && (종류() == '+' || 종류() == '-')) {
            int 부호 = 종류(); Lec_hiadur++; int 경계 = 코드크기, 뒤형 = 곱식();
            if (부호 == '+' && (형 == 3 || 뒤형 == 3)) { 결합(경계, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(부호 == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) 실패("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int 경계, int 앞형, int 뒤형) {
        // 이미 계산한 Kleiz 값을 먼저 append하도록 Dehou 코드 앞에 생성 코드를 삽입한다.
        // Dehou 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Arc_had(187, Dave(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Arc_had(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Arc_had(182, 붙임참조(앞형));
        if (Fazi) return;
        int hed = 코드크기 - 끝;
        for (int niver = 0; niver < hed; niver++) 삽입코드[niver] = 코드[끝 + niver];
        for (int niver = 끝 - 1; niver >= 경계; niver--) 코드[niver + hed] = 코드[niver];
        for (int niver = 0; niver < hed; niver++) 코드[경계 + niver] = 삽입코드[niver];
        Arc_had(182, 붙임참조(뒤형)); Arc_had(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Fazi && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int 부호 = 종류(); Lec_hiadur++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Fazi && (종류() == 300 || 종류() == 301)) {
            int 부호 = 종류(); Lec_hiadur++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) 실패("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Fazi && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Fazi && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (ger(Lec_hiadur, "int") || ger(Lec_hiadur, "boolean") || ger(Lec_hiadur, "String") || ger(Lec_hiadur, "char")
            || ger(Lec_hiadur, "FileInputStream") || ger(Lec_hiadur, "FileOutputStream")) {
            if (!선언허용) 실패("declaration not allowed here");
            int 형 = 형식(), Anv = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Anv, 형)); return;
        }
        int Anv = 식별자(), 지역 = 지역찾기(Anv);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int 부호 = 종류(); Lec_hiadur++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); Lec_hiadur++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else 실패("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Arc_had(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = 종류() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) 실패("unsupported print argument");
        Arc_had(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (Fazi) return false;
        if (Donder > 32) { 실패("statement nesting too deep"); return false; }
        if (받기('{')) {
            Donder++; boolean 반환 = false;
            while (!Fazi && 종류() != '}') { if (반환) 실패("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int niver = 0; niver < 지역수; niver++) if (지역깊이[niver] == Donder) 지역깊이[niver] = -1;
            Donder--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int Diwir = 분기(153);
            Donder++; boolean 가 = 제어문(); Donder--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(Diwir, 코드크기); Donder++; boolean 나 = 제어문(); Donder--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(Diwir, 코드크기); return false;
        }
        if (말받기("while")) {
            int Seveniñ_2 = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            Donder++; 제어문(); Donder--; 잇기(분기(167), Seveniñ_2); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            Donder++; 요구('('); if (종류() != ';') 대입(true); 요구(';');
            int Diferadenn = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (종류() != ')') 대입(false); 요구(')'); 잇기(분기(167), Diferadenn); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int niver = 0; niver < 지역수; niver++) if (지역깊이[niver] == Donder) 지역깊이[niver] = -1;
            Donder--; return false;
        }
        if (ger(Lec_hiadur, "System")) { 화면출력(); return false; }
        if (종류() == 256 && Lec_hiadur + 1 < 토큰수 && (토큰종류[Lec_hiadur + 1] == '(' || 토큰종류[Lec_hiadur + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (ger(Lec_hiadur, "int") || ger(Lec_hiadur, "boolean") || ger(Lec_hiadur, "char") || ger(Lec_hiadur, "String")
            || ger(Lec_hiadur, "FileInputStream") || ger(Lec_hiadur, "FileOutputStream")) 실패("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Talvoud) { if (출력크기 == Ec_hankad.length) 실패("class file too large"); else Ec_hankad[출력크기++] = Talvoud & 255; }
    static void 출짧(int Talvoud) { 출바(Talvoud >> 8); 출바(Talvoud); }
    static void 출정(int Talvoud) { 출짧(Talvoud >>> 16); 출짧(Talvoud); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int niver = 0; niver < 상수크기; niver++) 출바(상수[niver]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int niver = 0; niver < 함수수; niver++) {
            출짧(함수권한[niver]); 출짧(함수명상수[niver]); 출짧(함수서술[niver]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[niver]); 출짧(128); 출짧(함수지역[niver]); 출정(함수길이[niver]);
            for (int 칸 = 0; 칸 < 함수길이[niver]; 칸++) 출바(코드[함수코드[niver] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Seveniñ_2() {
        if (Arveriad.인수개수() == 1 && 자바도구.같음(Arveriad.Arventennoù(0), "-version")) {
            Arveriad.Skrivañ("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (Arveriad.인수개수() != 1) { Arveriad.Skrivañ("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Anv(Anv_ar_restr, Arveriad.Arventennoù(0));
        if (이름크기 < 6 || 이름크기 > 62 || Anv_ar_restr[이름크기 - 5] != '.' || Anv_ar_restr[이름크기 - 4] != 'j'
            || Anv_ar_restr[이름크기 - 3] != 'a' || Anv_ar_restr[이름크기 - 2] != 'v' || Anv_ar_restr[이름크기 - 1] != 'a') {
            Arveriad.Skrivañ("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = Arveriad.파일읽기(Anv_ar_restr, Tarzh);
        if (원문크기 < 0) { Arveriad.Skrivañ("javac: cannot read source: "); 자바도구.수쓰기(원문크기); Arveriad.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(Tarzh, 원문크기);
        if (원문크기 < 0) { Arveriad.Skrivañ("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Fazi) 선언읽기();
        if (!Fazi) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) 실패("class name must match file name");
            for (int niver = 0; niver < 이름크기 - 5; niver++) if (Tarzh[토큰위치[클래스토큰] + niver] != Anv_ar_restr[niver]) 실패("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Fazi; 현재함수++) {
            Lec_hiadur = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; Donder = 0;
            for (int niver = 0; niver < 함수인수수[현재함수]; niver++) 지역추가(함수인수이름[현재함수 * 16 + niver], 함수인수형[현재함수 * 16 + niver]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) 실패("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean kevan_daveel = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(kevan_daveel ? 3 : 1); 내보내기(kevan_daveel ? 172 : 176); }
            if (Lec_hiadur != 함수끝[현재함수]) 실패("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Fazi) return 1;
        클래스쓰기(); if (Fazi) return 1;
        Anv_ar_restr[이름크기 - 4] = 'c'; Anv_ar_restr[이름크기 - 3] = 'l'; Anv_ar_restr[이름크기 - 2] = 'a';
        Anv_ar_restr[이름크기 - 1] = 's'; Anv_ar_restr[이름크기] = 's'; Anv_ar_restr[이름크기 + 1] = 0;
        int disoc_h = Arveriad.파일쓰기(Anv_ar_restr, Ec_hankad, 출력크기);
        if (disoc_h < 0) { Arveriad.Skrivañ("javac: cannot save class: "); 자바도구.수쓰기(disoc_h); Arveriad.문자쓰기(10); return 1; }
        Arveriad.Skrivañ("Compiled: "); for (int niver = 0; Anv_ar_restr[niver] != 0; niver++) Arveriad.문자쓰기(Anv_ar_restr[niver]);
        Arveriad.Skrivañ(" (JVM class version 49)\n"); return 0;
    }
}
