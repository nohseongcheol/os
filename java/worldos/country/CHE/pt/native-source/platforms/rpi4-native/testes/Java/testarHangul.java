// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Português.nativo.Caracteres;
import Português.nativo.ficheiro;
import Português.nativo.entrada_Lista_f07b3200;
import Português.nativo.dicionário;
import Português.nativo.saídaTexto;
public class testarHangul {
    public static void main(String[] a) throws Exception {
        String saudação_ae353e94 = "안녕하세요 · 日本語 · العربية · 😀";
        saídaTexto.gravar_linha(Caracteres.descriptografar_dados(Caracteres.codificar(saudação_ae353e94))); saídaTexto.gravar_número(Caracteres.ponto_de_código_CONT_NÚM("한글😀"));
        ficheiro.Escrita("한글자료.txt", saudação_ae353e94); saídaTexto.gravar_linha(ficheiro.Leitura("한글자료.txt"));
        entrada_Lista_f07b3200 listaDeNomes = new entrada_Lista_f07b3200(); listaDeNomes.somarOperandos("가람"); listaDeNomes.somarOperandos("누리"); saídaTexto.gravar_linha(listaDeNomes.Leitura(1));
        dicionário significado = new dicionário(); significado.inserirValor("가람", "강"); System.gc(); saídaTexto.gravar_linha(significado.PROCURAR_entrada("가람"));
        try { Caracteres.descriptografar_dados(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { saídaTexto.gravar_linha("UTF-8 erro rejeitar_VALOR"); }
        saídaTexto.gravar_linha("Português biblioteca estáConcluído");
    }
}
