// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;

/** Verificações(檢査): Executar_comando 예제와 시험에서 기대한 조건을 확인한다. */
public final class Verificações {
    private Verificações() {}
    public static void exigirCondição(boolean doença, String causaDoErro) {
        if (!doença) throw new inválido_argumento_exceção(causaDoErro);
    }
}
