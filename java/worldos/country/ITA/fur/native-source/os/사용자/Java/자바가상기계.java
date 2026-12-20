// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Figure/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Figure = new int[16384], Non_dal_file = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Dimension, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Erôr;

    static void 실패(String 말) {
        if (!Erôr) { 사용자.Scrivi("JVM error: "); 사용자.Scrivi(말); 사용자.문자쓰기(10); }
        Erôr = true;
    }
    static boolean 범위(int Eseguis, int 길이) { return Eseguis >= 0 && 길이 >= 0 && Eseguis <= Dimension - 길이; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Figure[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int 정수() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int 길이) { if (!범위(읽기위치, 길이)) 실패("invalid attribute size"); else 읽기위치 += 길이; }
    static boolean 상검사(int numar, int 종류) {
        if (numar <= 0 || numar >= 상수수 || 상종류[numar] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Eseguis, int 길이, String 말) {
        if (!범위(Eseguis, 길이) || 길이 != 말.length()) return false;
        for (int numar = 0; numar < 길이; numar++) if (Figure[Eseguis + numar] != 말.charAt(numar)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int numar = 0; numar < 상나[가]; numar++) if (Figure[상가[가] + numar] != Figure[상가[나] + numar]) return false;
        return true;
    }
    static int 클래스문자(int numar) { return 상검사(numar, 7) && 상검사(상가[numar], 1) ? 상가[numar] : 0; }
    static int 참조이름(int numar) { return 상검사(numar, 12) && 상검사(상가[numar], 1) ? 상가[numar] : 0; }
    static int 참조형식(int numar) { return 상검사(numar, 12) && 상검사(상나[numar], 1) ? 상나[numar] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Valôr = 바이트();
        if (Valôr == 'V' && 빈형) return 0;
        if (Valôr == 'I' || Valôr == 'B' || Valôr == 'C' || Valôr == 'S' || Valôr == 'Z') return 1;
        if (Valôr == '[') { 서술형(끝, false); return 2; }
        if (Valôr == 'L') {
            int Eseguis = 읽기위치;
            while (읽기위치 < 끝 && Figure[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Eseguis) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funzion) {
        int 이전 = 읽기위치, numar = 함수형[Funzion];
        if (!상검사(numar, 1)) return;
        읽기위치 = 상가[numar]; int 끝 = 읽기위치 + 상나[numar];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Erôr && 읽기위치 < 끝 && Figure[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Funzion * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[Funzion] = 서술형(끝, true); 함수인수수[Funzion] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int numar = 0; numar < 개수 && !Erôr; numar++) { 상검사(짧은수(), 1); 건너(정수()); }
    }
    static int 명령길이(int Valôr) {
        if (Valôr == 16 || Valôr == 18 || Valôr == 21 || Valôr == 25 || Valôr == 54 || Valôr == 58 || Valôr == 188) return 2;
        if (Valôr == 17 || Valôr == 19 || Valôr == 132 || Valôr >= 153 && Valôr <= 167
            || Valôr >= 178 && Valôr <= 184 || Valôr == 187 || Valôr == 189 || Valôr == 192 || Valôr == 198 || Valôr == 199) return 3;
        if (Valôr >= 0 && Valôr <= 8 || Valôr >= 26 && Valôr <= 29 || Valôr >= 42 && Valôr <= 46 || Valôr == 50
            || Valôr >= 59 && Valôr <= 62 || Valôr >= 75 && Valôr <= 79 || Valôr == 83 || Valôr == 87 || Valôr == 89 || Valôr == 95
            || Valôr == 96 || Valôr == 100 || Valôr == 104 || Valôr == 108 || Valôr == 112 || Valôr == 116
            || Valôr == 120 || Valôr == 122 || Valôr == 124 || Valôr == 126 || Valôr == 128 || Valôr == 130
            || Valôr >= 145 && Valôr <= 147 || Valôr == 172 || Valôr == 176 || Valôr == 177 || Valôr == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (정수() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int numar = 1; numar < 상수수 && !Erôr; numar++) {
            int 종류 = 바이트(); 상종류[numar] = 종류;
            if (종류 == 1) { 상나[numar] = 짧은수(); 상가[numar] = 읽기위치; 건너(상나[numar]); }
            else if (종류 == 3) 상가[numar] = 정수();
            else if (종류 == 7 || 종류 == 8) 상가[numar] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[numar] = 짧은수(); 상나[numar] = 짧은수(); }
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
        for (int numar = 0; numar < 함수수 && !Erôr; numar++) {
            함수권한[numar] = 짧은수(); 함수명[numar] = 짧은수(); 함수형[numar] = 짧은수();
            상검사(함수명[numar], 1); 서술읽기(numar);
            if ((함수권한[numar] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[numar] & 8) == 0 && !말(함수명[numar], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[numar], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < numar; 앞++) if (같은말(함수명[앞], 함수명[numar]) && 같은말(함수형[앞], 함수형[numar])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Atribût = 0; Atribût < 개수 && !Erôr; Atribût++) {
                int Nom = 짧은수(), 길이 = 정수(), Eseguis = 읽기위치;
                if (!범위(Eseguis, 길이)) { 실패("truncated method attribute"); break; }
                if (말(Nom, "Code")) {
                    if (함수시작[numar] != 0) 실패("duplicate Code attribute");
                    함수스택[numar] = 짧은수(); 함수지역[numar] = 짧은수(); int 코드길이 = 정수();
                    if (함수스택[numar] > 128 || 함수지역[numar] > 128 || 함수지역[numar] < 함수인수수[numar]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[numar] = 읽기위치; 건너(코드길이); 함수끝[numar] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Eseguis + 길이) 실패("Code attribute size mismatch");
                } else 건너(길이);
            }
            if (함수시작[numar] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[numar];
            while (칸 < 함수끝[numar] && !Erôr) {
                int 길이 = 명령길이(Figure[칸]);
                if (길이 == 0 || 길이 > 함수끝[numar] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = numar + 1; 칸 += 길이;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[numar];
            while (칸 < 함수끝[numar] && !Erôr) {
                int Valôr = Figure[칸];
                if (Valôr >= 153 && Valôr <= 167 || Valôr == 198 || Valôr == 199) {
                    int 목적 = 칸 + (short)(Figure[칸 + 1] << 8 | Figure[칸 + 2]);
                    if (목적 < 함수시작[numar] || 목적 >= 함수끝[numar] || 경계[목적] != numar + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Valôr);
            }
        }
        if (!Erôr) 속성건너();
        if (읽기위치 != Dimension) 실패("extra class file data");
    }
    static int 할당(int 종류, int 길이) {
        if (길이 < 0 || 길이 > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += 길이 + 2; 힙[참조] = 종류; 힙[참조 + 1] = 길이;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Erôr) return 0;
        int 끝 = 상가[번호] + 상나[번호], numar = 상가[번호], 길이 = 0;
        while (numar < 끝 && !Erôr) {
            int Valôr = Figure[numar++];
            if (Valôr == 0) 실패("invalid modified UTF-8");
            else if (Valôr >= 192 && Valôr <= 223 && numar < 끝) {
                int 다음 = Figure[numar++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Valôr = (Valôr & 31) << 6 | 다음 & 63;
                if (Valôr != 0 && Valôr < 128) 실패("overlong modified UTF-8");
            } else if (Valôr >= 224 && Valôr <= 239 && numar + 1 < 끝) {
                int 가 = Figure[numar++], 나 = Figure[numar++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Valôr = (Valôr & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Valôr < 2048) 실패("overlong modified UTF-8");
            } else if (Valôr >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + 길이++] = Valôr;
        }
        힙[참조 + 1] = 길이; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Valôr) {
        int 참조 = 할당(1, Valôr.length()); if (Erôr) return 0;
        for (int numar = 0; numar < Valôr.length(); numar++) 힙[참조 + 2 + numar] = Valôr.charAt(numar);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Scrivi("null"); return; }
        if (!객체(참조, 1)) return;
        for (int numar = 0; numar < 힙[참조 + 1]; numar++) 사용자.문자쓰기(힙[참조 + 2 + numar]);
    }
    static int 수문자(int Valôr) {
        int 참조 = 할당(1, 11); if (Erôr) return 0;
        int 길이 = 0;
        if (Valôr < 0) 힙[참조 + 2 + 길이++] = '-'; else Valôr = -Valôr;
        int 자리 = 1000000000; boolean Eseguis = false;
        while (자리 != 0) {
            int numar = -(Valôr / 자리);
            if (numar != 0 || Eseguis || 자리 == 1) { 힙[참조 + 2 + 길이++] = '0' + numar; Eseguis = true; }
            Valôr %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = 길이; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int 길이 = 힙[참조 + 1], numar = 0, Valôr = 0; boolean 음수 = false;
        if (길이 > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; numar++; }
        if (numar == 길이) 실패("NumberFormatException");
        for (; numar < 길이 && !Erôr; numar++) {
            int 숫자 = 힙[참조 + 2 + numar] - '0';
            if (숫자 < 0 || 숫자 > 9 || Valôr < -214748364 || Valôr == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Valôr = Valôr * 10 - 숫자;
        }
        return 음수 ? Valôr : -Valôr;
    }
    static void 넣기(int Valôr, int 형) {
        if (Erôr) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Valôr; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Erôr) return 0;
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
        int Valôr = 빼기(형); 지역값[틀 * 128 + 번호] = Valôr; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Posizion = 틀위치[틀];
        if (Posizion < 함수시작[틀함수[틀]] || Posizion >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Figure[Posizion];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int Posizion) {
        int Funzion = 틀함수[틀];
        if (Posizion < 함수시작[Funzion] || Posizion >= 함수끝[Funzion] || 경계[Posizion] != Funzion + 1) 실패("invalid branch target");
        else 틀위치[틀] = Posizion;
    }
    static void 호출(int Funzion) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int numar = 0; numar < 128; numar++) 지역형[다음 * 128 + numar] = 0;
        for (int numar = 함수인수수[Funzion] - 1; numar >= 0; numar--) {
            지역값[다음 * 128 + numar] = 빼기(함수인수형[Funzion * 16 + numar]); 지역형[다음 * 128 + numar] = 함수인수형[Funzion * 16 + numar];
        }
        틀 = 다음; 틀함수[틀] = Funzion; 틀위치[틀] = 함수시작[Funzion]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Valôr = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Valôr, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Nom, int 형식, int Comant) {
        boolean Jessude = 말(소유, "java/io/FileOutputStream");
        int 종류 = Jessude ? 6 : 5;
        if (Comant == 183 && 말(Nom, "<init>")) {
            boolean 이어 = false;
            if (Jessude && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Erôr) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int 길이 = 힙[파일이름 + 1];
            if (길이 < 1 || 길이 > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < 길이; 칸++) {
                int Valôr = 힙[파일이름 + 2 + 칸];
                if (Valôr < 1 || Valôr > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Valôr;
            }
            흐름파일이름[길이] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, Jessude ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Comant != 182) { 실패("invalid file stream invocation"); return; }
        int Azion = -1, Valôr = 0;
        if (말(Nom, "close") && 말(형식, "()V")) Azion = 0;
        if (!Jessude && 말(Nom, "read") && 말(형식, "()I")) Azion = 1;
        if (Jessude && 말(Nom, "write") && 말(형식, "(I)V")) { Azion = 2; Valôr = 빼기(1); }
        if (Azion < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Erôr) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Azion == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Azion == 1) {
            int ôfrin = 사용자.파일한바이트읽기(서술자);
            if (ôfrin < -1) 실패("IOException: read failed"); else 넣기(ôfrin, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Valôr) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Comant) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Nom = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Erôr) return;
        if (같은말(소유, 클래스명)) {
            if (Comant != 184) { 실패("only static user methods are supported"); return; }
            for (int numar = 0; numar < 함수수; numar++) if (같은말(Nom, 함수명[numar]) && 같은말(형식, 함수형[numar])) {
                if ((함수권한[numar] & 8) == 0) 실패("method is not static"); else 호출(numar);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Nom, 형식, Comant); return;
        }
        if (Comant == 184 && 말(소유, "java/lang/Integer") && 말(Nom, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Comant == 182 && 말(소유, "java/io/PrintStream") && (말(Nom, "println") || 말(Nom, "print"))) {
            int 형 = 0, Valôr = 0;
            if (말(형식, "(I)V")) { 형 = 1; Valôr = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Valôr = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Valôr = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Valôr = 빼기(2); }
            else if (!말(형식, "()V") || !말(Nom, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Erôr) return;
            if (형 == 1) 자바도구.수쓰기(Valôr);
            if (형 == 2) 사용자.Scrivi(Valôr == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Valôr & 65535);
            if (형 == 4) 글쓰기(Valôr);
            if (말(Nom, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Comant == 182 && 말(소유, "java/lang/String")) {
            if (말(Nom, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Nom, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Comant == 183 && 말(Nom, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Comant == 182 && 말(Nom, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Comant == 182 && 말(Nom, "append")) {
                int Test = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Test = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Test = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Valôr = 빼기(1); Test = 할당(1, 1); if (!Erôr) 힙[Test + 2] = Valôr & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Test = 빼기(2); if (Test == 0) Test = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(Test, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Test + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Erôr) return;
                for (int numar = 0; numar < 앞길이; numar++) 힙[새글 + 2 + numar] = 힙[앞 + 2 + numar];
                for (int numar = 0; numar < 뒤길이; numar++) 힙[새글 + 2 + 앞길이 + numar] = 힙[Test + 2 + numar];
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
        while (틀 >= 0 && !Erôr) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Eseguis = 틀위치[틀], Valôr = 명바();
            if (Erôr) break;
            if (Valôr == 0) continue;
            if (Valôr == 1) { 넣기(0, 2); continue; }
            if (Valôr >= 2 && Valôr <= 8) { 넣기(Valôr - 3, 1); continue; }
            if (Valôr == 16) { 넣기((byte)명바(), 1); continue; }
            if (Valôr == 17) { 넣기((short)명짧(), 1); continue; }
            if (Valôr == 18 || Valôr == 19) {
                int numar = Valôr == 18 ? 명바() : 명짧();
                if (numar <= 0 || numar >= 상수수) 실패("invalid ldc constant");
                else if (상종류[numar] == 3) 넣기(상가[numar], 1);
                else if (상종류[numar] == 8) 넣기(상문자(상가[numar]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Valôr == 21 || Valôr == 25) { 지역읽기(명바(), Valôr == 21 ? 1 : 2); continue; }
            if (Valôr >= 26 && Valôr <= 29) { 지역읽기(Valôr - 26, 1); continue; }
            if (Valôr >= 42 && Valôr <= 45) { 지역읽기(Valôr - 42, 2); continue; }
            if (Valôr == 54 || Valôr == 58) { 지역쓰기(명바(), Valôr == 54 ? 1 : 2); continue; }
            if (Valôr >= 59 && Valôr <= 62) { 지역쓰기(Valôr - 59, 1); continue; }
            if (Valôr >= 75 && Valôr <= 78) { 지역쓰기(Valôr - 75, 2); continue; }
            if (Valôr == 46 || Valôr == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valôr == 46 ? 2 : 3);
                if (!Erôr) 넣기(힙[칸], Valôr == 46 ? 1 : 2); continue;
            }
            if (Valôr == 79 || Valôr == 83) {
                int 원소 = 빼기(Valôr == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Valôr == 79 ? 2 : 3);
                if (Valôr == 83 && 원소 != 0) 객체(원소, 1);
                if (!Erôr) 힙[칸] = 원소; continue;
            }
            if (Valôr == 87) { 빼기(0); continue; }
            if (Valôr == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Valôr == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Valôr == 96 || Valôr == 100 || Valôr == 104 || Valôr == 108 || Valôr == 112 || Valôr == 120
                || Valôr == 122 || Valôr == 124 || Valôr == 126 || Valôr == 128 || Valôr == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), ôfrin = 0;
                if ((Valôr == 108 || Valôr == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Valôr == 96) ôfrin = 가 + 나;
                if (Valôr == 100) ôfrin = 가 - 나;
                if (Valôr == 104) ôfrin = 가 * 나;
                if (Valôr == 108) ôfrin = 가 / 나;
                if (Valôr == 112) ôfrin = 가 % 나;
                if (Valôr == 120) ôfrin = 가 << 나;
                if (Valôr == 122) ôfrin = 가 >> 나;
                if (Valôr == 124) ôfrin = 가 >>> 나;
                if (Valôr == 126) ôfrin = 가 & 나;
                if (Valôr == 128) ôfrin = 가 | 나;
                if (Valôr == 130) ôfrin = 가 ^ 나;
                넣기(ôfrin, 1); continue;
            }
            if (Valôr == 116) { 넣기(-빼기(1), 1); continue; }
            if (Valôr == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Valôr >= 145 && Valôr <= 147) {
                int numar = 빼기(1); 넣기(Valôr == 145 ? (byte)numar : Valôr == 146 ? (char)numar : (short)numar, 1); continue;
            }
            if (Valôr >= 153 && Valôr <= 167 || Valôr == 198 || Valôr == 199) {
                int 목적 = Eseguis + (short)명짧(); boolean 갈까 = Valôr == 167;
                if (Valôr >= 153 && Valôr <= 158) {
                    int numar = 빼기(1); 갈까 = Valôr == 153 ? numar == 0 : Valôr == 154 ? numar != 0 : Valôr == 155 ? numar < 0 : Valôr == 156 ? numar >= 0 : Valôr == 157 ? numar > 0 : numar <= 0;
                } else if (Valôr >= 159 && Valôr <= 166) {
                    int 나 = 빼기(Valôr >= 165 ? 2 : 1), 가 = 빼기(Valôr >= 165 ? 2 : 1);
                    갈까 = Valôr == 159 || Valôr == 165 ? 가 == 나 : Valôr == 160 || Valôr == 166 ? 가 != 나 : Valôr == 161 ? 가 < 나 : Valôr == 162 ? 가 >= 나 : Valôr == 163 ? 가 > 나 : 가 <= 나;
                } else if (Valôr == 198 || Valôr == 199) { int numar = 빼기(2); 갈까 = Valôr == 198 ? numar == 0 : numar != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Valôr == 172 || Valôr == 176 || Valôr == 177) { 반환(Valôr == 172 ? 1 : Valôr == 176 ? 2 : 0); continue; }
            if (Valôr == 178) {
                int numar = 명짧(); if (!상검사(numar, 9)) continue;
                if (!말(클래스문자(상가[numar]), "java/lang/System") || !말(참조이름(상나[numar]), "out")
                    || !말(참조형식(상나[numar]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Valôr == 182 || Valôr == 183 || Valôr == 184) { 함수호출(명짧(), Valôr); continue; }
            if (Valôr == 187) {
                int Nom = 클래스문자(명짧());
                if (말(Nom, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Nom, "java/io/FileInputStream") || 말(Nom, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Nom, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Erôr) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Valôr == 188 || Valôr == 189) {
                if (Valôr == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int 길이 = 빼기(1); 넣기(할당(Valôr == 188 ? 2 : 3, 길이), 2); continue;
            }
            if (Valôr == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Valôr == 192) {
                int Nom = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Nom, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Eseguis() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Argoments(0), "-version")) {
            사용자.Scrivi("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Scrivi("Usage: java CLASS [ARGS]\n"); return 2; }
        int 길이 = 자바도구.Nom(Non_dal_file, 사용자.Argoments(0));
        if (길이 < 1 || 길이 > 57) { 사용자.Scrivi("java: invalid class name\n"); return 2; }
        Non_dal_file[길이] = '.'; Non_dal_file[길이 + 1] = 'c'; Non_dal_file[길이 + 2] = 'l'; Non_dal_file[길이 + 3] = 'a'; Non_dal_file[길이 + 4] = 's'; Non_dal_file[길이 + 5] = 's';
        Dimension = 사용자.파일읽기(Non_dal_file, Figure);
        if (Dimension < 0) { 사용자.Scrivi("java: cannot read class: "); 자바도구.수쓰기(Dimension); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Erôr) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Erôr && 힙[문자이름 + 1] != 길이) 실패("class name does not match file");
        for (int numar = 0; numar < 길이 && !Erôr; numar++) if (힙[문자이름 + 2 + numar] != Non_dal_file[numar]) 실패("class name does not match file");
        int 진입 = -1;
        for (int numar = 0; numar < 함수수; numar++) if (말(함수명[numar], "main") && 말(함수형[numar], "([Ljava/lang/String;)V") && (함수권한[numar] & 9) == 9) 진입 = numar;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Erôr) return 1;
        int Argoments = 할당(3, 사용자.인수개수() - 1);
        for (int numar = 1; numar < 사용자.인수개수() && !Erôr; numar++) 힙[Argoments + 1 + numar] = 호스트문자(사용자.Argoments(numar));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argoments; 지역형[0] = 2;
        실행(); return Erôr ? 1 : 0;
    }
}
