// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. File/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] File = new int[16384], Nomine_del_file = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] frontiera = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Grandor, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean 오류;

    static void 실패(String 말) {
        if (!오류) { 사용자.Scribe("JVM error: "); 사용자.Scribe(말); 사용자.문자쓰기(10); }
        오류 = true;
    }
    static boolean 범위(int Exeque, int longitude) { return Exeque >= 0 && longitude >= 0 && Exeque <= Grandor - longitude; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return File[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int numero_integre() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int longitude) { if (!범위(읽기위치, longitude)) 실패("invalid attribute size"); else 읽기위치 += longitude; }
    static boolean 상검사(int numero, int typo) {
        if (numero <= 0 || numero >= 상수수 || 상종류[numero] != typo) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Exeque, int longitude, String 말) {
        if (!범위(Exeque, longitude) || longitude != 말.length()) return false;
        for (int numero = 0; numero < longitude; numero++) if (File[Exeque + numero] != 말.charAt(numero)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int numero = 0; numero < 상나[가]; numero++) if (File[상가[가] + numero] != File[상가[나] + numero]) return false;
        return true;
    }
    static int 클래스문자(int numero) { return 상검사(numero, 7) && 상검사(상가[numero], 1) ? 상가[numero] : 0; }
    static int 참조이름(int numero) { return 상검사(numero, 12) && 상검사(상가[numero], 1) ? 상가[numero] : 0; }
    static int 참조형식(int numero) { return 상검사(numero, 12) && 상검사(상나[numero], 1) ? 상나[numero] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valor = 바이트();
        if (Valor == 'V' && 빈형) return 0;
        if (Valor == 'I' || Valor == 'B' || Valor == 'C' || Valor == 'S' || Valor == 'Z') return 1;
        if (Valor == '[') { 서술형(끝, false); return 2; }
        if (Valor == 'L') {
            int Exeque = 읽기위치;
            while (읽기위치 < 끝 && File[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Exeque) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, numero = 함수형[함수];
        if (!상검사(numero, 1)) return;
        읽기위치 = 상가[numero]; int 끝 = 읽기위치 + 상나[numero];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!오류 && 읽기위치 < 끝 && File[읽기위치] != ')') {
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
        for (int numero = 0; numero < 개수 && !오류; numero++) { 상검사(짧은수(), 1); 건너(numero_integre()); }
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
        if (numero_integre() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), version = 짧은수();
        if (version < 45 || version > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int numero = 1; numero < 상수수 && !오류; numero++) {
            int typo = 바이트(); 상종류[numero] = typo;
            if (typo == 1) { 상나[numero] = 짧은수(); 상가[numero] = 읽기위치; 건너(상나[numero]); }
            else if (typo == 3) 상가[numero] = numero_integre();
            else if (typo == 7 || typo == 8) 상가[numero] = 짧은수();
            else if (typo == 9 || typo == 10 || typo == 12) { 상가[numero] = 짧은수(); 상나[numero] = 짧은수(); }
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
        for (int numero = 0; numero < 함수수 && !오류; numero++) {
            함수권한[numero] = 짧은수(); 함수명[numero] = 짧은수(); 함수형[numero] = 짧은수();
            상검사(함수명[numero], 1); 서술읽기(numero);
            if ((함수권한[numero] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[numero] & 8) == 0 && !말(함수명[numero], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[numero], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < numero; 앞++) if (같은말(함수명[앞], 함수명[numero]) && 같은말(함수형[앞], 함수형[numero])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !오류; 속성++) {
                int Nomine = 짧은수(), longitude = numero_integre(), Exeque = 읽기위치;
                if (!범위(Exeque, longitude)) { 실패("truncated method attribute"); break; }
                if (말(Nomine, "Code")) {
                    if (함수시작[numero] != 0) 실패("duplicate Code attribute");
                    함수스택[numero] = 짧은수(); 함수지역[numero] = 짧은수(); int 코드길이 = numero_integre();
                    if (함수스택[numero] > 128 || 함수지역[numero] > 128 || 함수지역[numero] < 함수인수수[numero]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[numero] = 읽기위치; 건너(코드길이); 함수끝[numero] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Exeque + longitude) 실패("Code attribute size mismatch");
                } else 건너(longitude);
            }
            if (함수시작[numero] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[numero];
            while (칸 < 함수끝[numero] && !오류) {
                int longitude = 명령길이(File[칸]);
                if (longitude == 0 || longitude > 함수끝[numero] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                frontiera[칸] = numero + 1; 칸 += longitude;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[numero];
            while (칸 < 함수끝[numero] && !오류) {
                int Valor = File[칸];
                if (Valor >= 153 && Valor <= 167 || Valor == 198 || Valor == 199) {
                    int 목적 = 칸 + (short)(File[칸 + 1] << 8 | File[칸 + 2]);
                    if (목적 < 함수시작[numero] || 목적 >= 함수끝[numero] || frontiera[목적] != numero + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valor);
            }
        }
        if (!오류) 속성건너();
        if (읽기위치 != Grandor) 실패("extra class file data");
    }
    static int 할당(int typo, int longitude) {
        if (longitude < 0 || longitude > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += longitude + 2; 힙[참조] = typo; 힙[참조 + 1] = longitude;
        return 참조;
    }
    static boolean 객체(int 참조, int typo) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != typo) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (오류) return 0;
        int 끝 = 상가[번호] + 상나[번호], numero = 상가[번호], longitude = 0;
        while (numero < 끝 && !오류) {
            int Valor = File[numero++];
            if (Valor == 0) 실패("invalid modified UTF-8");
            else if (Valor >= 192 && Valor <= 223 && numero < 끝) {
                int Sequente = File[numero++];
                if ((Sequente & 192) != 128) 실패("invalid modified UTF-8");
                Valor = (Valor & 31) << 6 | Sequente & 63;
                if (Valor != 0 && Valor < 128) 실패("overlong modified UTF-8");
            } else if (Valor >= 224 && Valor <= 239 && numero + 1 < 끝) {
                int 가 = File[numero++], 나 = File[numero++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valor = (Valor & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valor < 2048) 실패("overlong modified UTF-8");
            } else if (Valor >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + longitude++] = Valor;
        }
        힙[참조 + 1] = longitude; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valor) {
        int 참조 = 할당(1, Valor.length()); if (오류) return 0;
        for (int numero = 0; numero < Valor.length(); numero++) 힙[참조 + 2 + numero] = Valor.charAt(numero);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Scribe("null"); return; }
        if (!객체(참조, 1)) return;
        for (int numero = 0; numero < 힙[참조 + 1]; numero++) 사용자.문자쓰기(힙[참조 + 2 + numero]);
    }
    static int 수문자(int Valor) {
        int 참조 = 할당(1, 11); if (오류) return 0;
        int longitude = 0;
        if (Valor < 0) 힙[참조 + 2 + longitude++] = '-'; else Valor = -Valor;
        int 자리 = 1000000000; boolean Exeque = false;
        while (자리 != 0) {
            int numero = -(Valor / 자리);
            if (numero != 0 || Exeque || 자리 == 1) { 힙[참조 + 2 + longitude++] = '0' + numero; Exeque = true; }
            Valor %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = longitude; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int longitude = 힙[참조 + 1], numero = 0, Valor = 0; boolean 음수 = false;
        if (longitude > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; numero++; }
        if (numero == longitude) 실패("NumberFormatException");
        for (; numero < longitude && !오류; numero++) {
            int 숫자 = 힙[참조 + 2 + numero] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valor < -214748364 || Valor == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Valor = Valor * 10 - 숫자;
        }
        return 음수 ? Valor : -Valor;
    }
    static void 넣기(int Valor, int 형) {
        if (오류) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valor; 스택형[칸] = 형;
    }
    static int minus(int 형) {
        if (오류) return 0;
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
        int Valor = minus(형); 지역값[틀 * 128 + 번호] = Valor; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int 위치 = 틀위치[틀];
        if (위치 < 함수시작[틀함수[틀]] || 위치 >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return File[위치];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int 위치) {
        int 함수 = 틀함수[틀];
        if (위치 < 함수시작[함수] || 위치 >= 함수끝[함수] || frontiera[위치] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = 위치;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int Sequente = 틀 + 1;
        for (int numero = 0; numero < 128; numero++) 지역형[Sequente * 128 + numero] = 0;
        for (int numero = 함수인수수[함수] - 1; numero >= 0; numero--) {
            지역값[Sequente * 128 + numero] = minus(함수인수형[함수 * 16 + numero]); 지역형[Sequente * 128 + numero] = 함수인수형[함수 * 16 + numero];
        }
        틀 = Sequente; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valor = 형 == 0 ? 0 : minus(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valor, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nomine, int 형식, int Commando) {
        boolean Exito = 말(소유, "java/io/FileOutputStream");
        int typo = Exito ? 6 : 5;
        if (Commando == 183 && 말(Nomine, "<init>")) {
            boolean 이어 = false;
            if (Exito && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = minus(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = minus(2), 흐름 = minus(2);
            if (!객체(파일이름, 1) || !객체(흐름, typo) || 오류) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int longitude = 힙[파일이름 + 1];
            if (longitude < 1 || longitude > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < longitude; 칸++) {
                int Valor = 힙[파일이름 + 2 + 칸];
                if (Valor < 1 || Valor > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valor;
            }
            흐름파일이름[longitude] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, Exito ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Commando != 182) { 실패("invalid file stream invocation"); return; }
        int action = -1, Valor = 0;
        if (말(Nomine, "close") && 말(형식, "()V")) action = 0;
        if (!Exito && 말(Nomine, "read") && 말(형식, "()I")) action = 1;
        if (Exito && 말(Nomine, "write") && 말(형식, "(I)V")) { action = 2; Valor = minus(1); }
        if (action < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = minus(2);
        if (!객체(흐름, typo) || 오류) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (action == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (action == 1) {
            int resultato = 사용자.파일한바이트읽기(서술자);
            if (resultato < -1) 실패("IOException: read failed"); else 넣기(resultato, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valor) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Commando) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nomine = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (오류) return;
        if (같은말(소유, 클래스명)) {
            if (Commando != 184) { 실패("only static user methods are supported"); return; }
            for (int numero = 0; numero < 함수수; numero++) if (같은말(Nomine, 함수명[numero]) && 같은말(형식, 함수형[numero])) {
                if ((함수권한[numero] & 8) == 0) 실패("method is not static"); else 호출(numero);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nomine, 형식, Commando); return;
        }
        if (Commando == 184 && 말(소유, "java/lang/Integer") && 말(Nomine, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(minus(2)), 1); return;
        }
        if (Commando == 182 && 말(소유, "java/io/PrintStream") && (말(Nomine, "println") || 말(Nomine, "print"))) {
            int 형 = 0, Valor = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valor = minus(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valor = minus(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valor = minus(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valor = minus(2); }
            else if (!말(형식, "()V") || !말(Nomine, "println")) 실패("unsupported print descriptor");
            if (minus(2) != -1) 실패("invalid PrintStream receiver");
            if (오류) return;
            if (형 == 1) 자바도구.수쓰기(Valor);
            if (형 == 2) 사용자.Scribe(Valor == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valor & 65535);
            if (형 == 4) 글쓰기(Valor);
            if (말(Nomine, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Commando == 182 && 말(소유, "java/lang/String")) {
            if (말(Nomine, "length") && 말(형식, "()I")) {
                int 참조 = minus(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nomine, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = minus(1), 참조 = minus(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Commando == 183 && 말(Nomine, "<init>") && 말(형식, "()V")) { 객체(minus(2), 4); return; }
            if (Commando == 182 && 말(Nomine, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = minus(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Commando == 182 && 말(Nomine, "append")) {
                int texto = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) texto = 수문자(minus(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) texto = 호스트문자(minus(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valor = minus(1); texto = 할당(1, 1); if (!오류) 힙[texto + 2] = Valor & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { texto = minus(2); if (texto == 0) texto = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = minus(2); if (!객체(참조, 4) || !객체(texto, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[texto + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (오류) return;
                for (int numero = 0; numero < 앞길이; numero++) 힙[새글 + 2 + numero] = 힙[앞 + 2 + numero];
                for (int numero = 0; numero < 뒤길이; numero++) 힙[새글 + 2 + 앞길이 + numero] = 힙[texto + 2 + numero];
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
        while (틀 >= 0 && !오류) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Exeque = 틀위치[틀], Valor = 명바();
            if (오류) break;
            if (Valor == 0) continue;
            if (Valor == 1) { 넣기(0, 2); continue; }
            if (Valor >= 2 && Valor <= 8) { 넣기(Valor - 3, 1); continue; }
            if (Valor == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valor == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valor == 18 || Valor == 19) {
                int numero = Valor == 18 ? 명바() : 명짧();
                if (numero <= 0 || numero >= 상수수) 실패("invalid ldc constant");
                else if (상종류[numero] == 3) 넣기(상가[numero], 1);
                else if (상종류[numero] == 8) 넣기(상문자(상가[numero]), 2);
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
                int 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Valor == 46 ? 2 : 3);
                if (!오류) 넣기(힙[칸], Valor == 46 ? 1 : 2); continue;
            }
            if (Valor == 79 || Valor == 83) {
                int 원소 = minus(Valor == 79 ? 1 : 2), 첨자 = minus(1), 참조 = minus(2), 칸 = 배열칸(참조, 첨자, Valor == 79 ? 2 : 3);
                if (Valor == 83 && 원소 != 0) 객체(원소, 1);
                if (!오류) 힙[칸] = 원소; continue;
            }
            if (Valor == 87) { minus(0); continue; }
            if (Valor == 89) { int 가 = minus(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valor == 95) { int 가 = minus(0), 가형 = 반환형, 나 = minus(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valor == 96 || Valor == 100 || Valor == 104 || Valor == 108 || Valor == 112 || Valor == 120
                || Valor == 122 || Valor == 124 || Valor == 126 || Valor == 128 || Valor == 130) {
                int 나 = minus(1), 가 = minus(1), resultato = 0;
                if ((Valor == 108 || Valor == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valor == 96) resultato = 가 + 나;
                if (Valor == 100) resultato = 가 - 나;
                if (Valor == 104) resultato = 가 * 나;
                if (Valor == 108) resultato = 가 / 나;
                if (Valor == 112) resultato = 가 % 나;
                if (Valor == 120) resultato = 가 << 나;
                if (Valor == 122) resultato = 가 >> 나;
                if (Valor == 124) resultato = 가 >>> 나;
                if (Valor == 126) resultato = 가 & 나;
                if (Valor == 128) resultato = 가 | 나;
                if (Valor == 130) resultato = 가 ^ 나;
                넣기(resultato, 1); continue;
            }
            if (Valor == 116) { 넣기(-minus(1), 1); continue; }
            if (Valor == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(minus(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valor >= 145 && Valor <= 147) {
                int numero = minus(1); 넣기(Valor == 145 ? (byte)numero : Valor == 146 ? (char)numero : (short)numero, 1); continue;
            }
            if (Valor >= 153 && Valor <= 167 || Valor == 198 || Valor == 199) {
                int 목적 = Exeque + (short)명짧(); boolean 갈까 = Valor == 167;
                if (Valor >= 153 && Valor <= 158) {
                    int numero = minus(1); 갈까 = Valor == 153 ? numero == 0 : Valor == 154 ? numero != 0 : Valor == 155 ? numero < 0 : Valor == 156 ? numero >= 0 : Valor == 157 ? numero > 0 : numero <= 0;
                } else if (Valor >= 159 && Valor <= 166) {
                    int 나 = minus(Valor >= 165 ? 2 : 1), 가 = minus(Valor >= 165 ? 2 : 1);
                    갈까 = Valor == 159 || Valor == 165 ? 가 == 나 : Valor == 160 || Valor == 166 ? 가 != 나 : Valor == 161 ? 가 < 나 : Valor == 162 ? 가 >= 나 : Valor == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valor == 198 || Valor == 199) { int numero = minus(2); 갈까 = Valor == 198 ? numero == 0 : numero != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valor == 172 || Valor == 176 || Valor == 177) { 반환(Valor == 172 ? 1 : Valor == 176 ? 2 : 0); continue; }
            if (Valor == 178) {
                int numero = 명짧(); if (!상검사(numero, 9)) continue;
                if (!말(클래스문자(상가[numero]), "java/lang/System") || !말(참조이름(상나[numero]), "out")
                    || !말(참조형식(상나[numero]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valor == 182 || Valor == 183 || Valor == 184) { 함수호출(명짧(), Valor); continue; }
            if (Valor == 187) {
                int Nomine = 클래스문자(명짧());
                if (말(Nomine, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nomine, "java/io/FileInputStream") || 말(Nomine, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nomine, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!오류) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valor == 188 || Valor == 189) {
                if (Valor == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int longitude = minus(1); 넣기(할당(Valor == 188 ? 2 : 3, longitude), 2); continue;
            }
            if (Valor == 190) {
                int 참조 = minus(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valor == 192) {
                int Nomine = 클래스문자(명짧()), 참조 = minus(2);
                if (!말(Nomine, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Exeque() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Argumentos(0), "-version")) {
            사용자.Scribe("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Scribe("Usage: java CLASS [ARGS]\n"); return 2; }
        int longitude = 자바도구.Nomine(Nomine_del_file, 사용자.Argumentos(0));
        if (longitude < 1 || longitude > 57) { 사용자.Scribe("java: invalid class name\n"); return 2; }
        Nomine_del_file[longitude] = '.'; Nomine_del_file[longitude + 1] = 'c'; Nomine_del_file[longitude + 2] = 'l'; Nomine_del_file[longitude + 3] = 'a'; Nomine_del_file[longitude + 4] = 's'; Nomine_del_file[longitude + 5] = 's';
        Grandor = 사용자.파일읽기(Nomine_del_file, File);
        if (Grandor < 0) { 사용자.Scribe("java: cannot read class: "); 자바도구.수쓰기(Grandor); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (오류) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!오류 && 힙[문자이름 + 1] != longitude) 실패("class name does not match file");
        for (int numero = 0; numero < longitude && !오류; numero++) if (힙[문자이름 + 2 + numero] != Nomine_del_file[numero]) 실패("class name does not match file");
        int 진입 = -1;
        for (int numero = 0; numero < 함수수; numero++) if (말(함수명[numero], "main") && 말(함수형[numero], "([Ljava/lang/String;)V") && (함수권한[numero] & 9) == 9) 진입 = numero;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (오류) return 1;
        int Argumentos = 할당(3, 사용자.인수개수() - 1);
        for (int numero = 1; numero < 사용자.인수개수() && !오류; numero++) 힙[Argumentos + 1 + numero] = 호스트문자(사용자.Argumentos(numero));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argumentos; 지역형[0] = 2;
        실행(); return 오류 ? 1 : 0;
    }
}
