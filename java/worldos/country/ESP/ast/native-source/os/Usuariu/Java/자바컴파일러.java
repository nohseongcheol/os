// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java 소스 -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] FONTE = new int[16384], Salida = new int[16384], códigu = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] 상수 = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], Nome_del_ficheru = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, Posición, 코드크기, 상수크기, 상수수 = 1, 출력크기, 문자수;
    static boolean Fallu;
    static int 클래스토큰, 클래스상수, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, Fondura, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void fallu(String razón) {
        if (!Fallu) {
            Usuariu.Escritura("javac error: "); Usuariu.Escritura(razón);
            Usuariu.Escritura(" at line ");
            int Llinia = 1, 끝 = Posición < 토큰수 ? 토큰위치[Posición] : 원문크기;
            for (int 수 = 0; 수 < 끝; 수++) if (FONTE[수] == 10) Llinia++;
            자바도구.수쓰기(Llinia); Usuariu.문자쓰기(10);
        }
        Fallu = true;
    }
    static boolean 글자(int Valor) { return 문자이름규칙.첫글자(Valor); }
    static boolean 숫자(int Valor) { return Valor >= '0' && Valor <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int 수 = 0; 수 < 토큰길이[가]; 수++) if (FONTE[토큰위치[가] + 수] != FONTE[토큰위치[나] + 수]) return false;
        return true;
    }
    static boolean pallabra(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int 수 = 0; 수 < 말.length(); 수++) if (FONTE[토큰위치[토큰] + 수] != 말.charAt(수)) return false;
        return true;
    }
    static int clas() { return Posición < 토큰수 ? 토큰종류[Posición] : 0; }
    static boolean 받기(int Valor) { if (clas() != Valor) return false; Posición++; return true; }
    static void 요구(int Valor) { if (!받기(Valor)) fallu("unexpected token"); }
    static boolean 말받기(String 말) { if (!pallabra(Posición, 말)) return false; Posición++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) fallu(말); }
    static int 식별자() {
        int resultáu = Posición;
        if (clas() != 256) fallu("identifier required"); else Posición++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int Executar_2 = 0;
        for (int 수 = 0; 수 <= 예약어.length(); 수++) {
            if (수 == 예약어.length() || 예약어.charAt(수) == ' ') {
                boolean 같음 = 수 - Executar_2 == 토큰길이[resultáu];
                for (int 칸 = Executar_2; 같음 && 칸 < 수; 칸++) if (예약어.charAt(칸) != FONTE[토큰위치[resultáu] + 칸 - Executar_2]) 같음 = false;
                if (같음) fallu("reserved word cannot be an identifier");
                Executar_2 = 수 + 1;
            }
        }
        return resultáu;
    }
    static void 자르기() {
        int 수 = 0;
        while (수 < 원문크기 && !Fallu) {
            int Valor = FONTE[수], Executar_2 = 수, clas = Valor;
            if (Valor == 32 || Valor == 9 || Valor == 10 || Valor == 13) { 수++; continue; }
            if (Valor == '/' && 수 + 1 < 원문크기 && FONTE[수 + 1] == '/') {
                while (수 < 원문크기 && FONTE[수] != 10) 수++;
                continue;
            }
            if (Valor == '/' && 수 + 1 < 원문크기 && FONTE[수 + 1] == '*') {
                수 += 2;
                while (수 + 1 < 원문크기 && !(FONTE[수] == '*' && FONTE[수 + 1] == '/')) 수++;
                if (수 + 1 >= 원문크기) { fallu("unterminated comment"); break; }
                수 += 2; continue;
            }
            if (글자(Valor)) { clas = 256; while (수 < 원문크기 && 문자이름규칙.이어진글자(FONTE[수])) 수++; }
            else if (숫자(Valor)) { clas = 257; while (수 < 원문크기 && 숫자(FONTE[수])) 수++; }
            else if (Valor == '"' || Valor == '\'') {
                clas = Valor == '"' ? 258 : 259; 수++;
                while (수 < 원문크기 && FONTE[수] != Valor && FONTE[수] != 10 && FONTE[수] != 13) {
                    if (FONTE[수] == '\\') 수++;
                    수++;
                }
                if (수 >= 원문크기 || FONTE[수] != Valor) { fallu("unterminated literal"); break; }
                수++;
            } else {
                수++;
                if (수 < 원문크기) {
                    int Siguiente = FONTE[수];
                    if (Valor == '=' && Siguiente == '=') clas = 300;
                    if (Valor == '!' && Siguiente == '=') clas = 301;
                    if (Valor == '<' && Siguiente == '=') clas = 302;
                    if (Valor == '>' && Siguiente == '=') clas = 303;
                    if (Valor == '&' && Siguiente == '&') clas = 304;
                    if (Valor == '|' && Siguiente == '|') clas = 305;
                    if (Valor == '+' && Siguiente == '+') clas = 306;
                    if (Valor == '-' && Siguiente == '-') clas = 307;
                    if (Valor == '+' && Siguiente == '=') clas = 308;
                    if (Valor == '-' && Siguiente == '=') clas = 309;
                    if (Valor == '*' && Siguiente == '=') clas = 310;
                    if (Valor == '/' && Siguiente == '=') clas = 311;
                    if (Valor == '%' && Siguiente == '=') clas = 312;
                    if (clas >= 300) 수++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { fallu("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = clas; 토큰위치[토큰수] = Executar_2; 토큰길이[토큰수++] = 수 - Executar_2;
        }
    }
    static void 상바(int Valor) {
        if (상수크기 == 상수.length) { fallu("constant pool too large"); return; }
        상수[상수크기++] = Valor & 255;
    }
    static void 상짧(int Valor) { 상바(Valor >> 8); 상바(Valor); }
    static int 상등록(int Executar_2) {
        for (int 수 = 1; 수 < 상수수; 수++) {
            int 앞 = 상수위치[수], llonxitú = (수 + 1 < 상수수 ? 상수위치[수 + 1] : Executar_2) - 앞;
            if (llonxitú != 상수크기 - Executar_2) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < llonxitú; 칸++) if (상수[앞 + 칸] != 상수[Executar_2 + 칸]) 같음 = false;
            if (같음) { 상수크기 = Executar_2; return 수; }
        }
        if (상수수 == 상수위치.length) { fallu("too many constants"); return 0; }
        상수위치[상수수] = Executar_2;
        return 상수수++;
    }
    static void 글추가(int Valor) {
        if (문자수 == 문자.length) { fallu("text too long"); return; }
        문자[문자수++] = Valor;
    }
    static void 말추가(String 말) { for (int 수 = 0; 수 < 말.length(); 수++) 글추가(말.charAt(수)); }
    static int 문자상수() {
        int Executar_2 = 상수크기; 상바(1); 상짧(0);
        for (int 수 = 0; 수 < 문자수; 수++) {
            int Valor = 문자[수];
            if (Valor > 0 && Valor < 128) 상바(Valor);
            else if (Valor < 2048) { 상바(192 | Valor >> 6); 상바(128 | Valor & 63); }
            else { 상바(224 | Valor >> 12); 상바(128 | Valor >> 6 & 63); 상바(128 | Valor & 63); }
        }
        if (Fallu) return 0;
        int llonxitú = 상수크기 - Executar_2 - 3;
        상수[Executar_2 + 1] = llonxitú >> 8; 상수[Executar_2 + 2] = llonxitú & 255;
        return 상등록(Executar_2);
    }
    static int 말상수(String 말) { 문자수 = 0; 말추가(말); return 문자상수(); }
    static int 토큰상수(int 토큰) {
        문자수 = 0;
        for (int 수 = 0; 수 < 토큰길이[토큰]; 수++) 글추가(FONTE[토큰위치[토큰] + 수]);
        return 문자상수();
    }
    static int Referencia(int clas, int 가, int 나) {
        int Executar_2 = 상수크기; 상바(clas); 상짧(가);
        if (clas == 9 || clas == 10 || clas == 12) 상짧(나);
        return 상등록(Executar_2);
    }
    static int 외부참조(int clas, String 소유, String Nome, String 서술) {
        int 주인 = Referencia(7, 말상수(소유), 0);
        int 이름수 = 말상수(Nome), 형식수 = 말상수(서술);
        return Referencia(clas, 주인, Referencia(12, 이름수, 형식수));
    }
    static void 내보내기(int Valor) {
        if (코드크기 == códigu.length) { fallu("bytecode too large"); return; }
        códigu[코드크기++] = Valor & 255;
    }
    static void Comandu(int Valor, int Argumentu) { 내보내기(Valor); 내보내기(Argumentu >> 8); 내보내기(Argumentu); }
    static void 수상수(int Valor) {
        if (Valor >= -1 && Valor <= 5) { 내보내기(Valor + 3); return; }
        int Executar_2 = 상수크기; 상바(3); 상짧(Valor >>> 16); 상짧(Valor);
        Comandu(19, 상등록(Executar_2));
    }
    static int 분기(int Comandu) { int resultáu = 코드크기; Comandu(Comandu, 0); return resultáu; }
    static void 잇기(int 분기, int tantu) {
        if (Fallu) return;
        int Distancia = tantu - 분기;
        if (Distancia < -32768 || Distancia > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { fallu("invalid branch"); return; }
        códigu[분기 + 1] = Distancia >> 8 & 255; códigu[분기 + 2] = Distancia & 255;
    }
    static void 비교값(int Comandu) {
        int Verdaderu = 분기(Comandu); 내보내기(3); int 끝 = 분기(167);
        잇기(Verdaderu, 코드크기); 내보내기(4); 잇기(끝, 코드크기);
    }
    static int 형식() {
        if (말받기("void")) return 0;
        if (말받기("int")) return 1;
        if (말받기("boolean")) return 2;
        if (말받기("char")) return 5;
        if (말받기("FileInputStream")) return 6;
        if (말받기("FileOutputStream")) return 7;
        if (말받기("String")) { if (받기('[')) { 요구(']'); return 4; } return 3; }
        fallu("supported types: int, boolean, String, String[] and void"); return 0;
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
    // 제한형 컴파일러의 throws 선언. 예외 처리 본문은 agospiu javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        fallu("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (pallabra(Posición, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) fallu("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        클래스상수 = Referencia(7, 토큰상수(클래스토큰), 0);
        부모상수 = Referencia(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!Fallu && clas() != '}') {
            if (함수수 == 32) { fallu("too many methods"); break; }
            int 접근 = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int Función = 함수수++;
            함수권한[Función] = 접근 | 8;
            함수반환[Función] = 형식(); 함수이름[Función] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < Función; 앞++) if (이름같음(함수이름[앞], 함수이름[Función])) fallu("duplicate method (overloading unsupported)");
            while (!Fallu && clas() != ')') {
                int 수 = 함수인수수[Función];
                if (수 == 16) { fallu("too many parameters"); break; }
                int 형 = 형식(); if (형 == 0) fallu("void parameter");
                함수인수형[Función * 16 + 수] = 형; 함수인수이름[Función * 16 + 수] = 식별자();
                함수인수수[Función]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!Fallu && 받기(','));
            }
            함수본문[Función] = Posición; 요구('{');
            int 중첩 = 1;
            while (Posición < 토큰수 && 중첩 > 0) {
                if (clas() == '{') 중첩++;
                if (clas() == '}') 중첩--;
                Posición++;
            }
            if (중첩 != 0) fallu("unclosed method body");
            함수끝[Función] = Posición;
            함수명상수[Función] = 토큰상수(함수이름[Función]);
            문자수 = 0; 글추가('(');
            for (int 수 = 0; 수 < 함수인수수[Función]; 수++) 형식추가(함수인수형[Función * 16 + 수]);
            글추가(')'); 형식추가(함수반환[Función]); 함수서술[Función] = 문자상수();
        }
        요구('}'); if (Posición != 토큰수) fallu("extra input after class");
    }
    static int 지역찾기(int Nome) {
        for (int 수 = 지역수 - 1; 수 >= 0; 수--) if (지역깊이[수] >= 0 && 이름같음(지역이름[수], Nome)) return 수;
        fallu("unknown variable"); return 0;
    }
    static int 지역추가(int Nome, int 형) {
        for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] >= 0 && 이름같음(지역이름[수], Nome)) fallu("duplicate local variable");
        if (지역수 == 128) { fallu("too many locals"); return 0; }
        지역이름[지역수] = Nome; 지역형[지역수] = 형; 지역깊이[지역수] = Fondura;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int 수) { 내보내기(지역형[수] <= 2 || 지역형[수] == 5 ? 21 : 25); 내보내기(수); }
    static void 지역쓰기(int 수) { 내보내기(지역형[수] <= 2 || 지역형[수] == 5 ? 54 : 58); 내보내기(수); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) fallu("type mismatch"); }
    static void 문자읽기(int 토큰) {
        문자수 = 0; int Executar_2 = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (Executar_2 < 끝 && !Fallu) {
            int Valor = FONTE[Executar_2++];
            if (Valor == '\\') {
                if (Executar_2 == 끝) { fallu("invalid escape"); break; }
                Valor = FONTE[Executar_2++];
                if (Valor == 'n') Valor = 10;
                else if (Valor == 'r') Valor = 13;
                else if (Valor == 't') Valor = 9;
                else if (Valor == 'b') Valor = 8;
                else if (Valor == 'f') Valor = 12;
                else if (Valor != '\\' && Valor != '"' && Valor != '\'') fallu("unsupported escape");
            }
            글추가(Valor);
        }
    }
    static int 정수읽기(int 토큰, boolean Negativu) {
        if (토큰길이[토큰] > 1 && FONTE[토큰위치[토큰]] == '0') fallu("octal literals unsupported");
        int Valor = 0;
        for (int 수 = 0; 수 < 토큰길이[토큰]; 수++) {
            int 숫 = FONTE[토큰위치[토큰] + 수] - '0';
            if (Valor < -214748364 || Valor == -214748364 && 숫 > (Negativu ? 8 : 7)) fallu("integer literal out of range");
            Valor = Valor * 10 - 숫;
        }
        return Negativu ? Valor : -Valor;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = 형식();
            if (형 != 6 && 형 != 7) { fallu("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            Comandu(187, Referencia(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(식(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) fallu("input stream constructor arguments"); 형확인(식(), 2); 이어 = true; }
            요구(')');
            Comandu(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = 식(); 요구(')'); return 형; }
        if (clas() == 257) { 수상수(정수읽기(Posición++, false)); return 1; }
        if (clas() == 258) { 문자읽기(Posición++); Comandu(19, Referencia(8, 문자상수(), 0)); return 3; }
        if (clas() == 259) { 문자읽기(Posición++); if (문자수 != 1) fallu("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, resultáu = 0;
            if (말받기("Salida")) {
                소유 = "한국어/자체/Salida"; 요구('.');
                if (말받기("줄쓰기")) { 메서드 = "줄쓰기"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("Escritura")) { 메서드 = "Escritura"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else fallu("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("llonxitú")) { 메서드 = "llonxitú"; 서술 = "(Ljava/lang/String;)I"; resultáu = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; resultáu = 1; }
                else if (말받기("정수읽기")) { 메서드 = "정수읽기"; 서술 = "(Ljava/lang/String;)I"; resultáu = 1; }
                else if (말받기("정수쓰기")) { 메서드 = "정수쓰기"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; resultáu = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; resultáu = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; resultáu = 3; }
                else if (말받기("자르기")) { 메서드 = "자르기"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; resultáu = 3; }
                else fallu("unknown Korean text method");
            } else if (말받기("Ficheru")) {
                소유 = "한국어/자체/Ficheru"; 요구('.'); 가 = 3;
                if (말받기("Llectura")) { 메서드 = "Llectura"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; resultáu = 3; }
                else if (말받기("Escritura")) { 메서드 = "Escritura"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else fallu("unknown Korean file method");
            } else if (말받기("Pantalla")) {
                소유 = "한국어/자체/Pantalla"; 요구('.');
                if (말받기("anchor")) { 메서드 = "anchor"; 서술 = "()I"; resultáu = 1; }
                else if (말받기("altor")) { 메서드 = "altor"; 서술 = "()I"; resultáu = 1; }
                else if (말받기("rectángulu")) { 메서드 = "rectángulu"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else fallu("unknown Korean framebuffer method");
            } else fallu("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(식(), 가);
            if (나 != 0) { 요구(','); 형확인(식(), 나); }
            if (다 != 0) { 요구(','); 형확인(식(), 다); }
            if (라 != 0) { 요구(','); 형확인(식(), 라); }
            if (마 != 0) { 요구(','); 형확인(식(), 마); }
            요구(')'); Comandu(184, 외부참조(10, 소유, 메서드, 서술)); return resultáu;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(식(), 3); 요구(')');
            Comandu(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int Nome = 식별자();
        if (받기('(')) {
            int Función = -1;
            for (int 수 = 0; 수 < 함수수; 수++) if (이름같음(Nome, 함수이름[수])) Función = 수;
            if (Función < 0) { fallu("unknown static method"); return 0; }
            int 수 = 0;
            while (!Fallu && clas() != ')') {
                if (수 >= 함수인수수[Función]) { fallu("too many arguments"); break; }
                형확인(식(), 함수인수형[Función * 16 + 수++]); if (!받기(',')) break;
            }
            요구(')'); if (수 != 함수인수수[Función]) fallu("argument count mismatch");
            Comandu(184, Referencia(10, 클래스상수, Referencia(12, 함수명상수[Función], 함수서술[Función])));
            return 함수반환[Función];
        }
        int 지역 = 지역찾기(Nome), 형 = 지역형[지역]; 지역읽기(지역);
        while (!Fallu) {
            if (받기('[')) { 형확인(형, 4); 형확인(식(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); Comandu(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); Comandu(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(식(), 1); 요구(')'); Comandu(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { fallu("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); Comandu(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { fallu("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (clas() == 257) 수상수(정수읽기(Posición++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!Fallu && (clas() == '*' || clas() == '/' || clas() == '%')) {
            int 부호 = clas(); Posición++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(부호 == '*' ? 104 : 부호 == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!Fallu && (clas() == '+' || clas() == '-')) {
            int 부호 = clas(); Posición++; int 경계 = 코드크기, 뒤형 = 곱식();
            if (부호 == '+' && (형 == 3 || 뒤형 == 3)) { 결합(경계, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(부호 == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) fallu("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int 경계, int 앞형, int 뒤형) {
        // 이미 계산한 izquierdu 값을 먼저 append하도록 derechu códigu 앞에 생성 코드를 삽입한다.
        // derechu 식 내부의 상대 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        Comandu(187, Referencia(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        Comandu(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); Comandu(182, 붙임참조(앞형));
        if (Fallu) return;
        int llonxitú = 코드크기 - 끝;
        for (int 수 = 0; 수 < llonxitú; 수++) 삽입코드[수] = códigu[끝 + 수];
        for (int 수 = 끝 - 1; 수 >= 경계; 수--) códigu[수 + llonxitú] = códigu[수];
        for (int 수 = 0; 수 < llonxitú; 수++) códigu[경계 + 수] = 삽입코드[수];
        Comandu(182, 붙임참조(뒤형)); Comandu(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!Fallu && (clas() == '<' || clas() == '>' || clas() == 302 || clas() == 303)) {
            int 부호 = clas(); Posición++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(부호 == '<' ? 161 : 부호 == '>' ? 163 : 부호 == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!Fallu && (clas() == 300 || clas() == 301)) {
            int 부호 = clas(); Posición++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) fallu("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (부호 == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!Fallu && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(3); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int 식() {
        int 형 = 논리곱();
        while (!Fallu && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); 잇기(가, 코드크기); 잇기(나, 코드크기); 내보내기(4); 잇기(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (pallabra(Posición, "int") || pallabra(Posición, "boolean") || pallabra(Posición, "String") || pallabra(Posición, "char")
            || pallabra(Posición, "FileInputStream") || pallabra(Posición, "FileOutputStream")) {
            if (!선언허용) fallu("declaration not allowed here");
            int 형 = 형식(), Nome = 식별자(); 요구('='); 형확인(식(), 형);
            지역쓰기(지역추가(Nome, 형)); return;
        }
        int Nome = 식별자(), 지역 = 지역찾기(Nome);
        if (받기('=')) { 형확인(식(), 지역형[지역]); 지역쓰기(지역); }
        else if (clas() >= 308 && clas() <= 312) {
            int 부호 = clas(); Posición++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = 식();
            if (부호 == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(부호 == 308 ? 96 : 부호 == 309 ? 100 : 부호 == 310 ? 104 : 부호 == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (clas() == 306 || clas() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(clas() == 306 ? 1 : 255); Posición++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else fallu("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        Comandu(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = clas() == ')';
        int 형 = 빈인수 ? 0 : 식(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) fallu("unsupported print argument");
        Comandu(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean 문장() {
        if (Fallu) return false;
        if (Fondura > 32) { fallu("statement nesting too deep"); return false; }
        if (받기('{')) {
            Fondura++; boolean 반환 = false;
            while (!Fallu && clas() != '}') { if (반환) fallu("unreachable statement"); 반환 = 문장(); }
            요구('}'); for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] == Fondura) 지역깊이[수] = -1;
            Fondura--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = clas() == ';' ? 0 : 식(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(식(), 2); 요구(')'); int Falsu = 분기(153);
            Fondura++; boolean 가 = 제어문(); Fondura--;
            if (말받기("else")) { int 끝 = 분기(167); 잇기(Falsu, 코드크기); Fondura++; boolean 나 = 제어문(); Fondura--; 잇기(끝, 코드크기); return 가 && 나; }
            잇기(Falsu, 코드크기); return false;
        }
        if (말받기("while")) {
            int Executar_2 = 코드크기; 요구('('); 형확인(식(), 2); 요구(')'); int 끝 = 분기(153);
            Fondura++; 제어문(); Fondura--; 잇기(분기(167), Executar_2); 잇기(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            Fondura++; 요구('('); if (clas() != ';') 대입(true); 요구(';');
            int condición = 코드크기; if (clas() == ';') 내보내기(4); else 형확인(식(), 2); 요구(';');
            int 끝 = 분기(153), 본문 = 분기(167), 갱신 = 코드크기;
            if (clas() != ')') 대입(false); 요구(')'); 잇기(분기(167), condición); 잇기(본문, 코드크기);
            제어문(); 잇기(분기(167), 갱신); 잇기(끝, 코드크기);
            for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] == Fondura) 지역깊이[수] = -1;
            Fondura--; return false;
        }
        if (pallabra(Posición, "System")) { 화면출력(); return false; }
        if (clas() == 256 && Posición + 1 < 토큰수 && (토큰종류[Posición + 1] == '(' || 토큰종류[Posición + 1] == '.')) {
            int 형 = 식(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean 제어문() {
        if (pallabra(Posición, "int") || pallabra(Posición, "boolean") || pallabra(Posición, "char") || pallabra(Posición, "String")
            || pallabra(Posición, "FileInputStream") || pallabra(Posición, "FileOutputStream")) fallu("local declaration requires braces");
        return 문장();
    }
    static void 출바(int Valor) { if (출력크기 == Salida.length) fallu("class file too large"); else Salida[출력크기++] = Valor & 255; }
    static void 출짧(int Valor) { 출바(Valor >> 8); 출바(Valor); }
    static void 출정(int Valor) { 출짧(Valor >>> 16); 출짧(Valor); }
    static void 클래스쓰기() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int 수 = 0; 수 < 상수크기; 수++) 출바(상수[수]);
        출짧(0x21); 출짧(클래스상수); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int 수 = 0; 수 < 함수수; 수++) {
            출짧(함수권한[수]); 출짧(함수명상수[수]); 출짧(함수서술[수]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[수]); 출짧(128); 출짧(함수지역[수]); 출정(함수길이[수]);
            for (int 칸 = 0; 칸 < 함수길이[수]; 칸++) 출바(códigu[함수코드[수] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int Executar_2() {
        if (Usuariu.인수개수() == 1 && 자바도구.같음(Usuariu.Argumentu(0), "-version")) {
            Usuariu.Escritura("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (Usuariu.인수개수() != 1) { Usuariu.Escritura("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.Nome(Nome_del_ficheru, Usuariu.Argumentu(0));
        if (이름크기 < 6 || 이름크기 > 62 || Nome_del_ficheru[이름크기 - 5] != '.' || Nome_del_ficheru[이름크기 - 4] != 'j'
            || Nome_del_ficheru[이름크기 - 3] != 'a' || Nome_del_ficheru[이름크기 - 2] != 'v' || Nome_del_ficheru[이름크기 - 1] != 'a') {
            Usuariu.Escritura("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = Usuariu.파일읽기(Nome_del_ficheru, FONTE);
        if (원문크기 < 0) { Usuariu.Escritura("javac: cannot read source: "); 자바도구.수쓰기(원문크기); Usuariu.문자쓰기(10); return 1; }
        원문크기 = 자바도구.원문해독(FONTE, 원문크기);
        if (원문크기 < 0) { Usuariu.Escritura("javac error: invalid UTF-8 source\n"); return 1; }
        자르기(); if (!Fallu) 선언읽기();
        if (!Fallu) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) fallu("class name must match file name");
            for (int 수 = 0; 수 < 이름크기 - 5; 수++) if (FONTE[토큰위치[클래스토큰] + 수] != Nome_del_ficheru[수]) fallu("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !Fallu; 현재함수++) {
            Posición = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; Fondura = 0;
            for (int 수 = 0; 수 < 함수인수수[현재함수]; 수++) 지역추가(함수인수이름[현재함수 * 16 + 수], 함수인수형[현재함수 * 16 + 수]);
            boolean 반환 = 문장();
            if (!반환 && 함수반환[현재함수] != 0) fallu("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean númberu_enteru = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(númberu_enteru ? 3 : 1); 내보내기(númberu_enteru ? 172 : 176); }
            if (Posición != 함수끝[현재함수]) fallu("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (Fallu) return 1;
        클래스쓰기(); if (Fallu) return 1;
        Nome_del_ficheru[이름크기 - 4] = 'c'; Nome_del_ficheru[이름크기 - 3] = 'l'; Nome_del_ficheru[이름크기 - 2] = 'a';
        Nome_del_ficheru[이름크기 - 1] = 's'; Nome_del_ficheru[이름크기] = 's'; Nome_del_ficheru[이름크기 + 1] = 0;
        int resultáu = Usuariu.파일쓰기(Nome_del_ficheru, Salida, 출력크기);
        if (resultáu < 0) { Usuariu.Escritura("javac: cannot save class: "); 자바도구.수쓰기(resultáu); Usuariu.문자쓰기(10); return 1; }
        Usuariu.Escritura("Compiled: "); for (int 수 = 0; Nome_del_ficheru[수] != 0; 수++) Usuariu.문자쓰기(Nome_del_ficheru[수]);
        Usuariu.Escritura(" (JVM class version 49)\n"); return 0;
    }
}
