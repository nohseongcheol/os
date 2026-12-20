// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;

/** Denetimler(檢査): yürütmek_komut 예제와 시험에서 기대한 조건을 확인한다. */
public final class Denetimler {
    private Denetimler() {}
    public static void zorunluTut(boolean koşul, String sebep) {
        if (!koşul) throw new geçersiz_bağımsız_değişken_özel_durum(sebep);
    }
}
