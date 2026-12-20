#include "rede_ABI.h"
static malha_soquete_email Endereço(unsigned porta_VALOR) {
    malha_soquete_email VALOR = {}; VALOR.email_Família = malha_Família;
    VALOR.número_da_porta = inteiroCurtoEmOrdemDeRede(porta_VALOR); VALOR.endereço_na_Internet.email_VALOR = rede_inteiro(endereço_de_loopback); return VALOR;
}
extern "C" int START_usuário_app(int) {
    int extremoEmissor = Criar_empresa(malha_Família, datagrama_soquete, 0);
    int extremoRecetor = Criar_empresa(malha_Família, datagrama_soquete, datagrama_protocolo);
    if (extremoEmissor < 0 || extremoRecetor < 0) return 1;
    malha_soquete_email chegada = Endereço(7777), partida = Endereço(7778), endereçoDeEnvio = {};
    soquete_email_duração_TIPO email_duração = sizeof(endereçoDeEnvio);
    if (BIND_email(extremoRecetor, (soquete_email *)&chegada, sizeof(chegada))) return 2;
    if (BIND_email(extremoEmissor, (soquete_email *)&chegada, sizeof(chegada)) != -1 || número_do_erro != 98) return 3;
    if (BIND_email(extremoEmissor, (soquete_email *)&partida, sizeof(partida))) return 4;
    static const char Conteúdo_VALOR[] = "한글 UDP loopback 😀";
    char RECEBER_VALOR[64] = {};
    if (enviar_datagrama_dados(extremoEmissor, Conteúdo_VALOR, sizeof(Conteúdo_VALOR), 0, (soquete_email *)&chegada, sizeof(chegada)) != sizeof(Conteúdo_VALOR)) return 5;
    if (receber_datagrama_dados(extremoRecetor, (void *)Conteúdo_VALOR, sizeof(Conteúdo_VALOR), 0, 0, 0) != -1 || número_do_erro != 14) return 6;
    if (receber_datagrama_dados(extremoRecetor, RECEBER_VALOR, sizeof(RECEBER_VALOR), 0, (soquete_email *)&endereçoDeEnvio, &email_duração) != sizeof(Conteúdo_VALOR)) return 7;
    if (email_duração != sizeof(endereçoDeEnvio) || inteiroCurtoNaOrdemDoDispositivo(endereçoDeEnvio.número_da_porta) != 7778 || celular_ordem_inteiro(endereçoDeEnvio.endereço_na_Internet.email_VALOR) != endereço_de_loopback) return 8;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < sizeof(Conteúdo_VALOR); índiceOrdinal++) if (RECEBER_VALOR[índiceOrdinal] != Conteúdo_VALOR[índiceOrdinal]) return 9;
    if (receber_datagrama_dados(extremoRecetor, RECEBER_VALOR, sizeof(RECEBER_VALOR), 0, 0, 0) != -1 || número_do_erro != 11) return 10;
    if (enviar_datagrama_dados(extremoRecetor, RECEBER_VALOR, sizeof(Conteúdo_VALOR), 0, (soquete_email *)&endereçoDeEnvio, sizeof(endereçoDeEnvio)) != sizeof(Conteúdo_VALOR)) return 11;
    if (receber_datagrama_dados(extremoEmissor, RECEBER_VALOR, 4, 0, 0, 0) != 4) return 12;
    if (receber_datagrama_dados(extremoEmissor, RECEBER_VALOR, 4, 0, 0, 0) != -1 || número_do_erro != 11) return 13;
    for (int índiceOrdinal = 0; índiceOrdinal < 4; índiceOrdinal++) if (enviar_datagrama_dados(extremoEmissor, Conteúdo_VALOR, sizeof(Conteúdo_VALOR), 0, (soquete_email *)&chegada, sizeof(chegada)) != sizeof(Conteúdo_VALOR)) return 14;
    if (enviar_datagrama_dados(extremoEmissor, Conteúdo_VALOR, sizeof(Conteúdo_VALOR), 0, (soquete_email *)&chegada, sizeof(chegada)) != -1 || número_do_erro != 11) return 15;
    for (int índiceOrdinal = 0; índiceOrdinal < 4; índiceOrdinal++) if (receber_datagrama_dados(extremoRecetor, RECEBER_VALOR, sizeof(RECEBER_VALOR), 0, 0, 0) != sizeof(Conteúdo_VALOR)) return 16;
    if (enviar_datagrama_dados(extremoEmissor, 0, 0, 0, (soquete_email *)&chegada, sizeof(chegada)) != 0 ||
        receber_datagrama_dados(extremoRecetor, 0, 0, 0, 0, 0) != 0) return 21;
    chegada.endereço_na_Internet.email_VALOR = rede_inteiro(0x08080808);
    if (enviar_datagrama_dados(extremoEmissor, Conteúdo_VALOR, sizeof(Conteúdo_VALOR), 0, (soquete_email *)&chegada, sizeof(chegada)) != -1 || número_do_erro != 101) return 17;
    if (Criar_empresa(malha_Família, fluxo_rede, datagrama_protocolo) != -1 || número_do_erro != 93) return 18;
    email_duração = sizeof(endereçoDeEnvio);
    if (leitura_soquete_email(extremoRecetor, (soquete_email *)&endereçoDeEnvio, &email_duração) || inteiroCurtoNaOrdemDoDispositivo(endereçoDeEnvio.número_da_porta) != 7777) return 19;
    if (Close_Arquivo(extremoRecetor) || Close_Arquivo(extremoRecetor) != -1 || número_do_erro != 9) return 20;
    // 보내는곳은 열어 둔다: sair_app 시 프로세스별 socket 정리를 검사한다.
    static const char estáConcluído[] = "EL0 UDP LOOPBACK PASS (external network unavailable)\n";
    gravar_Arquivo_dados(1, estáConcluído, sizeof(estáConcluído) - 1);
    return 0;
}
