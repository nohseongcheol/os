#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "tela_informações.h"
// EL0 Executar_comando computador camada_VALOR. ficheiro dados/정책은 기존 AOT Java 커널에 위임한다.
#include "espaço_do_utilizador.h"
#include "Arquivo_ABI.h"
#include "rede_ABI.h"
#include "../rede_pilha/rede_pilha.h"
extern int32_t destinoRemotoJava(int32_t), endereçoDoFluxoJava(int32_t);
#define computador_registro(primeiroValor) (*(volatile uint32_t *)(uintptr_t)(primeiroValor))
#define IRQ_distribuidor 0xff841000ul
#define IRQ_CPU_interface 0xff842000ul
#define tamanho_da_página 4096ul
#define acesso_favorito (1ul << 10)
#define não_Executar_Permissão (1ul << 53)
#define usuário_não_Executar (1ul << 54)
#define normal_Memória ((1ul << 2) | (3ul << 8) | acesso_favorito)
#define kernel_página (3ul | normal_Memória | não_Executar_Permissão | usuário_não_Executar)
#define usuário_de_leitura_gravação (3ul | normal_Memória | (1ul << 6) | não_Executar_Permissão | usuário_não_Executar)
#define usuário_somente_leitura (3ul | normal_Memória | (3ul << 6) | não_Executar_Permissão | usuário_não_Executar)
#define usuário_leitura_Executar (3ul | normal_Memória | (3ul << 6) | não_Executar_Permissão)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t escreverCaractereNaPlaca(uintptr_t), lerCaractereDaPlaca(void), milissegundosDaPlaca(void);
extern uintptr_t Quadro_pixel(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t memóriaDeVídeoDaPlaca(void);
extern uintptr_t Quadro_Terminal(uintptr_t);
extern int Terminal_Pendente(void);
extern int32_t intérpreteJavaInterativo(void);
extern int32_t inícioDoCaminhoJava(int32_t), byteDoCaminhoJava(int32_t,int32_t);
extern int32_t criarPastaJava(void), removerPastaJava(void), tipoDeEntradaJava(void);
extern int invocarTela(int,unsigned,int,int,int,int,int),tela_SMS(int,int,const uint32_t *,unsigned);
extern void inicializar_tela(int),pressionarNaTela(int,unsigned);
extern int usuário_CV(usuário_quadro *,void *);
extern void guardarPontoFlutuanteDoUsuário(void *);
extern int usuário_inserir(uintptr_t ponto_de_entrada, uintptr_t memória_de_pilha, uintptr_t valorEncaminhado);
extern void usuário_devolver(void);
extern void falhaFatalDoNúcleo(const char *) __attribute__((noreturn));
static uint64_t raiz_email[512] __attribute__((aligned(4096)));
static uint64_t centro[4][512] __attribute__((aligned(4096)));
static uint64_t página_Lista[usuário_página_CONT_NÚM] __attribute__((aligned(4096)));
static uint8_t Permissões_Lista[usuário_página_CONT_NÚM];
static int Ativo, lista_de_arquivos[16], ABIDoLinux;
static unsigned extremidadesDoSocket[24];
extern int32_t criarSocketJava(int32_t, int32_t, int32_t), associarSocketJava(int32_t, int32_t, int32_t);
extern int32_t gravarNaRedeJava(int32_t, int32_t), lerDaRedeJava(int32_t), enviarPelaRedeJava(int32_t, int32_t, int32_t, int32_t);
extern int32_t receberNaRedeJava(int32_t, int32_t), portaDaRedeJava(int32_t), endereçoDaRedeJava(int32_t), parDaRedeJava(int32_t), fecharRedeJava(int32_t);
extern int32_t criarFluxoJava(void),associarFluxoJava(int32_t,int32_t,int32_t),escutarFluxoJava(int32_t,int32_t),ligarFluxoJava(int32_t,int32_t,int32_t),aceitarFluxoJava(int32_t),lerDoFluxoJava(int32_t,int32_t),escreverNoFluxoJava(int32_t,int32_t),portaDoFluxoJava(int32_t),parDoFluxoJava(int32_t),fecharFluxoJava(int32_t);
static int Close_soquete_empresa(unsigned identificador_de_arquivo){return identificador_de_arquivo<40?fecharRedeJava(identificador_de_arquivo):fecharFluxoJava(identificador_de_arquivo);}
static uint64_t FREQÜÊNCIA, data_limite_time;
static uintptr_t heap_encerrar;
// kernel_VALOR 셸이 준비한 UTF-8 argumentos. EL0에는 copiar_VALOR 호출만 제공한다.
static unsigned quantidadeDeArgumentosEncaminhados, comprimentoDoArgumentoEncaminhado[8];
static unsigned char argumentoEncaminhado[8][256];
typedef struct {
    int em_pausa_Estado,interativo,ABIDoLinux,lista_de_arquivos[16]; unsigned extremidadesDoSocket[24],contagemDeArgumentos,comprimentoDosArgumentos[8];
    unsigned char argumento_MATRIZ[8][256],Permissões_Lista[usuário_página_CONT_NÚM];
    uintptr_t memória_dinâmica; usuário_quadro execução_quadro;
    unsigned char ponto_flutuante_Estado[528] __attribute__((aligned(16)));
} processoGuardado;
static processoGuardado foiGuardado[4];
static int proprietário_objeto,interativo;
static uint32_t número_do_usuário[4], usuário_START_time[4], tempoAcumuladoDoUsuário[4], usuário_execução_time[4], Avançar_número_do_usuário=10;
static unsigned char usuário_comando_nome[4][288];
uint32_t leitura_usuário_Estado(unsigned entrada_VALOR_962f286b, unsigned ÍNDICE) {
    unsigned cargo_ÍNDICE=ÍNDICE&3;
    int Estado_VALOR=(Ativo && proprietário_objeto==(int)cargo_ÍNDICE) ? 1 : foiGuardado[cargo_ÍNDICE].em_pausa_Estado ? 2 : 0;
    if (entrada_VALOR_962f286b==0) return Estado_VALOR;
    if (!Estado_VALOR) return 0;
    if (entrada_VALOR_962f286b==1) return número_do_usuário[cargo_ÍNDICE];
    if (entrada_VALOR_962f286b==2) {
        unsigned char *listaDePáginas=Estado_VALOR==1?Permissões_Lista:foiGuardado[cargo_ÍNDICE].Permissões_Lista;
        unsigned página_CONT_NÚM=0; for (unsigned índiceOrdinal=0; índiceOrdinal<usuário_página_CONT_NÚM; índiceOrdinal++) if(listaDePáginas[índiceOrdinal]) página_CONT_NÚM++;
        return página_CONT_NÚM*4;
    }
    if (entrada_VALOR_962f286b==3) return (uint32_t)milissegundosDaPlaca()-usuário_START_time[cargo_ÍNDICE];
    if (entrada_VALOR_962f286b==4) return tempoAcumuladoDoUsuário[cargo_ÍNDICE]+(Estado_VALOR==1?(uint32_t)milissegundosDaPlaca()-usuário_execução_time[cargo_ÍNDICE]:0);
    if (entrada_VALOR_962f286b==5) return ÍNDICE/4<sizeof(usuário_comando_nome[0])?usuário_comando_nome[cargo_ÍNDICE][ÍNDICE/4]:0;
    return 0;
}
uintptr_t inícioDosArgumentosDaPlaca(uintptr_t entrada_CONT_NÚM_8f7753a1) {
    if (Ativo || entrada_CONT_NÚM_8f7753a1 > 8) return (uint32_t)-22;
    quantidadeDeArgumentosEncaminhados = entrada_CONT_NÚM_8f7753a1;
    memset(comprimentoDoArgumentoEncaminhado, 0, sizeof(comprimentoDoArgumentoEncaminhado));
    memset(argumentoEncaminhado, 0, sizeof(argumentoEncaminhado));
    return 0;
}
uintptr_t byteDosArgumentosDaPlaca(uintptr_t PROC_ÍNDICE, uintptr_t em_dia_cargo, uintptr_t byte_dados) {
    if (Ativo || PROC_ÍNDICE >= quantidadeDeArgumentosEncaminhados || em_dia_cargo >= 255 || em_dia_cargo != comprimentoDoArgumentoEncaminhado[PROC_ÍNDICE] || !byte_dados || byte_dados > 255)
        return (uint32_t)-22;
    argumentoEncaminhado[PROC_ÍNDICE][em_dia_cargo] = byte_dados;
    comprimentoDoArgumentoEncaminhado[PROC_ÍNDICE] = em_dia_cargo + 1;
    return 0;
}
static void sincronizarTabelas(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t Relógio_VALOR(void) { uint64_t dadosTemporários; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(dadosTemporários)); return dadosTemporários; }
static void Pare_TEMPOLIMITE(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    computador_registro(IRQ_distribuidor + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void START_TEMPOLIMITE(void) {
    uint64_t valorDoEspaçamento = FREQÜÊNCIA * 2, ligar = 1;
    data_limite_time = Relógio_VALOR() + valorDoEspaçamento;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(valorDoEspaçamento), "r"(ligar) : "memory");
}
void inicializarSistemaDoUsuário(void) {
    for (unsigned bloco_de_dados = 0; bloco_de_dados < 4; bloco_de_dados++) {
        raiz_email[bloco_de_dados] = (uintptr_t)centro[bloco_de_dados] | 3;
        for (unsigned índiceOrdinal = 0; índiceOrdinal < 512; índiceOrdinal++) {
            uintptr_t Endereço = ((uintptr_t)bloco_de_dados << 30) | ((uintptr_t)índiceOrdinal << 21);
            centro[bloco_de_dados][índiceOrdinal] = Endereço | 1 | acesso_favorito | usuário_não_Executar;
            if (Endereço >= 0xfc000000ul) centro[bloco_de_dados][índiceOrdinal] |= não_Executar_Permissão; // Device-nGnRnE
            else centro[bloco_de_dados][índiceOrdinal] |= normal_Memória; // Normal, non-cacheable
        }
    }
    for (unsigned SEGUNDO_VALOR = 0; SEGUNDO_VALOR < usuário_página_CONT_NÚM / 512; SEGUNDO_VALOR++)
        centro[0][(usuário_BASE >> 21) + SEGUNDO_VALOR] = (uintptr_t)(página_Lista + SEGUNDO_VALOR * 512) | 3;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < usuário_página_CONT_NÚM; índiceOrdinal++) página_Lista[índiceOrdinal] = (usuário_BASE + índiceOrdinal * tamanho_da_página) | kernel_página;
    uint64_t Memória_atributo_registro = 0x4400, email_Tradução_visual = 32 | (3ul << 12) | (1ul << 23), registroDeControloDoSistema;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(Memória_atributo_registro), "r"(email_Tradução_visual), "r"((uintptr_t)raiz_email) : "memory");
    sincronizarTabelas();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(registroDeControloDoSistema));
    registroDeControloDoSistema = (registroDeControloDoSistema & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(registroDeControloDoSistema) : "memory");
    uint64_t ponto_flutuante_Estado = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(ponto_flutuante_Estado) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(FREQÜÊNCIA));
    Pare_TEMPOLIMITE();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 ponto_de_entrada_VALOR 때만 Permitir_VALOR.
    computador_registro(IRQ_distribuidor) = 0;
    computador_registro(IRQ_distribuidor + 0x180) = 0xffffffff;
    computador_registro(IRQ_distribuidor + 0x80) = 0xffffffff;
    computador_registro(IRQ_distribuidor + 0x280) = 1u << 30;
    computador_registro(IRQ_distribuidor + 0x41c) = 0x80808080;
    computador_registro(IRQ_distribuidor + 0x100) = 1u << 30;
    computador_registro(IRQ_CPU_interface + 4) = 0xff;
    computador_registro(IRQ_CPU_interface + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 TI_normal 확인할 número 있다.
    int Segurança = (computador_registro(IRQ_distribuidor + 4) & (1u << 10)) != 0;
    computador_registro(IRQ_distribuidor) = Segurança ? 1 : 3;
    computador_registro(IRQ_CPU_interface) = Segurança ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char identificadorDaEstrutura[16]; uint16_t TIPO_área, computador_TIPO; uint32_t número_de_versão;
    uint64_t ponto_de_entrada, app_Cabeçalho_DESLOC, cabeçalho_da_seção_DESLOC; uint32_t Configuração_BITS;
    uint16_t executável_Cabeçalho_dimensionar, app_Cabeçalho_entrada_dimensionar, app_Cabeçalho_CONT_NÚM, cabeçalho_da_seção_entrada_dimensionar, cabeçalho_da_seção_CONT_NÚM, seção_nome_tabela_ÍNDICE;
} cabeçalhoELF;
typedef struct { uint32_t TIPO_área, Configuração_BITS; uint64_t DESLOC_VALOR, Endereço, endereçoFísico, tamanhoNoArquivo, tamanhoEmMemória, alinhar_limite; } programaELF;
_Static_assert(sizeof(cabeçalhoELF) == 64 && sizeof(programaELF) == 56, "ELF layout");
_Static_assert(sizeof(usuário_quadro) == 272, "exception assembly layout");
static int estavaContido(uint64_t DESLOC_VALOR, uint64_t Tamanho, uint64_t encerrar_DESLOC) {
    return DESLOC_VALOR <= encerrar_DESLOC && Tamanho <= encerrar_DESLOC - DESLOC_VALOR;
}
static int verificarInformaçãoAuxiliar(const unsigned char *dados_cargo, size_t Tamanho) {
    size_t em_dia_cargo = 0;
    while (estavaContido(em_dia_cargo, 12, Tamanho)) {
        uint32_t palavrasLéxicas[3]; memcpy(palavrasLéxicas, dados_cargo + em_dia_cargo, 12); em_dia_cargo += 12;
        uint64_t tamanhoDoCampoDoNome = ((uint64_t)palavrasLéxicas[0] + 3) & ~3ul;
        uint64_t tamanhoDaDescrição = ((uint64_t)palavrasLéxicas[1] + 3) & ~3ul;
        if (!estavaContido(em_dia_cargo, tamanhoDoCampoDoNome, Tamanho) || !estavaContido(em_dia_cargo + tamanhoDoCampoDoNome, tamanhoDaDescrição, Tamanho)) return 0;
        const unsigned char Nome[] = {'J','K','O','R','O','S',0};
        int éIgual = palavrasLéxicas[0] == sizeof(Nome) && palavrasLéxicas[1] == 4 && palavrasLéxicas[2] == 1;
        if (éIgual) for (unsigned índiceOrdinal = 0; índiceOrdinal < sizeof(Nome); índiceOrdinal++) if (dados_cargo[em_dia_cargo + índiceOrdinal] != Nome[índiceOrdinal]) éIgual = 0;
        uint32_t número_de_versão = 0;
        if (éIgual) memcpy(&número_de_versão, dados_cargo + em_dia_cargo + tamanhoDoCampoDoNome, 4);
        if (éIgual && número_de_versão == 1) return 1;
        em_dia_cargo += tamanhoDoCampoDoNome + tamanhoDaDescrição;
    }
    return 0;
}
static int validarArquivoELF(const unsigned char *dados, size_t Tamanho, int modoLinux) {
    if (Tamanho < sizeof(cabeçalhoELF)) return usuário_executável_erro;
    cabeçalhoELF executável_Cabeçalho; memcpy(&executável_Cabeçalho, dados, sizeof(executável_Cabeçalho));
    if (executável_Cabeçalho.identificadorDaEstrutura[0] != 127 || executável_Cabeçalho.identificadorDaEstrutura[1] != 'E' || executável_Cabeçalho.identificadorDaEstrutura[2] != 'L' || executável_Cabeçalho.identificadorDaEstrutura[3] != 'F' ||
        executável_Cabeçalho.identificadorDaEstrutura[4] != 2 || executável_Cabeçalho.identificadorDaEstrutura[5] != 1 || executável_Cabeçalho.identificadorDaEstrutura[6] != 1 || (executável_Cabeçalho.identificadorDaEstrutura[7] != 0 && (!modoLinux || executável_Cabeçalho.identificadorDaEstrutura[7] != 3)) ||
        executável_Cabeçalho.TIPO_área != 2 || executável_Cabeçalho.computador_TIPO != 183 || executável_Cabeçalho.número_de_versão != 1 || executável_Cabeçalho.Configuração_BITS || executável_Cabeçalho.executável_Cabeçalho_dimensionar != sizeof(executável_Cabeçalho) ||
        executável_Cabeçalho.app_Cabeçalho_entrada_dimensionar != sizeof(programaELF) || !executável_Cabeçalho.app_Cabeçalho_CONT_NÚM || executável_Cabeçalho.app_Cabeçalho_CONT_NÚM > 16 ||
        executável_Cabeçalho.app_Cabeçalho_DESLOC < sizeof(executável_Cabeçalho) || !estavaContido(executável_Cabeçalho.app_Cabeçalho_DESLOC, (uint64_t)executável_Cabeçalho.app_Cabeçalho_CONT_NÚM * sizeof(programaELF), Tamanho)) return usuário_executável_erro;
    uint8_t capacidadeUsada[(usuário_foto_encerrar - usuário_BASE) / tamanho_da_página] = {0};
    int válido_ponto_de_entrada = 0, ABI_OK = 0, carregamentos = 0;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < executável_Cabeçalho.app_Cabeçalho_CONT_NÚM; índiceOrdinal++) {
        programaELF dados_cargo; memcpy(&dados_cargo, dados + executável_Cabeçalho.app_Cabeçalho_DESLOC + índiceOrdinal * sizeof(dados_cargo), sizeof(dados_cargo));
        if (dados_cargo.TIPO_área == 4) {
            if (!estavaContido(dados_cargo.DESLOC_VALOR, dados_cargo.tamanhoNoArquivo, Tamanho)) return usuário_executável_erro;
            if (verificarInformaçãoAuxiliar(dados + dados_cargo.DESLOC_VALOR, dados_cargo.tamanhoNoArquivo)) ABI_OK = 1;
            continue;
        }
        if (dados_cargo.TIPO_área == 0 || dados_cargo.TIPO_área == 6 || (dados_cargo.TIPO_área == 0x6474e551 && !(dados_cargo.Configuração_BITS & 1))) continue;
        if (dados_cargo.TIPO_área != 1) return usuário_executável_erro; // PT_INTERP, DYNAMIC, TLS nãoSuportado
        if (!dados_cargo.tamanhoEmMemória) continue;
        if (dados_cargo.Configuração_BITS & ~7u || !(dados_cargo.Configuração_BITS & 4) || (dados_cargo.Configuração_BITS & 3) == 3 || dados_cargo.tamanhoNoArquivo > dados_cargo.tamanhoEmMemória ||
            (dados_cargo.tamanhoNoArquivo && !estavaContido(dados_cargo.DESLOC_VALOR, dados_cargo.tamanhoNoArquivo, Tamanho)) || dados_cargo.Endereço < usuário_BASE ||
            !estavaContido(dados_cargo.Endereço, dados_cargo.tamanhoEmMemória, usuário_foto_encerrar) ||
            (!modoLinux && ((dados_cargo.Endereço & (tamanho_da_página - 1)) || (dados_cargo.DESLOC_VALOR & (tamanho_da_página - 1)) || dados_cargo.alinhar_limite != tamanho_da_página)) ||
            (modoLinux && (((dados_cargo.Endereço ^ dados_cargo.DESLOC_VALOR) & (tamanho_da_página - 1)) || !dados_cargo.alinhar_limite ||
                (dados_cargo.alinhar_limite & (dados_cargo.alinhar_limite - 1)) || dados_cargo.alinhar_limite > 0x200000 || ((dados_cargo.Endereço ^ dados_cargo.DESLOC_VALOR) & (dados_cargo.alinhar_limite - 1))))) return usuário_executável_erro;
        unsigned primeiraEntrada = (dados_cargo.Endereço - usuário_BASE) / tamanho_da_página;
        unsigned entrada_CONT_NÚM_8f7753a1 = ((dados_cargo.Endereço & (tamanho_da_página - 1)) + dados_cargo.tamanhoEmMemória + tamanho_da_página - 1) / tamanho_da_página;
        for (unsigned página_VALOR = primeiraEntrada; página_VALOR < primeiraEntrada + entrada_CONT_NÚM_8f7753a1; página_VALOR++) {
            if (capacidadeUsada[página_VALOR]) return usuário_executável_erro;
            capacidadeUsada[página_VALOR] = 1;
        }
        if ((dados_cargo.Configuração_BITS & 1) && executável_Cabeçalho.ponto_de_entrada >= dados_cargo.Endereço && executável_Cabeçalho.ponto_de_entrada < dados_cargo.Endereço + dados_cargo.tamanhoNoArquivo && !(executável_Cabeçalho.ponto_de_entrada & 3)) válido_ponto_de_entrada = 1;
        carregamentos++;
    }
    return válido_ponto_de_entrada && (modoLinux ? !ABI_OK : ABI_OK) && carregamentos ? 0 : usuário_executável_erro;
}
int validarELFDoUsuário(const unsigned char *dados, size_t Tamanho) { return validarArquivoELF(dados, Tamanho, 0); }
static void layout_da_página(uintptr_t Endereço, uint64_t Configuração_BITS, unsigned permissões) {
    unsigned PROC_ÍNDICE = (Endereço - usuário_BASE) / tamanho_da_página;
    página_Lista[PROC_ÍNDICE] = Endereço | Configuração_BITS;
    Permissões_Lista[PROC_ÍNDICE] = permissões;
}
static int usuário_alcance(uintptr_t Endereço, size_t entrada_CONT_NÚM_8f7753a1, int emEscrita) {
    if (Endereço < usuário_BASE || !estavaContido(Endereço, entrada_CONT_NÚM_8f7753a1, usuário_encerrar)) return 0;
    if (!entrada_CONT_NÚM_8f7753a1) return 1;
    unsigned primeiraEntrada = (Endereço - usuário_BASE) / tamanho_da_página, últimoElemento = (Endereço + entrada_CONT_NÚM_8f7753a1 - 1 - usuário_BASE) / tamanho_da_página;
    for (unsigned índiceOrdinal = primeiraEntrada; índiceOrdinal <= últimoElemento; índiceOrdinal++) if (!(Permissões_Lista[índiceOrdinal] & (emEscrita ? 2 : 1))) return 0;
    return 1;
}
static int copiar_caminho(uintptr_t Endereço, char *caminho) {
    for (unsigned índiceOrdinal = 0; índiceOrdinal < 65; índiceOrdinal++) {
        if (!usuário_alcance(Endereço, 1, 0)) return -14;
        caminho[índiceOrdinal] = *(const char *)Endereço++;
        if (!caminho[índiceOrdinal]) return 0;
    }
    return -36;
}
static intptr_t kernel_RC(intptr_t resultado) { return resultado < 0 ? -número_do_erro : resultado; }
static int descritorDeArquivoMapeado(uint64_t identificador_de_arquivo) { return identificador_de_arquivo >= 3 && identificador_de_arquivo < 19 ? lista_de_arquivos[identificador_de_arquivo - 3] : -1; }
static int soquete_empresa_proprietário(uint64_t identificador_de_arquivo) { return identificador_de_arquivo >= 32 && identificador_de_arquivo < 56 && extremidadesDoSocket[identificador_de_arquivo - 32]; }
static int email_entrada(uintptr_t valorApontado, size_t duração_VALOR, struct pk_sockaddr_in *Endereço) {
    if (duração_VALOR != sizeof(*Endereço)) return -22;
    if (!usuário_alcance(valorApontado, duração_VALOR, 0)) return -14;
    memcpy(Endereço, (const void *)valorApontado, sizeof(*Endereço));
    return Endereço->sin_family == AF_INET ? 0 : -97;
}
static int email_saída_cheque(uintptr_t valorApontado, uintptr_t duração_ponteiro, pk_socklen_t *buffer_capacidade) {
    if (!usuário_alcance(duração_ponteiro, sizeof(*buffer_capacidade), 1)) return -14;
    memcpy(buffer_capacidade, (const void *)duração_ponteiro, sizeof(*buffer_capacidade));
    if (*buffer_capacidade > sizeof(struct pk_sockaddr_in)) *buffer_capacidade = sizeof(struct pk_sockaddr_in);
    if (*buffer_capacidade && !usuário_alcance(valorApontado, *buffer_capacidade, 1)) return -14;
    return 0;
}
static void email_saída(uintptr_t valorApontado, uintptr_t duração_ponteiro, pk_socklen_t buffer_capacidade, int Endereço, int número_da_porta) {
    struct pk_sockaddr_in VALOR; memset(&VALOR, 0, sizeof(VALOR));
    VALOR.sin_family = AF_INET; VALOR.sin_port = pk_htons(número_da_porta); VALOR.sin_addr.s_addr = pk_htonl(Endereço);
    if (buffer_capacidade) memcpy((void *)valorApontado, &VALOR, buffer_capacidade);
    pk_socklen_t duração_VALOR = sizeof(VALOR); memcpy((void *)duração_ponteiro, &duração_VALOR, sizeof(duração_VALOR));
}
extern uintptr_t Quadro_Canal(uintptr_t, uintptr_t);
static intptr_t nativo_Sistema_Ligar(usuário_quadro *Arquivo_entrada) {
    uintptr_t primeiroValor = Arquivo_entrada->registro_dados[0], SEGUNDO_VALOR = Arquivo_entrada->registro_dados[1], ponto_de_código = Arquivo_entrada->registro_dados[2];
    char caminho[65];
    int identificador_de_arquivo, resultado;
    switch (Arquivo_entrada->registro_dados[8]) {
    case 0: return 1; // nativo ABI 버전
    case 1: // write: ponteiro 전체를 검사한 BACK_VALOR saídaTexto/ficheiro alterar_VALOR
        if (ponto_de_código > 65536) return -22;
        if (!usuário_alcance(SEGUNDO_VALOR, ponto_de_código, 0)) return -14;
        if (primeiroValor == 1 || primeiroValor == 2) {
            uint64_t START_saída=Relógio_VALOR();
            for (size_t índiceOrdinal = 0; índiceOrdinal < ponto_de_código; índiceOrdinal++) Quadro_Canal(primeiroValor, ((const unsigned char *)SEGUNDO_VALOR)[índiceOrdinal]);
            /* 큰 tty를 그린 kernel_VALOR 시간만 돌려준다. EL0 Cálculo 기한은 늘리지 않는다. */
            if(interativo){
                data_limite_time+=Relógio_VALOR()-START_saída;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(data_limite_time) : "memory");
            }
            return ponto_de_código;
        }
        if(primeiroValor>=40&&soquete_empresa_proprietário(primeiroValor)){
            size_t item_CONT_NÚM=ponto_de_código>512?512:ponto_de_código;for(size_t índiceOrdinal=0;índiceOrdinal<item_CONT_NÚM;índiceOrdinal++)gravarNaRedeJava(índiceOrdinal,((const unsigned char *)SEGUNDO_VALOR)[índiceOrdinal]);return escreverNoFluxoJava(primeiroValor,item_CONT_NÚM);
        }
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); if (identificador_de_arquivo < 0) return -9;
        return kernel_RC(pk_write(identificador_de_arquivo, (const void *)SEGUNDO_VALOR, ponto_de_código));
    case 2:
        if (ponto_de_código > 65536) return -22;
        if (!usuário_alcance(SEGUNDO_VALOR, ponto_de_código, 1)) return -14;
        if (primeiroValor == 0) {
            size_t item_CONT_NÚM = 0;
            while (item_CONT_NÚM < ponto_de_código) {
                int caractere_VALOR = (int32_t)lerCaractereDaPlaca(); if (caractere_VALOR == -2) return item_CONT_NÚM; if (caractere_VALOR < 0) break;
                ((unsigned char *)SEGUNDO_VALOR)[item_CONT_NÚM++] = caractere_VALOR;
            }
            return item_CONT_NÚM ? (intptr_t)item_CONT_NÚM : (ponto_de_código ? -11 : 0);
        }
        if(primeiroValor>=40&&soquete_empresa_proprietário(primeiroValor)){
            resultado=lerDoFluxoJava(primeiroValor,ponto_de_código>512?512:ponto_de_código);if(resultado>0)for(int índiceOrdinal=0;índiceOrdinal<resultado;índiceOrdinal++)((unsigned char *)SEGUNDO_VALOR)[índiceOrdinal]=lerDaRedeJava(índiceOrdinal);return resultado;
        }
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); if (identificador_de_arquivo < 0) return -9;
        return kernel_RC(pk_read(identificador_de_arquivo, (void *)SEGUNDO_VALOR, ponto_de_código));
    case 3:
        resultado = copiar_caminho(primeiroValor, caminho); if (resultado) return resultado;
        if (SEGUNDO_VALOR > 0x7ff) return -22;
        for (unsigned índiceOrdinal = 0; índiceOrdinal < 16; índiceOrdinal++) if (lista_de_arquivos[índiceOrdinal] < 0) {
            identificador_de_arquivo = pk_open(caminho, (int)SEGUNDO_VALOR, 0600);
            if (identificador_de_arquivo < 0) return -número_do_erro;
            lista_de_arquivos[índiceOrdinal] = identificador_de_arquivo; return índiceOrdinal + 3;
        }
        return -24;
    case 4:
        if (soquete_empresa_proprietário(primeiroValor)) { resultado = Close_soquete_empresa(primeiroValor); if (!resultado) extremidadesDoSocket[primeiroValor - 32] = 0; return resultado; }
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); if (identificador_de_arquivo < 0) return -9;
        resultado = pk_close(identificador_de_arquivo); if (!resultado) lista_de_arquivos[primeiroValor - 3] = -1;
        return kernel_RC(resultado);
    case 5:
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); if (identificador_de_arquivo < 0) return -9;
        if (ponto_de_código > 2) return -22;
        return kernel_RC(pk_lseek(identificador_de_arquivo, (int64_t)SEGUNDO_VALOR, ponto_de_código));
    case 7: return milissegundosDaPlaca();
    case 8: { // brk: 별도 espaço_do_utilizador RW/NX heap_VALOR, 새로 노출되는 페이지는 0으로 inicializar
        if (!primeiroValor) return heap_encerrar;
        if (primeiroValor < usuário_foto_encerrar || primeiroValor > usuário_heap_encerrar) return -12;
        uintptr_t páginasAnteriores = (heap_encerrar + tamanho_da_página - 1) & ~(tamanho_da_página - 1);
        uintptr_t novasPáginas = (primeiroValor + tamanho_da_página - 1) & ~(tamanho_da_página - 1);
        if (novasPáginas > páginasAnteriores) {
            for (uintptr_t dados_cargo = páginasAnteriores; dados_cargo < novasPáginas; dados_cargo += tamanho_da_página) layout_da_página(dados_cargo, kernel_página, 0);
            sincronizarTabelas();
            memset((void *)páginasAnteriores, 0, novasPáginas - páginasAnteriores);
            for (uintptr_t dados_cargo = páginasAnteriores; dados_cargo < novasPáginas; dados_cargo += tamanho_da_página) layout_da_página(dados_cargo, usuário_de_leitura_gravação, 3);
        } else {
            for (uintptr_t dados_cargo = novasPáginas; dados_cargo < páginasAnteriores; dados_cargo += tamanho_da_página) {
                página_Lista[(dados_cargo - usuário_BASE) / tamanho_da_página] = 0; Permissões_Lista[(dados_cargo - usuário_BASE) / tamanho_da_página] = 0;
            }
        }
        heap_encerrar = primeiroValor; sincronizarTabelas(); return primeiroValor;
    }
    case 9:
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); return identificador_de_arquivo < 0 ? -9 : kernel_RC(pk_size(identificador_de_arquivo));
    case 10:
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); return identificador_de_arquivo < 0 ? -9 : kernel_RC(pk_ftruncate(identificador_de_arquivo, (int64_t)SEGUNDO_VALOR));
    case 11:
        resultado = copiar_caminho(primeiroValor, caminho); return resultado ? resultado : kernel_RC(pk_unlink(caminho));
    case 12:
        identificador_de_arquivo = descritorDeArquivoMapeado(primeiroValor); return identificador_de_arquivo < 0 ? -9 : kernel_RC(pk_fsync(identificador_de_arquivo));
    case 13: { // 그래픽 기초 API: espaço_do_utilizador 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t larguraPedida = Arquivo_entrada->registro_dados[3], solicitado_altura_VALOR = Arquivo_entrada->registro_dados[4];
        if (!memóriaDeVídeoDaPlaca()) return -19;
        uintptr_t extensãoDaTela = larguraDaTelaDaPlaca(), tela_duração = Quadro_tela_altura();
        if (primeiroValor > extensãoDaTela || SEGUNDO_VALOR > tela_duração || larguraPedida > extensãoDaTela - primeiroValor || solicitado_altura_VALOR > tela_duração - SEGUNDO_VALOR) return -22;
        for (uintptr_t Y_coordenada = SEGUNDO_VALOR; Y_coordenada < SEGUNDO_VALOR + solicitado_altura_VALOR; Y_coordenada++) for (uintptr_t coordenada_X = primeiroValor; coordenada_X < primeiroValor + larguraPedida; coordenada_X++) Quadro_pixel(coordenada_X, Y_coordenada, ponto_de_código);
        return 0;
    }
    case 14: return (int32_t)lerCaractereDaPlaca();
    case 15: // args(-1,0,0)=item_CONT_NÚM; args(index,buffer,capacity)=UTF-8 duração_VALOR
        if (primeiroValor == UINTPTR_MAX) return quantidadeDeArgumentosEncaminhados;
        if (primeiroValor >= quantidadeDeArgumentosEncaminhados) return -22;
        if (ponto_de_código <= comprimentoDoArgumentoEncaminhado[primeiroValor]) return -36;
        if (!usuário_alcance(SEGUNDO_VALOR, comprimentoDoArgumentoEncaminhado[primeiroValor] + 1, 1)) return -14;
        memcpy((void *)SEGUNDO_VALOR, argumentoEncaminhado[primeiroValor], comprimentoDoArgumentoEncaminhado[primeiroValor] + 1);
        return comprimentoDoArgumentoEncaminhado[primeiroValor];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(primeiroValor==0){if(!intérpreteJavaInterativo())return -95;interativo=1;return Quadro_Terminal(13);}
        if(primeiroValor==2){interativo=0;return 0;}
        if(primeiroValor==3)return Quadro_Terminal(13);
        if(primeiroValor!=1||!interativo)return -22;
        resultado=(int32_t)lerCaractereDaPlaca();
        if(resultado==-4096)return resultado;
        START_TEMPOLIMITE();return resultado<0?-11:resultado;
    case 17: { // 유한한 협력 aguarde_VALOR: comunicação 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (primeiroValor > 100) return -22;
        uint64_t encerrar_time = Relógio_VALOR() + FREQÜÊNCIA * primeiroValor / 1000;
        do { inspecionarRede(); inspecionarTransferênciaDeArquivos(); __asm__ volatile("yield"); } while (Relógio_VALOR() < encerrar_time);
        START_TEMPOLIMITE(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 pai_VALOR·빈 폴더를 검사한다.
        if (SEGUNDO_VALOR > 2) return -22;
        resultado = copiar_caminho(primeiroValor, caminho); if (resultado) return resultado;
        unsigned duração_VALOR = 0; while (caminho[duração_VALOR]) duração_VALOR++;
        resultado = inícioDoCaminhoJava(duração_VALOR); if (resultado < 0) return resultado;
        for (unsigned índiceOrdinal = 0; índiceOrdinal < duração_VALOR; índiceOrdinal++) byteDoCaminhoJava(índiceOrdinal, (unsigned char)caminho[índiceOrdinal]);
        return SEGUNDO_VALOR == 0 ? tipoDeEntradaJava() : SEGUNDO_VALOR == 1 ? criarPastaJava() : removerPastaJava();
    }
    case 20:
        if(primeiroValor==5){int caractere_VALOR=(int32_t)lerCaractereDaPlaca();if(caractere_VALOR==-4096)return caractere_VALOR;if(caractere_VALOR>=0)pressionarNaTela(proprietário_objeto,caractere_VALOR);START_TEMPOLIMITE();}
        if(primeiroValor==3&&ponto_de_código){if(!intérpreteJavaInterativo())return -95;interativo=1;Quadro_Terminal(300);}
        return invocarTela(proprietário_objeto,primeiroValor,SEGUNDO_VALOR,ponto_de_código,Arquivo_entrada->registro_dados[3],Arquivo_entrada->registro_dados[4],Arquivo_entrada->registro_dados[5]);
    case 21:
        if(ponto_de_código>127)return -22;if(!usuário_alcance(SEGUNDO_VALOR,ponto_de_código*sizeof(uint32_t),0))return -14;
        return tela_SMS(proprietário_objeto,primeiroValor,(const uint32_t *)SEGUNDO_VALOR,ponto_de_código);
    case 22: // tela Tamanho consulta_VALOR: 0=valorDaLargura, 1=altura_VALOR. 사용자에게 주소를 노출하지 않는다.
        if (primeiroValor > 1) return -22;
        if (!memóriaDeVídeoDaPlaca()) return -19;
        return primeiroValor == 0 ? larguraDaTelaDaPlaca() : Quadro_tela_altura();
    case 32:
        if (primeiroValor != AF_INET) return -97;
        if(SEGUNDO_VALOR==SOCK_STREAM&&(ponto_de_código==0||ponto_de_código==6))resultado=criarFluxoJava();
        else if(SEGUNDO_VALOR==SOCK_DGRAM&&(ponto_de_código==0||ponto_de_código==IPPROTO_UDP))resultado=criarSocketJava(primeiroValor,SEGUNDO_VALOR,ponto_de_código);
        else return -93;
        if (resultado >= 32 && resultado < 56) extremidadesDoSocket[resultado - 32] = 1;
        return resultado;
    case 33: {
        if (!soquete_empresa_proprietário(primeiroValor)) return -9;
        struct pk_sockaddr_in Endereço;
        resultado = email_entrada(SEGUNDO_VALOR, ponto_de_código, &Endereço); if (resultado) return resultado;
        return primeiroValor>=40?associarFluxoJava(primeiroValor,pk_htonl(Endereço.sin_addr.s_addr),pk_htons(Endereço.sin_port)):associarSocketJava(primeiroValor, pk_htonl(Endereço.sin_addr.s_addr), pk_htons(Endereço.sin_port));
    }
    case 34: {
        if (!soquete_empresa_proprietário(primeiroValor)) return -9;
        if(primeiroValor>=40)return -95;
        if (Arquivo_entrada->registro_dados[3]) return -95;
        if (ponto_de_código > 512) return -90;
        if (ponto_de_código && !usuário_alcance(SEGUNDO_VALOR, ponto_de_código, 0)) return -14;
        struct pk_sockaddr_in Endereço;
        resultado = email_entrada(Arquivo_entrada->registro_dados[4], Arquivo_entrada->registro_dados[5], &Endereço); if (resultado) return resultado;
        for (unsigned índiceOrdinal = 0; índiceOrdinal < ponto_de_código; índiceOrdinal++) gravarNaRedeJava(índiceOrdinal, ((const unsigned char *)SEGUNDO_VALOR)[índiceOrdinal]);
        return enviarPelaRedeJava(primeiroValor, pk_htonl(Endereço.sin_addr.s_addr), pk_htons(Endereço.sin_port), ponto_de_código);
    }
    case 35: {
        if (!soquete_empresa_proprietário(primeiroValor)) return -9;
        if(primeiroValor>=40)return -95;
        if (Arquivo_entrada->registro_dados[3]) return -95;
        if (ponto_de_código > 512) return -90;
        if (ponto_de_código && !usuário_alcance(SEGUNDO_VALOR, ponto_de_código, 1)) return -14;
        pk_socklen_t buffer_capacidade = 0;
        if (Arquivo_entrada->registro_dados[4]) { resultado = email_saída_cheque(Arquivo_entrada->registro_dados[4], Arquivo_entrada->registro_dados[5], &buffer_capacidade); if (resultado) return resultado; }
        resultado = receberNaRedeJava(primeiroValor, ponto_de_código); if (resultado < 0) return resultado;
        for (int índiceOrdinal = 0; índiceOrdinal < resultado; índiceOrdinal++) ((unsigned char *)SEGUNDO_VALOR)[índiceOrdinal] = lerDaRedeJava(índiceOrdinal);
        if (Arquivo_entrada->registro_dados[4]) email_saída(Arquivo_entrada->registro_dados[4], Arquivo_entrada->registro_dados[5], buffer_capacidade, destinoRemotoJava(primeiroValor), parDaRedeJava(primeiroValor));
        return resultado;
    }
    case 36: {
        if (!soquete_empresa_proprietário(primeiroValor)) return -9;
        pk_socklen_t buffer_capacidade;
        resultado = email_saída_cheque(SEGUNDO_VALOR, ponto_de_código, &buffer_capacidade); if (resultado) return resultado;
        email_saída(SEGUNDO_VALOR,ponto_de_código,buffer_capacidade,primeiroValor>=40?endereçoDoFluxoJava(primeiroValor):endereçoDaRedeJava(primeiroValor),primeiroValor>=40?portaDoFluxoJava(primeiroValor):portaDaRedeJava(primeiroValor)); return 0;
    }
    case 37: {
        if(primeiroValor<40||!soquete_empresa_proprietário(primeiroValor))return -9;struct pk_sockaddr_in Endereço;
        resultado=email_entrada(SEGUNDO_VALOR,ponto_de_código,&Endereço);if(resultado)return resultado;
        return ligarFluxoJava(primeiroValor,pk_htonl(Endereço.sin_addr.s_addr),pk_htons(Endereço.sin_port));
    }
    case 38: return primeiroValor>=40&&soquete_empresa_proprietário(primeiroValor)?escutarFluxoJava(primeiroValor,SEGUNDO_VALOR):-9;
    case 39:
        if(primeiroValor<40||!soquete_empresa_proprietário(primeiroValor))return -9;
        if(SEGUNDO_VALOR||ponto_de_código)return -95;resultado=aceitarFluxoJava(primeiroValor);if(resultado>=40&&resultado<56)extremidadesDoSocket[resultado-32]=1;return resultado;
    case 40: return primeiroValor>=40&&soquete_empresa_proprietário(primeiroValor)?parDoFluxoJava(primeiroValor):-9;
    default: return -38; // nãoSuportado 기능을 성공으로 가장하지 않음
    }
}
#include "CompatibilidadeLinux.inc"
static intptr_t chamada_ao_sistema(usuário_quadro *Arquivo_entrada) {
    inspecionarRede();
    return ABIDoLinux ? chamadaDeSistemaLinux(Arquivo_entrada) : nativo_Sistema_Ligar(Arquivo_entrada);
}
static void devolver_kernel(usuário_quadro *Arquivo_entrada, int resultado) {
    Pare_TEMPOLIMITE();
    Arquivo_entrada->registro_dados[0] = (uint64_t)(int64_t)resultado;
    Arquivo_entrada->comando_cargo = (uintptr_t)usuário_devolver;
    Arquivo_entrada->código_de_estado = 0x3c5; // EL1h, DAIF masked
}
int exceção_de_usuário(usuário_quadro *Arquivo_entrada, unsigned interseção) {
    if (!Ativo || (Arquivo_entrada->código_de_estado & 15) != 0) return 0;
    if (interseção) {
        uint32_t reconhecimento_VALOR = computador_registro(IRQ_CPU_interface + 0xc), identificador_VALOR = reconhecimento_VALOR & 1023;
        if (identificador_VALOR == 30) { devolver_kernel(Arquivo_entrada, usuário_TEMPOLIMITE); computador_registro(IRQ_CPU_interface + 0x10) = reconhecimento_VALOR; return 1; }
        if (identificador_VALOR < 1020) computador_registro(IRQ_CPU_interface + 0x10) = reconhecimento_VALOR;
        return 1;
    }
    uint64_t exceção_Estado; __asm__ volatile("mrs %0, esr_el1" : "=r"(exceção_Estado));
    if (Relógio_VALOR() >= data_limite_time) { devolver_kernel(Arquivo_entrada, usuário_TEMPOLIMITE); return 1; }
    unsigned exceção_área = exceção_Estado >> 26;
    if (exceção_área == 0x15 && (exceção_Estado & 0xffff) == 0) {
        if (ABIDoLinux ? Arquivo_entrada->registro_dados[8] == 93 || Arquivo_entrada->registro_dados[8] == 94 : Arquivo_entrada->registro_dados[8] == 6) devolver_kernel(Arquivo_entrada, (int)(Arquivo_entrada->registro_dados[0] & 255));
        else {
            intptr_t resultado=chamada_ao_sistema(Arquivo_entrada);
            if(resultado==-4096&&interativo){
                foiGuardado[proprietário_objeto].execução_quadro=*Arquivo_entrada;foiGuardado[proprietário_objeto].execução_quadro.comando_cargo-=4;
                guardarPontoFlutuanteDoUsuário(foiGuardado[proprietário_objeto].ponto_flutuante_Estado);devolver_kernel(Arquivo_entrada,interrupçãoDoUsuário);
            }else Arquivo_entrada->registro_dados[0]=(uint64_t)resultado;
        }
    } else devolver_kernel(Arquivo_entrada, exceção_área == 0x24 ? usuário_dados_erro : exceção_área == 0x20 ? usuário_execução_erro : usuário_inválido_instrução);
    return 1;
}

