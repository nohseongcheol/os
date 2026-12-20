// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Zbiōr/스택/Referyncyjo/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Zbiōr = new int[16384], Mjano_pliku = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Rozmior_bajty, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Feler;

    static void 실패(String 말) {
        if (!Feler) { Używocz.쓰기("JVM error: "); Używocz.쓰기(말); Używocz.문자쓰기(10); }
        Feler = true;
    }
    static boolean 범위(int 시작, int dugość) { return 시작 >= 0 && dugość >= 0 && 시작 <= Rozmior_bajty - dugość; }
    static int bajta() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Zbiōr[읽기위치++];
    }
    static int 짧은수() { return bajta() << 8 | bajta(); }
    static int Cołkowito_nůmera() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int dugość) { if (!범위(읽기위치, dugość)) 실패("invalid attribute size"); else 읽기위치 += dugość; }
    static boolean 상검사(int ličba, int 종류) {
        if (ličba <= 0 || ličba >= 상수수 || 상종류[ličba] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int dugość, String 말) {
        if (!범위(시작, dugość) || dugość != 말.length()) return false;
        for (int ličba = 0; ličba < dugość; ličba++) if (Zbiōr[시작 + ličba] != 말.charAt(ličba)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int ličba = 0; ličba < 상나[가]; ličba++) if (Zbiōr[상가[가] + ličba] != Zbiōr[상가[나] + ličba]) return false;
        return true;
    }
    static int 클래스문자(int ličba) { return 상검사(ličba, 7) && 상검사(상가[ličba], 1) ? 상가[ličba] : 0; }
    static int 참조이름(int ličba) { return 상검사(ličba, 12) && 상검사(상가[ličba], 1) ? 상가[ličba] : 0; }
    static int 참조형식(int ličba) { return 상검사(ličba, 12) && 상검사(상나[ličba], 1) ? 상나[ličba] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Werta = bajta();
        if (Werta == 'V' && 빈형) return 0;
        if (Werta == 'I' || Werta == 'B' || Werta == 'C' || Werta == 'S' || Werta == 'Z') return 1;
        if (Werta == '[') { 서술형(끝, false); return 2; }
        if (Werta == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Zbiōr[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funkcyjo) {
        int 이전 = 읽기위치, ličba = 함수형[Funkcyjo];
        if (!상검사(ličba, 1)) return;
        읽기위치 = 상가[ličba]; int 끝 = 읽기위치 + 상나[ličba];
        if (bajta() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Feler && 읽기위치 < 끝 && Zbiōr[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Funkcyjo * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || bajta() != ')') 실패("invalid method descriptor");
        함수반환[Funkcyjo] = 서술형(끝, true); 함수인수수[Funkcyjo] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int ličba = 0; ličba < 개수 && !Feler; ličba++) { 상검사(짧은수(), 1); 건너(Cołkowito_nůmera()); }
    }
    static int 명령길이(int Werta) {
        if (Werta == 16 || Werta == 18 || Werta == 21 || Werta == 25 || Werta == 54 || Werta == 58 || Werta == 188) return 2;
        if (Werta == 17 || Werta == 19 || Werta == 132 || Werta >= 153 && Werta <= 167
            || Werta >= 178 && Werta <= 184 || Werta == 187 || Werta == 189 || Werta == 192 || Werta == 198 || Werta == 199) return 3;
        if (Werta >= 0 && Werta <= 8 || Werta >= 26 && Werta <= 29 || Werta >= 42 && Werta <= 46 || Werta == 50
            || Werta >= 59 && Werta <= 62 || Werta >= 75 && Werta <= 79 || Werta == 83 || Werta == 87 || Werta == 89 || Werta == 95
            || Werta == 96 || Werta == 100 || Werta == 104 || Werta == 108 || Werta == 112 || Werta == 116
            || Werta == 120 || Werta == 122 || Werta == 124 || Werta == 126 || Werta == 128 || Werta == 130
            || Werta >= 145 && Werta <= 147 || Werta == 172 || Werta == 176 || Werta == 177 || Werta == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Cołkowito_nůmera() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int ličba = 1; ličba < 상수수 && !Feler; ličba++) {
            int 종류 = bajta(); 상종류[ličba] = 종류;
            if (종류 == 1) { 상나[ličba] = 짧은수(); 상가[ličba] = 읽기위치; 건너(상나[ličba]); }
            else if (종류 == 3) 상가[ličba] = Cołkowito_nůmera();
            else if (종류 == 7 || 종류 == 8) 상가[ličba] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[ličba] = 짧은수(); 상나[ličba] = 짧은수(); }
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
        for (int ličba = 0; ličba < 함수수 && !Feler; ličba++) {
            함수권한[ličba] = 짧은수(); 함수명[ličba] = 짧은수(); 함수형[ličba] = 짧은수();
            상검사(함수명[ličba], 1); 서술읽기(ličba);
            if ((함수권한[ličba] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[ličba] & 8) == 0 && !말(함수명[ličba], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[ličba], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < ličba; 앞++) if (같은말(함수명[앞], 함수명[ličba]) && 같은말(함수형[앞], 함수형[ličba])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atrybut = 0; Atrybut < 개수 && !Feler; Atrybut++) {
                int miano = 짧은수(), dugość = Cołkowito_nůmera(), 시작 = 읽기위치;
                if (!범위(시작, dugość)) { 실패("truncated method attribute"); break; }
                if (말(miano, "Code")) {
                    if (함수시작[ličba] != 0) 실패("duplicate Code attribute");
                    함수스택[ličba] = 짧은수(); 함수지역[ličba] = 짧은수(); int 코드길이 = Cołkowito_nůmera();
                    if (함수스택[ličba] > 128 || 함수지역[ličba] > 128 || 함수지역[ličba] < 함수인수수[ličba]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[ličba] = 읽기위치; 건너(코드길이); 함수끝[ličba] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + dugość) 실패("Code attribute size mismatch");
                } else 건너(dugość);
            }
            if (함수시작[ličba] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[ličba];
            while (칸 < 함수끝[ličba] && !Feler) {
                int dugość = 명령길이(Zbiōr[칸]);
                if (dugość == 0 || dugość > 함수끝[ličba] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = ličba + 1; 칸 += dugość;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[ličba];
            while (칸 < 함수끝[ličba] && !Feler) {
                int Werta = Zbiōr[칸];
                if (Werta >= 153 && Werta <= 167 || Werta == 198 || Werta == 199) {
                    int 목적 = 칸 + (short)(Zbiōr[칸 + 1] << 8 | Zbiōr[칸 + 2]);
                    if (목적 < 함수시작[ličba] || 목적 >= 함수끝[ličba] || 경계[목적] != ličba + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Werta);
            }
        }
        if (!Feler) 속성건너();
        if (읽기위치 != Rozmior_bajty) 실패("extra class file data");
    }
    static int 할당(int 종류, int dugość) {
        if (dugość < 0 || dugość > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Referyncyjo = 힙끝; 힙끝 += dugość + 2; 힙[Referyncyjo] = 종류; 힙[Referyncyjo + 1] = dugość;
        return Referyncyjo;
    }
    static boolean Ôbiekt(int Referyncyjo, int 종류) {
        if (Referyncyjo < 1 || Referyncyjo >= 힙끝 - 1 || 힙[Referyncyjo] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Referyncyjo = 할당(1, 상나[번호]); if (Feler) return 0;
        int 끝 = 상가[번호] + 상나[번호], ličba = 상가[번호], dugość = 0;
        while (ličba < 끝 && !Feler) {
            int Werta = Zbiōr[ličba++];
            if (Werta == 0) 실패("invalid modified UTF-8");
            else if (Werta >= 192 && Werta <= 223 && ličba < 끝) {
                int 다음 = Zbiōr[ličba++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Werta = (Werta & 31) << 6 | 다음 & 63;
                if (Werta != 0 && Werta < 128) 실패("overlong modified UTF-8");
            } else if (Werta >= 224 && Werta <= 239 && ličba + 1 < 끝) {
                int 가 = Zbiōr[ličba++], 나 = Zbiōr[ličba++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Werta = (Werta & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Werta < 2048) 실패("overlong modified UTF-8");
            } else if (Werta >= 128) 실패("invalid modified UTF-8");
            힙[Referyncyjo + 2 + dugość++] = Werta;
        }
        힙[Referyncyjo + 1] = dugość; 문자열참조[번호] = Referyncyjo; return Referyncyjo;
    }
    static int 호스트문자(String Werta) {
        int Referyncyjo = 할당(1, Werta.length()); if (Feler) return 0;
        for (int ličba = 0; ličba < Werta.length(); ličba++) 힙[Referyncyjo + 2 + ličba] = Werta.charAt(ličba);
        return Referyncyjo;
    }
    static void 글쓰기(int Referyncyjo) {
        if (Referyncyjo == 0) { Używocz.쓰기("null"); return; }
        if (!Ôbiekt(Referyncyjo, 1)) return;
        for (int ličba = 0; ličba < 힙[Referyncyjo + 1]; ličba++) Używocz.문자쓰기(힙[Referyncyjo + 2 + ličba]);
    }
    static int 수문자(int Werta) {
        int Referyncyjo = 할당(1, 11); if (Feler) return 0;
        int dugość = 0;
        if (Werta < 0) 힙[Referyncyjo + 2 + dugość++] = '-'; else Werta = -Werta;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int ličba = -(Werta / 자리);
            if (ličba != 0 || 시작 || 자리 == 1) { 힙[Referyncyjo + 2 + dugość++] = '0' + ličba; 시작 = true; }
            Werta %= 자리; 자리 /= 10;
        }
        힙[Referyncyjo + 1] = dugość; return Referyncyjo;
    }
    static int 정수해독(int Referyncyjo) {
        if (!Ôbiekt(Referyncyjo, 1)) return 0;
        int dugość = 힙[Referyncyjo + 1], ličba = 0, Werta = 0; boolean Ujymne = false;
        if (dugość > 0 && (힙[Referyncyjo + 2] == '-' || 힙[Referyncyjo + 2] == '+')) { Ujymne = 힙[Referyncyjo + 2] == '-'; ličba++; }
        if (ličba == dugość) 실패("NumberFormatException");
        for (; ličba < dugość && !Feler; ličba++) {
            int 숫자 = 힙[Referyncyjo + 2 + ličba] - '0';
            if (숫자 < 0 || 숫자 > 9 || Werta < -214748364 || Werta == -214748364 && 숫자 > (Ujymne ? 8 : 7)) 실패("NumberFormatException");
            Werta = Werta * 10 - 숫자;
        }
        return Ujymne ? Werta : -Werta;
    }
    static void 넣기(int Werta, int 형) {
        if (Feler) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Werta; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Feler) return 0;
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
        int Werta = 빼기(형); 지역값[틀 * 128 + 번호] = Werta; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Położynie = 틀위치[틀];
        if (Położynie < 함수시작[틀함수[틀]] || Położynie >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Zbiōr[Położynie];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Przeniyś(int Położynie) {
        int Funkcyjo = 틀함수[틀];
        if (Położynie < 함수시작[Funkcyjo] || Położynie >= 함수끝[Funkcyjo] || 경계[Położynie] != Funkcyjo + 1) 실패("invalid branch target");
        else 틀위치[틀] = Położynie;
    }
    static void 호출(int Funkcyjo) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int ličba = 0; ličba < 128; ličba++) 지역형[다음 * 128 + ličba] = 0;
        for (int ličba = 함수인수수[Funkcyjo] - 1; ličba >= 0; ličba--) {
            지역값[다음 * 128 + ličba] = 빼기(함수인수형[Funkcyjo * 16 + ličba]); 지역형[다음 * 128 + ličba] = 함수인수형[Funkcyjo * 16 + ličba];
        }
        틀 = 다음; 틀함수[틀] = Funkcyjo; 틀위치[틀] = 함수시작[Funkcyjo]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Werta = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Werta, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int miano, int 형식, int 명령) {
        boolean Wychōd = 말(소유, "java/io/FileOutputStream");
        int 종류 = Wychōd ? 6 : 5;
        if (명령 == 183 && 말(miano, "<init>")) {
            boolean 이어 = false;
            if (Wychōd && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!Ôbiekt(파일이름, 1) || !Ôbiekt(흐름, 종류) || Feler) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int dugość = 힙[파일이름 + 1];
            if (dugość < 1 || dugość > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < dugość; 칸++) {
                int Werta = 힙[파일이름 + 2 + 칸];
                if (Werta < 1 || Werta > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Werta;
            }
            흐름파일이름[dugość] = 0;
            int 서술자 = Używocz.파일서술자열기(흐름파일이름, Wychōd ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int akcyjŏ = -1, Werta = 0;
        if (말(miano, "close") && 말(형식, "()V")) akcyjŏ = 0;
        if (!Wychōd && 말(miano, "read") && 말(형식, "()I")) akcyjŏ = 1;
        if (Wychōd && 말(miano, "write") && 말(형식, "(I)V")) { akcyjŏ = 2; Werta = 빼기(1); }
        if (akcyjŏ < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!Ôbiekt(흐름, 종류) || Feler) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (akcyjŏ == 0) {
            if (서술자 >= 0 && Używocz.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (akcyjŏ == 1) {
            int Wynik = Używocz.파일한바이트읽기(서술자);
            if (Wynik < -1) 실패("IOException: read failed"); else 넣기(Wynik, 1);
        } else if (Używocz.파일한바이트쓰기(서술자, Werta) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), miano = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Feler) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int ličba = 0; ličba < 함수수; ličba++) if (같은말(miano, 함수명[ličba]) && 같은말(형식, 함수형[ličba])) {
                if ((함수권한[ličba] & 8) == 0) 실패("method is not static"); else 호출(ličba);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, miano, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(miano, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(miano, "println") || 말(miano, "print"))) {
            int 형 = 0, Werta = 0;
            if (말(형식, "(I)V")) { 형 = 1; Werta = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Werta = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Werta = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Werta = 빼기(2); }
            else if (!말(형식, "()V") || !말(miano, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Feler) return;
            if (형 == 1) 자바도구.수쓰기(Werta);
            if (형 == 2) Używocz.쓰기(Werta == 0 ? "false" : "true");
            if (형 == 3) Używocz.문자쓰기(Werta & 65535);
            if (형 == 4) 글쓰기(Werta);
            if (말(miano, "println")) Używocz.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(miano, "length") && 말(형식, "()I")) {
                int Referyncyjo = 빼기(2); if (Ôbiekt(Referyncyjo, 1)) 넣기(힙[Referyncyjo + 1], 1); return;
            }
            if (말(miano, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), Referyncyjo = 빼기(2);
                if (Ôbiekt(Referyncyjo, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referyncyjo + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Referyncyjo + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(miano, "<init>") && 말(형식, "()V")) { Ôbiekt(빼기(2), 4); return; }
            if (명령 == 182 && 말(miano, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referyncyjo = 빼기(2); if (Ôbiekt(Referyncyjo, 4)) 넣기(힙[Referyncyjo + 2] == 0 ? 호스트문자("") : 힙[Referyncyjo + 2], 2); return;
            }
            if (명령 == 182 && 말(miano, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Werta = 빼기(1); 글 = 할당(1, 1); if (!Feler) 힙[글 + 2] = Werta & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Referyncyjo = 빼기(2); if (!Ôbiekt(Referyncyjo, 4) || !Ôbiekt(글, 1)) return;
                int 앞 = 힙[Referyncyjo + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Feler) return;
                for (int ličba = 0; ličba < 앞길이; ličba++) 힙[새글 + 2 + ličba] = 힙[앞 + 2 + ličba];
                for (int ličba = 0; ličba < 뒤길이; ličba++) 힙[새글 + 2 + 앞길이 + ličba] = 힙[글 + 2 + ličba];
                힙[Referyncyjo + 2] = 새글; 넣기(Referyncyjo, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Referyncyjo, int 첨자, int 형) {
        if (!Ôbiekt(Referyncyjo, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Referyncyjo + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Referyncyjo + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Feler) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Werta = 명바();
            if (Feler) break;
            if (Werta == 0) continue;
            if (Werta == 1) { 넣기(0, 2); continue; }
            if (Werta >= 2 && Werta <= 8) { 넣기(Werta - 3, 1); continue; }
            if (Werta == 16) { 넣기((byte)명바(), 1); continue; }
            if (Werta == 17) { 넣기((short)명짧(), 1); continue; }
            if (Werta == 18 || Werta == 19) {
                int ličba = Werta == 18 ? 명바() : 명짧();
                if (ličba <= 0 || ličba >= 상수수) 실패("invalid ldc constant");
                else if (상종류[ličba] == 3) 넣기(상가[ličba], 1);
                else if (상종류[ličba] == 8) 넣기(상문자(상가[ličba]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Werta == 21 || Werta == 25) { 지역읽기(명바(), Werta == 21 ? 1 : 2); continue; }
            if (Werta >= 26 && Werta <= 29) { 지역읽기(Werta - 26, 1); continue; }
            if (Werta >= 42 && Werta <= 45) { 지역읽기(Werta - 42, 2); continue; }
            if (Werta == 54 || Werta == 58) { 지역쓰기(명바(), Werta == 54 ? 1 : 2); continue; }
            if (Werta >= 59 && Werta <= 62) { 지역쓰기(Werta - 59, 1); continue; }
            if (Werta >= 75 && Werta <= 78) { 지역쓰기(Werta - 75, 2); continue; }
            if (Werta == 46 || Werta == 50) {
                int 첨자 = 빼기(1), Referyncyjo = 빼기(2), 칸 = 배열칸(Referyncyjo, 첨자, Werta == 46 ? 2 : 3);
                if (!Feler) 넣기(힙[칸], Werta == 46 ? 1 : 2); continue;
            }
            if (Werta == 79 || Werta == 83) {
                int 원소 = 빼기(Werta == 79 ? 1 : 2), 첨자 = 빼기(1), Referyncyjo = 빼기(2), 칸 = 배열칸(Referyncyjo, 첨자, Werta == 79 ? 2 : 3);
                if (Werta == 83 && 원소 != 0) Ôbiekt(원소, 1);
                if (!Feler) 힙[칸] = 원소; continue;
            }
            if (Werta == 87) { 빼기(0); continue; }
            if (Werta == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Werta == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Werta == 96 || Werta == 100 || Werta == 104 || Werta == 108 || Werta == 112 || Werta == 120
                || Werta == 122 || Werta == 124 || Werta == 126 || Werta == 128 || Werta == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), Wynik = 0;
                if ((Werta == 108 || Werta == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Werta == 96) Wynik = 가 + 나;
                if (Werta == 100) Wynik = 가 - 나;
                if (Werta == 104) Wynik = 가 * 나;
                if (Werta == 108) Wynik = 가 / 나;
                if (Werta == 112) Wynik = 가 % 나;
                if (Werta == 120) Wynik = 가 << 나;
                if (Werta == 122) Wynik = 가 >> 나;
                if (Werta == 124) Wynik = 가 >>> 나;
                if (Werta == 126) Wynik = 가 & 나;
                if (Werta == 128) Wynik = 가 | 나;
                if (Werta == 130) Wynik = 가 ^ 나;
                넣기(Wynik, 1); continue;
            }
            if (Werta == 116) { 넣기(-빼기(1), 1); continue; }
            if (Werta == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Werta >= 145 && Werta <= 147) {
                int ličba = 빼기(1); 넣기(Werta == 145 ? (byte)ličba : Werta == 146 ? (char)ličba : (short)ličba, 1); continue;
            }
            if (Werta >= 153 && Werta <= 167 || Werta == 198 || Werta == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Werta == 167;
                if (Werta >= 153 && Werta <= 158) {
                    int ličba = 빼기(1); 갈까 = Werta == 153 ? ličba == 0 : Werta == 154 ? ličba != 0 : Werta == 155 ? ličba < 0 : Werta == 156 ? ličba >= 0 : Werta == 157 ? ličba > 0 : ličba <= 0;
                } else if (Werta >= 159 && Werta <= 166) {
                    int 나 = 빼기(Werta >= 165 ? 2 : 1), 가 = 빼기(Werta >= 165 ? 2 : 1);
                    갈까 = Werta == 159 || Werta == 165 ? 가 == 나 : Werta == 160 || Werta == 166 ? 가 != 나 : Werta == 161 ? 가 < 나 : Werta == 162 ? 가 >= 나 : Werta == 163 ? 가 > 나 : 가 <= 나;
                } else if (Werta == 198 || Werta == 199) { int ličba = 빼기(2); 갈까 = Werta == 198 ? ličba == 0 : ličba != 0; }
                if (갈까) Przeniyś(목적); continue;
            }
            if (Werta == 172 || Werta == 176 || Werta == 177) { 반환(Werta == 172 ? 1 : Werta == 176 ? 2 : 0); continue; }
            if (Werta == 178) {
                int ličba = 명짧(); if (!상검사(ličba, 9)) continue;
                if (!말(클래스문자(상가[ličba]), "java/lang/System") || !말(참조이름(상나[ličba]), "out")
                    || !말(참조형식(상나[ličba]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Werta == 182 || Werta == 183 || Werta == 184) { 함수호출(명짧(), Werta); continue; }
            if (Werta == 187) {
                int miano = 클래스문자(명짧());
                if (말(miano, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(miano, "java/io/FileInputStream") || 말(miano, "java/io/FileOutputStream")) {
                    int Referyncyjo = 할당(말(miano, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Feler) { 힙[Referyncyjo + 2] = -1; 넣기(Referyncyjo, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Werta == 188 || Werta == 189) {
                if (Werta == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int dugość = 빼기(1); 넣기(할당(Werta == 188 ? 2 : 3, dugość), 2); continue;
            }
            if (Werta == 190) {
                int Referyncyjo = 빼기(2);
                if (Referyncyjo < 1 || Referyncyjo >= 힙끝 - 1 || (힙[Referyncyjo] != 2 && 힙[Referyncyjo] != 3)) 실패("null or invalid array");
                else 넣기(힙[Referyncyjo + 1], 1); continue;
            }
            if (Werta == 192) {
                int miano = 클래스문자(명짧()), Referyncyjo = 빼기(2);
                if (!말(miano, "java/lang/String")) 실패("unsupported checkcast");
                else if (Referyncyjo != 0) Ôbiekt(Referyncyjo, 1);
                넣기(Referyncyjo, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (Używocz.인수개수() == 1 && 자바도구.같음(Używocz.인수(0), "-version")) {
            Używocz.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Używocz.인수개수() < 1) { Używocz.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int dugość = 자바도구.miano(Mjano_pliku, Używocz.인수(0));
        if (dugość < 1 || dugość > 57) { Używocz.쓰기("java: invalid class name\n"); return 2; }
        Mjano_pliku[dugość] = '.'; Mjano_pliku[dugość + 1] = 'c'; Mjano_pliku[dugość + 2] = 'l'; Mjano_pliku[dugość + 3] = 'a'; Mjano_pliku[dugość + 4] = 's'; Mjano_pliku[dugość + 5] = 's';
        Rozmior_bajty = Używocz.파일읽기(Mjano_pliku, Zbiōr);
        if (Rozmior_bajty < 0) { Używocz.쓰기("java: cannot read class: "); 자바도구.수쓰기(Rozmior_bajty); Używocz.문자쓰기(10); return 1; }
        클래스읽기(); if (Feler) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Feler && 힙[문자이름 + 1] != dugość) 실패("class name does not match file");
        for (int ličba = 0; ličba < dugość && !Feler; ličba++) if (힙[문자이름 + 2 + ličba] != Mjano_pliku[ličba]) 실패("class name does not match file");
        int 진입 = -1;
        for (int ličba = 0; ličba < 함수수; ličba++) if (말(함수명[ličba], "main") && 말(함수형[ličba], "([Ljava/lang/String;)V") && (함수권한[ličba] & 9) == 9) 진입 = ličba;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Feler) return 1;
        int 인수 = 할당(3, Używocz.인수개수() - 1);
        for (int ličba = 1; ličba < Używocz.인수개수() && !Feler; ličba++) 힙[인수 + 1 + ličba] = 호스트문자(Używocz.인수(ličba));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Feler ? 1 : 0;
    }
}
