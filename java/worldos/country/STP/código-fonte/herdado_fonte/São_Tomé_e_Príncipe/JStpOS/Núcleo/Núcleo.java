// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.Núcleo;

import São_Tomé_e_Príncipe.JStpOS.Memória_região.Memória_gerente;
import São_Tomé_e_Príncipe.JStpOS.Memória_região.Gerenciador_de_Páginas;
import São_Tomé_e_Príncipe.JStpOS.entrada_VALOR.entrada_gerente;
import São_Tomé_e_Príncipe.JStpOS.Tarefas.Processo_VALOR;
import São_Tomé_e_Príncipe.JStpOS.Tarefas.Agendador;
import São_Tomé_e_Príncipe.JStpOS.chamada_ao_sistema.chamada_ao_sistema;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.Arquivo_descritor_tabela;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.sistema_de_arquivos;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class Núcleo {
    private final hardware_VALOR celular_VALOR;
    private final Memória_gerente Memória_região = new Memória_gerente(32 * 1024 * 1024);
    private final Gerenciador_de_Páginas gestãoDePáginas = new Gerenciador_de_Páginas();
    private final sistema_de_arquivos sistema_de_arquivos = new sistema_de_arquivos();
    private final Agendador Agendador = new Agendador(gestãoDePáginas);
    private final entrada_gerente GestãoDeEntrada = new entrada_gerente(256);
    private final Processo_VALOR primeiroProcesso;
    private final chamada_ao_sistema chamada_ao_sistema;

    public Núcleo(hardware_VALOR celular_VALOR) {
        this.celular_VALOR = celular_VALOR;
        primeiroProcesso = Agendador.primeiroProcesso(new Arquivo_descritor_tabela(sistema_de_arquivos));
        chamada_ao_sistema = new chamada_ao_sistema(sistema_de_arquivos, gestãoDePáginas, Agendador, celular_VALOR, GestãoDeEntrada);
    }

    public void iniciar() {
        celular_VALOR.saídaSérie("=== JStpOS 관리 kernel_VALOR ===\n");
    }

    public void Executar_etapa() {
        celular_VALOR.pararProcessador();
    }

    public Memória_gerente Memória_região() {
        return Memória_região;
    }

    public Gerenciador_de_Páginas gestãoDePáginas() {
        return gestãoDePáginas;
    }

    public sistema_de_arquivos sistema_de_arquivos() {
        return sistema_de_arquivos;
    }

    public Agendador Agendador() {
        return Agendador;
    }

    public entrada_gerente GestãoDeEntrada() {
        return GestãoDeEntrada;
    }

    public Processo_VALOR primeiroProcesso() {
        return primeiroProcesso;
    }

    public chamada_ao_sistema chamada_ao_sistema() {
        return chamada_ao_sistema;
    }
}
