// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. File/스택/Refarimento/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] File = new int[16384], Nome_del_file = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Dimension_in_byte, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Erore;

    static void 실패(String 말) {
        if (!Erore) { Utente.쓰기("JVM error: "); Utente.쓰기(말); Utente.문자쓰기(10); }
        Erore = true;
    }
    static boolean 범위(int 시작, int longhesa) { return 시작 >= 0 && longhesa >= 0 && 시작 <= Dimension_in_byte - longhesa; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return File[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int Nùmaro_intiero() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longhesa) { if (!범위(읽기위치, longhesa)) 실패("invalid attribute size"); else 읽기위치 += longhesa; }
    static boolean 상검사(int nùmaro, int 종류) {
        if (nùmaro <= 0 || nùmaro >= 상수수 || 상종류[nùmaro] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int longhesa, String 말) {
        if (!범위(시작, longhesa) || longhesa != 말.length()) return false;
        for (int nùmaro = 0; nùmaro < longhesa; nùmaro++) if (File[시작 + nùmaro] != 말.charAt(nùmaro)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nùmaro = 0; nùmaro < 상나[가]; nùmaro++) if (File[상가[가] + nùmaro] != File[상가[나] + nùmaro]) return false;
        return true;
    }
    static int 클래스문자(int nùmaro) { return 상검사(nùmaro, 7) && 상검사(상가[nùmaro], 1) ? 상가[nùmaro] : 0; }
    static int 참조이름(int nùmaro) { return 상검사(nùmaro, 12) && 상검사(상가[nùmaro], 1) ? 상가[nùmaro] : 0; }
    static int 참조형식(int nùmaro) { return 상검사(nùmaro, 12) && 상검사(상나[nùmaro], 1) ? 상나[nùmaro] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Vałore = 바이트();
        if (Vałore == 'V' && 빈형) return 0;
        if (Vałore == 'I' || Vałore == 'B' || Vałore == 'C' || Vałore == 'S' || Vałore == 'Z') return 1;
        if (Vałore == '[') { 서술형(끝, false); return 2; }
        if (Vałore == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && File[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funsion) {
        int 이전 = 읽기위치, nùmaro = 함수형[Funsion];
        if (!상검사(nùmaro, 1)) return;
        읽기위치 = 상가[nùmaro]; int 끝 = 읽기위치 + 상나[nùmaro];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Erore && 읽기위치 < 끝 && File[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Funsion * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[Funsion] = 서술형(끝, true); 함수인수수[Funsion] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int nùmaro = 0; nùmaro < 개수 && !Erore; nùmaro++) { 상검사(짧은수(), 1); 건너(Nùmaro_intiero()); }
    }
    static int 명령길이(int Vałore) {
        if (Vałore == 16 || Vałore == 18 || Vałore == 21 || Vałore == 25 || Vałore == 54 || Vałore == 58 || Vałore == 188) return 2;
        if (Vałore == 17 || Vałore == 19 || Vałore == 132 || Vałore >= 153 && Vałore <= 167
            || Vałore >= 178 && Vałore <= 184 || Vałore == 187 || Vałore == 189 || Vałore == 192 || Vałore == 198 || Vałore == 199) return 3;
        if (Vałore >= 0 && Vałore <= 8 || Vałore >= 26 && Vałore <= 29 || Vałore >= 42 && Vałore <= 46 || Vałore == 50
            || Vałore >= 59 && Vałore <= 62 || Vałore >= 75 && Vałore <= 79 || Vałore == 83 || Vałore == 87 || Vałore == 89 || Vałore == 95
            || Vałore == 96 || Vałore == 100 || Vałore == 104 || Vałore == 108 || Vałore == 112 || Vałore == 116
            || Vałore == 120 || Vałore == 122 || Vałore == 124 || Vałore == 126 || Vałore == 128 || Vałore == 130
            || Vałore >= 145 && Vałore <= 147 || Vałore == 172 || Vałore == 176 || Vałore == 177 || Vałore == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Nùmaro_intiero() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nùmaro = 1; nùmaro < 상수수 && !Erore; nùmaro++) {
            int 종류 = 바이트(); 상종류[nùmaro] = 종류;
            if (종류 == 1) { 상나[nùmaro] = 짧은수(); 상가[nùmaro] = 읽기위치; 건너(상나[nùmaro]); }
            else if (종류 == 3) 상가[nùmaro] = Nùmaro_intiero();
            else if (종류 == 7 || 종류 == 8) 상가[nùmaro] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nùmaro] = 짧은수(); 상나[nùmaro] = 짧은수(); }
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
        for (int nùmaro = 0; nùmaro < 함수수 && !Erore; nùmaro++) {
            함수권한[nùmaro] = 짧은수(); 함수명[nùmaro] = 짧은수(); 함수형[nùmaro] = 짧은수();
            상검사(함수명[nùmaro], 1); 서술읽기(nùmaro);
            if ((함수권한[nùmaro] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nùmaro] & 8) == 0 && !말(함수명[nùmaro], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nùmaro], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nùmaro; 앞++) if (같은말(함수명[앞], 함수명[nùmaro]) && 같은말(함수형[앞], 함수형[nùmaro])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atributo = 0; Atributo < 개수 && !Erore; Atributo++) {
                int nome = 짧은수(), longhesa = Nùmaro_intiero(), 시작 = 읽기위치;
                if (!범위(시작, longhesa)) { 실패("truncated method attribute"); break; }
                if (말(nome, "Code")) {
                    if (함수시작[nùmaro] != 0) 실패("duplicate Code attribute");
                    함수스택[nùmaro] = 짧은수(); 함수지역[nùmaro] = 짧은수(); int 코드길이 = Nùmaro_intiero();
                    if (함수스택[nùmaro] > 128 || 함수지역[nùmaro] > 128 || 함수지역[nùmaro] < 함수인수수[nùmaro]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nùmaro] = 읽기위치; 건너(코드길이); 함수끝[nùmaro] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + longhesa) 실패("Code attribute size mismatch");
                } else 건너(longhesa);
            }
            if (함수시작[nùmaro] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nùmaro];
            while (칸 < 함수끝[nùmaro] && !Erore) {
                int longhesa = 명령길이(File[칸]);
                if (longhesa == 0 || longhesa > 함수끝[nùmaro] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nùmaro + 1; 칸 += longhesa;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nùmaro];
            while (칸 < 함수끝[nùmaro] && !Erore) {
                int Vałore = File[칸];
                if (Vałore >= 153 && Vałore <= 167 || Vałore == 198 || Vałore == 199) {
                    int 목적 = 칸 + (short)(File[칸 + 1] << 8 | File[칸 + 2]);
                    if (목적 < 함수시작[nùmaro] || 목적 >= 함수끝[nùmaro] || 경계[목적] != nùmaro + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Vałore);
            }
        }
        if (!Erore) 속성건너();
        if (읽기위치 != Dimension_in_byte) 실패("extra class file data");
    }
    static int 할당(int 종류, int longhesa) {
        if (longhesa < 0 || longhesa > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Refarimento = 힙끝; 힙끝 += longhesa + 2; 힙[Refarimento] = 종류; 힙[Refarimento + 1] = longhesa;
        return Refarimento;
    }
    static boolean Ojeto(int Refarimento, int 종류) {
        if (Refarimento < 1 || Refarimento >= 힙끝 - 1 || 힙[Refarimento] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Refarimento = 할당(1, 상나[번호]); if (Erore) return 0;
        int 끝 = 상가[번호] + 상나[번호], nùmaro = 상가[번호], longhesa = 0;
        while (nùmaro < 끝 && !Erore) {
            int Vałore = File[nùmaro++];
            if (Vałore == 0) 실패("invalid modified UTF-8");
            else if (Vałore >= 192 && Vałore <= 223 && nùmaro < 끝) {
                int 다음 = File[nùmaro++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Vałore = (Vałore & 31) << 6 | 다음 & 63;
                if (Vałore != 0 && Vałore < 128) 실패("overlong modified UTF-8");
            } else if (Vałore >= 224 && Vałore <= 239 && nùmaro + 1 < 끝) {
                int 가 = File[nùmaro++], 나 = File[nùmaro++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Vałore = (Vałore & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Vałore < 2048) 실패("overlong modified UTF-8");
            } else if (Vałore >= 128) 실패("invalid modified UTF-8");
            힙[Refarimento + 2 + longhesa++] = Vałore;
        }
        힙[Refarimento + 1] = longhesa; 문자열참조[번호] = Refarimento; return Refarimento;
    }
    static int 호스트문자(String Vałore) {
        int Refarimento = 할당(1, Vałore.length()); if (Erore) return 0;
        for (int nùmaro = 0; nùmaro < Vałore.length(); nùmaro++) 힙[Refarimento + 2 + nùmaro] = Vałore.charAt(nùmaro);
        return Refarimento;
    }
    static void 글쓰기(int Refarimento) {
        if (Refarimento == 0) { Utente.쓰기("null"); return; }
        if (!Ojeto(Refarimento, 1)) return;
        for (int nùmaro = 0; nùmaro < 힙[Refarimento + 1]; nùmaro++) Utente.문자쓰기(힙[Refarimento + 2 + nùmaro]);
    }
    static int 수문자(int Vałore) {
        int Refarimento = 할당(1, 11); if (Erore) return 0;
        int longhesa = 0;
        if (Vałore < 0) 힙[Refarimento + 2 + longhesa++] = '-'; else Vałore = -Vałore;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int nùmaro = -(Vałore / 자리);
            if (nùmaro != 0 || 시작 || 자리 == 1) { 힙[Refarimento + 2 + longhesa++] = '0' + nùmaro; 시작 = true; }
            Vałore %= 자리; 자리 /= 10;
        }
        힙[Refarimento + 1] = longhesa; return Refarimento;
    }
    static int 정수해독(int Refarimento) {
        if (!Ojeto(Refarimento, 1)) return 0;
        int longhesa = 힙[Refarimento + 1], nùmaro = 0, Vałore = 0; boolean Negativo = false;
        if (longhesa > 0 && (힙[Refarimento + 2] == '-' || 힙[Refarimento + 2] == '+')) { Negativo = 힙[Refarimento + 2] == '-'; nùmaro++; }
        if (nùmaro == longhesa) 실패("NumberFormatException");
        for (; nùmaro < longhesa && !Erore; nùmaro++) {
            int 숫자 = 힙[Refarimento + 2 + nùmaro] - '0';
            if (숫자 < 0 || 숫자 > 9 || Vałore < -214748364 || Vałore == -214748364 && 숫자 > (Negativo ? 8 : 7)) 실패("NumberFormatException");
            Vałore = Vałore * 10 - 숫자;
        }
        return Negativo ? Vałore : -Vałore;
    }
    static void 넣기(int Vałore, int 형) {
        if (Erore) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Vałore; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Erore) return 0;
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
        int Vałore = 빼기(형); 지역값[틀 * 128 + 번호] = Vałore; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int posision = 틀위치[틀];
        if (posision < 함수시작[틀함수[틀]] || posision >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return File[posision];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Movi(int posision) {
        int Funsion = 틀함수[틀];
        if (posision < 함수시작[Funsion] || posision >= 함수끝[Funsion] || 경계[posision] != Funsion + 1) 실패("invalid branch target");
        else 틀위치[틀] = posision;
    }
    static void 호출(int Funsion) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int nùmaro = 0; nùmaro < 128; nùmaro++) 지역형[다음 * 128 + nùmaro] = 0;
        for (int nùmaro = 함수인수수[Funsion] - 1; nùmaro >= 0; nùmaro--) {
            지역값[다음 * 128 + nùmaro] = 빼기(함수인수형[Funsion * 16 + nùmaro]); 지역형[다음 * 128 + nùmaro] = 함수인수형[Funsion * 16 + nùmaro];
        }
        틀 = 다음; 틀함수[틀] = Funsion; 틀위치[틀] = 함수시작[Funsion]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Vałore = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Vałore, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int nome, int 형식, int 명령) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int 종류 = 출력 ? 6 : 5;
        if (명령 == 183 && 말(nome, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!Ojeto(파일이름, 1) || !Ojeto(흐름, 종류) || Erore) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int longhesa = 힙[파일이름 + 1];
            if (longhesa < 1 || longhesa > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longhesa; 칸++) {
                int Vałore = 힙[파일이름 + 2 + 칸];
                if (Vałore < 1 || Vałore > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Vałore;
            }
            흐름파일이름[longhesa] = 0;
            int 서술자 = Utente.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int Asion = -1, Vałore = 0;
        if (말(nome, "close") && 말(형식, "()V")) Asion = 0;
        if (!출력 && 말(nome, "read") && 말(형식, "()I")) Asion = 1;
        if (출력 && 말(nome, "write") && 말(형식, "(I)V")) { Asion = 2; Vałore = 빼기(1); }
        if (Asion < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!Ojeto(흐름, 종류) || Erore) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Asion == 0) {
            if (서술자 >= 0 && Utente.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Asion == 1) {
            int rexultà = Utente.파일한바이트읽기(서술자);
            if (rexultà < -1) 실패("IOException: read failed"); else 넣기(rexultà, 1);
        } else if (Utente.파일한바이트쓰기(서술자, Vałore) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), nome = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Erore) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int nùmaro = 0; nùmaro < 함수수; nùmaro++) if (같은말(nome, 함수명[nùmaro]) && 같은말(형식, 함수형[nùmaro])) {
                if ((함수권한[nùmaro] & 8) == 0) 실패("method is not static"); else 호출(nùmaro);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, nome, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(nome, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(nome, "println") || 말(nome, "print"))) {
            int 형 = 0, Vałore = 0;
            if (말(형식, "(I)V")) { 형 = 1; Vałore = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Vałore = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Vałore = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Vałore = 빼기(2); }
            else if (!말(형식, "()V") || !말(nome, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Erore) return;
            if (형 == 1) 자바도구.수쓰기(Vałore);
            if (형 == 2) Utente.쓰기(Vałore == 0 ? "false" : "true");
            if (형 == 3) Utente.문자쓰기(Vałore & 65535);
            if (형 == 4) 글쓰기(Vałore);
            if (말(nome, "println")) Utente.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(nome, "length") && 말(형식, "()I")) {
                int Refarimento = 빼기(2); if (Ojeto(Refarimento, 1)) 넣기(힙[Refarimento + 1], 1); return;
            }
            if (말(nome, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), Refarimento = 빼기(2);
                if (Ojeto(Refarimento, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Refarimento + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Refarimento + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(nome, "<init>") && 말(형식, "()V")) { Ojeto(빼기(2), 4); return; }
            if (명령 == 182 && 말(nome, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Refarimento = 빼기(2); if (Ojeto(Refarimento, 4)) 넣기(힙[Refarimento + 2] == 0 ? 호스트문자("") : 힙[Refarimento + 2], 2); return;
            }
            if (명령 == 182 && 말(nome, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Vałore = 빼기(1); 글 = 할당(1, 1); if (!Erore) 힙[글 + 2] = Vałore & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = 빼기(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Refarimento = 빼기(2); if (!Ojeto(Refarimento, 4) || !Ojeto(글, 1)) return;
                int 앞 = 힙[Refarimento + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Erore) return;
                for (int nùmaro = 0; nùmaro < 앞길이; nùmaro++) 힙[새글 + 2 + nùmaro] = 힙[앞 + 2 + nùmaro];
                for (int nùmaro = 0; nùmaro < 뒤길이; nùmaro++) 힙[새글 + 2 + 앞길이 + nùmaro] = 힙[글 + 2 + nùmaro];
                힙[Refarimento + 2] = 새글; 넣기(Refarimento, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Refarimento, int 첨자, int 형) {
        if (!Ojeto(Refarimento, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Refarimento + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Refarimento + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Erore) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Vałore = 명바();
            if (Erore) break;
            if (Vałore == 0) continue;
            if (Vałore == 1) { 넣기(0, 2); continue; }
            if (Vałore >= 2 && Vałore <= 8) { 넣기(Vałore - 3, 1); continue; }
            if (Vałore == 16) { 넣기((byte)명바(), 1); continue; }
            if (Vałore == 17) { 넣기((short)명짧(), 1); continue; }
            if (Vałore == 18 || Vałore == 19) {
                int nùmaro = Vałore == 18 ? 명바() : 명짧();
                if (nùmaro <= 0 || nùmaro >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nùmaro] == 3) 넣기(상가[nùmaro], 1);
                else if (상종류[nùmaro] == 8) 넣기(상문자(상가[nùmaro]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Vałore == 21 || Vałore == 25) { 지역읽기(명바(), Vałore == 21 ? 1 : 2); continue; }
            if (Vałore >= 26 && Vałore <= 29) { 지역읽기(Vałore - 26, 1); continue; }
            if (Vałore >= 42 && Vałore <= 45) { 지역읽기(Vałore - 42, 2); continue; }
            if (Vałore == 54 || Vałore == 58) { 지역쓰기(명바(), Vałore == 54 ? 1 : 2); continue; }
            if (Vałore >= 59 && Vałore <= 62) { 지역쓰기(Vałore - 59, 1); continue; }
            if (Vałore >= 75 && Vałore <= 78) { 지역쓰기(Vałore - 75, 2); continue; }
            if (Vałore == 46 || Vałore == 50) {
                int 첨자 = 빼기(1), Refarimento = 빼기(2), 칸 = 배열칸(Refarimento, 첨자, Vałore == 46 ? 2 : 3);
                if (!Erore) 넣기(힙[칸], Vałore == 46 ? 1 : 2); continue;
            }
            if (Vałore == 79 || Vałore == 83) {
                int 원소 = 빼기(Vałore == 79 ? 1 : 2), 첨자 = 빼기(1), Refarimento = 빼기(2), 칸 = 배열칸(Refarimento, 첨자, Vałore == 79 ? 2 : 3);
                if (Vałore == 83 && 원소 != 0) Ojeto(원소, 1);
                if (!Erore) 힙[칸] = 원소; continue;
            }
            if (Vałore == 87) { 빼기(0); continue; }
            if (Vałore == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Vałore == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Vałore == 96 || Vałore == 100 || Vałore == 104 || Vałore == 108 || Vałore == 112 || Vałore == 120
                || Vałore == 122 || Vałore == 124 || Vałore == 126 || Vałore == 128 || Vałore == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), rexultà = 0;
                if ((Vałore == 108 || Vałore == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Vałore == 96) rexultà = 가 + 나;
                if (Vałore == 100) rexultà = 가 - 나;
                if (Vałore == 104) rexultà = 가 * 나;
                if (Vałore == 108) rexultà = 가 / 나;
                if (Vałore == 112) rexultà = 가 % 나;
                if (Vałore == 120) rexultà = 가 << 나;
                if (Vałore == 122) rexultà = 가 >> 나;
                if (Vałore == 124) rexultà = 가 >>> 나;
                if (Vałore == 126) rexultà = 가 & 나;
                if (Vałore == 128) rexultà = 가 | 나;
                if (Vałore == 130) rexultà = 가 ^ 나;
                넣기(rexultà, 1); continue;
            }
            if (Vałore == 116) { 넣기(-빼기(1), 1); continue; }
            if (Vałore == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Vałore >= 145 && Vałore <= 147) {
                int nùmaro = 빼기(1); 넣기(Vałore == 145 ? (byte)nùmaro : Vałore == 146 ? (char)nùmaro : (short)nùmaro, 1); continue;
            }
            if (Vałore >= 153 && Vałore <= 167 || Vałore == 198 || Vałore == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Vałore == 167;
                if (Vałore >= 153 && Vałore <= 158) {
                    int nùmaro = 빼기(1); 갈까 = Vałore == 153 ? nùmaro == 0 : Vałore == 154 ? nùmaro != 0 : Vałore == 155 ? nùmaro < 0 : Vałore == 156 ? nùmaro >= 0 : Vałore == 157 ? nùmaro > 0 : nùmaro <= 0;
                } else if (Vałore >= 159 && Vałore <= 166) {
                    int 나 = 빼기(Vałore >= 165 ? 2 : 1), 가 = 빼기(Vałore >= 165 ? 2 : 1);
                    갈까 = Vałore == 159 || Vałore == 165 ? 가 == 나 : Vałore == 160 || Vałore == 166 ? 가 != 나 : Vałore == 161 ? 가 < 나 : Vałore == 162 ? 가 >= 나 : Vałore == 163 ? 가 > 나 : 가 <= 나;
                } else if (Vałore == 198 || Vałore == 199) { int nùmaro = 빼기(2); 갈까 = Vałore == 198 ? nùmaro == 0 : nùmaro != 0; }
                if (갈까) Movi(목적); continue;
            }
            if (Vałore == 172 || Vałore == 176 || Vałore == 177) { 반환(Vałore == 172 ? 1 : Vałore == 176 ? 2 : 0); continue; }
            if (Vałore == 178) {
                int nùmaro = 명짧(); if (!상검사(nùmaro, 9)) continue;
                if (!말(클래스문자(상가[nùmaro]), "java/lang/System") || !말(참조이름(상나[nùmaro]), "out")
                    || !말(참조형식(상나[nùmaro]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Vałore == 182 || Vałore == 183 || Vałore == 184) { 함수호출(명짧(), Vałore); continue; }
            if (Vałore == 187) {
                int nome = 클래스문자(명짧());
                if (말(nome, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(nome, "java/io/FileInputStream") || 말(nome, "java/io/FileOutputStream")) {
                    int Refarimento = 할당(말(nome, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Erore) { 힙[Refarimento + 2] = -1; 넣기(Refarimento, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Vałore == 188 || Vałore == 189) {
                if (Vałore == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int longhesa = 빼기(1); 넣기(할당(Vałore == 188 ? 2 : 3, longhesa), 2); continue;
            }
            if (Vałore == 190) {
                int Refarimento = 빼기(2);
                if (Refarimento < 1 || Refarimento >= 힙끝 - 1 || (힙[Refarimento] != 2 && 힙[Refarimento] != 3)) 실패("null or invalid array");
                else 넣기(힙[Refarimento + 1], 1); continue;
            }
            if (Vałore == 192) {
                int nome = 클래스문자(명짧()), Refarimento = 빼기(2);
                if (!말(nome, "java/lang/String")) 실패("unsupported checkcast");
                else if (Refarimento != 0) Ojeto(Refarimento, 1);
                넣기(Refarimento, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (Utente.인수개수() == 1 && 자바도구.같음(Utente.인수(0), "-version")) {
            Utente.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Utente.인수개수() < 1) { Utente.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int longhesa = 자바도구.nome(Nome_del_file, Utente.인수(0));
        if (longhesa < 1 || longhesa > 57) { Utente.쓰기("java: invalid class name\n"); return 2; }
        Nome_del_file[longhesa] = '.'; Nome_del_file[longhesa + 1] = 'c'; Nome_del_file[longhesa + 2] = 'l'; Nome_del_file[longhesa + 3] = 'a'; Nome_del_file[longhesa + 4] = 's'; Nome_del_file[longhesa + 5] = 's';
        Dimension_in_byte = Utente.파일읽기(Nome_del_file, File);
        if (Dimension_in_byte < 0) { Utente.쓰기("java: cannot read class: "); 자바도구.수쓰기(Dimension_in_byte); Utente.문자쓰기(10); return 1; }
        클래스읽기(); if (Erore) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Erore && 힙[문자이름 + 1] != longhesa) 실패("class name does not match file");
        for (int nùmaro = 0; nùmaro < longhesa && !Erore; nùmaro++) if (힙[문자이름 + 2 + nùmaro] != Nome_del_file[nùmaro]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nùmaro = 0; nùmaro < 함수수; nùmaro++) if (말(함수명[nùmaro], "main") && 말(함수형[nùmaro], "([Ljava/lang/String;)V") && (함수권한[nùmaro] & 9) == 9) 진입 = nùmaro;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Erore) return 1;
        int 인수 = 할당(3, Utente.인수개수() - 1);
        for (int nùmaro = 1; nùmaro < Utente.인수개수() && !Erore; nùmaro++) 힙[인수 + 1 + nùmaro] = 호스트문자(Utente.인수(nùmaro));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Erore ? 1 : 0;
    }
}
