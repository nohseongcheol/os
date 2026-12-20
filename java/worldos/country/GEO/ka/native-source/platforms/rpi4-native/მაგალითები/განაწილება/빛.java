// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] არგუმენტები) throws Exception {
        int ჯამი = 0;
        int 수 = 1;
        while (수 <= 10) {
            ჯამი = ჯამი + 수;
            수 = 수 + 1;
        }
        한국어.자체.გამოტანა.수쓰기(ჯამი);
        한국어.자체.ფაილი.ჩაწერა("aot.txt", "한글 AOT ფაილი 😀");
        한국어.자체.გამოტანა.ჩაწერა_ხაზი(한국어.자체.ფაილი.კითხვა("aot.txt"));
    }
}
