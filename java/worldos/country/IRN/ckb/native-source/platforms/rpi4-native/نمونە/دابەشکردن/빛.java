// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int کۆ = 0;
        int زمارە = 1;
        while (زمارە <= 10) {
            کۆ = کۆ + زمارە;
            زمارە = زمارە + 1;
        }
        한국어.자체.دەرخستە.수쓰기(کۆ);
        한국어.자체.فایل.ڕایت_کردن("aot.txt", "한글 AOT فایل 😀");
        한국어.자체.دەرخستە.ڕایت_کردن_دێڕ(한국어.자체.فایل.읽기("aot.txt"));
    }
}
