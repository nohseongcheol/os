// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import العربية.جافا.المحارف;

/** 다른 언어가 표준 출력으로 결과를 받을 رقم 있는 작은 Java نقطة_الإدخال. */
public final class أوامر_النص {
    public static void main(String[] وسائط) {
        if (وسائط.length != 1) {
            System.err.println("사용법: أوامر_النص سلسلة_قيمة");
            System.exit(2);
        }
        System.out.println(المحارف.عدد_نقاط_الترميز(وسائط[0]));
    }
}
