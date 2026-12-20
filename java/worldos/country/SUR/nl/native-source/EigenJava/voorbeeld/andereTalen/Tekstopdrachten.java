// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Nederlands.Javataal.Tekens;

/** 다른 언어가 표준 출력으로 결과를 받을 nummer 있는 작은 Java beginpunt. */
public final class Tekstopdrachten {
    public static void main(String[] argumenten) {
        if (argumenten.length != 1) {
            System.err.println("사용법: Tekstopdrachten tekenreeks_WAARDE");
            System.exit(2);
        }
        System.out.println(Tekens.codepoint_AANTAL(argumenten[0]));
    }
}
