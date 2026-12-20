// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Македонски.자체;

/** 검사(檢査): Изврши_наредба 예제와 시험에서 기대한 조건을 확인한다. */
public final class 검사 {
    private 검사() {}
    public static void 참인지(boolean услов, String при́чина) {
        if (!услов) throw new неважечки_аргумент_исклучок(при́чина);
    }
}
