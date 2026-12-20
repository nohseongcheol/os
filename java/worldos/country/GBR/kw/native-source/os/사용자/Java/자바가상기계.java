// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Restren/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Restren = new int[16384], Hanow_an_restren = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Myns, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Gwall;

    static void falladow(String 말) {
        if (!Gwall) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Gwall = true;
    }
    static boolean 범위(int 시작, int hys) { return 시작 >= 0 && hys >= 0 && 시작 <= Myns - hys; }
    static int bayt() {
        if (!범위(읽기위치, 1)) { falladow("truncated class file"); return 0; }
        return Restren[읽기위치++];
    }
    static int 짧은수() { return bayt() << 8 | bayt(); }
    static int kowlniver() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int hys) { if (!범위(읽기위치, hys)) falladow("invalid attribute size"); else 읽기위치 += hys; }
    static boolean 상검사(int niver, int kinda) {
        if (niver <= 0 || niver >= 상수수 || 상종류[niver] != kinda) { falladow("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int hys, String 말) {
        if (!범위(시작, hys) || hys != 말.length()) return false;
        for (int niver = 0; niver < hys; niver++) if (Restren[시작 + niver] != 말.charAt(niver)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int niver = 0; niver < 상나[가]; niver++) if (Restren[상가[가] + niver] != Restren[상가[나] + niver]) return false;
        return true;
    }
    static int 클래스문자(int niver) { return 상검사(niver, 7) && 상검사(상가[niver], 1) ? 상가[niver] : 0; }
    static int 참조이름(int niver) { return 상검사(niver, 12) && 상검사(상가[niver], 1) ? 상가[niver] : 0; }
    static int 참조형식(int niver) { return 상검사(niver, 12) && 상검사(상나[niver], 1) ? 상나[niver] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { falladow("invalid descriptor"); return 0; }
        int 값 = bayt();
        if (값 == 'V' && 빈형) return 0;
        if (값 == 'I' || 값 == 'B' || 값 == 'C' || 값 == 'S' || 값 == 'Z') return 1;
        if (값 == '[') { 서술형(끝, false); return 2; }
        if (값 == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Restren[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) falladow("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        falladow("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, niver = 함수형[함수];
        if (!상검사(niver, 1)) return;
        읽기위치 = 상가[niver]; int 끝 = 읽기위치 + 상나[niver];
        if (bayt() != '(') falladow("invalid method descriptor");
        int 개수 = 0;
        while (!Gwall && 읽기위치 < 끝 && Restren[읽기위치] != ')') {
            if (개수 == 16) { falladow("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || bayt() != ')') falladow("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) falladow("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int niver = 0; niver < 개수 && !Gwall; niver++) { 상검사(짧은수(), 1); 건너(kowlniver()); }
    }
    static int 명령길이(int 값) {
        if (값 == 16 || 값 == 18 || 값 == 21 || 값 == 25 || 값 == 54 || 값 == 58 || 값 == 188) return 2;
        if (값 == 17 || 값 == 19 || 값 == 132 || 값 >= 153 && 값 <= 167
            || 값 >= 178 && 값 <= 184 || 값 == 187 || 값 == 189 || 값 == 192 || 값 == 198 || 값 == 199) return 3;
        if (값 >= 0 && 값 <= 8 || 값 >= 26 && 값 <= 29 || 값 >= 42 && 값 <= 46 || 값 == 50
            || 값 >= 59 && 값 <= 62 || 값 >= 75 && 값 <= 79 || 값 == 83 || 값 == 87 || 값 == 89 || 값 == 95
            || 값 == 96 || 값 == 100 || 값 == 104 || 값 == 108 || 값 == 112 || 값 == 116
            || 값 == 120 || 값 == 122 || 값 == 124 || 값 == 126 || 값 == 128 || 값 == 130
            || 값 >= 145 && 값 <= 147 || 값 == 172 || 값 == 176 || 값 == 177 || 값 == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (kowlniver() != 0xcafebabe) falladow("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) falladow("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { falladow("constant pool limit (511)"); return; }
        for (int niver = 1; niver < 상수수 && !Gwall; niver++) {
            int kinda = bayt(); 상종류[niver] = kinda;
            if (kinda == 1) { 상나[niver] = 짧은수(); 상가[niver] = 읽기위치; 건너(상나[niver]); }
            else if (kinda == 3) 상가[niver] = kowlniver();
            else if (kinda == 7 || kinda == 8) 상가[niver] = 짧은수();
            else if (kinda == 9 || kinda == 10 || kinda == 12) { 상가[niver] = 짧은수(); 상나[niver] = 짧은수(); }
            else falladow("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) falladow("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) falladow("inheritance unsupported");
        if (짧은수() != 0) falladow("interfaces unsupported");
        if (짧은수() != 0) falladow("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { falladow("method count limit (32)"); return; }
        for (int niver = 0; niver < 함수수 && !Gwall; niver++) {
            함수권한[niver] = 짧은수(); 함수명[niver] = 짧은수(); 함수형[niver] = 짧은수();
            상검사(함수명[niver], 1); 서술읽기(niver);
            if ((함수권한[niver] & (0x100 | 0x400 | 0x20)) != 0) falladow("native, abstract and synchronized methods unsupported");
            if ((함수권한[niver] & 8) == 0 && !말(함수명[niver], "<init>")) falladow("instance methods unsupported");
            if (말(함수명[niver], "<clinit>")) falladow("class initializers unsupported");
            for (int 앞 = 0; 앞 < niver; 앞++) if (같은말(함수명[앞], 함수명[niver]) && 같은말(함수형[앞], 함수형[niver])) falladow("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Gwall; 속성++) {
                int hanow = 짧은수(), hys = kowlniver(), 시작 = 읽기위치;
                if (!범위(시작, hys)) { falladow("truncated method attribute"); break; }
                if (말(hanow, "Code")) {
                    if (함수시작[niver] != 0) falladow("duplicate Code attribute");
                    함수스택[niver] = 짧은수(); 함수지역[niver] = 짧은수(); int 코드길이 = kowlniver();
                    if (함수스택[niver] > 128 || 함수지역[niver] > 128 || 함수지역[niver] < 함수인수수[niver]
                        || 코드길이 < 1 || 코드길이 > 8192) falladow("method memory limits exceeded");
                    함수시작[niver] = 읽기위치; 건너(코드길이); 함수끝[niver] = 읽기위치;
                    if (짧은수() != 0) falladow("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + hys) falladow("Code attribute size mismatch");
                } else 건너(hys);
            }
            if (함수시작[niver] == 0) falladow("missing Code attribute");
            int 칸 = 함수시작[niver];
            while (칸 < 함수끝[niver] && !Gwall) {
                int hys = 명령길이(Restren[칸]);
                if (hys == 0 || hys > 함수끝[niver] - 칸) { falladow("unsupported or truncated bytecode"); break; }
                경계[칸] = niver + 1; 칸 += hys;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[niver];
            while (칸 < 함수끝[niver] && !Gwall) {
                int 값 = Restren[칸];
                if (값 >= 153 && 값 <= 167 || 값 == 198 || 값 == 199) {
                    int 목적 = 칸 + (short)(Restren[칸 + 1] << 8 | Restren[칸 + 2]);
                    if (목적 < 함수시작[niver] || 목적 >= 함수끝[niver] || 경계[목적] != niver + 1) falladow("invalid branch target");
                }
                칸 += 명령길이(값);
            }
        }
        if (!Gwall) 속성건너();
        if (읽기위치 != Myns) falladow("extra class file data");
    }
    static int 할당(int kinda, int hys) {
        if (hys < 0 || hys > 힙.length - 힙끝 - 2) { falladow("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += hys + 2; 힙[참조] = kinda; 힙[참조 + 1] = hys;
        return 참조;
    }
    static boolean 객체(int 참조, int kinda) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != kinda) { falladow("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Gwall) return 0;
        int 끝 = 상가[번호] + 상나[번호], niver = 상가[번호], hys = 0;
        while (niver < 끝 && !Gwall) {
            int 값 = Restren[niver++];
            if (값 == 0) falladow("invalid modified UTF-8");
            else if (값 >= 192 && 값 <= 223 && niver < 끝) {
                int Nessa = Restren[niver++];
                if ((Nessa & 192) != 128) falladow("invalid modified UTF-8");
                값 = (값 & 31) << 6 | Nessa & 63;
                if (값 != 0 && 값 < 128) falladow("overlong modified UTF-8");
            } else if (값 >= 224 && 값 <= 239 && niver + 1 < 끝) {
                int 가 = Restren[niver++], 나 = Restren[niver++];
                if ((가 & 192) != 128 || (나 & 192) != 128) falladow("invalid modified UTF-8");
                값 = (값 & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (값 < 2048) falladow("overlong modified UTF-8");
            } else if (값 >= 128) falladow("invalid modified UTF-8");
            힙[참조 + 2 + hys++] = 값;
        }
        힙[참조 + 1] = hys; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String 값) {
        int 참조 = 할당(1, 값.length()); if (Gwall) return 0;
        for (int niver = 0; niver < 값.length(); niver++) 힙[참조 + 2 + niver] = 값.charAt(niver);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int niver = 0; niver < 힙[참조 + 1]; niver++) 사용자.문자쓰기(힙[참조 + 2 + niver]);
    }
    static int 수문자(int 값) {
        int 참조 = 할당(1, 11); if (Gwall) return 0;
        int hys = 0;
        if (값 < 0) 힙[참조 + 2 + hys++] = '-'; else 값 = -값;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int niver = -(값 / 자리);
            if (niver != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + hys++] = '0' + niver; 시작 = true; }
            값 %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = hys; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int hys = 힙[참조 + 1], niver = 0, 값 = 0; boolean 음수 = false;
        if (hys > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; niver++; }
        if (niver == hys) falladow("NumberFormatException");
        for (; niver < hys && !Gwall; niver++) {
            int 숫자 = 힙[참조 + 2 + niver] - '0';
            if (숫자 < 0 || 숫자 > 9 || 값 < -214748364 || 값 == -214748364 && 숫자 > (음수 ? 8 : 7)) falladow("NumberFormatException");
            값 = 값 * 10 - 숫자;
        }
        return 음수 ? 값 : -값;
    }
    static void 넣기(int 값, int 형) {
        if (Gwall) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { falladow("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = 값; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Gwall) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { falladow("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) falladow("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { falladow("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { falladow("local index out of range"); return; }
        int 값 = 빼기(형); 지역값[틀 * 128 + 번호] = 값; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { falladow("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Restren[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || 경계[위치] != 함수 + 1) falladow("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { falladow("call stack limit (32)"); return; }
        int Nessa = 틀 + 1;
        for (int niver = 0; niver < 128; niver++) 지역형[Nessa * 128 + niver] = 0;
        for (int niver = 함수인수수[함수] - 1; niver >= 0; niver--) {
            지역값[Nessa * 128 + niver] = 빼기(함수인수형[함수 * 16 + niver]); 지역형[Nessa * 128 + niver] = 함수인수형[함수 * 16 + niver];
        }
        틀 = Nessa; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { falladow("return type mismatch"); return; }
        int 값 = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(값, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int hanow, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int kinda = 출력 ? 6 : 5;
        if (명령 == 183 && 말(hanow, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { falladow("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, kinda) || Gwall) return;
            if (힙[흐름 + 3] != 0) { falladow("file stream already initialized"); return; }
            int hys = 힙[파일이름 + 1];
            if (hys < 1 || hys > 63) { falladow("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < hys; 칸++) {
                int 값 = 힙[파일이름 + 2 + 칸];
                if (값 < 1 || 값 > 127) { falladow("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = 값;
            }
            흐름파일이름[hys] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { falladow("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { falladow("invalid file stream invocation"); return; }
        int 동작 = -1, 값 = 0;
        if (말(hanow, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(hanow, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(hanow, "write") && 말(형식, "(I)V")) { 동작 = 2; 값 = 빼기(1); }
        if (동작 < 0) { falladow("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, kinda) || Gwall) return;
        if (힙[흐름 + 3] == 0) { falladow("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) falladow("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { falladow("IOException: stream closed"); return; }
        if (동작 == 1) {
            int holyans = 사용자.파일한바이트읽기(서술자);
            if (holyans < -1) falladow("IOException: read failed"); else 넣기(holyans, 1);
        } else if (사용자.파일한바이트쓰기(서술자, 값) != 1) falladow("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), hanow = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Gwall) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { falladow("only static user methods are supported"); return; }
            for (int niver = 0; niver < 함수수; niver++) if (같은말(hanow, 함수명[niver]) && 같은말(형식, 함수형[niver])) {
                if ((함수권한[niver] & 8) == 0) falladow("method is not static"); else 호출(niver);
                return;
            }
            falladow("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, hanow, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(hanow, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(hanow, "println") || 말(hanow, "print"))) {
            int 형 = 0, 값 = 0;
            if (말(형식, "(I)V")) { 형 = 1; 값 = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; 값 = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; 값 = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; 값 = 빼기(2); }
            else if (!말(형식, "()V") || !말(hanow, "println")) falladow("unsupported print descriptor");
            if (빼기(2) != -1) falladow("invalid PrintStream receiver");
            if (Gwall) return;
            if (형 == 1) 자바도구.수쓰기(값);
            if (형 == 2) 사용자.쓰기(값 == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(값 & 65535);
            if (형 == 4) 글쓰기(값);
            if (말(hanow, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(hanow, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(hanow, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) falladow("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(hanow, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(hanow, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(hanow, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int 값 = 빼기(1); 글 = 할당(1, 1); if (!Gwall) 힙[글 + 2] = 값 & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { falladow("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Gwall) return;
                for (int niver = 0; niver < 앞길이; niver++) 힙[새글 + 2 + niver] = 힙[앞 + 2 + niver];
                for (int niver = 0; niver < 뒤길이; niver++) 힙[새글 + 2 + 앞길이 + niver] = 힙[글 + 2 + niver];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        falladow("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { falladow("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Gwall) {
            if (--남음 == 0) { falladow("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], 값 = 명바();
            if (Gwall) break;
            if (값 == 0) continue;
            if (값 == 1) { 넣기(0, 2); continue; }
            if (값 >= 2 && 값 <= 8) { 넣기(값 - 3, 1); continue; }
            if (값 == 16) { 넣기((byte)명바(), 1); continue; }
            if (값 == 17) { 넣기((short)명짧(), 1); continue; }
            if (값 == 18 || 값 == 19) {
                int niver = 값 == 18 ? 명바() : 명짧();
                if (niver <= 0 || niver >= 상수수) falladow("invalid ldc constant");
                else if (상종류[niver] == 3) 넣기(상가[niver], 1);
                else if (상종류[niver] == 8) 넣기(상문자(상가[niver]), 2);
                else falladow("unsupported ldc constant");
                continue;
            }
            if (값 == 21 || 값 == 25) { 지역읽기(명바(), 값 == 21 ? 1 : 2); continue; }
            if (값 >= 26 && 값 <= 29) { 지역읽기(값 - 26, 1); continue; }
            if (값 >= 42 && 값 <= 45) { 지역읽기(값 - 42, 2); continue; }
            if (값 == 54 || 값 == 58) { 지역쓰기(명바(), 값 == 54 ? 1 : 2); continue; }
            if (값 >= 59 && 값 <= 62) { 지역쓰기(값 - 59, 1); continue; }
            if (값 >= 75 && 값 <= 78) { 지역쓰기(값 - 75, 2); continue; }
            if (값 == 46 || 값 == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, 값 == 46 ? 2 : 3);
                if (!Gwall) 넣기(힙[칸], 값 == 46 ? 1 : 2); continue;
            }
            if (값 == 79 || 값 == 83) {
                int 원소 = 빼기(값 == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, 값 == 79 ? 2 : 3);
                if (값 == 83 && 원소 != 0) 객체(원소, 1);
                if (!Gwall) 힙[칸] = 원소; continue;
            }
            if (값 == 87) { 빼기(0); continue; }
            if (값 == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (값 == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (값 == 96 || 값 == 100 || 값 == 104 || 값 == 108 || 값 == 112 || 값 == 120
                || 값 == 122 || 값 == 124 || 값 == 126 || 값 == 128 || 값 == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), holyans = 0;
                if ((값 == 108 || 값 == 112) && 나 == 0) { falladow("ArithmeticException: / by zero"); continue; }
                if (값 == 96) holyans = 가 + 나;
                if (값 == 100) holyans = 가 - 나;
                if (값 == 104) holyans = 가 * 나;
                if (값 == 108) holyans = 가 / 나;
                if (값 == 112) holyans = 가 % 나;
                if (값 == 120) holyans = 가 << 나;
                if (값 == 122) holyans = 가 >> 나;
                if (값 == 124) holyans = 가 >>> 나;
                if (값 == 126) holyans = 가 & 나;
                if (값 == 128) holyans = 가 | 나;
                if (값 == 130) holyans = 가 ^ 나;
                넣기(holyans, 1); continue;
            }
            if (값 == 116) { 넣기(-빼기(1), 1); continue; }
            if (값 == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (값 >= 145 && 값 <= 147) {
                int niver = 빼기(1); 넣기(값 == 145 ? (byte)niver : 값 == 146 ? (char)niver : (short)niver, 1); continue;
            }
            if (값 >= 153 && 값 <= 167 || 값 == 198 || 값 == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = 값 == 167;
                if (값 >= 153 && 값 <= 158) {
                    int niver = 빼기(1); 갈까 = 값 == 153 ? niver == 0 : 값 == 154 ? niver != 0 : 값 == 155 ? niver < 0 : 값 == 156 ? niver >= 0 : 값 == 157 ? niver > 0 : niver <= 0;
                } else if (값 >= 159 && 값 <= 166) {
                    int 나 = 빼기(값 >= 165 ? 2 : 1), 가 = 빼기(값 >= 165 ? 2 : 1);
                    갈까 = 값 == 159 || 값 == 165 ? 가 == 나 : 값 == 160 || 값 == 166 ? 가 != 나 : 값 == 161 ? 가 < 나 : 값 == 162 ? 가 >= 나 : 값 == 163 ? 가 > 나 : 가 <= 나;
                } else if (값 == 198 || 값 == 199) { int niver = 빼기(2); 갈까 = 값 == 198 ? niver == 0 : niver != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (값 == 172 || 값 == 176 || 값 == 177) { 반환(값 == 172 ? 1 : 값 == 176 ? 2 : 0); continue; }
            if (값 == 178) {
                int niver = 명짧(); if (!상검사(niver, 9)) continue;
                if (!말(클래스문자(상가[niver]), "java/lang/System") || !말(참조이름(상나[niver]), "out")
                    || !말(참조형식(상나[niver]), "Ljava/io/PrintStream;")) falladow("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (값 == 182 || 값 == 183 || 값 == 184) { 함수호출(명짧(), 값); continue; }
            if (값 == 187) {
                int hanow = 클래스문자(명짧());
                if (말(hanow, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(hanow, "java/io/FileInputStream") || 말(hanow, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(hanow, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Gwall) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else falladow("unsupported object construction");
                continue;
            }
            if (값 == 188 || 값 == 189) {
                if (값 == 188) { if (명바() != 10) falladow("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) falladow("only String[] anewarray is supported");
                int hys = 빼기(1); 넣기(할당(값 == 188 ? 2 : 3, hys), 2); continue;
            }
            if (값 == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) falladow("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (값 == 192) {
                int hanow = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(hanow, "java/lang/String")) falladow("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            falladow("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.oberadow(0), "-version")) {
            사용자.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int hys = 자바도구.hanow(Hanow_an_restren, 사용자.oberadow(0));
        if (hys < 1 || hys > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Hanow_an_restren[hys] = '.'; Hanow_an_restren[hys + 1] = 'c'; Hanow_an_restren[hys + 2] = 'l'; Hanow_an_restren[hys + 3] = 'a'; Hanow_an_restren[hys + 4] = 's'; Hanow_an_restren[hys + 5] = 's';
        Myns = 사용자.파일읽기(Hanow_an_restren, Restren);
        if (Myns < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Myns); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Gwall) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Gwall && 힙[문자이름 + 1] != hys) falladow("class name does not match file");
        for (int niver = 0; niver < hys && !Gwall; niver++) if (힙[문자이름 + 2 + niver] != Hanow_an_restren[niver]) falladow("class name does not match file");
        int 진입 = -1;
        for (int niver = 0; niver < 함수수; niver++) if (말(함수명[niver], "main") && 말(함수형[niver], "([Ljava/lang/String;)V") && (함수권한[niver] & 9) == 9) 진입 = niver;
        if (진입 < 0) falladow("public static void main(String[] args) required");
        if (Gwall) return 1;
        int oberadow = 할당(3, 사용자.인수개수() - 1);
        for (int niver = 1; niver < 사용자.인수개수() && !Gwall; niver++) 힙[oberadow + 1 + niver] = 호스트문자(사용자.oberadow(niver));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = oberadow; 지역형[0] = 2;
        실행(); return Gwall ? 1 : 0;
    }
}
