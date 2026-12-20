// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Ficheru/스택/Referencia/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Ficheru = new int[16384], Nome_del_ficheru = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Tamañu, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Fallu;

    static void fallu(String 말) {
        if (!Fallu) { Usuariu.Escritura("JVM error: "); Usuariu.Escritura(말); Usuariu.문자쓰기(10); }
        Fallu = true;
    }
    static boolean 범위(int Executar_2, int llonxitú) { return Executar_2 >= 0 && llonxitú >= 0 && Executar_2 <= Tamañu - llonxitú; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { fallu("truncated class file"); return 0; }
        return Ficheru[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int númberu_enteru() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int llonxitú) { if (!범위(읽기위치, llonxitú)) fallu("invalid attribute size"); else 읽기위치 += llonxitú; }
    static boolean 상검사(int 수, int clas) {
        if (수 <= 0 || 수 >= 상수수 || 상종류[수] != clas) { fallu("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Executar_2, int llonxitú, String 말) {
        if (!범위(Executar_2, llonxitú) || llonxitú != 말.length()) return false;
        for (int 수 = 0; 수 < llonxitú; 수++) if (Ficheru[Executar_2 + 수] != 말.charAt(수)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int 수 = 0; 수 < 상나[가]; 수++) if (Ficheru[상가[가] + 수] != Ficheru[상가[나] + 수]) return false;
        return true;
    }
    static int 클래스문자(int 수) { return 상검사(수, 7) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조이름(int 수) { return 상검사(수, 12) && 상검사(상가[수], 1) ? 상가[수] : 0; }
    static int 참조형식(int 수) { return 상검사(수, 12) && 상검사(상나[수], 1) ? 상나[수] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { fallu("invalid descriptor"); return 0; }
        int Valor = 바이트();
        if (Valor == 'V' && 빈형) return 0;
        if (Valor == 'I' || Valor == 'B' || Valor == 'C' || Valor == 'S' || Valor == 'Z') return 1;
        if (Valor == '[') { 서술형(끝, false); return 2; }
        if (Valor == 'L') {
            int Executar_2 = 읽기위치;
            while (읽기위치 < 끝 && Ficheru[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Executar_2) fallu("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        fallu("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Función) {
        int 이전 = 읽기위치, 수 = 함수형[Función];
        if (!상검사(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + 상나[수];
        if (바이트() != '(') fallu("invalid method descriptor");
        int 개수 = 0;
        while (!Fallu && 읽기위치 < 끝 && Ficheru[읽기위치] != ')') {
            if (개수 == 16) { fallu("too many method arguments"); break; }
            함수인수형[Función * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') fallu("invalid method descriptor");
        함수반환[Función] = 서술형(끝, true); 함수인수수[Función] = 개수;
        if (읽기위치 != 끝) fallu("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int 수 = 0; 수 < 개수 && !Fallu; 수++) { 상검사(짧은수(), 1); 건너(númberu_enteru()); }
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
        if (númberu_enteru() != 0xcafebabe) fallu("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) fallu("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { fallu("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < 상수수 && !Fallu; 수++) {
            int clas = 바이트(); 상종류[수] = clas;
            if (clas == 1) { 상나[수] = 짧은수(); 상가[수] = 읽기위치; 건너(상나[수]); }
            else if (clas == 3) 상가[수] = númberu_enteru();
            else if (clas == 7 || clas == 8) 상가[수] = 짧은수();
            else if (clas == 9 || clas == 10 || clas == 12) { 상가[수] = 짧은수(); 상나[수] = 짧은수(); }
            else fallu("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) fallu("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) fallu("inheritance unsupported");
        if (짧은수() != 0) fallu("interfaces unsupported");
        if (짧은수() != 0) fallu("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { fallu("method count limit (32)"); return; }
        for (int 수 = 0; 수 < 함수수 && !Fallu; 수++) {
            함수권한[수] = 짧은수(); 함수명[수] = 짧은수(); 함수형[수] = 짧은수();
            상검사(함수명[수], 1); 서술읽기(수);
            if ((함수권한[수] & (0x100 | 0x400 | 0x20)) != 0) fallu("native, abstract and synchronized methods unsupported");
            if ((함수권한[수] & 8) == 0 && !말(함수명[수], "<init>")) fallu("instance methods unsupported");
            if (말(함수명[수], "<clinit>")) fallu("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(함수명[앞], 함수명[수]) && 같은말(함수형[앞], 함수형[수])) fallu("duplicate method");
            int 개수 = 짧은수();
            for (int Atributu = 0; Atributu < 개수 && !Fallu; Atributu++) {
                int Nome = 짧은수(), llonxitú = númberu_enteru(), Executar_2 = 읽기위치;
                if (!범위(Executar_2, llonxitú)) { fallu("truncated method attribute"); break; }
                if (말(Nome, "Code")) {
                    if (함수시작[수] != 0) fallu("duplicate Code attribute");
                    함수스택[수] = 짧은수(); 함수지역[수] = 짧은수(); int 코드길이 = númberu_enteru();
                    if (함수스택[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < 함수인수수[수]
                        || 코드길이 < 1 || 코드길이 > 8192) fallu("method memory limits exceeded");
                    함수시작[수] = 읽기위치; 건너(코드길이); 함수끝[수] = 읽기위치;
                    if (짧은수() != 0) fallu("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Executar_2 + llonxitú) fallu("Code attribute size mismatch");
                } else 건너(llonxitú);
            }
            if (함수시작[수] == 0) fallu("missing Code attribute");
            int 칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Fallu) {
                int llonxitú = 명령길이(Ficheru[칸]);
                if (llonxitú == 0 || llonxitú > 함수끝[수] - 칸) { fallu("unsupported or truncated bytecode"); break; }
                경계[칸] = 수 + 1; 칸 += llonxitú;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[수];
            while (칸 < 함수끝[수] && !Fallu) {
                int Valor = Ficheru[칸];
                if (Valor >= 153 && Valor <= 167 || Valor == 198 || Valor == 199) {
                    int 목적 = 칸 + (short)(Ficheru[칸 + 1] << 8 | Ficheru[칸 + 2]);
                    if (목적 < 함수시작[수] || 목적 >= 함수끝[수] || 경계[목적] != 수 + 1) fallu("invalid branch target");
                }
                칸 += 명령길이(Valor);
            }
        }
        if (!Fallu) 속성건너();
        if (읽기위치 != Tamañu) fallu("extra class file data");
    }
    static int 할당(int clas, int llonxitú) {
        if (llonxitú < 0 || llonxitú > 힙.length - 힙끝 - 2) { fallu("object heap exhausted or negative array size"); return 0; }
        int Referencia = 힙끝; 힙끝 += llonxitú + 2; 힙[Referencia] = clas; 힙[Referencia + 1] = llonxitú;
        return Referencia;
    }
    static boolean Oxetu(int Referencia, int clas) {
        if (Referencia < 1 || Referencia >= 힙끝 - 1 || 힙[Referencia] != clas) { fallu("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Referencia = 할당(1, 상나[번호]); if (Fallu) return 0;
        int 끝 = 상가[번호] + 상나[번호], 수 = 상가[번호], llonxitú = 0;
        while (수 < 끝 && !Fallu) {
            int Valor = Ficheru[수++];
            if (Valor == 0) fallu("invalid modified UTF-8");
            else if (Valor >= 192 && Valor <= 223 && 수 < 끝) {
                int Siguiente = Ficheru[수++];
                if ((Siguiente & 192) != 128) fallu("invalid modified UTF-8");
                Valor = (Valor & 31) << 6 | Siguiente & 63;
                if (Valor != 0 && Valor < 128) fallu("overlong modified UTF-8");
            } else if (Valor >= 224 && Valor <= 239 && 수 + 1 < 끝) {
                int 가 = Ficheru[수++], 나 = Ficheru[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) fallu("invalid modified UTF-8");
                Valor = (Valor & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valor < 2048) fallu("overlong modified UTF-8");
            } else if (Valor >= 128) fallu("invalid modified UTF-8");
            힙[Referencia + 2 + llonxitú++] = Valor;
        }
        힙[Referencia + 1] = llonxitú; 문자열참조[번호] = Referencia; return Referencia;
    }
    static int 호스트문자(String Valor) {
        int Referencia = 할당(1, Valor.length()); if (Fallu) return 0;
        for (int 수 = 0; 수 < Valor.length(); 수++) 힙[Referencia + 2 + 수] = Valor.charAt(수);
        return Referencia;
    }
    static void 글쓰기(int Referencia) {
        if (Referencia == 0) { Usuariu.Escritura("null"); return; }
        if (!Oxetu(Referencia, 1)) return;
        for (int 수 = 0; 수 < 힙[Referencia + 1]; 수++) Usuariu.문자쓰기(힙[Referencia + 2 + 수]);
    }
    static int 수문자(int Valor) {
        int Referencia = 할당(1, 11); if (Fallu) return 0;
        int llonxitú = 0;
        if (Valor < 0) 힙[Referencia + 2 + llonxitú++] = '-'; else Valor = -Valor;
        int 자리 = 1000000000; boolean Executar_2 = false;
        while (자리 != 0) {
            int 수 = -(Valor / 자리);
            if (수 != 0 || Executar_2 || 자리 == 1) { 힙[Referencia + 2 + llonxitú++] = '0' + 수; Executar_2 = true; }
            Valor %= 자리; 자리 /= 10;
        }
        힙[Referencia + 1] = llonxitú; return Referencia;
    }
    static int 정수해독(int Referencia) {
        if (!Oxetu(Referencia, 1)) return 0;
        int llonxitú = 힙[Referencia + 1], 수 = 0, Valor = 0; boolean Negativu = false;
        if (llonxitú > 0 && (힙[Referencia + 2] == '-' || 힙[Referencia + 2] == '+')) { Negativu = 힙[Referencia + 2] == '-'; 수++; }
        if (수 == llonxitú) fallu("NumberFormatException");
        for (; 수 < llonxitú && !Fallu; 수++) {
            int 숫자 = 힙[Referencia + 2 + 수] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valor < -214748364 || Valor == -214748364 && 숫자 > (Negativu ? 8 : 7)) fallu("NumberFormatException");
            Valor = Valor * 10 - 숫자;
        }
        return Negativu ? Valor : -Valor;
    }
    static void 넣기(int Valor, int 형) {
        if (Fallu) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { fallu("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valor; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Fallu) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { fallu("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) fallu("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { fallu("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { fallu("local index out of range"); return; }
        int Valor = 빼기(형); 지역값[틀 * 128 + 번호] = Valor; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Posición = 틀위치[틀];
        if (Posición < 함수시작[틀함수[틀]] || Posición >= 함수끝[틀함수[틀]]) { fallu("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Ficheru[Posición];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Mover(int Posición) {
        int Función = 틀함수[틀];
        if (Posición < 함수시작[Función] || Posición >= 함수끝[Función] || 경계[Posición] != Función + 1) fallu("invalid branch target");
        else 틀위치[틀] = Posición;
    }
    static void 호출(int Función) {
        if (틀 == 31) { fallu("call stack limit (32)"); return; }
        int Siguiente = 틀 + 1;
        for (int 수 = 0; 수 < 128; 수++) 지역형[Siguiente * 128 + 수] = 0;
        for (int 수 = 함수인수수[Función] - 1; 수 >= 0; 수--) {
            지역값[Siguiente * 128 + 수] = 빼기(함수인수형[Función * 16 + 수]); 지역형[Siguiente * 128 + 수] = 함수인수형[Función * 16 + 수];
        }
        틀 = Siguiente; 틀함수[틀] = Función; 틀위치[틀] = 함수시작[Función]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { fallu("return type mismatch"); return; }
        int Valor = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valor, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nome, int 형식, int Comandu) {
        boolean Salida = 말(소유, "java/io/FileOutputStream");
        int clas = Salida ? 6 : 5;
        if (Comandu == 183 && 말(Nome, "<init>")) {
            boolean 이어 = false;
            if (Salida && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { fallu("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), fluxu = 빼기(2);
            if (!Oxetu(파일이름, 1) || !Oxetu(fluxu, clas) || Fallu) return;
            if (힙[fluxu + 3] != 0) { fallu("file stream already initialized"); return; }
            int llonxitú = 힙[파일이름 + 1];
            if (llonxitú < 1 || llonxitú > 63) { fallu("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < llonxitú; 칸++) {
                int Valor = 힙[파일이름 + 2 + 칸];
                if (Valor < 1 || Valor > 127) { fallu("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valor;
            }
            흐름파일이름[llonxitú] = 0;
            int 서술자 = Usuariu.파일서술자열기(흐름파일이름, Salida ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { fallu("FileNotFoundException: file open failed"); return; }
            힙[fluxu + 2] = 서술자; 힙[fluxu + 3] = 1;
            return;
        }
        if (Comandu != 182) { fallu("invalid file stream invocation"); return; }
        int Aición = -1, Valor = 0;
        if (말(Nome, "close") && 말(형식, "()V")) Aición = 0;
        if (!Salida && 말(Nome, "read") && 말(형식, "()I")) Aición = 1;
        if (Salida && 말(Nome, "write") && 말(형식, "(I)V")) { Aición = 2; Valor = 빼기(1); }
        if (Aición < 0) { fallu("unsupported file stream method"); return; }
        int fluxu = 빼기(2);
        if (!Oxetu(fluxu, clas) || Fallu) return;
        if (힙[fluxu + 3] == 0) { fallu("uninitialized file stream"); return; }
        int 서술자 = 힙[fluxu + 2];
        if (Aición == 0) {
            if (서술자 >= 0 && Usuariu.파일서술자닫기(서술자) < 0) fallu("IOException: close failed");
            힙[fluxu + 2] = -1; return;
        }
        if (서술자 < 0) { fallu("IOException: stream closed"); return; }
        if (Aición == 1) {
            int resultáu = Usuariu.파일한바이트읽기(서술자);
            if (resultáu < -1) fallu("IOException: read failed"); else 넣기(resultáu, 1);
        } else if (Usuariu.파일한바이트쓰기(서술자, Valor) != 1) fallu("IOException: write failed");
    }
    static void 함수호출(int 번호, int Comandu) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nome = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Fallu) return;
        if (같은말(소유, 클래스명)) {
            if (Comandu != 184) { fallu("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < 함수수; 수++) if (같은말(Nome, 함수명[수]) && 같은말(형식, 함수형[수])) {
                if ((함수권한[수] & 8) == 0) fallu("method is not static"); else 호출(수);
                return;
            }
            fallu("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nome, 형식, Comandu); return;
        }
        if (Comandu == 184 && 말(소유, "java/lang/Integer") && 말(Nome, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Comandu == 182 && 말(소유, "java/io/PrintStream") && (말(Nome, "println") || 말(Nome, "print"))) {
            int 형 = 0, Valor = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valor = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valor = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valor = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valor = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nome, "println")) fallu("unsupported print descriptor");
            if (빼기(2) != -1) fallu("invalid PrintStream receiver");
            if (Fallu) return;
            if (형 == 1) 자바도구.수쓰기(Valor);
            if (형 == 2) Usuariu.Escritura(Valor == 0 ? "false" : "true");
            if (형 == 3) Usuariu.문자쓰기(Valor & 65535);
            if (형 == 4) 글쓰기(Valor);
            if (말(Nome, "println")) Usuariu.문자쓰기(10);
            return;
        }
        if (Comandu == 182 && 말(소유, "java/lang/String")) {
            if (말(Nome, "length") && 말(형식, "()I")) {
                int Referencia = 빼기(2); if (Oxetu(Referencia, 1)) 넣기(힙[Referencia + 1], 1); return;
            }
            if (말(Nome, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), Referencia = 빼기(2);
                if (Oxetu(Referencia, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Referencia + 1]) fallu("StringIndexOutOfBoundsException"); else 넣기(힙[Referencia + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Comandu == 183 && 말(Nome, "<init>") && 말(형식, "()V")) { Oxetu(빼기(2), 4); return; }
            if (Comandu == 182 && 말(Nome, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int Referencia = 빼기(2); if (Oxetu(Referencia, 4)) 넣기(힙[Referencia + 2] == 0 ? 호스트문자("") : 힙[Referencia + 2], 2); return;
            }
            if (Comandu == 182 && 말(Nome, "append")) {
                int Testu = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Testu = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Testu = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valor = 빼기(1); Testu = 할당(1, 1); if (!Fallu) 힙[Testu + 2] = Valor & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Testu = 빼기(2); if (Testu == 0) Testu = 호스트문자("null"); }
                else { fallu("unsupported StringBuilder append"); return; }
                int Referencia = 빼기(2); if (!Oxetu(Referencia, 4) || !Oxetu(Testu, 1)) return;
                int 앞 = 힙[Referencia + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Testu + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Fallu) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < 뒤길이; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[Testu + 2 + 수];
                힙[Referencia + 2] = 새글; 넣기(Referencia, 2); return;
            }
        }
        fallu("unsupported library method");
    }
    static int 배열칸(int Referencia, int 첨자, int 형) {
        if (!Oxetu(Referencia, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Referencia + 1]) { fallu("ArrayIndexOutOfBoundsException"); return 0; }
        return Referencia + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Fallu) {
            if (--남음 == 0) { fallu("instruction limit (500000)"); break; }
            int Executar_2 = 틀위치[틀], Valor = 명바();
            if (Fallu) break;
            if (Valor == 0) continue;
            if (Valor == 1) { 넣기(0, 2); continue; }
            if (Valor >= 2 && Valor <= 8) { 넣기(Valor - 3, 1); continue; }
            if (Valor == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valor == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valor == 18 || Valor == 19) {
                int 수 = Valor == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= 상수수) fallu("invalid ldc constant");
                else if (상종류[수] == 3) 넣기(상가[수], 1);
                else if (상종류[수] == 8) 넣기(상문자(상가[수]), 2);
                else fallu("unsupported ldc constant");
                continue;
            }
            if (Valor == 21 || Valor == 25) { 지역읽기(명바(), Valor == 21 ? 1 : 2); continue; }
            if (Valor >= 26 && Valor <= 29) { 지역읽기(Valor - 26, 1); continue; }
            if (Valor >= 42 && Valor <= 45) { 지역읽기(Valor - 42, 2); continue; }
            if (Valor == 54 || Valor == 58) { 지역쓰기(명바(), Valor == 54 ? 1 : 2); continue; }
            if (Valor >= 59 && Valor <= 62) { 지역쓰기(Valor - 59, 1); continue; }
            if (Valor >= 75 && Valor <= 78) { 지역쓰기(Valor - 75, 2); continue; }
            if (Valor == 46 || Valor == 50) {
                int 첨자 = 빼기(1), Referencia = 빼기(2), 칸 = 배열칸(Referencia, 첨자, Valor == 46 ? 2 : 3);
                if (!Fallu) 넣기(힙[칸], Valor == 46 ? 1 : 2); continue;
            }
            if (Valor == 79 || Valor == 83) {
                int 원소 = 빼기(Valor == 79 ? 1 : 2), 첨자 = 빼기(1), Referencia = 빼기(2), 칸 = 배열칸(Referencia, 첨자, Valor == 79 ? 2 : 3);
                if (Valor == 83 && 원소 != 0) Oxetu(원소, 1);
                if (!Fallu) 힙[칸] = 원소; continue;
            }
            if (Valor == 87) { 빼기(0); continue; }
            if (Valor == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valor == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valor == 96 || Valor == 100 || Valor == 104 || Valor == 108 || Valor == 112 || Valor == 120
                || Valor == 122 || Valor == 124 || Valor == 126 || Valor == 128 || Valor == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), resultáu = 0;
                if ((Valor == 108 || Valor == 112) && 나 == 0) { fallu("ArithmeticException: / by zero"); continue; }
                if (Valor == 96) resultáu = 가 + 나;
                if (Valor == 100) resultáu = 가 - 나;
                if (Valor == 104) resultáu = 가 * 나;
                if (Valor == 108) resultáu = 가 / 나;
                if (Valor == 112) resultáu = 가 % 나;
                if (Valor == 120) resultáu = 가 << 나;
                if (Valor == 122) resultáu = 가 >> 나;
                if (Valor == 124) resultáu = 가 >>> 나;
                if (Valor == 126) resultáu = 가 & 나;
                if (Valor == 128) resultáu = 가 | 나;
                if (Valor == 130) resultáu = 가 ^ 나;
                넣기(resultáu, 1); continue;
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
                if (갈까) Mover(목적); continue;
            }
            if (Valor == 172 || Valor == 176 || Valor == 177) { 반환(Valor == 172 ? 1 : Valor == 176 ? 2 : 0); continue; }
            if (Valor == 178) {
                int 수 = 명짧(); if (!상검사(수, 9)) continue;
                if (!말(클래스문자(상가[수]), "java/lang/System") || !말(참조이름(상나[수]), "out")
                    || !말(참조형식(상나[수]), "Ljava/io/PrintStream;")) fallu("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valor == 182 || Valor == 183 || Valor == 184) { 함수호출(명짧(), Valor); continue; }
            if (Valor == 187) {
                int Nome = 클래스문자(명짧());
                if (말(Nome, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nome, "java/io/FileInputStream") || 말(Nome, "java/io/FileOutputStream")) {
                    int Referencia = 할당(말(Nome, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Fallu) { 힙[Referencia + 2] = -1; 넣기(Referencia, 2); }
                } else fallu("unsupported object construction");
                continue;
            }
            if (Valor == 188 || Valor == 189) {
                if (Valor == 188) { if (명바() != 10) fallu("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) fallu("only String[] anewarray is supported");
                int llonxitú = 빼기(1); 넣기(할당(Valor == 188 ? 2 : 3, llonxitú), 2); continue;
            }
            if (Valor == 190) {
                int Referencia = 빼기(2);
                if (Referencia < 1 || Referencia >= 힙끝 - 1 || (힙[Referencia] != 2 && 힙[Referencia] != 3)) fallu("null or invalid array");
                else 넣기(힙[Referencia + 1], 1); continue;
            }
            if (Valor == 192) {
                int Nome = 클래스문자(명짧()), Referencia = 빼기(2);
                if (!말(Nome, "java/lang/String")) fallu("unsupported checkcast");
                else if (Referencia != 0) Oxetu(Referencia, 1);
                넣기(Referencia, 2); continue;
            }
            fallu("unsupported bytecode");
        }
    }
    public static int Executar_2() {
        if (Usuariu.인수개수() == 1 && 자바도구.같음(Usuariu.Argumentu(0), "-version")) {
            Usuariu.Escritura("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Usuariu.인수개수() < 1) { Usuariu.Escritura("Usage: java CLASS [ARGS]\n"); return 2; }
        int llonxitú = 자바도구.Nome(Nome_del_ficheru, Usuariu.Argumentu(0));
        if (llonxitú < 1 || llonxitú > 57) { Usuariu.Escritura("java: invalid class name\n"); return 2; }
        Nome_del_ficheru[llonxitú] = '.'; Nome_del_ficheru[llonxitú + 1] = 'c'; Nome_del_ficheru[llonxitú + 2] = 'l'; Nome_del_ficheru[llonxitú + 3] = 'a'; Nome_del_ficheru[llonxitú + 4] = 's'; Nome_del_ficheru[llonxitú + 5] = 's';
        Tamañu = Usuariu.파일읽기(Nome_del_ficheru, Ficheru);
        if (Tamañu < 0) { Usuariu.Escritura("java: cannot read class: "); 자바도구.수쓰기(Tamañu); Usuariu.문자쓰기(10); return 1; }
        클래스읽기(); if (Fallu) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Fallu && 힙[문자이름 + 1] != llonxitú) fallu("class name does not match file");
        for (int 수 = 0; 수 < llonxitú && !Fallu; 수++) if (힙[문자이름 + 2 + 수] != Nome_del_ficheru[수]) fallu("class name does not match file");
        int 진입 = -1;
        for (int 수 = 0; 수 < 함수수; 수++) if (말(함수명[수], "main") && 말(함수형[수], "([Ljava/lang/String;)V") && (함수권한[수] & 9) == 9) 진입 = 수;
        if (진입 < 0) fallu("public static void main(String[] args) required");
        if (Fallu) return 1;
        int Argumentu = 할당(3, Usuariu.인수개수() - 1);
        for (int 수 = 1; 수 < Usuariu.인수개수() && !Fallu; 수++) 힙[Argumentu + 1 + 수] = 호스트문자(Usuariu.Argumentu(수));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argumentu; 지역형[0] = 2;
        실행(); return Fallu ? 1 : 0;
    }
}
