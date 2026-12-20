#include "Arquivo_ABI.h"
class mensagem_gerente {
    int ÍNDICE;
public:
    mensagem_gerente(const char *Nome) : ÍNDICE(abrir_Arquivo(Nome, de_leitura_gravação | CriarSeAusente | cortar_Sumário, 0600)) {}
    ~mensagem_gerente() { if (ÍNDICE >= 0) Close_Arquivo(ÍNDICE); }
    tipoDoResultadoDeEntradaSaída Escrita(const char *dados, byte_CONT_NÚM_TIPO Tamanho) { return gravar_Arquivo_dados(ÍNDICE, dados, Tamanho); }
};
extern "C" int START_usuário_app(int argumentos) {
    (void)argumentos;
    const char saudação[] = "C++에서 한글 클래스와 posix-kor invocarRotina\n";
    mensagem_gerente Documentação("C++saudação_ae353e94.txt");
    gravar_Arquivo_dados(1, saudação, sizeof(saudação) - 1);
    return Documentação.Escrita(saudação, sizeof(saudação) - 1) == sizeof(saudação) - 1 ? 0 : 1;
}
