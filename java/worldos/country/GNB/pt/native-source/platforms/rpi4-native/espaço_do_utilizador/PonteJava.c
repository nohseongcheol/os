#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
// AOT 슬롯은 uintptr_t. Java 도구의 ficheiro/saídaTexto/인수는 compilarTudo EL0 SVC를 거친다.
#include "invocarRotina.h"
#include "java-resources.h"
#include "grupo.h"
typedef uintptr_t computador_Word;
static int área_VALOR;
static int pacoteJarAtivo, deslocarArgumentoDoPacote;
static computador_Word argumentoEncaminhado[8][257];
static unsigned substitutoUTF16Pendente;
extern int32_t entradaJava(void);
static intptr_t invocarRotina(unsigned item_CONT_NÚM, computador_Word primeiroValor, computador_Word SEGUNDO_VALOR, computador_Word ponto_de_código) {
    return invocarCódigoDoUtilizador(item_CONT_NÚM, primeiroValor, SEGUNDO_VALOR, ponto_de_código, 0, 0, 0);
}
static void valoresDeBytes(const char *dados_cargo, size_t item_CONT_NÚM) { invocarRotina(1, 1, (computador_Word)dados_cargo, item_CONT_NÚM); }
static void caractere(unsigned ponto_de_código) {
    unsigned char dados[4]; unsigned item_CONT_NÚM = 0;
    if (ponto_de_código < 128) dados[item_CONT_NÚM++] = ponto_de_código;
    else if (ponto_de_código < 2048) { dados[item_CONT_NÚM++] = 0xc0 | (ponto_de_código >> 6); dados[item_CONT_NÚM++] = 0x80 | (ponto_de_código & 63); }
    else if (ponto_de_código < 65536) { dados[item_CONT_NÚM++] = 0xe0 | (ponto_de_código >> 12); dados[item_CONT_NÚM++] = 0x80 | ((ponto_de_código >> 6) & 63); dados[item_CONT_NÚM++] = 0x80 | (ponto_de_código & 63); }
    else { dados[item_CONT_NÚM++] = 0xf0 | (ponto_de_código >> 18); dados[item_CONT_NÚM++] = 0x80 | ((ponto_de_código >> 12) & 63); dados[item_CONT_NÚM++] = 0x80 | ((ponto_de_código >> 6) & 63); dados[item_CONT_NÚM++] = 0x80 | (ponto_de_código & 63); }
    valoresDeBytes((const char *)dados, item_CONT_NÚM);
}
computador_Word ferramenta_caractere(computador_Word VALOR) {
    unsigned ponto_de_código = VALOR;
    if (substitutoUTF16Pendente) {
        unsigned parteAlta = substitutoUTF16Pendente; substitutoUTF16Pendente = 0;
        if (ponto_de_código >= 0xdc00 && ponto_de_código <= 0xdfff) { caractere(0x10000 + ((parteAlta - 0xd800) << 10) + ponto_de_código - 0xdc00); return 1; }
        caractere(0xfffd);
    }
    if (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdbff) substitutoUTF16Pendente = ponto_de_código;
    else caractere(ponto_de_código > 0x10ffff || (ponto_de_código >= 0xdc00 && ponto_de_código <= 0xdfff) ? 0xfffd : ponto_de_código);
    return 1;
}
computador_Word ferramenta_imprimir(computador_Word VALOR) {
    const computador_Word *cadeia_dados = (const computador_Word *)VALOR;
    for (computador_Word índiceOrdinal = 0; índiceOrdinal < cadeia_dados[0]; índiceOrdinal++) ferramenta_caractere(cadeia_dados[índiceOrdinal + 1]);
    return cadeia_dados[0];
}
static int caminho(computador_Word objeto_Referência, char RC_dados[512]) {
    const computador_Word *primeiroValor = (const computador_Word *)objeto_Referência;
    unsigned capacidadeUsada = 0;
    for (computador_Word índiceOrdinal = 1; índiceOrdinal <= primeiroValor[0] && primeiroValor[índiceOrdinal]; índiceOrdinal++) {
        unsigned ponto_de_código = primeiroValor[índiceOrdinal];
        // UTF-16 -> UTF-8. 기존 도구의 char[] método_MODO 경로와 호환한다.
        if (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdbff && índiceOrdinal < primeiroValor[0] && primeiroValor[índiceOrdinal + 1] >= 0xdc00 && primeiroValor[índiceOrdinal + 1] <= 0xdfff)
            { unsigned valorBaixo = primeiroValor[++índiceOrdinal]; ponto_de_código = 0x10000 + ((ponto_de_código - 0xd800) << 10) + valorBaixo - 0xdc00; }
        else if (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdfff) return -22;
        unsigned item_CONT_NÚM = ponto_de_código < 128 ? 1 : ponto_de_código < 2048 ? 2 : ponto_de_código < 65536 ? 3 : 4;
        if (capacidadeUsada + item_CONT_NÚM > 511) return -36;
        if (item_CONT_NÚM == 1) RC_dados[capacidadeUsada++] = ponto_de_código;
        else {
            RC_dados[capacidadeUsada++] = (item_CONT_NÚM == 2 ? 0xc0 : item_CONT_NÚM == 3 ? 0xe0 : 0xf0) | (ponto_de_código >> (6 * (item_CONT_NÚM - 1)));
            for (unsigned ordinalInterno = item_CONT_NÚM - 1; ordinalInterno; ordinalInterno--) RC_dados[capacidadeUsada++] = 0x80 | ((ponto_de_código >> (6 * (ordinalInterno - 1))) & 63);
        }
    }
    RC_dados[capacidadeUsada] = 0; return capacidadeUsada ? 0 : -22;
}
computador_Word ferramenta_abrir(computador_Word Nome, computador_Word Configuração_BITS) {
    char dados_cargo[512]; int erro = caminho(Nome, dados_cargo);
    return (uint32_t)(erro ? erro : invocarRotina(3, (computador_Word)dados_cargo, Configuração_BITS, 0));
}
computador_Word ferramenta_Close(computador_Word identificador_de_arquivo) { return (uint32_t)invocarRotina(4, identificador_de_arquivo, 0, 0); }
computador_Word ferramenta_leitura_byte(computador_Word identificador_de_arquivo) {
    unsigned char SEGUNDO_VALOR; intptr_t item_CONT_NÚM = invocarRotina(2, identificador_de_arquivo, (computador_Word)&SEGUNDO_VALOR, 1);
    return (uint32_t)(item_CONT_NÚM == 1 ? SEGUNDO_VALOR : item_CONT_NÚM == 0 ? 256 : item_CONT_NÚM);
}
computador_Word ferramenta_gravar_byte(computador_Word identificador_de_arquivo, computador_Word VALOR) {
    unsigned char SEGUNDO_VALOR = VALOR; return (uint32_t)invocarRotina(1, identificador_de_arquivo, (computador_Word)&SEGUNDO_VALOR, 1);
}
computador_Word ferramenta_leitura(computador_Word Nome, computador_Word destino_dados_email) {
    if (pacoteJarAtivo) {
        char dados_cargo[512]; int erro = caminho(Nome, dados_cargo); if (erro) return (uint32_t)erro;
        unsigned item_CONT_NÚM = 0; while (dados_cargo[item_CONT_NÚM]) item_CONT_NÚM++;
        if (item_CONT_NÚM >= 6) for (unsigned índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM - 6; índiceOrdinal++) if (dados_cargo[índiceOrdinal] == '.') dados_cargo[índiceOrdinal] = '/';
        unsigned char valoresDeBytes[16384]; computador_Word *destino_VALOR_cargo = (computador_Word *)destino_dados_email;
        int RECEBER_CONT_NÚM = lerPacoteJar(dados_cargo, valoresDeBytes, destino_VALOR_cargo[0] < sizeof(valoresDeBytes) ? destino_VALOR_cargo[0] : sizeof(valoresDeBytes));
        if (RECEBER_CONT_NÚM >= 0) { for (int índiceOrdinal = 0; índiceOrdinal < RECEBER_CONT_NÚM; índiceOrdinal++) destino_VALOR_cargo[índiceOrdinal + 1] = valoresDeBytes[índiceOrdinal]; return RECEBER_CONT_NÚM; }
        if (RECEBER_CONT_NÚM != -2) return (uint32_t)RECEBER_CONT_NÚM;
    }
    int identificador_de_arquivo = pacoteJarAtivo ? -2 : (int32_t)ferramenta_abrir(Nome, 0);
    if (identificador_de_arquivo < 0) {
        char dados_cargo[512]; int erro = caminho(Nome, dados_cargo); if (erro) return (uint32_t)erro;
        for (unsigned índiceOrdinal = 0; índiceOrdinal < sizeof(listaDeClassesJava) / sizeof(listaDeClassesJava[0]); índiceOrdinal++) {
            const char *Avançar_DESLOC = listaDeClassesJava[índiceOrdinal].Nome; unsigned ordinalInterno = 0;
            while (dados_cargo[ordinalInterno] && dados_cargo[ordinalInterno] == Avançar_DESLOC[ordinalInterno]) ordinalInterno++;
            if (dados_cargo[ordinalInterno] || Avançar_DESLOC[ordinalInterno]) continue;
            computador_Word *destino_VALOR_cargo = (computador_Word *)destino_dados_email;
            if (destino_VALOR_cargo[0] < listaDeClassesJava[índiceOrdinal].Tamanho) return (uint32_t)-27;
            for (ordinalInterno = 0; ordinalInterno < listaDeClassesJava[índiceOrdinal].Tamanho; ordinalInterno++) destino_VALOR_cargo[ordinalInterno + 1] = listaDeClassesJava[índiceOrdinal].dados[ordinalInterno];
            return listaDeClassesJava[índiceOrdinal].Tamanho;
        }
        return (uint32_t)identificador_de_arquivo;
    }
    computador_Word *primeiroValor = (computador_Word *)destino_dados_email;
    intptr_t Tamanho = invocarRotina(9, identificador_de_arquivo, 0, 0), concluído_valor = 0;
    if (Tamanho < 0 || (computador_Word)Tamanho > primeiroValor[0]) { ferramenta_Close(identificador_de_arquivo); return (uint32_t)(Tamanho < 0 ? Tamanho : -27); }
    unsigned char bloco_de_dados[256];
    while (concluído_valor < Tamanho) {
        intptr_t item_CONT_NÚM = invocarRotina(2, identificador_de_arquivo, (computador_Word)bloco_de_dados, Tamanho - concluído_valor < 256 ? Tamanho - concluído_valor : 256);
        if (item_CONT_NÚM <= 0) { ferramenta_Close(identificador_de_arquivo); return (uint32_t)(item_CONT_NÚM ? item_CONT_NÚM : -5); }
        for (intptr_t índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) primeiroValor[1 + concluído_valor + índiceOrdinal] = bloco_de_dados[índiceOrdinal];
        concluído_valor += item_CONT_NÚM;
    }
    ferramenta_Close(identificador_de_arquivo); return concluído_valor;
}
computador_Word ferramenta_gravar(computador_Word Nome, computador_Word dadosDeOrigem, computador_Word entrada_CONT_NÚM_8f7753a1) {
    const computador_Word *primeiroValor = (const computador_Word *)dadosDeOrigem;
    if (entrada_CONT_NÚM_8f7753a1 > primeiroValor[0] || entrada_CONT_NÚM_8f7753a1 > 16384) return (uint32_t)-27;
    int identificador_de_arquivo = (int32_t)ferramenta_abrir(Nome, 577); if (identificador_de_arquivo < 0) return (uint32_t)identificador_de_arquivo;
    unsigned char bloco_de_dados[256]; computador_Word concluído_valor = 0;
    while (concluído_valor < entrada_CONT_NÚM_8f7753a1) {
        computador_Word item_CONT_NÚM = entrada_CONT_NÚM_8f7753a1 - concluído_valor < 256 ? entrada_CONT_NÚM_8f7753a1 - concluído_valor : 256;
        for (computador_Word índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) bloco_de_dados[índiceOrdinal] = primeiroValor[1 + concluído_valor + índiceOrdinal];
        intptr_t resultado = invocarRotina(1, identificador_de_arquivo, (computador_Word)bloco_de_dados, item_CONT_NÚM);
        if (resultado <= 0) { ferramenta_Close(identificador_de_arquivo); return (uint32_t)(resultado ? resultado : -5); }
        concluído_valor += resultado;
    }
    ferramenta_Close(identificador_de_arquivo); return entrada_CONT_NÚM_8f7753a1;
}
computador_Word contagemDeArgumentosDaFerramenta(void) { return invocarRotina(15, UINTPTR_MAX, 0, 0) - (pacoteJarAtivo ? deslocarArgumentoDoPacote : 0); }
computador_Word ferramenta_argumento(computador_Word PROC_ÍNDICE) {
    static const computador_Word vazio_VALOR[1] = {0};
    if (PROC_ÍNDICE >= 8) return (computador_Word)vazio_VALOR;
    unsigned char entrada[256]; intptr_t item_CONT_NÚM;
    if (pacoteJarAtivo && PROC_ÍNDICE == 0) { const char *dados_cargo = classePrincipalDoPacote(); item_CONT_NÚM = 0; while (dados_cargo[item_CONT_NÚM] && item_CONT_NÚM < 255) { entrada[item_CONT_NÚM] = dados_cargo[item_CONT_NÚM]; item_CONT_NÚM++; } }
    else item_CONT_NÚM = invocarRotina(15, PROC_ÍNDICE + (pacoteJarAtivo ? deslocarArgumentoDoPacote : 0), (computador_Word)entrada, sizeof(entrada));
    if (item_CONT_NÚM < 0) return (computador_Word)vazio_VALOR;
    computador_Word *RC_dados = argumentoEncaminhado[PROC_ÍNDICE]; unsigned entrada_CONT_NÚM_8f7753a1 = 0;
    for (intptr_t índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM;) {
        unsigned ponto_de_código = entrada[índiceOrdinal++], háMaisDados = ponto_de_código < 128 ? 0 : ponto_de_código >= 0xc2 && ponto_de_código < 0xe0 ? 1 : ponto_de_código < 0xf0 && ponto_de_código >= 0xe0 ? 2 : ponto_de_código >= 0xf0 && ponto_de_código <= 0xf4 ? 3 : 4;
        if (háMaisDados == 4 || índiceOrdinal + háMaisDados > item_CONT_NÚM) { RC_dados[++entrada_CONT_NÚM_8f7753a1] = 0xfffd; continue; }
        unsigned dadosMínimos = háMaisDados == 1 ? 128 : háMaisDados == 2 ? 2048 : háMaisDados == 3 ? 65536 : 0;
        if (háMaisDados) ponto_de_código &= (1u << (6 - háMaisDados)) - 1;
        unsigned ordinalInterno = 0;
        while (ordinalInterno < háMaisDados && (entrada[índiceOrdinal] & 0xc0) == 0x80) { ponto_de_código = (ponto_de_código << 6) | (entrada[índiceOrdinal++] & 63); ordinalInterno++; }
        if (ordinalInterno != háMaisDados || ponto_de_código < dadosMínimos || ponto_de_código > 0x10ffff || (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdfff)) ponto_de_código = 0xfffd;
        if (ponto_de_código >= 65536) { ponto_de_código -= 65536; RC_dados[++entrada_CONT_NÚM_8f7753a1] = 0xd800 | (ponto_de_código >> 10); RC_dados[++entrada_CONT_NÚM_8f7753a1] = 0xdc00 | (ponto_de_código & 1023); }
        else RC_dados[++entrada_CONT_NÚM_8f7753a1] = ponto_de_código;
    }
    RC_dados[0] = entrada_CONT_NÚM_8f7753a1; return (computador_Word)RC_dados;
}
computador_Word ferramenta_Tipo(void) { return área_VALOR; }
void falhaFatalDoNúcleo(const char *aviso_SMS) {
    const char *dados_cargo = aviso_SMS; while (*dados_cargo) dados_cargo++;
    valoresDeBytes("Java tool runtime error: ", 25); valoresDeBytes(aviso_SMS, dados_cargo - aviso_SMS); caractere(10);
    invocarRotina(6, 1, 0, 0); for (;;) {}
}
int START_usuário_app(int método_MODO) {
    área_VALOR = método_MODO;
    unsigned char primeiraEntrada[256]; intptr_t item_CONT_NÚM = invocarRotina(15, 0, (computador_Word)primeiraEntrada, sizeof(primeiraEntrada));
    if (método_MODO == 2 || (método_MODO == 1 && item_CONT_NÚM == 4 && primeiraEntrada[0] == '-' && primeiraEntrada[1] == 'j' && primeiraEntrada[2] == 'a' && primeiraEntrada[3] == 'r')) {
        deslocarArgumentoDoPacote = método_MODO == 2 ? 0 : 1;
        char Arquivo_entrada_nome[256]; intptr_t duração_dados = invocarRotina(15, deslocarArgumentoDoPacote, (computador_Word)Arquivo_entrada_nome, sizeof(Arquivo_entrada_nome));
        if (duração_dados <= 0 || abrirPacoteJar(Arquivo_entrada_nome) < 0) {
            static const char erro[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            valoresDeBytes(erro, sizeof(erro) - 1); return 1;
        }
        pacoteJarAtivo = 1;
    }
    int resultado = entradaJava();
    if (substitutoUTF16Pendente) caractere(0xfffd);
    return resultado;
}

// UDP는 nativo 커널의 SVC를 통과하며 em_dia_item 127.0.0.1만 제공한다.
struct endereçoJava { uint16_t Família, número_da_porta; uint32_t Endereço; unsigned char valor_zero[8]; };
static struct endereçoJava UDP_email(unsigned número_da_porta) {
    struct endereçoJava primeiroValor = {2, (uint16_t)((número_da_porta << 8) | (número_da_porta >> 8)), 0x0100007f, {0}}; return primeiroValor;
}
computador_Word ferramenta_UDP_abrir(computador_Word número_da_porta) {
    intptr_t identificador_de_arquivo = invocarRotina(32, 2, 2, 17); if (identificador_de_arquivo < 0) return (uint32_t)identificador_de_arquivo;
    struct endereçoJava primeiroValor = UDP_email(número_da_porta);
    primeiroValor.Endereço = 0;
    intptr_t Estado_VALOR = invocarRotina(33, identificador_de_arquivo, (computador_Word)&primeiroValor, sizeof(primeiroValor));
    if (Estado_VALOR < 0) { ferramenta_Close(identificador_de_arquivo); return (uint32_t)Estado_VALOR; }
    return identificador_de_arquivo;
}
computador_Word ferramenta_UDP_enviar(computador_Word identificador_de_arquivo, computador_Word número_da_porta, computador_Word MATRIZ_VALOR, computador_Word duração_VALOR) {
    const computador_Word *endereçoDeOrigem = (const computador_Word *)MATRIZ_VALOR; unsigned char dados[512];
    if (duração_VALOR > 512 || duração_VALOR > endereçoDeOrigem[0]) return (uint32_t)-90;
    for (computador_Word índiceOrdinal = 0; índiceOrdinal < duração_VALOR; índiceOrdinal++) dados[índiceOrdinal] = endereçoDeOrigem[índiceOrdinal + 1];
    struct endereçoJava primeiroValor = UDP_email(número_da_porta);
    return (uint32_t)invocarCódigoDoUtilizador(34, identificador_de_arquivo, (computador_Word)dados, duração_VALOR, 0, (computador_Word)&primeiroValor, sizeof(primeiroValor));
}
static uint32_t inverterOrdemDosBytes(uint32_t item_CONT_NÚM) { return (item_CONT_NÚM>>24)|((item_CONT_NÚM>>8)&0xff00)|((item_CONT_NÚM<<8)&0xff0000)|(item_CONT_NÚM<<24); }
computador_Word ferramenta_UDP_enviar_email(computador_Word identificador_de_arquivo, computador_Word Endereço, computador_Word número_da_porta, computador_Word MATRIZ_VALOR, computador_Word duração_VALOR) {
    const computador_Word *endereçoDeOrigem = (const computador_Word *)MATRIZ_VALOR; unsigned char dados[512];
    if (duração_VALOR > 512 || duração_VALOR > endereçoDeOrigem[0]) return (uint32_t)-90;
    for (computador_Word índiceOrdinal = 0; índiceOrdinal < duração_VALOR; índiceOrdinal++) dados[índiceOrdinal] = endereçoDeOrigem[índiceOrdinal + 1];
    struct endereçoJava primeiroValor = UDP_email(número_da_porta); primeiroValor.Endereço = inverterOrdemDosBytes(Endereço);
    return (uint32_t)invocarCódigoDoUtilizador(34, identificador_de_arquivo, (computador_Word)dados, duração_VALOR, 0, (computador_Word)&primeiroValor, sizeof(primeiroValor));
}
computador_Word ferramenta_Conexão(computador_Word identificador_de_arquivo, computador_Word Endereço, computador_Word número_da_porta) {
    struct endereçoJava primeiroValor = UDP_email(número_da_porta); primeiroValor.Endereço = inverterOrdemDosBytes(Endereço);
    uint32_t iniciar = invocarRotina(7, 0, 0, 0);
    for (;;) {
        intptr_t resultado = invocarRotina(37, identificador_de_arquivo, (computador_Word)&primeiroValor, sizeof(primeiroValor));
        if (resultado != -115) return (uint32_t)resultado;
        if ((uint32_t)(invocarRotina(7, 0, 0, 0) - iniciar) >= 1000) return (uint32_t)-110;
    }
}
computador_Word receberDatagramaNaFerramenta(computador_Word identificador_de_arquivo, computador_Word MATRIZ_VALOR, computador_Word buffer_capacidade) {
    computador_Word *destino_email = (computador_Word *)MATRIZ_VALOR; unsigned char dados[512];
    if (buffer_capacidade > 512 || destino_email[0] < 514) return (uint32_t)-90;
    struct endereçoJava primeiroValor; unsigned duração_dados = sizeof(primeiroValor);
    intptr_t item_CONT_NÚM = invocarCódigoDoUtilizador(35, identificador_de_arquivo, (computador_Word)dados, buffer_capacidade, 0, (computador_Word)&primeiroValor, (computador_Word)&duração_dados);
    if (item_CONT_NÚM >= 0) { for (intptr_t índiceOrdinal = 0; índiceOrdinal < item_CONT_NÚM; índiceOrdinal++) destino_email[índiceOrdinal + 1] = dados[índiceOrdinal]; destino_email[513] = (primeiroValor.número_da_porta << 8 | primeiroValor.número_da_porta >> 8) & 65535; destino_email[514] = inverterOrdemDosBytes(primeiroValor.Endereço); }
    return (uint32_t)item_CONT_NÚM;
}
computador_Word ferramenta_UDP_porta(computador_Word identificador_de_arquivo) {
    struct endereçoJava primeiroValor; unsigned duração_dados = sizeof(primeiroValor);
    intptr_t valorDevolvido = invocarRotina(36, identificador_de_arquivo, (computador_Word)&primeiroValor, (computador_Word)&duração_dados);
    return (uint32_t)(valorDevolvido < 0 ? valorDevolvido : (primeiroValor.número_da_porta << 8 | primeiroValor.número_da_porta >> 8) & 65535);
}
computador_Word milissegundosDaFerramenta(void) { return (uint32_t)invocarRotina(7, 0, 0, 0); }
computador_Word larguraDoEcrãDaFerramenta(void) { return (uint32_t)lerLarguraDoEcrã(); }
computador_Word ferramenta_tela_altura(void) { return (uint32_t)leitura_tela_altura(); }
computador_Word ferramenta_gráficos_aguarde(void) { return (uint32_t)aguardarTeclaDoEcrã(); }
computador_Word ferramenta_retângulo(computador_Word coordenada_X, computador_Word Y_coordenada, computador_Word larguraPedida, computador_Word solicitado_altura_VALOR, computador_Word corDoPíxel) {
    return (uint32_t)invocarCódigoDoUtilizador(13, coordenada_X, Y_coordenada, corDoPíxel, larguraPedida, solicitado_altura_VALOR, 0);
}

computador_Word ferramenta_fluxo(computador_Word Acção,computador_Word identificador_de_arquivo,computador_Word VALOR){
    if(Acção==0)return (uint32_t)invocarRotina(32,2,1,6);
    struct endereçoJava primeiroValor=UDP_email(VALOR);
    if(Acção==1){primeiroValor.Endereço=0;intptr_t valorDevolvido=invocarRotina(33,identificador_de_arquivo,(computador_Word)&primeiroValor,sizeof(primeiroValor));return (uint32_t)(valorDevolvido<0?valorDevolvido:invocarRotina(38,identificador_de_arquivo,4,0));}
    if(Acção==2)return (uint32_t)invocarRotina(37,identificador_de_arquivo,(computador_Word)&primeiroValor,sizeof(primeiroValor));
    if(Acção==3)return (uint32_t)invocarRotina(39,identificador_de_arquivo,0,0);
    if(Acção==4)return ferramenta_UDP_porta(identificador_de_arquivo);
    if(Acção==5)return (uint32_t)invocarRotina(40,identificador_de_arquivo,0,0);
    return (uint32_t)-22;
}
computador_Word ferramenta_GUI(computador_Word Acção,computador_Word identificador_VALOR,computador_Word primeiroValor,computador_Word SEGUNDO_VALOR,computador_Word ponto_de_código,computador_Word destino_dados){return (uint32_t)invocarCódigoDoUtilizador(20,Acção,identificador_VALOR,primeiroValor,SEGUNDO_VALOR,ponto_de_código,destino_dados);}
computador_Word ferramenta_GUI_SMS(computador_Word identificador_VALOR,computador_Word MATRIZ_VALOR,computador_Word item_CONT_NÚM){
    const computador_Word *endereçoDeOrigem=(const computador_Word *)MATRIZ_VALOR;uint32_t dados[127];unsigned entrada_CONT_NÚM_8f7753a1=0;
    if(item_CONT_NÚM>endereçoDeOrigem[0])return (uint32_t)-22;
    for(computador_Word índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++){unsigned codificação_de_caracteres=endereçoDeOrigem[índiceOrdinal+1];if(codificação_de_caracteres>=0xd800&&codificação_de_caracteres<=0xdbff&&índiceOrdinal+1<item_CONT_NÚM){unsigned valorBaixo=endereçoDeOrigem[++índiceOrdinal+1];if(valorBaixo<0xdc00||valorBaixo>0xdfff)return (uint32_t)-22;codificação_de_caracteres=0x10000+((codificação_de_caracteres-0xd800)<<10)+valorBaixo-0xdc00;}if(entrada_CONT_NÚM_8f7753a1==127)return (uint32_t)-22;dados[entrada_CONT_NÚM_8f7753a1++]=codificação_de_caracteres;}
    return (uint32_t)invocarCódigoDoUtilizador(21,identificador_VALOR,(computador_Word)dados,entrada_CONT_NÚM_8f7753a1,0,0,0);
}

extern __typeof__(ferramenta_Close) tool_close __attribute__((alias("ferramenta_Close")));
extern __typeof__(ferramenta_Conexão) tool_connect __attribute__((alias("ferramenta_Conexão")));
extern __typeof__(ferramenta_GUI) tool_gui __attribute__((alias("ferramenta_GUI")));
extern __typeof__(ferramenta_GUI_SMS) tool_gui_text __attribute__((alias("ferramenta_GUI_SMS")));
extern __typeof__(ferramenta_Tipo) tool_kind __attribute__((alias("ferramenta_Tipo")));
extern __typeof__(ferramenta_UDP_abrir) tool_udp_open __attribute__((alias("ferramenta_UDP_abrir")));
extern __typeof__(ferramenta_UDP_enviar) tool_udp_send __attribute__((alias("ferramenta_UDP_enviar")));
extern __typeof__(ferramenta_UDP_enviar_email) tool_udp_send_address __attribute__((alias("ferramenta_UDP_enviar_email")));
extern __typeof__(ferramenta_UDP_porta) tool_udp_port __attribute__((alias("ferramenta_UDP_porta")));
extern __typeof__(ferramenta_abrir) tool_open __attribute__((alias("ferramenta_abrir")));
extern __typeof__(ferramenta_argumento) tool_argument __attribute__((alias("ferramenta_argumento")));
extern __typeof__(ferramenta_caractere) tool_character __attribute__((alias("ferramenta_caractere")));
extern __typeof__(ferramenta_fluxo) tool_stream __attribute__((alias("ferramenta_fluxo")));
extern __typeof__(ferramenta_gravar) tool_write __attribute__((alias("ferramenta_gravar")));
extern __typeof__(ferramenta_gravar_byte) tool_write_byte __attribute__((alias("ferramenta_gravar_byte")));
extern __typeof__(ferramenta_gráficos_aguarde) tool_graphics_wait __attribute__((alias("ferramenta_gráficos_aguarde")));
extern __typeof__(ferramenta_imprimir) tool_print __attribute__((alias("ferramenta_imprimir")));
extern __typeof__(ferramenta_leitura) tool_read __attribute__((alias("ferramenta_leitura")));
extern __typeof__(ferramenta_leitura_byte) tool_read_byte __attribute__((alias("ferramenta_leitura_byte")));
extern __typeof__(ferramenta_retângulo) tool_rectangle __attribute__((alias("ferramenta_retângulo")));
extern __typeof__(milissegundosDaFerramenta) tool_millis __attribute__((alias("milissegundosDaFerramenta")));
extern __typeof__(contagemDeArgumentosDaFerramenta) tool_argc __attribute__((alias("contagemDeArgumentosDaFerramenta")));
extern __typeof__(receberDatagramaNaFerramenta) tool_udp_recv __attribute__((alias("receberDatagramaNaFerramenta")));
extern __typeof__(falhaFatalDoNúcleo) kernel_panic __attribute__((alias("falhaFatalDoNúcleo")));
