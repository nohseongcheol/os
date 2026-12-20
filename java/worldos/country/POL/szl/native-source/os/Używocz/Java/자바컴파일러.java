// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] Kod_zdrzōdłowy = new int[16384], Wychōd = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Mjano_pliku = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, Położynie, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Feler;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, Głymbia, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void 실패(String prziczyna) {
        if (!Feler) {
            Używocz.쓰기("javac error: "); Używocz.쓰기(prziczyna);
            Używocz.쓰기(" at line ");
            int 줄 = 1, 끝 = Położynie < 토큰수 ? 토큰위치[Położynie] : 원문크기;
            for (int ličba = 0; ličba < 끝; ličba++) if (Kod_zdrzōdłowy[ličba] == 10) 줄++;
            자바도구.수쓰기(줄); Używocz.문자쓰기(10);
        }
        Feler = true;
    }
    static boolean Znak(int Werta) { return 문자이름규칙.첫글자(Werta); }
    static boolean 숫자(int Werta) { return Werta >= '0' && Werta <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int ličba = 0; ličba < 토큰길이[가]; ličba++) if (Kod_zdrzōdłowy[토큰위치[가] + ličba] != Kod_zdrzōdłowy[토큰위치[나] + ličba]) return false;
        return true;
    }
    static boolean suowo(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int ličba = 0; ličba < 말.length(); ličba++) if (Kod_zdrzōdłowy[토큰위치[토큰] + ličba] != 말.charAt(ličba)) return false;
        return true;
    }
    static int 종류() { return Położynie < 토큰수 ? 토큰종류[Położynie] : 0; }
    static boolean 받기(int Werta) { if (종류() != Werta) return false; Położynie++; return true; }
    static void 요구(int Werta) { if (!받기(Werta)) 실패("unexpected token"); }
    static boolean 말받기(String 말) { if (!suowo(Położynie, 말)) return false; Położynie++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) 실패(말); }
    static int 식별자() {
        int Wynik = Położynie;
        if (종류() != 256) 실패("identifier required"); else Położynie++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int 시작 = 0;
        for (int ličba = 0; ličba <= 예약어.length(); ličba++) {
            if (ličba == 예약어.length() || 예약어.charAt(ličba) == ' ') {
                boolean 같음 = ličba - 시작 == 토큰길이[Wynik];
                for (int 칸 = 시작; 같음 && 칸 < ličba; 칸++) if (예약어.charAt(칸) != Kod_zdrzōdłowy[토큰위치[Wynik] + 칸 - 시작]) 같음 = false;
                if (같음) 실패("reserved word cannot be an identifier");
                시작 = ličba + 1;
            }
        }
        return Wynik;
    }
    static void 자르기() {
        int ličba = 0;
        while (ličba < 원문크기 && !Feler) {
            int Werta = Kod_zdrzōdłowy[ličba], 시작 = ličba, 종류 = Werta;
            if (Werta == 32 || Werta == 9 || Werta == 10 || Werta == 13) { ličba++; continue; }
            if (Werta == '/' && ličba + 1 < 원문크기 && Kod_zdrzōdłowy[ličba + 1] == '/') {
                while (ličba < 원문크기 && Kod_zdrzōdłowy[ličba] != 10) ličba++;
                continue;
            }
            if (Werta == '/' && ličba + 1 < 원문크기 && Kod_zdrzōdłowy[ličba + 1] == '*') {
                ličba += 2;
                while (ličba + 1 < 원문크기 && !(Kod_zdrzōdłowy[ličba] == '*' && Kod_zdrzōdłowy[ličba + 1] == '/')) ličba++;
                if (ličba + 1 >= 원문크기) { 실패("unterminated comment"); break; }
                ličba += 2; continue;
            }
            if (Znak(Werta)) { 종류 = 256; while (ličba < 원문크기 && 문자이름규칙.이어진글자(Kod_zdrzōdłowy[ličba])) ličba++; }
            else if (숫자(Werta)) { 종류 = 257; while (ličba < 원문크기 && 숫자(Kod_zdrzōdłowy[ličba])) ličba++; }
            else if (Werta == '"' || Werta == '\'') {
                종류 = Werta == '"' ? 258 : 259; ličba++;
                while (ličba < 원문크기 && Kod_zdrzōdłowy[ličba] != Werta && Kod_zdrzōdłowy[ličba] != 10 && Kod_zdrzōdłowy[ličba] != 13) {
                    if (Kod_zdrzōdłowy[ličba] == '\\') ličba++;
                    ličba++;
                }
                if (ličba >= 원문크기 || Kod_zdrzōdłowy[ličba] != Werta) { 실패("unterminated literal"); break; }
                ličba++;
            } else {
                ličba++;
                if (ličba < 원문크기) {
                    int 다음 = Kod_zdrzōdłowy[ličba];
                    if (Werta == '=' && 다음 == '=') 종류 = 300;
                    if (Werta == '!' && 다음 == '=') 종류 = 301;
                    if (Werta == '<' && 다음 == '=') 종류 = 302;
                    if (Werta == '>' && 다음 == '=') 종류 = 303;
                    if (Werta == '&' && 다음 == '&') 종류 = 304;
                    if (Werta == '|' && 다음 == '|') 종류 = 305;
                    if (Werta == '+' && 다음 == '+') 종류 = 306;
                    if (Werta == '-' && 다음 == '-') 종류 = 307;
                    if (Werta == '+' && 다음 == '=') 종류 = 308;
                    if (Werta == '-' && 다음 == '=') 종류 = 309;
                    if (Werta == '*' && 다음 == '=') 종류 = 310;
                    if (Werta == '/' && 다음 == '=') 종류 = 311;
                    if (Werta == '%' && 다음 == '=') 종류 = 312;
                    if (종류 >= 300) ličba++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { 실패("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = 시작; 토큰길이[토큰수++] = ličba - 시작;
        }
    }
    static void 상바(int Werta) {
        if (상수크기 == 상수.length) { 실패("constant pool too large"); return; }
        상수[상수크기++] = Werta & 255;
    }
    static void 상짧(int Werta) { 상바(Werta >> 8); 상바(Werta); }
    static int 상등록(int 시작) {
        for (int ličba = 1; ličba < 상수수; ličba++) {
            int 앞 = 상수위치[ličba], dugość = (ličba + 1 < 상수수 ? 상수위치[ličba + 1] : 시작) - 앞;
            if (dugość != 상수크기 - 시작) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < dugość; 칸++) if (상수[앞 + 칸] != 상수[시작 + 칸]) 같음 = false;
            if (같음) { 상수크기 = 시작; return ličba; }
        }
        if (상수수 == 상수위치.length) { 실패("too many constants"); return 0; }
        상수위치[상수수] = 시작;
        return 상수수++;
    }
    static void 글추가(int Werta) {
        if (문자수 == 문자.length) { 실패("text too long"); return; }
        문자[문자수++] = Werta;
    }
    static void 말추가(String 말) { for (int ličba = 0; ličba < 말.length(); ličba++) 글추가(말.charAt(ličba)); }
    static int 문자상수() {
        int 시작 = 상수크기; 상바(1); 상짧(0);
        for (int ličba = 0; ličba < 문자수; ličba++) {
            int Werta = 문자[ličba];
            if (Werta > 0 && Werta < 128) 상바(Werta);
            else if (Werta < 2048) { 상바(192 | Werta >> 6); 상바(128 | Werta & 63); }
            else { 상바(224 | Werta >> 12); 상바(128 | Werta >> 6 & 63); 상바(128 | Werta & 63); }
        }
        if (Feler) return 0;
        int dugość = 상수크기 - 시작 - 3;
        상수[시작 + 1] = dugość >> 8; 상수[시작 + 2] = dugość & 255;
        return 상등록(시작);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int ličba = 0; ličba < 토큰길이[토큰]; ličba++) 글추가(Kod_zdrzōdłowy[토큰위치[토큰] + ličba]);
        return 문자상수();
    }
    static int Referyncyjo(int 종류, int 가, int 나) {
        int 시작 = 상수크기; 상바(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(시작);
    }
    static int 외부참조(int 종류, String 소유, String miano, String 서술) {
        int 주인 = Referyncyjo(7, 말상수(소유), 0);
        int 이름수 = 말상수(miano), 형식수 = 말상수(서술);
        return Referyncyjo(종류, 주인, Referyncyjo(12, 이름수, 형식수));
    }
    static void 내보내기(int Werta) {
        if (코드크기 == 코드.length) { 실패("bytecode too large"); return; }
        코드[코드크기++] = Werta & 255;
    }
    static void 명령(int Werta, int 인수) { 내보내기(Werta); 내보내기(인수 >> 8); 내보내기(인수); }
    static void 수상수(int Werta) {
        if (Werta >= -1 && Werta <= 5) { 내보내기(Werta + 3); return; }
        int 시작 = 상수크기; 상바(3); 상짧(Werta >>> 16); 상짧(Werta);
        명령(19, 상등록(시작));
    }
    static int 분기(int 명령) { int Wynik = 코드크기; 명령(명령, 0); return Wynik; }
    static void 잇기(int 분기, int 목표) {
        if (Feler) return;
        int Ôdległość = 목표 - 분기;
        if (Ôdległość < -32768 || Ôdległość > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { 실패("invalid branch"); return; }
        코드[분기 + 1] = Ôdległość >> 8 & 255; 코드[분기 + 2] = Ôdległość & 255;
    }
    static void 비교값(int 명령) {
        int Prowda = 분기(명령); 내보내기(3); int 끝 = 분기(167);
        잇기(Prowda, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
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
    // 제한형 컴파일러의 throws 선언. 예외 처리 본문은 host javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        실패("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (suowo(Położynie, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) 실패("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = Referyncyjo(7, 토큰상수(클래스토큰), 0);
        부모상수 = Referyncyjo(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Feler && 종류() != '}') {
            if (함수수 == 32) { 실패("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int Funkcyjo = 함수수++;
            함수권한[Funkcyjo] = 접근 | 8;
            함수반환[Funkcyjo] = 형식(); 함수이름[Funkcyjo] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < Funkcyjo; 앞++) if (이름같음(함수이름[앞], 함수이름[Funkcyjo])) 실패("duplicate method (overloading unsupported)");
            while (!Feler && 종류() != ')') {
                int ličba = 함수인수수[Funkcyjo];
                if (ličba == 16) { 실패("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) 실패("void parameter");
                함수인수형[Funkcyjo * 16 + ličba] = 형; 함수인수이름[Funkcyjo * 16 + ličba] = 식별자();
                함수인수수[Funkcyjo]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Feler && 받기(','));
            }
            함수본문[Funkcyjo] = Położynie; 요구('{');
            int 중첩 = 1;
            while (Położynie < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                Położynie++;
            }
            if (중첩 != 0) 실패("unclosed method body");
            함수끝[Funkcyjo] = Położynie;
            함수명상수[Funkcyjo] = 토큰상수(함수이름[Funkcyjo]);
            문자수 = 0; 글추가('(');
            for (int ličba = 0; ličba < 함수인수수[Funkcyjo]; ličba++) 형식추가(함수인수형[Funkcyjo * 16 + ličba]);
            글추가(')'); 형식추가(함수반환[Funkcyjo]); 함수서술[Funkcyjo] = 문자상수();
        }
        요구('}'); if (Położynie != 토큰수) 실패("extra input after class");
    }
    static int 지역찾기(int miano) {
        for (int ličba = 지역수 - 1; ličba >= 0; ličba--) if (지역깊이[ličba] >= 0 && 이름같음(지역이름[ličba], miano)) return ličba;
        실패("unknown variable"); return 0;
    }
    static int 지역추가(int miano, int 형) {
        for (int ličba = 0; ličba < 지역수; ličba++) if (지역깊이[ličba] >= 0 && 이름같음(지역이름[ličba], miano)) 실패("duplicate local variable");
        if (지역수 == 128) { 실패("too many locals"); return 0; }
        지역이름[지역수] = miano; 지역형[지역수] = 형; 지역깊이[지역수] = Głymbia;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int ličba) { 내보내기(지역형[ličba] <= 2 || 지역형[ličba] == 5 ? 21 : 25); 내보내기(ličba); }
    static void 지역쓰기(int ličba) { 내보내기(지역형[ličba] <= 2 || 지역형[ličba] == 5 ? 54 : 58); 내보내기(ličba); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) 실패("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int 시작 = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (시작 < 끝 && !Feler) {
            int Werta = Kod_zdrzōdłowy[시작++];
            if (Werta == '\\') {
                if (시작 == 끝) { 실패("invalid escape"); break; }
                Werta = Kod_zdrzōdłowy[시작++];
                if (Werta == 'n') Werta = 10;
                else if (Werta == 'r') Werta = 13;
                else if (Werta == 't') Werta = 9;
                else if (Werta == 'b') Werta = 8;
                else if (Werta == 'f') Werta = 12;
                else if (Werta != '\\' && Werta != '"' && Werta != '\'') 실패("unsupported escape");
            }
            글추가(Werta);
        }
    }
    static int 정수읽기(int 토큰, boolean Ujymne) {
        if (토큰길이[토큰] > 1 && Kod_zdrzōdłowy[토큰위치[토큰]] == '0') 실패("octal literals unsupported");
        int Werta = 0;
        for (int ličba = 0; ličba < 토큰길이[토큰]; ličba++) {
            int 숫 = Kod_zdrzōdłowy[토큰위치[토큰] + ličba] - '0';
            if (Werta < -214748364 || Werta == -214748364 && 숫 > (Ujymne ? 8 : 7)) 실패("integer literal out of range");
            Werta = Werta * 10 - 숫;
        }
        return Ujymne ? Werta : -Werta;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { 실패("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            명령(187, Referyncyjo(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) 실패("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            명령(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(정수읽기(Położynie++, false)); return 1; }
        if (종류() == 258) { 문자읽기(Położynie++); 명령(19, Referyncyjo(8, 문자상수(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(Położynie++); if (문자수 != 1) 실패("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, Wynik = 0;
            if (말받기("Wychōd")) {
                소유 = "한국어/자체/Wychōd"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("쓰기")) { 메서드 = "쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else 실패("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("dugość")) { 메서드 = "dugość"; 서술 = "(Ljava/lang/String;)I"; Wynik = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; Wynik = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; Wynik = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; Wynik = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; Wynik = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; Wynik = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; Wynik = 3; }
                else 실패("unknown Korean text method");
            } else if (말받기("Zbiōr")) {
                소유 = "한국어/자체/Zbiōr"; 요구('.'); 가 = 3;
                if (말받기("읽기")) { 메서드 = "읽기"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; Wynik = 3; }
                else if (말받기("쓰기")) { 메서드 = "쓰기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else 실패("unknown Korean file method");
            } else if (말받기("화면")) {
                소유 = "한국어/자체/화면"; 요구('.');
                if (말받기("Szyrokość")) { 메서드 = "Szyrokość"; 서술 = "()I"; Wynik = 1; }
                else if (말받기("wysokość")) { 메서드 = "wysokość"; 서술 = "()I"; Wynik = 1; }
                else if (말받기("prostokůnt")) { 메서드 = "prostokůnt"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else 실패("unknown Korean framebuffer method");
            } else 실패("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); 명령(184, 외부참조(10, 소유, 메서드, 서술)); return Wynik;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            명령(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int miano = 식별자();
        if (받기('(')) {
            int Funkcyjo = -1;
            for (int ličba = 0; ličba < 함수수; ličba++) if (이름같음(miano, 함수이름[ličba])) Funkcyjo = ličba;
            if (Funkcyjo < 0) { 실패("unknown static method"); return 0; }
            int ličba = 0;
            while (!Feler && 종류() != ')') {
                if (ličba >= 함수인수수[Funkcyjo]) { 실패("too many arguments"); break; }
                형확인(식(), 함수인수형[Funkcyjo * 16 + ličba++]); if (!받기(',')) break;
            }
            요구(')'); if (ličba != 함수인수수[Funkcyjo]) 실패("argument count mismatch");
            명령(184, Referyncyjo(10, 클래스상수, Referyncyjo(12, 함수명상수[Funkcyjo], 함수서술[Funkcyjo])));
            return 함수반환[Funkcyjo];
        }
        int 지역 = 지역찾기(miano), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Feler) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); 명령(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); 명령(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); 명령(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { 실패("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); 명령(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { 실패("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (종류() == 257) 수상수(정수읽기(Położynie++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Feler && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int 부호 = 종류(); Położynie++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Feler && (종류() == '+' || 종류() == '-')) {
            int 부호 = 종류(); Położynie++; int 경계 = 코드크기, 뒤형 = 곱식();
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
        // 이미 계산한 Z_lewyj 값을 먼저 append하도록 Z_prawyj 코드 앞에 생성 코드를 삽입한다.
        // Z_prawyj 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        명령(187, Referyncyjo(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        명령(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); 명령(182, 붙임참조(앞형));
        if (Feler) return;
        int dugość = 코드크기 - 끝;
        for (int ličba = 0; ličba < dugość; ličba++) 삽입코드[ličba] = 코드[끝 + ličba];
        for (int ličba = 끝 - 1; ličba >= 경계; ličba--) 코드[ličba + dugość] = 코드[ličba];
        for (int ličba = 0; ličba < dugość; ličba++) 코드[경계 + ličba] = 삽입코드[ličba];
        명령(182, 붙임참조(뒤형)); 명령(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Feler && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int 부호 = 종류(); Położynie++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Feler && (종류() == 300 || 종류() == 301)) {
            int 부호 = 종류(); Położynie++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) 실패("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Feler && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Feler && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (suowo(Położynie, "int") || suowo(Położynie, "boolean") || suowo(Położynie, "String") || suowo(Położynie, "char")
            || suowo(Położynie, "FileInputStream") || suowo(Położynie, "FileOutputStream")) {
            if (!선언허용) 실패("declaration not allowed here");
            int 형 = 형식(), miano = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(miano, 형)); return;
        }
        int miano = 식별자(), 지역 = 지역찾기(miano);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int 부호 = 종류(); Położynie++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); Położynie++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else 실패("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        명령(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = 종류() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) 실패("unsupported print argument");
        명령(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (Feler) return false;
        if (Głymbia > 32) { 실패("statement nesting too deep"); return false; }
        if (받기('{')) {
            Głymbia++; boolean 반환 = false;
            while (!Feler && 종류() != '}') { if (반환) 실패("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int ličba = 0; ličba < 지역수; ličba++) if (지역깊이[ličba] == Głymbia) 지역깊이[ličba] = -1;
            Głymbia--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int Fałsz = 분기(153);
            Głymbia++; boolean 가 = 제어문(); Głymbia--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(Fałsz, 코드크기); Głymbia++; boolean 나 = 제어문(); Głymbia--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(Fałsz, 코드크기); return false;
        }
        if (말받기("while")) {
            int 시작 = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            Głymbia++; 제어문(); Głymbia--; 잇기(분기(167), 시작); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            Głymbia++; 요구('('); if (종류() != ';') 대입(true); 요구(';');
            int Warōnek = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (종류() != ')') 대입(false); 요구(')'); 잇기(분기(167), Warōnek); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int ličba = 0; ličba < 지역수; ličba++) if (지역깊이[ličba] == Głymbia) 지역깊이[ličba] = -1;
            Głymbia--; return false;
        }
        if (suowo(Położynie, "System")) { 화면출력(); return false; }
        if (종류() == 256 && Położynie + 1 < 토큰수 && (토큰종류[Położynie + 1] == '(' || 토큰종류[Położynie + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (suowo(Położynie, "int") || suowo(Położynie, "boolean") || suowo(Położynie, "char") || suowo(Położynie, "String")
            || suowo(Położynie, "FileInputStream") || suowo(Położynie, "FileOutputStream")) 실패("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Werta) { if (출력크기 == Wychōd.length) 실패("class file too large"); else Wychōd[출력크기++] = Werta & 255; }
    static void 출짧(int Werta) { 출바(Werta >> 8); 출바(Werta); }
    static void 출정(int Werta) { 출짧(Werta >>> 16); 출짧(Werta); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int ličba = 0; ličba < 상수크기; ličba++) 출바(상수[ličba]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int ličba = 0; ličba < 함수수; ličba++) {
            출짧(함수권한[ličba]); 출짧(함수명상수[ličba]); 출짧(함수서술[ličba]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[ličba]); 출짧(128); 출짧(함수지역[ličba]); 출정(함수길이[ličba]);
            for (int 칸 = 0; 칸 < 함수길이[ličba]; 칸++) 출바(코드[함수코드[ličba] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int 시작() {
        if (Używocz.인수개수() == 1 && 자바도구.같음(Używocz.인수(0), "-version")) {
            Używocz.쓰기("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (Używocz.인수개수() != 1) { Używocz.쓰기("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.miano(Mjano_pliku, Używocz.인수(0));
        if (이름크기 < 6 || 이름크기 > 62 || Mjano_pliku[이름크기 - 5] != '.' || Mjano_pliku[이름크기 - 4] != 'j'
            || Mjano_pliku[이름크기 - 3] != 'a' || Mjano_pliku[이름크기 - 2] != 'v' || Mjano_pliku[이름크기 - 1] != 'a') {
            Używocz.쓰기("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = Używocz.파일읽기(Mjano_pliku, Kod_zdrzōdłowy);
        if (원문크기 < 0) { Używocz.쓰기("javac: cannot read source: "); 자바도구.수쓰기(원문크기); Używocz.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(Kod_zdrzōdłowy, 원문크기);
        if (원문크기 < 0) { Używocz.쓰기("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Feler) 선언읽기();
        if (!Feler) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) 실패("class name must match file name");
            for (int ličba = 0; ličba < 이름크기 - 5; ličba++) if (Kod_zdrzōdłowy[토큰위치[클래스토큰] + ličba] != Mjano_pliku[ličba]) 실패("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Feler; 현재함수++) {
            Położynie = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; Głymbia = 0;
            for (int ličba = 0; ličba < 함수인수수[현재함수]; ličba++) 지역추가(함수인수이름[현재함수 * 16 + ličba], 함수인수형[현재함수 * 16 + ličba]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) 실패("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean Cołkowito_nůmera = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(Cołkowito_nůmera ? 3 : 1); 내보내기(Cołkowito_nůmera ? 172 : 176); }
            if (Położynie != 함수끝[현재함수]) 실패("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Feler) return 1;
        클래스쓰기(); if (Feler) return 1;
        Mjano_pliku[이름크기 - 4] = 'c'; Mjano_pliku[이름크기 - 3] = 'l'; Mjano_pliku[이름크기 - 2] = 'a';
        Mjano_pliku[이름크기 - 1] = 's'; Mjano_pliku[이름크기] = 's'; Mjano_pliku[이름크기 + 1] = 0;
        int Wynik = Używocz.파일쓰기(Mjano_pliku, Wychōd, 출력크기);
        if (Wynik < 0) { Używocz.쓰기("javac: cannot save class: "); 자바도구.수쓰기(Wynik); Używocz.문자쓰기(10); return 1; }
        Używocz.쓰기("Compiled: "); for (int ličba = 0; Mjano_pliku[ličba] != 0; ličba++) Używocz.문자쓰기(Mjano_pliku[ličba]);
        Używocz.쓰기(" (JVM class version 49)\n"); return 0;
    }
}
