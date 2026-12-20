// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UART UTF-8 Komandlinio. 따옴표, Backspace, Ctrl-U, Ctrl-C와 RAM 편집기를 제공한다. */
public final class ŝelo {
    static int[] Linio = new int[4096], 토큰 = new int[4096], 시작점 = new int[32], longo = new int[32];
    static int[] 편집내용 = new int[16384], 편집이름 = new int[63];
    static int 토큰수, 편집이름길이, rezulto;
    static boolean 앞줄;
    static void 원바이트(int Valoro) { 보드.직렬쓰기(Valoro); }
    static int 줄읽기() { return 줄편집.Lego(); }
    static boolean 나누기(int Amplekso) {
        int pozicio = 0, 끝 = 0; 토큰수 = 0;
        while (pozicio < Amplekso) {
            while (pozicio < Amplekso && (Linio[pozicio] == 32 || Linio[pozicio] == 9)) pozicio++;
            if (pozicio == Amplekso) break;
            if (토큰수 == 16) { terminalo.Skribo("Komando 해석: 인수가 너무 많습니다\n"); return false; }
            시작점[토큰수] = 끝; int 인용 = 0;
            while (pozicio < Amplekso) {
                int Valoro = Linio[pozicio++];
                if (인용 == 0 && (Valoro == 32 || Valoro == 9)) break;
                if (Valoro == 인용) { 인용 = 0; continue; }
                if (인용 == 0 && (Valoro == 39 || Valoro == 34)) { 인용 = Valoro; continue; }
                토큰[끝++] = Valoro;
            }
            if (인용 != 0) { terminalo.Skribo("Komando 해석: 따옴표가 닫히지 않았습니다\n"); return false; }
            longo[토큰수] = 끝 - 시작점[토큰수]; 토큰수++;
        }
        return true;
    }
    static boolean 같음(int indekso, String 말) {
        if (indekso >= 토큰수) return false;
        int 자리=0;
        for (int 순번=0; 순번<말.length(); 순번++) {
            int 문자값=말.charAt(순번);
            if (문자값>=0xd800 && 문자값<=0xdbff && 순번+1<말.length()) 문자값=0x10000+((문자값-0xd800)<<10)+말.charAt(++순번)-0xdc00;
            int 바이트수=문자값<128?1:문자값<2048?2:문자값<65536?3:4;
            for (int 차례=바이트수-1; 차례>=0; 차례--) {
                int Valoro=바이트수==1?문자값:차례==바이트수-1?(바이트수==2?0xc0:바이트수==3?0xe0:0xf0)|(문자값>>(6*차례)):0x80|((문자값>>(6*차례))&63);
                if (자리>=longo[indekso] || 토큰[시작점[indekso]+자리++]!=Valoro) return false;
            }
        }
        return 자리==longo[indekso];
    }
    static int Vojo(int indekso) {
        if (indekso >= 토큰수) return -22;
        int rezulto = 기억파일.경로시작(longo[indekso]); if (rezulto < 0) return rezulto;
        for (int 반복자리 = 0; 반복자리 < longo[indekso]; 반복자리++) {
            rezulto = 기억파일.경로바이트(반복자리, 토큰[시작점[indekso] + 반복자리]); if (rezulto < 0) return rezulto;
        }
        return 0;
    }
    static void eraro(int indekso) { rezulto = 1; terminalo.Skribo("eraro "); terminalo.nombro(indekso); terminalo.문자(10); }
    static void Vido() {
        if (토큰수 != 2) { terminalo.Skribo("사용법: cat Dosiero\n"); return; }
        int rezulto = Vojo(1); if (rezulto < 0) { eraro(rezulto); return; }
        int Dosiero = 기억파일.Malfermu(0); if (Dosiero < 0) { eraro(Dosiero); return; }
        while (true) { int Valoro = 기억파일.Lego(Dosiero); if (Valoro == 256) break; if (Valoro < 0) { eraro(Valoro); break; } 원바이트(Valoro); }
        기억파일.Fermu(Dosiero); terminalo.문자(10);
    }
    static void Redakti() {
        if (토큰수 != 2) { terminalo.Skribo("사용법: edit Dosiero\n"); return; }
        int rezulto = Vojo(1); if (rezulto < 0) { eraro(rezulto); return; }
        편집이름길이 = longo[1];
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 편집이름[반복자리] = 토큰[시작점[1] + 반복자리];
        terminalo.Skribo("EDIT: Dosiero 내용을 바꿉니다. .은 보존, Ctrl-C는 취소합니다(Maximum 16384바이트)\n");
        int Amplekso = 0;
        while (true) {
            terminalo.Skribo("edit> "); int Enigo = 줄읽기();
            if (Enigo < 0) { terminalo.Skribo("EDIT CANCELLED\n"); return; }
            if (Enigo == 1 && Linio[0] == '.') break;
            if (Enigo + 1 > 편집내용.length - Amplekso) { terminalo.Skribo("EDIT CANCELLED: file too large\n"); return; }
            for (int 반복자리 = 0; 반복자리 < Enigo; 반복자리++) 편집내용[Amplekso++] = Linio[반복자리];
            편집내용[Amplekso++] = 10;
        }
        기억파일.경로시작(편집이름길이);
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 기억파일.경로바이트(반복자리, 편집이름[반복자리]);
        int Dosiero = 기억파일.Malfermu(577); if (Dosiero < 0) { eraro(Dosiero); return; }
        for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) 기억파일.Skribo(Dosiero, 편집내용[반복자리]);
        기억파일.Fermu(Dosiero); terminalo.Skribo("SAVED "); terminalo.nombro(Amplekso); terminalo.Skribo("bitoko(주기억 Dosiero)\n");
    }
    static int 십육(int Valoro) {
        if (Valoro >= '0' && Valoro <= '9') return Valoro - '0';
        if (Valoro >= 'a' && Valoro <= 'f') return Valoro - 'a' + 10;
        if (Valoro >= 'A' && Valoro <= 'F') return Valoro - 'A' + 10;
        return -1;
    }
    static void 이진입출력(boolean 넣기) {
        if (토큰수 != 2) { terminalo.Skribo("사용법: load Dosiero | hex Dosiero\n"); return; }
        int rezulto = Vojo(1); if (rezulto < 0) { eraro(rezulto); return; }
        if (!넣기) {
            int Dosiero = 기억파일.Malfermu(0); if (Dosiero < 0) { eraro(Dosiero); return; }
            terminalo.Skribo("HEX BEGIN "); terminalo.nombro(기억파일.Amplekso(Dosiero)); terminalo.문자(10);
            int 항목수 = 0;
            while (true) {
                int Valoro = 기억파일.Lego(Dosiero); if (Valoro < 0 || Valoro == 256) break;
                terminalo.문자("0123456789abcdef".charAt(Valoro >> 4)); terminalo.문자("0123456789abcdef".charAt(Valoro & 15));
                if (++항목수 % 32 == 0) terminalo.문자(10);
            }
            if (항목수 % 32 != 0) terminalo.문자(10);
            기억파일.Fermu(Dosiero); terminalo.Skribo("HEX END\n"); return;
        }
        편집이름길이 = longo[1];
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 편집이름[반복자리] = 토큰[시작점[1] + 반복자리];
        terminalo.Skribo("LOAD: 두 자리씩 십육진수를 입력하세요. .은 보존, Ctrl-C는 취소합니다\n");
        int Amplekso = 0;
        while (true) {
            terminalo.Skribo("hex> "); int Enigo = 줄읽기();
            if (Enigo < 0) { terminalo.Skribo("LOAD CANCELLED\n"); return; }
            if (Enigo == 1 && Linio[0] == '.') break;
            int 앞 = -1;
            for (int 반복자리 = 0; 반복자리 < Enigo; 반복자리++) {
                if (Linio[반복자리] == 32 || Linio[반복자리] == 9) continue;
                int Valoro = 십육(Linio[반복자리]);
                if (Valoro < 0 || Amplekso >= 편집내용.length) { terminalo.Skribo("LOAD CANCELLED: 십육진수가 잘못되었거나 파일이 너무 큽니다\n"); return; }
                if (앞 < 0) 앞 = Valoro; else { 편집내용[Amplekso++] = 앞 * 16 + Valoro; 앞 = -1; }
            }
            if (앞 >= 0) { terminalo.Skribo("LOAD CANCELLED: 한 바이트를 이루는 두 자리가 필요합니다\n"); return; }
        }
        기억파일.경로시작(편집이름길이);
        for (int 반복자리 = 0; 반복자리 < 편집이름길이; 반복자리++) 기억파일.경로바이트(반복자리, 편집이름[반복자리]);
        int Dosiero = 기억파일.Malfermu(577); if (Dosiero < 0) { eraro(Dosiero); return; }
        for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) 기억파일.Skribo(Dosiero, 편집내용[반복자리]);
        기억파일.Fermu(Dosiero); terminalo.Skribo("LOADED "); terminalo.nombro(Amplekso); terminalo.Skribo("bitoko(주기억 Dosiero)\n");
    }
    static int Iloj(int indekso) {
        return 도구시작(indekso, 1);
    }
    static int 도구시작(int indekso, int Ruli) {
        if (토큰수 - Ruli > 8) return -22;
        보드.인수준비(토큰수 - Ruli);
        for (int 첫값 = Ruli; 첫값 < 토큰수; 첫값++) {
            if (longo[첫값] > 255) return -36;
            for (int 반복자리 = 0; 반복자리 < longo[첫값]; 반복자리++) 보드.인수바이트(첫값 - Ruli, 반복자리, 토큰[시작점[첫값] + 반복자리]);
        }
        return indekso == -2 ? 보드.리눅스파일실행() : indekso < 0 ? 보드.사용자파일실행() : 보드.사용자실행(indekso);
    }
    static int 파이썬꾸러미() {
        if (토큰수 > 8) return -22;
        보드.인수준비(토큰수);
        String Vojo = "/lib/꾸러미.py";
        // Java 문자열을 셸의 UTF-8 Argumentoj 버퍼에 기록한다.
        int 자리 = 0;
        for (int 순번 = 0; 순번 < Vojo.length(); 순번++) {
            int signo = Vojo.charAt(순번);
            if (signo < 128) 보드.인수바이트(0, 자리++, signo);
            else { 보드.인수바이트(0, 자리++, 0xe0 | (signo >> 12)); 보드.인수바이트(0, 자리++, 0x80 | ((signo >> 6) & 63)); 보드.인수바이트(0, 자리++, 0x80 | (signo & 63)); }
        }
        for (int 순번 = 1; 순번 < 토큰수; 순번++) {
            if (longo[순번] > 255) return -36;
            for (int signo = 0; signo < longo[순번]; signo++) 보드.인수바이트(순번, signo, 토큰[시작점[순번] + signo]);
        }
        return 보드.사용자실행(12);
    }
    static int 실행형식() {
        int 처리값 = Vojo(0); if (처리값 < 0) return 처리값;
        int Dosiero = 기억파일.Malfermu(0); if (Dosiero < 0) return Dosiero;
        int 첫값 = 기억파일.Lego(Dosiero), 바이트값 = 기억파일.Lego(Dosiero), 문자값 = 기억파일.Lego(Dosiero), 뒷값 = 기억파일.Lego(Dosiero);
        기억파일.Fermu(Dosiero);
        if (첫값 == 127 && 바이트값 == 'E' && 문자값 == 'L' && 뒷값 == 'F') return 1;
        if (첫값 == 'P' && 바이트값 == 'K' && 문자값 == 3 && 뒷값 == 4) return 2;
        return 0;
    }
    static int 예제실행(int indekso, String Argumentoj) {
        보드.인수준비(1);
        for (int 반복자리 = 0; 반복자리 < Argumentoj.length(); 반복자리++) 보드.인수바이트(0, 반복자리, Argumentoj.charAt(반복자리));
        return 보드.사용자실행(indekso);
    }
    static void 글바이트(int Dosiero, int Valoro) { 기억파일.Skribo(Dosiero, Valoro); }
    static void 정적파일(String Nomo, String enhavo) {
        // 꾸러미 파일명은 ASCII. Dosiero 내용은 UTF-8로 저장한다.
        기억파일.경로시작(Nomo.length());
        for (int 반복자리 = 0; 반복자리 < Nomo.length(); 반복자리++) 기억파일.경로바이트(반복자리, Nomo.charAt(반복자리));
        int Dosiero = 기억파일.Malfermu(193); if (Dosiero < 0) return;
        for (int 반복자리 = 0; 반복자리 < enhavo.length(); 반복자리++) {
            int 문자값 = enhavo.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < enhavo.length()) 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + enhavo.charAt(++반복자리) - 0xdc00;
            if (문자값 < 128) 글바이트(Dosiero, 문자값);
            else {
                int nombro = 문자값 < 2048 ? 2 : 문자값 < 65536 ? 3 : 4;
                글바이트(Dosiero, (nombro == 2 ? 0xc0 : nombro == 3 ? 0xe0 : 0xf0) | (문자값 >> (6 * (nombro - 1))));
                for (int 항목수 = nombro - 1; 항목수 > 0; 항목수--) 글바이트(Dosiero, 0x80 | ((문자값 >> (6 * (항목수 - 1))) & 63));
            }
        }
        기억파일.Fermu(Dosiero);
    }
    static void 한글도움말() {
        terminalo.Skribo("F9 / Shift+Space: [EN] ↔ [eo]\n");
        terminalo.Skribo("  [EO] keyboard; [EN] ASCII\n");
        terminalo.Skribo("  a → a\n");
        terminalo.Skribo("  F9: EN ↔ eo | Ctrl+Shift+V: UTF-8\n");
        terminalo.Skribo("  Ctrl+Shift+U: Unicode hex → Enter | Right Alt: AltGr\n");
        terminalo.Skribo("  help input | vi: i ... Esc :wq | Ctrl+Shift+T: + terminal\n");
    }
    static int 예제경로(String Nomo) {
        int 바이트수 = 0;
        for (int 반복자리 = 0; 반복자리 < Nomo.length(); 반복자리++) { int 문자값 = Nomo.charAt(반복자리); if (문자값 >= 0xd800 && 문자값 <= 0xdfff) return -22; 바이트수 += 문자값 < 128 ? 1 : 문자값 < 2048 ? 2 : 3; }
        int 처리값 = 기억파일.경로시작(바이트수); if (처리값 < 0) return 처리값;
        int 자리 = 0;
        for (int 반복자리 = 0; 반복자리 < Nomo.length(); 반복자리++) {
            int 문자값 = Nomo.charAt(반복자리);
            if (문자값 < 128) 기억파일.경로바이트(자리++, 문자값);
            else if (문자값 < 2048) { 기억파일.경로바이트(자리++, 0xc0 | (문자값 >> 6)); 기억파일.경로바이트(자리++, 0x80 | (문자값 & 63)); }
            else { 기억파일.경로바이트(자리++, 0xe0 | (문자값 >> 12)); 기억파일.경로바이트(자리++, 0x80 | ((문자값 >> 6) & 63)); 기억파일.경로바이트(자리++, 0x80 | (문자값 & 63)); }
        }
        return 0;
    }
    static int 예제폴더(String Nomo) {
        int 처리값 = 예제경로(Nomo); if (처리값 < 0) return 처리값;
        처리값 = 기억파일.폴더만들기(); return 처리값 == -17 ? 0 : 처리값;
    }
    static int 예제파일(String Nomo, String datumo) {
        int 처리값 = 예제경로(Nomo); if (처리값 < 0) return 처리값;
        int Dosiero = 기억파일.Malfermu(193); if (Dosiero == -17) return 0; if (Dosiero < 0) return Dosiero;
        for (int 반복자리 = 0; 반복자리 < datumo.length(); 반복자리 += 2) {
            처리값 = 기억파일.Skribo(Dosiero, 십육(datumo.charAt(반복자리)) * 16 + 십육(datumo.charAt(반복자리 + 1)));
            if (처리값 < 0) { 기억파일.Fermu(Dosiero); return 처리값; }
        }
        return 기억파일.Fermu(Dosiero);
    }
    static void Helpo() {
        체계도구.Helpo();
        terminalo.Skribo("sshd / 보안셸 start|stop|status: SSH :22 (user, 장치별 Pasvorto)\n");
        terminalo.Skribo("vncd / 원격화면 start|stop|status: VNC :5900 (장치별 Pasvorto)\n");
        terminalo.Skribo("SSH는 기존 콘솔 공유. RDP 서버는 아직 지원하지 않습니다.\n");
        terminalo.Skribo("help info pwd cd ls mkdir rmdir touch cp mv rm cat edit vi echo clear\n");
        terminalo.Skribo("wc grep head tail tee env export unset history sh source true false exit\n");
        terminalo.Skribo("Syntax: quotes, backslash, $NAME ${NAME} $? ; && || | < > >>\n");
        terminalo.Skribo("terminal / F12: GUI terminal; arrows/history/Tab; pipes <= 16384 bytes\n");
        terminalo.Skribo("모서리 + maldekstra 버튼 끌기: Terminalo Amplekso 변경; terminal size: kolumno/horizontalo\n");
        terminalo.Skribo("Ctrl+Shift+T: new terminal (max 4); F6: switch; drag title / X: close\n");
        terminalo.Skribo("vi FILE: i to insert; Esc then :wq to save and quit\n");
        terminalo.Skribo("load FILE | hex FILE | run FILE [ARGS] | ./FILE [ARGS] (ELF header, no suffix needed)\n");
        terminalo.Skribo("run --linux FILE [ARGS]: limited static ARM64 Linux syscall ABI\n");
        terminalo.Skribo("javac FILE.java | java CLASS [ARGS] (jkoros Java subset, not OpenJDK)\n");
        terminalo.Skribo("java -jar FILE.jar | ./FILE.jar [ARGS] (JVM subset)\n");
        terminalo.Skribo("jaot FILE.class|FILE.jar -o FILE.elf (static Java subset to native ARM64)\n");
        terminalo.Skribo("cc FILE.c -o FILE.elf | ftpd start|stop|status (TCP/SLIP)\n");
        terminalo.Skribo("python FILE.py | python -c 'CODE' (MicroPython)\n");
        terminalo.Skribo("pip install NAME[==VERSION] | pip list | pip uninstall NAME\n");
        terminalo.Skribo("pip: MicroPython 소스 Instali; servilo --network --pip 필요; /lib는 RAM\n");
        terminalo.Skribo("gui | run cpp | net test | tasks | selftest | samples\n");
        terminalo.Skribo("C: guest TinyCC; C++: host SDK. RAM files disappear on reboot.\n");
        terminalo.Skribo("/example/java /example/c /example/python: examples ready at boot\n");
        terminalo.Skribo("example java|c|python: restore missing examples (keeps existing files)\n");
        한글도움말();
    }
    static void Terminalo(boolean 전환여부) {
        if (전환여부 && 보드.Terminalo(2) != 0) { 보드.Terminalo(0); terminalo.Skribo("TERMINAL CLOSED\n"); }
        else if (보드.Terminalo(1) < 0) eraro(-19);
        else terminalo.Skribo("TERMINAL READY — eo terminal\nhelp: commands; F12: close; PgUp/PgDn: scroll\n");
    }
    static void Komando() {
        if (토큰수 == 0) return;
        if (체계도구.실행()) return;
        if (같음(0,"sshd") || 같음(0,"보안셸") || 같음(0,"vncd") || 같음(0,"원격화면")) {
            int 종류=같음(0,"vncd")||같음(0,"원격화면")?1:0;
            int Ago=같음(1,"start")||같음(1,"Ruli")?1:같음(1,"stop")||같음(1,"Halti")?0:2;
            int Stato=보드.원격제어(종류,Ago);
            if(Stato<0)eraro(Stato);else terminalo.Skribo(보드.원격제어(종류,2)>0?"RUNNING\n":"STOPPED\n");return;
        }
        if (같음(0, "help") || 같음(0, "h")) { if (같음(1, "ko") || 같음(1, "input")) 한글도움말(); else Helpo(); }
        else if (같음(0, "info") || 같음(0, "i")) 핵심.정보();
        else if (같음(0, "pwd")) { 기억파일.현재쓰기(); terminalo.문자(10); }
        else if (같음(0, "cd")) {
            int 처리값;
            if (토큰수 == 1) { 기억파일.경로시작(1); 처리값 = 기억파일.경로바이트(0, '/'); } else 처리값 = 토큰수 == 2 ? Vojo(1) : -22;
            if (처리값 >= 0) 처리값 = 기억파일.폴더이동(); if (처리값 < 0) eraro(처리값);
        }
        else if (같음(0, "ls") || 같음(0, "f")) {
            int 인수번호 = 같음(1, "-l") ? 2 : 1, 처리값;
            if (토큰수 == 인수번호) { 기억파일.경로시작(1); 처리값 = 기억파일.경로바이트(0, '.'); } else 처리값 = 토큰수 == 인수번호 + 1 ? Vojo(인수번호) : -22;
            if (처리값 >= 0) 처리값 = 기억파일.경로목록(); if (처리값 < 0) eraro(처리값);
        }
        else if (같음(0, "mkdir") || 같음(0, "rmdir") || 같음(0, "touch")) 셸도구.파일일(같음(0, "mkdir") ? "mkdir" : 같음(0, "rmdir") ? "rmdir" : "touch");
        else if (같음(0, "cp") || 같음(0, "mv")) 셸도구.Kopii(같음(0, "mv"));
        else if (같음(0, "cat")) 셸도구.Vido();
        else if (같음(0, "wc")) 셸도구.세기();
        else if (같음(0, "grep")) 셸도구.찾기();
        else if (같음(0, "head") || 같음(0, "tail")) 셸도구.머리(같음(0, "tail"));
        else if (같음(0, "tee")) 셸도구.함께쓰기();
        else if (같음(0, "env")) 셸문법.환경보기();
        else if (같음(0, "export") || 같음(0, "unset")) {
            if (토큰수 == 1) 셸문법.환경보기();
            for (int 반복자리 = 1; 반복자리 < 토큰수; 반복자리++) { int 처리값 = 셸문법.환경설정(반복자리, 같음(0, "unset")); if (처리값 != 0) { rezulto = 처리값; terminalo.Skribo("Komando 해석: Variabloj 이름이 잘못되었거나 예약된 이름이거나 Medio 공간이 가득 찼습니다\n"); } }
        }
        else if (같음(0, "sh") || 같음(0, "source")) 셸문법.파일실행();
        else if (같음(0, "true")) rezulto = 0;
        else if (같음(0, "false")) rezulto = 1;
        else if (같음(0, "history")) 줄편집.기록보기();
        else if (같음(0, "exit")) {
            if (셸문법.Profundo > 0) { rezulto = 토큰수 == 1 ? 셸문법.Stato : 셸도구.숫자(1); if (rezulto < 0 || rezulto > 255) rezulto = 2; 셸문법.스크립트끝 = true; }
            else if (보드.Terminalo(2) != 0) Terminalo(true);
            else terminalo.Skribo("Use Ctrl+A then X to stop QEMU.\n");
        }
        else if (같음(0, "edit")) Redakti();
        else if (같음(0, "load") || 같음(0, "hex")) 이진입출력(같음(0, "load"));
        else if (같음(0, "rm")) {
            if (토큰수 < 2) { rezulto = 2; terminalo.Skribo("사용법: rm Dosiero...\n"); }
            for (int 반복자리 = 1; 반복자리 < 토큰수; 반복자리++) { int 처리값 = Vojo(반복자리); if (처리값 == 0) 처리값 = 기억파일.Forigi(); if (처리값 < 0) eraro(처리값); }
        }
        else if (같음(0, "echo")) {
            int 시작자리 = 같음(1, "-n") ? 2 : 1;
            for (int 첫값 = 시작자리; 첫값 < 토큰수; 첫값++) { if (첫값 > 시작자리) terminalo.문자(32); for (int 반복자리 = 0; 반복자리 < longo[첫값]; 반복자리++) 보드.직렬쓰기(토큰[시작점[첫값] + 반복자리]); }
            if (시작자리 == 1) terminalo.문자(10);
        }
        else if (같음(0, "clear")) terminalo.Skribo("\u001b[2J\u001b[H");
        else if (같음(0, "javac") || 같음(0, "java") || 같음(0, "python") || 같음(0, "pip")) {
            int 처리값 = 같음(0, "pip") ? 파이썬꾸러미() : Iloj(같음(0, "javac") ? 10 : 같음(0, "java") ? 11 : 12); rezulto = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값;
            if (처리값 != -1005 && !셸문법.연결중) { terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); }
        }
        else if (같음(0, "vi")) { int 처리값 = Iloj(13); rezulto = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값; }
        else if (같음(0, "cc") || 같음(0, "tcc")) { int 처리값 = Iloj(15); rezulto = 처리값 < 0 ? 126 : 처리값; if (!셸문법.연결중) { terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); } }
        else if (같음(0, "jaot")) { int 처리값 = Iloj(16); rezulto = 처리값 < 0 ? 126 : 처리값; if (!셸문법.연결중) { terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); } }
        else if (같음(0, "terminal")) {
            if (같음(1, "size")) { int Amplekso = 보드.Terminalo(13); terminalo.Skribo("TERMINAL SIZE "); terminalo.nombro(Amplekso & 65535); terminalo.문자('x'); terminalo.nombro(Amplekso >>> 16); terminalo.문자(10); }
            else Terminalo(false);
        }
        else if (같음(0, "gui") || 같음(0, "v")) { 보드.Terminalo(9); 화면마당.실행(); }
        else if (같음(0, "c")) 핵심.씨시험();
        else if (같음(0, "tasks") || 같음(0, "t")) 핵심.작업시험();
        else if (같음(0, "g")) 핵심.ekrano();
        else if (같음(0, "selftest") || 같음(0, "u")) 핵심.사용자시험();
        else if (같음(0, "e") || (같음(0, "run") && 같음(1, "cpp"))) {
            int 처리값 = 보드.사용자실행(0); if (처리값 == 0) terminalo.Skribo("ELF DEMO PASS\n"); else eraro(처리값);
        }
        else if (같음(0, "run")) { int 처리값 = 같음(1, "--linux") ? 도구시작(-2, 2) : Iloj(-1); rezulto = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값; if (처리값 != -1005 && !셸문법.연결중) { terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); } }
        else if (같음(0, "n") || (같음(0, "net") && 같음(1, "test"))) 핵심.통신시험();
        else if (같음(0, "ftpd")) {
            if (같음(1, "start")) { int 처리값 = 보드.파일전송서비스(1); if (처리값 < 0) eraro(처리값); else { terminalo.Skribo("FTP listening "); 체계도구.주소쓰기(보드.망상태(0,0)); terminalo.Skribo(":21 (SLIP / anonymous / RAM)\n"); } }
            else if (같음(1, "stop")) { 보드.파일전송서비스(0); terminalo.Skribo("FTP stopped\n"); }
            else terminalo.Skribo(보드.파일전송서비스(2) != 0 ? "FTP running\n" : "FTP stopped; ftpd start | stop | status\n");
        }
        else if (같음(0, "samples")) { 꾸러미.준비(); terminalo.Skribo("SAMPLES READY (existing files kept)\n"); }
        else if (같음(0, "example")) {
            int Lingvo = 같음(1, "java") ? 0 : 같음(1, "c") ? 1 : 같음(1, "python") ? 2 : -1;
            if (토큰수 != 2 || Lingvo < 0) terminalo.Skribo("example java|c|python: Eligo, Dosiero, komputila_reto, 그래픽, Java Swing Fenestro ekzemplo\n");
            else { int 처리값 = 예제꾸러미.Instali(Lingvo); if (처리값 < 0) { eraro(처리값); if (처리값 == -28) terminalo.Skribo("RAM full: remove unused files, then retry example\n"); } else terminalo.Skribo("EXAMPLES READY /example (existing files kept)\n"); }
        }
        else {
            int 형식 = 실행형식();
            if (형식 == 1 || 형식 == 2) {
                int 처리값 = 도구시작(형식 == 1 ? -1 : 14, 0); rezulto = 처리값 == -1005 ? -1005 : 처리값 < 0 ? 126 : 처리값;
                if (처리값 != -1005 && !셸문법.연결중) { terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); }
            } else if (형식 == 0) { rezulto = 126; terminalo.Skribo("실행할 nombro 없습니다: ELF 또는 JAR 머리부가 필요합니다\n"); }
            else { rezulto = 127; terminalo.Skribo("Unknown command. help: commands\n"); }
        }
    }
    public static void 실행() {
        꾸러미.준비();
        for (int Lingvo = 0; Lingvo < 3; Lingvo++) { int 처리값 = 예제꾸러미.Instali(Lingvo); if (처리값 < 0) eraro(처리값); }
        Helpo();
        while (true) {
            창세션.처리(); if (창세션.재개()) continue;
            if (!창세션.이어읽기) terminalo.Skribo("jkoros-native> "); 줄편집.Komandlinio = true; 보드.원격대기(1); int Amplekso = 줄읽기(); 보드.원격대기(0); 줄편집.Komandlinio = false;
            if (Amplekso == -3) continue;
            if (Amplekso == -2) terminalo.Skribo("Komando 해석: 명령줄이 너무 깁니다\n");
            if (Amplekso >= 0) { 셸문법.스크립트끝 = false; 셸문법.실행(Linio, 0, Amplekso, 0); } else 셸문법.Stato = 130;
            보드.원격명령끝(셸문법.Stato);
            줄편집.Amplekso = 줄편집.Kursoro = 줄편집.창시작 = 0;
        }
    }
}
