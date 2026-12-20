// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.sistema_de_arquivos;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 ficheiro 설명을 유지한다. */
public final class Arquivo_descritor_tabela {
    private static final int descritorMáximo = 32;

    private static final class descritor_entrada {
        private final sistema_de_arquivos.ficheiroAberto ficheiroAberto;
        private boolean fecharAoExecutar;

        descritor_entrada(sistema_de_arquivos.ficheiroAberto ficheiroAberto) {
            this.ficheiroAberto = ficheiroAberto;
        }
    }

    private final sistema_de_arquivos sistema_de_arquivos;
    private final Map<Integer, descritor_entrada> entradasDeDescritores = new HashMap<Integer, descritor_entrada>();

    public Arquivo_descritor_tabela(sistema_de_arquivos sistema_de_arquivos) {
        this.sistema_de_arquivos = sistema_de_arquivos;
    }

    public int Abrir(String Nome) {
        sistema_de_arquivos.ficheiroAberto ficheiroAberto = sistema_de_arquivos.Abrir(Nome);
        if (ficheiroAberto == null) {
            return -2;
        }
        int ÍNDICE = vazio_ÍNDICE(3);
        if (ÍNDICE < 0) {
            return -24;
        }
        entradasDeDescritores.put(Integer.valueOf(ÍNDICE), new descritor_entrada(ficheiroAberto));
        return ÍNDICE;
    }

    public int Leitura(int ÍNDICE, byte[] receber_destino, int Tamanho) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        if (Tamanho < 0 || Tamanho > receber_destino.length) {
            return -22;
        }
        int dadosResiduais = entrada_VALOR_962f286b.ficheiroAberto.dados.length - entrada_VALOR_962f286b.ficheiroAberto.posição;
        int leitura_dimensionar = Math.min(Tamanho, Math.max(dadosResiduais, 0));
        System.arraycopy(entrada_VALOR_962f286b.ficheiroAberto.dados, entrada_VALOR_962f286b.ficheiroAberto.posição, receber_destino, 0, leitura_dimensionar);
        entrada_VALOR_962f286b.ficheiroAberto.posição += leitura_dimensionar;
        return leitura_dimensionar;
    }

    public int mover_cargo(int ÍNDICE, int valorDaDistância, int ação_raiz) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        int Tela_de_fundo_VALOR;
        if (ação_raiz == 0) {
            Tela_de_fundo_VALOR = 0;
        } else if (ação_raiz == 1) {
            Tela_de_fundo_VALOR = entrada_VALOR_962f286b.ficheiroAberto.posição;
        } else if (ação_raiz == 2) {
            Tela_de_fundo_VALOR = entrada_VALOR_962f286b.ficheiroAberto.dados.length;
        } else {
            return -22;
        }
        int novaPosição = Tela_de_fundo_VALOR + valorDaDistância;
        if (novaPosição < 0) {
            return -22;
        }
        entrada_VALOR_962f286b.ficheiroAberto.posição = novaPosição;
        return novaPosição;
    }

    public int Fechar(int ÍNDICE) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.remove(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        entrada_VALOR_962f286b.ficheiroAberto.Referência_CONT_NÚM--;
        return 0;
    }

    public int descritorClonado(int ÍNDICE, int númeroMínimo) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        int Novo_Número = vazio_ÍNDICE(númeroMínimo);
        if (Novo_Número < 0) {
            return -24;
        }
        entrada_VALOR_962f286b.ficheiroAberto.Referência_CONT_NÚM++;
        entradasDeDescritores.put(Integer.valueOf(Novo_Número), new descritor_entrada(entrada_VALOR_962f286b.ficheiroAberto));
        return Novo_Número;
    }

    public int duplicarNaPosição(int ÍNDICE, int Novo_Número) {
        if (ÍNDICE == Novo_Número) {
            return entradasDeDescritores.containsKey(Integer.valueOf(ÍNDICE)) ? ÍNDICE : -9;
        }
        if (Novo_Número < 0 || Novo_Número >= descritorMáximo) {
            return -9;
        }
        descritor_entrada original = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (original == null) {
            return -9;
        }
        if (entradasDeDescritores.containsKey(Integer.valueOf(Novo_Número))) {
            Fechar(Novo_Número);
        }
        original.ficheiroAberto.Referência_CONT_NÚM++;
        entradasDeDescritores.put(Integer.valueOf(Novo_Número), new descritor_entrada(original.ficheiroAberto));
        return Novo_Número;
    }

    public int ativarFechoAoExecutar(int ÍNDICE, boolean VALOR) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        entrada_VALOR_962f286b.fecharAoExecutar = VALOR;
        return 0;
    }

    public int valorDeFechoAoExecutar(int ÍNDICE) {
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return -9;
        }
        return entrada_VALOR_962f286b.fecharAoExecutar ? 1 : 0;
    }

    public Arquivo_informações msinfo32_exe(int ÍNDICE) {
        if (ÍNDICE >= 0 && ÍNDICE <= 2) {
            return new Arquivo_informações(0, 0020666);
        }
        descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(Integer.valueOf(ÍNDICE));
        if (entrada_VALOR_962f286b == null) {
            return null;
        }
        return new Arquivo_informações(entrada_VALOR_962f286b.ficheiroAberto.dados.length, 0100444);
    }

    public void fecharAoExecutar() {
        Integer[] número_Lista = entradasDeDescritores.keySet().toArray(new Integer[0]);
        for (Integer ÍNDICE : número_Lista) {
            descritor_entrada entrada_VALOR_962f286b = entradasDeDescritores.get(ÍNDICE);
            if (entrada_VALOR_962f286b != null && entrada_VALOR_962f286b.fecharAoExecutar) {
                Fechar(ÍNDICE.intValue());
            }
        }
    }

    public boolean TI_abrir(int ÍNDICE) {
        return entradasDeDescritores.containsKey(Integer.valueOf(ÍNDICE));
    }

    public Arquivo_descritor_tabela clone_VALOR() {
        Arquivo_descritor_tabela resultado = new Arquivo_descritor_tabela(sistema_de_arquivos);
        for (Map.Entry<Integer, descritor_entrada> entrada_VALOR_962f286b : entradasDeDescritores.entrySet()) {
            entrada_VALOR_962f286b.getValue().ficheiroAberto.Referência_CONT_NÚM++;
            descritor_entrada novoDescritor = new descritor_entrada(entrada_VALOR_962f286b.getValue().ficheiroAberto);
            novoDescritor.fecharAoExecutar = entrada_VALOR_962f286b.getValue().fecharAoExecutar;
            resultado.entradasDeDescritores.put(entrada_VALOR_962f286b.getKey(), novoDescritor);
        }
        return resultado;
    }

    private int vazio_ÍNDICE(int númeroMínimo) {
        for (int ÍNDICE = Math.max(0, númeroMínimo); ÍNDICE < descritorMáximo; ÍNDICE++) {
            if (!entradasDeDescritores.containsKey(Integer.valueOf(ÍNDICE))) {
                return ÍNDICE;
            }
        }
        return -1;
    }
}
