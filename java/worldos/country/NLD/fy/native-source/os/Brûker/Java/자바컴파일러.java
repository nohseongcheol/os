// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] Boarne_koade = new int[16384], Utkomst = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Bestânsnamme = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, plak, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Flater;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, Djipte, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void 실패(String Reden) {
        if (!Flater) {
            Brûker.Skriuwe("javac error: "); Brûker.Skriuwe(Reden);
            Brûker.Skriuwe(" at line ");
            int 줄 = 1, 끝 = plak < 토큰수 ? 토큰위치[plak] : 원문크기;
            for (int nûmer = 0; nûmer < 끝; nûmer++) if (Boarne_koade[nûmer] == 10) 줄++;
            자바도구.수쓰기(줄); Brûker.문자쓰기(10);
        }
        Flater = true;
    }
    static boolean Teken(int Wearde) { return 문자이름규칙.첫글자(Wearde); }
    static boolean 숫자(int Wearde) { return Wearde >= '0' && Wearde <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int nûmer = 0; nûmer < 토큰길이[가]; nûmer++) if (Boarne_koade[토큰위치[가] + nûmer] != Boarne_koade[토큰위치[나] + nûmer]) return false;
        return true;
    }
    static boolean wurd(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int nûmer = 0; nûmer < 말.length(); nûmer++) if (Boarne_koade[토큰위치[토큰] + nûmer] != 말.charAt(nûmer)) return false;
        return true;
    }
    static int 종류() { return plak < 토큰수 ? 토큰종류[plak] : 0; }
    static boolean 받기(int Wearde) { if (종류() != Wearde) return false; plak++; return true; }
    static void 요구(int Wearde) { if (!받기(Wearde)) 실패("unexpected token"); }
    static boolean 말받기(String 말) { if (!wurd(plak, 말)) return false; plak++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) 실패(말); }
    static int 식별자() {
        int ôfrin = plak;
        if (종류() != 256) 실패("identifier required"); else plak++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Start = 0;
        for (int nûmer = 0; nûmer <= 예약어.length(); nûmer++) {
            if (nûmer == 예약어.length() || 예약어.charAt(nûmer) == ' ') {
                boolean 같음 = nûmer - Start == 토큰길이[ôfrin];
                for (int 칸 = Start; 같음 && 칸 < nûmer; 칸++) if (예약어.charAt(칸) != Boarne_koade[토큰위치[ôfrin] + 칸 - Start]) 같음 = false;
                if (같음) 실패("reserved word cannot be an identifier");
                Start = nûmer + 1;
            }
        }
        return ôfrin;
    }
    static void 자르기() {
        int nûmer = 0;
        while (nûmer < 원문크기 && !Flater) {
            int Wearde = Boarne_koade[nûmer], Start = nûmer, 종류 = Wearde;
            if (Wearde == 32 || Wearde == 9 || Wearde == 10 || Wearde == 13) { nûmer++; continue; }
            if (Wearde == '/' && nûmer + 1 < 원문크기 && Boarne_koade[nûmer + 1] == '/') {
                while (nûmer < 원문크기 && Boarne_koade[nûmer] != 10) nûmer++;
                continue;
            }
            if (Wearde == '/' && nûmer + 1 < 원문크기 && Boarne_koade[nûmer + 1] == '*') {
                nûmer += 2;
                while (nûmer + 1 < 원문크기 && !(Boarne_koade[nûmer] == '*' && Boarne_koade[nûmer + 1] == '/')) nûmer++;
                if (nûmer + 1 >= 원문크기) { 실패("unterminated comment"); break; }
                nûmer += 2; continue;
            }
            if (Teken(Wearde)) { 종류 = 256; while (nûmer < 원문크기 && 문자이름규칙.이어진글자(Boarne_koade[nûmer])) nûmer++; }
            else if (숫자(Wearde)) { 종류 = 257; while (nûmer < 원문크기 && 숫자(Boarne_koade[nûmer])) nûmer++; }
            else if (Wearde == '"' || Wearde == '\'') {
                종류 = Wearde == '"' ? 258 : 259; nûmer++;
                while (nûmer < 원문크기 && Boarne_koade[nûmer] != Wearde && Boarne_koade[nûmer] != 10 && Boarne_koade[nûmer] != 13) {
                    if (Boarne_koade[nûmer] == '\\') nûmer++;
                    nûmer++;
                }
                if (nûmer >= 원문크기 || Boarne_koade[nûmer] != Wearde) { 실패("unterminated literal"); break; }
                nûmer++;
            } else {
                nûmer++;
                if (nûmer < 원문크기) {
                    int 다음 = Boarne_koade[nûmer];
                    if (Wearde == '=' && 다음 == '=') 종류 = 300;
                    if (Wearde == '!' && 다음 == '=') 종류 = 301;
                    if (Wearde == '<' && 다음 == '=') 종류 = 302;
                    if (Wearde == '>' && 다음 == '=') 종류 = 303;
                    if (Wearde == '&' && 다음 == '&') 종류 = 304;
                    if (Wearde == '|' && 다음 == '|') 종류 = 305;
                    if (Wearde == '+' && 다음 == '+') 종류 = 306;
                    if (Wearde == '-' && 다음 == '-') 종류 = 307;
                    if (Wearde == '+' && 다음 == '=') 종류 = 308;
                    if (Wearde == '-' && 다음 == '=') 종류 = 309;
                    if (Wearde == '*' && 다음 == '=') 종류 = 310;
                    if (Wearde == '/' && 다음 == '=') 종류 = 311;
                    if (Wearde == '%' && 다음 == '=') 종류 = 312;
                    if (종류 >= 300) nûmer++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { 실패("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = Start; 토큰길이[토큰수++] = nûmer - Start;
        }
    }
    static void 상바(int Wearde) {
        if (상수크기 == 상수.length) { 실패("constant pool too large"); return; }
        상수[상수크기++] = Wearde & 255;
    }
    static void 상짧(int Wearde) { 상바(Wearde >> 8); 상바(Wearde); }
    static int 상등록(int Start) {
        for (int nûmer = 1; nûmer < 상수수; nûmer++) {
            int 앞 = 상수위치[nûmer], lingtemaat = (nûmer + 1 < 상수수 ? 상수위치[nûmer + 1] : Start) - 앞;
            if (lingtemaat != 상수크기 - Start) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < lingtemaat; 칸++) if (상수[앞 + 칸] != 상수[Start + 칸]) 같음 = false;
            if (같음) { 상수크기 = Start; return nûmer; }
        }
        if (상수수 == 상수위치.length) { 실패("too many constants"); return 0; }
        상수위치[상수수] = Start;
        return 상수수++;
    }
    static void 글추가(int Wearde) {
        if (문자수 == 문자.length) { 실패("text too long"); return; }
        문자[문자수++] = Wearde;
    }
    static void 말추가(String 말) { for (int nûmer = 0; nûmer < 말.length(); nûmer++) 글추가(말.charAt(nûmer)); }
    static int 문자상수() {
        int Start = 상수크기; 상바(1); 상짧(0);
        for (int nûmer = 0; nûmer < 문자수; nûmer++) {
            int Wearde = 문자[nûmer];
            if (Wearde > 0 && Wearde < 128) 상바(Wearde);
            else if (Wearde < 2048) { 상바(192 | Wearde >> 6); 상바(128 | Wearde & 63); }
            else { 상바(224 | Wearde >> 12); 상바(128 | Wearde >> 6 & 63); 상바(128 | Wearde & 63); }
        }
        if (Flater) return 0;
        int lingtemaat = 상수크기 - Start - 3;
        상수[Start + 1] = lingtemaat >> 8; 상수[Start + 2] = lingtemaat & 255;
        return 상등록(Start);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int nûmer = 0; nûmer < 토큰길이[토큰]; nûmer++) 글추가(Boarne_koade[토큰위치[토큰] + nûmer]);
        return 문자상수();
    }
    static int Ferwizing(int 종류, int 가, int 나) {
        int Start = 상수크기; 상바(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(Start);
    }
    static int 외부참조(int 종류, String 소유, String Namme, String 서술) {
        int 주인 = Ferwizing(7, 말상수(소유), 0);
        int 이름수 = 말상수(Namme), 형식수 = 말상수(서술);
        return Ferwizing(종류, 주인, Ferwizing(12, 이름수, 형식수));
    }
    static void 내보내기(int Wearde) {
        if (코드크기 == 코드.length) { 실패("bytecode too large"); return; }
        코드[코드크기++] = Wearde & 255;
    }
    static void Kommando(int Wearde, int Arguminten) { 내보내기(Wearde); 내보내기(Arguminten >> 8); 내보내기(Arguminten); }
    static void 수상수(int Wearde) {
        if (Wearde >= -1 && Wearde <= 5) { 내보내기(Wearde + 3); return; }
        int Start = 상수크기; 상바(3); 상짧(Wearde >>> 16); 상짧(Wearde);
        Kommando(19, 상등록(Start));
    }
    static int 분기(int Kommando) { int ôfrin = 코드크기; Kommando(Kommando, 0); return ôfrin; }
    static void 잇기(int 분기, int 목표) {
        if (Flater) return;
        int distânsje = 목표 - 분기;
        if (distânsje < -32768 || distânsje > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { 실패("invalid branch"); return; }
        코드[분기 + 1] = distânsje >> 8 & 255; 코드[분기 + 2] = distânsje & 255;
    }
    static void 비교값(int Kommando) {
        int Wier = 분기(Kommando); 내보내기(3); int 끝 = 분기(167);
        잇기(Wier, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
    }
    static int Opmaak() {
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
            if (wurd(plak, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) 실패("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = Ferwizing(7, 토큰상수(클래스토큰), 0);
        부모상수 = Ferwizing(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Flater && 종류() != '}') {
            if (함수수 == 32) { 실패("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int Funksje = 함수수++;
            함수권한[Funksje] = 접근 | 8;
            함수반환[Funksje] = Opmaak(); 함수이름[Funksje] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < Funksje; 앞++) if (이름같음(함수이름[앞], 함수이름[Funksje])) 실패("duplicate method (overloading unsupported)");
            while (!Flater && 종류() != ')') {
                int nûmer = 함수인수수[Funksje];
                if (nûmer == 16) { 실패("too many parameters"); break; }
                int 형 = Opmaak(); if (형 == 0) 실패("void parameter");
                함수인수형[Funksje * 16 + nûmer] = 형; 함수인수이름[Funksje * 16 + nûmer] = 식별자();
                함수인수수[Funksje]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Flater && 받기(','));
            }
            함수본문[Funksje] = plak; 요구('{');
            int 중첩 = 1;
            while (plak < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                plak++;
            }
            if (중첩 != 0) 실패("unclosed method body");
            함수끝[Funksje] = plak;
            함수명상수[Funksje] = 토큰상수(함수이름[Funksje]);
            문자수 = 0; 글추가('(');
            for (int nûmer = 0; nûmer < 함수인수수[Funksje]; nûmer++) 형식추가(함수인수형[Funksje * 16 + nûmer]);
            글추가(')'); 형식추가(함수반환[Funksje]); 함수서술[Funksje] = 문자상수();
        }
        요구('}'); if (plak != 토큰수) 실패("extra input after class");
    }
    static int 지역찾기(int Namme) {
        for (int nûmer = 지역수 - 1; nûmer >= 0; nûmer--) if (지역깊이[nûmer] >= 0 && 이름같음(지역이름[nûmer], Namme)) return nûmer;
        실패("unknown variable"); return 0;
    }
    static int 지역추가(int Namme, int 형) {
        for (int nûmer = 0; nûmer < 지역수; nûmer++) if (지역깊이[nûmer] >= 0 && 이름같음(지역이름[nûmer], Namme)) 실패("duplicate local variable");
        if (지역수 == 128) { 실패("too many locals"); return 0; }
        지역이름[지역수] = Namme; 지역형[지역수] = 형; 지역깊이[지역수] = Djipte;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int nûmer) { 내보내기(지역형[nûmer] <= 2 || 지역형[nûmer] == 5 ? 21 : 25); 내보내기(nûmer); }
    static void 지역쓰기(int nûmer) { 내보내기(지역형[nûmer] <= 2 || 지역형[nûmer] == 5 ? 54 : 58); 내보내기(nûmer); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) 실패("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Start = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Start < 끝 && !Flater) {
            int Wearde = Boarne_koade[Start++];
            if (Wearde == '\\') {
                if (Start == 끝) { 실패("invalid escape"); break; }
                Wearde = Boarne_koade[Start++];
                if (Wearde == 'n') Wearde = 10;
                else if (Wearde == 'r') Wearde = 13;
                else if (Wearde == 't') Wearde = 9;
                else if (Wearde == 'b') Wearde = 8;
                else if (Wearde == 'f') Wearde = 12;
                else if (Wearde != '\\' && Wearde != '"' && Wearde != '\'') 실패("unsupported escape");
            }
            글추가(Wearde);
        }
    }
    static int 정수읽기(int 토큰, boolean Negatyf) {
        if (토큰길이[토큰] > 1 && Boarne_koade[토큰위치[토큰]] == '0') 실패("octal literals unsupported");
        int Wearde = 0;
        for (int nûmer = 0; nûmer < 토큰길이[토큰]; nûmer++) {
            int 숫 = Boarne_koade[토큰위치[토큰] + nûmer] - '0';
            if (Wearde < -214748364 || Wearde == -214748364 && 숫 > (Negatyf ? 8 : 7)) 실패("integer literal out of range");
            Wearde = Wearde * 10 - 숫;
        }
        return Negatyf ? Wearde : -Wearde;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = Opmaak();
            if (형 != 6 && 형 != 7) { 실패("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Kommando(187, Ferwizing(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) 실패("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Kommando(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(정수읽기(plak++, false)); return 1; }
        if (종류() == 258) { 문자읽기(plak++); Kommando(19, Ferwizing(8, 문자상수(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(plak++); if (문자수 != 1) 실패("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, ôfrin = 0;
            if (말받기("Utkomst")) {
                소유 = "한국어/자체/Utkomst"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Skriuwe")) { 메서드 = "Skriuwe"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else 실패("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("lingtemaat")) { 메서드 = "lingtemaat"; 서술 = "(Ljava/lang/String;)I"; ôfrin = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; ôfrin = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; ôfrin = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; ôfrin = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; ôfrin = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; ôfrin = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; ôfrin = 3; }
                else 실패("unknown Korean text method");
            } else if (말받기("Bestân")) {
                소유 = "한국어/자체/Bestân"; 요구('.'); 가 = 3;
                if (말받기("Lêze")) { 메서드 = "Lêze"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; ôfrin = 3; }
                else if (말받기("Skriuwe")) { 메서드 = "Skriuwe"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else 실패("unknown Korean file method");
            } else if (말받기("화면")) {
                소유 = "한국어/자체/화면"; 요구('.');
                if (말받기("Breedte")) { 메서드 = "Breedte"; 서술 = "()I"; ôfrin = 1; }
                else if (말받기("hichte")) { 메서드 = "hichte"; 서술 = "()I"; ôfrin = 1; }
                else if (말받기("rjochthoek")) { 메서드 = "rjochthoek"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else 실패("unknown Korean framebuffer method");
            } else 실패("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Kommando(184, 외부참조(10, 소유, 메서드, 서술)); return ôfrin;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Kommando(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Namme = 식별자();
        if (받기('(')) {
            int Funksje = -1;
            for (int nûmer = 0; nûmer < 함수수; nûmer++) if (이름같음(Namme, 함수이름[nûmer])) Funksje = nûmer;
            if (Funksje < 0) { 실패("unknown static method"); return 0; }
            int nûmer = 0;
            while (!Flater && 종류() != ')') {
                if (nûmer >= 함수인수수[Funksje]) { 실패("too many arguments"); break; }
                형확인(식(), 함수인수형[Funksje * 16 + nûmer++]); if (!받기(',')) break;
            }
            요구(')'); if (nûmer != 함수인수수[Funksje]) 실패("argument count mismatch");
            Kommando(184, Ferwizing(10, 클래스상수, Ferwizing(12, 함수명상수[Funksje], 함수서술[Funksje])));
            return 함수반환[Funksje];
        }
        int 지역 = 지역찾기(Namme), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Flater) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Kommando(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Kommando(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Kommando(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { 실패("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Kommando(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { 실패("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (종류() == 257) 수상수(정수읽기(plak++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Flater && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int 부호 = 종류(); plak++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Flater && (종류() == '+' || 종류() == '-')) {
            int 부호 = 종류(); plak++; int 경계 = 코드크기, 뒤형 = 곱식();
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
        // 이미 계산한 lofts 값을 먼저 append하도록 rjochts 코드 앞에 생성 코드를 삽입한다.
        // rjochts 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Kommando(187, Ferwizing(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Kommando(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Kommando(182, 붙임참조(앞형));
        if (Flater) return;
        int lingtemaat = 코드크기 - 끝;
        for (int nûmer = 0; nûmer < lingtemaat; nûmer++) 삽입코드[nûmer] = 코드[끝 + nûmer];
        for (int nûmer = 끝 - 1; nûmer >= 경계; nûmer--) 코드[nûmer + lingtemaat] = 코드[nûmer];
        for (int nûmer = 0; nûmer < lingtemaat; nûmer++) 코드[경계 + nûmer] = 삽입코드[nûmer];
        Kommando(182, 붙임참조(뒤형)); Kommando(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Flater && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int 부호 = 종류(); plak++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Flater && (종류() == 300 || 종류() == 301)) {
            int 부호 = 종류(); plak++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) 실패("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Flater && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Flater && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (wurd(plak, "int") || wurd(plak, "boolean") || wurd(plak, "String") || wurd(plak, "char")
            || wurd(plak, "FileInputStream") || wurd(plak, "FileOutputStream")) {
            if (!선언허용) 실패("declaration not allowed here");
            int 형 = Opmaak(), Namme = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Namme, 형)); return;
        }
        int Namme = 식별자(), 지역 = 지역찾기(Namme);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int 부호 = 종류(); plak++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); plak++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else 실패("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Kommando(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = 종류() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) 실패("unsupported print argument");
        Kommando(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (Flater) return false;
        if (Djipte > 32) { 실패("statement nesting too deep"); return false; }
        if (받기('{')) {
            Djipte++; boolean 반환 = false;
            while (!Flater && 종류() != '}') { if (반환) 실패("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int nûmer = 0; nûmer < 지역수; nûmer++) if (지역깊이[nûmer] == Djipte) 지역깊이[nûmer] = -1;
            Djipte--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int Net_wier = 분기(153);
            Djipte++; boolean 가 = 제어문(); Djipte--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(Net_wier, 코드크기); Djipte++; boolean 나 = 제어문(); Djipte--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(Net_wier, 코드크기); return false;
        }
        if (말받기("while")) {
            int Start = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            Djipte++; 제어문(); Djipte--; 잇기(분기(167), Start); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            Djipte++; 요구('('); if (종류() != ';') 대입(true); 요구(';');
            int Betingst = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (종류() != ')') 대입(false); 요구(')'); 잇기(분기(167), Betingst); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int nûmer = 0; nûmer < 지역수; nûmer++) if (지역깊이[nûmer] == Djipte) 지역깊이[nûmer] = -1;
            Djipte--; return false;
        }
        if (wurd(plak, "System")) { 화면출력(); return false; }
        if (종류() == 256 && plak + 1 < 토큰수 && (토큰종류[plak + 1] == '(' || 토큰종류[plak + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (wurd(plak, "int") || wurd(plak, "boolean") || wurd(plak, "char") || wurd(plak, "String")
            || wurd(plak, "FileInputStream") || wurd(plak, "FileOutputStream")) 실패("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Wearde) { if (출력크기 == Utkomst.length) 실패("class file too large"); else Utkomst[출력크기++] = Wearde & 255; }
    static void 출짧(int Wearde) { 출바(Wearde >> 8); 출바(Wearde); }
    static void 출정(int Wearde) { 출짧(Wearde >>> 16); 출짧(Wearde); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int nûmer = 0; nûmer < 상수크기; nûmer++) 출바(상수[nûmer]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int nûmer = 0; nûmer < 함수수; nûmer++) {
            출짧(함수권한[nûmer]); 출짧(함수명상수[nûmer]); 출짧(함수서술[nûmer]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[nûmer]); 출짧(128); 출짧(함수지역[nûmer]); 출정(함수길이[nûmer]);
            for (int 칸 = 0; 칸 < 함수길이[nûmer]; 칸++) 출바(코드[함수코드[nûmer] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Start() {
        if (Brûker.인수개수() == 1 && 자바도구.같음(Brûker.Arguminten(0), "-version")) {
            Brûker.Skriuwe("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (Brûker.인수개수() != 1) { Brûker.Skriuwe("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Namme(Bestânsnamme, Brûker.Arguminten(0));
        if (이름크기 < 6 || 이름크기 > 62 || Bestânsnamme[이름크기 - 5] != '.' || Bestânsnamme[이름크기 - 4] != 'j'
            || Bestânsnamme[이름크기 - 3] != 'a' || Bestânsnamme[이름크기 - 2] != 'v' || Bestânsnamme[이름크기 - 1] != 'a') {
            Brûker.Skriuwe("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = Brûker.파일읽기(Bestânsnamme, Boarne_koade);
        if (원문크기 < 0) { Brûker.Skriuwe("javac: cannot read source: "); 자바도구.수쓰기(원문크기); Brûker.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(Boarne_koade, 원문크기);
        if (원문크기 < 0) { Brûker.Skriuwe("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Flater) 선언읽기();
        if (!Flater) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) 실패("class name must match file name");
            for (int nûmer = 0; nûmer < 이름크기 - 5; nûmer++) if (Boarne_koade[토큰위치[클래스토큰] + nûmer] != Bestânsnamme[nûmer]) 실패("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Flater; 현재함수++) {
            plak = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; Djipte = 0;
            for (int nûmer = 0; nûmer < 함수인수수[현재함수]; nûmer++) 지역추가(함수인수이름[현재함수 * 16 + nûmer], 함수인수형[현재함수 * 16 + nûmer]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) 실패("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean Hiel_getal = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(Hiel_getal ? 3 : 1); 내보내기(Hiel_getal ? 172 : 176); }
            if (plak != 함수끝[현재함수]) 실패("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Flater) return 1;
        클래스쓰기(); if (Flater) return 1;
        Bestânsnamme[이름크기 - 4] = 'c'; Bestânsnamme[이름크기 - 3] = 'l'; Bestânsnamme[이름크기 - 2] = 'a';
        Bestânsnamme[이름크기 - 1] = 's'; Bestânsnamme[이름크기] = 's'; Bestânsnamme[이름크기 + 1] = 0;
        int ôfrin = Brûker.파일쓰기(Bestânsnamme, Utkomst, 출력크기);
        if (ôfrin < 0) { Brûker.Skriuwe("javac: cannot save class: "); 자바도구.수쓰기(ôfrin); Brûker.문자쓰기(10); return 1; }
        Brûker.Skriuwe("Compiled: "); for (int nûmer = 0; Bestânsnamme[nûmer] != 0; nûmer++) Brûker.문자쓰기(Bestânsnamme[nûmer]);
        Brûker.Skriuwe(" (JVM class version 49)\n"); return 0;
    }
}
