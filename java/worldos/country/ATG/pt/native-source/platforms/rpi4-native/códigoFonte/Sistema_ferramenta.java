// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** real_dados kernel_VALOR 상태를 읽는 IPv4·ICMP·Tarefas·Memória_VALOR·RAM repositório_raiz 관리 comando. */
public final class Sistema_ferramenta {
    static int email_VALOR;
    static boolean textoDeIgualdade(int ÍNDICE, String Word_SMS) { return InterpretadorComandos.textoDeIgualdade(ÍNDICE, Word_SMS); }
    static int item_CONT_NÚM() { return InterpretadorComandos.token_CONT_NÚM; }
    static void falha_VALOR(String LEIAME_eb81d7d9) { InterpretadorComandos.resultado=2; EntradaSaídaDoTerminal.Escrita(LEIAME_eb81d7d9); EntradaSaídaDoTerminal.Caracteres(10); }
    static void erro(int VALOR) { InterpretadorComandos.erro(VALOR); }
    static void número_entrada(String Nome, int VALOR) { EntradaSaídaDoTerminal.Escrita(Nome); EntradaSaídaDoTerminal.número(VALOR); EntradaSaídaDoTerminal.Caracteres(10); }
    static int dígito_VALOR(int ÍNDICE, int limiteDeCapacidade) {
        if (ÍNDICE>=item_CONT_NÚM() || InterpretadorComandos.duração_VALOR[ÍNDICE]==0) return -1;
        int VALOR=0;
        for (int índiceOrdinal=0; índiceOrdinal<InterpretadorComandos.duração_VALOR[ÍNDICE]; índiceOrdinal++) {
            int caractere_VALOR=InterpretadorComandos.token_VALOR[InterpretadorComandos.pontoInicial[ÍNDICE]+índiceOrdinal]-'0';
            if (caractere_VALOR<0 || caractere_VALOR>9 || VALOR>(limiteDeCapacidade-caractere_VALOR)/10) return -1;
            VALOR=VALOR*10+caractere_VALOR;
        }
        return VALOR<=limiteDeCapacidade?VALOR:-1;
    }
    static boolean leitura_email(int ÍNDICE) {
        if (ÍNDICE>=item_CONT_NÚM()) return false;
        int VALOR=0, parte_VALOR=0, dígito_CONT_NÚM=0, ponto_CONT_NÚM=0;
        for (int índiceOrdinal=0; índiceOrdinal<InterpretadorComandos.duração_VALOR[ÍNDICE]; índiceOrdinal++) {
            int caractere_VALOR=InterpretadorComandos.token_VALOR[InterpretadorComandos.pontoInicial[ÍNDICE]+índiceOrdinal];
            if (caractere_VALOR=='.') { if (dígito_CONT_NÚM==0 || ++ponto_CONT_NÚM>3) return false; VALOR=(VALOR<<8)|parte_VALOR; parte_VALOR=dígito_CONT_NÚM=0; }
            else { if (caractere_VALOR<'0' || caractere_VALOR>'9' || ++dígito_CONT_NÚM>3) return false; parte_VALOR=parte_VALOR*10+caractere_VALOR-'0'; if(parte_VALOR>255)return false; }
        }
        if (ponto_CONT_NÚM!=3 || dígito_CONT_NÚM==0) return false;
        email_VALOR=(VALOR<<8)|parte_VALOR; return true;
    }
    static void gravar_email(int VALOR) {
        EntradaSaídaDoTerminal.número((VALOR>>>24)&255); EntradaSaídaDoTerminal.Caracteres('.'); EntradaSaídaDoTerminal.número((VALOR>>>16)&255); EntradaSaídaDoTerminal.Caracteres('.');
        EntradaSaídaDoTerminal.número((VALOR>>>8)&255); EntradaSaídaDoTerminal.Caracteres('.'); EntradaSaídaDoTerminal.número(VALOR&255);
    }
    static void mostrar_rede_Status() {
        EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(20,0)!=0?"en0: ":"sl0: "); EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(3,0)!=0?"UP":"DOWN");
        EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); gravar_email(Quadro.rede_Status(0,0));
        EntradaSaídaDoTerminal.Escrita(" netmask "); gravar_email(Quadro.rede_Status(1,0)); EntradaSaídaDoTerminal.Escrita(" gateway "); gravar_email(Quadro.rede_Status(2,0)); EntradaSaídaDoTerminal.Caracteres(10);
        EntradaSaídaDoTerminal.Escrita("  RX packets "); EntradaSaídaDoTerminal.número(Quadro.rede_Status(4,0)); EntradaSaídaDoTerminal.Escrita(" bytes "); EntradaSaídaDoTerminal.número(Quadro.rede_Status(6,0));
        EntradaSaídaDoTerminal.Escrita(" TX packets "); EntradaSaídaDoTerminal.número(Quadro.rede_Status(5,0)); EntradaSaídaDoTerminal.Escrita(" bytes "); EntradaSaídaDoTerminal.número(Quadro.rede_Status(7,0)); EntradaSaídaDoTerminal.Caracteres(10);
        número_entrada("  dropped ",Quadro.rede_Status(8,0));
    }
    static void set_email(int iniciar) {
        if (item_CONT_NÚM()!=iniciar+3 || !leitura_email(iniciar)) { falha_VALOR("사용법: ipconfig set Endereço 주소가림 gateway_VALOR"); return; }
        int Endereço=email_VALOR;
        if(!leitura_email(iniciar+1)){falha_VALOR("Invalid IPv4 netmask");return;} int máscara_VALOR=email_VALOR;
        if(!leitura_email(iniciar+2)){falha_VALOR("Invalid IPv4 gateway");return;}
        int resultado=Quadro.rede_Configurações(0,Endereço,máscara_VALOR,email_VALOR);
        if(resultado<0) { erro(resultado); if(resultado==-16)EntradaSaídaDoTerminal.Escrita("Close sockets and stop ftpd before changing address.\n"); }
        else { EntradaSaídaDoTerminal.Escrita("IPv4 configuration applied (until reboot)\n"); mostrar_rede_Status(); }
    }
    static void rede_comando(boolean endereço_IP) {
        if (item_CONT_NÚM()==1 || item_CONT_NÚM()==2 && (textoDeIgualdade(1,"show") || textoDeIgualdade(1,"addr") || textoDeIgualdade(1,"address") || textoDeIgualdade(1,"sl0") || textoDeIgualdade(1,"en0")) || item_CONT_NÚM()==3 && (textoDeIgualdade(1,"addr") || textoDeIgualdade(1,"address")) && textoDeIgualdade(2,"show")) { mostrar_rede_Status();return; }
        if (endereço_IP && textoDeIgualdade(1,"route") && (item_CONT_NÚM()==2 || item_CONT_NÚM()==3&&textoDeIgualdade(2,"show"))) { mostrar_caminho();return; }
        if (textoDeIgualdade(1,"set")) { set_email(2);return; }
        if (item_CONT_NÚM()==2 && (textoDeIgualdade(1,"up") || textoDeIgualdade(1,"down"))) { Quadro.rede_Configurações(textoDeIgualdade(1,"up")?1:2,0,0,0);mostrar_rede_Status();return; }
        if (endereço_IP && item_CONT_NÚM()==6 && textoDeIgualdade(1,"link") && textoDeIgualdade(2,"set") && textoDeIgualdade(3,"dev") && (textoDeIgualdade(4,"sl0")||textoDeIgualdade(4,"en0")) && (textoDeIgualdade(5,"up") || textoDeIgualdade(5,"down"))) { Quadro.rede_Configurações(textoDeIgualdade(5,"up")?1:2,0,0,0);mostrar_rede_Status();return; }
        falha_VALOR("사용법: ip [addr show|route show|set Endereço 주소가림 gateway_VALOR|link set dev sl0 up|down]");
    }
    static void mostrar_caminho() {
        EntradaSaídaDoTerminal.Escrita("Destination Netmask Gateway Interface\n");
        gravar_email(Quadro.rede_Status(0,0)&Quadro.rede_Status(1,0));EntradaSaídaDoTerminal.Caracteres(' ');gravar_email(Quadro.rede_Status(1,0));EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (Quadro.rede_Status(2,0)!=0) {EntradaSaídaDoTerminal.Escrita("0.0.0.0 0.0.0.0 ");gravar_email(Quadro.rede_Status(2,0));EntradaSaídaDoTerminal.Escrita(Quadro.rede_Status(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void mostrar_rede() {
        EntradaSaídaDoTerminal.Escrita("Proto Local Remote State Queued\n");
        for(int ÍNDICE=0;ÍNDICE<32;ÍNDICE++) {
            int TIPO_área=Quadro.rede_Status(10,ÍNDICE);if(TIPO_área==0)continue;
            EntradaSaídaDoTerminal.Escrita(TIPO_área==1?"TCP ":"UDP ");gravar_email(Quadro.rede_Status(16,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(':');EntradaSaídaDoTerminal.número(Quadro.rede_Status(11,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');
            gravar_email(Quadro.rede_Status(12,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(':');EntradaSaídaDoTerminal.número(Quadro.rede_Status(13,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');
            int Estado_VALOR=Quadro.rede_Status(14,ÍNDICE);EntradaSaídaDoTerminal.Escrita(TIPO_área==2?"DATAGRAM":Estado_VALOR==1?"LISTEN":Estado_VALOR==2?"ESTABLISHED":Estado_VALOR==3?"CLOSE_WAIT":Estado_VALOR==4?"ERROR":"UNCONNECTED");
            EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(Quadro.rede_Status(15,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(10);
        }
        EntradaSaídaDoTerminal.Escrita("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean estado_de_espera(int milissegundos) {
        int iniciar=Quadro.milissegundos();
        while(Quadro.milissegundos()-iniciar<milissegundos) {
            if(EntradaSaídaDaShell.TI_interativo()!=0){int caractere_VALOR=Quadro.lerDaPortaSérie();if(caractere_VALOR==3 || caractere_VALOR=='q' || caractere_VALOR=='Q' || caractere_VALOR==27 || caractere_VALOR==-4096)return false;}
            Quadro.LUCRO_CPU();
        }
        return true;
    }
    static void teste_réplica() {
        int repetição_CONT_NÚM=4, valorLimite=1000, meta=-1;
        for(int cargo_ÍNDICE=1;cargo_ÍNDICE<item_CONT_NÚM();cargo_ÍNDICE++) {
            if(textoDeIgualdade(cargo_ÍNDICE,"-c")){repetição_CONT_NÚM=dígito_VALOR(++cargo_ÍNDICE,100);if(repetição_CONT_NÚM<1){falha_VALOR("ping: -c 1..100");return;}}
            else if(textoDeIgualdade(cargo_ÍNDICE,"-W")){valorLimite=dígito_VALOR(++cargo_ÍNDICE,10);if(valorLimite<1){falha_VALOR("ping: -W 1..10 seconds");return;}valorLimite*=1000;}
            else if(meta<0)meta=cargo_ÍNDICE;else{falha_VALOR("사용법: ping [-c repetição_CONT_NÚM] [-W segundosDoRelógio] IPv4");return;}
        }
        if(meta<0 || !leitura_email(meta)){falha_VALOR("ping: an IPv4 address is required (DNS is not configured)");return;}
        int Endereço=email_VALOR, quantidadeEnviada=0, RECEBER_CONT_NÚM=0, valorAcumulado=0, limiteInferior=100000, limiteSuperior=0;
        EntradaSaídaDoTerminal.Escrita("PING ");gravar_email(Endereço);EntradaSaídaDoTerminal.Escrita(" 32 ICMP bytes\n");
        boolean continuarProcessamento=true;
        for(int ordem_VALOR=1;ordem_VALOR<=repetição_CONT_NÚM && continuarProcessamento;ordem_VALOR++) {
            int valorProcessado=Quadro.enviar_réplica(Endereço,ordem_VALOR);
            if(valorProcessado<0){erro(valorProcessado);break;}quantidadeEnviada++;
            int iniciar=Quadro.milissegundos();
            while(Quadro.leitura_réplica(0)==-11 && Quadro.milissegundos()-iniciar<valorLimite)if(!estado_de_espera(1)){continuarProcessamento=false;break;}
            if(!continuarProcessamento)break;
            if(Quadro.leitura_réplica(0)==0){
                int valor_temporal=Quadro.leitura_réplica(1);RECEBER_CONT_NÚM++;valorAcumulado+=valor_temporal;if(valor_temporal<limiteInferior)limiteInferior=valor_temporal;if(valor_temporal>limiteSuperior)limiteSuperior=valor_temporal;
                EntradaSaídaDoTerminal.Escrita("32 bytes from ");gravar_email(Endereço);EntradaSaídaDoTerminal.Escrita(" seq=");EntradaSaídaDoTerminal.número(ordem_VALOR);EntradaSaídaDoTerminal.Escrita(" ttl=");EntradaSaídaDoTerminal.número(Quadro.leitura_réplica(2));EntradaSaídaDoTerminal.Escrita(" time=");EntradaSaídaDoTerminal.número(valor_temporal);EntradaSaídaDoTerminal.Escrita(" ms\n");
            }else{EntradaSaídaDoTerminal.Escrita("Request timeout seq=");EntradaSaídaDoTerminal.número(ordem_VALOR);EntradaSaídaDoTerminal.Caracteres(10);}
            if(ordem_VALOR<repetição_CONT_NÚM)continuarProcessamento=estado_de_espera(200);
        }
        EntradaSaídaDoTerminal.número(quantidadeEnviada);EntradaSaídaDoTerminal.Escrita(" transmitted, ");EntradaSaídaDoTerminal.número(RECEBER_CONT_NÚM);EntradaSaídaDoTerminal.Escrita(" received, ");EntradaSaídaDoTerminal.número(quantidadeEnviada==0?100:(quantidadeEnviada-RECEBER_CONT_NÚM)*100/quantidadeEnviada);EntradaSaídaDoTerminal.Escrita("% packet loss\n");
        if(RECEBER_CONT_NÚM>0){EntradaSaídaDoTerminal.Escrita("rtt min/avg/max = ");EntradaSaídaDoTerminal.número(limiteInferior);EntradaSaídaDoTerminal.Caracteres('/');EntradaSaídaDoTerminal.número(valorAcumulado/RECEBER_CONT_NÚM);EntradaSaídaDoTerminal.Caracteres('/');EntradaSaídaDoTerminal.número(limiteSuperior);EntradaSaídaDoTerminal.Escrita(" ms\n");}
        InterpretadorComandos.resultado=continuarProcessamento?(RECEBER_CONT_NÚM==0?1:0):130;
    }
    static void mostrar_Atividade() { EntradaSaídaDoTerminal.Escrita("up ");EntradaSaídaDoTerminal.número(Quadro.milissegundos()/1000);EntradaSaídaDoTerminal.Escrita(" seconds\n"); }
    static void mostrar_Memória() {
        número_entrada("ARM RAM KiB (firmware): ",Quadro.consulta_Sistema(0,0));
        número_entrada("Kernel image+BSS+stack KiB: ",Quadro.consulta_Sistema(1,0));
        int total_capacidade=Quadro.consulta_Sistema(2,0), capacidadeUsada=Quadro.consulta_Sistema(3,0);
        EntradaSaídaDoTerminal.Escrita("AOT heap KiB total/used/free: ");EntradaSaídaDoTerminal.número(total_capacidade);EntradaSaídaDoTerminal.Caracteres('/');EntradaSaídaDoTerminal.número(capacidadeUsada);EntradaSaídaDoTerminal.Caracteres('/');EntradaSaídaDoTerminal.número(total_capacidade-capacidadeUsada);EntradaSaídaDoTerminal.Caracteres(10);
        número_entrada("Framebuffer KiB: ",Quadro.consulta_Sistema(4,0));
        número_entrada("EL0 arena+session reserve KiB: ",Quadro.consulta_Sistema(5,0));
        int valorMapeado=0;for(int ÍNDICE=0;ÍNDICE<4;ÍNDICE++)valorMapeado+=Quadro.consulta_Sistema(22,ÍNDICE);
        número_entrada("EL0 mapped KiB: ",valorMapeado);
        EntradaSaídaDoTerminal.Escrita("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void mostrar_Tasks() {
        EntradaSaídaDoTerminal.Escrita("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        EntradaSaídaDoTerminal.Escrita("1 - RUN - - ");EntradaSaídaDoTerminal.número(Quadro.milissegundos());EntradaSaídaDoTerminal.Escrita(" kernel/shell\n");
        for(int ÍNDICE=1;ÍNDICE<3;ÍNDICE++)if(Quadro.Tarefa_Estado(ÍNDICE)>0){EntradaSaídaDoTerminal.número(ÍNDICE+1);EntradaSaídaDoTerminal.Escrita(" - READY 64 - - kernel-task\n");}
        for(int ÍNDICE=0;ÍNDICE<4;ÍNDICE++){
            int Estado_VALOR=Quadro.consulta_Sistema(20,ÍNDICE);if(Estado_VALOR==0)continue;
            EntradaSaídaDoTerminal.número(Quadro.consulta_Sistema(21,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(ÍNDICE);EntradaSaídaDoTerminal.Escrita(Estado_VALOR==1?" RUN ":" SUSPENDED ");
            EntradaSaídaDoTerminal.número(Quadro.consulta_Sistema(22,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(Quadro.consulta_Sistema(24,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(Quadro.consulta_Sistema(23,ÍNDICE));EntradaSaídaDoTerminal.Caracteres(' ');
            for(int cargo_ÍNDICE=0;cargo_ÍNDICE<288;cargo_ÍNDICE++){int byte_VALOR=Quadro.consulta_Sistema(25,ÍNDICE+cargo_ÍNDICE*4);if(byte_VALOR==0)break;Quadro.escreverNaPortaSérie(byte_VALOR);}EntradaSaídaDoTerminal.Caracteres(10);
        }
    }
    static void mostrar_Armazenamento() {
        int slot_CONT_NÚM=0, dados_CONT_NÚM=0;
        for(int ÍNDICE=0;ÍNDICE<FicheirosMemória.Arquivo_CONT_NÚM;ÍNDICE++)if(FicheirosMemória.comprimentoDoNome[ÍNDICE]>0 || FicheirosMemória.Referência_CONT_NÚM[ÍNDICE]>0){slot_CONT_NÚM++;dados_CONT_NÚM+=FicheirosMemória.duração_VALOR[ÍNDICE];}
        EntradaSaídaDoTerminal.Escrita("Filesystem Total Reserved Available Data Files Mount\nramfs ");EntradaSaídaDoTerminal.número(FicheirosMemória.Arquivo_CONT_NÚM*16384);EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(slot_CONT_NÚM*16384);EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número((FicheirosMemória.Arquivo_CONT_NÚM-slot_CONT_NÚM)*16384);EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(dados_CONT_NÚM);EntradaSaídaDoTerminal.Caracteres(' ');EntradaSaídaDoTerminal.número(slot_CONT_NÚM);EntradaSaídaDoTerminal.Caracteres('/');EntradaSaídaDoTerminal.número(FicheirosMemória.Arquivo_CONT_NÚM);EntradaSaídaDoTerminal.Escrita(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void mostrar_Status() {
        int repetição_CONT_NÚM=EntradaSaídaDaShell.TI_interativo()!=0?0:1;
        if(item_CONT_NÚM()>1){if(item_CONT_NÚM()!=3 || !textoDeIgualdade(1,"-n") || (repetição_CONT_NÚM=dígito_VALOR(2,1000))<1){falha_VALOR("사용법: top [-n 1..1000]; q/Ctrl+C로 encerrar_app");return;}}
        for(int SEQUÊNCIA_VALOR=0;repetição_CONT_NÚM==0 || SEQUÊNCIA_VALOR<repetição_CONT_NÚM;SEQUÊNCIA_VALOR++){
            if(EntradaSaídaDaShell.TI_interativo()!=0 && repetição_CONT_NÚM==0)EntradaSaídaDoTerminal.Escrita("\u001b[2J\u001b[H");
            mostrar_Atividade();mostrar_Memória();mostrar_Tasks();
            if(repetição_CONT_NÚM!=0 && SEQUÊNCIA_VALOR+1>=repetição_CONT_NÚM)break;
            if(!estado_de_espera(1000))break;
        }
    }
    static String padrão_Word(int ÍNDICE) {
        if(ÍNDICE==0)return "ipconfig";if(ÍNDICE==1)return "ip";if(ÍNDICE==2)return "ping";if(ÍNDICE==3)return "route";if(ÍNDICE==4)return "netstat";
        if(ÍNDICE==5)return "ps";if(ÍNDICE==6)return "top";if(ÍNDICE==7)return "free";if(ÍNDICE==8)return "df";if(ÍNDICE==9)return "uptime";if(ÍNDICE==10)return "poweroff";return "help";
    }
    static void mostrar_ajuda() {
        EntradaSaídaDoTerminal.Escrita("--- Network / system commands ---\n");
        for(int ÍNDICE=0;ÍNDICE<12;ÍNDICE++){EntradaSaídaDoTerminal.Escrita(padrão_Word(ÍNDICE));EntradaSaídaDoTerminal.Escrita(" / ");EntradaSaídaDoTerminal.Escrita(ComandosDeAdministração.Word_SMS(ÍNDICE));EntradaSaídaDoTerminal.Escrita(" : ");EntradaSaídaDoTerminal.Escrita(ComandosDeAdministração.descrição(ÍNDICE));EntradaSaídaDoTerminal.Caracteres(10);}
        EntradaSaídaDoTerminal.Escrita("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        EntradaSaídaDoTerminal.Escrita("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        EntradaSaídaDoTerminal.Escrita("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean Executar_comando() {
        int comando=-1;
        for(int ÍNDICE=0;ÍNDICE<12;ÍNDICE++)if(textoDeIgualdade(0,padrão_Word(ÍNDICE)) || textoDeIgualdade(0,ComandosDeAdministração.Word_SMS(ÍNDICE)))comando=ÍNDICE;
        if(textoDeIgualdade(0,"ifconfig"))comando=0;if(textoDeIgualdade(0,"ss"))comando=4;
        if(comando<0)return false;
        if(comando==11){if(textoDeIgualdade(1,"net") || textoDeIgualdade(1,"system"))mostrar_ajuda();else if(textoDeIgualdade(1,"ko") || textoDeIgualdade(1,"input"))InterpretadorComandos.ajudaDoHangul();else InterpretadorComandos.mostrar_ajuda();return true;}
        if(comando==0 || comando==1)rede_comando(comando==1);
        else if(comando==2)teste_réplica();
        else if(comando==6)mostrar_Status();
        else if(item_CONT_NÚM()!=1){falha_VALOR("This command takes no arguments; help system");}
        else if(comando==3)mostrar_caminho();else if(comando==4)mostrar_rede();else if(comando==5)mostrar_Tasks();else if(comando==7)mostrar_Memória();else if(comando==8)mostrar_Armazenamento();else if(comando==9)mostrar_Atividade();
        else if(comando==10)Quadro.desligarAlimentação();
        return true;
    }
}
