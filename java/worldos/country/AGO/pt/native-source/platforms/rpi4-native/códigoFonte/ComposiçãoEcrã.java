// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** tela cortar_VALOR·띠 합성·ponteiro 밑그림을 관리한다. real_dados tela Memória_dados 접근은 보드가 담당한다. */
public final class ComposiçãoEcrã {
    static int valorDaLargura, altura_VALOR, composiçãoEmCurso, ESQUERDA_limite_VALOR, MAIÚSCULA_limite, DIREITA_limite_VALOR, MINÚSCULA_limite_VALOR;
    static int ponteiro_X, ponteiro_Y, ponteiro_forma;
    static int metadeBaixaDoContador, metadeAltaDoContador;
    static int[] píxeisCompostos = new int[32 * 1920];
    static int[] ponteiro_Tela_de_fundo = new int[21 * 21];
    static int[] limitesRecortados = new int[4];
    public static void Preparar(int extensãoEmLargura, int duração_VALOR) {
        valorDaLargura = extensãoEmLargura; altura_VALOR = duração_VALOR; composiçãoEmCurso = 0; ponteiro_forma = 0;
        metadeBaixaDoContador = 0; metadeAltaDoContador = 0;
    }
    public static int obterLargura() { return valorDaLargura; }
    public static int get_altura() { return altura_VALOR; }
    public static int lerMetadeBaixaDoContador() { return metadeBaixaDoContador; }
    public static int lerMetadeAltaDoContador() { return metadeAltaDoContador; }
    public static int recortar_VALOR(int índiceOrdinal) { return limitesRecortados[índiceOrdinal]; }
    static int somarComprimentoPositivo(int START_VALOR, int duração_VALOR) {
        if (START_VALOR > 2147483647 - duração_VALOR) return 2147483647;
        return START_VALOR + duração_VALOR;
    }
    public static int recortar(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int duração_VALOR) {
        if (valorDaLargura == 0 || extensãoEmLargura <= 0 || duração_VALOR <= 0) return 0;
        int DIREITA = somarComprimentoPositivo(posiçãoHorizontal, extensãoEmLargura), ladoInferior = somarComprimentoPositivo(Vertical_cargo, duração_VALOR);
        int ladoEsquerdo = composiçãoEmCurso != 0 ? ESQUERDA_limite_VALOR : 0, ladoSuperior = composiçãoEmCurso != 0 ? MAIÚSCULA_limite : 0;
        int posiçãoHorizontalMáxima = composiçãoEmCurso != 0 ? DIREITA_limite_VALOR : valorDaLargura, posiçãoVerticalMáxima = composiçãoEmCurso != 0 ? MINÚSCULA_limite_VALOR : altura_VALOR;
        if (posiçãoHorizontal < ladoEsquerdo) posiçãoHorizontal = ladoEsquerdo;
        if (Vertical_cargo < ladoSuperior) Vertical_cargo = ladoSuperior;
        if (DIREITA > posiçãoHorizontalMáxima) DIREITA = posiçãoHorizontalMáxima;
        if (ladoInferior > posiçãoVerticalMáxima) ladoInferior = posiçãoVerticalMáxima;
        if (DIREITA <= posiçãoHorizontal || ladoInferior <= Vertical_cargo) return 0;
        limitesRecortados[0] = posiçãoHorizontal; limitesRecortados[1] = Vertical_cargo;
        limitesRecortados[2] = DIREITA - posiçãoHorizontal; limitesRecortados[3] = ladoInferior - Vertical_cargo;
        return 1;
    }
    public static int iniciar(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int duração_VALOR) {
        if (composiçãoEmCurso != 0 || duração_VALOR > 32 || recortar(posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, duração_VALOR) == 0) return 0;
        ESQUERDA_limite_VALOR = limitesRecortados[0]; MAIÚSCULA_limite = limitesRecortados[1];
        DIREITA_limite_VALOR = ESQUERDA_limite_VALOR + limitesRecortados[2]; MINÚSCULA_limite_VALOR = MAIÚSCULA_limite + limitesRecortados[3];
        composiçãoEmCurso = 1; return 1;
    }
    static boolean ponteiro_bit(int posiçãoHorizontal, int Vertical_cargo, int forma_VALOR) {
        if (forma_VALOR == 1) return posiçãoHorizontal >= 0 && posiçãoHorizontal <= Vertical_cargo / 2 && Vertical_cargo < 16;
        if (forma_VALOR == 3) posiçãoHorizontal = 20 - posiçãoHorizontal;
        int valorDaDiferença = posiçãoHorizontal - Vertical_cargo; if (valorDaDiferença < 0) valorDaDiferença = -valorDaDiferença;
        return (valorDaDiferença <= 1 && posiçãoHorizontal >= 3 && posiçãoHorizontal <= 17) ||
            (posiçãoHorizontal >= 2 && posiçãoHorizontal <= 8 && Vertical_cargo >= 2 && Vertical_cargo <= 8 && (posiçãoHorizontal <= 3 || Vertical_cargo <= 3)) ||
            (posiçãoHorizontal >= 12 && posiçãoHorizontal <= 18 && Vertical_cargo >= 12 && Vertical_cargo <= 18 && (posiçãoHorizontal >= 17 || Vertical_cargo >= 17));
    }
    static int ponteiro_pixel(int posiçãoHorizontal, int Vertical_cargo) {
        if (ponteiro_bit(posiçãoHorizontal, Vertical_cargo, ponteiro_forma)) return 2;
        for (int linha_de_entrada = -1; linha_de_entrada <= 1; linha_de_entrada++) for (int slot_entrada = -1; slot_entrada <= 1; slot_entrada++)
            if (ponteiro_bit(posiçãoHorizontal + slot_entrada, Vertical_cargo + linha_de_entrada, ponteiro_forma)) return 1;
        return 0;
    }
    static void visor_pixel(int posiçãoHorizontal, int Vertical_cargo, int valorDaCor) {
        int slot_entrada = posiçãoHorizontal - ponteiro_X, linha_de_entrada = Vertical_cargo - ponteiro_Y;
        if (ponteiro_forma != 0 && slot_entrada >= 0 && linha_de_entrada >= 0 && slot_entrada < 21 && linha_de_entrada < 21) {
            ponteiro_Tela_de_fundo[linha_de_entrada * 21 + slot_entrada] = valorDaCor;
            int ponto_VALOR = ponteiro_pixel(slot_entrada, linha_de_entrada); if (ponto_VALOR != 0) valorDaCor = ponto_VALOR == 2 ? 0xffffff : 0x101010;
        }
        if (Quadro.lerPíxelExibido(posiçãoHorizontal, Vertical_cargo) != valorDaCor) {
            Quadro.escreverPíxelExibido(posiçãoHorizontal, Vertical_cargo, valorDaCor);
            metadeBaixaDoContador++; if (metadeBaixaDoContador == 0) metadeAltaDoContador++;
        }
    }
    public static void fim() {
        if (composiçãoEmCurso == 0) return;
        for (int linha_de_entrada = MAIÚSCULA_limite; linha_de_entrada < MINÚSCULA_limite_VALOR; linha_de_entrada++) for (int slot_entrada = ESQUERDA_limite_VALOR; slot_entrada < DIREITA_limite_VALOR; slot_entrada++)
            visor_pixel(slot_entrada, linha_de_entrada, píxeisCompostos[(linha_de_entrada - MAIÚSCULA_limite) * 1920 + slot_entrada]);
        composiçãoEmCurso = 0;
    }
    public static int pixel(int posiçãoHorizontal, int Vertical_cargo, int valorDaCor) {
        if (posiçãoHorizontal < 0 || Vertical_cargo < 0 || posiçãoHorizontal >= valorDaLargura || Vertical_cargo >= altura_VALOR) return 0;
        if (composiçãoEmCurso != 0) {
            if (posiçãoHorizontal >= ESQUERDA_limite_VALOR && posiçãoHorizontal < DIREITA_limite_VALOR && Vertical_cargo >= MAIÚSCULA_limite && Vertical_cargo < MINÚSCULA_limite_VALOR)
                píxeisCompostos[(Vertical_cargo - MAIÚSCULA_limite) * 1920 + posiçãoHorizontal] = valorDaCor;
        } else visor_pixel(posiçãoHorizontal, Vertical_cargo, valorDaCor);
        return 0;
    }
    public static void retângulo_preencher(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int duração_VALOR, int valorDaCor) {
        if (recortar(posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, duração_VALOR) == 0) return;
        posiçãoHorizontal = limitesRecortados[0]; Vertical_cargo = limitesRecortados[1]; extensãoEmLargura = limitesRecortados[2]; duração_VALOR = limitesRecortados[3];
        for (int linha_de_entrada = Vertical_cargo; linha_de_entrada < Vertical_cargo + duração_VALOR; linha_de_entrada++) for (int slot_entrada = posiçãoHorizontal; slot_entrada < posiçãoHorizontal + extensãoEmLargura; slot_entrada++) {
            if (composiçãoEmCurso != 0) píxeisCompostos[(linha_de_entrada - MAIÚSCULA_limite) * 1920 + slot_entrada] = valorDaCor;
            else visor_pixel(slot_entrada, linha_de_entrada, valorDaCor);
        }
    }
    public static void ponteiro(int posiçãoHorizontal, int Vertical_cargo, int forma_VALOR) {
        if (valorDaLargura == 0) return;
        int novaPosiçãoHorizontal = posiçãoHorizontal - (forma_VALOR >= 2 ? 10 : 0), novaPosiçãoVertical = Vertical_cargo - (forma_VALOR >= 2 ? 10 : 0);
        if (ponteiro_forma == forma_VALOR && ponteiro_X == novaPosiçãoHorizontal && ponteiro_Y == novaPosiçãoVertical) return;
        if (ponteiro_forma != 0) for (int linha_de_entrada = 0; linha_de_entrada < 21; linha_de_entrada++) for (int slot_entrada = 0; slot_entrada < 21; slot_entrada++) {
            int primeiroOperando = ponteiro_X + slot_entrada, valorTrês = ponteiro_Y + linha_de_entrada;
            if (primeiroOperando >= 0 && valorTrês >= 0 && primeiroOperando < valorDaLargura && valorTrês < altura_VALOR) Quadro.escreverPíxelExibido(primeiroOperando, valorTrês, ponteiro_Tela_de_fundo[linha_de_entrada * 21 + slot_entrada]);
        }
        ponteiro_forma = forma_VALOR; ponteiro_X = novaPosiçãoHorizontal; ponteiro_Y = novaPosiçãoVertical;
        if (forma_VALOR != 0) for (int linha_de_entrada = 0; linha_de_entrada < 21; linha_de_entrada++) for (int slot_entrada = 0; slot_entrada < 21; slot_entrada++) {
            int primeiroOperando = ponteiro_X + slot_entrada, valorTrês = ponteiro_Y + linha_de_entrada;
            if (primeiroOperando >= 0 && valorTrês >= 0 && primeiroOperando < valorDaLargura && valorTrês < altura_VALOR) {
                ponteiro_Tela_de_fundo[linha_de_entrada * 21 + slot_entrada] = Quadro.lerPíxelExibido(primeiroOperando, valorTrês);
                int ponto_VALOR = ponteiro_pixel(slot_entrada, linha_de_entrada); if (ponto_VALOR != 0) Quadro.escreverPíxelExibido(primeiroOperando, valorTrês, ponto_VALOR == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
