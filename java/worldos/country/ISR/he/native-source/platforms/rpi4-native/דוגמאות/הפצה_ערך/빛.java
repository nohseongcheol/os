// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] ארגומנטים) throws Exception {
        int סְכוּם = 0;
        int 수 = 1;
        while (수 <= 10) {
            סְכוּם = סְכוּם + 수;
            수 = 수 + 1;
        }
        עברית.עצמי.פלטטקסט.수쓰기(סְכוּם);
        עברית.עצמי.קובץ.כתוב("aot.txt", "한글 AOT קובץ 😀");
        עברית.עצמי.פלטטקסט.כתיבה_קו(עברית.עצמי.קובץ.קרא("aot.txt"));
    }
}
