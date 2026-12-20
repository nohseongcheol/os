// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fichièr/스택/Referéncia/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fichièr = new int[16384], Nom_del_fichièr = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Talha, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean ERROR;

    static void 실패(String 말) {
        if (!ERROR) { Utilizaire.Escritura("JVM error: "); Utilizaire.Escritura(말); Utilizaire.문자쓰기(10); }
        ERROR = true;
    }
    static boolean 범위(int Executar_2, int longor) { return Executar_2 >= 0 && longor >= 0 && Executar_2 <= Talha - longor; }
    static int octets() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Fichièr[읽기위치++];
    }
    static int 짧은수() { return octets() << 8 | octets(); }
    static int nombre_entièr() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longor) { if (!범위(읽기위치, longor)) 실패("invalid attribute size"); else 읽기위치 += longor; }
    static boolean 상검사(int 수, int 종류) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Executar_2, int longor, String 말) {
        if (!범위(Executar_2, longor) || longor != 말.length()) return false;
        for (int 수 = 0; 수 < longor; 수++) if (Fichièr[Executar_2 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (Fichièr[상가[가] + 수] != Fichièr[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valor = octets();
        if (Valor == 'V' && 빈형) return 0;
        if (Valor == 'I' || Valor == 'B' || Valor == 'C' || Valor == 'S' || Valor == 'Z') return 1;
        if (Valor == '[') { 서술형(끝, false); return 2; }
        if (Valor == 'L') {
            int Executar_2 = 읽기위치;
            while (읽기위치 < 끝 && Fichièr[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Executar_2) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Foncion) {
        int 이전 = 읽기위치, 수 = 함수형[Foncion];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (octets() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!ERROR && 읽기위치 < 끝 && Fichièr[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Foncion * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || octets() != ')') 실패("invalid method descriptor");
        함수반환[Foncion] = 서술형(끝, true); 함수인수수[Foncion] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !ERROR; 수++) { 상검사(짧은수(), 1); 건너(nombre_entièr()); }
    }
    static int 명령길이(int Valor) {
        if (Valor == 16 || Valor == 18 || Valor == 21 || Valor == 25 || Valor == 54 || Valor == 58 || Valor == 188) return 2;
        if (Valor == 17 || Valor == 19 || Valor == 132 || Valor >= 153 && Valor <= 167
            || Valor >= 178 && Valor <= 184 || Valor == 187 || Valor == 189 || Valor == 192 || Valor == 198 || Valor == 199) return 3;
        if (Valor >= 0 && Valor <= 8 || Valor >= 26 && Valor <= 29 || Valor >= 42 && Valor <= 46 || Valor == 50
            || Valor >= 59 && Valor <= 62 || Valor >= 75 && Valor <= 79 || Valor == 83 || Valor == 87 || Valor == 89 || Valor == 95
            || Valor == 96 || Valor == 100 || Valor == 104 || Valor == 108 || Valor == 112 || Valor == 116
            || Valor == 120 || Valor == 122 || Valor == 124 || Valor == 126 || Valor == 128 || Valor == 130
            || Valor >= 145 && Valor <= 147 || Valor == 172 || Valor == 176 || Valor == 177 || Valor == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (nombre_entièr() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !ERROR; 수++) {
            int 종류 = octets(); 상종류[수] = 종류;
            if (종류 == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (종류 == 3) 상가[수] = nombre_entièr();
            else if (종류 == 7 || 종류 == 8) 상가[수] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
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
        for (int 수 = 0; 수 < 함수수 && !ERROR; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atribut = 0; Atribut < 개수 && !ERROR; Atribut++) {
                int Nom = 짧은수(), longor = nombre_entièr(), Executar_2 = 읽기위치;
                if (!범위(Executar_2, longor)) { 실패("truncated method attribute"); break; }
                if (말(Nom, "Code")) {
                    if (함수시작[수] != 0) 실패("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = nombre_entièr();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Executar_2 + longor) 실패("Code attribute size mismatch");
                } else 건너(longor);
            }
            if (함수시작[수] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !ERROR) {
                int longor = 명령길이(Fichièr[칸]);
                if (longor == 0 || longor > 함수끝[수] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += longor;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !ERROR) {
                int Valor = Fichièr[칸];
                if (Valor >= 153 && Valor <= 167 || Valor == 198 || Valor == 199) {
                    int 목적 = 칸 + (short)(Fichièr[칸 + 1] << 8 | Fichièr[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valor);
            }
        }
        if (!ERROR) 속성건너();
        if (읽기위치 != Talha) 실패("extra class file data");
    }
    static int 할당(int 종류, int longor) {
        if (longor < 0 || longor > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Referéncia = 힙끝; 힙끝 += longor + 2; 힙[Referéncia] = 종류; 힙[Referéncia + 1] = longor;
        return Referéncia;
    }
    static boolean 객체(int Referéncia, int 종류) {
        if (Referéncia < 1 || Referéncia >= 힙끝 - 1 || 힙[Referéncia] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Referéncia = 할당(1, 상나[번호]); if (ERROR) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], longor = 0;
        while (수 < 끝 && !ERROR) {
            int Valor = Fichièr[수++];
            if (Valor == 0) 실패("invalid modified UTF-8");
            else if (Valor >= 192 && Valor <= 223 && 수 < 끝) {
                int Següent = Fichièr[수++];
                if ((Següent & 192) != 128) 실패("invalid modified UTF-8");
                Valor = (Valor & 31) << 6 | Següent & 63;
                if (Valor != 0 && Valor < 128) 실패("overlong modified UTF-8");
            } else if (Valor >= 224 && Valor <= 239 && 수 + 1 < 끝) {
                int 가 = Fichièr[수++], 나 = Fichièr[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valor = (Valor & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valor < 2048) 실패("overlong modified UTF-8");
            } else if (Valor >= 128) 실패("invalid modified UTF-8");
            힙[Referéncia + 2 + longor++] = Valor;
        }
        힙[Referéncia + 1] = longor; 문자열참조[번호] = Referéncia; return Referéncia;
    }
    static int 호스트문자(String Valor) {
        int Referéncia = 할당(1, Valor.length()); if (ERROR) return 0;
        for (int 수 = 0; 수 < Valor.length(); 수++) 힙[Referéncia + 2 + 수] = Valor.charAt(수);
        return Referéncia;
    }
    static void 글쓰기(int Referéncia) {
        if (Referéncia == 0) { Utilizaire.Escritura("null"); return; }
        if (!객체(Referéncia, 1)) return;
        for (int 수 = 0; 수 < 힙[Referéncia + 1]; 수++) Utilizaire.문자쓰기(힙[Referéncia + 2 + 수]);
    }
    static int 수문자(int Valor) {
        int Referéncia = 할당(1, 11); if (ERROR) return 0;
        int longor = 0;
        if (Valor < 0) 힙[Referéncia + 2 + longor++] = '-'; else Valor = -Valor;
        int 자리 = 1000000000; boolean Executar_2 = false;
        while (자리 != 0) {
            int 수 = -(Valor / 자리);
            if (수 != 0 || Executar_2 || 자리 == 1) { 힙[Referéncia + 2 + longor++] = '0' + 수; Executar_2 = true; }
            Valor %= 자리; 자리 /= 10;
        }
        힙[Referéncia + 1] = longor; return Referéncia;
    }
    static int 정수해독(int Referéncia) {
        if (!객체(Referéncia, 1)) return 0;
        int longor = 힙[Referéncia + 1], 수 = 0, Valor = 0; boolean Negatiu = false;
        if (longor > 0 && (힙[Referéncia + 2] == '-' || 힙[Referéncia + 2] == '+')) { Negatiu = 힙[Referéncia + 2] == '-'; 수++; }
        if (수 == longor) 실패("NumberFormatException");
        for (; 수 < longor && !ERROR; 수++) {
            int 숫자 = 힙[Referéncia + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valor < -214748364 || Valor == -214748364 && 숫자 > (Negatiu ? 8 : 7)) 실패("NumberFormatException");
            Valor = Valor * 10 - 숫자;
        }
        return Negatiu ? Valor : -Valor;
    }
    static void 넣기(int Valor, int 형) {
        if (ERROR) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valor; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (ERROR) return 0;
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
        int Valor = 빼기(형); 지역값[틀 * 128 + 번호] = Valor; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Posicion = 틀위치[틀];
        if (Posicion < 함수시작[틀함수[틀]] || Posicion >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Fichièr[Posicion];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Desplaçar(int Posicion) {
        int Foncion = 틀함수[틀];
        if (Posicion < 함수시작[Foncion] || Posicion >= 함수끝[Foncion] || 경계[Posicion] != Foncion + 1) 실패("invalid branch target");
        else 틀위치[틀] = Posicion;
    }
    static void 호출(int Foncion) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int Següent = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[Següent * 128 + 수] = 0;
        for (int 수 = 함수인수수[Foncion] - 1; 수 >= 0; 수--) {
            지역값[Següent * 128 + 수] = 빼기(함수인수형[Foncion * 16 + 수]); 지역형[Següent * 128 + 수] = 함수인수형[Foncion * 16 + 수];
        }
        틀 = Següent; 틀함수[틀] = Foncion; 틀위치[틀] = 함수시작[Foncion]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valor = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valor, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nom, int 형식, int Comanda) {
        boolean Sortida = 말(소유, "java/io/FileOutputStream");
        int 종류 = Sortida ? 6 : 5;
        if (Comanda == 183 && 말(Nom, "<init>")) {
            boolean 이어 = false;
            if (Sortida && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || ERROR) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int longor = 힙[파일이름 + 1];
            if (longor < 1 || longor > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longor; 칸++) {
                int Valor = 힙[파일이름 + 2 + 칸];
                if (Valor < 1 || Valor > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valor;
            }
            흐름파일이름[longor] = 0;
            int 서술자 = Utilizaire.파일서술자열기(흐름파일이름, Sortida ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Comanda != 182) { 실패("invalid file stream invocation"); return; }
        int Accion = -1, Valor = 0;
        if (말(Nom, "close") && 말(형식, "()V")) Accion = 0;
        if (!Sortida && 말(Nom, "read") && 말(형식, "()I")) Accion = 1;
        if (Sortida && 말(Nom, "write") && 말(형식, "(I)V")) { Accion = 2; Valor = 빼기(1); }
        if (Accion < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || ERROR) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Accion == 0) {
            if (서술자 >= 0 && Utilizaire.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Accion == 1) {
            int resultat = Utilizaire.파일한바이트읽기(서술자);
            if (resultat < -1) 실패("IOException: read failed"); else 넣기(resultat, 1);
        } else if (Utilizaire.파일한바이트쓰기(서술자, Valor) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Comanda) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nom = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (ERROR) return;
        if (같은말(소유, 클래스명)) {
            if (Comanda != 184) { 실패("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(Nom, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) 실패("method is not static"); else 호출(수);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nom, 형식, Comanda); return;
        }
        if (Comanda == 184 && 말(소유, "java/lang/Integer") && 말(Nom, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Comanda == 182 && 말(소유, "java/io/PrintStream") && (말(Nom, "println") || 말(Nom, "print"))) {
            int 형 = 0, Valor = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valor = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valor = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valor = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valor = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nom, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (ERROR) return;
            if (형 == 1) 자바도구.수쓰기(Valor);
            if (형 == 2) Utilizaire.Escritura(Valor == 0 ? "false" : "true");
            if (형 == 3) Utilizaire.문자쓰기(Valor & 65535);
            if (형 == 4) 글쓰기(Valor);
            if (말(Nom, "println")) Utilizaire.문자쓰기(10);
            return;
        }
        if (Comanda == 182 && 말(소유, "java/lang/String")) {
            if (말(Nom, "length") && 말(형식, "()I")) {
                int Referéncia = 빼기(2); if (객체(Referéncia, 1)) 넣기(힙[Referéncia + 1], 1); return;
            }
            if (말(Nom, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), Referéncia = 빼기(2);
                if (객체(Referéncia, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referéncia + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Referéncia + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Comanda == 183 && 말(Nom, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Comanda == 182 && 말(Nom, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referéncia = 빼기(2); if (객체(Referéncia, 4)) 넣기(힙[Referéncia + 2] == 0 ? 호스트문자("") : 힙[Referéncia + 2], 2); return;
            }
            if (Comanda == 182 && 말(Nom, "append")) {
                int Tèxte = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Tèxte = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Tèxte = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valor = 빼기(1); Tèxte = 할당(1, 1); if (!ERROR) 힙[Tèxte + 2] = Valor & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Tèxte = 빼기(2); if (Tèxte == 0) Tèxte = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Referéncia = 빼기(2); if (!객체(Referéncia, 4) || !객체(Tèxte, 1)) return;
                int 앞 = 힙[Referéncia + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Tèxte + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (ERROR) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[Tèxte + 2 + 수];
                힙[Referéncia + 2] = 새글; 넣기(Referéncia, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Referéncia, int 첨자, int 형) {
        if (!객체(Referéncia, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Referéncia + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Referéncia + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !ERROR) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Executar_2 = 틀위치[틀], Valor = 명바();
            if (ERROR) break;
            if (Valor == 0) continue;
            if (Valor == 1) { 넣기(0, 2); continue; }
            if (Valor >= 2 && Valor <= 8) { 넣기(Valor - 3, 1); continue; }
            if (Valor == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valor == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valor == 18 || Valor == 19) {
                int 수 = Valor == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) 실패("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Valor == 21 || Valor == 25) { 지역읽기(명바(), Valor == 21 ? 1 : 2); continue; }
            if (Valor >= 26 && Valor <= 29) { 지역읽기(Valor - 26, 1); continue; }
            if (Valor >= 42 && Valor <= 45) { 지역읽기(Valor - 42, 2); continue; }
            if (Valor == 54 || Valor == 58) { 지역쓰기(명바(), Valor == 54 ? 1 : 2); continue; }
            if (Valor >= 59 && Valor <= 62) { 지역쓰기(Valor - 59, 1); continue; }
            if (Valor >= 75 && Valor <= 78) { 지역쓰기(Valor - 75, 2); continue; }
            if (Valor == 46 || Valor == 50) {
                int 첨자 = 빼기(1), Referéncia = 빼기(2), 칸 = 배열칸(Referéncia, 첨자, Valor == 46 ? 2 : 3);
                if (!ERROR) 넣기(힙[칸], Valor == 46 ? 1 : 2); continue;
            }
            if (Valor == 79 || Valor == 83) {
                int 원소 = 빼기(Valor == 79 ? 1 : 2), 첨자 = 빼기(1), Referéncia = 빼기(2), 칸 = 배열칸(Referéncia, 첨자, Valor == 79 ? 2 : 3);
                if (Valor == 83 && 원소 != 0) 객체(원소, 1);
                if (!ERROR) 힙[칸] = 원소; continue;
            }
            if (Valor == 87) { 빼기(0); continue; }
            if (Valor == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valor == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valor == 96 || Valor == 100 || Valor == 104 || Valor == 108 || Valor == 112 || Valor == 120
                || Valor == 122 || Valor == 124 || Valor == 126 || Valor == 128 || Valor == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), resultat = 0;
                if ((Valor == 108 || Valor == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valor == 96) resultat = 가 + 나;
                if (Valor == 100) resultat = 가 - 나;
                if (Valor == 104) resultat = 가 * 나;
                if (Valor == 108) resultat = 가 / 나;
                if (Valor == 112) resultat = 가 % 나;
                if (Valor == 120) resultat = 가 << 나;
                if (Valor == 122) resultat = 가 >> 나;
                if (Valor == 124) resultat = 가 >>> 나;
                if (Valor == 126) resultat = 가 & 나;
                if (Valor == 128) resultat = 가 | 나;
                if (Valor == 130) resultat = 가 ^ 나;
                넣기(resultat, 1); continue;
            }
            if (Valor == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valor == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valor >= 145 && Valor <= 147) {
                int 수 = 빼기(1); 넣기(Valor == 145 ? (byte)수 : Valor == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (Valor >= 153 && Valor <= 167 || Valor == 198 || Valor == 199) {
                int 목적 = Executar_2 + (short)명짧(); boolean 갈까 = Valor == 167;
                if (Valor >= 153 && Valor <= 158) {
                    int 수 = 빼기(1); 갈까 = Valor == 153 ? 수 == 0 : Valor == 154 ? 수 != 0 : Valor == 155 ? 수 < 0 : Valor == 156 ? 수 >= 0 : Valor == 157 ? 수 > 0 : 수 <= 0;
                } else if (Valor >= 159 && Valor <= 166) {
                    int 나 = 빼기(Valor >= 165 ? 2 : 1), 가 = 빼기(Valor >= 165 ? 2 : 1);
                    갈까 = Valor == 159 || Valor == 165 ? 가 == 나 : Valor == 160 || Valor == 166 ? 가 != 나 : Valor == 161 ? 가 < 나 : Valor == 162 ? 가 >= 나 : Valor == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valor == 198 || Valor == 199) { int 수 = 빼기(2); 갈까 = Valor == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) Desplaçar(목적); continue;
            }
            if (Valor == 172 || Valor == 176 || Valor == 177) { 반환(Valor == 172 ? 1 : Valor == 176 ? 2 : 0); continue; }
            if (Valor == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valor == 182 || Valor == 183 || Valor == 184) { 함수호출(명짧(), Valor); continue; }
            if (Valor == 187) {
                int Nom = 클래스문자(명짧());
                if (말(Nom, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nom, "java/io/FileInputStream") || 말(Nom, "java/io/FileOutputStream")) {
                    int Referéncia = 할당(말(Nom, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!ERROR) { 힙[Referéncia + 2] = -1; 넣기(Referéncia, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valor == 188 || Valor == 189) {
                if (Valor == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int longor = 빼기(1); 넣기(할당(Valor == 188 ? 2 : 3, longor), 2); continue;
            }
            if (Valor == 190) {
                int Referéncia = 빼기(2);
                if (Referéncia < 1 || Referéncia >= 힙끝 - 1 || (힙[Referéncia] != 2 && 힙[Referéncia] != 3)) 실패("null or invalid array");
                else 넣기(힙[Referéncia + 1], 1); continue;
            }
            if (Valor == 192) {
                int Nom = 클래스문자(명짧()), Referéncia = 빼기(2);
                if (!말(Nom, "java/lang/String")) 실패("unsupported checkcast");
                else if (Referéncia != 0) 객체(Referéncia, 1);
                넣기(Referéncia, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Executar_2() {
        if (Utilizaire.인수개수() == 1 && 자바도구.같음(Utilizaire.인수(0), "-version")) {
            Utilizaire.Escritura("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Utilizaire.인수개수() < 1) { Utilizaire.Escritura("Usage: java CLASS [ARGS]\n"); return 2; }
        int longor = 자바도구.Nom(Nom_del_fichièr, Utilizaire.인수(0));
        if (longor < 1 || longor > 57) { Utilizaire.Escritura("java: invalid class name\n"); return 2; }
        Nom_del_fichièr[longor] = '.'; Nom_del_fichièr[longor + 1] = 'c'; Nom_del_fichièr[longor + 2] = 'l'; Nom_del_fichièr[longor + 3] = 'a'; Nom_del_fichièr[longor + 4] = 's'; Nom_del_fichièr[longor + 5] = 's';
        Talha = Utilizaire.파일읽기(Nom_del_fichièr, Fichièr);
        if (Talha < 0) { Utilizaire.Escritura("java: cannot read class: "); 자바도구.수쓰기(Talha); Utilizaire.문자쓰기(10); return 1; }
        클래스읽기(); if (ERROR) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!ERROR && 힙[문자이름 + 1] != longor) 실패("class name does not match file");
        for (int 수 = 0; 수 < longor && !ERROR; 수++) if (힙[문자이름 + 2 + 수] != Nom_del_fichièr[수]) 실패("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (ERROR) return 1;
        int 인수 = 할당(3, Utilizaire.인수개수() - 1);
        for (int 수 = 1; 수 < Utilizaire.인수개수() && !ERROR; 수++) 힙[인수 + 1 + 수] = 호스트문자(Utilizaire.인수(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return ERROR ? 1 : 0;
    }
}
