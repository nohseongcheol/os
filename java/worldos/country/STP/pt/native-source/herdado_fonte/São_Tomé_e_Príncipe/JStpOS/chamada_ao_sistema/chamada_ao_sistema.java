// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.chamada_ao_sistema;

import São_Tomé_e_Príncipe.JStpOS.Memória_região.Gerenciador_de_Páginas;
import São_Tomé_e_Príncipe.JStpOS.Tarefas.Processo_VALOR;
import São_Tomé_e_Príncipe.JStpOS.Tarefas.Agendador;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.executável_carregador;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.sistema_de_arquivos;
import São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos.Arquivo_informações;
import São_Tomé_e_Príncipe.JStpOS.Núcleo.hardware_VALOR;
import São_Tomé_e_Príncipe.JStpOS.entrada_VALOR.entrada_gerente;
import São_Tomé_e_Príncipe.JStpOS.entrada_VALOR.entrada_Evento;

/** engos POSIX 1단계 호출의 Java 관리 계층이다. */
public final class chamada_ao_sistema {
    public static final int somente_leitura_sinalizar = 0;
    public static final int busca_START = 0;
    public static final int busca_em_dia = 1;
    public static final int PROCURAR_entrada_encerrar = 2;

    private final sistema_de_arquivos sistema_de_arquivos;
    private final Gerenciador_de_Páginas gestãoDePáginas;
    private final Agendador Agendador;
    private final executável_carregador carregador = new executável_carregador();
    private final hardware_VALOR celular_VALOR;
    private final entrada_gerente GestãoDeEntrada;

    public chamada_ao_sistema(sistema_de_arquivos sistema_de_arquivos, Gerenciador_de_Páginas gestãoDePáginas, Agendador Agendador, hardware_VALOR celular_VALOR, entrada_gerente GestãoDeEntrada) {
        this.sistema_de_arquivos = sistema_de_arquivos;
        this.gestãoDePáginas = gestãoDePáginas;
        this.Agendador = Agendador;
        this.celular_VALOR = celular_VALOR;
        this.GestãoDeEntrada = GestãoDeEntrada;
    }

    public int Processo_identificador(Processo_VALOR em_dia_Processo) {
        return em_dia_Processo.identificador_VALOR();
    }

    public int pai_Processo_identificador(Processo_VALOR em_dia_Processo) {
        return em_dia_Processo.pai_identificador();
    }

    public int Abrir(Processo_VALOR em_dia_Processo, String Nome, int sinalizar_VALOR) {
        if (sinalizar_VALOR != somente_leitura_sinalizar) {
            return -30;
        }
        return em_dia_Processo.Arquivo_descritor().Abrir(Nome);
    }

    public int Leitura(Processo_VALOR em_dia_Processo, int descritor_entrada, byte[] receber_destino, int Tamanho) {
        if (descritor_entrada == 0) {
            if (Tamanho <= 0 || receber_destino.length == 0) {
                return 0;
            }
            entrada_Evento Evento = GestãoDeEntrada.Avançar_Evento();
            if (Evento == null || Evento.tipo_de_evento() != entrada_Evento.Tipo_VALOR.Chave_inoperante) {
                return -11;
            }
            receber_destino[0] = (byte) Evento.primeiroValor();
            return 1;
        }
        return em_dia_Processo.Arquivo_descritor().Leitura(descritor_entrada, receber_destino, Tamanho);
    }

    public int Escrita(Processo_VALOR em_dia_Processo, int descritor_entrada, byte[] dados, int Tamanho) {
        if (descritor_entrada != 1 && descritor_entrada != 2) {
            return em_dia_Processo.Arquivo_descritor().TI_abrir(descritor_entrada) ? -30 : -9;
        }
        if (Tamanho < 0 || Tamanho > dados.length) {
            return -22;
        }
        celular_VALOR.saídaSérie(new String(dados, 0, Tamanho, java.nio.charset.StandardCharsets.UTF_8));
        return Tamanho;
    }

    public int Fechar(Processo_VALOR em_dia_Processo, int descritor_entrada) {
        return em_dia_Processo.Arquivo_descritor().Fechar(descritor_entrada);
    }

    public int mover_cargo(Processo_VALOR em_dia_Processo, int descritor_entrada, int valorDaDistância, int ação_raiz) {
        return em_dia_Processo.Arquivo_descritor().mover_cargo(descritor_entrada, valorDaDistância, ação_raiz);
    }

