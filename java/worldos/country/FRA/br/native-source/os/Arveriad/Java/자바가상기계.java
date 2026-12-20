// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Restr/스택/Dave/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Restr = new int[16384], Anv_ar_restr = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Ment, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Fazi;

    static void 실패(String 말) {
        if (!Fazi) { Arveriad.Skrivañ("JVM error: "); Arveriad.Skrivañ(말); Arveriad.문자쓰기(10); }
        Fazi = true;
    }
    static boolean 범위(int Seveniñ_2, int hed) { return Seveniñ_2 >= 0 && hed >= 0 && Seveniñ_2 <= Ment - hed; }
    static int okted() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Restr[읽기위치++];
    }
    static int 짧은수() { return okted() << 8 | okted(); }
    static int kevan_daveel() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int hed) { if (!범위(읽기위치, hed)) 실패("invalid attribute size"); else 읽기위치 += hed; }
    static boolean 상검사(int niver, int 종류) {
        if (niver <= 0 || niver >= 상수수 || 상종류[niver] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Seveniñ_2, int hed, String 말) {
        if (!범위(Seveniñ_2, hed) || hed != 말.length()) return false;
        for (int niver = 0; niver < hed; niver++) if (Restr[Seveniñ_2 + niver] != 말.charAt(niver)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int niver = 0; niver < 상나[가]; niver++) if (Restr[상가[가] + niver] != Restr[상가[나] + niver]) return false;
        return true;
    }
    static int 클래스문자(int niver) { return 상검사(niver, 7) && 상검사(상가[niver], 1) ? 상가[niver] : 0; }
    static int 참조이름(int niver) { return 상검사(niver, 12) && 상검사(상가[niver], 1) ? 상가[niver] : 0; }
    static int 참조형식(int niver) { return 상검사(niver, 12) && 상검사(상나[niver], 1) ? 상나[niver] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Talvoud = okted();
        if (Talvoud == 'V' && 빈형) return 0;
        if (Talvoud == 'I' || Talvoud == 'B' || Talvoud == 'C' || Talvoud == 'S' || Talvoud == 'Z') return 1;
        if (Talvoud == '[') { 서술형(끝, false); return 2; }
        if (Talvoud == 'L') {
            int Seveniñ_2 = 읽기위치;
            while (읽기위치 < 끝 && Restr[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Seveniñ_2) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Kevreizhenn) {
        int 이전 = 읽기위치, niver = 함수형[Kevreizhenn];
        if (!상검사(niver, 1)) return;
        읽기위치 = 상가[niver]; int 끝 = 읽기위치 + 상나[niver];
        if (okted() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Fazi && 읽기위치 < 끝 && Restr[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Kevreizhenn * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || okted() != ')') 실패("invalid method descriptor");
        함수반환[Kevreizhenn] = 서술형(끝, true); 함수인수수[Kevreizhenn] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int niver = 0; niver < 개수 && !Fazi; niver++) { 상검사(짧은수(), 1); 건너(kevan_daveel()); }
    }
    static int 명령길이(int Talvoud) {
        if (Talvoud == 16 || Talvoud == 18 || Talvoud == 21 || Talvoud == 25 || Talvoud == 54 || Talvoud == 58 || Talvoud == 188) return 2;
        if (Talvoud == 17 || Talvoud == 19 || Talvoud == 132 || Talvoud >= 153 && Talvoud <= 167
            || Talvoud >= 178 && Talvoud <= 184 || Talvoud == 187 || Talvoud == 189 || Talvoud == 192 || Talvoud == 198 || Talvoud == 199) return 3;
        if (Talvoud >= 0 && Talvoud <= 8 || Talvoud >= 26 && Talvoud <= 29 || Talvoud >= 42 && Talvoud <= 46 || Talvoud == 50
            || Talvoud >= 59 && Talvoud <= 62 || Talvoud >= 75 && Talvoud <= 79 || Talvoud == 83 || Talvoud == 87 || Talvoud == 89 || Talvoud == 95
            || Talvoud == 96 || Talvoud == 100 || Talvoud == 104 || Talvoud == 108 || Talvoud == 112 || Talvoud == 116
            || Talvoud == 120 || Talvoud == 122 || Talvoud == 124 || Talvoud == 126 || Talvoud == 128 || Talvoud == 130
            || Talvoud >= 145 && Talvoud <= 147 || Talvoud == 172 || Talvoud == 176 || Talvoud == 177 || Talvoud == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (kevan_daveel() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), stumm = 짧은수();
        if (stumm < 45 || stumm > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int niver = 1; niver < 상수수 && !Fazi; niver++) {
            int 종류 = okted(); 상종류[niver] = 종류;
            if (종류 == 1) { 상나[niver] = 짧은수(); 상가[niver] = 읽기위치; 건너(상나[niver]); }
            else if (종류 == 3) 상가[niver] = kevan_daveel();
            else if (종류 == 7 || 종류 == 8) 상가[niver] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[niver] = 짧은수(); 상나[niver] = 짧은수(); }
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
        for (int niver = 0; niver < 함수수 && !Fazi; niver++) {
            함수권한[niver] = 짧은수(); 함수명[niver] = 짧은수(); 함수형[niver] = 짧은수();
            상검사(함수명[niver], 1); 서술읽기(niver);
            if ((함수권한[niver] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[niver] & 8) == 0 && !말(함수명[niver], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[niver], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < niver; 앞++) if (같은말(함수명[앞], 함수명[niver]) && 같은말(함수형[앞], 함수형[niver])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Doareenn = 0; Doareenn < 개수 && !Fazi; Doareenn++) {
                int Anv = 짧은수(), hed = kevan_daveel(), Seveniñ_2 = 읽기위치;
                if (!범위(Seveniñ_2, hed)) { 실패("truncated method attribute"); break; }
                if (말(Anv, "Code")) {
                    if (함수시작[niver] != 0) 실패("duplicate Code attribute");
                    함수스택[niver] = 짧은수(); 함수지역[niver] = 짧은수(); int 코드길이 = kevan_daveel();
                    if (함수스택[niver] > 128 || 함수지역[niver] > 128 || 함수지역[niver] < 함수인수수[niver]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[niver] = 읽기위치; 건너(코드길이); 함수끝[niver] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Seveniñ_2 + hed) 실패("Code attribute size mismatch");
                } else 건너(hed);
            }
            if (함수시작[niver] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[niver];
            while (칸 < 함수끝[niver] && !Fazi) {
                int hed = 명령길이(Restr[칸]);
                if (hed == 0 || hed > 함수끝[niver] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = niver + 1; 칸 += hed;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[niver];
            while (칸 < 함수끝[niver] && !Fazi) {
                int Talvoud = Restr[칸];
                if (Talvoud >= 153 && Talvoud <= 167 || Talvoud == 198 || Talvoud == 199) {
                    int 목적 = 칸 + (short)(Restr[칸 + 1] << 8 | Restr[칸 + 2]);
                    if (목적 < 함수시작[niver] || 목적 >= 함수끝[niver] || 경계[목적] != niver + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Talvoud);
            }
        }
        if (!Fazi) 속성건너();
        if (읽기위치 != Ment) 실패("extra class file data");
    }
    static int 할당(int 종류, int hed) {
        if (hed < 0 || hed > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Dave = 힙끝; 힙끝 += hed + 2; 힙[Dave] = 종류; 힙[Dave + 1] = hed;
        return Dave;
    }
    static boolean 객체(int Dave, int 종류) {
        if (Dave < 1 || Dave >= 힙끝 - 1 || 힙[Dave] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Dave = 할당(1, 상나[번호]); if (Fazi) return 0;
        int 끝 = 상가[번호] + 상나[번호], niver = 상가[번호], hed = 0;
        while (niver < 끝 && !Fazi) {
            int Talvoud = Restr[niver++];
            if (Talvoud == 0) 실패("invalid modified UTF-8");
            else if (Talvoud >= 192 && Talvoud <= 223 && niver < 끝) {
                int War_lerc_h = Restr[niver++];
                if ((War_lerc_h & 192) != 128) 실패("invalid modified UTF-8");
                Talvoud = (Talvoud & 31) << 6 | War_lerc_h & 63;
                if (Talvoud != 0 && Talvoud < 128) 실패("overlong modified UTF-8");
            } else if (Talvoud >= 224 && Talvoud <= 239 && niver + 1 < 끝) {
                int 가 = Restr[niver++], 나 = Restr[niver++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Talvoud = (Talvoud & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Talvoud < 2048) 실패("overlong modified UTF-8");
            } else if (Talvoud >= 128) 실패("invalid modified UTF-8");
            힙[Dave + 2 + hed++] = Talvoud;
        }
        힙[Dave + 1] = hed; 문자열참조[번호] = Dave; return Dave;
    }
    static int 호스트문자(String Talvoud) {
        int Dave = 할당(1, Talvoud.length()); if (Fazi) return 0;
        for (int niver = 0; niver < Talvoud.length(); niver++) 힙[Dave + 2 + niver] = Talvoud.charAt(niver);
        return Dave;
    }
    static void 글쓰기(int Dave) {
        if (Dave == 0) { Arveriad.Skrivañ("null"); return; }
        if (!객체(Dave, 1)) return;
        for (int niver = 0; niver < 힙[Dave + 1]; niver++) Arveriad.문자쓰기(힙[Dave + 2 + niver]);
    }
    static int 수문자(int Talvoud) {
        int Dave = 할당(1, 11); if (Fazi) return 0;
        int hed = 0;
        if (Talvoud < 0) 힙[Dave + 2 + hed++] = '-'; else Talvoud = -Talvoud;
        int 자리 = 1000000000; boolean Seveniñ_2 = false;
        while (자리 != 0) {
            int niver = -(Talvoud / 자리);
            if (niver != 0 || Seveniñ_2 || 자리 == 1) { 힙[Dave + 2 + hed++] = '0' + niver; Seveniñ_2 = true; }
            Talvoud %= 자리; 자리 /= 10;
        }
        힙[Dave + 1] = hed; return Dave;
    }
    static int 정수해독(int Dave) {
        if (!객체(Dave, 1)) return 0;
        int hed = 힙[Dave + 1], niver = 0, Talvoud = 0; boolean Leiel = false;
        if (hed > 0 && (힙[Dave + 2] == '-' || 힙[Dave + 2] == '+')) { Leiel = 힙[Dave + 2] == '-'; niver++; }
        if (niver == hed) 실패("NumberFormatException");
        for (; niver < hed && !Fazi; niver++) {
            int 숫자 = 힙[Dave + 2 + niver] - '0';
            if (숫자 < 0 || 숫자 > 9 || Talvoud < -214748364 || Talvoud == -214748364 && 숫자 > (Leiel ? 8 : 7)) 실패("NumberFormatException");
            Talvoud = Talvoud * 10 - 숫자;
        }
        return Leiel ? Talvoud : -Talvoud;
    }
    static void 넣기(int Talvoud, int 형) {
        if (Fazi) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Talvoud; 스택형[칸] = 형;
    }
    static int nemet(int 형) {
        if (Fazi) return 0;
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
        int Talvoud = nemet(형); 지역값[틀 * 128 + 번호] = Talvoud; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Lec_hiadur = 틀위치[틀];
        if (Lec_hiadur < 함수시작[틀함수[틀]] || Lec_hiadur >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Restr[Lec_hiadur];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Dilec_hiañ(int Lec_hiadur) {
        int Kevreizhenn = 틀함수[틀];
        if (Lec_hiadur < 함수시작[Kevreizhenn] || Lec_hiadur >= 함수끝[Kevreizhenn] || 경계[Lec_hiadur] != Kevreizhenn + 1) 실패("invalid branch target");
        else 틀위치[틀] = Lec_hiadur;
    }
    static void 호출(int Kevreizhenn) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int War_lerc_h = 틀 + 1;
        for (int niver = 0; niver < 128; niver++) 지역형[War_lerc_h * 128 + niver] = 0;
        for (int niver = 함수인수수[Kevreizhenn] - 1; niver >= 0; niver--) {
            지역값[War_lerc_h * 128 + niver] = nemet(함수인수형[Kevreizhenn * 16 + niver]); 지역형[War_lerc_h * 128 + niver] = 함수인수형[Kevreizhenn * 16 + niver];
        }
        틀 = War_lerc_h; 틀함수[틀] = Kevreizhenn; 틀위치[틀] = 함수시작[Kevreizhenn]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Talvoud = 형 == 0 ? 0 : nemet(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Talvoud, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Anv, int 형식, int Arc_had) {
        boolean Ec_hankad = 말(소유, "java/io/FileOutputStream");
        int 종류 = Ec_hankad ? 6 : 5;
        if (Arc_had == 183 && 말(Anv, "<init>")) {
            boolean 이어 = false;
            if (Ec_hankad && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = nemet(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = nemet(2), 흐름 = nemet(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Fazi) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int hed = 힙[파일이름 + 1];
            if (hed < 1 || hed > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < hed; 칸++) {
                int Talvoud = 힙[파일이름 + 2 + 칸];
                if (Talvoud < 1 || Talvoud > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Talvoud;
            }
            흐름파일이름[hed] = 0;
            int 서술자 = Arveriad.파일서술자열기(흐름파일이름, Ec_hankad ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Arc_had != 182) { 실패("invalid file stream invocation"); return; }
        int Gwezhiad = -1, Talvoud = 0;
        if (말(Anv, "close") && 말(형식, "()V")) Gwezhiad = 0;
        if (!Ec_hankad && 말(Anv, "read") && 말(형식, "()I")) Gwezhiad = 1;
        if (Ec_hankad && 말(Anv, "write") && 말(형식, "(I)V")) { Gwezhiad = 2; Talvoud = nemet(1); }
        if (Gwezhiad < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = nemet(2);
        if (!객체(흐름, 종류) || Fazi) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Gwezhiad == 0) {
            if (서술자 >= 0 && Arveriad.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Gwezhiad == 1) {
            int disoc_h = Arveriad.파일한바이트읽기(서술자);
            if (disoc_h < -1) 실패("IOException: read failed"); else 넣기(disoc_h, 1);
        } else if (Arveriad.파일한바이트쓰기(서술자, Talvoud) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Arc_had) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Anv = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Fazi) return;
        if (같은말(소유, 클래스명)) {
            if (Arc_had != 184) { 실패("only static user methods are supported"); return; }
            for (int niver = 0; niver < 함수수; niver++) if (같은말(Anv, 함수명[niver]) && 같은말(형식, 함수형[niver])) {
                if ((함수권한[niver] & 8) == 0) 실패("method is not static"); else 호출(niver);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Anv, 형식, Arc_had); return;
        }
        if (Arc_had == 184 && 말(소유, "java/lang/Integer") && 말(Anv, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(nemet(2)), 1); return;
        }
        if (Arc_had == 182 && 말(소유, "java/io/PrintStream") && (말(Anv, "println") || 말(Anv, "print"))) {
            int 형 = 0, Talvoud = 0;
            if (말(형식, "(I)V")) { 형 = 1; Talvoud = nemet(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Talvoud = nemet(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Talvoud = nemet(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Talvoud = nemet(2); }
            else if (!말(형식, "()V") || !말(Anv, "println")) 실패("unsupported print descriptor");
            if (nemet(2) != -1) 실패("invalid PrintStream receiver");
            if (Fazi) return;
            if (형 == 1) 자바도구.수쓰기(Talvoud);
            if (형 == 2) Arveriad.Skrivañ(Talvoud == 0 ? "false" : "true");
            if (형 == 3) Arveriad.문자쓰기(Talvoud & 65535);
            if (형 == 4) 글쓰기(Talvoud);
            if (말(Anv, "println")) Arveriad.문자쓰기(10);
            return;
        }
        if (Arc_had == 182 && 말(소유, "java/lang/String")) {
            if (말(Anv, "length") && 말(형식, "()I")) {
                int Dave = nemet(2); if (객체(Dave, 1)) 넣기(힙[Dave + 1], 1); return;
            }
            if (말(Anv, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = nemet(1), Dave = nemet(2);
                if (객체(Dave, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Dave + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Dave + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Arc_had == 183 && 말(Anv, "<init>") && 말(형식, "()V")) { 객체(nemet(2), 4); return; }
            if (Arc_had == 182 && 말(Anv, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Dave = nemet(2); if (객체(Dave, 4)) 넣기(힙[Dave + 2] == 0 ? 호스트문자("") : 힙[Dave + 2], 2); return;
            }
            if (Arc_had == 182 && 말(Anv, "append")) {
                int Testenn = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Testenn = 수문자(nemet(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Testenn = 호스트문자(nemet(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Talvoud = nemet(1); Testenn = 할당(1, 1); if (!Fazi) 힙[Testenn + 2] = Talvoud & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Testenn = nemet(2); if (Testenn == 0) Testenn = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Dave = nemet(2); if (!객체(Dave, 4) || !객체(Testenn, 1)) return;
                int 앞 = 힙[Dave + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Testenn + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Fazi) return;
                for (int niver = 0; niver < 앞길이; niver++) 힙[새글 + 2 + niver] = 힙[앞 + 2 + niver];
                for (int niver = 0; niver < 뒤길이; niver++) 힙[새글 + 2 + 앞길이 + niver] = 힙[Testenn + 2 + niver];
                힙[Dave + 2] = 새글; 넣기(Dave, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Dave, int 첨자, int 형) {
        if (!객체(Dave, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Dave + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Dave + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Fazi) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Seveniñ_2 = 틀위치[틀], Talvoud = 명바();
            if (Fazi) break;
            if (Talvoud == 0) continue;
            if (Talvoud == 1) { 넣기(0, 2); continue; }
            if (Talvoud >= 2 && Talvoud <= 8) { 넣기(Talvoud - 3, 1); continue; }
            if (Talvoud == 16) { 넣기((byte)명바(), 1); continue; }
            if (Talvoud == 17) { 넣기((short)명짧(), 1); continue; }
            if (Talvoud == 18 || Talvoud == 19) {
                int niver = Talvoud == 18 ? 명바() : 명짧();
                if (niver <= 0 || niver >= 상수수) 실패("invalid ldc constant");
                else if (상종류[niver] == 3) 넣기(상가[niver], 1);
                else if (상종류[niver] == 8) 넣기(상문자(상가[niver]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Talvoud == 21 || Talvoud == 25) { 지역읽기(명바(), Talvoud == 21 ? 1 : 2); continue; }
            if (Talvoud >= 26 && Talvoud <= 29) { 지역읽기(Talvoud - 26, 1); continue; }
            if (Talvoud >= 42 && Talvoud <= 45) { 지역읽기(Talvoud - 42, 2); continue; }
            if (Talvoud == 54 || Talvoud == 58) { 지역쓰기(명바(), Talvoud == 54 ? 1 : 2); continue; }
            if (Talvoud >= 59 && Talvoud <= 62) { 지역쓰기(Talvoud - 59, 1); continue; }
            if (Talvoud >= 75 && Talvoud <= 78) { 지역쓰기(Talvoud - 75, 2); continue; }
            if (Talvoud == 46 || Talvoud == 50) {
                int 첨자 = nemet(1), Dave = nemet(2), 칸 = 배열칸(Dave, 첨자, Talvoud == 46 ? 2 : 3);
                if (!Fazi) 넣기(힙[칸], Talvoud == 46 ? 1 : 2); continue;
            }
            if (Talvoud == 79 || Talvoud == 83) {
                int 원소 = nemet(Talvoud == 79 ? 1 : 2), 첨자 = nemet(1), Dave = nemet(2), 칸 = 배열칸(Dave, 첨자, Talvoud == 79 ? 2 : 3);
                if (Talvoud == 83 && 원소 != 0) 객체(원소, 1);
                if (!Fazi) 힙[칸] = 원소; continue;
            }
            if (Talvoud == 87) { nemet(0); continue; }
            if (Talvoud == 89) { int 가 = nemet(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Talvoud == 95) { int 가 = nemet(0), 가형 = 반환형, 나 = nemet(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Talvoud == 96 || Talvoud == 100 || Talvoud == 104 || Talvoud == 108 || Talvoud == 112 || Talvoud == 120
                || Talvoud == 122 || Talvoud == 124 || Talvoud == 126 || Talvoud == 128 || Talvoud == 130) {
                int 나 = nemet(1), 가 = nemet(1), disoc_h = 0;
                if ((Talvoud == 108 || Talvoud == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Talvoud == 96) disoc_h = 가 + 나;
                if (Talvoud == 100) disoc_h = 가 - 나;
                if (Talvoud == 104) disoc_h = 가 * 나;
                if (Talvoud == 108) disoc_h = 가 / 나;
                if (Talvoud == 112) disoc_h = 가 % 나;
                if (Talvoud == 120) disoc_h = 가 << 나;
                if (Talvoud == 122) disoc_h = 가 >> 나;
                if (Talvoud == 124) disoc_h = 가 >>> 나;
                if (Talvoud == 126) disoc_h = 가 & 나;
                if (Talvoud == 128) disoc_h = 가 | 나;
                if (Talvoud == 130) disoc_h = 가 ^ 나;
                넣기(disoc_h, 1); continue;
            }
            if (Talvoud == 116) { 넣기(-nemet(1), 1); continue; }
            if (Talvoud == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(nemet(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Talvoud >= 145 && Talvoud <= 147) {
                int niver = nemet(1); 넣기(Talvoud == 145 ? (byte)niver : Talvoud == 146 ? (char)niver : (short)niver, 1); continue;
            }
            if (Talvoud >= 153 && Talvoud <= 167 || Talvoud == 198 || Talvoud == 199) {
                int 목적 = Seveniñ_2 + (short)명짧(); boolean 갈까 = Talvoud == 167;
                if (Talvoud >= 153 && Talvoud <= 158) {
                    int niver = nemet(1); 갈까 = Talvoud == 153 ? niver == 0 : Talvoud == 154 ? niver != 0 : Talvoud == 155 ? niver < 0 : Talvoud == 156 ? niver >= 0 : Talvoud == 157 ? niver > 0 : niver <= 0;
                } else if (Talvoud >= 159 && Talvoud <= 166) {
                    int 나 = nemet(Talvoud >= 165 ? 2 : 1), 가 = nemet(Talvoud >= 165 ? 2 : 1);
                    갈까 = Talvoud == 159 || Talvoud == 165 ? 가 == 나 : Talvoud == 160 || Talvoud == 166 ? 가 != 나 : Talvoud == 161 ? 가 < 나 : Talvoud == 162 ? 가 >= 나 : Talvoud == 163 ? 가 > 나 : 가 <= 나;
                } else if (Talvoud == 198 || Talvoud == 199) { int niver = nemet(2); 갈까 = Talvoud == 198 ? niver == 0 : niver != 0; }
                if (갈까) Dilec_hiañ(목적); continue;
            }
            if (Talvoud == 172 || Talvoud == 176 || Talvoud == 177) { 반환(Talvoud == 172 ? 1 : Talvoud == 176 ? 2 : 0); continue; }
            if (Talvoud == 178) {
                int niver = 명짧(); if (!상검사(niver, 9)) continue;
                if (!말(클래스문자(상가[niver]), "java/lang/System") || !말(참조이름(상나[niver]), "out")
                    || !말(참조형식(상나[niver]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Talvoud == 182 || Talvoud == 183 || Talvoud == 184) { 함수호출(명짧(), Talvoud); continue; }
            if (Talvoud == 187) {
                int Anv = 클래스문자(명짧());
                if (말(Anv, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Anv, "java/io/FileInputStream") || 말(Anv, "java/io/FileOutputStream")) {
                    int Dave = 할당(말(Anv, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Fazi) { 힙[Dave + 2] = -1; 넣기(Dave, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Talvoud == 188 || Talvoud == 189) {
                if (Talvoud == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int hed = nemet(1); 넣기(할당(Talvoud == 188 ? 2 : 3, hed), 2); continue;
            }
            if (Talvoud == 190) {
                int Dave = nemet(2);
                if (Dave < 1 || Dave >= 힙끝 - 1 || (힙[Dave] != 2 && 힙[Dave] != 3)) 실패("null or invalid array");
                else 넣기(힙[Dave + 1], 1); continue;
            }
            if (Talvoud == 192) {
                int Anv = 클래스문자(명짧()), Dave = nemet(2);
                if (!말(Anv, "java/lang/String")) 실패("unsupported checkcast");
                else if (Dave != 0) 객체(Dave, 1);
                넣기(Dave, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Seveniñ_2() {
        if (Arveriad.인수개수() == 1 && 자바도구.같음(Arveriad.Arventennoù(0), "-version")) {
            Arveriad.Skrivañ("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Arveriad.인수개수() < 1) { Arveriad.Skrivañ("Usage: java CLASS [ARGS]\n"); return 2; }
        int hed = 자바도구.Anv(Anv_ar_restr, Arveriad.Arventennoù(0));
        if (hed < 1 || hed > 57) { Arveriad.Skrivañ("java: invalid class name\n"); return 2; }
        Anv_ar_restr[hed] = '.'; Anv_ar_restr[hed + 1] = 'c'; Anv_ar_restr[hed + 2] = 'l'; Anv_ar_restr[hed + 3] = 'a'; Anv_ar_restr[hed + 4] = 's'; Anv_ar_restr[hed + 5] = 's';
        Ment = Arveriad.파일읽기(Anv_ar_restr, Restr);
        if (Ment < 0) { Arveriad.Skrivañ("java: cannot read class: "); 자바도구.수쓰기(Ment); Arveriad.문자쓰기(10); return 1; }
        클래스읽기(); if (Fazi) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Fazi && 힙[문자이름 + 1] != hed) 실패("class name does not match file");
        for (int niver = 0; niver < hed && !Fazi; niver++) if (힙[문자이름 + 2 + niver] != Anv_ar_restr[niver]) 실패("class name does not match file");
        int 진입 = -1;
        for (int niver = 0; niver < 함수수; niver++) if (말(함수명[niver], "main") && 말(함수형[niver], "([Ljava/lang/String;)V") && (함수권한[niver] & 9) == 9) 진입 = niver;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Fazi) return 1;
        int Arventennoù = 할당(3, Arveriad.인수개수() - 1);
        for (int niver = 1; niver < Arveriad.인수개수() && !Fazi; niver++) 힙[Arventennoù + 1 + niver] = 호스트문자(Arveriad.Arventennoù(niver));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Arventennoù; 지역형[0] = 2;
        실행(); return Fazi ? 1 : 0;
    }
}
