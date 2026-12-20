// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Bestân/스택/Ferwizing/분기 경계를 실행 중 검사한다. */
public final class 자바가상기계 {
    static int[] Bestân = new int[16384], Bestânsnamme = new int[64];
    static int[] 상종류 = new int[512], 상가 = new int[512], 상나 = new int[512], 문자열참조 = new int[512];
    static int[] 함수명 = new int[32], 함수형 = new int[32], 함수권한 = new int[32];
    static int[] 함수시작 = new int[32], 함수끝 = new int[32], 함수스택 = new int[32], 함수지역 = new int[32];
    static int[] 함수인수수 = new int[32], 함수인수형 = new int[512], 함수반환 = new int[32];
    static int[] 경계 = new int[16384];
    static int[] 지역값 = new int[4096], 지역형 = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] 틀함수 = new int[32], 틀위치 = new int[32], 틀스택 = new int[32];
    static int[] 힙 = new int[8192];
    static int Grutte, 읽기위치, 상수수, 함수수, 클래스명, 틀 = -1, 힙끝 = 1, 반환형;
    static boolean Flater;

    static void 실패(String 말) {
        if (!Flater) { Brûker.Skriuwe("JVM error: "); Brûker.Skriuwe(말); Brûker.문자쓰기(10); }
        Flater = true;
    }
    static boolean 범위(int Start, int lingtemaat) { return Start >= 0 && lingtemaat >= 0 && Start <= Grutte - lingtemaat; }
    static int 바이트() {
        if (!범위(읽기위치, 1)) { 실패("truncated class file"); return 0; }
        return Bestân[읽기위치++];
    }
    static int 짧은수() { return 바이트() << 8 | 바이트(); }
    static int Hiel_getal() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int lingtemaat) { if (!범위(읽기위치, lingtemaat)) 실패("invalid attribute size"); else 읽기위치 += lingtemaat; }
    static boolean 상검사(int nûmer, int 종류) {
        if (nûmer <= 0 || nûmer >= 상수수 || 상종류[nûmer] != 종류) { 실패("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Start, int lingtemaat, String 말) {
        if (!범위(Start, lingtemaat) || lingtemaat != 말.length()) return false;
        for (int nûmer = 0; nûmer < lingtemaat; nûmer++) if (Bestân[Start + nûmer] != 말.charAt(nûmer)) return false;
        return true;
    }
    static boolean 말(int 상수, String 말) { return 상검사(상수, 1) && 구간(상가[상수], 상나[상수], 말); }
    static boolean 같은말(int 가, int 나) {
        if (!상검사(가, 1) || !상검사(나, 1) || 상나[가] != 상나[나]) return false;
        for (int nûmer = 0; nûmer < 상나[가]; nûmer++) if (Bestân[상가[가] + nûmer] != Bestân[상가[나] + nûmer]) return false;
        return true;
    }
    static int 클래스문자(int nûmer) { return 상검사(nûmer, 7) && 상검사(상가[nûmer], 1) ? 상가[nûmer] : 0; }
    static int 참조이름(int nûmer) { return 상검사(nûmer, 12) && 상검사(상가[nûmer], 1) ? 상가[nûmer] : 0; }
    static int 참조형식(int nûmer) { return 상검사(nûmer, 12) && 상검사(상나[nûmer], 1) ? 상나[nûmer] : 0; }
    static int 서술형(int 끝, boolean 빈형) {
        if (읽기위치 >= 끝) { 실패("invalid descriptor"); return 0; }
        int Wearde = 바이트();
        if (Wearde == 'V' && 빈형) return 0;
        if (Wearde == 'I' || Wearde == 'B' || Wearde == 'C' || Wearde == 'S' || Wearde == 'Z') return 1;
        if (Wearde == '[') { 서술형(끝, false); return 2; }
        if (Wearde == 'L') {
            int Start = 읽기위치;
            while (읽기위치 < 끝 && Bestân[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Start) 실패("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        실패("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int Funksje) {
        int 이전 = 읽기위치, nûmer = 함수형[Funksje];
        if (!상검사(nûmer, 1)) return;
        읽기위치 = 상가[nûmer]; int 끝 = 읽기위치 + 상나[nûmer];
        if (바이트() != '(') 실패("invalid method descriptor");
        int 개수 = 0;
        while (!Flater && 읽기위치 < 끝 && Bestân[읽기위치] != ')') {
            if (개수 == 16) { 실패("too many method arguments"); break; }
            함수인수형[Funksje * 16 + 개수++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || 바이트() != ')') 실패("invalid method descriptor");
        함수반환[Funksje] = 서술형(끝, true); 함수인수수[Funksje] = 개수;
        if (읽기위치 != 끝) 실패("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int 개수 = 짧은수();
        for (int nûmer = 0; nûmer < 개수 && !Flater; nûmer++) { 상검사(짧은수(), 1); 건너(Hiel_getal()); }
    }
    static int 명령길이(int Wearde) {
        if (Wearde == 16 || Wearde == 18 || Wearde == 21 || Wearde == 25 || Wearde == 54 || Wearde == 58 || Wearde == 188) return 2;
        if (Wearde == 17 || Wearde == 19 || Wearde == 132 || Wearde >= 153 && Wearde <= 167
            || Wearde >= 178 && Wearde <= 184 || Wearde == 187 || Wearde == 189 || Wearde == 192 || Wearde == 198 || Wearde == 199) return 3;
        if (Wearde >= 0 && Wearde <= 8 || Wearde >= 26 && Wearde <= 29 || Wearde >= 42 && Wearde <= 46 || Wearde == 50
            || Wearde >= 59 && Wearde <= 62 || Wearde >= 75 && Wearde <= 79 || Wearde == 83 || Wearde == 87 || Wearde == 89 || Wearde == 95
            || Wearde == 96 || Wearde == 100 || Wearde == 104 || Wearde == 108 || Wearde == 112 || Wearde == 116
            || Wearde == 120 || Wearde == 122 || Wearde == 124 || Wearde == 126 || Wearde == 128 || Wearde == 130
            || Wearde >= 145 && Wearde <= 147 || Wearde == 172 || Wearde == 176 || Wearde == 177 || Wearde == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (Hiel_getal() != 0xcafebabe) 실패("not a class file");
        int 부판 = 짧은수(), 판 = 짧은수();
        if (판 < 45 || 판 > 52 || 부판 != 0) 실패("supported class versions: 45..52, minor 0");
        상수수 = 짧은수();
        if (상수수 < 1 || 상수수 > 512) { 실패("constant pool limit (511)"); return; }
        for (int nûmer = 1; nûmer < 상수수 && !Flater; nûmer++) {
            int 종류 = 바이트(); 상종류[nûmer] = 종류;
            if (종류 == 1) { 상나[nûmer] = 짧은수(); 상가[nûmer] = 읽기위치; 건너(상나[nûmer]); }
            else if (종류 == 3) 상가[nûmer] = Hiel_getal();
            else if (종류 == 7 || 종류 == 8) 상가[nûmer] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[nûmer] = 짧은수(); 상나[nûmer] = 짧은수(); }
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
        for (int nûmer = 0; nûmer < 함수수 && !Flater; nûmer++) {
            함수권한[nûmer] = 짧은수(); 함수명[nûmer] = 짧은수(); 함수형[nûmer] = 짧은수();
            상검사(함수명[nûmer], 1); 서술읽기(nûmer);
            if ((함수권한[nûmer] & (0x100 | 0x400 | 0x20)) != 0) 실패("native, abstract and synchronized methods unsupported");
            if ((함수권한[nûmer] & 8) == 0 && !말(함수명[nûmer], "<init>")) 실패("instance methods unsupported");
            if (말(함수명[nûmer], "<clinit>")) 실패("class initializers unsupported");
            for (int 앞 = 0; 앞 < nûmer; 앞++) if (같은말(함수명[앞], 함수명[nûmer]) && 같은말(함수형[앞], 함수형[nûmer])) 실패("duplicate method");
            int 개수 = 짧은수();
            for (int Attribút = 0; Attribút < 개수 && !Flater; Attribút++) {
                int Namme = 짧은수(), lingtemaat = Hiel_getal(), Start = 읽기위치;
                if (!범위(Start, lingtemaat)) { 실패("truncated method attribute"); break; }
                if (말(Namme, "Code")) {
                    if (함수시작[nûmer] != 0) 실패("duplicate Code attribute");
                    함수스택[nûmer] = 짧은수(); 함수지역[nûmer] = 짧은수(); int 코드길이 = Hiel_getal();
                    if (함수스택[nûmer] > 128 || 함수지역[nûmer] > 128 || 함수지역[nûmer] < 함수인수수[nûmer]
                        || 코드길이 < 1 || 코드길이 > 8192) 실패("method memory limits exceeded");
                    함수시작[nûmer] = 읽기위치; 건너(코드길이); 함수끝[nûmer] = 읽기위치;
                    if (짧은수() != 0) 실패("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Start + lingtemaat) 실패("Code attribute size mismatch");
                } else 건너(lingtemaat);
            }
            if (함수시작[nûmer] == 0) 실패("missing Code attribute");
            int 칸 = 함수시작[nûmer];
            while (칸 < 함수끝[nûmer] && !Flater) {
                int lingtemaat = 명령길이(Bestân[칸]);
                if (lingtemaat == 0 || lingtemaat > 함수끝[nûmer] - 칸) { 실패("unsupported or truncated bytecode"); break; }
                경계[칸] = nûmer + 1; 칸 += lingtemaat;
            }
            // 실행하지 않는 경로에도 잘못된 분기 목적지를 허용하지 않는다.
            칸 = 함수시작[nûmer];
            while (칸 < 함수끝[nûmer] && !Flater) {
                int Wearde = Bestân[칸];
                if (Wearde >= 153 && Wearde <= 167 || Wearde == 198 || Wearde == 199) {
                    int 목적 = 칸 + (short)(Bestân[칸 + 1] << 8 | Bestân[칸 + 2]);
                    if (목적 < 함수시작[nûmer] || 목적 >= 함수끝[nûmer] || 경계[목적] != nûmer + 1) 실패("invalid branch target");
                }
                칸 += 명령길이(Wearde);
            }
        }
        if (!Flater) 속성건너();
        if (읽기위치 != Grutte) 실패("extra class file data");
    }
    static int 할당(int 종류, int lingtemaat) {
        if (lingtemaat < 0 || lingtemaat > 힙.length - 힙끝 - 2) { 실패("object heap exhausted or negative array size"); return 0; }
        int Ferwizing = 힙끝; 힙끝 += lingtemaat + 2; 힙[Ferwizing] = 종류; 힙[Ferwizing + 1] = lingtemaat;
        return Ferwizing;
    }
    static boolean Objekt(int Ferwizing, int 종류) {
        if (Ferwizing < 1 || Ferwizing >= 힙끝 - 1 || 힙[Ferwizing] != 종류) { 실패("null or invalid object reference"); return false; }
        return true;
    }
    static int 상문자(int 번호) {
        if (!상검사(번호, 1)) return 0;
        if (문자열참조[번호] != 0) return 문자열참조[번호];
        int Ferwizing = 할당(1, 상나[번호]); if (Flater) return 0;
        int 끝 = 상가[번호] + 상나[번호], nûmer = 상가[번호], lingtemaat = 0;
        while (nûmer < 끝 && !Flater) {
            int Wearde = Bestân[nûmer++];
            if (Wearde == 0) 실패("invalid modified UTF-8");
            else if (Wearde >= 192 && Wearde <= 223 && nûmer < 끝) {
                int 다음 = Bestân[nûmer++];
                if ((다음 & 192) != 128) 실패("invalid modified UTF-8");
                Wearde = (Wearde & 31) << 6 | 다음 & 63;
                if (Wearde != 0 && Wearde < 128) 실패("overlong modified UTF-8");
            } else if (Wearde >= 224 && Wearde <= 239 && nûmer + 1 < 끝) {
                int 가 = Bestân[nûmer++], 나 = Bestân[nûmer++];
                if ((가 & 192) != 128 || (나 & 192) != 128) 실패("invalid modified UTF-8");
                Wearde = (Wearde & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (Wearde < 2048) 실패("overlong modified UTF-8");
            } else if (Wearde >= 128) 실패("invalid modified UTF-8");
            힙[Ferwizing + 2 + lingtemaat++] = Wearde;
        }
        힙[Ferwizing + 1] = lingtemaat; 문자열참조[번호] = Ferwizing; return Ferwizing;
    }
    static int 호스트문자(String Wearde) {
        int Ferwizing = 할당(1, Wearde.length()); if (Flater) return 0;
        for (int nûmer = 0; nûmer < Wearde.length(); nûmer++) 힙[Ferwizing + 2 + nûmer] = Wearde.charAt(nûmer);
        return Ferwizing;
    }
    static void 글쓰기(int Ferwizing) {
        if (Ferwizing == 0) { Brûker.Skriuwe("null"); return; }
        if (!Objekt(Ferwizing, 1)) return;
        for (int nûmer = 0; nûmer < 힙[Ferwizing + 1]; nûmer++) Brûker.문자쓰기(힙[Ferwizing + 2 + nûmer]);
    }
    static int 수문자(int Wearde) {
        int Ferwizing = 할당(1, 11); if (Flater) return 0;
        int lingtemaat = 0;
        if (Wearde < 0) 힙[Ferwizing + 2 + lingtemaat++] = '-'; else Wearde = -Wearde;
        int 자리 = 1000000000; boolean Start = false;
        while (자리 != 0) {
            int nûmer = -(Wearde / 자리);
            if (nûmer != 0 || Start || 자리 == 1) { 힙[Ferwizing + 2 + lingtemaat++] = '0' + nûmer; Start = true; }
            Wearde %= 자리; 자리 /= 10;
        }
        힙[Ferwizing + 1] = lingtemaat; return Ferwizing;
    }
    static int 정수해독(int Ferwizing) {
        if (!Objekt(Ferwizing, 1)) return 0;
        int lingtemaat = 힙[Ferwizing + 1], nûmer = 0, Wearde = 0; boolean Negatyf = false;
        if (lingtemaat > 0 && (힙[Ferwizing + 2] == '-' || 힙[Ferwizing + 2] == '+')) { Negatyf = 힙[Ferwizing + 2] == '-'; nûmer++; }
        if (nûmer == lingtemaat) 실패("NumberFormatException");
        for (; nûmer < lingtemaat && !Flater; nûmer++) {
            int 숫자 = 힙[Ferwizing + 2 + nûmer] - '0';
            if (숫자 < 0 || 숫자 > 9 || Wearde < -214748364 || Wearde == -214748364 && 숫자 > (Negatyf ? 8 : 7)) 실패("NumberFormatException");
            Wearde = Wearde * 10 - 숫자;
        }
        return Negatyf ? Wearde : -Wearde;
    }
    static void 넣기(int Wearde, int 형) {
        if (Flater) return;
        if (틀 < 0 || 틀스택[틀] >= 함수스택[틀함수[틀]]) { 실패("operand stack overflow"); return; }
        int 칸 = 틀 * 128 + 틀스택[틀]++; 스택값[칸] = Wearde; 스택형[칸] = 형;
    }
    static int 빼기(int 형) {
        if (Flater) return 0;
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
        int Wearde = 빼기(형); 지역값[틀 * 128 + 번호] = Wearde; 지역형[틀 * 128 + 번호] = 형;
    }
    static int 명바() {
        int plak = 틀위치[틀];
        if (plak < 함수시작[틀함수[틀]] || plak >= 함수끝[틀함수[틀]]) { 실패("instruction pointer out of range"); return 0; }
        틀위치[틀]++; return Bestân[plak];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void Ferpleatse(int plak) {
        int Funksje = 틀함수[틀];
        if (plak < 함수시작[Funksje] || plak >= 함수끝[Funksje] || 경계[plak] != Funksje + 1) 실패("invalid branch target");
        else 틀위치[틀] = plak;
    }
    static void 호출(int Funksje) {
        if (틀 == 31) { 실패("call stack limit (32)"); return; }
        int 다음 = 틀 + 1;
        for (int nûmer = 0; nûmer < 128; nûmer++) 지역형[다음 * 128 + nûmer] = 0;
        for (int nûmer = 함수인수수[Funksje] - 1; nûmer >= 0; nûmer--) {
            지역값[다음 * 128 + nûmer] = 빼기(함수인수형[Funksje * 16 + nûmer]); 지역형[다음 * 128 + nûmer] = 함수인수형[Funksje * 16 + nûmer];
        }
        틀 = 다음; 틀함수[틀] = Funksje; 틀위치[틀] = 함수시작[Funksje]; 틀스택[틀] = 0;
    }
    static void 반환(int 형) {
        if (형 != 함수반환[틀함수[틀]]) { 실패("return type mismatch"); return; }
        int Wearde = 형 == 0 ? 0 : 빼기(형);
        틀--; if (틀 >= 0 && 형 != 0) 넣기(Wearde, 형);
    }
    static int[] 흐름파일이름 = new int[64];
    static void 파일흐름호출(int 소유, int Namme, int Opmaak, int Kommando) {
        boolean Utkomst = 말(소유, "java/io/FileOutputStream");
        int 종류 = Utkomst ? 6 : 5;
        if (Kommando == 183 && 말(Namme, "<init>")) {
            boolean 이어 = false;
            if (Utkomst && 말(Opmaak, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!말(Opmaak, "(Ljava/lang/String;)V")) { 실패("unsupported file stream constructor"); return; }
            int 파일이름 = 빼기(2), 흐름 = 빼기(2);
            if (!Objekt(파일이름, 1) || !Objekt(흐름, 종류) || Flater) return;
            if (힙[흐름 + 3] != 0) { 실패("file stream already initialized"); return; }
            int lingtemaat = 힙[파일이름 + 1];
            if (lingtemaat < 1 || lingtemaat > 63) { 실패("invalid file name length"); return; }
            for (int 칸 = 0; 칸 < lingtemaat; 칸++) {
                int Wearde = 힙[파일이름 + 2 + 칸];
                if (Wearde < 1 || Wearde > 127) { 실패("file stream paths currently require ASCII"); return; }
                흐름파일이름[칸] = Wearde;
            }
            흐름파일이름[lingtemaat] = 0;
            int 서술자 = Brûker.파일서술자열기(흐름파일이름, Utkomst ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { 실패("FileNotFoundException: file open failed"); return; }
            힙[흐름 + 2] = 서술자; 힙[흐름 + 3] = 1;
            return;
        }
        if (Kommando != 182) { 실패("invalid file stream invocation"); return; }
        int Aksje = -1, Wearde = 0;
        if (말(Namme, "close") && 말(Opmaak, "()V")) Aksje = 0;
        if (!Utkomst && 말(Namme, "read") && 말(Opmaak, "()I")) Aksje = 1;
        if (Utkomst && 말(Namme, "write") && 말(Opmaak, "(I)V")) { Aksje = 2; Wearde = 빼기(1); }
        if (Aksje < 0) { 실패("unsupported file stream method"); return; }
        int 흐름 = 빼기(2);
        if (!Objekt(흐름, 종류) || Flater) return;
        if (힙[흐름 + 3] == 0) { 실패("uninitialized file stream"); return; }
        int 서술자 = 힙[흐름 + 2];
        if (Aksje == 0) {
            if (서술자 >= 0 && Brûker.파일서술자닫기(서술자) < 0) 실패("IOException: close failed");
            힙[흐름 + 2] = -1; return;
        }
        if (서술자 < 0) { 실패("IOException: stream closed"); return; }
        if (Aksje == 1) {
            int ôfrin = Brûker.파일한바이트읽기(서술자);
            if (ôfrin < -1) 실패("IOException: read failed"); else 넣기(ôfrin, 1);
        } else if (Brûker.파일한바이트쓰기(서술자, Wearde) != 1) 실패("IOException: write failed");
    }
    static void 함수호출(int 번호, int Kommando) {
        if (!상검사(번호, 10)) return;
        int 소유 = 클래스문자(상가[번호]), Namme = 참조이름(상나[번호]), Opmaak = 참조형식(상나[번호]);
        if (Flater) return;
        if (같은말(소유, 클래스명)) {
            if (Kommando != 184) { 실패("only static user methods are supported"); return; }
            for (int nûmer = 0; nûmer < 함수수; nûmer++) if (같은말(Namme, 함수명[nûmer]) && 같은말(Opmaak, 함수형[nûmer])) {
                if ((함수권한[nûmer] & 8) == 0) 실패("method is not static"); else 호출(nûmer);
                return;
            }
            실패("NoSuchMethodError"); return;
        }
        if (말(소유, "java/io/FileInputStream") || 말(소유, "java/io/FileOutputStream")) {
            파일흐름호출(소유, Namme, Opmaak, Kommando); return;
        }
        if (Kommando == 184 && 말(소유, "java/lang/Integer") && 말(Namme, "parseInt") && 말(Opmaak, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Kommando == 182 && 말(소유, "java/io/PrintStream") && (말(Namme, "println") || 말(Namme, "print"))) {
            int 형 = 0, Wearde = 0;
            if (말(Opmaak, "(I)V")) { 형 = 1; Wearde = 빼기(1); }
            else if (말(Opmaak, "(Z)V")) { 형 = 2; Wearde = 빼기(1); }
            else if (말(Opmaak, "(C)V")) { 형 = 3; Wearde = 빼기(1); }
            else if (말(Opmaak, "(Ljava/lang/String;)V")) { 형 = 4; Wearde = 빼기(2); }
            else if (!말(Opmaak, "()V") || !말(Namme, "println")) 실패("unsupported print descriptor");
            if (빼기(2) != -1) 실패("invalid PrintStream receiver");
            if (Flater) return;
            if (형 == 1) 자바도구.수쓰기(Wearde);
            if (형 == 2) Brûker.Skriuwe(Wearde == 0 ? "false" : "true");
            if (형 == 3) Brûker.문자쓰기(Wearde & 65535);
            if (형 == 4) 글쓰기(Wearde);
            if (말(Namme, "println")) Brûker.문자쓰기(10);
            return;
        }
        if (Kommando == 182 && 말(소유, "java/lang/String")) {
            if (말(Namme, "length") && 말(Opmaak, "()I")) {
                int Ferwizing = 빼기(2); if (Objekt(Ferwizing, 1)) 넣기(힙[Ferwizing + 1], 1); return;
            }
            if (말(Namme, "charAt") && 말(Opmaak, "(I)C")) {
                int 첨자 = 빼기(1), Ferwizing = 빼기(2);
                if (Objekt(Ferwizing, 1)) {
                    if (첨자 < 0 || 첨자 >= 힙[Ferwizing + 1]) 실패("StringIndexOutOfBoundsException"); else 넣기(힙[Ferwizing + 2 + 첨자], 1);
                }
                return;
            }
        }
        if (말(소유, "java/lang/StringBuilder")) {
            if (Kommando == 183 && 말(Namme, "<init>") && 말(Opmaak, "()V")) { Objekt(빼기(2), 4); return; }
            if (Kommando == 182 && 말(Namme, "toString") && 말(Opmaak, "()Ljava/lang/String;")) {
                int Ferwizing = 빼기(2); if (Objekt(Ferwizing, 4)) 넣기(힙[Ferwizing + 2] == 0 ? 호스트문자("") : 힙[Ferwizing + 2], 2); return;
            }
            if (Kommando == 182 && 말(Namme, "append")) {
                int Tekst = 0;
                if (말(Opmaak, "(I)Ljava/lang/StringBuilder;")) Tekst = 수문자(빼기(1));
                else if (말(Opmaak, "(Z)Ljava/lang/StringBuilder;")) Tekst = 호스트문자(빼기(1) == 0 ? "false" : "true");
                else if (말(Opmaak, "(C)Ljava/lang/StringBuilder;")) {
                    int Wearde = 빼기(1); Tekst = 할당(1, 1); if (!Flater) 힙[Tekst + 2] = Wearde & 65535;
                }
                else if (말(Opmaak, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Tekst = 빼기(2); if (Tekst == 0) Tekst = 호스트문자("null"); }
                else { 실패("unsupported StringBuilder append"); return; }
                int Ferwizing = 빼기(2); if (!Objekt(Ferwizing, 4) || !Objekt(Tekst, 1)) return;
                int 앞 = 힙[Ferwizing + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], 뒤길이 = 힙[Tekst + 1];
                int 새글 = 할당(1, 앞길이 + 뒤길이); if (Flater) return;
                for (int nûmer = 0; nûmer < 앞길이; nûmer++) 힙[새글 + 2 + nûmer] = 힙[앞 + 2 + nûmer];
                for (int nûmer = 0; nûmer < 뒤길이; nûmer++) 힙[새글 + 2 + 앞길이 + nûmer] = 힙[Tekst + 2 + nûmer];
                힙[Ferwizing + 2] = 새글; 넣기(Ferwizing, 2); return;
            }
        }
        실패("unsupported library method");
    }
    static int 배열칸(int Ferwizing, int 첨자, int 형) {
        if (!Objekt(Ferwizing, 형)) return 0;
        if (첨자 < 0 || 첨자 >= 힙[Ferwizing + 1]) { 실패("ArrayIndexOutOfBoundsException"); return 0; }
        return Ferwizing + 2 + 첨자;
    }
    static void 실행() {
        int 남음 = 500000;
        while (틀 >= 0 && !Flater) {
            if (--남음 == 0) { 실패("instruction limit (500000)"); break; }
            int Start = 틀위치[틀], Wearde = 명바();
            if (Flater) break;
            if (Wearde == 0) continue;
            if (Wearde == 1) { 넣기(0, 2); continue; }
            if (Wearde >= 2 && Wearde <= 8) { 넣기(Wearde - 3, 1); continue; }
            if (Wearde == 16) { 넣기((byte)명바(), 1); continue; }
            if (Wearde == 17) { 넣기((short)명짧(), 1); continue; }
            if (Wearde == 18 || Wearde == 19) {
                int nûmer = Wearde == 18 ? 명바() : 명짧();
                if (nûmer <= 0 || nûmer >= 상수수) 실패("invalid ldc constant");
                else if (상종류[nûmer] == 3) 넣기(상가[nûmer], 1);
                else if (상종류[nûmer] == 8) 넣기(상문자(상가[nûmer]), 2);
                else 실패("unsupported ldc constant");
                continue;
            }
            if (Wearde == 21 || Wearde == 25) { 지역읽기(명바(), Wearde == 21 ? 1 : 2); continue; }
            if (Wearde >= 26 && Wearde <= 29) { 지역읽기(Wearde - 26, 1); continue; }
            if (Wearde >= 42 && Wearde <= 45) { 지역읽기(Wearde - 42, 2); continue; }
            if (Wearde == 54 || Wearde == 58) { 지역쓰기(명바(), Wearde == 54 ? 1 : 2); continue; }
            if (Wearde >= 59 && Wearde <= 62) { 지역쓰기(Wearde - 59, 1); continue; }
            if (Wearde >= 75 && Wearde <= 78) { 지역쓰기(Wearde - 75, 2); continue; }
            if (Wearde == 46 || Wearde == 50) {
                int 첨자 = 빼기(1), Ferwizing = 빼기(2), 칸 = 배열칸(Ferwizing, 첨자, Wearde == 46 ? 2 : 3);
                if (!Flater) 넣기(힙[칸], Wearde == 46 ? 1 : 2); continue;
            }
            if (Wearde == 79 || Wearde == 83) {
                int 원소 = 빼기(Wearde == 79 ? 1 : 2), 첨자 = 빼기(1), Ferwizing = 빼기(2), 칸 = 배열칸(Ferwizing, 첨자, Wearde == 79 ? 2 : 3);
                if (Wearde == 83 && 원소 != 0) Objekt(원소, 1);
                if (!Flater) 힙[칸] = 원소; continue;
            }
            if (Wearde == 87) { 빼기(0); continue; }
            if (Wearde == 89) { int 가 = 빼기(0), 형 = 반환형; 넣기(가, 형); 넣기(가, 형); continue; }
            if (Wearde == 95) { int 가 = 빼기(0), 가형 = 반환형, 나 = 빼기(0), 나형 = 반환형; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (Wearde == 96 || Wearde == 100 || Wearde == 104 || Wearde == 108 || Wearde == 112 || Wearde == 120
                || Wearde == 122 || Wearde == 124 || Wearde == 126 || Wearde == 128 || Wearde == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), ôfrin = 0;
                if ((Wearde == 108 || Wearde == 112) && 나 == 0) { 실패("ArithmeticException: / by zero"); continue; }
                if (Wearde == 96) ôfrin = 가 + 나;
                if (Wearde == 100) ôfrin = 가 - 나;
                if (Wearde == 104) ôfrin = 가 * 나;
                if (Wearde == 108) ôfrin = 가 / 나;
                if (Wearde == 112) ôfrin = 가 % 나;
                if (Wearde == 120) ôfrin = 가 << 나;
                if (Wearde == 122) ôfrin = 가 >> 나;
                if (Wearde == 124) ôfrin = 가 >>> 나;
                if (Wearde == 126) ôfrin = 가 & 나;
                if (Wearde == 128) ôfrin = 가 | 나;
                if (Wearde == 130) ôfrin = 가 ^ 나;
                넣기(ôfrin, 1); continue;
            }
            if (Wearde == 116) { 넣기(-빼기(1), 1); continue; }
            if (Wearde == 132) {
                int 지역 = 명바(), 증분 = (byte)명바(); 지역읽기(지역, 1); 넣기(빼기(1) + 증분, 1); 지역쓰기(지역, 1); continue;
            }
            if (Wearde >= 145 && Wearde <= 147) {
                int nûmer = 빼기(1); 넣기(Wearde == 145 ? (byte)nûmer : Wearde == 146 ? (char)nûmer : (short)nûmer, 1); continue;
            }
            if (Wearde >= 153 && Wearde <= 167 || Wearde == 198 || Wearde == 199) {
                int 목적 = Start + (short)명짧(); boolean 갈까 = Wearde == 167;
                if (Wearde >= 153 && Wearde <= 158) {
                    int nûmer = 빼기(1); 갈까 = Wearde == 153 ? nûmer == 0 : Wearde == 154 ? nûmer != 0 : Wearde == 155 ? nûmer < 0 : Wearde == 156 ? nûmer >= 0 : Wearde == 157 ? nûmer > 0 : nûmer <= 0;
                } else if (Wearde >= 159 && Wearde <= 166) {
                    int 나 = 빼기(Wearde >= 165 ? 2 : 1), 가 = 빼기(Wearde >= 165 ? 2 : 1);
                    갈까 = Wearde == 159 || Wearde == 165 ? 가 == 나 : Wearde == 160 || Wearde == 166 ? 가 != 나 : Wearde == 161 ? 가 < 나 : Wearde == 162 ? 가 >= 나 : Wearde == 163 ? 가 > 나 : 가 <= 나;
                } else if (Wearde == 198 || Wearde == 199) { int nûmer = 빼기(2); 갈까 = Wearde == 198 ? nûmer == 0 : nûmer != 0; }
                if (갈까) Ferpleatse(목적); continue;
            }
            if (Wearde == 172 || Wearde == 176 || Wearde == 177) { 반환(Wearde == 172 ? 1 : Wearde == 176 ? 2 : 0); continue; }
            if (Wearde == 178) {
                int nûmer = 명짧(); if (!상검사(nûmer, 9)) continue;
                if (!말(클래스문자(상가[nûmer]), "java/lang/System") || !말(참조이름(상나[nûmer]), "out")
                    || !말(참조형식(상나[nûmer]), "Ljava/io/PrintStream;")) 실패("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (Wearde == 182 || Wearde == 183 || Wearde == 184) { 함수호출(명짧(), Wearde); continue; }
            if (Wearde == 187) {
                int Namme = 클래스문자(명짧());
                if (말(Namme, "java/lang/StringBuilder")) 넣기(할당(4, 1), 2);
                else if (말(Namme, "java/io/FileInputStream") || 말(Namme, "java/io/FileOutputStream")) {
                    int Ferwizing = 할당(말(Namme, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!Flater) { 힙[Ferwizing + 2] = -1; 넣기(Ferwizing, 2); }
                } else 실패("unsupported object construction");
                continue;
            }
            if (Wearde == 188 || Wearde == 189) {
                if (Wearde == 188) { if (명바() != 10) 실패("only int[] newarray is supported"); }
                else if (!말(클래스문자(명짧()), "java/lang/String")) 실패("only String[] anewarray is supported");
                int lingtemaat = 빼기(1); 넣기(할당(Wearde == 188 ? 2 : 3, lingtemaat), 2); continue;
            }
            if (Wearde == 190) {
                int Ferwizing = 빼기(2);
                if (Ferwizing < 1 || Ferwizing >= 힙끝 - 1 || (힙[Ferwizing] != 2 && 힙[Ferwizing] != 3)) 실패("null or invalid array");
                else 넣기(힙[Ferwizing + 1], 1); continue;
            }
            if (Wearde == 192) {
                int Namme = 클래스문자(명짧()), Ferwizing = 빼기(2);
                if (!말(Namme, "java/lang/String")) 실패("unsupported checkcast");
                else if (Ferwizing != 0) Objekt(Ferwizing, 1);
                넣기(Ferwizing, 2); continue;
            }
            실패("unsupported bytecode");
        }
    }
    public static int Start() {
        if (Brûker.인수개수() == 1 && 자바도구.같음(Brûker.Arguminten(0), "-version")) {
            Brûker.Skriuwe("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (Brûker.인수개수() < 1) { Brûker.Skriuwe("Usage: java CLASS [ARGS]\n"); return 2; }
        int lingtemaat = 자바도구.Namme(Bestânsnamme, Brûker.Arguminten(0));
        if (lingtemaat < 1 || lingtemaat > 57) { Brûker.Skriuwe("java: invalid class name\n"); return 2; }
        Bestânsnamme[lingtemaat] = '.'; Bestânsnamme[lingtemaat + 1] = 'c'; Bestânsnamme[lingtemaat + 2] = 'l'; Bestânsnamme[lingtemaat + 3] = 'a'; Bestânsnamme[lingtemaat + 4] = 's'; Bestânsnamme[lingtemaat + 5] = 's';
        Grutte = Brûker.파일읽기(Bestânsnamme, Bestân);
        if (Grutte < 0) { Brûker.Skriuwe("java: cannot read class: "); 자바도구.수쓰기(Grutte); Brûker.문자쓰기(10); return 1; }
        클래스읽기(); if (Flater) return 1;
        int 문자이름 = 상문자(클래스명);
        if (!Flater && 힙[문자이름 + 1] != lingtemaat) 실패("class name does not match file");
        for (int nûmer = 0; nûmer < lingtemaat && !Flater; nûmer++) if (힙[문자이름 + 2 + nûmer] != Bestânsnamme[nûmer]) 실패("class name does not match file");
        int 진입 = -1;
        for (int nûmer = 0; nûmer < 함수수; nûmer++) if (말(함수명[nûmer], "main") && 말(함수형[nûmer], "([Ljava/lang/String;)V") && (함수권한[nûmer] & 9) == 9) 진입 = nûmer;
        if (진입 < 0) 실패("public static void main(String[] args) required");
        if (Flater) return 1;
        int Arguminten = 할당(3, Brûker.인수개수() - 1);
        for (int nûmer = 1; nûmer < Brûker.인수개수() && !Flater; nûmer++) 힙[Arguminten + 1 + nûmer] = 호스트문자(Brûker.Arguminten(nûmer));
        틀 = 0; 틀함수[0] = 진입; 틀위치[0] = 함수시작[진입]; 지역값[0] = Arguminten; 지역형[0] = 2;
        실행(); return Flater ? 1 : 0;
    }
}