    public int Duplicar_descritor(Processo_VALOR em_dia_Processo, int descritor_entrada) {
        return em_dia_Processo.Arquivo_descritor().descritorClonado(descritor_entrada, 0);
    }

    public int duplicarDescritorNaPosição(Processo_VALOR em_dia_Processo, int descritor_entrada, int novoDescritor) {
        return em_dia_Processo.Arquivo_descritor().duplicarNaPosição(descritor_entrada, novoDescritor);
    }

    public int temAcesso(String Nome, int método_MODO) {
        Arquivo_informações msinfo32_exe = sistema_de_arquivos.msinfo32_exe(Nome);
        if (msinfo32_exe == null) {
            return -2;
        }
        if ((método_MODO & 1) != 0 && (msinfo32_exe.forma_Tipo() & 0111) == 0) {
            return -13;
        }
        if ((método_MODO & 2) != 0) {
            return -30;
        }
        return 0;
    }

    public int mudar_Lista_de_Tarefas(String Nome) {
        return "/".equals(Nome) ? 0 : -20;
    }

    public String em_dia_Lista_de_Tarefas(int receber_dimensionar) {
        return receber_dimensionar >= 2 ? "/" : null;
    }

    public int UID() { return 0; }
    public int efetivo_UID() { return 0; }
    public int GID() { return 0; }
    public int efetivo_GID() { return 0; }

    public int sincronizar_Arquivo(Processo_VALOR em_dia_Processo, int descritor_entrada) {
        return em_dia_Processo.Arquivo_descritor().msinfo32_exe(descritor_entrada) == null ? -9 : 0;
    }

    public void sincronizarTudo() {
        // em_dia_item 파일체계는 Leitura 전용이어서 밀어낼 자료가 없다.
    }

    public boolean TI_Terminal(Processo_VALOR em_dia_Processo, int descritor_entrada) {
        Arquivo_informações msinfo32_exe = em_dia_Processo.Arquivo_descritor().msinfo32_exe(descritor_entrada);
        return msinfo32_exe != null && (msinfo32_exe.forma_Tipo() & 0170000) == 0020000;
    }

    public int controlo_de_ficheiro(Processo_VALOR em_dia_Processo, int descritor_entrada, int comando, int parâmetro_argumento) {
        if (comando == 0) {
            return em_dia_Processo.Arquivo_descritor().descritorClonado(descritor_entrada, parâmetro_argumento);
        }
        if (comando == 1) {
            return em_dia_Processo.Arquivo_descritor().valorDeFechoAoExecutar(descritor_entrada);
        }
        if (comando == 2) {
            return em_dia_Processo.Arquivo_descritor().ativarFechoAoExecutar(descritor_entrada, (parâmetro_argumento & 1) != 0);
        }
        if (comando == 3) {
            return em_dia_Processo.Arquivo_descritor().msinfo32_exe(descritor_entrada) == null ? -9 : somente_leitura_sinalizar;
        }
        if (comando == 4) {
            return parâmetro_argumento == somente_leitura_sinalizar ? 0 : -30;
        }
        return -22;
    }

    public int Criar_entrada(String Nome, int Permissão_VALOR) {
        return -30;
    }

    public Arquivo_informações descritor_informações(Processo_VALOR em_dia_Processo, int descritor_entrada) {
        return em_dia_Processo.Arquivo_descritor().msinfo32_exe(descritor_entrada);
    }

    public Sistema_Detalhes Sistema_Detalhes() {
        return new Sistema_Detalhes("JStpOS", "JStpOS", "0.1", "Java managed kernel", "i386");
    }

    public Arquivo_informações Arquivo_informações(String Nome) {
        return sistema_de_arquivos.msinfo32_exe(Nome);
    }

    public Processo_VALOR clone_Processo(Processo_VALOR pai_VALOR) {
        return Agendador.clone_VALOR(pai_VALOR);
    }

    public int aguardarPeloProcessoFilho(Processo_VALOR pai_VALOR, int filho_identificador, boolean semBloqueio) {
        return Agendador.aguardarPeloProcessoFilho(pai_VALOR, filho_identificador, semBloqueio);
    }

