// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 셸 Stato. Dosiero 저장소는 공유하고 Vojo/Variabloj/기록/입력은 분리한다. */
public final class 창세션 {
    static int[] 보관 = new int[4 * 30000], 준비 = new int[4];
    static int 현재, pozicio;
    static boolean 이어읽기;
    static void tabelo(int[] datumo, boolean 저장) {
        for (int 반복자리 = 0; 반복자리 < datumo.length; 반복자리++) { if (저장) 보관[pozicio++] = datumo[반복자리]; else datumo[반복자리] = 보관[pozicio++]; }
    }
    static int Valoro(int 자료값, boolean 저장여부) { if (저장여부) { 보관[pozicio++] = 자료값; return 자료값; } return 보관[pozicio++]; }
    static void 옮기기(int 보관칸, boolean 저장여부) {
        pozicio = 보관칸 * 30000;
        tabelo(기억파일.현재, 저장여부); 기억파일.현재길이 = Valoro(기억파일.현재길이, 저장여부);
        tabelo(셸문법.변수이름, 저장여부); tabelo(셸문법.변수값, 저장여부); tabelo(셸문법.이름길이, 저장여부); tabelo(셸문법.값길이, 저장여부);
        셸문법.Stato = Valoro(셸문법.Stato, 저장여부);
        tabelo(줄편집.기록, 저장여부); tabelo(줄편집.기록길이, 저장여부); tabelo(줄편집.저장, 저장여부); tabelo(ŝelo.Linio, 저장여부);
        줄편집.기록수 = Valoro(줄편집.기록수, 저장여부); 줄편집.기록끝 = Valoro(줄편집.기록끝, 저장여부);
        줄편집.탐색 = Valoro(줄편집.탐색, 저장여부); 줄편집.저장길이 = Valoro(줄편집.저장길이, 저장여부);
        줄편집.Amplekso = Valoro(줄편집.Amplekso, 저장여부); 줄편집.Kursoro = Valoro(줄편집.Kursoro, 저장여부); 줄편집.창시작 = Valoro(줄편집.창시작, 저장여부);
        준비[보관칸] = 1;
    }
    static void 처리() {
        int 사건번호 = 보드.Terminalo(12); if (사건번호 == 0) return;
        옮기기(현재, true);
        for (int 반복자리 = 0; 반복자리 < 4; 반복자리++) {
            if ((사건번호 & (1 << (8 + 반복자리))) != 0) { 보드.사용자제어(32 + 반복자리); 준비[반복자리] = 0; }
            if ((사건번호 & (1 << (4 + 반복자리))) != 0 && 반복자리 != 현재) 준비[반복자리] = 0;
        }
        int 다음자리 = (사건번호 & 15) - 1; if (다음자리 < 0) 다음자리 = 0;
        if (준비[다음자리] == 0) for (int 반복자리 = 0; 반복자리 < 30000; 반복자리++) 보관[다음자리 * 30000 + 반복자리] = 0;
        현재 = 다음자리; 옮기기(현재, false); 보드.Terminalo(100 + 현재); 이어읽기 = true;
        terminalo.Skribo("\nTERMINAL FOCUS "); terminalo.nombro(현재 + 1); terminalo.문자(10);
    }
    static boolean 재개() {
        if (보드.사용자제어(16 + 현재) == 0) return false;
        셸입출력.대화허용 = true; 셸입출력.Ruli(false, false); 보드.입출력전환(1);
        int 처리값 = 보드.사용자제어(현재); 셸입출력.끝();
        if (처리값 != -1005) { 이어읽기 = false; 셸문법.Stato = 처리값 < 0 ? 126 : 처리값; terminalo.Skribo("exit "); terminalo.nombro(처리값); terminalo.문자(10); 보드.Terminalo(3); }
        return true;
    }
}