// 생성된 const ELF Grupo_VALOR: 실행은 반드시 app_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *dados; size_t Tamanho; unsigned valorEncaminhado; } app;
#include "programs.h"
static void *snapshot(unsigned cargo_ÍNDICE){return (void *)(0x04000000ul+cargo_ÍNDICE*(usuário_encerrar-usuário_BASE));}
static int fim_app(int resultado){
    tempoAcumuladoDoUsuário[proprietário_objeto]+=(uint32_t)milissegundosDaPlaca()-usuário_execução_time[proprietário_objeto];
    Pare_TEMPOLIMITE();Ativo=0;
    if(resultado==interrupçãoDoUsuário){
        processoGuardado *cadeia_dados=&foiGuardado[proprietário_objeto];cadeia_dados->em_pausa_Estado=1;cadeia_dados->interativo=interativo;cadeia_dados->ABIDoLinux=ABIDoLinux;cadeia_dados->memória_dinâmica=heap_encerrar;cadeia_dados->contagemDeArgumentos=quantidadeDeArgumentosEncaminhados;
        memcpy(cadeia_dados->Permissões_Lista,Permissões_Lista,sizeof(Permissões_Lista));memcpy(cadeia_dados->lista_de_arquivos,lista_de_arquivos,sizeof(lista_de_arquivos));memcpy(cadeia_dados->extremidadesDoSocket,extremidadesDoSocket,sizeof(extremidadesDoSocket));
        memcpy(cadeia_dados->argumento_MATRIZ,argumentoEncaminhado,sizeof(argumentoEncaminhado));memcpy(cadeia_dados->comprimentoDosArgumentos,comprimentoDoArgumentoEncaminhado,sizeof(comprimentoDoArgumentoEncaminhado));
        for(unsigned índiceOrdinal=0;índiceOrdinal<usuário_página_CONT_NÚM;índiceOrdinal++)if(Permissões_Lista[índiceOrdinal])memcpy((unsigned char *)snapshot(proprietário_objeto)+índiceOrdinal*tamanho_da_página,(void *)(usuário_BASE+índiceOrdinal*tamanho_da_página),tamanho_da_página);
    }else{
        foiGuardado[proprietário_objeto].em_pausa_Estado=0;inicializar_tela(proprietário_objeto);
        for(unsigned índiceOrdinal=0;índiceOrdinal<16;índiceOrdinal++)if(lista_de_arquivos[índiceOrdinal]>=0)pk_close(lista_de_arquivos[índiceOrdinal]);
        for(unsigned índiceOrdinal=0;índiceOrdinal<24;índiceOrdinal++)if(extremidadesDoSocket[índiceOrdinal])Close_soquete_empresa(índiceOrdinal+32);
    }
    for(unsigned índiceOrdinal=0;índiceOrdinal<usuário_página_CONT_NÚM;índiceOrdinal++){página_Lista[índiceOrdinal]=0;Permissões_Lista[índiceOrdinal]=0;}sincronizarTabelas();return resultado;
}
uintptr_t Quadro_controle_de_usuário(uintptr_t Acção){
    unsigned cargo_ÍNDICE=Acção&15;if(cargo_ÍNDICE>=4||Ativo)return (uint32_t)-22;
    processoGuardado *cadeia_dados=&foiGuardado[cargo_ÍNDICE];
    if(Acção>=32){if(cadeia_dados->em_pausa_Estado){for(unsigned índiceOrdinal=0;índiceOrdinal<16;índiceOrdinal++)if(cadeia_dados->lista_de_arquivos[índiceOrdinal]>=0)pk_close(cadeia_dados->lista_de_arquivos[índiceOrdinal]);for(unsigned índiceOrdinal=0;índiceOrdinal<24;índiceOrdinal++)if(cadeia_dados->extremidadesDoSocket[índiceOrdinal])Close_soquete_empresa(índiceOrdinal+32);}cadeia_dados->em_pausa_Estado=0;inicializar_tela(cargo_ÍNDICE);return 0;}
    if(Acção>=16)return cadeia_dados->em_pausa_Estado;
    if(!cadeia_dados->em_pausa_Estado)return (uint32_t)-22;
    proprietário_objeto=cargo_ÍNDICE;interativo=cadeia_dados->interativo;ABIDoLinux=cadeia_dados->ABIDoLinux;heap_encerrar=cadeia_dados->memória_dinâmica;quantidadeDeArgumentosEncaminhados=cadeia_dados->contagemDeArgumentos;
    memcpy(lista_de_arquivos,cadeia_dados->lista_de_arquivos,sizeof(lista_de_arquivos));memcpy(extremidadesDoSocket,cadeia_dados->extremidadesDoSocket,sizeof(extremidadesDoSocket));memcpy(argumentoEncaminhado,cadeia_dados->argumento_MATRIZ,sizeof(argumentoEncaminhado));memcpy(comprimentoDoArgumentoEncaminhado,cadeia_dados->comprimentoDosArgumentos,sizeof(comprimentoDoArgumentoEncaminhado));
    for(unsigned índiceOrdinal=0;índiceOrdinal<usuário_página_CONT_NÚM;índiceOrdinal++)página_Lista[índiceOrdinal]=(usuário_BASE+índiceOrdinal*tamanho_da_página)|kernel_página;sincronizarTabelas();
    memset((void *)usuário_BASE,0,usuário_encerrar-usuário_BASE);
    for(unsigned índiceOrdinal=0;índiceOrdinal<usuário_página_CONT_NÚM;índiceOrdinal++)if(cadeia_dados->Permissões_Lista[índiceOrdinal])memcpy((void *)(usuário_BASE+índiceOrdinal*tamanho_da_página),(unsigned char *)snapshot(cargo_ÍNDICE)+índiceOrdinal*tamanho_da_página,tamanho_da_página);
    memcpy(Permissões_Lista,cadeia_dados->Permissões_Lista,sizeof(Permissões_Lista));
    for(unsigned índiceOrdinal=0;índiceOrdinal<usuário_página_CONT_NÚM;índiceOrdinal++){unsigned dados_cargo=Permissões_Lista[índiceOrdinal];página_Lista[índiceOrdinal]=dados_cargo?(usuário_BASE+índiceOrdinal*tamanho_da_página)|(dados_cargo==3?usuário_de_leitura_gravação:dados_cargo==5?usuário_leitura_Executar:usuário_somente_leitura):0;}
    sincronizarTabelas();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");Ativo=1;cadeia_dados->em_pausa_Estado=0;START_TEMPOLIMITE();
    usuário_execução_time[proprietário_objeto]=milissegundosDaPlaca();
    return (uint32_t)fim_app(usuário_CV(&cadeia_dados->execução_quadro,cadeia_dados->ponto_flutuante_Estado));
}
static int executar_app(const unsigned char *dados, size_t Tamanho, unsigned valorEncaminhado, int modoLinux, const char *Nome) {
    if (Ativo) return -16;
    proprietário_objeto=Quadro_Terminal(11);if(proprietário_objeto<0||proprietário_objeto>3||foiGuardado[proprietário_objeto].em_pausa_Estado)return -16;interativo=0;
    int válido = validarArquivoELF(dados, Tamanho, modoLinux); if (válido) return válido;
    ABIDoLinux = modoLinux;
    unsigned nome_ÍNDICE=0;
    while (*Nome && nome_ÍNDICE<31) usuário_comando_nome[proprietário_objeto][nome_ÍNDICE++]=(unsigned char)*Nome++;
    if (quantidadeDeArgumentosEncaminhados && comprimentoDoArgumentoEncaminhado[0]) {
        if (nome_ÍNDICE) usuário_comando_nome[proprietário_objeto][nome_ÍNDICE++]=' ';
        for (unsigned cargo_ÍNDICE=0; cargo_ÍNDICE<comprimentoDoArgumentoEncaminhado[0]; cargo_ÍNDICE++) usuário_comando_nome[proprietário_objeto][nome_ÍNDICE++]=argumentoEncaminhado[0][cargo_ÍNDICE];
    }
    usuário_comando_nome[proprietário_objeto][nome_ÍNDICE]=0; número_do_usuário[proprietário_objeto]=Avançar_número_do_usuário++;
    if (Avançar_número_do_usuário>0x7fffffffu) Avançar_número_do_usuário=10;
    usuário_START_time[proprietário_objeto]=milissegundosDaPlaca(); tempoAcumuladoDoUsuário[proprietário_objeto]=0;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < usuário_página_CONT_NÚM; índiceOrdinal++) página_Lista[índiceOrdinal] = (usuário_BASE + índiceOrdinal * tamanho_da_página) | kernel_página;
    sincronizarTabelas();
    memset((void *)usuário_BASE, 0, usuário_encerrar - usuário_BASE);
    memset(Permissões_Lista, 0, sizeof(Permissões_Lista));
    cabeçalhoELF executável_Cabeçalho; memcpy(&executável_Cabeçalho, dados, sizeof(executável_Cabeçalho));
    for (unsigned índiceOrdinal = 0; índiceOrdinal < executável_Cabeçalho.app_Cabeçalho_CONT_NÚM; índiceOrdinal++) {
        programaELF dados_cargo; memcpy(&dados_cargo, dados + executável_Cabeçalho.app_Cabeçalho_DESLOC + índiceOrdinal * sizeof(dados_cargo), sizeof(dados_cargo));
        if (dados_cargo.TIPO_área != 1 || !dados_cargo.tamanhoEmMemória) continue;
        if (dados_cargo.tamanhoNoArquivo) memcpy((void *)(uintptr_t)dados_cargo.Endereço, dados + dados_cargo.DESLOC_VALOR, dados_cargo.tamanhoNoArquivo);
        for (uintptr_t em_dia_cargo = dados_cargo.Endereço & ~(tamanho_da_página - 1); em_dia_cargo < dados_cargo.Endereço + dados_cargo.tamanhoEmMemória; em_dia_cargo += tamanho_da_página) {
            Permissões_Lista[(em_dia_cargo - usuário_BASE) / tamanho_da_página] = (dados_cargo.Configuração_BITS & 2) ? 3 : ((dados_cargo.Configuração_BITS & 1) ? 5 : 1);
        }
    }
    for (uintptr_t em_dia_cargo = usuário_pilha_email; em_dia_cargo < usuário_encerrar; em_dia_cargo += tamanho_da_página) Permissões_Lista[(em_dia_cargo - usuário_BASE) / tamanho_da_página] = 3;
    uintptr_t pilhaInicial = modoLinux ? pilhaInicialDoLinux(executável_Cabeçalho.ponto_de_entrada) : usuário_encerrar;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < usuário_página_CONT_NÚM; índiceOrdinal++) {
        unsigned permissões = Permissões_Lista[índiceOrdinal];
        página_Lista[índiceOrdinal] = permissões ? (usuário_BASE + índiceOrdinal * tamanho_da_página) | (permissões == 3 ? usuário_de_leitura_gravação : permissões == 5 ? usuário_leitura_Executar : usuário_somente_leitura) : 0;
    }
    sincronizarTabelas();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned índiceOrdinal = 0; índiceOrdinal < 16; índiceOrdinal++) lista_de_arquivos[índiceOrdinal] = -1;
    memset(extremidadesDoSocket, 0, sizeof(extremidadesDoSocket));
    heap_encerrar = usuário_foto_encerrar;
    Ativo = 1; START_TEMPOLIMITE();
    usuário_execução_time[proprietário_objeto]=milissegundosDaPlaca();
    int resultado = usuário_inserir(executável_Cabeçalho.ponto_de_entrada, pilhaInicial, valorEncaminhado);
    return fim_app(resultado);
}
uintptr_t Quadro_usuário_executar(uintptr_t PROC_ÍNDICE) {
    if (PROC_ÍNDICE >= sizeof(entradasExecutáveis) / sizeof(entradasExecutáveis[0])) return (uint32_t)-22;
    const char *Nome=PROC_ÍNDICE==10?"javac":PROC_ÍNDICE==11?"java":PROC_ÍNDICE==12?"python":PROC_ÍNDICE==13?"vi":PROC_ÍNDICE==14?"jar":PROC_ÍNDICE==15?"cc":PROC_ÍNDICE==16?"jaot":"ELF";
    return (uint32_t)executar_app(entradasExecutáveis[PROC_ÍNDICE].dados, entradasExecutáveis[PROC_ÍNDICE].Tamanho, entradasExecutáveis[PROC_ÍNDICE].valorEncaminhado, 0, Nome);
}
static uintptr_t Executar_Arquivo(int modoLinux) {
    static unsigned char foto[16384];
    if (Ativo || !quantidadeDeArgumentosEncaminhados) return (uint32_t)-22;
    int identificador_de_arquivo = pk_open((const char *)argumentoEncaminhado[0], somente_leitura_VALOR, 0);
    if (identificador_de_arquivo < 0) return (uint32_t)-número_do_erro;
    int Tamanho = pk_size(identificador_de_arquivo);
    if (Tamanho < 0 || (unsigned)Tamanho > sizeof(foto)) { pk_close(identificador_de_arquivo); return (uint32_t)-27; }
    int RECEBER_CONT_NÚM = pk_read(identificador_de_arquivo, foto, Tamanho); pk_close(identificador_de_arquivo);
    if (RECEBER_CONT_NÚM != Tamanho) return (uint32_t)-5;
    return (uint32_t)executar_app(foto, Tamanho, 0, modoLinux, "");
}
uintptr_t Quadro_usuário_Arquivo(void) { return Executar_Arquivo(0); }
uintptr_t arquivoLinuxDoUsuárioNaPlaca(void) { return Executar_Arquivo(1); }
uintptr_t Quadro_usuário_validar(void) {
    for (unsigned índiceOrdinal = 0; índiceOrdinal < sizeof(executáveisInválidos) / sizeof(executáveisInválidos[0]); índiceOrdinal++)
        if (validarELFDoUsuário(executáveisInválidos[índiceOrdinal].dados, executáveisInválidos[índiceOrdinal].Tamanho) != usuário_executável_erro) return índiceOrdinal + 1;
    return 0;
}

