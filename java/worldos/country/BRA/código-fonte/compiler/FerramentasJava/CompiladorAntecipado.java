// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java aula_VALOR 파일에서 독립 ARM64 커널용 C 원문을 만든다. host JDK에서 실행한다. */
public final class CompiladorAntecipado {
    static final class Tradução_erro extends RuntimeException {
        Tradução_erro(String descrição) { super(descrição); }
    }
    static final class dados_Leitor {
        final byte[] dados;
        int posição;
        dados_Leitor(byte[] entrada_dados) { dados = entrada_dados; }
        byte[] Leitura(int duração_VALOR) {
            if (duração_VALOR < 0 || duração_VALOR > dados.length - posição) throw new Tradução_erro("잘린 aula_VALOR 또는 comando dados");
            byte[] resultado = Arrays.copyOfRange(dados, posição, posição + duração_VALOR); posição += duração_VALOR; return resultado;
        }
        int leitura_byte() { if (posição >= dados.length) throw new Tradução_erro("잘린 comando dados"); return dados[posição++] & 255; }
        int lerInteiroDe16Bits() { return (leitura_byte() << 8) | leitura_byte(); }
        int leitura_INT() { return (lerInteiroDe16Bits() << 16) | lerInteiroDe16Bits(); }
        int lerByteComSinal() { return (byte) leitura_byte(); }
        int lerInteiroCurtoComSinal() { return (short) lerInteiroDe16Bits(); }
    }
    static final class membro_dados {
        final int acesso_entrada;
        final String Nome, valorDaDescrição;
        final Map<String, byte[]> valor_do_atributo;
        membro_dados(int acesso_VALOR, String nome_VALOR, String descritor_dados, Map<String, byte[]> atributo_dados) {
            acesso_entrada = acesso_VALOR; Nome = nome_VALOR; valorDaDescrição = descritor_dados; valor_do_atributo = atributo_dados;
        }
    }
    static final class método_Referência implements Comparable<método_Referência> {
        final String proprietário_VALOR, Nome, valorDaDescrição;
        método_Referência(String valorPróprio, String nome_VALOR, String descritor_dados) { proprietário_VALOR = valorPróprio; Nome = nome_VALOR; valorDaDescrição = descritor_dados; }
        String[] componentes() { return new String[]{proprietário_VALOR, Nome, valorDaDescrição}; }
        public int compareTo(método_Referência par_VALOR) {
            int Comparação_VALOR = proprietário_VALOR.compareTo(par_VALOR.proprietário_VALOR);
            if (Comparação_VALOR == 0) Comparação_VALOR = Nome.compareTo(par_VALOR.Nome);
            return Comparação_VALOR == 0 ? valorDaDescrição.compareTo(par_VALOR.valorDaDescrição) : Comparação_VALOR;
        }
        public boolean equals(Object par_VALOR) { return par_VALOR instanceof método_Referência && compareTo((método_Referência) par_VALOR) == 0; }
        public int hashCode() { return Objects.hash(proprietário_VALOR, Nome, valorDaDescrição); }
    }
    static final class aula_dados {
        final int[] constante_Tipo;
        final Object[] constante_dados;
        final String Nome;
        final List<membro_dados> valor_do_campo, FUNÇÃO_VALOR;
        aula_dados(Path caminho) throws IOException {
            dados_Leitor Leitor_VALOR = new dados_Leitor(Files.readAllBytes(caminho));
            if (Leitor_VALOR.leitura_INT() != 0xcafebabe) throw new Tradução_erro("Java aula_VALOR 표식이 아님");
            Leitor_VALOR.Leitura(4);
            int item_CONT_NÚM = Leitor_VALOR.lerInteiroDe16Bits(); constante_Tipo = new int[item_CONT_NÚM]; constante_dados = new Object[item_CONT_NÚM];
            for (int índiceOrdinal = 1; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) {
                int Tipo_VALOR = Leitor_VALOR.leitura_byte(); constante_Tipo[índiceOrdinal] = Tipo_VALOR;
                switch (Tipo_VALOR) {
                    case 1:
                        int duração_VALOR = Leitor_VALOR.lerInteiroDe16Bits();
                        byte[] caractere_buffer = Leitor_VALOR.Leitura(duração_VALOR), dadosComPrefixoDeComprimento = new byte[duração_VALOR + 2];
                        dadosComPrefixoDeComprimento[0] = (byte)(duração_VALOR >> 8); dadosComPrefixoDeComprimento[1] = (byte)duração_VALOR;
                        System.arraycopy(caractere_buffer, 0, dadosComPrefixoDeComprimento, 2, duração_VALOR);
                        constante_dados[índiceOrdinal] = new DataInputStream(new ByteArrayInputStream(dadosComPrefixoDeComprimento)).readUTF(); break;
                    case 3: constante_dados[índiceOrdinal] = Leitor_VALOR.leitura_INT(); break;
                    case 4: Leitor_VALOR.Leitura(4); break;
                    case 5: case 6: Leitor_VALOR.Leitura(8); índiceOrdinal++; break;
                    case 7: case 8: case 16: constante_dados[índiceOrdinal] = Leitor_VALOR.lerInteiroDe16Bits(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        constante_dados[índiceOrdinal] = new int[]{Leitor_VALOR.lerInteiroDe16Bits(), Leitor_VALOR.lerInteiroDe16Bits()}; break;
                    case 15: constante_dados[índiceOrdinal] = new int[]{Leitor_VALOR.leitura_byte(), Leitor_VALOR.lerInteiroDe16Bits()}; break;
                    default: throw new Tradução_erro("지원하지 않는 constante_VALOR Tipo_VALOR: " + Tipo_VALOR);
                }
            }
            Leitor_VALOR.lerInteiroDe16Bits(); Nome = nome_da_classe(Leitor_VALOR.lerInteiroDe16Bits());
            if (!nome_da_classe(Leitor_VALOR.lerInteiroDe16Bits()).equals("java/lang/Object") || Leitor_VALOR.lerInteiroDe16Bits() != 0)
                throw new Tradução_erro(Nome + ": 상속 및 인터페이스 nãoSuportado");
            valor_do_campo = lerMembros(Leitor_VALOR); FUNÇÃO_VALOR = lerMembros(Leitor_VALOR); leitura_características(Leitor_VALOR);
            if (Leitor_VALOR.posição != Leitor_VALOR.dados.length) throw new Tradução_erro("aula_VALOR 뒤에 남은 dados");
        }
        String Caracteres(int ÍNDICE) {
            if (ÍNDICE < 1 || ÍNDICE >= constante_Tipo.length || constante_Tipo[ÍNDICE] != 1) throw new Tradução_erro("Caracteres constante_VALOR ÍNDICE erro");
            return (String) constante_dados[ÍNDICE];
        }
        String nome_da_classe(int ÍNDICE) {
            if (ÍNDICE < 1 || ÍNDICE >= constante_Tipo.length || constante_Tipo[ÍNDICE] != 7) throw new Tradução_erro("aula_VALOR Referência erro");
            return Caracteres((Integer)constante_dados[ÍNDICE]);
        }
        método_Referência Referência(int ÍNDICE) {
            if (ÍNDICE < 1 || ÍNDICE >= constante_Tipo.length || constante_Tipo[ÍNDICE] < 9 || constante_Tipo[ÍNDICE] > 11) throw new Tradução_erro("멤버 Referência erro");
            int[] emparelhar_VALOR = (int[])constante_dados[ÍNDICE], nome_emparelhar = (int[])constante_dados[emparelhar_VALOR[1]];
            return new método_Referência(nome_da_classe(emparelhar_VALOR[0]), Caracteres(nome_emparelhar[0]), Caracteres(nome_emparelhar[1]));
        }
        Map<String, byte[]> leitura_características(dados_Leitor Leitor_VALOR) {
            Map<String, byte[]> resultado = new LinkedHashMap<>();
            int item_CONT_NÚM = Leitor_VALOR.lerInteiroDe16Bits();
            for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) {
                String atributo_nome = Caracteres(Leitor_VALOR.lerInteiroDe16Bits()); byte[] VALOR = Leitor_VALOR.Leitura(Leitor_VALOR.leitura_INT());
                if (resultado.put(atributo_nome, VALOR) != null) throw new Tradução_erro("겹친 valor_do_atributo: " + atributo_nome);
            }
            return resultado;
        }
        List<membro_dados> lerMembros(dados_Leitor Leitor_VALOR) {
            List<membro_dados> resultado = new ArrayList<>(); int item_CONT_NÚM = Leitor_VALOR.lerInteiroDe16Bits();
            for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) {
                int acesso_entrada = Leitor_VALOR.lerInteiroDe16Bits(); String método_entrada_nome = Caracteres(Leitor_VALOR.lerInteiroDe16Bits()), valorDaDescrição = Caracteres(Leitor_VALOR.lerInteiroDe16Bits());
                resultado.add(new membro_dados(acesso_entrada, método_entrada_nome, valorDaDescrição, leitura_características(Leitor_VALOR)));
            }
            return resultado;
        }
    }
    static final class método_descritor {
        final List<String> argumentos = new ArrayList<>();
        final String devolver_RC;
        método_descritor(String valorDaDescrição) {
            if (!valorDaDescrição.startsWith("(")) throw new Tradução_erro("FUNÇÃO_VALOR valorDaDescrição erro: " + valorDaDescrição);
            int extremidadeFinal = valorDaDescrição.indexOf(')'); if (extremidadeFinal < 0) throw new Tradução_erro("FUNÇÃO_VALOR valorDaDescrição erro: " + valorDaDescrição);
            argumentos.addAll(analisarTipos(valorDaDescrição.substring(1, extremidadeFinal)));
            List<String> valoresDevolvidos = analisarTipos(valorDaDescrição.substring(extremidadeFinal + 1));
            if (argumentos.contains("V") || valoresDevolvidos.size() != 1) throw new Tradução_erro("FUNÇÃO_VALOR valorDaDescrição erro: " + valorDaDescrição);
            devolver_RC = valoresDevolvidos.get(0);
        }
    }
    static List<String> analisarTipos(String valorDaDescrição) {
        List<String> resultado = new ArrayList<>();
        String[] formatoPermitido = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int posição = 0; posição < valorDaDescrição.length();) {
            String seleção_VALOR = null;
            for (String formato_VALOR : formatoPermitido) if (valorDaDescrição.startsWith(formato_VALOR, posição)) { seleção_VALOR = formato_VALOR; break; }
            if (seleção_VALOR == null) throw new Tradução_erro("지원하지 않는 tipo_de_dados: " + valorDaDescrição);
            resultado.add(seleção_VALOR); posição += seleção_VALOR.length();
        }
        return resultado;
    }
    static String símbolo(String Tipo_VALOR, String... componentes) {
        try {
            byte[] hash_Arquivo = MessageDigest.getInstance("SHA-256").digest(String.join("\0", componentes).getBytes(StandardCharsets.UTF_8));
            StringBuilder texto = new StringBuilder("j_" + Tipo_VALOR + "_");
            for (int índiceOrdinal = 0; índiceOrdinal < 12; índiceOrdinal++) texto.append(String.format(Locale.ROOT, "%02x", hash_Arquivo[índiceOrdinal] & 255));
            return texto.toString();
        } catch (Exception erro) { throw new Tradução_erro(erro.toString()); }
    }
    final Map<String, aula_dados> listaDeClasses = new TreeMap<>();
    final Map<método_Referência, membro_dados> listaDeMétodos = new TreeMap<>(), listaDeCampos = new TreeMap<>();
    final Map<String, String> valoresDeCadeias = new LinkedHashMap<>(), computador_Functions = new LinkedHashMap<>();
    final String execução_alvo, computador_aula;
    final int heap_Contagem_de_Palavras;
    final Path recurso_caminho;
    CompiladorAntecipado(List<Path> caminho_Lista, String meta, int númeroDePalavrasLéxicas, Path recurso_VALOR) throws IOException {
        if ((!meta.equals("kernel") && !meta.equals("user")) || númeroDePalavrasLéxicas < 1024 || númeroDePalavrasLéxicas > 1048576) throw new Tradução_erro("Executar_comando meta 또는 Memória_VALOR email_região Tamanho erro");
        execução_alvo = meta; heap_Contagem_de_Palavras = númeroDePalavrasLéxicas; recurso_caminho = recurso_VALOR;
        // 이 이름도 국가별 fonte_árvore gerar 시 해당 언어로 옮긴다.
        computador_aula = meta.equals("kernel") ? "Quadro" : "espaço_do_utilizador";
        for (String linha_de_entrada : Files.readAllLines(recurso_VALOR.resolve("FunçõesMáquina.tsv"), StandardCharsets.UTF_8)) {
            String[] componentes = linha_de_entrada.split("\t", -1);
            if (componentes.length != 4) throw new Tradução_erro("computador FUNÇÃO_VALOR dados erro");
            if (componentes[0].equals(meta)) computador_Functions.put(componentes[1] + componentes[2], componentes[3]);
        }
        for (Path caminho : caminho_Lista) {
            aula_dados dados = new aula_dados(caminho);
            if (listaDeClasses.put(dados.Nome, dados) != null) throw new Tradução_erro("중복 aula_VALOR: " + dados.Nome);
            for (membro_dados valor_do_campo : dados.valor_do_campo) {
                if ((valor_do_campo.acesso_entrada & 8) == 0 || analisarTipos(valor_do_campo.valorDaDescrição).equals(Collections.singletonList("V"))) throw new Tradução_erro("estático_VALOR 필드만 Suporte_VALOR");
                if (listaDeCampos.put(new método_Referência(dados.Nome, valor_do_campo.Nome, valor_do_campo.valorDaDescrição), valor_do_campo) != null) throw new Tradução_erro("중복 valor_do_campo");
            }
            for (membro_dados FUNÇÃO_VALOR : dados.FUNÇÃO_VALOR) {
                if (FUNÇÃO_VALOR.Nome.equals("<init>")) continue;
                if ((FUNÇÃO_VALOR.acesso_entrada & 8) == 0 || (FUNÇÃO_VALOR.acesso_entrada & (0x20 | 0x400)) != 0) throw new Tradução_erro("estático_VALOR 비동기화 함수만 Suporte_VALOR");
                new método_descritor(FUNÇÃO_VALOR.valorDaDescrição);
                if (listaDeMétodos.put(new método_Referência(dados.Nome, FUNÇÃO_VALOR.Nome, FUNÇÃO_VALOR.valorDaDescrição), FUNÇÃO_VALOR) != null) throw new Tradução_erro("중복 FUNÇÃO_VALOR");
            }
        }
    }
    String cadeia_símbolo(String texto) { return valoresDeCadeias.computeIfAbsent(texto, VALOR -> "j_text_" + valoresDeCadeias.size()); }
    String expressão_de_constante(aula_dados dados, int ÍNDICE) {
        if (ÍNDICE < 1 || ÍNDICE >= dados.constante_Tipo.length) throw new Tradução_erro("constante_VALOR ÍNDICE recortar erro");
        if (dados.constante_Tipo[ÍNDICE] == 3) return "(word)(uint32_t)(" + dados.constante_dados[ÍNDICE] + ")";
        if (dados.constante_Tipo[ÍNDICE] == 8) return "(word)" + cadeia_símbolo(dados.Caracteres((Integer)dados.constante_dados[ÍNDICE]));
        throw new Tradução_erro("정수와 cadeia_VALOR 상수만 Suporte_VALOR");
    }
    String método_protótipo(método_Referência Referência) {
        List<String> listaDeArgumentos = new ArrayList<>(); int item_CONT_NÚM = new método_descritor(Referência.valorDaDescrição).argumentos.size();
        for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) listaDeArgumentos.add("word a" + índiceOrdinal);
        return "static word " + símbolo("method", Referência.componentes()) + "(" + (item_CONT_NÚM == 0 ? "void" : String.join(", ", listaDeArgumentos)) + ")";
    }
    void cheque_local(int ÍNDICE, int variável_local_CONT_NÚM) { if (ÍNDICE < 0 || ÍNDICE >= variável_local_CONT_NÚM) throw new Tradução_erro("local_Scope variável_VALOR ÍNDICE recortar erro"); }
    void emitirSalto(List<String> saídaTexto, Set<Integer> branch_Lista, int posição, int distânciaDoMovimento, String doença) {
        int destino_VALOR = posição + distânciaDoMovimento; branch_Lista.add(destino_VALOR);
        saídaTexto.add((doença == null ? "" : "if (" + doença + ") ") + "goto b" + destino_VALOR + ";");
    }
    String corpo_do_método(método_Referência FUNÇÃO_VALOR, membro_dados dados) {
        byte[] corpo_dados = dados.valor_do_atributo.get("Code"); if (corpo_dados == null) throw new Tradução_erro("FUNÇÃO_VALOR 몸체가 없음: " + FUNÇÃO_VALOR.Nome);
        dados_Leitor Leitor_VALOR = new dados_Leitor(corpo_dados); int profundidadeDaPilha = Leitor_VALOR.lerInteiroDe16Bits(), variável_local_CONT_NÚM = Leitor_VALOR.lerInteiroDe16Bits();
        dados_Leitor comando_dados = new dados_Leitor(Leitor_VALOR.Leitura(Leitor_VALOR.leitura_INT()));
        if (Leitor_VALOR.lerInteiroDe16Bits() != 0) throw new Tradução_erro("try/catch/finally nãoSuportado");
        método_descritor formato_VALOR = new método_descritor(FUNÇÃO_VALOR.valorDaDescrição); if (variável_local_CONT_NÚM < formato_VALOR.argumentos.size()) throw new Tradução_erro("매개변수보다 적은 local_Scope variável_VALOR");
        aula_dados aula_VALOR = listaDeClasses.get(FUNÇÃO_VALOR.proprietário_VALOR);
        List<String> saídaTexto = new ArrayList<>(); saídaTexto.add(método_protótipo(FUNÇÃO_VALOR) + " {");
        saídaTexto.add("word s[" + Math.max(profundidadeDaPilha, 1) + "], l[" + Math.max(variável_local_CONT_NÚM, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int índiceOrdinal = 0; índiceOrdinal < formato_VALOR.argumentos.size(); índiceOrdinal++) saídaTexto.add("l[" + índiceOrdinal + "] = a" + índiceOrdinal + ";");
        Set<Integer> listaDeLimites = new HashSet<>(), branch_Lista = new HashSet<>();
        String[] listaDeComparações = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (comando_dados.posição < comando_dados.dados.length) {
            int posição = comando_dados.posição, comando = comando_dados.leitura_byte(); listaDeLimites.add(posição); saídaTexto.add("b" + posição + ":;");
            if (comando == 0) continue;
            if (comando == 1) saídaTexto.add("PUSH(0);");
            else if (comando >= 2 && comando <= 8) saídaTexto.add("PUSH((uint32_t)(" + (comando - 3) + "));");
            else if (comando == 16 || comando == 17) saídaTexto.add("PUSH((uint32_t)(" + (comando == 16 ? comando_dados.lerByteComSinal() : comando_dados.lerInteiroCurtoComSinal()) + "));");
            else if (comando == 18 || comando == 19) saídaTexto.add("PUSH(" + expressão_de_constante(aula_VALOR, comando == 18 ? comando_dados.leitura_byte() : comando_dados.lerInteiroDe16Bits()) + ");");
            else if (comando == 21 || comando == 25 || (comando >= 26 && comando <= 29) || (comando >= 42 && comando <= 45)) {
                int ÍNDICE = comando == 21 || comando == 25 ? comando_dados.leitura_byte() : comando - (comando <= 29 ? 26 : 42);
                cheque_local(ÍNDICE, variável_local_CONT_NÚM); saídaTexto.add("PUSH(l[" + ÍNDICE + "]);");
            } else if (comando == 54 || comando == 58 || (comando >= 59 && comando <= 62) || (comando >= 75 && comando <= 78)) {
                int ÍNDICE = comando == 54 || comando == 58 ? comando_dados.leitura_byte() : comando - (comando <= 62 ? 59 : 75);
                cheque_local(ÍNDICE, variável_local_CONT_NÚM); saídaTexto.add("l[" + ÍNDICE + "] = POP();");
            } else if (comando == 46) saídaTexto.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (comando == 79) saídaTexto.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (comando == 87 || comando == 88) saídaTexto.add(comando == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (comando >= 89 && comando <= 95) {
                int[] contagensDeItens = {1,2,3,2,3,4,2}; String[] ordem_Lista = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int índiceOrdinal = 0; índiceOrdinal < contagensDeItens[comando - 89]; índiceOrdinal++) saídaTexto.add("abcd".charAt(índiceOrdinal) + " = POP();");
                for (char VALOR : ordem_Lista[comando - 89].toCharArray()) saídaTexto.add("PUSH(" + VALOR + ");");
            } else if (comando == 96 || comando == 100 || comando == 104 || comando == 126 || comando == 128 || comando == 130) {
                String cirurgia_VALOR = comando == 96 ? "+" : comando == 100 ? "-" : comando == 104 ? "*" : comando == 126 ? "&" : comando == 128 ? "|" : "^";
                saídaTexto.add("b = POP(); a = POP(); PUSH((uint32_t)a " + cirurgia_VALOR + " (uint32_t)b);");
            } else if (comando == 108 || comando == 112) saídaTexto.add("b = POP(); a = POP(); PUSH(divide(a,b," + (comando == 112 ? 1 : 0) + "));");
            else if (comando == 116) saídaTexto.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (comando == 120 || comando == 122 || comando == 124) {
                saídaTexto.add("b = POP(); a = POP();"); saídaTexto.add("PUSH(" + (comando == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (comando == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (comando == 132) {
                int ÍNDICE = comando_dados.leitura_byte(), incremento_valor = comando_dados.lerByteComSinal(); cheque_local(ÍNDICE, variável_local_CONT_NÚM);
                saídaTexto.add("l[" + ÍNDICE + "] = (uint32_t)l[" + ÍNDICE + "] + (uint32_t)(" + incremento_valor + ");");
            } else if (comando >= 145 && comando <= 147) saídaTexto.add("a = POP(); PUSH((uint32_t)(" + (comando == 145 ? "int8_t" : comando == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (comando >= 153 && comando <= 158) {
                saídaTexto.add("a = POP();"); emitirSalto(saídaTexto, branch_Lista, posição, comando_dados.lerInteiroCurtoComSinal(), "(int32_t)a " + listaDeComparações[comando - 153] + " 0");
            } else if (comando >= 159 && comando <= 166) {
                saídaTexto.add("b = POP(); a = POP();"); emitirSalto(saídaTexto, branch_Lista, posição, comando_dados.lerInteiroCurtoComSinal(), comando >= 165 ? "a " + listaDeComparações[comando - 159] + " b" : "(int32_t)a " + listaDeComparações[comando - 159] + " (int32_t)b");
            } else if (comando == 167 || comando == 200) emitirSalto(saídaTexto, branch_Lista, posição, comando == 167 ? comando_dados.lerInteiroCurtoComSinal() : comando_dados.leitura_INT(), null);
            else if (comando == 170 || comando == 171) {
                while (comando_dados.posição % 4 != 0) comando_dados.leitura_byte();
                int valor_padrão = comando_dados.leitura_INT(); saídaTexto.add("a = POP();");
                if (comando == 170) {
                    int valorDoFundo = comando_dados.leitura_INT(), valorDoTopo = comando_dados.leitura_INT(); long item_CONT_NÚM = (long)valorDoTopo - valorDoFundo + 1;
                    if (item_CONT_NÚM < 1 || item_CONT_NÚM > (comando_dados.dados.length - comando_dados.posição) / 4) throw new Tradução_erro("switch recortar erro");
                    for (long VALOR = valorDoFundo; VALOR <= valorDoTopo; VALOR++) emitirSalto(saídaTexto, branch_Lista, posição, comando_dados.leitura_INT(), "(int32_t)a == (" + VALOR + ")");
                } else {
                    int item_CONT_NÚM = comando_dados.leitura_INT(), câmera_frontal_dados = 0;
                    if (item_CONT_NÚM < 0 || item_CONT_NÚM > (comando_dados.dados.length - comando_dados.posição) / 8) throw new Tradução_erro("switch Tamanho erro");
                    for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) {
                        int VALOR = comando_dados.leitura_INT(); if (índiceOrdinal > 0 && VALOR <= câmera_frontal_dados) throw new Tradução_erro("switch ordem_VALOR erro"); câmera_frontal_dados = VALOR;
                        emitirSalto(saídaTexto, branch_Lista, posição, comando_dados.leitura_INT(), "(int32_t)a == (" + VALOR + ")");
                    }
                }
                emitirSalto(saídaTexto, branch_Lista, posição, valor_padrão, null);
            } else if (comando == 172 || comando == 176 || comando == 177) saídaTexto.add("return " + (comando == 177 ? "0" : "POP()") + ";");
            else if (comando == 178 || comando == 179) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits()); if (!listaDeCampos.containsKey(Referência)) throw new Tradução_erro("알 número 없는 valor_do_campo");
                saídaTexto.add(símbolo("init", Referência.proprietário_VALOR) + "();"); String valor_do_campo = símbolo("field", Referência.componentes());
                saídaTexto.add(comando == 178 ? "PUSH(" + valor_do_campo + ");" : valor_do_campo + " = POP();");
            } else if (comando == 184) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits()); if (!listaDeMétodos.containsKey(Referência)) throw new Tradução_erro("알 número 없는 FUNÇÃO_VALOR");
                método_descritor tipoDaInvocação = new método_descritor(Referência.valorDaDescrição); int item_CONT_NÚM = tipoDaInvocação.argumentos.size();
                saídaTexto.add(símbolo("init", Referência.proprietário_VALOR) + "();"); saídaTexto.add("if(sp < " + item_CONT_NÚM + ") kernel_panic(\"call stack underflow\"); sp -= " + item_CONT_NÚM + ";");
                List<String> argumentosDaInvocação = new ArrayList<>(); for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) argumentosDaInvocação.add("s[sp + " + índiceOrdinal + "]");
                saídaTexto.add("a = " + símbolo("method", Referência.componentes()) + "(" + String.join(",", argumentosDaInvocação) + ");");
                if (!tipoDaInvocação.devolver_RC.equals("V")) saídaTexto.add("PUSH(a);");
            } else if (comando == 182) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits());
                if (Referência.equals(new método_Referência("java/lang/String", "length", "()I"))) saídaTexto.add("a = POP(); PUSH(length(a));");
                else if (Referência.equals(new método_Referência("java/lang/String", "charAt", "(I)C"))) saídaTexto.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new Tradução_erro("가상 FUNÇÃO_VALOR invocarRotina nãoSuportado");
            } else if (comando == 188) {
                if (comando_dados.leitura_byte() != 10) throw new Tradução_erro("new int[]만 Suporte_VALOR"); saídaTexto.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (comando == 190) saídaTexto.add("a = POP(); PUSH(length(a));");
            else if (comando == 196) {
                int extensão_VALOR = comando_dados.leitura_byte(), ÍNDICE = comando_dados.lerInteiroDe16Bits(); cheque_local(ÍNDICE, variável_local_CONT_NÚM);
                if (extensão_VALOR == 21 || extensão_VALOR == 25) saídaTexto.add("PUSH(l[" + ÍNDICE + "]);");
                else if (extensão_VALOR == 54 || extensão_VALOR == 58) saídaTexto.add("l[" + ÍNDICE + "] = POP();");
                else if (extensão_VALOR == 132) saídaTexto.add("l[" + ÍNDICE + "] = (uint32_t)l[" + ÍNDICE + "] + (uint32_t)(" + comando_dados.lerInteiroCurtoComSinal() + ");");
                else throw new Tradução_erro("nãoSuportado wide comando");
            } else if (comando == 198 || comando == 199) {
                saídaTexto.add("a = POP();"); emitirSalto(saídaTexto, branch_Lista, posição, comando_dados.lerInteiroCurtoComSinal(), "a " + (comando == 198 ? "==" : "!=") + " 0");
            } else throw new Tradução_erro(FUNÇÃO_VALOR.proprietário_VALOR + "." + FUNÇÃO_VALOR.Nome + ", byte_VALOR " + posição + ": nãoSuportado comando " + comando);
        }
        if (!listaDeLimites.containsAll(branch_Lista)) throw new Tradução_erro("comando 경계가 아닌 곳으로 branch");
        saídaTexto.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", saídaTexto);
    }
    String exportar_método(String Link_símbolo, String meta, boolean temPontoDeEntrada) {
        int cargo_ÍNDICE = meta.lastIndexOf('.'); if (cargo_ÍNDICE < 0 || !Link_símbolo.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new Tradução_erro("emitirValor ceder_VALOR erro");
        String proprietário_VALOR = meta.substring(0, cargo_ÍNDICE).replace('.', '/'), Nome = meta.substring(cargo_ÍNDICE + 1); método_Referência seleção_VALOR = null;
        for (método_Referência Referência : listaDeMétodos.keySet()) if (Referência.proprietário_VALOR.equals(proprietário_VALOR) && Referência.Nome.equals(Nome)) {
            if (seleção_VALOR != null) throw new Tradução_erro("겹친 emitirValor meta"); seleção_VALOR = Referência;
        }
        if (seleção_VALOR == null || (listaDeMétodos.get(seleção_VALOR).acesso_entrada & 0x100) != 0) throw new Tradução_erro("내보낼 함수가 없음 또는 native FUNÇÃO_VALOR");
        método_descritor formato_VALOR = new método_descritor(seleção_VALOR.valorDaDescrição);
        if ((temPontoDeEntrada && !formato_VALOR.argumentos.isEmpty()) || !Arrays.asList("V", "I").contains(formato_VALOR.devolver_RC)) throw new Tradução_erro("ponto_de_entrada_VALOR 또는 C limite_VALOR formato_VALOR erro");
        List<String> listaDeArgumentos = new ArrayList<>(), argumentosDaInvocação = new ArrayList<>();
        for (int índiceOrdinal = 0; índiceOrdinal < formato_VALOR.argumentos.size(); índiceOrdinal++) {
            if (!formato_VALOR.argumentos.get(índiceOrdinal).equals("I")) throw new Tradução_erro("C 경계는 int 인수만 Suporte_VALOR");
            listaDeArgumentos.add("int32_t a" + índiceOrdinal); argumentosDaInvocação.add("(uint32_t)a" + índiceOrdinal);
        }
        return (formato_VALOR.devolver_RC.equals("V") ? "void " : "int32_t ") + Link_símbolo + "(" + (listaDeArgumentos.isEmpty() ? "void" : String.join(",", listaDeArgumentos)) + ") { " + símbolo("init", seleção_VALOR.proprietário_VALOR) + "(); " + (formato_VALOR.devolver_RC.equals("V") ? "" : "return (int32_t)") + símbolo("method", seleção_VALOR.componentes()) + "(" + String.join(",", argumentosDaInvocação) + "); }";
    }
    String gerar(String ponto_de_entrada, List<String> entradasExportadas, boolean notaçãoUniversal) throws IOException {
        List<String> listaDeDeclarações = new ArrayList<>(), listaDeCorpos = new ArrayList<>(), declaraçõesDeCampos = new ArrayList<>();
        for (Map.Entry<método_Referência, membro_dados> entrada_VALOR_962f286b : listaDeMétodos.entrySet()) {
            método_Referência Referência = entrada_VALOR_962f286b.getKey(); membro_dados dados = entrada_VALOR_962f286b.getValue(); listaDeDeclarações.add(método_protótipo(Referência) + ";");
            if ((dados.acesso_entrada & 0x100) != 0) {
                String Ligar = computador_Functions.get(Referência.Nome + Referência.valorDaDescrição);
                if (!Referência.proprietário_VALOR.equals(computador_aula) || Ligar == null) throw new Tradução_erro("허용되지 않은 native FUNÇÃO_VALOR: " + Referência.Nome);
                int item_CONT_NÚM = new método_descritor(Referência.valorDaDescrição).argumentos.size(); List<String> listaDeArgumentos = new ArrayList<>();
                for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) listaDeArgumentos.add("a" + índiceOrdinal);
                listaDeDeclarações.add("extern word " + Ligar + "(" + (item_CONT_NÚM == 0 ? "void" : String.join(",", Collections.nCopies(item_CONT_NÚM, "word"))) + ");");
                listaDeCorpos.add(método_protótipo(Referência) + " { return " + Ligar + "(" + String.join(",", listaDeArgumentos) + "); }");
            } else listaDeCorpos.add(corpo_do_método(Referência, dados));
        }
        for (Map.Entry<método_Referência, membro_dados> entrada_VALOR_962f286b : listaDeCampos.entrySet()) {
            método_Referência Referência = entrada_VALOR_962f286b.getKey(); byte[] constante_VALOR = entrada_VALOR_962f286b.getValue().valor_do_atributo.get("ConstantValue");
            String VALOR = constante_VALOR == null ? "0" : expressão_de_constante(listaDeClasses.get(Referência.proprietário_VALOR), new dados_Leitor(constante_VALOR).lerInteiroDe16Bits());
            declaraçõesDeCampos.add("static word " + símbolo("field", Referência.componentes()) + " = " + VALOR + ";");
        }
        for (String Nome : listaDeClasses.keySet()) {
            String inicializar = símbolo("init", Nome), Estado_VALOR = símbolo("state", Nome);
            listaDeDeclarações.add("static void " + inicializar + "(void);"); declaraçõesDeCampos.add("static unsigned " + Estado_VALOR + ";");
            método_Referência Referência = new método_Referência(Nome, "<clinit>", "()V");
            listaDeCorpos.add("static void " + inicializar + "(void) { if(" + Estado_VALOR + ") return; " + Estado_VALOR + " = 1; " + (listaDeMétodos.containsKey(Referência) ? símbolo("method", Referência.componentes()) + "(); " : "") + Estado_VALOR + " = 2; }");
        }
        listaDeCorpos.add(exportar_método("java_entry", ponto_de_entrada, true)); Set<String> nomeExportado = new HashSet<>();
        for (String ceder_VALOR : entradasExportadas) {
            int cargo_ÍNDICE = ceder_VALOR.indexOf('='); if (cargo_ÍNDICE < 1) throw new Tradução_erro("emitirValor ceder_VALOR erro");
            String Nome = ceder_VALOR.substring(0, cargo_ÍNDICE); nomeExportado.add(Nome); listaDeCorpos.add(exportar_método(Nome, ceder_VALOR.substring(cargo_ÍNDICE + 1), false));
        }
        List<String> declaraçõesDeCadeias = new ArrayList<>();
        for (Map.Entry<String, String> entrada_VALOR_962f286b : valoresDeCadeias.entrySet()) {
            String texto = entrada_VALOR_962f286b.getKey(); StringBuilder MATRIZ_VALOR = new StringBuilder("static const word " + entrada_VALOR_962f286b.getValue() + "[] = {" + texto.length());
            for (int índiceOrdinal = 0; índiceOrdinal < texto.length(); índiceOrdinal++) MATRIZ_VALOR.append(", ").append((int)texto.charAt(índiceOrdinal));
            declaraçõesDeCadeias.add(MATRIZ_VALOR.append("};").toString());
        }
        String Suporte_VALOR = Files.readString(recurso_caminho.resolve("SuporteExecução.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(heap_Contagem_de_Palavras));
        return localizarCódigoGerado(Suporte_VALOR + String.join("\n", declaraçõesDeCadeias) + "\n" + String.join("\n", listaDeDeclarações) + "\n" + String.join("\n", declaraçõesDeCampos) + "\n" + String.join("\n", listaDeCorpos) + "\n", nomeExportado, notaçãoUniversal);
    }
    String localizarCódigoGerado(String códigoFonte, Set<String> nomeExportado, boolean notaçãoUniversal) throws IOException {
        Map<String, String> nome_tabela = new HashMap<>();
        for (String linha_de_entrada : Files.readAllLines(recurso_caminho.resolve("NomesGerados.tsv"), StandardCharsets.UTF_8)) {
            String[] emparelhar_VALOR = linha_de_entrada.split("\t"); nome_tabela.put(emparelhar_VALOR[0], emparelhar_VALOR[1]);
        }
        Pattern parte_expressão = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher valorNaPesquisa = parte_expressão.matcher(códigoFonte); StringBuffer resultado = new StringBuffer();
        while (valorNaPesquisa.find()) {
            String Nome = valorNaPesquisa.group(), novoNome = Nome;
            if (!Nome.startsWith("//") && !Nome.startsWith("/*") && !Nome.startsWith("\"") && !Nome.startsWith("'") && !nomeExportado.contains(Nome)) {
                novoNome = nome_tabela.getOrDefault(Nome, Nome);
                if (Nome.matches("a[0-9]+")) novoNome = "argumentos" + Nome.substring(1);
                if (Nome.matches("b[0-9]+")) novoNome = "branch" + Nome.substring(1);
                if (notaçãoUniversal) {
                    StringBuilder notação_VALOR = new StringBuilder();
                    for (char caractere_VALOR : novoNome.toCharArray()) notação_VALOR.append(caractere_VALOR < 128 ? Character.toString(caractere_VALOR) : String.format(Locale.ROOT, "\\u%04x", (int)caractere_VALOR));
                    novoNome = notação_VALOR.toString();
                }
            }
            valorNaPesquisa.appendReplacement(resultado, Matcher.quoteReplacement(novoNome));
        }
        valorNaPesquisa.appendTail(resultado); return resultado.toString();
    }
    String X_86_corpo_do_método(método_Referência FUNÇÃO_VALOR, membro_dados dados, Map<String,String> computador_tabela, String meta) {
        String favorito_VALOR = símbolo("method", FUNÇÃO_VALOR.componentes());
        List<String> linha_de_entrada = new ArrayList<>();
        if ((dados.acesso_entrada & 0x100) != 0) {
            String Ligar = computador_tabela.get(FUNÇÃO_VALOR.Nome + FUNÇÃO_VALOR.valorDaDescrição);
            if (!FUNÇÃO_VALOR.proprietário_VALOR.equals(meta.equals("kernel") ? "celular_VALOR" : "espaço_do_utilizador") || Ligar == null) throw new Tradução_erro("허용되지 않은 native FUNÇÃO_VALOR");
            return ".text\n" + favorito_VALOR + ":\njmp " + Ligar;
        }
        byte[] corpo_de_texto = dados.valor_do_atributo.get("Code"); if (corpo_de_texto == null) throw new Tradução_erro("FUNÇÃO_VALOR 몸체가 없음");
        dados_Leitor Leitor_VALOR = new dados_Leitor(corpo_de_texto); Leitor_VALOR.lerInteiroDe16Bits(); int local_CONT_NÚM = Leitor_VALOR.lerInteiroDe16Bits();
        dados_Leitor comando_dados = new dados_Leitor(Leitor_VALOR.Leitura(Leitor_VALOR.leitura_INT()));
        if (Leitor_VALOR.lerInteiroDe16Bits() != 0) throw new Tradução_erro("try/catch/finally nãoSuportado");
        método_descritor formato_VALOR = new método_descritor(FUNÇÃO_VALOR.valorDaDescrição); if (local_CONT_NÚM < formato_VALOR.argumentos.size()) throw new Tradução_erro("매개변수보다 적은 local_Scope variável_VALOR");
        Collections.addAll(linha_de_entrada,".text",".globl " + favorito_VALOR,".type " + favorito_VALOR + ", @function",favorito_VALOR + ":","pushl %ebp","movl %esp, %ebp","subl $" + local_CONT_NÚM * 4 + ", %esp");
        for (int índiceOrdinal = 0; índiceOrdinal < formato_VALOR.argumentos.size(); índiceOrdinal++) Collections.addAll(linha_de_entrada,"movl " + (8 + 4 * (formato_VALOR.argumentos.size() - índiceOrdinal - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (índiceOrdinal + 1)) + "(%ebp)");
        aula_dados aula_VALOR = listaDeClasses.get(FUNÇÃO_VALOR.proprietário_VALOR); Set<Integer> listaDeLimites = new HashSet<>(), branch_Lista = new HashSet<>();
        String[] listaDeComparações = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (comando_dados.posição < comando_dados.dados.length) {
            int posição = comando_dados.posição, comando = comando_dados.leitura_byte(); String cargo_ÍNDICE = favorito_VALOR + "_b" + posição;
            linha_de_entrada.add(cargo_ÍNDICE + ":"); listaDeLimites.add(posição);
            if (comando == 0) linha_de_entrada.add("nop");
            else if (comando == 1) linha_de_entrada.add("pushl $0");
            else if (comando >= 2 && comando <= 8) linha_de_entrada.add("pushl $" + (comando - 3));
            else if (comando == 16 || comando == 17) linha_de_entrada.add("pushl $" + (comando == 16 ? comando_dados.lerByteComSinal() : comando_dados.lerInteiroCurtoComSinal()));
            else if (comando == 18 || comando == 19) {
                int ÍNDICE = comando == 18 ? comando_dados.leitura_byte() : comando_dados.lerInteiroDe16Bits();
                linha_de_entrada.add("pushl $" + X_86_constante(aula_VALOR,ÍNDICE));
            } else if (comando == 21 || comando == 25 || (comando >= 26 && comando <= 29) || (comando >= 42 && comando <= 45) || comando == 54 || comando == 58 || (comando >= 59 && comando <= 62) || (comando >= 75 && comando <= 78)) {
                boolean leitura_RC = comando < 54; int ÍNDICE = comando == 21 || comando == 25 || comando == 54 || comando == 58 ? comando_dados.leitura_byte() : comando - (comando <= 29 ? 26 : comando <= 45 ? 42 : comando <= 62 ? 59 : 75);
                cheque_local(ÍNDICE,local_CONT_NÚM); linha_de_entrada.add((leitura_RC ? "pushl " : "popl ") + "-" + (4 * (ÍNDICE + 1)) + "(%ebp)");
            } else if (comando == 46) Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (comando == 79) Collections.addAll(linha_de_entrada,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (comando == 87 || comando == 88) linha_de_entrada.add("addl $" + (comando == 87 ? 4 : 8) + ", %esp");
            else if (comando >= 89 && comando <= 95) {
                int[] contagensDeItens = {1,2,3,2,3,4,2}; int[][] ordem_Lista = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] valoresDosRegistros = {"%eax","%ecx","%edx","%ebx"};
                for (int índiceOrdinal = 0; índiceOrdinal < contagensDeItens[comando - 89]; índiceOrdinal++) linha_de_entrada.add("popl " + valoresDosRegistros[índiceOrdinal]);
                for (int índiceOrdinal : ordem_Lista[comando - 89]) linha_de_entrada.add("pushl " + valoresDosRegistros[índiceOrdinal]);
            } else if (comando == 96 || comando == 100 || comando == 104 || comando == 126 || comando == 128 || comando == 130) {
                String cirurgia_VALOR = comando == 96 ? "addl" : comando == 100 ? "subl" : comando == 104 ? "imull" : comando == 126 ? "andl" : comando == 128 ? "orl" : "xorl";
                Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax",cirurgia_VALOR + " %ecx, %eax","pushl %eax");
            } else if (comando == 108 || comando == 112) Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + cargo_ÍNDICE + "_divide","cmpl $0x80000000, %eax","jne " + cargo_ÍNDICE + "_divide","xorl %edx, %edx","jmp " + cargo_ÍNDICE + "_done",cargo_ÍNDICE + "_divide:","cltd","idivl %ecx",cargo_ÍNDICE + "_done:","pushl " + (comando == 108 ? "%eax" : "%edx"));
            else if (comando == 116) linha_de_entrada.add("negl (%esp)");
            else if (comando == 120 || comando == 122 || comando == 124) Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax",(comando == 120 ? "sall" : comando == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (comando == 132) {
                int ÍNDICE = comando_dados.leitura_byte(), incremento_VALOR = comando_dados.lerByteComSinal(); cheque_local(ÍNDICE,local_CONT_NÚM); linha_de_entrada.add("addl $" + incremento_VALOR + ", -" + (4 * (ÍNDICE + 1)) + "(%ebp)");
            } else if (comando >= 145 && comando <= 147) Collections.addAll(linha_de_entrada,"popl %eax",comando == 145 ? "movsbl %al, %eax" : comando == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (comando >= 153 && comando <= 166) {
                if (comando <= 158) Collections.addAll(linha_de_entrada,"popl %eax","testl %eax, %eax");
                else Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int destino_VALOR = posição + comando_dados.lerInteiroCurtoComSinal(); branch_Lista.add(destino_VALOR); linha_de_entrada.add(listaDeComparações[comando - (comando <= 158 ? 153 : 159)] + " " + favorito_VALOR + "_b" + destino_VALOR);
            } else if (comando == 167 || comando == 200) {
                int destino_VALOR = posição + (comando == 167 ? comando_dados.lerInteiroCurtoComSinal() : comando_dados.leitura_INT()); branch_Lista.add(destino_VALOR); linha_de_entrada.add("jmp " + favorito_VALOR + "_b" + destino_VALOR);
            } else if (comando == 170 || comando == 171) {
                while (comando_dados.posição % 4 != 0) comando_dados.leitura_byte();
                int valor_padrão = posição + comando_dados.leitura_INT(); branch_Lista.add(valor_padrão); linha_de_entrada.add("popl %eax");
                int item_CONT_NÚM, valorDoFundo = 0;
                if (comando == 170) { valorDoFundo = comando_dados.leitura_INT(); int valorDoTopo = comando_dados.leitura_INT(); long duração_VALOR = (long)valorDoTopo - valorDoFundo + 1; if (duração_VALOR < 1 || duração_VALOR > (comando_dados.dados.length - comando_dados.posição) / 4) throw new Tradução_erro("switch recortar erro"); item_CONT_NÚM = (int)duração_VALOR; }
                else { item_CONT_NÚM = comando_dados.leitura_INT(); if (item_CONT_NÚM < 0 || item_CONT_NÚM > (comando_dados.dados.length - comando_dados.posição) / 8) throw new Tradução_erro("switch Tamanho erro"); }
                for (int índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) {
                    int VALOR = comando == 170 ? valorDoFundo + índiceOrdinal : comando_dados.leitura_INT(), destino_VALOR = posição + comando_dados.leitura_INT(); branch_Lista.add(destino_VALOR);
                    Collections.addAll(linha_de_entrada,"cmpl $" + VALOR + ", %eax","je " + favorito_VALOR + "_b" + destino_VALOR);
                }
                linha_de_entrada.add("jmp " + favorito_VALOR + "_b" + valor_padrão);
            } else if (comando == 172 || comando == 176 || comando == 177) {
                if (comando != 177) linha_de_entrada.add("popl %eax"); Collections.addAll(linha_de_entrada,"leave","ret");
            } else if (comando == 178 || comando == 179) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits()); if (!listaDeCampos.containsKey(Referência)) throw new Tradução_erro("알 número 없는 valor_do_campo");
                Collections.addAll(linha_de_entrada,"call " + símbolo("init",Referência.proprietário_VALOR),(comando == 178 ? "pushl " : "popl ") + símbolo("field",Referência.componentes()));
            } else if (comando == 184) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits()); if (!listaDeMétodos.containsKey(Referência)) throw new Tradução_erro("알 número 없는 FUNÇÃO_VALOR");
                método_descritor tipoDaInvocação = new método_descritor(Referência.valorDaDescrição); Collections.addAll(linha_de_entrada,"call " + símbolo("init",Referência.proprietário_VALOR),"call " + símbolo("method",Referência.componentes()));
                if (!tipoDaInvocação.argumentos.isEmpty()) linha_de_entrada.add("addl $" + tipoDaInvocação.argumentos.size() * 4 + ", %esp");
                if (!tipoDaInvocação.devolver_RC.equals("V")) linha_de_entrada.add("pushl %eax");
            } else if (comando == 182) {
                método_Referência Referência = aula_VALOR.Referência(comando_dados.lerInteiroDe16Bits());
                if (Referência.equals(new método_Referência("java/lang/String","length","()I"))) Collections.addAll(linha_de_entrada,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Referência.equals(new método_Referência("java/lang/String","charAt","(I)C"))) Collections.addAll(linha_de_entrada,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new Tradução_erro("가상 FUNÇÃO_VALOR invocarRotina nãoSuportado");
            } else if (comando == 188) {
                if (comando_dados.leitura_byte() != 10) throw new Tradução_erro("new int[]만 Suporte_VALOR"); Collections.addAll(linha_de_entrada,"popl %eax","call rt_new_array","pushl %eax");
            } else if (comando == 190) Collections.addAll(linha_de_entrada,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (comando == 196) {
                int extensão_VALOR = comando_dados.leitura_byte(), ÍNDICE = comando_dados.lerInteiroDe16Bits(); cheque_local(ÍNDICE,local_CONT_NÚM);
                if (extensão_VALOR == 21 || extensão_VALOR == 25 || extensão_VALOR == 54 || extensão_VALOR == 58) linha_de_entrada.add((extensão_VALOR <= 25 ? "pushl " : "popl ") + "-" + 4 * (ÍNDICE + 1) + "(%ebp)");
                else if (extensão_VALOR == 132) linha_de_entrada.add("addl $" + comando_dados.lerInteiroCurtoComSinal() + ", -" + 4 * (ÍNDICE + 1) + "(%ebp)");
                else throw new Tradução_erro("wide comando nãoSuportado");
            } else if (comando == 198 || comando == 199) {
                int destino_VALOR = posição + comando_dados.lerInteiroCurtoComSinal(); branch_Lista.add(destino_VALOR); Collections.addAll(linha_de_entrada,"popl %eax","testl %eax, %eax",(comando == 198 ? "je " : "jne ") + favorito_VALOR + "_b" + destino_VALOR);
            } else throw new Tradução_erro("nãoSuportado comando: " + comando);
        }
        if (!listaDeLimites.containsAll(branch_Lista)) throw new Tradução_erro("comando 경계가 아닌 곳으로 branch");
        linha_de_entrada.add(".size " + favorito_VALOR + ", .-" + favorito_VALOR); return String.join("\n",linha_de_entrada);
    }
    String X_86_constante(aula_dados dados, int ÍNDICE) {
        if (dados.constante_Tipo[ÍNDICE] == 3) return dados.constante_dados[ÍNDICE].toString();
        if (dados.constante_Tipo[ÍNDICE] == 8) return cadeia_símbolo(dados.Caracteres((Integer)dados.constante_dados[ÍNDICE]));
        throw new Tradução_erro("정수와 cadeia_VALOR 상수만 Suporte_VALOR");
    }
    String X_86_assembly(String ponto_de_entrada, List<String> valorExportado, String meta) throws IOException {
        Map<String,String> computador_tabela = new HashMap<>();
        for (String linha_de_entrada : Files.readAllLines(recurso_caminho.resolve("_86_computador_Functions.tsv"))) { String[] emparelhar_VALOR = linha_de_entrada.split("\t"); if (emparelhar_VALOR[0].equals(meta)) computador_tabela.put(emparelhar_VALOR[1] + emparelhar_VALOR[2],emparelhar_VALOR[3]); }
        int cargo_ÍNDICE = ponto_de_entrada.lastIndexOf('.'); if (cargo_ÍNDICE < 0) throw new Tradução_erro("ponto_de_entrada ceder_VALOR erro");
        String proprietário_VALOR = ponto_de_entrada.substring(0,cargo_ÍNDICE).replace('.','/'), método_entrada_nome = ponto_de_entrada.substring(cargo_ÍNDICE + 1); método_Referência ponto_de_entrada_VALOR = null;
        for (String valorDaDescrição : Arrays.asList("()I","()V")) { método_Referência Referência = new método_Referência(proprietário_VALOR,método_entrada_nome,valorDaDescrição); if (listaDeMétodos.containsKey(Referência)) { if (ponto_de_entrada_VALOR != null) throw new Tradução_erro("겹친 ponto_de_entrada"); ponto_de_entrada_VALOR = Referência; } }
        if (ponto_de_entrada_VALOR == null || (listaDeMétodos.get(ponto_de_entrada_VALOR).acesso_entrada & 0x100) != 0) throw new Tradução_erro("ponto_de_entrada_VALOR FUNÇÃO_VALOR formato_VALOR erro");
        List<String> linha_de_entrada = new ArrayList<>(); linha_de_entrada.add(".code32");
        for (aula_dados dados : listaDeClasses.values()) {
            String Estado_VALOR = símbolo("state",dados.Nome), inicializar = símbolo("init",dados.Nome);
            Collections.addAll(linha_de_entrada,".bss",".balign 4",Estado_VALOR + ": .long 0",".text",inicializar + ":","cmpl $0, " + Estado_VALOR,"jne " + inicializar + "_done","movl $1, " + Estado_VALOR);
            método_Referência inicializador_Referência = new método_Referência(dados.Nome,"<clinit>","()V"); if (listaDeMétodos.containsKey(inicializador_Referência)) linha_de_entrada.add("call " + símbolo("method",inicializador_Referência.componentes()));
            Collections.addAll(linha_de_entrada,"movl $2, " + Estado_VALOR,inicializar + "_done:","ret");
            for (membro_dados valor_do_campo : dados.valor_do_campo) {
                byte[] constante_VALOR = valor_do_campo.valor_do_atributo.get("ConstantValue"); String VALOR = constante_VALOR == null ? "0" : X_86_constante(dados,new dados_Leitor(constante_VALOR).lerInteiroDe16Bits());
                Collections.addAll(linha_de_entrada,".data",".balign 4",símbolo("field",dados.Nome,valor_do_campo.Nome,valor_do_campo.valorDaDescrição) + ": .long " + VALOR);
            }
            for (membro_dados FUNÇÃO_VALOR : dados.FUNÇÃO_VALOR) if (!FUNÇÃO_VALOR.Nome.equals("<init>")) linha_de_entrada.add(X_86_corpo_do_método(new método_Referência(dados.Nome,FUNÇÃO_VALOR.Nome,FUNÇÃO_VALOR.valorDaDescrição),FUNÇÃO_VALOR,computador_tabela,meta));
        }
        Collections.addAll(linha_de_entrada,".text",".globl java_entry","java_entry:","call " + símbolo("init",ponto_de_entrada_VALOR.proprietário_VALOR),"call " + símbolo("method",ponto_de_entrada_VALOR.componentes()));
        if (ponto_de_entrada_VALOR.valorDaDescrição.equals("()V")) linha_de_entrada.add("xorl %eax, %eax"); linha_de_entrada.add("ret");
        for (String ceder_VALOR : valorExportado) {
            int delimitador_VALOR = ceder_VALOR.indexOf('='); if (delimitador_VALOR < 1) throw new Tradução_erro("emitirValor ceder_VALOR erro");
            String externo_VALOR = ceder_VALOR.substring(0,delimitador_VALOR), FUNÇÃO_VALOR = ceder_VALOR.substring(delimitador_VALOR + 1); int Divisão_RC = FUNÇÃO_VALOR.lastIndexOf('.');
            if (Divisão_RC < 0 || !externo_VALOR.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new Tradução_erro("emitirValor símbolo erro");
            String aula_VALOR = FUNÇÃO_VALOR.substring(0,Divisão_RC).replace('.','/'), Nome = FUNÇÃO_VALOR.substring(Divisão_RC + 1); método_Referência seleção_VALOR = null;
            for (método_Referência Referência : listaDeMétodos.keySet()) if (Referência.proprietário_VALOR.equals(aula_VALOR) && Referência.Nome.equals(Nome)) { if (seleção_VALOR != null) throw new Tradução_erro("겹친 emitirValor meta"); seleção_VALOR = Referência; }
            if (seleção_VALOR == null) throw new Tradução_erro("내보낼 함수가 없음");
            Collections.addAll(linha_de_entrada,".text",".globl " + externo_VALOR,externo_VALOR + ":","call " + símbolo("init",seleção_VALOR.proprietário_VALOR),"jmp " + símbolo("method",seleção_VALOR.componentes()));
        }
        linha_de_entrada.add(".section .rodata");
        for (Map.Entry<String,String> entrada_VALOR_962f286b : valoresDeCadeias.entrySet()) {
            Collections.addAll(linha_de_entrada,".balign 4",entrada_VALOR_962f286b.getValue() + ":",".long " + entrada_VALOR_962f286b.getKey().length());
            List<String> listaDeUnidades = new ArrayList<>(); for (char lição_VALOR : entrada_VALOR_962f286b.getKey().toCharArray()) listaDeUnidades.add(Integer.toString(lição_VALOR)); if (!listaDeUnidades.isEmpty()) linha_de_entrada.add(".long " + String.join(",",listaDeUnidades));
        }
        linha_de_entrada.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",linha_de_entrada) + "\n";
    }
    static void Executar_ferramenta(List<String> comando) throws Exception {
        if (new ProcessBuilder(comando).inheritIO().start().waitFor() != 0) throw new Tradução_erro("compilar_fonte erro: " + comando.get(0));
    }
    static String dados_cadeia(String texto) { return "\"" + texto.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void X_86_Tradução(List<Path> entrada_Lista, String meta, String ponto_de_entrada, List<String> valorExportado, Path saídaTexto, Path recurso_VALOR) throws Exception {
        Path valorTemporário = Files.createTempDirectory("jkoros-java-x86-"), aula_caminho = valorTemporário.resolve("classes"); Files.createDirectory(aula_caminho);
        try {
            List<String> comandoJava = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",aula_caminho.toString(),"-sourcepath",aula_caminho.toString(),"-d",aula_caminho.toString()));
            List<Path> instruçõesBytecode = new ArrayList<>(); int fonte_CONT_NÚM = 0;
            for (Path entrada_VALOR : entrada_Lista) {
                if (saídaTexto.toAbsolutePath().normalize().equals(entrada_VALOR.toAbsolutePath().normalize())) throw new Tradução_erro("saídaTexto 파일과 입력이 textoDeIgualdade");
                if (entrada_VALOR.toString().endsWith(".java")) { comandoJava.add(entrada_VALOR.toString()); fonte_CONT_NÚM++; }
                else if (entrada_VALOR.toString().endsWith(".class")) instruçõesBytecode.add(entrada_VALOR);
                else throw new Tradução_erro(".java 또는 .class만 Suporte_VALOR");
            }
            if (fonte_CONT_NÚM > 0) Executar_ferramenta(comandoJava);
            try (java.util.stream.Stream<Path> caminho_Lista = Files.walk(aula_caminho)) { caminho_Lista.filter(caminho -> caminho.toString().endsWith(".class")).sorted().forEach(instruçõesBytecode::add); }
            CompiladorAntecipado CONVERTER_VALOR = new CompiladorAntecipado(instruçõesBytecode,meta.equals("user") ? "user" : "kernel",262144,recurso_VALOR);
            String montar_VALOR = CONVERTER_VALOR.X_86_assembly(ponto_de_entrada,valorExportado,meta); Files.writeString(valorTemporário.resolve("program.s"),montar_VALOR,StandardCharsets.UTF_8);
            Path ferramenta_cargo = recurso_VALOR.getParent();
            Executar_ferramenta(Arrays.asList("as","--32","-o",valorTemporário.resolve("program.o").toString(),valorTemporário.resolve("program.s").toString()));
            Executar_ferramenta(Arrays.asList("as","--32","-o",valorTemporário.resolve("runtime.o").toString(),ferramenta_cargo.resolve("SuporteExecução.s").toString()));
            List<String> Ligar = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (meta.equals("kernel")) Ligar.add("-r");
            else {
                Executar_ferramenta(Arrays.asList("as","--32","-o",valorTemporário.resolve("start.o").toString(),ferramenta_cargo.resolve(meta.equals("user") ? "START_usuário_app.s" : "EntradaDoProcessoLinux.s").toString()));
                Collections.addAll(Ligar,"-e","_start",valorTemporário.resolve("start.o").toString());
                if (meta.equals("user")) Collections.addAll(Ligar,"-T",ferramenta_cargo.resolve("usuário_Link_Layout.ld").toString());
            }
            Collections.addAll(Ligar,"-o",valorTemporário.resolve("result").toString(),valorTemporário.resolve("program.o").toString(),valorTemporário.resolve("runtime.o").toString()); Executar_ferramenta(Ligar);
            saídaTexto = saídaTexto.toAbsolutePath(); Files.createDirectories(saídaTexto.getParent()); Path publicar_VALOR = Files.createTempFile(saídaTexto.getParent(),".elf-",".tmp");
            try { Files.copy(valorTemporário.resolve("result"),publicar_VALOR,StandardCopyOption.REPLACE_EXISTING); Files.move(publicar_VALOR,saídaTexto,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(publicar_VALOR); }
            Files.setPosixFilePermissions(saídaTexto,java.nio.file.attribute.PosixFilePermissions.fromString(meta.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(saídaTexto + ".s"),montar_VALOR,StandardCharsets.UTF_8);
            List<String> símbolo_dados = new ArrayList<>(), dados_de_origem = new ArrayList<>();
            for (método_Referência Referência : CONVERTER_VALOR.listaDeMétodos.keySet()) símbolo_dados.add(dados_cadeia(símbolo("method",Referência.componentes())) + ":" + dados_cadeia(Referência.proprietário_VALOR + "." + Referência.Nome + Referência.valorDaDescrição));
            for (Path entrada_VALOR : entrada_Lista) {
                byte[] hash_Arquivo = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(entrada_VALOR)); StringBuilder texto = new StringBuilder(); for (byte VALOR : hash_Arquivo) texto.append(String.format(Locale.ROOT,"%02x",VALOR & 255));
                dados_de_origem.add(dados_cadeia(entrada_VALOR.toAbsolutePath().toString()) + ":" + dados_cadeia(texto.toString()));
            }
            Files.writeString(Paths.get(saídaTexto + ".json"),"{\"target\":" + dados_cadeia(meta) + ",\"entry\":" + dados_cadeia(ponto_de_entrada) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",símbolo_dados) + "},\"sources\":{" + String.join(",",dados_de_origem) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> caminho_Lista = Files.walk(valorTemporário)) { for (Path caminho : (Iterable<Path>)caminho_Lista.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(caminho); }
        }
    }
    public static void main(String[] argumentos) {
        try {
            String ponto_de_entrada = null, meta = "kernel", X_86_alvo = null; Path saída_caminho = null; int númeroDePalavrasLéxicas = 262144; boolean notaçãoUniversal = false;
            List<String> valorExportado = new ArrayList<>(); List<Path> caminho_Lista = new ArrayList<>();
            for (int índiceOrdinal = 0; índiceOrdinal < argumentos.length; índiceOrdinal++) {
                String VALOR = argumentos[índiceOrdinal];
                switch (VALOR) {
                    case "--target": X_86_alvo = argumentos[++índiceOrdinal]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry aula_VALOR.FUNÇÃO_VALOR -o saídaTexto [--target linux|kernel|user] [--profile kernel|user] [--export símbolo=aula_VALOR.FUNÇÃO_VALOR] 클래스파일 또는 Java원문"); return;
                    case "--entry": ponto_de_entrada = argumentos[++índiceOrdinal]; break;
                    case "--profile": meta = argumentos[++índiceOrdinal]; break;
                    case "--heap-words": númeroDePalavrasLéxicas = Integer.parseInt(argumentos[++índiceOrdinal]); break;
                    case "--export": valorExportado.add(argumentos[++índiceOrdinal]); break;
                    case "-o": saída_caminho = Paths.get(argumentos[++índiceOrdinal]); break;
                    case "--ucn": notaçãoUniversal = true; break;
                    default: if (VALOR.startsWith("-")) throw new Tradução_erro("알 número 없는 옵션: " + VALOR); caminho_Lista.add(Paths.get(VALOR));
                }
            }
            if (ponto_de_entrada == null || saída_caminho == null || caminho_Lista.isEmpty()) throw new Tradução_erro("--entry, -o, aula_VALOR 파일이 필요합니다");
            Path recurso_VALOR = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (X_86_alvo != null) {
                if (!Arrays.asList("linux","kernel","user").contains(X_86_alvo)) throw new Tradução_erro("알 número 없는 Executar_comando meta");
                X_86_Tradução(caminho_Lista,X_86_alvo,ponto_de_entrada,valorExportado,saída_caminho,recurso_VALOR); return;
            }
            String códigoFonte = new CompiladorAntecipado(caminho_Lista, meta, númeroDePalavrasLéxicas, recurso_VALOR).gerar(ponto_de_entrada, valorExportado, notaçãoUniversal);
            saída_caminho = saída_caminho.toAbsolutePath(); Files.createDirectories(saída_caminho.getParent());
            Path valorTemporário = Files.createTempFile(saída_caminho.getParent(), ".aot-", ".tmp");
            try { Files.writeString(valorTemporário, códigoFonte, StandardCharsets.UTF_8); Files.move(valorTemporário, saída_caminho, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(valorTemporário); }
        } catch (Exception erro) { System.err.println("compilar_fonte erro: " + erro.getMessage()); System.exit(1); }
    }
}
