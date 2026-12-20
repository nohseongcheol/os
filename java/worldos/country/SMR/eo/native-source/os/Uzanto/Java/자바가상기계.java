// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Dosiero/스택/Referenco/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Dosiero = new int[16384], Dosiernomo = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Amplekso, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean eraro;

    static void malsukceso(String 말) {
        if (!eraro) { Uzanto.Skribo("JVM error: "); Uzanto.Skribo(말); Uzanto.문자쓰기(10); }
        eraro = true;
    }
    static boolean 범위(int Ruli, int longo) { return Ruli >= 0 && longo >= 0 && Ruli <= Amplekso - longo; }
    static int bitoko() {
        if (!범위(읽기위치, 1)) { malsukceso("truncated class file"); return 0; }
        return Dosiero[읽기위치++];
    }
    static int 짧은수() { return bitoko() << 8 | bitoko(); }
    static int entjero() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longo) { if (!범위(읽기위치, longo)) malsukceso("invalid attribute size"); else 읽기위치 += longo; }
    static boolean 상검사(int nombro, int 종류) {
        if (nombro <= 0 || nombro >= 상수수 || 상종류[nombro] != 종류) { malsukceso("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Ruli, int longo, String 말) {
        if (!범위(Ruli, longo) || longo != 말.length()) return false;
        for (int nombro = 0; nombro < longo; nombro++) if (Dosiero[Ruli + nombro] != 말.charAt(nombro)) return false;
        return true;
    }
    static boolean 말(int konstanto, String 말) { return 상검사(konstanto, 1) && 구간(상가[konstanto], 상나[konstanto], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nombro = 0; nombro < 상나[가]; nombro++) if (Dosiero[상가[가] + nombro] != Dosiero[상가[나] + nombro]) return false;
        return true;
    }
    static int 클래스문자(int nombro) { return 상검사(nombro, 7) && 상검사(상가[nombro], 1) ? 상가[nombro] : 0; }
    static int 참조이름(int nombro) { return 상검사(nombro, 12) && 상검사(상가[nombro], 1) ? 상가[nombro] : 0; }
    static int 참조형식(int nombro) { return 상검사(nombro, 12) && 상검사(상나[nombro], 1) ? 상나[nombro] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { malsukceso("invalid descriptor"); return 0; }
        int Valoro = bitoko();
        if (Valoro == 'V' && 빈형) return 0;
        if (Valoro == 'I' || Valoro == 'B' || Valoro == 'C' || Valoro == 'S' || Valoro == 'Z') return 1;
        if (Valoro == '[') { 서술형(끝, false); return 2; }
        if (Valoro == 'L') {
            int Ruli = 읽기위치;
            while (읽기위치 < 끝 && Dosiero[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Ruli) malsukceso("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        malsukceso("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int funkcio) {
        int 이전 = 읽기위치, nombro = 함수형[funkcio];
        if (!상검사(nombro, 1)) return;
        읽기위치 = 상가[nombro]; int 끝 = 읽기위치 + 상나[nombro];
        if (bitoko() != '(') malsukceso("invalid method descriptor");
        int 개수 = 0;
        while (!eraro && 읽기위치 < 끝 && Dosiero[읽기위치] != ')') {
            if (개수 == 16) { malsukceso("too many method arguments"); break; }
            함수인수형[funkcio * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || bitoko() != ')') malsukceso("invalid method descriptor");
        함수반환[funkcio] = 서술형(끝, true); 함수인수수[funkcio] = 개수;
        if (읽기위치 != 끝) malsukceso("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int nombro = 0; nombro < 개수 && !eraro; nombro++) { 상검사(짧은수(), 1); 건너(entjero()); }
    }
    static int 명령길이(int Valoro) {
        if (Valoro == 16 || Valoro == 18 || Valoro == 21 || Valoro == 25 || Valoro == 54 || Valoro == 58 || Valoro == 188) return 2;
        if (Valoro == 17 || Valoro == 19 || Valoro == 132 || Valoro >= 153 && Valoro <= 167
            || Valoro >= 178 && Valoro <= 184 || Valoro == 187 || Valoro == 189 || Valoro == 192 || Valoro == 198 || Valoro == 199) return 3;
        if (Valoro >= 0 && Valoro <= 8 || Valoro >= 26 && Valoro <= 29 || Valoro >= 42 && Valoro <= 46 || Valoro == 50
            || Valoro >= 59 && Valoro <= 62 || Valoro >= 75 && Valoro <= 79 || Valoro == 83 || Valoro == 87 || Valoro == 89 || Valoro == 95
            || Valoro == 96 || Valoro == 100 || Valoro == 104 || Valoro == 108 || Valoro == 112 || Valoro == 116
            || Valoro == 120 || Valoro == 122 || Valoro == 124 || Valoro == 126 || Valoro == 128 || Valoro == 130
            || Valoro >= 145 && Valoro <= 147 || Valoro == 172 || Valoro == 176 || Valoro == 177 || Valoro == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (entjero() != 0xcafebabe) malsukceso("not a class file");
        int 부판 = 짧은수(), versio = 짧은수();
        if (versio < 45 || versio > 52 || 부판 != 0) malsukceso("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { malsukceso("constant pool limit (511)"); return; }
        for (int nombro = 1; nombro < 상수수 && !eraro; nombro++) {
            int 종류 = bitoko(); 상종류[nombro] = 종류;
            if (종류 == 1) { 상나[nombro] = 짧은수(); 상가[nombro] = 읽기위치; 건너(상나[nombro]); }
            else if (종류 == 3) 상가[nombro] = entjero();
            else if (종류 == 7 || 종류 == 8) 상가[nombro] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nombro] = 짧은수(); 상나[nombro] = 짧은수(); }
            else malsukceso("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) malsukceso("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) malsukceso("inheritance unsupported");
        if (짧은수() != 0) malsukceso("interfaces unsupported");
        if (짧은수() != 0) malsukceso("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { malsukceso("method count limit (32)"); return; }
        for (int nombro = 0; nombro < 함수수 && !eraro; nombro++) {
            함수권한[nombro] = 짧은수(); 함수명[nombro] = 짧은수(); 함수형[nombro] = 짧은수();
            상검사(함수명[nombro], 1); 서술읽기(nombro);
            if ((함수권한[nombro] & (0x100 | 0x400 | 0x20)) != 0) malsukceso("native, abstract and synchronized methods unsupported");
            if ((함수권한[nombro] & 8) == 0 && !말(함수명[nombro], "<init>")) malsukceso("instance methods unsupported");
            if (말(함수명[nombro], "<clinit>")) malsukceso("class initializers unsupported");
            for (int 앞 = 0; 앞 < nombro; 앞++) if (같은말(함수명[앞], 함수명[nombro]) && 같은말(함수형[앞], 함수형[nombro])) malsukceso("duplicate method");
            int 개수 = 짧은수();
            for (int Atributo = 0; Atributo < 개수 && !eraro; Atributo++) {
                int Nomo = 짧은수(), longo = entjero(), Ruli = 읽기위치;
                if (!범위(Ruli, longo)) { malsukceso("truncated method attribute"); break; }
                if (말(Nomo, "Code")) {
                    if (함수시작[nombro] != 0) malsukceso("duplicate Code attribute");
                    함수스택[nombro] = 짧은수(); 함수지역[nombro] = 짧은수(); int 코드길이 = entjero();
                    if (함수스택[nombro] > 128 || 함수지역[nombro] > 128 || 함수지역[nombro] < 함수인수수[nombro]
                        || 코드길이 < 1 || 코드길이 > 8192) malsukceso("method memory limits exceeded");
                    함수시작[nombro] = 읽기위치; 건너(코드길이); 함수끝[nombro] = 읽기위치;
                    if (짧은수() != 0) malsukceso("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Ruli + longo) malsukceso("Code attribute size mismatch");
                } else 건너(longo);
            }
            if (함수시작[nombro] == 0) malsukceso("missing Code attribute");
            int 칸 = 함수시작[nombro];
            while (칸 < 함수끝[nombro] && !eraro) {
                int longo = 명령길이(Dosiero[칸]);
                if (longo == 0 || longo > 함수끝[nombro] - 칸) { malsukceso("unsupported or truncated bytecode"); break; }
                경계[칸] = nombro + 1; 칸 += longo;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nombro];
            while (칸 < 함수끝[nombro] && !eraro) {
                int Valoro = Dosiero[칸];
                if (Valoro >= 153 && Valoro <= 167 || Valoro == 198 || Valoro == 199) {
                    int 목적 = 칸 + (short)(Dosiero[칸 + 1] << 8 | Dosiero[칸 + 2]);
                    if (목적 < 함수시작[nombro] || 목적 >= 함수끝[nombro] || 경계[목적] != nombro + 1) malsukceso("invalid branch target");
                }
                칸 += 명령길이(Valoro);
            }
        }
        if (!eraro) 속성건너();
        if (읽기위치 != Amplekso) malsukceso("extra class file data");
    }
    static int 할당(int 종류, int longo) {
        if (longo < 0 || longo > 힙.length - 힙끝 - 2) { malsukceso("object heap exhausted or negative array size"); return 0; }
        int Referenco = 힙끝; 힙끝 += longo + 2; 힙[Referenco] = 종류; 힙[Referenco + 1] = longo;
        return Referenco;
    }
    static boolean Objekto(int Referenco, int 종류) {
        if (Referenco < 1 || Referenco >= 힙끝 - 1 || 힙[Referenco] != 종류) { malsukceso("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int indekso) {
        if (!상검사(indekso, 1)) return 0;
        if (문자열참조[indekso] != 0) return 문자열참조[indekso];
        int Referenco = 할당(1, 상나[indekso]); if (eraro) return 0;
        int 끝 = 상가[indekso] + 상나[indekso], nombro = 상가[indekso], longo = 0;
        while (nombro < 끝 && !eraro) {
            int Valoro = Dosiero[nombro++];
            if (Valoro == 0) malsukceso("invalid modified UTF-8");
            else if (Valoro >= 192 && Valoro <= 223 && nombro < 끝) {
                int Antaŭen = Dosiero[nombro++];
                if ((Antaŭen & 192) != 128) malsukceso("invalid modified UTF-8");
                Valoro = (Valoro & 31) << 6 | Antaŭen & 63;
                if (Valoro != 0 && Valoro < 128) malsukceso("overlong modified UTF-8");
            } else if (Valoro >= 224 && Valoro <= 239 && nombro + 1 < 끝) {
                int 가 = Dosiero[nombro++], 나 = Dosiero[nombro++];
                if ((가 & 192) != 128 || (나 & 192) != 128) malsukceso("invalid modified UTF-8");
                Valoro = (Valoro & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valoro < 2048) malsukceso("overlong modified UTF-8");
            } else if (Valoro >= 128) malsukceso("invalid modified UTF-8");
            힙[Referenco + 2 + longo++] = Valoro;
        }
        힙[Referenco + 1] = longo; 문자열참조[indekso] = Referenco; return Referenco;
    }
    static int 호스트문자(String Valoro) {
        int Referenco = 할당(1, Valoro.length()); if (eraro) return 0;
        for (int nombro = 0; nombro < Valoro.length(); nombro++) 힙[Referenco + 2 + nombro] = Valoro.charAt(nombro);
        return Referenco;
    }
    static void 글쓰기(int Referenco) {
        if (Referenco == 0) { Uzanto.Skribo("null"); return; }
        if (!Objekto(Referenco, 1)) return;
        for (int nombro = 0; nombro < 힙[Referenco + 1]; nombro++) Uzanto.문자쓰기(힙[Referenco + 2 + nombro]);
    }
    static int 수문자(int Valoro) {
        int Referenco = 할당(1, 11); if (eraro) return 0;
        int longo = 0;
        if (Valoro < 0) 힙[Referenco + 2 + longo++] = '-'; else Valoro = -Valoro;
        int 자리 = 1000000000; boolean Ruli = false;
        while (자리 != 0) {
            int nombro = -(Valoro / 자리);
            if (nombro != 0 || Ruli || 자리 == 1) { 힙[Referenco + 2 + longo++] = '0' + nombro; Ruli = true; }
            Valoro %= 자리; 자리 /= 10;
        }
        힙[Referenco + 1] = longo; return Referenco;
    }
    static int 정수해독(int Referenco) {
        if (!Objekto(Referenco, 1)) return 0;
        int longo = 힙[Referenco + 1], nombro = 0, Valoro = 0; boolean Negativa = false;
        if (longo > 0 && (힙[Referenco + 2] == '-' || 힙[Referenco + 2] == '+')) { Negativa = 힙[Referenco + 2] == '-'; nombro++; }
        if (nombro == longo) malsukceso("NumberFormatException");
        for (; nombro < longo && !eraro; nombro++) {
            int 숫자 = 힙[Referenco + 2 + nombro] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valoro < -214748364 || Valoro == -214748364 && 숫자 > (Negativa ? 8 : 7)) malsukceso("NumberFormatException");
            Valoro = Valoro * 10 - 숫자;
        }
        return Negativa ? Valoro : -Valoro;
    }
    static void 넣기(int Valoro, int 형) {
        if (eraro) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { malsukceso("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valoro; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (eraro) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { malsukceso("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) malsukceso("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int indekso, int 형) {
        if (indekso >= 함수지역[틀함수[틀]] || indekso < 0 || 지역형[틀 * 128 + indekso] != 형) { malsukceso("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + indekso], 형);
    }
    static void 지역쓰기(int indekso, int 형) {
        if (indekso >= 함수지역[틀함수[틀]] || indekso < 0) { malsukceso("local index out of range"); return; }
        int Valoro = 빼기(형); 지역값[틀 * 128 + indekso] = Valoro; 지역형[틀 * 128 + indekso] = 형;
    }
    static int 명바() {
        int pozicio = 틀위치[틀];
        if (pozicio < 함수시작[틀함수[틀]] || pozicio >= 함수끝[틀함수[틀]]) { malsukceso("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Dosiero[pozicio];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Movi(int pozicio) {
        int funkcio = 틀함수[틀];
        if (pozicio < 함수시작[funkcio] || pozicio >= 함수끝[funkcio] || 경계[pozicio] != funkcio + 1) malsukceso("invalid branch target");
        else 틀위치[틀] = pozicio;
    }
    static void 호출(int funkcio) {
        if (틀 == 31) { malsukceso("call stack limit (32)"); return; }
        int Antaŭen = 틀 + 1;
        for (int nombro = 0; nombro < 128; nombro++) 지역형[Antaŭen * 128 + nombro] = 0;
        for (int nombro = 함수인수수[funkcio] - 1; nombro >= 0; nombro--) {
            지역값[Antaŭen * 128 + nombro] = 빼기(함수인수형[funkcio * 16 + nombro]); 지역형[Antaŭen * 128 + nombro] = 함수인수형[funkcio * 16 + nombro];
        }
        틀 = Antaŭen; 틀함수[틀] = funkcio; 틀위치[틀] = 함수시작[funkcio]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { malsukceso("return type mismatch"); return; }
        int Valoro = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valoro, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nomo, int 형식, int Komando) {
        boolean Eligo = 말(소유, "java/io/FileOutputStream");
        int 종류 = Eligo ? 6 : 5;
        if (Komando == 183 && 말(Nomo, "<init>")) {
            boolean 이어 = false;
            if (Eligo && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { malsukceso("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!Objekto(파일이름, 1) || !Objekto(흐름, 종류) || eraro) return;
            if (힙[흐름 + 3] != 0) { malsukceso("file stream already initialized"); return; }
            int longo = 힙[파일이름 + 1];
            if (longo < 1 || longo > 63) { malsukceso("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longo; 칸++) {
                int Valoro = 힙[파일이름 + 2 + 칸];
                if (Valoro < 1 || Valoro > 127) { malsukceso("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valoro;
            }
            흐름파일이름[longo] = 0;
            int 서술자 = Uzanto.파일서술자열기(흐름파일이름, Eligo ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { malsukceso("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Komando != 182) { malsukceso("invalid file stream invocation"); return; }
        int Ago = -1, Valoro = 0;
        if (말(Nomo, "close") && 말(형식, "()V")) Ago = 0;
        if (!Eligo && 말(Nomo, "read") && 말(형식, "()I")) Ago = 1;
        if (Eligo && 말(Nomo, "write") && 말(형식, "(I)V")) { Ago = 2; Valoro = 빼기(1); }
        if (Ago < 0) { malsukceso("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!Objekto(흐름, 종류) || eraro) return;
        if (힙[흐름 + 3] == 0) { malsukceso("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Ago == 0) {
            if (서술자 >= 0 && Uzanto.파일서술자닫기(서술자) < 0) malsukceso("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { malsukceso("IOException: stream closed"); return; }
        if (Ago == 1) {
            int rezulto = Uzanto.파일한바이트읽기(서술자);
            if (rezulto < -1) malsukceso("IOException: read failed"); else 넣기(rezulto, 1);
        } else if (Uzanto.파일한바이트쓰기(서술자, Valoro) != 1) malsukceso("IOException: write failed");
    }
    static void 함수호출(int indekso, int Komando) {
        if (!상검사(indekso, 10)) return;
        int 소유 = 클래스문자(상가[indekso]), Nomo = 참조이름(상나[indekso]), 형식 = 참조형식(상나[indekso]);
        if (eraro) return;
        if (같은말(소유, 클래스명)) {
            if (Komando != 184) { malsukceso("only static user methods are supported"); return; }
            for (int nombro = 0; nombro < 함수수; nombro++) if (같은말(Nomo, 함수명[nombro]) && 같은말(형식, 함수형[nombro])) {
                if ((함수권한[nombro] & 8) == 0) malsukceso("method is not static"); else 호출(nombro);
                return;
            }
            malsukceso("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nomo, 형식, Komando); return;
        }
        if (Komando == 184 && 말(소유, "java/lang/Integer") && 말(Nomo, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Komando == 182 && 말(소유, "java/io/PrintStream") && (말(Nomo, "println") || 말(Nomo, "print"))) {
            int 형 = 0, Valoro = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valoro = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valoro = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valoro = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valoro = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nomo, "println")) malsukceso("unsupported print descriptor");
            if (빼기(2) != -1) malsukceso("invalid PrintStream receiver");
            if (eraro) return;
            if (형 == 1) 자바도구.수쓰기(Valoro);
            if (형 == 2) Uzanto.Skribo(Valoro == 0 ? "false" : "true");
            if (형 == 3) Uzanto.문자쓰기(Valoro & 65535);
            if (형 == 4) 글쓰기(Valoro);
            if (말(Nomo, "println")) Uzanto.문자쓰기(10);
            return;
        }
        if (Komando == 182 && 말(소유, "java/lang/String")) {
            if (말(Nomo, "length") && 말(형식, "()I")) {
                int Referenco = 빼기(2); if (Objekto(Referenco, 1)) 넣기(힙[Referenco + 1], 1); return;
            }
            if (말(Nomo, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), Referenco = 빼기(2);
                if (Objekto(Referenco, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referenco + 1]) malsukceso("StringIndexOutOfBoundsException"); else 넣기(힙[Referenco + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Komando == 183 && 말(Nomo, "<init>") && 말(형식, "()V")) { Objekto(빼기(2), 4); return; }
            if (Komando == 182 && 말(Nomo, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referenco = 빼기(2); if (Objekto(Referenco, 4)) 넣기(힙[Referenco + 2] == 0 ? 호스트문자("") : 힙[Referenco + 2], 2); return;
            }
            if (Komando == 182 && 말(Nomo, "append")) {
                int Teksto = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Teksto = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Teksto = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valoro = 빼기(1); Teksto = 할당(1, 1); if (!eraro) 힙[Teksto + 2] = Valoro & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Teksto = 빼기(2); if (Teksto == 0) Teksto = 호스트문자("null"); }
                else { malsukceso("unsupported StringBuilder append"); return; }
                int Referenco = 빼기(2); if (!Objekto(Referenco, 4) || !Objekto(Teksto, 1)) return;
                int 앞 = 힙[Referenco + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Teksto + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (eraro) return;
                for (int nombro = 0; nombro < 앞길이; nombro++) 힙[새글 + 2 + nombro] = 힙[앞 + 2 + nombro];
                for (int nombro = 0; nombro < 뒤길이; nombro++) 힙[새글 + 2 + 앞길이 + nombro] = 힙[Teksto + 2 + nombro];
                힙[Referenco + 2] = 새글; 넣기(Referenco, 2); return;
            }
        }
        malsukceso("unsupported library method");
    }
    static int 배열칸(int Referenco, int 첨자, int 형) {
        if (!Objekto(Referenco, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Referenco + 1]) { malsukceso("ArrayIndexOutOfBoundsException"); return 0; }
        return Referenco + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !eraro) {
            if (--남음 == 0) { malsukceso("instruction limit (500000)"); break; }
            int Ruli = 틀위치[틀], Valoro = 명바();
            if (eraro) break;
            if (Valoro == 0) continue;
            if (Valoro == 1) { 넣기(0, 2); continue; }
            if (Valoro >= 2 && Valoro <= 8) { 넣기(Valoro - 3, 1); continue; }
            if (Valoro == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valoro == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valoro == 18 || Valoro == 19) {
                int nombro = Valoro == 18 ? 명바() : 명짧();
                if (nombro <= 0 || nombro >= 상수수) malsukceso("invalid ldc constant");
                else if (상종류[nombro] == 3) 넣기(상가[nombro], 1);
                else if (상종류[nombro] == 8) 넣기(상문자(상가[nombro]), 2);
                else malsukceso("unsupported ldc constant");
                continue;
            }
            if (Valoro == 21 || Valoro == 25) { 지역읽기(명바(), Valoro == 21 ? 1 : 2); continue; }
            if (Valoro >= 26 && Valoro <= 29) { 지역읽기(Valoro - 26, 1); continue; }
            if (Valoro >= 42 && Valoro <= 45) { 지역읽기(Valoro - 42, 2); continue; }
            if (Valoro == 54 || Valoro == 58) { 지역쓰기(명바(), Valoro == 54 ? 1 : 2); continue; }
            if (Valoro >= 59 && Valoro <= 62) { 지역쓰기(Valoro - 59, 1); continue; }
            if (Valoro >= 75 && Valoro <= 78) { 지역쓰기(Valoro - 75, 2); continue; }
            if (Valoro == 46 || Valoro == 50) {
                int 첨자 = 빼기(1), Referenco = 빼기(2), 칸 = 배열칸(Referenco, 첨자, Valoro == 46 ? 2 : 3);
                if (!eraro) 넣기(힙[칸], Valoro == 46 ? 1 : 2); continue;
            }
            if (Valoro == 79 || Valoro == 83) {
                int 원소 = 빼기(Valoro == 79 ? 1 : 2), 첨자 = 빼기(1), Referenco = 빼기(2), 칸 = 배열칸(Referenco, 첨자, Valoro == 79 ? 2 : 3);
                if (Valoro == 83 && 원소 != 0) Objekto(원소, 1);
                if (!eraro) 힙[칸] = 원소; continue;
            }
            if (Valoro == 87) { 빼기(0); continue; }
            if (Valoro == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valoro == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valoro == 96 || Valoro == 100 || Valoro == 104 || Valoro == 108 || Valoro == 112 || Valoro == 120
                || Valoro == 122 || Valoro == 124 || Valoro == 126 || Valoro == 128 || Valoro == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), rezulto = 0;
                if ((Valoro == 108 || Valoro == 112) && 나 == 0) { malsukceso("ArithmeticException: / by zero"); continue; }
                if (Valoro == 96) rezulto = 가 + 나;
                if (Valoro == 100) rezulto = 가 - 나;
                if (Valoro == 104) rezulto = 가 * 나;
                if (Valoro == 108) rezulto = 가 / 나;
                if (Valoro == 112) rezulto = 가 % 나;
                if (Valoro == 120) rezulto = 가 << 나;
                if (Valoro == 122) rezulto = 가 >> 나;
                if (Valoro == 124) rezulto = 가 >>> 나;
                if (Valoro == 126) rezulto = 가 & 나;
                if (Valoro == 128) rezulto = 가 | 나;
                if (Valoro == 130) rezulto = 가 ^ 나;
                넣기(rezulto, 1); continue;
            }
            if (Valoro == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valoro == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valoro >= 145 && Valoro <= 147) {
                int nombro = 빼기(1); 넣기(Valoro == 145 ? (byte)nombro : Valoro == 146 ? (char)nombro : (short)nombro, 1); continue;
            }
            if (Valoro >= 153 && Valoro <= 167 || Valoro == 198 || Valoro == 199) {
                int 목적 = Ruli + (short)명짧(); boolean 갈까 = Valoro == 167;
                if (Valoro >= 153 && Valoro <= 158) {
                    int nombro = 빼기(1); 갈까 = Valoro == 153 ? nombro == 0 : Valoro == 154 ? nombro != 0 : Valoro == 155 ? nombro < 0 : Valoro == 156 ? nombro >= 0 : Valoro == 157 ? nombro > 0 : nombro <= 0;
                } else if (Valoro >= 159 && Valoro <= 166) {
                    int 나 = 빼기(Valoro >= 165 ? 2 : 1), 가 = 빼기(Valoro >= 165 ? 2 : 1);
                    갈까 = Valoro == 159 || Valoro == 165 ? 가 == 나 : Valoro == 160 || Valoro == 166 ? 가 != 나 : Valoro == 161 ? 가 < 나 : Valoro == 162 ? 가 >= 나 : Valoro == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valoro == 198 || Valoro == 199) { int nombro = 빼기(2); 갈까 = Valoro == 198 ? nombro == 0 : nombro != 0; }
                if (갈까) Movi(목적); continue;
            }
            if (Valoro == 172 || Valoro == 176 || Valoro == 177) { 반환(Valoro == 172 ? 1 : Valoro == 176 ? 2 : 0); continue; }
            if (Valoro == 178) {
                int nombro = 명짧(); if (!상검사(nombro, 9)) continue;
                if (!말(클래스문자(상가[nombro]), "java/lang/System") || !말(참조이름(상나[nombro]), "out")
                    || !말(참조형식(상나[nombro]), "Ljava/io/PrintStream;")) malsukceso("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valoro == 182 || Valoro == 183 || Valoro == 184) { 함수호출(명짧(), Valoro); continue; }
            if (Valoro == 187) {
                int Nomo = 클래스문자(명짧());
                if (말(Nomo, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nomo, "java/io/FileInputStream") || 말(Nomo, "java/io/FileOutputStream")) {
                    int Referenco = 할당(말(Nomo, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!eraro) { 힙[Referenco + 2] = -1; 넣기(Referenco, 2); }
                } else malsukceso("unsupported object construction");
                continue;
            }
            if (Valoro == 188 || Valoro == 189) {
                if (Valoro == 188) { if (명바() != 10) malsukceso("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) malsukceso("only String[] anewarray is supported");
                int longo = 빼기(1); 넣기(할당(Valoro == 188 ? 2 : 3, longo), 2); continue;
            }
            if (Valoro == 190) {
                int Referenco = 빼기(2);
                if (Referenco < 1 || Referenco >= 힙끝 - 1 || (힙[Referenco] != 2 && 힙[Referenco] != 3)) malsukceso("null or invalid array");
                else 넣기(힙[Referenco + 1], 1); continue;
            }
            if (Valoro == 192) {
                int Nomo = 클래스문자(명짧()), Referenco = 빼기(2);
                if (!말(Nomo, "java/lang/String")) malsukceso("unsupported checkcast");
                else if (Referenco != 0) Objekto(Referenco, 1);
                넣기(Referenco, 2); continue;
            }
            malsukceso("unsupported bytecode");
        }
    }
    public static int Ruli() {
        if (Uzanto.인수개수() == 1 && 자바도구.같음(Uzanto.Argumentoj(0), "-version")) {
            Uzanto.Skribo("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Uzanto.인수개수() < 1) { Uzanto.Skribo("Usage: java CLASS [ARGS]\n"); return 2; }
        int longo = 자바도구.Nomo(Dosiernomo, Uzanto.Argumentoj(0));
        if (longo < 1 || longo > 57) { Uzanto.Skribo("java: invalid class name\n"); return 2; }
        Dosiernomo[longo] = '.'; Dosiernomo[longo + 1] = 'c'; Dosiernomo[longo + 2] = 'l'; Dosiernomo[longo + 3] = 'a'; Dosiernomo[longo + 4] = 's'; Dosiernomo[longo + 5] = 's';
        Amplekso = Uzanto.파일읽기(Dosiernomo, Dosiero);
        if (Amplekso < 0) { Uzanto.Skribo("java: cannot read class: "); 자바도구.수쓰기(Amplekso); Uzanto.문자쓰기(10); return 1; }
        클래스읽기(); if (eraro) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!eraro && 힙[문자이름 + 1] != longo) malsukceso("class name does not match file");
        for (int nombro = 0; nombro < longo && !eraro; nombro++) if (힙[문자이름 + 2 + nombro] != Dosiernomo[nombro]) malsukceso("class name does not match file");
        int 진입 = -1;
        for (int nombro = 0; nombro < 함수수; nombro++) if (말(함수명[nombro], "main") && 말(함수형[nombro], "([Ljava/lang/String;)V") && (함수권한[nombro] & 9) == 9) 진입 = nombro;
        if (진입 < 0) malsukceso("public static void main(String[] args) required");
        if (eraro) return 1;
        int Argumentoj = 할당(3, Uzanto.인수개수() - 1);
        for (int nombro = 1; nombro < Uzanto.인수개수() && !eraro; nombro++) 힙[Argumentoj + 1 + nombro] = 호스트문자(Uzanto.Argumentoj(nombro));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argumentoj; 지역형[0] = 2;
        실행(); return eraro ? 1 : 0;
    }
}
