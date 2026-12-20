// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Lifayela/스택/Irefarensi/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Lifayela = new int[16384], Gcwalisa_libito = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Isayizi, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Liphutsa;

    static void senyusamfula(String 말) {
        if (!Liphutsa) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Liphutsa = true;
    }
    static boolean 범위(int 시작, int Budze) { return 시작 >= 0 && Budze >= 0 && 시작 <= Isayizi - Budze; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { senyusamfula("truncated class file"); return 0; }
        return Lifayela[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int Budze) { if (!범위(읽기위치, Budze)) senyusamfula("invalid attribute size"); else 읽기위치 += Budze; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { senyusamfula("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int Budze, String 말) {
        if (!범위(시작, Budze) || Budze != 말.length()) return false;
        for (int 수 = 0; 수 < Budze; 수++) if (Lifayela[시작 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (Lifayela[상가[가] + 수] != Lifayela[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { senyusamfula("invalid descriptor"); return 0; }
        int Sisindvo = 바이트();
        if (Sisindvo == 'V' && 빈형) return 0;
        if (Sisindvo == 'I' || Sisindvo == 'B' || Sisindvo == 'C' || Sisindvo == 'S' || Sisindvo == 'Z') return 1;
        if (Sisindvo == '[') { 서술형(끝, false); return 2; }
        if (Sisindvo == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Lifayela[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) senyusamfula("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        senyusamfula("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, 수 = 함수형[함수];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') senyusamfula("invalid method descriptor");
        int 개수 = 0;
        while (!Liphutsa && 읽기위치 < 끝 && Lifayela[읽기위치] != ')') {
            if (개수 == 16) { senyusamfula("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') senyusamfula("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) senyusamfula("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !Liphutsa; 수++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Sisindvo) {
        if (Sisindvo == 16 || Sisindvo == 18 || Sisindvo == 21 || Sisindvo == 25 || Sisindvo == 54 || Sisindvo == 58 || Sisindvo == 188) return 2;
        if (Sisindvo == 17 || Sisindvo == 19 || Sisindvo == 132 || Sisindvo >= 153 && Sisindvo <= 167
            || Sisindvo >= 178 && Sisindvo <= 184 || Sisindvo == 187 || Sisindvo == 189 || Sisindvo == 192 || Sisindvo == 198 || Sisindvo == 199) return 3;
        if (Sisindvo >= 0 && Sisindvo <= 8 || Sisindvo >= 26 && Sisindvo <= 29 || Sisindvo >= 42 && Sisindvo <= 46 || Sisindvo == 50
            || Sisindvo >= 59 && Sisindvo <= 62 || Sisindvo >= 75 && Sisindvo <= 79 || Sisindvo == 83 || Sisindvo == 87 || Sisindvo == 89 || Sisindvo == 95
            || Sisindvo == 96 || Sisindvo == 100 || Sisindvo == 104 || Sisindvo == 108 || Sisindvo == 112 || Sisindvo == 116
            || Sisindvo == 120 || Sisindvo == 122 || Sisindvo == 124 || Sisindvo == 126 || Sisindvo == 128 || Sisindvo == 130
            || Sisindvo >= 145 && Sisindvo <= 147 || Sisindvo == 172 || Sisindvo == 176 || Sisindvo == 177 || Sisindvo == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) senyusamfula("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) senyusamfula("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { senyusamfula("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !Liphutsa; 수++) {
            int 종류 = 바이트(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[수] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
            else senyusamfula("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) senyusamfula("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) senyusamfula("inheritance unsupported");
        if (짧은수() != 0) senyusamfula("interfaces unsupported");
        if (짧은수() != 0) senyusamfula("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { senyusamfula("method count limit (32)"); return; }
        for (int 수 = 0; 수 < 함수수 && !Liphutsa; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) senyusamfula("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) senyusamfula("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) senyusamfula("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) senyusamfula("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Liphutsa; 속성++) {
                int libito = 짧은수(), Budze = 정수(), 시작 = 읽기위치;
                if (!범위(시작, Budze)) { senyusamfula("truncated method attribute"); break; }
                if (말(libito, "Code")) {
                    if (함수시작[수] != 0) senyusamfula("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) senyusamfula("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) senyusamfula("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + Budze) senyusamfula("Code attribute size mismatch");
                } else 건너(Budze);
            }
            if (함수시작[수] == 0) senyusamfula("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Liphutsa) {
                int Budze = 명령길이(Lifayela[칸]);
                if (Budze == 0 || Budze > 함수끝[수] - 칸) { senyusamfula("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += Budze;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Liphutsa) {
                int Sisindvo = Lifayela[칸];
                if (Sisindvo >= 153 && Sisindvo <= 167 || Sisindvo == 198 || Sisindvo == 199) {
                    int 목적 = 칸 + (short)(Lifayela[칸 + 1] << 8 | Lifayela[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) senyusamfula("invalid branch target");
                }
                칸 += 명령길이(Sisindvo);
            }
        }
        if (!Liphutsa) 속성건너();
        if (읽기위치 != Isayizi) senyusamfula("extra class file data");
    }
    static int 할당(int 종류, int Budze) {
        if (Budze < 0 || Budze > 힙.length - 힙끝 - 2) { senyusamfula("object heap exhausted or negative array size"); return 0; }
        int Irefarensi = 힙끝; 힙끝 += Budze + 2; 힙[Irefarensi] = 종류; 힙[Irefarensi + 1] = Budze;
        return Irefarensi;
    }
    static boolean 객체(int Irefarensi, int 종류) {
        if (Irefarensi < 1 || Irefarensi >= 힙끝 - 1 || 힙[Irefarensi] != 종류) { senyusamfula("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Irefarensi = 할당(1, 상나[번호]); if (Liphutsa) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], Budze = 0;
        while (수 < 끝 && !Liphutsa) {
            int Sisindvo = Lifayela[수++];
            if (Sisindvo == 0) senyusamfula("invalid modified UTF-8");
            else if (Sisindvo >= 192 && Sisindvo <= 223 && 수 < 끝) {
                int Lokulandzelako = Lifayela[수++];
                if ((Lokulandzelako & 192) != 128) senyusamfula("invalid modified UTF-8");
                Sisindvo = (Sisindvo & 31) << 6 | Lokulandzelako & 63;
                if (Sisindvo != 0 && Sisindvo < 128) senyusamfula("overlong modified UTF-8");
            } else if (Sisindvo >= 224 && Sisindvo <= 239 && 수 + 1 < 끝) {
                int 가 = Lifayela[수++], 나 = Lifayela[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) senyusamfula("invalid modified UTF-8");
                Sisindvo = (Sisindvo & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Sisindvo < 2048) senyusamfula("overlong modified UTF-8");
            } else if (Sisindvo >= 128) senyusamfula("invalid modified UTF-8");
            힙[Irefarensi + 2 + Budze++] = Sisindvo;
        }
        힙[Irefarensi + 1] = Budze; 문자열참조[번호] = Irefarensi; return Irefarensi;
    }
    static int 호스트문자(String Sisindvo) {
        int Irefarensi = 할당(1, Sisindvo.length()); if (Liphutsa) return 0;
        for (int 수 = 0; 수 < Sisindvo.length(); 수++) 힙[Irefarensi + 2 + 수] = Sisindvo.charAt(수);
        return Irefarensi;
    }
    static void 글쓰기(int Irefarensi) {
        if (Irefarensi == 0) { 사용자.쓰기("null"); return; }
        if (!객체(Irefarensi, 1)) return;
        for (int 수 = 0; 수 < 힙[Irefarensi + 1]; 수++) 사용자.문자쓰기(힙[Irefarensi + 2 + 수]);
    }
    static int 수문자(int Sisindvo) {
        int Irefarensi = 할당(1, 11); if (Liphutsa) return 0;
        int Budze = 0;
        if (Sisindvo < 0) 힙[Irefarensi + 2 + Budze++] = '-'; else Sisindvo = -Sisindvo;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Sisindvo / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 힙[Irefarensi + 2 + Budze++] = '0' + 수; 시작 = true; }
            Sisindvo %= 자리; 자리 /= 10;
        }
        힙[Irefarensi + 1] = Budze; return Irefarensi;
    }
    static int 정수해독(int Irefarensi) {
        if (!객체(Irefarensi, 1)) return 0;
        int Budze = 힙[Irefarensi + 1], 수 = 0, Sisindvo = 0; boolean 음수 = false;
        if (Budze > 0 && (힙[Irefarensi + 2] == '-' || 힙[Irefarensi + 2] == '+')) { 음수 = 힙[Irefarensi + 2] == '-'; 수++; }
        if (수 == Budze) senyusamfula("NumberFormatException");
        for (; 수 < Budze && !Liphutsa; 수++) {
            int 숫자 = 힙[Irefarensi + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || Sisindvo < -214748364 || Sisindvo == -214748364 && 숫자 > (음수 ? 8 : 7)) senyusamfula("NumberFormatException");
            Sisindvo = Sisindvo * 10 - 숫자;
        }
        return 음수 ? Sisindvo : -Sisindvo;
    }
    static void 넣기(int Sisindvo, int 형) {
        if (Liphutsa) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { senyusamfula("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Sisindvo; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Liphutsa) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { senyusamfula("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) senyusamfula("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { senyusamfula("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { senyusamfula("local index out of range"); return; }
        int Sisindvo = 빼기(형); 지역값[틀 * 128 + 번호] = Sisindvo; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Sikhundla = 틀위치[틀];
        if (Sikhundla < 함수시작[틀함수[틀]] || Sikhundla >= 함수끝[틀함수[틀]]) { senyusamfula("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Lifayela[Sikhundla];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Hambisa(int Sikhundla) {
        int 함수 = 틀함수[틀];
        if (Sikhundla < 함수시작[함수] || Sikhundla >= 함수끝[함수] || 경계[Sikhundla] != 함수 + 1) senyusamfula("invalid branch target");
        else 틀위치[틀] = Sikhundla;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { senyusamfula("call stack limit (32)"); return; }
        int Lokulandzelako = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[Lokulandzelako * 128 + 수] = 0;
        for (int 수 = 함수인수수[함수] - 1; 수 >= 0; 수--) {
            지역값[Lokulandzelako * 128 + 수] = 빼기(함수인수형[함수 * 16 + 수]); 지역형[Lokulandzelako * 128 + 수] = 함수인수형[함수 * 16 + 수];
        }
        틀 = Lokulandzelako; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { senyusamfula("return type mismatch"); return; }
        int Sisindvo = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Sisindvo, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int libito, int Ifomethi, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(libito, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(Ifomethi, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(Ifomethi, "(Ljava/lang/String;)V")) { senyusamfula("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Liphutsa) return;
            if (힙[흐름 + 3] != 0) { senyusamfula("file stream already initialized"); return; }
            int Budze = 힙[파일이름 + 1];
            if (Budze < 1 || Budze > 63) { senyusamfula("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < Budze; 칸++) {
                int Sisindvo = 힙[파일이름 + 2 + 칸];
                if (Sisindvo < 1 || Sisindvo > 127) { senyusamfula("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Sisindvo;
            }
            흐름파일이름[Budze] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { senyusamfula("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { senyusamfula("invalid file stream invocation"); return; }
        int 동작 = -1, Sisindvo = 0;
        if (말(libito, "close") && 말(Ifomethi, "()V")) 동작 = 0;
        if (!출력 && 말(libito, "read") && 말(Ifomethi, "()I")) 동작 = 1;
        if (출력 && 말(libito, "write") && 말(Ifomethi, "(I)V")) { 동작 = 2; Sisindvo = 빼기(1); }
        if (동작 < 0) { senyusamfula("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Liphutsa) return;
        if (힙[흐름 + 3] == 0) { senyusamfula("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) senyusamfula("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { senyusamfula("IOException: stream closed"); return; }
        if (동작 == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) senyusamfula("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Sisindvo) != 1) senyusamfula("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), libito = 참조이름(상나[번호]), Ifomethi = 참조형식(상나[번호]);
        if (Liphutsa) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { senyusamfula("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(libito, 함수명[수]) && 같은말(Ifomethi, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) senyusamfula("method is not static"); else 호출(수);
                return;
            }
            senyusamfula("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, libito, Ifomethi, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(libito, "parseInt") && 말(Ifomethi, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(libito, "println") || 말(libito, "print"))) {
            int 형 = 0, Sisindvo = 0;
            if (말(Ifomethi, "(I)V")) { 형 = 1; Sisindvo = 빼기(1); }
            else if (말(Ifomethi, "(Z)V")) { 형 = 2; Sisindvo = 빼기(1); }
            else if (말(Ifomethi, "(C)V")) { 형 = 3; Sisindvo = 빼기(1); }
            else if (말(Ifomethi, "(Ljava/lang/String;)V")) { 형 = 4; Sisindvo = 빼기(2); }
            else if (!말(Ifomethi, "()V") || !말(libito, "println")) senyusamfula("unsupported print descriptor");
            if (빼기(2) != -1) senyusamfula("invalid PrintStream receiver");
            if (Liphutsa) return;
            if (형 == 1) 자바도구.수쓰기(Sisindvo);
            if (형 == 2) 사용자.쓰기(Sisindvo == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Sisindvo & 65535);
            if (형 == 4) 글쓰기(Sisindvo);
            if (말(libito, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(libito, "length") && 말(Ifomethi, "()I")) {
                int Irefarensi = 빼기(2); if (객체(Irefarensi, 1)) 넣기(힙[Irefarensi + 1], 1); return;
            }
            if (말(libito, "charAt") && 말(Ifomethi, "(I)C")) {
                int 첨자 = 빼기(1), Irefarensi = 빼기(2);
                if (객체(Irefarensi, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Irefarensi + 1]) senyusamfula("StringIndexOutOfBoundsException"); else 넣기(힙[Irefarensi + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(libito, "<init>") && 말(Ifomethi, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(libito, "toString") && 말(Ifomethi, "()Ljava/lang/String;")) {
                int Irefarensi = 빼기(2); if (객체(Irefarensi, 4)) 넣기(힙[Irefarensi + 2] == 0 ? 호스트문자("") : 힙[Irefarensi + 2], 2); return;
            }
            if (명령 == 182 && 말(libito, "append")) {
                int 글 = 0;
                if (말(Ifomethi, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(Ifomethi, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(Ifomethi, "(C)Ljava/lang/StringBuilder;")) {
                    int Sisindvo = 빼기(1); 글 = 할당(1, 1); if (!Liphutsa) 힙[글 + 2] = Sisindvo & 65535;
                }
                else if (말(Ifomethi, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { senyusamfula("unsupported StringBuilder append"); return; }
                int Irefarensi = 빼기(2); if (!객체(Irefarensi, 4) || !객체(글, 1)) return;
                int 앞 = 힙[Irefarensi + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Liphutsa) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[글 + 2 + 수];
                힙[Irefarensi + 2] = 새글; 넣기(Irefarensi, 2); return;
            }
        }
        senyusamfula("unsupported library method");
    }
    static int 배열칸(int Irefarensi, int 첨자, int 형) {
        if (!객체(Irefarensi, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Irefarensi + 1]) { senyusamfula("ArrayIndexOutOfBoundsException"); return 0; }
        return Irefarensi + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Liphutsa) {
            if (--남음 == 0) { senyusamfula("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Sisindvo = 명바();
            if (Liphutsa) break;
            if (Sisindvo == 0) continue;
            if (Sisindvo == 1) { 넣기(0, 2); continue; }
            if (Sisindvo >= 2 && Sisindvo <= 8) { 넣기(Sisindvo - 3, 1); continue; }
            if (Sisindvo == 16) { 넣기((byte)명바(), 1); continue; }
            if (Sisindvo == 17) { 넣기((short)명짧(), 1); continue; }
            if (Sisindvo == 18 || Sisindvo == 19) {
                int 수 = Sisindvo == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) senyusamfula("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else senyusamfula("unsupported ldc constant");
                continue;
            }
            if (Sisindvo == 21 || Sisindvo == 25) { 지역읽기(명바(), Sisindvo == 21 ? 1 : 2); continue; }
            if (Sisindvo >= 26 && Sisindvo <= 29) { 지역읽기(Sisindvo - 26, 1); continue; }
            if (Sisindvo >= 42 && Sisindvo <= 45) { 지역읽기(Sisindvo - 42, 2); continue; }
            if (Sisindvo == 54 || Sisindvo == 58) { 지역쓰기(명바(), Sisindvo == 54 ? 1 : 2); continue; }
            if (Sisindvo >= 59 && Sisindvo <= 62) { 지역쓰기(Sisindvo - 59, 1); continue; }
            if (Sisindvo >= 75 && Sisindvo <= 78) { 지역쓰기(Sisindvo - 75, 2); continue; }
            if (Sisindvo == 46 || Sisindvo == 50) {
                int 첨자 = 빼기(1), Irefarensi = 빼기(2), 칸 = 배열칸(Irefarensi, 첨자, Sisindvo == 46 ? 2 : 3);
                if (!Liphutsa) 넣기(힙[칸], Sisindvo == 46 ? 1 : 2); continue;
            }
            if (Sisindvo == 79 || Sisindvo == 83) {
                int 원소 = 빼기(Sisindvo == 79 ? 1 : 2), 첨자 = 빼기(1), Irefarensi = 빼기(2), 칸 = 배열칸(Irefarensi, 첨자, Sisindvo == 79 ? 2 : 3);
                if (Sisindvo == 83 && 원소 != 0) 객체(원소, 1);
                if (!Liphutsa) 힙[칸] = 원소; continue;
            }
            if (Sisindvo == 87) { 빼기(0); continue; }
            if (Sisindvo == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Sisindvo == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Sisindvo == 96 || Sisindvo == 100 || Sisindvo == 104 || Sisindvo == 108 || Sisindvo == 112 || Sisindvo == 120
                || Sisindvo == 122 || Sisindvo == 124 || Sisindvo == 126 || Sisindvo == 128 || Sisindvo == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), 결과 = 0;
                if ((Sisindvo == 108 || Sisindvo == 112) && 나 == 0) { senyusamfula("ArithmeticException: / by zero"); continue; }
                if (Sisindvo == 96) 결과 = 가 + 나;
                if (Sisindvo == 100) 결과 = 가 - 나;
                if (Sisindvo == 104) 결과 = 가 * 나;
                if (Sisindvo == 108) 결과 = 가 / 나;
                if (Sisindvo == 112) 결과 = 가 % 나;
                if (Sisindvo == 120) 결과 = 가 << 나;
                if (Sisindvo == 122) 결과 = 가 >> 나;
                if (Sisindvo == 124) 결과 = 가 >>> 나;
                if (Sisindvo == 126) 결과 = 가 & 나;
                if (Sisindvo == 128) 결과 = 가 | 나;
                if (Sisindvo == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Sisindvo == 116) { 넣기(-빼기(1), 1); continue; }
            if (Sisindvo == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Sisindvo >= 145 && Sisindvo <= 147) {
                int 수 = 빼기(1); 넣기(Sisindvo == 145 ? (byte)수 : Sisindvo == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (Sisindvo >= 153 && Sisindvo <= 167 || Sisindvo == 198 || Sisindvo == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Sisindvo == 167;
                if (Sisindvo >= 153 && Sisindvo <= 158) {
                    int 수 = 빼기(1); 갈까 = Sisindvo == 153 ? 수 == 0 : Sisindvo == 154 ? 수 != 0 : Sisindvo == 155 ? 수 < 0 : Sisindvo == 156 ? 수 >= 0 : Sisindvo == 157 ? 수 > 0 : 수 <= 0;
                } else if (Sisindvo >= 159 && Sisindvo <= 166) {
                    int 나 = 빼기(Sisindvo >= 165 ? 2 : 1), 가 = 빼기(Sisindvo >= 165 ? 2 : 1);
                    갈까 = Sisindvo == 159 || Sisindvo == 165 ? 가 == 나 : Sisindvo == 160 || Sisindvo == 166 ? 가 != 나 : Sisindvo == 161 ? 가 < 나 : Sisindvo == 162 ? 가 >= 나 : Sisindvo == 163 ? 가 > 나 : 가 <= 나;
                } else if (Sisindvo == 198 || Sisindvo == 199) { int 수 = 빼기(2); 갈까 = Sisindvo == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) Hambisa(목적); continue;
            }
            if (Sisindvo == 172 || Sisindvo == 176 || Sisindvo == 177) { 반환(Sisindvo == 172 ? 1 : Sisindvo == 176 ? 2 : 0); continue; }
            if (Sisindvo == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) senyusamfula("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Sisindvo == 182 || Sisindvo == 183 || Sisindvo == 184) { 함수호출(명짧(), Sisindvo); continue; }
            if (Sisindvo == 187) {
                int libito = 클래스문자(명짧());
                if (말(libito, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(libito, "java/io/FileInputStream") || 말(libito, "java/io/FileOutputStream")) {
                    int Irefarensi = 할당(말(libito, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Liphutsa) { 힙[Irefarensi + 2] = -1; 넣기(Irefarensi, 2); }
                } else senyusamfula("unsupported object construction");
                continue;
            }
            if (Sisindvo == 188 || Sisindvo == 189) {
                if (Sisindvo == 188) { if (명바() != 10) senyusamfula("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) senyusamfula("only String[] anewarray is supported");
                int Budze = 빼기(1); 넣기(할당(Sisindvo == 188 ? 2 : 3, Budze), 2); continue;
            }
            if (Sisindvo == 190) {
                int Irefarensi = 빼기(2);
                if (Irefarensi < 1 || Irefarensi >= 힙끝 - 1 || (힙[Irefarensi] != 2 && 힙[Irefarensi] != 3)) senyusamfula("null or invalid array");
                else 넣기(힙[Irefarensi + 1], 1); continue;
            }
            if (Sisindvo == 192) {
                int libito = 클래스문자(명짧()), Irefarensi = 빼기(2);
                if (!말(libito, "java/lang/String")) senyusamfula("unsupported checkcast");
                else if (Irefarensi != 0) 객체(Irefarensi, 1);
                넣기(Irefarensi, 2); continue;
            }
            senyusamfula("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int Budze = 자바도구.libito(Gcwalisa_libito, 사용자.인수(0));
        if (Budze < 1 || Budze > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Gcwalisa_libito[Budze] = '.'; Gcwalisa_libito[Budze + 1] = 'c'; Gcwalisa_libito[Budze + 2] = 'l'; Gcwalisa_libito[Budze + 3] = 'a'; Gcwalisa_libito[Budze + 4] = 's'; Gcwalisa_libito[Budze + 5] = 's';
        Isayizi = 사용자.파일읽기(Gcwalisa_libito, Lifayela);
        if (Isayizi < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Isayizi); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Liphutsa) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Liphutsa && 힙[문자이름 + 1] != Budze) senyusamfula("class name does not match file");
        for (int 수 = 0; 수 < Budze && !Liphutsa; 수++) if (힙[문자이름 + 2 + 수] != Gcwalisa_libito[수]) senyusamfula("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) senyusamfula("public static void main(String[] args) required");
        if (Liphutsa) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int 수 = 1; 수 < 사용자.인수개수() && !Liphutsa; 수++) 힙[인수 + 1 + 수] = 호스트문자(사용자.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Liphutsa ? 1 : 0;
    }
}
