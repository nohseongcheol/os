// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java eejeejetülein_wunu_ulia -> 표준 버전 49 class 컴파일러. */
public final class 자바컴파일러 {
    static int[] eejeejetülein = new int[16384], 출력 = new int[16384], 코드 = new int[4096];
    static int[] 토큰종류 = new int[2048], 토큰위치 = new int[2048], 토큰길이 = new int[2048];
    static int[] waneepiajutu_ajutuu = new int[4096], 상수위치 = new int[512];
    static int[] 문자 = new int[512], 파일명 = new int[64];
    static int[] 삽입코드 = new int[16];
    static int 원문크기, 토큰수, 위치, 코드크기, 상수크기, 상수수 = 1, 출력크기, jeerü_akaliaa;
    static boolean ajachitia;
    static int 클래스토큰, akotchijuushi_waneepiajutu, 부모상수, 코드상수;
    static int[] 함수이름 = new int[32], 함수반환 = new int[32], 함수인수수 = new int[32];
    static int[] 함수인수이름 = new int[512], 함수인수형 = new int[512];
    static int[] 함수본문 = new int[32], 함수끝 = new int[32], 함수코드 = new int[32];
    static int[] 함수길이 = new int[32], 함수지역 = new int[32], 함수명상수 = new int[32], 함수서술 = new int[32];
    static int[] 함수권한 = new int[32];
    static int 함수수, 현재함수, 지역수, 깊이, 식깊이;
    static int[] 지역이름 = new int[128], 지역형 = new int[128], 지역깊이 = new int[128];

