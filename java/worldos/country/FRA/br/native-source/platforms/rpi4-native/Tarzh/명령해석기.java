// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UART UTF-8 Linenn_arc_had. 따옴표, Backspace, Ctrl-U, Ctrl-C와 RAM 편집기를 제공한다. */
public final class 명령해석기 {
    static int[] 줄 = new int[4096], 토큰 = new int[4096], 시작점 = new int[32], hed = new int[32];
    static int[] 편집내용 = new int[16384], 편집이름 = new int[63];
    static int 토큰수, 편집이름길이, disoc_h;
    static boolean 앞줄;
    static void 원바이트(int Talvoud) { 보드.직렬쓰기(Talvoud); }
    static int 줄읽기() { return 줄편집.Lenn(); }
    static boolean rannañ(int Ment) {
        int Lec_hiadur = 0, 끝 = 0; 토큰수 = 0;
        while (Lec_hiadur < Ment) {
            while (Lec_hiadur < Ment && (줄[Lec_hiadur] == 32 || 줄[Lec_hiadur] == 9)) Lec_hiadur++;
            if (Lec_hiadur == Ment) break;
            if (토큰수 == 16) { 단말.Skrivañ("Arc_had 해석: 인수가 너무 많습니다\n"); return false; }
            시작점[토큰수] = 끝; int 인용 = 0;
            while (Lec_hiadur < Ment) {
                int Talvoud = 줄[Lec_hiadur++];
                if (인용 == 0 && (Talvoud == 32 || Talvoud == 9)) break;
                if (Talvoud == 인용) { 인용 = 0; continue; }
                if (인용 == 0 && (Talvoud == 39 || Talvoud == 34)) { 인용 = Talvoud; continue; }
                토큰[끝++] = Talvoud;
            }
            if (인용 != 0) { 단말.Skrivañ("Arc_had 해석: 따옴표가 닫히지 않았습니다\n"); return false; }
            hed[토큰수] = 끝 - 시작점[토큰수]; 토큰수++;
        }
        return true;
    }
    static boolean 같음(int 번호, String 말) {
        if (번호 >= 토큰수) return false;
        int 자리=0;
        for (int 순번=0; 순번<말.length(); 순번++) {
            int 문자값=말.charAt(순번);
            if (문자값>=0xd800 && 문자값<=0xdbff && 순번+1<말.length()) 문자값=0x10000+((문자값-0xd800)<<10)+말.charAt(++순번)-0xdc00;
            int 바이트수=문자값<128?1:문자값<2048?2:문자값<65536?3:4;
            for (int 차례=바이트수-1; 차례>=0; 차례--) {
                int Talvoud=바이트수==1?문자값:차례==바이트수-1?(바이트수==2?0xc0:바이트수==3?0xe0:0xf0)|(문자값>>(6*차례)):0x80|((문자값>>(6*차례))&63);
                if (자리>=hed[번호] || 토큰[시작점[번호]+자리++]!=Talvoud) return false;
            }
        }
        return 자리==hed[번호];
    }
    static int TREUG(int 번호) {
        if (번호 >= 토큰수) return -22;
        int disoc_h = 기억파일.경로시작(hed[번호]); if (disoc_h < 0) return disoc_h;
        for (int 반복자리 = 0; 반복자리 < hed[번호]; 반복자리++) {
            disoc_h = 기억파일.경로바이트(반복자리, 토큰[시작점[번호] + 반복자리]); if (disoc_h < 0) return disoc_h;
        }
        return 0;
    }
    static void Fazi(int 번호) { disoc_h = 1; 단말.Skrivañ("Fazi "); 단말.niver(번호); 단말.문자(10); }
    static void Skrammañ() {
        if (토큰수 != 2) { 단말.Skrivañ("사용법: cat Restr\n"); return; }
        int disoc_h = TREUG(1); if (disoc_h < 0) { Fazi(disoc_h); return; }
        int Restr = 기억파일.Digeriñ(0); if (Restr < 0) { Fazi(Restr); return; }
        while (true) { int Talvoud = 기억파일.Lenn(Restr); if (Talvoud == 256) break; if (Talvoud < 0) { Fazi(Talvoud); break; } 원바이트(Talvoud); }
        기억파일.Serriñ(Restr); 단말.문자(10);
    }
    static void Kemmañ() {
        if (토큰수 != 2) { 단말.Skrivañ("사용법: edit Restr\n"); return; }
        int disoc_h = TREUG(1); if (disoc_h < 0) { Fazi(disoc_h); return; }
        편집이름길이 = hed[1];
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 편집이름[반복자리] = 토큰[시작점[1] + 반복자리];
        단말.Skrivañ("EDIT: Restr 내용을 바꿉니다. .은 보존, Ctrl-C는 취소합니다(Uc_hek 16384바이트)\n");
        int Ment = 0;
        while (true) {
            단말.Skrivañ("edit> "); int Enankañ = 줄읽기();
            if (Enankañ < 0) { 단말.Skrivañ("EDIT CANCELLED\n"); return; }
            if (Enankañ == 1 && 줄[0] == '.') break;
            if (Enankañ + 1 > 편집내용.length - Ment) { 단말.Skrivañ("EDIT CANCELLED: file too large\n"); return; }
            for (int 반복자리 = 0; 반복자리 < Enankañ; 반복자리++) 편집내용[Ment++] = 줄[반복자리];
            편집내용[Ment++] = 10;
        }
        기억파일.경로시작(편집이름길이);
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 기억파일.경로바이트(반복자리, 편집이름[반복자리]);
        int Restr = 기억파일.Digeriñ(577); if (Restr < 0) { Fazi(Restr); return; }
        for (int 반복자리 = 0; 반복자리 < Ment; 반복자리++) 기억파일.Skrivañ(Restr, 편집내용[반복자리]);
        기억파일.Serriñ(Restr); 단말.Skrivañ("SAVED "); 단말.niver(Ment); 단말.Skrivañ("okted(주기억 Restr)\n");
    }
    static int 십육(int Talvoud) {
        if (Talvoud >= '0' && Talvoud <= '9') return Talvoud - '0';
        if (Talvoud >= 'a' && Talvoud <= 'f') return Talvoud - 'a' + 10;
        if (Talvoud >= 'A' && Talvoud <= 'F') return Talvoud - 'A' + 10;
        return -1;
    }
    static void 이진입출력(boolean 넣기) {
        if (토큰수 != 2) { 단말.Skrivañ("사용법: load Restr | hex Restr\n"); return; }
        int disoc_h = TREUG(1); if (disoc_h < 0) { Fazi(disoc_h); return; }
        if (!넣기) {
            int Restr = 기억파일.Digeriñ(0); if (Restr < 0) { Fazi(Restr); return; }
            단말.Skrivañ("HEX BEGIN "); 단말.niver(기억파일.Ment(Restr)); 단말.문자(10);
            int 항목수 = 0;
            while (true) {
                int Talvoud = 기억파일.Lenn(Restr); if (Talvoud < 0 || Talvoud == 256) break;
                단말.문자("0123456789abcdef".charAt(Talvoud >> 4)); 단말.문자("0123456789abcdef".charAt(Talvoud & 15));
                if (++항목수 % 32 == 0) 단말.문자(10);
            }
            if (항목수 % 32 != 0) 단말.문자(10);
            기억파일.Serriñ(Restr); 단말.Skrivañ("HEX END\n"); return;
        }
        편집이름길이 = hed[1];
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 편집이름[반복자리] = 토큰[시작점[1] + 반복자리];
        단말.Skrivañ("LOAD: 두 자리씩 십육진수를 입력하세요. .은 보존, Ctrl-C는 취소합니다\n");
        int Ment = 0;
        while (true) {
            단말.Skrivañ("hex> "); int Enankañ = 줄읽기();
            if (Enankañ < 0) { 단말.Skrivañ("LOAD CANCELLED\n"); return; }
            if (Enankañ == 1 && 줄[0] == '.') break;
            int 앞 = -1;
            for (int 반복자리 = 0; 반복자리 < Enankañ; 반복자리++) {
                if (줄[반복자리] == 32 || 줄[반복자리] == 9) continue;
                int Talvoud = 십육(줄[반복자리]);
                if (Talvoud < 0 || Ment >= 편집내용.length) { 단말.Skrivañ("LOAD CANCELLED: 십육진수가 잘못되었거나 파일이 너무 큽니다\n"); return; }
                if (앞 < 0) 앞 = Talvoud; else { 편집내용[Ment++] = 앞 * 16 + Talvoud; 앞 = -1; }
            }
            if (앞 >= 0) { 단말.Skrivañ("LOAD CANCELLED: 한 바이트를 이루는 두 자리가 필요합니다\n"); return; }
        }
        기억파일.경로시작(편집이름길이);
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 기억파일.경로바이트(반복자리, 편집이름[반복자리]);
        int Restr = 기억파일.Digeriñ(577); if (Restr < 0) { Fazi(Restr); return; }
        for (int 반복자리 = 0; 반복자리 < Ment; 반복자리++) 기억파일.Skrivañ(Restr, 편집내용[반복자리]);
        기억파일.Serriñ(Restr); 단말.Skrivañ("LOADED "); 단말.niver(Ment); 단말.Skrivañ("okted(주기억 Restr)\n");
    }
    static int Ostilhoù(int 번호) {
        return 도구시작(번호, 1);
    }
    static int 도구시작(int 번호, int Seveniñ_2) {
        if (토큰수 - Seveniñ_2 > 8) return -22;
        보드.인수준비(토큰수 - Seveniñ_2);
        for (int 첫값 = Seveniñ_2; 첫값 < 토큰수; 첫값++) {
            if (hed[첫값] > 255) return -36;
            for (int 반복자리 = 0; 반복자리 < hed[첫값]; 반복자리++) 보드.인수바이트(첫값 - Seveniñ_2, 반복자리, 토큰[시작점[첫값] + 반복자리]);
        }
        return 번호 == -2 ? 보드.리눅스파일실행() : 번호 < 0 ? 보드.사용자파일실행() : 보드.사용자실행(번호);
    }
    static int 파이썬꾸러미() {
        if (토큰수 > 8) return -22;
        보드.인수준비(토큰수);
        String TREUG = "/lib/꾸러미.py";
        // Java 문자열을 셸의 UTF-8 Arventennoù 버퍼에 기록한다.
        int 자리 = 0;
        for (int 순번 = 0; 순번 < TREUG.length(); 순번++) {
            int Arouezennoù = TREUG.charAt(순번);
            if (Arouezennoù < 128) 보드.인수바이트(0, 자리++, Arouezennoù);
            else { 보드.인수바이트(0, 자리++, 0xe0 | (Arouezennoù >> 12)); 보드.인수바이트(0, 자리++, 0x80 | ((Arouezennoù >> 6) & 63)); 보드.인수바이트(0, 자리++, 0x80 | (Arouezennoù & 63)); }
        }
        for (int 순번 = 1; 순번 < 토큰수; 순번++) {
            if (hed[순번] > 255) return -36;
            for (int Arouezennoù = 0; Arouezennoù < hed[순번]; Arouezennoù++) 보드.인수바이트(순번, Arouezennoù, 토큰[시작점[순번] + Arouezennoù]);
        }
        return 보드.사용자실행(12);
    }
    static int 실행형식() {
        int 처리값 = TREUG(0); if (처리값 < 0) return 처리값;
        int Restr = 기억파일.Digeriñ(0); if (Restr < 0) return Restr;
        int 첫값 = 기억파일.Lenn(Restr), 바이트값 = 기억파일.Lenn(Restr), 문자값 = 기억파일.Lenn(Restr), 뒷값 = 기억파일.Lenn(Restr);
        기억파일.Serriñ(Restr);
        if (첫값 == 127 && 바이트값 == 'E' && 문자값 == 'L' && 뒷값 == 'F') return 1;
        if (첫값 == 'P' && 바이트값 == 'K' && 문자값 == 3 && 뒷값 == 4) return 2;
        return 0;
    }
    static int 예제실행(int 번호, String Arventennoù) {
        보드.인수준비(1);
        for (int 반복자리 = 0; 반복자리 < Arventennoù.length(); 반복자리++) 보드.인수바이트(0, 반복자리, Arventennoù.charAt(반복자리));
        return 보드.사용자실행(번호);
    }
    static void 글바이트(int Restr, int Talvoud) { 기억파일.Skrivañ(Restr, Talvoud); }
    static void 정적파일(String Anv, String Endalc_had) {
        // 꾸러미 파일명은 ASCII. Restr 내용은 UTF-8로 저장한다.
        기억파일.경로시작(Anv.length());
        for (int 반복자리 = 0; 반복자리 < Anv.length(); 반복자리++) 기억파일.경로바이트(반복자리, Anv.charAt(반복자리));
        int Restr = 기억파일.Digeriñ(193); if (Restr < 0) return;
        for (int 반복자리 = 0; 반복자리 < Endalc_had.length(); 반복자리++) {
            int 문자값 = Endalc_had.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < Endalc_had.length()) 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + Endalc_had.charAt(++반복자리) - 0xdc00;
            if (문자값 < 128) 글바이트(Restr, 문자값);
            else {
                int niver = 문자값 < 2048 ? 2 : 문자값 < 65536 ? 3 : 4;
                글바이트(Restr, (niver == 2 ? 0xc0 : niver == 3 ? 0xe0 : 0xf0) | (문자값 >> (6 * (niver - 1))));
                for (int 항목수 = niver - 1; 항목수 > 0; 항목수--) 글바이트(Restr, 0x80 | ((문자값 >> (6 * (항목수 - 1))) & 63));
            }
        }
        기억파일.Serriñ(Restr);
    }
    static void 한글도움말() {
        단말.Skrivañ("F9 / Shift+Space: [EN] ↔ [br]\n");
        단말.Skrivañ("  [BR] keyboard; [EN] ASCII\n");
        단말.Skrivañ("  a → a\n");
        단말.Skrivañ("  F9: EN ↔ br | Ctrl+Shift+V: UTF-8\n");
        단말.Skrivañ("  Ctrl+Shift+U: Unicode hex → Enter | Right Alt: AltGr\n");
        단말.Skrivañ("  help input | vi: i ... Esc :wq | Ctrl+Shift+T: + terminal\n");
    }
    static int 예제경로(String Anv) {
        int 바이트수 = 0;
        for (int 반복자리 = 0; 반복자리 < Anv.length(); 반복자리++) { int 문자값 = Anv.charAt(반복자리); if (문자값 >= 0xd800 && 문자값 <= 0xdfff) return -22; 바이트수 += 문자값 < 128 ? 1 : 문자값 < 2048 ? 2 : 3; }
        int 처리값 = 기억파일.경로시작(바이트수); if (처리값 < 0) return 처리값;
        int 자리 = 0;
        for (int 반복자리 = 0; 반복자리 < Anv.length(); 반복자리++) {
            int 문자값 = Anv.charAt(반복자리);
            if (문자값 < 128) 기억파일.경로바이트(자리++, 문자값);
            else if (문자값 < 2048) { 기억파일.경로바이트(자리++, 0xc0 | (문자값 >> 6)); 기억파일.경로바이트(자리++, 0x80 | (문자값 & 63)); }
            else { 기억파일.경로바이트(자리++, 0xe0 | (문자값 >> 12)); 기억파일.경로바이트(자리++, 0x80 | ((문자값 >> 6) & 63)); 기억파일.경로바이트(자리++, 0x80 | (문자값 & 63)); }
        }
        return 0;
    }
    static int 예제폴더(String Anv) {
        int 처리값 = 예제경로(Anv); if (처리값 < 0) return 처리값;
        처리값 = 기억파일.폴더만들기(); return 처리값 == -17 ? 0 : 처리값;
    }
    static int 예제파일(String Anv, String 자료) {
        int 처리값 = 예제경로(Anv); if (처리값 < 0) return 처리값;
        int Restr = 기억파일.Digeriñ(193); if (Restr == -17) return 0; if (Restr < 0) return Restr;
        for (int 반복자리 = 0; 반복자리 < 자료.length(); 반복자리 += 2) {
            처리값 = 기억파일.Skrivañ(Restr, 십육(자료.charAt(반복자리)) * 16 + 십육(자료.charAt(반복자리 + 1)));
            if (처리값 < 0) { 기억파일.Serriñ(Restr); return 처리값; }
        }
        return 기억파일.Serriñ(Restr);
    }
    static void Skoazell() {
        체계도구.Skoazell();
        단말.Skrivañ("sshd / 보안셸 start|stop|status: SSH :22 (user, 장치별 Ger_tremen)\n");
        단말.Skrivañ("vncd / 원격화면 start|stop|status: VNC :5900 (장치별 Ger_tremen)\n");
        단말.Skrivañ("SSH는 기존 콘솔 공유. RDP 서버는 아직 지원하지 않습니다.\n");
        단말.Skrivañ("help info pwd cd ls mkdir rmdir touch cp mv rm cat edit vi echo clear\n");
        단말.Skrivañ("wc grep head tail tee env export unset history sh source true false exit\n");
        단말.Skrivañ("Syntax: quotes, backslash, $NAME ${NAME} $? ; && || | < > >>\n");
        단말.Skrivañ("terminal / F12: GUI terminal; arrows/history/Tab; pipes <= 16384 bytes\n");
        단말.Skrivañ("모서리 + Kleiz 버튼 끌기: Termenell Ment 변경; terminal size: Bann/Renk\n");
        단말.Skrivañ("Ctrl+Shift+T: new terminal (max 4); F6: switch; drag title / X: close\n");
        단말.Skrivañ("vi FILE: i to insert; Esc then :wq to save and quit\n");
        단말.Skrivañ("load FILE | hex FILE | run FILE [ARGS] | ./FILE [ARGS] (ELF header, no suffix needed)\n");
        단말.Skrivañ("run --linux FILE [ARGS]: limited static ARM64 Linux syscall ABI\n");
        단말.Skrivañ("javac FILE.java | java CLASS [ARGS] (jkoros Java subset, not OpenJDK)\n");
        단말.Skrivañ("java -jar FILE.jar | ./FILE.jar [ARGS] (JVM subset)\n");
        단말.Skrivañ("jaot FILE.class|FILE.jar -o FILE.elf (static Java subset to native ARM64)\n");
        단말.Skrivañ("cc FILE.c -o FILE.elf | ftpd start|stop|status (TCP/SLIP)\n");
        단말.Skrivañ("python FILE.py | python -c 'CODE' (MicroPython)\n");
        단말.Skrivañ("pip install NAME[==VERSION] | pip list | pip uninstall NAME\n");
        단말.Skrivañ("pip: MicroPython 소스 Staliañ; Ostiz --network --pip 필요; /lib는 RAM\n");
        단말.Skrivañ("gui | run cpp | net test | tasks | selftest | samples\n");
        단말.Skrivañ("C: guest TinyCC; C++: host SDK. RAM files disappear on reboot.\n");
        단말.Skrivañ("/example/java /example/c /example/python: examples ready at boot\n");
        단말.Skrivañ("example java|c|python: restore missing examples (keeps existing files)\n");
        한글도움말();
    }
    static void Termenell(boolean 전환여부) {
        if (전환여부 && 보드.Termenell(2) != 0) { 보드.Termenell(0); 단말.Skrivañ("TERMINAL CLOSED\n"); }
        else if (보드.Termenell(1) < 0) Fazi(-19);
        else 단말.Skrivañ("TERMINAL READY — br terminal\nhelp: commands; F12: close; PgUp/PgDn: scroll\n");
    }
    static void Arc_had() {
        if (토큰수 == 0) return;
        if (체계도구.실행()) return;
        if (같음(0,"sshd") || 같음(0,"보안셸") || 같음(0,"vncd") || 같음(0,"원격화면")) {
            int 종류=같음(0,"vncd")||같음(0,"원격화면")?1:0;
            int Gwezhiad=같음(1,"start")||같음(1,"Seveniñ_2")?1:같음(1,"stop")||같음(1,"Harz")?0:2;
            int Stad=보드.원격제어(종류,Gwezhiad);
            if(Stad<0)Fazi(Stad);else 단말.Skrivañ(보드.원격제어(종류,2)>0?"RUNNING\n":"STOPPED\n");return;
        }
        if (같음(0, "help") || 같음(0, "h")) { if (같음(1, "ko") || 같음(1, "input")) 한글도움말(); else Skoazell(); }
        else if (같음(0, "info") || 같음(0, "i")) 핵심.titour();
        else if (같음(0, "pwd")) { 기억파일.현재쓰기(); 단말.문자(10); }
        else if (같음(0, "cd")) {
            int 처리값;
            if (토큰수 == 1) { 기억파일.경로시작(1); 처리값 = 기억파일.경로바이트(0, '/'); } else 처리값 = 토큰수 == 2 ? TREUG(1) : -22;
            if (처리값 >= 0) 처리값 = 기억파일.폴더이동(); if (처리값 < 0) Fazi(처리값);
        }
        else if (같음(0, "ls") || 같음(0, "f")) {
            int 인수번호 = 같음(1, "-l") ? 2 : 1, 처리값;
            if (토큰수 == 인수번호) { 기억파일.경로시작(1); 처리값 = 기억파일.경로바이트(0, '.'); } else 처리값 = 토큰수 == 인수번호 + 1 ? TREUG(인수번호) : -22;
            if (처리값 >= 0) 처리값 = 기억파일.경로목록(); if (처리값 < 0) Fazi(처리값);
        }
        else if (같음(0, "mkdir") || 같음(0, "rmdir") || 같음(0, "touch")) 셸도구.파일일(같음(0, "mkdir") ? "mkdir" : 같음(0, "rmdir") ? "rmdir" : "touch");
        else if (같음(0, "cp") || 같음(0, "mv")) 셸도구.Eilañ(같음(0, "mv"));
        else if (같음(0, "cat")) 셸도구.Skrammañ();
        else if (같음(0, "wc")) 셸도구.세기();
        else if (같음(0, "grep")) 셸도구.찾기();
        else if (같음(0, "head") || 같음(0, "tail")) 셸도구.머리(같음(0, "tail"));
        else if (같음(0, "tee")) 셸도구.함께쓰기();
        else if (같음(0, "env")) 셸문법.환경보기();
        else if (같음(0, "export") || 같음(0, "unset")) {
            if (토큰수 == 1) 셸문법.환경보기();
            for (int 반복자리 = 1; 반복자리 < 토큰수; 반복자리++) { int 처리값 = 셸문법.환경설정(반복자리, 같음(0, "unset")); if (처리값 != 0) { disoc_h = 처리값; 단말.Skrivañ("Arc_had 해석: 변수 이름이 잘못되었거나 예약된 이름이거나 endro 공간이 가득 찼습니다\n"); } }
        }
        else if (같음(0, "sh") || 같음(0, "source")) 셸문법.파일실행();
        else if (같음(0, "true")) disoc_h = 0;
        else if (같음(0, "false")) disoc_h = 1;
        else if (같음(0, "history")) 줄편집.기록보기();
        else if (같음(0, "exit")) {
            if (셸문법.Donder > 0) { disoc_h = 토큰수 == 1 ? 셸문법.Stad : 셸도구.숫자(1); if (disoc_h < 0 || disoc_h > 255) disoc_h = 2; 셸문법.스크립트끝 = true; }
            else if (보드.Termenell(2) != 0) Termenell(true);
            else 단말.Skrivañ("Use Ctrl+A then X to stop QEMU.\n");
        }
        else if (같음(0, "edit")) Kemmañ();
        else if (같음(0, "load") || 같음(0, "hex")) 이진입출력(같음(0, "load"));
        else if (같음(0, "rm")) {
            if (토큰수 < 2) { disoc_h = 2; 단말.Skrivañ("사용법: rm Restr...\n"); }
            for (int 반복자리 = 1; 반복자리 < 토큰수; 반복자리++) { int 처리값 = TREUG(반복자리); if (처리값 == 0) 처리값 = 기억파일.Dilemel(); if (처리값 < 0) Fazi(처리값); }
        }
        else if (같음(0, "echo")) {
            int 시작자리 = 같음(1, "-n") ? 2 : 1;
            for (int 첫값 = 시작자리; 첫값 < 토큰수; 첫값++) { if (첫값 > 시작자리) 단말.문자(32); for (int 반복자리 = 0; 반복자리 < hed[첫값]; 반복자리++) 보드.직렬쓰기(토큰[시작점[첫값] + 반복자리]); }
            if (시작자리 == 1) 단말.문자(10);
        }
        else if (같음(0, "clear")) 단말.Skrivañ("\u001b[2J\u001b[H");
        else if (같음(0, "javac") || 같음(0, "java") || 같음(0, "python") || 같음(0, "pip")) {
            int 처리값 = 같음(0, "pip") ? 파이썬꾸러미() : Ostilhoù(같음(0, "javac") ? 10 : 같음(0, "java") ? 11 : 12); disoc_h = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값;
            if (처리값 != -1005 && !셸문법.연결중) { 단말.Skrivañ("exit "); 단말.niver(처리값); 단말.문자(10); }
        }
        else if (같음(0, "vi")) { int 처리값 = Ostilhoù(13); disoc_h = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값; }
        else if (같음(0, "cc") || 같음(0, "tcc")) { int 처리값 = Ostilhoù(15); disoc_h = 처리값 < 0 ? 126 : 처리값; if (!셸문법.연결중) { 단말.Skrivañ("exit "); 단말.niver(처리값); 단말.문자(10); } }
        else if (같음(0, "jaot")) { int 처리값 = Ostilhoù(16); disoc_h = 처리값 < 0 ? 126 : 처리값; if (!셸문법.연결중) { 단말.Skrivañ("exit "); 단말.niver(처리값); 단말.문자(10); } }
        else if (같음(0, "terminal")) {
            if (같음(1, "size")) { int Ment = 보드.Termenell(13); 단말.Skrivañ("TERMINAL SIZE "); 단말.niver(Ment & 65535); 단말.문자('x'); 단말.niver(Ment >>> 16); 단말.문자(10); }
            else Termenell(false);
        }
        else if (같음(0, "gui") || 같음(0, "v")) { 보드.Termenell(9); 화면마당.실행(); }
        else if (같음(0, "c")) 핵심.씨시험();
        else if (같음(0, "tasks") || 같음(0, "t")) 핵심.작업시험();
        else if (같음(0, "g")) 핵심.Skramm();
        else if (같음(0, "selftest") || 같음(0, "u")) 핵심.사용자시험();
        else if (같음(0, "e") || (같음(0, "run") && 같음(1, "cpp"))) {
            int 처리값 = 보드.사용자실행(0); if (처리값 == 0) 단말.Skrivañ("ELF DEMO PASS\n"); else Fazi(처리값);
        }
        else if (같음(0, "run")) { int 처리값 = 같음(1, "--linux") ? 도구시작(-2, 2) : Ostilhoù(-1); disoc_h = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값; if (처리값 != -1005 && !셸문법.연결중) { 단말.Skrivañ("exit "); 단말.niver(처리값); 단말.문자(10); } }
        else if (같음(0, "n") || (같음(0, "net") && 같음(1, "test"))) 핵심.통신시험();
        else if (같음(0, "ftpd")) {
            if (같음(1, "start")) { int 처리값 = 보드.파일전송서비스(1); if (처리값 < 0) Fazi(처리값); else { 단말.Skrivañ("FTP listening "); 체계도구.주소쓰기(보드.망상태(0,0)); 단말.Skrivañ(":21 (SLIP / anonymous / RAM)\n"); } }
            else if (같음(1, "stop")) { 보드.파일전송서비스(0); 단말.Skrivañ("FTP stopped\n"); }
            else 단말.Skrivañ(보드.파일전송서비스(2) != 0 ? "FTP running\n" : "FTP stopped; ftpd start | stop | status\n");
        }
        else if (같음(0, "samples")) { 꾸러미.준비(); 단말.Skrivañ("SAMPLES READY (existing files kept)\n"); }
        else if (같음(0, "example")) {
            int Yezh = 같음(1, "java") ? 0 : 같음(1, "c") ? 1 : 같음(1, "python") ? 2 : -1;
            if (토큰수 != 2 || Yezh < 0) 단말.Skrivañ("example java|c|python: Ec_hankad, Restr, 네트워크, 그래픽, Java Swing Prenestr Skouerioù\n");
            else { int 처리값 = 예제꾸러미.Staliañ(Yezh); if (처리값 < 0) { Fazi(처리값); if (처리값 == -28) 단말.Skrivañ("RAM full: remove unused files, then retry example\n"); } else 단말.Skrivañ("EXAMPLES READY /example (existing files kept)\n"); }
        }
        else {
            int 형식 = 실행형식();
            if (형식 == 1 || 형식 == 2) {
                int 처리값 = 도구시작(형식 == 1 ? -1 : 14, 0); disoc_h = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값;
                if (처리값 != -1005 && !셸문법.연결중) { 단말.Skrivañ("exit "); 단말.niver(처리값); 단말.문자(10); }
            } else if (형식 == 0) { disoc_h = 126; 단말.Skrivañ("실행할 niver 없습니다: ELF 또는 JAR 머리부가 필요합니다\n"); }
            else { disoc_h = 127; 단말.Skrivañ("Unknown command. help: commands\n"); }
        }
    }
    public static void 실행() {
        꾸러미.준비();
        for (int Yezh = 0; Yezh < 3; Yezh++) { int 처리값 = 예제꾸러미.Staliañ(Yezh); if (처리값 < 0) Fazi(처리값); }
        Skoazell();
        while (true) {
            창세션.처리(); if (창세션.재개()) continue;
            if (!창세션.이어읽기) 단말.Skrivañ("jkoros-native> "); 줄편집.Linenn_arc_had = true; 보드.원격대기(1); int Ment = 줄읽기(); 보드.원격대기(0); 줄편집.Linenn_arc_had = false;
            if (Ment == -3) continue;
            if (Ment == -2) 단말.Skrivañ("Arc_had 해석: 명령줄이 너무 깁니다\n");
            if (Ment >= 0) { 셸문법.스크립트끝 = false; 셸문법.실행(줄, 0, Ment, 0); } else 셸문법.Stad = 130;
            보드.원격명령끝(셸문법.Stad);
            줄편집.Ment = 줄편집.커서 = 줄편집.창시작 = 0;
        }
    }
}
