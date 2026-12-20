// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Portugal.JPrtOS.Entrada;

public final class 입력사건 {
    public enum tipo {
        키누름,
        키놓음,
        쥐이동,
        쥐단추누름,
        쥐단추놓음
    }

    private final tipo 사건종류;
    private final int 첫째값;
    private final int SEGUNDO_VALOR;

    public 입력사건(tipo 사건종류, int 첫째값, int SEGUNDO_VALOR) {
        this.사건종류 = 사건종류;
        this.첫째값 = 첫째값;
        this.SEGUNDO_VALOR = SEGUNDO_VALOR;
    }

    public tipo 사건종류() {
        return 사건종류;
    }

    public int 첫째값() {
        return 첫째값;
    }

    public int SEGUNDO_VALOR() {
        return SEGUNDO_VALOR;
    }
}

