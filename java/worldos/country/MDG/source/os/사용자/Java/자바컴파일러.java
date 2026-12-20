// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class mpandika. */
public final class 자바컴파일러 {
    static int[] LOHARANO = new int[16384], 출력 = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], 파일명 = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, petraka, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Tsy_fetezana;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, 깊이, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void diso(String 이유) {
        if (!Tsy_fetezana) {
            사용자.Manoratra("javac error: "); 사용자.Manoratra(이유);
            사용자.Manoratra(" at line ");
            int 줄 = 1, 끝 = petraka < 토큰수 ? 토큰위치[petraka] : 원문크기;
            for (int nomerao = 0; nomerao < 끝; nomerao++) if (LOHARANO[nomerao] == 10) 줄++;
            자바도구.수쓰기(줄); 사용자.문자쓰기(10);
        }
        Tsy_fetezana = true;
    }
    static boolean 글자(int Sanda) { return 문자이름규칙.첫글자(Sanda); }
    static boolean 숫자(int Sanda) { return Sanda >= '0' && Sanda <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int nomerao = 0; nomerao < 토큰길이[가]; nomerao++) if (LOHARANO[토큰위치[가] + nomerao] != LOHARANO[토큰위치[나] + nomerao]) return false;
        return true;
    }
    static boolean teny(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int nomerao = 0; nomerao < 말.length(); nomerao++) if (LOHARANO[토큰위치[토큰] + nomerao] != 말.charAt(nomerao)) return false;
        return true;
    }
    static int lohavy() { return petraka < 토큰수 ? 토큰종류[petraka] : 0; }
    static boolean 받기(int Sanda) { if (lohavy() != Sanda) return false; petraka++; return true; }
    static void 요구(int Sanda) { if (!받기(Sanda)) diso("unexpected token"); }
    static boolean 말받기(String 말) { if (!teny(petraka, 말)) return false; petraka++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) diso(말); }
    static int 식별자() {
        int vokatra = petraka;
        if (lohavy() != 256) diso("identifier required"); else petraka++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Alefaso = 0;
        for (int nomerao = 0; nomerao <= 예약어.length(); nomerao++) {
            if (nomerao == 예약어.length() || 예약어.charAt(nomerao) == ' ') {
                boolean 같음 = nomerao - Alefaso == 토큰길이[vokatra];
                for (int 칸 = Alefaso; 같음 && 칸 < nomerao; 칸++) if (예약어.charAt(칸) != LOHARANO[토큰위치[vokatra] + 칸 - Alefaso]) 같음 = false;
                if (같음) diso("reserved word cannot be an identifier");
                Alefaso = nomerao + 1;
            }
        }
        return vokatra;
    }
    static void 자르기() {
        int nomerao = 0;
        while (nomerao < 원문크기 && !Tsy_fetezana) {
            int Sanda = LOHARANO[nomerao], Alefaso = nomerao, lohavy = Sanda;
            if (Sanda == 32 || Sanda == 9 || Sanda == 10 || Sanda == 13) { nomerao++; continue; }
            if (Sanda == '/' && nomerao + 1 < 원문크기 && LOHARANO[nomerao + 1] == '/') {
                while (nomerao < 원문크기 && LOHARANO[nomerao] != 10) nomerao++;
                continue;
            }
            if (Sanda == '/' && nomerao + 1 < 원문크기 && LOHARANO[nomerao + 1] == '*') {
                nomerao += 2;
                while (nomerao + 1 < 원문크기 && !(LOHARANO[nomerao] == '*' && LOHARANO[nomerao + 1] == '/')) nomerao++;
                if (nomerao + 1 >= 원문크기) { diso("unterminated comment"); break; }
                nomerao += 2; continue;
            }
            if (글자(Sanda)) { lohavy = 256; while (nomerao < 원문크기 && 문자이름규칙.이어진글자(LOHARANO[nomerao])) nomerao++; }
            else if (숫자(Sanda)) { lohavy = 257; while (nomerao < 원문크기 && 숫자(LOHARANO[nomerao])) nomerao++; }
            else if (Sanda == '"' || Sanda == '\'') {
                lohavy = Sanda == '"' ? 258 : 259; nomerao++;
                while (nomerao < 원문크기 && LOHARANO[nomerao] != Sanda && LOHARANO[nomerao] != 10 && LOHARANO[nomerao] != 13) {
                    if (LOHARANO[nomerao] == '\\') nomerao++;
                    nomerao++;
                }
                if (nomerao >= 원문크기 || LOHARANO[nomerao] != Sanda) { diso("unterminated literal"); break; }
                nomerao++;
            } else {
                nomerao++;
                if (nomerao < 원문크기) {
                    int 다음 = LOHARANO[nomerao];
                    if (Sanda == '=' && 다음 == '=') lohavy = 300;
                    if (Sanda == '!' && 다음 == '=') lohavy = 301;
                    if (Sanda == '<' && 다음 == '=') lohavy = 302;
                    if (Sanda == '>' && 다음 == '=') lohavy = 303;
                    if (Sanda == '&' && 다음 == '&') lohavy = 304;
                    if (Sanda == '|' && 다음 == '|') lohavy = 305;
                    if (Sanda == '+' && 다음 == '+') lohavy = 306;
                    if (Sanda == '-' && 다음 == '-') lohavy = 307;
                    if (Sanda == '+' && 다음 == '=') lohavy = 308;
                    if (Sanda == '-' && 다음 == '=') lohavy = 309;
                    if (Sanda == '*' && 다음 == '=') lohavy = 310;
                    if (Sanda == '/' && 다음 == '=') lohavy = 311;
                    if (Sanda == '%' && 다음 == '=') lohavy = 312;
                    if (lohavy >= 300) nomerao++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { diso("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = lohavy; 토큰위치[토큰수] = Alefaso; 토큰길이[토큰수++] = nomerao - Alefaso;
        }
    }
    static void 상바(int Sanda) {
        if (상수크기 == 상수.length) { diso("constant pool too large"); return; }
        상수[상수크기++] = Sanda & 255;
    }
    static void 상짧(int Sanda) { 상바(Sanda >> 8); 상바(Sanda); }
    static int 상등록(int Alefaso) {
        for (int nomerao = 1; nomerao < 상수수; nomerao++) {
            int 앞 = 상수위치[nomerao], halavana = (nomerao + 1 < 상수수 ? 상수위치[nomerao + 1] : Alefaso) - 앞;
            if (halavana != 상수크기 - Alefaso) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < halavana; 칸++) if (상수[앞 + 칸] != 상수[Alefaso + 칸]) 같음 = false;
            if (같음) { 상수크기 = Alefaso; return nomerao; }
        }
        if (상수수 == 상수위치.length) { diso("too many constants"); return 0; }
        상수위치[상수수] = Alefaso;
        return 상수수++;
    }
    static void 글추가(int Sanda) {
        if (문자수 == 문자.length) { diso("text too long"); return; }
        문자[문자수++] = Sanda;
    }
    static void 말추가(String 말) { for (int nomerao = 0; nomerao < 말.length(); nomerao++) 글추가(말.charAt(nomerao)); }
    static int 문자상수() {
        int Alefaso = 상수크기; 상바(1); 상짧(0);
        for (int nomerao = 0; nomerao < 문자수; nomerao++) {
            int Sanda = 문자[nomerao];
            if (Sanda > 0 && Sanda < 128) 상바(Sanda);
            else if (Sanda < 2048) { 상바(192 | Sanda >> 6); 상바(128 | Sanda & 63); }
            else { 상바(224 | Sanda >> 12); 상바(128 | Sanda >> 6 & 63); 상바(128 | Sanda & 63); }
        }
        if (Tsy_fetezana) return 0;
        int halavana = 상수크기 - Alefaso - 3;
        상수[Alefaso + 1] = halavana >> 8; 상수[Alefaso + 2] = halavana & 255;
        return 상등록(Alefaso);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int nomerao = 0; nomerao < 토큰길이[토큰]; nomerao++) 글추가(LOHARANO[토큰위치[토큰] + nomerao]);
        return 문자상수();
    }
    static int 참조(int lohavy, int 가, int 나) {
        int Alefaso = 상수크기; 상바(lohavy); 상짧(가);
        if (lohavy == 9 || lohavy == 10 || lohavy == 12) 상짧(나);
        return 상등록(Alefaso);
    }
    static int 외부참조(int lohavy, String 소유, String Anarana, String 서술) {
        int 주인 = 참조(7, 말상수(소유), 0);
        int 이름수 = 말상수(Anarana), 형식수 = 말상수(서술);
        return 참조(lohavy, 주인, 참조(12, 이름수, 형식수));
    }
    static void 내보내기(int Sanda) {
        if (코드크기 == 코드.length) { diso("bytecode too large"); return; }
        코드[코드크기++] = Sanda & 255;
    }
    static void Baiko(int Sanda, int 인수) { 내보내기(Sanda); 내보내기(인수 >> 8); 내보내기(인수); }
    static void 수상수(int Sanda) {
        if (Sanda >= -1 && Sanda <= 5) { 내보내기(Sanda + 3); return; }
        int Alefaso = 상수크기; 상바(3); 상짧(Sanda >>> 16); 상짧(Sanda);
        Baiko(19, 상등록(Alefaso));
    }
    static int 분기(int Baiko) { int vokatra = 코드크기; Baiko(Baiko, 0); return vokatra; }
    static void 잇기(int 분기, int 목표) {
        if (Tsy_fetezana) return;
        int halavirana = 목표 - 분기;
        if (halavirana < -32768 || halavirana > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { diso("invalid branch"); return; }
        코드[분기 + 1] = halavirana >> 8 & 255; 코드[분기 + 2] = halavirana & 255;
    }
    static void 비교값(int Baiko) {
        int 참 = 분기(Baiko); 내보내기(3); int 끝 = 분기(167);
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
        diso("supported types: int, boolean, String, String[] and void"); return 0;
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
        diso("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (teny(petraka, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) diso("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = 참조(7, 토큰상수(클래스토큰), 0);
        부모상수 = 참조(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Tsy_fetezana && lohavy() != '}') {
            if (함수수 == 32) { diso("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int 함수 = 함수수++;
            함수권한[함수] = 접근 | 8;
            함수반환[함수] = 형식(); 함수이름[함수] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < 함수; 앞++) if (이름같음(함수이름[앞], 함수이름[함수])) diso("duplicate method (overloading unsupported)");
            while (!Tsy_fetezana && lohavy() != ')') {
                int nomerao = 함수인수수[함수];
                if (nomerao == 16) { diso("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) diso("void parameter");
                함수인수형[함수 * 16 + nomerao] = 형; 함수인수이름[함수 * 16 + nomerao] = 식별자();
                함수인수수[함수]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Tsy_fetezana && 받기(','));
            }
            함수본문[함수] = petraka; 요구('{');
            int 중첩 = 1;
            while (petraka < 토큰수 && 중첩 > 0) {
                if (lohavy() == '{') 중첩++;
                if (lohavy() == '}') 중첩--;
                petraka++;
            }
            if (중첩 != 0) diso("unclosed method body");
            함수끝[함수] = petraka;
            함수명상수[함수] = 토큰상수(함수이름[함수]);
            문자수 = 0; 글추가('(');
            for (int nomerao = 0; nomerao < 함수인수수[함수]; nomerao++) 형식추가(함수인수형[함수 * 16 + nomerao]);
            글추가(')'); 형식추가(함수반환[함수]); 함수서술[함수] = 문자상수();
        }
        요구('}'); if (petraka != 토큰수) diso("extra input after class");
    }
    static int 지역찾기(int Anarana) {
        for (int nomerao = 지역수 - 1; nomerao >= 0; nomerao--) if (지역깊이[nomerao] >= 0 && 이름같음(지역이름[nomerao], Anarana)) return nomerao;
        diso("unknown variable"); return 0;
    }
    static int 지역추가(int Anarana, int 형) {
        for (int nomerao = 0; nomerao < 지역수; nomerao++) if (지역깊이[nomerao] >= 0 && 이름같음(지역이름[nomerao], Anarana)) diso("duplicate local variable");
        if (지역수 == 128) { diso("too many locals"); return 0; }
        지역이름[지역수] = Anarana; 지역형[지역수] = 형; 지역깊이[지역수] = 깊이;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int nomerao) { 내보내기(지역형[nomerao] <= 2 || 지역형[nomerao] == 5 ? 21 : 25); 내보내기(nomerao); }
    static void 지역쓰기(int nomerao) { 내보내기(지역형[nomerao] <= 2 || 지역형[nomerao] == 5 ? 54 : 58); 내보내기(nomerao); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) diso("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Alefaso = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Alefaso < 끝 && !Tsy_fetezana) {
            int Sanda = LOHARANO[Alefaso++];
            if (Sanda == '\\') {
                if (Alefaso == 끝) { diso("invalid escape"); break; }
                Sanda = LOHARANO[Alefaso++];
                if (Sanda == 'n') Sanda = 10;
                else if (Sanda == 'r') Sanda = 13;
                else if (Sanda == 't') Sanda = 9;
                else if (Sanda == 'b') Sanda = 8;
                else if (Sanda == 'f') Sanda = 12;
                else if (Sanda != '\\' && Sanda != '"' && Sanda != '\'') diso("unsupported escape");
            }
            글추가(Sanda);
        }
    }
    static int 정수읽기(int 토큰, boolean 음수) {
        if (토큰길이[토큰] > 1 && LOHARANO[토큰위치[토큰]] == '0') diso("octal literals unsupported");
        int Sanda = 0;
        for (int nomerao = 0; nomerao < 토큰길이[토큰]; nomerao++) {
            int 숫 = LOHARANO[토큰위치[토큰] + nomerao] - '0';
            if (Sanda < -214748364 || Sanda == -214748364 && 숫 > (음수 ? 8 : 7)) diso("integer literal out of range");
            Sanda = Sanda * 10 - 숫;
        }
        return 음수 ? Sanda : -Sanda;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { diso("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Baiko(187, 참조(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) diso("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Baiko(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (lohavy() == 257) { 수상수(정수읽기(petraka++, false)); return 1; }
        if (lohavy() == 258) { 문자읽기(petraka++); Baiko(19, 참조(8, 문자상수(), 0)); return 3; }
        if (lohavy() == 259) { 문자읽기(petraka++); if (문자수 != 1) diso("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, vokatra = 0;
            if (말받기("출력")) {
                소유 = "한국어/자체/출력"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Manoratra")) { 메서드 = "Manoratra"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else diso("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("halavana")) { 메서드 = "halavana"; 서술 = "(Ljava/lang/String;)I"; vokatra = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; vokatra = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; vokatra = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; vokatra = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; vokatra = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; vokatra = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; vokatra = 3; }
                else diso("unknown Korean text method");
            } else if (말받기("Rakitra")) {
                소유 = "한국어/자체/Rakitra"; 요구('.'); 가 = 3;
                if (말받기("Mamaky")) { 메서드 = "Mamaky"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; vokatra = 3; }
                else if (말받기("Manoratra")) { 메서드 = "Manoratra"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else diso("unknown Korean file method");
            } else if (말받기("화면")) {
                소유 = "한국어/자체/화면"; 요구('.');
                if (말받기("halalahana")) { 메서드 = "halalahana"; 서술 = "()I"; vokatra = 1; }
                else if (말받기("높이")) { 메서드 = "높이"; 서술 = "()I"; vokatra = 1; }
                else if (말받기("사각형")) { 메서드 = "사각형"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else diso("unknown Korean framebuffer method");
            } else diso("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Baiko(184, 외부참조(10, 소유, 메서드, 서술)); return vokatra;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Baiko(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Anarana = 식별자();
        if (받기('(')) {
            int 함수 = -1;
            for (int nomerao = 0; nomerao < 함수수; nomerao++) if (이름같음(Anarana, 함수이름[nomerao])) 함수 = nomerao;
            if (함수 < 0) { diso("unknown static method"); return 0; }
            int nomerao = 0;
            while (!Tsy_fetezana && lohavy() != ')') {
                if (nomerao >= 함수인수수[함수]) { diso("too many arguments"); break; }
                형확인(식(), 함수인수형[함수 * 16 + nomerao++]); if (!받기(',')) break;
            }
            요구(')'); if (nomerao != 함수인수수[함수]) diso("argument count mismatch");
            Baiko(184, 참조(10, 클래스상수, 참조(12, 함수명상수[함수], 함수서술[함수])));
            return 함수반환[함수];
        }
        int 지역 = 지역찾기(Anarana), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Tsy_fetezana) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Baiko(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Baiko(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Baiko(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { diso("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Baiko(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { diso("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (lohavy() == 257) 수상수(정수읽기(petraka++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Tsy_fetezana && (lohavy() == '*' || lohavy() == '/' || lohavy() == '%')) {
            int 부호 = lohavy(); petraka++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Tsy_fetezana && (lohavy() == '+' || lohavy() == '-')) {
            int 부호 = lohavy(); petraka++; int 경계 = 코드크기, 뒤형 = 곱식();
            if (부호 == '+' && (형 == 3 || 뒤형 == 3)) { 결합(경계, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(부호 == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) diso("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int 경계, int 앞형, int 뒤형) {
        // 이미 계산한 왼쪽 값을 먼저 append하도록 ankavanana 코드 앞에 생성 코드를 삽입한다.
        // ankavanana 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Baiko(187, 참조(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Baiko(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Baiko(182, 붙임참조(앞형));
        if (Tsy_fetezana) return;
        int halavana = 코드크기 - 끝;
        for (int nomerao = 0; nomerao < halavana; nomerao++) 삽입코드[nomerao] = 코드[끝 + nomerao];
        for (int nomerao = 끝 - 1; nomerao >= 경계; nomerao--) 코드[nomerao + halavana] = 코드[nomerao];
        for (int nomerao = 0; nomerao < halavana; nomerao++) 코드[경계 + nomerao] = 삽입코드[nomerao];
        Baiko(182, 붙임참조(뒤형)); Baiko(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Tsy_fetezana && (lohavy() == '<' || lohavy() == '>' || lohavy() == 302 || lohavy() == 303)) {
            int 부호 = lohavy(); petraka++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Tsy_fetezana && (lohavy() == 300 || lohavy() == 301)) {
            int 부호 = lohavy(); petraka++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) diso("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Tsy_fetezana && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Tsy_fetezana && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (teny(petraka, "int") || teny(petraka, "boolean") || teny(petraka, "String") || teny(petraka, "char")
            || teny(petraka, "FileInputStream") || teny(petraka, "FileOutputStream")) {
            if (!선언허용) diso("declaration not allowed here");
            int 형 = 형식(), Anarana = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Anarana, 형)); return;
        }
        int Anarana = 식별자(), 지역 = 지역찾기(Anarana);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (lohavy() >= 308 && lohavy() <= 312) {
            int 부호 = lohavy(); petraka++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (lohavy() == 306 || lohavy() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(lohavy() == 306 ? 1 : 255); petraka++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else diso("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Baiko(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = lohavy() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) diso("unsupported print argument");
        Baiko(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (Tsy_fetezana) return false;
        if (깊이 > 32) { diso("statement nesting too deep"); return false; }
        if (받기('{')) {
            깊이++; boolean 반환 = false;
            while (!Tsy_fetezana && lohavy() != '}') { if (반환) diso("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int nomerao = 0; nomerao < 지역수; nomerao++) if (지역깊이[nomerao] == 깊이) 지역깊이[nomerao] = -1;
            깊이--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = lohavy() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int 거짓 = 분기(153);
            깊이++; boolean 가 = 제어문(); 깊이--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(거짓, 코드크기); 깊이++; boolean 나 = 제어문(); 깊이--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(거짓, 코드크기); return false;
        }
        if (말받기("while")) {
            int Alefaso = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            깊이++; 제어문(); 깊이--; 잇기(분기(167), Alefaso); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            깊이++; 요구('('); if (lohavy() != ';') 대입(true); 요구(';');
            int 조건 = 코드크기; if (lohavy() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (lohavy() != ')') 대입(false); 요구(')'); 잇기(분기(167), 조건); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int nomerao = 0; nomerao < 지역수; nomerao++) if (지역깊이[nomerao] == 깊이) 지역깊이[nomerao] = -1;
            깊이--; return false;
        }
        if (teny(petraka, "System")) { 화면출력(); return false; }
        if (lohavy() == 256 && petraka + 1 < 토큰수 && (토큰종류[petraka + 1] == '(' || 토큰종류[petraka + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (teny(petraka, "int") || teny(petraka, "boolean") || teny(petraka, "char") || teny(petraka, "String")
            || teny(petraka, "FileInputStream") || teny(petraka, "FileOutputStream")) diso("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Sanda) { if (출력크기 == 출력.length) diso("class file too large"); else 출력[출력크기++] = Sanda & 255; }
    static void 출짧(int Sanda) { 출바(Sanda >> 8); 출바(Sanda); }
    static void 출정(int Sanda) { 출짧(Sanda >>> 16); 출짧(Sanda); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int nomerao = 0; nomerao < 상수크기; nomerao++) 출바(상수[nomerao]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int nomerao = 0; nomerao < 함수수; nomerao++) {
            출짧(함수권한[nomerao]); 출짧(함수명상수[nomerao]); 출짧(함수서술[nomerao]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[nomerao]); 출짧(128); 출짧(함수지역[nomerao]); 출정(함수길이[nomerao]);
            for (int 칸 = 0; 칸 < 함수길이[nomerao]; 칸++) 출바(코드[함수코드[nomerao] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Alefaso() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.Manoratra("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() != 1) { 사용자.Manoratra("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Anarana(파일명, 사용자.인수(0));
        if (이름크기 < 6 || 이름크기 > 62 || 파일명[이름크기 - 5] != '.' || 파일명[이름크기 - 4] != 'j'
            || 파일명[이름크기 - 3] != 'a' || 파일명[이름크기 - 2] != 'v' || 파일명[이름크기 - 1] != 'a') {
            사용자.Manoratra("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = 사용자.파일읽기(파일명, LOHARANO);
        if (원문크기 < 0) { 사용자.Manoratra("javac: cannot read source: "); 자바도구.수쓰기(원문크기); 사용자.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(LOHARANO, 원문크기);
        if (원문크기 < 0) { 사용자.Manoratra("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Tsy_fetezana) 선언읽기();
        if (!Tsy_fetezana) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) diso("class name must match file name");
            for (int nomerao = 0; nomerao < 이름크기 - 5; nomerao++) if (LOHARANO[토큰위치[클래스토큰] + nomerao] != 파일명[nomerao]) diso("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Tsy_fetezana; 현재함수++) {
            petraka = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; 깊이 = 0;
            for (int nomerao = 0; nomerao < 함수인수수[현재함수]; nomerao++) 지역추가(함수인수이름[현재함수 * 16 + nomerao], 함수인수형[현재함수 * 16 + nomerao]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) diso("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean isa_tsimivaky = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(isa_tsimivaky ? 3 : 1); 내보내기(isa_tsimivaky ? 172 : 176); }
            if (petraka != 함수끝[현재함수]) diso("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Tsy_fetezana) return 1;
        클래스쓰기(); if (Tsy_fetezana) return 1;
        파일명[이름크기 - 4] = 'c'; 파일명[이름크기 - 3] = 'l'; 파일명[이름크기 - 2] = 'a';
        파일명[이름크기 - 1] = 's'; 파일명[이름크기] = 's'; 파일명[이름크기 + 1] = 0;
        int vokatra = 사용자.파일쓰기(파일명, 출력, 출력크기);
        if (vokatra < 0) { 사용자.Manoratra("javac: cannot save class: "); 자바도구.수쓰기(vokatra); 사용자.문자쓰기(10); return 1; }
        사용자.Manoratra("Compiled: "); for (int nomerao = 0; 파일명[nomerao] != 0; nomerao++) 사용자.문자쓰기(파일명[nomerao]);
        사용자.Manoratra(" (JVM class version 49)\n"); return 0;
    }
}
