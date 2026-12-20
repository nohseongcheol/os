// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ring 3에서 동작하는 제한형 JVM. Fil/스택/Oppslagsverk/grein 경계를 Utfør_kommando 중 검사한다. */
public final class 자바가상기계 {
    static int[] Fil = new int[16384], fil_namn_SMS = new int[64];
    static int[] konstant_kode = new int[512], 상가 = new int[512], konstant_SECOND_VALUE = new int[512], streng_Oppslagsverk = new int[512];
    static int[] metode_namn_SMS = new int[32], metode_TYPE = new int[32], metode_tilgang = new int[32];
    static int[] metode_START = new int[32], metode_avslutte = new int[32], metode_Stabel = new int[32], 함수지역 = new int[32];
    static int[] metode_argument_COUNT = new int[32], metode_argument_TYPE = new int[512], metode_levere_tilbake = new int[32];
    static int[] grense = new int[16384];
    static int[] lokal_VALUE = new int[4096], lokal_TYPE = new int[4096], 스택값 = new int[4096], 스택형 = new int[4096];
    static int[] rute_metode = new int[32], rute_plassere = new int[32], rute_Stabel = new int[32];
    static int[] 힙 = new int[8192];
    static int Storleik, 읽기위치, konstant_COUNT, metode_COUNT, time_namn, rute_INDEX = -1, 힙끝 = 1, levere_tilbake_TYPE;
    static boolean FEIL;

