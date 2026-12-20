// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Datei/스택/참조/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Datei = new int[16384], Dateinaam = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Gröte, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Fehler;

    static void 실패(String 말) {
        if (!Fehler) { 사용자.Schrieven("JVM error: "); 사용자.Schrieven(말); 사용자.문자쓰기(10); }
        Fehler = true;
    }
    static boolean 범위(int Starte, int Längd) { return Starte >= 0 && Längd >= 0 && Starte <= Gröte - Längd; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Datei[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int Hele_Tall() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int Längd) { if (!범위(읽기위치, Längd)) 실패("invalid attribute size"); else 읽기위치 += Längd; }
    static boolean 상검사(int Nummer, int 종류) {
        if (Nummer <= 0 || Nummer >= 상수수 || 상종류[Nummer] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Starte, int Längd, String 말) {
        if (!범위(Starte, Längd) || Längd != 말.length()) return false;
        for (int Nummer = 0; Nummer < Längd; Nummer++) if (Datei[Starte + Nummer] != 말.charAt(Nummer)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int Nummer = 0; Nummer < 상나[가]; Nummer++) if (Datei[상가[가] + Nummer] != Datei[상가[나] + Nummer]) return false;
        return true;
    }
    static int 클래스문자(int Nummer) { return 상검사(Nummer, 7) && 상검사(상가[Nummer], 1) ? 상가[Nummer] : 0; }
    static int 참조이름(int Nummer) { return 상검사(Nummer, 12) && 상검사(상가[Nummer], 1) ? 상가[Nummer] : 0; }
    static int 참조형식(int Nummer) { return 상검사(Nummer, 12) && 상검사(상나[Nummer], 1) ? 상나[Nummer] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Wert = 바이트();
        if (Wert == 'V' && 빈형) return 0;
        if (Wert == 'I' || Wert == 'B' || Wert == 'C' || Wert == 'S' || Wert == 'Z') return 1;
        if (Wert == '[') { 서술형(끝, false); return 2; }
        if (Wert == 'L') {
            int Starte = 읽기위치;
            while (읽기위치 < 끝 && Datei[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Starte) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int 함수) {
        int 이전 = 읽기위치, Nummer = 함수형[함수];
        if (!상검사(Nummer, 1)) return;
        읽기위치 = 상가[Nummer]; int 끝 = 읽기위치 + 상나[Nummer];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Fehler && 읽기위치 < 끝 && Datei[읽기위치] != ')') {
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
        for (int Nummer = 0; Nummer < 개수 && !Fehler; Nummer++) { 상검사(짧은수(), 1); 건너(Hele_Tall()); }
    }
    static int 명령길이(int Wert) {
        if (Wert == 16 || Wert == 18 || Wert == 21 || Wert == 25 || Wert == 54 || Wert == 58 || Wert == 188) return 2;
        if (Wert == 17 || Wert == 19 || Wert == 132 || Wert >= 153 && Wert <= 167
            || Wert >= 178 && Wert <= 184 || Wert == 187 || Wert == 189 || Wert == 192 || Wert == 198 || Wert == 199) return 3;
        if (Wert >= 0 && Wert <= 8 || Wert >= 26 && Wert <= 29 || Wert >= 42 && Wert <= 46 || Wert == 50
            || Wert >= 59 && Wert <= 62 || Wert >= 75 && Wert <= 79 || Wert == 83 || Wert == 87 || Wert == 89 || Wert == 95
            || Wert == 96 || Wert == 100 || Wert == 104 || Wert == 108 || Wert == 112 || Wert == 116
            || Wert == 120 || Wert == 122 || Wert == 124 || Wert == 126 || Wert == 128 || Wert == 130
            || Wert >= 145 && Wert <= 147 || Wert == 172 || Wert == 176 || Wert == 177 || Wert == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Hele_Tall() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int Nummer = 1; Nummer < 상수수 && !Fehler; Nummer++) {
            int 종류 = 바이트(); 상종류[Nummer] = 종류;
            if (종류 == 1) { 상나[Nummer] = 짧은수(); 상가[Nummer] = 읽기위치; 건너(상나[Nummer]); }
            else if (종류 == 3) 상가[Nummer] = Hele_Tall();
            else if (종류 == 7 || 종류 == 8) 상가[Nummer] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[Nummer] = 짧은수(); 상나[Nummer] = 짧은수(); }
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
        for (int Nummer = 0; Nummer < 함수수 && !Fehler; Nummer++) {
            함수권한[Nummer] = 짧은수(); 함수명[Nummer] = 짧은수(); 함수형[Nummer] = 짧은수();
            상검사(함수명[Nummer], 1); 서술읽기(Nummer);
            if ((함수권한[Nummer] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[Nummer] & 8) == 0 && !말(함수명[Nummer], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[Nummer], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < Nummer; 앞++) if (같은말(함수명[앞], 함수명[Nummer]) && 같은말(함수형[앞], 함수형[Nummer])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int 속성 = 0; 속성 < 개수 && !Fehler; 속성++) {
                int Naam = 짧은수(), Längd = Hele_Tall(), Starte = 읽기위치;
                if (!범위(Starte, Längd)) { 실패("truncated method attribute"); break; }
                if (말(Naam, "Code")) {
                    if (함수시작[Nummer] != 0) 실패("duplicate Code attribute");
                    함수스택[Nummer] = 짧은수(); 함수지역[Nummer] = 짧은수(); int 코드길이 = Hele_Tall();
                    if (함수스택[Nummer] > 128 || 함수지역[Nummer] > 128 || 함수지역[Nummer] < 함수인수수[Nummer]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[Nummer] = 읽기위치; 건너(코드길이); 함수끝[Nummer] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Starte + Längd) 실패("Code attribute size mismatch");
                } else 건너(Längd);
            }
            if (함수시작[Nummer] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[Nummer];
            while (칸 < 함수끝[Nummer] && !Fehler) {
                int Längd = 명령길이(Datei[칸]);
                if (Längd == 0 || Längd > 함수끝[Nummer] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = Nummer + 1; 칸 += Längd;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[Nummer];
            while (칸 < 함수끝[Nummer] && !Fehler) {
                int Wert = Datei[칸];
                if (Wert >= 153 && Wert <= 167 || Wert == 198 || Wert == 199) {
                    int 목적 = 칸 + (short)(Datei[칸 + 1] << 8 | Datei[칸 + 2]);
                    if (목적 < 함수시작[Nummer] || 목적 >= 함수끝[Nummer] || 경계[목적] != Nummer + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Wert);
            }
        }
        if (!Fehler) 속성건너();
        if (읽기위치 != Gröte) 실패("extra class file data");
    }
    static int 할당(int 종류, int Längd) {
        if (Längd < 0 || Längd > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int 참조 = 힙끝; 힙끝 += Längd + 2; 힙[참조] = 종류; 힙[참조 + 1] = Längd;
        return 참조;
    }
    static boolean 객체(int 참조, int 종류) {
        if (참조 < 1 || 참조 >= 힙끝 - 1 || 힙[참조] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int 참조 = 할당(1, 상나[번호]); if (Fehler) return 0;
        int 끝 = 상가[번호] + 상나[번호], Nummer = 상가[번호], Längd = 0;
        while (Nummer < 끝 && !Fehler) {
            int Wert = Datei[Nummer++];
            if (Wert == 0) 실패("invalid modified UTF-8");
            else if (Wert >= 192 && Wert <= 223 && Nummer < 끝) {
                int 다음 = Datei[Nummer++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Wert = (Wert & 31) << 6 | 다음 & 63;
                if (Wert != 0 && Wert < 128) 실패("overlong modified UTF-8");
            } else if (Wert >= 224 && Wert <= 239 && Nummer + 1 < 끝) {
                int 가 = Datei[Nummer++], 나 = Datei[Nummer++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Wert = (Wert & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Wert < 2048) 실패("overlong modified UTF-8");
            } else if (Wert >= 128) 실패("invalid modified UTF-8");
            힙[참조 + 2 + Längd++] = Wert;
        }
        힙[참조 + 1] = Längd; 문자열참조[번호] = 참조; return 참조;
    }
    static int 호스트문자(String Wert) {
        int 참조 = 할당(1, Wert.length()); if (Fehler) return 0;
        for (int Nummer = 0; Nummer < Wert.length(); Nummer++) 힙[참조 + 2 + Nummer] = Wert.charAt(Nummer);
        return 참조;
    }
    static void 글쓰기(int 참조) {
        if (참조 == 0) { 사용자.Schrieven("null"); return; }
        if (!객체(참조, 1)) return;
        for (int Nummer = 0; Nummer < 힙[참조 + 1]; Nummer++) 사용자.문자쓰기(힙[참조 + 2 + Nummer]);
    }
    static int 수문자(int Wert) {
        int 참조 = 할당(1, 11); if (Fehler) return 0;
        int Längd = 0;
        if (Wert < 0) 힙[참조 + 2 + Längd++] = '-'; else Wert = -Wert;
        int 자리 = 1000000000; boolean Starte = false;
        while (자리 != 0) {
            int Nummer = -(Wert / 자리);
            if (Nummer != 0 || Starte || 자리 == 1) { 힙[참조 + 2 + Längd++] = '0' + Nummer; Starte = true; }
            Wert %= 자리; 자리 /= 10;
        }
        힙[참조 + 1] = Längd; return 참조;
    }
    static int 정수해독(int 참조) {
        if (!객체(참조, 1)) return 0;
        int Längd = 힙[참조 + 1], Nummer = 0, Wert = 0; boolean 음수 = false;
        if (Längd > 0 && (힙[참조 + 2] == '-' || 힙[참조 + 2] == '+')) { 음수 = 힙[참조 + 2] == '-'; Nummer++; }
        if (Nummer == Längd) 실패("NumberFormatException");
        for (; Nummer < Längd && !Fehler; Nummer++) {
            int 숫자 = 힙[참조 + 2 + Nummer] - '0';
            if (숫자 < 0 || 숫자 > 9 || Wert < -214748364 || Wert == -214748364 && 숫자 > (음수 ? 8 : 7)) 실패("NumberFormatException");
            Wert = Wert * 10 - 숫자;
        }
        return 음수 ? Wert : -Wert;
    }
    static void 넣기(int Wert, int 형) {
        if (Fehler) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Wert; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Fehler) return 0;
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
        int Wert = 빼기(형); 지역값[틀 * 128 + 번호] = Wert; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int Positschoon = 틀위치[틀];
        if (Positschoon < 함수시작[틀함수[틀]] || Positschoon >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Datei[Positschoon];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void 이동(int Positschoon) {
        int 함수 = 틀함수[틀];
        if (Positschoon < 함수시작[함수] || Positschoon >= 함수끝[함수] || 경계[Positschoon] != 함수 + 1) 실패("invalid branch target");
        else 틀위치[틀] = Positschoon;
    }
    static void 호출(int 함수) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int Nummer = 0; Nummer < 128; Nummer++) 지역형[다음 * 128 + Nummer] = 0;
        for (int Nummer = 함수인수수[함수] - 1; Nummer >= 0; Nummer--) {
            지역값[다음 * 128 + Nummer] = 빼기(함수인수형[함수 * 16 + Nummer]); 지역형[다음 * 128 + Nummer] = 함수인수형[함수 * 16 + Nummer];
        }
        틀 = 다음; 틀함수[틀] = 함수; 틀위치[틀] = 함수시작[함수]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Wert = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Wert, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Naam, int 형식, int Order) {
        boolean Utgaav = 말(소유, "java/io/FileOutputStream");
        int 종류 = Utgaav ? 6 : 5;
        if (Order == 183 && 말(Naam, "<init>")) {
            boolean 이어 = false;
            if (Utgaav && 말(형식, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(형식, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!객체(파일이름, 1) || !객체(흐름, 종류) || Fehler) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int Längd = 힙[파일이름 + 1];
            if (Längd < 1 || Längd > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < Längd; 칸++) {
                int Wert = 힙[파일이름 + 2 + 칸];
                if (Wert < 1 || Wert > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Wert;
            }
            흐름파일이름[Längd] = 0;
            int 서술자 = 사용자.파일서술자열기(흐름파일이름, Utgaav ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Order != 182) { 실패("invalid file stream invocation"); return; }
        int Akschoon = -1, Wert = 0;
        if (말(Naam, "close") && 말(형식, "()V")) Akschoon = 0;
        if (!Utgaav && 말(Naam, "read") && 말(형식, "()I")) Akschoon = 1;
        if (Utgaav && 말(Naam, "write") && 말(형식, "(I)V")) { Akschoon = 2; Wert = 빼기(1); }
        if (Akschoon < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!객체(흐름, 종류) || Fehler) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Akschoon == 0) {
            if (서술자 >= 0 && 사용자.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Akschoon == 1) {
            int 결과 = 사용자.파일한바이트읽기(서술자);
            if (결과 < -1) 실패("IOException: read failed"); else 넣기(결과, 1);
        } else if (사용자.파일한바이트쓰기(서술자, Wert) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Order) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Naam = 참조이름(상나[번호]), 형식 = 참조형식(상나[번호]);
        if (Fehler) return;
        if (같은말(소유, 클래스명)) {
            if (Order != 184) { 실패("only static user methods are supported"); return; }
            for (int Nummer = 0; Nummer < 함수수; Nummer++) if (같은말(Naam, 함수명[Nummer]) && 같은말(형식, 함수형[Nummer])) {
                if ((함수권한[Nummer] & 8) == 0) 실패("method is not static"); else 호출(Nummer);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Naam, 형식, Order); return;
        }
        if (Order == 184 && 말(소유, "java/lang/Integer") && 말(Naam, "parseInt") && 말(형식, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Order == 182 && 말(소유, "java/io/PrintStream") && (말(Naam, "println") || 말(Naam, "print"))) {
            int 형 = 0, Wert = 0;
            if (말(형식, "(I)V")) { 형 = 1; Wert = 빼기(1); }
            else if (말(형식, "(Z)V")) { 형 = 2; Wert = 빼기(1); }
            else if (말(형식, "(C)V")) { 형 = 3; Wert = 빼기(1); }
            else if (말(형식, "(Ljava/lang/String;)V")) { 형 = 4; Wert = 빼기(2); }
            else if (!말(형식, "()V") || !말(Naam, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Fehler) return;
            if (형 == 1) 자바도구.수쓰기(Wert);
            if (형 == 2) 사용자.Schrieven(Wert == 0 ? "false" : "true");
            if (형 == 3) 사용자.문자쓰기(Wert & 65535);
            if (형 == 4) 글쓰기(Wert);
            if (말(Naam, "println")) 사용자.문자쓰기(10);
            return;
        }
        if (Order == 182 && 말(소유, "java/lang/String")) {
            if (말(Naam, "length") && 말(형식, "()I")) {
                int 참조 = 빼기(2); if (객체(참조, 1)) 넣기(힙[참조 + 1], 1); return;
            }
            if (말(Naam, "charAt") && 말(형식, "(I)C")) {
                int 첨자 = 빼기(1), 참조 = 빼기(2);
                if (객체(참조, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[참조 + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[참조 + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Order == 183 && 말(Naam, "<init>") && 말(형식, "()V")) { 객체(빼기(2), 4); return; }
            if (Order == 182 && 말(Naam, "toString") && 말(형식, "()Ljava/lang/String;")) {
                int 참조 = 빼기(2); if (객체(참조, 4)) 넣기(힙[참조 + 2] == 0 ? 호스트문자("") : 힙[참조 + 2], 2); return;
            }
            if (Order == 182 && 말(Naam, "append")) {
                int Text = 0;
                if (말(형식, "(I)Ljava/lang/StringBuilder;")) Text = 수문자(빼기(1));
                else if (말(형식, "(Z)Ljava/lang/StringBuilder;")) Text = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(형식, "(C)Ljava/lang/StringBuilder;")) {
                    int Wert = 빼기(1); Text = 할당(1, 1); if (!Fehler) 힙[Text + 2] = Wert & 65535;
                }
                else if (말(형식, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Text = 빼기(2); if (Text == 0) Text = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int 참조 = 빼기(2); if (!객체(참조, 4) || !객체(Text, 1)) return;
                int 앞 = 힙[참조 + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Text + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Fehler) return;
                for (int Nummer = 0; Nummer < 앞길이; Nummer++) 힙[새글 + 2 + Nummer] = 힙[앞 + 2 + Nummer];
                for (int Nummer = 0; Nummer < 뒤길이; Nummer++) 힙[새글 + 2 + 앞길이 + Nummer] = 힙[Text + 2 + Nummer];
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
        while (틀 >= 0 && !Fehler) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Starte = 틀위치[틀], Wert = 명바();
            if (Fehler) break;
            if (Wert == 0) continue;
            if (Wert == 1) { 넣기(0, 2); continue; }
            if (Wert >= 2 && Wert <= 8) { 넣기(Wert - 3, 1); continue; }
            if (Wert == 16) { 넣기((byte)명바(), 1); continue; }
            if (Wert == 17) { 넣기((short)명짧(), 1); continue; }
            if (Wert == 18 || Wert == 19) {
                int Nummer = Wert == 18 ? 명바() : 명짧();
                if (Nummer <= 0 || Nummer >= 상수수) 실패("invalid ldc constant");
                else if (상종류[Nummer] == 3) 넣기(상가[Nummer], 1);
                else if (상종류[Nummer] == 8) 넣기(상문자(상가[Nummer]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Wert == 21 || Wert == 25) { 지역읽기(명바(), Wert == 21 ? 1 : 2); continue; }
            if (Wert >= 26 && Wert <= 29) { 지역읽기(Wert - 26, 1); continue; }
            if (Wert >= 42 && Wert <= 45) { 지역읽기(Wert - 42, 2); continue; }
            if (Wert == 54 || Wert == 58) { 지역쓰기(명바(), Wert == 54 ? 1 : 2); continue; }
            if (Wert >= 59 && Wert <= 62) { 지역쓰기(Wert - 59, 1); continue; }
            if (Wert >= 75 && Wert <= 78) { 지역쓰기(Wert - 75, 2); continue; }
            if (Wert == 46 || Wert == 50) {
                int 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Wert == 46 ? 2 : 3);
                if (!Fehler) 넣기(힙[칸], Wert == 46 ? 1 : 2); continue;
            }
            if (Wert == 79 || Wert == 83) {
                int 원소 = 빼기(Wert == 79 ? 1 : 2), 첨자 = 빼기(1), 참조 = 빼기(2), 칸 = 배열칸(참조, 첨자, Wert == 79 ? 2 : 3);
                if (Wert == 83 && 원소 != 0) 객체(원소, 1);
                if (!Fehler) 힙[칸] = 원소; continue;
            }
            if (Wert == 87) { 빼기(0); continue; }
            if (Wert == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Wert == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Wert == 96 || Wert == 100 || Wert == 104 || Wert == 108 || Wert == 112 || Wert == 120
                || Wert == 122 || Wert == 124 || Wert == 126 || Wert == 128 || Wert == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), 결과 = 0;
                if ((Wert == 108 || Wert == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Wert == 96) 결과 = 가 + 나;
                if (Wert == 100) 결과 = 가 - 나;
                if (Wert == 104) 결과 = 가 * 나;
                if (Wert == 108) 결과 = 가 / 나;
                if (Wert == 112) 결과 = 가 % 나;
                if (Wert == 120) 결과 = 가 << 나;
                if (Wert == 122) 결과 = 가 >> 나;
                if (Wert == 124) 결과 = 가 >>> 나;
                if (Wert == 126) 결과 = 가 & 나;
                if (Wert == 128) 결과 = 가 | 나;
                if (Wert == 130) 결과 = 가 ^ 나;
                넣기(결과, 1); continue;
            }
            if (Wert == 116) { 넣기(-빼기(1), 1); continue; }
            if (Wert == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Wert >= 145 && Wert <= 147) {
                int Nummer = 빼기(1); 넣기(Wert == 145 ? (byte)Nummer : Wert == 146 ? (char)Nummer : (short)Nummer, 1); continue;
            }
            if (Wert >= 153 && Wert <= 167 || Wert == 198 || Wert == 199) {
                int 목적 = Starte + (short)명짧(); boolean 갈까 = Wert == 167;
                if (Wert >= 153 && Wert <= 158) {
                    int Nummer = 빼기(1); 갈까 = Wert == 153 ? Nummer == 0 : Wert == 154 ? Nummer != 0 : Wert == 155 ? Nummer < 0 : Wert == 156 ? Nummer >= 0 : Wert == 157 ? Nummer > 0 : Nummer <= 0;
                } else if (Wert >= 159 && Wert <= 166) {
                    int 나 = 빼기(Wert >= 165 ? 2 : 1), 가 = 빼기(Wert >= 165 ? 2 : 1);
                    갈까 = Wert == 159 || Wert == 165 ? 가 == 나 : Wert == 160 || Wert == 166 ? 가 != 나 : Wert == 161 ? 가 < 나 : Wert == 162 ? 가 >= 나 : Wert == 163 ? 가 > 나 : 가 <= 나;
                } else if (Wert == 198 || Wert == 199) { int Nummer = 빼기(2); 갈까 = Wert == 198 ? Nummer == 0 : Nummer != 0; }
                if (갈까) 이동(목적); continue;
            }
            if (Wert == 172 || Wert == 176 || Wert == 177) { 반환(Wert == 172 ? 1 : Wert == 176 ? 2 : 0); continue; }
            if (Wert == 178) {
                int Nummer = 명짧(); if (!상검사(Nummer, 9)) continue;
                if (!말(클래스문자(상가[Nummer]), "java/lang/System") || !말(참조이름(상나[Nummer]), "out")
                    || !말(참조형식(상나[Nummer]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Wert == 182 || Wert == 183 || Wert == 184) { 함수호출(명짧(), Wert); continue; }
            if (Wert == 187) {
                int Naam = 클래스문자(명짧());
                if (말(Naam, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Naam, "java/io/FileInputStream") || 말(Naam, "java/io/FileOutputStream")) {
                    int 참조 = 할당(말(Naam, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Fehler) { 힙[참조 + 2] = -1; 넣기(참조, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Wert == 188 || Wert == 189) {
                if (Wert == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int Längd = 빼기(1); 넣기(할당(Wert == 188 ? 2 : 3, Längd), 2); continue;
            }
            if (Wert == 190) {
                int 참조 = 빼기(2);
                if (참조 < 1 || 참조 >= 힙끝 - 1 || (힙[참조] != 2 && 힙[참조] != 3)) 실패("null or invalid array");
                else 넣기(힙[참조 + 1], 1); continue;
            }
            if (Wert == 192) {
                int Naam = 클래스문자(명짧()), 참조 = 빼기(2);
                if (!말(Naam, "java/lang/String")) 실패("unsupported checkcast");
                else if (참조 != 0) 객체(참조, 1);
                넣기(참조, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Starte() {
        if (사용자.인수개수() == 1 && 자바도구.같음(사용자.Argumenten(0), "-version")) {
            사용자.Schrieven("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (사용자.인수개수() < 1) { 사용자.Schrieven("Usage: java CLASS [ARGS]\n"); return 2; }
        int Längd = 자바도구.Naam(Dateinaam, 사용자.Argumenten(0));
        if (Längd < 1 || Längd > 57) { 사용자.Schrieven("java: invalid class name\n"); return 2; }
        Dateinaam[Längd] = '.'; Dateinaam[Längd + 1] = 'c'; Dateinaam[Längd + 2] = 'l'; Dateinaam[Längd + 3] = 'a'; Dateinaam[Längd + 4] = 's'; Dateinaam[Längd + 5] = 's';
        Gröte = 사용자.파일읽기(Dateinaam, Datei);
        if (Gröte < 0) { 사용자.Schrieven("java: cannot read class: "); 자바도구.수쓰기(Gröte); 사용자.문자쓰기(10); return 1; }
        클래스읽기(); if (Fehler) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Fehler && 힙[문자이름 + 1] != Längd) 실패("class name does not match file");
        for (int Nummer = 0; Nummer < Längd && !Fehler; Nummer++) if (힙[문자이름 + 2 + Nummer] != Dateinaam[Nummer]) 실패("class name does not match file");
        int 진입 = -1;
        for (int Nummer = 0; Nummer < 함수수; Nummer++) if (말(함수명[Nummer], "main") && 말(함수형[Nummer], "([Ljava/lang/String;)V") && (함수권한[Nummer] & 9) == 9) 진입 = Nummer;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Fehler) return 1;
        int Argumenten = 할당(3, 사용자.인수개수() - 1);
        for (int Nummer = 1; Nummer < 사용자.인수개수() && !Fehler; Nummer++) 힙[Argumenten + 1 + Nummer] = 호스트문자(사용자.Argumenten(Nummer));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Argumenten; 지역형[0] = 2;
        실행(); return Fehler ? 1 : 0;
    }
}
