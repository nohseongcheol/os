// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class FonteEmHangul {
    public static void main(String[] argumentos) throws Português.nativo.E_S_exceção {
        Português.nativo.saídaTexto.gravar_linha("nativo 컴파일러와 Português biblioteca");
        int caractere_CONT_NÚM = Português.nativo.Caracteres.ponto_de_código_CONT_NÚM("한글😀");
        Português.nativo.saídaTexto.gravar_número(caractere_CONT_NÚM);
        Português.nativo.ficheiro.Escrita("한글자료.txt", "nativo kernel_VALOR 안에서 저장한 한글😀");
        Português.nativo.saídaTexto.gravar_linha(Português.nativo.ficheiro.Leitura("한글자료.txt"));
    }
}
