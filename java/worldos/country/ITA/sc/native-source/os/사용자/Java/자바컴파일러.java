// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] 원문 = new int[16384], 출력 = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Nùmene_file = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, logu, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Faddina;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, 깊이, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void 실패(String 이유) {
        if (!Faddina) {
            사용자.쓰기("javac error: "); 사용자.쓰기(이유);
            사용자.쓰기(" at line ");
            int 줄 = 1, 끝 = logu < 토큰수 ? 토큰위치[logu] : 원문크기;
            for (int numeru = 0; numeru < 끝; numeru++) if (원문[numeru] == 10) 줄++;
            자바도구.수쓰기(줄); 사용자.문자쓰기(10);
        }
        Faddina = true;
    }
    static boolean 글자(int Valore) { return 문자이름규칙.첫글자(Valore); }
    static boolean 숫자(int Valore) { return Valore >= '0' && Valore <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int numeru = 0; numeru < 토큰길이[가]; numeru++) if (원문[토큰위치[가] + numeru] != 원문[토큰위치[나] + numeru]) return false;
        return true;
    }
    static boolean paràula(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int numeru = 0; numeru < 말.length(); numeru++) if (원문[토큰위치[토큰] + numeru] != 말.charAt(numeru)) return false;
        return true;
    }
    static int 종류() { return logu < 토큰수 ? 토큰종류[logu] : 0; }
    static boolean 받기(int Valore) { if (종류() != Valore) return false; logu++; return true; }
    static void 요구(int Valore) { if (!받기(Valore)) 실패("unexpected token"); }
    static boolean 말받기(String 말) { if (!paràula(logu, 말)) return false; logu++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) 실패(말); }
    static int 식별자() {
        int efetu = logu;
        if (종류() != 256) 실패("identifier required"); else logu++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int 시작 = 0;
        for (int numeru = 0; numeru <= 예약어.length(); numeru++) {
            if (numeru == 예약어.length() || 예약어.charAt(numeru) == ' ') {
                boolean 같음 = numeru - 시작 == 토큰길이[efetu];
                for (int 칸 = 시작; 같음 && 칸 < numeru; 칸++) if (예약어.charAt(칸) != 원문[토큰위치[efetu] + 칸 - 시작]) 같음 = false;
                if (같음) 실패("reserved word cannot be an identifier");
                시작 = numeru + 1;
            }
        }
        return efetu;
    }
    static void 자르기() {
        int numeru = 0;
        while (numeru < 원문크기 && !Faddina) {
            int Valore = 원문[numeru], 시작 = numeru, 종류 = Valore;
            if (Valore == 32 || Valore == 9 || Valore == 10 || Valore == 13) { numeru++; continue; }
            if (Valore == '/' && numeru + 1 < 원문크기 && 원문[numeru + 1] == '/') {
                while (numeru < 원문크기 && 원문[numeru] != 10) numeru++;
                continue;
            }
            if (Valore == '/' && numeru + 1 < 원문크기 && 원문[numeru + 1] == '*') {
                numeru += 2;
                while (numeru + 1 < 원문크기 && !(원문[numeru] == '*' && 원문[numeru + 1] == '/')) numeru++;
                if (numeru + 1 >= 원문크기) { 실패("unterminated comment"); break; }
                numeru += 2; continue;
            }
            if (글자(Valore)) { 종류 = 256; while (numeru < 원문크기 && 문자이름규칙.이어진글자(원문[numeru])) numeru++; }
            else if (숫자(Valore)) { 종류 = 257; while (numeru < 원문크기 && 숫자(원문[numeru])) numeru++; }
            else if (Valore == '"' || Valore == '\'') {
                종류 = Valore == '"' ? 258 : 259; numeru++;
                while (numeru < 원문크기 && 원문[numeru] != Valore && 원문[numeru] != 10 && 원문[numeru] != 13) {
                    if (원문[numeru] == '\\') numeru++;
                    numeru++;
                }
                if (numeru >= 원문크기 || 원문[numeru] != Valore) { 실패("unterminated literal"); break; }
                numeru++;
            } else {
                numeru++;
                if (numeru < 원문크기) {
                    int Imbeniente = 원문[numeru];
                    if (Valore == '=' && Imbeniente == '=') 종류 = 300;
                    if (Valore == '!' && Imbeniente == '=') 종류 = 301;
                    if (Valore == '<' && Imbeniente == '=') 종류 = 302;
                    if (Valore == '>' && Imbeniente == '=') 종류 = 303;
                    if (Valore == '&' && Imbeniente == '&') 종류 = 304;
                    if (Valore == '|' && Imbeniente == '|') 종류 = 305;
                    if (Valore == '+' && Imbeniente == '+') 종류 = 306;
                    if (Valore == '-' && Imbeniente == '-') 종류 = 307;
                    if (Valore == '+' && Imbeniente == '=') 종류 = 308;
                    if (Valore == '-' && Imbeniente == '=') 종류 = 309;
                    if (Valore == '*' && Imbeniente == '=') 종류 = 310;
                    if (Valore == '/' && Imbeniente == '=') 종류 = 311;
                    if (Valore == '%' && Imbeniente == '=') 종류 = 312;
                    if (종류 >= 300) numeru++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { 실패("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = 시작; 토큰길이[토큰수++] = numeru - 시작;
        }
    }
    static void 상바(int Valore) {
        if (상수크기 == 상수.length) { 실패("constant pool too large"); return; }
        상수[상수크기++] = Valore & 255;
    }
    static void 상짧(int Valore) { 상바(Valore >> 8); 상바(Valore); }
    static int 상등록(int 시작) {
        for (int numeru = 1; numeru < 상수수; numeru++) {
            int 앞 = 상수위치[numeru], Longària = (numeru + 1 < 상수수 ? 상수위치[numeru + 1] : 시작) - 앞;
            if (Longària != 상수크기 - 시작) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < Longària; 칸++) if (상수[앞 + 칸] != 상수[시작 + 칸]) 같음 = false;
            if (같음) { 상수크기 = 시작; return numeru; }
        }
        if (상수수 == 상수위치.length) { 실패("too many constants"); return 0; }
        상수위치[상수수] = 시작;
        return 상수수++;
    }
    static void 글추가(int Valore) {
        if (문자수 == 문자.length) { 실패("text too long"); return; }
        문자[문자수++] = Valore;
    }
    static void 말추가(String 말) { for (int numeru = 0; numeru < 말.length(); numeru++) 글추가(말.charAt(numeru)); }
    static int 문자상수() {
        int 시작 = 상수크기; 상바(1); 상짧(0);
        for (int numeru = 0; numeru < 문자수; numeru++) {
            int Valore = 문자[numeru];
            if (Valore > 0 && Valore < 128) 상바(Valore);
            else if (Valore < 2048) { 상바(192 | Valore >> 6); 상바(128 | Valore & 63); }
            else { 상바(224 | Valore >> 12); 상바(128 | Valore >> 6 & 63); 상바(128 | Valore & 63); }
        }
        if (Faddina) return 0;
        int Longària = 상수크기 - 시작 - 3;
        상수[시작 + 1] = Longària >> 8; 상수[시작 + 2] = Longària & 255;
        return 상등록(시작);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int numeru = 0; numeru < 토큰길이[토큰]; numeru++) 글추가(원문[토큰위치[토큰] + numeru]);
        return 문자상수();
    }
    static int 참조(int 종류, int 가, int 나) {
        int 시작 = 상수크기; 상바(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(시작);
    }
    static int 외부참조(int 종류, String 소유, String Nùmene, String 서술) {
        int 주인 = 참조(7, 말상수(소유), 0);
        int 이름수 = 말상수(Nùmene), 형식수 = 말상수(서술);
        return 참조(종류, 주인, 참조(12, 이름수, 형식수));
    }
    static void 내보내기(int Valore) {
        if (코드크기 == 코드.length) { 실패("bytecode too large"); return; }
        코드[코드크기++] = Valore & 255;
    }
    static void 명령(int Valore, int 인수) { 내보내기(Valore); 내보내기(인수 >> 8); 내보내기(인수); }
    static void 수상수(int Valore) {
        if (Valore >= -1 && Valore <= 5) { 내보내기(Valore + 3); return; }
        int 시작 = 상수크기; 상바(3); 상짧(Valore >>> 16); 상짧(Valore);
        명령(19, 상등록(시작));
    }
    static int 분기(int 명령) { int efetu = 코드크기; 명령(명령, 0); return efetu; }
    static void 잇기(int 분기, int 목표) {
        if (Faddina) return;
        int distàntzia = 목표 - 분기;
        if (distàntzia < -32768 || distàntzia > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { 실패("invalid branch"); return; }
        코드[분기 + 1] = distàntzia >> 8 & 255; 코드[분기 + 2] = distàntzia & 255;
    }
    static void 비교값(int 명령) {
        int 참 = 분기(명령); 내보내기(3); int 끝 = 분기(167);
        잇기(참, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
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
    // 제한형 컴파일러의 throws 선언. 예외 처리 본문은 호스트 javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        실패("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (paràula(logu, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) 실패("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = 참조(7, 토큰상수(클래스토큰), 0);
        부모상수 = 참조(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Faddina && 종류() != '}') {
            if (함수수 == 32) { 실패("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int 함수 = 함수수++;
            함수권한[함수] = 접근 | 8;
            함수반환[함수] = 형식(); 함수이름[함수] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < 함수; 앞++) if (이름같음(함수이름[앞], 함수이름[함수])) 실패("duplicate method (overloading unsupported)");
            while (!Faddina && 종류() != ')') {
                int numeru = 함수인수수[함수];
                if (numeru == 16) { 실패("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) 실패("void parameter");
                함수인수형[함수 * 16 + numeru] = 형; 함수인수이름[함수 * 16 + numeru] = 식별자();
                함수인수수[함수]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Faddina && 받기(','));
            }
            함수본문[함수] = logu; 요구('{');
            int 중첩 = 1;
            while (logu < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                logu++;
            }
            if (중첩 != 0) 실패("unclosed method body");
            함수끝[함수] = logu;
            함수명상수[함수] = 토큰상수(함수이름[함수]);
            문자수 = 0; 글추가('(');
            for (int numeru = 0; numeru < 함수인수수[함수]; numeru++) 형식추가(함수인수형[함수 * 16 + numeru]);
            글추가(')'); 형식추가(함수반환[함수]); 함수서술[함수] = 문자상수();
        }
        요구('}'); if (logu != 토큰수) 실패("extra input after class");
    }
    static int 지역찾기(int Nùmene) {
        for (int numeru = 지역수 - 1; numeru >= 0; numeru--) if (지역깊이[numeru] >= 0 && 이름같음(지역이름[numeru], Nùmene)) return numeru;
        실패("unknown variable"); return 0;
    }
    static int 지역추가(int Nùmene, int 형) {
        for (int numeru = 0; numeru < 지역수; numeru++) if (지역깊이[numeru] >= 0 && 이름같음(지역이름[numeru], Nùmene)) 실패("duplicate local variable");
        if (지역수 == 128) { 실패("too many locals"); return 0; }
        지역이름[지역수] = Nùmene; 지역형[지역수] = 형; 지역깊이[지역수] = 깊이;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int numeru) { 내보내기(지역형[numeru] <= 2 || 지역형[numeru] == 5 ? 21 : 25); 내보내기(numeru); }
    static void 지역쓰기(int numeru) { 내보내기(지역형[numeru] <= 2 || 지역형[numeru] == 5 ? 54 : 58); 내보내기(numeru); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) 실패("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int 시작 = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (시작 < 끝 && !Faddina) {
            int Valore = 원문[시작++];
            if (Valore == '\\') {
                if (시작 == 끝) { 실패("invalid escape"); break; }
                Valore = 원문[시작++];
                if (Valore == 'n') Valore = 10;
                else if (Valore == 'r') Valore = 13;
                else if (Valore == 't') Valore = 9;
                else if (Valore == 'b') Valore = 8;
                else if (Valore == 'f') Valore = 12;
                else if (Valore != '\\' && Valore != '"' && Valore != '\'') 실패("unsupported escape");
            }
            글추가(Valore);
        }
    }
    static int 정수읽기(int 토큰, boolean 음수) {
        if (토큰길이[토큰] > 1 && 원문[토큰위치[토큰]] == '0') 실패("octal literals unsupported");
        int Valore = 0;
        for (int numeru = 0; numeru < 토큰길이[토큰]; numeru++) {
            int 숫 = 원문[토큰위치[토큰] + numeru] - '0';
            if (Valore < -214748364 || Valore == -214748364 && 숫 > (음수 ? 8 : 7)) 실패("integer literal out of range");
            Valore = Valore * 10 - 숫;
        }
        return 음수 ? Valore : -Valore;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { 실패("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            명령(187, 참조(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) 실패("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            명령(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(정수읽기(logu++, false)); return 1; }
        if (종류() == 258) { 문자읽기(logu++); 명령(19, 참조(8, 문자상수(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(logu++); if (문자수 != 1) 실패("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, efetu = 0;
            if (말받기("출력")) {
                소유 = "한국어/자체/출력"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("쓰기")) { 메서드 = "쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else 실패("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("Longària")) { 메서드 = "Longària"; 서술 = "(Ljava/lang/String;)I"; efetu = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; efetu = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; efetu = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; efetu = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; efetu = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; efetu = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; efetu = 3; }
                else 실패("unknown Korean text method");
            } else if (말받기("archìviu")) {
                소유 = "한국어/자체/archìviu"; 요구('.'); 가 = 3;
                if (말받기("읽기")) { 메서드 = "읽기"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; efetu = 3; }
                else if (말받기("쓰기")) { 메서드 = "쓰기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else 실패("unknown Korean file method");
            } else if (말받기("화면")) {
                소유 = "한국어/자체/화면"; 요구('.');
                if (말받기("너비")) { 메서드 = "너비"; 서술 = "()I"; efetu = 1; }
                else if (말받기("높이")) { 메서드 = "높이"; 서술 = "()I"; efetu = 1; }
                else if (말받기("retàngulu")) { 메서드 = "retàngulu"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else 실패("unknown Korean framebuffer method");
            } else 실패("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); 명령(184, 외부참조(10, 소유, 메서드, 서술)); return efetu;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            명령(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Nùmene = 식별자();
        if (받기('(')) {
            int 함수 = -1;
            for (int numeru = 0; numeru < 함수수; numeru++) if (이름같음(Nùmene, 함수이름[numeru])) 함수 = numeru;
            if (함수 < 0) { 실패("unknown static method"); return 0; }
            int numeru = 0;
            while (!Faddina && 종류() != ')') {
                if (numeru >= 함수인수수[함수]) { 실패("too many arguments"); break; }
                형확인(식(), 함수인수형[함수 * 16 + numeru++]); if (!받기(',')) break;
            }
            요구(')'); if (numeru != 함수인수수[함수]) 실패("argument count mismatch");
            명령(184, 참조(10, 클래스상수, 참조(12, 함수명상수[함수], 함수서술[함수])));
            return 함수반환[함수];
        }
        int 지역 = 지역찾기(Nùmene), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Faddina) {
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
            if (종류() == 257) 수상수(정수읽기(logu++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Faddina && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int 부호 = 종류(); logu++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Faddina && (종류() == '+' || 종류() == '-')) {
            int 부호 = 종류(); logu++; int 경계 = 코드크기, 뒤형 = 곱식();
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
        // 이미 계산한 왼쪽 값을 먼저 append하도록 오른쪽 코드 앞에 생성 코드를 삽입한다.
        // 오른쪽 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        명령(187, 참조(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        명령(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); 명령(182, 붙임참조(앞형));
        if (Faddina) return;
        int Longària = 코드크기 - 끝;
        for (int numeru = 0; numeru < Longària; numeru++) 삽입코드[numeru] = 코드[끝 + numeru];
        for (int numeru = 끝 - 1; numeru >= 경계; numeru--) 코드[numeru + Longària] = 코드[numeru];
        for (int numeru = 0; numeru < Longària; numeru++) 코드[경계 + numeru] = 삽입코드[numeru];
        명령(182, 붙임참조(뒤형)); 명령(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Faddina && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int 부호 = 종류(); logu++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Faddina && (종류() == 300 || 종류() == 301)) {
            int 부호 = 종류(); logu++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) 실패("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Faddina && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Faddina && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (paràula(logu, "int") || paràula(logu, "boolean") || paràula(logu, "String") || paràula(logu, "char")
            || paràula(logu, "FileInputStream") || paràula(logu, "FileOutputStream")) {
            if (!선언허용) 실패("declaration not allowed here");
            int 형 = 형식(), Nùmene = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Nùmene, 형)); return;
        }
        int Nùmene = 식별자(), 지역 = 지역찾기(Nùmene);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int 부호 = 종류(); logu++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); logu++;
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
        if (Faddina) return false;
        if (깊이 > 32) { 실패("statement nesting too deep"); return false; }
        if (받기('{')) {
            깊이++; boolean 반환 = false;
            while (!Faddina && 종류() != '}') { if (반환) 실패("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int numeru = 0; numeru < 지역수; numeru++) if (지역깊이[numeru] == 깊이) 지역깊이[numeru] = -1;
            깊이--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int 거짓 = 분기(153);
            깊이++; boolean 가 = 제어문(); 깊이--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(거짓, 코드크기); 깊이++; boolean 나 = 제어문(); 깊이--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(거짓, 코드크기); return false;
        }
        if (말받기("while")) {
            int 시작 = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            깊이++; 제어문(); 깊이--; 잇기(분기(167), 시작); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            깊이++; 요구('('); if (종류() != ';') 대입(true); 요구(';');
            int 조건 = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (종류() != ')') 대입(false); 요구(')'); 잇기(분기(167), 조건); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int numeru = 0; numeru < 지역수; numeru++) if (지역깊이[numeru] == 깊이) 지역깊이[numeru] = -1;
            깊이--; return false;
        }
        if (paràula(logu, "System")) { 화면출력(); return false; }
        if (종류() == 256 && logu + 1 < 토큰수 && (토큰종류[logu + 1] == '(' || 토큰종류[logu + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (paràula(logu, "int") || paràula(logu, "boolean") || paràula(logu, "char") || paràula(logu, "String")
            || paràula(logu, "FileInputStream") || paràula(logu, "FileOutputStream")) 실패("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Valore) { if (출력크기 == 출력.length) 실패("class file too large"); else 출력[출력크기++] = Valore & 255; }
    static void 출짧(int Valore) { 출바(Valore >> 8); 출바(Valore); }
    static void 출정(int Valore) { 출짧(Valore >>> 16); 출짧(Valore); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int numeru = 0; numeru < 상수크기; numeru++) 출바(상수[numeru]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int numeru = 0; numeru < 함수수; numeru++) {
            출짧(함수권한[numeru]); 출짧(함수명상수[numeru]); 출짧(함수서술[numeru]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[numeru]); 출짧(128); 출짧(함수지역[numeru]); 출정(함수길이[numeru]);
            for (int 칸 = 0; 칸 < 함수길이[numeru]; 칸++) 출바(코드[함수코드[numeru] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() != 1) { 사용자.쓰기("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Nùmene(Nùmene_file, 사용자.인수(0));
        if (이름크기 < 6 || 이름크기 > 62 || Nùmene_file[이름크기 - 5] != '.' || Nùmene_file[이름크기 - 4] != 'j'
            || Nùmene_file[이름크기 - 3] != 'a' || Nùmene_file[이름크기 - 2] != 'v' || Nùmene_file[이름크기 - 1] != 'a') {
            사용자.쓰기("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = 사용자.파일읽기(Nùmene_file, 원문);
        if (원문크기 < 0) { 사용자.쓰기("javac: cannot read source: "); 자바도구.수쓰기(원문크기); 사용자.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(원문, 원문크기);
        if (원문크기 < 0) { 사용자.쓰기("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Faddina) 선언읽기();
        if (!Faddina) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) 실패("class name must match file name");
            for (int numeru = 0; numeru < 이름크기 - 5; numeru++) if (원문[토큰위치[클래스토큰] + numeru] != Nùmene_file[numeru]) 실패("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Faddina; 현재함수++) {
            logu = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; 깊이 = 0;
            for (int numeru = 0; numeru < 함수인수수[현재함수]; numeru++) 지역추가(함수인수이름[현재함수 * 16 + numeru], 함수인수형[현재함수 * 16 + numeru]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) 실패("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean 정수 = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(정수 ? 3 : 1); 내보내기(정수 ? 172 : 176); }
            if (logu != 함수끝[현재함수]) 실패("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Faddina) return 1;
        클래스쓰기(); if (Faddina) return 1;
        Nùmene_file[이름크기 - 4] = 'c'; Nùmene_file[이름크기 - 3] = 'l'; Nùmene_file[이름크기 - 2] = 'a';
        Nùmene_file[이름크기 - 1] = 's'; Nùmene_file[이름크기] = 's'; Nùmene_file[이름크기 + 1] = 0;
        int efetu = 사용자.파일쓰기(Nùmene_file, 출력, 출력크기);
        if (efetu < 0) { 사용자.쓰기("javac: cannot save class: "); 자바도구.수쓰기(efetu); 사용자.문자쓰기(10); return 1; }
        사용자.쓰기("Compiled: "); for (int numeru = 0; Nùmene_file[numeru] != 0; numeru++) 사용자.문자쓰기(Nùmene_file[numeru]);
        사용자.쓰기(" (JVM class version 49)\n"); return 0;
    }
}
