// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ikheneli_ixabiso 안의 연결형 ibhayithi_ixabiso Stream_ixabiso. Ethernet/TCP 패킷 스택이 아닌 루프백 socket ileya_ixabiso. */
public final class Stream_Inethiwekhi {
    static int[] imo_ixabiso = new int[16], iphothi_ixabiso = new int[16], 짝 = new int[16], untanga_iphothi = new int[16], 대기 = new int[16], 묶임 = new int[16];
    static int[] 앞 = new int[16], inamba = new int[16], iingcombolo = new int[16 * 1024];
    static int Elandelayo = 50000;
    static int ngqinisisa(int 열린파일번호) { return 열린파일번호 >= 40 && 열린파일번호 < 56 && imo_ixabiso[열린파일번호 - 40] != 0 ? 열린파일번호 - 40 : -1; }
    static boolean 사용중(int 접속번호) { for (int iluphu_indeksa = 0; iluphu_indeksa < 16; iluphu_indeksa++) if (imo_ixabiso[iluphu_indeksa] != 0 && 묶임[iluphu_indeksa] != 0 && iphothi_ixabiso[iluphu_indeksa] == 접속번호) return true; return false; }
    public static int yila_ufako_nkcukacha() {
        for (int iluphu_indeksa = 0; iluphu_indeksa < 16; iluphu_indeksa++) if (imo_ixabiso[iluphu_indeksa] == 0) { imo_ixabiso[iluphu_indeksa] = 1; untanga_iphothi[iluphu_indeksa] = iphothi_ixabiso[iluphu_indeksa] = 앞[iluphu_indeksa] = inamba[iluphu_indeksa] = 대기[iluphu_indeksa] = 묶임[iluphu_indeksa] = 0; 짝[iluphu_indeksa] = -1; return iluphu_indeksa + 40; }
        return -24;
    }
    public static int 묶기(int 열린파일번호, int 통신주소, int 접속번호) {
        int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9;
        if (통신주소 != 0 && 통신주소 != 0x7f000001) return -99;
        if (imo_ixabiso[iluphu_indeksa] != 1 || 접속번호 < 0 || 접속번호 > 65535) return -22;
        if (접속번호 == 0) { do { 접속번호 = Elandelayo++; if (Elandelayo > 65535) Elandelayo = 50000; } while (사용중(접속번호)); }
        if (사용중(접속번호)) return -98; iphothi_ixabiso[iluphu_indeksa] = 접속번호; 묶임[iluphu_indeksa] = 1; imo_ixabiso[iluphu_indeksa] = 2; return 0;
    }
    public static int 듣기(int 열린파일번호, int 연결대기한도) { int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9; if (imo_ixabiso[iluphu_indeksa] != 2 || 연결대기한도 < 1) return -22; imo_ixabiso[iluphu_indeksa] = 3; return 0; }
    public static int Nxulumanisa(int 열린파일번호, int 통신주소, int 접속번호) {
        int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9; if (통신주소 != 0x7f000001) return -101;
        if (접속번호 < 1 || 접속번호 > 65535 || imo_ixabiso[iluphu_indeksa] > 2) return -22;
        int 수신쪽 = -1; for (int 안쪽자리 = 0; 안쪽자리 < 16; 안쪽자리++) if (imo_ixabiso[안쪽자리] == 3 && iphothi_ixabiso[안쪽자리] == 접속번호) 수신쪽 = 안쪽자리;
        if (수신쪽 < 0) return -111;
        int 대기여부 = 0; for (int 안쪽자리 = 0; 안쪽자리 < 16; 안쪽자리++) if (대기[안쪽자리] == 수신쪽 + 1) 대기여부++;
        if (대기여부 >= 4) return -11;
        if (imo_ixabiso[iluphu_indeksa] == 1) { int 처리값 = 묶기(열린파일번호, 0x7f000001, 0); if (처리값 < 0) return 처리값; }
        int 다른번호 = yila_ufako_nkcukacha(); if (다른번호 < 0) return 다른번호; 다른번호 -= 40;
        imo_ixabiso[iluphu_indeksa] = imo_ixabiso[다른번호] = 4; 짝[iluphu_indeksa] = 다른번호; 짝[다른번호] = iluphu_indeksa; iphothi_ixabiso[다른번호] = 접속번호; untanga_iphothi[iluphu_indeksa] = 접속번호; untanga_iphothi[다른번호] = iphothi_ixabiso[iluphu_indeksa]; 대기[다른번호] = 수신쪽 + 1; return 0;
    }
    public static int yamkela_uqhagamshelo(int 열린파일번호) { int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9; if (imo_ixabiso[iluphu_indeksa] != 3) return -22; for (int 안쪽자리 = 0; 안쪽자리 < 16; 안쪽자리++) if (imo_ixabiso[안쪽자리] != 0 && 대기[안쪽자리] == iluphu_indeksa + 1) { 대기[안쪽자리] = 0; return 안쪽자리 + 40; } return -11; }
    public static int Bhala(int 열린파일번호, int 항목수) {
        int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9; if (imo_ixabiso[iluphu_indeksa] != 4) return -107;
        if (항목수 < 0 || 항목수 > 512) return -22; if (항목수 == 0) return 0;
        int 안쪽자리 = 짝[iluphu_indeksa]; if (안쪽자리 < 0) return -32; int 총수 = 1024 - inamba[안쪽자리]; if (총수 == 0) return -11; if (총수 > 항목수) 총수 = 항목수;
        for (int 비교자리 = 0; 비교자리 < 총수; 비교자리++) iingcombolo[안쪽자리 * 1024 + (앞[안쪽자리] + inamba[안쪽자리] + 비교자리) % 1024] = 되돌림망.dlulisa_ixabiso[비교자리]; inamba[안쪽자리] += 총수; return 총수;
    }
    public static int Funda(int 열린파일번호, int 항목수) {
        int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9; if (imo_ixabiso[iluphu_indeksa] != 4) return -107; if (항목수 < 0 || 항목수 > 512) return -22;
        if (항목수 == 0) return 0; if (inamba[iluphu_indeksa] == 0) return 짝[iluphu_indeksa] < 0 ? 0 : -11; if (항목수 > inamba[iluphu_indeksa]) 항목수 = inamba[iluphu_indeksa];
        for (int 비교자리 = 0; 비교자리 < 항목수; 비교자리++) 되돌림망.dlulisa_ixabiso[비교자리] = iingcombolo[iluphu_indeksa * 1024 + (앞[iluphu_indeksa] + 비교자리) % 1024]; 앞[iluphu_indeksa] = (앞[iluphu_indeksa] + 항목수) % 1024; inamba[iluphu_indeksa] -= 항목수; return 항목수;
    }
    public static int 창구읽기(int 열린파일번호) { int iluphu_indeksa = ngqinisisa(열린파일번호); return iluphu_indeksa < 0 ? -9 : iphothi_ixabiso[iluphu_indeksa]; }
    public static int 상대창구읽기(int 열린파일번호) { int iluphu_indeksa = ngqinisisa(열린파일번호); return iluphu_indeksa < 0 ? -9 : untanga_iphothi[iluphu_indeksa]; }
    public static int Vala(int 열린파일번호) {
        int iluphu_indeksa = ngqinisisa(열린파일번호); if (iluphu_indeksa < 0) return -9;
        if (imo_ixabiso[iluphu_indeksa] == 3) for (int 안쪽자리 = 0; 안쪽자리 < 16; 안쪽자리++) if (대기[안쪽자리] == iluphu_indeksa + 1) { if (짝[안쪽자리] >= 0) 짝[짝[안쪽자리]] = -1; imo_ixabiso[안쪽자리] = 대기[안쪽자리] = 묶임[안쪽자리] = 0; }
        if (짝[iluphu_indeksa] >= 0) 짝[짝[iluphu_indeksa]] = -1; imo_ixabiso[iluphu_indeksa] = 묶임[iluphu_indeksa] = inamba[iluphu_indeksa] = 대기[iluphu_indeksa] = 0; return 0;
    }
}
