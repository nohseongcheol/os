#include "rede_ABI.h"

int START_usuário_app(int argumentos) {
    (void)argumentos;
    struct malha_soquete_email Endereço = {0};
    Endereço.email_Família = malha_Família;
    Endereço.número_da_porta = inteiroCurtoEmOrdemDeRede(9260);
    Endereço.endereço_na_Internet.email_VALOR = rede_inteiro(endereço_de_loopback);
    int servidor_VALOR = Criar_empresa(malha_Família, fluxo_rede, fluxo_protocolo_de_transporte);
    if (servidor_VALOR < 0 || BIND_email(servidor_VALOR, (struct soquete_email *)&Endereço, sizeof(Endereço)) < 0 ||
        aguardarLigaçãoDeRede(servidor_VALOR, 4) < 0) return 1;
    if (aceitar_conexão_de_rede(servidor_VALOR, 0, 0) != -1 || número_do_erro != 11) return 2;
    int convidado_VALOR = Criar_empresa(malha_Família, fluxo_rede, fluxo_protocolo_de_transporte);
    if (convidado_VALOR < 0 || Conexão_rede(convidado_VALOR, (struct soquete_email *)&Endereço, sizeof(Endereço)) < 0) return 3;
    int Ligar = aceitar_conexão_de_rede(servidor_VALOR, 0, 0);
    if (Ligar < 0) return 4;
    unsigned char elementoAEnviar[1500], RECEBER_item[1500];
    for (int número = 0; número < 1500; número++) elementoAEnviar[número] = (unsigned char)número;
    int quantidadeEnviada = 0;
    while (quantidadeEnviada < 1024) {
        int duração_VALOR = gravar_Arquivo_dados(convidado_VALOR, elementoAEnviar + quantidadeEnviada, sizeof(elementoAEnviar) - quantidadeEnviada);
        if (duração_VALOR <= 0) return 5;
        quantidadeEnviada += duração_VALOR;
    }
    if (gravar_Arquivo_dados(convidado_VALOR, elementoAEnviar, 1) != -1 || número_do_erro != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 compilarTudo 읽은 BACK_VALOR EOF가 된다. */
    Close_Arquivo(convidado_VALOR);
    int RECEBER_CONT_NÚM = 0;
    while (RECEBER_CONT_NÚM < quantidadeEnviada) {
        int duração_VALOR = leitura_Arquivo_dados(Ligar, RECEBER_item + RECEBER_CONT_NÚM, sizeof(RECEBER_item) - RECEBER_CONT_NÚM);
        if (duração_VALOR <= 0) return 7;
        RECEBER_CONT_NÚM += duração_VALOR;
    }
    for (int número = 0; número < RECEBER_CONT_NÚM; número++) if (RECEBER_item[número] != elementoAEnviar[número]) return 8;
    if (leitura_Arquivo_dados(Ligar, RECEBER_item, 1) != 0) return 9;
    if (gravar_Arquivo_dados(Ligar, elementoAEnviar, 1) != -1 || número_do_erro != 32) return 10;
    Close_Arquivo(Ligar); Close_Arquivo(servidor_VALOR);
    const char resultado[] = "C posix-kor 연결형 comunicação PASS\n";
    gravar_Arquivo_dados(1, resultado, sizeof(resultado) - 1);
    return 0;
}
