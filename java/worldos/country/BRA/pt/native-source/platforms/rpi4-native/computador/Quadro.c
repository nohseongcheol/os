#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include "tela_informações.h"
#include <stdint.h>
#include <stddef.h>
#include "espaço_do_utilizador.h"
#include "../rede_pilha/rede_pilha.h"
typedef uintptr_t computador_Word;
#define computador_registro(primeiroValor) (*(volatile uint32_t *)(uintptr_t)(primeiroValor))
#define dispositivoSérie 0xfe201000u
#define entradaSaídaDeUsoGeral 0xfe200000u
#define caixa_de_correio_email 0xfe00b880u
static inline void barreiraDeMemória(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t Relógio_CONT_NÚM(void) { uint64_t dadosTemporários; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(dadosTemporários)); return dadosTemporários; }
static uint64_t FREQÜÊNCIA;
static volatile uint32_t caixa_de_correio_dados[64] __attribute__((aligned(16)));
static unsigned telaPronta;
static uint32_t memóriaARMEmKiB;

void *preencherBytesNaMemória(void *destino, int valorDePreenchimento, size_t quantidadeDeBytes) {
    for (size_t índiceDoByte = 0; índiceDoByte < quantidadeDeBytes; ++índiceDoByte) {
        ((unsigned char *)destino)[índiceDoByte] = (unsigned char)valorDePreenchimento;
    }
    return destino;
}
void *copiarBytesNaMemória(void *destino, const void *origem, size_t quantidadeDeBytes) {
    for (size_t índiceDoByte = 0; índiceDoByte < quantidadeDeBytes; ++índiceDoByte) {
        ((unsigned char *)destino)[índiceDoByte] = ((const unsigned char *)origem)[índiceDoByte];
    }
    return destino;
}

static int caixa_de_correio(void) {
    uint32_t solicitação = (uint32_t)(uintptr_t)caixa_de_correio_dados | 8;
    uint64_t iniciar = Relógio_CONT_NÚM();
    barreiraDeMemória();
    while (computador_registro(caixa_de_correio_email + 0x38) & 0x80000000u)
        if (Relógio_CONT_NÚM() - iniciar > FREQÜÊNCIA) return 0;
    computador_registro(caixa_de_correio_email + 0x20) = solicitação;
    for (;;) {
        if (!(computador_registro(caixa_de_correio_email + 0x18) & 0x40000000u)) {
            uint32_t resposta = computador_registro(caixa_de_correio_email);
            if (resposta == solicitação) { barreiraDeMemória(); return caixa_de_correio_dados[1] == 0x80000000u; }
        }
        if (Relógio_CONT_NÚM() - iniciar > FREQÜÊNCIA) return 0;
    }
}