    static void ajachitia_ajutuu(String 이유) {
        if (!ajachitia) {
            ka_yataayakalü.ashajaa("javac error: "); ka_yataayakalü.ashajaa(이유);
            ka_yataayakalü.ashajaa(" at line ");
            int liinia = 1, 끝 = 위치 < 토큰수 ? 토큰위치[위치] : 원문크기;
            for (int 수 = 0; 수 < 끝; 수++) if (eejeejetülein[수] == 10) liinia++;
            자바도구.수쓰기(liinia); ka_yataayakalü.ashajaa_jeerü_ajutuu(10);
        }
        ajachitia = true;
    }
    static boolean jeerü_ajutuu(int ajutuu) { return 문자이름규칙.첫글자(ajutuu); }
    static boolean 숫자(int ajutuu) { return ajutuu >= '0' && ajutuu <= '9'; }
    static boolean 이름같음(int 가, int 나) {
        if (가 < 0 || 나 < 0 || 가 >= 토큰수 || 나 >= 토큰수 || 토큰길이[가] != 토큰길이[나]) return false;
        for (int 수 = 0; 수 < 토큰길이[가]; 수++) if (eejeejetülein[토큰위치[가] + 수] != eejeejetülein[토큰위치[나] + 수]) return false;
        return true;
    }
    static boolean 단어(int 토큰, String 말) {
        if (토큰 < 0 || 토큰 >= 토큰수 || 토큰길이[토큰] != 말.length()) return false;
        for (int 수 = 0; 수 < 말.length(); 수++) if (eejeejetülein[토큰위치[토큰] + 수] != 말.charAt(수)) return false;
        return true;
    }
    static int 종류() { return 위치 < 토큰수 ? 토큰종류[위치] : 0; }
    static boolean 받기(int ajutuu) { if (종류() != ajutuu) return false; 위치++; return true; }
    static void 요구(int ajutuu) { if (!받기(ajutuu)) ajachitia_ajutuu("unexpected token"); }
    static boolean 말받기(String 말) { if (!단어(위치, 말)) return false; 위치++; return true; }
    static void 말요구(String 말) { if (!말받기(말)) ajachitia_ajutuu(말); }
    static int 식별자() {
        int 결과 = 위치;
        if (종류() != 256) ajachitia_ajutuu("identifier required"); else 위치++;
        String 예약어 = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int 시작 = 0;
        for (int 수 = 0; 수 <= 예약어.length(); 수++) {
            if (수 == 예약어.length() || 예약어.charAt(수) == ' ') {
                boolean 같음 = 수 - 시작 == 토큰길이[결과];
                for (int 칸 = 시작; 같음 && 칸 < 수; 칸++) if (예약어.charAt(칸) != eejeejetülein[토큰위치[결과] + 칸 - 시작]) 같음 = false;
                if (같음) ajachitia_ajutuu("reserved word cannot be an identifier");
                시작 = 수 + 1;
            }
        }
        return 결과;
    }
    static void ajaletaa_ajutuu() {
        int 수 = 0;
        while (수 < 원문크기 && !ajachitia) {
            int ajutuu = eejeejetülein[수], 시작 = 수, 종류 = ajutuu;
            if (ajutuu == 32 || ajutuu == 9 || ajutuu == 10 || ajutuu == 13) { 수++; continue; }
            if (ajutuu == '/' && 수 + 1 < 원문크기 && eejeejetülein[수 + 1] == '/') {
                while (수 < 원문크기 && eejeejetülein[수] != 10) 수++;
                continue;
            }
            if (ajutuu == '/' && 수 + 1 < 원문크기 && eejeejetülein[수 + 1] == '*') {
                수 += 2;
                while (수 + 1 < 원문크기 && !(eejeejetülein[수] == '*' && eejeejetülein[수 + 1] == '/')) 수++;
                if (수 + 1 >= 원문크기) { ajachitia_ajutuu("unterminated comment"); break; }
                수 += 2; continue;
            }
            if (jeerü_ajutuu(ajutuu)) { 종류 = 256; while (수 < 원문크기 && 문자이름규칙.이어진글자(eejeejetülein[수])) 수++; }
            else if (숫자(ajutuu)) { 종류 = 257; while (수 < 원문크기 && 숫자(eejeejetülein[수])) 수++; }
            else if (ajutuu == '"' || ajutuu == '\'') {
                종류 = ajutuu == '"' ? 258 : 259; 수++;
                while (수 < 원문크기 && eejeejetülein[수] != ajutuu && eejeejetülein[수] != 10 && eejeejetülein[수] != 13) {
                    if (eejeejetülein[수] == '\\') 수++;
                    수++;
                }
                if (수 >= 원문크기 || eejeejetülein[수] != ajutuu) { ajachitia_ajutuu("unterminated literal"); break; }
                수++;
            } else {
                수++;
                if (수 < 원문크기) {
                    int 다음 = eejeejetülein[수];
                    if (ajutuu == '=' && 다음 == '=') 종류 = 300;
                    if (ajutuu == '!' && 다음 == '=') 종류 = 301;
                    if (ajutuu == '<' && 다음 == '=') 종류 = 302;
                    if (ajutuu == '>' && 다음 == '=') 종류 = 303;
                    if (ajutuu == '&' && 다음 == '&') 종류 = 304;
                    if (ajutuu == '|' && 다음 == '|') 종류 = 305;
                    if (ajutuu == '+' && 다음 == '+') 종류 = 306;
                    if (ajutuu == '-' && 다음 == '-') 종류 = 307;
                    if (ajutuu == '+' && 다음 == '=') 종류 = 308;
                    if (ajutuu == '-' && 다음 == '=') 종류 = 309;
                    if (ajutuu == '*' && 다음 == '=') 종류 = 310;
                    if (ajutuu == '/' && 다음 == '=') 종류 = 311;
                    if (ajutuu == '%' && 다음 == '=') 종류 = 312;
                    if (종류 >= 300) 수++;
                }
            }
            if (토큰수 == 토큰종류.length - 1) { ajachitia_ajutuu("too many tokens (2047 maximum)"); break; }
            토큰종류[토큰수] = 종류; 토큰위치[토큰수] = 시작; 토큰길이[토큰수++] = 수 - 시작;
        }
    }
    static void ashajaa_waneepiajutu_waai(int ajutuu) {
        if (상수크기 == waneepiajutu_ajutuu.length) { ajachitia_ajutuu("constant pool too large"); return; }
        waneepiajutu_ajutuu[상수크기++] = ajutuu & 255;
    }
    static void 상짧(int ajutuu) { ashajaa_waneepiajutu_waai(ajutuu >> 8); ashajaa_waneepiajutu_waai(ajutuu); }
    static int 상등록(int 시작) {
        for (int 수 = 1; 수 < 상수수; 수++) {
            int 앞 = 상수위치[수], akaliaa_ajutuu = (수 + 1 < 상수수 ? 상수위치[수 + 1] : 시작) - 앞;
            if (akaliaa_ajutuu != 상수크기 - 시작) continue;
            boolean 같음 = true;
            for (int 칸 = 0; 칸 < akaliaa_ajutuu; 칸++) if (waneepiajutu_ajutuu[앞 + 칸] != waneepiajutu_ajutuu[시작 + 칸]) 같음 = false;
            if (같음) { 상수크기 = 시작; return 수; }
        }
        if (상수수 == 상수위치.length) { ajachitia_ajutuu("too many constants"); return 0; }
        상수위치[상수수] = 시작;
        return 상수수++;
    }
    static void 글추가(int ajutuu) {
        if (jeerü_akaliaa == 문자.length) { ajachitia_ajutuu("text too long"); return; }
        문자[jeerü_akaliaa++] = ajutuu;
    }
    static void 말추가(String 말) { for (int 수 = 0; 수 < 말.length(); 수++) 글추가(말.charAt(수)); }
    static int jeerü_waneepiajutu() {
        int 시작 = 상수크기; ashajaa_waneepiajutu_waai(1); 상짧(0);
        for (int 수 = 0; 수 < jeerü_akaliaa; 수++) {
            int ajutuu = 문자[수];
            if (ajutuu > 0 && ajutuu < 128) ashajaa_waneepiajutu_waai(ajutuu);
            else if (ajutuu < 2048) { ashajaa_waneepiajutu_waai(192 | ajutuu >> 6); ashajaa_waneepiajutu_waai(128 | ajutuu & 63); }
            else { ashajaa_waneepiajutu_waai(224 | ajutuu >> 12); ashajaa_waneepiajutu_waai(128 | ajutuu >> 6 & 63); ashajaa_waneepiajutu_waai(128 | ajutuu & 63); }
        }
        if (ajachitia) return 0;
        int akaliaa_ajutuu = 상수크기 - 시작 - 3;
        waneepiajutu_ajutuu[시작 + 1] = akaliaa_ajutuu >> 8; waneepiajutu_ajutuu[시작 + 2] = akaliaa_ajutuu & 255;
        return 상등록(시작);
    }
    static int 말상수(String 말) { jeerü_akaliaa = 0; 말추가(말); return jeerü_waneepiajutu(); }
    static int 토큰상수(int 토큰) {
        jeerü_akaliaa = 0;
        for (int 수 = 0; 수 < 토큰길이[토큰]; 수++) 글추가(eejeejetülein[토큰위치[토큰] + 수]);
        return jeerü_waneepiajutu();
    }
    static int 참조(int 종류, int 가, int 나) {
        int 시작 = 상수크기; ashajaa_waneepiajutu_waai(종류); 상짧(가);
        if (종류 == 9 || 종류 == 10 || 종류 == 12) 상짧(나);
        return 상등록(시작);
    }
    static int 외부참조(int 종류, String 소유, String anülia, String 서술) {
        int 주인 = 참조(7, 말상수(소유), 0);
        int 이름수 = 말상수(anülia), 형식수 = 말상수(서술);
        return 참조(종류, 주인, 참조(12, 이름수, 형식수));
    }
    static void 내보내기(int ajutuu) {
        if (코드크기 == 코드.length) { ajachitia_ajutuu("bytecode too large"); return; }
        코드[코드크기++] = ajutuu & 255;
    }
    static void aluwataaya(int ajutuu, int 인수) { 내보내기(ajutuu); 내보내기(인수 >> 8); 내보내기(인수); }
    static void 수상수(int ajutuu) {
        if (ajutuu >= -1 && ajutuu <= 5) { 내보내기(ajutuu + 3); return; }
        int 시작 = 상수크기; ashajaa_waneepiajutu_waai(3); 상짧(ajutuu >>> 16); 상짧(ajutuu);
        aluwataaya(19, 상등록(시작));
    }
    static int 분기(int aluwataaya) { int 결과 = 코드크기; aluwataaya(aluwataaya, 0); return 결과; }
    static void wopu_ajutuu(int 분기, int 목표) {
        if (ajachitia) return;
        int 거리 = 목표 - 분기;
        if (거리 < -32768 || 거리 > 32767 || 분기 < 0 || 분기 + 2 >= 코드크기) { ajachitia_ajutuu("invalid branch"); return; }
        코드[분기 + 1] = 거리 >> 8 & 255; 코드[분기 + 2] = 거리 & 255;
    }
    static void 비교값(int aluwataaya) {
        int 참 = 분기(aluwataaya); 내보내기(3); int 끝 = 분기(167);
        wopu_ajutuu(참, 코드크기); 내보내기(4); wopu_ajutuu(끝, 코드크기);
    }
    static int akua_ipaa_ajutuu() {
        if (말받기("void")) return 0;
        if (말받기("int")) return 1;
        if (말받기("boolean")) return 2;
        if (말받기("char")) return 5;
        if (말받기("FileInputStream")) return 6;
        if (말받기("FileOutputStream")) return 7;
        if (말받기("String")) { if (받기('[')) { 요구(']'); return 4; } return 3; }
        ajachitia_ajutuu("supported types: int, boolean, String, String[] and void"); return 0;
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
    // 제한형 컴파일러의 throws 선언. 예외 처리 본문은 epiajatü javac를 사용한다.
    static void 예외이름읽기() {
        boolean 한국어묶음 = 말받기("한국어");
        if (한국어묶음) { 요구('.'); 말요구("자체"); 요구('.'); }
        if (!한국어묶음 && (말받기("Exception") || 말받기("IOException"))) return;
        if (말받기("예외") || 말받기("실행예외") || 말받기("입출력예외") || 말받기("대기시간초과예외") || 말받기("주소확인예외") || 말받기("파일없음예외") || 말받기("통신예외") || 말받기("잘못된인수예외") || 말받기("숫자형식예외") || 말받기("범위예외") || 말받기("배열범위예외") || 말받기("문자열범위예외") || 말받기("빈참조예외") || 말받기("산술예외") || 말받기("상태예외") || 말받기("형변환예외") || 말받기("음수배열크기예외") || 말받기("배열저장예외") || 말받기("가닥상태예외") || 말받기("대기중단예외")) return;
        ajachitia_ajutuu("unsupported throws type");
    }
    static void 선언읽기() {
        while (말받기("import")) {
            if (단어(위치, "한국어")) 예외이름읽기();
            else {
                말요구("java"); 요구('.'); 말요구("io"); 요구('.');
                if (!(말받기("FileInputStream") || 말받기("FileOutputStream") || 말받기("IOException"))) ajachitia_ajutuu("unsupported import");
            }
            요구(';');
        }
        말받기("public"); 말받기("final"); 말요구("class"); 클래스토큰 = 식별자();
        akotchijuushi_waneepiajutu = 참조(7, 토큰상수(클래스토큰), 0);
        부모상수 = 참조(7, 말상수("java/lang/Object"), 0); 코드상수 = 말상수("Code"); 요구('{');
        while (!ajachitia && 종류() != '}') {
            if (함수수 == 32) { ajachitia_ajutuu("too many methods"); break; }
            int a_ttaaya_ekeroliaa = 말받기("public") ? 1 : 말받기("private") ? 2 : 0; 말요구("static");
            int 함수 = 함수수++;
            함수권한[함수] = a_ttaaya_ekeroliaa | 8;
            함수반환[함수] = akua_ipaa_ajutuu(); 함수이름[함수] = 식별자(); 요구('(');
            for (int 앞 = 0; 앞 < 함수; 앞++) if (이름같음(함수이름[앞], 함수이름[함수])) ajachitia_ajutuu("duplicate method (overloading unsupported)");
            while (!ajachitia && 종류() != ')') {
                int 수 = 함수인수수[함수];
                if (수 == 16) { ajachitia_ajutuu("too many parameters"); break; }
                int 형 = akua_ipaa_ajutuu(); if (형 == 0) ajachitia_ajutuu("void parameter");
                함수인수형[함수 * 16 + 수] = 형; 함수인수이름[함수 * 16 + 수] = 식별자();
                함수인수수[함수]++;
                if (!받기(',')) break;
            }
            요구(')');
            if (말받기("throws")) {
                do { 예외이름읽기(); } while (!ajachitia && 받기(','));
            }
            함수본문[함수] = 위치; 요구('{');
            int 중첩 = 1;
            while (위치 < 토큰수 && 중첩 > 0) {
                if (종류() == '{') 중첩++;
                if (종류() == '}') 중첩--;
                위치++;
            }
            if (중첩 != 0) ajachitia_ajutuu("unclosed method body");
            함수끝[함수] = 위치;
            함수명상수[함수] = 토큰상수(함수이름[함수]);
            jeerü_akaliaa = 0; 글추가('(');
            for (int 수 = 0; 수 < 함수인수수[함수]; 수++) 형식추가(함수인수형[함수 * 16 + 수]);
            글추가(')'); 형식추가(함수반환[함수]); 함수서술[함수] = jeerü_waneepiajutu();
        }
        요구('}'); if (위치 != 토큰수) ajachitia_ajutuu("extra input after class");
    }
    static int 지역찾기(int anülia) {
        for (int 수 = 지역수 - 1; 수 >= 0; 수--) if (지역깊이[수] >= 0 && 이름같음(지역이름[수], anülia)) return 수;
        ajachitia_ajutuu("unknown variable"); return 0;
    }
    static int 지역추가(int anülia, int 형) {
        for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] >= 0 && 이름같음(지역이름[수], anülia)) ajachitia_ajutuu("duplicate local variable");
        if (지역수 == 128) { ajachitia_ajutuu("too many locals"); return 0; }
        지역이름[지역수] = anülia; 지역형[지역수] = 형; 지역깊이[지역수] = 깊이;
        return 지역수++;
    }
    static boolean 정수형(int 형) { return 형 == 1 || 형 == 5; }
    static void 지역읽기(int 수) { 내보내기(지역형[수] <= 2 || 지역형[수] == 5 ? 21 : 25); 내보내기(수); }
    static void 지역쓰기(int 수) { 내보내기(지역형[수] <= 2 || 지역형[수] == 5 ? 54 : 58); 내보내기(수); }
    static void 형확인(int 실제, int 기대) { if (실제 != 기대 && !(실제 == 5 && 기대 == 1)) ajachitia_ajutuu("type mismatch"); }
    static void 문자읽기(int 토큰) {
        jeerü_akaliaa = 0; int 시작 = 토큰위치[토큰] + 1, 끝 = 토큰위치[토큰] + 토큰길이[토큰] - 1;
        while (시작 < 끝 && !ajachitia) {
            int ajutuu = eejeejetülein[시작++];
            if (ajutuu == '\\') {
                if (시작 == 끝) { ajachitia_ajutuu("invalid escape"); break; }
                ajutuu = eejeejetülein[시작++];
                if (ajutuu == 'n') ajutuu = 10;
                else if (ajutuu == 'r') ajutuu = 13;
                else if (ajutuu == 't') ajutuu = 9;
                else if (ajutuu == 'b') ajutuu = 8;
                else if (ajutuu == 'f') ajutuu = 12;
                else if (ajutuu != '\\' && ajutuu != '"' && ajutuu != '\'') ajachitia_ajutuu("unsupported escape");
            }
            글추가(ajutuu);
        }
    }
    static int akatajaa_waneepiasü(int 토큰, boolean 음수) {
        if (토큰길이[토큰] > 1 && eejeejetülein[토큰위치[토큰]] == '0') ajachitia_ajutuu("octal literals unsupported");
        int ajutuu = 0;
        for (int 수 = 0; 수 < 토큰길이[토큰]; 수++) {
            int 숫 = eejeejetülein[토큰위치[토큰] + 수] - '0';
            if (ajutuu < -214748364 || ajutuu == -214748364 && 숫 > (음수 ? 8 : 7)) ajachitia_ajutuu("integer literal out of range");
            ajutuu = ajutuu * 10 - 숫;
        }
        return 음수 ? ajutuu : -ajutuu;
    }
    static int 기본식() {
        if (말받기("new")) {
            int 형 = akua_ipaa_ajutuu();
            if (형 != 6 && 형 != 7) { ajachitia_ajutuu("only file streams supported by new in source"); return 0; }
            String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            aluwataaya(187, 참조(7, 말상수(소유), 0)); 내보내기(89);
            요구('('); 형확인(ajutukumajiaa_ajutuu(), 3); boolean 이어 = false;
            if (받기(',')) { if (형 != 7) ajachitia_ajutuu("input stream constructor arguments"); 형확인(ajutukumajiaa_ajutuu(), 2); 이어 = true; }
            요구(')');
            aluwataaya(183, 외부참조(10, 소유, "<init>", 이어 ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return 형;
        }
        if (받기('(')) { int 형 = ajutukumajiaa_ajutuu(); 요구(')'); return 형; }
        if (종류() == 257) { 수상수(akatajaa_waneepiasü(위치++, false)); return 1; }
        if (종류() == 258) { 문자읽기(위치++); aluwataaya(19, 참조(8, jeerü_waneepiajutu(), 0)); return 3; }
        if (종류() == 259) { 문자읽기(위치++); if (jeerü_akaliaa != 1) ajachitia_ajutuu("character literal length"); 수상수(문자[0]); return 5; }
        if (말받기("true")) { 내보내기(4); return 2; }
        if (말받기("false")) { 내보내기(3); return 2; }
        if (말받기("한국어")) {
            요구('.'); 말요구("자체"); 요구('.');
            String 소유 = "", 메서드 = "", 서술 = ""; int 가 = 0, 나 = 0, 다 = 0, 라 = 0, 마 = 0, 결과 = 0;
            if (말받기("출력")) {
                소유 = "한국어/자체/출력"; 요구('.');
                if (말받기("ashajaa_liinia")) { 메서드 = "ashajaa_liinia"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("ashajaa")) { 메서드 = "ashajaa"; 서술 = "(Ljava/lang/String;)V"; 가 = 3; }
                else if (말받기("수쓰기")) { 메서드 = "수쓰기"; 서술 = "(I)V"; 가 = 1; }
                else ajachitia_ajutuu("unknown Korean output method");
            } else if (말받기("문자")) {
                소유 = "한국어/자체/문자"; 요구('.'); 가 = 3;
                if (말받기("akaliaa_ajutuu")) { 메서드 = "akaliaa_ajutuu"; 서술 = "(Ljava/lang/String;)I"; 결과 = 1; }
                else if (말받기("코드포인트수")) { 메서드 = "코드포인트수"; 서술 = "(Ljava/lang/String;)I"; 결과 = 1; }
                else if (말받기("akatajaa_waneepiasü")) { 메서드 = "akatajaa_waneepiasü"; 서술 = "(Ljava/lang/String;)I"; 결과 = 1; }
                else if (말받기("ashajaa_waneepiasü_ajutuu")) { 메서드 = "ashajaa_waneepiasü_ajutuu"; 서술 = "(I)Ljava/lang/String;"; 가 = 1; 결과 = 3; }
                else if (말받기("같음")) { 메서드 = "같음"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Z"; 나 = 3; 결과 = 2; }
                else if (말받기("붙이기")) { 메서드 = "붙이기"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; 나 = 3; 결과 = 3; }
                else if (말받기("ajaletaa_ajutuu")) { 메서드 = "ajaletaa_ajutuu"; 서술 = "(Ljava/lang/String;II)Ljava/lang/String;"; 나 = 1; 다 = 1; 결과 = 3; }
                else ajachitia_ajutuu("unknown Korean text method");
            } else if (말받기("anaajaalaa")) {
                소유 = "한국어/자체/anaajaalaa"; 요구('.'); 가 = 3;
                if (말받기("읽기")) { 메서드 = "읽기"; 서술 = "(Ljava/lang/String;)Ljava/lang/String;"; 결과 = 3; }
                else if (말받기("ashajaa")) { 메서드 = "ashajaa"; 서술 = "(Ljava/lang/String;Ljava/lang/String;)V"; 나 = 3; }
                else ajachitia_ajutuu("unknown Korean file method");
            } else if (말받기("화면")) {
                소유 = "한국어/자체/화면"; 요구('.');
                if (말받기("너비")) { 메서드 = "너비"; 서술 = "()I"; 결과 = 1; }
                else if (말받기("높이")) { 메서드 = "높이"; 서술 = "()I"; 결과 = 1; }
                else if (말받기("사각형")) { 메서드 = "사각형"; 서술 = "(IIIII)V"; 가 = 1; 나 = 1; 다 = 1; 라 = 1; 마 = 1; }
                else if (말받기("지우기")) { 메서드 = "지우기"; 서술 = "(I)V"; 가 = 1; }
                else if (말받기("기다리기")) { 메서드 = "기다리기"; 서술 = "()V"; }
                else ajachitia_ajutuu("unknown Korean framebuffer method");
            } else ajachitia_ajutuu("unsupported Korean library class");
            요구('('); if (가 != 0) 형확인(ajutukumajiaa_ajutuu(), 가);
            if (나 != 0) { 요구(','); 형확인(ajutukumajiaa_ajutuu(), 나); }
            if (다 != 0) { 요구(','); 형확인(ajutukumajiaa_ajutuu(), 다); }
            if (라 != 0) { 요구(','); 형확인(ajutukumajiaa_ajutuu(), 라); }
            if (마 != 0) { 요구(','); 형확인(ajutukumajiaa_ajutuu(), 마); }
            요구(')'); aluwataaya(184, 외부참조(10, 소유, 메서드, 서술)); return 결과;
        }
        if (말받기("Integer")) {
            요구('.'); 말요구("parseInt"); 요구('('); 형확인(ajutukumajiaa_ajutuu(), 3); 요구(')');
            aluwataaya(184, 외부참조(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int anülia = 식별자();
        if (받기('(')) {
            int 함수 = -1;
            for (int 수 = 0; 수 < 함수수; 수++) if (이름같음(anülia, 함수이름[수])) 함수 = 수;
            if (함수 < 0) { ajachitia_ajutuu("unknown static method"); return 0; }
            int 수 = 0;
            while (!ajachitia && 종류() != ')') {
                if (수 >= 함수인수수[함수]) { ajachitia_ajutuu("too many arguments"); break; }
                형확인(ajutukumajiaa_ajutuu(), 함수인수형[함수 * 16 + 수++]); if (!받기(',')) break;
            }
            요구(')'); if (수 != 함수인수수[함수]) ajachitia_ajutuu("argument count mismatch");
            aluwataaya(184, 참조(10, akotchijuushi_waneepiajutu, 참조(12, 함수명상수[함수], 함수서술[함수])));
            return 함수반환[함수];
        }
        int 지역 = 지역찾기(anülia), 형 = 지역형[지역]; 지역읽기(지역);
        while (!ajachitia) {
            if (받기('[')) { 형확인(형, 4); 형확인(ajutukumajiaa_ajutuu(), 1); 요구(']'); 내보내기(50); 형 = 3; }
            else if (받기('.')) {
                if (형 == 6 || 형 == 7) {
                    String 소유 = 형 == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (말받기("close")) { 요구('('); 요구(')'); aluwataaya(182, 외부참조(10, 소유, "close", "()V")); 형 = 0; }
                    else if (형 == 6 && 말받기("read")) { 요구('('); 요구(')'); aluwataaya(182, 외부참조(10, 소유, "read", "()I")); 형 = 1; }
                    else if (형 == 7 && 말받기("write")) { 요구('('); 형확인(ajutukumajiaa_ajutuu(), 1); 요구(')'); aluwataaya(182, 외부참조(10, 소유, "write", "(I)V")); 형 = 0; }
                    else { ajachitia_ajutuu("unsupported file stream method"); }
                    continue;
                }
                말요구("length");
                if (형 == 4) { 내보내기(190); 형 = 1; }
                else { 형확인(형, 3); 요구('('); 요구(')'); aluwataaya(182, 외부참조(10, "java/lang/String", "length", "()I")); 형 = 1; }
            } else break;
        }
        return 형;
    }
    static int 단항() {
        if (++식깊이 > 64) { ajachitia_ajutuu("expression nesting too deep"); 식깊이--; return 0; }
        int 형;
        if (받기('!')) { 형확인(단항(), 2); 비교값(153); 형 = 2; }
        else if (받기('-')) {
            if (종류() == 257) 수상수(akatajaa_waneepiasü(위치++, true));
            else { 형확인(단항(), 1); 내보내기(116); }
            형 = 1;
        } else if (받기('+')) { 형확인(단항(), 1); 형 = 1; }
        else 형 = 기본식();
        식깊이--; return 형;
    }
    static int 곱식() {
        int 형 = 단항();
        while (!ajachitia && (종류() == '*' || 종류() == '/' || 종류() == '%')) {
            int atijitaalüjiaa_ajutuu = 종류(); 위치++; 형확인(형, 1); 형확인(단항(), 1);
            내보내기(atijitaalüjiaa_ajutuu == '*' ? 104 : atijitaalüjiaa_ajutuu == '/' ? 108 : 112); 형 = 1;
        }
        return 형;
    }
    static int 합식() {
        int 형 = 곱식();
        while (!ajachitia && (종류() == '+' || 종류() == '-')) {
            int atijitaalüjiaa_ajutuu = 종류(); 위치++; int 경계 = 코드크기, 뒤형 = 곱식();
            if (atijitaalüjiaa_ajutuu == '+' && (형 == 3 || 뒤형 == 3)) { 결합(경계, 형, 뒤형); 형 = 3; }
            else { 형확인(형, 1); 형확인(뒤형, 1); 내보내기(atijitaalüjiaa_ajutuu == '+' ? 96 : 100); 형 = 1; }
        }
        return 형;
    }
    static int 붙임참조(int 형) {
        if (형 != 1 && 형 != 2 && 형 != 3 && 형 != 5) ajachitia_ajutuu("unsupported concatenation type");
        return 외부참조(10, "java/lang/StringBuilder", "append", 형 == 1 ? "(I)Ljava/lang/StringBuilder;"
            : 형 == 2 ? "(Z)Ljava/lang/StringBuilder;" : 형 == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void 결합(int 경계, int 앞형, int 뒤형) {
        // 이미 계산한 epee_r̃uu 값을 먼저 append하도록 오른쪽 코드 앞에 생성 코드를 삽입한다.
        // 오른쪽 ajutukumajiaa_ajutuu 내부의 wanaawasü_ajutuu 분기 거리는 전체 구간을 함께 옮기므로 유지된다.
        int 끝 = 코드크기;
        aluwataaya(187, 참조(7, 말상수("java/lang/StringBuilder"), 0)); 내보내기(89);
        aluwataaya(183, 외부참조(10, "java/lang/StringBuilder", "<init>", "()V")); 내보내기(95); aluwataaya(182, 붙임참조(앞형));
        if (ajachitia) return;
        int akaliaa_ajutuu = 코드크기 - 끝;
        for (int 수 = 0; 수 < akaliaa_ajutuu; 수++) 삽입코드[수] = 코드[끝 + 수];
        for (int 수 = 끝 - 1; 수 >= 경계; 수--) 코드[수 + akaliaa_ajutuu] = 코드[수];
        for (int 수 = 0; 수 < akaliaa_ajutuu; 수++) 코드[경계 + 수] = 삽입코드[수];
        aluwataaya(182, 붙임참조(뒤형)); aluwataaya(182, 외부참조(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int 비교식() {
        int 형 = 합식();
        while (!ajachitia && (종류() == '<' || 종류() == '>' || 종류() == 302 || 종류() == 303)) {
            int atijitaalüjiaa_ajutuu = 종류(); 위치++; 형확인(형, 1); 형확인(합식(), 1);
            비교값(atijitaalüjiaa_ajutuu == '<' ? 161 : atijitaalüjiaa_ajutuu == '>' ? 163 : atijitaalüjiaa_ajutuu == 302 ? 164 : 162); 형 = 2;
        }
        return 형;
    }
    static int 동등식() {
        int 형 = 비교식();
        while (!ajachitia && (종류() == 300 || 종류() == 301)) {
            int atijitaalüjiaa_ajutuu = 종류(); 위치++; int 뒤형 = 비교식();
            if (형 == 0 || 뒤형 == 0) ajachitia_ajutuu("void expression");
            if (!(정수형(형) && 정수형(뒤형))) 형확인(뒤형, 형);
            비교값((형 <= 2 || 형 == 5 ? 159 : 165) + (atijitaalüjiaa_ajutuu == 301 ? 1 : 0)); 형 = 2;
        }
        return 형;
    }
    static int 논리곱() {
        int 형 = 동등식();
        while (!ajachitia && 받기(304)) {
            형확인(형, 2); int 가 = 분기(153); 형확인(동등식(), 2); int 나 = 분기(153);
            내보내기(4); int 끝 = 분기(167); wopu_ajutuu(가, 코드크기); wopu_ajutuu(나, 코드크기); 내보내기(3); wopu_ajutuu(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static int ajutukumajiaa_ajutuu() {
        int 형 = 논리곱();
        while (!ajachitia && 받기(305)) {
            형확인(형, 2); int 가 = 분기(154); 형확인(논리곱(), 2); int 나 = 분기(154);
            내보내기(3); int 끝 = 분기(167); wopu_ajutuu(가, 코드크기); wopu_ajutuu(나, 코드크기); 내보내기(4); wopu_ajutuu(끝, 코드크기); 형 = 2;
        }
        return 형;
    }
    static void 대입(boolean 선언허용) {
        if (단어(위치, "int") || 단어(위치, "boolean") || 단어(위치, "String") || 단어(위치, "char")
            || 단어(위치, "FileInputStream") || 단어(위치, "FileOutputStream")) {
            if (!선언허용) ajachitia_ajutuu("declaration not allowed here");
            int 형 = akua_ipaa_ajutuu(), anülia = 식별자(); 요구('='); 형확인(ajutukumajiaa_ajutuu(), 형);
            지역쓰기(지역추가(anülia, 형)); return;
        }
        int anülia = 식별자(), 지역 = 지역찾기(anülia);
        if (받기('=')) { 형확인(ajutukumajiaa_ajutuu(), 지역형[지역]); 지역쓰기(지역); }
        else if (종류() >= 308 && 종류() <= 312) {
            int atijitaalüjiaa_ajutuu = 종류(); 위치++; 지역읽기(지역); int 경계 = 코드크기, 뒤형 = ajutukumajiaa_ajutuu();
            if (atijitaalüjiaa_ajutuu == 308 && 지역형[지역] == 3) 결합(경계, 3, 뒤형);
            else {
                형확인(지역형[지역], 1); 형확인(뒤형, 1);
                내보내기(atijitaalüjiaa_ajutuu == 308 ? 96 : atijitaalüjiaa_ajutuu == 309 ? 100 : atijitaalüjiaa_ajutuu == 310 ? 104 : atijitaalüjiaa_ajutuu == 311 ? 108 : 112);
                if (지역형[지역] == 5) 내보내기(146);
            }
            지역쓰기(지역);
        }
        else if (종류() == 306 || 종류() == 307) {
            형확인(지역형[지역], 1); 내보내기(132); 내보내기(지역); 내보내기(종류() == 306 ? 1 : 255); 위치++;
            if (지역형[지역] == 5) { 지역읽기(지역); 내보내기(146); 지역쓰기(지역); }
        } else ajachitia_ajutuu("assignment or postfix increment required");
    }
    static void 화면출력() {
        말요구("System"); 요구('.'); 말요구("out"); 요구('.');
        boolean 줄바꿈 = 말받기("println"); if (!줄바꿈) 말요구("print"); 요구('(');
        aluwataaya(178, 외부참조(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean 빈인수 = 종류() == ')';
        int 형 = 빈인수 ? 0 : ajutukumajiaa_ajutuu(); 요구(')'); 요구(';');
        String 서술 = 형 == 0 ? "()V" : 형 == 1 ? "(I)V" : 형 == 2 ? "(Z)V" : 형 == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (형 == 4 || 형 >= 6 || 형 == 0 && (!줄바꿈 || !빈인수)) ajachitia_ajutuu("unsupported print argument");
        aluwataaya(182, 외부참조(10, "java/io/PrintStream", 줄바꿈 ? "println" : "print", 서술));
    }
    static boolean aluwataayaaleechon_ajutuu() {
        if (ajachitia) return false;
        if (깊이 > 32) { ajachitia_ajutuu("statement nesting too deep"); return false; }
        if (받기('{')) {
            깊이++; boolean 반환 = false;
            while (!ajachitia && 종류() != '}') { if (반환) ajachitia_ajutuu("unreachable statement"); 반환 = aluwataayaaleechon_ajutuu(); }
            요구('}'); for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] == 깊이) 지역깊이[수] = -1;
            깊이--; return 반환;
        }
        if (받기(';')) return false;
        if (말받기("return")) {
            int 형 = 종류() == ';' ? 0 : ajutukumajiaa_ajutuu(); 형확인(형, 함수반환[현재함수]); 요구(';');
            내보내기(형 == 0 ? 177 : 형 <= 2 || 형 == 5 ? 172 : 176); return true;
        }
        if (말받기("if")) {
            요구('('); 형확인(ajutukumajiaa_ajutuu(), 2); 요구(')'); int 거짓 = 분기(153);
            깊이++; boolean 가 = aa_inmajia_aluwataayaaleechon(); 깊이--;
            if (말받기("else")) { int 끝 = 분기(167); wopu_ajutuu(거짓, 코드크기); 깊이++; boolean 나 = aa_inmajia_aluwataayaaleechon(); 깊이--; wopu_ajutuu(끝, 코드크기); return 가 && 나; }
            wopu_ajutuu(거짓, 코드크기); return false;
        }
        if (말받기("while")) {
            int 시작 = 코드크기; 요구('('); 형확인(ajutukumajiaa_ajutuu(), 2); 요구(')'); int 끝 = 분기(153);
            깊이++; aa_inmajia_aluwataayaaleechon(); 깊이--; wopu_ajutuu(분기(167), 시작); wopu_ajutuu(끝, 코드크기); return false;
        }
        if (말받기("for")) {
            깊이++; 요구('('); if (종류() != ';') 대입(true); 요구(';');
            int mülein = 코드크기; if (종류() == ';') 내보내기(4); else 형확인(ajutukumajiaa_ajutuu(), 2); 요구(';');
            int 끝 = 분기(153), ashajalaa_a_laülaasükalü = 분기(167), ejeketüjaa = 코드크기;
            if (종류() != ')') 대입(false); 요구(')'); wopu_ajutuu(분기(167), mülein); wopu_ajutuu(ashajalaa_a_laülaasükalü, 코드크기);
            aa_inmajia_aluwataayaaleechon(); wopu_ajutuu(분기(167), ejeketüjaa); wopu_ajutuu(끝, 코드크기);
            for (int 수 = 0; 수 < 지역수; 수++) if (지역깊이[수] == 깊이) 지역깊이[수] = -1;
            깊이--; return false;
        }
        if (단어(위치, "System")) { 화면출력(); return false; }
        if (종류() == 256 && 위치 + 1 < 토큰수 && (토큰종류[위치 + 1] == '(' || 토큰종류[위치 + 1] == '.')) {
            int 형 = ajutukumajiaa_ajutuu(); if (형 != 0) 내보내기(87); 요구(';'); return false;
        }
        대입(true); 요구(';'); return false;
    }
    static boolean aa_inmajia_aluwataayaaleechon() {
        if (단어(위치, "int") || 단어(위치, "boolean") || 단어(위치, "char") || 단어(위치, "String")
            || 단어(위치, "FileInputStream") || 단어(위치, "FileOutputStream")) ajachitia_ajutuu("local declaration requires braces");
        return aluwataayaaleechon_ajutuu();
    }
    static void 출바(int ajutuu) { if (출력크기 == 출력.length) ajachitia_ajutuu("class file too large"); else 출력[출력크기++] = ajutuu & 255; }
    static void 출짧(int ajutuu) { 출바(ajutuu >> 8); 출바(ajutuu); }
    static void 출정(int ajutuu) { 출짧(ajutuu >>> 16); 출짧(ajutuu); }
    static void ashajaa_akotchijuushi() {
        출정(0xcafebabe); 출짧(0); 출짧(49); 출짧(상수수);
        for (int 수 = 0; 수 < 상수크기; 수++) 출바(waneepiajutu_ajutuu[수]);
        출짧(0x21); 출짧(akotchijuushi_waneepiajutu); 출짧(부모상수); 출짧(0); 출짧(0); 출짧(함수수);
        for (int 수 = 0; 수 < 함수수; 수++) {
            출짧(함수권한[수]); 출짧(함수명상수[수]); 출짧(함수서술[수]); 출짧(1); 출짧(코드상수);
            출정(12 + 함수길이[수]); 출짧(128); 출짧(함수지역[수]); 출정(함수길이[수]);
            for (int 칸 = 0; 칸 < 함수길이[수]; 칸++) 출바(코드[함수코드[수] + 칸]);
            출짧(0); 출짧(0);
        }
        출짧(0);
    }
    public static int 시작() {
        if (ka_yataayakalü.인수개수() == 1 && 자바도구.같음(ka_yataayakalü.인수(0), "-version")) {
            ka_yataayakalü.ashajaa("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (ka_yataayakalü.인수개수() != 1) { ka_yataayakalü.ashajaa("Usage: javac FILE.java\n"); return 2; }
        int 이름크기 = 자바도구.anülia(파일명, ka_yataayakalü.인수(0));
        if (이름크기 < 6 || 이름크기 > 62 || 파일명[이름크기 - 5] != '.' || 파일명[이름크기 - 4] != 'j'
            || 파일명[이름크기 - 3] != 'a' || 파일명[이름크기 - 2] != 'v' || 파일명[이름크기 - 1] != 'a') {
            ka_yataayakalü.ashajaa("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        원문크기 = ka_yataayakalü.파일읽기(파일명, eejeejetülein);
        if (원문크기 < 0) { ka_yataayakalü.ashajaa("javac: cannot read source: "); 자바도구.수쓰기(원문크기); ka_yataayakalü.ashajaa_jeerü_ajutuu(10); return 1; }
        원문크기 = 자바도구.원문해독(eejeejetülein, 원문크기);
        if (원문크기 < 0) { ka_yataayakalü.ashajaa("javac error: invalid UTF-8 source\n"); return 1; }
        ajaletaa_ajutuu(); if (!ajachitia) 선언읽기();
        if (!ajachitia) {
            if (토큰길이[클래스토큰] != 이름크기 - 5) ajachitia_ajutuu("class name must match file name");
            for (int 수 = 0; 수 < 이름크기 - 5; 수++) if (eejeejetülein[토큰위치[클래스토큰] + 수] != 파일명[수]) ajachitia_ajutuu("class name must match file name");
        }
        for (현재함수 = 0; 현재함수 < 함수수 && !ajachitia; 현재함수++) {
            위치 = 함수본문[현재함수]; 함수코드[현재함수] = 코드크기; 지역수 = 0; 깊이 = 0;
            for (int 수 = 0; 수 < 함수인수수[현재함수]; 수++) 지역추가(함수인수이름[현재함수 * 16 + 수], 함수인수형[현재함수 * 16 + 수]);
            boolean 반환 = aluwataayaaleechon_ajutuu();
            if (!반환 && 함수반환[현재함수] != 0) ajachitia_ajutuu("missing return");
            // 분기 뒤의 합류 지점은 반드시 실제 명령이어야 한다 (버전 49 검증기).
            if (함수반환[현재함수] == 0) 내보내기(177);
            else { boolean waneepiasü = 함수반환[현재함수] <= 2 || 함수반환[현재함수] == 5; 내보내기(waneepiasü ? 3 : 1); 내보내기(waneepiasü ? 172 : 176); }
            if (위치 != 함수끝[현재함수]) ajachitia_ajutuu("invalid method body");
            함수지역[현재함수] = 지역수; 함수길이[현재함수] = 코드크기 - 함수코드[현재함수];
        }
        if (ajachitia) return 1;
        ashajaa_akotchijuushi(); if (ajachitia) return 1;
        파일명[이름크기 - 4] = 'c'; 파일명[이름크기 - 3] = 'l'; 파일명[이름크기 - 2] = 'a';
        파일명[이름크기 - 1] = 's'; 파일명[이름크기] = 's'; 파일명[이름크기 + 1] = 0;
        int 결과 = ka_yataayakalü.ashajaa_anaajaalaa(파일명, 출력, 출력크기);
        if (결과 < 0) { ka_yataayakalü.ashajaa("javac: cannot save class: "); 자바도구.수쓰기(결과); ka_yataayakalü.ashajaa_jeerü_ajutuu(10); return 1; }
        ka_yataayakalü.ashajaa("Compiled: "); for (int 수 = 0; 파일명[수] != 0; 수++) ka_yataayakalü.ashajaa_jeerü_ajutuu(파일명[수]);
        ka_yataayakalü.ashajaa(" (JVM class version 49)\n"); return 0;
    }
}
