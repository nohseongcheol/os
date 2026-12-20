#include <Arquivo_ABI.h>
#if defined(__linux__) || !defined(__JKOROS__) || __STDC_HOSTED__
#error This sample must be compiled with the native guest cc command.
#endif

int main(int contagemDeArgumentos, char **argumento_Lista) {
    if (contagemDeArgumentos < 1 || !argumento_Lista[0]) return 2;
    const char saudação[] = "nativo 커널의 C와 Português POSIX\n";
    int Documentação = abrir_Arquivo("saudação_ae353e94.txt", de_leitura_gravação | CriarSeAusente | cortar_Sumário, 0600);
    if (Documentação < 0) return 1;
    tipoDoResultadoDeEntradaSaída duração_VALOR = gravar_Arquivo_dados(Documentação, saudação, sizeof(saudação) - 1);
    Close_Arquivo(Documentação);
    gravar_Arquivo_dados(1, saudação, sizeof(saudação) - 1);
    return duração_VALOR == sizeof(saudação) - 1 ? 0 : 3;
}
