// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Dokumento/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Dokumento = new int[16384], Arkivo_nomo = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Grandeso, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Eroro;

    static void fiasko(String 말) {
        if (!Eroro) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Eroro = true;
    }
    static boolean 범위(int 시작, int longeso) { return 시작 >= 0 && longeso >= 0 && 시작 <= Grandeso - longeso; }
    static int bicoko() {
        if (!범위(읽기위치, 1)) { fiasko("truncated class file"); return 0; }
        return Dokumento[읽기위치++];
    }
    static int 짧은수() { return bicoko() << 8 | bicoko(); }
    static int integro() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longeso) { if (!범위(읽기위치, longeso)) fiasko("invalid attribute size"); else 읽기위치 += longeso; }
    static boolean 상검사(int 수, int speco) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != speco) { fiasko("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int longeso, String 말) {
        if (!범위(시작, longeso) || longeso != 말.length()) return false;
        for (int 수 = 0; 수 < longeso; 수++) if (Dokumento[시작 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (Dokumento[상가[가] + 수] != Dokumento[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { fiasko("invalid descriptor"); return 0; }
        int Valoro = bicoko();
        if (Valoro == 'V' && 빈형) return 0;
        if (Valoro == 'I' || Valoro == 'B' || Valoro == 'C' || Valoro == 'S' || Valoro == 'Z') return 1;
        if (Valoro == '[') { 서술형(끝, false); return 2; }
        if (Valoro == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Dokumento[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) fiasko("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        fiasko("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, 수 = 함수형[함수];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (bicoko() != '(') fiasko("invalid method descriptor");
        int 개수 = 0;
        while (!Eroro && 읽기위치 < 끝 && Dokumento[읽기위치] != ')') {
            if (개수 == 16) { fiasko("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || bicoko() != ')') fiasko("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) fiasko("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !Eroro; 수++) { 상검사(짧은수(), 1); 건너(integro()); }
    }
    static int 명령길이(int Valoro) {
        if (Valoro == 16 || Valoro == 18 || Valoro == 21 || Valoro == 25 || Valoro == 54 || Valoro == 58 || Valoro == 188) return 2;
        if (Valoro == 17 || Valoro == 19 || Valoro == 132 || Valoro >= 153 && Valoro <= 167
            || Valoro >= 178 && Valoro <= 184 || Valoro == 187 || Valoro == 189 || Valoro == 192 || Valoro == 198 || Valoro == 199) return 3;
        if (Valoro >= 0 && Valoro <= 8 || Valoro >= 26 && Valoro <= 29 || Valoro >= 42 && Valoro <= 46 || Valoro == 50
            || Valoro >= 59 && Valoro <= 62 || Valoro >= 75 && Valoro <= 79 || Valoro == 83 || Valoro == 87 || Valoro == 89 || Valoro == 95
            || Valoro == 96 || Valoro == 100 || Valoro == 104 || Valoro == 108 || Valoro == 112 || Valoro == 116
            || Valoro == 120 || Valoro == 122 || Valoro == 124 || Valoro == 126 || Valoro == 128 || Valoro == 130
            || Valoro >= 145 && Valoro <= 147 || Valoro == 172 || Valoro == 176 || Valoro == 177 || Valoro == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (integro() != 0xcafebabe) fiasko("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) fiasko("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { fiasko("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !Eroro; 수++) {
            int speco = bicoko(); 상종류[수] = speco;
            if (speco == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (speco == 3) 상가[수] = integro();
            else if (speco == 7 || speco == 8) 상가[수] = 짧은수();
            else if (speco == 9 || speco == 10 || speco == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
            else fiasko("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) fiasko("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) fiasko("inheritance unsupported");
        if (짧은수() != 0) fiasko("interfaces unsupported");
        if (짧은수() != 0) fiasko("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { fiasko("method count limit (32)"); return; }
        for (int 수 = 0; 수 < 함수수 && !Eroro; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) fiasko("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) fiasko("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) fiasko("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) fiasko("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Eroro; 속성++) {
                int Nomo = 짧은수(), longeso = integro(), 시작 = 읽기위치;
                if (!범위(시작, longeso)) { fiasko("truncated method attribute"); break; }
                if (말(Nomo, "Code")) {
                    if (함수시작[수] != 0) fiasko("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = integro();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) fiasko("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) fiasko("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + longeso) fiasko("Code attribute size mismatch");
                } else 건너(longeso);
            }
            if (함수시작[수] == 0) fiasko("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Eroro) {
                int longeso = 명령길이(Dokumento[칸]);
                if (longeso == 0 || longeso > 함수끝[수] - 칸) { fiasko("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += longeso;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Eroro) {
                int Valoro = Dokumento[칸];
                if (Valoro >= 153 && Valoro <= 167 || Valoro == 198 || Valoro == 199) {
                    int 목적 = 칸 + (short)(Dokumento[칸 + 1] << 8 | Dokumento[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) fiasko("invalid branch target");
                }
                칸 += 명령길이(Valoro);
            }
        }
        if (!Eroro) 속성건너();
        if (읽기위치 != Grandeso) fiasko("extra class file data");
    }
    static int 할당(int speco, int longeso) {
        if (longeso < 0 || longeso > 힙.length - 힙끝 - 2) { fiasko("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += longeso + 2; 힙[참조] = speco; 힙[참조 + 1] = longeso;
        return 참조;
    }
    static boolean 객체(int 참조, int speco) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != speco) { fiasko("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Eroro) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], longeso = 0;
        while (수 < 끝 && !Eroro) {
            int Valoro = Dokumento[수++];
            if (Valoro == 0) fiasko("invalid modified UTF-8");
            else if (Valoro >= 192 && Valoro <= 223 && 수 < 끝) {
                int 다음 = Dokumento[수++];
                if ((다음 & 192) != 128) fiasko("invalid modified UTF-8");
                Valoro = (Valoro & 31) << 6 | 다음 & 63;
                if (Valoro != 0 && Valoro < 128) fiasko("overlong modified UTF-8");
            } else if (Valoro >= 224 && Valoro <= 239 && 수 + 1 < 끝) {
                int 가 = Dokumento[수++], 나 = Dokumento[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) fiasko("invalid modified UTF-8");
                Valoro = (Valoro & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valoro < 2048) fiasko("overlong modified UTF-8");
            } else if (Valoro >= 128) fiasko("invalid modified UTF-8");
            힙[참조 + 2 + longeso++] = Valoro;
        }
        힙[참조 + 1] = longeso; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valoro) {
        int 참조 = 할당(1, Valoro.length()); if (Eroro) return 0;
        for (int 수 = 0; 수 < Valoro.length(); 수++) 힙[참조 + 2 + 수] = Valoro.charAt(수);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int 수 = 0; 수 < 힙[참조 + 1]; 수++) 사용자.문자쓰기(힙[참조 + 2 + 수]);
    }
    static int 수문자(int Valoro) {
        int 참조 = 할당(1, 11); if (Eroro) return 0;
        int longeso = 0;
        if (Valoro < 0) 힙[참조 + 2 + longeso++] = '-'; else Valoro = -Valoro;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Valoro / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + longeso++] = '0' + 수; 시작 = true; }
            Valoro %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = longeso; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int longeso = 힙[참조 + 1], 수 = 0, Valoro = 0; boolean 음수 = false;
        if (longeso > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; 수++; }
        if (수 == longeso) fiasko("NumberFormatException");
        for (; 수 < longeso && !Eroro; 수++) {
            int 숫자 = 힙[참조 + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valoro < -214748364 || Valoro == -214748364 && 숫자 > (음수 ? 8 : 7)) fiasko("NumberFormatException");
            Valoro = Valoro * 10 - 숫자;
        }
        return 음수 ? Valoro : -Valoro;
    }
    static void 넣기(int Valoro, int 형) {
        if (Eroro) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { fiasko("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valoro; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Eroro) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { fiasko("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) fiasko("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { fiasko("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { fiasko("local index out of range"); return; }
        int Valoro = 빼기(형); 지역값[틀 * 128 + 번호] = Valoro; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int poziciono = 틀위치[틀];
        if (poziciono < 함수시작[틀함수[틀]] || poziciono >= 함수끝[틀함수[틀]]) { fiasko("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Dokumento[poziciono];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int poziciono) {
        int 함수 = 틀함수[틀];
        if (poziciono < 함수시작[함수] || poziciono >= 함수끝[함수] || 경계[poziciono] != 함수 + 1) fiasko("invalid branch target");
        else 틀위치[틀] = poziciono;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { fiasko("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[다음 * 128 + 수] = 0;
        for (int 수 = 함수인수수[함수] - 1; 수 >= 0; 수--) {
            지역값[다음 * 128 + 수] = 빼기(함수인수형[함수 * 16 + 수]); 지역형[다음 * 128 + 수] = 함수인수형[함수 * 16 + 수];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { fiasko("return type mismatch"); return; }
        int Valoro = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valoro, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nomo, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int speco = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Nomo, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { fiasko("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, speco) || Eroro) return;
            if (힙[흐름 + 3] != 0) { fiasko("file stream already initialized"); return; }
            int longeso = 힙[파일이름 + 1];
            if (longeso < 1 || longeso > 63) { fiasko("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longeso; 칸++) {
                int Valoro = 힙[파일이름 + 2 + 칸];
                if (Valoro < 1 || Valoro > 127) { fiasko("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valoro;
            }
            흐름파일이름[longeso] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { fiasko("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { fiasko("invalid file stream invocation"); return; }
        int ago = -1, Valoro = 0;
        if (말(Nomo, "close") && 말(형식, "()V")) ago = 0;
        if (!출력 && 말(Nomo, "read") && 말(형식, "()I")) ago = 1;
        if (출력 && 말(Nomo, "write") && 말(형식, "(I)V")) { ago = 2; Valoro = 빼기(1); }
        if (ago < 0) { fiasko("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, speco) || Eroro) return;
        if (힙[흐름 + 3] == 0) { fiasko("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (ago == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) fiasko("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { fiasko("IOException: stream closed"); return; }
        if (ago == 1) {
            int rezultajo = 사용자.파일한바이트읽기(서술자);
            if (rezultajo < -1) fiasko("IOException: read failed"); else 넣기(rezultajo, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valoro) != 1) fiasko("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nomo = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Eroro) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { fiasko("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(Nomo, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) fiasko("method is not static"); else 호출(수);
                return;
            }
            fiasko("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nomo, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Nomo, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Nomo, "println") || 말(Nomo, "print"))) {
            int 형 = 0, Valoro = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valoro = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valoro = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valoro = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valoro = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nomo, "println")) fiasko("unsupported print descriptor");
            if (빼기(2) != -1) fiasko("invalid PrintStream receiver");
            if (Eroro) return;
            if (형 == 1) 자바도구.수쓰기(Valoro);
            if (형 == 2) 사용자.쓰기(Valoro == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valoro & 65535);
            if (형 == 4) 글쓰기(Valoro);
            if (말(Nomo, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Nomo, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nomo, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) fiasko("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Nomo, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(Nomo, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Nomo, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valoro = 빼기(1); 글 = 할당(1, 1); if (!Eroro) 힙[글 + 2] = Valoro & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { fiasko("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Eroro) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[글 + 2 + 수];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        fiasko("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { fiasko("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Eroro) {
            if (--남음 == 0) { fiasko("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Valoro = 명바();
            if (Eroro) break;
            if (Valoro == 0) continue;
            if (Valoro == 1) { 넣기(0, 2); continue; }
            if (Valoro >= 2 && Valoro <= 8) { 넣기(Valoro - 3, 1); continue; }
            if (Valoro == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valoro == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valoro == 18 || Valoro == 19) {
                int 수 = Valoro == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) fiasko("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else fiasko("unsupported ldc constant");
                continue;
            }
            if (Valoro == 21 || Valoro == 25) { 지역읽기(명바(), Valoro == 21 ? 1 : 2); continue; }
            if (Valoro >= 26 && Valoro <= 29) { 지역읽기(Valoro - 26, 1); continue; }
            if (Valoro >= 42 && Valoro <= 45) { 지역읽기(Valoro - 42, 2); continue; }
            if (Valoro == 54 || Valoro == 58) { 지역쓰기(명바(), Valoro == 54 ? 1 : 2); continue; }
            if (Valoro >= 59 && Valoro <= 62) { 지역쓰기(Valoro - 59, 1); continue; }
            if (Valoro >= 75 && Valoro <= 78) { 지역쓰기(Valoro - 75, 2); continue; }
            if (Valoro == 46 || Valoro == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valoro == 46 ? 2 : 3);
                if (!Eroro) 넣기(힙[칸], Valoro == 46 ? 1 : 2); continue;
            }
            if (Valoro == 79 || Valoro == 83) {
                int 원소 = 빼기(Valoro == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valoro == 79 ? 2 : 3);
                if (Valoro == 83 && 원소 != 0) 객체(원소, 1);
                if (!Eroro) 힙[칸] = 원소; continue;
            }
            if (Valoro == 87) { 빼기(0); continue; }
            if (Valoro == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valoro == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valoro == 96 || Valoro == 100 || Valoro == 104 || Valoro == 108 || Valoro == 112 || Valoro == 120
                || Valoro == 122 || Valoro == 124 || Valoro == 126 || Valoro == 128 || Valoro == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), rezultajo = 0;
                if ((Valoro == 108 || Valoro == 112) && 나 == 0) { fiasko("ArithmeticException: / by zero"); continue; }
                if (Valoro == 96) rezultajo = 가 + 나;
                if (Valoro == 100) rezultajo = 가 - 나;
                if (Valoro == 104) rezultajo = 가 * 나;
                if (Valoro == 108) rezultajo = 가 / 나;
                if (Valoro == 112) rezultajo = 가 % 나;
                if (Valoro == 120) rezultajo = 가 << 나;
                if (Valoro == 122) rezultajo = 가 >> 나;
                if (Valoro == 124) rezultajo = 가 >>> 나;
                if (Valoro == 126) rezultajo = 가 & 나;
                if (Valoro == 128) rezultajo = 가 | 나;
                if (Valoro == 130) rezultajo = 가 ^ 나;
                넣기(rezultajo, 1); continue;
            }
            if (Valoro == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valoro == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valoro >= 145 && Valoro <= 147) {
                int 수 = 빼기(1); 넣기(Valoro == 145 ? (byte)수 : Valoro == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (Valoro >= 153 && Valoro <= 167 || Valoro == 198 || Valoro == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Valoro == 167;
                if (Valoro >= 153 && Valoro <= 158) {
                    int 수 = 빼기(1); 갈까 = Valoro == 153 ? 수 == 0 : Valoro == 154 ? 수 != 0 : Valoro == 155 ? 수 < 0 : Valoro == 156 ? 수 >= 0 : Valoro == 157 ? 수 > 0 : 수 <= 0;
                } else if (Valoro >= 159 && Valoro <= 166) {
                    int 나 = 빼기(Valoro >= 165 ? 2 : 1), 가 = 빼기(Valoro >= 165 ? 2 : 1);
                    갈까 = Valoro == 159 || Valoro == 165 ? 가 == 나 : Valoro == 160 || Valoro == 166 ? 가 != 나 : Valoro == 161 ? 가 < 나 : Valoro == 162 ? 가 >= 나 : Valoro == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valoro == 198 || Valoro == 199) { int 수 = 빼기(2); 갈까 = Valoro == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valoro == 172 || Valoro == 176 || Valoro == 177) { 반환(Valoro == 172 ? 1 : Valoro == 176 ? 2 : 0); continue; }
            if (Valoro == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) fiasko("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valoro == 182 || Valoro == 183 || Valoro == 184) { 함수호출(명짧(), Valoro); continue; }
            if (Valoro == 187) {
                int Nomo = 클래스문자(명짧());
                if (말(Nomo, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nomo, "java/io/FileInputStream") || 말(Nomo, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nomo, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Eroro) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else fiasko("unsupported object construction");
                continue;
            }
            if (Valoro == 188 || Valoro == 189) {
                if (Valoro == 188) { if (명바() != 10) fiasko("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) fiasko("only String[] anewarray is supported");
                int longeso = 빼기(1); 넣기(할당(Valoro == 188 ? 2 : 3, longeso), 2); continue;
            }
            if (Valoro == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) fiasko("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valoro == 192) {
                int Nomo = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Nomo, "java/lang/String")) fiasko("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            fiasko("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int longeso = 자바도구.Nomo(Arkivo_nomo, 사용자.인수(0));
        if (longeso < 1 || longeso > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Arkivo_nomo[longeso] = '.'; Arkivo_nomo[longeso + 1] = 'c'; Arkivo_nomo[longeso + 2] = 'l'; Arkivo_nomo[longeso + 3] = 'a'; Arkivo_nomo[longeso + 4] = 's'; Arkivo_nomo[longeso + 5] = 's';
        Grandeso = 사용자.파일읽기(Arkivo_nomo, Dokumento);
        if (Grandeso < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Grandeso); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Eroro) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Eroro && 힙[문자이름 + 1] != longeso) fiasko("class name does not match file");
        for (int 수 = 0; 수 < longeso && !Eroro; 수++) if (힙[문자이름 + 2 + 수] != Arkivo_nomo[수]) fiasko("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) fiasko("public static void main(String[] args) required");
        if (Eroro) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int 수 = 1; 수 < 사용자.인수개수() && !Eroro; 수++) 힙[인수 + 1 + 수] = 호스트문자(사용자.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Eroro ? 1 : 0;
    }
}
