// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Dataja/스택/Referenca/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Dataja = new int[16384], Mě_dataje = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Wjelikosć_byte, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Zmólka;

    static void 실패(String 말) {
        if (!Zmólka) { Wužywaŕ.쓰기("JVM error: "); Wužywaŕ.쓰기(말); Wužywaŕ.문자쓰기(10); }
        Zmólka = true;
    }
    static boolean 범위(int 시작, int dłujkosć) { return 시작 >= 0 && dłujkosć >= 0 && 시작 <= Wjelikosć_byte - dłujkosć; }
    static int byteow() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Dataja[읽기위치++];
    }
    static int 짧은수() { return byteow() << 8 | byteow(); }
    static int Ceła_licba() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int dłujkosć) { if (!범위(읽기위치, dłujkosć)) 실패("invalid attribute size"); else 읽기위치 += dłujkosć; }
    static boolean 상검사(int numer, int 종류) {
        if (numer <= 0 || numer >= 상수수 || 상종류[numer] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int 시작, int dłujkosć, String 말) {
        if (!범위(시작, dłujkosć) || dłujkosć != 말.length()) return false;
        for (int numer = 0; numer < dłujkosć; numer++) if (Dataja[시작 + numer] != 말.charAt(numer)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int numer = 0; numer < 상나[가]; numer++) if (Dataja[상가[가] + numer] != Dataja[상가[나] + numer]) return false;
        return true;
    }
    static int 클래스문자(int numer) { return 상검사(numer, 7) && 상검사(상가[numer], 1) ? 상가[numer] : 0; }
    static int 참조이름(int numer) { return 상검사(numer, 12) && 상검사(상가[numer], 1) ? 상가[numer] : 0; }
    static int 참조형식(int numer) { return 상검사(numer, 12) && 상검사(상나[numer], 1) ? 상나[numer] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Gódnota = byteow();
        if (Gódnota == 'V' && 빈형) return 0;
        if (Gódnota == 'I' || Gódnota == 'B' || Gódnota == 'C' || Gódnota == 'S' || Gódnota == 'Z') return 1;
        if (Gódnota == '[') { 서술형(끝, false); return 2; }
        if (Gódnota == 'L') {
            int 시작 = 읽기위치;
            while (읽기위치 < 끝 && Dataja[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == 시작) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funkcija) {
        int 이전 = 읽기위치, numer = 함수형[Funkcija];
        if (!상검사(numer, 1)) return;
        읽기위치 = 상가[numer]; int 끝 = 읽기위치 + 상나[numer];
        if (byteow() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Zmólka && 읽기위치 < 끝 && Dataja[읽기위치] != ')') {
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
        for (int numer = 0; numer < 개수 && !Zmólka; numer++) { 상검사(짧은수(), 1); 건너(Ceła_licba()); }
    }
    static int 명령길이(int Gódnota) {
        if (Gódnota == 16 || Gódnota == 18 || Gódnota == 21 || Gódnota == 25 || Gódnota == 54 || Gódnota == 58 || Gódnota == 188) return 2;
        if (Gódnota == 17 || Gódnota == 19 || Gódnota == 132 || Gódnota >= 153 && Gódnota <= 167
            || Gódnota >= 178 && Gódnota <= 184 || Gódnota == 187 || Gódnota == 189 || Gódnota == 192 || Gódnota == 198 || Gódnota == 199) return 3;
        if (Gódnota >= 0 && Gódnota <= 8 || Gódnota >= 26 && Gódnota <= 29 || Gódnota >= 42 && Gódnota <= 46 || Gódnota == 50
            || Gódnota >= 59 && Gódnota <= 62 || Gódnota >= 75 && Gódnota <= 79 || Gódnota == 83 || Gódnota == 87 || Gódnota == 89 || Gódnota == 95
            || Gódnota == 96 || Gódnota == 100 || Gódnota == 104 || Gódnota == 108 || Gódnota == 112 || Gódnota == 116
            || Gódnota == 120 || Gódnota == 122 || Gódnota == 124 || Gódnota == 126 || Gódnota == 128 || Gódnota == 130
            || Gódnota >= 145 && Gódnota <= 147 || Gódnota == 172 || Gódnota == 176 || Gódnota == 177 || Gódnota == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Ceła_licba() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int numer = 1; numer < 상수수 && !Zmólka; numer++) {
            int 종류 = byteow(); 상종류[numer] = 종류;
            if (종류 == 1) { 상나[numer] = 짧은수(); 상가[numer] = 읽기위치; 건너(상나[numer]); }
            else if (종류 == 3) 상가[numer] = Ceła_licba();
            else if (종류 == 7 || 종류 == 8) 상가[numer] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[numer] = 짧은수(); 상나[numer] = 짧은수(); }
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
        for (int numer = 0; numer < 함수수 && !Zmólka; numer++) {
            함수권한[numer] = 짧은수(); 함수명[numer] = 짧은수(); 함수형[numer] = 짧은수();
            상검사(함수명[numer], 1); 서술읽기(numer);
            if ((함수권한[numer] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[numer] & 8) == 0 && !말(함수명[numer], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[numer], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < numer; 앞++) if (같은말(함수명[앞], 함수명[numer]) && 같은말(함수형[앞], 함수형[numer])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atribut = 0; Atribut < 개수 && !Zmólka; Atribut++) {
                int mě = 짧은수(), dłujkosć = Ceła_licba(), 시작 = 읽기위치;
                if (!범위(시작, dłujkosć)) { 실패("truncated method attribute"); break; }
                if (말(mě, "Code")) {
                    if (함수시작[numer] != 0) 실패("duplicate Code attribute");
                    함수스택[numer] = 짧은수(); 함수지역[numer] = 짧은수(); int 코드길이 = Ceła_licba();
                    if (함수스택[numer] > 128 || 함수지역[numer] > 128 || 함수지역[numer] < 함수인수수[numer]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[numer] = 읽기위치; 건너(코드길이); 함수끝[numer] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != 시작 + dłujkosć) 실패("Code attribute size mismatch");
                } else 건너(dłujkosć);
            }
            if (함수시작[numer] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[numer];
            while (칸 < 함수끝[numer] && !Zmólka) {
                int dłujkosć = 명령길이(Dataja[칸]);
                if (dłujkosć == 0 || dłujkosć > 함수끝[numer] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = numer + 1; 칸 += dłujkosć;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[numer];
            while (칸 < 함수끝[numer] && !Zmólka) {
                int Gódnota = Dataja[칸];
                if (Gódnota >= 153 && Gódnota <= 167 || Gódnota == 198 || Gódnota == 199) {
                    int 목적 = 칸 + (short)(Dataja[칸 + 1] << 8 | Dataja[칸 + 2]);
                    if (목적 < 함수시작[numer] || 목적 >= 함수끝[numer] || 경계[목적] != numer + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Gódnota);
            }
        }
        if (!Zmólka) 속성건너();
        if (읽기위치 != Wjelikosć_byte) 실패("extra class file data");
    }
    static int 할당(int 종류, int dłujkosć) {
        if (dłujkosć < 0 || dłujkosć > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Referenca = 힙끝; 힙끝 += dłujkosć + 2; 힙[Referenca] = 종류; 힙[Referenca + 1] = dłujkosć;
        return Referenca;
    }
    static boolean Objekt(int Referenca, int 종류) {
        if (Referenca < 1 || Referenca >= 힙끝 - 1 || 힙[Referenca] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Referenca = 할당(1, 상나[번호]); if (Zmólka) return 0;
        int 끝 = 상가[번호] + 상나[번호], numer = 상가[번호], dłujkosć = 0;
        while (numer < 끝 && !Zmólka) {
            int Gódnota = Dataja[numer++];
            if (Gódnota == 0) 실패("invalid modified UTF-8");
            else if (Gódnota >= 192 && Gódnota <= 223 && numer < 끝) {
                int 다음 = Dataja[numer++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Gódnota = (Gódnota & 31) << 6 | 다음 & 63;
                if (Gódnota != 0 && Gódnota < 128) 실패("overlong modified UTF-8");
            } else if (Gódnota >= 224 && Gódnota <= 239 && numer + 1 < 끝) {
                int 가 = Dataja[numer++], 나 = Dataja[numer++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Gódnota = (Gódnota & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Gódnota < 2048) 실패("overlong modified UTF-8");
            } else if (Gódnota >= 128) 실패("invalid modified UTF-8");
            힙[Referenca + 2 + dłujkosć++] = Gódnota;
        }
        힙[Referenca + 1] = dłujkosć; 문자열참조[번호] = Referenca; return Referenca;
    }
    static int 호스트문자(String Gódnota) {
        int Referenca = 할당(1, Gódnota.length()); if (Zmólka) return 0;
        for (int numer = 0; numer < Gódnota.length(); numer++) 힙[Referenca + 2 + numer] = Gódnota.charAt(numer);
        return Referenca;
    }
    static void 글쓰기(int Referenca) {
        if (Referenca == 0) { Wužywaŕ.쓰기("null"); return; }
        if (!Objekt(Referenca, 1)) return;
        for (int numer = 0; numer < 힙[Referenca + 1]; numer++) Wužywaŕ.문자쓰기(힙[Referenca + 2 + numer]);
    }
    static int 수문자(int Gódnota) {
        int Referenca = 할당(1, 11); if (Zmólka) return 0;
        int dłujkosć = 0;
        if (Gódnota < 0) 힙[Referenca + 2 + dłujkosć++] = '-'; else Gódnota = -Gódnota;
        int 자리 = 1000000000; boolean 시작 = false;
        while (자리 != 0) {
            int numer = -(Gódnota / 자리);
            if (numer != 0 || 시작 || 자리 == 1) { 힙[Referenca + 2 + dłujkosć++] = '0' + numer; 시작 = true; }
            Gódnota %= 자리; 자리 /= 10;
        }
        힙[Referenca + 1] = dłujkosć; return Referenca;
    }
    static int 정수해독(int Referenca) {
        if (!Objekt(Referenca, 1)) return 0;
        int dłujkosć = 힙[Referenca + 1], numer = 0, Gódnota = 0; boolean Negatiwny = false;
        if (dłujkosć > 0 && (힙[Referenca + 2] == '-' || 힙[Referenca + 2] == '+')) { Negatiwny = 힙[Referenca + 2] == '-'; numer++; }
        if (numer == dłujkosć) 실패("NumberFormatException");
        for (; numer < dłujkosć && !Zmólka; numer++) {
            int 숫자 = 힙[Referenca + 2 + numer] - '0';
            if (숫자 < 0 || 숫자 > 9 || Gódnota < -214748364 || Gódnota == -214748364 && 숫자 > (Negatiwny ? 8 : 7)) 실패("NumberFormatException");
            Gódnota = Gódnota * 10 - 숫자;
        }
        return Negatiwny ? Gódnota : -Gódnota;
    }
    static void 넣기(int Gódnota, int 형) {
        if (Zmólka) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Gódnota; 스택형[칸] = 형;
    }
    static int znamuško_minus(int 형) {
        if (Zmólka) return 0;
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
        int Gódnota = znamuško_minus(형); 지역값[틀 * 128 + 번호] = Gódnota; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Pozicija = 틀위치[틀];
        if (Pozicija < 함수시작[틀함수[틀]] || Pozicija >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Dataja[Pozicija];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Pśesunuś(int Pozicija) {
        int Funkcija = 틀함수[틀];
        if (Pozicija < 함수시작[Funkcija] || Pozicija >= 함수끝[Funkcija] || 경계[Pozicija] != Funkcija + 1) 실패("invalid branch target");
        else 틀위치[틀] = Pozicija;
    }
    static void 호출(int Funkcija) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int numer = 0; numer < 128; numer++) 지역형[다음 * 128 + numer] = 0;
        for (int numer = 함수인수수[Funkcija] - 1; numer >= 0; numer--) {
            지역값[다음 * 128 + numer] = znamuško_minus(함수인수형[Funkcija * 16 + numer]); 지역형[다음 * 128 + numer] = 함수인수형[Funkcija * 16 + numer];
        }
        틀 = 다음; 틀함수[틀] = Funkcija; 틀위치[틀] = 함수시작[Funkcija]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Gódnota = 형 == 0 ? 0 : znamuško_minus(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Gódnota, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int mě, int 형식, int 명령) {
        boolean Wudaśe = 말(소유, "java/io/FileOutputStream");
        int 종류 = Wudaśe ? 6 : 5;
        if (명령 == 183 && 말(mě, "<init>")) {
            boolean 이어 = false;
            if (Wudaśe && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = znamuško_minus(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = znamuško_minus(2), 흐름 = znamuško_minus(2);
            if (!Objekt(파일이름, 1) || !Objekt(흐름, 종류) || Zmólka) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int dłujkosć = 힙[파일이름 + 1];
            if (dłujkosć < 1 || dłujkosć > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < dłujkosć; 칸++) {
                int Gódnota = 힙[파일이름 + 2 + 칸];
                if (Gódnota < 1 || Gódnota > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Gódnota;
            }
            흐름파일이름[dłujkosć] = 0;
            int 서술자 = Wužywaŕ.파일서술자열기(흐름파일이름, Wudaśe ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (명령 != 182) { 실패("invalid file stream invocation"); return; }
        int Akcija = -1, Gódnota = 0;
        if (말(mě, "close") && 말(형식, "()V")) Akcija = 0;
        if (!Wudaśe && 말(mě, "read") && 말(형식, "()I")) Akcija = 1;
        if (Wudaśe && 말(mě, "write") && 말(형식, "(I)V")) { Akcija = 2; Gódnota = znamuško_minus(1); }
        if (Akcija < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = znamuško_minus(2);
        if (!Objekt(흐름, 종류) || Zmólka) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Akcija == 0) {
            if (서술자 >= 0 && Wužywaŕ.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Akcija == 1) {
            int wuslědk = Wužywaŕ.파일한바이트읽기(서술자);
            if (wuslědk < -1) 실패("IOException: read failed"); else 넣기(wuslědk, 1);
        } else if (Wužywaŕ.파일한바이트쓰기(서술자, Gódnota) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int 명령) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), mě = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Zmólka) return;
        if (같은말(소유, 클래스명)) {
            if (명령 != 184) { 실패("only static user methods are supported"); return; }
            for (int numer = 0; numer < 함수수; numer++) if (같은말(mě, 함수명[numer]) && 같은말(형식, 함수형[numer])) {
                if ((함수권한[numer] & 8) == 0) 실패("method is not static"); else 호출(numer);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, mě, 형식, 명령); return;
        }
        if (명령 == 184 && 말(소유, "java/lang/Integer") && 말(mě, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(znamuško_minus(2)), 1); return;
        }
        if (명령 == 182 && 말(소유, "java/io/PrintStream") && (말(mě, "println") || 말(mě, "print"))) {
            int 형 = 0, Gódnota = 0;
            if (말(형식, "(I)V")) { 형 = 1; Gódnota = znamuško_minus(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Gódnota = znamuško_minus(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Gódnota = znamuško_minus(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Gódnota = znamuško_minus(2); }
            else if (!말(형식, "()V") || !말(mě, "println")) 실패("unsupported print descriptor");
            if (znamuško_minus(2) != -1) 실패("invalid PrintStream receiver");
            if (Zmólka) return;
            if (형 == 1) 자바도구.수쓰기(Gódnota);
            if (형 == 2) Wužywaŕ.쓰기(Gódnota == 0 ? "false" : "true");
            if (형 == 3) Wužywaŕ.문자쓰기(Gódnota & 65535);
            if (형 == 4) 글쓰기(Gódnota);
            if (말(mě, "println")) Wužywaŕ.문자쓰기(10);
            return;
        }
        if (명령 == 182 && 말(소유, "java/lang/String")) {
            if (말(mě, "length") && 말(형식, "()I")) {
                int Referenca = znamuško_minus(2); if (Objekt(Referenca, 1)) 넣기(힙[Referenca + 1], 1); return;
            }
            if (말(mě, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = znamuško_minus(1), Referenca = znamuško_minus(2);
                if (Objekt(Referenca, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referenca + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Referenca + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (명령 == 183 && 말(mě, "<init>") && 말(형식, "()V")) { Objekt(znamuško_minus(2), 4); return; }
            if (명령 == 182 && 말(mě, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referenca = znamuško_minus(2); if (Objekt(Referenca, 4)) 넣기(힙[Referenca + 2] == 0 ? 호스트문자("") : 힙[Referenca + 2], 2); return;
            }
            if (명령 == 182 && 말(mě, "append")) {
                int 글 = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) 글 = 수문자(znamuško_minus(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) 글 = 호스트문자(znamuško_minus(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Gódnota = znamuško_minus(1); 글 = 할당(1, 1); if (!Zmólka) 힙[글 + 2] = Gódnota & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { 글 = znamuško_minus(2); if (글 == 0) 글 = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Referenca = znamuško_minus(2); if (!Objekt(Referenca, 4) || !Objekt(글, 1)) return;
                int 앞 = 힙[Referenca + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[글 + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Zmólka) return;
                for (int numer = 0; numer < 앞길이; numer++) 힙[새글 + 2 + numer] = 힙[앞 + 2 + numer];
                for (int numer = 0; numer < 뒤길이; numer++) 힙[새글 + 2 + 앞길이 + numer] = 힙[글 + 2 + numer];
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
        while (틀 >= 0 && !Zmólka) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int 시작 = 틀위치[틀], Gódnota = 명바();
            if (Zmólka) break;
            if (Gódnota == 0) continue;
            if (Gódnota == 1) { 넣기(0, 2); continue; }
            if (Gódnota >= 2 && Gódnota <= 8) { 넣기(Gódnota - 3, 1); continue; }
            if (Gódnota == 16) { 넣기((byte)명바(), 1); continue; }
            if (Gódnota == 17) { 넣기((short)명짧(), 1); continue; }
            if (Gódnota == 18 || Gódnota == 19) {
                int numer = Gódnota == 18 ? 명바() : 명짧();
                if (numer <= 0 || numer >= 상수수) 실패("invalid ldc constant");
                else if (상종류[numer] == 3) 넣기(상가[numer], 1);
                else if (상종류[numer] == 8) 넣기(상문자(상가[numer]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Gódnota == 21 || Gódnota == 25) { 지역읽기(명바(), Gódnota == 21 ? 1 : 2); continue; }
            if (Gódnota >= 26 && Gódnota <= 29) { 지역읽기(Gódnota - 26, 1); continue; }
            if (Gódnota >= 42 && Gódnota <= 45) { 지역읽기(Gódnota - 42, 2); continue; }
            if (Gódnota == 54 || Gódnota == 58) { 지역쓰기(명바(), Gódnota == 54 ? 1 : 2); continue; }
            if (Gódnota >= 59 && Gódnota <= 62) { 지역쓰기(Gódnota - 59, 1); continue; }
            if (Gódnota >= 75 && Gódnota <= 78) { 지역쓰기(Gódnota - 75, 2); continue; }
            if (Gódnota == 46 || Gódnota == 50) {
                int 첨자 = znamuško_minus(1), Referenca = znamuško_minus(2), 칸 = 배열칸(Referenca, 첨자, Gódnota == 46 ? 2 : 3);
                if (!Zmólka) 넣기(힙[칸], Gódnota == 46 ? 1 : 2); continue;
            }
            if (Gódnota == 79 || Gódnota == 83) {
                int 원소 = znamuško_minus(Gódnota == 79 ? 1 : 2), 첨자 = znamuško_minus(1), Referenca = znamuško_minus(2), 칸 = 배열칸(Referenca, 첨자, Gódnota == 79 ? 2 : 3);
                if (Gódnota == 83 && 원소 != 0) Objekt(원소, 1);
                if (!Zmólka) 힙[칸] = 원소; continue;
            }
            if (Gódnota == 87) { znamuško_minus(0); continue; }
            if (Gódnota == 89) { int 가 = znamuško_minus(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Gódnota == 95) { int 가 = znamuško_minus(0), 가형 = 반환형, 나 = znamuško_minus(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Gódnota == 96 || Gódnota == 100 || Gódnota == 104 || Gódnota == 108 || Gódnota == 112 || Gódnota == 120
                || Gódnota == 122 || Gódnota == 124 || Gódnota == 126 || Gódnota == 128 || Gódnota == 130) {
                int 나 = znamuško_minus(1), 가 = znamuško_minus(1), wuslědk = 0;
                if ((Gódnota == 108 || Gódnota == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Gódnota == 96) wuslědk = 가 + 나;
                if (Gódnota == 100) wuslědk = 가 - 나;
                if (Gódnota == 104) wuslědk = 가 * 나;
                if (Gódnota == 108) wuslědk = 가 / 나;
                if (Gódnota == 112) wuslědk = 가 % 나;
                if (Gódnota == 120) wuslědk = 가 << 나;
                if (Gódnota == 122) wuslědk = 가 >> 나;
                if (Gódnota == 124) wuslědk = 가 >>> 나;
                if (Gódnota == 126) wuslědk = 가 & 나;
                if (Gódnota == 128) wuslědk = 가 | 나;
                if (Gódnota == 130) wuslědk = 가 ^ 나;
                넣기(wuslědk, 1); continue;
            }
            if (Gódnota == 116) { 넣기(-znamuško_minus(1), 1); continue; }
            if (Gódnota == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(znamuško_minus(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Gódnota >= 145 && Gódnota <= 147) {
                int numer = znamuško_minus(1); 넣기(Gódnota == 145 ? (byte)numer : Gódnota == 146 ? (char)numer : (short)numer, 1); continue;
            }
            if (Gódnota >= 153 && Gódnota <= 167 || Gódnota == 198 || Gódnota == 199) {
                int 목적 = 시작 + (short)명짧(); boolean 갈까 = Gódnota == 167;
                if (Gódnota >= 153 && Gódnota <= 158) {
                    int numer = znamuško_minus(1); 갈까 = Gódnota == 153 ? numer == 0 : Gódnota == 154 ? numer != 0 : Gódnota == 155 ? numer < 0 : Gódnota == 156 ? numer >= 0 : Gódnota == 157 ? numer > 0 : numer <= 0;
                } else if (Gódnota >= 159 && Gódnota <= 166) {
                    int 나 = znamuško_minus(Gódnota >= 165 ? 2 : 1), 가 = znamuško_minus(Gódnota >= 165 ? 2 : 1);
                    갈까 = Gódnota == 159 || Gódnota == 165 ? 가 == 나 : Gódnota == 160 || Gódnota == 166 ? 가 != 나 : Gódnota == 161 ? 가 < 나 : Gódnota == 162 ? 가 >= 나 : Gódnota == 163 ? 가 > 나 : 가 <= 나;
                } else if (Gódnota == 198 || Gódnota == 199) { int numer = znamuško_minus(2); 갈까 = Gódnota == 198 ? numer == 0 : numer != 0; }
                if (갈까) Pśesunuś(목적); continue;
            }
            if (Gódnota == 172 || Gódnota == 176 || Gódnota == 177) { 반환(Gódnota == 172 ? 1 : Gódnota == 176 ? 2 : 0); continue; }
            if (Gódnota == 178) {
                int numer = 명짧(); if (!상검사(numer, 9)) continue;
                if (!말(클래스문자(상가[numer]), "java/lang/System") || !말(참조이름(상나[numer]), "out")
                    || !말(참조형식(상나[numer]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Gódnota == 182 || Gódnota == 183 || Gódnota == 184) { 함수호출(명짧(), Gódnota); continue; }
            if (Gódnota == 187) {
                int mě = 클래스문자(명짧());
                if (말(mě, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(mě, "java/io/FileInputStream") || 말(mě, "java/io/FileOutputStream")) {
                    int Referenca = 할당(말(mě, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Zmólka) { 힙[Referenca + 2] = -1; 넣기(Referenca, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Gódnota == 188 || Gódnota == 189) {
                if (Gódnota == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int dłujkosć = znamuško_minus(1); 넣기(할당(Gódnota == 188 ? 2 : 3, dłujkosć), 2); continue;
            }
            if (Gódnota == 190) {
                int Referenca = znamuško_minus(2);
                if (Referenca < 1 || Referenca >= 힙끝 - 1 || (힙[Referenca] != 2 && 힙[Referenca] != 3)) 실패("null or invalid array");
                else 넣기(힙[Referenca + 1], 1); continue;
            }
            if (Gódnota == 192) {
                int mě = 클래스문자(명짧()), Referenca = znamuško_minus(2);
                if (!말(mě, "java/lang/String")) 실패("unsupported checkcast");
                else if (Referenca != 0) Objekt(Referenca, 1);
                넣기(Referenca, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int 시작() {
        if (Wužywaŕ.인수개수() == 1 && 자바도구.같음(Wužywaŕ.인수(0), "-version")) {
            Wužywaŕ.쓰기("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Wužywaŕ.인수개수() < 1) { Wužywaŕ.쓰기("Usage: java CLASS [ARGS]\n"); return 2; }
        int dłujkosć = 자바도구.mě(Mě_dataje, Wužywaŕ.인수(0));
        if (dłujkosć < 1 || dłujkosć > 57) { Wužywaŕ.쓰기("java: invalid class name\n"); return 2; }
        Mě_dataje[dłujkosć] = '.'; Mě_dataje[dłujkosć + 1] = 'c'; Mě_dataje[dłujkosć + 2] = 'l'; Mě_dataje[dłujkosć + 3] = 'a'; Mě_dataje[dłujkosć + 4] = 's'; Mě_dataje[dłujkosć + 5] = 's';
        Wjelikosć_byte = Wužywaŕ.파일읽기(Mě_dataje, Dataja);
        if (Wjelikosć_byte < 0) { Wužywaŕ.쓰기("java: cannot read class: "); 자바도구.수쓰기(Wjelikosć_byte); Wužywaŕ.문자쓰기(10); return 1; }
        클래스읽기(); if (Zmólka) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Zmólka && 힙[문자이름 + 1] != dłujkosć) 실패("class name does not match file");
        for (int numer = 0; numer < dłujkosć && !Zmólka; numer++) if (힙[문자이름 + 2 + numer] != Mě_dataje[numer]) 실패("class name does not match file");
        int 진입 = -1;
        for (int numer = 0; numer < 함수수; numer++) if (말(함수명[numer], "main") && 말(함수형[numer], "([Ljava/lang/String;)V") && (함수권한[numer] & 9) == 9) 진입 = numer;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Zmólka) return 1;
        int 인수 = 할당(3, Wužywaŕ.인수개수() - 1);
        for (int numer = 1; numer < Wužywaŕ.인수개수() && !Zmólka; numer++) 힙[인수 + 1 + numer] = 호스트문자(Wužywaŕ.인수(numer));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Zmólka ? 1 : 0;
    }
}
