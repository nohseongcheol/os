// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. फाइल/스택/मखनाय/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] फाइल = new int[16384], फाइलनि_मुं = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int महर, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean गोरोनथि;

    static void 실패(String 말) {
        if (!गोरोनथि) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        गोरोनथि = true;
    }
    static boolean 범위(int 시작, int गोलावथि) { return 시작 >= 0 && गोलावथि >= 0 && 시작 <= महर - गोलावथि; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return फाइल[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int आबुं_अनजिमा() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int गोलावथि) { if (!범위(읽기위치, गोलावथि)) 실패("invalid attribute size"); else 읽기위치 += गोलावथि; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int गोलावथि, String 말) {
        if (!범위(시작, गोलावथि) || गोलावथि != 말.length()) return false;
        for (int 수 = 0; 수 < गोलावथि; 수++) if (फाइल[시작 + 수] != 말.charAt(수)) return false;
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
        int बेसेन = 바이트();
        if (बेसेन == 'V' && 빈형) return 0;
        if (बेसेन == 'I' || बेसेन == 'B' || बेसेन == 'C' || बेसेन == 'S' || बेसेन == 'Z') return 1;
        if (बेसेन == '[') { 서술형(끝, false); return 2; }
        if (बेसेन == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && फाइल[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int हाबा_फारि) {
        int 이전 = 읽기위치, 수 = 함수형[हाबा_फारि];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!गोरोनथि && 읽기위치 < 끝 && फाइल[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[हाबा_फारि * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[हाबा_फारि] = 서술형(끝, true); 함수인수수[हाबा_फारि] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !गोरोनथि; 수++) { 상검사(짧은수(), 1); 건너(आबुं_अनजिमा()); }
    }
    static int 명령길이(int बेसेन) {
        if (बेसेन == 16 || बेसेन == 18 || बेसेन == 21 || बेसेन == 25 || बेसेन == 54 || बेसेन == 58 || बेसेन == 188) return 2;
        if (बेसेन == 17 || बेसेन == 19 || बेसेन == 132 || बेसेन >= 153 && बेसेन <= 167
            || बेसेन >= 178 && बेसेन <= 184 || बेसेन == 187 || बेसेन == 189 || बेसेन == 192 || बेसेन == 198 || बेसेन == 199) return 3;
        if (बेसेन >= 0 && बेसेन <= 8 || बेसेन >= 26 && बेसेन <= 29 || बेसेन >= 42 && बेसेन <= 46 || बेसेन == 50
            || बेसेन >= 59 && बेसेन <= 62 || बेसेन >= 75 && बेसेन <= 79 || बेसेन == 83 || बेसेन == 87 || बेसेन == 89 || बेसेन == 95
            || बेसेन == 96 || बेसेन == 100 || बेसेन == 104 || बेसेन == 108 || बेसेन == 112 || बेसेन == 116
            || बेसेन == 120 || बेसेन == 122 || बेसेन == 124 || बेसेन == 126 || बेसेन == 128 || बेसेन == 130
            || बेसेन >= 145 && बेसेन <= 147 || बेसेन == 172 || बेसेन == 176 || बेसेन == 177 || बेसेन == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (आबुं_अनजिमा() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !गोरोनथि; 수++) {
            int 종류 = 바이트(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = आबुं_अनजिमा();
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
        for (int 수 = 0; 수 < 함수수 && !गोरोनथि; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !गोरोनथि; 속성++) {
                int मुं = 짧은수(), गोलावथि = आबुं_अनजिमा(), 시작 = 읽기위치;
                if (!범위(시작, गोलावथि)) { 실패("truncated method attribute"); break; }
                if (말(मुं, "Code")) {
                    if (함수시작[수] != 0) 실패("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = आबुं_अनजिमा();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + गोलावथि) 실패("Code attribute size mismatch");
                } else 건너(गोलावथि);
            }
            if (함수시작[수] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !गोरोनथि) {
                int गोलावथि = 명령길이(फाइल[칸]);
                if (गोलावथि == 0 || गोलावथि > 함수끝[수] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += गोलावथि;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !गोरोनथि) {
                int बेसेन = फाइल[칸];
                if (बेसेन >= 153 && बेसेन <= 167 || बेसेन == 198 || बेसेन == 199) {
                    int 목적 = 칸 + (short)(फाइल[칸 + 1] << 8 | फाइल[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(बेसेन);
            }
        }
        if (!गोरोनथि) 속성건너();
        if (읽기위치 != महर) 실패("extra class file data");
    }
    static int 할당(int 종류, int गोलावथि) {
        if (गोलावथि < 0 || गोलावथि > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int मखनाय = 힙끝; 힙끝 += गोलावथि + 2; 힙[मखनाय] = 종류; 힙[मखनाय + 1] = गोलावथि;
        return मखनाय;
    }
    static boolean 객체(int मखनाय, int 종류) {
        if (मखनाय < 1 || मखनाय >= 힙끝 - 1 || 힙[मखनाय] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int मखनाय = 할당(1, 상나[번호]); if (गोरोनथि) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], गोलावथि = 0;
        while (수 < 끝 && !गोरोनथि) {
            int बेसेन = फाइल[수++];
            if (बेसेन == 0) 실패("invalid modified UTF-8");
            else if (बेसेन >= 192 && बेसेन <= 223 && 수 < 끝) {
                int 다음 = फाइल[수++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                बेसेन = (बेसेन & 31) << 6 | 다음 & 63;
                if (बेसेन != 0 && बेसेन < 128) 실패("overlong modified UTF-8");
            } else if (बेसेन >= 224 && बेसेन <= 239 && 수 + 1 < 끝) {
                int 가 = फाइल[수++], 나 = फाइल[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                बेसेन = (बेसेन & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (बेसेन < 2048) 실패("overlong modified UTF-8");
            } else if (बेसेन >= 128) 실패("invalid modified UTF-8");
            힙[मखनाय + 2 + गोलावथि++] = बेसेन;
        }
        힙[मखनाय + 1] = गोलावथि; 문자열참조[번호] = मखनाय; return मखनाय;
    }
    static int 호스트문자(String बेसेन) {
        int मखनाय = 할당(1, बेसेन.length()); if (गोरोनथि) return 0;
        for (int 수 = 0; 수 < बेसेन.length(); 수++) 힙[मखनाय + 2 + 수] = बेसेन.charAt(수);
        return मखनाय;
    }
    static void 글쓰기(int मखनाय) {
        if (मखनाय == 0) { 사용자.쓰기("null"); return; }
        if (!객체(मखनाय, 1)) return;
        for (int 수 = 0; 수 < 힙[मखनाय + 1]; 수++) 사용자.문자쓰기(힙[मखनाय + 2 + 수]);
    }
    static int 수문자(int बेसेन) {
        int मखनाय = 할당(1, 11); if (गोरोनथि) return 0;
        int गोलावथि = 0;
        if (बेसेन < 0) 힙[मखनाय + 2 + गोलावथि++] = '-'; else बेसेन = -बेसेन;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(बेसेन / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 힙[मखनाय + 2 + गोलावथि++] = '0' + 수; 시작 = true; }
            बेसेन %= 자리; 자리 /= 10;
        }
        힙[मखनाय + 1] = गोलावथि; return मखनाय;
    }
    static int 정수해독(int मखनाय) {
        if (!객체(मखनाय, 1)) return 0;
        int गोलावथि = 힙[मखनाय + 1], 수 = 0, बेसेन = 0; boolean 음수 = false;
        if (गोलावथि > 0 && (힙[मखनाय + 2] == '-' || 힙[मखनाय + 2] == '+')) { 음수 = 힙[मखनाय + 2] == '-'; 수++; }
        if (수 == गोलावथि) 실패("NumberFormatException");
        for (; 수 < गोलावथि && !गोरोनथि; 수++) {
            int 숫자 = 힙[मखनाय + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || बेसेन < -214748364 || बेसेन == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            बेसेन = बेसेन * 10 - 숫자;
        }
        return 음수 ? बेसेन : -बेसेन;
    }
    static void 넣기(int बेसेन, int 형) {
        if (गोरोनथि) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = बेसेन; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (गोरोनथि) return 0;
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
        int बेसेन = 빼기(형); 지역값[틀 * 128 + 번호] = बेसेन; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int थासारि = 틀위치[틀];
        if (थासारि < 함수시작[틀함수[틀]] || थासारि >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return फाइल[थासारि];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void लोरि(int थासारि) {
        int हाबा_फारि = 틀함수[틀];
        if (थासारि < 함수시작[हाबा_फारि] || थासारि >= 함수끝[हाबा_फारि] || 경계[थासारि] != हाबा_फारि + 1) 실패("invalid branch target");
        else 틀위치[틀] = थासारि;
    }
    static void 호출(int हाबा_फारि) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[다음 * 128 + 수] = 0;
        for (int 수 = 함수인수수[हाबा_फारि] - 1; 수 >= 0; 수--) {
            지역값[다음 * 128 + 수] = 빼기(함수인수형[हाबा_फारि * 16 + 수]); 지역형[다음 * 128 + 수] = 함수인수형[हाबा_फारि * 16 + 수];
        }
        틀 = 다음; 틀함수[틀] = हाबा_फारि; 틀위치[틀] = 함수시작[हाबा_फारि]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int बेसेन = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(बेसेन, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int मुं, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(मुं, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || गोरोनथि) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int गोलावथि = 힙[파일이름 + 1];
            if (गोलावथि < 1 || गोलावथि > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < गोलावथि; 칸++) {
                int बेसेन = 힙[파일이름 + 2 + 칸];
                if (बेसेन < 1 || बेसेन > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = बेसेन;
            }
            흐름파일이름[गोलावथि] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int 동작 = -1, बेसेन = 0;
        if (말(मुं, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(मुं, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(मुं, "write") && 말(형식, "(I)V")) { 동작 = 2; बेसेन = 빼기(1); }
        if (동작 < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || गोरोनथि) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (동작 == 1) {
            int फिथाय = 사용자.파일한바이트읽기(서술자);
            if (फिथाय < -1) 실패("IOException: read failed"); else 넣기(फिथाय, 1);
        } else if (사용자.파일한바이트쓰기(서술자, बेसेन) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), मुं = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (गोरोनथि) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(मुं, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) 실패("method is not static"); else 호출(수);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, मुं, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(मुं, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(मुं, "println") || 말(मुं, "print"))) {
            int 형 = 0, बेसेन = 0;
            if (말(형식, "(I)V")) { 형 = 1; बेसेन = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; बेसेन = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; बेसेन = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; बेसेन = 빼기(2); }
            else if (!말(형식, "()V") || !말(मुं, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (गोरोनथि) return;
            if (형 == 1) 자바도구.수쓰기(बेसेन);
            if (형 == 2) 사용자.쓰기(बेसेन == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(बेसेन & 65535);
            if (형 == 4) 글쓰기(बेसेन);
            if (말(मुं, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(मुं, "length") && 말(형식, "()I")) {
                int मखनाय = 빼기(2); if (객체(मखनाय, 1)) 넣기(힙[मखनाय + 1], 1); return;
            }
            if (말(मुं, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), मखनाय = 빼기(2);
                if (객체(मखनाय, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[मखनाय + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[मखनाय + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(मुं, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(मुं, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int मखनाय = 빼기(2); if (객체(मखनाय, 4)) 넣기(힙[मखनाय + 2] == 0 ? 호스트문자("") : 힙[मखनाय + 2], 2); return;
            }
            if (명령 == 182 && 말(मुं, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int बेसेन = 빼기(1); 글 = 할당(1, 1); if (!गोरोनथि) 힙[글 + 2] = बेसेन & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int मखनाय = 빼기(2); if (!객체(मखनाय, 4) || !객체(글, 1)) return;
                int 앞 = 힙[मखनाय + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (गोरोनथि) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[글 + 2 + 수];
                힙[मखनाय + 2] = 새글; 넣기(मखनाय, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int मखनाय, int 첨자, int 형) {
        if (!객체(मखनाय, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[मखनाय + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return मखनाय + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !गोरोनथि) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], बेसेन = 명바();
            if (गोरोनथि) break;
            if (बेसेन == 0) continue;
            if (बेसेन == 1) { 넣기(0, 2); continue; }
            if (बेसेन >= 2 && बेसेन <= 8) { 넣기(बेसेन - 3, 1); continue; }
            if (बेसेन == 16) { 넣기((byte)명바(), 1); continue; }
            if (बेसेन == 17) { 넣기((short)명짧(), 1); continue; }
            if (बेसेन == 18 || बेसेन == 19) {
                int 수 = बेसेन == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) 실패("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (बेसेन == 21 || बेसेन == 25) { 지역읽기(명바(), बेसेन == 21 ? 1 : 2); continue; }
            if (बेसेन >= 26 && बेसेन <= 29) { 지역읽기(बेसेन - 26, 1); continue; }
            if (बेसेन >= 42 && बेसेन <= 45) { 지역읽기(बेसेन - 42, 2); continue; }
            if (बेसेन == 54 || बेसेन == 58) { 지역쓰기(명바(), बेसेन == 54 ? 1 : 2); continue; }
            if (बेसेन >= 59 && बेसेन <= 62) { 지역쓰기(बेसेन - 59, 1); continue; }
            if (बेसेन >= 75 && बेसेन <= 78) { 지역쓰기(बेसेन - 75, 2); continue; }
            if (बेसेन == 46 || बेसेन == 50) {
                int 첨자 = 빼기(1), मखनाय = 빼기(2), 칸 = 배열칸(मखनाय, 첨자, बेसेन == 46 ? 2 : 3);
                if (!गोरोनथि) 넣기(힙[칸], बेसेन == 46 ? 1 : 2); continue;
            }
            if (बेसेन == 79 || बेसेन == 83) {
                int 원소 = 빼기(बेसेन == 79 ? 1 : 2), 첨자 = 빼기(1), मखनाय = 빼기(2), 칸 = 배열칸(मखनाय, 첨자, बेसेन == 79 ? 2 : 3);
                if (बेसेन == 83 && 원소 != 0) 객체(원소, 1);
                if (!गोरोनथि) 힙[칸] = 원소; continue;
            }
            if (बेसेन == 87) { 빼기(0); continue; }
            if (बेसेन == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (बेसेन == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (बेसेन == 96 || बेसेन == 100 || बेसेन == 104 || बेसेन == 108 || बेसेन == 112 || बेसेन == 120
                || बेसेन == 122 || बेसेन == 124 || बेसेन == 126 || बेसेन == 128 || बेसेन == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), फिथाय = 0;
                if ((बेसेन == 108 || बेसेन == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (बेसेन == 96) फिथाय = 가 + 나;
                if (बेसेन == 100) फिथाय = 가 - 나;
                if (बेसेन == 104) फिथाय = 가 * 나;
                if (बेसेन == 108) फिथाय = 가 / 나;
                if (बेसेन == 112) फिथाय = 가 % 나;
                if (बेसेन == 120) फिथाय = 가 << 나;
                if (बेसेन == 122) फिथाय = 가 >> 나;
                if (बेसेन == 124) फिथाय = 가 >>> 나;
                if (बेसेन == 126) फिथाय = 가 & 나;
                if (बेसेन == 128) फिथाय = 가 | 나;
                if (बेसेन == 130) फिथाय = 가 ^ 나;
                넣기(फिथाय, 1); continue;
            }
            if (बेसेन == 116) { 넣기(-빼기(1), 1); continue; }
            if (बेसेन == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (बेसेन >= 145 && बेसेन <= 147) {
                int 수 = 빼기(1); 넣기(बेसेन == 145 ? (byte)수 : बेसेन == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (बेसेन >= 153 && बेसेन <= 167 || बेसेन == 198 || बेसेन == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = बेसेन == 167;
                if (बेसेन >= 153 && बेसेन <= 158) {
                    int 수 = 빼기(1); 갈까 = बेसेन == 153 ? 수 == 0 : बेसेन == 154 ? 수 != 0 : बेसेन == 155 ? 수 < 0 : बेसेन == 156 ? 수 >= 0 : बेसेन == 157 ? 수 > 0 : 수 <= 0;
                } else if (बेसेन >= 159 && बेसेन <= 166) {
                    int 나 = 빼기(बेसेन >= 165 ? 2 : 1), 가 = 빼기(बेसेन >= 165 ? 2 : 1);
                    갈까 = बेसेन == 159 || बेसेन == 165 ? 가 == 나 : बेसेन == 160 || बेसेन == 166 ? 가 != 나 : बेसेन == 161 ? 가 < 나 : बेसेन == 162 ? 가 >= 나 : बेसेन == 163 ? 가 > 나 : 가 <= 나;
                } else if (बेसेन == 198 || बेसेन == 199) { int 수 = 빼기(2); 갈까 = बेसेन == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) लोरि(목적); continue;
            }
            if (बेसेन == 172 || बेसेन == 176 || बेसेन == 177) { 반환(बेसेन == 172 ? 1 : बेसेन == 176 ? 2 : 0); continue; }
            if (बेसेन == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (बेसेन == 182 || बेसेन == 183 || बेसेन == 184) { 함수호출(명짧(), बेसेन); continue; }
            if (बेसेन == 187) {
                int मुं = 클래스문자(명짧());
                if (말(मुं, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(मुं, "java/io/FileInputStream") || 말(मुं, "java/io/FileOutputStream")) {
                    int मखनाय = 할당(말(मुं, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!गोरोनथि) { 힙[मखनाय + 2] = -1; 넣기(मखनाय, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (बेसेन == 188 || बेसेन == 189) {
                if (बेसेन == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int गोलावथि = 빼기(1); 넣기(할당(बेसेन == 188 ? 2 : 3, गोलावथि), 2); continue;
            }
            if (बेसेन == 190) {
                int मखनाय = 빼기(2);
                if (मखनाय < 1 || मखनाय >= 힙끝 - 1 || (힙[मखनाय] != 2 && 힙[मखनाय] != 3)) 실패("null or invalid array");
                else 넣기(힙[मखनाय + 1], 1); continue;
            }
            if (बेसेन == 192) {
                int मुं = 클래스문자(명짧()), मखनाय = 빼기(2);
                if (!말(मुं, "java/lang/String")) 실패("unsupported checkcast");
                else if (मखनाय != 0) 객체(मखनाय, 1);
                넣기(मखनाय, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int गोलावथि = 자바도구.मुं(फाइलनि_मुं, 사용자.인수(0));
        if (गोलावथि < 1 || गोलावथि > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        फाइलनि_मुं[गोलावथि] = '.'; फाइलनि_मुं[गोलावथि + 1] = 'c'; फाइलनि_मुं[गोलावथि + 2] = 'l'; फाइलनि_मुं[गोलावथि + 3] = 'a'; फाइलनि_मुं[गोलावथि + 4] = 's'; फाइलनि_मुं[गोलावथि + 5] = 's';
        महर = 사용자.파일읽기(फाइलनि_मुं, फाइल);
        if (महर < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(महर); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (गोरोनथि) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!गोरोनथि && 힙[문자이름 + 1] != गोलावथि) 실패("class name does not match file");
        for (int 수 = 0; 수 < गोलावथि && !गोरोनथि; 수++) if (힙[문자이름 + 2 + 수] != फाइलनि_मुं[수]) 실패("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (गोरोनथि) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int 수 = 1; 수 < 사용자.인수개수() && !गोरोनथि; 수++) 힙[인수 + 1 + 수] = 호스트문자(사용자.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return गोरोनथि ? 1 : 0;
    }
}
