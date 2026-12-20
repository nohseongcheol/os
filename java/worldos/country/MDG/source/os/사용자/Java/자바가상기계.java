// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Rakitra/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Rakitra = new int[16384], 파일명 = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Habe, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Tsy_fetezana;

    static void diso(String 말) {
        if (!Tsy_fetezana) { 사용자.Manoratra("JVM error: "); 사용자.Manoratra(말); 사용자.문자쓰기(10); }
        Tsy_fetezana = true;
    }
    static boolean 범위(int Alefaso, int halavana) { return Alefaso >= 0 && halavana >= 0 && Alefaso <= Habe - halavana; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { diso("truncated class file"); return 0; }
        return Rakitra[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int isa_tsimivaky() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int halavana) { if (!범위(읽기위치, halavana)) diso("invalid attribute size"); else 읽기위치 += halavana; }
    static boolean 상검사(int nomerao, int lohavy) {
        if (nomerao <= 0 || nomerao >= 상수수 || 상종류[nomerao] != lohavy) { diso("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Alefaso, int halavana, String 말) {
        if (!범위(Alefaso, halavana) || halavana != 말.length()) return false;
        for (int nomerao = 0; nomerao < halavana; nomerao++) if (Rakitra[Alefaso + nomerao] != 말.charAt(nomerao)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nomerao = 0; nomerao < 상나[가]; nomerao++) if (Rakitra[상가[가] + nomerao] != Rakitra[상가[나] + nomerao]) return false;
        return true;
    }
    static int 클래스문자(int nomerao) { return 상검사(nomerao, 7) && 상검사(상가[nomerao], 1) ? 상가[nomerao] : 0; }
    static int 참조이름(int nomerao) { return 상검사(nomerao, 12) && 상검사(상가[nomerao], 1) ? 상가[nomerao] : 0; }
    static int 참조형식(int nomerao) { return 상검사(nomerao, 12) && 상검사(상나[nomerao], 1) ? 상나[nomerao] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { diso("invalid descriptor"); return 0; }
        int Sanda = 바이트();
        if (Sanda == 'V' && 빈형) return 0;
        if (Sanda == 'I' || Sanda == 'B' || Sanda == 'C' || Sanda == 'S' || Sanda == 'Z') return 1;
        if (Sanda == '[') { 서술형(끝, false); return 2; }
        if (Sanda == 'L') {
            int Alefaso = 읽기위치;
            while (읽기위치 < 끝 && Rakitra[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Alefaso) diso("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        diso("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, nomerao = 함수형[함수];
        if (!상검사(nomerao, 1)) return;
        읽기위치 = 상가[nomerao]; int 끝 = 읽기위치 + 상나[nomerao];
        if (바이트() != '(') diso("invalid method descriptor");
        int 개수 = 0;
        while (!Tsy_fetezana && 읽기위치 < 끝 && Rakitra[읽기위치] != ')') {
            if (개수 == 16) { diso("too many method arguments"); break; }
            함수인수형[함수 * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') diso("invalid method descriptor");
        함수반환[함수] = 서술형(끝, true); 함수인수수[함수] = 개수;
        if (읽기위치 != 끝) diso("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int nomerao = 0; nomerao < 개수 && !Tsy_fetezana; nomerao++) { 상검사(짧은수(), 1); 건너(isa_tsimivaky()); }
    }
    static int 명령길이(int Sanda) {
        if (Sanda == 16 || Sanda == 18 || Sanda == 21 || Sanda == 25 || Sanda == 54 || Sanda == 58 || Sanda == 188) return 2;
        if (Sanda == 17 || Sanda == 19 || Sanda == 132 || Sanda >= 153 && Sanda <= 167
            || Sanda >= 178 && Sanda <= 184 || Sanda == 187 || Sanda == 189 || Sanda == 192 || Sanda == 198 || Sanda == 199) return 3;
        if (Sanda >= 0 && Sanda <= 8 || Sanda >= 26 && Sanda <= 29 || Sanda >= 42 && Sanda <= 46 || Sanda == 50
            || Sanda >= 59 && Sanda <= 62 || Sanda >= 75 && Sanda <= 79 || Sanda == 83 || Sanda == 87 || Sanda == 89 || Sanda == 95
            || Sanda == 96 || Sanda == 100 || Sanda == 104 || Sanda == 108 || Sanda == 112 || Sanda == 116
            || Sanda == 120 || Sanda == 122 || Sanda == 124 || Sanda == 126 || Sanda == 128 || Sanda == 130
            || Sanda >= 145 && Sanda <= 147 || Sanda == 172 || Sanda == 176 || Sanda == 177 || Sanda == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (isa_tsimivaky() != 0xcafebabe) diso("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) diso("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { diso("constant pool limit (511)"); return; }
        for (int nomerao = 1; nomerao < 상수수 && !Tsy_fetezana; nomerao++) {
            int lohavy = 바이트(); 상종류[nomerao] = lohavy;
            if (lohavy == 1) { 상나[nomerao] = 짧은수(); 상가[nomerao] = 읽기위치; 건너(상나[nomerao]); }
            else if (lohavy == 3) 상가[nomerao] = isa_tsimivaky();
            else if (lohavy == 7 || lohavy == 8) 상가[nomerao] = 짧은수();
            else if (lohavy == 9 || lohavy == 10 || lohavy == 12) { 상가[nomerao] = 짧은수(); 상나[nomerao] = 짧은수(); }
            else diso("unsupported constant type");
        }
        int 권한 = 짧은수();
        if ((권한 & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) diso("unsupported class flags");
        클래스명 = 클래스문자(짧은수());
        if (!말(클래스문자(짧은수()), "java/lang/Object")) diso("inheritance unsupported");
        if (짧은수() != 0) diso("interfaces unsupported");
        if (짧은수() != 0) diso("fields unsupported");
        함수수 = 짧은수();
        if (함수수 < 1 || 함수수 > 32) { diso("method count limit (32)"); return; }
        for (int nomerao = 0; nomerao < 함수수 && !Tsy_fetezana; nomerao++) {
            함수권한[nomerao] = 짧은수(); 함수명[nomerao] = 짧은수(); 함수형[nomerao] = 짧은수();
            상검사(함수명[nomerao], 1); 서술읽기(nomerao);
            if ((함수권한[nomerao] & (0x100 | 0x400 | 0x20)) != 0) diso("native, abstract and synchronized methods unsupported");
            if ((함수권한[nomerao] & 8) == 0 && !말(함수명[nomerao], "<init>")) diso("instance methods unsupported");
            if (말(함수명[nomerao], "<clinit>")) diso("class initializers unsupported");
            for (int 앞 = 0; 앞 < nomerao; 앞++) if (같은말(함수명[앞], 함수명[nomerao]) && 같은말(함수형[앞], 함수형[nomerao])) diso("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Tsy_fetezana; 속성++) {
                int Anarana = 짧은수(), halavana = isa_tsimivaky(), Alefaso = 읽기위치;
                if (!범위(Alefaso, halavana)) { diso("truncated method attribute"); break; }
                if (말(Anarana, "Code")) {
                    if (함수시작[nomerao] != 0) diso("duplicate Code attribute");
                    함수스택[nomerao] = 짧은수(); 함수지역[nomerao] = 짧은수(); int 코드길이 = isa_tsimivaky();
                    if (함수스택[nomerao] > 128 || 함수지역[nomerao] > 128 || 함수지역[nomerao] < 함수인수수[nomerao]
                        || 코드길이 < 1 || 코드길이 > 8192) diso("method memory limits exceeded");
                    함수시작[nomerao] = 읽기위치; 건너(코드길이); 함수끝[nomerao] = 읽기위치;
                    if (짧은수() != 0) diso("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Alefaso + halavana) diso("Code attribute size mismatch");
                } else 건너(halavana);
            }
            if (함수시작[nomerao] == 0) diso("missing Code attribute");
            int 칸 = 함수시작[nomerao];
            while (칸 < 함수끝[nomerao] && !Tsy_fetezana) {
                int halavana = 명령길이(Rakitra[칸]);
                if (halavana == 0 || halavana > 함수끝[nomerao] - 칸) { diso("unsupported or truncated bytecode"); break; }
                경계[칸] = nomerao + 1; 칸 += halavana;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nomerao];
            while (칸 < 함수끝[nomerao] && !Tsy_fetezana) {
                int Sanda = Rakitra[칸];
                if (Sanda >= 153 && Sanda <= 167 || Sanda == 198 || Sanda == 199) {
                    int 목적 = 칸 + (short)(Rakitra[칸 + 1] << 8 | Rakitra[칸 + 2]);
                    if (목적 < 함수시작[nomerao] || 목적 >= 함수끝[nomerao] || 경계[목적] != nomerao + 1) diso("invalid branch target");
                }
                칸 += 명령길이(Sanda);
            }
        }
        if (!Tsy_fetezana) 속성건너();
        if (읽기위치 != Habe) diso("extra class file data");
    }
    static int 할당(int lohavy, int halavana) {
        if (halavana < 0 || halavana > 힙.length - 힙끝 - 2) { diso("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += halavana + 2; 힙[참조] = lohavy; 힙[참조 + 1] = halavana;
        return 참조;
    }
    static boolean 객체(int 참조, int lohavy) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != lohavy) { diso("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Tsy_fetezana) return 0;
        int 끝 = 상가[번호] + 상나[번호], nomerao = 상가[번호], halavana = 0;
        while (nomerao < 끝 && !Tsy_fetezana) {
            int Sanda = Rakitra[nomerao++];
            if (Sanda == 0) diso("invalid modified UTF-8");
            else if (Sanda >= 192 && Sanda <= 223 && nomerao < 끝) {
                int 다음 = Rakitra[nomerao++];
                if ((다음 & 192) != 128) diso("invalid modified UTF-8");
                Sanda = (Sanda & 31) << 6 | 다음 & 63;
                if (Sanda != 0 && Sanda < 128) diso("overlong modified UTF-8");
            } else if (Sanda >= 224 && Sanda <= 239 && nomerao + 1 < 끝) {
                int 가 = Rakitra[nomerao++], 나 = Rakitra[nomerao++];
                if ((가 & 192) != 128 || (나 & 192) != 128) diso("invalid modified UTF-8");
                Sanda = (Sanda & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Sanda < 2048) diso("overlong modified UTF-8");
            } else if (Sanda >= 128) diso("invalid modified UTF-8");
            힙[참조 + 2 + halavana++] = Sanda;
        }
        힙[참조 + 1] = halavana; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Sanda) {
        int 참조 = 할당(1, Sanda.length()); if (Tsy_fetezana) return 0;
        for (int nomerao = 0; nomerao < Sanda.length(); nomerao++) 힙[참조 + 2 + nomerao] = Sanda.charAt(nomerao);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Manoratra("null"); return; }
        if (!객체(참조, 1)) return;
        for (int nomerao = 0; nomerao < 힙[참조 + 1]; nomerao++) 사용자.문자쓰기(힙[참조 + 2 + nomerao]);
    }
    static int 수문자(int Sanda) {
        int 참조 = 할당(1, 11); if (Tsy_fetezana) return 0;
        int halavana = 0;
        if (Sanda < 0) 힙[참조 + 2 + halavana++] = '-'; else Sanda = -Sanda;
        int 자리 = 1000000000; boolean Alefaso = false;
        while (자리 != 0) {
            int nomerao = -(Sanda / 자리);
            if (nomerao != 0 || Alefaso || 자리 == 1) { 힙[참조 + 2 + halavana++] = '0' + nomerao; Alefaso = true; }
            Sanda %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = halavana; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int halavana = 힙[참조 + 1], nomerao = 0, Sanda = 0; boolean 음수 = false;
        if (halavana > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; nomerao++; }
        if (nomerao == halavana) diso("NumberFormatException");
        for (; nomerao < halavana && !Tsy_fetezana; nomerao++) {
            int 숫자 = 힙[참조 + 2 + nomerao] - '0';
            if (숫자 < 0 || 숫자 > 9 || Sanda < -214748364 || Sanda == -214748364 && 숫자 > (음수 ? 8 : 7)) diso("NumberFormatException");
            Sanda = Sanda * 10 - 숫자;
        }
        return 음수 ? Sanda : -Sanda;
    }
    static void 넣기(int Sanda, int 형) {
        if (Tsy_fetezana) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { diso("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Sanda; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Tsy_fetezana) return 0;
        if (틀 < 0 || 틀스택[틀] < 1) { diso("operand stack underflow"); return 0; }
        int 칸 = 틀 * 128 + --틀스택[틀]; 반환형 = 스택형[칸];
        if (형 != 0 && 반환형 != 형) diso("operand type mismatch");
        return 스택값[칸];
    }
    static void 지역읽기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0 || 지역형[틀 * 128 + 번호] != 형) { diso("invalid or uninitialized local"); return; }
        넣기(지역값[틀 * 128 + 번호], 형);
    }
    static void 지역쓰기(int 번호, int 형) {
        if (번호 >= 함수지역[틀함수[틀]] || 번호 < 0) { diso("local index out of range"); return; }
        int Sanda = 빼기(형); 지역값[틀 * 128 + 번호] = Sanda; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int petraka = 틀위치[틀];
        if (petraka < 함수시작[틀함수[틀]] || petraka >= 함수끝[틀함수[틀]]) { diso("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Rakitra[petraka];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int petraka) {
        int 함수 = 틀함수[틀];
        if (petraka < 함수시작[함수] || petraka >= 함수끝[함수] || 경계[petraka] != 함수 + 1) diso("invalid branch target");
        else 틀위치[틀] = petraka;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { diso("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int nomerao = 0; nomerao < 128; nomerao++) 지역형[다음 * 128 + nomerao] = 0;
        for (int nomerao = 함수인수수[함수] - 1; nomerao >= 0; nomerao--) {
            지역값[다음 * 128 + nomerao] = 빼기(함수인수형[함수 * 16 + nomerao]); 지역형[다음 * 128 + nomerao] = 함수인수형[함수 * 16 + nomerao];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { diso("return type mismatch"); return; }
        int Sanda = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Sanda, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Anarana, int 형식, int Baiko) {
        boolean 출력 = 말(소유, "java/io/FileOutputStream");
        int lohavy = 출력 ? 6 : 5;
        if (Baiko == 183 && 말(Anarana, "<init>")) {
            boolean 이어 = false;
            if (출력 && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { diso("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, lohavy) || Tsy_fetezana) return;
            if (힙[흐름 + 3] != 0) { diso("file stream already initialized"); return; }
            int halavana = 힙[파일이름 + 1];
            if (halavana < 1 || halavana > 63) { diso("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < halavana; 칸++) {
                int Sanda = 힙[파일이름 + 2 + 칸];
                if (Sanda < 1 || Sanda > 127) { diso("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Sanda;
            }
            흐름파일이름[halavana] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, 출력 ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { diso("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Baiko != 182) { diso("invalid file stream invocation"); return; }
        int Asa = -1, Sanda = 0;
        if (말(Anarana, "close") && 말(형식, "()V")) Asa = 0;
        if (!출력 && 말(Anarana, "read") && 말(형식, "()I")) Asa = 1;
        if (출력 && 말(Anarana, "write") && 말(형식, "(I)V")) { Asa = 2; Sanda = 빼기(1); }
        if (Asa < 0) { diso("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, lohavy) || Tsy_fetezana) return;
        if (힙[흐름 + 3] == 0) { diso("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Asa == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) diso("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { diso("IOException: stream closed"); return; }
        if (Asa == 1) {
            int vokatra = 사용자.파일한바이트읽기(서술자);
            if (vokatra < -1) diso("IOException: read failed"); else 넣기(vokatra, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Sanda) != 1) diso("IOException: write failed");
    }
    static void 함수호출(int 번호, int Baiko) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Anarana = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Tsy_fetezana) return;
        if (같은말(소유, 클래스명)) {
            if (Baiko != 184) { diso("only static user methods are supported"); return; }
            for (int nomerao = 0; nomerao < 함수수; nomerao++) if (같은말(Anarana, 함수명[nomerao]) && 같은말(형식, 함수형[nomerao])) {
                if ((함수권한[nomerao] & 8) == 0) diso("method is not static"); else 호출(nomerao);
                return;
            }
            diso("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Anarana, 형식, Baiko); return;
        }
        if (Baiko == 184 && 말(소유, "java/lang/Integer") && 말(Anarana, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Baiko == 182 && 말(소유, "java/io/PrintStream") && (말(Anarana, "println") || 말(Anarana, "print"))) {
            int 형 = 0, Sanda = 0;
            if (말(형식, "(I)V")) { 형 = 1; Sanda = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Sanda = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Sanda = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Sanda = 빼기(2); }
            else if (!말(형식, "()V") || !말(Anarana, "println")) diso("unsupported print descriptor");
            if (빼기(2) != -1) diso("invalid PrintStream receiver");
            if (Tsy_fetezana) return;
            if (형 == 1) 자바도구.수쓰기(Sanda);
            if (형 == 2) 사용자.Manoratra(Sanda == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Sanda & 65535);
            if (형 == 4) 글쓰기(Sanda);
            if (말(Anarana, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Baiko == 182 && 말(소유, "java/lang/String")) {
            if (말(Anarana, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Anarana, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) diso("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Baiko == 183 && 말(Anarana, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Baiko == 182 && 말(Anarana, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Baiko == 182 && 말(Anarana, "append")) {
                int Soratra = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Soratra = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Soratra = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Sanda = 빼기(1); Soratra = 할당(1, 1); if (!Tsy_fetezana) 힙[Soratra + 2] = Sanda & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Soratra = 빼기(2); if (Soratra == 0) Soratra = 호스트문자("null"); }
                else { diso("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(Soratra, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Soratra + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Tsy_fetezana) return;
                for (int nomerao = 0; nomerao < 앞길이; nomerao++) 힙[새글 + 2 + nomerao] = 힙[앞 + 2 + nomerao];
                for (int nomerao = 0; nomerao < 뒤길이; nomerao++) 힙[새글 + 2 + 앞길이 + nomerao] = 힙[Soratra + 2 + nomerao];
                힙[참조 + 2] = 새글; 넣기(참조, 2); return;
            }
        }
        diso("unsupported library method");
    }
    static int 배열칸(int 참조, int 첨자, int 형) {
        if (!객체(참조, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) { diso("ArrayIndexOutOfBoundsException"); return 0; }
        return 참조 + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Tsy_fetezana) {
            if (--남음 == 0) { diso("instruction limit (500000)"); break; }
            int Alefaso = 틀위치[틀], Sanda = 명바();
            if (Tsy_fetezana) break;
            if (Sanda == 0) continue;
            if (Sanda == 1) { 넣기(0, 2); continue; }
            if (Sanda >= 2 && Sanda <= 8) { 넣기(Sanda - 3, 1); continue; }
            if (Sanda == 16) { 넣기((byte)명바(), 1); continue; }
            if (Sanda == 17) { 넣기((short)명짧(), 1); continue; }
            if (Sanda == 18 || Sanda == 19) {
                int nomerao = Sanda == 18 ? 명바() : 명짧();
                if (nomerao <= 0 || nomerao >= 상수수) diso("invalid ldc constant");
                else if (상종류[nomerao] == 3) 넣기(상가[nomerao], 1);
                else if (상종류[nomerao] == 8) 넣기(상문자(상가[nomerao]), 2);
                else diso("unsupported ldc constant");
                continue;
            }
            if (Sanda == 21 || Sanda == 25) { 지역읽기(명바(), Sanda == 21 ? 1 : 2); continue; }
            if (Sanda >= 26 && Sanda <= 29) { 지역읽기(Sanda - 26, 1); continue; }
            if (Sanda >= 42 && Sanda <= 45) { 지역읽기(Sanda - 42, 2); continue; }
            if (Sanda == 54 || Sanda == 58) { 지역쓰기(명바(), Sanda == 54 ? 1 : 2); continue; }
            if (Sanda >= 59 && Sanda <= 62) { 지역쓰기(Sanda - 59, 1); continue; }
            if (Sanda >= 75 && Sanda <= 78) { 지역쓰기(Sanda - 75, 2); continue; }
            if (Sanda == 46 || Sanda == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Sanda == 46 ? 2 : 3);
                if (!Tsy_fetezana) 넣기(힙[칸], Sanda == 46 ? 1 : 2); continue;
            }
            if (Sanda == 79 || Sanda == 83) {
                int 원소 = 빼기(Sanda == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Sanda == 79 ? 2 : 3);
                if (Sanda == 83 && 원소 != 0) 객체(원소, 1);
                if (!Tsy_fetezana) 힙[칸] = 원소; continue;
            }
            if (Sanda == 87) { 빼기(0); continue; }
            if (Sanda == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Sanda == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Sanda == 96 || Sanda == 100 || Sanda == 104 || Sanda == 108 || Sanda == 112 || Sanda == 120
                || Sanda == 122 || Sanda == 124 || Sanda == 126 || Sanda == 128 || Sanda == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), vokatra = 0;
                if ((Sanda == 108 || Sanda == 112) && 나 == 0) { diso("ArithmeticException: / by zero"); continue; }
                if (Sanda == 96) vokatra = 가 + 나;
                if (Sanda == 100) vokatra = 가 - 나;
                if (Sanda == 104) vokatra = 가 * 나;
                if (Sanda == 108) vokatra = 가 / 나;
                if (Sanda == 112) vokatra = 가 % 나;
                if (Sanda == 120) vokatra = 가 << 나;
                if (Sanda == 122) vokatra = 가 >> 나;
                if (Sanda == 124) vokatra = 가 >>> 나;
                if (Sanda == 126) vokatra = 가 & 나;
                if (Sanda == 128) vokatra = 가 | 나;
                if (Sanda == 130) vokatra = 가 ^ 나;
                넣기(vokatra, 1); continue;
            }
            if (Sanda == 116) { 넣기(-빼기(1), 1); continue; }
            if (Sanda == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Sanda >= 145 && Sanda <= 147) {
                int nomerao = 빼기(1); 넣기(Sanda == 145 ? (byte)nomerao : Sanda == 146 ? (char)nomerao : (short)nomerao, 1); continue;
            }
            if (Sanda >= 153 && Sanda <= 167 || Sanda == 198 || Sanda == 199) {
                int 목적 = Alefaso + (short)명짧(); boolean 갈까 = Sanda == 167;
                if (Sanda >= 153 && Sanda <= 158) {
                    int nomerao = 빼기(1); 갈까 = Sanda == 153 ? nomerao == 0 : Sanda == 154 ? nomerao != 0 : Sanda == 155 ? nomerao < 0 : Sanda == 156 ? nomerao >= 0 : Sanda == 157 ? nomerao > 0 : nomerao <= 0;
                } else if (Sanda >= 159 && Sanda <= 166) {
                    int 나 = 빼기(Sanda >= 165 ? 2 : 1), 가 = 빼기(Sanda >= 165 ? 2 : 1);
                    갈까 = Sanda == 159 || Sanda == 165 ? 가 == 나 : Sanda == 160 || Sanda == 166 ? 가 != 나 : Sanda == 161 ? 가 < 나 : Sanda == 162 ? 가 >= 나 : Sanda == 163 ? 가 > 나 : 가 <= 나;
                } else if (Sanda == 198 || Sanda == 199) { int nomerao = 빼기(2); 갈까 = Sanda == 198 ? nomerao == 0 : nomerao != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Sanda == 172 || Sanda == 176 || Sanda == 177) { 반환(Sanda == 172 ? 1 : Sanda == 176 ? 2 : 0); continue; }
            if (Sanda == 178) {
                int nomerao = 명짧(); if (!상검사(nomerao, 9)) continue;
                if (!말(클래스문자(상가[nomerao]), "java/lang/System") || !말(참조이름(상나[nomerao]), "out")
                    || !말(참조형식(상나[nomerao]), "Ljava/io/PrintStream;")) diso("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Sanda == 182 || Sanda == 183 || Sanda == 184) { 함수호출(명짧(), Sanda); continue; }
            if (Sanda == 187) {
                int Anarana = 클래스문자(명짧());
                if (말(Anarana, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Anarana, "java/io/FileInputStream") || 말(Anarana, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Anarana, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Tsy_fetezana) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else diso("unsupported object construction");
                continue;
            }
            if (Sanda == 188 || Sanda == 189) {
                if (Sanda == 188) { if (명바() != 10) diso("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) diso("only String[] anewarray is supported");
                int halavana = 빼기(1); 넣기(할당(Sanda == 188 ? 2 : 3, halavana), 2); continue;
            }
            if (Sanda == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) diso("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Sanda == 192) {
                int Anarana = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Anarana, "java/lang/String")) diso("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            diso("unsupported bytecode");
        }
    }
    public static int Alefaso() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.인수(0), "-version")) {
            사용자.Manoratra("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Manoratra("Usage: java CLASS [ARGS]\n"); return 2; }
        int halavana = 자바도구.Anarana(파일명, 사용자.인수(0));
        if (halavana < 1 || halavana > 57) { 사용자.Manoratra("java: invalid class name\n"); return 2; }
        파일명[halavana] = '.'; 파일명[halavana + 1] = 'c'; 파일명[halavana + 2] = 'l'; 파일명[halavana + 3] = 'a'; 파일명[halavana + 4] = 's'; 파일명[halavana + 5] = 's';
        Habe = 사용자.파일읽기(파일명, Rakitra);
        if (Habe < 0) { 사용자.Manoratra("java: cannot read class: "); 자바도구.수쓰기(Habe); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Tsy_fetezana) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Tsy_fetezana && 힙[문자이름 + 1] != halavana) diso("class name does not match file");
        for (int nomerao = 0; nomerao < halavana && !Tsy_fetezana; nomerao++) if (힙[문자이름 + 2 + nomerao] != 파일명[nomerao]) diso("class name does not match file");
        int 진입 = -1;
        for (int nomerao = 0; nomerao < 함수수; nomerao++) if (말(함수명[nomerao], "main") && 말(함수형[nomerao], "([Ljava/lang/String;)V") && (함수권한[nomerao] & 9) == 9) 진입 = nomerao;
        if (진입 < 0) diso("public static void main(String[] args) required");
        if (Tsy_fetezana) return 1;
        int 인수 = 할당(3, 사용자.인수개수() - 1);
        for (int nomerao = 1; nomerao < 사용자.인수개수() && !Tsy_fetezana; nomerao++) 힙[인수 + 1 + nomerao] = 호스트문자(사용자.인수(nomerao));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = 인수; 지역형[0] = 2;
        실행(); return Tsy_fetezana ? 1 : 0;
    }
}
