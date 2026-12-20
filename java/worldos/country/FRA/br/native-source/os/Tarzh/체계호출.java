// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 Arveriad 포인터/길이는 접근 전에 검사한다. */
public final class 체계호출 {
    static int[] 임시자료 = new int[1024];

    static int 배열길이(int Chomlec_h) {
        if (!실행관리.범위(Chomlec_h, 4)) return -14;
        int hed = 실행관리.niver(Chomlec_h);
        if (hed < 0 || hed > (실행관리.사용자끝 - Chomlec_h - 4) / 4) return -14;
        return hed;
    }

    public static int 처리(int 번호, int 가, int 나, int 다, int 라, int 마) {
        if (번호 == 30) return 파일서술자관리.Digeriñ_ur_restr(가, 나, 다);
        if (번호 == 31) return 파일서술자관리.파일읽기(가, 나, 다);
        if (번호 == 32) return 파일서술자관리.파일쓰기(가, 나, 다);
        if (번호 == 33) return 파일서술자관리.파일닫기(가);
        if (번호 == 34) return 파일서술자관리.파일위치옮기기(가, 나, 다);
        if (번호 == 35) return 파일서술자관리.서술자복제(가, 0, false, 0);
        if (번호 == 36) return 파일서술자관리.서술자복제(가, 나, true, 0);
        if (번호 == 37) return 파일서술자관리.파일상태읽기(가, 나);
        if (번호 == 38) return 파일서술자관리.파일이름지우기(가);
        if (번호 == 39) return 파일서술자관리.파일길이정하기(가, 나);
        if (번호 == 40) return 파일서술자관리.서술자제어(가, 나, 다);
        if (번호 == 41) return 파일서술자관리.통신종단점만들기(가, 나, 다);
        if (번호 == 42) return 파일서술자관리.통신주소묶기(가, 나, 다);
        if (번호 == 43) return 파일서술자관리.자료전문보내기(가, 나, 다, 라, 마);
        if (번호 == 44) return 파일서술자관리.자료전문받기(가, 나, 다, 라, 마);
        if (번호 == 45) return 파일서술자관리.통신주소읽기(가, 나, 다);
        if (번호 == 46) return 파일서술자관리.수신대기정하기(가, 나);
        if (번호 == 47) {
            int 기술 = 파일서술자관리.기술찾기(가);
            if (기술 < 0) return -9;
            if (파일서술자관리.종류[기술] != 2) return -22;
            return 파일보존.Goubredañ();
        }
        if (번호 == 1) {
            int hed = 배열길이(가);
            if (hed < 0) return hed;
            if (hed > 4096) return -90;
            for (int Arouezennoù = 0; Arouezennoù < hed; Arouezennoù++) 문자단말.문자(실행관리.niver(가 + 4 + Arouezennoù * 4) & 65535);
            return hed;
        }
        if (번호 == 2) return 실행관리.인수수;
        if (번호 == 3) return 가 >= 0 && 가 < 실행관리.인수수 ? 실행관리.인수주소[가] : 0;
        if (번호 == 10) return 통신망.Digeriñ(가);
        if (번호 == 11) {
            int hed = 배열길이(라);
            if (hed < 0) return hed;
            if (마 < 0 || 마 > hed || 마 > 1024) return -90;
            for (int Lec_hiadur = 0; Lec_hiadur < 마; Lec_hiadur++) 임시자료[Lec_hiadur] = 실행관리.niver(라 + 4 + Lec_hiadur * 4) & 255;
            return 통신망.Kas(가, 나, 다, 임시자료, 마);
        }
        if (번호 == 12) {
            int hed = 배열길이(나);
            if (hed < 0) return hed;
            if (다 < 0 || 다 > 2000) return -22;
            int disoc_h = 통신망.받기(가, 임시자료, hed < 1024 ? hed : 1024, 다);
            if (disoc_h >= 0) for (int Lec_hiadur = 0; Lec_hiadur < disoc_h; Lec_hiadur++) 실행관리.수쓰기(나 + 4 + Lec_hiadur * 4, 임시자료[Lec_hiadur]);
            return disoc_h;
        }
        if (번호 == 13) return 통신망.Serriñ(가);
        if (번호 == 14) return 통신망.내주소;
        if (번호 == 15) return 통신망.상대주소(가);
        if (번호 == 16) return 통신망.상대접속번호(가);
        if (번호 == 22) {
            if (가 < 0 || 가 > 65535) return -22;
            문자단말.문자(가); return 1;
        }
        if (번호 == 20 || 번호 == 21) {
            int 이름크기 = 배열길이(가), 자료크기 = 배열길이(나);
            if (이름크기 < 0 || 자료크기 < 0) return -14;
            if (이름크기 < 1 || 이름크기 > 64) return -22;
            int hed = 0;
            while (hed < 이름크기 && 실행관리.niver(가 + 4 + hed * 4) != 0) {
                주기억파일체계.Anv[hed] = 실행관리.niver(가 + 4 + hed * 4);
                hed++;
            }
            if (!주기억파일체계.이름검사(주기억파일체계.Anv, hed)) return -22;
            if (번호 == 20) {
                int Restr = 주기억파일체계.찾기(주기억파일체계.Anv, hed);
                if (Restr < 0) return Restr;
                int Ment = 주기억파일체계.크기들[Restr];
                if (Ment > 자료크기) return -90;
                int Chomlec_h = Trobarzhell.파일기억() + Restr * 주기억파일체계.최대크기;
                for (int niver = 0; niver < Ment; niver++) 실행관리.수쓰기(나 + 4 + niver * 4, Trobarzhell.기억읽기(Chomlec_h + niver));
                return Ment;
            }
            if (다 < 0 || 다 > 자료크기) return -22;
            if (다 > 주기억파일체계.최대크기) return -90;
            for (int niver = 0; niver < 다; niver++) 주기억파일체계.Kemmañ[niver] = 실행관리.niver(나 + 4 + niver * 4) & 255;
            return 주기억파일체계.저장(주기억파일체계.Anv, hed, 주기억파일체계.Kemmañ, 다);
        }
        return -38;
    }
}
