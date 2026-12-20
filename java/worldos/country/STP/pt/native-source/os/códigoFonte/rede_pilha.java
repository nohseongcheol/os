// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** estático_VALOR IPv4/ARP/UDP. valorMáximo 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class rede_pilha {
    static final int endereçoPróprio = 0xc0a80064; /* ip.conf:IP */
    static final int máscara_de_rede = 0xffffff00; /* ip.conf:NETMASK */
    static final int gateway_VALOR = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] entrada_quadro = new int[1536], saída_quadro = new int[1536];
    static int[] portasDeComunicação = new int[4], RECEBER_duração = new int[4], RECEBER_email = new int[4], RECEBER_número_da_porta = new int[4];
    static int[] RECEBER_dados = new int[4096], dispositivoEncontrado = new int[6];
    static int endereçoAProcurar = 0, endereçoEncontrado = 0, identificador_VALOR = 0, númeroDeDescartes = 0;

    static int inteiro_16(int[] quadro_ÍNDICE, int posição) { return (quadro_ÍNDICE[posição] << 8) | quadro_ÍNDICE[posição + 1]; }
    static int inteiro_32(int[] quadro_ÍNDICE, int posição) { return (inteiro_16(quadro_ÍNDICE, posição) << 16) | inteiro_16(quadro_ÍNDICE, posição + 2); }
    static void inserir16Bits(int[] quadro_ÍNDICE, int posição, int VALOR) { quadro_ÍNDICE[posição] = (VALOR >>> 8) & 255; quadro_ÍNDICE[posição + 1] = VALOR & 255; }
    static void inserir32Bits(int[] quadro_ÍNDICE, int posição, int VALOR) { inserir16Bits(quadro_ÍNDICE, posição, VALOR >>> 16); inserir16Bits(quadro_ÍNDICE, posição + 2, VALOR); }
    static int SUM_VALOR(int[] quadro_ÍNDICE, int iniciar, int duração_VALOR, int VALOR) {
        for (int ÍNDICE = 0; ÍNDICE < duração_VALOR; ÍNDICE += 2)
            VALOR += (quadro_ÍNDICE[iniciar + ÍNDICE] << 8) | (ÍNDICE + 1 < duração_VALOR ? quadro_ÍNDICE[iniciar + ÍNDICE + 1] : 0);
        while ((VALOR >>> 16) != 0) VALOR = (VALOR & 65535) + (VALOR >>> 16);
        return VALOR;
    }
    static int somaDeControloDoPseudocabeçalho(int partida, int chegada, int duração_VALOR) {
        return (partida >>> 16) + (partida & 65535) + (chegada >>> 16) + (chegada & 65535) + 17 + duração_VALOR;
    }

    static void TIRAR_Processo() {
        for (int ÍNDICE = 0; ÍNDICE < 4; ÍNDICE++) {
            portasDeComunicação[ÍNDICE] = 0; RECEBER_duração[ÍNDICE] = -1; RECEBER_email[ÍNDICE] = 0; RECEBER_número_da_porta[ÍNDICE] = 0;
        }
        for (int ÍNDICE = 0; ÍNDICE < 64; ÍNDICE++) if (rede_driver.receber(entrada_quadro) == 0) break;
    }
    static int ÍNDICE(int alça_VALOR) { return alça_VALOR >= 3 && alça_VALOR < 7 && portasDeComunicação[alça_VALOR - 3] != 0 ? alça_VALOR - 3 : -1; }
    static int Abrir(int número_da_porta) {
        if (rede_driver.endereçoBaseDeEntradaSaída == 0) return -19;
        if (número_da_porta < 0 || número_da_porta > 65535) return -22;
        if (número_da_porta != 0) for (int ÍNDICE = 0; ÍNDICE < 4; ÍNDICE++) if (portasDeComunicação[ÍNDICE] == número_da_porta) return -98;
        for (int ÍNDICE = 0; ÍNDICE < 4; ÍNDICE++) if (portasDeComunicação[ÍNDICE] == 0) {
            if (número_da_porta == 0) {
                número_da_porta = 49152;
                boolean háSobreposição = true;
                while (háSobreposição) {
                    háSobreposição = false;
                    for (int câmera_frontal_VALOR = 0; câmera_frontal_VALOR < 4; câmera_frontal_VALOR++) if (portasDeComunicação[câmera_frontal_VALOR] == número_da_porta) háSobreposição = true;
                    if (háSobreposição) número_da_porta++;
                }
            }
            portasDeComunicação[ÍNDICE] = número_da_porta; RECEBER_duração[ÍNDICE] = -1;
            return ÍNDICE + 3;
        }
        return -24;
    }
    static int Fechar(int alça_VALOR) {
        int slot_entrada = ÍNDICE(alça_VALOR);
        if (slot_entrada < 0) return -9;
        portasDeComunicação[slot_entrada] = 0; RECEBER_duração[slot_entrada] = -1;
        return 0;
    }
    static int par_email(int alça_VALOR) { int slot_entrada = ÍNDICE(alça_VALOR); return slot_entrada < 0 ? -9 : RECEBER_email[slot_entrada]; }
    static int par_número_da_porta(int alça_VALOR) { int slot_entrada = ÍNDICE(alça_VALOR); return slot_entrada < 0 ? -9 : RECEBER_número_da_porta[slot_entrada]; }

    static void cabeçalhoExterior(int Tipo_VALOR, boolean difusão_VALOR) {
        for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) {
            saída_quadro[ÍNDICE] = difusão_VALOR ? 255 : dispositivoEncontrado[ÍNDICE];
            saída_quadro[6 + ÍNDICE] = rede_driver.celular_email[ÍNDICE];
        }
        inserir16Bits(saída_quadro, 12, Tipo_VALOR);
    }
    static void solicitação_email(int destino_VALOR) {
        cabeçalhoExterior(0x0806, true);
        inserir16Bits(saída_quadro, 14, 1); inserir16Bits(saída_quadro, 16, 0x0800);
        saída_quadro[18] = 6; saída_quadro[19] = 4; inserir16Bits(saída_quadro, 20, 1);
        for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) {
            saída_quadro[22 + ÍNDICE] = rede_driver.celular_email[ÍNDICE]; saída_quadro[32 + ÍNDICE] = 0;
        }
        inserir32Bits(saída_quadro, 28, endereçoPróprio); inserir32Bits(saída_quadro, 38, destino_VALOR);
        rede_driver.enviar(saída_quadro, 42);
    }
    static void Processo_email(int duração_VALOR) {
        if (duração_VALOR < 42 || inteiro_16(entrada_quadro, 14) != 1 || inteiro_16(entrada_quadro, 16) != 0x0800
            || entrada_quadro[18] != 6 || entrada_quadro[19] != 4 || inteiro_32(entrada_quadro, 38) != endereçoPróprio) { númeroDeDescartes++; return; }
        int Tipo_VALOR = inteiro_16(entrada_quadro, 20), par_VALOR = inteiro_32(entrada_quadro, 28);
        if (Tipo_VALOR == 2 && par_VALOR == endereçoAProcurar) {
            for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) {
                if (entrada_quadro[6 + ÍNDICE] != entrada_quadro[22 + ÍNDICE] || entrada_quadro[32 + ÍNDICE] != rede_driver.celular_email[ÍNDICE]) return;
            }
            for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) dispositivoEncontrado[ÍNDICE] = entrada_quadro[22 + ÍNDICE];
            endereçoEncontrado = par_VALOR;
        } else if (Tipo_VALOR == 1) {
            cabeçalhoExterior(0x0806, false);
            inserir16Bits(saída_quadro, 14, 1); inserir16Bits(saída_quadro, 16, 0x0800);
            saída_quadro[18] = 6; saída_quadro[19] = 4; inserir16Bits(saída_quadro, 20, 2);
            for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) {
                saída_quadro[ÍNDICE] = entrada_quadro[22 + ÍNDICE]; saída_quadro[32 + ÍNDICE] = entrada_quadro[22 + ÍNDICE];
                saída_quadro[22 + ÍNDICE] = rede_driver.celular_email[ÍNDICE];
            }
            inserir32Bits(saída_quadro, 28, endereçoPróprio); inserir32Bits(saída_quadro, 38, par_VALOR);
            rede_driver.enviar(saída_quadro, 42);
        }
    }

    static void Processo_quadro(int duração_VALOR) {
        if (duração_VALOR < 14 || duração_VALOR > entrada_quadro.length) { númeroDeDescartes++; return; }
        boolean referênciaPrópria = true, difusão_VALOR = true;
        for (int ÍNDICE = 0; ÍNDICE < 6; ÍNDICE++) {
            if (entrada_quadro[ÍNDICE] != rede_driver.celular_email[ÍNDICE]) referênciaPrópria = false;
            if (entrada_quadro[ÍNDICE] != 255) difusão_VALOR = false;
        }
        if (!referênciaPrópria && !difusão_VALOR) return;
        if (inteiro_16(entrada_quadro, 12) == 0x0806) { Processo_email(duração_VALOR); return; }
        if (inteiro_16(entrada_quadro, 12) != 0x0800) return;
        if (duração_VALOR < 34 || (entrada_quadro[14] >>> 4) != 4) { númeroDeDescartes++; return; }
        int Cabeçalho_duração = (entrada_quadro[14] & 15) * 4, total_duração = inteiro_16(entrada_quadro, 16);
        if (Cabeçalho_duração < 20 || Cabeçalho_duração > 60 || total_duração < Cabeçalho_duração + 8 || total_duração > duração_VALOR - 14
            || (inteiro_16(entrada_quadro, 20) & 0x3fff) != 0 || entrada_quadro[23] != 17
            || inteiro_32(entrada_quadro, 30) != endereçoPróprio || SUM_VALOR(entrada_quadro, 14, Cabeçalho_duração, 0) != 65535) { númeroDeDescartes++; return; }
        int iniciar = 14 + Cabeçalho_duração, dados_duração = inteiro_16(entrada_quadro, iniciar + 4);
        if (dados_duração < 8 || dados_duração != total_duração - Cabeçalho_duração || dados_duração > 1032) { númeroDeDescartes++; return; }
        int partida = inteiro_32(entrada_quadro, 26);
        if (inteiro_16(entrada_quadro, iniciar + 6) != 0 && SUM_VALOR(entrada_quadro, iniciar, dados_duração, somaDeControloDoPseudocabeçalho(partida, endereçoPróprio, dados_duração)) != 65535) {
            númeroDeDescartes++; return;
        }
        int destino_VALOR = inteiro_16(entrada_quadro, iniciar + 2);
        for (int slot_entrada = 0; slot_entrada < 4; slot_entrada++) if (portasDeComunicação[slot_entrada] != 0 && portasDeComunicação[slot_entrada] == destino_VALOR) {
            if (RECEBER_duração[slot_entrada] >= 0) { númeroDeDescartes++; return; }
            RECEBER_duração[slot_entrada] = dados_duração - 8; RECEBER_email[slot_entrada] = partida; RECEBER_número_da_porta[slot_entrada] = inteiro_16(entrada_quadro, iniciar);
            for (int ÍNDICE = 0; ÍNDICE < dados_duração - 8; ÍNDICE++) RECEBER_dados[slot_entrada * 1024 + ÍNDICE] = entrada_quadro[iniciar + 8 + ÍNDICE];
            return;
        }
    }

    static void verificar() {
        for (int ÍNDICE = 0; ÍNDICE < 16; ÍNDICE++) {
            int duração_VALOR = rede_driver.receber(entrada_quadro);
            if (duração_VALOR == 0) return;
            Processo_quadro(duração_VALOR);
        }
    }
    static int PROCURAR_email(int Endereço) {
        if (Endereço == 0 || Endereço == -1 || (Endereço >>> 28) >= 14 || (Endereço >>> 24) == 127 || Endereço == endereçoPróprio) return -101;
        int Avançar_item = (Endereço & máscara_de_rede) == (endereçoPróprio & máscara_de_rede) ? Endereço : gateway_VALOR;
        if (Avançar_item == endereçoEncontrado) return 0;
        endereçoAProcurar = Avançar_item;
        int iniciar = celular_VALOR.milissegundos(), Avançar_solicitação = iniciar;
        while (celular_VALOR.milissegundos() - iniciar < 1000) {
            if (celular_VALOR.milissegundos() - Avançar_solicitação >= 0) { solicitação_email(Avançar_item); Avançar_solicitação += 300; }
            verificar();
            if (endereçoEncontrado == Avançar_item) return 0;
            celular_VALOR.cederPorInstantes();
        }
        return -110;
    }
    static int enviar(int alça_VALOR, int Endereço, int número_da_porta, int[] dados, int duração_VALOR) {
        int slot_entrada = ÍNDICE(alça_VALOR);
        if (slot_entrada < 0) return -9;
        if (rede_driver.endereçoBaseDeEntradaSaída == 0) return -19;
        if (número_da_porta < 1 || número_da_porta > 65535 || duração_VALOR < 0 || duração_VALOR > 1024) return -22;
        int resultado = PROCURAR_email(Endereço);
        if (resultado < 0) return resultado;
        cabeçalhoExterior(0x0800, false);
        saída_quadro[14] = 0x45; saída_quadro[15] = 0; inserir16Bits(saída_quadro, 16, 28 + duração_VALOR);
        inserir16Bits(saída_quadro, 18, identificador_VALOR++); inserir16Bits(saída_quadro, 20, 0x4000);
        saída_quadro[22] = 64; saída_quadro[23] = 17; inserir16Bits(saída_quadro, 24, 0);
        inserir32Bits(saída_quadro, 26, endereçoPróprio); inserir32Bits(saída_quadro, 30, Endereço);
        inserir16Bits(saída_quadro, 24, ~SUM_VALOR(saída_quadro, 14, 20, 0));
        inserir16Bits(saída_quadro, 34, portasDeComunicação[slot_entrada]); inserir16Bits(saída_quadro, 36, número_da_porta);
        inserir16Bits(saída_quadro, 38, duração_VALOR + 8); inserir16Bits(saída_quadro, 40, 0);
        for (int ÍNDICE = 0; ÍNDICE < duração_VALOR; ÍNDICE++) saída_quadro[42 + ÍNDICE] = dados[ÍNDICE] & 255;
        int soma_de_verificação = (~SUM_VALOR(saída_quadro, 34, duração_VALOR + 8, somaDeControloDoPseudocabeçalho(endereçoPróprio, Endereço, duração_VALOR + 8))) & 65535;
        inserir16Bits(saída_quadro, 40, soma_de_verificação == 0 ? 65535 : soma_de_verificação);
        resultado = rede_driver.enviar(saída_quadro, duração_VALOR + 42);
        return resultado < 0 ? resultado : duração_VALOR;
    }
    static int receber(int alça_VALOR, int[] dados, int capacidade_VALOR, int valorLimite) {
        int slot_entrada = ÍNDICE(alça_VALOR);
        if (slot_entrada < 0) return -9;
        int iniciar = celular_VALOR.milissegundos();
        while (true) {
            verificar();
            int duração_VALOR = RECEBER_duração[slot_entrada];
            if (duração_VALOR >= 0) {
                RECEBER_duração[slot_entrada] = -1;
                if (duração_VALOR > capacidade_VALOR) return -90;
                for (int ÍNDICE = 0; ÍNDICE < duração_VALOR; ÍNDICE++) dados[ÍNDICE] = RECEBER_dados[slot_entrada * 1024 + ÍNDICE];
                return duração_VALOR;
            }
            if (valorLimite == 0) return -11;
            if (celular_VALOR.milissegundos() - iniciar >= valorLimite) return -110;
            celular_VALOR.cederPorInstantes();
        }
    }
    static void Estado_VALOR() {
        SMS_Terminal.Escrita(rede_driver.endereçoBaseDeEntradaSaída == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        SMS_Terminal.Escrita("TX: "); SMS_Terminal.gravar_número(rede_driver.quantidadeTransmitida);
        SMS_Terminal.Escrita(" RX: "); SMS_Terminal.gravar_número(rede_driver.receber_CONT_NÚM);
        SMS_Terminal.Escrita(" DROP: "); SMS_Terminal.gravar_número(númeroDeDescartes);
        SMS_Terminal.Escrita("\n");
    }
}
