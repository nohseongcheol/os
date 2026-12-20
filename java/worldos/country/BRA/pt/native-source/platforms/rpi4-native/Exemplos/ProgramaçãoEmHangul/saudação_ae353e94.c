#include "Arquivo_ABI.h"
int START_usuário_app(int argumentos) {
    (void)argumentos;
    const char saudação[] = "C에서 한글 이름과 posix-kor invocarRotina\n";
    int Documentação = abrir_Arquivo("C인사.txt", de_leitura_gravação | CriarSeAusente | cortar_Sumário, 0600);
    if (Documentação < 0) return 1;
    tipoDoResultadoDeEntradaSaída quantidadeRegistrada = gravar_Arquivo_dados(Documentação, saudação, sizeof(saudação) - 1);
    Close_Arquivo(Documentação);
    gravar_Arquivo_dados(1, saudação, sizeof(saudação) - 1);
    return quantidadeRegistrada == sizeof(saudação) - 1 ? 0 : 2;
}
