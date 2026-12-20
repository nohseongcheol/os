// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] Fonte = new int[16384], Exito = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Nomine_del_file = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, 위치, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean 오류;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, 깊이, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void 실패(String 이유) {
        if (!오류) {
            사용자.Scribe("javac error: "); 사용자.Scribe(이유);
            사용자.Scribe(" at line ");
            int rango = 1, 끝 = 위치 < 토큰수 ? 토큰위치[위치] : 원문크기;
            for (int numero = 0; numero < 끝; numero++) if (Fonte[numero] == 10) rango++;
            자바도구.수쓰기(rango); 사용자.문자쓰기(10);
        }
        오류 = true;
    }
    static boolean 글자(int Valor) { return 문자이름규칙.첫글자(Valor); }
    static boolean 숫자(int Valor) { return Valor >= '0' && Valor <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int numero = 0; numero < 토큰길이[가]; numero++) if (Fonte[토큰위치[가] + numero] != Fonte[토큰위치[나] + numero]) return false;
        return true;
    }
    static boolean verbo(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int numero = 0; numero < 말.length(); numero++) if (Fonte[토큰위치[토큰] + numero] != 말.charAt(numero)) return false;
        return true;
    }
    static int typo() { return 위치 < 토큰수 ? 토큰종류[위치] : 0; }
    static boolean 받기(int Valor) { if (typo() != Valor) return false; 위치++; return true; }
    static void 요구(int Valor) { if (!받기(Valor)) 실패("unexpected token"); }
    static boolean 말받기(String 말) { if (!verbo(위치, 말)) return false; 위치++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) 실패(말); }
    static int 식별자() {
        int resultato = 위치;
        if (typo() != 256) 실패("identifier required"); else 위치++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Exeque = 0;
        for (int numero = 0; numero <= 예약어.length(); numero++) {
            if (numero == 예약어.length() || 예약어.charAt(numero) == ' ') {
                boolean 같음 = numero - Exeque == 토큰길이[resultato];
                for (int 칸 = Exeque; 같음 && 칸 < numero; 칸++) if (예약어.charAt(칸) != Fonte[토큰위치[resultato] + 칸 - Exeque]) 같음 = false;
                if (같음) 실패("reserved word cannot be an identifier");
                Exeque = numero + 1;
            }
        }
        return resultato;
    }
    static void 자르기() {
        int numero = 0;
        while (numero < 원문크기 && !오류) {
            int Valor = Fonte[numero], Exeque = numero, typo = Valor;
            if (Valor == 32 || Valor == 9 || Valor == 10 || Valor == 13) { numero++; continue; }
            if (Valor == '/' && numero + 1 < 원문크기 && Fonte[numero + 1] == '/') {
                while (numero < 원문크기 && Fonte[numero] != 10) numero++;
                continue;
            }
            if (Valor == '/' && numero + 1 < 원문크기 && Fonte[numero + 1] == '*') {
                numero += 2;
                while (numero + 1 < 원문크기 && !(Fonte[numero] == '*' && Fonte[numero + 1] == '/')) numero++;
                if (numero + 1 >= 원문크기) { 실패("unterminated comment"); break; }
                numero += 2; continue;
            }
            if (글자(Valor)) { typo = 256; while (numero < 원문크기 && 문자이름규칙.이어진글자(Fonte[numero])) numero++; }
            else if (숫자(Valor)) { typo = 257; while (numero < 원문크기 && 숫자(Fonte[numero])) numero++; }
            else if (Valor == '"' || Valor == '\'') {
                typo = Valor == '"' ? 258 : 259; numero++;
                while (numero < 원문크기 && Fonte[numero] != Valor && Fonte[numero] != 10 && Fonte[numero] != 13) {
                    if (Fonte[numero] == '\\') numero++;
                    numero++;
                }
                if (numero >= 원문크기 || Fonte[numero] != Valor) { 실패("unterminated literal"); break; }
                numero++;
            } else {
                numero++;
                if (numero < 원문크기) {
                    int Sequente = Fonte[numero];
                    if (Valor == '=' && Sequente == '=') typo = 300;
                    if (Valor == '!' && Sequente == '=') typo = 301;
                    if (Valor == '<' && Sequente == '=') typo = 302;
                    if (Valor == '>' && Sequente == '=') typo = 303;
                    if (Valor == '&' && Sequente == '&') typo = 304;
                    if (Valor == '|' && Sequente == '|') typo = 305;
                    if (Valor == '+' && Sequente == '+') typo = 306;
                    if (Valor == '-' && Sequente == '-') typo = 307;
                    if (Valor == '+' && Sequente == '=') typo = 308;
                    if (Valor == '-' && Sequente == '=') typo = 309;
                    if (Valor == '*' && Sequente == '=') typo = 310;
                    if (Valor == '/' && Sequente == '=') typo = 311;
                    if (Valor == '%' && Sequente == '=') typo = 312;
                    if (typo >= 300) numero++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { 실패("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = typo; 토큰위치[토큰수] = Exeque; 토큰길이[토큰수++] = numero - Exeque;
        }
    }
    static void 상바(int Valor) {
        if (상수크기 == 상수.length) { 실패("constant pool too large"); return; }
        상수[상수크기++] = Valor & 255;
    }
    static void 상짧(int Valor) { 상바(Valor >> 8); 상바(Valor); }
    static int 상등록(int Exeque) {
        for (int numero = 1; numero < 상수수; numero++) {
            int 앞 = 상수위치[numero], longitude = (numero + 1 < 상수수 ? 상수위치[numero + 1] : Exeque) - 앞;
            if (longitude != 상수크기 - Exeque) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < longitude; 칸++) if (상수[앞 + 칸] != 상수[Exeque + 칸]) 같음 = false;
            if (같음) { 상수크기 = Exeque; return numero; }
        }
        if (상수수 == 상수위치.length) { 실패("too many constants"); return 0; }
        상수위치[상수수] = Exeque;
        return 상수수++;
    }
    static void 글추가(int Valor) {
        if (문자수 == 문자.length) { 실패("text too long"); return; }
        문자[문자수++] = Valor;
    }
    static void 말추가(String 말) { for (int numero = 0; numero < 말.length(); numero++) 글추가(말.charAt(numero)); }
    static int 문자상수() {
        int Exeque = 상수크기; 상바(1); 상짧(0);
        for (int numero = 0; numero < 문자수; numero++) {
            int Valor = 문자[numero];
            if (Valor > 0 && Valor < 128) 상바(Valor);
            else if (Valor < 2048) { 상바(192 | Valor >> 6); 상바(128 | Valor & 63); }
            else { 상바(224 | Valor >> 12); 상바(128 | Valor >> 6 & 63); 상바(128 | Valor & 63); }
        }
        if (오류) return 0;
        int longitude = 상수크기 - Exeque - 3;
        상수[Exeque + 1] = longitude >> 8; 상수[Exeque + 2] = longitude & 255;
        return 상등록(Exeque);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int numero = 0; numero < 토큰길이[토큰]; numero++) 글추가(Fonte[토큰위치[토큰] + numero]);
        return 문자상수();
    }
    static int 참조(int typo, int 가, int 나) {
        int Exeque = 상수크기; 상바(typo); 상짧(가);
        if (typo == 9 || typo == 10 || typo == 12) 상짧(나);
        return 상등록(Exeque);
    }
    static int 외부참조(int typo, String 소유, String Nomine, String 서술) {
        int 주인 = 참조(7, 말상수(소유), 0);
        int 이름수 = 말상수(Nomine), 형식수 = 말상수(서술);
        return 참조(typo, 주인, 참조(12, 이름수, 형식수));
    }
    static void 내보내기(int Valor) {
        if (코드크기 == 코드.length) { 실패("bytecode too large"); return; }
        코드[코드크기++] = Valor & 255;
    }
    static void Commando(int Valor, int Argumentos) { 내보내기(Valor); 내보내기(Argumentos >> 8); 내보내기(Argumentos); }
    static void 수상수(int Valor) {
        if (Valor >= -1 && Valor <= 5) { 내보내기(Valor + 3); return; }
        int Exeque = 상수크기; 상바(3); 상짧(Valor >>> 16); 상짧(Valor);
        Commando(19, 상등록(Exeque));
    }
    static int 분기(int Commando) { int resultato = 코드크기; Commando(Commando, 0); return resultato; }
    static void 잇기(int 분기, int 목표) {
        if (오류) return;
        int distantia = 목표 - 분기;
        if (distantia < -32768 || distantia > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { 실패("invalid branch"); return; }
        코드[분기 + 1] = distantia >> 8 & 255; 코드[분기 + 2] = distantia & 255;
    }
    static void 비교값(int Commando) {
        int 참 = 분기(Commando); 내보내기(3); int 끝 = 분기(167);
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
            if (verbo(위치, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) 실패("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = 참조(7, 토큰상수(클래스토큰), 0);
        부모상수 = 참조(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!오류 && typo() != '}') {
            if (함수수 == 32) { 실패("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int 함수 = 함수수++;
            함수권한[함수] = 접근 | 8;
            함수반환[함수] = 형식(); 함수이름[함수] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < 함수; 앞++) if (이름같음(함수이름[앞], 함수이름[함수])) 실패("duplicate method (overloading unsupported)");
            while (!오류 && typo() != ')') {
                int numero = 함수인수수[함수];
                if (numero == 16) { 실패("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) 실패("void parameter");
                함수인수형[함수 * 16 + numero] = 형; 함수인수이름[함수 * 16 + numero] = 식별자();
                함수인수수[함수]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!오류 && 받기(','));
            }
            함수본문[함수] = 위치; 요구('{');
            int 중첩 = 1;
            while (위치 < 토큰수 && 중첩 > 0) {
                if (typo() == '{') 중첩++;
                if (typo() == '}') 중첩--;
                위치++;
            }
            if (중첩 != 0) 실패("unclosed method body");
            함수끝[함수] = 위치;
            함수명상수[함수] = 토큰상수(함수이름[함수]);
            문자수 = 0; 글추가('(');
            for (int numero = 0; numero < 함수인수수[함수]; numero++) 형식추가(함수인수형[함수 * 16 + numero]);
            글추가(')'); 형식추가(함수반환[함수]); 함수서술[함수] = 문자상수();
        }
        요구('}'); if (위치 != 토큰수) 실패("extra input after class");
    }
    static int 지역찾기(int Nomine) {
        for (int numero = 지역수 - 1; numero >= 0; numero--) if (지역깊이[numero] >= 0 && 이름같음(지역이름[numero], Nomine)) return numero;
        실패("unknown variable"); return 0;
    }
    static int 지역추가(int Nomine, int 형) {
        for (int numero = 0; numero < 지역수; numero++) if (지역깊이[numero] >= 0 && 이름같음(지역이름[numero], Nomine)) 실패("duplicate local variable");
        if (지역수 == 128) { 실패("too many locals"); return 0; }
        지역이름[지역수] = Nomine; 지역형[지역수] = 형; 지역깊이[지역수] = 깊이;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int numero) { 내보내기(지역형[numero] <= 2 || 지역형[numero] == 5 ? 21 : 25); 내보내기(numero); }
    static void 지역쓰기(int numero) { 내보내기(지역형[numero] <= 2 || 지역형[numero] == 5 ? 54 : 58); 내보내기(numero); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) 실패("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Exeque = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Exeque < 끝 && !오류) {
            int Valor = Fonte[Exeque++];
            if (Valor == '\\') {
                if (Exeque == 끝) { 실패("invalid escape"); break; }
                Valor = Fonte[Exeque++];
                if (Valor == 'n') Valor = 10;
                else if (Valor == 'r') Valor = 13;
                else if (Valor == 't') Valor = 9;
                else if (Valor == 'b') Valor = 8;
                else if (Valor == 'f') Valor = 12;
                else if (Valor != '\\' && Valor != '"' && Valor != '\'') 실패("unsupported escape");
            }
            글추가(Valor);
        }
    }
    static int 정수읽기(int 토큰, boolean 음수) {
        if (토큰길이[토큰] > 1 && Fonte[토큰위치[토큰]] == '0') 실패("octal literals unsupported");
        int Valor = 0;
        for (int numero = 0; numero < 토큰길이[토큰]; numero++) {
            int 숫 = Fonte[토큰위치[토큰] + numero] - '0';
            if (Valor < -214748364 || Valor == -214748364 && 숫 > (음수 ? 8 : 7)) 실패("integer literal out of range");
            Valor = Valor * 10 - 숫;
        }
        return 음수 ? Valor : -Valor;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { 실패("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Commando(187, 참조(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) 실패("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Commando(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (typo() == 257) { 수상수(정수읽기(위치++, false)); return 1; }
        if (typo() == 258) { 문자읽기(위치++); Commando(19, 참조(8, 문자상수(), 0)); return 3; }
        if (typo() == 259) { 문자읽기(위치++); if (문자수 != 1) 실패("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, resultato = 0;
            if (말받기("Exito")) {
                소유 = "한국어/자체/Exito"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Scribe")) { 메서드 = "Scribe"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else 실패("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("longitude")) { 메서드 = "longitude"; 서술 = "(Ljava/lang/String;)I"; resultato = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; resultato = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; resultato = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; resultato = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; resultato = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; resultato = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; resultato = 3; }
                else 실패("unknown Korean text method");
            } else if (말받기("File")) {
                소유 = "한국어/자체/File"; 요구('.'); 가 = 3;
                if (말받기("Lege")) { 메서드 = "Lege"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; resultato = 3; }
                else if (말받기("Scribe")) { 메서드 = "Scribe"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else 실패("unknown Korean file method");
            } else if (말받기("Screen")) {
                소유 = "한국어/자체/Screen"; 요구('.');
                if (말받기("너비")) { 메서드 = "너비"; 서술 = "()I"; resultato = 1; }
                else if (말받기("높이")) { 메서드 = "높이"; 서술 = "()I"; resultato = 1; }
                else if (말받기("rectangulo")) { 메서드 = "rectangulo"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("Deler")) { 메서드 = "Deler"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else 실패("unknown Korean framebuffer method");
            } else 실패("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Commando(184, 외부참조(10, 소유, 메서드, 서술)); return resultato;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Commando(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Nomine = 식별자();
        if (받기('(')) {
            int 함수 = -1;
            for (int numero = 0; numero < 함수수; numero++) if (이름같음(Nomine, 함수이름[numero])) 함수 = numero;
            if (함수 < 0) { 실패("unknown static method"); return 0; }
            int numero = 0;
            while (!오류 && typo() != ')') {
                if (numero >= 함수인수수[함수]) { 실패("too many arguments"); break; }
                형확인(식(), 함수인수형[함수 * 16 + numero++]); if (!받기(',')) break;
            }
            요구(')'); if (numero != 함수인수수[함수]) 실패("argument count mismatch");
            Commando(184, 참조(10, 클래스상수, 참조(12, 함수명상수[함수], 함수서술[함수])));
            return 함수반환[함수];
        }
        int 지역 = 지역찾기(Nomine), 형 = 지역형[지역]; 지역읽기(지역);
        while (!오류) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Commando(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Commando(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Commando(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { 실패("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Commando(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { 실패("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (typo() == 257) 수상수(정수읽기(위치++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!오류 && (typo() == '*' || typo() == '/' || typo() == '%')) {
            int 부호 = typo(); 위치++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!오류 && (typo() == '+' || typo() == '-')) {
            int 부호 = typo(); 위치++; int frontiera = 코드크기, 뒤형 = 곱식();
            if (부호 == '+' && (형 == 3 || 뒤형 == 3)) { 결합(frontiera, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(부호 == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) 실패("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int frontiera, int 앞형, int 뒤형) {
        // 이미 계산한 sinistre 값을 먼저 append하도록 dextere 코드 앞에 생성 코드를 삽입한다.
        // dextere 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Commando(187, 참조(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Commando(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Commando(182, 붙임참조(앞형));
        if (오류) return;
        int longitude = 코드크기 - 끝;
        for (int numero = 0; numero < longitude; numero++) 삽입코드[numero] = 코드[끝 + numero];
        for (int numero = 끝 - 1; numero >= frontiera; numero--) 코드[numero + longitude] = 코드[numero];
        for (int numero = 0; numero < longitude; numero++) 코드[frontiera + numero] = 삽입코드[numero];
        Commando(182, 붙임참조(뒤형)); Commando(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!오류 && (typo() == '<' || typo() == '>' || typo() == 302 || typo() == 303)) {
            int 부호 = typo(); 위치++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!오류 && (typo() == 300 || typo() == 301)) {
            int 부호 = typo(); 위치++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) 실패("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!오류 && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!오류 && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (verbo(위치, "int") || verbo(위치, "boolean") || verbo(위치, "String") || verbo(위치, "char")
            || verbo(위치, "FileInputStream") || verbo(위치, "FileOutputStream")) {
            if (!선언허용) 실패("declaration not allowed here");
            int 형 = 형식(), Nomine = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Nomine, 형)); return;
        }
        int Nomine = 식별자(), 지역 = 지역찾기(Nomine);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (typo() >= 308 && typo() <= 312) {
            int 부호 = typo(); 위치++; 지역읽기(지역); int frontiera = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(frontiera, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (typo() == 306 || typo() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(typo() == 306 ? 1 : 255); 위치++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else 실패("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Commando(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = typo() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) 실패("unsupported print argument");
        Commando(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (오류) return false;
        if (깊이 > 32) { 실패("statement nesting too deep"); return false; }
        if (받기('{')) {
            깊이++; boolean 반환 = false;
            while (!오류 && typo() != '}') { if (반환) 실패("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int numero = 0; numero < 지역수; numero++) if (지역깊이[numero] == 깊이) 지역깊이[numero] = -1;
            깊이--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = typo() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int 거짓 = 분기(153);
            깊이++; boolean 가 = 제어문(); 깊이--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(거짓, 코드크기); 깊이++; boolean 나 = 제어문(); 깊이--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(거짓, 코드크기); return false;
        }
        if (말받기("while")) {
            int Exeque = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            깊이++; 제어문(); 깊이--; 잇기(분기(167), Exeque); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            깊이++; 요구('('); if (typo() != ';') 대입(true); 요구(';');
            int 조건 = 코드크기; if (typo() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (typo() != ')') 대입(false); 요구(')'); 잇기(분기(167), 조건); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int numero = 0; numero < 지역수; numero++) if (지역깊이[numero] == 깊이) 지역깊이[numero] = -1;
            깊이--; return false;
        }
        if (verbo(위치, "System")) { 화면출력(); return false; }
        if (typo() == 256 && 위치 + 1 < 토큰수 && (토큰종류[위치 + 1] == '(' || 토큰종류[위치 + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (verbo(위치, "int") || verbo(위치, "boolean") || verbo(위치, "char") || verbo(위치, "String")
            || verbo(위치, "FileInputStream") || verbo(위치, "FileOutputStream")) 실패("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Valor) { if (출력크기 == Exito.length) 실패("class file too large"); else Exito[출력크기++] = Valor & 255; }
    static void 출짧(int Valor) { 출바(Valor >> 8); 출바(Valor); }
    static void 출정(int Valor) { 출짧(Valor >>> 16); 출짧(Valor); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int numero = 0; numero < 상수크기; numero++) 출바(상수[numero]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int numero = 0; numero < 함수수; numero++) {
            출짧(함수권한[numero]); 출짧(함수명상수[numero]); 출짧(함수서술[numero]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[numero]); 출짧(128); 출짧(함수지역[numero]); 출정(함수길이[numero]);
            for (int 칸 = 0; 칸 < 함수길이[numero]; 칸++) 출바(코드[함수코드[numero] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Exeque() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Argumentos(0), "-version")) {
            사용자.Scribe("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() != 1) { 사용자.Scribe("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Nomine(Nomine_del_file, 사용자.Argumentos(0));
        if (이름크기 < 6 || 이름크기 > 62 || Nomine_del_file[이름크기 - 5] != '.' || Nomine_del_file[이름크기 - 4] != 'j'
            || Nomine_del_file[이름크기 - 3] != 'a' || Nomine_del_file[이름크기 - 2] != 'v' || Nomine_del_file[이름크기 - 1] != 'a') {
            사용자.Scribe("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = 사용자.파일읽기(Nomine_del_file, Fonte);
        if (원문크기 < 0) { 사용자.Scribe("javac: cannot read source: "); 자바도구.수쓰기(원문크기); 사용자.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(Fonte, 원문크기);
        if (원문크기 < 0) { 사용자.Scribe("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!오류) 선언읽기();
        if (!오류) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) 실패("class name must match file name");
            for (int numero = 0; numero < 이름크기 - 5; numero++) if (Fonte[토큰위치[클래스토큰] + numero] != Nomine_del_file[numero]) 실패("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !오류; 현재함수++) {
            위치 = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; 깊이 = 0;
            for (int numero = 0; numero < 함수인수수[현재함수]; numero++) 지역추가(함수인수이름[현재함수 * 16 + numero], 함수인수형[현재함수 * 16 + numero]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) 실패("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean numero_integre = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(numero_integre ? 3 : 1); 내보내기(numero_integre ? 172 : 176); }
            if (위치 != 함수끝[현재함수]) 실패("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (오류) return 1;
        클래스쓰기(); if (오류) return 1;
        Nomine_del_file[이름크기 - 4] = 'c'; Nomine_del_file[이름크기 - 3] = 'l'; Nomine_del_file[이름크기 - 2] = 'a';
        Nomine_del_file[이름크기 - 1] = 's'; Nomine_del_file[이름크기] = 's'; Nomine_del_file[이름크기 + 1] = 0;
        int resultato = 사용자.파일쓰기(Nomine_del_file, Exito, 출력크기);
        if (resultato < 0) { 사용자.Scribe("javac: cannot save class: "); 자바도구.수쓰기(resultato); 사용자.문자쓰기(10); return 1; }
        사용자.Scribe("Compiled: "); for (int numero = 0; Nomine_del_file[numero] != 0; numero++) 사용자.문자쓰기(Nomine_del_file[numero]);
        사용자.Scribe(" (JVM class version 49)\n"); return 0;
    }
}