    public int app_intervalo(Processo_VALOR em_dia_Processo, int novoFim) {
        int Anterior_encerrar = em_dia_Processo.app_intervalo();
        if (novoFim == 0) {
            return Anterior_encerrar;
        }
        if (novoFim < 0x06000000 || novoFim > 0x07000000) {
            return -12;
        }
        int primeiraPágina = Anterior_encerrar / Gerenciador_de_Páginas.tamanho_da_página;
        int últimaPágina = (novoFim + Gerenciador_de_Páginas.tamanho_da_página - 1) / Gerenciador_de_Páginas.tamanho_da_página;
        if (novoFim > Anterior_encerrar) {
            for (int ÍNDICE = primeiraPágina; ÍNDICE < últimaPágina; ÍNDICE++) {
                int Endereço = ÍNDICE * Gerenciador_de_Páginas.tamanho_da_página;
                try {
                    gestãoDePáginas.leitura_byte_VALOR(em_dia_Processo.espaço_de_endereço(), Endereço);
                } catch (IllegalStateException erro) {
                    gestãoDePáginas.MAP_página(em_dia_Processo.espaço_de_endereço(), Endereço, true);
                }
            }
        }
        em_dia_Processo.set_app_intervalo(novoFim);
        return novoFim;
    }

    public int aumentarLimiteDoSegmentoDeDados(Processo_VALOR em_dia_Processo, int incremento_valor) {
        int Anterior_encerrar = em_dia_Processo.app_intervalo();
        int resultado = app_intervalo(em_dia_Processo, Anterior_encerrar + incremento_valor);
        return resultado < 0 ? resultado : Anterior_encerrar;
    }

    public int Executar_comando(Processo_VALOR em_dia_Processo, byte[] executável) {
        return Executar_comando(em_dia_Processo, executável, new String[0], new String[0]);
    }

    public int Executar_comando(Processo_VALOR em_dia_Processo, byte[] executável, String[] parâmetro_argumento, String[] ambiente) {
        executável_carregador.foto foto_VALOR;
        try {
            foto_VALOR = carregador.Verificações(executável);
        } catch (IllegalArgumentException erro) {
            return -8;
        }
        if (parâmetro_argumento == null || ambiente == null || parâmetro_argumento.length > 16 || ambiente.length > 16) {
            return -7;
        }
        for (executável_carregador.seção_VALOR seção_VALOR : foto_VALOR.listaDeSecções()) {
            if ((seção_VALOR.sinalizar_VALOR() & 2) == 0 || seção_VALOR.Tamanho() == 0) {
                continue;
            }
            int primeiraPágina = seção_VALOR.Endereço() / Gerenciador_de_Páginas.tamanho_da_página;
            int últimaPágina = (seção_VALOR.Endereço() + seção_VALOR.Tamanho() + Gerenciador_de_Páginas.tamanho_da_página - 1) / Gerenciador_de_Páginas.tamanho_da_página;
            for (int ÍNDICE = primeiraPágina; ÍNDICE < últimaPágina; ÍNDICE++) {
                int Endereço = ÍNDICE * Gerenciador_de_Páginas.tamanho_da_página;
                try {
                    gestãoDePáginas.leitura_byte_VALOR(em_dia_Processo.espaço_de_endereço(), Endereço);
                    gestãoDePáginas.Bloqueado_alcance_gravar(em_dia_Processo.espaço_de_endereço(), Endereço, Gerenciador_de_Páginas.tamanho_da_página);
                } catch (IllegalStateException erro) {
                    gestãoDePáginas.MAP_página(em_dia_Processo.espaço_de_endereço(), Endereço, true);
                }
            }
            for (int ÍNDICE = 0; ÍNDICE < seção_VALOR.Tamanho(); ÍNDICE++) {
                byte VALOR = seção_VALOR.Tipo_VALOR() == 8 ? 0 : executável[seção_VALOR.Arquivo_cargo_2aa21a9a() + ÍNDICE];
                gestãoDePáginas.gravar_byte_VALOR(em_dia_Processo.espaço_de_endereço(), seção_VALOR.Endereço() + ÍNDICE, VALOR);
            }
        }
        em_dia_Processo.set_contexto(foto_VALOR.START_email(), parâmetro_argumento, ambiente);
        em_dia_Processo.Arquivo_descritor().fecharAoExecutar();
        return 0;
    }

    public void encerrar_app(Processo_VALOR em_dia_Processo, int Estado_VALOR) {
        em_dia_Processo.sair_app(Estado_VALOR);
    }
}
