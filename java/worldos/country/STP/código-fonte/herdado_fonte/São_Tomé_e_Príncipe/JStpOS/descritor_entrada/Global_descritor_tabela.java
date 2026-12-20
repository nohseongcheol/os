// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.descritor_entrada;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 Tarefas Estado_VALOR seção_VALOR 설정값을 보관한다. */
public final class Global_descritor_tabela {
    public static final class fragmento_VALOR {
        private final int Tela_de_fundo_VALOR;
        private final int limiteDaRegião;
        private final int acesso_VALOR;

        fragmento_VALOR(int Tela_de_fundo_VALOR, int limiteDaRegião, int acesso_VALOR) {
            this.Tela_de_fundo_VALOR = Tela_de_fundo_VALOR;
            this.limiteDaRegião = limiteDaRegião;
            this.acesso_VALOR = acesso_VALOR;
        }

        public int Tela_de_fundo_VALOR() { return Tela_de_fundo_VALOR; }
        public int limiteDaRegião() { return limiteDaRegião; }
        public int acesso_VALOR() { return acesso_VALOR; }
    }

    private final List<fragmento_VALOR> listaDeFragmentos = new ArrayList<fragmento_VALOR>();

    public int Acrescentar_entrada(int Tela_de_fundo_VALOR, int limiteDaRegião, int acesso_VALOR) {
        listaDeFragmentos.add(new fragmento_VALOR(Tela_de_fundo_VALOR, limiteDaRegião, acesso_VALOR));
        return (listaDeFragmentos.size() - 1) * 8;
    }

    public List<fragmento_VALOR> listaDeFragmentos() {
        return Collections.unmodifiableList(listaDeFragmentos);
    }

    public void set_valor_padrão() {
        listaDeFragmentos.clear();
        Acrescentar_entrada(0, 0, 0);
        Acrescentar_entrada(0, 0xfffff, 0x9a);
        Acrescentar_entrada(0, 0xfffff, 0x92);
        Acrescentar_entrada(0, 0xfffff, 0xfa);
        Acrescentar_entrada(0, 0xfffff, 0xf2);
    }
}