extern __typeof__(Quadro_controle_de_usuário) board_user_control __attribute__((alias("Quadro_controle_de_usuário")));
extern __typeof__(Quadro_usuário_Arquivo) board_user_file __attribute__((alias("Quadro_usuário_Arquivo")));
extern __typeof__(Quadro_usuário_executar) board_user_run __attribute__((alias("Quadro_usuário_executar")));
extern __typeof__(Quadro_usuário_validar) board_user_validate __attribute__((alias("Quadro_usuário_validar")));
extern __typeof__(exceção_de_usuário) user_exception __attribute__((alias("exceção_de_usuário")));
extern __typeof__(arquivoLinuxDoUsuárioNaPlaca) board_user_linux_file __attribute__((alias("arquivoLinuxDoUsuárioNaPlaca")));
extern __typeof__(byteDosArgumentosDaPlaca) board_args_byte __attribute__((alias("byteDosArgumentosDaPlaca")));
extern __typeof__(inícioDosArgumentosDaPlaca) board_args_begin __attribute__((alias("inícioDosArgumentosDaPlaca")));
extern __typeof__(validarELFDoUsuário) user_validate_elf __attribute__((alias("validarELFDoUsuário")));
extern __typeof__(inicializarSistemaDoUsuário) user_system_init __attribute__((alias("inicializarSistemaDoUsuário")));