extern int32_t saídaDoIntérpreteJava(int32_t, int32_t), entradaDoIntérpreteJava(void);
extern void Terminal_byte(unsigned);
extern int Terminal_Pendente(void);
extern void Terminal_ponteiro(unsigned,int,int),atalhoDoTerminal(unsigned);
extern void Terminal_entrada_MODO(unsigned);
#include "../remoto_VALOR/remoto_VALOR.h"
static int Fluxos;
static unsigned leituraAnteriorDaUART;
computador_Word Quadro_Fluxos(computador_Word estáEmUso) { Fluxos=estáEmUso!=0; return 0; }
computador_Word Quadro_Canal(computador_Word Canal, computador_Word ponto_de_código) {
    if(Fluxos && saídaDoIntérpreteJava((int32_t)Canal,(int32_t)(ponto_de_código&255))) return 0;
    Terminal_byte(ponto_de_código&255);
    remoto_saída(ponto_de_código&255);
    if ((ponto_de_código&255)==10 && leituraAnteriorDaUART!=13) {
        while (computador_registro(dispositivoSérie + 0x18) & 0x20) __asm__ volatile("yield");
        computador_registro(dispositivoSérie)=13;
    }
    leituraAnteriorDaUART=ponto_de_código&255;
    while (computador_registro(dispositivoSérie + 0x18) & 0x20) __asm__ volatile("yield");
    computador_registro(dispositivoSérie) = (uint32_t)ponto_de_código & 255;
    return 0;
}
computador_Word escreverCaractereNaPlaca(computador_Word ponto_de_código) { return Quadro_Canal(1,ponto_de_código); }
computador_Word lerCaractereBrutoDaPlaca(void) {
    int remoto_caractere=remoto_entrada();if(remoto_caractere>=0)return remoto_caractere;
    if (computador_registro(dispositivoSérie + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t VALOR = computador_registro(dispositivoSérie);
    if (VALOR & 0xf00) { computador_registro(dispositivoSérie + 4) = 0; return (uint32_t)-1; }
    return VALOR & 255;
}
computador_Word lerCaractereDaPlaca(void) {
    inspecionarRede();
    static unsigned dentroDoPacote,capacidadeUsada; static unsigned char pacote_dados[6];
    if(Terminal_Pendente())return (uint32_t)-4096;
    if(Fluxos){int32_t ponto_de_código=entradaDoIntérpreteJava();if(ponto_de_código!=-3)return (uint32_t)ponto_de_código;}
    for(;;){
        int ponto_de_código=(int32_t)lerCaractereBrutoDaPlaca();if(ponto_de_código<0)return (uint32_t)ponto_de_código;
        if(!dentroDoPacote){if(ponto_de_código!=30)return ponto_de_código;dentroDoPacote=1;capacidadeUsada=0;continue;}
        pacote_dados[capacidadeUsada++]=ponto_de_código;if(capacidadeUsada<6)continue;dentroDoPacote=0;
        if(pacote_dados[0]==1)Terminal_ponteiro(pacote_dados[1],pacote_dados[2]+pacote_dados[3]*256,pacote_dados[4]+pacote_dados[5]*256);
        if(pacote_dados[0]==2)atalhoDoTerminal(pacote_dados[1]);
        if(pacote_dados[0]==3)Terminal_entrada_MODO(pacote_dados[1]);
        if(Terminal_Pendente())return (uint32_t)-4096;
    }
}
computador_Word milissegundosDaPlaca(void) { return (uint32_t)(Relógio_CONT_NÚM() / (FREQÜÊNCIA / 1000)); }
computador_Word nívelDeExceçãoDaPlaca(void) { uint64_t dadosTemporários; __asm__ volatile("mrs %0, CurrentEL" : "=r"(dadosTemporários)); return dadosTemporários >> 2; }
static void escreverTextoNaUART(const char *cadeia_dados) { while (*cadeia_dados) escreverCaractereNaPlaca((unsigned char)*cadeia_dados++); }
static void escreverHexadecimalNaUART(computador_Word item_CONT_NÚM) { const char *dígitosHexadecimais = "0123456789abcdef"; for (int cadeia_dados = 60; cadeia_dados >= 0; cadeia_dados -= 4) escreverCaractereNaPlaca(dígitosHexadecimais[(item_CONT_NÚM >> cadeia_dados) & 15]); }
computador_Word Quadro_Pare(computador_Word Estado_VALOR) {
    escreverTextoNaUART("\r\nHALTED "); escreverHexadecimalNaUART(Estado_VALOR); escreverTextoNaUART("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void falhaFatalDoNúcleo(const char *causaDoErro) __attribute__((noreturn));
void falhaFatalDoNúcleo(const char *causaDoErro) { escreverTextoNaUART("\r\nPANIC: "); escreverTextoNaUART(causaDoErro); Quadro_Pare(1); __builtin_unreachable(); }
void Quadro_exceção(computador_Word exceção_Estado, computador_Word comando_cargo, computador_Word inválido_email) {
    escreverTextoNaUART("\r\nEXCEPTION ESR="); escreverHexadecimalNaUART(exceção_Estado);
    escreverTextoNaUART(" PC="); escreverHexadecimalNaUART(comando_cargo); escreverTextoNaUART(" FAR="); escreverHexadecimalNaUART(inválido_email);
    Quadro_Pare(2);
}
int hardwareFísicoDaPlaca(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    caixa_de_correio_dados[0]=32;caixa_de_correio_dados[1]=0;caixa_de_correio_dados[2]=0x10004;caixa_de_correio_dados[3]=8;caixa_de_correio_dados[4]=0;
    caixa_de_correio_dados[5]=caixa_de_correio_dados[6]=caixa_de_correio_dados[7]=0;
    return caixa_de_correio()&&caixa_de_correio_dados[4]==0x80000008u&&(caixa_de_correio_dados[5]||caixa_de_correio_dados[6]);
}
int Quadro_endereço_real(unsigned char *Endereço) {
    caixa_de_correio_dados[0]=32;caixa_de_correio_dados[1]=0;caixa_de_correio_dados[2]=0x10003;caixa_de_correio_dados[3]=8;caixa_de_correio_dados[4]=0;
    caixa_de_correio_dados[5]=caixa_de_correio_dados[6]=caixa_de_correio_dados[7]=0;
    if(!caixa_de_correio()||(caixa_de_correio_dados[4]&0x80000000u)==0||(caixa_de_correio_dados[4]&0xffff)!=6)return 0;
    const unsigned char *dados=(const unsigned char*)&caixa_de_correio_dados[5];unsigned SUM_VALOR=0;
    for(unsigned índiceOrdinal=0;índiceOrdinal<6;índiceOrdinal++){Endereço[índiceOrdinal]=dados[índiceOrdinal];SUM_VALOR|=dados[índiceOrdinal];}return SUM_VALOR&&!(Endereço[0]&1);
}
void inicializarPlaca(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(FREQÜÊNCIA));
    computador_registro(dispositivoSérie + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    computador_registro(entradaSaídaDeUsoGeral + 4) = (computador_registro(entradaSaídaDeUsoGeral + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    computador_registro(entradaSaídaDeUsoGeral + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. falha_VALOR 시 config.txt의 48MHz를 사용한다.
    caixa_de_correio_dados[0] = 36; caixa_de_correio_dados[1] = 0; caixa_de_correio_dados[2] = 0x38002; caixa_de_correio_dados[3] = 12;
    caixa_de_correio_dados[4] = 0; caixa_de_correio_dados[5] = 2; caixa_de_correio_dados[6] = 48000000; caixa_de_correio_dados[7] = 0; caixa_de_correio_dados[8] = 0;
    int Relógio_íntegro = caixa_de_correio();
    uint32_t valorDaVelocidade = Relógio_íntegro && caixa_de_correio_dados[6] >= 1843200 ? caixa_de_correio_dados[6] : 48000000;
    caixa_de_correio_dados[0]=32; caixa_de_correio_dados[1]=0; caixa_de_correio_dados[2]=0x10005; caixa_de_correio_dados[3]=8; caixa_de_correio_dados[4]=0;
    caixa_de_correio_dados[5]=caixa_de_correio_dados[6]=caixa_de_correio_dados[7]=0;
    if (caixa_de_correio() && caixa_de_correio_dados[4]==0x80000008u) memóriaARMEmKiB=caixa_de_correio_dados[6]/1024;
    uint32_t divisorDe64Bits = (uint32_t)(((uint64_t)valorDaVelocidade * 4 + 57600) / 115200);
    computador_registro(dispositivoSérie + 0x44) = 0x7ff;
    computador_registro(dispositivoSérie + 0x24) = divisorDe64Bits / 64;
    computador_registro(dispositivoSérie + 0x28) = divisorDe64Bits % 64;
    computador_registro(dispositivoSérie + 0x2c) = (3u << 5) | (1u << 4);
    computador_registro(dispositivoSérie + 0x38) = 0;
    computador_registro(dispositivoSérie + 0x30) = 0x301;
    barreiraDeMemória();
    escreverTextoNaUART("JKOROS AARCH64 BARE METAL\r\n");
    inicializarSistemaDoUsuário();
    Preparar_rede();
}
computador_Word Quadro_FTP(computador_Word Acção) { return (uint32_t)transferência_de_arquivo_visual((int)Acção); }
computador_Word Quadro_rede_Status(computador_Word entrada_VALOR_962f286b, computador_Word ÍNDICE) { return leitura_rede_Status(entrada_VALOR_962f286b, ÍNDICE); }
computador_Word Quadro_rede_Configurações(computador_Word Acção, computador_Word Endereço, computador_Word máscara_VALOR, computador_Word gateway_VALOR) { return (uint32_t)configurar_rede(Acção, Endereço, máscara_VALOR, gateway_VALOR); }
computador_Word Quadro_enviar_réplica(computador_Word Endereço, computador_Word ordem_VALOR) { return (uint32_t)START_réplica_teste(Endereço, ordem_VALOR); }
computador_Word Quadro_leitura_réplica(computador_Word entrada_VALOR_962f286b) { return (uint32_t)leitura_réplica_teste(entrada_VALOR_962f286b); }
computador_Word desligarPlaca(void) {
    transferência_de_arquivo_visual(0);
    for (unsigned ÍNDICE=0; ÍNDICE<32; ÍNDICE++) Close_rede(ÍNDICE);
    for (unsigned ÍNDICE=0; ÍNDICE<4; ÍNDICE++) Quadro_controle_de_usuário(32+ÍNDICE);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    escreverTextoNaUART("\r\nPOWER OFF\r\n");
    while (computador_registro(dispositivoSérie+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    computador_registro(0xfe100020ul)=0x5a000000u | (computador_registro(0xfe100020ul)&~0xfffu) | 0x555;
    computador_registro(0xfe100024ul)=0x5a000000u | 10;
    computador_registro(0xfe10001cul)=0x5a000000u | (computador_registro(0xfe10001cul)&~0x30u) | 0x20;
    barreiraDeMemória();
    for (;;) __asm__ volatile("wfe");
}

computador_Word memóriaDeVídeoDaPlaca(void) {
    if (telaPronta) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 em_dia_item 크기를 읽는다. */
    const uint32_t consulta_VALOR[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t larguraSolicitada = 640, solicitado_altura = 480;
    for (size_t índiceOrdinal = 0; índiceOrdinal < sizeof(consulta_VALOR)/4; índiceOrdinal++) caixa_de_correio_dados[índiceOrdinal] = consulta_VALOR[índiceOrdinal];
    if (caixa_de_correio() && caixa_de_correio_dados[4] == 0x80000008u &&
        caixa_de_correio_dados[5] >= 640 && caixa_de_correio_dados[5] <= 1920 &&
        caixa_de_correio_dados[6] >= 480 && caixa_de_correio_dados[6] <= 1080) {
        larguraSolicitada = caixa_de_correio_dados[5]; solicitado_altura = caixa_de_correio_dados[6];
    }
    const uint32_t solicitação[] = {
        35 * 4, 0,
        0x48003, 8, 0, larguraSolicitada, solicitado_altura,
        0x48004, 8, 0, larguraSolicitada, solicitado_altura,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t índiceOrdinal = 0; índiceOrdinal < sizeof(solicitação)/4; índiceOrdinal++) caixa_de_correio_dados[índiceOrdinal] = solicitação[índiceOrdinal];
    // valorDoTopo 메시지의 real_dados 길이를 uso_VALOR: 태그 Acrescentar_entrada 시 duração_VALOR 불일치를 방지한다.
    caixa_de_correio_dados[0] = sizeof(solicitação);
    if (!caixa_de_correio()) return 0;
    const unsigned respostasRecebidas[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned réplica_duração[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned índiceOrdinal = 0; índiceOrdinal < sizeof(respostasRecebidas)/sizeof(respostasRecebidas[0]); índiceOrdinal++)
        if (caixa_de_correio_dados[respostasRecebidas[índiceOrdinal]] != (0x80000000u | réplica_duração[índiceOrdinal])) return 0;
    uint32_t Tela_de_fundo_VALOR = caixa_de_correio_dados[28] & 0x3fffffffu;
    uint32_t Tamanho = caixa_de_correio_dados[29];
    uint32_t larguraRecebida = caixa_de_correio_dados[5], RECEBER_altura = caixa_de_correio_dados[6], RECEBER_entrelinhamento = caixa_de_correio_dados[33];
    if (caixa_de_correio_dados[15] != 32 || caixa_de_correio_dados[19] != 1 ||
        larguraRecebida < 640 || larguraRecebida > 1920 || RECEBER_altura < 480 || RECEBER_altura > 1080 ||
        caixa_de_correio_dados[10] < larguraRecebida || caixa_de_correio_dados[11] < RECEBER_altura || caixa_de_correio_dados[23] || caixa_de_correio_dados[24] ||
        !Tela_de_fundo_VALOR || Tela_de_fundo_VALOR < 0x1000000 || (Tela_de_fundo_VALOR & 3) || RECEBER_entrelinhamento < larguraRecebida * 4 || (RECEBER_entrelinhamento & 3) ||
        (uint64_t)RECEBER_entrelinhamento * RECEBER_altura > Tamanho || (uint64_t)Tela_de_fundo_VALOR + Tamanho > 0x40000000u)
        return 0;
    Quadro_Preparar_desenho((volatile uint32_t *)(uintptr_t)Tela_de_fundo_VALOR, larguraRecebida, RECEBER_altura, RECEBER_entrelinhamento);
    telaPronta = 1;
    return 1;
}

// 단일 코어의 협력식 thread_VALOR. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t foiGuardado[13]; } contexto;
static contexto contextosDeExecução[3];
static unsigned char pilhasDeExecução[2][65536] __attribute__((aligned(16)));
static int TI_Corrida[3] = {1, 0, 0};
static int em_dia_Tarefa;
extern void alternância_de_contexto(contexto *, contexto *);
extern void tarefaJava(int32_t);
computador_Word Quadro_LUCRO(void) {
    inspecionarRede();
    int Anterior_item = em_dia_Tarefa, Avançar_item = (Anterior_item + 1) % 3;
    while (Avançar_item != Anterior_item && !TI_Corrida[Avançar_item]) Avançar_item = (Avançar_item + 1) % 3;
    if (Avançar_item != Anterior_item) {
        for (unsigned índiceOrdinal = 0; índiceOrdinal < 2; índiceOrdinal++)
            if (TI_Corrida[índiceOrdinal + 1] && *(uint64_t *)pilhasDeExecução[índiceOrdinal] != 0x6b6f726f7373746bull)
                falhaFatalDoNúcleo("task stack guard");
        em_dia_Tarefa = Avançar_item;
        alternância_de_contexto(&contextosDeExecução[Anterior_item], &contextosDeExecução[Avançar_item]);
    }
    return 0;
}
static void Tarefa_inicialização(void) {
    tarefaJava(em_dia_Tarefa);
    TI_Corrida[em_dia_Tarefa] = 0;
    Quadro_LUCRO();
    falhaFatalDoNúcleo("finished task resumed");
}
computador_Word Quadro_Tarefa_Criar(computador_Word identificador_VALOR) {
    if (identificador_VALOR < 1 || identificador_VALOR > 2 || TI_Corrida[identificador_VALOR]) return (uint32_t)-1;
    preencherBytesNaMemória(&contextosDeExecução[identificador_VALOR], 0, sizeof(contexto));
    *(uint64_t *)pilhasDeExecução[identificador_VALOR - 1] = 0x6b6f726f7373746bull;
    contextosDeExecução[identificador_VALOR].foiGuardado[11] = (uintptr_t)Tarefa_inicialização;
    contextosDeExecução[identificador_VALOR].foiGuardado[12] = (uintptr_t)(pilhasDeExecução[identificador_VALOR - 1] + sizeof(pilhasDeExecução[0]));
    TI_Corrida[identificador_VALOR] = 1;
    return 0;
}
computador_Word Quadro_Tarefa_Estado(computador_Word identificador_VALOR) { return identificador_VALOR < 3 ? TI_Corrida[identificador_VALOR] : (uint32_t)-1; }
extern computador_Word AOT_Memória_PROC(computador_Word);
extern uint32_t leitura_usuário_Estado(unsigned, unsigned);
extern unsigned char TopoDaPilha[];
computador_Word Quadro_consulta_Sistema(computador_Word entrada_VALOR_962f286b, computador_Word ÍNDICE) {
    if (entrada_VALOR_962f286b==0) return memóriaARMEmKiB;
    if (entrada_VALOR_962f286b==1) return ((uintptr_t)TopoDaPilha-0x80000+1023)/1024;
    if (entrada_VALOR_962f286b==2 || entrada_VALOR_962f286b==3) return AOT_Memória_PROC(entrada_VALOR_962f286b==3);
    if (entrada_VALOR_962f286b==4) return telaPronta ? (larguraDaTelaDaPlaca()*Quadro_tela_altura()*4+1023)/1024 : 0;
    if (entrada_VALOR_962f286b==5) return 80*1024; /* Executar_comando email_região 16 MiB + 네 세션 preservarValor email_região. */
    if (entrada_VALOR_962f286b>=20) return leitura_usuário_Estado(entrada_VALOR_962f286b-20, ÍNDICE);
    return 0;
}
int *pk_errno_location(void) { static int listaDeErros[3]; return &listaDeErros[em_dia_Tarefa]; }

extern __typeof__(Quadro_Canal) board_channel __attribute__((alias("Quadro_Canal")));
extern __typeof__(Quadro_FTP) board_ftp __attribute__((alias("Quadro_FTP")));
extern __typeof__(Quadro_Fluxos) board_streams __attribute__((alias("Quadro_Fluxos")));
extern __typeof__(Quadro_LUCRO) board_yield __attribute__((alias("Quadro_LUCRO")));
extern __typeof__(Quadro_Pare) board_stop __attribute__((alias("Quadro_Pare")));
extern __typeof__(Quadro_Tarefa_Criar) board_task_create __attribute__((alias("Quadro_Tarefa_Criar")));
extern __typeof__(Quadro_Tarefa_Estado) board_task_state __attribute__((alias("Quadro_Tarefa_Estado")));
extern __typeof__(Quadro_exceção) board_exception __attribute__((alias("Quadro_exceção")));
extern __typeof__(escreverCaractereNaPlaca) board_putc __attribute__((alias("escreverCaractereNaPlaca")));
extern __typeof__(lerCaractereDaPlaca) board_getc __attribute__((alias("lerCaractereDaPlaca")));
extern __typeof__(milissegundosDaPlaca) board_millis __attribute__((alias("milissegundosDaPlaca")));
extern __typeof__(nívelDeExceçãoDaPlaca) board_el __attribute__((alias("nívelDeExceçãoDaPlaca")));
extern __typeof__(lerCaractereBrutoDaPlaca) board_raw_getc __attribute__((alias("lerCaractereBrutoDaPlaca")));
extern __typeof__(inicializarPlaca) board_init __attribute__((alias("inicializarPlaca")));
extern __typeof__(memóriaDeVídeoDaPlaca) board_framebuffer __attribute__((alias("memóriaDeVídeoDaPlaca")));
extern __typeof__(falhaFatalDoNúcleo) kernel_panic __attribute__((alias("falhaFatalDoNúcleo")));
extern __typeof__(preencherBytesNaMemória) memset __attribute__((alias("preencherBytesNaMemória")));
extern __typeof__(copiarBytesNaMemória) memcpy __attribute__((alias("copiarBytesNaMemória")));
