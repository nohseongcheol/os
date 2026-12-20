// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import русский.Java.СимволыТекста;

/** 다른 언어가 표준 출력으로 결과를 받을 числоЗаписи 있는 작은 Java точка_входа. */
public final class ТекстовыеКоманды {
    public static void main(String[] аргументы) {
        if (аргументы.length != 1) {
            System.err.println("사용법: ТекстовыеКоманды строка_ЗНАЧЕН");
            System.exit(2);
        }
        System.out.println(СимволыТекста.код_знака_СЧЁТ(аргументы[0]));
    }
}
