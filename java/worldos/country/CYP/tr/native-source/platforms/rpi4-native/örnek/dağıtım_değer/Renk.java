// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class Renk {
    public static void main(String[] bağımsız_değişkenler) throws Exception {
        int SUM_değer = 0;
        int sayı = 1;
        while (sayı <= 10) {
            SUM_değer = SUM_değer + sayı;
            sayı = sayı + 1;
        }
        Türkçe.Öz.metinÇıktısı.sayıYaz(SUM_değer);
        Türkçe.Öz.dosya.Yazma("aot.txt", "한글 AOT dosya 😀");
        Türkçe.Öz.metinÇıktısı.yazma_hat(Türkçe.Öz.dosya.Okuma("aot.txt"));
    }
}
