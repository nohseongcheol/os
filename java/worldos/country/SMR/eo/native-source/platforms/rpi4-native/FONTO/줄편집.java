// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UTF-8 bitoko 경계를 지키는 삽입/삭제, 방향키, Komando 기록, Tab 완성. */
public final class 줄편집 {
    static boolean Komandlinio;
    static int[] 기록 = new int[16 * 1024], 기록길이 = new int[16], 저장 = new int[4096], kandidato = new int[64];
    static int 기록수, 기록끝, 탐색, 저장길이, Amplekso, Kursoro, 후보수, 후보길이, 창시작;
    static boolean 가로보기;
    static String 명령들 = "help info pwd cd ls mkdir rmdir touch cp mv rm cat edit load hex echo clear wc grep head tail tee env export unset history sh source true false exit terminal gui vi javac java python pip jaot cc tcc ftpd sshd vncd 보안셸 원격화면 run samples example tasks selftest ipconfig ip ifconfig ping route netstat ss ps top free df uptime poweroff";
    static int[] 명령후보 = new int[128];
    static void 명령후보넣기(String listo, int 시작자리, int 끝자리, int 입력길이) {
        int 바이트수=0;
        for(int 자리=시작자리;자리<끝자리;자리++) {
            int 문자값=listo.charAt(자리);
            if(문자값>=0xd800 && 문자값<=0xdbff && 자리+1<끝자리)문자값=0x10000+((문자값-0xd800)<<10)+listo.charAt(++자리)-0xdc00;
            int nombro=문자값<128?1:문자값<2048?2:문자값<65536?3:4;
            if(바이트수+nombro>62)return;
            for(int 차례=nombro-1;차례>=0;차례--)명령후보[바이트수++]=nombro==1?문자값:차례==nombro-1?(nombro==2?0xc0:nombro==3?0xe0:0xf0)|(문자값>>(6*차례)):0x80|((문자값>>(6*차례))&63);
        }
        if(바이트수<입력길이)return;
        for(int 자리=0;자리<입력길이;자리++)if(명령후보[자리]!=ŝelo.Linio[자리])return;
        후보수++;후보길이=바이트수+1;
        for(int 자리=0;자리<바이트수;자리++)kandidato[자리]=명령후보[자리];kandidato[바이트수]=' ';
    }
    static int 앞(int 읽는자리) { if (읽는자리 > 0) { 읽는자리--; while (읽는자리 > 0 && (ŝelo.Linio[읽는자리] & 192) == 128) 읽는자리--; } return 읽는자리; }
    static int 뒤(int 읽는자리) { if (읽는자리 < Amplekso) { 읽는자리++; while (읽는자리 < Amplekso && (ŝelo.Linio[읽는자리] & 192) == 128) 읽는자리++; } return 읽는자리; }
    static int 폭(int 시작자리, int 목적자리) {
        int 글칸수 = 0;
        for (int 반복자리 = 시작자리; 반복자리 < 목적자리; 반복자리++) { int 바이트값 = ŝelo.Linio[반복자리]; if ((바이트값 & 192) == 128) continue; 글칸수 += 바이트값 >= 196 ? 2 : 1; }
        return 글칸수;
    }
    static void 다시() {
        terminalo.Skribo("\r\u001b[2K");
        terminalo.Skribo(Komandlinio ? "jkoros-native> " : "edit> ");
        보이는줄();
    }
    // 한 물리 Linio 안에서 좌우로 이동한다. 긴 명령의 재표시가 위쪽 출력을 지우지 않는다.
    static int 보이는폭() { int 열수 = 보드.Terminalo(13) & 65535; return 열수 - (Komandlinio ? 18 : 9); }
    static void 보이는줄() {
        if (Kursoro < 창시작) 창시작 = Kursoro;
        while (폭(창시작, Kursoro) > 보이는폭()) 창시작 = 뒤(창시작);
        int 끝자리 = 창시작;
        while (끝자리 < Amplekso && 폭(창시작, 뒤(끝자리)) <= 보이는폭()) 끝자리 = 뒤(끝자리);
        terminalo.Skribo("\r\u001b["); terminalo.nombro(Komandlinio ? 16 : 7); terminalo.Skribo("G\u001b[K");
        if (창시작 > 0) terminalo.문자('<');
        for (int 반복자리 = 창시작; 반복자리 < 끝자리; 반복자리++) 보드.직렬쓰기(ŝelo.Linio[반복자리]);
        terminalo.문자(끝자리 < Amplekso ? '>' : ' ');
        terminalo.Skribo("\u001b["); terminalo.nombro(폭(Kursoro, 끝자리) + 1); terminalo.문자('D');
        가로보기 = 창시작 > 0 || 끝자리 < Amplekso || 폭(0, Amplekso) > 보이는폭();
    }
    static void 기록넣기() {
        if (!Komandlinio || Amplekso == 0 || Amplekso > 1024) return;
        if (기록수 > 0) {
            int 마지막자리 = (기록끝 + 15) % 16; boolean 같은여부 = 기록길이[마지막자리] == Amplekso;
            for (int 반복자리 = 0; 같은여부 && 반복자리 < Amplekso; 반복자리++) if (기록[마지막자리 * 1024 + 반복자리] != ŝelo.Linio[반복자리]) 같은여부 = false;
            if (같은여부) return;
        }
        기록길이[기록끝] = Amplekso; for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) 기록[기록끝 * 1024 + 반복자리] = ŝelo.Linio[반복자리];
        기록끝 = (기록끝 + 1) % 16; if (기록수 < 16) 기록수++;
    }
    static void 기록이동(int 변화량) {
        if (!Komandlinio) return;
        if (탐색 == 0 && 변화량 > 0) { 저장길이 = Amplekso; for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) 저장[반복자리] = ŝelo.Linio[반복자리]; }
        int 다음자리 = 탐색 + 변화량; if (다음자리 < 0 || 다음자리 > 기록수) return; 탐색 = 다음자리;
        if (탐색 == 0) { Amplekso = 저장길이; for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) ŝelo.Linio[반복자리] = 저장[반복자리]; }
        else { int 보관칸 = (기록끝 + 16 - 탐색) % 16; Amplekso = 기록길이[보관칸]; for (int 반복자리 = 0; 반복자리 < Amplekso; 반복자리++) ŝelo.Linio[반복자리] = 기록[보관칸 * 1024 + 반복자리]; }
        Kursoro = Amplekso; 다시();
    }
    static void 기록보기() {
        for (int 항목수 = 0; 항목수 < 기록수; 항목수++) {
            int 보관칸 = (기록끝 + 16 - 기록수 + 항목수) % 16; terminalo.nombro(항목수 + 1); terminalo.Skribo("  ");
            for (int 반복자리 = 0; 반복자리 < 기록길이[보관칸]; 반복자리++) 보드.직렬쓰기(기록[보관칸 * 1024 + 반복자리]); terminalo.문자(10);
        }
    }
    static void 후보넣기(int[] 자료배열, int 시작자리, int 항목수, int 접두말, int 총수, boolean 폴더번호) {
        if (항목수 < 총수 || 항목수 > 62) return;
        for (int 반복자리 = 0; 반복자리 < 총수; 반복자리++) if (자료배열[시작자리 + 반복자리] != ŝelo.Linio[접두말 + 반복자리]) return;
        후보수++; 후보길이 = 항목수 + 1;
        for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) kandidato[반복자리] = 자료배열[시작자리 + 반복자리]; kandidato[항목수] = 폴더번호 ? '/' : ' ';
    }
    static void 완성() {
        if (!Komandlinio || Kursoro != Amplekso) return;
        int 시작점 = Amplekso; while (시작점 > 0 && ŝelo.Linio[시작점 - 1] != ' ') 시작점--;
        for (int 반복자리 = 시작점; 반복자리 < Amplekso; 반복자리++) if (ŝelo.Linio[반복자리] == '/' || ŝelo.Linio[반복자리] == '"' || ŝelo.Linio[반복자리] == 39 || ŝelo.Linio[반복자리] == '\\') return;
        후보수 = 0; int 항목수 = Amplekso - 시작점;
        if (시작점 == 0) {
            for(int 목록번호=0;목록번호<2;목록번호++) {
                String listo=목록번호==0?명령들:관리명령.완성어();
                int 읽는자리=0;
                while(읽는자리<listo.length()) {
                    int 끝자리=읽는자리;while(끝자리<listo.length() && listo.charAt(끝자리)!=' ')끝자리++;
                    명령후보넣기(listo,읽는자리,끝자리,항목수);읽는자리=끝자리+1;
                }
            }
        } else {
            기억파일.경로시작(1); 기억파일.경로바이트(0, '.'); 기억파일.정규화();
            for (int 반복자리 = 0; 반복자리 < 기억파일.파일수; 반복자리++) {
                int 시작자리 = 기억파일.항목시작(기억파일.Nomo, 반복자리 * 64, 기억파일.이름길이[반복자리]);
                if (시작자리 >= 0) 후보넣기(기억파일.Nomo, 반복자리 * 64 + 시작자리, 기억파일.이름길이[반복자리] - 시작자리, 시작점, 항목수, false);
            }
            for (int 반복자리 = 0; 반복자리 < 16; 반복자리++) {
                int 시작자리 = 기억파일.항목시작(기억파일.폴더이름, 반복자리 * 64, 기억파일.폴더길이[반복자리]);
                if (시작자리 >= 0) 후보넣기(기억파일.폴더이름, 반복자리 * 64 + 시작자리, 기억파일.폴더길이[반복자리] - 시작자리, 시작점, 항목수, true);
            }
        }
        if (후보수 != 1) { 보드.직렬쓰기(7); return; }
        for (int 반복자리 = 항목수; 반복자리 < 후보길이 && Amplekso < ŝelo.Linio.length - 1; 반복자리++) {
            if (kandidato[반복자리] == ' ' && 반복자리 != 후보길이 - 1) ŝelo.Linio[Amplekso++] = '\\';
            ŝelo.Linio[Amplekso++] = kandidato[반복자리];
        }
        Kursoro = Amplekso; 다시();
    }
    static int 탈출읽기() {
        int 시작점 = 보드.milisekundo();
        while (보드.milisekundo() - 시작점 < 80) { int 바이트값 = 보드.직렬읽기(); if (바이트값 >= 0) return 바이트값; 보드.양보(); }
        return -1;
    }
    static void 탈출() {
        int 첫자리 = 탈출읽기(); if (첫자리 != '[' && 첫자리 != 'O') return;
        int 항목수 = 0, 끝자리 = -1;
        for (int 반복자리 = 0; 반복자리 < 12; 반복자리++) { int 바이트값 = 탈출읽기(); if (바이트값 < 0) return; if (바이트값 >= '0' && 바이트값 <= '9') 항목수 = 항목수 * 10 + 바이트값 - '0'; else { 끝자리 = 바이트값; break; } }
        if (끝자리 == 'A') 기록이동(1);
        else if (끝자리 == 'B') 기록이동(-1);
        else if (끝자리 == 'C') { Kursoro = 뒤(Kursoro); 다시(); }
        else if (끝자리 == 'D') { Kursoro = 앞(Kursoro); 다시(); }
        else if (끝자리 == 'H' || 끝자리 == '~' && (항목수 == 1 || 항목수 == 7)) { Kursoro = 0; 다시(); }
        else if (끝자리 == 'F' || 끝자리 == '~' && (항목수 == 4 || 항목수 == 8)) { Kursoro = Amplekso; 다시(); }
        else if (끝자리 == '~' && 항목수 == 3 && Kursoro < Amplekso) {
            int 다음자리 = 뒤(Kursoro); for (int 반복자리 = 다음자리; 반복자리 < Amplekso; 반복자리++) ŝelo.Linio[반복자리 - 다음자리 + Kursoro] = ŝelo.Linio[반복자리]; Amplekso -= 다음자리 - Kursoro; 다시();
        }
        else if (끝자리 == '~' && (항목수 == 5 || 항목수 == 6)) 보드.Terminalo(항목수 == 5 ? 5 : 6);
        else if (끝자리 == '~' && 항목수 == 24 && Komandlinio) { ŝelo.Terminalo(true); }
    }
    static int Lego() {
        if (!창세션.이어읽기) { Amplekso = Kursoro = 탐색 = 창시작 = 0; 가로보기 = false; }
        else { 창세션.이어읽기 = false; 다시(); } boolean 넘침여부 = false;
        while (true) {
            int 바이트값 = 보드.직렬읽기(); if (바이트값 == -4096) return -3;
            if (보드.Terminalo(14) != 0) 다시(); if (바이트값 < 0) { 보드.양보(); continue; }
            if (바이트값 == 10 && ŝelo.앞줄) { ŝelo.앞줄 = false; continue; } ŝelo.앞줄 = 바이트값 == 13;
            if (바이트값 == 27) { 탈출(); continue; }
            if (바이트값 == 3) { terminalo.Skribo("^C\n"); return -1; }
            if (바이트값 == 4 && Amplekso == 0 && Komandlinio) { if (보드.Terminalo(2) != 0) ŝelo.Terminalo(true); return -1; }
            if (바이트값 == 13 || 바이트값 == 10) { terminalo.문자(10); if (!넘침여부) 기록넣기(); return 넘침여부 ? -2 : Amplekso; }
            if (바이트값 == 9 && Komandlinio) { 완성(); continue; }
            if (바이트값 == 1 || 바이트값 == 5) { Kursoro = 바이트값 == 1 ? 0 : Amplekso; 다시(); continue; }
            if (바이트값 == 8 || 바이트값 == 127 || 바이트값 == 21) {
                if (바이트값 == 21) { for (int 반복자리 = Kursoro; 반복자리 < Amplekso; 반복자리++) ŝelo.Linio[반복자리 - Kursoro] = ŝelo.Linio[반복자리]; Amplekso -= Kursoro; Kursoro = 0; }
                else if (Kursoro > 0) { int 변경전 = 앞(Kursoro); for (int 반복자리 = Kursoro; 반복자리 < Amplekso; 반복자리++) ŝelo.Linio[반복자리 - Kursoro + 변경전] = ŝelo.Linio[반복자리]; Amplekso -= Kursoro - 변경전; Kursoro = 변경전; }
                다시(); continue;
            }
            if (바이트값 == 11) { Amplekso = Kursoro; 다시(); continue; }
            if (바이트값 < 32 && 바이트값 != 9) continue;
            if (Amplekso == ŝelo.Linio.length) { 넘침여부 = true; continue; }
            for (int 반복자리 = Amplekso; 반복자리 > Kursoro; 반복자리--) ŝelo.Linio[반복자리] = ŝelo.Linio[반복자리 - 1];
            ŝelo.Linio[Kursoro++] = 바이트값; Amplekso++;
            if (Kursoro == Amplekso && !가로보기 && 폭(0, Amplekso) <= 보이는폭()) 보드.직렬쓰기(바이트값);
            else if (Kursoro == Amplekso) 보이는줄(); else 다시();
        }
    }
}
