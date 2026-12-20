// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Assiliaq/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Assiliaq = new int[16384], Filip_atia = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int 크기, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean 오류;

    static void 실패(String 말) {
        if (!오류) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        오류 = true;
    }
    static boolean 범위(int 시작, int 길이) { return 시작 >= 0 && 길이 >= 0 && 시작 <= 크기 - 길이; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Assiliaq[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int 길이) { if (!범위(읽기위치, 길이)) 실패("invalid attribute size"); else 읽기위치 += 길이; }
    static boolean 상검사(int normoru, int 종류) {
        if (normoru <= 0 || normoru >= 상수수 || 상종류[normoru] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int 길이, String 말) {
        if (!범위(시작, 길이) || 길이 != 말.length()) return false;
        for (int normoru = 0; normoru < 길이; normoru++) if (Assiliaq[시작 + normoru] != 말.charAt(normoru)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int normoru = 0; normoru < 상나[가]; normoru++) if (Assiliaq[상가[가] + normoru] != Assiliaq[상가[나] + normoru]) return false;
        return true;
    }
    static int 클래스문자(int normoru) { return 상검사(normoru, 7) && 상검사(상가[normoru], 1) ? 상가[normoru] : 0; }
    static int 참조이름(int normoru) { return 상검사(normoru, 12) && 상검사(상가[normoru], 1) ? 상가[normoru] : 0; }
    static int 참조형식(int normoru) { return 상검사(normoru, 12) && 상검사(상나[normoru], 1) ? 상나[normoru] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Nalinga = 바이트();
        if (Nalinga == 'V' && 빈형) return 0;
        if (Nalinga == 'I' || Nalinga == 'B' || Nalinga == 'C' || Nalinga == 'S' || Nalinga == 'Z') return 1;
        if (Nalinga == '[') { 서술형(끝, false); return 2; }
        if (Nalinga == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Assiliaq[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, normoru = 함수형[함수];
        if (!상검사(normoru, 1)) return;
        읽기위치 = 상가[normoru]; int 끝 = 읽기위치 + 상나[normoru];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!오류 && 읽기위치 < 끝 && Assiliaq[읽기위치] != ')') {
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
        for (int normoru = 0; normoru < 개수 && !오류; normoru++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Nalinga) {
        if (Nalinga == 16 || Nalinga == 18 || Nalinga == 21 || Nalinga == 25 || Nalinga == 54 || Nalinga == 58 || Nalinga == 188) return 2;
        if (Nalinga == 17 || Nalinga == 19 || Nalinga == 132 || Nalinga >= 153 && Nalinga <= 167
            || Nalinga >= 178 && Nalinga <= 184 || Nalinga == 187 || Nalinga == 189 || Nalinga == 192 || Nalinga == 198 || Nalinga == 199) return 3;
        if (Nalinga >= 0 && Nalinga <= 8 || Nalinga >= 26 && Nalinga <= 29 || Nalinga >= 42 && Nalinga <= 46 || Nalinga == 50
            || Nalinga >= 59 && Nalinga <= 62 || Nalinga >= 75 && Nalinga <= 79 || Nalinga == 83 || Nalinga == 87 || Nalinga == 89 || Nalinga == 95
            || Nalinga == 96 || Nalinga == 100 || Nalinga == 104 || Nalinga == 108 || Nalinga == 112 || Nalinga == 116
            || Nalinga == 120 || Nalinga == 122 || Nalinga == 124 || Nalinga == 126 || Nalinga == 128 || Nalinga == 130
            || Nalinga >= 145 && Nalinga <= 147 || Nalinga == 172 || Nalinga == 176 || Nalinga == 177 || Nalinga == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int normoru = 1; normoru < 상수수 && !오류; normoru++) {
            int 종류 = 바이트(); 상종류[normoru] = 종류;
            if (종류 == 1) { 상나[normoru] = 짧은수(); 상가[normoru] = 읽기위치; 건너(상나[normoru]); }
            else if (종류 == 3) 상가[normoru] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[normoru] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[normoru] = 짧은수(); 상나[normoru] = 짧은수(); }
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
        for (int normoru = 0; normoru < 함수수 && !오류; normoru++) {
            함수권한[normoru] = 짧은수(); 함수명[normoru] = 짧은수(); 함수형[normoru] = 짧은수();
            상검사(함수명[normoru], 1); 서술읽기(normoru);
            if ((함수권한[normoru] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[normoru] & 8) == 0 && !말(함수명[normoru], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[normoru], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < normoru; 앞++) if (같은말(함수명[앞], 함수명[normoru]) && 같은말(함수형[앞], 함수형[normoru])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !오류; 속성++) {
                int ateq = 짧은수(), 길이 = 정수(), 시작 = 읽기위치;
                if (!범위(시작, 길이)) { 실패("truncated method attribute"); break; }
                if (말(ateq, "Code")) {
                    if (함수시작[normoru] != 0) 실패("duplicate Code attribute");
                    함수스택[normoru] = 짧은수(); 함수지역[normoru] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[normoru] > 128 || 함수지역[normoru] > 128 || 함수지역[normoru] < 함수인수수[normoru]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[normoru] = 읽기위치; 건너(코드길이); 함수끝[normoru] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + 길이) 실패("Code attribute size mismatch");
                } else 건너(길이);
            }
            if (함수시작[normoru] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[normoru];
            while (칸 < 함수끝[normoru] && !오류) {
                int 길이 = 명령길이(Assiliaq[칸]);
                if (길이 == 0 || 길이 > 함수끝[normoru] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = normoru + 1; 칸 += 길이;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[normoru];
            while (칸 < 함수끝[normoru] && !오류) {
                int Nalinga = Assiliaq[칸];
                if (Nalinga >= 153 && Nalinga <= 167 || Nalinga == 198 || Nalinga == 199) {
                    int 목적 = 칸 + (short)(Assiliaq[칸 + 1] << 8 | Assiliaq[칸 + 2]);
                    if (목적 < 함수시작[normoru] || 목적 >= 함수끝[normoru] || 경계[목적] != normoru + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Nalinga);
            }
        }
        if (!오류) 속성건너();
        if (읽기위치 != 크기) 실패("extra class file data");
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
        int 참조 = 할당(1, 상나[번호]); if (오류) return 0;
        int 끝 = 상가[번호] + 상나[번호], normoru = 상가[번호], 길이 = 0;
        while (normoru < 끝 && !오류) {
            int Nalinga = Assiliaq[normoru++];
            if (Nalinga == 0) 실패("invalid modified UTF-8");
            else if (Nalinga >= 192 && Nalinga <= 223 && normoru < 끝) {
                int 다음 = Assiliaq[normoru++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Nalinga = (Nalinga & 31) << 6 | 다음 & 63;
                if (Nalinga != 0 && Nalinga < 128) 실패("overlong modified UTF-8");
            } else if (Nalinga >= 224 && Nalinga <= 239 && normoru + 1 < 끝) {
                int 가 = Assiliaq[normoru++], 나 = Assiliaq[normoru++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Nalinga = (Nalinga & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Nalinga < 2048) 실패("overlong modified UTF-8");
            } else if (Nalinga >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + 길이++] = Nalinga;
        }
        힙[참조 + 1] = 길이; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Nalinga) {
        int 참조 = 할당(1, Nalinga.length()); if (오류) return 0;
        for (int normoru = 0; normoru < Nalinga.length(); normoru++) 힙[참조 + 2 + normoru] = Nalinga.charAt(normoru);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int normoru = 0; normoru < 힙[참조 + 1]; normoru++) 사용자.문자쓰기(힙[참조 + 2 + normoru]);
    }
    static int 수문자(int Nalinga) {
        int 참조 = 할당(1, 11); if (오류) return 0;
        int 길이 = 0;
        if (Nalinga < 0) 힙[참조 + 2 + 길이++] = '-'; else Nalinga = -Nalinga;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int normoru = -(Nalinga / 자리);
            if (normoru != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + 길이++] = '0' + normoru; 시작 = true; }
            Nalinga %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = 길이; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int 길이 = 힙[참조 + 1], normoru = 0, Nalinga = 0; boolean 음수 = false;
        if (길이 > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; normoru++; }
        if (normoru == 길이) 실패("NumberFormatException");
        for (; normoru < 길이 && !오류; normoru++) {
            int 숫자 = 힙[참조 + 2 + normoru] - '0';
            if (숫자 < 0 || 숫자 > 9 || Nalinga < -214748364 || Nalinga == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Nalinga = Nalinga * 10 - 숫자;
        }
        return 음수 ? Nalinga : -Nalinga;
    }
    static void 넣기(int Nalinga, int 형) {
        if (오류) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Nalinga; 스택형[칸] = 형;
    }
    static int minus(int 형) {
        if (오류) return 0;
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
        int Nalinga = minus(형); 지역값[틀 * 128 + 번호] = Nalinga; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Assiliaq[위치];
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
        for (int normoru = 0; normoru < 128; normoru++) 지역형[다음 * 128 + normoru] = 0;
        for (int normoru = 함수인수수[함수] - 1; normoru >= 0; normoru--) {
            지역값[다음 * 128 + normoru] = minus(함수인수형[함수 * 16 + normoru]); 지역형[다음 * 128 + normoru] = 함수인수형[함수 * 16 + normoru];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Nalinga = 형 == 0 ? 0 : minus(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Nalinga, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int ateq, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(ateq, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = minus(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = minus(2), 흐름 = minus(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || 오류) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int 길이 = 힙[파일이름 + 1];
            if (길이 < 1 || 길이 > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < 길이; 칸++) {
                int Nalinga = 힙[파일이름 + 2 + 칸];
                if (Nalinga < 1 || Nalinga > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Nalinga;
            }
            흐름파일이름[길이] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int suliaq = -1, Nalinga = 0;
        if (말(ateq, "close") && 말(형식, "()V")) suliaq = 0;
        if (!출력 && 말(ateq, "read") && 말(형식, "()I")) suliaq = 1;
        if (출력 && 말(ateq, "write") && 말(형식, "(I)V")) { suliaq = 2; Nalinga = minus(1); }
        if (suliaq < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = minus(2);
        if (!객체(흐름, 종류) || 오류) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (suliaq == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (suliaq == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) 실패("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Nalinga) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), ateq = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (오류) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int normoru = 0; normoru < 함수수; normoru++) if (같은말(ateq, 함수명[normoru]) && 같은말(형식, 함수형[normoru])) {
                if ((함수권한[normoru] & 8) == 0) 실패("method is not static"); else 호출(normoru);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, ateq, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(ateq, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(minus(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(ateq, "println") || 말(ateq, "print"))) {
            int 형 = 0, Nalinga = 0;
            if (말(형식, "(I)V")) { 형 = 1; Nalinga = minus(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Nalinga = minus(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Nalinga = minus(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Nalinga = minus(2); }
            else if (!말(형식, "()V") || !말(ateq, "println")) 실패("unsupported print descriptor");
            if (minus(2) != -1) 실패("invalid PrintStream receiver");
            if (오류) return;
            if (형 == 1) 자바도구.수쓰기(Nalinga);
            if (형 == 2) 사용자.쓰기(Nalinga == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Nalinga & 65535);
            if (형 == 4) 글쓰기(Nalinga);
            if (말(ateq, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(ateq, "length") && 말(형식, "()I")) {
                int 참조 = minus(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(ateq, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = minus(1), 참조 = minus(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(ateq, "<init>") && 말(형식, "()V")) { 객체(minus(2), 4); return; }
            if (명령 == 182 && 말(ateq, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = minus(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(ateq, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(minus(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(minus(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Nalinga = minus(1); 글 = 할당(1, 1); if (!오류) 힙[글 + 2] = Nalinga & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = minus(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = minus(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (오류) return;
                for (int normoru = 0; normoru < 앞길이; normoru++) 힙[새글 + 2 + normoru] = 힙[앞 + 2 + normoru];
                for (int normoru = 0; normoru < 뒤길이; normoru++) 힙[새글 + 2 + 앞길이 + normoru] = 힙[글 + 2 + normoru];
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
        while (틀 >= 0 && !오류) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Nalinga = 명바();
            if (오류) break;
            if (Nalinga == 0) continue;
            if (Nalinga == 1) { 넣기(0, 2); continue; }
            if (Nalinga >= 2 && Nalinga <= 8) { 넣기(Nalinga - 3, 1); continue; }
            if (Nalinga == 16) { 넣기((byte)명바(), 1); continue; }
            if (Nalinga == 17) { 넣기((short)명짧(), 1); continue; }
            if (Nalinga == 18 || Nalinga == 19) {
                int normoru = Nalinga == 18 ? 명바() : 명짧();
                if (normoru <= 0 || normoru >= 상수수) 실패("invalid ldc constant");
                else if (상종류[normoru] == 3) 넣기(상가[normoru], 1);
                else if (상종류[normoru] == 8) 넣기(상문자(상가[normoru]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Nalinga == 21 || Nalinga == 25) { 지역읽기(명바(), Nalinga == 21 ? 1 : 2); continue; }
            if (Nalinga >= 26 && Nalinga <= 29) { 지역읽기(Nalinga - 26, 1); continue; }
            if (Nalinga >= 42 && Nalinga <= 45) { 지역읽기(Nalinga - 42, 2); continue; }
            if (Nalinga == 54 || Nalinga == 58) { 지역쓰기(명바(), Nalinga == 54 ? 1 : 2); continue; }
            if (Nalinga >= 59 && Nalinga <= 62) { 지역쓰기(Nalinga - 59, 1); continue; }
            if (Nalinga >= 75 && Nalinga <= 78) { 지역쓰기(Nalinga - 75, 2); continue; }
            if (Nalinga == 46 || Nalinga == 50) {
                int 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Nalinga == 46 ? 2 : 3);
                if (!오류) 넣기(힙[칸], Nalinga == 46 ? 1 : 2); continue;
            }
            if (Nalinga == 79 || Nalinga == 83) {
                int 원소 = minus(Nalinga == 79 ? 1 : 2), 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Nalinga == 79 ? 2 : 3);
                if (Nalinga == 83 && 원소 != 0) 객체(원소, 1);
                if (!오류) 힙[칸] = 원소; continue;
            }
            if (Nalinga == 87) { minus(0); continue; }
            if (Nalinga == 89) { int 가 = minus(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Nalinga == 95) { int 가 = minus(0), 가형 = 반환형, 나 = minus(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Nalinga == 96 || Nalinga == 100 || Nalinga == 104 || Nalinga == 108 || Nalinga == 112 || Nalinga == 120
                || Nalinga == 122 || Nalinga == 124 || Nalinga == 126 || Nalinga == 128 || Nalinga == 130) {
                int 나 = minus(1), 가 = minus(1), 결과 = 0;
                if ((Nalinga == 108 || Nalinga == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Nalinga == 96) 결과 = 가 + 나;
                if (Nalinga == 100) 결과 = 가 - 나;
                if (Nalinga == 104) 결과 = 가 * 나;
                if (Nalinga == 108) 결과 = 가 / 나;
                if (Nalinga == 112) 결과 = 가 % 나;
                if (Nalinga == 120) 결과 = 가 << 나;
                if (Nalinga == 122) 결과 = 가 >> 나;
                if (Nalinga == 124) 결과 = 가 >>> 나;
                if (Nalinga == 126) 결과 = 가 & 나;
                if (Nalinga == 128) 결과 = 가 | 나;
                if (Nalinga == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Nalinga == 116) { 넣기(-minus(1), 1); continue; }
            if (Nalinga == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(minus(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Nalinga >= 145 && Nalinga <= 147) {
                int normoru = minus(1); 넣기(Nalinga == 145 ? (byte)normoru : Nalinga == 146 ? (char)normoru : (short)normoru, 1); continue;
            }
            if (Nalinga >= 153 && Nalinga <= 167 || Nalinga == 198 || Nalinga == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Nalinga == 167;
                if (Nalinga >= 153 && Nalinga <= 158) {
                    int normoru = minus(1); 갈까 = Nalinga == 153 ? normoru == 0 : Nalinga == 154 ? normoru != 0 : Nalinga == 155 ? normoru < 0 : Nalinga == 156 ? normoru >= 0 : Nalinga == 157 ? normoru > 0 : normoru <= 0;
                } else if (Nalinga >= 159 && Nalinga <= 166) {
                    int 나 = minus(Nalinga >= 165 ? 2 : 1), 가 = minus(Nalinga >= 165 ? 2 : 1);
                    갈까 = Nalinga == 159 || Nalinga == 165 ? 가 == 나 : Nalinga == 160 || Nalinga == 166 ? 가 != 나 : Nalinga == 161 ? 가 < 나 : Nalinga == 162 ? 가 >= 나 : Nalinga == 163 ? 가 > 나 : 가 <= 나;
                } else if (Nalinga == 198 || Nalinga == 199) { int normoru = minus(2); 갈까 = Nalinga == 198 ? normoru == 0 : normoru != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Nalinga == 172 || Nalinga == 176 || Nalinga == 177) { 반환(Nalinga == 172 ? 1 : Nalinga == 176 ? 2 : 0); continue; }
            if (Nalinga == 178) {
                int normoru = 명짧(); if (!상검사(normoru, 9)) continue;
                if (!말(클래스문자(상가[normoru]), "java/lang/System") || !말(참조이름(상나[normoru]), "out")
                    || !말(참조형식(상나[normoru]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Nalinga == 182 || Nalinga == 183 || Nalinga == 184) { 함수호출(명짧(), Nalinga); continue; }
            if (Nalinga == 187) {
                int ateq = 클래스문자(명짧());
                if (말(ateq, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(ateq, "java/io/FileInputStream") || 말(ateq, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(ateq, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!오류) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Nalinga == 188 || Nalinga == 189) {
                if (Nalinga == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int 길이 = minus(1); 넣기(할당(Nalinga == 188 ? 2 : 3, 길이), 2); continue;
            }
            if (Nalinga == 190) {
                int 참조 = minus(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Nalinga == 192) {
                int ateq = 클래스문자(명짧()), 참조 = minus(2);
                if (!말(ateq, "java/lang/String")) 실패("unsupported checkcast");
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
        int 길이 = 자바도구.ateq(Filip_atia, 사용자.인수(0));
        if (길이 < 1 || 길이 > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Filip_atia[길이] = '.'; Filip_atia[길이 + 1] = 'c'; Filip_atia[길이 + 2] = 'l'; Filip_atia[길이 + 3] = 'a'; Filip_atia[길이 + 4] = 's'; Filip_atia[길이 + 5] = 's';
        크기 = 사용자.파일읽기(Filip_atia, Assiliaq);
        if (크기 < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(크기); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (오류) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!오류 && 힙[문자이름 + 1] != 길이) 실패("class name does not match file");
        for (int normoru = 0; normoru < 길이 && !오류; normoru++) if (힙[문자이름 + 2 + normoru] != Filip_atia[normoru]) 실패("class name does not match file");
        int 진입 = -1;
        for (int normoru = 0; normoru < 함수수; normoru++) if (말(함수명[normoru], "main") && 말(함수형[normoru], "([Ljava/lang/String;)V") && (함수권한[normoru] & 9) == 9) 진입 = normoru;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (오류) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int normoru = 1; normoru < 사용자.인수개수() && !오류; normoru++) 힙[인수 + 1 + normoru] = 호스트문자(사용자.인수(normoru));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return 오류 ? 1 : 0;
    }
}
