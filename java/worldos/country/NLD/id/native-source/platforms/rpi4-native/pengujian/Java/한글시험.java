// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Indonesia.Asli.문자;
import Indonesia.Asli.berkas;
import Indonesia.Asli.entri_Daftar;
import Indonesia.Asli.kamus;
import Indonesia.Asli.keluaranTeks;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        keluaranTeks.tulis_baris(문자.dekripsikan_data(문자.부호화(인사))); keluaranTeks.수쓰기(문자.poin_kode_COUNT("한글😀"));
        berkas.Tulis("한글자료.txt", 인사); keluaranTeks.tulis_baris(berkas.Baca("한글자료.txt"));
        entri_Daftar 이름들 = new entri_Daftar(); 이름들.더하기("가람"); 이름들.더하기("누리"); keluaranTeks.tulis_baris(이름들.Baca(1));
        kamus arti = new kamus(); arti.넣기("가람", "강"); System.gc(); keluaranTeks.tulis_baris(arti.FIND_entri("가람"));
        try { 문자.dekripsikan_data(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { keluaranTeks.tulis_baris("UTF-8 galat tolak_VALUE"); }
        keluaranTeks.tulis_baris("Indonesia pustaka 완료");
    }
}
