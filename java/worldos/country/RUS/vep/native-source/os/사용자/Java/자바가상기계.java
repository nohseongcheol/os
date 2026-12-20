// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fail/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fail = new int[16384], Failan_nimi = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Suruz, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Viga;

    static void 실패(String 말) {
        if (!Viga) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Viga = true;
    }
    static boolean 범위(int 시작, int piduzʹ) { return 시작 >= 0 && piduzʹ >= 0 && 시작 <= Suruz - piduzʹ; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fail[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int piduzʹ) { if (!범위(읽기위치, piduzʹ)) 실패("invalid attribute size"); else 읽기위치 += piduzʹ; }
    static boolean 상검사(int nomer, int 종류) {
        if (nomer <= 0 || nomer >= 상수수 || 상종류[nomer] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int piduzʹ, String 말) {
        if (!범위(시작, piduzʹ) || piduzʹ != 말.length()) return false;
        for (int nomer = 0; nomer < piduzʹ; nomer++) if (Fail[시작 + nomer] != 말.charAt(nomer)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nomer = 0; nomer < 상나[가]; nomer++) if (Fail[상가[가] + nomer] != Fail[상가[나] + nomer]) return false;
        return true;
    }
    static int 클래스문자(int nomer) { return 상검사(nomer, 7) && 상검사(상가[nomer], 1) ? 상가[nomer] : 0; }
    static int 참조이름(int nomer) { return 상검사(nomer, 12) && 상검사(상가[nomer], 1) ? 상가[nomer] : 0; }
    static int 참조형식(int nomer) { return 상검사(nomer, 12) && 상검사(상나[nomer], 1) ? 상나[nomer] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Znamoičend = 바이트();
        if (Znamoičend == 'V' && 빈형) return 0;
        if (Znamoičend == 'I' || Znamoičend == 'B' || Znamoičend == 'C' || Znamoičend == 'S' || Znamoičend == 'Z') return 1;
        if (Znamoičend == '[') { 서술형(끝, false); return 2; }
        if (Znamoičend == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Fail[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, nomer = 함수형[함수];
        if (!상검사(nomer, 1)) return;
        읽기위치 = 상가[nomer]; int 끝 = 읽기위치 + 상나[nomer];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Viga && 읽기위치 < 끝 && Fail[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int nomer = 0; nomer < 개수 && !Viga; nomer++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Znamoičend) {
        if (Znamoičend == 16 || Znamoičend == 18 || Znamoičend == 21 || Znamoičend == 25 || Znamoičend == 54 || Znamoičend == 58 || Znamoičend == 188) return 2;
        if (Znamoičend == 17 || Znamoičend == 19 || Znamoičend == 132 || Znamoičend >= 153 && Znamoičend <= 167
            || Znamoičend >= 178 && Znamoičend <= 184 || Znamoičend == 187 || Znamoičend == 189 || Znamoičend == 192 || Znamoičend == 198 || Znamoičend == 199) return 3;
        if (Znamoičend >= 0 && Znamoičend <= 8 || Znamoičend >= 26 && Znamoičend <= 29 || Znamoičend >= 42 && Znamoičend <= 46 || Znamoičend == 50
            || Znamoičend >= 59 && Znamoičend <= 62 || Znamoičend >= 75 && Znamoičend <= 79 || Znamoičend == 83 || Znamoičend == 87 || Znamoičend == 89 || Znamoičend == 95
            || Znamoičend == 96 || Znamoičend == 100 || Znamoičend == 104 || Znamoičend == 108 || Znamoičend == 112 || Znamoičend == 116
            || Znamoičend == 120 || Znamoičend == 122 || Znamoičend == 124 || Znamoičend == 126 || Znamoičend == 128 || Znamoičend == 130
            || Znamoičend >= 145 && Znamoičend <= 147 || Znamoičend == 172 || Znamoičend == 176 || Znamoičend == 177 || Znamoičend == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nomer = 1; nomer < 상수수 && !Viga; nomer++) {
            int 종류 = 바이트(); 상종류[nomer] = 종류;
            if (종류 == 1) { 상나[nomer] = 짧은수(); 상가[nomer] = 읽기위치; 건너(상나[nomer]); }
            else if (종류 == 3) 상가[nomer] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[nomer] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nomer] = 짧은수(); 상나[nomer] = 짧은수(); }
            else 실패("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) 실패("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) 실패("inheritance unsupported");
        if (짧은수() != 0) 실패("interfaces unsupported");
        if (짧은수() != 0) 실패("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { 실패("method count limit (32)"); return; }
        for (int nomer = 0; nomer < 함수수 && !Viga; nomer++) {
            함수권한[nomer] = 짧은수(); 함수명[nomer] = 짧은수(); 함수형[nomer] = 짧은수();
            상검사(함수명[nomer], 1); 서술읽기(nomer);
            if ((함수권한[nomer] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nomer] & 8) == 0 && !말(함수명[nomer], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nomer], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nomer; 앞++) if (같은말(함수명[앞], 함수명[nomer]) && 같은말(함수형[앞], 함수형[nomer])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Viga; 속성++) {
                int Nimi = 짧은수(), piduzʹ = 정수(), 시작 = 읽기위치;
                if (!범위(시작, piduzʹ)) { 실패("truncated method attribute"); break; }
                if (말(Nimi, "Code")) {
                    if (함수시작[nomer] != 0) 실패("duplicate Code attribute");
                    함수스택[nomer] = 짧은수(); 함수지역[nomer] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[nomer] > 128 || 함수지역[nomer] > 128 || 함수지역[nomer] < 함수인수수[nomer]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nomer] = 읽기위치; 건너(코드길이); 함수끝[nomer] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + piduzʹ) 실패("Code attribute size mismatch");
                } else 건너(piduzʹ);
            }
            if (함수시작[nomer] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nomer];
            while (칸 < 함수끝[nomer] && !Viga) {
                int piduzʹ = 명령길이(Fail[칸]);
                if (piduzʹ == 0 || piduzʹ > 함수끝[nomer] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nomer + 1; 칸 += piduzʹ;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nomer];
            while (칸 < 함수끝[nomer] && !Viga) {
                int Znamoičend = Fail[칸];
                if (Znamoičend >= 153 && Znamoičend <= 167 || Znamoičend == 198 || Znamoičend == 199) {
                    int 목적 = 칸 + (short)(Fail[칸 + 1] << 8 | Fail[칸 + 2]);
                    if (목적 < 함수시작[nomer] || 목적 >= 함수끝[nomer] || 경계[목적] != nomer + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Znamoičend);
            }
        }
        if (!Viga) 속성건너();
        if (읽기위치 != Suruz) 실패("extra class file data");
    }
    static int 할당(int 종류, int piduzʹ) {
        if (piduzʹ < 0 || piduzʹ > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += piduzʹ + 2; 힙[참조] = 종류; 힙[참조 + 1] = piduzʹ;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Viga) return 0;
        int 끝 = 상가[번호] + 상나[번호], nomer = 상가[번호], piduzʹ = 0;
        while (nomer < 끝 && !Viga) {
            int Znamoičend = Fail[nomer++];
            if (Znamoičend == 0) 실패("invalid modified UTF-8");
            else if (Znamoičend >= 192 && Znamoičend <= 223 && nomer < 끝) {
                int 다음 = Fail[nomer++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Znamoičend = (Znamoičend & 31) << 6 | 다음 & 63;
                if (Znamoičend != 0 && Znamoičend < 128) 실패("overlong modified UTF-8");
            } else if (Znamoičend >= 224 && Znamoičend <= 239 && nomer + 1 < 끝) {
                int 가 = Fail[nomer++], 나 = Fail[nomer++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Znamoičend = (Znamoičend & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Znamoičend < 2048) 실패("overlong modified UTF-8");
            } else if (Znamoičend >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + piduzʹ++] = Znamoičend;
        }
        힙[참조 + 1] = piduzʹ; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Znamoičend) {
        int 참조 = 할당(1, Znamoičend.length()); if (Viga) return 0;
        for (int nomer = 0; nomer < Znamoičend.length(); nomer++) 힙[참조 + 2 + nomer] = Znamoičend.charAt(nomer);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int nomer = 0; nomer < 힙[참조 + 1]; nomer++) 사용자.문자쓰기(힙[참조 + 2 + nomer]);
    }
    static int 수문자(int Znamoičend) {
        int 참조 = 할당(1, 11); if (Viga) return 0;
        int piduzʹ = 0;
        if (Znamoičend < 0) 힙[참조 + 2 + piduzʹ++] = '-'; else Znamoičend = -Znamoičend;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int nomer = -(Znamoičend / 자리);
            if (nomer != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + piduzʹ++] = '0' + nomer; 시작 = true; }
            Znamoičend %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = piduzʹ; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int piduzʹ = 힙[참조 + 1], nomer = 0, Znamoičend = 0; boolean 음수 = false;
        if (piduzʹ > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; nomer++; }
        if (nomer == piduzʹ) 실패("NumberFormatException");
        for (; nomer < piduzʹ && !Viga; nomer++) {
            int 숫자 = 힙[참조 + 2 + nomer] - '0';
            if (숫자 < 0 || 숫자 > 9 || Znamoičend < -214748364 || Znamoičend == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Znamoičend = Znamoičend * 10 - 숫자;
        }
        return 음수 ? Znamoičend : -Znamoičend;
    }
    static void 넣기(int Znamoičend, int 형) {
        if (Viga) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Znamoičend; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Viga) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { 실패("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) 실패("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { 실패("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { 실패("local index out of range"); return; }
        int Znamoičend = 빼기(형); 지역값[틀 * 128 + 번호] = Znamoičend; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fail[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || 경계[위치] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int nomer = 0; nomer < 128; nomer++) 지역형[다음 * 128 + nomer] = 0;
        for (int nomer = 함수인수수[함수] - 1; nomer >= 0; nomer--) {
            지역값[다음 * 128 + nomer] = 빼기(함수인수형[함수 * 16 + nomer]); 지역형[다음 * 128 + nomer] = 함수인수형[함수 * 16 + nomer];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Znamoičend = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Znamoičend, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nimi, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Nimi, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Viga) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int piduzʹ = 힙[파일이름 + 1];
            if (piduzʹ < 1 || piduzʹ > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < piduzʹ; 칸++) {
                int Znamoičend = 힙[파일이름 + 2 + 칸];
                if (Znamoičend < 1 || Znamoičend > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Znamoičend;
            }
            흐름파일이름[piduzʹ] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int tego = -1, Znamoičend = 0;
        if (말(Nimi, "close") && 말(형식, "()V")) tego = 0;
        if (!출력 && 말(Nimi, "read") && 말(형식, "()I")) tego = 1;
        if (출력 && 말(Nimi, "write") && 말(형식, "(I)V")) { tego = 2; Znamoičend = 빼기(1); }
        if (tego < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Viga) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (tego == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (tego == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) 실패("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Znamoičend) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nimi = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Viga) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int nomer = 0; nomer < 함수수; nomer++) if (같은말(Nimi, 함수명[nomer]) && 같은말(형식, 함수형[nomer])) {
                if ((함수권한[nomer] & 8) == 0) 실패("method is not static"); else 호출(nomer);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nimi, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Nimi, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Nimi, "println") || 말(Nimi, "print"))) {
            int 형 = 0, Znamoičend = 0;
            if (말(형식, "(I)V")) { 형 = 1; Znamoičend = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Znamoičend = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Znamoičend = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Znamoičend = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nimi, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Viga) return;
            if (형 == 1) 자바도구.수쓰기(Znamoičend);
            if (형 == 2) 사용자.쓰기(Znamoičend == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Znamoičend & 65535);
            if (형 == 4) 글쓰기(Znamoičend);
            if (말(Nimi, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Nimi, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nimi, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Nimi, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(Nimi, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Nimi, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Znamoičend = 빼기(1); 글 = 할당(1, 1); if (!Viga) 힙[글 + 2] = Znamoičend & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Viga) return;
                for (int nomer = 0; nomer < 앞길이; nomer++) 힙[새글 + 2 + nomer] = 힙[앞 + 2 + nomer];
                for (int nomer = 0; nomer < 뒤길이; nomer++) 힙[새글 + 2 + 앞길이 + nomer] = 힙[글 + 2 + nomer];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Viga) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Znamoičend = 명바();
            if (Viga) break;
            if (Znamoičend == 0) continue;
            if (Znamoičend == 1) { 넣기(0, 2); continue; }
            if (Znamoičend >= 2 && Znamoičend <= 8) { 넣기(Znamoičend - 3, 1); continue; }
            if (Znamoičend == 16) { 넣기((byte)명바(), 1); continue; }
            if (Znamoičend == 17) { 넣기((short)명짧(), 1); continue; }
            if (Znamoičend == 18 || Znamoičend == 19) {
                int nomer = Znamoičend == 18 ? 명바() : 명짧();
                if (nomer <= 0 || nomer >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nomer] == 3) 넣기(상가[nomer], 1);
                else if (상종류[nomer] == 8) 넣기(상문자(상가[nomer]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Znamoičend == 21 || Znamoičend == 25) { 지역읽기(명바(), Znamoičend == 21 ? 1 : 2); continue; }
            if (Znamoičend >= 26 && Znamoičend <= 29) { 지역읽기(Znamoičend - 26, 1); continue; }
            if (Znamoičend >= 42 && Znamoičend <= 45) { 지역읽기(Znamoičend - 42, 2); continue; }
            if (Znamoičend == 54 || Znamoičend == 58) { 지역쓰기(명바(), Znamoičend == 54 ? 1 : 2); continue; }
            if (Znamoičend >= 59 && Znamoičend <= 62) { 지역쓰기(Znamoičend - 59, 1); continue; }
            if (Znamoičend >= 75 && Znamoičend <= 78) { 지역쓰기(Znamoičend - 75, 2); continue; }
            if (Znamoičend == 46 || Znamoičend == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Znamoičend == 46 ? 2 : 3);
                if (!Viga) 넣기(힙[칸], Znamoičend == 46 ? 1 : 2); continue;
            }
            if (Znamoičend == 79 || Znamoičend == 83) {
                int 원소 = 빼기(Znamoičend == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Znamoičend == 79 ? 2 : 3);
                if (Znamoičend == 83 && 원소 != 0) 객체(원소, 1);
                if (!Viga) 힙[칸] = 원소; continue;
            }
            if (Znamoičend == 87) { 빼기(0); continue; }
            if (Znamoičend == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Znamoičend == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Znamoičend == 96 || Znamoičend == 100 || Znamoičend == 104 || Znamoičend == 108 || Znamoičend == 112 || Znamoičend == 120
                || Znamoičend == 122 || Znamoičend == 124 || Znamoičend == 126 || Znamoičend == 128 || Znamoičend == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), 결과 = 0;
                if ((Znamoičend == 108 || Znamoičend == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Znamoičend == 96) 결과 = 가 + 나;
                if (Znamoičend == 100) 결과 = 가 - 나;
                if (Znamoičend == 104) 결과 = 가 * 나;
                if (Znamoičend == 108) 결과 = 가 / 나;
                if (Znamoičend == 112) 결과 = 가 % 나;
                if (Znamoičend == 120) 결과 = 가 << 나;
                if (Znamoičend == 122) 결과 = 가 >> 나;
                if (Znamoičend == 124) 결과 = 가 >>> 나;
                if (Znamoičend == 126) 결과 = 가 & 나;
                if (Znamoičend == 128) 결과 = 가 | 나;
                if (Znamoičend == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Znamoičend == 116) { 넣기(-빼기(1), 1); continue; }
            if (Znamoičend == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Znamoičend >= 145 && Znamoičend <= 147) {
                int nomer = 빼기(1); 넣기(Znamoičend == 145 ? (byte)nomer : Znamoičend == 146 ? (char)nomer : (short)nomer, 1); continue;
            }
            if (Znamoičend >= 153 && Znamoičend <= 167 || Znamoičend == 198 || Znamoičend == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Znamoičend == 167;
                if (Znamoičend >= 153 && Znamoičend <= 158) {
                    int nomer = 빼기(1); 갈까 = Znamoičend == 153 ? nomer == 0 : Znamoičend == 154 ? nomer != 0 : Znamoičend == 155 ? nomer < 0 : Znamoičend == 156 ? nomer >= 0 : Znamoičend == 157 ? nomer > 0 : nomer <= 0;
                } else if (Znamoičend >= 159 && Znamoičend <= 166) {
                    int 나 = 빼기(Znamoičend >= 165 ? 2 : 1), 가 = 빼기(Znamoičend >= 165 ? 2 : 1);
                    갈까 = Znamoičend == 159 || Znamoičend == 165 ? 가 == 나 : Znamoičend == 160 || Znamoičend == 166 ? 가 != 나 : Znamoičend == 161 ? 가 < 나 : Znamoičend == 162 ? 가 >= 나 : Znamoičend == 163 ? 가 > 나 : 가 <= 나;
                } else if (Znamoičend == 198 || Znamoičend == 199) { int nomer = 빼기(2); 갈까 = Znamoičend == 198 ? nomer == 0 : nomer != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Znamoičend == 172 || Znamoičend == 176 || Znamoičend == 177) { 반환(Znamoičend == 172 ? 1 : Znamoičend == 176 ? 2 : 0); continue; }
            if (Znamoičend == 178) {
                int nomer = 명짧(); if (!상검사(nomer, 9)) continue;
                if (!말(클래스문자(상가[nomer]), "java/lang/System") || !말(참조이름(상나[nomer]), "out")
                    || !말(참조형식(상나[nomer]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Znamoičend == 182 || Znamoičend == 183 || Znamoičend == 184) { 함수호출(명짧(), Znamoičend); continue; }
            if (Znamoičend == 187) {
                int Nimi = 클래스문자(명짧());
                if (말(Nimi, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nimi, "java/io/FileInputStream") || 말(Nimi, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nimi, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Viga) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Znamoičend == 188 || Znamoičend == 189) {
                if (Znamoičend == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int piduzʹ = 빼기(1); 넣기(할당(Znamoičend == 188 ? 2 : 3, piduzʹ), 2); continue;
            }
            if (Znamoičend == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Znamoičend == 192) {
                int Nimi = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Nimi, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int piduzʹ = 자바도구.Nimi(Failan_nimi, 사용자.인수(0));
        if (piduzʹ < 1 || piduzʹ > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Failan_nimi[piduzʹ] = '.'; Failan_nimi[piduzʹ + 1] = 'c'; Failan_nimi[piduzʹ + 2] = 'l'; Failan_nimi[piduzʹ + 3] = 'a'; Failan_nimi[piduzʹ + 4] = 's'; Failan_nimi[piduzʹ + 5] = 's';
        Suruz = 사용자.파일읽기(Failan_nimi, Fail);
        if (Suruz < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Suruz); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Viga) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Viga && 힙[문자이름 + 1] != piduzʹ) 실패("class name does not match file");
        for (int nomer = 0; nomer < piduzʹ && !Viga; nomer++) if (힙[문자이름 + 2 + nomer] != Failan_nimi[nomer]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nomer = 0; nomer < 함수수; nomer++) if (말(함수명[nomer], "main") && 말(함수형[nomer], "([Ljava/lang/String;)V") && (함수권한[nomer] & 9) == 9) 진입 = nomer;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Viga) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int nomer = 1; nomer < 사용자.인수개수() && !Viga; nomer++) 힙[인수 + 1 + nomer] = 호스트문자(사용자.인수(nomer));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Viga ? 1 : 0;
    }
}
