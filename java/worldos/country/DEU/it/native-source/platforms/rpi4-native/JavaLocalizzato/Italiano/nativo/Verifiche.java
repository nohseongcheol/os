// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** Verifiche(檢査): Esegui_comando 예제와 시험에서 기대한 조건을 확인한다. */
public final class Verifiche {
    private Verifiche() {}
    public static void richiediCondizione(boolean condizione, String causa) {
        if (!condizione) throw new non_valida_argomento_eccezione(causa);
    }
}