    static void feil_VALUE(String Word_SMS) {
        if (!FEIL) { brukar.Skriv("JVM error: "); brukar.Skriv(Word_SMS); brukar.skrive_teikn_VALUE(10); }
        FEIL = true;
    }
    static boolean klipp(int Køyr_2, int lengd_VALUE) { return Køyr_2 >= 0 && lengd_VALUE >= 0 && Køyr_2 <= Storleik - lengd_VALUE; }
    static int byte_VALUE() {
        if (!klipp(읽기위치, 1)) { feil_VALUE("truncated class file"); return 0; }
        return Fil[읽기위치++];
    }
    static int 짧은수() { return byte_VALUE() << 8 | byte_VALUE(); }
    static int heiltal() { return 짧은수() << 16 | 짧은수(); }
    static void 건너(int lengd_VALUE) { if (!klipp(읽기위치, lengd_VALUE)) feil_VALUE("invalid attribute size"); else 읽기위치 += lengd_VALUE; }
    static boolean sjekk_konstant(int 수, int 종류) {
        if (수 <= 0 || 수 >= konstant_COUNT || konstant_kode[수] != 종류) { feil_VALUE("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean 구간(int Køyr_2, int lengd_VALUE, String Word_SMS) {
        if (!klipp(Køyr_2, lengd_VALUE) || lengd_VALUE != Word_SMS.length()) return false;
        for (int 수 = 0; 수 < lengd_VALUE; 수++) if (Fil[Køyr_2 + 수] != Word_SMS.charAt(수)) return false;
        return true;
    }
    static boolean Word_SMS(int konstant_VALUE, String Word_SMS) { return sjekk_konstant(konstant_VALUE, 1) && 구간(상가[konstant_VALUE], konstant_SECOND_VALUE[konstant_VALUE], Word_SMS); }
    static boolean 같은말(int 가, int 나) {
        if (!sjekk_konstant(가, 1) || !sjekk_konstant(나, 1) || konstant_SECOND_VALUE[가] != konstant_SECOND_VALUE[나]) return false;
        for (int 수 = 0; 수 < konstant_SECOND_VALUE[가]; 수++) if (Fil[상가[가] + 수] != Fil[상가[나] + 수]) return false;
        return true;
    }
    static int time_namn_SMS(int 수) { return sjekk_konstant(수, 7) && sjekk_konstant(상가[수], 1) ? 상가[수] : 0; }
    static int Oppslagsverk_namn(int 수) { return sjekk_konstant(수, 12) && sjekk_konstant(상가[수], 1) ? 상가[수] : 0; }
    static int Oppslagsverk_TYPE(int 수) { return sjekk_konstant(수, 12) && sjekk_konstant(konstant_SECOND_VALUE[수], 1) ? konstant_SECOND_VALUE[수] : 0; }
    static int 서술형(int 끝, boolean tom_TYPE) {
        if (읽기위치 >= 끝) { feil_VALUE("invalid descriptor"); return 0; }
        int VALUE = byte_VALUE();
        if (VALUE == 'V' && tom_TYPE) return 0;
        if (VALUE == 'I' || VALUE == 'B' || VALUE == 'C' || VALUE == 'S' || VALUE == 'Z') return 1;
        if (VALUE == '[') { 서술형(끝, false); return 2; }
        if (VALUE == 'L') {
            int Køyr_2 = 읽기위치;
            while (읽기위치 < 끝 && Fil[읽기위치] != ';') 읽기위치++;
            if (읽기위치 == 끝 || 읽기위치 == Køyr_2) feil_VALUE("invalid reference descriptor");
            else 읽기위치++;
            return 2;
        }
        feil_VALUE("unsupported descriptor type"); return 0;
    }
    static void 서술읽기(int FUNCTION_VALUE) {
        int 이전 = 읽기위치, 수 = metode_TYPE[FUNCTION_VALUE];
        if (!sjekk_konstant(수, 1)) return;
        읽기위치 = 상가[수]; int 끝 = 읽기위치 + konstant_SECOND_VALUE[수];
        if (byte_VALUE() != '(') feil_VALUE("invalid method descriptor");
        int vare_COUNT = 0;
        while (!FEIL && 읽기위치 < 끝 && Fil[읽기위치] != ')') {
            if (vare_COUNT == 16) { feil_VALUE("too many method arguments"); break; }
            metode_argument_TYPE[FUNCTION_VALUE * 16 + vare_COUNT++] = 서술형(끝, false);
        }
        if (읽기위치 >= 끝 || byte_VALUE() != ')') feil_VALUE("invalid method descriptor");
        metode_levere_tilbake[FUNCTION_VALUE] = 서술형(끝, true); metode_argument_COUNT[FUNCTION_VALUE] = vare_COUNT;
        if (읽기위치 != 끝) feil_VALUE("invalid method descriptor");
        읽기위치 = 이전;
    }
    static void 속성건너() {
        int vare_COUNT = 짧은수();
        for (int 수 = 0; 수 < vare_COUNT && !FEIL; 수++) { sjekk_konstant(짧은수(), 1); 건너(heiltal()); }
    }
    static int kommando_lengd(int VALUE) {
        if (VALUE == 16 || VALUE == 18 || VALUE == 21 || VALUE == 25 || VALUE == 54 || VALUE == 58 || VALUE == 188) return 2;
        if (VALUE == 17 || VALUE == 19 || VALUE == 132 || VALUE >= 153 && VALUE <= 167
            || VALUE >= 178 && VALUE <= 184 || VALUE == 187 || VALUE == 189 || VALUE == 192 || VALUE == 198 || VALUE == 199) return 3;
        if (VALUE >= 0 && VALUE <= 8 || VALUE >= 26 && VALUE <= 29 || VALUE >= 42 && VALUE <= 46 || VALUE == 50
            || VALUE >= 59 && VALUE <= 62 || VALUE >= 75 && VALUE <= 79 || VALUE == 83 || VALUE == 87 || VALUE == 89 || VALUE == 95
            || VALUE == 96 || VALUE == 100 || VALUE == 104 || VALUE == 108 || VALUE == 112 || VALUE == 116
            || VALUE == 120 || VALUE == 122 || VALUE == 124 || VALUE == 126 || VALUE == 128 || VALUE == 130
            || VALUE >= 145 && VALUE <= 147 || VALUE == 172 || VALUE == 176 || VALUE == 177 || VALUE == 190) return 1;
        return 0;
    }
    static void 클래스읽기() {
        if (heiltal() != 0xcafebabe) feil_VALUE("not a class file");
        int 부판 = 짧은수(), versjon_VALUE = 짧은수();
        if (versjon_VALUE < 45 || versjon_VALUE > 52 || 부판 != 0) feil_VALUE("supported class versions: 45..52, minor 0");
        konstant_COUNT = 짧은수();
        if (konstant_COUNT < 1 || konstant_COUNT > 512) { feil_VALUE("constant pool limit (511)"); return; }
        for (int 수 = 1; 수 < konstant_COUNT && !FEIL; 수++) {
            int 종류 = byte_VALUE(); konstant_kode[수] = 종류;
            if (종류 == 1) { konstant_SECOND_VALUE[수] = 짧은수(); 상가[수] = 읽기위치; 건너(konstant_SECOND_VALUE[수]); }
            else if (종류 == 3) 상가[수] = heiltal();
            else if (종류 == 7 || 종류 == 8) 상가[수] = 짧은수();
            else if (종류 == 9 || 종류 == 10 || 종류 == 12) { 상가[수] = 짧은수(); konstant_SECOND_VALUE[수] = 짧은수(); }
            else feil_VALUE("unsupported constant type");
        }
        int løyve_VALUE = 짧은수();
        if ((løyve_VALUE & (0x200 | 0x400 | 0x2000 | 0x4000)) != 0) feil_VALUE("unsupported class flags");
        time_namn = time_namn_SMS(짧은수());
        if (!Word_SMS(time_namn_SMS(짧은수()), "java/lang/Object")) feil_VALUE("inheritance unsupported");
        if (짧은수() != 0) feil_VALUE("interfaces unsupported");
        if (짧은수() != 0) feil_VALUE("fields unsupported");
        metode_COUNT = 짧은수();
        if (metode_COUNT < 1 || metode_COUNT > 32) { feil_VALUE("method count limit (32)"); return; }
        for (int 수 = 0; 수 < metode_COUNT && !FEIL; 수++) {
            metode_tilgang[수] = 짧은수(); metode_namn_SMS[수] = 짧은수(); metode_TYPE[수] = 짧은수();
            sjekk_konstant(metode_namn_SMS[수], 1); 서술읽기(수);
            if ((metode_tilgang[수] & (0x100 | 0x400 | 0x20)) != 0) feil_VALUE("native, abstract and synchronized methods unsupported");
            if ((metode_tilgang[수] & 8) == 0 && !Word_SMS(metode_namn_SMS[수], "<init>")) feil_VALUE("instance methods unsupported");
            if (Word_SMS(metode_namn_SMS[수], "<clinit>")) feil_VALUE("class initializers unsupported");
            for (int 앞 = 0; 앞 < 수; 앞++) if (같은말(metode_namn_SMS[앞], metode_namn_SMS[수]) && 같은말(metode_TYPE[앞], metode_TYPE[수])) feil_VALUE("duplicate method");
            int vare_COUNT = 짧은수();
            for (int attributt_VALUE = 0; attributt_VALUE < vare_COUNT && !FEIL; attributt_VALUE++) {
                int Namn = 짧은수(), lengd_VALUE = heiltal(), Køyr_2 = 읽기위치;
                if (!klipp(Køyr_2, lengd_VALUE)) { feil_VALUE("truncated method attribute"); break; }
                if (Word_SMS(Namn, "Code")) {
                    if (metode_START[수] != 0) feil_VALUE("duplicate Code attribute");
                    metode_Stabel[수] = 짧은수(); 함수지역[수] = 짧은수(); int CODE_lengd = heiltal();
                    if (metode_Stabel[수] > 128 || 함수지역[수] > 128 || 함수지역[수] < metode_argument_COUNT[수]
                        || CODE_lengd < 1 || CODE_lengd > 8192) feil_VALUE("method memory limits exceeded");
                    metode_START[수] = 읽기위치; 건너(CODE_lengd); metode_avslutte[수] = 읽기위치;
                    if (짧은수() != 0) feil_VALUE("exception handlers unsupported");
                    속성건너();
                    if (읽기위치 != Køyr_2 + lengd_VALUE) feil_VALUE("Code attribute size mismatch");
                } else 건너(lengd_VALUE);
            }
            if (metode_START[수] == 0) feil_VALUE("missing Code attribute");
            int felt_oppføring = metode_START[수];
            while (felt_oppføring < metode_avslutte[수] && !FEIL) {
                int lengd_VALUE = kommando_lengd(Fil[felt_oppføring]);
                if (lengd_VALUE == 0 || lengd_VALUE > metode_avslutte[수] - felt_oppføring) { feil_VALUE("unsupported or truncated bytecode"); break; }
                grense[felt_oppføring] = 수 + 1; felt_oppføring += lengd_VALUE;
            }
            // 실행하지 않는 경로에도 잘못된 grein 목적지를 허용하지 않는다.
            felt_oppføring = metode_START[수];
            while (felt_oppføring < metode_avslutte[수] && !FEIL) {
                int VALUE = Fil[felt_oppføring];
                if (VALUE >= 153 && VALUE <= 167 || VALUE == 198 || VALUE == 199) {
                    int mål_VALUE = felt_oppføring + (short)(Fil[felt_oppføring + 1] << 8 | Fil[felt_oppføring + 2]);
                    if (mål_VALUE < metode_START[수] || mål_VALUE >= metode_avslutte[수] || grense[mål_VALUE] != 수 + 1) feil_VALUE("invalid branch target");
                }
                felt_oppføring += kommando_lengd(VALUE);
            }
        }
        if (!FEIL) 속성건너();
        if (읽기위치 != Storleik) feil_VALUE("extra class file data");
    }
    static int tildele_Lagring(int 종류, int lengd_VALUE) {
        if (lengd_VALUE < 0 || lengd_VALUE > 힙.length - 힙끝 - 2) { feil_VALUE("object heap exhausted or negative array size"); return 0; }
        int Oppslagsverk = 힙끝; 힙끝 += lengd_VALUE + 2; 힙[Oppslagsverk] = 종류; 힙[Oppslagsverk + 1] = lengd_VALUE;
        return Oppslagsverk;
    }
    static boolean objekt_VALUE(int Oppslagsverk, int 종류) {
        if (Oppslagsverk < 1 || Oppslagsverk >= 힙끝 - 1 || 힙[Oppslagsverk] != 종류) { feil_VALUE("null or invalid object reference"); return false; }
        return true;
    }
    static int konstant_SMS(int INDEX) {
        if (!sjekk_konstant(INDEX, 1)) return 0;
        if (streng_Oppslagsverk[INDEX] != 0) return streng_Oppslagsverk[INDEX];
        int Oppslagsverk = tildele_Lagring(1, konstant_SECOND_VALUE[INDEX]); if (FEIL) return 0;
        int 끝 = 상가[INDEX] + konstant_SECOND_VALUE[INDEX], 수 = 상가[INDEX], lengd_VALUE = 0;
        while (수 < 끝 && !FEIL) {
            int VALUE = Fil[수++];
            if (VALUE == 0) feil_VALUE("invalid modified UTF-8");
            else if (VALUE >= 192 && VALUE <= 223 && 수 < 끝) {
                int Neste_vare = Fil[수++];
                if ((Neste_vare & 192) != 128) feil_VALUE("invalid modified UTF-8");
                VALUE = (VALUE & 31) << 6 | Neste_vare & 63;
                if (VALUE != 0 && VALUE < 128) feil_VALUE("overlong modified UTF-8");
            } else if (VALUE >= 224 && VALUE <= 239 && 수 + 1 < 끝) {
                int 가 = Fil[수++], 나 = Fil[수++];
                if ((가 & 192) != 128 || (나 & 192) != 128) feil_VALUE("invalid modified UTF-8");
                VALUE = (VALUE & 15) << 12 | (가 & 63) << 6 | 나 & 63;
                if (VALUE < 2048) feil_VALUE("overlong modified UTF-8");
            } else if (VALUE >= 128) feil_VALUE("invalid modified UTF-8");
            힙[Oppslagsverk + 2 + lengd_VALUE++] = VALUE;
        }
        힙[Oppslagsverk + 1] = lengd_VALUE; streng_Oppslagsverk[INDEX] = Oppslagsverk; return Oppslagsverk;
    }
    static int vert_teikn(String VALUE) {
        int Oppslagsverk = tildele_Lagring(1, VALUE.length()); if (FEIL) return 0;
        for (int 수 = 0; 수 < VALUE.length(); 수++) 힙[Oppslagsverk + 2 + 수] = VALUE.charAt(수);
        return Oppslagsverk;
    }
    static void skrive_SMS(int Oppslagsverk) {
        if (Oppslagsverk == 0) { brukar.Skriv("null"); return; }
        if (!objekt_VALUE(Oppslagsverk, 1)) return;
        for (int 수 = 0; 수 < 힙[Oppslagsverk + 1]; 수++) brukar.skrive_teikn_VALUE(힙[Oppslagsverk + 2 + 수]);
    }
    static int siffer_teikn(int VALUE) {
        int Oppslagsverk = tildele_Lagring(1, 11); if (FEIL) return 0;
        int lengd_VALUE = 0;
        if (VALUE < 0) 힙[Oppslagsverk + 2 + lengd_VALUE++] = '-'; else VALUE = -VALUE;
        int plassere_INDEX = 1000000000; boolean Køyr_2 = false;
        while (plassere_INDEX != 0) {
            int 수 = -(VALUE / plassere_INDEX);
            if (수 != 0 || Køyr_2 || plassere_INDEX == 1) { 힙[Oppslagsverk + 2 + lengd_VALUE++] = '0' + 수; Køyr_2 = true; }
            VALUE %= plassere_INDEX; plassere_INDEX /= 10;
        }
        힙[Oppslagsverk + 1] = lengd_VALUE; return Oppslagsverk;
    }
    static int 정수해독(int Oppslagsverk) {
        if (!objekt_VALUE(Oppslagsverk, 1)) return 0;
        int lengd_VALUE = 힙[Oppslagsverk + 1], 수 = 0, VALUE = 0; boolean Negativ = false;
        if (lengd_VALUE > 0 && (힙[Oppslagsverk + 2] == '-' || 힙[Oppslagsverk + 2] == '+')) { Negativ = 힙[Oppslagsverk + 2] == '-'; 수++; }
        if (수 == lengd_VALUE) feil_VALUE("NumberFormatException");
        for (; 수 < lengd_VALUE && !FEIL; 수++) {
            int siffer_VALUE = 힙[Oppslagsverk + 2 + 수] - '0';
            if (siffer_VALUE < 0 || siffer_VALUE > 9 || VALUE < -214748364 || VALUE == -214748364 && siffer_VALUE > (Negativ ? 8 : 7)) feil_VALUE("NumberFormatException");
            VALUE = VALUE * 10 - siffer_VALUE;
        }
        return Negativ ? VALUE : -VALUE;
    }
    static void 넣기(int VALUE, int TYPE_VALUE) {
        if (FEIL) return;
        if (rute_INDEX < 0 || rute_Stabel[rute_INDEX] >= metode_Stabel[rute_metode[rute_INDEX]]) { feil_VALUE("operand stack overflow"); return; }
        int felt_oppføring = rute_INDEX * 128 + rute_Stabel[rute_INDEX]++; 스택값[felt_oppføring] = VALUE; 스택형[felt_oppføring] = TYPE_VALUE;
    }
    static int 빼기(int TYPE_VALUE) {
        if (FEIL) return 0;
        if (rute_INDEX < 0 || rute_Stabel[rute_INDEX] < 1) { feil_VALUE("operand stack underflow"); return 0; }
        int felt_oppføring = rute_INDEX * 128 + --rute_Stabel[rute_INDEX]; levere_tilbake_TYPE = 스택형[felt_oppføring];
        if (TYPE_VALUE != 0 && levere_tilbake_TYPE != TYPE_VALUE) feil_VALUE("operand type mismatch");
        return 스택값[felt_oppføring];
    }
    static void 지역읽기(int INDEX, int TYPE_VALUE) {
        if (INDEX >= 함수지역[rute_metode[rute_INDEX]] || INDEX < 0 || lokal_TYPE[rute_INDEX * 128 + INDEX] != TYPE_VALUE) { feil_VALUE("invalid or uninitialized local"); return; }
        넣기(lokal_VALUE[rute_INDEX * 128 + INDEX], TYPE_VALUE);
    }
    static void skrive_lokal(int INDEX, int TYPE_VALUE) {
        if (INDEX >= 함수지역[rute_metode[rute_INDEX]] || INDEX < 0) { feil_VALUE("local index out of range"); return; }
        int VALUE = 빼기(TYPE_VALUE); lokal_VALUE[rute_INDEX * 128 + INDEX] = VALUE; lokal_TYPE[rute_INDEX * 128 + INDEX] = TYPE_VALUE;
    }
    static int 명바() {
        int Posisjon = rute_plassere[rute_INDEX];
        if (Posisjon < metode_START[rute_metode[rute_INDEX]] || Posisjon >= metode_avslutte[rute_metode[rute_INDEX]]) { feil_VALUE("instruction pointer out of range"); return 0; }
        rute_plassere[rute_INDEX]++; return Fil[Posisjon];
    }
    static int 명짧() { return 명바() << 8 | 명바(); }
    static void flytte_VALUE(int Posisjon) {
        int FUNCTION_VALUE = rute_metode[rute_INDEX];
        if (Posisjon < metode_START[FUNCTION_VALUE] || Posisjon >= metode_avslutte[FUNCTION_VALUE] || grense[Posisjon] != FUNCTION_VALUE + 1) feil_VALUE("invalid branch target");
        else rute_plassere[rute_INDEX] = Posisjon;
    }
    static void 호출(int FUNCTION_VALUE) {
        if (rute_INDEX == 31) { feil_VALUE("call stack limit (32)"); return; }
        int Neste_vare = rute_INDEX + 1;
        for (int 수 = 0; 수 < 128; 수++) lokal_TYPE[Neste_vare * 128 + 수] = 0;
        for (int 수 = metode_argument_COUNT[FUNCTION_VALUE] - 1; 수 >= 0; 수--) {
            lokal_VALUE[Neste_vare * 128 + 수] = 빼기(metode_argument_TYPE[FUNCTION_VALUE * 16 + 수]); lokal_TYPE[Neste_vare * 128 + 수] = metode_argument_TYPE[FUNCTION_VALUE * 16 + 수];
        }
        rute_INDEX = Neste_vare; rute_metode[rute_INDEX] = FUNCTION_VALUE; rute_plassere[rute_INDEX] = metode_START[FUNCTION_VALUE]; rute_Stabel[rute_INDEX] = 0;
    }
    static void levere_tilbake_forretningsmål(int TYPE_VALUE) {
        if (TYPE_VALUE != metode_levere_tilbake[rute_metode[rute_INDEX]]) { feil_VALUE("return type mismatch"); return; }
        int VALUE = TYPE_VALUE == 0 ? 0 : 빼기(TYPE_VALUE);
        rute_INDEX--; if (rute_INDEX >= 0 && TYPE_VALUE != 0) 넣기(VALUE, TYPE_VALUE);
    }
    static int[] Stream_fil_namn = new int[64];
    static void fil_Stream_CALL(int eigar_VALUE, int Namn, int format_VALUE, int Kommando) {
        boolean Utdata = Word_SMS(eigar_VALUE, "java/io/FileOutputStream");
        int 종류 = Utdata ? 6 : 5;
        if (Kommando == 183 && Word_SMS(Namn, "<init>")) {
            boolean 이어 = false;
            if (Utdata && Word_SMS(format_VALUE, "(Ljava/lang/String;Z)V")) 이어 = 빼기(1) != 0;
            else if (!Word_SMS(format_VALUE, "(Ljava/lang/String;)V")) { feil_VALUE("unsupported file stream constructor"); return; }
            int fil_oppføring_namn = 빼기(2), Stream_VALUE = 빼기(2);
            if (!objekt_VALUE(fil_oppføring_namn, 1) || !objekt_VALUE(Stream_VALUE, 종류) || FEIL) return;
            if (힙[Stream_VALUE + 3] != 0) { feil_VALUE("file stream already initialized"); return; }
            int lengd_VALUE = 힙[fil_oppføring_namn + 1];
            if (lengd_VALUE < 1 || lengd_VALUE > 63) { feil_VALUE("invalid file name length"); return; }
            for (int felt_oppføring = 0; felt_oppføring < lengd_VALUE; felt_oppføring++) {
                int VALUE = 힙[fil_oppføring_namn + 2 + felt_oppføring];
                if (VALUE < 1 || VALUE > 127) { feil_VALUE("file stream paths currently require ASCII"); return; }
                Stream_fil_namn[felt_oppføring] = VALUE;
            }
            Stream_fil_namn[lengd_VALUE] = 0;
            int 서술자 = brukar.파일서술자열기(Stream_fil_namn, Utdata ? (이어 ? 1089 : 577) : 0);
            if (서술자 < 0) { feil_VALUE("FileNotFoundException: file open failed"); return; }
            힙[Stream_VALUE + 2] = 서술자; 힙[Stream_VALUE + 3] = 1;
            return;
        }
        if (Kommando != 182) { feil_VALUE("invalid file stream invocation"); return; }
        int Handling = -1, VALUE = 0;
        if (Word_SMS(Namn, "close") && Word_SMS(format_VALUE, "()V")) Handling = 0;
        if (!Utdata && Word_SMS(Namn, "read") && Word_SMS(format_VALUE, "()I")) Handling = 1;
        if (Utdata && Word_SMS(Namn, "write") && Word_SMS(format_VALUE, "(I)V")) { Handling = 2; VALUE = 빼기(1); }
        if (Handling < 0) { feil_VALUE("unsupported file stream method"); return; }
        int Stream_VALUE = 빼기(2);
        if (!objekt_VALUE(Stream_VALUE, 종류) || FEIL) return;
        if (힙[Stream_VALUE + 3] == 0) { feil_VALUE("uninitialized file stream"); return; }
        int 서술자 = 힙[Stream_VALUE + 2];
        if (Handling == 0) {
            if (서술자 >= 0 && brukar.파일서술자닫기(서술자) < 0) feil_VALUE("IOException: close failed");
            힙[Stream_VALUE + 2] = -1; return;
        }
        if (서술자 < 0) { feil_VALUE("IOException: stream closed"); return; }
        if (Handling == 1) {
            int forretningsmål = brukar.파일한바이트읽기(서술자);
            if (forretningsmål < -1) feil_VALUE("IOException: read failed"); else 넣기(forretningsmål, 1);
        } else if (brukar.파일한바이트쓰기(서술자, VALUE) != 1) feil_VALUE("IOException: write failed");
    }
    static void CALL_metode(int INDEX, int Kommando) {
        if (!sjekk_konstant(INDEX, 10)) return;
        int eigar_VALUE = time_namn_SMS(상가[INDEX]), Namn = Oppslagsverk_namn(konstant_SECOND_VALUE[INDEX]), format_VALUE = Oppslagsverk_TYPE(konstant_SECOND_VALUE[INDEX]);
        if (FEIL) return;
        if (같은말(eigar_VALUE, time_namn)) {
            if (Kommando != 184) { feil_VALUE("only static user methods are supported"); return; }
            for (int 수 = 0; 수 < metode_COUNT; 수++) if (같은말(Namn, metode_namn_SMS[수]) && 같은말(format_VALUE, metode_TYPE[수])) {
                if ((metode_tilgang[수] & 8) == 0) feil_VALUE("method is not static"); else 호출(수);
                return;
            }
            feil_VALUE("NoSuchMethodError"); return;
        }
        if (Word_SMS(eigar_VALUE, "java/io/FileInputStream") || Word_SMS(eigar_VALUE, "java/io/FileOutputStream")) {
            fil_Stream_CALL(eigar_VALUE, Namn, format_VALUE, Kommando); return;
        }
        if (Kommando == 184 && Word_SMS(eigar_VALUE, "java/lang/Integer") && Word_SMS(Namn, "parseInt") && Word_SMS(format_VALUE, "(Ljava/lang/String;)I")) {
            넣기(정수해독(빼기(2)), 1); return;
        }
        if (Kommando == 182 && Word_SMS(eigar_VALUE, "java/io/PrintStream") && (Word_SMS(Namn, "println") || Word_SMS(Namn, "print"))) {
            int TYPE_VALUE = 0, VALUE = 0;
            if (Word_SMS(format_VALUE, "(I)V")) { TYPE_VALUE = 1; VALUE = 빼기(1); }
            else if (Word_SMS(format_VALUE, "(Z)V")) { TYPE_VALUE = 2; VALUE = 빼기(1); }
            else if (Word_SMS(format_VALUE, "(C)V")) { TYPE_VALUE = 3; VALUE = 빼기(1); }
            else if (Word_SMS(format_VALUE, "(Ljava/lang/String;)V")) { TYPE_VALUE = 4; VALUE = 빼기(2); }
            else if (!Word_SMS(format_VALUE, "()V") || !Word_SMS(Namn, "println")) feil_VALUE("unsupported print descriptor");
            if (빼기(2) != -1) feil_VALUE("invalid PrintStream receiver");
            if (FEIL) return;
            if (TYPE_VALUE == 1) 자바도구.수쓰기(VALUE);
            if (TYPE_VALUE == 2) brukar.Skriv(VALUE == 0 ? "false" : "true");
            if (TYPE_VALUE == 3) brukar.skrive_teikn_VALUE(VALUE & 65535);
            if (TYPE_VALUE == 4) skrive_SMS(VALUE);
            if (Word_SMS(Namn, "println")) brukar.skrive_teikn_VALUE(10);
            return;
        }
        if (Kommando == 182 && Word_SMS(eigar_VALUE, "java/lang/String")) {
            if (Word_SMS(Namn, "length") && Word_SMS(format_VALUE, "()I")) {
                int Oppslagsverk = 빼기(2); if (objekt_VALUE(Oppslagsverk, 1)) 넣기(힙[Oppslagsverk + 1], 1); return;
            }
            if (Word_SMS(Namn, "charAt") && Word_SMS(format_VALUE, "(I)C")) {
                int senka_skrift_VALUE = 빼기(1), Oppslagsverk = 빼기(2);
                if (objekt_VALUE(Oppslagsverk, 1)) {
                    if (senka_skrift_VALUE < 0 || senka_skrift_VALUE >= 힙[Oppslagsverk + 1]) feil_VALUE("StringIndexOutOfBoundsException"); else 넣기(힙[Oppslagsverk + 2 + senka_skrift_VALUE], 1);
                }
                return;
            }
        }
        if (Word_SMS(eigar_VALUE, "java/lang/StringBuilder")) {
            if (Kommando == 183 && Word_SMS(Namn, "<init>") && Word_SMS(format_VALUE, "()V")) { objekt_VALUE(빼기(2), 4); return; }
            if (Kommando == 182 && Word_SMS(Namn, "toString") && Word_SMS(format_VALUE, "()Ljava/lang/String;")) {
                int Oppslagsverk = 빼기(2); if (objekt_VALUE(Oppslagsverk, 4)) 넣기(힙[Oppslagsverk + 2] == 0 ? vert_teikn("") : 힙[Oppslagsverk + 2], 2); return;
            }
            if (Kommando == 182 && Word_SMS(Namn, "append")) {
                int Tekst = 0;
                if (Word_SMS(format_VALUE, "(I)Ljava/lang/StringBuilder;")) Tekst = siffer_teikn(빼기(1));
                else if (Word_SMS(format_VALUE, "(Z)Ljava/lang/StringBuilder;")) Tekst = vert_teikn(빼기(1) == 0 ? "false" : "true");
                else if (Word_SMS(format_VALUE, "(C)Ljava/lang/StringBuilder;")) {
                    int VALUE = 빼기(1); Tekst = tildele_Lagring(1, 1); if (!FEIL) 힙[Tekst + 2] = VALUE & 65535;
                }
                else if (Word_SMS(format_VALUE, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { Tekst = 빼기(2); if (Tekst == 0) Tekst = vert_teikn("null"); }
                else { feil_VALUE("unsupported StringBuilder append"); return; }
                int Oppslagsverk = 빼기(2); if (!objekt_VALUE(Oppslagsverk, 4) || !objekt_VALUE(Tekst, 1)) return;
                int 앞 = 힙[Oppslagsverk + 2], 앞길이 = 앞 == 0 ? 0 : 힙[앞 + 1], TILBAKE_VALUE_lengd = 힙[Tekst + 1];
                int 새글 = tildele_Lagring(1, 앞길이 + TILBAKE_VALUE_lengd); if (FEIL) return;
                for (int 수 = 0; 수 < 앞길이; 수++) 힙[새글 + 2 + 수] = 힙[앞 + 2 + 수];
                for (int 수 = 0; 수 < TILBAKE_VALUE_lengd; 수++) 힙[새글 + 2 + 앞길이 + 수] = 힙[Tekst + 2 + 수];
                힙[Oppslagsverk + 2] = 새글; 넣기(Oppslagsverk, 2); return;
            }
        }
        feil_VALUE("unsupported library method");
    }
    static int ARRAY_felt(int Oppslagsverk, int senka_skrift_VALUE, int TYPE_VALUE) {
        if (!objekt_VALUE(Oppslagsverk, TYPE_VALUE)) return 0;
        if (senka_skrift_VALUE < 0 || senka_skrift_VALUE >= 힙[Oppslagsverk + 1]) { feil_VALUE("ArrayIndexOutOfBoundsException"); return 0; }
        return Oppslagsverk + 2 + senka_skrift_VALUE;
    }
    static void Utfør_kommando() {
        int 남음 = 500000;
        while (rute_INDEX >= 0 && !FEIL) {
            if (--남음 == 0) { feil_VALUE("instruction limit (500000)"); break; }
            int Køyr_2 = rute_plassere[rute_INDEX], VALUE = 명바();
            if (FEIL) break;
            if (VALUE == 0) continue;
            if (VALUE == 1) { 넣기(0, 2); continue; }
            if (VALUE >= 2 && VALUE <= 8) { 넣기(VALUE - 3, 1); continue; }
            if (VALUE == 16) { 넣기((byte)명바(), 1); continue; }
            if (VALUE == 17) { 넣기((short)명짧(), 1); continue; }
            if (VALUE == 18 || VALUE == 19) {
                int 수 = VALUE == 18 ? 명바() : 명짧();
                if (수 <= 0 || 수 >= konstant_COUNT) feil_VALUE("invalid ldc constant");
                else if (konstant_kode[수] == 3) 넣기(상가[수], 1);
                else if (konstant_kode[수] == 8) 넣기(konstant_SMS(상가[수]), 2);
                else feil_VALUE("unsupported ldc constant");
                continue;
            }
            if (VALUE == 21 || VALUE == 25) { 지역읽기(명바(), VALUE == 21 ? 1 : 2); continue; }
            if (VALUE >= 26 && VALUE <= 29) { 지역읽기(VALUE - 26, 1); continue; }
            if (VALUE >= 42 && VALUE <= 45) { 지역읽기(VALUE - 42, 2); continue; }
            if (VALUE == 54 || VALUE == 58) { skrive_lokal(명바(), VALUE == 54 ? 1 : 2); continue; }
            if (VALUE >= 59 && VALUE <= 62) { skrive_lokal(VALUE - 59, 1); continue; }
            if (VALUE >= 75 && VALUE <= 78) { skrive_lokal(VALUE - 75, 2); continue; }
            if (VALUE == 46 || VALUE == 50) {
                int senka_skrift_VALUE = 빼기(1), Oppslagsverk = 빼기(2), felt_oppføring = ARRAY_felt(Oppslagsverk, senka_skrift_VALUE, VALUE == 46 ? 2 : 3);
                if (!FEIL) 넣기(힙[felt_oppføring], VALUE == 46 ? 1 : 2); continue;
            }
            if (VALUE == 79 || VALUE == 83) {
                int vare_element = 빼기(VALUE == 79 ? 1 : 2), senka_skrift_VALUE = 빼기(1), Oppslagsverk = 빼기(2), felt_oppføring = ARRAY_felt(Oppslagsverk, senka_skrift_VALUE, VALUE == 79 ? 2 : 3);
                if (VALUE == 83 && vare_element != 0) objekt_VALUE(vare_element, 1);
                if (!FEIL) 힙[felt_oppføring] = vare_element; continue;
            }
            if (VALUE == 87) { 빼기(0); continue; }
            if (VALUE == 89) { int 가 = 빼기(0), TYPE_VALUE = levere_tilbake_TYPE; 넣기(가, TYPE_VALUE); 넣기(가, TYPE_VALUE); continue; }
            if (VALUE == 95) { int 가 = 빼기(0), 가형 = levere_tilbake_TYPE, 나 = 빼기(0), 나형 = levere_tilbake_TYPE; 넣기(가, 가형); 넣기(나, 나형); continue; }
            if (VALUE == 96 || VALUE == 100 || VALUE == 104 || VALUE == 108 || VALUE == 112 || VALUE == 120
                || VALUE == 122 || VALUE == 124 || VALUE == 126 || VALUE == 128 || VALUE == 130) {
                int 나 = 빼기(1), 가 = 빼기(1), forretningsmål = 0;
                if ((VALUE == 108 || VALUE == 112) && 나 == 0) { feil_VALUE("ArithmeticException: / by zero"); continue; }
                if (VALUE == 96) forretningsmål = 가 + 나;
                if (VALUE == 100) forretningsmål = 가 - 나;
                if (VALUE == 104) forretningsmål = 가 * 나;
                if (VALUE == 108) forretningsmål = 가 / 나;
                if (VALUE == 112) forretningsmål = 가 % 나;
                if (VALUE == 120) forretningsmål = 가 << 나;
                if (VALUE == 122) forretningsmål = 가 >> 나;
                if (VALUE == 124) forretningsmål = 가 >>> 나;
                if (VALUE == 126) forretningsmål = 가 & 나;
                if (VALUE == 128) forretningsmål = 가 | 나;
                if (VALUE == 130) forretningsmål = 가 ^ 나;
                넣기(forretningsmål, 1); continue;
            }
            if (VALUE == 116) { 넣기(-빼기(1), 1); continue; }
            if (VALUE == 132) {
                int lokal_område = 명바(), 증분 = (byte)명바(); 지역읽기(lokal_område, 1); 넣기(빼기(1) + 증분, 1); skrive_lokal(lokal_område, 1); continue;
            }
            if (VALUE >= 145 && VALUE <= 147) {
                int 수 = 빼기(1); 넣기(VALUE == 145 ? (byte)수 : VALUE == 146 ? (char)수 : (short)수, 1); continue;
            }
            if (VALUE >= 153 && VALUE <= 167 || VALUE == 198 || VALUE == 199) {
                int mål_VALUE = Køyr_2 + (short)명짧(); boolean 갈까 = VALUE == 167;
                if (VALUE >= 153 && VALUE <= 158) {
                    int 수 = 빼기(1); 갈까 = VALUE == 153 ? 수 == 0 : VALUE == 154 ? 수 != 0 : VALUE == 155 ? 수 < 0 : VALUE == 156 ? 수 >= 0 : VALUE == 157 ? 수 > 0 : 수 <= 0;
                } else if (VALUE >= 159 && VALUE <= 166) {
                    int 나 = 빼기(VALUE >= 165 ? 2 : 1), 가 = 빼기(VALUE >= 165 ? 2 : 1);
                    갈까 = VALUE == 159 || VALUE == 165 ? 가 == 나 : VALUE == 160 || VALUE == 166 ? 가 != 나 : VALUE == 161 ? 가 < 나 : VALUE == 162 ? 가 >= 나 : VALUE == 163 ? 가 > 나 : 가 <= 나;
                } else if (VALUE == 198 || VALUE == 199) { int 수 = 빼기(2); 갈까 = VALUE == 198 ? 수 == 0 : 수 != 0; }
                if (갈까) flytte_VALUE(mål_VALUE); continue;
            }
            if (VALUE == 172 || VALUE == 176 || VALUE == 177) { levere_tilbake_forretningsmål(VALUE == 172 ? 1 : VALUE == 176 ? 2 : 0); continue; }
            if (VALUE == 178) {
                int 수 = 명짧(); if (!sjekk_konstant(수, 9)) continue;
                if (!Word_SMS(time_namn_SMS(상가[수]), "java/lang/System") || !Word_SMS(Oppslagsverk_namn(konstant_SECOND_VALUE[수]), "out")
                    || !Word_SMS(Oppslagsverk_TYPE(konstant_SECOND_VALUE[수]), "Ljava/io/PrintStream;")) feil_VALUE("unsupported static field");
                else 넣기(-1, 2); continue;
            }
            if (VALUE == 182 || VALUE == 183 || VALUE == 184) { CALL_metode(명짧(), VALUE); continue; }
            if (VALUE == 187) {
                int Namn = time_namn_SMS(명짧());
                if (Word_SMS(Namn, "java/lang/StringBuilder")) 넣기(tildele_Lagring(4, 1), 2);
                else if (Word_SMS(Namn, "java/io/FileInputStream") || Word_SMS(Namn, "java/io/FileOutputStream")) {
                    int Oppslagsverk = tildele_Lagring(Word_SMS(Namn, "java/io/FileOutputStream") ? 6 : 5, 2);
                    if (!FEIL) { 힙[Oppslagsverk + 2] = -1; 넣기(Oppslagsverk, 2); }
                } else feil_VALUE("unsupported object construction");
                continue;
            }
            if (VALUE == 188 || VALUE == 189) {
                if (VALUE == 188) { if (명바() != 10) feil_VALUE("only int[] newarray is supported"); }
                else if (!Word_SMS(time_namn_SMS(명짧()), "java/lang/String")) feil_VALUE("only String[] anewarray is supported");
                int lengd_VALUE = 빼기(1); 넣기(tildele_Lagring(VALUE == 188 ? 2 : 3, lengd_VALUE), 2); continue;
            }
            if (VALUE == 190) {
                int Oppslagsverk = 빼기(2);
                if (Oppslagsverk < 1 || Oppslagsverk >= 힙끝 - 1 || (힙[Oppslagsverk] != 2 && 힙[Oppslagsverk] != 3)) feil_VALUE("null or invalid array");
                else 넣기(힙[Oppslagsverk + 1], 1); continue;
            }
            if (VALUE == 192) {
                int Namn = time_namn_SMS(명짧()), Oppslagsverk = 빼기(2);
                if (!Word_SMS(Namn, "java/lang/String")) feil_VALUE("unsupported checkcast");
                else if (Oppslagsverk != 0) objekt_VALUE(Oppslagsverk, 1);
                넣기(Oppslagsverk, 2); continue;
            }
            feil_VALUE("unsupported bytecode");
        }
    }
    public static int Køyr_2() {
        if (brukar.인수개수() == 1 && 자바도구.같음(brukar.Argument(0), "-version")) {
            brukar.Skriv("jkoros JVM 0.1 (class 45..52 subset; not OpenJDK)\n"); return 0;
        }
        if (brukar.인수개수() < 1) { brukar.Skriv("Usage: java CLASS [ARGS]\n"); return 2; }
        int lengd_VALUE = 자바도구.Namn(fil_namn_SMS, brukar.Argument(0));
        if (lengd_VALUE < 1 || lengd_VALUE > 57) { brukar.Skriv("java: invalid class name\n"); return 2; }
        fil_namn_SMS[lengd_VALUE] = '.'; fil_namn_SMS[lengd_VALUE + 1] = 'c'; fil_namn_SMS[lengd_VALUE + 2] = 'l'; fil_namn_SMS[lengd_VALUE + 3] = 'a'; fil_namn_SMS[lengd_VALUE + 4] = 's'; fil_namn_SMS[lengd_VALUE + 5] = 's';
        Storleik = brukar.파일읽기(fil_namn_SMS, Fil);
        if (Storleik < 0) { brukar.Skriv("java: cannot read class: "); 자바도구.수쓰기(Storleik); brukar.skrive_teikn_VALUE(10); return 1; }
        클래스읽기(); if (FEIL) return 1;
        int teikn_namn = konstant_SMS(time_namn);
        if (!FEIL && 힙[teikn_namn + 1] != lengd_VALUE) feil_VALUE("class name does not match file");
        for (int 수 = 0; 수 < lengd_VALUE && !FEIL; 수++) if (힙[teikn_namn + 2 + 수] != fil_namn_SMS[수]) feil_VALUE("class name does not match file");
        int oppføring_p_VALUE = -1;
        for (int 수 = 0; 수 < metode_COUNT; 수++) if (Word_SMS(metode_namn_SMS[수], "main") && Word_SMS(metode_TYPE[수], "([Ljava/lang/String;)V") && (metode_tilgang[수] & 9) == 9) oppføring_p_VALUE = 수;
        if (oppføring_p_VALUE < 0) feil_VALUE("public static void main(String[] args) required");
        if (FEIL) return 1;
        int Argument = tildele_Lagring(3, brukar.인수개수() - 1);
        for (int 수 = 1; 수 < brukar.인수개수() && !FEIL; 수++) 힙[Argument + 1 + 수] = vert_teikn(brukar.Argument(수));
        rute_INDEX = 0; rute_metode[0] = oppføring_p_VALUE; rute_plassere[0] = metode_START[oppføring_p_VALUE]; lokal_VALUE[0] = Argument; lokal_TYPE[0] = 2;
        Utfør_kommando(); return FEIL ? 1 : 0;
    }
}
