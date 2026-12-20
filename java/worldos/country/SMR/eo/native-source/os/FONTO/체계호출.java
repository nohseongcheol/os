// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 Uzanto 포인터/길이는 접근 전에 검사한다. */
public final class 체계호출 {
    static int[] 임시자료 = new int[1024];

    static int 배열길이(int adreso) {
        if (!실행관리.범위(adreso, 4)) return -14;
        int longo = 실행관리.nombro(adreso);
        if (longo < 0 || longo > (실행관리.사용자끝 - adreso - 4) / 4) return -14;
        return longo;
    }

    public static int 처리(int indekso, int 가, int 나, int 다, int 라, int 마) {
        if (indekso == 30) return 파일서술자관리.Malfermi_dosieron(가, 나, 다);
        if (indekso == 31) return 파일서술자관리.파일읽기(가, 나, 다);
        if (indekso == 32) return 파일서술자관리.파일쓰기(가, 나, 다);
        if (indekso == 33) return 파일서술자관리.파일닫기(가);
        if (indekso == 34) return 파일서술자관리.파일위치옮기기(가, 나, 다);
        if (indekso == 35) return 파일서술자관리.서술자복제(가, 0, false, 0);
        if (indekso == 36) return 파일서술자관리.서술자복제(가, 나, true, 0);
        if (indekso == 37) return 파일서술자관리.파일상태읽기(가, 나);
        if (indekso == 38) return 파일서술자관리.파일이름지우기(가);
        if (indekso == 39) return 파일서술자관리.파일길이정하기(가, 나);
        if (indekso == 40) return 파일서술자관리.서술자제어(가, 나, 다);
        if (indekso == 41) return 파일서술자관리.통신종단점만들기(가, 나, 다);
        if (indekso == 42) return 파일서술자관리.통신주소묶기(가, 나, 다);
        if (indekso == 43) return 파일서술자관리.자료전문보내기(가, 나, 다, 라, 마);
        if (indekso == 44) return 파일서술자관리.자료전문받기(가, 나, 다, 라, 마);
        if (indekso == 45) return 파일서술자관리.통신주소읽기(가, 나, 다);
        if (indekso == 46) return 파일서술자관리.수신대기정하기(가, 나);
        if (indekso == 47) {
            int 기술 = 파일서술자관리.기술찾기(가);
            if (기술 < 0) return -9;
            if (파일서술자관리.종류[기술] != 2) return -22;
            return 파일보존.Sinkronigi();
        }
        if (indekso == 1) {
            int longo = 배열길이(가);
            if (longo < 0) return longo;
            if (longo > 4096) return -90;
            for (int signo = 0; signo < longo; signo++) 문자단말.문자(실행관리.nombro(가 + 4 + signo * 4) & 65535);
            return longo;
        }
        if (indekso == 2) return 실행관리.인수수;
        if (indekso == 3) return 가 >= 0 && 가 < 실행관리.인수수 ? 실행관리.인수주소[가] : 0;
        if (indekso == 10) return 통신망.Malfermu(가);
        if (indekso == 11) {
            int longo = 배열길이(라);
            if (longo < 0) return longo;
            if (마 < 0 || 마 > longo || 마 > 1024) return -90;
            for (int pozicio = 0; pozicio < 마; pozicio++) 임시자료[pozicio] = 실행관리.nombro(라 + 4 + pozicio * 4) & 255;
            return 통신망.Sendi(가, 나, 다, 임시자료, 마);
        }
        if (indekso == 12) {
            int longo = 배열길이(나);
            if (longo < 0) return longo;
            if (다 < 0 || 다 > 2000) return -22;
            int rezulto = 통신망.받기(가, 임시자료, longo < 1024 ? longo : 1024, 다);
            if (rezulto >= 0) for (int pozicio = 0; pozicio < rezulto; pozicio++) 실행관리.수쓰기(나 + 4 + pozicio * 4, 임시자료[pozicio]);
            return rezulto;
        }
        if (indekso == 13) return 통신망.Fermu(가);
        if (indekso == 14) return 통신망.내주소;
        if (indekso == 15) return 통신망.상대주소(가);
        if (indekso == 16) return 통신망.상대접속번호(가);
        if (indekso == 22) {
            if (가 < 0 || 가 > 65535) return -22;
            문자단말.문자(가); return 1;
        }
        if (indekso == 20 || indekso == 21) {
            int 이름크기 = 배열길이(가), 자료크기 = 배열길이(나);
            if (이름크기 < 0 || 자료크기 < 0) return -14;
            if (이름크기 < 1 || 이름크기 > 64) return -22;
            int longo = 0;
            while (longo < 이름크기 && 실행관리.nombro(가 + 4 + longo * 4) != 0) {
                주기억파일체계.Nomo[longo] = 실행관리.nombro(가 + 4 + longo * 4);
                longo++;
            }
            if (!주기억파일체계.이름검사(주기억파일체계.Nomo, longo)) return -22;
            if (indekso == 20) {
                int Dosiero = 주기억파일체계.찾기(주기억파일체계.Nomo, longo);
                if (Dosiero < 0) return Dosiero;
                int Amplekso = 주기억파일체계.크기들[Dosiero];
                if (Amplekso > 자료크기) return -90;
                int adreso = aparato.파일기억() + Dosiero * 주기억파일체계.최대크기;
                for (int nombro = 0; nombro < Amplekso; nombro++) 실행관리.수쓰기(나 + 4 + nombro * 4, aparato.기억읽기(adreso + nombro));
                return Amplekso;
            }
            if (다 < 0 || 다 > 자료크기) return -22;
            if (다 > 주기억파일체계.최대크기) return -90;
            for (int nombro = 0; nombro < 다; nombro++) 주기억파일체계.Redakti[nombro] = 실행관리.nombro(나 + 4 + nombro * 4) & 255;
            return 주기억파일체계.저장(주기억파일체계.Nomo, longo, 주기억파일체계.Redakti, 다);
        }
        return -38;
    }
}
