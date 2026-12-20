// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 korisnik pokazivač/길이는 pristup_unos 전에 검사한다. */
public final class 체계호출 {
    static int[] 임시자료 = new int[1024];

    static int 배열길이(int adresa) {
        if (!실행관리.isječak(adresa, 4)) return -14;
        int duljina = 실행관리.broj(adresa);
        if (duljina < 0 || duljina > (실행관리.korisnik_završiti_razgovor - adresa - 4) / 4) return -14;
        return duljina;
    }

    public static int Proces_VALUE_unos(int INDEX, int 가, int SECOND_operand, int 다, int 라, int 마) {
        if (INDEX == 30) return 파일서술자관리.otvoreno_Datoteka(가, SECOND_operand, 다);
        if (INDEX == 31) return 파일서술자관리.파일읽기(가, SECOND_operand, 다);
        if (INDEX == 32) return 파일서술자관리.zapisivanje_Datoteka(가, SECOND_operand, 다);
        if (INDEX == 33) return 파일서술자관리.Zatvori_Datoteka(가);
        if (INDEX == 34) return 파일서술자관리.tražiti_Datoteka(가, SECOND_operand, 다);
        if (INDEX == 35) return 파일서술자관리.서술자복제(가, 0, false, 0);
        if (INDEX == 36) return 파일서술자관리.서술자복제(가, SECOND_operand, true, 0);
        if (INDEX == 37) return 파일서술자관리.파일상태읽기(가, SECOND_operand);
        if (INDEX == 38) return 파일서술자관리.ukloniti_Datoteka_unos_naziv(가);
        if (INDEX == 39) return 파일서술자관리.파일길이정하기(가, SECOND_operand);
        if (INDEX == 40) return 파일서술자관리.서술자제어(가, SECOND_operand, 다);
        if (INDEX == 41) return 파일서술자관리.Create_sudionik(가, SECOND_operand, 다);
        if (INDEX == 42) return 파일서술자관리.BIND_adresa(가, SECOND_operand, 다);
        if (INDEX == 43) return 파일서술자관리.slati_datogram_podaci(가, SECOND_operand, 다, 라, 마);
        if (INDEX == 44) return 파일서술자관리.primiti_datogram_podaci(가, SECOND_operand, 다, 라, 마);
        if (INDEX == 45) return 파일서술자관리.통신주소읽기(가, SECOND_operand, 다);
        if (INDEX == 46) return 파일서술자관리.skup_primiti_TIMEOUT(가, SECOND_operand);
        if (INDEX == 47) {
            int 기술 = 파일서술자관리.기술찾기(가);
            if (기술 < 0) return -9;
            if (파일서술자관리.종류[기술] != 2) return -22;
            return 파일보존.sinkronizacija();
        }
        if (INDEX == 1) {
            int duljina = 배열길이(가);
            if (duljina < 0) return duljina;
            if (duljina > 4096) return -90;
            for (int znak_VALUE = 0; znak_VALUE < duljina; znak_VALUE++) SMS_Terminal.문자(실행관리.broj(가 + 4 + znak_VALUE * 4) & 65535);
            return duljina;
        }
        if (INDEX == 2) return 실행관리.argument_COUNT;
        if (INDEX == 3) return 가 >= 0 && 가 < 실행관리.argument_COUNT ? 실행관리.argument_adresa[가] : 0;
        if (INDEX == 10) return mreža_hrpa.Otvori(가);
        if (INDEX == 11) {
            int duljina = 배열길이(라);
            if (duljina < 0) return duljina;
            if (마 < 0 || 마 > duljina || 마 > 1024) return -90;
            for (int Položaj = 0; Položaj < 마; Položaj++) 임시자료[Položaj] = 실행관리.broj(라 + 4 + Položaj * 4) & 255;
            return mreža_hrpa.slati(가, SECOND_operand, 다, 임시자료, 마);
        }
        if (INDEX == 12) {
            int duljina = 배열길이(SECOND_operand);
            if (duljina < 0) return duljina;
            if (다 < 0 || 다 > 2000) return -22;
            int REZULTAT = mreža_hrpa.primiti(가, 임시자료, duljina < 1024 ? duljina : 1024, 다);
            if (REZULTAT >= 0) for (int Položaj = 0; Položaj < REZULTAT; Položaj++) 실행관리.수쓰기(SECOND_operand + 4 + Položaj * 4, 임시자료[Položaj]);
            return REZULTAT;
        }
        if (INDEX == 13) return mreža_hrpa.Zatvori(가);
        if (INDEX == 14) return mreža_hrpa.내주소;
        if (INDEX == 15) return mreža_hrpa.ravnopravan_član_adresa(가);
        if (INDEX == 16) return mreža_hrpa.ravnopravan_član_broj_priključka(가);
        if (INDEX == 22) {
            if (가 < 0 || 가 > 65535) return -22;
            SMS_Terminal.문자(가); return 1;
        }
        if (INDEX == 20 || INDEX == 21) {
            int naziv_promijeniti_veličinu = 배열길이(가), podaci_promijeniti_veličinu = 배열길이(SECOND_operand);
            if (naziv_promijeniti_veličinu < 0 || podaci_promijeniti_veličinu < 0) return -14;
            if (naziv_promijeniti_veličinu < 1 || naziv_promijeniti_veličinu > 64) return -22;
            int duljina = 0;
            while (duljina < naziv_promijeniti_veličinu && 실행관리.broj(가 + 4 + duljina * 4) != 0) {
                Memorija_datotečni_sustav.Ime[duljina] = 실행관리.broj(가 + 4 + duljina * 4);
                duljina++;
            }
            if (!Memorija_datotečni_sustav.이름검사(Memorija_datotečni_sustav.Ime, duljina)) return -22;
            if (INDEX == 20) {
                int Datoteka = Memorija_datotečni_sustav.FIND_unos(Memorija_datotečni_sustav.Ime, duljina);
                if (Datoteka < 0) return Datoteka;
                int Veličina = Memorija_datotečni_sustav.promijeniti_veličinu_Popis[Datoteka];
                if (Veličina > podaci_promijeniti_veličinu) return -90;
                int adresa = uređaj_VALUE.Datoteka_Memorija() + Datoteka * Memorija_datotečni_sustav.최대크기;
                for (int broj = 0; broj < Veličina; broj++) 실행관리.수쓰기(SECOND_operand + 4 + broj * 4, uređaj_VALUE.기억읽기(adresa + broj));
                return Veličina;
            }
            if (다 < 0 || 다 > podaci_promijeniti_veličinu) return -22;
            if (다 > Memorija_datotečni_sustav.최대크기) return -90;
            for (int broj = 0; broj < 다; broj++) Memorija_datotečni_sustav.Uredi_VALUE[broj] = 실행관리.broj(SECOND_operand + 4 + broj * 4) & 255;
            return Memorija_datotečni_sustav.Store_VALUE(Memorija_datotečni_sustav.Ime, duljina, Memorija_datotečni_sustav.Uredi_VALUE, 다);
        }
        return -38;
    }
}
