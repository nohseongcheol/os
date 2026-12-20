// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fayle/스택/Maqishsha/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fayle = new int[16384], Faylete_Su_ma = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Bikka, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean So_ro;

    static void 실패(String 말) {
        if (!So_ro) { Horonsiraancho.쓰기("JVM error: "); Horonsiraancho.쓰기(말); Horonsiraancho.문자쓰기(10); }
        So_ro = true;
    }
    static boolean 범위(int 시작, int Seendille) { return 시작 >= 0 && Seendille >= 0 && 시작 <= Bikka - Seendille; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fayle[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int Intejere() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int Seendille) { if (!범위(읽기위치, Seendille)) 실패("invalid attribute size"); else 읽기위치 += Seendille; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int Seendille, String 말) {
        if (!범위(시작, Seendille) || Seendille != 말.length()) return false;
        for (int 수 = 0; 수 < Seendille; 수++) if (Fayle[시작 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (Fayle[상가[가] + 수] != Fayle[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Hornyo = 바이트();
        if (Hornyo == 'V' && 빈형) return 0;
        if (Hornyo == 'I' || Hornyo == 'B' || Hornyo == 'C' || Hornyo == 'S' || Hornyo == 'Z') return 1;
        if (Hornyo == '[') { 서술형(끝, false); return 2; }
        if (Hornyo == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Fayle[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Dilgo) {
        int 이전 = 읽기위치, 수 = 함수형[Dilgo];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!So_ro && 읽기위치 < 끝 && Fayle[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Dilgo * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[Dilgo] = 서술형(끝, true); 함수인수수[Dilgo] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !So_ro; 수++) { 상검사(짧은수(), 1); 건너(Intejere()); }
    }
    static int 명령길이(int Hornyo) {
        if (Hornyo == 16 || Hornyo == 18 || Hornyo == 21 || Hornyo == 25 || Hornyo == 54 || Hornyo == 58 || Hornyo == 188) return 2;
        if (Hornyo == 17 || Hornyo == 19 || Hornyo == 132 || Hornyo >= 153 && Hornyo <= 167
            || Hornyo >= 178 && Hornyo <= 184 || Hornyo == 187 || Hornyo == 189 || Hornyo == 192 || Hornyo == 198 || Hornyo == 199) return 3;
        if (Hornyo >= 0 && Hornyo <= 8 || Hornyo >= 26 && Hornyo <= 29 || Hornyo >= 42 && Hornyo <= 46 || Hornyo == 50
            || Hornyo >= 59 && Hornyo <= 62 || Hornyo >= 75 && Hornyo <= 79 || Hornyo == 83 || Hornyo == 87 || Hornyo == 89 || Hornyo == 95
            || Hornyo == 96 || Hornyo == 100 || Hornyo == 104 || Hornyo == 108 || Hornyo == 112 || Hornyo == 116
            || Hornyo == 120 || Hornyo == 122 || Hornyo == 124 || Hornyo == 126 || Hornyo == 128 || Hornyo == 130
            || Hornyo >= 145 && Hornyo <= 147 || Hornyo == 172 || Hornyo == 176 || Hornyo == 177 || Hornyo == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Intejere() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !So_ro; 수++) {
            int 종류 = 바이트(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = Intejere();
            else if (종류 == 7 || 종류 == 8) 상가[수] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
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
        for (int 수 = 0; 수 < 함수수 && !So_ro; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !So_ro; 속성++) {
                int suʼma = 짧은수(), Seendille = Intejere(), 시작 = 읽기위치;
                if (!범위(시작, Seendille)) { 실패("truncated method attribute"); break; }
                if (말(suʼma, "Code")) {
                    if (함수시작[수] != 0) 실패("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = Intejere();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + Seendille) 실패("Code attribute size mismatch");
                } else 건너(Seendille);
            }
            if (함수시작[수] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !So_ro) {
                int Seendille = 명령길이(Fayle[칸]);
                if (Seendille == 0 || Seendille > 함수끝[수] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += Seendille;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !So_ro) {
                int Hornyo = Fayle[칸];
                if (Hornyo >= 153 && Hornyo <= 167 || Hornyo == 198 || Hornyo == 199) {
                    int 목적 = 칸 + (short)(Fayle[칸 + 1] << 8 | Fayle[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Hornyo);
            }
        }
        if (!So_ro) 속성건너();
        if (읽기위치 != Bikka) 실패("extra class file data");
    }
    static int 할당(int 종류, int Seendille) {
        if (Seendille < 0 || Seendille > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Maqishsha = 힙끝; 힙끝 += Seendille + 2; 힙[Maqishsha] = 종류; 힙[Maqishsha + 1] = Seendille;
        return Maqishsha;
    }
    static boolean 객체(int Maqishsha, int 종류) {
        if (Maqishsha < 1 || Maqishsha >= 힙끝 - 1 || 힙[Maqishsha] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Maqishsha = 할당(1, 상나[번호]); if (So_ro) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], Seendille = 0;
        while (수 < 끝 && !So_ro) {
            int Hornyo = Fayle[수++];
            if (Hornyo == 0) 실패("invalid modified UTF-8");
            else if (Hornyo >= 192 && Hornyo <= 223 && 수 < 끝) {
                int 다음 = Fayle[수++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Hornyo = (Hornyo & 31) << 6 | 다음 & 63;
                if (Hornyo != 0 && Hornyo < 128) 실패("overlong modified UTF-8");
            } else if (Hornyo >= 224 && Hornyo <= 239 && 수 + 1 < 끝) {
                int 가 = Fayle[수++], 나 = Fayle[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Hornyo = (Hornyo & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Hornyo < 2048) 실패("overlong modified UTF-8");
            } else if (Hornyo >= 128) 실패("invalid modified UTF-8");
            힙[Maqishsha + 2 + Seendille++] = Hornyo;
        }
        힙[Maqishsha + 1] = Seendille; 문자열참조[번호] = Maqishsha; return Maqishsha;
    }
    static int 호스트문자(String Hornyo) {
        int Maqishsha = 할당(1, Hornyo.length()); if (So_ro) return 0;
        for (int 수 = 0; 수 < Hornyo.length(); 수++) 힙[Maqishsha + 2 + 수] = Hornyo.charAt(수);
        return Maqishsha;
    }
    static void 글쓰기(int Maqishsha) {
        if (Maqishsha == 0) { Horonsiraancho.쓰기("null"); return; }
        if (!객체(Maqishsha, 1)) return;
        for (int 수 = 0; 수 < 힙[Maqishsha + 1]; 수++) Horonsiraancho.문자쓰기(힙[Maqishsha + 2 + 수]);
    }
    static int 수문자(int Hornyo) {
        int Maqishsha = 할당(1, 11); if (So_ro) return 0;
        int Seendille = 0;
        if (Hornyo < 0) 힙[Maqishsha + 2 + Seendille++] = '-'; else Hornyo = -Hornyo;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Hornyo / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 힙[Maqishsha + 2 + Seendille++] = '0' + 수; 시작 = true; }
            Hornyo %= 자리; 자리 /= 10;
        }
        힙[Maqishsha + 1] = Seendille; return Maqishsha;
    }
    static int 정수해독(int Maqishsha) {
        if (!객체(Maqishsha, 1)) return 0;
        int Seendille = 힙[Maqishsha + 1], 수 = 0, Hornyo = 0; boolean 음수 = false;
        if (Seendille > 0 && (힙[Maqishsha + 2] == '-' || 힙[Maqishsha + 2] == '+')) { 음수 = 힙[Maqishsha + 2] == '-'; 수++; }
        if (수 == Seendille) 실패("NumberFormatException");
        for (; 수 < Seendille && !So_ro; 수++) {
            int 숫자 = 힙[Maqishsha + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || Hornyo < -214748364 || Hornyo == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Hornyo = Hornyo * 10 - 숫자;
        }
        return 음수 ? Hornyo : -Hornyo;
    }
    static void 넣기(int Hornyo, int 형) {
        if (So_ro) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Hornyo; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (So_ro) return 0;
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
        int Hornyo = 빼기(형); 지역값[틀 * 128 + 번호] = Hornyo; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Ofolla = 틀위치[틀];
        if (Ofolla < 함수시작[틀함수[틀]] || Ofolla >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fayle[Ofolla];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Saysi(int Ofolla) {
        int Dilgo = 틀함수[틀];
        if (Ofolla < 함수시작[Dilgo] || Ofolla >= 함수끝[Dilgo] || 경계[Ofolla] != Dilgo + 1) 실패("invalid branch target");
        else 틀위치[틀] = Ofolla;
    }
    static void 호출(int Dilgo) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[다음 * 128 + 수] = 0;
        for (int 수 = 함수인수수[Dilgo] - 1; 수 >= 0; 수--) {
            지역값[다음 * 128 + 수] = 빼기(함수인수형[Dilgo * 16 + 수]); 지역형[다음 * 128 + 수] = 함수인수형[Dilgo * 16 + 수];
        }
        틀 = 다음; 틀함수[틀] = Dilgo; 틀위치[틀] = 함수시작[Dilgo]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Hornyo = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Hornyo, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int suʼma, int Suudisi, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(suʼma, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(Suudisi, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(Suudisi, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || So_ro) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int Seendille = 힙[파일이름 + 1];
            if (Seendille < 1 || Seendille > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < Seendille; 칸++) {
                int Hornyo = 힙[파일이름 + 2 + 칸];
                if (Hornyo < 1 || Hornyo > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Hornyo;
            }
            흐름파일이름[Seendille] = 0;
            int 서술자 = Horonsiraancho.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int Qaafo = -1, Hornyo = 0;
        if (말(suʼma, "close") && 말(Suudisi, "()V")) Qaafo = 0;
        if (!출력 && 말(suʼma, "read") && 말(Suudisi, "()I")) Qaafo = 1;
        if (출력 && 말(suʼma, "write") && 말(Suudisi, "(I)V")) { Qaafo = 2; Hornyo = 빼기(1); }
        if (Qaafo < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || So_ro) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Qaafo == 0) {
            if (서술자 >= 0 && Horonsiraancho.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Qaafo == 1) {
            int Guma = Horonsiraancho.파일한바이트읽기(서술자);
            if (Guma < -1) 실패("IOException: read failed"); else 넣기(Guma, 1);
        } else if (Horonsiraancho.파일한바이트쓰기(서술자, Hornyo) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), suʼma = 참조이름(상나[번호]), Suudisi = 참조형식(상나[번호]);
        if (So_ro) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(suʼma, 함수명[수]) && 같은말(Suudisi, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) 실패("method is not static"); else 호출(수);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, suʼma, Suudisi, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(suʼma, "parseInt") && 말(Suudisi, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(suʼma, "println") || 말(suʼma, "print"))) {
            int 형 = 0, Hornyo = 0;
            if (말(Suudisi, "(I)V")) { 형 = 1; Hornyo = 빼기(1); }
            else if (말(Suudisi, "(Z)V")) { 형 = 2; Hornyo = 빼기(1); }
            else if (말(Suudisi, "(C)V")) { 형 = 3; Hornyo = 빼기(1); }
            else if (말(Suudisi, "(Ljava/lang/String;)V")) { 형 = 4; Hornyo = 빼기(2); }
            else if (!말(Suudisi, "()V") || !말(suʼma, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (So_ro) return;
            if (형 == 1) 자바도구.수쓰기(Hornyo);
            if (형 == 2) Horonsiraancho.쓰기(Hornyo == 0 ? "false" : "true");
            if (형 == 3) Horonsiraancho.문자쓰기(Hornyo & 65535);
            if (형 == 4) 글쓰기(Hornyo);
            if (말(suʼma, "println")) Horonsiraancho.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(suʼma, "length") && 말(Suudisi, "()I")) {
                int Maqishsha = 빼기(2); if (객체(Maqishsha, 1)) 넣기(힙[Maqishsha + 1], 1); return;
            }
            if (말(suʼma, "charAt") && 말(Suudisi, "(I)C")) {
                int 첨자 = 빼기(1), Maqishsha = 빼기(2);
                if (객체(Maqishsha, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Maqishsha + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Maqishsha + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(suʼma, "<init>") && 말(Suudisi, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(suʼma, "toString") && 말(Suudisi, "()Ljava/lang/String;")) {
                int Maqishsha = 빼기(2); if (객체(Maqishsha, 4)) 넣기(힙[Maqishsha + 2] == 0 ? 호스트문자("") : 힙[Maqishsha + 2], 2); return;
            }
            if (명령 == 182 && 말(suʼma, "append")) {
                int 글 = 0;
                if (말(Suudisi, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(Suudisi, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(Suudisi, "(C)Ljava/lang/StringBuilder;")) {
                    int Hornyo = 빼기(1); 글 = 할당(1, 1); if (!So_ro) 힙[글 + 2] = Hornyo & 65535;
                }
                else if (말(Suudisi, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Maqishsha = 빼기(2); if (!객체(Maqishsha, 4) || !객체(글, 1)) return;
                int 앞 = 힙[Maqishsha + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (So_ro) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[글 + 2 + 수];
                힙[Maqishsha + 2] = 새글; 넣기(Maqishsha, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Maqishsha, int 첨자, int 형) {
        if (!객체(Maqishsha, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Maqishsha + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Maqishsha + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !So_ro) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Hornyo = 명바();
            if (So_ro) break;
            if (Hornyo == 0) continue;
            if (Hornyo == 1) { 넣기(0, 2); continue; }
            if (Hornyo >= 2 && Hornyo <= 8) { 넣기(Hornyo - 3, 1); continue; }
            if (Hornyo == 16) { 넣기((byte)명바(), 1); continue; }
            if (Hornyo == 17) { 넣기((short)명짧(), 1); continue; }
            if (Hornyo == 18 || Hornyo == 19) {
                int 수 = Hornyo == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) 실패("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Hornyo == 21 || Hornyo == 25) { 지역읽기(명바(), Hornyo == 21 ? 1 : 2); continue; }
            if (Hornyo >= 26 && Hornyo <= 29) { 지역읽기(Hornyo - 26, 1); continue; }
            if (Hornyo >= 42 && Hornyo <= 45) { 지역읽기(Hornyo - 42, 2); continue; }
            if (Hornyo == 54 || Hornyo == 58) { 지역쓰기(명바(), Hornyo == 54 ? 1 : 2); continue; }
            if (Hornyo >= 59 && Hornyo <= 62) { 지역쓰기(Hornyo - 59, 1); continue; }
            if (Hornyo >= 75 && Hornyo <= 78) { 지역쓰기(Hornyo - 75, 2); continue; }
            if (Hornyo == 46 || Hornyo == 50) {
                int 첨자 = 빼기(1), Maqishsha = 빼기(2), 칸 = 배열칸(Maqishsha, 첨자, Hornyo == 46 ? 2 : 3);
                if (!So_ro) 넣기(힙[칸], Hornyo == 46 ? 1 : 2); continue;
            }
            if (Hornyo == 79 || Hornyo == 83) {
                int 원소 = 빼기(Hornyo == 79 ? 1 : 2), 첨자 = 빼기(1), Maqishsha = 빼기(2), 칸 = 배열칸(Maqishsha, 첨자, Hornyo == 79 ? 2 : 3);
                if (Hornyo == 83 && 원소 != 0) 객체(원소, 1);
                if (!So_ro) 힙[칸] = 원소; continue;
            }
            if (Hornyo == 87) { 빼기(0); continue; }
            if (Hornyo == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Hornyo == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Hornyo == 96 || Hornyo == 100 || Hornyo == 104 || Hornyo == 108 || Hornyo == 112 || Hornyo == 120
                || Hornyo == 122 || Hornyo == 124 || Hornyo == 126 || Hornyo == 128 || Hornyo == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), Guma = 0;
                if ((Hornyo == 108 || Hornyo == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Hornyo == 96) Guma = 가 + 나;
                if (Hornyo == 100) Guma = 가 - 나;
                if (Hornyo == 104) Guma = 가 * 나;
                if (Hornyo == 108) Guma = 가 / 나;
                if (Hornyo == 112) Guma = 가 % 나;
                if (Hornyo == 120) Guma = 가 << 나;
                if (Hornyo == 122) Guma = 가 >> 나;
                if (Hornyo == 124) Guma = 가 >>> 나;
                if (Hornyo == 126) Guma = 가 & 나;
                if (Hornyo == 128) Guma = 가 | 나;
                if (Hornyo == 130) Guma = 가 ^ 나;
                넣기(Guma, 1); continue;
            }
            if (Hornyo == 116) { 넣기(-빼기(1), 1); continue; }
            if (Hornyo == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Hornyo >= 145 && Hornyo <= 147) {
                int 수 = 빼기(1); 넣기(Hornyo == 145 ? (byte)수 : Hornyo == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (Hornyo >= 153 && Hornyo <= 167 || Hornyo == 198 || Hornyo == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Hornyo == 167;
                if (Hornyo >= 153 && Hornyo <= 158) {
                    int 수 = 빼기(1); 갈까 = Hornyo == 153 ? 수 == 0 : Hornyo == 154 ? 수 != 0 : Hornyo == 155 ? 수 < 0 : Hornyo == 156 ? 수 >= 0 : Hornyo == 157 ? 수 > 0 : 수 <= 0;
                } else if (Hornyo >= 159 && Hornyo <= 166) {
                    int 나 = 빼기(Hornyo >= 165 ? 2 : 1), 가 = 빼기(Hornyo >= 165 ? 2 : 1);
                    갈까 = Hornyo == 159 || Hornyo == 165 ? 가 == 나 : Hornyo == 160 || Hornyo == 166 ? 가 != 나 : Hornyo == 161 ? 가 < 나 : Hornyo == 162 ? 가 >= 나 : Hornyo == 163 ? 가 > 나 : 가 <= 나;
                } else if (Hornyo == 198 || Hornyo == 199) { int 수 = 빼기(2); 갈까 = Hornyo == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) Saysi(목적); continue;
            }
            if (Hornyo == 172 || Hornyo == 176 || Hornyo == 177) { 반환(Hornyo == 172 ? 1 : Hornyo == 176 ? 2 : 0); continue; }
            if (Hornyo == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Hornyo == 182 || Hornyo == 183 || Hornyo == 184) { 함수호출(명짧(), Hornyo); continue; }
            if (Hornyo == 187) {
                int suʼma = 클래스문자(명짧());
                if (말(suʼma, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(suʼma, "java/io/FileInputStream") || 말(suʼma, "java/io/FileOutputStream")) {
                    int Maqishsha = 할당(말(suʼma, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!So_ro) { 힙[Maqishsha + 2] = -1; 넣기(Maqishsha, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Hornyo == 188 || Hornyo == 189) {
                if (Hornyo == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int Seendille = 빼기(1); 넣기(할당(Hornyo == 188 ? 2 : 3, Seendille), 2); continue;
            }
            if (Hornyo == 190) {
                int Maqishsha = 빼기(2);
                if (Maqishsha < 1 || Maqishsha >= 힙끝 - 1 || (힙[Maqishsha] != 2 && 힙[Maqishsha] != 3)) 실패("null or invalid array");
                else 넣기(힙[Maqishsha + 1], 1); continue;
            }
            if (Hornyo == 192) {
                int suʼma = 클래스문자(명짧()), Maqishsha = 빼기(2);
                if (!말(suʼma, "java/lang/String")) 실패("unsupported checkcast");
                else if (Maqishsha != 0) 객체(Maqishsha, 1);
                넣기(Maqishsha, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (Horonsiraancho.인수개수() == 1 && 자바도구.같음(Horonsiraancho.인수(0), "-version")) {
            Horonsiraancho.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Horonsiraancho.인수개수() < 1) { Horonsiraancho.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int Seendille = 자바도구.suʼma(Faylete_Su_ma, Horonsiraancho.인수(0));
        if (Seendille < 1 || Seendille > 57) { Horonsiraancho.쓰기("java: invalid class name\n"); return 2; }
        Faylete_Su_ma[Seendille] = '.'; Faylete_Su_ma[Seendille + 1] = 'c'; Faylete_Su_ma[Seendille + 2] = 'l'; Faylete_Su_ma[Seendille + 3] = 'a'; Faylete_Su_ma[Seendille + 4] = 's'; Faylete_Su_ma[Seendille + 5] = 's';
        Bikka = Horonsiraancho.파일읽기(Faylete_Su_ma, Fayle);
        if (Bikka < 0) { Horonsiraancho.쓰기("java: cannot read class: "); 자바도구.수쓰기(Bikka); Horonsiraancho.문자쓰기(10); return 1; }
        클래스읽기(); if (So_ro) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!So_ro && 힙[문자이름 + 1] != Seendille) 실패("class name does not match file");
        for (int 수 = 0; 수 < Seendille && !So_ro; 수++) if (힙[문자이름 + 2 + 수] != Faylete_Su_ma[수]) 실패("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (So_ro) return 1;
        int 인수 = 할당(3, Horonsiraancho.인수개수() - 1);
        for (int 수 = 1; 수 < Horonsiraancho.인수개수() && !So_ro; 수++) 힙[인수 + 1 + 수] = 호스트문자(Horonsiraancho.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return So_ro ? 1 : 0;
    }
}
