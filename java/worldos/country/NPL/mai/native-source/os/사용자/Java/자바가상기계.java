// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. फाइल/스택/संदर्भ/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] फाइल = new int[16384], सञ्चिका_नाम = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int आकार, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean त्रुटि;

    static void 실패(String 말) {
        if (!त्रुटि) { 사용자.लिखू("JVM error: "); 사용자.लिखू(말); 사용자.문자쓰기(10); }
        त्रुटि = true;
    }
    static boolean 범위(int चलाबू, int लंबाई) { return चलाबू >= 0 && लंबाई >= 0 && चलाबू <= आकार - लंबाई; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return फाइल[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int पूर्णाँक() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int लंबाई) { if (!범위(읽기위치, लंबाई)) 실패("invalid attribute size"); else 읽기위치 += लंबाई; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int चलाबू, int लंबाई, String 말) {
        if (!범위(चलाबू, लंबाई) || लंबाई != 말.length()) return false;
        for (int 수 = 0; 수 < लंबाई; 수++) if (फाइल[चलाबू + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (फाइल[상가[가] + 수] != फाइल[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int मूल्य = 바이트();
        if (मूल्य == 'V' && 빈형) return 0;
        if (मूल्य == 'I' || मूल्य == 'B' || मूल्य == 'C' || मूल्य == 'S' || मूल्य == 'Z') return 1;
        if (मूल्य == '[') { 서술형(끝, false); return 2; }
        if (मूल्य == 'L') {
            int चलाबू = 읽기위치;
            while (읽기위치 < 끝 && फाइल[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == चलाबू) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int प्रकार्य) {
        int 이전 = 읽기위치, 수 = 함수형[प्रकार्य];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!त्रुटि && 읽기위치 < 끝 && फाइल[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[प्रकार्य * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[प्रकार्य] = 서술형(끝, true); 함수인수수[प्रकार्य] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !त्रुटि; 수++) { 상검사(짧은수(), 1); 건너(पूर्णाँक()); }
    }
    static int 명령길이(int मूल्य) {
        if (मूल्य == 16 || मूल्य == 18 || मूल्य == 21 || मूल्य == 25 || मूल्य == 54 || मूल्य == 58 || मूल्य == 188) return 2;
        if (मूल्य == 17 || मूल्य == 19 || मूल्य == 132 || मूल्य >= 153 && मूल्य <= 167
            || मूल्य >= 178 && मूल्य <= 184 || मूल्य == 187 || मूल्य == 189 || मूल्य == 192 || मूल्य == 198 || मूल्य == 199) return 3;
        if (मूल्य >= 0 && मूल्य <= 8 || मूल्य >= 26 && मूल्य <= 29 || मूल्य >= 42 && मूल्य <= 46 || मूल्य == 50
            || मूल्य >= 59 && मूल्य <= 62 || मूल्य >= 75 && मूल्य <= 79 || मूल्य == 83 || मूल्य == 87 || मूल्य == 89 || मूल्य == 95
            || मूल्य == 96 || मूल्य == 100 || मूल्य == 104 || मूल्य == 108 || मूल्य == 112 || मूल्य == 116
            || मूल्य == 120 || मूल्य == 122 || मूल्य == 124 || मूल्य == 126 || मूल्य == 128 || मूल्य == 130
            || मूल्य >= 145 && मूल्य <= 147 || मूल्य == 172 || मूल्य == 176 || मूल्य == 177 || मूल्य == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (पूर्णाँक() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !त्रुटि; 수++) {
            int 종류 = 바이트(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = पूर्णाँक();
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
        for (int 수 = 0; 수 < 함수수 && !त्रुटि; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !त्रुटि; 속성++) {
                int नाम = 짧은수(), लंबाई = पूर्णाँक(), चलाबू = 읽기위치;
                if (!범위(चलाबू, लंबाई)) { 실패("truncated method attribute"); break; }
                if (말(नाम, "Code")) {
                    if (함수시작[수] != 0) 실패("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = पूर्णाँक();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != चलाबू + लंबाई) 실패("Code attribute size mismatch");
                } else 건너(लंबाई);
            }
            if (함수시작[수] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !त्रुटि) {
                int लंबाई = 명령길이(फाइल[칸]);
                if (लंबाई == 0 || लंबाई > 함수끝[수] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += लंबाई;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !त्रुटि) {
                int मूल्य = फाइल[칸];
                if (मूल्य >= 153 && मूल्य <= 167 || मूल्य == 198 || मूल्य == 199) {
                    int 목적 = 칸 + (short)(फाइल[칸 + 1] << 8 | फाइल[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(मूल्य);
            }
        }
        if (!त्रुटि) 속성건너();
        if (읽기위치 != आकार) 실패("extra class file data");
    }
    static int 할당(int 종류, int लंबाई) {
        if (लंबाई < 0 || लंबाई > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int संदर्भ = 힙끝; 힙끝 += लंबाई + 2; 힙[संदर्भ] = 종류; 힙[संदर्भ + 1] = लंबाई;
        return संदर्भ;
    }
    static boolean 객체(int संदर्भ, int 종류) {
        if (संदर्भ < 1 || संदर्भ >= 힙끝 - 1 || 힙[संदर्भ] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int संदर्भ = 할당(1, 상나[번호]); if (त्रुटि) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], लंबाई = 0;
        while (수 < 끝 && !त्रुटि) {
            int मूल्य = फाइल[수++];
            if (मूल्य == 0) 실패("invalid modified UTF-8");
            else if (मूल्य >= 192 && मूल्य <= 223 && 수 < 끝) {
                int 다음 = फाइल[수++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                मूल्य = (मूल्य & 31) << 6 | 다음 & 63;
                if (मूल्य != 0 && मूल्य < 128) 실패("overlong modified UTF-8");
            } else if (मूल्य >= 224 && मूल्य <= 239 && 수 + 1 < 끝) {
                int 가 = फाइल[수++], 나 = फाइल[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                मूल्य = (मूल्य & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (मूल्य < 2048) 실패("overlong modified UTF-8");
            } else if (मूल्य >= 128) 실패("invalid modified UTF-8");
            힙[संदर्भ + 2 + लंबाई++] = मूल्य;
        }
        힙[संदर्भ + 1] = लंबाई; 문자열참조[번호] = संदर्भ; return संदर्भ;
    }
    static int 호스트문자(String मूल्य) {
        int संदर्भ = 할당(1, मूल्य.length()); if (त्रुटि) return 0;
        for (int 수 = 0; 수 < मूल्य.length(); 수++) 힙[संदर्भ + 2 + 수] = मूल्य.charAt(수);
        return संदर्भ;
    }
    static void 글쓰기(int संदर्भ) {
        if (संदर्भ == 0) { 사용자.लिखू("null"); return; }
        if (!객체(संदर्भ, 1)) return;
        for (int 수 = 0; 수 < 힙[संदर्भ + 1]; 수++) 사용자.문자쓰기(힙[संदर्भ + 2 + 수]);
    }
    static int 수문자(int मूल्य) {
        int संदर्भ = 할당(1, 11); if (त्रुटि) return 0;
        int लंबाई = 0;
        if (मूल्य < 0) 힙[संदर्भ + 2 + लंबाई++] = '-'; else मूल्य = -मूल्य;
        int 자리 = 1000000000; boolean चलाबू = false;
        while (자리 != 0) {
            int 수 = -(मूल्य / 자리);
            if (수 != 0 || चलाबू || 자리 == 1) { 힙[संदर्भ + 2 + लंबाई++] = '0' + 수; चलाबू = true; }
            मूल्य %= 자리; 자리 /= 10;
        }
        힙[संदर्भ + 1] = लंबाई; return संदर्भ;
    }
    static int 정수해독(int संदर्भ) {
        if (!객체(संदर्भ, 1)) return 0;
        int लंबाई = 힙[संदर्भ + 1], 수 = 0, मूल्य = 0; boolean 음수 = false;
        if (लंबाई > 0 && (힙[संदर्भ + 2] == '-' || 힙[संदर्भ + 2] == '+')) { 음수 = 힙[संदर्भ + 2] == '-'; 수++; }
        if (수 == लंबाई) 실패("NumberFormatException");
        for (; 수 < लंबाई && !त्रुटि; 수++) {
            int 숫자 = 힙[संदर्भ + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || मूल्य < -214748364 || मूल्य == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            मूल्य = मूल्य * 10 - 숫자;
        }
        return 음수 ? मूल्य : -मूल्य;
    }
    static void 넣기(int मूल्य, int 형) {
        if (त्रुटि) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = मूल्य; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (त्रुटि) return 0;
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
        int मूल्य = 빼기(형); 지역값[틀 * 128 + 번호] = मूल्य; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int स्थिति = 틀위치[틀];
        if (स्थिति < 함수시작[틀함수[틀]] || स्थिति >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return फाइल[स्थिति];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void घसकाबू(int स्थिति) {
        int प्रकार्य = 틀함수[틀];
        if (स्थिति < 함수시작[प्रकार्य] || स्थिति >= 함수끝[प्रकार्य] || 경계[स्थिति] != प्रकार्य + 1) 실패("invalid branch target");
        else 틀위치[틀] = स्थिति;
    }
    static void 호출(int प्रकार्य) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[다음 * 128 + 수] = 0;
        for (int 수 = 함수인수수[प्रकार्य] - 1; 수 >= 0; 수--) {
            지역값[다음 * 128 + 수] = 빼기(함수인수형[प्रकार्य * 16 + 수]); 지역형[다음 * 128 + 수] = 함수인수형[प्रकार्य * 16 + 수];
        }
        틀 = 다음; 틀함수[틀] = प्रकार्य; 틀위치[틀] = 함수시작[प्रकार्य]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int मूल्य = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(मूल्य, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int नाम, int 형식, int कमांड) {
        boolean आउटपुट = 말(소유, "java/io/FileOutputStream");
        int 종류 = आउटपुट ? 6 : 5;
        if (कमांड == 183 && 말(नाम, "<init>")) {
            boolean 이어 = false;
            if (आउटपुट && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || त्रुटि) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int लंबाई = 힙[파일이름 + 1];
            if (लंबाई < 1 || लंबाई > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < लंबाई; 칸++) {
                int मूल्य = 힙[파일이름 + 2 + 칸];
                if (मूल्य < 1 || मूल्य > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = मूल्य;
            }
            흐름파일이름[लंबाई] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, आउटपुट ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (कमांड != 182) { 실패("invalid file stream invocation"); return; }
        int क्रिया = -1, मूल्य = 0;
        if (말(नाम, "close") && 말(형식, "()V")) क्रिया = 0;
        if (!आउटपुट && 말(नाम, "read") && 말(형식, "()I")) क्रिया = 1;
        if (आउटपुट && 말(नाम, "write") && 말(형식, "(I)V")) { क्रिया = 2; मूल्य = 빼기(1); }
        if (क्रिया < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || त्रुटि) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (क्रिया == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (क्रिया == 1) {
            int नतीजा = 사용자.파일한바이트읽기(서술자);
            if (नतीजा < -1) 실패("IOException: read failed"); else 넣기(नतीजा, 1);
        } else if (사용자.파일한바이트쓰기(서술자, मूल्य) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int कमांड) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), नाम = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (त्रुटि) return;
        if (같은말(소유, 클래스명)) {
            if (कमांड != 184) { 실패("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(नाम, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) 실패("method is not static"); else 호출(수);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, नाम, 형식, कमांड); return;
        }
        if (कमांड == 184 && 말(소유, "java/lang/Integer") && 말(नाम, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (कमांड == 182 && 말(소유, "java/io/PrintStream") && (말(नाम, "println") || 말(नाम, "print"))) {
            int 형 = 0, मूल्य = 0;
            if (말(형식, "(I)V")) { 형 = 1; मूल्य = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; मूल्य = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; मूल्य = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; मूल्य = 빼기(2); }
            else if (!말(형식, "()V") || !말(नाम, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (त्रुटि) return;
            if (형 == 1) 자바도구.수쓰기(मूल्य);
            if (형 == 2) 사용자.लिखू(मूल्य == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(मूल्य & 65535);
            if (형 == 4) 글쓰기(मूल्य);
            if (말(नाम, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (कमांड == 182 && 말(소유, "java/lang/String")) {
            if (말(नाम, "length") && 말(형식, "()I")) {
                int संदर्भ = 빼기(2); if (객체(संदर्भ, 1)) 넣기(힙[संदर्भ + 1], 1); return;
            }
            if (말(नाम, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), संदर्भ = 빼기(2);
                if (객체(संदर्भ, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[संदर्भ + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[संदर्भ + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (कमांड == 183 && 말(नाम, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (कमांड == 182 && 말(नाम, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int संदर्भ = 빼기(2); if (객체(संदर्भ, 4)) 넣기(힙[संदर्भ + 2] == 0 ? 호스트문자("") : 힙[संदर्भ + 2], 2); return;
            }
            if (कमांड == 182 && 말(नाम, "append")) {
                int पाठ = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) पाठ = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) पाठ = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int मूल्य = 빼기(1); पाठ = 할당(1, 1); if (!त्रुटि) 힙[पाठ + 2] = मूल्य & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { पाठ = 빼기(2); if (पाठ == 0) पाठ = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int संदर्भ = 빼기(2); if (!객체(संदर्भ, 4) || !객체(पाठ, 1)) return;
                int 앞 = 힙[संदर्भ + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[पाठ + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (त्रुटि) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[पाठ + 2 + 수];
                힙[संदर्भ + 2] = 새글; 넣기(संदर्भ, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int संदर्भ, int 첨자, int 형) {
        if (!객체(संदर्भ, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[संदर्भ + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return संदर्भ + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !त्रुटि) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int चलाबू = 틀위치[틀], मूल्य = 명바();
            if (त्रुटि) break;
            if (मूल्य == 0) continue;
            if (मूल्य == 1) { 넣기(0, 2); continue; }
            if (मूल्य >= 2 && मूल्य <= 8) { 넣기(मूल्य - 3, 1); continue; }
            if (मूल्य == 16) { 넣기((byte)명바(), 1); continue; }
            if (मूल्य == 17) { 넣기((short)명짧(), 1); continue; }
            if (मूल्य == 18 || मूल्य == 19) {
                int 수 = मूल्य == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) 실패("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (मूल्य == 21 || मूल्य == 25) { 지역읽기(명바(), मूल्य == 21 ? 1 : 2); continue; }
            if (मूल्य >= 26 && मूल्य <= 29) { 지역읽기(मूल्य - 26, 1); continue; }
            if (मूल्य >= 42 && मूल्य <= 45) { 지역읽기(मूल्य - 42, 2); continue; }
            if (मूल्य == 54 || मूल्य == 58) { 지역쓰기(명바(), मूल्य == 54 ? 1 : 2); continue; }
            if (मूल्य >= 59 && मूल्य <= 62) { 지역쓰기(मूल्य - 59, 1); continue; }
            if (मूल्य >= 75 && मूल्य <= 78) { 지역쓰기(मूल्य - 75, 2); continue; }
            if (मूल्य == 46 || मूल्य == 50) {
                int 첨자 = 빼기(1), संदर्भ = 빼기(2), 칸 = 배열칸(संदर्भ, 첨자, मूल्य == 46 ? 2 : 3);
                if (!त्रुटि) 넣기(힙[칸], मूल्य == 46 ? 1 : 2); continue;
            }
            if (मूल्य == 79 || मूल्य == 83) {
                int 원소 = 빼기(मूल्य == 79 ? 1 : 2), 첨자 = 빼기(1), संदर्भ = 빼기(2), 칸 = 배열칸(संदर्भ, 첨자, मूल्य == 79 ? 2 : 3);
                if (मूल्य == 83 && 원소 != 0) 객체(원소, 1);
                if (!त्रुटि) 힙[칸] = 원소; continue;
            }
            if (मूल्य == 87) { 빼기(0); continue; }
            if (मूल्य == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (मूल्य == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (मूल्य == 96 || मूल्य == 100 || मूल्य == 104 || मूल्य == 108 || मूल्य == 112 || मूल्य == 120
                || मूल्य == 122 || मूल्य == 124 || मूल्य == 126 || मूल्य == 128 || मूल्य == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), नतीजा = 0;
                if ((मूल्य == 108 || मूल्य == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (मूल्य == 96) नतीजा = 가 + 나;
                if (मूल्य == 100) नतीजा = 가 - 나;
                if (मूल्य == 104) नतीजा = 가 * 나;
                if (मूल्य == 108) नतीजा = 가 / 나;
                if (मूल्य == 112) नतीजा = 가 % 나;
                if (मूल्य == 120) नतीजा = 가 << 나;
                if (मूल्य == 122) नतीजा = 가 >> 나;
                if (मूल्य == 124) नतीजा = 가 >>> 나;
                if (मूल्य == 126) नतीजा = 가 & 나;
                if (मूल्य == 128) नतीजा = 가 | 나;
                if (मूल्य == 130) नतीजा = 가 ^ 나;
                넣기(नतीजा, 1); continue;
            }
            if (मूल्य == 116) { 넣기(-빼기(1), 1); continue; }
            if (मूल्य == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (मूल्य >= 145 && मूल्य <= 147) {
                int 수 = 빼기(1); 넣기(मूल्य == 145 ? (byte)수 : मूल्य == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (मूल्य >= 153 && मूल्य <= 167 || मूल्य == 198 || मूल्य == 199) {
                int 목적 = चलाबू + (short)명짧(); boolean 갈까 = मूल्य == 167;
                if (मूल्य >= 153 && मूल्य <= 158) {
                    int 수 = 빼기(1); 갈까 = मूल्य == 153 ? 수 == 0 : मूल्य == 154 ? 수 != 0 : मूल्य == 155 ? 수 < 0 : मूल्य == 156 ? 수 >= 0 : मूल्य == 157 ? 수 > 0 : 수 <= 0;
                } else if (मूल्य >= 159 && मूल्य <= 166) {
                    int 나 = 빼기(मूल्य >= 165 ? 2 : 1), 가 = 빼기(मूल्य >= 165 ? 2 : 1);
                    갈까 = मूल्य == 159 || मूल्य == 165 ? 가 == 나 : मूल्य == 160 || मूल्य == 166 ? 가 != 나 : मूल्य == 161 ? 가 < 나 : मूल्य == 162 ? 가 >= 나 : मूल्य == 163 ? 가 > 나 : 가 <= 나;
                } else if (मूल्य == 198 || मूल्य == 199) { int 수 = 빼기(2); 갈까 = मूल्य == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) घसकाबू(목적); continue;
            }
            if (मूल्य == 172 || मूल्य == 176 || मूल्य == 177) { 반환(मूल्य == 172 ? 1 : मूल्य == 176 ? 2 : 0); continue; }
            if (मूल्य == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (मूल्य == 182 || मूल्य == 183 || मूल्य == 184) { 함수호출(명짧(), मूल्य); continue; }
            if (मूल्य == 187) {
                int नाम = 클래스문자(명짧());
                if (말(नाम, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(नाम, "java/io/FileInputStream") || 말(नाम, "java/io/FileOutputStream")) {
                    int संदर्भ = 할당(말(नाम, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!त्रुटि) { 힙[संदर्भ + 2] = -1; 넣기(संदर्भ, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (मूल्य == 188 || मूल्य == 189) {
                if (मूल्य == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int लंबाई = 빼기(1); 넣기(할당(मूल्य == 188 ? 2 : 3, लंबाई), 2); continue;
            }
            if (मूल्य == 190) {
                int संदर्भ = 빼기(2);
                if (संदर्भ < 1 || संदर्भ >= 힙끝 - 1 || (힙[संदर्भ] != 2 && 힙[संदर्भ] != 3)) 실패("null or invalid array");
                else 넣기(힙[संदर्भ + 1], 1); continue;
            }
            if (मूल्य == 192) {
                int नाम = 클래스문자(명짧()), संदर्भ = 빼기(2);
                if (!말(नाम, "java/lang/String")) 실패("unsupported checkcast");
                else if (संदर्भ != 0) 객체(संदर्भ, 1);
                넣기(संदर्भ, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int चलाबू() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.आर्गुमेंट्स(0), "-version")) {
            사용자.लिखू("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.लिखू("Usage: java CLASS [ARGS]\n"); return 2; }
        int लंबाई = 자바도구.नाम(सञ्चिका_नाम, 사용자.आर्गुमेंट्स(0));
        if (लंबाई < 1 || लंबाई > 57) { 사용자.लिखू("java: invalid class name\n"); return 2; }
        सञ्चिका_नाम[लंबाई] = '.'; सञ्चिका_नाम[लंबाई + 1] = 'c'; सञ्चिका_नाम[लंबाई + 2] = 'l'; सञ्चिका_नाम[लंबाई + 3] = 'a'; सञ्चिका_नाम[लंबाई + 4] = 's'; सञ्चिका_नाम[लंबाई + 5] = 's';
        आकार = 사용자.파일읽기(सञ्चिका_नाम, फाइल);
        if (आकार < 0) { 사용자.लिखू("java: cannot read class: "); 자바도구.수쓰기(आकार); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (त्रुटि) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!त्रुटि && 힙[문자이름 + 1] != लंबाई) 실패("class name does not match file");
        for (int 수 = 0; 수 < लंबाई && !त्रुटि; 수++) if (힙[문자이름 + 2 + 수] != सञ्चिका_नाम[수]) 실패("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (त्रुटि) return 1;
        int आर्गुमेंट्स = 할당(3, 사용자.인수개수() - 1);
        for (int 수 = 1; 수 < 사용자.인수개수() && !त्रुटि; 수++) 힙[आर्गुमेंट्स + 1 + 수] = 호스트문자(사용자.आर्गुमेंट्स(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = आर्गुमेंट्स; 지역형[0] = 2;
        실행(); return त्रुटि ? 1 : 0;
    }
}
