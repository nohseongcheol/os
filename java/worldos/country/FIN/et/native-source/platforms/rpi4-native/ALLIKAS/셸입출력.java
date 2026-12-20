// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 파이프는 16 KiB씩 순서대로 실행한다. 프로세스/동시 파이프를 흉내 내지 않는다. */
public final class 셸입출력 {
    static int[] 입력자료 = new int[16384], toodang_andmed = new int[16384];
    static int 입력길이, 입력위치, 출력길이, sisendfail = -1, väljundfail = -1;
    static boolean 파이프입력, püstkriips_toodang;
    static int tõrge_VALUE;
    static boolean 대화허용 = true;
    public static int 대화가능() { return 대화허용 && sisendfail < 3 && väljundfail < 3 && !파이프입력 && !püstkriips_toodang ? 1 : 0; }
    public static int Väljund(int Kanal_VALUE, int VALUE) {
        if (Kanal_VALUE != 1) return 0;
        if (väljundfail >= 3) { int 처리값 = Mälu_Failid.Kirjutamine(väljundfail, VALUE); if (처리값 < 0) tõrge_VALUE = 처리값; return 1; }
        if (!püstkriips_toodang) return 0;
        if (출력길이 == toodang_andmed.length) tõrge_VALUE = -28;
        else toodang_andmed[출력길이++] = VALUE;
        return 1;
    }
    public static int Sisend() {
        if (sisendfail >= 3) { int 처리값 = Mälu_Failid.Lugemine(sisendfail); return 처리값 == 256 ? -2 : 처리값; }
        if (파이프입력) return 입력위치 < 입력길이 ? 입력자료[입력위치++] : -2;
        return -3; // UART로 Edasi_VALUE
    }
    static void Käivita_2(boolean reasamm_püstkriips, boolean 뒤파이프) {
        파이프입력 = reasamm_püstkriips; püstkriips_toodang = 뒤파이프;
        입력위치 = 0; 출력길이 = 0; sisendfail = -1; väljundfail = -1; tõrge_VALUE = 0;
    }
    static void 끝() {
        Tahvel.입출력전환(0);
        if (sisendfail >= 3) Mälu_Failid.Suletud(sisendfail);
        if (väljundfail >= 3) Mälu_Failid.Suletud(väljundfail);
        if (püstkriips_toodang) { 입력길이 = 출력길이; for (int Loop_INDEX = 0; Loop_INDEX < 출력길이; Loop_INDEX++) 입력자료[Loop_INDEX] = toodang_andmed[Loop_INDEX]; }
        sisendfail = -1; väljundfail = -1; 파이프입력 = false; püstkriips_toodang = false;
    }
}
