// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fíla/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fíla = new int[16384], Fílunavn = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Stødd, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Brek;

    static void 실패(String 말) {
        if (!Brek) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Brek = true;
    }
    static boolean 범위(int Koyr, int longd) { return Koyr >= 0 && longd >= 0 && Koyr <= Stødd - longd; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fíla[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int heiltal() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longd) { if (!범위(읽기위치, longd)) 실패("invalid attribute size"); else 읽기위치 += longd; }
    static boolean 상검사(int tal, int 종류) {
        if (tal <= 0 || tal >= 상수수 || 상종류[tal] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Koyr, int longd, String 말) {
        if (!범위(Koyr, longd) || longd != 말.length()) return false;
        for (int tal = 0; tal < longd; tal++) if (Fíla[Koyr + tal] != 말.charAt(tal)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int tal = 0; tal < 상나[가]; tal++) if (Fíla[상가[가] + tal] != Fíla[상가[나] + tal]) return false;
        return true;
    }
    static int 클래스문자(int tal) { return 상검사(tal, 7) && 상검사(상가[tal], 1) ? 상가[tal] : 0; }
    static int 참조이름(int tal) { return 상검사(tal, 12) && 상검사(상가[tal], 1) ? 상가[tal] : 0; }
    static int 참조형식(int tal) { return 상검사(tal, 12) && 상검사(상나[tal], 1) ? 상나[tal] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Virði = 바이트();
        if (Virði == 'V' && 빈형) return 0;
        if (Virði == 'I' || Virði == 'B' || Virði == 'C' || Virði == 'S' || Virði == 'Z') return 1;
        if (Virði == '[') { 서술형(끝, false); return 2; }
        if (Virði == 'L') {
            int Koyr = 읽기위치;
            while (읽기위치 < 끝 && Fíla[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Koyr) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, tal = 함수형[함수];
        if (!상검사(tal, 1)) return;
        읽기위치 = 상가[tal]; int 끝 = 읽기위치 + 상나[tal];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Brek && 읽기위치 < 끝 && Fíla[읽기위치] != ')') {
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
        for (int tal = 0; tal < 개수 && !Brek; tal++) { 상검사(짧은수(), 1); 건너(heiltal()); }
    }
    static int 명령길이(int Virði) {
        if (Virði == 16 || Virði == 18 || Virði == 21 || Virði == 25 || Virði == 54 || Virði == 58 || Virði == 188) return 2;
        if (Virði == 17 || Virði == 19 || Virði == 132 || Virði >= 153 && Virði <= 167
            || Virði >= 178 && Virði <= 184 || Virði == 187 || Virði == 189 || Virði == 192 || Virði == 198 || Virði == 199) return 3;
        if (Virði >= 0 && Virði <= 8 || Virði >= 26 && Virði <= 29 || Virði >= 42 && Virði <= 46 || Virði == 50
            || Virði >= 59 && Virði <= 62 || Virði >= 75 && Virði <= 79 || Virði == 83 || Virði == 87 || Virði == 89 || Virði == 95
            || Virði == 96 || Virði == 100 || Virði == 104 || Virði == 108 || Virði == 112 || Virði == 116
            || Virði == 120 || Virði == 122 || Virði == 124 || Virði == 126 || Virði == 128 || Virði == 130
            || Virði >= 145 && Virði <= 147 || Virði == 172 || Virði == 176 || Virði == 177 || Virði == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (heiltal() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), útgáva = 짧은수();
        if (útgáva < 45 || útgáva > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int tal = 1; tal < 상수수 && !Brek; tal++) {
            int 종류 = 바이트(); 상종류[tal] = 종류;
            if (종류 == 1) { 상나[tal] = 짧은수(); 상가[tal] = 읽기위치; 건너(상나[tal]); }
            else if (종류 == 3) 상가[tal] = heiltal();
            else if (종류 == 7 || 종류 == 8) 상가[tal] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[tal] = 짧은수(); 상나[tal] = 짧은수(); }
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
        for (int tal = 0; tal < 함수수 && !Brek; tal++) {
            함수권한[tal] = 짧은수(); 함수명[tal] = 짧은수(); 함수형[tal] = 짧은수();
            상검사(함수명[tal], 1); 서술읽기(tal);
            if ((함수권한[tal] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[tal] & 8) == 0 && !말(함수명[tal], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[tal], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < tal; 앞++) if (같은말(함수명[앞], 함수명[tal]) && 같은말(함수형[앞], 함수형[tal])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Brek; 속성++) {
                int Navn = 짧은수(), longd = heiltal(), Koyr = 읽기위치;
                if (!범위(Koyr, longd)) { 실패("truncated method attribute"); break; }
                if (말(Navn, "Code")) {
                    if (함수시작[tal] != 0) 실패("duplicate Code attribute");
                    함수스택[tal] = 짧은수(); 함수지역[tal] = 짧은수(); int 코드길이 = heiltal();
                    if (함수스택[tal] > 128 || 함수지역[tal] > 128 || 함수지역[tal] < 함수인수수[tal]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[tal] = 읽기위치; 건너(코드길이); 함수끝[tal] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Koyr + longd) 실패("Code attribute size mismatch");
                } else 건너(longd);
            }
            if (함수시작[tal] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[tal];
            while (칸 < 함수끝[tal] && !Brek) {
                int longd = 명령길이(Fíla[칸]);
                if (longd == 0 || longd > 함수끝[tal] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = tal + 1; 칸 += longd;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[tal];
            while (칸 < 함수끝[tal] && !Brek) {
                int Virði = Fíla[칸];
                if (Virði >= 153 && Virði <= 167 || Virði == 198 || Virði == 199) {
                    int 목적 = 칸 + (short)(Fíla[칸 + 1] << 8 | Fíla[칸 + 2]);
                    if (목적 < 함수시작[tal] || 목적 >= 함수끝[tal] || 경계[목적] != tal + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Virði);
            }
        }
        if (!Brek) 속성건너();
        if (읽기위치 != Stødd) 실패("extra class file data");
    }
    static int 할당(int 종류, int longd) {
        if (longd < 0 || longd > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += longd + 2; 힙[참조] = 종류; 힙[참조 + 1] = longd;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Brek) return 0;
        int 끝 = 상가[번호] + 상나[번호], tal = 상가[번호], longd = 0;
        while (tal < 끝 && !Brek) {
            int Virði = Fíla[tal++];
            if (Virði == 0) 실패("invalid modified UTF-8");
            else if (Virði >= 192 && Virði <= 223 && tal < 끝) {
                int 다음 = Fíla[tal++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Virði = (Virði & 31) << 6 | 다음 & 63;
                if (Virði != 0 && Virði < 128) 실패("overlong modified UTF-8");
            } else if (Virði >= 224 && Virði <= 239 && tal + 1 < 끝) {
                int 가 = Fíla[tal++], 나 = Fíla[tal++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Virði = (Virði & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Virði < 2048) 실패("overlong modified UTF-8");
            } else if (Virði >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + longd++] = Virði;
        }
        힙[참조 + 1] = longd; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Virði) {
        int 참조 = 할당(1, Virði.length()); if (Brek) return 0;
        for (int tal = 0; tal < Virði.length(); tal++) 힙[참조 + 2 + tal] = Virði.charAt(tal);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int tal = 0; tal < 힙[참조 + 1]; tal++) 사용자.문자쓰기(힙[참조 + 2 + tal]);
    }
    static int 수문자(int Virði) {
        int 참조 = 할당(1, 11); if (Brek) return 0;
        int longd = 0;
        if (Virði < 0) 힙[참조 + 2 + longd++] = '-'; else Virði = -Virði;
        int 자리 = 1000000000; boolean Koyr = false;
        while (자리 != 0) {
            int tal = -(Virði / 자리);
            if (tal != 0 || Koyr || 자리 == 1) { 힙[참조 + 2 + longd++] = '0' + tal; Koyr = true; }
            Virði %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = longd; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int longd = 힙[참조 + 1], tal = 0, Virði = 0; boolean 음수 = false;
        if (longd > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; tal++; }
        if (tal == longd) 실패("NumberFormatException");
        for (; tal < longd && !Brek; tal++) {
            int 숫자 = 힙[참조 + 2 + tal] - '0';
            if (숫자 < 0 || 숫자 > 9 || Virði < -214748364 || Virði == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Virði = Virði * 10 - 숫자;
        }
        return 음수 ? Virði : -Virði;
    }
    static void 넣기(int Virði, int 형) {
        if (Brek) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Virði; 스택형[칸] = 형;
    }
    static int minus(int 형) {
        if (Brek) return 0;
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
        int Virði = minus(형); 지역값[틀 * 128 + 번호] = Virði; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int støða = 틀위치[틀];
        if (støða < 함수시작[틀함수[틀]] || støða >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fíla[støða];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int støða) {
        int 함수 = 틀함수[틀];
        if (støða < 함수시작[함수] || støða >= 함수끝[함수] || 경계[støða] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = støða;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int tal = 0; tal < 128; tal++) 지역형[다음 * 128 + tal] = 0;
        for (int tal = 함수인수수[함수] - 1; tal >= 0; tal--) {
            지역값[다음 * 128 + tal] = minus(함수인수형[함수 * 16 + tal]); 지역형[다음 * 128 + tal] = 함수인수형[함수 * 16 + tal];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Virði = 형 == 0 ? 0 : minus(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Virði, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Navn, int 형식, int Stýriboð) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (Stýriboð == 183 && 말(Navn, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = minus(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = minus(2), 흐름 = minus(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Brek) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int longd = 힙[파일이름 + 1];
            if (longd < 1 || longd > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longd; 칸++) {
                int Virði = 힙[파일이름 + 2 + 칸];
                if (Virði < 1 || Virði > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Virði;
            }
            흐름파일이름[longd] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Stýriboð != 182) { 실패("invalid file stream invocation"); return; }
        int 동작 = -1, Virði = 0;
        if (말(Navn, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(Navn, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(Navn, "write") && 말(형식, "(I)V")) { 동작 = 2; Virði = minus(1); }
        if (동작 < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = minus(2);
        if (!객체(흐름, 종류) || Brek) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (동작 == 1) {
            int úrslit = 사용자.파일한바이트읽기(서술자);
            if (úrslit < -1) 실패("IOException: read failed"); else 넣기(úrslit, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Virði) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Stýriboð) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Navn = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Brek) return;
        if (같은말(소유, 클래스명)) {
            if (Stýriboð != 184) { 실패("only static user methods are supported"); return; }
            for (int tal = 0; tal < 함수수; tal++) if (같은말(Navn, 함수명[tal]) && 같은말(형식, 함수형[tal])) {
                if ((함수권한[tal] & 8) == 0) 실패("method is not static"); else 호출(tal);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Navn, 형식, Stýriboð); return;
        }
        if (Stýriboð == 184 && 말(소유, "java/lang/Integer") && 말(Navn, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(minus(2)), 1); return;
        }
        if (Stýriboð == 182 && 말(소유, "java/io/PrintStream") && (말(Navn, "println") || 말(Navn, "print"))) {
            int 형 = 0, Virði = 0;
            if (말(형식, "(I)V")) { 형 = 1; Virði = minus(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Virði = minus(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Virði = minus(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Virði = minus(2); }
            else if (!말(형식, "()V") || !말(Navn, "println")) 실패("unsupported print descriptor");
            if (minus(2) != -1) 실패("invalid PrintStream receiver");
            if (Brek) return;
            if (형 == 1) 자바도구.수쓰기(Virði);
            if (형 == 2) 사용자.쓰기(Virði == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Virði & 65535);
            if (형 == 4) 글쓰기(Virði);
            if (말(Navn, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Stýriboð == 182 && 말(소유, "java/lang/String")) {
            if (말(Navn, "length") && 말(형식, "()I")) {
                int 참조 = minus(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Navn, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = minus(1), 참조 = minus(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Stýriboð == 183 && 말(Navn, "<init>") && 말(형식, "()V")) { 객체(minus(2), 4); return; }
            if (Stýriboð == 182 && 말(Navn, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = minus(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Stýriboð == 182 && 말(Navn, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(minus(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(minus(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Virði = minus(1); 글 = 할당(1, 1); if (!Brek) 힙[글 + 2] = Virði & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = minus(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = minus(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Brek) return;
                for (int tal = 0; tal < 앞길이; tal++) 힙[새글 + 2 + tal] = 힙[앞 + 2 + tal];
                for (int tal = 0; tal < 뒤길이; tal++) 힙[새글 + 2 + 앞길이 + tal] = 힙[글 + 2 + tal];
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
        while (틀 >= 0 && !Brek) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Koyr = 틀위치[틀], Virði = 명바();
            if (Brek) break;
            if (Virði == 0) continue;
            if (Virði == 1) { 넣기(0, 2); continue; }
            if (Virði >= 2 && Virði <= 8) { 넣기(Virði - 3, 1); continue; }
            if (Virði == 16) { 넣기((byte)명바(), 1); continue; }
            if (Virði == 17) { 넣기((short)명짧(), 1); continue; }
            if (Virði == 18 || Virði == 19) {
                int tal = Virði == 18 ? 명바() : 명짧();
                if (tal <= 0 || tal >= 상수수) 실패("invalid ldc constant");
                else if (상종류[tal] == 3) 넣기(상가[tal], 1);
                else if (상종류[tal] == 8) 넣기(상문자(상가[tal]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Virði == 21 || Virði == 25) { 지역읽기(명바(), Virði == 21 ? 1 : 2); continue; }
            if (Virði >= 26 && Virði <= 29) { 지역읽기(Virði - 26, 1); continue; }
            if (Virði >= 42 && Virði <= 45) { 지역읽기(Virði - 42, 2); continue; }
            if (Virði == 54 || Virði == 58) { 지역쓰기(명바(), Virði == 54 ? 1 : 2); continue; }
            if (Virði >= 59 && Virði <= 62) { 지역쓰기(Virði - 59, 1); continue; }
            if (Virði >= 75 && Virði <= 78) { 지역쓰기(Virði - 75, 2); continue; }
            if (Virði == 46 || Virði == 50) {
                int 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Virði == 46 ? 2 : 3);
                if (!Brek) 넣기(힙[칸], Virði == 46 ? 1 : 2); continue;
            }
            if (Virði == 79 || Virði == 83) {
                int 원소 = minus(Virði == 79 ? 1 : 2), 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Virði == 79 ? 2 : 3);
                if (Virði == 83 && 원소 != 0) 객체(원소, 1);
                if (!Brek) 힙[칸] = 원소; continue;
            }
            if (Virði == 87) { minus(0); continue; }
            if (Virði == 89) { int 가 = minus(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Virði == 95) { int 가 = minus(0), 가형 = 반환형, 나 = minus(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Virði == 96 || Virði == 100 || Virði == 104 || Virði == 108 || Virði == 112 || Virði == 120
                || Virði == 122 || Virði == 124 || Virði == 126 || Virði == 128 || Virði == 130) {
                int 나 = minus(1), 가 = minus(1), úrslit = 0;
                if ((Virði == 108 || Virði == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Virði == 96) úrslit = 가 + 나;
                if (Virði == 100) úrslit = 가 - 나;
                if (Virði == 104) úrslit = 가 * 나;
                if (Virði == 108) úrslit = 가 / 나;
                if (Virði == 112) úrslit = 가 % 나;
                if (Virði == 120) úrslit = 가 << 나;
                if (Virði == 122) úrslit = 가 >> 나;
                if (Virði == 124) úrslit = 가 >>> 나;
                if (Virði == 126) úrslit = 가 & 나;
                if (Virði == 128) úrslit = 가 | 나;
                if (Virði == 130) úrslit = 가 ^ 나;
                넣기(úrslit, 1); continue;
            }
            if (Virði == 116) { 넣기(-minus(1), 1); continue; }
            if (Virði == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(minus(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Virði >= 145 && Virði <= 147) {
                int tal = minus(1); 넣기(Virði == 145 ? (byte)tal : Virði == 146 ? (char)tal : (short)tal, 1); continue;
            }
            if (Virði >= 153 && Virði <= 167 || Virði == 198 || Virði == 199) {
                int 목적 = Koyr + (short)명짧(); boolean 갈까 = Virði == 167;
                if (Virði >= 153 && Virði <= 158) {
                    int tal = minus(1); 갈까 = Virði == 153 ? tal == 0 : Virði == 154 ? tal != 0 : Virði == 155 ? tal < 0 : Virði == 156 ? tal >= 0 : Virði == 157 ? tal > 0 : tal <= 0;
                } else if (Virði >= 159 && Virði <= 166) {
                    int 나 = minus(Virði >= 165 ? 2 : 1), 가 = minus(Virði >= 165 ? 2 : 1);
                    갈까 = Virði == 159 || Virði == 165 ? 가 == 나 : Virði == 160 || Virði == 166 ? 가 != 나 : Virði == 161 ? 가 < 나 : Virði == 162 ? 가 >= 나 : Virði == 163 ? 가 > 나 : 가 <= 나;
                } else if (Virði == 198 || Virði == 199) { int tal = minus(2); 갈까 = Virði == 198 ? tal == 0 : tal != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Virði == 172 || Virði == 176 || Virði == 177) { 반환(Virði == 172 ? 1 : Virði == 176 ? 2 : 0); continue; }
            if (Virði == 178) {
                int tal = 명짧(); if (!상검사(tal, 9)) continue;
                if (!말(클래스문자(상가[tal]), "java/lang/System") || !말(참조이름(상나[tal]), "out")
                    || !말(참조형식(상나[tal]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Virði == 182 || Virði == 183 || Virði == 184) { 함수호출(명짧(), Virði); continue; }
            if (Virði == 187) {
                int Navn = 클래스문자(명짧());
                if (말(Navn, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Navn, "java/io/FileInputStream") || 말(Navn, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Navn, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Brek) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Virði == 188 || Virði == 189) {
                if (Virði == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int longd = minus(1); 넣기(할당(Virði == 188 ? 2 : 3, longd), 2); continue;
            }
            if (Virði == 190) {
                int 참조 = minus(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Virði == 192) {
                int Navn = 클래스문자(명짧()), 참조 = minus(2);
                if (!말(Navn, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Koyr() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int longd = 자바도구.Navn(Fílunavn, 사용자.인수(0));
        if (longd < 1 || longd > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Fílunavn[longd] = '.'; Fílunavn[longd + 1] = 'c'; Fílunavn[longd + 2] = 'l'; Fílunavn[longd + 3] = 'a'; Fílunavn[longd + 4] = 's'; Fílunavn[longd + 5] = 's';
        Stødd = 사용자.파일읽기(Fílunavn, Fíla);
        if (Stødd < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Stødd); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Brek) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Brek && 힙[문자이름 + 1] != longd) 실패("class name does not match file");
        for (int tal = 0; tal < longd && !Brek; tal++) if (힙[문자이름 + 2 + tal] != Fílunavn[tal]) 실패("class name does not match file");
        int 진입 = -1;
        for (int tal = 0; tal < 함수수; tal++) if (말(함수명[tal], "main") && 말(함수형[tal], "([Ljava/lang/String;)V") && (함수권한[tal] & 9) == 9) 진입 = tal;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Brek) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int tal = 1; tal < 사용자.인수개수() && !Brek; tal++) 힙[인수 + 1 + tal] = 호스트문자(사용자.인수(tal));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Brek ? 1 : 0;
    }
}
