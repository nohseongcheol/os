// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. archìviu/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] archìviu = new int[16384], Nùmene_file = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Mannària, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Faddina;

    static void 실패(String 말) {
        if (!Faddina) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Faddina = true;
    }
    static boolean 범위(int 시작, int Longària) { return 시작 >= 0 && Longària >= 0 && 시작 <= Mannària - Longària; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return archìviu[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int Longària) { if (!범위(읽기위치, Longària)) 실패("invalid attribute size"); else 읽기위치 += Longària; }
    static boolean 상검사(int numeru, int 종류) {
        if (numeru <= 0 || numeru >= 상수수 || 상종류[numeru] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int Longària, String 말) {
        if (!범위(시작, Longària) || Longària != 말.length()) return false;
        for (int numeru = 0; numeru < Longària; numeru++) if (archìviu[시작 + numeru] != 말.charAt(numeru)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int numeru = 0; numeru < 상나[가]; numeru++) if (archìviu[상가[가] + numeru] != archìviu[상가[나] + numeru]) return false;
        return true;
    }
    static int 클래스문자(int numeru) { return 상검사(numeru, 7) && 상검사(상가[numeru], 1) ? 상가[numeru] : 0; }
    static int 참조이름(int numeru) { return 상검사(numeru, 12) && 상검사(상가[numeru], 1) ? 상가[numeru] : 0; }
    static int 참조형식(int numeru) { return 상검사(numeru, 12) && 상검사(상나[numeru], 1) ? 상나[numeru] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valore = 바이트();
        if (Valore == 'V' && 빈형) return 0;
        if (Valore == 'I' || Valore == 'B' || Valore == 'C' || Valore == 'S' || Valore == 'Z') return 1;
        if (Valore == '[') { 서술형(끝, false); return 2; }
        if (Valore == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && archìviu[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, numeru = 함수형[함수];
        if (!상검사(numeru, 1)) return;
        읽기위치 = 상가[numeru]; int 끝 = 읽기위치 + 상나[numeru];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Faddina && 읽기위치 < 끝 && archìviu[읽기위치] != ')') {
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
        for (int numeru = 0; numeru < 개수 && !Faddina; numeru++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Valore) {
        if (Valore == 16 || Valore == 18 || Valore == 21 || Valore == 25 || Valore == 54 || Valore == 58 || Valore == 188) return 2;
        if (Valore == 17 || Valore == 19 || Valore == 132 || Valore >= 153 && Valore <= 167
            || Valore >= 178 && Valore <= 184 || Valore == 187 || Valore == 189 || Valore == 192 || Valore == 198 || Valore == 199) return 3;
        if (Valore >= 0 && Valore <= 8 || Valore >= 26 && Valore <= 29 || Valore >= 42 && Valore <= 46 || Valore == 50
            || Valore >= 59 && Valore <= 62 || Valore >= 75 && Valore <= 79 || Valore == 83 || Valore == 87 || Valore == 89 || Valore == 95
            || Valore == 96 || Valore == 100 || Valore == 104 || Valore == 108 || Valore == 112 || Valore == 116
            || Valore == 120 || Valore == 122 || Valore == 124 || Valore == 126 || Valore == 128 || Valore == 130
            || Valore >= 145 && Valore <= 147 || Valore == 172 || Valore == 176 || Valore == 177 || Valore == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int numeru = 1; numeru < 상수수 && !Faddina; numeru++) {
            int 종류 = 바이트(); 상종류[numeru] = 종류;
            if (종류 == 1) { 상나[numeru] = 짧은수(); 상가[numeru] = 읽기위치; 건너(상나[numeru]); }
            else if (종류 == 3) 상가[numeru] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[numeru] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[numeru] = 짧은수(); 상나[numeru] = 짧은수(); }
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
        for (int numeru = 0; numeru < 함수수 && !Faddina; numeru++) {
            함수권한[numeru] = 짧은수(); 함수명[numeru] = 짧은수(); 함수형[numeru] = 짧은수();
            상검사(함수명[numeru], 1); 서술읽기(numeru);
            if ((함수권한[numeru] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[numeru] & 8) == 0 && !말(함수명[numeru], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[numeru], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < numeru; 앞++) if (같은말(함수명[앞], 함수명[numeru]) && 같은말(함수형[앞], 함수형[numeru])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Faddina; 속성++) {
                int Nùmene = 짧은수(), Longària = 정수(), 시작 = 읽기위치;
                if (!범위(시작, Longària)) { 실패("truncated method attribute"); break; }
                if (말(Nùmene, "Code")) {
                    if (함수시작[numeru] != 0) 실패("duplicate Code attribute");
                    함수스택[numeru] = 짧은수(); 함수지역[numeru] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[numeru] > 128 || 함수지역[numeru] > 128 || 함수지역[numeru] < 함수인수수[numeru]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[numeru] = 읽기위치; 건너(코드길이); 함수끝[numeru] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + Longària) 실패("Code attribute size mismatch");
                } else 건너(Longària);
            }
            if (함수시작[numeru] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[numeru];
            while (칸 < 함수끝[numeru] && !Faddina) {
                int Longària = 명령길이(archìviu[칸]);
                if (Longària == 0 || Longària > 함수끝[numeru] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = numeru + 1; 칸 += Longària;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[numeru];
            while (칸 < 함수끝[numeru] && !Faddina) {
                int Valore = archìviu[칸];
                if (Valore >= 153 && Valore <= 167 || Valore == 198 || Valore == 199) {
                    int 목적 = 칸 + (short)(archìviu[칸 + 1] << 8 | archìviu[칸 + 2]);
                    if (목적 < 함수시작[numeru] || 목적 >= 함수끝[numeru] || 경계[목적] != numeru + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valore);
            }
        }
        if (!Faddina) 속성건너();
        if (읽기위치 != Mannària) 실패("extra class file data");
    }
    static int 할당(int 종류, int Longària) {
        if (Longària < 0 || Longària > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += Longària + 2; 힙[참조] = 종류; 힙[참조 + 1] = Longària;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Faddina) return 0;
        int 끝 = 상가[번호] + 상나[번호], numeru = 상가[번호], Longària = 0;
        while (numeru < 끝 && !Faddina) {
            int Valore = archìviu[numeru++];
            if (Valore == 0) 실패("invalid modified UTF-8");
            else if (Valore >= 192 && Valore <= 223 && numeru < 끝) {
                int Imbeniente = archìviu[numeru++];
                if ((Imbeniente & 192) != 128) 실패("invalid modified UTF-8");
                Valore = (Valore & 31) << 6 | Imbeniente & 63;
                if (Valore != 0 && Valore < 128) 실패("overlong modified UTF-8");
            } else if (Valore >= 224 && Valore <= 239 && numeru + 1 < 끝) {
                int 가 = archìviu[numeru++], 나 = archìviu[numeru++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valore = (Valore & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valore < 2048) 실패("overlong modified UTF-8");
            } else if (Valore >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + Longària++] = Valore;
        }
        힙[참조 + 1] = Longària; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valore) {
        int 참조 = 할당(1, Valore.length()); if (Faddina) return 0;
        for (int numeru = 0; numeru < Valore.length(); numeru++) 힙[참조 + 2 + numeru] = Valore.charAt(numeru);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int numeru = 0; numeru < 힙[참조 + 1]; numeru++) 사용자.문자쓰기(힙[참조 + 2 + numeru]);
    }
    static int 수문자(int Valore) {
        int 참조 = 할당(1, 11); if (Faddina) return 0;
        int Longària = 0;
        if (Valore < 0) 힙[참조 + 2 + Longària++] = '-'; else Valore = -Valore;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int numeru = -(Valore / 자리);
            if (numeru != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + Longària++] = '0' + numeru; 시작 = true; }
            Valore %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = Longària; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int Longària = 힙[참조 + 1], numeru = 0, Valore = 0; boolean 음수 = false;
        if (Longària > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; numeru++; }
        if (numeru == Longària) 실패("NumberFormatException");
        for (; numeru < Longària && !Faddina; numeru++) {
            int 숫자 = 힙[참조 + 2 + numeru] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valore < -214748364 || Valore == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Valore = Valore * 10 - 숫자;
        }
        return 음수 ? Valore : -Valore;
    }
    static void 넣기(int Valore, int 형) {
        if (Faddina) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valore; 스택형[칸] = 형;
    }
    static int sutratzione(int 형) {
        if (Faddina) return 0;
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
        int Valore = sutratzione(형); 지역값[틀 * 128 + 번호] = Valore; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int logu = 틀위치[틀];
        if (logu < 함수시작[틀함수[틀]] || logu >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return archìviu[logu];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int logu) {
        int 함수 = 틀함수[틀];
        if (logu < 함수시작[함수] || logu >= 함수끝[함수] || 경계[logu] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = logu;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int Imbeniente = 틀 + 1;
        for (int numeru = 0; numeru < 128; numeru++) 지역형[Imbeniente * 128 + numeru] = 0;
        for (int numeru = 함수인수수[함수] - 1; numeru >= 0; numeru--) {
            지역값[Imbeniente * 128 + numeru] = sutratzione(함수인수형[함수 * 16 + numeru]); 지역형[Imbeniente * 128 + numeru] = 함수인수형[함수 * 16 + numeru];
        }
        틀 = Imbeniente; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valore = 형 == 0 ? 0 : sutratzione(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valore, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nùmene, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Nùmene, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = sutratzione(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = sutratzione(2), 흐름 = sutratzione(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Faddina) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int Longària = 힙[파일이름 + 1];
            if (Longària < 1 || Longària > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < Longària; 칸++) {
                int Valore = 힙[파일이름 + 2 + 칸];
                if (Valore < 1 || Valore > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valore;
            }
            흐름파일이름[Longària] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int 동작 = -1, Valore = 0;
        if (말(Nùmene, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(Nùmene, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(Nùmene, "write") && 말(형식, "(I)V")) { 동작 = 2; Valore = sutratzione(1); }
        if (동작 < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = sutratzione(2);
        if (!객체(흐름, 종류) || Faddina) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (동작 == 1) {
            int efetu = 사용자.파일한바이트읽기(서술자);
            if (efetu < -1) 실패("IOException: read failed"); else 넣기(efetu, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valore) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nùmene = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Faddina) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int numeru = 0; numeru < 함수수; numeru++) if (같은말(Nùmene, 함수명[numeru]) && 같은말(형식, 함수형[numeru])) {
                if ((함수권한[numeru] & 8) == 0) 실패("method is not static"); else 호출(numeru);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nùmene, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Nùmene, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(sutratzione(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Nùmene, "println") || 말(Nùmene, "print"))) {
            int 형 = 0, Valore = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valore = sutratzione(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valore = sutratzione(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valore = sutratzione(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valore = sutratzione(2); }
            else if (!말(형식, "()V") || !말(Nùmene, "println")) 실패("unsupported print descriptor");
            if (sutratzione(2) != -1) 실패("invalid PrintStream receiver");
            if (Faddina) return;
            if (형 == 1) 자바도구.수쓰기(Valore);
            if (형 == 2) 사용자.쓰기(Valore == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valore & 65535);
            if (형 == 4) 글쓰기(Valore);
            if (말(Nùmene, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Nùmene, "length") && 말(형식, "()I")) {
                int 참조 = sutratzione(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nùmene, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = sutratzione(1), 참조 = sutratzione(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Nùmene, "<init>") && 말(형식, "()V")) { 객체(sutratzione(2), 4); return; }
            if (명령 == 182 && 말(Nùmene, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = sutratzione(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Nùmene, "append")) {
                int Testu = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Testu = 수문자(sutratzione(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Testu = 호스트문자(sutratzione(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valore = sutratzione(1); Testu = 할당(1, 1); if (!Faddina) 힙[Testu + 2] = Valore & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Testu = sutratzione(2); if (Testu == 0) Testu = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = sutratzione(2); if (!객체(참조, 4) || !객체(Testu, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Testu + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Faddina) return;
                for (int numeru = 0; numeru < 앞길이; numeru++) 힙[새글 + 2 + numeru] = 힙[앞 + 2 + numeru];
                for (int numeru = 0; numeru < 뒤길이; numeru++) 힙[새글 + 2 + 앞길이 + numeru] = 힙[Testu + 2 + numeru];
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
        while (틀 >= 0 && !Faddina) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Valore = 명바();
            if (Faddina) break;
            if (Valore == 0) continue;
            if (Valore == 1) { 넣기(0, 2); continue; }
            if (Valore >= 2 && Valore <= 8) { 넣기(Valore - 3, 1); continue; }
            if (Valore == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valore == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valore == 18 || Valore == 19) {
                int numeru = Valore == 18 ? 명바() : 명짧();
                if (numeru <= 0 || numeru >= 상수수) 실패("invalid ldc constant");
                else if (상종류[numeru] == 3) 넣기(상가[numeru], 1);
                else if (상종류[numeru] == 8) 넣기(상문자(상가[numeru]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Valore == 21 || Valore == 25) { 지역읽기(명바(), Valore == 21 ? 1 : 2); continue; }
            if (Valore >= 26 && Valore <= 29) { 지역읽기(Valore - 26, 1); continue; }
            if (Valore >= 42 && Valore <= 45) { 지역읽기(Valore - 42, 2); continue; }
            if (Valore == 54 || Valore == 58) { 지역쓰기(명바(), Valore == 54 ? 1 : 2); continue; }
            if (Valore >= 59 && Valore <= 62) { 지역쓰기(Valore - 59, 1); continue; }
            if (Valore >= 75 && Valore <= 78) { 지역쓰기(Valore - 75, 2); continue; }
            if (Valore == 46 || Valore == 50) {
                int 첨자 = sutratzione(1), 참조 = sutratzione(2), 칸 = 배열칸(참조, 첨자, Valore == 46 ? 2 : 3);
                if (!Faddina) 넣기(힙[칸], Valore == 46 ? 1 : 2); continue;
            }
            if (Valore == 79 || Valore == 83) {
                int 원소 = sutratzione(Valore == 79 ? 1 : 2), 첨자 = sutratzione(1), 참조 = sutratzione(2), 칸 = 배열칸(참조, 첨자, Valore == 79 ? 2 : 3);
                if (Valore == 83 && 원소 != 0) 객체(원소, 1);
                if (!Faddina) 힙[칸] = 원소; continue;
            }
            if (Valore == 87) { sutratzione(0); continue; }
            if (Valore == 89) { int 가 = sutratzione(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valore == 95) { int 가 = sutratzione(0), 가형 = 반환형, 나 = sutratzione(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valore == 96 || Valore == 100 || Valore == 104 || Valore == 108 || Valore == 112 || Valore == 120
                || Valore == 122 || Valore == 124 || Valore == 126 || Valore == 128 || Valore == 130) {
                int 나 = sutratzione(1), 가 = sutratzione(1), efetu = 0;
                if ((Valore == 108 || Valore == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valore == 96) efetu = 가 + 나;
                if (Valore == 100) efetu = 가 - 나;
                if (Valore == 104) efetu = 가 * 나;
                if (Valore == 108) efetu = 가 / 나;
                if (Valore == 112) efetu = 가 % 나;
                if (Valore == 120) efetu = 가 << 나;
                if (Valore == 122) efetu = 가 >> 나;
                if (Valore == 124) efetu = 가 >>> 나;
                if (Valore == 126) efetu = 가 & 나;
                if (Valore == 128) efetu = 가 | 나;
                if (Valore == 130) efetu = 가 ^ 나;
                넣기(efetu, 1); continue;
            }
            if (Valore == 116) { 넣기(-sutratzione(1), 1); continue; }
            if (Valore == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(sutratzione(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valore >= 145 && Valore <= 147) {
                int numeru = sutratzione(1); 넣기(Valore == 145 ? (byte)numeru : Valore == 146 ? (char)numeru : (short)numeru, 1); continue;
            }
            if (Valore >= 153 && Valore <= 167 || Valore == 198 || Valore == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Valore == 167;
                if (Valore >= 153 && Valore <= 158) {
                    int numeru = sutratzione(1); 갈까 = Valore == 153 ? numeru == 0 : Valore == 154 ? numeru != 0 : Valore == 155 ? numeru < 0 : Valore == 156 ? numeru >= 0 : Valore == 157 ? numeru > 0 : numeru <= 0;
                } else if (Valore >= 159 && Valore <= 166) {
                    int 나 = sutratzione(Valore >= 165 ? 2 : 1), 가 = sutratzione(Valore >= 165 ? 2 : 1);
                    갈까 = Valore == 159 || Valore == 165 ? 가 == 나 : Valore == 160 || Valore == 166 ? 가 != 나 : Valore == 161 ? 가 < 나 : Valore == 162 ? 가 >= 나 : Valore == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valore == 198 || Valore == 199) { int numeru = sutratzione(2); 갈까 = Valore == 198 ? numeru == 0 : numeru != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valore == 172 || Valore == 176 || Valore == 177) { 반환(Valore == 172 ? 1 : Valore == 176 ? 2 : 0); continue; }
            if (Valore == 178) {
                int numeru = 명짧(); if (!상검사(numeru, 9)) continue;
                if (!말(클래스문자(상가[numeru]), "java/lang/System") || !말(참조이름(상나[numeru]), "out")
                    || !말(참조형식(상나[numeru]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valore == 182 || Valore == 183 || Valore == 184) { 함수호출(명짧(), Valore); continue; }
            if (Valore == 187) {
                int Nùmene = 클래스문자(명짧());
                if (말(Nùmene, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nùmene, "java/io/FileInputStream") || 말(Nùmene, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nùmene, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Faddina) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valore == 188 || Valore == 189) {
                if (Valore == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int Longària = sutratzione(1); 넣기(할당(Valore == 188 ? 2 : 3, Longària), 2); continue;
            }
            if (Valore == 190) {
                int 참조 = sutratzione(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valore == 192) {
                int Nùmene = 클래스문자(명짧()), 참조 = sutratzione(2);
                if (!말(Nùmene, "java/lang/String")) 실패("unsupported checkcast");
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
        int Longària = 자바도구.Nùmene(Nùmene_file, 사용자.인수(0));
        if (Longària < 1 || Longària > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Nùmene_file[Longària] = '.'; Nùmene_file[Longària + 1] = 'c'; Nùmene_file[Longària + 2] = 'l'; Nùmene_file[Longària + 3] = 'a'; Nùmene_file[Longària + 4] = 's'; Nùmene_file[Longària + 5] = 's';
        Mannària = 사용자.파일읽기(Nùmene_file, archìviu);
        if (Mannària < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Mannària); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Faddina) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Faddina && 힙[문자이름 + 1] != Longària) 실패("class name does not match file");
        for (int numeru = 0; numeru < Longària && !Faddina; numeru++) if (힙[문자이름 + 2 + numeru] != Nùmene_file[numeru]) 실패("class name does not match file");
        int 진입 = -1;
        for (int numeru = 0; numeru < 함수수; numeru++) if (말(함수명[numeru], "main") && 말(함수형[numeru], "([Ljava/lang/String;)V") && (함수권한[numeru] & 9) == 9) 진입 = numeru;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Faddina) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int numeru = 1; numeru < 사용자.인수개수() && !Faddina; numeru++) 힙[인수 + 1 + numeru] = 호스트문자(사용자.인수(numeru));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Faddina ? 1 : 0;
    }
}
