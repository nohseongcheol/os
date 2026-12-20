// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 Używocz 포인터/길이는 접근 전에 검사한다. */
public final class 체계호출 {
    static int[] 임시자료 = new int[1024];

    static int 배열길이(int Adresa) {
        if (!실행관리.범위(Adresa, 4)) return -14;
        int dugość = 실행관리.ličba(Adresa);
        if (dugość < 0 || dugość > (실행관리.사용자끝 - Adresa - 4) / 4) return -14;
        return dugość;
    }

    public static int 처리(int 번호, int 가, int 나, int 다, int 라, int 마) {
        if (번호 == 30) return 파일서술자관리.Ôtwōrz_zbiōr(가, 나, 다);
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
            return 파일보존.Synchrōnizuj();
        }
        if (번호 == 1) {
            int dugość = 배열길이(가);
            if (dugość < 0) return dugość;
            if (dugość > 4096) return -90;
            for (int Znak = 0; Znak < dugość; Znak++) 문자단말.문자(실행관리.ličba(가 + 4 + Znak * 4) & 65535);
            return dugość;
        }
        if (번호 == 2) return 실행관리.인수수;
        if (번호 == 3) return 가 >= 0 && 가 < 실행관리.인수수 ? 실행관리.인수주소[가] : 0;
        if (번호 == 10) return 통신망.Ôtwōrz(가);
        if (번호 == 11) {
            int dugość = 배열길이(라);
            if (dugość < 0) return dugość;
            if (마 < 0 || 마 > dugość || 마 > 1024) return -90;
            for (int Położynie = 0; Położynie < 마; Położynie++) 임시자료[Położynie] = 실행관리.ličba(라 + 4 + Położynie * 4) & 255;
            return 통신망.Wyślij(가, 나, 다, 임시자료, 마);
        }
        if (번호 == 12) {
            int dugość = 배열길이(나);
            if (dugość < 0) return dugość;
            if (다 < 0 || 다 > 2000) return -22;
            int Wynik = 통신망.받기(가, 임시자료, dugość < 1024 ? dugość : 1024, 다);
            if (Wynik >= 0) for (int Położynie = 0; Położynie < Wynik; Położynie++) 실행관리.수쓰기(나 + 4 + Położynie * 4, 임시자료[Położynie]);
            return Wynik;
        }
        if (번호 == 13) return 통신망.Zawrzij(가);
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
            int dugość = 0;
            while (dugość < 이름크기 && 실행관리.ličba(가 + 4 + dugość * 4) != 0) {
                주기억파일체계.miano[dugość] = 실행관리.ličba(가 + 4 + dugość * 4);
                dugość++;
            }
            if (!주기억파일체계.이름검사(주기억파일체계.miano, dugość)) return -22;
            if (번호 == 20) {
                int Zbiōr = 주기억파일체계.찾기(주기억파일체계.miano, dugość);
                if (Zbiōr < 0) return Zbiōr;
                int Rozmior_bajty = 주기억파일체계.크기들[Zbiōr];
                if (Rozmior_bajty > 자료크기) return -90;
                int Adresa = Maszina.파일기억() + Zbiōr * 주기억파일체계.최대크기;
                for (int ličba = 0; ličba < Rozmior_bajty; ličba++) 실행관리.수쓰기(나 + 4 + ličba * 4, Maszina.기억읽기(Adresa + ličba));
                return Rozmior_bajty;
            }
            if (다 < 0 || 다 > 자료크기) return -22;
            if (다 > 주기억파일체계.최대크기) return -90;
            for (int ličba = 0; ličba < 다; ličba++) 주기억파일체계.Edycyjo[ličba] = 실행관리.ličba(나 + 4 + ličba * 4) & 255;
            return 주기억파일체계.저장(주기억파일체계.miano, dugość, 주기억파일체계.Edycyjo, 다);
        }
        return -38;
    }
}
