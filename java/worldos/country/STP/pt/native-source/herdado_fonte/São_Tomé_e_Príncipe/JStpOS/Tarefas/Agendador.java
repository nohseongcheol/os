// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.Tarefas;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import São_Tomé_e_Príncipe.JStpOS.Memória_região.Gerenciador_de_Páginas;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.Arquivo_descritor_tabela;

/** Processo_VALOR 식별자와 라운드로빈 Preparar 대기열을 관리한다. */
public final class Agendador {
    private final Gerenciador_de_Páginas gestãoDePáginas;
    private final Map<Integer, Processo_VALOR> Lista_de_Processos = new HashMap<Integer, Processo_VALOR>();
    private final Queue<Processo_VALOR> filaDeTarefasProntas = new ArrayDeque<Processo_VALOR>();
    private int Avançar_identificador = 1;

    public Agendador(Gerenciador_de_Páginas gestãoDePáginas) {
        this.gestãoDePáginas = gestãoDePáginas;
    }

    public Processo_VALOR primeiroProcesso(Arquivo_descritor_tabela Arquivo_descritor) {
        Processo_VALOR novoProcesso = new Processo_VALOR(alocar_identificador(), 0, gestãoDePáginas.novoEspaçoDeEndereços(), Arquivo_descritor);
        Lista_de_Processos.put(Integer.valueOf(novoProcesso.identificador_VALOR()), novoProcesso);
        filaDeTarefasProntas.offer(novoProcesso);
        return novoProcesso;
    }

    public Processo_VALOR clone_VALOR(Processo_VALOR pai_VALOR) {
        Processo_VALOR filho_VALOR = new Processo_VALOR(
                alocar_identificador(),
                pai_VALOR.identificador_VALOR(),
                gestãoDePáginas.clone_COW(pai_VALOR.espaço_de_endereço()),
                pai_VALOR.Arquivo_descritor().clone_VALOR());
        filho_VALOR.set_app_intervalo(pai_VALOR.app_intervalo());
        Lista_de_Processos.put(Integer.valueOf(filho_VALOR.identificador_VALOR()), filho_VALOR);
        filaDeTarefasProntas.offer(filho_VALOR);
        return filho_VALOR;
    }

    public Processo_VALOR Avançar_Processo() {
        int cheque_CONT_NÚM = filaDeTarefasProntas.size();
        for (int ÍNDICE = 0; ÍNDICE < cheque_CONT_NÚM; ÍNDICE++) {
            Processo_VALOR Avançar_item = filaDeTarefasProntas.poll();
            if (Avançar_item != null && (Avançar_item.Estado_VALOR() == Processo_Estado.Preparar || Avançar_item.Estado_VALOR() == Processo_Estado.Executar_comando)) {
                Avançar_item.set_Estado(Processo_Estado.Executar_comando);
                filaDeTarefasProntas.offer(Avançar_item);
                return Avançar_item;
            }
        }
        return null;
    }

    public int aguardarPeloProcessoFilho(Processo_VALOR pai_VALOR, int filho_identificador, boolean semBloqueio) {
        for (Processo_VALOR candidato : Lista_de_Processos.values()) {
            if (candidato.pai_identificador() != pai_VALOR.identificador_VALOR()) {
                continue;
            }
            if (filho_identificador > 0 && candidato.identificador_VALOR() != filho_identificador) {
                continue;
            }
            if (candidato.Estado_VALOR() == Processo_Estado.sair_app) {
                int resultado = (candidato.código_de_saída() & 0xff) << 8;
                Lista_de_Processos.remove(Integer.valueOf(candidato.identificador_VALOR()));
                return resultado;
            }
            return semBloqueio ? 0 : -11;
        }
        return -10;
    }

    public Processo_VALOR PROCURAR_Processo(int identificador_VALOR) {
        return Lista_de_Processos.get(Integer.valueOf(identificador_VALOR));
    }

    private int alocar_identificador() {
        return Avançar_identificador++;
    }
}
