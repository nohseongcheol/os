// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 셸 Stât. Figure 저장소는 공유하고 Percors/Variabile/기록/입력은 분리한다. */
public final class 창세션 {
    static int[] 보관 = new int[4 * 30000], 준비 = new int[4];
    static int 현재, Posizion;
    static boolean 이어읽기;
    static void 배열(int[] 자료, boolean 저장) {
        for (int 반복자리 = 0; 반복자리 < 자료.length; 반복자리++) { if (저장) 보관[Posizion++] = 자료[반복자리]; else 자료[반복자리] = 보관[Posizion++]; }
    }
    static int Valôr(int 자료값, boolean 저장여부) { if (저장여부) { 보관[Posizion++] = 자료값; return 자료값; } return 보관[Posizion++]; }
    static void 옮기기(int 보관칸, boolean 저장여부) {
        Posizion = 보관칸 * 30000;
        배열(기억파일.현재, 저장여부); 기억파일.현재길이 = Valôr(기억파일.현재길이, 저장여부);
        배열(셸문법.변수이름, 저장여부); 배열(셸문법.변수값, 저장여부); 배열(셸문법.이름길이, 저장여부); 배열(셸문법.값길이, 저장여부);
        셸문법.Stât = Valôr(셸문법.Stât, 저장여부);
        배열(줄편집.기록, 저장여부); 배열(줄편집.기록길이, 저장여부); 배열(줄편집.저장, 저장여부); 배열(명령해석기.Rie, 저장여부);
        줄편집.기록수 = Valôr(줄편집.기록수, 저장여부); 줄편집.기록끝 = Valôr(줄편집.기록끝, 저장여부);
        줄편집.탐색 = Valôr(줄편집.탐색, 저장여부); 줄편집.저장길이 = Valôr(줄편집.저장길이, 저장여부);
        줄편집.Dimension = Valôr(줄편집.Dimension, 저장여부); 줄편집.Cursôr = Valôr(줄편집.Cursôr, 저장여부); 줄편집.창시작 = Valôr(줄편집.창시작, 저장여부);
        준비[보관칸] = 1;
    }
    static void 처리() {
        int 사건번호 = 보드.Terminâl(12); if (사건번호 == 0) return;
        옮기기(현재, true);
        for (int 반복자리 = 0; 반복자리 < 4; 반복자리++) {
            if ((사건번호 & (1 << (8 + 반복자리))) != 0) { 보드.사용자제어(32 + 반복자리); 준비[반복자리] = 0; }
            if ((사건번호 & (1 << (4 + 반복자리))) != 0 && 반복자리 != 현재) 준비[반복자리] = 0;
        }
        int 다음자리 = (사건번호 & 15) - 1; if (다음자리 < 0) 다음자리 = 0;
        if (준비[다음자리] == 0) for (int 반복자리 = 0; 반복자리 < 30000; 반복자리++) 보관[다음자리 * 30000 + 반복자리] = 0;
        현재 = 다음자리; 옮기기(현재, false); 보드.Terminâl(100 + 현재); 이어읽기 = true;
        단말.Scrivi("\nTERMINAL FOCUS "); 단말.numar(현재 + 1); 단말.문자(10);
    }
    static boolean 재개() {
        if (보드.사용자제어(16 + 현재) == 0) return false;
        셸입출력.대화허용 = true; 셸입출력.Eseguis(false, false); 보드.입출력전환(1);
        int 처리값 = 보드.사용자제어(현재); 셸입출력.끝();
        if (처리값 != -1005) { 이어읽기 = false; 셸문법.Stât = 처리값 < 0 ? 126 : 처리값; 단말.Scrivi("exit "); 단말.numar(처리값); 단말.문자(10); 보드.Terminâl(3); }
        return true;
    }
}
