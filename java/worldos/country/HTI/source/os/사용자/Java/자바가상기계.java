// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fichye/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fichye = new int[16384], 파일명 = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Gwosè, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Erè;

    static void 실패(String 말) {
        if (!Erè) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Erè = true;
    }
    static boolean 범위(int 시작, int longè) { return 시작 >= 0 && longè >= 0 && 시작 <= Gwosè - longè; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fichye[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longè) { if (!범위(읽기위치, longè)) 실패("invalid attribute size"); else 읽기위치 += longè; }
    static boolean 상검사(int nimewo, int 종류) {
        if (nimewo <= 0 || nimewo >= 상수수 || 상종류[nimewo] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int longè, String 말) {
        if (!범위(시작, longè) || longè != 말.length()) return false;
        for (int nimewo = 0; nimewo < longè; nimewo++) if (Fichye[시작 + nimewo] != 말.charAt(nimewo)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nimewo = 0; nimewo < 상나[가]; nimewo++) if (Fichye[상가[가] + nimewo] != Fichye[상가[나] + nimewo]) return false;
        return true;
    }
    static int 클래스문자(int nimewo) { return 상검사(nimewo, 7) && 상검사(상가[nimewo], 1) ? 상가[nimewo] : 0; }
    static int 참조이름(int nimewo) { return 상검사(nimewo, 12) && 상검사(상가[nimewo], 1) ? 상가[nimewo] : 0; }
    static int 참조형식(int nimewo) { return 상검사(nimewo, 12) && 상검사(상나[nimewo], 1) ? 상나[nimewo] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valè = 바이트();
        if (Valè == 'V' && 빈형) return 0;
        if (Valè == 'I' || Valè == 'B' || Valè == 'C' || Valè == 'S' || Valè == 'Z') return 1;
        if (Valè == '[') { 서술형(끝, false); return 2; }
        if (Valè == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Fichye[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, nimewo = 함수형[함수];
        if (!상검사(nimewo, 1)) return;
        읽기위치 = 상가[nimewo]; int 끝 = 읽기위치 + 상나[nimewo];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Erè && 읽기위치 < 끝 && Fichye[읽기위치] != ')') {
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
        for (int nimewo = 0; nimewo < 개수 && !Erè; nimewo++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Valè) {
        if (Valè == 16 || Valè == 18 || Valè == 21 || Valè == 25 || Valè == 54 || Valè == 58 || Valè == 188) return 2;
        if (Valè == 17 || Valè == 19 || Valè == 132 || Valè >= 153 && Valè <= 167
            || Valè >= 178 && Valè <= 184 || Valè == 187 || Valè == 189 || Valè == 192 || Valè == 198 || Valè == 199) return 3;
        if (Valè >= 0 && Valè <= 8 || Valè >= 26 && Valè <= 29 || Valè >= 42 && Valè <= 46 || Valè == 50
            || Valè >= 59 && Valè <= 62 || Valè >= 75 && Valè <= 79 || Valè == 83 || Valè == 87 || Valè == 89 || Valè == 95
            || Valè == 96 || Valè == 100 || Valè == 104 || Valè == 108 || Valè == 112 || Valè == 116
            || Valè == 120 || Valè == 122 || Valè == 124 || Valè == 126 || Valè == 128 || Valè == 130
            || Valè >= 145 && Valè <= 147 || Valè == 172 || Valè == 176 || Valè == 177 || Valè == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nimewo = 1; nimewo < 상수수 && !Erè; nimewo++) {
            int 종류 = 바이트(); 상종류[nimewo] = 종류;
            if (종류 == 1) { 상나[nimewo] = 짧은수(); 상가[nimewo] = 읽기위치; 건너(상나[nimewo]); }
            else if (종류 == 3) 상가[nimewo] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[nimewo] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nimewo] = 짧은수(); 상나[nimewo] = 짧은수(); }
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
        for (int nimewo = 0; nimewo < 함수수 && !Erè; nimewo++) {
            함수권한[nimewo] = 짧은수(); 함수명[nimewo] = 짧은수(); 함수형[nimewo] = 짧은수();
            상검사(함수명[nimewo], 1); 서술읽기(nimewo);
            if ((함수권한[nimewo] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nimewo] & 8) == 0 && !말(함수명[nimewo], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nimewo], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nimewo; 앞++) if (같은말(함수명[앞], 함수명[nimewo]) && 같은말(함수형[앞], 함수형[nimewo])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Erè; 속성++) {
                int Non = 짧은수(), longè = 정수(), 시작 = 읽기위치;
                if (!범위(시작, longè)) { 실패("truncated method attribute"); break; }
                if (말(Non, "Code")) {
                    if (함수시작[nimewo] != 0) 실패("duplicate Code attribute");
                    함수스택[nimewo] = 짧은수(); 함수지역[nimewo] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[nimewo] > 128 || 함수지역[nimewo] > 128 || 함수지역[nimewo] < 함수인수수[nimewo]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nimewo] = 읽기위치; 건너(코드길이); 함수끝[nimewo] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + longè) 실패("Code attribute size mismatch");
                } else 건너(longè);
            }
            if (함수시작[nimewo] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nimewo];
            while (칸 < 함수끝[nimewo] && !Erè) {
                int longè = 명령길이(Fichye[칸]);
                if (longè == 0 || longè > 함수끝[nimewo] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nimewo + 1; 칸 += longè;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nimewo];
            while (칸 < 함수끝[nimewo] && !Erè) {
                int Valè = Fichye[칸];
                if (Valè >= 153 && Valè <= 167 || Valè == 198 || Valè == 199) {
                    int 목적 = 칸 + (short)(Fichye[칸 + 1] << 8 | Fichye[칸 + 2]);
                    if (목적 < 함수시작[nimewo] || 목적 >= 함수끝[nimewo] || 경계[목적] != nimewo + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valè);
            }
        }
        if (!Erè) 속성건너();
        if (읽기위치 != Gwosè) 실패("extra class file data");
    }
    static int 할당(int 종류, int longè) {
        if (longè < 0 || longè > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += longè + 2; 힙[참조] = 종류; 힙[참조 + 1] = longè;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Erè) return 0;
        int 끝 = 상가[번호] + 상나[번호], nimewo = 상가[번호], longè = 0;
        while (nimewo < 끝 && !Erè) {
            int Valè = Fichye[nimewo++];
            if (Valè == 0) 실패("invalid modified UTF-8");
            else if (Valè >= 192 && Valè <= 223 && nimewo < 끝) {
                int Pwochen = Fichye[nimewo++];
                if ((Pwochen & 192) != 128) 실패("invalid modified UTF-8");
                Valè = (Valè & 31) << 6 | Pwochen & 63;
                if (Valè != 0 && Valè < 128) 실패("overlong modified UTF-8");
            } else if (Valè >= 224 && Valè <= 239 && nimewo + 1 < 끝) {
                int 가 = Fichye[nimewo++], 나 = Fichye[nimewo++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valè = (Valè & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valè < 2048) 실패("overlong modified UTF-8");
            } else if (Valè >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + longè++] = Valè;
        }
        힙[참조 + 1] = longè; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valè) {
        int 참조 = 할당(1, Valè.length()); if (Erè) return 0;
        for (int nimewo = 0; nimewo < Valè.length(); nimewo++) 힙[참조 + 2 + nimewo] = Valè.charAt(nimewo);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int nimewo = 0; nimewo < 힙[참조 + 1]; nimewo++) 사용자.문자쓰기(힙[참조 + 2 + nimewo]);
    }
    static int 수문자(int Valè) {
        int 참조 = 할당(1, 11); if (Erè) return 0;
        int longè = 0;
        if (Valè < 0) 힙[참조 + 2 + longè++] = '-'; else Valè = -Valè;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int nimewo = -(Valè / 자리);
            if (nimewo != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + longè++] = '0' + nimewo; 시작 = true; }
            Valè %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = longè; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int longè = 힙[참조 + 1], nimewo = 0, Valè = 0; boolean 음수 = false;
        if (longè > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; nimewo++; }
        if (nimewo == longè) 실패("NumberFormatException");
        for (; nimewo < longè && !Erè; nimewo++) {
            int 숫자 = 힙[참조 + 2 + nimewo] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valè < -214748364 || Valè == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Valè = Valè * 10 - 숫자;
        }
        return 음수 ? Valè : -Valè;
    }
    static void 넣기(int Valè, int 형) {
        if (Erè) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valè; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Erè) return 0;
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
        int Valè = 빼기(형); 지역값[틀 * 128 + 번호] = Valè; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int andwa = 틀위치[틀];
        if (andwa < 함수시작[틀함수[틀]] || andwa >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fichye[andwa];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int andwa) {
        int 함수 = 틀함수[틀];
        if (andwa < 함수시작[함수] || andwa >= 함수끝[함수] || 경계[andwa] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = andwa;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int Pwochen = 틀 + 1;
        for (int nimewo = 0; nimewo < 128; nimewo++) 지역형[Pwochen * 128 + nimewo] = 0;
        for (int nimewo = 함수인수수[함수] - 1; nimewo >= 0; nimewo--) {
            지역값[Pwochen * 128 + nimewo] = 빼기(함수인수형[함수 * 16 + nimewo]); 지역형[Pwochen * 128 + nimewo] = 함수인수형[함수 * 16 + nimewo];
        }
        틀 = Pwochen; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valè = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valè, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Non, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Non, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Erè) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int longè = 힙[파일이름 + 1];
            if (longè < 1 || longè > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longè; 칸++) {
                int Valè = 힙[파일이름 + 2 + 칸];
                if (Valè < 1 || Valè > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valè;
            }
            흐름파일이름[longè] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int 동작 = -1, Valè = 0;
        if (말(Non, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(Non, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(Non, "write") && 말(형식, "(I)V")) { 동작 = 2; Valè = 빼기(1); }
        if (동작 < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Erè) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (동작 == 1) {
            int rezilta = 사용자.파일한바이트읽기(서술자);
            if (rezilta < -1) 실패("IOException: read failed"); else 넣기(rezilta, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valè) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Non = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Erè) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int nimewo = 0; nimewo < 함수수; nimewo++) if (같은말(Non, 함수명[nimewo]) && 같은말(형식, 함수형[nimewo])) {
                if ((함수권한[nimewo] & 8) == 0) 실패("method is not static"); else 호출(nimewo);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Non, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Non, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Non, "println") || 말(Non, "print"))) {
            int 형 = 0, Valè = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valè = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valè = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valè = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valè = 빼기(2); }
            else if (!말(형식, "()V") || !말(Non, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Erè) return;
            if (형 == 1) 자바도구.수쓰기(Valè);
            if (형 == 2) 사용자.쓰기(Valè == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valè & 65535);
            if (형 == 4) 글쓰기(Valè);
            if (말(Non, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Non, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Non, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Non, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (명령 == 182 && 말(Non, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Non, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valè = 빼기(1); 글 = 할당(1, 1); if (!Erè) 힙[글 + 2] = Valè & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Erè) return;
                for (int nimewo = 0; nimewo < 앞길이; nimewo++) 힙[새글 + 2 + nimewo] = 힙[앞 + 2 + nimewo];
                for (int nimewo = 0; nimewo < 뒤길이; nimewo++) 힙[새글 + 2 + 앞길이 + nimewo] = 힙[글 + 2 + nimewo];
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
        while (틀 >= 0 && !Erè) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Valè = 명바();
            if (Erè) break;
            if (Valè == 0) continue;
            if (Valè == 1) { 넣기(0, 2); continue; }
            if (Valè >= 2 && Valè <= 8) { 넣기(Valè - 3, 1); continue; }
            if (Valè == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valè == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valè == 18 || Valè == 19) {
                int nimewo = Valè == 18 ? 명바() : 명짧();
                if (nimewo <= 0 || nimewo >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nimewo] == 3) 넣기(상가[nimewo], 1);
                else if (상종류[nimewo] == 8) 넣기(상문자(상가[nimewo]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Valè == 21 || Valè == 25) { 지역읽기(명바(), Valè == 21 ? 1 : 2); continue; }
            if (Valè >= 26 && Valè <= 29) { 지역읽기(Valè - 26, 1); continue; }
            if (Valè >= 42 && Valè <= 45) { 지역읽기(Valè - 42, 2); continue; }
            if (Valè == 54 || Valè == 58) { 지역쓰기(명바(), Valè == 54 ? 1 : 2); continue; }
            if (Valè >= 59 && Valè <= 62) { 지역쓰기(Valè - 59, 1); continue; }
            if (Valè >= 75 && Valè <= 78) { 지역쓰기(Valè - 75, 2); continue; }
            if (Valè == 46 || Valè == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valè == 46 ? 2 : 3);
                if (!Erè) 넣기(힙[칸], Valè == 46 ? 1 : 2); continue;
            }
            if (Valè == 79 || Valè == 83) {
                int 원소 = 빼기(Valè == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valè == 79 ? 2 : 3);
                if (Valè == 83 && 원소 != 0) 객체(원소, 1);
                if (!Erè) 힙[칸] = 원소; continue;
            }
            if (Valè == 87) { 빼기(0); continue; }
            if (Valè == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valè == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valè == 96 || Valè == 100 || Valè == 104 || Valè == 108 || Valè == 112 || Valè == 120
                || Valè == 122 || Valè == 124 || Valè == 126 || Valè == 128 || Valè == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), rezilta = 0;
                if ((Valè == 108 || Valè == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valè == 96) rezilta = 가 + 나;
                if (Valè == 100) rezilta = 가 - 나;
                if (Valè == 104) rezilta = 가 * 나;
                if (Valè == 108) rezilta = 가 / 나;
                if (Valè == 112) rezilta = 가 % 나;
                if (Valè == 120) rezilta = 가 << 나;
                if (Valè == 122) rezilta = 가 >> 나;
                if (Valè == 124) rezilta = 가 >>> 나;
                if (Valè == 126) rezilta = 가 & 나;
                if (Valè == 128) rezilta = 가 | 나;
                if (Valè == 130) rezilta = 가 ^ 나;
                넣기(rezilta, 1); continue;
            }
            if (Valè == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valè == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valè >= 145 && Valè <= 147) {
                int nimewo = 빼기(1); 넣기(Valè == 145 ? (byte)nimewo : Valè == 146 ? (char)nimewo : (short)nimewo, 1); continue;
            }
            if (Valè >= 153 && Valè <= 167 || Valè == 198 || Valè == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Valè == 167;
                if (Valè >= 153 && Valè <= 158) {
                    int nimewo = 빼기(1); 갈까 = Valè == 153 ? nimewo == 0 : Valè == 154 ? nimewo != 0 : Valè == 155 ? nimewo < 0 : Valè == 156 ? nimewo >= 0 : Valè == 157 ? nimewo > 0 : nimewo <= 0;
                } else if (Valè >= 159 && Valè <= 166) {
                    int 나 = 빼기(Valè >= 165 ? 2 : 1), 가 = 빼기(Valè >= 165 ? 2 : 1);
                    갈까 = Valè == 159 || Valè == 165 ? 가 == 나 : Valè == 160 || Valè == 166 ? 가 != 나 : Valè == 161 ? 가 < 나 : Valè == 162 ? 가 >= 나 : Valè == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valè == 198 || Valè == 199) { int nimewo = 빼기(2); 갈까 = Valè == 198 ? nimewo == 0 : nimewo != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valè == 172 || Valè == 176 || Valè == 177) { 반환(Valè == 172 ? 1 : Valè == 176 ? 2 : 0); continue; }
            if (Valè == 178) {
                int nimewo = 명짧(); if (!상검사(nimewo, 9)) continue;
                if (!말(클래스문자(상가[nimewo]), "java/lang/System") || !말(참조이름(상나[nimewo]), "out")
                    || !말(참조형식(상나[nimewo]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valè == 182 || Valè == 183 || Valè == 184) { 함수호출(명짧(), Valè); continue; }
            if (Valè == 187) {
                int Non = 클래스문자(명짧());
                if (말(Non, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Non, "java/io/FileInputStream") || 말(Non, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Non, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Erè) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valè == 188 || Valè == 189) {
                if (Valè == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int longè = 빼기(1); 넣기(할당(Valè == 188 ? 2 : 3, longè), 2); continue;
            }
            if (Valè == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valè == 192) {
                int Non = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Non, "java/lang/String")) 실패("unsupported checkcast");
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
        int longè = 자바도구.Non(파일명, 사용자.인수(0));
        if (longè < 1 || longè > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        파일명[longè] = '.'; 파일명[longè + 1] = 'c'; 파일명[longè + 2] = 'l'; 파일명[longè + 3] = 'a'; 파일명[longè + 4] = 's'; 파일명[longè + 5] = 's';
        Gwosè = 사용자.파일읽기(파일명, Fichye);
        if (Gwosè < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Gwosè); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Erè) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Erè && 힙[문자이름 + 1] != longè) 실패("class name does not match file");
        for (int nimewo = 0; nimewo < longè && !Erè; nimewo++) if (힙[문자이름 + 2 + nimewo] != 파일명[nimewo]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nimewo = 0; nimewo < 함수수; nimewo++) if (말(함수명[nimewo], "main") && 말(함수형[nimewo], "([Ljava/lang/String;)V") && (함수권한[nimewo] & 9) == 9) 진입 = nimewo;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Erè) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int nimewo = 1; nimewo < 사용자.인수개수() && !Erè; nimewo++) 힙[인수 + 1 + nimewo] = 호스트문자(사용자.인수(nimewo));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Erè ? 1 : 0;
    }
}
