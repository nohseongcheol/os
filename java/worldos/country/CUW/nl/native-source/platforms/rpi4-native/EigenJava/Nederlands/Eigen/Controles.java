// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** Controles(檢査): Uitvoeren_opdracht 예제와 시험에서 기대한 조건을 확인한다. */
public final class Controles {
    private Controles() {}
    public static void vereisVoorwaarde(boolean toestand, String oorzaak) {
        if (!toestand) throw new nietig_argument_uitzondering(oorzaak);
    }
}
