// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java ferramentas 전용 SVC Ligar. 기존 x86 ferramentas 원문을 함께 빌드한다. */
public final class espaço_do_utilizador {
    public static native int abrir_Arquivo_descritor(int[] Nome, int Definições);
    public static native int lerUmByteDoFicheiro(int descritor_entrada);
    public static native int escreverUmByteNoFicheiro(int descritor_entrada, int VALOR);
    public static native int Close_Arquivo_descritor(int descritor_entrada);
    public static native int leitura_Arquivo(int[] Nome, int[] dados);
    public static native int gravar_Arquivo(int[] Nome, int[] dados, int duração_VALOR);
    public static native int Escrita(String texto);
    public static native int gravar_caractere_VALOR(int VALOR);
    public static native int contagemDeArgumentos();
    public static native String argumentos(int ÍNDICE);
    public static native int ferramenta_número();
    public static native int tela_conexão(int Acção, int ÍNDICE, int primeiroOperando, int SEGUNDO_operando, int terceiroOperando, int quartoOperando);
    public static native int tela_SMS(int ÍNDICE, int[] texto, int duração_VALOR);
    public static native int larguraDoEcrã();
    public static native int tela_altura();
    public static native int fluxo_visual(int Acção, int descritor_entrada, int VALOR);
    public static native int Conexão_fluxo(int descritor_entrada, int Endereço, int porta_VALOR);
    public static native int abrir_rede(int porta_VALOR);
    public static native int enviar_rede(int descritor_entrada, int Endereço, int porta_VALOR, int[] dados, int duração_VALOR);
    public static native int receber_rede(int descritor_entrada, int[] dados, int duração_VALOR);
    public static native int rede_porta(int descritor_entrada);
    public static native int milissegundos();
    public static native int aguardarPelaImagem();
    public static native int retângulo(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR, int valorDaCor);
}
