// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. antañiqiq_khipu/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] antañiqiq_khipu = new int[16384], Willañiqip_sutin = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Hatun_kay, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Pantasqa;

    static void 실패(String 말) {
        if (!Pantasqa) { 사용자.쓰기("JVM error: "); 사용자.쓰기(말); 사용자.문자쓰기(10); }
        Pantasqa = true;
    }
    static boolean 범위(int 시작, int karu_kay) { return 시작 >= 0 && karu_kay >= 0 && 시작 <= Hatun_kay - karu_kay; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return antañiqiq_khipu[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int karu_kay) { if (!범위(읽기위치, karu_kay)) 실패("invalid attribute size"); else 읽기위치 += karu_kay; }
    static boolean 상검사(int yupana, int t_aqa) {
        if (yupana <= 0 || yupana >= 상수수 || 상종류[yupana] != t_aqa) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int karu_kay, String 말) {
        if (!범위(시작, karu_kay) || karu_kay != 말.length()) return false;
        for (int yupana = 0; yupana < karu_kay; yupana++) if (antañiqiq_khipu[시작 + yupana] != 말.charAt(yupana)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int yupana = 0; yupana < 상나[가]; yupana++) if (antañiqiq_khipu[상가[가] + yupana] != antañiqiq_khipu[상가[나] + yupana]) return false;
        return true;
    }
    static int 클래스문자(int yupana) { return 상검사(yupana, 7) && 상검사(상가[yupana], 1) ? 상가[yupana] : 0; }
    static int 참조이름(int yupana) { return 상검사(yupana, 12) && 상검사(상가[yupana], 1) ? 상가[yupana] : 0; }
    static int 참조형식(int yupana) { return 상검사(yupana, 12) && 상검사(상나[yupana], 1) ? 상나[yupana] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Chani = 바이트();
        if (Chani == 'V' && 빈형) return 0;
        if (Chani == 'I' || Chani == 'B' || Chani == 'C' || Chani == 'S' || Chani == 'Z') return 1;
        if (Chani == '[') { 서술형(끝, false); return 2; }
        if (Chani == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && antañiqiq_khipu[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, yupana = 함수형[함수];
        if (!상검사(yupana, 1)) return;
        읽기위치 = 상가[yupana]; int 끝 = 읽기위치 + 상나[yupana];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Pantasqa && 읽기위치 < 끝 && antañiqiq_khipu[읽기위치] != ')') {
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
        for (int yupana = 0; yupana < 개수 && !Pantasqa; yupana++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Chani) {
        if (Chani == 16 || Chani == 18 || Chani == 21 || Chani == 25 || Chani == 54 || Chani == 58 || Chani == 188) return 2;
        if (Chani == 17 || Chani == 19 || Chani == 132 || Chani >= 153 && Chani <= 167
            || Chani >= 178 && Chani <= 184 || Chani == 187 || Chani == 189 || Chani == 192 || Chani == 198 || Chani == 199) return 3;
        if (Chani >= 0 && Chani <= 8 || Chani >= 26 && Chani <= 29 || Chani >= 42 && Chani <= 46 || Chani == 50
            || Chani >= 59 && Chani <= 62 || Chani >= 75 && Chani <= 79 || Chani == 83 || Chani == 87 || Chani == 89 || Chani == 95
            || Chani == 96 || Chani == 100 || Chani == 104 || Chani == 108 || Chani == 112 || Chani == 116
            || Chani == 120 || Chani == 122 || Chani == 124 || Chani == 126 || Chani == 128 || Chani == 130
            || Chani >= 145 && Chani <= 147 || Chani == 172 || Chani == 176 || Chani == 177 || Chani == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int yupana = 1; yupana < 상수수 && !Pantasqa; yupana++) {
            int t_aqa = 바이트(); 상종류[yupana] = t_aqa;
            if (t_aqa == 1) { 상나[yupana] = 짧은수(); 상가[yupana] = 읽기위치; 건너(상나[yupana]); }
            else if (t_aqa == 3) 상가[yupana] = 정수();
            else if (t_aqa == 7 || t_aqa == 8) 상가[yupana] = 짧은수();
            else if (t_aqa == 9 || t_aqa == 10 || t_aqa == 12) { 상가[yupana] = 짧은수(); 상나[yupana] = 짧은수(); }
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
        for (int yupana = 0; yupana < 함수수 && !Pantasqa; yupana++) {
            함수권한[yupana] = 짧은수(); 함수명[yupana] = 짧은수(); 함수형[yupana] = 짧은수();
            상검사(함수명[yupana], 1); 서술읽기(yupana);
            if ((함수권한[yupana] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[yupana] & 8) == 0 && !말(함수명[yupana], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[yupana], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < yupana; 앞++) if (같은말(함수명[앞], 함수명[yupana]) && 같은말(함수형[앞], 함수형[yupana])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Pantasqa; 속성++) {
                int Suti = 짧은수(), karu_kay = 정수(), 시작 = 읽기위치;
                if (!범위(시작, karu_kay)) { 실패("truncated method attribute"); break; }
                if (말(Suti, "Code")) {
                    if (함수시작[yupana] != 0) 실패("duplicate Code attribute");
                    함수스택[yupana] = 짧은수(); 함수지역[yupana] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[yupana] > 128 || 함수지역[yupana] > 128 || 함수지역[yupana] < 함수인수수[yupana]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[yupana] = 읽기위치; 건너(코드길이); 함수끝[yupana] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + karu_kay) 실패("Code attribute size mismatch");
                } else 건너(karu_kay);
            }
            if (함수시작[yupana] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[yupana];
            while (칸 < 함수끝[yupana] && !Pantasqa) {
                int karu_kay = 명령길이(antañiqiq_khipu[칸]);
                if (karu_kay == 0 || karu_kay > 함수끝[yupana] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = yupana + 1; 칸 += karu_kay;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[yupana];
            while (칸 < 함수끝[yupana] && !Pantasqa) {
                int Chani = antañiqiq_khipu[칸];
                if (Chani >= 153 && Chani <= 167 || Chani == 198 || Chani == 199) {
                    int 목적 = 칸 + (short)(antañiqiq_khipu[칸 + 1] << 8 | antañiqiq_khipu[칸 + 2]);
                    if (목적 < 함수시작[yupana] || 목적 >= 함수끝[yupana] || 경계[목적] != yupana + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Chani);
            }
        }
        if (!Pantasqa) 속성건너();
        if (읽기위치 != Hatun_kay) 실패("extra class file data");
    }
    static int 할당(int t_aqa, int karu_kay) {
        if (karu_kay < 0 || karu_kay > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += karu_kay + 2; 힙[참조] = t_aqa; 힙[참조 + 1] = karu_kay;
        return 참조;
    }
    static boolean 객체(int 참조, int t_aqa) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != t_aqa) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Pantasqa) return 0;
        int 끝 = 상가[번호] + 상나[번호], yupana = 상가[번호], karu_kay = 0;
        while (yupana < 끝 && !Pantasqa) {
            int Chani = antañiqiq_khipu[yupana++];
            if (Chani == 0) 실패("invalid modified UTF-8");
            else if (Chani >= 192 && Chani <= 223 && yupana < 끝) {
                int 다음 = antañiqiq_khipu[yupana++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Chani = (Chani & 31) << 6 | 다음 & 63;
                if (Chani != 0 && Chani < 128) 실패("overlong modified UTF-8");
            } else if (Chani >= 224 && Chani <= 239 && yupana + 1 < 끝) {
                int 가 = antañiqiq_khipu[yupana++], 나 = antañiqiq_khipu[yupana++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Chani = (Chani & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Chani < 2048) 실패("overlong modified UTF-8");
            } else if (Chani >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + karu_kay++] = Chani;
        }
        힙[참조 + 1] = karu_kay; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Chani) {
        int 참조 = 할당(1, Chani.length()); if (Pantasqa) return 0;
        for (int yupana = 0; yupana < Chani.length(); yupana++) 힙[참조 + 2 + yupana] = Chani.charAt(yupana);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.쓰기("null"); return; }
        if (!객체(참조, 1)) return;
        for (int yupana = 0; yupana < 힙[참조 + 1]; yupana++) 사용자.문자쓰기(힙[참조 + 2 + yupana]);
    }
    static int 수문자(int Chani) {
        int 참조 = 할당(1, 11); if (Pantasqa) return 0;
        int karu_kay = 0;
        if (Chani < 0) 힙[참조 + 2 + karu_kay++] = '-'; else Chani = -Chani;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int yupana = -(Chani / 자리);
            if (yupana != 0 || 시작 || 자리 == 1) { 힙[참조 + 2 + karu_kay++] = '0' + yupana; 시작 = true; }
            Chani %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = karu_kay; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int karu_kay = 힙[참조 + 1], yupana = 0, Chani = 0; boolean 음수 = false;
        if (karu_kay > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; yupana++; }
        if (yupana == karu_kay) 실패("NumberFormatException");
        for (; yupana < karu_kay && !Pantasqa; yupana++) {
            int 숫자 = 힙[참조 + 2 + yupana] - '0';
            if (숫자 < 0 || 숫자 > 9 || Chani < -214748364 || Chani == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Chani = Chani * 10 - 숫자;
        }
        return 음수 ? Chani : -Chani;
    }
    static void 넣기(int Chani, int 형) {
        if (Pantasqa) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Chani; 스택형[칸] = 형;
    }
    static int qhichuna(int 형) {
        if (Pantasqa) return 0;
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
        int Chani = qhichuna(형); 지역값[틀 * 128 + 번호] = Chani; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return antañiqiq_khipu[위치];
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
        for (int yupana = 0; yupana < 128; yupana++) 지역형[다음 * 128 + yupana] = 0;
        for (int yupana = 함수인수수[함수] - 1; yupana >= 0; yupana--) {
            지역값[다음 * 128 + yupana] = qhichuna(함수인수형[함수 * 16 + yupana]); 지역형[다음 * 128 + yupana] = 함수인수형[함수 * 16 + yupana];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Chani = 형 == 0 ? 0 : qhichuna(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Chani, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Suti, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int t_aqa = 출력 ? 6 : 5;
        if (명령 == 183 && 말(Suti, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = qhichuna(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = qhichuna(2), 흐름 = qhichuna(2);
            if (!객체(파일이름, 1) || !객체(흐름, t_aqa) || Pantasqa) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int karu_kay = 힙[파일이름 + 1];
            if (karu_kay < 1 || karu_kay > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < karu_kay; 칸++) {
                int Chani = 힙[파일이름 + 2 + 칸];
                if (Chani < 1 || Chani > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Chani;
            }
            흐름파일이름[karu_kay] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int 동작 = -1, Chani = 0;
        if (말(Suti, "close") && 말(형식, "()V")) 동작 = 0;
        if (!출력 && 말(Suti, "read") && 말(형식, "()I")) 동작 = 1;
        if (출력 && 말(Suti, "write") && 말(형식, "(I)V")) { 동작 = 2; Chani = qhichuna(1); }
        if (동작 < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = qhichuna(2);
        if (!객체(흐름, t_aqa) || Pantasqa) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (동작 == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (동작 == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) 실패("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Chani) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Suti = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Pantasqa) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int yupana = 0; yupana < 함수수; yupana++) if (같은말(Suti, 함수명[yupana]) && 같은말(형식, 함수형[yupana])) {
                if ((함수권한[yupana] & 8) == 0) 실패("method is not static"); else 호출(yupana);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Suti, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Suti, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(qhichuna(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Suti, "println") || 말(Suti, "print"))) {
            int 형 = 0, Chani = 0;
            if (말(형식, "(I)V")) { 형 = 1; Chani = qhichuna(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Chani = qhichuna(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Chani = qhichuna(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Chani = qhichuna(2); }
            else if (!말(형식, "()V") || !말(Suti, "println")) 실패("unsupported print descriptor");
            if (qhichuna(2) != -1) 실패("invalid PrintStream receiver");
            if (Pantasqa) return;
            if (형 == 1) 자바도구.수쓰기(Chani);
            if (형 == 2) 사용자.쓰기(Chani == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Chani & 65535);
            if (형 == 4) 글쓰기(Chani);
            if (말(Suti, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Suti, "length") && 말(형식, "()I")) {
                int 참조 = qhichuna(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Suti, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = qhichuna(1), 참조 = qhichuna(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Suti, "<init>") && 말(형식, "()V")) { 객체(qhichuna(2), 4); return; }
            if (명령 == 182 && 말(Suti, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = qhichuna(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (명령 == 182 && 말(Suti, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(qhichuna(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(qhichuna(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Chani = qhichuna(1); 글 = 할당(1, 1); if (!Pantasqa) 힙[글 + 2] = Chani & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = qhichuna(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = qhichuna(2); if (!객체(참조, 4) || !객체(글, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Pantasqa) return;
                for (int yupana = 0; yupana < 앞길이; yupana++) 힙[새글 + 2 + yupana] = 힙[앞 + 2 + yupana];
                for (int yupana = 0; yupana < 뒤길이; yupana++) 힙[새글 + 2 + 앞길이 + yupana] = 힙[글 + 2 + yupana];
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
        while (틀 >= 0 && !Pantasqa) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Chani = 명바();
            if (Pantasqa) break;
            if (Chani == 0) continue;
            if (Chani == 1) { 넣기(0, 2); continue; }
            if (Chani >= 2 && Chani <= 8) { 넣기(Chani - 3, 1); continue; }
            if (Chani == 16) { 넣기((byte)명바(), 1); continue; }
            if (Chani == 17) { 넣기((short)명짧(), 1); continue; }
            if (Chani == 18 || Chani == 19) {
                int yupana = Chani == 18 ? 명바() : 명짧();
                if (yupana <= 0 || yupana >= 상수수) 실패("invalid ldc constant");
                else if (상종류[yupana] == 3) 넣기(상가[yupana], 1);
                else if (상종류[yupana] == 8) 넣기(상문자(상가[yupana]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Chani == 21 || Chani == 25) { 지역읽기(명바(), Chani == 21 ? 1 : 2); continue; }
            if (Chani >= 26 && Chani <= 29) { 지역읽기(Chani - 26, 1); continue; }
            if (Chani >= 42 && Chani <= 45) { 지역읽기(Chani - 42, 2); continue; }
            if (Chani == 54 || Chani == 58) { 지역쓰기(명바(), Chani == 54 ? 1 : 2); continue; }
            if (Chani >= 59 && Chani <= 62) { 지역쓰기(Chani - 59, 1); continue; }
            if (Chani >= 75 && Chani <= 78) { 지역쓰기(Chani - 75, 2); continue; }
            if (Chani == 46 || Chani == 50) {
                int 첨자 = qhichuna(1), 참조 = qhichuna(2), 칸 = 배열칸(참조, 첨자, Chani == 46 ? 2 : 3);
                if (!Pantasqa) 넣기(힙[칸], Chani == 46 ? 1 : 2); continue;
            }
            if (Chani == 79 || Chani == 83) {
                int 원소 = qhichuna(Chani == 79 ? 1 : 2), 첨자 = qhichuna(1), 참조 = qhichuna(2), 칸 = 배열칸(참조, 첨자, Chani == 79 ? 2 : 3);
                if (Chani == 83 && 원소 != 0) 객체(원소, 1);
                if (!Pantasqa) 힙[칸] = 원소; continue;
            }
            if (Chani == 87) { qhichuna(0); continue; }
            if (Chani == 89) { int 가 = qhichuna(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Chani == 95) { int 가 = qhichuna(0), 가형 = 반환형, 나 = qhichuna(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Chani == 96 || Chani == 100 || Chani == 104 || Chani == 108 || Chani == 112 || Chani == 120
                || Chani == 122 || Chani == 124 || Chani == 126 || Chani == 128 || Chani == 130) {
                int 나 = qhichuna(1), 가 = qhichuna(1), 결과 = 0;
                if ((Chani == 108 || Chani == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Chani == 96) 결과 = 가 + 나;
                if (Chani == 100) 결과 = 가 - 나;
                if (Chani == 104) 결과 = 가 * 나;
                if (Chani == 108) 결과 = 가 / 나;
                if (Chani == 112) 결과 = 가 % 나;
                if (Chani == 120) 결과 = 가 << 나;
                if (Chani == 122) 결과 = 가 >> 나;
                if (Chani == 124) 결과 = 가 >>> 나;
                if (Chani == 126) 결과 = 가 & 나;
                if (Chani == 128) 결과 = 가 | 나;
                if (Chani == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Chani == 116) { 넣기(-qhichuna(1), 1); continue; }
            if (Chani == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(qhichuna(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Chani >= 145 && Chani <= 147) {
                int yupana = qhichuna(1); 넣기(Chani == 145 ? (byte)yupana : Chani == 146 ? (char)yupana : (short)yupana, 1); continue;
            }
            if (Chani >= 153 && Chani <= 167 || Chani == 198 || Chani == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Chani == 167;
                if (Chani >= 153 && Chani <= 158) {
                    int yupana = qhichuna(1); 갈까 = Chani == 153 ? yupana == 0 : Chani == 154 ? yupana != 0 : Chani == 155 ? yupana < 0 : Chani == 156 ? yupana >= 0 : Chani == 157 ? yupana > 0 : yupana <= 0;
                } else if (Chani >= 159 && Chani <= 166) {
                    int 나 = qhichuna(Chani >= 165 ? 2 : 1), 가 = qhichuna(Chani >= 165 ? 2 : 1);
                    갈까 = Chani == 159 || Chani == 165 ? 가 == 나 : Chani == 160 || Chani == 166 ? 가 != 나 : Chani == 161 ? 가 < 나 : Chani == 162 ? 가 >= 나 : Chani == 163 ? 가 > 나 : 가 <= 나;
                } else if (Chani == 198 || Chani == 199) { int yupana = qhichuna(2); 갈까 = Chani == 198 ? yupana == 0 : yupana != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Chani == 172 || Chani == 176 || Chani == 177) { 반환(Chani == 172 ? 1 : Chani == 176 ? 2 : 0); continue; }
            if (Chani == 178) {
                int yupana = 명짧(); if (!상검사(yupana, 9)) continue;
                if (!말(클래스문자(상가[yupana]), "java/lang/System") || !말(참조이름(상나[yupana]), "out")
                    || !말(참조형식(상나[yupana]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Chani == 182 || Chani == 183 || Chani == 184) { 함수호출(명짧(), Chani); continue; }
            if (Chani == 187) {
                int Suti = 클래스문자(명짧());
                if (말(Suti, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Suti, "java/io/FileInputStream") || 말(Suti, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Suti, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Pantasqa) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Chani == 188 || Chani == 189) {
                if (Chani == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int karu_kay = qhichuna(1); 넣기(할당(Chani == 188 ? 2 : 3, karu_kay), 2); continue;
            }
            if (Chani == 190) {
                int 참조 = qhichuna(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Chani == 192) {
                int Suti = 클래스문자(명짧()), 참조 = qhichuna(2);
                if (!말(Suti, "java/lang/String")) 실패("unsupported checkcast");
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
        int karu_kay = 자바도구.Suti(Willañiqip_sutin, 사용자.인수(0));
        if (karu_kay < 1 || karu_kay > 57) { 사용자.쓰기("java: invalid class name\n"); return 2; }
        Willañiqip_sutin[karu_kay] = '.'; Willañiqip_sutin[karu_kay + 1] = 'c'; Willañiqip_sutin[karu_kay + 2] = 'l'; Willañiqip_sutin[karu_kay + 3] = 'a'; Willañiqip_sutin[karu_kay + 4] = 's'; Willañiqip_sutin[karu_kay + 5] = 's';
        Hatun_kay = 사용자.파일읽기(Willañiqip_sutin, antañiqiq_khipu);
        if (Hatun_kay < 0) { 사용자.쓰기("java: cannot read class: "); 자바도구.수쓰기(Hatun_kay); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Pantasqa) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Pantasqa && 힙[문자이름 + 1] != karu_kay) 실패("class name does not match file");
        for (int yupana = 0; yupana < karu_kay && !Pantasqa; yupana++) if (힙[문자이름 + 2 + yupana] != Willañiqip_sutin[yupana]) 실패("class name does not match file");
        int 진입 = -1;
        for (int yupana = 0; yupana < 함수수; yupana++) if (말(함수명[yupana], "main") && 말(함수형[yupana], "([Ljava/lang/String;)V") && (함수권한[yupana] & 9) == 9) 진입 = yupana;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Pantasqa) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int yupana = 1; yupana < 사용자.인수개수() && !Pantasqa; yupana++) 힙[인수 + 1 + yupana] = 호스트문자(사용자.인수(yupana));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Pantasqa ? 1 : 0;
    }
}
