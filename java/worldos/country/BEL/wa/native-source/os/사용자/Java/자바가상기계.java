// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fitchî/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fitchî = new int[16384], No_do_fitchî = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Grandeu, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean AROKE;

    static void 실패(String 말) {
        if (!AROKE) { 사용자.Sicrire("JVM error: "); 사용자.Sicrire(말); 사용자.문자쓰기(10); }
        AROKE = true;
    }
    static boolean 범위(int Enonder_2, int 길이) { return Enonder_2 >= 0 && 길이 >= 0 && Enonder_2 <= Grandeu - 길이; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fitchî[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int 길이) { if (!범위(읽기위치, 길이)) 실패("invalid attribute size"); else 읽기위치 += 길이; }
    static boolean 상검사(int limero, int 종류) {
        if (limero <= 0 || limero >= 상수수 || 상종류[limero] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Enonder_2, int 길이, String 말) {
        if (!범위(Enonder_2, 길이) || 길이 != 말.length()) return false;
        for (int limero = 0; limero < 길이; limero++) if (Fitchî[Enonder_2 + limero] != 말.charAt(limero)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int limero = 0; limero < 상나[가]; limero++) if (Fitchî[상가[가] + limero] != Fitchî[상가[나] + limero]) return false;
        return true;
    }
    static int 클래스문자(int limero) { return 상검사(limero, 7) && 상검사(상가[limero], 1) ? 상가[limero] : 0; }
    static int 참조이름(int limero) { return 상검사(limero, 12) && 상검사(상가[limero], 1) ? 상가[limero] : 0; }
    static int 참조형식(int limero) { return 상검사(limero, 12) && 상검사(상나[limero], 1) ? 상나[limero] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valixhance = 바이트();
        if (Valixhance == 'V' && 빈형) return 0;
        if (Valixhance == 'I' || Valixhance == 'B' || Valixhance == 'C' || Valixhance == 'S' || Valixhance == 'Z') return 1;
        if (Valixhance == '[') { 서술형(끝, false); return 2; }
        if (Valixhance == 'L') {
            int Enonder_2 = 읽기위치;
            while (읽기위치 < 끝 && Fitchî[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Enonder_2) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, limero = 함수형[함수];
        if (!상검사(limero, 1)) return;
        읽기위치 = 상가[limero]; int 끝 = 읽기위치 + 상나[limero];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!AROKE && 읽기위치 < 끝 && Fitchî[읽기위치] != ')') {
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
        for (int limero = 0; limero < 개수 && !AROKE; limero++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Valixhance) {
        if (Valixhance == 16 || Valixhance == 18 || Valixhance == 21 || Valixhance == 25 || Valixhance == 54 || Valixhance == 58 || Valixhance == 188) return 2;
        if (Valixhance == 17 || Valixhance == 19 || Valixhance == 132 || Valixhance >= 153 && Valixhance <= 167
            || Valixhance >= 178 && Valixhance <= 184 || Valixhance == 187 || Valixhance == 189 || Valixhance == 192 || Valixhance == 198 || Valixhance == 199) return 3;
        if (Valixhance >= 0 && Valixhance <= 8 || Valixhance >= 26 && Valixhance <= 29 || Valixhance >= 42 && Valixhance <= 46 || Valixhance == 50
            || Valixhance >= 59 && Valixhance <= 62 || Valixhance >= 75 && Valixhance <= 79 || Valixhance == 83 || Valixhance == 87 || Valixhance == 89 || Valixhance == 95
            || Valixhance == 96 || Valixhance == 100 || Valixhance == 104 || Valixhance == 108 || Valixhance == 112 || Valixhance == 116
            || Valixhance == 120 || Valixhance == 122 || Valixhance == 124 || Valixhance == 126 || Valixhance == 128 || Valixhance == 130
            || Valixhance >= 145 && Valixhance <= 147 || Valixhance == 172 || Valixhance == 176 || Valixhance == 177 || Valixhance == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int limero = 1; limero < 상수수 && !AROKE; limero++) {
            int 종류 = 바이트(); 상종류[limero] = 종류;
            if (종류 == 1) { 상나[limero] = 짧은수(); 상가[limero] = 읽기위치; 건너(상나[limero]); }
            else if (종류 == 3) 상가[limero] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[limero] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[limero] = 짧은수(); 상나[limero] = 짧은수(); }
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
        for (int limero = 0; limero < 함수수 && !AROKE; limero++) {
            함수권한[limero] = 짧은수(); 함수명[limero] = 짧은수(); 함수형[limero] = 짧은수();
            상검사(함수명[limero], 1); 서술읽기(limero);
            if ((함수권한[limero] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[limero] & 8) == 0 && !말(함수명[limero], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[limero], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < limero; 앞++) if (같은말(함수명[앞], 함수명[limero]) && 같은말(함수형[앞], 함수형[limero])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !AROKE; 속성++) {
                int No = 짧은수(), 길이 = 정수(), Enonder_2 = 읽기위치;
                if (!범위(Enonder_2, 길이)) { 실패("truncated method attribute"); break; }
                if (말(No, "Code")) {
                    if (함수시작[limero] != 0) 실패("duplicate Code attribute");
                    함수스택[limero] = 짧은수(); 함수지역[limero] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[limero] > 128 || 함수지역[limero] > 128 || 함수지역[limero] < 함수인수수[limero]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[limero] = 읽기위치; 건너(코드길이); 함수끝[limero] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Enonder_2 + 길이) 실패("Code attribute size mismatch");
                } else 건너(길이);
            }
            if (함수시작[limero] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[limero];
            while (칸 < 함수끝[limero] && !AROKE) {
                int 길이 = 명령길이(Fitchî[칸]);
                if (길이 == 0 || 길이 > 함수끝[limero] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = limero + 1; 칸 += 길이;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[limero];
            while (칸 < 함수끝[limero] && !AROKE) {
                int Valixhance = Fitchî[칸];
                if (Valixhance >= 153 && Valixhance <= 167 || Valixhance == 198 || Valixhance == 199) {
                    int 목적 = 칸 + (short)(Fitchî[칸 + 1] << 8 | Fitchî[칸 + 2]);
                    if (목적 < 함수시작[limero] || 목적 >= 함수끝[limero] || 경계[목적] != limero + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valixhance);
            }
        }
        if (!AROKE) 속성건너();
        if (읽기위치 != Grandeu) 실패("extra class file data");
    }
    static int 할당(int 종류, int 길이) {
        if (길이 < 0 || 길이 > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += 길이 + 2; 힙[참조] = 종류; 힙[참조 + 1] = 길이;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (AROKE) return 0;
        int 끝 = 상가[번호] + 상나[번호], limero = 상가[번호], 길이 = 0;
        while (limero < 끝 && !AROKE) {
            int Valixhance = Fitchî[limero++];
            if (Valixhance == 0) 실패("invalid modified UTF-8");
            else if (Valixhance >= 192 && Valixhance <= 223 && limero < 끝) {
                int 다음 = Fitchî[limero++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Valixhance = (Valixhance & 31) << 6 | 다음 & 63;
                if (Valixhance != 0 && Valixhance < 128) 실패("overlong modified UTF-8");
            } else if (Valixhance >= 224 && Valixhance <= 239 && limero + 1 < 끝) {
                int 가 = Fitchî[limero++], 나 = Fitchî[limero++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valixhance = (Valixhance & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valixhance < 2048) 실패("overlong modified UTF-8");
            } else if (Valixhance >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + 길이++] = Valixhance;
        }
        힙[참조 + 1] = 길이; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valixhance) {
        int 참조 = 할당(1, Valixhance.length()); if (AROKE) return 0;
        for (int limero = 0; limero < Valixhance.length(); limero++) 힙[참조 + 2 + limero] = Valixhance.charAt(limero);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Sicrire("null"); return; }
        if (!객체(참조, 1)) return;
        for (int limero = 0; limero < 힙[참조 + 1]; limero++) 사용자.문자쓰기(힙[참조 + 2 + limero]);
    }
    static int 수문자(int Valixhance) {
        int 참조 = 할당(1, 11); if (AROKE) return 0;
        int 길이 = 0;
        if (Valixhance < 0) 힙[참조 + 2 + 길이++] = '-'; else Valixhance = -Valixhance;
        int 자리 = 1000000000; boolean Enonder_2 = false;
        while (자리 != 0) {
            int limero = -(Valixhance / 자리);
            if (limero != 0 || Enonder_2 || 자리 == 1) { 힙[참조 + 2 + 길이++] = '0' + limero; Enonder_2 = true; }
            Valixhance %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = 길이; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int 길이 = 힙[참조 + 1], limero = 0, Valixhance = 0; boolean 음수 = false;
        if (길이 > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; limero++; }
        if (limero == 길이) 실패("NumberFormatException");
        for (; limero < 길이 && !AROKE; limero++) {
            int 숫자 = 힙[참조 + 2 + limero] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valixhance < -214748364 || Valixhance == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Valixhance = Valixhance * 10 - 숫자;
        }
        return 음수 ? Valixhance : -Valixhance;
    }
    static void 넣기(int Valixhance, int 형) {
        if (AROKE) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valixhance; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (AROKE) return 0;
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
        int Valixhance = 빼기(형); 지역값[틀 * 128 + 번호] = Valixhance; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Eplaeçmint = 틀위치[틀];
        if (Eplaeçmint < 함수시작[틀함수[틀]] || Eplaeçmint >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fitchî[Eplaeçmint];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int Eplaeçmint) {
        int 함수 = 틀함수[틀];
        if (Eplaeçmint < 함수시작[함수] || Eplaeçmint >= 함수끝[함수] || 경계[Eplaeçmint] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = Eplaeçmint;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int limero = 0; limero < 128; limero++) 지역형[다음 * 128 + limero] = 0;
        for (int limero = 함수인수수[함수] - 1; limero >= 0; limero--) {
            지역값[다음 * 128 + limero] = 빼기(함수인수형[함수 * 16 + limero]); 지역형[다음 * 128 + limero] = 함수인수형[함수 * 16 + limero];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valixhance = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valixhance, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int No, int 형식, int Comande) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (Comande == 183 && 말(No, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || AROKE) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int 길이 = 힙[파일이름 + 1];
            if (길이 < 1 || 길이 > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < 길이; 칸++) {
                int Valixhance = 힙[파일이름 + 2 + 칸];
                if (Valixhance < 1 || Valixhance > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valixhance;
            }
            흐름파일이름[길이] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Comande != 182) { 실패("invalid file stream invocation"); return; }
        int Accion = -1, Valixhance = 0;
        if (말(No, "close") && 말(형식, "()V")) Accion = 0;
        if (!출력 && 말(No, "read") && 말(형식, "()I")) Accion = 1;
        if (출력 && 말(No, "write") && 말(형식, "(I)V")) { Accion = 2; Valixhance = 빼기(1); }
        if (Accion < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || AROKE) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Accion == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Accion == 1) {
            int rizultat = 사용자.파일한바이트읽기(서술자);
            if (rizultat < -1) 실패("IOException: read failed"); else 넣기(rizultat, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valixhance) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Comande) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), No = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (AROKE) return;
        if (같은말(소유, 클래스명)) {
            if (Comande != 184) { 실패("only static user methods are supported"); return; }
            for (int limero = 0; limero < 함수수; limero++) if (같은말(No, 함수명[limero]) && 같은말(형식, 함수형[limero])) {
                if ((함수권한[limero] & 8) == 0) 실패("method is not static"); else 호출(limero);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, No, 형식, Comande); return;
        }
        if (Comande == 184 && 말(소유, "java/lang/Integer") && 말(No, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Comande == 182 && 말(소유, "java/io/PrintStream") && (말(No, "println") || 말(No, "print"))) {
            int 형 = 0, Valixhance = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valixhance = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valixhance = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valixhance = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valixhance = 빼기(2); }
            else if (!말(형식, "()V") || !말(No, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (AROKE) return;
            if (형 == 1) 자바도구.수쓰기(Valixhance);
            if (형 == 2) 사용자.Sicrire(Valixhance == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valixhance & 65535);
            if (형 == 4) 글쓰기(Valixhance);
            if (말(No, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Comande == 182 && 말(소유, "java/lang/String")) {
            if (말(No, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(No, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Comande == 183 && 말(No, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Comande == 182 && 말(No, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Comande == 182 && 말(No, "append")) {
                int Tecse = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Tecse = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Tecse = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valixhance = 빼기(1); Tecse = 할당(1, 1); if (!AROKE) 힙[Tecse + 2] = Valixhance & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Tecse = 빼기(2); if (Tecse == 0) Tecse = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(Tecse, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Tecse + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (AROKE) return;
                for (int limero = 0; limero < 앞길이; limero++) 힙[새글 + 2 + limero] = 힙[앞 + 2 + limero];
                for (int limero = 0; limero < 뒤길이; limero++) 힙[새글 + 2 + 앞길이 + limero] = 힙[Tecse + 2 + limero];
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
        while (틀 >= 0 && !AROKE) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Enonder_2 = 틀위치[틀], Valixhance = 명바();
            if (AROKE) break;
            if (Valixhance == 0) continue;
            if (Valixhance == 1) { 넣기(0, 2); continue; }
            if (Valixhance >= 2 && Valixhance <= 8) { 넣기(Valixhance - 3, 1); continue; }
            if (Valixhance == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valixhance == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valixhance == 18 || Valixhance == 19) {
                int limero = Valixhance == 18 ? 명바() : 명짧();
                if (limero <= 0 || limero >= 상수수) 실패("invalid ldc constant");
                else if (상종류[limero] == 3) 넣기(상가[limero], 1);
                else if (상종류[limero] == 8) 넣기(상문자(상가[limero]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Valixhance == 21 || Valixhance == 25) { 지역읽기(명바(), Valixhance == 21 ? 1 : 2); continue; }
            if (Valixhance >= 26 && Valixhance <= 29) { 지역읽기(Valixhance - 26, 1); continue; }
            if (Valixhance >= 42 && Valixhance <= 45) { 지역읽기(Valixhance - 42, 2); continue; }
            if (Valixhance == 54 || Valixhance == 58) { 지역쓰기(명바(), Valixhance == 54 ? 1 : 2); continue; }
            if (Valixhance >= 59 && Valixhance <= 62) { 지역쓰기(Valixhance - 59, 1); continue; }
            if (Valixhance >= 75 && Valixhance <= 78) { 지역쓰기(Valixhance - 75, 2); continue; }
            if (Valixhance == 46 || Valixhance == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valixhance == 46 ? 2 : 3);
                if (!AROKE) 넣기(힙[칸], Valixhance == 46 ? 1 : 2); continue;
            }
            if (Valixhance == 79 || Valixhance == 83) {
                int 원소 = 빼기(Valixhance == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valixhance == 79 ? 2 : 3);
                if (Valixhance == 83 && 원소 != 0) 객체(원소, 1);
                if (!AROKE) 힙[칸] = 원소; continue;
            }
            if (Valixhance == 87) { 빼기(0); continue; }
            if (Valixhance == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valixhance == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valixhance == 96 || Valixhance == 100 || Valixhance == 104 || Valixhance == 108 || Valixhance == 112 || Valixhance == 120
                || Valixhance == 122 || Valixhance == 124 || Valixhance == 126 || Valixhance == 128 || Valixhance == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), rizultat = 0;
                if ((Valixhance == 108 || Valixhance == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valixhance == 96) rizultat = 가 + 나;
                if (Valixhance == 100) rizultat = 가 - 나;
                if (Valixhance == 104) rizultat = 가 * 나;
                if (Valixhance == 108) rizultat = 가 / 나;
                if (Valixhance == 112) rizultat = 가 % 나;
                if (Valixhance == 120) rizultat = 가 << 나;
                if (Valixhance == 122) rizultat = 가 >> 나;
                if (Valixhance == 124) rizultat = 가 >>> 나;
                if (Valixhance == 126) rizultat = 가 & 나;
                if (Valixhance == 128) rizultat = 가 | 나;
                if (Valixhance == 130) rizultat = 가 ^ 나;
                넣기(rizultat, 1); continue;
            }
            if (Valixhance == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valixhance == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valixhance >= 145 && Valixhance <= 147) {
                int limero = 빼기(1); 넣기(Valixhance == 145 ? (byte)limero : Valixhance == 146 ? (char)limero : (short)limero, 1); continue;
            }
            if (Valixhance >= 153 && Valixhance <= 167 || Valixhance == 198 || Valixhance == 199) {
                int 목적 = Enonder_2 + (short)명짧(); boolean 갈까 = Valixhance == 167;
                if (Valixhance >= 153 && Valixhance <= 158) {
                    int limero = 빼기(1); 갈까 = Valixhance == 153 ? limero == 0 : Valixhance == 154 ? limero != 0 : Valixhance == 155 ? limero < 0 : Valixhance == 156 ? limero >= 0 : Valixhance == 157 ? limero > 0 : limero <= 0;
                } else if (Valixhance >= 159 && Valixhance <= 166) {
                    int 나 = 빼기(Valixhance >= 165 ? 2 : 1), 가 = 빼기(Valixhance >= 165 ? 2 : 1);
                    갈까 = Valixhance == 159 || Valixhance == 165 ? 가 == 나 : Valixhance == 160 || Valixhance == 166 ? 가 != 나 : Valixhance == 161 ? 가 < 나 : Valixhance == 162 ? 가 >= 나 : Valixhance == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valixhance == 198 || Valixhance == 199) { int limero = 빼기(2); 갈까 = Valixhance == 198 ? limero == 0 : limero != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valixhance == 172 || Valixhance == 176 || Valixhance == 177) { 반환(Valixhance == 172 ? 1 : Valixhance == 176 ? 2 : 0); continue; }
            if (Valixhance == 178) {
                int limero = 명짧(); if (!상검사(limero, 9)) continue;
                if (!말(클래스문자(상가[limero]), "java/lang/System") || !말(참조이름(상나[limero]), "out")
                    || !말(참조형식(상나[limero]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valixhance == 182 || Valixhance == 183 || Valixhance == 184) { 함수호출(명짧(), Valixhance); continue; }
            if (Valixhance == 187) {
                int No = 클래스문자(명짧());
                if (말(No, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(No, "java/io/FileInputStream") || 말(No, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(No, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!AROKE) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valixhance == 188 || Valixhance == 189) {
                if (Valixhance == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int 길이 = 빼기(1); 넣기(할당(Valixhance == 188 ? 2 : 3, 길이), 2); continue;
            }
            if (Valixhance == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valixhance == 192) {
                int No = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(No, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Enonder_2() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Årgumints(0), "-version")) {
            사용자.Sicrire("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Sicrire("Usage: java CLASS [ARGS]\n"); return 2; }
        int 길이 = 자바도구.No(No_do_fitchî, 사용자.Årgumints(0));
        if (길이 < 1 || 길이 > 57) { 사용자.Sicrire("java: invalid class name\n"); return 2; }
        No_do_fitchî[길이] = '.'; No_do_fitchî[길이 + 1] = 'c'; No_do_fitchî[길이 + 2] = 'l'; No_do_fitchî[길이 + 3] = 'a'; No_do_fitchî[길이 + 4] = 's'; No_do_fitchî[길이 + 5] = 's';
        Grandeu = 사용자.파일읽기(No_do_fitchî, Fitchî);
        if (Grandeu < 0) { 사용자.Sicrire("java: cannot read class: "); 자바도구.수쓰기(Grandeu); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (AROKE) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!AROKE && 힙[문자이름 + 1] != 길이) 실패("class name does not match file");
        for (int limero = 0; limero < 길이 && !AROKE; limero++) if (힙[문자이름 + 2 + limero] != No_do_fitchî[limero]) 실패("class name does not match file");
        int 진입 = -1;
        for (int limero = 0; limero < 함수수; limero++) if (말(함수명[limero], "main") && 말(함수형[limero], "([Ljava/lang/String;)V") && (함수권한[limero] & 9) == 9) 진입 = limero;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (AROKE) return 1;
        int Årgumints = 할당(3, 사용자.인수개수() - 1);
        for (int limero = 1; limero < 사용자.인수개수() && !AROKE; limero++) 힙[Årgumints + 1 + limero] = 호스트문자(사용자.Årgumints(limero));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Årgumints; 지역형[0] = 2;
        실행(); return AROKE ? 1 : 0;
    }
}
