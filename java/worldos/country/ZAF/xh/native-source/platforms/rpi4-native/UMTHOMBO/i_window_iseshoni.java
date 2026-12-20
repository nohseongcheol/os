// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 isiniki_myalelo imo_ixabiso. iFayili 저장소는 공유하고 INDLELA/변수/ilog_umqolo/입력은 분리한다. */
public final class i_window_iseshoni {
    static int[] 보관 = new int[4 * 30000], lungisa = new int[4];
    static int 현재, Indawo;
    static boolean 이어읽기;
    static void ULUHLU_ixabiso(int[] iingcombolo, boolean Store_ixabiso) {
        for (int iluphu_indeksa = 0; iluphu_indeksa < iingcombolo.length; iluphu_indeksa++) { if (Store_ixabiso) 보관[Indawo++] = iingcombolo[iluphu_indeksa]; else iingcombolo[iluphu_indeksa] = 보관[Indawo++]; }
    }
    static int ixabiso(int iingcombolo_ixabiso, boolean 저장여부) { if (저장여부) { 보관[Indawo++] = iingcombolo_ixabiso; return iingcombolo_ixabiso; } return 보관[Indawo++]; }
    static void 옮기기(int 보관칸, boolean 저장여부) {
        Indawo = 보관칸 * 30000;
        ULUHLU_ixabiso(imemori_Iifayile.현재, 저장여부); imemori_Iifayile.현재길이 = ixabiso(imemori_Iifayile.현재길이, 저장여부);
        ULUHLU_ixabiso(isiniki_myalelo_ukuma_kwezivakalisi.변수이름, 저장여부); ULUHLU_ixabiso(isiniki_myalelo_ukuma_kwezivakalisi.변수값, 저장여부); ULUHLU_ixabiso(isiniki_myalelo_ukuma_kwezivakalisi.이름길이, 저장여부); ULUHLU_ixabiso(isiniki_myalelo_ukuma_kwezivakalisi.ixabiso_ubude, 저장여부);
        isiniki_myalelo_ukuma_kwezivakalisi.imo_ixabiso = ixabiso(isiniki_myalelo_ukuma_kwezivakalisi.imo_ixabiso, 저장여부);
        ULUHLU_ixabiso(umgca_Umhleli.ilog_umqolo, 저장여부); ULUHLU_ixabiso(umgca_Umhleli.ilog_ubude, 저장여부); ULUHLU_ixabiso(umgca_Umhleli.Store_ixabiso, 저장여부); ULUHLU_ixabiso(명령해석기.umgca, 저장여부);
        umgca_Umhleli.기록수 = ixabiso(umgca_Umhleli.기록수, 저장여부); umgca_Umhleli.ilog_umqolo_phela = ixabiso(umgca_Umhleli.ilog_umqolo_phela, 저장여부);
        umgca_Umhleli.Khangela_ixabiso = ixabiso(umgca_Umhleli.Khangela_ixabiso, 저장여부); umgca_Umhleli.저장길이 = ixabiso(umgca_Umhleli.저장길이, 저장여부);
        umgca_Umhleli.Ubukhulu = ixabiso(umgca_Umhleli.Ubukhulu, 저장여부); umgca_Umhleli.ikhesa_ixabiso = ixabiso(umgca_Umhleli.ikhesa_ixabiso, 저장여부); umgca_Umhleli.qala_i_window = ixabiso(umgca_Umhleli.qala_i_window, 저장여부);
        lungisa[보관칸] = 1;
    }
    static void Inkqubo_ixabiso_ufako_nkcukacha() {
        int 사건번호 = 보드.i_Terminal(12); if (사건번호 == 0) return;
        옮기기(현재, true);
        for (int iluphu_indeksa = 0; iluphu_indeksa < 4; iluphu_indeksa++) {
            if ((사건번호 & (1 << (8 + iluphu_indeksa))) != 0) { 보드.isilawuli_umsebenzisi_inkqubo(32 + iluphu_indeksa); lungisa[iluphu_indeksa] = 0; }
            if ((사건번호 & (1 << (4 + iluphu_indeksa))) != 0 && iluphu_indeksa != 현재) lungisa[iluphu_indeksa] = 0;
        }
        int 다음자리 = (사건번호 & 15) - 1; if (다음자리 < 0) 다음자리 = 0;
        if (lungisa[다음자리] == 0) for (int iluphu_indeksa = 0; iluphu_indeksa < 30000; iluphu_indeksa++) 보관[다음자리 * 30000 + iluphu_indeksa] = 0;
        현재 = 다음자리; 옮기기(현재, false); 보드.i_Terminal(100 + 현재); 이어읽기 = true;
        단말.Bhala("\nTERMINAL FOCUS "); 단말.inamba(현재 + 1); 단말.문자(10);
    }
    static boolean 재개() {
        if (보드.isilawuli_umsebenzisi_inkqubo(16 + 현재) == 0) return false;
        셸입출력.vumela_esebenzisana_nomsebenzi = true; 셸입출력.Phumeza(false, false); 보드.입출력전환(1);
        int 처리값 = 보드.isilawuli_umsebenzisi_inkqubo(현재); 셸입출력.끝();
        if (처리값 != -1005) { 이어읽기 = false; isiniki_myalelo_ukuma_kwezivakalisi.imo_ixabiso = 처리값 < 0 ? 126 : 처리값; 단말.Bhala("exit "); 단말.inamba(처리값); 단말.문자(10); 보드.i_Terminal(3); }
        return true;
    }
}
