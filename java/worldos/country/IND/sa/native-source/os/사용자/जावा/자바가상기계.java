// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. सञ्चिका/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] सञ्चिका = new int[16384], सञ्चिकानाम = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] नेम = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int आकार, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean दोषः;

    static void असिद्धि(String 말) {
        if (!दोषः) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        दोषः = true;
    }
    static boolean 범위(int 시작, int द्राघिमन्) { return 시작 >= 0 && द्राघिमन् >= 0 && 시작 <= आकार - द्राघिमन्; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { असिद्धि("truncated class file"); return 0; }
        return सञ्चिका[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int द्राघिमन्) { if (!범위(읽기위치, द्राघिमन्)) असिद्धि("invalid attribute size"); else 읽기위치 += द्राघिमन्; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { असिद्धि("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int द्राघिमन्, String 말) {
        if (!범위(시작, द्राघिमन्) || द्राघिमन् != 말.length()) return false;
        for (int 수 = 0; 수 < द्राघिमन्; 수++) if (सञ्चिका[시작 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (सञ्चिका[상가[가] + 수] != सञ्चिका[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { असिद्धि("invalid descriptor"); return 0; }
        int मूल्यम् = 바이트();
        if (मूल्यम् == 'V' && 빈형) return 0;
        if (मूल्यम् == 'I' || मूल्यम् == 'B' || मूल्यम् == 'C' || मूल्यम् == 'S' || मूल्यम् == 'Z') return 1;
        if (मूल्यम् == '[') { 서술형(끝, false); return 2; }
        if (मूल्यम् == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && सञ्चिका[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) असिद्धि("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        असिद्धि("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, 수 = 함수형[함수];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') असिद्धि("invalid method descriptor");
        int 개수 = 0;
        while (!दोषः && 읽기위치 < 끝 && सञ्चिका[읽기위치] != ')') {
            if (개수 == 16) { असिद्धि("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') असिद्धि("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) असिद्धि("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !दोषः; 수++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int मूल्यम्) {
        if (मूल्यम् == 16 || मूल्यम् == 18 || मूल्यम् == 21 || मूल्यम् == 25 || मूल्यम् == 54 || मूल्यम् == 58 || मूल्यम् == 188) return 2;
        if (मूल्यम् == 17 || मूल्यम् == 19 || मूल्यम् == 132 || मूल्यम् >= 153 && मूल्यम् <= 167
            || मूल्यम् >= 178 && मूल्यम् <= 184 || मूल्यम् == 187 || मूल्यम् == 189 || मूल्यम् == 192 || मूल्यम् == 198 || मूल्यम् == 199) return 3;
        if (मूल्यम् >= 0 && मूल्यम् <= 8 || मूल्यम् >= 26 && मूल्यम् <= 29 || मूल्यम् >= 42 && मूल्यम् <= 46 || मूल्यम् == 50
            || मूल्यम् >= 59 && मूल्यम् <= 62 || मूल्यम् >= 75 && मूल्यम् <= 79 || मूल्यम् == 83 || मूल्यम् == 87 || मूल्यम् == 89 || मूल्यम् == 95
            || मूल्यम् == 96 || मूल्यम् == 100 || मूल्यम् == 104 || मूल्यम् == 108 || मूल्यम् == 112 || मूल्यम् == 116
            || मूल्यम् == 120 || मूल्यम् == 122 || मूल्यम् == 124 || मूल्यम् == 126 || मूल्यम् == 128 || मूल्यम् == 130
            || मूल्यम् >= 145 && मूल्यम् <= 147 || मूल्यम् == 172 || मूल्यम् == 176 || मूल्यम् == 177 || मूल्यम् == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) असिद्धि("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) असिद्धि("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { असिद्धि("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !दोषः; 수++) {
            int 종류 = 바이트(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[수] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
            else असिद्धि("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) असिद्धि("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) असिद्धि("inheritance unsupported");
        if (짧은수() != 0) असिद्धि("interfaces unsupported");
        if (짧은수() != 0) असिद्धि("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { असिद्धि("method count limit (32)"); return; }
        for (int 수 = 0; 수 < 함수수 && !दोषः; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) असिद्धि("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) असिद्धि("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) असिद्धि("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) असिद्धि("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !दोषः; 속성++) {
                int नामन् = 짧은수(), द्राघिमन् = 정수(), 시작 = 읽기위치;
                if (!범위(시작, द्राघिमन्)) { असिद्धि("truncated method attribute"); break; }
                if (말(नामन्, "Code")) {
                    if (함수시작[수] != 0) असिद्धि("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) असिद्धि("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) असिद्धि("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + द्राघिमन्) असिद्धि("Code attribute size mismatch");
                } else 건너(द्राघिमन्);
            }
            if (함수시작[수] == 0) असिद्धि("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !दोषः) {
                int द्राघिमन् = 명령길이(सञ्चिका[칸]);
                if (द्राघिमन् == 0 || द्राघिमन् > 함수끝[수] - 칸) { असिद्धि("unsupported or truncated bytecode"); break; }
                नेम[칸] = 수 + 1; 칸 += द्राघिमन्;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !दोषः) {
                int मूल्यम् = सञ्चिका[칸];
                if (मूल्यम् >= 153 && मूल्यम् <= 167 || मूल्यम् == 198 || मूल्यम् == 199) {
                    int 목적 = 칸 + (short)(सञ्चिका[칸 + 1] << 8 | सञ्चिका[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || नेम[목적] != 수 + 1) असिद्धि("invalid branch target");
                }
                칸 += 명령길이(मूल्यम्);
            }
        }
        if (!दोषः) 속성건너();
        if (읽기위치 != आकार) असिद्धि("extra class file data");
    }
    static int 할당(int 종류, int द्राघिमन्) {
        if (द्राघिमन् < 0 || द्राघिमन् > 힙.length - 힙끝 - 2) { असिद्धि("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += द्राघिमन् + 2; 힙[참조] = 종류; 힙[참조 + 1] = द्राघिमन्;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { असिद्धि("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (दोषः) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], द्राघिमन् = 0;
        while (수 < 끝 && !दोषः) {
            int मूल्यम् = सञ्चिका[수++];
            if (मूल्यम् == 0) असिद्धि("invalid modified UTF-8");
            else if (मूल्यम् >= 192 && मूल्यम् <= 223 && 수 < 끝) {
                int 다음 = सञ्चिका[수++];
                if ((다음 & 192) != 128) असिद्धि("invalid modified UTF-8");
                मूल्यम् = (मूल्यम् & 31) << 6 | 다음 & 63;
                if (मूल्यम् != 0 && मूल्यम् < 128) असिद्धि("overlong modified UTF-8");
            } else if (मूल्यम् >= 224 && मूल्यम् <= 239 && 수 + 1 < 끝) {
                int 가 = सञ्चिका[수++], 나 = सञ्चिका[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) असिद्धि("invalid modified UTF-8");
                मूल्यम् = (मूल्यम् & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (मूल्यम् < 2048) असिद्धि("overlong modified UTF-8");
            } else if (मूल्यम् >= 128) असिद्धि("invalid modified UTF-8");
            힙[참조 + 2 + द्राघिमन्++] = मूल्यम्;
        }
        힙[참조 + 1] = द्राघिमन्; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String मूल्यम्) {
        int 참조 = 할당(1, मूल्यम्.length()); if (दोषः) return 0;
        for (int 수 = 0; 수 < मूल्यम्.length(); 수++) 힙[참조 + 2 + 수] = मूल्यम्.charAt(수);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int 수 = 0; 수 < 힙[참조 + 1]; 수++) 사용자.문자쓰기(힙[참조 + 2 + 수]);
    }
    static int 수문자(int मूल्यम्) {
        int 참조 = 할당(1, 11); if (दोषः) return 0;
        int द्राघिमन् = 0;
        if (मूल्यम् < 0) 힙[참조 + 2 + द्राघिमन्++] = '-'; else मूल्यम् = -मूल्यम्;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(मूल्यम् / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + द्राघिमन्++] = '0' + 수; 시작 = true; }
            मूल्यम् %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = द्राघिमन्; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int द्राघिमन् = 힙[참조 + 1], 수 = 0, मूल्यम् = 0; boolean 음수 = false;
        if (द्राघिमन् > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; 수++; }
        if (수 == द्राघिमन्) असिद्धि("NumberFormatException");
        for (; 수 < द्राघिमन् && !दोषः; 수++) {
            int 숫자 = 힙[참조 + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || मूल्यम् < -214748364 || मूल्यम् == -214748364 && 숫자 > (음수 ? 8 : 7)) असिद्धि("NumberFormatException");
            मूल्यम् = मूल्यम् * 10 - 숫자;
        }
        return 음수 ? मूल्यम् : -मूल्यम्;
    }
    static void 넣기(int मूल्यम्, int 형) {
        if (दोषः) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { असिद्धि("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = मूल्यम्; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (दोषः) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { असिद्धि("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) असिद्धि("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { असिद्धि("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { असिद्धि("local index out of range"); return; }
        int मूल्यम् = 빼기(형); 지역값[틀 * 128 + 번호] = मूल्यम्; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { असिद्धि("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return सञ्चिका[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || नेम[위치] != 함수 + 1) असिद्धि("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { असिद्धि("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[다음 * 128 + 수] = 0;
        for (int 수 = 함수인수수[함수] - 1; 수 >= 0; 수--) {
            지역값[다음 * 128 + 수] = 빼기(함수인수형[함수 * 16 + 수]); 지역형[다음 * 128 + 수] = 함수인수형[함수 * 16 + 수];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { असिद्धि("return type mismatch"); return; }
        int मूल्यम् = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(मूल्यम्, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int नामन्, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(नामन्, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { असिद्धि("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || दोषः) return;
            if (힙[흐름 + 3] != 0) { असिद्धि("file stream already initialized"); return; }
            int द्राघिमन् = 힙[파일이름 + 1];
            if (द्राघिमन् < 1 || द्राघिमन् > 63) { असिद्धि("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < द्राघिमन्; 칸++) {
                int मूल्यम् = 힙[파일이름 + 2 + 칸];
                if (मूल्यम् < 1 || मूल्यम् > 127) { असिद्धि("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = मूल्यम्;
            }
            흐름파일이름[द्राघिमन्] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { असिद्धि("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { असिद्धि("invalid file stream invocation"); return; }
        int कर्मन् = -1, मूल्यम् = 0;
        if (말(नामन्, "close") && 말(형식, "()V")) कर्मन् = 0;
        if (!출력 && 말(नामन्, "read") && 말(형식, "()I")) कर्मन् = 1;
        if (출력 && 말(नामन्, "write") && 말(형식, "(I)V")) { कर्मन् = 2; मूल्यम् = 빼기(1); }
        if (कर्मन् < 0) { असिद्धि("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || दोषः) return;
        if (힙[흐름 + 3] == 0) { असिद्धि("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (कर्मन् == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) असिद्धि("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { असिद्धि("IOException: stream closed"); return; }
        if (कर्मन् == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) असिद्धि("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, मूल्यम्) != 1) असिद्धि("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), नामन् = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (दोषः) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { असिद्धि("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(नामन्, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) असिद्धि("method is not static"); else 호출(수);
                return;
            }
            असिद्धि("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, नामन्, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(नामन्, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(नामन्, "println") || 말(नामन्, "print"))) {
            int 형 = 0, मूल्यम् = 0;
            if (말(형식, "(I)V")) { 형 = 1; मूल्यम् = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; मूल्यम् = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; मूल्यम् = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; मूल्यम् = 빼기(2); }
            else if (!말(형식, "()V") || !말(नामन्, "println")) असिद्धि("unsupported print descriptor");
            if (빼기(2) != -1) असिद्धि("invalid PrintStream receiver");
            if (दोषः) return;
            if (형 == 1) 자바도구.수쓰기(मूल्यम्);
            if (형 == 2) 사용자.쓰기(मूल्यम् == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(मूल्यम् & 65535);
            if (형 == 4) 글쓰기(मूल्यम्);
            if (말(नामन्, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(नामन्, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(नामन्, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) असिद्धि("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(नामन्, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(नामन्, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(नामन्, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int मूल्यम् = 빼기(1); 글 = 할당(1, 1); if (!दोषः) 힙[글 + 2] = मूल्यम् & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { असिद्धि("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (दोषः) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[글 + 2 + 수];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        असिद्धि("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { असिद्धि("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !दोषः) {
            if (--남음 == 0) { असिद्धि("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], मूल्यम् = 명바();
            if (दोषः) break;
            if (मूल्यम् == 0) continue;
            if (मूल्यम् == 1) { 넣기(0, 2); continue; }
            if (मूल्यम् >= 2 && मूल्यम् <= 8) { 넣기(मूल्यम् - 3, 1); continue; }
            if (मूल्यम् == 16) { 넣기((byte)명바(), 1); continue; }
            if (मूल्यम् == 17) { 넣기((short)명짧(), 1); continue; }
            if (मूल्यम् == 18 || मूल्यम् == 19) {
                int 수 = मूल्यम् == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) असिद्धि("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else असिद्धि("unsupported ldc constant");
                continue;
            }
            if (मूल्यम् == 21 || मूल्यम् == 25) { 지역읽기(명바(), मूल्यम् == 21 ? 1 : 2); continue; }
            if (मूल्यम् >= 26 && मूल्यम् <= 29) { 지역읽기(मूल्यम् - 26, 1); continue; }
            if (मूल्यम् >= 42 && मूल्यम् <= 45) { 지역읽기(मूल्यम् - 42, 2); continue; }
            if (मूल्यम् == 54 || मूल्यम् == 58) { 지역쓰기(명바(), मूल्यम् == 54 ? 1 : 2); continue; }
            if (मूल्यम् >= 59 && मूल्यम् <= 62) { 지역쓰기(मूल्यम् - 59, 1); continue; }
            if (मूल्यम् >= 75 && मूल्यम् <= 78) { 지역쓰기(मूल्यम् - 75, 2); continue; }
            if (मूल्यम् == 46 || मूल्यम् == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, मूल्यम् == 46 ? 2 : 3);
                if (!दोषः) 넣기(힙[칸], मूल्यम् == 46 ? 1 : 2); continue;
            }
            if (मूल्यम् == 79 || मूल्यम् == 83) {
                int 원소 = 빼기(मूल्यम् == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, मूल्यम् == 79 ? 2 : 3);
                if (मूल्यम् == 83 && 원소 != 0) 객체(원소, 1);
                if (!दोषः) 힙[칸] = 원소; continue;
            }
            if (मूल्यम् == 87) { 빼기(0); continue; }
            if (मूल्यम् == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (मूल्यम् == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (मूल्यम् == 96 || मूल्यम् == 100 || मूल्यम् == 104 || मूल्यम् == 108 || मूल्यम् == 112 || मूल्यम् == 120
                || मूल्यम् == 122 || मूल्यम् == 124 || मूल्यम् == 126 || मूल्यम् == 128 || मूल्यम् == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), 결과 = 0;
                if ((मूल्यम् == 108 || मूल्यम् == 112) && 나 == 0) { असिद्धि("ArithmeticException: / by zero"); continue; }
                if (मूल्यम् == 96) 결과 = 가 + 나;
                if (मूल्यम् == 100) 결과 = 가 - 나;
                if (मूल्यम् == 104) 결과 = 가 * 나;
                if (मूल्यम् == 108) 결과 = 가 / 나;
                if (मूल्यम् == 112) 결과 = 가 % 나;
                if (मूल्यम् == 120) 결과 = 가 << 나;
                if (मूल्यम् == 122) 결과 = 가 >> 나;
                if (मूल्यम् == 124) 결과 = 가 >>> 나;
                if (मूल्यम् == 126) 결과 = 가 & 나;
                if (मूल्यम् == 128) 결과 = 가 | 나;
                if (मूल्यम् == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (मूल्यम् == 116) { 넣기(-빼기(1), 1); continue; }
            if (मूल्यम् == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (मूल्यम् >= 145 && मूल्यम् <= 147) {
                int 수 = 빼기(1); 넣기(मूल्यम् == 145 ? (byte)수 : मूल्यम् == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (मूल्यम् >= 153 && मूल्यम् <= 167 || मूल्यम् == 198 || मूल्यम् == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = मूल्यम् == 167;
                if (मूल्यम् >= 153 && मूल्यम् <= 158) {
                    int 수 = 빼기(1); 갈까 = मूल्यम् == 153 ? 수 == 0 : मूल्यम् == 154 ? 수 != 0 : मूल्यम् == 155 ? 수 < 0 : मूल्यम् == 156 ? 수 >= 0 : मूल्यम् == 157 ? 수 > 0 : 수 <= 0;
                } else if (मूल्यम् >= 159 && मूल्यम् <= 166) {
                    int 나 = 빼기(मूल्यम् >= 165 ? 2 : 1), 가 = 빼기(मूल्यम् >= 165 ? 2 : 1);
                    갈까 = मूल्यम् == 159 || मूल्यम् == 165 ? 가 == 나 : मूल्यम् == 160 || मूल्यम् == 166 ? 가 != 나 : मूल्यम् == 161 ? 가 < 나 : मूल्यम् == 162 ? 가 >= 나 : मूल्यम् == 163 ? 가 > 나 : 가 <= 나;
                } else if (मूल्यम् == 198 || मूल्यम् == 199) { int 수 = 빼기(2); 갈까 = मूल्यम् == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (मूल्यम् == 172 || मूल्यम् == 176 || मूल्यम् == 177) { 반환(मूल्यम् == 172 ? 1 : मूल्यम् == 176 ? 2 : 0); continue; }
            if (मूल्यम् == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) असिद्धि("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (मूल्यम् == 182 || मूल्यम् == 183 || मूल्यम् == 184) { 함수호출(명짧(), मूल्यम्); continue; }
            if (मूल्यम् == 187) {
                int नामन् = 클래스문자(명짧());
                if (말(नामन्, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(नामन्, "java/io/FileInputStream") || 말(नामन्, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(नामन्, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!दोषः) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else असिद्धि("unsupported object construction");
                continue;
            }
            if (मूल्यम् == 188 || मूल्यम् == 189) {
                if (मूल्यम् == 188) { if (명바() != 10) असिद्धि("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) असिद्धि("only String[] anewarray is supported");
                int द्राघिमन् = 빼기(1); 넣기(할당(मूल्यम् == 188 ? 2 : 3, द्राघिमन्), 2); continue;
            }
            if (मूल्यम् == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) असिद्धि("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (मूल्यम् == 192) {
                int नामन् = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(नामन्, "java/lang/String")) असिद्धि("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            असिद्धि("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int द्राघिमन् = 자바도구.नामन्(सञ्चिकानाम, 사용자.인수(0));
        if (द्राघिमन् < 1 || द्राघिमन् > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        सञ्चिकानाम[द्राघिमन्] = '.'; सञ्चिकानाम[द्राघिमन् + 1] = 'c'; सञ्चिकानाम[द्राघिमन् + 2] = 'l'; सञ्चिकानाम[द्राघिमन् + 3] = 'a'; सञ्चिकानाम[द्राघिमन् + 4] = 's'; सञ्चिकानाम[द्राघिमन् + 5] = 's';
        आकार = 사용자.파일읽기(सञ्चिकानाम, सञ्चिका);
        if (आकार < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(आकार); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (दोषः) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!दोषः && 힙[문자이름 + 1] != द्राघिमन्) असिद्धि("class name does not match file");
        for (int 수 = 0; 수 < द्राघिमन् && !दोषः; 수++) if (힙[문자이름 + 2 + 수] != सञ्चिकानाम[수]) असिद्धि("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) असिद्धि("public static void main(String[] args) required");
        if (दोषः) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int 수 = 1; 수 < 사용자.인수개수() && !दोषः; 수++) 힙[인수 + 1 + 수] = 호스트문자(사용자.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return दोषः ? 1 : 0;
    }
}
