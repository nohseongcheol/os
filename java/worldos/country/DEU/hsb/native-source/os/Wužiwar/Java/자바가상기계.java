// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Dataja/스택/Referenca/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Dataja = new int[16384], Mjeno_dataje = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int wulkosć_byte, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Zmylk;

    static void 실패(String 말) {
        if (!Zmylk) { Wužiwar.Pisać("JVM error: "); Wužiwar.Pisać(말); Wužiwar.문자쓰기(10); }
        Zmylk = true;
    }
    static boolean 범위(int 시작, int dołhota) { return 시작 >= 0 && dołhota >= 0 && 시작 <= wulkosć_byte - dołhota; }
    static int byteow() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Dataja[읽기위치++];
    }
    static int 짧은수() { return byteow() << 8 | byteow(); }
    static int cyła_ličba() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int dołhota) { if (!범위(읽기위치, dołhota)) 실패("invalid attribute size"); else 읽기위치 += dołhota; }
    static boolean 상검사(int čisło, int 종류) {
        if (čisło <= 0 || čisło >= 상수수 || 상종류[čisło] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int dołhota, String 말) {
        if (!범위(시작, dołhota) || dołhota != 말.length()) return false;
        for (int čisło = 0; čisło < dołhota; čisło++) if (Dataja[시작 + čisło] != 말.charAt(čisło)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int čisło = 0; čisło < 상나[가]; čisło++) if (Dataja[상가[가] + čisło] != Dataja[상가[나] + čisło]) return false;
        return true;
    }
    static int 클래스문자(int čisło) { return 상검사(čisło, 7) && 상검사(상가[čisło], 1) ? 상가[čisło] : 0; }
    static int 참조이름(int čisło) { return 상검사(čisło, 12) && 상검사(상가[čisło], 1) ? 상가[čisło] : 0; }
    static int 참조형식(int čisło) { return 상검사(čisło, 12) && 상검사(상나[čisło], 1) ? 상나[čisło] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Hódnota = byteow();
        if (Hódnota == 'V' && 빈형) return 0;
        if (Hódnota == 'I' || Hódnota == 'B' || Hódnota == 'C' || Hódnota == 'S' || Hódnota == 'Z') return 1;
        if (Hódnota == '[') { 서술형(끝, false); return 2; }
        if (Hódnota == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Dataja[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funkcija) {
        int 이전 = 읽기위치, čisło = 함수형[Funkcija];
        if (!상검사(čisło, 1)) return;
        읽기위치 = 상가[čisło]; int 끝 = 읽기위치 + 상나[čisło];
        if (byteow() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Zmylk && 읽기위치 < 끝 && Dataja[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Funkcija * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || byteow() != ')') 실패("invalid method descriptor");
        함수반환[Funkcija] = 서술형(끝, true); 함수인수수[Funkcija] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int čisło = 0; čisło < 개수 && !Zmylk; čisło++) { 상검사(짧은수(), 1); 건너(cyła_ličba()); }
    }
    static int 명령길이(int Hódnota) {
        if (Hódnota == 16 || Hódnota == 18 || Hódnota == 21 || Hódnota == 25 || Hódnota == 54 || Hódnota == 58 || Hódnota == 188) return 2;
        if (Hódnota == 17 || Hódnota == 19 || Hódnota == 132 || Hódnota >= 153 && Hódnota <= 167
            || Hódnota >= 178 && Hódnota <= 184 || Hódnota == 187 || Hódnota == 189 || Hódnota == 192 || Hódnota == 198 || Hódnota == 199) return 3;
        if (Hódnota >= 0 && Hódnota <= 8 || Hódnota >= 26 && Hódnota <= 29 || Hódnota >= 42 && Hódnota <= 46 || Hódnota == 50
            || Hódnota >= 59 && Hódnota <= 62 || Hódnota >= 75 && Hódnota <= 79 || Hódnota == 83 || Hódnota == 87 || Hódnota == 89 || Hódnota == 95
            || Hódnota == 96 || Hódnota == 100 || Hódnota == 104 || Hódnota == 108 || Hódnota == 112 || Hódnota == 116
            || Hódnota == 120 || Hódnota == 122 || Hódnota == 124 || Hódnota == 126 || Hódnota == 128 || Hódnota == 130
            || Hódnota >= 145 && Hódnota <= 147 || Hódnota == 172 || Hódnota == 176 || Hódnota == 177 || Hódnota == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (cyła_ličba() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int čisło = 1; čisło < 상수수 && !Zmylk; čisło++) {
            int 종류 = byteow(); 상종류[čisło] = 종류;
            if (종류 == 1) { 상나[čisło] = 짧은수(); 상가[čisło] = 읽기위치; 건너(상나[čisło]); }
            else if (종류 == 3) 상가[čisło] = cyła_ličba();
            else if (종류 == 7 || 종류 == 8) 상가[čisło] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[čisło] = 짧은수(); 상나[čisło] = 짧은수(); }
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
        for (int čisło = 0; čisło < 함수수 && !Zmylk; čisło++) {
            함수권한[čisło] = 짧은수(); 함수명[čisło] = 짧은수(); 함수형[čisło] = 짧은수();
            상검사(함수명[čisło], 1); 서술읽기(čisło);
            if ((함수권한[čisło] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[čisło] & 8) == 0 && !말(함수명[čisło], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[čisło], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < čisło; 앞++) if (같은말(함수명[앞], 함수명[čisło]) && 같은말(함수형[앞], 함수형[čisło])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atribut = 0; Atribut < 개수 && !Zmylk; Atribut++) {
                int Mjeno = 짧은수(), dołhota = cyła_ličba(), 시작 = 읽기위치;
                if (!범위(시작, dołhota)) { 실패("truncated method attribute"); break; }
                if (말(Mjeno, "Code")) {
                    if (함수시작[čisło] != 0) 실패("duplicate Code attribute");
                    함수스택[čisło] = 짧은수(); 함수지역[čisło] = 짧은수(); int 코드길이 = cyła_ličba();
                    if (함수스택[čisło] > 128 || 함수지역[čisło] > 128 || 함수지역[čisło] < 함수인수수[čisło]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[čisło] = 읽기위치; 건너(코드길이); 함수끝[čisło] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + dołhota) 실패("Code attribute size mismatch");
                } else 건너(dołhota);
            }
            if (함수시작[čisło] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[čisło];
            while (칸 < 함수끝[čisło] && !Zmylk) {
                int dołhota = 명령길이(Dataja[칸]);
                if (dołhota == 0 || dołhota > 함수끝[čisło] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = čisło + 1; 칸 += dołhota;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[čisło];
            while (칸 < 함수끝[čisło] && !Zmylk) {
                int Hódnota = Dataja[칸];
                if (Hódnota >= 153 && Hódnota <= 167 || Hódnota == 198 || Hódnota == 199) {
                    int 목적 = 칸 + (short)(Dataja[칸 + 1] << 8 | Dataja[칸 + 2]);
                    if (목적 < 함수시작[čisło] || 목적 >= 함수끝[čisło] || 경계[목적] != čisło + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Hódnota);
            }
        }
        if (!Zmylk) 속성건너();
        if (읽기위치 != wulkosć_byte) 실패("extra class file data");
    }
    static int 할당(int 종류, int dołhota) {
        if (dołhota < 0 || dołhota > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Referenca = 힙끝; 힙끝 += dołhota + 2; 힙[Referenca] = 종류; 힙[Referenca + 1] = dołhota;
        return Referenca;
    }
    static boolean Objekt(int Referenca, int 종류) {
        if (Referenca < 1 || Referenca >= 힙끝 - 1 || 힙[Referenca] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Referenca = 할당(1, 상나[번호]); if (Zmylk) return 0;
        int 끝 = 상가[번호] + 상나[번호], čisło = 상가[번호], dołhota = 0;
        while (čisło < 끝 && !Zmylk) {
            int Hódnota = Dataja[čisło++];
            if (Hódnota == 0) 실패("invalid modified UTF-8");
            else if (Hódnota >= 192 && Hódnota <= 223 && čisło < 끝) {
                int 다음 = Dataja[čisło++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Hódnota = (Hódnota & 31) << 6 | 다음 & 63;
                if (Hódnota != 0 && Hódnota < 128) 실패("overlong modified UTF-8");
            } else if (Hódnota >= 224 && Hódnota <= 239 && čisło + 1 < 끝) {
                int 가 = Dataja[čisło++], 나 = Dataja[čisło++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Hódnota = (Hódnota & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Hódnota < 2048) 실패("overlong modified UTF-8");
            } else if (Hódnota >= 128) 실패("invalid modified UTF-8");
            힙[Referenca + 2 + dołhota++] = Hódnota;
        }
        힙[Referenca + 1] = dołhota; 문자열참조[번호] = Referenca; return Referenca;
    }
    static int 호스트문자(String Hódnota) {
        int Referenca = 할당(1, Hódnota.length()); if (Zmylk) return 0;
        for (int čisło = 0; čisło < Hódnota.length(); čisło++) 힙[Referenca + 2 + čisło] = Hódnota.charAt(čisło);
        return Referenca;
    }
    static void 글쓰기(int Referenca) {
        if (Referenca == 0) { Wužiwar.Pisać("null"); return; }
        if (!Objekt(Referenca, 1)) return;
        for (int čisło = 0; čisło < 힙[Referenca + 1]; čisło++) Wužiwar.문자쓰기(힙[Referenca + 2 + čisło]);
    }
    static int 수문자(int Hódnota) {
        int Referenca = 할당(1, 11); if (Zmylk) return 0;
        int dołhota = 0;
        if (Hódnota < 0) 힙[Referenca + 2 + dołhota++] = '-'; else Hódnota = -Hódnota;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int čisło = -(Hódnota / 자리);
            if (čisło != 0 || 시작 || 자리 == 1) { 힙[Referenca + 2 + dołhota++] = '0' + čisło; 시작 = true; }
            Hódnota %= 자리; 자리 /= 10;
        }
        힙[Referenca + 1] = dołhota; return Referenca;
    }
    static int 정수해독(int Referenca) {
        if (!Objekt(Referenca, 1)) return 0;
        int dołhota = 힙[Referenca + 1], čisło = 0, Hódnota = 0; boolean Negatiwny = false;
        if (dołhota > 0 && (힙[Referenca + 2] == '-' || 힙[Referenca + 2] == '+')) { Negatiwny = 힙[Referenca + 2] == '-'; čisło++; }
        if (čisło == dołhota) 실패("NumberFormatException");
        for (; čisło < dołhota && !Zmylk; čisło++) {
            int 숫자 = 힙[Referenca + 2 + čisło] - '0';
            if (숫자 < 0 || 숫자 > 9 || Hódnota < -214748364 || Hódnota == -214748364 && 숫자 > (Negatiwny ? 8 : 7)) 실패("NumberFormatException");
            Hódnota = Hódnota * 10 - 숫자;
        }
        return Negatiwny ? Hódnota : -Hódnota;
    }
    static void 넣기(int Hódnota, int 형) {
        if (Zmylk) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Hódnota; 스택형[칸] = 형;
    }
    static int znamješko_minus(int 형) {
        if (Zmylk) return 0;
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
        int Hódnota = znamješko_minus(형); 지역값[틀 * 128 + 번호] = Hódnota; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Pozicija = 틀위치[틀];
        if (Pozicija < 함수시작[틀함수[틀]] || Pozicija >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Dataja[Pozicija];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Přesunyć(int Pozicija) {
        int Funkcija = 틀함수[틀];
        if (Pozicija < 함수시작[Funkcija] || Pozicija >= 함수끝[Funkcija] || 경계[Pozicija] != Funkcija + 1) 실패("invalid branch target");
        else 틀위치[틀] = Pozicija;
    }
    static void 호출(int Funkcija) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int čisło = 0; čisło < 128; čisło++) 지역형[다음 * 128 + čisło] = 0;
        for (int čisło = 함수인수수[Funkcija] - 1; čisło >= 0; čisło--) {
            지역값[다음 * 128 + čisło] = znamješko_minus(함수인수형[Funkcija * 16 + čisło]); 지역형[다음 * 128 + čisło] = 함수인수형[Funkcija * 16 + čisło];
        }
        틀 = 다음; 틀함수[틀] = Funkcija; 틀위치[틀] = 함수시작[Funkcija]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Hódnota = 형 == 0 ? 0 : znamješko_minus(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Hódnota, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Mjeno, int 형식, int 명령) {
        boolean Wudaće = 말(소유, "java/io/FileOutputStream");
        int 종류 = Wudaće ? 6 : 5;
        if (명령 == 183 && 말(Mjeno, "<init>")) {
            boolean 이어 = false;
            if (Wudaće && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = znamješko_minus(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = znamješko_minus(2), 흐름 = znamješko_minus(2);
            if (!Objekt(파일이름, 1) || !Objekt(흐름, 종류) || Zmylk) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int dołhota = 힙[파일이름 + 1];
            if (dołhota < 1 || dołhota > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < dołhota; 칸++) {
                int Hódnota = 힙[파일이름 + 2 + 칸];
                if (Hódnota < 1 || Hódnota > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Hódnota;
            }
            흐름파일이름[dołhota] = 0;
            int 서술자 = Wužiwar.파일서술자열기(흐름파일이름, Wudaće ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int Akcija = -1, Hódnota = 0;
        if (말(Mjeno, "close") && 말(형식, "()V")) Akcija = 0;
        if (!Wudaće && 말(Mjeno, "read") && 말(형식, "()I")) Akcija = 1;
        if (Wudaće && 말(Mjeno, "write") && 말(형식, "(I)V")) { Akcija = 2; Hódnota = znamješko_minus(1); }
        if (Akcija < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = znamješko_minus(2);
        if (!Objekt(흐름, 종류) || Zmylk) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Akcija == 0) {
            if (서술자 >= 0 && Wužiwar.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Akcija == 1) {
            int Wuslědk = Wužiwar.파일한바이트읽기(서술자);
            if (Wuslědk < -1) 실패("IOException: read failed"); else 넣기(Wuslědk, 1);
        } else if (Wužiwar.파일한바이트쓰기(서술자, Hódnota) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Mjeno = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Zmylk) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int čisło = 0; čisło < 함수수; čisło++) if (같은말(Mjeno, 함수명[čisło]) && 같은말(형식, 함수형[čisło])) {
                if ((함수권한[čisło] & 8) == 0) 실패("method is not static"); else 호출(čisło);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Mjeno, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(Mjeno, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(znamješko_minus(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(Mjeno, "println") || 말(Mjeno, "print"))) {
            int 형 = 0, Hódnota = 0;
            if (말(형식, "(I)V")) { 형 = 1; Hódnota = znamješko_minus(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Hódnota = znamješko_minus(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Hódnota = znamješko_minus(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Hódnota = znamješko_minus(2); }
            else if (!말(형식, "()V") || !말(Mjeno, "println")) 실패("unsupported print descriptor");
            if (znamješko_minus(2) != -1) 실패("invalid PrintStream receiver");
            if (Zmylk) return;
            if (형 == 1) 자바도구.수쓰기(Hódnota);
            if (형 == 2) Wužiwar.Pisać(Hódnota == 0 ? "false" : "true");
            if (형 == 3) Wužiwar.문자쓰기(Hódnota & 65535);
            if (형 == 4) 글쓰기(Hódnota);
            if (말(Mjeno, "println")) Wužiwar.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(Mjeno, "length") && 말(형식, "()I")) {
                int Referenca = znamješko_minus(2); if (Objekt(Referenca, 1)) 넣기(힙[Referenca + 1], 1); return;
            }
            if (말(Mjeno, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = znamješko_minus(1), Referenca = znamješko_minus(2);
                if (Objekt(Referenca, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referenca + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Referenca + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(Mjeno, "<init>") && 말(형식, "()V")) { Objekt(znamješko_minus(2), 4); return; }
            if (명령 == 182 && 말(Mjeno, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referenca = znamješko_minus(2); if (Objekt(Referenca, 4)) 넣기(힙[Referenca + 2] == 0 ? 호스트문자("") : 힙[Referenca + 2], 2); return;
            }
            if (명령 == 182 && 말(Mjeno, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(znamješko_minus(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(znamješko_minus(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Hódnota = znamješko_minus(1); 글 = 할당(1, 1); if (!Zmylk) 힙[글 + 2] = Hódnota & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = znamješko_minus(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Referenca = znamješko_minus(2); if (!Objekt(Referenca, 4) || !Objekt(글, 1)) return;
                int 앞 = 힙[Referenca + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Zmylk) return;
                for (int čisło = 0; čisło < 앞길이; čisło++) 힙[새글 + 2 + čisło] = 힙[앞 + 2 + čisło];
                for (int čisło = 0; čisło < 뒤길이; čisło++) 힙[새글 + 2 + 앞길이 + čisło] = 힙[글 + 2 + čisło];
                힙[Referenca + 2] = 새글; 넣기(Referenca, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Referenca, int 첨자, int 형) {
        if (!Objekt(Referenca, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Referenca + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Referenca + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Zmylk) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Hódnota = 명바();
            if (Zmylk) break;
            if (Hódnota == 0) continue;
            if (Hódnota == 1) { 넣기(0, 2); continue; }
            if (Hódnota >= 2 && Hódnota <= 8) { 넣기(Hódnota - 3, 1); continue; }
            if (Hódnota == 16) { 넣기((byte)명바(), 1); continue; }
            if (Hódnota == 17) { 넣기((short)명짧(), 1); continue; }
            if (Hódnota == 18 || Hódnota == 19) {
                int čisło = Hódnota == 18 ? 명바() : 명짧();
                if (čisło <= 0 || čisło >= 상수수) 실패("invalid ldc constant");
                else if (상종류[čisło] == 3) 넣기(상가[čisło], 1);
                else if (상종류[čisło] == 8) 넣기(상문자(상가[čisło]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Hódnota == 21 || Hódnota == 25) { 지역읽기(명바(), Hódnota == 21 ? 1 : 2); continue; }
            if (Hódnota >= 26 && Hódnota <= 29) { 지역읽기(Hódnota - 26, 1); continue; }
            if (Hódnota >= 42 && Hódnota <= 45) { 지역읽기(Hódnota - 42, 2); continue; }
            if (Hódnota == 54 || Hódnota == 58) { 지역쓰기(명바(), Hódnota == 54 ? 1 : 2); continue; }
            if (Hódnota >= 59 && Hódnota <= 62) { 지역쓰기(Hódnota - 59, 1); continue; }
            if (Hódnota >= 75 && Hódnota <= 78) { 지역쓰기(Hódnota - 75, 2); continue; }
            if (Hódnota == 46 || Hódnota == 50) {
                int 첨자 = znamješko_minus(1), Referenca = znamješko_minus(2), 칸 = 배열칸(Referenca, 첨자, Hódnota == 46 ? 2 : 3);
                if (!Zmylk) 넣기(힙[칸], Hódnota == 46 ? 1 : 2); continue;
            }
            if (Hódnota == 79 || Hódnota == 83) {
                int 원소 = znamješko_minus(Hódnota == 79 ? 1 : 2), 첨자 = znamješko_minus(1), Referenca = znamješko_minus(2), 칸 = 배열칸(Referenca, 첨자, Hódnota == 79 ? 2 : 3);
                if (Hódnota == 83 && 원소 != 0) Objekt(원소, 1);
                if (!Zmylk) 힙[칸] = 원소; continue;
            }
            if (Hódnota == 87) { znamješko_minus(0); continue; }
            if (Hódnota == 89) { int 가 = znamješko_minus(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Hódnota == 95) { int 가 = znamješko_minus(0), 가형 = 반환형, 나 = znamješko_minus(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Hódnota == 96 || Hódnota == 100 || Hódnota == 104 || Hódnota == 108 || Hódnota == 112 || Hódnota == 120
                || Hódnota == 122 || Hódnota == 124 || Hódnota == 126 || Hódnota == 128 || Hódnota == 130) {
                int 나 = znamješko_minus(1), 가 = znamješko_minus(1), Wuslědk = 0;
                if ((Hódnota == 108 || Hódnota == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Hódnota == 96) Wuslědk = 가 + 나;
                if (Hódnota == 100) Wuslědk = 가 - 나;
                if (Hódnota == 104) Wuslědk = 가 * 나;
                if (Hódnota == 108) Wuslědk = 가 / 나;
                if (Hódnota == 112) Wuslědk = 가 % 나;
                if (Hódnota == 120) Wuslědk = 가 << 나;
                if (Hódnota == 122) Wuslědk = 가 >> 나;
                if (Hódnota == 124) Wuslědk = 가 >>> 나;
                if (Hódnota == 126) Wuslědk = 가 & 나;
                if (Hódnota == 128) Wuslědk = 가 | 나;
                if (Hódnota == 130) Wuslědk = 가 ^ 나;
                넣기(Wuslědk, 1); continue;
            }
            if (Hódnota == 116) { 넣기(-znamješko_minus(1), 1); continue; }
            if (Hódnota == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(znamješko_minus(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Hódnota >= 145 && Hódnota <= 147) {
                int čisło = znamješko_minus(1); 넣기(Hódnota == 145 ? (byte)čisło : Hódnota == 146 ? (char)čisło : (short)čisło, 1); continue;
            }
            if (Hódnota >= 153 && Hódnota <= 167 || Hódnota == 198 || Hódnota == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Hódnota == 167;
                if (Hódnota >= 153 && Hódnota <= 158) {
                    int čisło = znamješko_minus(1); 갈까 = Hódnota == 153 ? čisło == 0 : Hódnota == 154 ? čisło != 0 : Hódnota == 155 ? čisło < 0 : Hódnota == 156 ? čisło >= 0 : Hódnota == 157 ? čisło > 0 : čisło <= 0;
                } else if (Hódnota >= 159 && Hódnota <= 166) {
                    int 나 = znamješko_minus(Hódnota >= 165 ? 2 : 1), 가 = znamješko_minus(Hódnota >= 165 ? 2 : 1);
                    갈까 = Hódnota == 159 || Hódnota == 165 ? 가 == 나 : Hódnota == 160 || Hódnota == 166 ? 가 != 나 : Hódnota == 161 ? 가 < 나 : Hódnota == 162 ? 가 >= 나 : Hódnota == 163 ? 가 > 나 : 가 <= 나;
                } else if (Hódnota == 198 || Hódnota == 199) { int čisło = znamješko_minus(2); 갈까 = Hódnota == 198 ? čisło == 0 : čisło != 0; }
                if (갈까) Přesunyć(목적); continue;
            }
            if (Hódnota == 172 || Hódnota == 176 || Hódnota == 177) { 반환(Hódnota == 172 ? 1 : Hódnota == 176 ? 2 : 0); continue; }
            if (Hódnota == 178) {
                int čisło = 명짧(); if (!상검사(čisło, 9)) continue;
                if (!말(클래스문자(상가[čisło]), "java/lang/System") || !말(참조이름(상나[čisło]), "out")
                    || !말(참조형식(상나[čisło]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Hódnota == 182 || Hódnota == 183 || Hódnota == 184) { 함수호출(명짧(), Hódnota); continue; }
            if (Hódnota == 187) {
                int Mjeno = 클래스문자(명짧());
                if (말(Mjeno, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Mjeno, "java/io/FileInputStream") || 말(Mjeno, "java/io/FileOutputStream")) {
                    int Referenca = 할당(말(Mjeno, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Zmylk) { 힙[Referenca + 2] = -1; 넣기(Referenca, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Hódnota == 188 || Hódnota == 189) {
                if (Hódnota == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int dołhota = znamješko_minus(1); 넣기(할당(Hódnota == 188 ? 2 : 3, dołhota), 2); continue;
            }
            if (Hódnota == 190) {
                int Referenca = znamješko_minus(2);
                if (Referenca < 1 || Referenca >= 힙끝 - 1 || (힙[Referenca] != 2 && 힙[Referenca] != 3)) 실패("null or invalid array");
                else 넣기(힙[Referenca + 1], 1); continue;
            }
            if (Hódnota == 192) {
                int Mjeno = 클래스문자(명짧()), Referenca = znamješko_minus(2);
                if (!말(Mjeno, "java/lang/String")) 실패("unsupported checkcast");
                else if (Referenca != 0) Objekt(Referenca, 1);
                넣기(Referenca, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (Wužiwar.인수개수() == 1 && 자바도구.같음(Wužiwar.인수(0), "-version")) {
            Wužiwar.Pisać("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Wužiwar.인수개수() < 1) { Wužiwar.Pisać("Usage: java CLASS [ARGS]\n"); return 2; }
        int dołhota = 자바도구.Mjeno(Mjeno_dataje, Wužiwar.인수(0));
        if (dołhota < 1 || dołhota > 57) { Wužiwar.Pisać("java: invalid class name\n"); return 2; }
        Mjeno_dataje[dołhota] = '.'; Mjeno_dataje[dołhota + 1] = 'c'; Mjeno_dataje[dołhota + 2] = 'l'; Mjeno_dataje[dołhota + 3] = 'a'; Mjeno_dataje[dołhota + 4] = 's'; Mjeno_dataje[dołhota + 5] = 's';
        wulkosć_byte = Wužiwar.파일읽기(Mjeno_dataje, Dataja);
        if (wulkosć_byte < 0) { Wužiwar.Pisać("java: cannot read class: "); 자바도구.수쓰기(wulkosć_byte); Wužiwar.문자쓰기(10); return 1; }
        클래스읽기(); if (Zmylk) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Zmylk && 힙[문자이름 + 1] != dołhota) 실패("class name does not match file");
        for (int čisło = 0; čisło < dołhota && !Zmylk; čisło++) if (힙[문자이름 + 2 + čisło] != Mjeno_dataje[čisło]) 실패("class name does not match file");
        int 진입 = -1;
        for (int čisło = 0; čisło < 함수수; čisło++) if (말(함수명[čisło], "main") && 말(함수형[čisło], "([Ljava/lang/String;)V") && (함수권한[čisło] & 9) == 9) 진입 = čisło;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Zmylk) return 1;
        int 인수 = 할당(3, Wužiwar.인수개수() - 1);
        for (int čisło = 1; čisło < Wužiwar.인수개수() && !Zmylk; čisło++) 힙[인수 + 1 + čisło] = 호스트문자(Wužiwar.인수(čisło));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Zmylk ? 1 : 0;
    }
}
