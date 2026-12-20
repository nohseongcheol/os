// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] आर्गुमेंट्स) throws Exception {
        int जोड़ = 0;
        int 수 = 1;
        while (수 <= 10) {
            जोड़ = जोड़ + 수;
            수 = 수 + 1;
        }
        한국어.자체.आउटपुट.수쓰기(जोड़);
        한국어.자체.फाइल.लिखू("aot.txt", "한글 AOT फाइल 😀");
        한국어.자체.आउटपुट.줄쓰기(한국어.자체.फाइल.पढ़ू("aot.txt"));
    }
}
