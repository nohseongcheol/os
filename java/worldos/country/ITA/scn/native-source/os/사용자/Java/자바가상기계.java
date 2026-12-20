// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. 파일/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] 파일 = new int[16384], Nomu_dû_file = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Grannizza, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Erruri;

    static void 실패(String 말) {
        if (!Erruri) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Erruri = true;
    }
    static boolean 범위(int 시작, int lunghizza) { return 시작 >= 0 && lunghizza >= 0 && 시작 <= Grannizza - lunghizza; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return 파일[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int nùmmuru_rilativu() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int lunghizza) { if (!범위(읽기위치, lunghizza)) 실패("invalid attribute size"); else 읽기위치 += lunghizza; }
    static boolean 상검사(int nummuru, int 종류) {
        if (nummuru <= 0 || nummuru >= 상수수 || 상종류[nummuru] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int lunghizza, String 말) {
        if (!범위(시작, lunghizza) || lunghizza != 말.length()) return false;
        for (int nummuru = 0; nummuru < lunghizza; nummuru++) if (파일[시작 + nummuru] != 말.charAt(nummuru)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nummuru = 0; nummuru < 상나[가]; nummuru++) if (파일[상가[가] + nummuru] != 파일[상가[나] + nummuru]) return false;
        return true;
    }
    static int 클래스문자(int nummuru) { return 상검사(nummuru, 7) && 상검사(상가[nummuru], 1) ? 상가[nummuru] : 0; }
    static int 참조이름(int nummuru) { return 상검사(nummuru, 12) && 상검사(상가[nummuru], 1) ? 상가[nummuru] : 0; }
    static int 참조형식(int nummuru) { return 상검사(nummuru, 12) && 상검사(상나[nummuru], 1) ? 상나[nummuru] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Cu_valuri = 바이트();
        if (Cu_valuri == 'V' && 빈형) return 0;
        if (Cu_valuri == 'I' || Cu_valuri == 'B' || Cu_valuri == 'C' || Cu_valuri == 'S' || Cu_valuri == 'Z') return 1;
        if (Cu_valuri == '[') { 서술형(끝, false); return 2; }
        if (Cu_valuri == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && 파일[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, nummuru = 함수형[함수];
        if (!상검사(nummuru, 1)) return;
        읽기위치 = 상가[nummuru]; int 끝 = 읽기위치 + 상나[nummuru];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Erruri && 읽기위치 < 끝 && 파일[읽기위치] != ')') {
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
        for (int nummuru = 0; nummuru < 개수 && !Erruri; nummuru++) { 상검사(짧은수(), 1); 건너(nùmmuru_rilativu()); }
    }
    static int 명령길이(int Cu_valuri) {
        if (Cu_valuri == 16 || Cu_valuri == 18 || Cu_valuri == 21 || Cu_valuri == 25 || Cu_valuri == 54 || Cu_valuri == 58 || Cu_valuri == 188) return 2;
        if (Cu_valuri == 17 || Cu_valuri == 19 || Cu_valuri == 132 || Cu_valuri >= 153 && Cu_valuri <= 167
            || Cu_valuri >= 178 && Cu_valuri <= 184 || Cu_valuri == 187 || Cu_valuri == 189 || Cu_valuri == 192 || Cu_valuri == 198 || Cu_valuri == 199) return 3;
        if (Cu_valuri >= 0 && Cu_valuri <= 8 || Cu_valuri >= 26 && Cu_valuri <= 29 || Cu_valuri >= 42 && Cu_valuri <= 46 || Cu_valuri == 50
            || Cu_valuri >= 59 && Cu_valuri <= 62 || Cu_valuri >= 75 && Cu_valuri <= 79 || Cu_valuri == 83 || Cu_valuri == 87 || Cu_valuri == 89 || Cu_valuri == 95
            || Cu_valuri == 96 || Cu_valuri == 100 || Cu_valuri == 104 || Cu_valuri == 108 || Cu_valuri == 112 || Cu_valuri == 116
            || Cu_valuri == 120 || Cu_valuri == 122 || Cu_valuri == 124 || Cu_valuri == 126 || Cu_valuri == 128 || Cu_valuri == 130
            || Cu_valuri >= 145 && Cu_valuri <= 147 || Cu_valuri == 172 || Cu_valuri == 176 || Cu_valuri == 177 || Cu_valuri == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (nùmmuru_rilativu() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nummuru = 1; nummuru < 상수수 && !Erruri; nummuru++) {
            int 종류 = 바이트(); 상종류[nummuru] = 종류;
            if (종류 == 1) { 상나[nummuru] = 짧은수(); 상가[nummuru] = 읽기위치; 건너(상나[nummuru]); }
            else if (종류 == 3) 상가[nummuru] = nùmmuru_rilativu();
            else if (종류 == 7 || 종류 == 8) 상가[nummuru] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nummuru] = 짧은수(); 상나[nummuru] = 짧은수(); }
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
        for (int nummuru = 0; nummuru < 함수수 && !Erruri; nummuru++) {
            함수권한[nummuru] = 짧은수(); 함수명[nummuru] = 짧은수(); 함수형[nummuru] = 짧은수();
            상검사(함수명[nummuru], 1); 서술읽기(nummuru);
            if ((함수권한[nummuru] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nummuru] & 8) == 0 && !말(함수명[nummuru], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nummuru], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nummuru; 앞++) if (같은말(함수명[앞], 함수명[nummuru]) && 같은말(함수형[앞], 함수형[nummuru])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Erruri; 속성++) {
                int Nomu = 짧은수(), lunghizza = nùmmuru_rilativu(), 시작 = 읽기위치;
                if (!범위(시작, lunghizza)) { 실패("truncated method attribute"); break; }
                if (말(Nomu, "Code")) {
                    if (함수시작[nummuru] != 0) 실패("duplicate Code attribute");
                    함수스택[nummuru] = 짧은수(); 함수지역[nummuru] = 짧은수(); int 코드길이 = nùmmuru_rilativu();
                    if (함수스택[nummuru] > 128 || 함수지역[nummuru] > 128 || 함수지역[nummuru] < 함수인수수[nummuru]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nummuru] = 읽기위치; 건너(코드길이); 함수끝[nummuru] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + lunghizza) 실패("Code attribute size mismatch");
                } else 건너(lunghizza);
            }
            if (함수시작[nummuru] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nummuru];
            while (칸 < 함수끝[nummuru] && !Erruri) {
                int lunghizza = 명령길이(파일[칸]);
                if (lunghizza == 0 || lunghizza > 함수끝[nummuru] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nummuru + 1; 칸 += lunghizza;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nummuru];
            while (칸 < 함수끝[nummuru] && !Erruri) {
                int Cu_valuri = 파일[칸];
                if (Cu_valuri >= 153 && Cu_valuri <= 167 || Cu_valuri == 198 || Cu_valuri == 199) {
                    int 목적 = 칸 + (short)(파일[칸 + 1] << 8 | 파일[칸 + 2]);
                    if (목적 < 함수시작[nummuru] || 목적 >= 함수끝[nummuru] || 경계[목적] != nummuru + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Cu_valuri);
            }
        }
        if (!Erruri) 속성건너();
        if (읽기위치 != Grannizza) 실패("extra class file data");
    }
    static int 할당(int 종류, int lunghizza) {
        if (lunghizza < 0 || lunghizza > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += lunghizza + 2; 힙[참조] = 종류; 힙[참조 + 1] = lunghizza;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Erruri) return 0;
        int 끝 = 상가[번호] + 상나[번호], nummuru = 상가[번호], lunghizza = 0;
        while (nummuru < 끝 && !Erruri) {
            int Cu_valuri = 파일[nummuru++];
            if (Cu_valuri == 0) 실패("invalid modified UTF-8");
            else if (Cu_valuri >= 192 && Cu_valuri <= 223 && nummuru < 끝) {
                int Avanti = 파일[nummuru++];
                if ((Avanti & 192) != 128) 실패("invalid modified UTF-8");
                Cu_valuri = (Cu_valuri & 31) << 6 | Avanti & 63;
                if (Cu_valuri != 0 && Cu_valuri < 128) 실패("overlong modified UTF-8");
            } else if (Cu_valuri >= 224 && Cu_valuri <= 239 && nummuru + 1 < 끝) {
                int 가 = 파일[nummuru++], 나 = 파일[nummuru++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Cu_valuri = (Cu_valuri & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Cu_valuri < 2048) 실패("overlong modified UTF-8");
            } else if (Cu_valuri >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + lunghizza++] = Cu_valuri;
        }
        힙[참조 + 1] = lunghizza; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Cu_valuri) {
        int 참조 = 할당(1, Cu_valuri.length()); if (Erruri) return 0;
        for (int nummuru = 0; nummuru < Cu_valuri.length(); nummuru++) 힙[참조 + 2 + nummuru] = Cu_valuri.charAt(nummuru);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int nummuru = 0; nummuru < 힙[참조 + 1]; nummuru++) 사용자.문자쓰기(힙[참조 + 2 + nummuru]);
    }
    static int 수문자(int Cu_valuri) {
        int 참조 = 할당(1, 11); if (Erruri) return 0;
        int lunghizza = 0;
        if (Cu_valuri < 0) 힙[참조 + 2 + lunghizza++] = '-'; else Cu_valuri = -Cu_valuri;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int nummuru = -(Cu_valuri / 자리);
            if (nummuru != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + lunghizza++] = '0' + nummuru; 시작 = true; }
            Cu_valuri %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = lunghizza; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int lunghizza = 힙[참조 + 1], nummuru = 0, Cu_valuri = 0; boolean 음수 = false;
        if (lunghizza > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; nummuru++; }
        if (nummuru == lunghizza) 실패("NumberFormatException");
        for (; nummuru < lunghizza && !Erruri; nummuru++) {
            int 숫자 = 힙[참조 + 2 + nummuru] - '0';
            if (숫자 < 0 || 숫자 > 9 || Cu_valuri < -214748364 || Cu_valuri == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Cu_valuri = Cu_valuri * 10 - 숫자;
        }
        return 음수 ? Cu_valuri : -Cu_valuri;
    }
    static void 넣기(int Cu_valuri, int 형) {
        if (Erruri) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Cu_valuri; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Erruri) return 0;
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
        int Cu_valuri = 빼기(형); 지역값[틀 * 128 + 번호] = Cu_valuri; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return 파일[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || 경계[위치] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int Avanti = 틀 + 1;
        for (int nummuru = 0; nummuru < 128; nummuru++) 지역형[Avanti * 128 + nummuru] = 0;
        for (int nummuru = 함수인수수[함수] - 1; nummuru >= 0; nummuru--) {
            지역값[Avanti * 128 + nummuru] = 빼기(함수인수형[함수 * 16 + nummuru]); 지역형[Avanti * 128 + nummuru] = 함수인수형[함수 * 16 + nummuru];
        }
        틀 = Avanti; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Cu_valuri = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Cu_valuri, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nomu, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Nomu, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Erruri) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int lunghizza = 힙[파일이름 + 1];
            if (lunghizza < 1 || lunghizza > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < lunghizza; 칸++) {
                int Cu_valuri = 힙[파일이름 + 2 + 칸];
                if (Cu_valuri < 1 || Cu_valuri > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Cu_valuri;
            }
            흐름파일이름[lunghizza] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int azzioni = -1, Cu_valuri = 0;
        if (말(Nomu, "close") && 말(형식, "()V")) azzioni = 0;
        if (!출력 && 말(Nomu, "read") && 말(형식, "()I")) azzioni = 1;
        if (출력 && 말(Nomu, "write") && 말(형식, "(I)V")) { azzioni = 2; Cu_valuri = 빼기(1); }
        if (azzioni < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Erruri) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (azzioni == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (azzioni == 1) {
            int dicisioni = 사용자.파일한바이트읽기(서술자);
            if (dicisioni < -1) 실패("IOException: read failed"); else 넣기(dicisioni, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Cu_valuri) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nomu = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Erruri) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int nummuru = 0; nummuru < 함수수; nummuru++) if (같은말(Nomu, 함수명[nummuru]) && 같은말(형식, 함수형[nummuru])) {
                if ((함수권한[nummuru] & 8) == 0) 실패("method is not static"); else 호출(nummuru);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nomu, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Nomu, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Nomu, "println") || 말(Nomu, "print"))) {
            int 형 = 0, Cu_valuri = 0;
            if (말(형식, "(I)V")) { 형 = 1; Cu_valuri = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Cu_valuri = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Cu_valuri = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Cu_valuri = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nomu, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Erruri) return;
            if (형 == 1) 자바도구.수쓰기(Cu_valuri);
            if (형 == 2) 사용자.쓰기(Cu_valuri == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Cu_valuri & 65535);
            if (형 == 4) 글쓰기(Cu_valuri);
            if (말(Nomu, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Nomu, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nomu, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Nomu, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(Nomu, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Nomu, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Cu_valuri = 빼기(1); 글 = 할당(1, 1); if (!Erruri) 힙[글 + 2] = Cu_valuri & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Erruri) return;
                for (int nummuru = 0; nummuru < 앞길이; nummuru++) 힙[새글 + 2 + nummuru] = 힙[앞 + 2 + nummuru];
                for (int nummuru = 0; nummuru < 뒤길이; nummuru++) 힙[새글 + 2 + 앞길이 + nummuru] = 힙[글 + 2 + nummuru];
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
        while (틀 >= 0 && !Erruri) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Cu_valuri = 명바();
            if (Erruri) break;
            if (Cu_valuri == 0) continue;
            if (Cu_valuri == 1) { 넣기(0, 2); continue; }
            if (Cu_valuri >= 2 && Cu_valuri <= 8) { 넣기(Cu_valuri - 3, 1); continue; }
            if (Cu_valuri == 16) { 넣기((byte)명바(), 1); continue; }
            if (Cu_valuri == 17) { 넣기((short)명짧(), 1); continue; }
            if (Cu_valuri == 18 || Cu_valuri == 19) {
                int nummuru = Cu_valuri == 18 ? 명바() : 명짧();
                if (nummuru <= 0 || nummuru >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nummuru] == 3) 넣기(상가[nummuru], 1);
                else if (상종류[nummuru] == 8) 넣기(상문자(상가[nummuru]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Cu_valuri == 21 || Cu_valuri == 25) { 지역읽기(명바(), Cu_valuri == 21 ? 1 : 2); continue; }
            if (Cu_valuri >= 26 && Cu_valuri <= 29) { 지역읽기(Cu_valuri - 26, 1); continue; }
            if (Cu_valuri >= 42 && Cu_valuri <= 45) { 지역읽기(Cu_valuri - 42, 2); continue; }
            if (Cu_valuri == 54 || Cu_valuri == 58) { 지역쓰기(명바(), Cu_valuri == 54 ? 1 : 2); continue; }
            if (Cu_valuri >= 59 && Cu_valuri <= 62) { 지역쓰기(Cu_valuri - 59, 1); continue; }
            if (Cu_valuri >= 75 && Cu_valuri <= 78) { 지역쓰기(Cu_valuri - 75, 2); continue; }
            if (Cu_valuri == 46 || Cu_valuri == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Cu_valuri == 46 ? 2 : 3);
                if (!Erruri) 넣기(힙[칸], Cu_valuri == 46 ? 1 : 2); continue;
            }
            if (Cu_valuri == 79 || Cu_valuri == 83) {
                int 원소 = 빼기(Cu_valuri == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Cu_valuri == 79 ? 2 : 3);
                if (Cu_valuri == 83 && 원소 != 0) 객체(원소, 1);
                if (!Erruri) 힙[칸] = 원소; continue;
            }
            if (Cu_valuri == 87) { 빼기(0); continue; }
            if (Cu_valuri == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Cu_valuri == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Cu_valuri == 96 || Cu_valuri == 100 || Cu_valuri == 104 || Cu_valuri == 108 || Cu_valuri == 112 || Cu_valuri == 120
                || Cu_valuri == 122 || Cu_valuri == 124 || Cu_valuri == 126 || Cu_valuri == 128 || Cu_valuri == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), dicisioni = 0;
                if ((Cu_valuri == 108 || Cu_valuri == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Cu_valuri == 96) dicisioni = 가 + 나;
                if (Cu_valuri == 100) dicisioni = 가 - 나;
                if (Cu_valuri == 104) dicisioni = 가 * 나;
                if (Cu_valuri == 108) dicisioni = 가 / 나;
                if (Cu_valuri == 112) dicisioni = 가 % 나;
                if (Cu_valuri == 120) dicisioni = 가 << 나;
                if (Cu_valuri == 122) dicisioni = 가 >> 나;
                if (Cu_valuri == 124) dicisioni = 가 >>> 나;
                if (Cu_valuri == 126) dicisioni = 가 & 나;
                if (Cu_valuri == 128) dicisioni = 가 | 나;
                if (Cu_valuri == 130) dicisioni = 가 ^ 나;
                넣기(dicisioni, 1); continue;
            }
            if (Cu_valuri == 116) { 넣기(-빼기(1), 1); continue; }
            if (Cu_valuri == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Cu_valuri >= 145 && Cu_valuri <= 147) {
                int nummuru = 빼기(1); 넣기(Cu_valuri == 145 ? (byte)nummuru : Cu_valuri == 146 ? (char)nummuru : (short)nummuru, 1); continue;
            }
            if (Cu_valuri >= 153 && Cu_valuri <= 167 || Cu_valuri == 198 || Cu_valuri == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Cu_valuri == 167;
                if (Cu_valuri >= 153 && Cu_valuri <= 158) {
                    int nummuru = 빼기(1); 갈까 = Cu_valuri == 153 ? nummuru == 0 : Cu_valuri == 154 ? nummuru != 0 : Cu_valuri == 155 ? nummuru < 0 : Cu_valuri == 156 ? nummuru >= 0 : Cu_valuri == 157 ? nummuru > 0 : nummuru <= 0;
                } else if (Cu_valuri >= 159 && Cu_valuri <= 166) {
                    int 나 = 빼기(Cu_valuri >= 165 ? 2 : 1), 가 = 빼기(Cu_valuri >= 165 ? 2 : 1);
                    갈까 = Cu_valuri == 159 || Cu_valuri == 165 ? 가 == 나 : Cu_valuri == 160 || Cu_valuri == 166 ? 가 != 나 : Cu_valuri == 161 ? 가 < 나 : Cu_valuri == 162 ? 가 >= 나 : Cu_valuri == 163 ? 가 > 나 : 가 <= 나;
                } else if (Cu_valuri == 198 || Cu_valuri == 199) { int nummuru = 빼기(2); 갈까 = Cu_valuri == 198 ? nummuru == 0 : nummuru != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Cu_valuri == 172 || Cu_valuri == 176 || Cu_valuri == 177) { 반환(Cu_valuri == 172 ? 1 : Cu_valuri == 176 ? 2 : 0); continue; }
            if (Cu_valuri == 178) {
                int nummuru = 명짧(); if (!상검사(nummuru, 9)) continue;
                if (!말(클래스문자(상가[nummuru]), "java/lang/System") || !말(참조이름(상나[nummuru]), "out")
                    || !말(참조형식(상나[nummuru]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Cu_valuri == 182 || Cu_valuri == 183 || Cu_valuri == 184) { 함수호출(명짧(), Cu_valuri); continue; }
            if (Cu_valuri == 187) {
                int Nomu = 클래스문자(명짧());
                if (말(Nomu, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nomu, "java/io/FileInputStream") || 말(Nomu, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nomu, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Erruri) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Cu_valuri == 188 || Cu_valuri == 189) {
                if (Cu_valuri == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int lunghizza = 빼기(1); 넣기(할당(Cu_valuri == 188 ? 2 : 3, lunghizza), 2); continue;
            }
            if (Cu_valuri == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Cu_valuri == 192) {
                int Nomu = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Nomu, "java/lang/String")) 실패("unsupported checkcast");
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
        int lunghizza = 자바도구.Nomu(Nomu_dû_file, 사용자.인수(0));
        if (lunghizza < 1 || lunghizza > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Nomu_dû_file[lunghizza] = '.'; Nomu_dû_file[lunghizza + 1] = 'c'; Nomu_dû_file[lunghizza + 2] = 'l'; Nomu_dû_file[lunghizza + 3] = 'a'; Nomu_dû_file[lunghizza + 4] = 's'; Nomu_dû_file[lunghizza + 5] = 's';
        Grannizza = 사용자.파일읽기(Nomu_dû_file, 파일);
        if (Grannizza < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Grannizza); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Erruri) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Erruri && 힙[문자이름 + 1] != lunghizza) 실패("class name does not match file");
        for (int nummuru = 0; nummuru < lunghizza && !Erruri; nummuru++) if (힙[문자이름 + 2 + nummuru] != Nomu_dû_file[nummuru]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nummuru = 0; nummuru < 함수수; nummuru++) if (말(함수명[nummuru], "main") && 말(함수형[nummuru], "([Ljava/lang/String;)V") && (함수권한[nummuru] & 9) == 9) 진입 = nummuru;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Erruri) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int nummuru = 1; nummuru < 사용자.인수개수() && !Erruri; nummuru++) 힙[인수 + 1 + nummuru] = 호스트문자(사용자.인수(nummuru));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Erruri ? 1 : 0;
    }
}
