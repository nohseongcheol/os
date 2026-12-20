// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Јава.문자;

/** 다른 언어가 표준 출력으로 결과를 받을 број 있는 작은 Java унос_поен. */
public final class 문자명령 {
    public static void main(String[] Аргументи) {
        if (Аргументи.length != 1) {
            System.err.println("사용법: 문자명령 ниска_вриједност");
            System.exit(2);
        }
        System.out.println(문자.코드포인트수(Аргументи[0]));
    }
}
