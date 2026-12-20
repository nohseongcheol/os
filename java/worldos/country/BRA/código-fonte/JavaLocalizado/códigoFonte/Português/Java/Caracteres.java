// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 correspondeÀConstanteUTF8 valor_do_código 포인트 수를 구분한다. */
public final class Caracteres {
    private Caracteres() {}
    public static byte[] codificar(String Conteúdo_VALOR) { return Conteúdo_VALOR.getBytes(StandardCharsets.UTF_8); }
    public static String descriptografar_dados(byte[] Conteúdo_VALOR) { return new String(Conteúdo_VALOR, StandardCharsets.UTF_8); }
    public static String normalizar_VALOR(String Conteúdo_VALOR) { return Normalizer.normalize(Conteúdo_VALOR, Normalizer.Form.NFC); }
    public static int ponto_de_código_CONT_NÚM(String Conteúdo_VALOR) { return Conteúdo_VALOR.codePointCount(0, Conteúdo_VALOR.length()); }
    public static List<String> palavraLéxica(String Conteúdo_VALOR, Locale Idioma) {
        BreakIterator valorDoDivisor = BreakIterator.getWordInstance(Idioma);
        valorDoDivisor.setText(Conteúdo_VALOR);
        List<String> resultado = new ArrayList<>();
        int iniciar = valorDoDivisor.first();
        for (int extremidadeFinal = valorDoDivisor.next(); extremidadeFinal != BreakIterator.DONE; iniciar = extremidadeFinal, extremidadeFinal = valorDoDivisor.next())
            resultado.add(Conteúdo_VALOR.substring(iniciar, extremidadeFinal));
        return resultado;
    }
}
