// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class ferramenta_entrada {
    public static int iniciar() {
        return espaço_do_utilizador.ferramenta_número() == 0 ? CompiladorJava.iniciar() : MáquinaVirtualJava.iniciar();
    }
}
