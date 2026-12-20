// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class tradukilo. */
public final class 자바컴파일러 {
    static int[] FONTO = new int[16384], Eligo = new int[16384], kodo = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] konstanto = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Dosiernomo = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, pozicio, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean eraro;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, Profundo, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void malsukceso(String kialo) {
        if (!eraro) {
            Uzanto.Skribo("javac error: "); Uzanto.Skribo(kialo);
            Uzanto.Skribo(" at line ");
            int Linio = 1, 끝 = pozicio < 토큰수 ? 토큰위치[pozicio] : 원문크기;
            for (int nombro = 0; nombro < 끝; nombro++) if (FONTO[nombro] == 10) Linio++;
            자바도구.수쓰기(Linio); Uzanto.문자쓰기(10);
        }
        eraro = true;
    }
    static boolean signo(int Valoro) { return 문자이름규칙.첫글자(Valoro); }
    static boolean 숫자(int Valoro) { return Valoro >= '0' && Valoro <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int nombro = 0; nombro < 토큰길이[가]; nombro++) if (FONTO[토큰위치[가] + nombro] != FONTO[토큰위치[나] + nombro]) return false;
        return true;
    }
    static boolean vorto(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int nombro = 0; nombro < 말.length(); nombro++) if (FONTO[토큰위치[토큰] + nombro] != 말.charAt(nombro)) return false;
        return true;
    }
    static int 종류() { return pozicio < 토큰수 ? 토큰종류[pozicio] : 0; }
    static boolean 받기(int Valoro) { if (종류() != Valoro) return false; pozicio++; return true; }
    static void 요구(int Valoro) { if (!받기(Valoro)) malsukceso("unexpected token"); }
    static boolean 말받기(String 말) { if (!vorto(pozicio, 말)) return false; pozicio++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) malsukceso(말); }
    static int 식별자() {
        int rezulto = pozicio;
        if (종류() != 256) malsukceso("identifier required"); else pozicio++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Ruli = 0;
        for (int nombro = 0; nombro <= 예약어.length(); nombro++) {
            if (nombro == 예약어.length() || 예약어.charAt(nombro) == ' ') {
                boolean 같음 = nombro - Ruli == 토큰길이[rezulto];
                for (int 칸 = Ruli; 같음 && 칸 < nombro; 칸++) if (예약어.charAt(칸) != FONTO[토큰위치[rezulto] + 칸 - Ruli]) 같음 = false;
                if (같음) malsukceso("reserved word cannot be an identifier");
                Ruli = nombro + 1;
            }
        }
        return rezulto;
    }
    static void 자르기() {
        int nombro = 0;
        while (nombro < 원문크기 && !eraro) {
            int Valoro = FONTO[nombro], Ruli = nombro, 종류 = Valoro;
            if (Valoro == 32 || Valoro == 9 || Valoro == 10 || Valoro == 13) { nombro++; continue; }
            if (Valoro == '/' && nombro + 1 < 원문크기 && FONTO[nombro + 1] == '/') {
                while (nombro < 원문크기 && FONTO[nombro] != 10) nombro++;
                continue;
            }
            if (Valoro == '/' && nombro + 1 < 원문크기 && FONTO[nombro + 1] == '*') {
                nombro += 2;
                while (nombro + 1 < 원문크기 && !(FONTO[nombro] == '*' && FONTO[nombro + 1] == '/')) nombro++;
                if (nombro + 1 >= 원문크기) { malsukceso("unterminated comment"); break; }
                nombro += 2; continue;
            }
            if (signo(Valoro)) { 종류 = 256; while (nombro < 원문크기 && 문자이름규칙.이어진글자(FONTO[nombro])) nombro++; }
            else if (숫자(Valoro)) { 종류 = 257; while (nombro < 원문크기 && 숫자(FONTO[nombro])) nombro++; }
            else if (Valoro == '"' || Valoro == '\'') {
                종류 = Valoro == '"' ? 258 : 259; nombro++;
                while (nombro < 원문크기 && FONTO[nombro] != Valoro && FONTO[nombro] != 10 && FONTO[nombro] != 13) {
                    if (FONTO[nombro] == '\\') nombro++;
                    nombro++;
                }
                if (nombro >= 원문크기 || FONTO[nombro] != Valoro) { malsukceso("unterminated literal"); break; }
                nombro++;
            } else {
                nombro++;
                if (nombro < 원문크기) {
                    int Antaŭen = FONTO[nombro];
                    if (Valoro == '=' && Antaŭen == '=') 종류 = 300;
                    if (Valoro == '!' && Antaŭen == '=') 종류 = 301;
                    if (Valoro == '<' && Antaŭen == '=') 종류 = 302;
                    if (Valoro == '>' && Antaŭen == '=') 종류 = 303;
                    if (Valoro == '&' && Antaŭen == '&') 종류 = 304;
                    if (Valoro == '|' && Antaŭen == '|') 종류 = 305;
                    if (Valoro == '+' && Antaŭen == '+') 종류 = 306;
                    if (Valoro == '-' && Antaŭen == '-') 종류 = 307;
                    if (Valoro == '+' && Antaŭen == '=') 종류 = 308;
                    if (Valoro == '-' && Antaŭen == '=') 종류 = 309;
                    if (Valoro == '*' && Antaŭen == '=') 종류 = 310;
                    if (Valoro == '/' && Antaŭen == '=') 종류 = 311;
                    if (Valoro == '%' && Antaŭen == '=') 종류 = 312;
                    if (종류 >= 300) nombro++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { malsukceso("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = Ruli; 토큰길이[토큰수++] = nombro - Ruli;
        }
    }
    static void 상바(int Valoro) {
        if (상수크기 == konstanto.length) { malsukceso("constant pool too large"); return; }
        konstanto[상수크기++] = Valoro & 255;
    }
    static void 상짧(int Valoro) { 상바(Valoro >> 8); 상바(Valoro); }
    static int 상등록(int Ruli) {
        for (int nombro = 1; nombro < 상수수; nombro++) {
            int 앞 = 상수위치[nombro], longo = (nombro + 1 < 상수수 ? 상수위치[nombro + 1] : Ruli) - 앞;
            if (longo != 상수크기 - Ruli) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < longo; 칸++) if (konstanto[앞 + 칸] != konstanto[Ruli + 칸]) 같음 = false;
            if (같음) { 상수크기 = Ruli; return nombro; }
        }
        if (상수수 == 상수위치.length) { malsukceso("too many constants"); return 0; }
        상수위치[상수수] = Ruli;
        return 상수수++;
    }
    static void 글추가(int Valoro) {
        if (문자수 == 문자.length) { malsukceso("text too long"); return; }
        문자[문자수++] = Valoro;
    }
    static void 말추가(String 말) { for (int nombro = 0; nombro < 말.length(); nombro++) 글추가(말.charAt(nombro)); }
    static int 문자상수() {
        int Ruli = 상수크기; 상바(1); 상짧(0);
        for (int nombro = 0; nombro < 문자수; nombro++) {
            int Valoro = 문자[nombro];
            if (Valoro > 0 && Valoro < 128) 상바(Valoro);
            else if (Valoro < 2048) { 상바(192 | Valoro >> 6); 상바(128 | Valoro & 63); }
            else { 상바(224 | Valoro >> 12); 상바(128 | Valoro >> 6 & 63); 상바(128 | Valoro & 63); }
        }
        if (eraro) return 0;
        int longo = 상수크기 - Ruli - 3;
        konstanto[Ruli + 1] = longo >> 8; konstanto[Ruli + 2] = longo & 255;
        return 상등록(Ruli);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int nombro = 0; nombro < 토큰길이[토큰]; nombro++) 글추가(FONTO[토큰위치[토큰] + nombro]);
        return 문자상수();
    }
    static int Referenco(int 종류, int 가, int 나) {
        int Ruli = 상수크기; 상바(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(Ruli);
    }
    static int 외부참조(int 종류, String 소유, String Nomo, String 서술) {
        int 주인 = Referenco(7, 말상수(소유), 0);
        int 이름수 = 말상수(Nomo), 형식수 = 말상수(서술);
        return Referenco(종류, 주인, Referenco(12, 이름수, 형식수));
    }
    static void 내보내기(int Valoro) {
        if (코드크기 == kodo.length) { malsukceso("bytecode too large"); return; }
        kodo[코드크기++] = Valoro & 255;
    }
    static void Komando(int Valoro, int Argumentoj) { 내보내기(Valoro); 내보내기(Argumentoj >> 8); 내보내기(Argumentoj); }
    static void 수상수(int Valoro) {
        if (Valoro >= -1 && Valoro <= 5) { 내보내기(Valoro + 3); return; }
        int Ruli = 상수크기; 상바(3); 상짧(Valoro >>> 16); 상짧(Valoro);
        Komando(19, 상등록(Ruli));
    }
    static int 분기(int Komando) { int rezulto = 코드크기; Komando(Komando, 0); return rezulto; }
    static void 잇기(int 분기, int 목표) {
        if (eraro) return;
        int distanco = 목표 - 분기;
        if (distanco < -32768 || distanco > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { malsukceso("invalid branch"); return; }
        kodo[분기 + 1] = distanco >> 8 & 255; kodo[분기 + 2] = distanco & 255;
    }
    static void 비교값(int Komando) {
        int Vera = 분기(Komando); 내보내기(3); int 끝 = 분기(167);
        잇기(Vera, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
    }
    static int 형식() {
        if (말받기("void")) return 0;
        if (말받기("int")) return 1;
        if (말받기("boolean")) return 2;
        if (말받기("char")) return 5;
        if (말받기("FileInputStream")) return 6;
        if (말받기("FileOutputStream")) return 7;
        if (말받기("String")) { if (받기('[')) { 요구(']'); return 4; } return 3; }
        malsukceso("supported types: int, boolean, String, String[] and void"); return 0;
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
    // 제한형 컴파일러의 throws Deklaro. 예외 처리 본문은 servilo javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        malsukceso("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (vorto(pozicio, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) malsukceso("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = Referenco(7, 토큰상수(클래스토큰), 0);
        부모상수 = Referenco(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!eraro && 종류() != '}') {
            if (함수수 == 32) { malsukceso("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int funkcio = 함수수++;
            함수권한[funkcio] = 접근 | 8;
            함수반환[funkcio] = 형식(); 함수이름[funkcio] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < funkcio; 앞++) if (이름같음(함수이름[앞], 함수이름[funkcio])) malsukceso("duplicate method (overloading unsupported)");
            while (!eraro && 종류() != ')') {
                int nombro = 함수인수수[funkcio];
                if (nombro == 16) { malsukceso("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) malsukceso("void parameter");
                함수인수형[funkcio * 16 + nombro] = 형; 함수인수이름[funkcio * 16 + nombro] = 식별자();
                함수인수수[funkcio]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!eraro && 받기(','));
            }
            함수본문[funkcio] = pozicio; 요구('{');
            int 중첩 = 1;
            while (pozicio < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                pozicio++;
            }
            if (중첩 != 0) malsukceso("unclosed method body");
            함수끝[funkcio] = pozicio;
            함수명상수[funkcio] = 토큰상수(함수이름[funkcio]);
            문자수 = 0; 글추가('(');
            for (int nombro = 0; nombro < 함수인수수[funkcio]; nombro++) 형식추가(함수인수형[funkcio * 16 + nombro]);
            글추가(')'); 형식추가(함수반환[funkcio]); 함수서술[funkcio] = 문자상수();
        }
        요구('}'); if (pozicio != 토큰수) malsukceso("extra input after class");
    }
    static int 지역찾기(int Nomo) {
        for (int nombro = 지역수 - 1; nombro >= 0; nombro--) if (지역깊이[nombro] >= 0 && 이름같음(지역이름[nombro], Nomo)) return nombro;
        malsukceso("unknown variable"); return 0;
    }
    static int 지역추가(int Nomo, int 형) {
        for (int nombro = 0; nombro < 지역수; nombro++) if (지역깊이[nombro] >= 0 && 이름같음(지역이름[nombro], Nomo)) malsukceso("duplicate local variable");
        if (지역수 == 128) { malsukceso("too many locals"); return 0; }
        지역이름[지역수] = Nomo; 지역형[지역수] = 형; 지역깊이[지역수] = Profundo;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int nombro) { 내보내기(지역형[nombro] <= 2 || 지역형[nombro] == 5 ? 21 : 25); 내보내기(nombro); }
    static void 지역쓰기(int nombro) { 내보내기(지역형[nombro] <= 2 || 지역형[nombro] == 5 ? 54 : 58); 내보내기(nombro); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) malsukceso("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Ruli = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Ruli < 끝 && !eraro) {
            int Valoro = FONTO[Ruli++];
            if (Valoro == '\\') {
                if (Ruli == 끝) { malsukceso("invalid escape"); break; }
                Valoro = FONTO[Ruli++];
                if (Valoro == 'n') Valoro = 10;
                else if (Valoro == 'r') Valoro = 13;
                else if (Valoro == 't') Valoro = 9;
                else if (Valoro == 'b') Valoro = 8;
                else if (Valoro == 'f') Valoro = 12;
                else if (Valoro != '\\' && Valoro != '"' && Valoro != '\'') malsukceso("unsupported escape");
            }
            글추가(Valoro);
        }
    }
    static int 정수읽기(int 토큰, boolean Negativa) {
        if (토큰길이[토큰] > 1 && FONTO[토큰위치[토큰]] == '0') malsukceso("octal literals unsupported");
        int Valoro = 0;
        for (int nombro = 0; nombro < 토큰길이[토큰]; nombro++) {
            int 숫 = FONTO[토큰위치[토큰] + nombro] - '0';
            if (Valoro < -214748364 || Valoro == -214748364 && 숫 > (Negativa ? 8 : 7)) malsukceso("integer literal out of range");
            Valoro = Valoro * 10 - 숫;
        }
        return Negativa ? Valoro : -Valoro;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { malsukceso("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Komando(187, Referenco(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) malsukceso("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Komando(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(정수읽기(pozicio++, false)); return 1; }
        if (종류() == 258) { 문자읽기(pozicio++); Komando(19, Referenco(8, 문자상수(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(pozicio++); if (문자수 != 1) malsukceso("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, rezulto = 0;
            if (말받기("Eligo")) {
                소유 = "한국어/자체/Eligo"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Skribo")) { 메서드 = "Skribo"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else malsukceso("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("longo")) { 메서드 = "longo"; 서술 = "(Ljava/lang/String;)I"; rezulto = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; rezulto = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; rezulto = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; rezulto = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; rezulto = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; rezulto = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; rezulto = 3; }
                else malsukceso("unknown Korean text method");
            } else if (말받기("Dosiero")) {
                소유 = "한국어/자체/Dosiero"; 요구('.'); 가 = 3;
                if (말받기("Lego")) { 메서드 = "Lego"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; rezulto = 3; }
                else if (말받기("Skribo")) { 메서드 = "Skribo"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else malsukceso("unknown Korean file method");
            } else if (말받기("ekrano")) {
                소유 = "한국어/자체/ekrano"; 요구('.');
                if (말받기("larĝeco")) { 메서드 = "larĝeco"; 서술 = "()I"; rezulto = 1; }
                else if (말받기("alteco")) { 메서드 = "alteco"; 서술 = "()I"; rezulto = 1; }
                else if (말받기("ortangulo")) { 메서드 = "ortangulo"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("Forigi")) { 메서드 = "Forigi"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else malsukceso("unknown Korean framebuffer method");
            } else malsukceso("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Komando(184, 외부참조(10, 소유, 메서드, 서술)); return rezulto;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Komando(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Nomo = 식별자();
        if (받기('(')) {
            int funkcio = -1;
            for (int nombro = 0; nombro < 함수수; nombro++) if (이름같음(Nomo, 함수이름[nombro])) funkcio = nombro;
            if (funkcio < 0) { malsukceso("unknown static method"); return 0; }
            int nombro = 0;
            while (!eraro && 종류() != ')') {
                if (nombro >= 함수인수수[funkcio]) { malsukceso("too many arguments"); break; }
                형확인(식(), 함수인수형[funkcio * 16 + nombro++]); if (!받기(',')) break;
            }
            요구(')'); if (nombro != 함수인수수[funkcio]) malsukceso("argument count mismatch");
            Komando(184, Referenco(10, 클래스상수, Referenco(12, 함수명상수[funkcio], 함수서술[funkcio])));
            return 함수반환[funkcio];
        }
        int 지역 = 지역찾기(Nomo), 형 = 지역형[지역]; 지역읽기(지역);
        while (!eraro) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Komando(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Komando(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Komando(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { malsukceso("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Komando(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { malsukceso("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (종류() == 257) 수상수(정수읽기(pozicio++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!eraro && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int 부호 = 종류(); pozicio++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!eraro && (종류() == '+' || 종류() == '-')) {
            int 부호 = 종류(); pozicio++; int 경계 = 코드크기, 뒤형 = 곱식();
            if (부호 == '+' && (형 == 3 || 뒤형 == 3)) { 결합(경계, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(부호 == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) malsukceso("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int 경계, int 앞형, int 뒤형) {
        // 이미 계산한 maldekstra 값을 먼저 append하도록 dekstra kodo 앞에 생성 코드를 삽입한다.
        // dekstra 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Komando(187, Referenco(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Komando(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Komando(182, 붙임참조(앞형));
        if (eraro) return;
        int longo = 코드크기 - 끝;
        for (int nombro = 0; nombro < longo; nombro++) 삽입코드[nombro] = kodo[끝 + nombro];
        for (int nombro = 끝 - 1; nombro >= 경계; nombro--) kodo[nombro + longo] = kodo[nombro];
        for (int nombro = 0; nombro < longo; nombro++) kodo[경계 + nombro] = 삽입코드[nombro];
        Komando(182, 붙임참조(뒤형)); Komando(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!eraro && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int 부호 = 종류(); pozicio++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!eraro && (종류() == 300 || 종류() == 301)) {
            int 부호 = 종류(); pozicio++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) malsukceso("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!eraro && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!eraro && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void valorizo(boolean 선언허용) {
        if (vorto(pozicio, "int") || vorto(pozicio, "boolean") || vorto(pozicio, "String") || vorto(pozicio, "char")
            || vorto(pozicio, "FileInputStream") || vorto(pozicio, "FileOutputStream")) {
            if (!선언허용) malsukceso("declaration not allowed here");
            int 형 = 형식(), Nomo = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Nomo, 형)); return;
        }
        int Nomo = 식별자(), 지역 = 지역찾기(Nomo);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int 부호 = 종류(); pozicio++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); pozicio++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else malsukceso("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Komando(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = 종류() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) malsukceso("unsupported print argument");
        Komando(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (eraro) return false;
        if (Profundo > 32) { malsukceso("statement nesting too deep"); return false; }
        if (받기('{')) {
            Profundo++; boolean 반환 = false;
            while (!eraro && 종류() != '}') { if (반환) malsukceso("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int nombro = 0; nombro < 지역수; nombro++) if (지역깊이[nombro] == Profundo) 지역깊이[nombro] = -1;
            Profundo--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int Falsa = 분기(153);
            Profundo++; boolean 가 = 제어문(); Profundo--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(Falsa, 코드크기); Profundo++; boolean 나 = 제어문(); Profundo--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(Falsa, 코드크기); return false;
        }
        if (말받기("while")) {
            int Ruli = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            Profundo++; 제어문(); Profundo--; 잇기(분기(167), Ruli); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            Profundo++; 요구('('); if (종류() != ';') valorizo(true); 요구(';');
            int Kondiĉo = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (종류() != ')') valorizo(false); 요구(')'); 잇기(분기(167), Kondiĉo); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int nombro = 0; nombro < 지역수; nombro++) if (지역깊이[nombro] == Profundo) 지역깊이[nombro] = -1;
            Profundo--; return false;
        }
        if (vorto(pozicio, "System")) { 화면출력(); return false; }
        if (종류() == 256 && pozicio + 1 < 토큰수 && (토큰종류[pozicio + 1] == '(' || 토큰종류[pozicio + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        valorizo(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (vorto(pozicio, "int") || vorto(pozicio, "boolean") || vorto(pozicio, "char") || vorto(pozicio, "String")
            || vorto(pozicio, "FileInputStream") || vorto(pozicio, "FileOutputStream")) malsukceso("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Valoro) { if (출력크기 == Eligo.length) malsukceso("class file too large"); else Eligo[출력크기++] = Valoro & 255; }
    static void 출짧(int Valoro) { 출바(Valoro >> 8); 출바(Valoro); }
    static void 출정(int Valoro) { 출짧(Valoro >>> 16); 출짧(Valoro); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int nombro = 0; nombro < 상수크기; nombro++) 출바(konstanto[nombro]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int nombro = 0; nombro < 함수수; nombro++) {
            출짧(함수권한[nombro]); 출짧(함수명상수[nombro]); 출짧(함수서술[nombro]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[nombro]); 출짧(128); 출짧(함수지역[nombro]); 출정(함수길이[nombro]);
            for (int 칸 = 0; 칸 < 함수길이[nombro]; 칸++) 출바(kodo[함수코드[nombro] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Ruli() {
        if (Uzanto.인수개수() == 1 && 자바도구.같음(Uzanto.Argumentoj(0), "-version")) {
            Uzanto.Skribo("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (Uzanto.인수개수() != 1) { Uzanto.Skribo("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Nomo(Dosiernomo, Uzanto.Argumentoj(0));
        if (이름크기 < 6 || 이름크기 > 62 || Dosiernomo[이름크기 - 5] != '.' || Dosiernomo[이름크기 - 4] != 'j'
            || Dosiernomo[이름크기 - 3] != 'a' || Dosiernomo[이름크기 - 2] != 'v' || Dosiernomo[이름크기 - 1] != 'a') {
            Uzanto.Skribo("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = Uzanto.파일읽기(Dosiernomo, FONTO);
        if (원문크기 < 0) { Uzanto.Skribo("javac: cannot read source: "); 자바도구.수쓰기(원문크기); Uzanto.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(FONTO, 원문크기);
        if (원문크기 < 0) { Uzanto.Skribo("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!eraro) 선언읽기();
        if (!eraro) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) malsukceso("class name must match file name");
            for (int nombro = 0; nombro < 이름크기 - 5; nombro++) if (FONTO[토큰위치[클래스토큰] + nombro] != Dosiernomo[nombro]) malsukceso("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !eraro; 현재함수++) {
            pozicio = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; Profundo = 0;
            for (int nombro = 0; nombro < 함수인수수[현재함수]; nombro++) 지역추가(함수인수이름[현재함수 * 16 + nombro], 함수인수형[현재함수 * 16 + nombro]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) malsukceso("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean entjero = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(entjero ? 3 : 1); 내보내기(entjero ? 172 : 176); }
            if (pozicio != 함수끝[현재함수]) malsukceso("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (eraro) return 1;
        클래스쓰기(); if (eraro) return 1;
        Dosiernomo[이름크기 - 4] = 'c'; Dosiernomo[이름크기 - 3] = 'l'; Dosiernomo[이름크기 - 2] = 'a';
        Dosiernomo[이름크기 - 1] = 's'; Dosiernomo[이름크기] = 's'; Dosiernomo[이름크기 + 1] = 0;
        int rezulto = Uzanto.파일쓰기(Dosiernomo, Eligo, 출력크기);
        if (rezulto < 0) { Uzanto.Skribo("javac: cannot save class: "); 자바도구.수쓰기(rezulto); Uzanto.문자쓰기(10); return 1; }
        Uzanto.Skribo("Compiled: "); for (int nombro = 0; Dosiernomo[nombro] != 0; nombro++) Uzanto.문자쓰기(Dosiernomo[nombro]);
        Uzanto.Skribo(" (JVM class version 49)\n"); return 0;
    }
}
