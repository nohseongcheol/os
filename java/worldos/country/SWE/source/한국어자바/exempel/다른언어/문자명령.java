// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Svenska.Java.문자;

/** 다른 언어가 표준 출력으로 결과를 받을 nummer 있는 작은 Java startpunkt. */
public final class 문자명령 {
    public static void main(String[] argument) {
        if (argument.length != 1) {
            System.err.println("사용법: 문자명령 sträng_värde");
            System.exit(2);
        }
        System.out.println(문자.kodpunkt_ANTAL(argument[0]));
    }
}
