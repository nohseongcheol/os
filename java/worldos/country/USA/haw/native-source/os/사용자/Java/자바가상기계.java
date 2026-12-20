// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Waihona/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Waihona = new int[16384], Inoa_waihona = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] anapuni = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Nui, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Hewa;

    static void hāʻule(String 말) {
        if (!Hewa) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Hewa = true;
    }
    static boolean 범위(int 시작, int lōʻihi) { return 시작 >= 0 && lōʻihi >= 0 && 시작 <= Nui - lōʻihi; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { hāʻule("truncated class file"); return 0; }
        return Waihona[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int helu_piha() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int lōʻihi) { if (!범위(읽기위치, lōʻihi)) hāʻule("invalid attribute size"); else 읽기위치 += lōʻihi; }
    static boolean 상검사(int helu, int 종류) {
        if (helu <= 0 || helu >= 상수수 || 상종류[helu] != 종류) { hāʻule("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int lōʻihi, String 말) {
        if (!범위(시작, lōʻihi) || lōʻihi != 말.length()) return false;
        for (int helu = 0; helu < lōʻihi; helu++) if (Waihona[시작 + helu] != 말.charAt(helu)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int helu = 0; helu < 상나[가]; helu++) if (Waihona[상가[가] + helu] != Waihona[상가[나] + helu]) return false;
        return true;
    }
    static int 클래스문자(int helu) { return 상검사(helu, 7) && 상검사(상가[helu], 1) ? 상가[helu] : 0; }
    static int 참조이름(int helu) { return 상검사(helu, 12) && 상검사(상가[helu], 1) ? 상가[helu] : 0; }
    static int 참조형식(int helu) { return 상검사(helu, 12) && 상검사(상나[helu], 1) ? 상나[helu] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { hāʻule("invalid descriptor"); return 0; }
        int Helu = 바이트();
        if (Helu == 'V' && 빈형) return 0;
        if (Helu == 'I' || Helu == 'B' || Helu == 'C' || Helu == 'S' || Helu == 'Z') return 1;
        if (Helu == '[') { 서술형(끝, false); return 2; }
        if (Helu == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Waihona[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) hāʻule("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        hāʻule("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, helu = 함수형[함수];
        if (!상검사(helu, 1)) return;
        읽기위치 = 상가[helu]; int 끝 = 읽기위치 + 상나[helu];
        if (바이트() != '(') hāʻule("invalid method descriptor");
        int 개수 = 0;
        while (!Hewa && 읽기위치 < 끝 && Waihona[읽기위치] != ')') {
            if (개수 == 16) { hāʻule("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') hāʻule("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) hāʻule("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int helu = 0; helu < 개수 && !Hewa; helu++) { 상검사(짧은수(), 1); 건너(helu_piha()); }
    }
    static int 명령길이(int Helu) {
        if (Helu == 16 || Helu == 18 || Helu == 21 || Helu == 25 || Helu == 54 || Helu == 58 || Helu == 188) return 2;
        if (Helu == 17 || Helu == 19 || Helu == 132 || Helu >= 153 && Helu <= 167
            || Helu >= 178 && Helu <= 184 || Helu == 187 || Helu == 189 || Helu == 192 || Helu == 198 || Helu == 199) return 3;
        if (Helu >= 0 && Helu <= 8 || Helu >= 26 && Helu <= 29 || Helu >= 42 && Helu <= 46 || Helu == 50
            || Helu >= 59 && Helu <= 62 || Helu >= 75 && Helu <= 79 || Helu == 83 || Helu == 87 || Helu == 89 || Helu == 95
            || Helu == 96 || Helu == 100 || Helu == 104 || Helu == 108 || Helu == 112 || Helu == 116
            || Helu == 120 || Helu == 122 || Helu == 124 || Helu == 126 || Helu == 128 || Helu == 130
            || Helu >= 145 && Helu <= 147 || Helu == 172 || Helu == 176 || Helu == 177 || Helu == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (helu_piha() != 0xcafebabe) hāʻule("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) hāʻule("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { hāʻule("constant pool limit (511)"); return; }
        for (int helu = 1; helu < 상수수 && !Hewa; helu++) {
            int 종류 = 바이트(); 상종류[helu] = 종류;
            if (종류 == 1) { 상나[helu] = 짧은수(); 상가[helu] = 읽기위치; 건너(상나[helu]); }
            else if (종류 == 3) 상가[helu] = helu_piha();
            else if (종류 == 7 || 종류 == 8) 상가[helu] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[helu] = 짧은수(); 상나[helu] = 짧은수(); }
            else hāʻule("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) hāʻule("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) hāʻule("inheritance unsupported");
        if (짧은수() != 0) hāʻule("interfaces unsupported");
        if (짧은수() != 0) hāʻule("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { hāʻule("method count limit (32)"); return; }
        for (int helu = 0; helu < 함수수 && !Hewa; helu++) {
            함수권한[helu] = 짧은수(); 함수명[helu] = 짧은수(); 함수형[helu] = 짧은수();
            상검사(함수명[helu], 1); 서술읽기(helu);
            if ((함수권한[helu] & (0x100 | 0x400 | 0x20)) != 0) hāʻule("native, abstract and synchronized methods unsupported");
            if ((함수권한[helu] & 8) == 0 && !말(함수명[helu], "<init>")) hāʻule("instance methods unsupported");
            if (말(함수명[helu], "<clinit>")) hāʻule("class initializers unsupported");
            for (int 앞 = 0; 앞 < helu; 앞++) if (같은말(함수명[앞], 함수명[helu]) && 같은말(함수형[앞], 함수형[helu])) hāʻule("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Hewa; 속성++) {
                int inoa = 짧은수(), lōʻihi = helu_piha(), 시작 = 읽기위치;
                if (!범위(시작, lōʻihi)) { hāʻule("truncated method attribute"); break; }
                if (말(inoa, "Code")) {
                    if (함수시작[helu] != 0) hāʻule("duplicate Code attribute");
                    함수스택[helu] = 짧은수(); 함수지역[helu] = 짧은수(); int 코드길이 = helu_piha();
                    if (함수스택[helu] > 128 || 함수지역[helu] > 128 || 함수지역[helu] < 함수인수수[helu]
                        || 코드길이 < 1 || 코드길이 > 8192) hāʻule("method memory limits exceeded");
                    함수시작[helu] = 읽기위치; 건너(코드길이); 함수끝[helu] = 읽기위치;
                    if (짧은수() != 0) hāʻule("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + lōʻihi) hāʻule("Code attribute size mismatch");
                } else 건너(lōʻihi);
            }
            if (함수시작[helu] == 0) hāʻule("missing Code attribute");
            int 칸 = 함수시작[helu];
            while (칸 < 함수끝[helu] && !Hewa) {
                int lōʻihi = 명령길이(Waihona[칸]);
                if (lōʻihi == 0 || lōʻihi > 함수끝[helu] - 칸) { hāʻule("unsupported or truncated bytecode"); break; }
                anapuni[칸] = helu + 1; 칸 += lōʻihi;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[helu];
            while (칸 < 함수끝[helu] && !Hewa) {
                int Helu = Waihona[칸];
                if (Helu >= 153 && Helu <= 167 || Helu == 198 || Helu == 199) {
                    int 목적 = 칸 + (short)(Waihona[칸 + 1] << 8 | Waihona[칸 + 2]);
                    if (목적 < 함수시작[helu] || 목적 >= 함수끝[helu] || anapuni[목적] != helu + 1) hāʻule("invalid branch target");
                }
                칸 += 명령길이(Helu);
            }
        }
        if (!Hewa) 속성건너();
        if (읽기위치 != Nui) hāʻule("extra class file data");
    }
    static int 할당(int 종류, int lōʻihi) {
        if (lōʻihi < 0 || lōʻihi > 힙.length - 힙끝 - 2) { hāʻule("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += lōʻihi + 2; 힙[참조] = 종류; 힙[참조 + 1] = lōʻihi;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { hāʻule("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Hewa) return 0;
        int 끝 = 상가[번호] + 상나[번호], helu = 상가[번호], lōʻihi = 0;
        while (helu < 끝 && !Hewa) {
            int Helu = Waihona[helu++];
            if (Helu == 0) hāʻule("invalid modified UTF-8");
            else if (Helu >= 192 && Helu <= 223 && helu < 끝) {
                int 다음 = Waihona[helu++];
                if ((다음 & 192) != 128) hāʻule("invalid modified UTF-8");
                Helu = (Helu & 31) << 6 | 다음 & 63;
                if (Helu != 0 && Helu < 128) hāʻule("overlong modified UTF-8");
            } else if (Helu >= 224 && Helu <= 239 && helu + 1 < 끝) {
                int 가 = Waihona[helu++], 나 = Waihona[helu++];
                if ((가 & 192) != 128 || (나 & 192) != 128) hāʻule("invalid modified UTF-8");
                Helu = (Helu & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Helu < 2048) hāʻule("overlong modified UTF-8");
            } else if (Helu >= 128) hāʻule("invalid modified UTF-8");
            힙[참조 + 2 + lōʻihi++] = Helu;
        }
        힙[참조 + 1] = lōʻihi; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Helu) {
        int 참조 = 할당(1, Helu.length()); if (Hewa) return 0;
        for (int helu = 0; helu < Helu.length(); helu++) 힙[참조 + 2 + helu] = Helu.charAt(helu);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int helu = 0; helu < 힙[참조 + 1]; helu++) 사용자.문자쓰기(힙[참조 + 2 + helu]);
    }
    static int 수문자(int Helu) {
        int 참조 = 할당(1, 11); if (Hewa) return 0;
        int lōʻihi = 0;
        if (Helu < 0) 힙[참조 + 2 + lōʻihi++] = '-'; else Helu = -Helu;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int helu = -(Helu / 자리);
            if (helu != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + lōʻihi++] = '0' + helu; 시작 = true; }
            Helu %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = lōʻihi; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int lōʻihi = 힙[참조 + 1], helu = 0, Helu = 0; boolean 음수 = false;
        if (lōʻihi > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; helu++; }
        if (helu == lōʻihi) hāʻule("NumberFormatException");
        for (; helu < lōʻihi && !Hewa; helu++) {
            int 숫자 = 힙[참조 + 2 + helu] - '0';
            if (숫자 < 0 || 숫자 > 9 || Helu < -214748364 || Helu == -214748364 && 숫자 > (음수 ? 8 : 7)) hāʻule("NumberFormatException");
            Helu = Helu * 10 - 숫자;
        }
        return 음수 ? Helu : -Helu;
    }
    static void 넣기(int Helu, int 형) {
        if (Hewa) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { hāʻule("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Helu; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Hewa) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { hāʻule("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) hāʻule("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { hāʻule("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { hāʻule("local index out of range"); return; }
        int Helu = 빼기(형); 지역값[틀 * 128 + 번호] = Helu; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { hāʻule("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Waihona[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || anapuni[위치] != 함수 + 1) hāʻule("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { hāʻule("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int helu = 0; helu < 128; helu++) 지역형[다음 * 128 + helu] = 0;
        for (int helu = 함수인수수[함수] - 1; helu >= 0; helu--) {
            지역값[다음 * 128 + helu] = 빼기(함수인수형[함수 * 16 + helu]); 지역형[다음 * 128 + helu] = 함수인수형[함수 * 16 + helu];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { hāʻule("return type mismatch"); return; }
        int Helu = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Helu, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int inoa, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(inoa, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { hāʻule("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Hewa) return;
            if (힙[흐름 + 3] != 0) { hāʻule("file stream already initialized"); return; }
            int lōʻihi = 힙[파일이름 + 1];
            if (lōʻihi < 1 || lōʻihi > 63) { hāʻule("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < lōʻihi; 칸++) {
                int Helu = 힙[파일이름 + 2 + 칸];
                if (Helu < 1 || Helu > 127) { hāʻule("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Helu;
            }
            흐름파일이름[lōʻihi] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { hāʻule("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { hāʻule("invalid file stream invocation"); return; }
        int 동작 = -1, Helu = 0;
        if (말(inoa, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(inoa, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(inoa, "write") && 말(형식, "(I)V")) { 동작 = 2; Helu = 빼기(1); }
        if (동작 < 0) { hāʻule("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Hewa) return;
        if (힙[흐름 + 3] == 0) { hāʻule("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) hāʻule("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { hāʻule("IOException: stream closed"); return; }
        if (동작 == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) hāʻule("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Helu) != 1) hāʻule("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), inoa = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Hewa) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { hāʻule("only static user methods are supported"); return; }
            for (int helu = 0; helu < 함수수; helu++) if (같은말(inoa, 함수명[helu]) && 같은말(형식, 함수형[helu])) {
                if ((함수권한[helu] & 8) == 0) hāʻule("method is not static"); else 호출(helu);
                return;
            }
            hāʻule("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, inoa, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(inoa, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(inoa, "println") || 말(inoa, "print"))) {
            int 형 = 0, Helu = 0;
            if (말(형식, "(I)V")) { 형 = 1; Helu = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Helu = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Helu = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Helu = 빼기(2); }
            else if (!말(형식, "()V") || !말(inoa, "println")) hāʻule("unsupported print descriptor");
            if (빼기(2) != -1) hāʻule("invalid PrintStream receiver");
            if (Hewa) return;
            if (형 == 1) 자바도구.수쓰기(Helu);
            if (형 == 2) 사용자.쓰기(Helu == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Helu & 65535);
            if (형 == 4) 글쓰기(Helu);
            if (말(inoa, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(inoa, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(inoa, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) hāʻule("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(inoa, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(inoa, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(inoa, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Helu = 빼기(1); 글 = 할당(1, 1); if (!Hewa) 힙[글 + 2] = Helu & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { hāʻule("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Hewa) return;
                for (int helu = 0; helu < 앞길이; helu++) 힙[새글 + 2 + helu] = 힙[앞 + 2 + helu];
                for (int helu = 0; helu < 뒤길이; helu++) 힙[새글 + 2 + 앞길이 + helu] = 힙[글 + 2 + helu];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        hāʻule("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { hāʻule("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Hewa) {
            if (--남음 == 0) { hāʻule("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Helu = 명바();
            if (Hewa) break;
            if (Helu == 0) continue;
            if (Helu == 1) { 넣기(0, 2); continue; }
            if (Helu >= 2 && Helu <= 8) { 넣기(Helu - 3, 1); continue; }
            if (Helu == 16) { 넣기((byte)명바(), 1); continue; }
            if (Helu == 17) { 넣기((short)명짧(), 1); continue; }
            if (Helu == 18 || Helu == 19) {
                int helu = Helu == 18 ? 명바() : 명짧();
                if (helu <= 0 || helu >= 상수수) hāʻule("invalid ldc constant");
                else if (상종류[helu] == 3) 넣기(상가[helu], 1);
                else if (상종류[helu] == 8) 넣기(상문자(상가[helu]), 2);
                else hāʻule("unsupported ldc constant");
                continue;
            }
            if (Helu == 21 || Helu == 25) { 지역읽기(명바(), Helu == 21 ? 1 : 2); continue; }
            if (Helu >= 26 && Helu <= 29) { 지역읽기(Helu - 26, 1); continue; }
            if (Helu >= 42 && Helu <= 45) { 지역읽기(Helu - 42, 2); continue; }
            if (Helu == 54 || Helu == 58) { 지역쓰기(명바(), Helu == 54 ? 1 : 2); continue; }
            if (Helu >= 59 && Helu <= 62) { 지역쓰기(Helu - 59, 1); continue; }
            if (Helu >= 75 && Helu <= 78) { 지역쓰기(Helu - 75, 2); continue; }
            if (Helu == 46 || Helu == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Helu == 46 ? 2 : 3);
                if (!Hewa) 넣기(힙[칸], Helu == 46 ? 1 : 2); continue;
            }
            if (Helu == 79 || Helu == 83) {
                int 원소 = 빼기(Helu == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Helu == 79 ? 2 : 3);
                if (Helu == 83 && 원소 != 0) 객체(원소, 1);
                if (!Hewa) 힙[칸] = 원소; continue;
            }
            if (Helu == 87) { 빼기(0); continue; }
            if (Helu == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Helu == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Helu == 96 || Helu == 100 || Helu == 104 || Helu == 108 || Helu == 112 || Helu == 120
                || Helu == 122 || Helu == 124 || Helu == 126 || Helu == 128 || Helu == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), 결과 = 0;
                if ((Helu == 108 || Helu == 112) && 나 == 0) { hāʻule("ArithmeticException: / by zero"); continue; }
                if (Helu == 96) 결과 = 가 + 나;
                if (Helu == 100) 결과 = 가 - 나;
                if (Helu == 104) 결과 = 가 * 나;
                if (Helu == 108) 결과 = 가 / 나;
                if (Helu == 112) 결과 = 가 % 나;
                if (Helu == 120) 결과 = 가 << 나;
                if (Helu == 122) 결과 = 가 >> 나;
                if (Helu == 124) 결과 = 가 >>> 나;
                if (Helu == 126) 결과 = 가 & 나;
                if (Helu == 128) 결과 = 가 | 나;
                if (Helu == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Helu == 116) { 넣기(-빼기(1), 1); continue; }
            if (Helu == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Helu >= 145 && Helu <= 147) {
                int helu = 빼기(1); 넣기(Helu == 145 ? (byte)helu : Helu == 146 ? (char)helu : (short)helu, 1); continue;
            }
            if (Helu >= 153 && Helu <= 167 || Helu == 198 || Helu == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Helu == 167;
                if (Helu >= 153 && Helu <= 158) {
                    int helu = 빼기(1); 갈까 = Helu == 153 ? helu == 0 : Helu == 154 ? helu != 0 : Helu == 155 ? helu < 0 : Helu == 156 ? helu >= 0 : Helu == 157 ? helu > 0 : helu <= 0;
                } else if (Helu >= 159 && Helu <= 166) {
                    int 나 = 빼기(Helu >= 165 ? 2 : 1), 가 = 빼기(Helu >= 165 ? 2 : 1);
                    갈까 = Helu == 159 || Helu == 165 ? 가 == 나 : Helu == 160 || Helu == 166 ? 가 != 나 : Helu == 161 ? 가 < 나 : Helu == 162 ? 가 >= 나 : Helu == 163 ? 가 > 나 : 가 <= 나;
                } else if (Helu == 198 || Helu == 199) { int helu = 빼기(2); 갈까 = Helu == 198 ? helu == 0 : helu != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Helu == 172 || Helu == 176 || Helu == 177) { 반환(Helu == 172 ? 1 : Helu == 176 ? 2 : 0); continue; }
            if (Helu == 178) {
                int helu = 명짧(); if (!상검사(helu, 9)) continue;
                if (!말(클래스문자(상가[helu]), "java/lang/System") || !말(참조이름(상나[helu]), "out")
                    || !말(참조형식(상나[helu]), "Ljava/io/PrintStream;")) hāʻule("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Helu == 182 || Helu == 183 || Helu == 184) { 함수호출(명짧(), Helu); continue; }
            if (Helu == 187) {
                int inoa = 클래스문자(명짧());
                if (말(inoa, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(inoa, "java/io/FileInputStream") || 말(inoa, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(inoa, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Hewa) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else hāʻule("unsupported object construction");
                continue;
            }
            if (Helu == 188 || Helu == 189) {
                if (Helu == 188) { if (명바() != 10) hāʻule("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) hāʻule("only String[] anewarray is supported");
                int lōʻihi = 빼기(1); 넣기(할당(Helu == 188 ? 2 : 3, lōʻihi), 2); continue;
            }
            if (Helu == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) hāʻule("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Helu == 192) {
                int inoa = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(inoa, "java/lang/String")) hāʻule("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            hāʻule("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int lōʻihi = 자바도구.inoa(Inoa_waihona, 사용자.인수(0));
        if (lōʻihi < 1 || lōʻihi > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Inoa_waihona[lōʻihi] = '.'; Inoa_waihona[lōʻihi + 1] = 'c'; Inoa_waihona[lōʻihi + 2] = 'l'; Inoa_waihona[lōʻihi + 3] = 'a'; Inoa_waihona[lōʻihi + 4] = 's'; Inoa_waihona[lōʻihi + 5] = 's';
        Nui = 사용자.파일읽기(Inoa_waihona, Waihona);
        if (Nui < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Nui); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Hewa) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Hewa && 힙[문자이름 + 1] != lōʻihi) hāʻule("class name does not match file");
        for (int helu = 0; helu < lōʻihi && !Hewa; helu++) if (힙[문자이름 + 2 + helu] != Inoa_waihona[helu]) hāʻule("class name does not match file");
        int 진입 = -1;
        for (int helu = 0; helu < 함수수; helu++) if (말(함수명[helu], "main") && 말(함수형[helu], "([Ljava/lang/String;)V") && (함수권한[helu] & 9) == 9) 진입 = helu;
        if (진입 < 0) hāʻule("public static void main(String[] args) required");
        if (Hewa) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int helu = 1; helu < 사용자.인수개수() && !Hewa; helu++) 힙[인수 + 1 + helu] = 호스트문자(사용자.인수(helu));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Hewa ? 1 : 0;
    }
}
