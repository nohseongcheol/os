// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. tabularium_informaticum/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] tabularium_informaticum = new int[16384], Nomen_fasciculi = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] terminus = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Magnitudo, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Erratum;

    static void dēliquium(String 말) {
        if (!Erratum) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Erratum = true;
    }
    static boolean 범위(int 시작, int longitūdō) { return 시작 >= 0 && longitūdō >= 0 && 시작 <= Magnitudo - longitūdō; }
    static int octetus() {
        if (!범위(읽기위치, 1)) { dēliquium("truncated class file"); return 0; }
        return tabularium_informaticum[읽기위치++];
    }
    static int 짧은수() { return octetus() << 8 | octetus(); }
    static int numerus_integer() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longitūdō) { if (!범위(읽기위치, longitūdō)) dēliquium("invalid attribute size"); else 읽기위치 += longitūdō; }
    static boolean 상검사(int numerus, int 종류) {
        if (numerus <= 0 || numerus >= 상수수 || 상종류[numerus] != 종류) { dēliquium("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int longitūdō, String 말) {
        if (!범위(시작, longitūdō) || longitūdō != 말.length()) return false;
        for (int numerus = 0; numerus < longitūdō; numerus++) if (tabularium_informaticum[시작 + numerus] != 말.charAt(numerus)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int numerus = 0; numerus < 상나[가]; numerus++) if (tabularium_informaticum[상가[가] + numerus] != tabularium_informaticum[상가[나] + numerus]) return false;
        return true;
    }
    static int 클래스문자(int numerus) { return 상검사(numerus, 7) && 상검사(상가[numerus], 1) ? 상가[numerus] : 0; }
    static int 참조이름(int numerus) { return 상검사(numerus, 12) && 상검사(상가[numerus], 1) ? 상가[numerus] : 0; }
    static int 참조형식(int numerus) { return 상검사(numerus, 12) && 상검사(상나[numerus], 1) ? 상나[numerus] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { dēliquium("invalid descriptor"); return 0; }
        int 값 = octetus();
        if (값 == 'V' && 빈형) return 0;
        if (값 == 'I' || 값 == 'B' || 값 == 'C' || 값 == 'S' || 값 == 'Z') return 1;
        if (값 == '[') { 서술형(끝, false); return 2; }
        if (값 == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && tabularium_informaticum[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) dēliquium("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        dēliquium("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, numerus = 함수형[함수];
        if (!상검사(numerus, 1)) return;
        읽기위치 = 상가[numerus]; int 끝 = 읽기위치 + 상나[numerus];
        if (octetus() != '(') dēliquium("invalid method descriptor");
        int 개수 = 0;
        while (!Erratum && 읽기위치 < 끝 && tabularium_informaticum[읽기위치] != ')') {
            if (개수 == 16) { dēliquium("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || octetus() != ')') dēliquium("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) dēliquium("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int numerus = 0; numerus < 개수 && !Erratum; numerus++) { 상검사(짧은수(), 1); 건너(numerus_integer()); }
    }
    static int 명령길이(int 값) {
        if (값 == 16 || 값 == 18 || 값 == 21 || 값 == 25 || 값 == 54 || 값 == 58 || 값 == 188) return 2;
        if (값 == 17 || 값 == 19 || 값 == 132 || 값 >= 153 && 값 <= 167
            || 값 >= 178 && 값 <= 184 || 값 == 187 || 값 == 189 || 값 == 192 || 값 == 198 || 값 == 199) return 3;
        if (값 >= 0 && 값 <= 8 || 값 >= 26 && 값 <= 29 || 값 >= 42 && 값 <= 46 || 값 == 50
            || 값 >= 59 && 값 <= 62 || 값 >= 75 && 값 <= 79 || 값 == 83 || 값 == 87 || 값 == 89 || 값 == 95
            || 값 == 96 || 값 == 100 || 값 == 104 || 값 == 108 || 값 == 112 || 값 == 116
            || 값 == 120 || 값 == 122 || 값 == 124 || 값 == 126 || 값 == 128 || 값 == 130
            || 값 >= 145 && 값 <= 147 || 값 == 172 || 값 == 176 || 값 == 177 || 값 == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (numerus_integer() != 0xcafebabe) dēliquium("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) dēliquium("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { dēliquium("constant pool limit (511)"); return; }
        for (int numerus = 1; numerus < 상수수 && !Erratum; numerus++) {
            int 종류 = octetus(); 상종류[numerus] = 종류;
            if (종류 == 1) { 상나[numerus] = 짧은수(); 상가[numerus] = 읽기위치; 건너(상나[numerus]); }
            else if (종류 == 3) 상가[numerus] = numerus_integer();
            else if (종류 == 7 || 종류 == 8) 상가[numerus] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[numerus] = 짧은수(); 상나[numerus] = 짧은수(); }
            else dēliquium("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) dēliquium("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) dēliquium("inheritance unsupported");
        if (짧은수() != 0) dēliquium("interfaces unsupported");
        if (짧은수() != 0) dēliquium("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { dēliquium("method count limit (32)"); return; }
        for (int numerus = 0; numerus < 함수수 && !Erratum; numerus++) {
            함수권한[numerus] = 짧은수(); 함수명[numerus] = 짧은수(); 함수형[numerus] = 짧은수();
            상검사(함수명[numerus], 1); 서술읽기(numerus);
            if ((함수권한[numerus] & (0x100 | 0x400 | 0x20)) != 0) dēliquium("native, abstract and synchronized methods unsupported");
            if ((함수권한[numerus] & 8) == 0 && !말(함수명[numerus], "<init>")) dēliquium("instance methods unsupported");
            if (말(함수명[numerus], "<clinit>")) dēliquium("class initializers unsupported");
            for (int 앞 = 0; 앞 < numerus; 앞++) if (같은말(함수명[앞], 함수명[numerus]) && 같은말(함수형[앞], 함수형[numerus])) dēliquium("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Erratum; 속성++) {
                int Nomen = 짧은수(), longitūdō = numerus_integer(), 시작 = 읽기위치;
                if (!범위(시작, longitūdō)) { dēliquium("truncated method attribute"); break; }
                if (말(Nomen, "Code")) {
                    if (함수시작[numerus] != 0) dēliquium("duplicate Code attribute");
                    함수스택[numerus] = 짧은수(); 함수지역[numerus] = 짧은수(); int 코드길이 = numerus_integer();
                    if (함수스택[numerus] > 128 || 함수지역[numerus] > 128 || 함수지역[numerus] < 함수인수수[numerus]
                        || 코드길이 < 1 || 코드길이 > 8192) dēliquium("method memory limits exceeded");
                    함수시작[numerus] = 읽기위치; 건너(코드길이); 함수끝[numerus] = 읽기위치;
                    if (짧은수() != 0) dēliquium("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + longitūdō) dēliquium("Code attribute size mismatch");
                } else 건너(longitūdō);
            }
            if (함수시작[numerus] == 0) dēliquium("missing Code attribute");
            int 칸 = 함수시작[numerus];
            while (칸 < 함수끝[numerus] && !Erratum) {
                int longitūdō = 명령길이(tabularium_informaticum[칸]);
                if (longitūdō == 0 || longitūdō > 함수끝[numerus] - 칸) { dēliquium("unsupported or truncated bytecode"); break; }
                terminus[칸] = numerus + 1; 칸 += longitūdō;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[numerus];
            while (칸 < 함수끝[numerus] && !Erratum) {
                int 값 = tabularium_informaticum[칸];
                if (값 >= 153 && 값 <= 167 || 값 == 198 || 값 == 199) {
                    int 목적 = 칸 + (short)(tabularium_informaticum[칸 + 1] << 8 | tabularium_informaticum[칸 + 2]);
                    if (목적 < 함수시작[numerus] || 목적 >= 함수끝[numerus] || terminus[목적] != numerus + 1) dēliquium("invalid branch target");
                }
                칸 += 명령길이(값);
            }
        }
        if (!Erratum) 속성건너();
        if (읽기위치 != Magnitudo) dēliquium("extra class file data");
    }
    static int 할당(int 종류, int longitūdō) {
        if (longitūdō < 0 || longitūdō > 힙.length - 힙끝 - 2) { dēliquium("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += longitūdō + 2; 힙[참조] = 종류; 힙[참조 + 1] = longitūdō;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { dēliquium("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Erratum) return 0;
        int 끝 = 상가[번호] + 상나[번호], numerus = 상가[번호], longitūdō = 0;
        while (numerus < 끝 && !Erratum) {
            int 값 = tabularium_informaticum[numerus++];
            if (값 == 0) dēliquium("invalid modified UTF-8");
            else if (값 >= 192 && 값 <= 223 && numerus < 끝) {
                int 다음 = tabularium_informaticum[numerus++];
                if ((다음 & 192) != 128) dēliquium("invalid modified UTF-8");
                값 = (값 & 31) << 6 | 다음 & 63;
                if (값 != 0 && 값 < 128) dēliquium("overlong modified UTF-8");
            } else if (값 >= 224 && 값 <= 239 && numerus + 1 < 끝) {
                int 가 = tabularium_informaticum[numerus++], 나 = tabularium_informaticum[numerus++];
                if ((가 & 192) != 128 || (나 & 192) != 128) dēliquium("invalid modified UTF-8");
                값 = (값 & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (값 < 2048) dēliquium("overlong modified UTF-8");
            } else if (값 >= 128) dēliquium("invalid modified UTF-8");
            힙[참조 + 2 + longitūdō++] = 값;
        }
        힙[참조 + 1] = longitūdō; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String 값) {
        int 참조 = 할당(1, 값.length()); if (Erratum) return 0;
        for (int numerus = 0; numerus < 값.length(); numerus++) 힙[참조 + 2 + numerus] = 값.charAt(numerus);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int numerus = 0; numerus < 힙[참조 + 1]; numerus++) 사용자.문자쓰기(힙[참조 + 2 + numerus]);
    }
    static int 수문자(int 값) {
        int 참조 = 할당(1, 11); if (Erratum) return 0;
        int longitūdō = 0;
        if (값 < 0) 힙[참조 + 2 + longitūdō++] = '-'; else 값 = -값;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int numerus = -(값 / 자리);
            if (numerus != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + longitūdō++] = '0' + numerus; 시작 = true; }
            값 %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = longitūdō; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int longitūdō = 힙[참조 + 1], numerus = 0, 값 = 0; boolean 음수 = false;
        if (longitūdō > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; numerus++; }
        if (numerus == longitūdō) dēliquium("NumberFormatException");
        for (; numerus < longitūdō && !Erratum; numerus++) {
            int 숫자 = 힙[참조 + 2 + numerus] - '0';
            if (숫자 < 0 || 숫자 > 9 || 값 < -214748364 || 값 == -214748364 && 숫자 > (음수 ? 8 : 7)) dēliquium("NumberFormatException");
            값 = 값 * 10 - 숫자;
        }
        return 음수 ? 값 : -값;
    }
    static void 넣기(int 값, int 형) {
        if (Erratum) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { dēliquium("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = 값; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Erratum) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { dēliquium("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) dēliquium("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { dēliquium("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { dēliquium("local index out of range"); return; }
        int 값 = 빼기(형); 지역값[틀 * 128 + 번호] = 값; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int positiō = 틀위치[틀];
        if (positiō < 함수시작[틀함수[틀]] || positiō >= 함수끝[틀함수[틀]]) { dēliquium("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return tabularium_informaticum[positiō];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int positiō) {
        int 함수 = 틀함수[틀];
        if (positiō < 함수시작[함수] || positiō >= 함수끝[함수] || terminus[positiō] != 함수 + 1) dēliquium("invalid branch target");
        else 틀위치[틀] = positiō;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { dēliquium("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int numerus = 0; numerus < 128; numerus++) 지역형[다음 * 128 + numerus] = 0;
        for (int numerus = 함수인수수[함수] - 1; numerus >= 0; numerus--) {
            지역값[다음 * 128 + numerus] = 빼기(함수인수형[함수 * 16 + numerus]); 지역형[다음 * 128 + numerus] = 함수인수형[함수 * 16 + numerus];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { dēliquium("return type mismatch"); return; }
        int 값 = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(값, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nomen, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Nomen, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { dēliquium("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Erratum) return;
            if (힙[흐름 + 3] != 0) { dēliquium("file stream already initialized"); return; }
            int longitūdō = 힙[파일이름 + 1];
            if (longitūdō < 1 || longitūdō > 63) { dēliquium("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longitūdō; 칸++) {
                int 값 = 힙[파일이름 + 2 + 칸];
                if (값 < 1 || 값 > 127) { dēliquium("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = 값;
            }
            흐름파일이름[longitūdō] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { dēliquium("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { dēliquium("invalid file stream invocation"); return; }
        int āctiō = -1, 값 = 0;
        if (말(Nomen, "close") && 말(형식, "()V")) āctiō = 0;
        if (!출력 && 말(Nomen, "read") && 말(형식, "()I")) āctiō = 1;
        if (출력 && 말(Nomen, "write") && 말(형식, "(I)V")) { āctiō = 2; 값 = 빼기(1); }
        if (āctiō < 0) { dēliquium("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Erratum) return;
        if (힙[흐름 + 3] == 0) { dēliquium("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (āctiō == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) dēliquium("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { dēliquium("IOException: stream closed"); return; }
        if (āctiō == 1) {
            int frūctus = 사용자.파일한바이트읽기(서술자);
            if (frūctus < -1) dēliquium("IOException: read failed"); else 넣기(frūctus, 1);
        } else if (사용자.파일한바이트쓰기(서술자, 값) != 1) dēliquium("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nomen = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Erratum) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { dēliquium("only static user methods are supported"); return; }
            for (int numerus = 0; numerus < 함수수; numerus++) if (같은말(Nomen, 함수명[numerus]) && 같은말(형식, 함수형[numerus])) {
                if ((함수권한[numerus] & 8) == 0) dēliquium("method is not static"); else 호출(numerus);
                return;
            }
            dēliquium("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nomen, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Nomen, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Nomen, "println") || 말(Nomen, "print"))) {
            int 형 = 0, 값 = 0;
            if (말(형식, "(I)V")) { 형 = 1; 값 = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; 값 = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; 값 = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; 값 = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nomen, "println")) dēliquium("unsupported print descriptor");
            if (빼기(2) != -1) dēliquium("invalid PrintStream receiver");
            if (Erratum) return;
            if (형 == 1) 자바도구.수쓰기(값);
            if (형 == 2) 사용자.쓰기(값 == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(값 & 65535);
            if (형 == 4) 글쓰기(값);
            if (말(Nomen, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Nomen, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nomen, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) dēliquium("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Nomen, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(Nomen, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Nomen, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int 값 = 빼기(1); 글 = 할당(1, 1); if (!Erratum) 힙[글 + 2] = 값 & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { dēliquium("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Erratum) return;
                for (int numerus = 0; numerus < 앞길이; numerus++) 힙[새글 + 2 + numerus] = 힙[앞 + 2 + numerus];
                for (int numerus = 0; numerus < 뒤길이; numerus++) 힙[새글 + 2 + 앞길이 + numerus] = 힙[글 + 2 + numerus];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        dēliquium("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { dēliquium("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Erratum) {
            if (--남음 == 0) { dēliquium("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], 값 = 명바();
            if (Erratum) break;
            if (값 == 0) continue;
            if (값 == 1) { 넣기(0, 2); continue; }
            if (값 >= 2 && 값 <= 8) { 넣기(값 - 3, 1); continue; }
            if (값 == 16) { 넣기((byte)명바(), 1); continue; }
            if (값 == 17) { 넣기((short)명짧(), 1); continue; }
            if (값 == 18 || 값 == 19) {
                int numerus = 값 == 18 ? 명바() : 명짧();
                if (numerus <= 0 || numerus >= 상수수) dēliquium("invalid ldc constant");
                else if (상종류[numerus] == 3) 넣기(상가[numerus], 1);
                else if (상종류[numerus] == 8) 넣기(상문자(상가[numerus]), 2);
                else dēliquium("unsupported ldc constant");
                continue;
            }
            if (값 == 21 || 값 == 25) { 지역읽기(명바(), 값 == 21 ? 1 : 2); continue; }
            if (값 >= 26 && 값 <= 29) { 지역읽기(값 - 26, 1); continue; }
            if (값 >= 42 && 값 <= 45) { 지역읽기(값 - 42, 2); continue; }
            if (값 == 54 || 값 == 58) { 지역쓰기(명바(), 값 == 54 ? 1 : 2); continue; }
            if (값 >= 59 && 값 <= 62) { 지역쓰기(값 - 59, 1); continue; }
            if (값 >= 75 && 값 <= 78) { 지역쓰기(값 - 75, 2); continue; }
            if (값 == 46 || 값 == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, 값 == 46 ? 2 : 3);
                if (!Erratum) 넣기(힙[칸], 값 == 46 ? 1 : 2); continue;
            }
            if (값 == 79 || 값 == 83) {
                int 원소 = 빼기(값 == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, 값 == 79 ? 2 : 3);
                if (값 == 83 && 원소 != 0) 객체(원소, 1);
                if (!Erratum) 힙[칸] = 원소; continue;
            }
            if (값 == 87) { 빼기(0); continue; }
            if (값 == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (값 == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (값 == 96 || 값 == 100 || 값 == 104 || 값 == 108 || 값 == 112 || 값 == 120
                || 값 == 122 || 값 == 124 || 값 == 126 || 값 == 128 || 값 == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), frūctus = 0;
                if ((값 == 108 || 값 == 112) && 나 == 0) { dēliquium("ArithmeticException: / by zero"); continue; }
                if (값 == 96) frūctus = 가 + 나;
                if (값 == 100) frūctus = 가 - 나;
                if (값 == 104) frūctus = 가 * 나;
                if (값 == 108) frūctus = 가 / 나;
                if (값 == 112) frūctus = 가 % 나;
                if (값 == 120) frūctus = 가 << 나;
                if (값 == 122) frūctus = 가 >> 나;
                if (값 == 124) frūctus = 가 >>> 나;
                if (값 == 126) frūctus = 가 & 나;
                if (값 == 128) frūctus = 가 | 나;
                if (값 == 130) frūctus = 가 ^ 나;
                넣기(frūctus, 1); continue;
            }
            if (값 == 116) { 넣기(-빼기(1), 1); continue; }
            if (값 == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (값 >= 145 && 값 <= 147) {
                int numerus = 빼기(1); 넣기(값 == 145 ? (byte)numerus : 값 == 146 ? (char)numerus : (short)numerus, 1); continue;
            }
            if (값 >= 153 && 값 <= 167 || 값 == 198 || 값 == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = 값 == 167;
                if (값 >= 153 && 값 <= 158) {
                    int numerus = 빼기(1); 갈까 = 값 == 153 ? numerus == 0 : 값 == 154 ? numerus != 0 : 값 == 155 ? numerus < 0 : 값 == 156 ? numerus >= 0 : 값 == 157 ? numerus > 0 : numerus <= 0;
                } else if (값 >= 159 && 값 <= 166) {
                    int 나 = 빼기(값 >= 165 ? 2 : 1), 가 = 빼기(값 >= 165 ? 2 : 1);
                    갈까 = 값 == 159 || 값 == 165 ? 가 == 나 : 값 == 160 || 값 == 166 ? 가 != 나 : 값 == 161 ? 가 < 나 : 값 == 162 ? 가 >= 나 : 값 == 163 ? 가 > 나 : 가 <= 나;
                } else if (값 == 198 || 값 == 199) { int numerus = 빼기(2); 갈까 = 값 == 198 ? numerus == 0 : numerus != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (값 == 172 || 값 == 176 || 값 == 177) { 반환(값 == 172 ? 1 : 값 == 176 ? 2 : 0); continue; }
            if (값 == 178) {
                int numerus = 명짧(); if (!상검사(numerus, 9)) continue;
                if (!말(클래스문자(상가[numerus]), "java/lang/System") || !말(참조이름(상나[numerus]), "out")
                    || !말(참조형식(상나[numerus]), "Ljava/io/PrintStream;")) dēliquium("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (값 == 182 || 값 == 183 || 값 == 184) { 함수호출(명짧(), 값); continue; }
            if (값 == 187) {
                int Nomen = 클래스문자(명짧());
                if (말(Nomen, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nomen, "java/io/FileInputStream") || 말(Nomen, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nomen, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Erratum) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else dēliquium("unsupported object construction");
                continue;
            }
            if (값 == 188 || 값 == 189) {
                if (값 == 188) { if (명바() != 10) dēliquium("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) dēliquium("only String[] anewarray is supported");
                int longitūdō = 빼기(1); 넣기(할당(값 == 188 ? 2 : 3, longitūdō), 2); continue;
            }
            if (값 == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) dēliquium("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (값 == 192) {
                int Nomen = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Nomen, "java/lang/String")) dēliquium("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            dēliquium("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int longitūdō = 자바도구.Nomen(Nomen_fasciculi, 사용자.인수(0));
        if (longitūdō < 1 || longitūdō > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Nomen_fasciculi[longitūdō] = '.'; Nomen_fasciculi[longitūdō + 1] = 'c'; Nomen_fasciculi[longitūdō + 2] = 'l'; Nomen_fasciculi[longitūdō + 3] = 'a'; Nomen_fasciculi[longitūdō + 4] = 's'; Nomen_fasciculi[longitūdō + 5] = 's';
        Magnitudo = 사용자.파일읽기(Nomen_fasciculi, tabularium_informaticum);
        if (Magnitudo < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Magnitudo); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Erratum) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Erratum && 힙[문자이름 + 1] != longitūdō) dēliquium("class name does not match file");
        for (int numerus = 0; numerus < longitūdō && !Erratum; numerus++) if (힙[문자이름 + 2 + numerus] != Nomen_fasciculi[numerus]) dēliquium("class name does not match file");
        int 진입 = -1;
        for (int numerus = 0; numerus < 함수수; numerus++) if (말(함수명[numerus], "main") && 말(함수형[numerus], "([Ljava/lang/String;)V") && (함수권한[numerus] & 9) == 9) 진입 = numerus;
        if (진입 < 0) dēliquium("public static void main(String[] args) required");
        if (Erratum) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int numerus = 1; numerus < 사용자.인수개수() && !Erratum; numerus++) 힙[인수 + 1 + numerus] = 호스트문자(사용자.인수(numerus));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Erratum ? 1 : 0;
    }
}
