// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.faidhle;
import 한국어.자체.cur_a_steach_Liosta;
import 한국어.자체.faclair;
import 한국어.자체.às_chur;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        às_chur.sgrìobh_loidhne(문자.dì_chrioptaich_dàta(문자.부호화(인사))); às_chur.수쓰기(문자.còd_a_charactair_COUNT("한글😀"));
        faidhle.sgrìobh("한글자료.txt", 인사); às_chur.sgrìobh_loidhne(faidhle.읽기("한글자료.txt"));
        cur_a_steach_Liosta 이름들 = new cur_a_steach_Liosta(); 이름들.cuir_ris("가람"); 이름들.cuir_ris("누리"); às_chur.sgrìobh_loidhne(이름들.읽기(1));
        faclair 뜻 = new faclair(); 뜻.넣기("가람", "강"); System.gc(); às_chur.sgrìobh_loidhne(뜻.FIND_cur_a_steach("가람"));
        try { 문자.dì_chrioptaich_dàta(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { às_chur.sgrìobh_loidhne("UTF-8 Mearachd Diùlt"); }
        às_chur.sgrìobh_loidhne("한국어 leabhar_lann 완료");
    }
}
