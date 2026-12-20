// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fiila/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fiila = new int[16384], Fiilanamma = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Sturrodat, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Meattáhus;

    static void 실패(String 말) {
        if (!Meattáhus) { 사용자.Čále("JVM error: "); 사용자.Čále(말); 사용자.문자쓰기(10); }
        Meattáhus = true;
    }
    static boolean 범위(int 시작, int guhkkodat) { return 시작 >= 0 && guhkkodat >= 0 && 시작 <= Sturrodat - guhkkodat; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fiila[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int čavdelohku() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int guhkkodat) { if (!범위(읽기위치, guhkkodat)) 실패("invalid attribute size"); else 읽기위치 += guhkkodat; }
    static boolean 상검사(int nummar, int 종류) {
        if (nummar <= 0 || nummar >= 상수수 || 상종류[nummar] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int guhkkodat, String 말) {
        if (!범위(시작, guhkkodat) || guhkkodat != 말.length()) return false;
        for (int nummar = 0; nummar < guhkkodat; nummar++) if (Fiila[시작 + nummar] != 말.charAt(nummar)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nummar = 0; nummar < 상나[가]; nummar++) if (Fiila[상가[가] + nummar] != Fiila[상가[나] + nummar]) return false;
        return true;
    }
    static int 클래스문자(int nummar) { return 상검사(nummar, 7) && 상검사(상가[nummar], 1) ? 상가[nummar] : 0; }
    static int 참조이름(int nummar) { return 상검사(nummar, 12) && 상검사(상가[nummar], 1) ? 상가[nummar] : 0; }
    static int 참조형식(int nummar) { return 상검사(nummar, 12) && 상검사(상나[nummar], 1) ? 상나[nummar] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Árvu = 바이트();
        if (Árvu == 'V' && 빈형) return 0;
        if (Árvu == 'I' || Árvu == 'B' || Árvu == 'C' || Árvu == 'S' || Árvu == 'Z') return 1;
        if (Árvu == '[') { 서술형(끝, false); return 2; }
        if (Árvu == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Fiila[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, nummar = 함수형[함수];
        if (!상검사(nummar, 1)) return;
        읽기위치 = 상가[nummar]; int 끝 = 읽기위치 + 상나[nummar];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Meattáhus && 읽기위치 < 끝 && Fiila[읽기위치] != ')') {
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
        for (int nummar = 0; nummar < 개수 && !Meattáhus; nummar++) { 상검사(짧은수(), 1); 건너(čavdelohku()); }
    }
    static int 명령길이(int Árvu) {
        if (Árvu == 16 || Árvu == 18 || Árvu == 21 || Árvu == 25 || Árvu == 54 || Árvu == 58 || Árvu == 188) return 2;
        if (Árvu == 17 || Árvu == 19 || Árvu == 132 || Árvu >= 153 && Árvu <= 167
            || Árvu >= 178 && Árvu <= 184 || Árvu == 187 || Árvu == 189 || Árvu == 192 || Árvu == 198 || Árvu == 199) return 3;
        if (Árvu >= 0 && Árvu <= 8 || Árvu >= 26 && Árvu <= 29 || Árvu >= 42 && Árvu <= 46 || Árvu == 50
            || Árvu >= 59 && Árvu <= 62 || Árvu >= 75 && Árvu <= 79 || Árvu == 83 || Árvu == 87 || Árvu == 89 || Árvu == 95
            || Árvu == 96 || Árvu == 100 || Árvu == 104 || Árvu == 108 || Árvu == 112 || Árvu == 116
            || Árvu == 120 || Árvu == 122 || Árvu == 124 || Árvu == 126 || Árvu == 128 || Árvu == 130
            || Árvu >= 145 && Árvu <= 147 || Árvu == 172 || Árvu == 176 || Árvu == 177 || Árvu == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (čavdelohku() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nummar = 1; nummar < 상수수 && !Meattáhus; nummar++) {
            int 종류 = 바이트(); 상종류[nummar] = 종류;
            if (종류 == 1) { 상나[nummar] = 짧은수(); 상가[nummar] = 읽기위치; 건너(상나[nummar]); }
            else if (종류 == 3) 상가[nummar] = čavdelohku();
            else if (종류 == 7 || 종류 == 8) 상가[nummar] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nummar] = 짧은수(); 상나[nummar] = 짧은수(); }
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
        for (int nummar = 0; nummar < 함수수 && !Meattáhus; nummar++) {
            함수권한[nummar] = 짧은수(); 함수명[nummar] = 짧은수(); 함수형[nummar] = 짧은수();
            상검사(함수명[nummar], 1); 서술읽기(nummar);
            if ((함수권한[nummar] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nummar] & 8) == 0 && !말(함수명[nummar], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nummar], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nummar; 앞++) if (같은말(함수명[앞], 함수명[nummar]) && 같은말(함수형[앞], 함수형[nummar])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Meattáhus; 속성++) {
                int Namma = 짧은수(), guhkkodat = čavdelohku(), 시작 = 읽기위치;
                if (!범위(시작, guhkkodat)) { 실패("truncated method attribute"); break; }
                if (말(Namma, "Code")) {
                    if (함수시작[nummar] != 0) 실패("duplicate Code attribute");
                    함수스택[nummar] = 짧은수(); 함수지역[nummar] = 짧은수(); int 코드길이 = čavdelohku();
                    if (함수스택[nummar] > 128 || 함수지역[nummar] > 128 || 함수지역[nummar] < 함수인수수[nummar]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nummar] = 읽기위치; 건너(코드길이); 함수끝[nummar] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + guhkkodat) 실패("Code attribute size mismatch");
                } else 건너(guhkkodat);
            }
            if (함수시작[nummar] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nummar];
            while (칸 < 함수끝[nummar] && !Meattáhus) {
                int guhkkodat = 명령길이(Fiila[칸]);
                if (guhkkodat == 0 || guhkkodat > 함수끝[nummar] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nummar + 1; 칸 += guhkkodat;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nummar];
            while (칸 < 함수끝[nummar] && !Meattáhus) {
                int Árvu = Fiila[칸];
                if (Árvu >= 153 && Árvu <= 167 || Árvu == 198 || Árvu == 199) {
                    int 목적 = 칸 + (short)(Fiila[칸 + 1] << 8 | Fiila[칸 + 2]);
                    if (목적 < 함수시작[nummar] || 목적 >= 함수끝[nummar] || 경계[목적] != nummar + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Árvu);
            }
        }
        if (!Meattáhus) 속성건너();
        if (읽기위치 != Sturrodat) 실패("extra class file data");
    }
    static int 할당(int 종류, int guhkkodat) {
        if (guhkkodat < 0 || guhkkodat > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += guhkkodat + 2; 힙[참조] = 종류; 힙[참조 + 1] = guhkkodat;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Meattáhus) return 0;
        int 끝 = 상가[번호] + 상나[번호], nummar = 상가[번호], guhkkodat = 0;
        while (nummar < 끝 && !Meattáhus) {
            int Árvu = Fiila[nummar++];
            if (Árvu == 0) 실패("invalid modified UTF-8");
            else if (Árvu >= 192 && Árvu <= 223 && nummar < 끝) {
                int 다음 = Fiila[nummar++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Árvu = (Árvu & 31) << 6 | 다음 & 63;
                if (Árvu != 0 && Árvu < 128) 실패("overlong modified UTF-8");
            } else if (Árvu >= 224 && Árvu <= 239 && nummar + 1 < 끝) {
                int 가 = Fiila[nummar++], 나 = Fiila[nummar++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Árvu = (Árvu & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Árvu < 2048) 실패("overlong modified UTF-8");
            } else if (Árvu >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + guhkkodat++] = Árvu;
        }
        힙[참조 + 1] = guhkkodat; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Árvu) {
        int 참조 = 할당(1, Árvu.length()); if (Meattáhus) return 0;
        for (int nummar = 0; nummar < Árvu.length(); nummar++) 힙[참조 + 2 + nummar] = Árvu.charAt(nummar);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Čále("null"); return; }
        if (!객체(참조, 1)) return;
        for (int nummar = 0; nummar < 힙[참조 + 1]; nummar++) 사용자.문자쓰기(힙[참조 + 2 + nummar]);
    }
    static int 수문자(int Árvu) {
        int 참조 = 할당(1, 11); if (Meattáhus) return 0;
        int guhkkodat = 0;
        if (Árvu < 0) 힙[참조 + 2 + guhkkodat++] = '-'; else Árvu = -Árvu;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int nummar = -(Árvu / 자리);
            if (nummar != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + guhkkodat++] = '0' + nummar; 시작 = true; }
            Árvu %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = guhkkodat; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int guhkkodat = 힙[참조 + 1], nummar = 0, Árvu = 0; boolean 음수 = false;
        if (guhkkodat > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; nummar++; }
        if (nummar == guhkkodat) 실패("NumberFormatException");
        for (; nummar < guhkkodat && !Meattáhus; nummar++) {
            int 숫자 = 힙[참조 + 2 + nummar] - '0';
            if (숫자 < 0 || 숫자 > 9 || Árvu < -214748364 || Árvu == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Árvu = Árvu * 10 - 숫자;
        }
        return 음수 ? Árvu : -Árvu;
    }
    static void 넣기(int Árvu, int 형) {
        if (Meattáhus) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Árvu; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Meattáhus) return 0;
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
        int Árvu = 빼기(형); 지역값[틀 * 128 + 번호] = Árvu; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fiila[위치];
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
        for (int nummar = 0; nummar < 128; nummar++) 지역형[다음 * 128 + nummar] = 0;
        for (int nummar = 함수인수수[함수] - 1; nummar >= 0; nummar--) {
            지역값[다음 * 128 + nummar] = 빼기(함수인수형[함수 * 16 + nummar]); 지역형[다음 * 128 + nummar] = 함수인수형[함수 * 16 + nummar];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Árvu = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Árvu, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Namma, int 형식, int Gohččun) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (Gohččun == 183 && 말(Namma, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Meattáhus) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int guhkkodat = 힙[파일이름 + 1];
            if (guhkkodat < 1 || guhkkodat > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < guhkkodat; 칸++) {
                int Árvu = 힙[파일이름 + 2 + 칸];
                if (Árvu < 1 || Árvu > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Árvu;
            }
            흐름파일이름[guhkkodat] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Gohččun != 182) { 실패("invalid file stream invocation"); return; }
        int Doaibma = -1, Árvu = 0;
        if (말(Namma, "close") && 말(형식, "()V")) Doaibma = 0;
        if (!출력 && 말(Namma, "read") && 말(형식, "()I")) Doaibma = 1;
        if (출력 && 말(Namma, "write") && 말(형식, "(I)V")) { Doaibma = 2; Árvu = 빼기(1); }
        if (Doaibma < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Meattáhus) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Doaibma == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Doaibma == 1) {
            int boađus = 사용자.파일한바이트읽기(서술자);
            if (boađus < -1) 실패("IOException: read failed"); else 넣기(boađus, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Árvu) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Gohččun) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Namma = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Meattáhus) return;
        if (같은말(소유, 클래스명)) {
            if (Gohččun != 184) { 실패("only static user methods are supported"); return; }
            for (int nummar = 0; nummar < 함수수; nummar++) if (같은말(Namma, 함수명[nummar]) && 같은말(형식, 함수형[nummar])) {
                if ((함수권한[nummar] & 8) == 0) 실패("method is not static"); else 호출(nummar);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Namma, 형식, Gohččun); return;
        }
        if (Gohččun == 184 && 말(소유, "java/lang/Integer") && 말(Namma, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Gohččun == 182 && 말(소유, "java/io/PrintStream") && (말(Namma, "println") || 말(Namma, "print"))) {
            int 형 = 0, Árvu = 0;
            if (말(형식, "(I)V")) { 형 = 1; Árvu = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Árvu = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Árvu = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Árvu = 빼기(2); }
            else if (!말(형식, "()V") || !말(Namma, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Meattáhus) return;
            if (형 == 1) 자바도구.수쓰기(Árvu);
            if (형 == 2) 사용자.Čále(Árvu == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Árvu & 65535);
            if (형 == 4) 글쓰기(Árvu);
            if (말(Namma, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Gohččun == 182 && 말(소유, "java/lang/String")) {
            if (말(Namma, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Namma, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Gohččun == 183 && 말(Namma, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Gohččun == 182 && 말(Namma, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Gohččun == 182 && 말(Namma, "append")) {
                int teaksta = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) teaksta = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) teaksta = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Árvu = 빼기(1); teaksta = 할당(1, 1); if (!Meattáhus) 힙[teaksta + 2] = Árvu & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { teaksta = 빼기(2); if (teaksta == 0) teaksta = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(teaksta, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[teaksta + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Meattáhus) return;
                for (int nummar = 0; nummar < 앞길이; nummar++) 힙[새글 + 2 + nummar] = 힙[앞 + 2 + nummar];
                for (int nummar = 0; nummar < 뒤길이; nummar++) 힙[새글 + 2 + 앞길이 + nummar] = 힙[teaksta + 2 + nummar];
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
        while (틀 >= 0 && !Meattáhus) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Árvu = 명바();
            if (Meattáhus) break;
            if (Árvu == 0) continue;
            if (Árvu == 1) { 넣기(0, 2); continue; }
            if (Árvu >= 2 && Árvu <= 8) { 넣기(Árvu - 3, 1); continue; }
            if (Árvu == 16) { 넣기((byte)명바(), 1); continue; }
            if (Árvu == 17) { 넣기((short)명짧(), 1); continue; }
            if (Árvu == 18 || Árvu == 19) {
                int nummar = Árvu == 18 ? 명바() : 명짧();
                if (nummar <= 0 || nummar >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nummar] == 3) 넣기(상가[nummar], 1);
                else if (상종류[nummar] == 8) 넣기(상문자(상가[nummar]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Árvu == 21 || Árvu == 25) { 지역읽기(명바(), Árvu == 21 ? 1 : 2); continue; }
            if (Árvu >= 26 && Árvu <= 29) { 지역읽기(Árvu - 26, 1); continue; }
            if (Árvu >= 42 && Árvu <= 45) { 지역읽기(Árvu - 42, 2); continue; }
            if (Árvu == 54 || Árvu == 58) { 지역쓰기(명바(), Árvu == 54 ? 1 : 2); continue; }
            if (Árvu >= 59 && Árvu <= 62) { 지역쓰기(Árvu - 59, 1); continue; }
            if (Árvu >= 75 && Árvu <= 78) { 지역쓰기(Árvu - 75, 2); continue; }
            if (Árvu == 46 || Árvu == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Árvu == 46 ? 2 : 3);
                if (!Meattáhus) 넣기(힙[칸], Árvu == 46 ? 1 : 2); continue;
            }
            if (Árvu == 79 || Árvu == 83) {
                int 원소 = 빼기(Árvu == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Árvu == 79 ? 2 : 3);
                if (Árvu == 83 && 원소 != 0) 객체(원소, 1);
                if (!Meattáhus) 힙[칸] = 원소; continue;
            }
            if (Árvu == 87) { 빼기(0); continue; }
            if (Árvu == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Árvu == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Árvu == 96 || Árvu == 100 || Árvu == 104 || Árvu == 108 || Árvu == 112 || Árvu == 120
                || Árvu == 122 || Árvu == 124 || Árvu == 126 || Árvu == 128 || Árvu == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), boađus = 0;
                if ((Árvu == 108 || Árvu == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Árvu == 96) boađus = 가 + 나;
                if (Árvu == 100) boađus = 가 - 나;
                if (Árvu == 104) boađus = 가 * 나;
                if (Árvu == 108) boađus = 가 / 나;
                if (Árvu == 112) boađus = 가 % 나;
                if (Árvu == 120) boađus = 가 << 나;
                if (Árvu == 122) boađus = 가 >> 나;
                if (Árvu == 124) boađus = 가 >>> 나;
                if (Árvu == 126) boađus = 가 & 나;
                if (Árvu == 128) boađus = 가 | 나;
                if (Árvu == 130) boađus = 가 ^ 나;
                넣기(boađus, 1); continue;
            }
            if (Árvu == 116) { 넣기(-빼기(1), 1); continue; }
            if (Árvu == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Árvu >= 145 && Árvu <= 147) {
                int nummar = 빼기(1); 넣기(Árvu == 145 ? (byte)nummar : Árvu == 146 ? (char)nummar : (short)nummar, 1); continue;
            }
            if (Árvu >= 153 && Árvu <= 167 || Árvu == 198 || Árvu == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Árvu == 167;
                if (Árvu >= 153 && Árvu <= 158) {
                    int nummar = 빼기(1); 갈까 = Árvu == 153 ? nummar == 0 : Árvu == 154 ? nummar != 0 : Árvu == 155 ? nummar < 0 : Árvu == 156 ? nummar >= 0 : Árvu == 157 ? nummar > 0 : nummar <= 0;
                } else if (Árvu >= 159 && Árvu <= 166) {
                    int 나 = 빼기(Árvu >= 165 ? 2 : 1), 가 = 빼기(Árvu >= 165 ? 2 : 1);
                    갈까 = Árvu == 159 || Árvu == 165 ? 가 == 나 : Árvu == 160 || Árvu == 166 ? 가 != 나 : Árvu == 161 ? 가 < 나 : Árvu == 162 ? 가 >= 나 : Árvu == 163 ? 가 > 나 : 가 <= 나;
                } else if (Árvu == 198 || Árvu == 199) { int nummar = 빼기(2); 갈까 = Árvu == 198 ? nummar == 0 : nummar != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Árvu == 172 || Árvu == 176 || Árvu == 177) { 반환(Árvu == 172 ? 1 : Árvu == 176 ? 2 : 0); continue; }
            if (Árvu == 178) {
                int nummar = 명짧(); if (!상검사(nummar, 9)) continue;
                if (!말(클래스문자(상가[nummar]), "java/lang/System") || !말(참조이름(상나[nummar]), "out")
                    || !말(참조형식(상나[nummar]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Árvu == 182 || Árvu == 183 || Árvu == 184) { 함수호출(명짧(), Árvu); continue; }
            if (Árvu == 187) {
                int Namma = 클래스문자(명짧());
                if (말(Namma, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Namma, "java/io/FileInputStream") || 말(Namma, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Namma, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Meattáhus) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Árvu == 188 || Árvu == 189) {
                if (Árvu == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int guhkkodat = 빼기(1); 넣기(할당(Árvu == 188 ? 2 : 3, guhkkodat), 2); continue;
            }
            if (Árvu == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Árvu == 192) {
                int Namma = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Namma, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Argumeanttat(0), "-version")) {
            사용자.Čále("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Čále("Usage: java CLASS [ARGS]\n"); return 2; }
        int guhkkodat = 자바도구.Namma(Fiilanamma, 사용자.Argumeanttat(0));
        if (guhkkodat < 1 || guhkkodat > 57) { 사용자.Čále("java: invalid class name\n"); return 2; }
        Fiilanamma[guhkkodat] = '.'; Fiilanamma[guhkkodat + 1] = 'c'; Fiilanamma[guhkkodat + 2] = 'l'; Fiilanamma[guhkkodat + 3] = 'a'; Fiilanamma[guhkkodat + 4] = 's'; Fiilanamma[guhkkodat + 5] = 's';
        Sturrodat = 사용자.파일읽기(Fiilanamma, Fiila);
        if (Sturrodat < 0) { 사용자.Čále("java: cannot read class: "); 자바도구.수쓰기(Sturrodat); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Meattáhus) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Meattáhus && 힙[문자이름 + 1] != guhkkodat) 실패("class name does not match file");
        for (int nummar = 0; nummar < guhkkodat && !Meattáhus; nummar++) if (힙[문자이름 + 2 + nummar] != Fiilanamma[nummar]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nummar = 0; nummar < 함수수; nummar++) if (말(함수명[nummar], "main") && 말(함수형[nummar], "([Ljava/lang/String;)V") && (함수권한[nummar] & 9) == 9) 진입 = nummar;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Meattáhus) return 1;
        int Argumeanttat = 할당(3, 사용자.인수개수() - 1);
        for (int nummar = 1; nummar < 사용자.인수개수() && !Meattáhus; nummar++) 힙[Argumeanttat + 1 + nummar] = 호스트문자(사용자.Argumeanttat(nummar));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argumeanttat; 지역형[0] = 2;
        실행(); return Meattáhus ? 1 : 0;
    }
}
