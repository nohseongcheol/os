// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** göreviYap yazışma_değer: 하나의 yürütmek_komut akış_değer. Öz JVM 안에서 komut 수를 기준으로 번갈아 실행한다. */
public final class göreviYap {
    private göreviYap() {}
    public static arkaPlanGörevi çalıştır(ÇalıştırılabilirGörev Görev_Eylem) { arkaPlanGörevi yazışma_değer = new arkaPlanGörevi(Görev_Eylem); yazışma_değer.Start_Görev(); return yazışma_değer; }
    public static void beklemeyeGeç(arkaPlanGörevi yazışma_değer) throws BeklemeKesildiİstisnası { yazışma_değer.beklemeyeGeç(); }
    public static boolean hayattaMı(arkaPlanGörevi yazışma_değer) { return yazışma_değer.hayattaMı(); }
    public static void ÖDEME_Görev() { arkaPlanGörevi.ÖDEME_Görev(); }
}
