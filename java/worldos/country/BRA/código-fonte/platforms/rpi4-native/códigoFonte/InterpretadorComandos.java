// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UART UTF-8 linha_de_comando. Citação, Backspace, Ctrl-U, Ctrl-C와 RAM 편집기를 제공한다. */
public final class InterpretadorComandos {
    static int[] linha_de_entrada = new int[4096], token_VALOR = new int[4096], pontoInicial = new int[32], duração_VALOR = new int[32];
    static int[] Editado_Sumário = new int[16384], Editar_nome = new int[63];
    static int token_CONT_NÚM, Editar_nome_duração, resultado;
    static boolean Anterior_linha;
    static void byteDeOrigem(int VALOR) { Quadro.escreverNaPortaSérie(VALOR); }
    static int ler_linha_de_entrada() { return editor_de_linha.Leitura(); }
    static boolean dividirOperandos(int Tamanho) {
        int posição = 0, extremidadeFinal = 0; token_CONT_NÚM = 0;
        while (posição < Tamanho) {
            while (posição < Tamanho && (linha_de_entrada[posição] == 32 || linha_de_entrada[posição] == 9)) posição++;
            if (posição == Tamanho) break;
            if (token_CONT_NÚM == 16) { EntradaSaídaDoTerminal.Escrita("comando analisar_VALOR: 인수가 너무 많습니다\n"); return false; }
            pontoInicial[token_CONT_NÚM] = extremidadeFinal; int Citação_VALOR = 0;
            while (posição < Tamanho) {
                int VALOR = linha_de_entrada[posição++];
                if (Citação_VALOR == 0 && (VALOR == 32 || VALOR == 9)) break;
                if (VALOR == Citação_VALOR) { Citação_VALOR = 0; continue; }
                if (Citação_VALOR == 0 && (VALOR == 39 || VALOR == 34)) { Citação_VALOR = VALOR; continue; }
                token_VALOR[extremidadeFinal++] = VALOR;
            }
            if (Citação_VALOR != 0) { EntradaSaídaDoTerminal.Escrita("comando analisar_VALOR: 따옴표가 닫히지 않았습니다\n"); return false; }
            duração_VALOR[token_CONT_NÚM] = extremidadeFinal - pontoInicial[token_CONT_NÚM]; token_CONT_NÚM++;
        }
        return true;
    }
    static boolean textoDeIgualdade(int ÍNDICE, String Word_SMS) {
        if (ÍNDICE >= token_CONT_NÚM) return false;
        int cargo_ÍNDICE=0;
        for (int índiceOrdinal=0; índiceOrdinal<Word_SMS.length(); índiceOrdinal++) {
            int ponto_de_código=Word_SMS.charAt(índiceOrdinal);
            if (ponto_de_código>=0xd800 && ponto_de_código<=0xdbff && índiceOrdinal+1<Word_SMS.length()) ponto_de_código=0x10000+((ponto_de_código-0xd800)<<10)+Word_SMS.charAt(++índiceOrdinal)-0xdc00;
            int byte_CONT_NÚM=ponto_de_código<128?1:ponto_de_código<2048?2:ponto_de_código<65536?3:4;
            for (int SEQUÊNCIA_VALOR=byte_CONT_NÚM-1; SEQUÊNCIA_VALOR>=0; SEQUÊNCIA_VALOR--) {
                int VALOR=byte_CONT_NÚM==1?ponto_de_código:SEQUÊNCIA_VALOR==byte_CONT_NÚM-1?(byte_CONT_NÚM==2?0xc0:byte_CONT_NÚM==3?0xe0:0xf0)|(ponto_de_código>>(6*SEQUÊNCIA_VALOR)):0x80|((ponto_de_código>>(6*SEQUÊNCIA_VALOR))&63);
                if (cargo_ÍNDICE>=duração_VALOR[ÍNDICE] || token_VALOR[pontoInicial[ÍNDICE]+cargo_ÍNDICE++]!=VALOR) return false;
            }
        }
        return cargo_ÍNDICE==duração_VALOR[ÍNDICE];
    }
    static int caminho(int ÍNDICE) {
        if (ÍNDICE >= token_CONT_NÚM) return -22;
        int resultado = FicheirosMemória.caminho_START(duração_VALOR[ÍNDICE]); if (resultado < 0) return resultado;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < duração_VALOR[ÍNDICE]; Loop_ÍNDICE++) {
            resultado = FicheirosMemória.caminho_byte(Loop_ÍNDICE, token_VALOR[pontoInicial[ÍNDICE] + Loop_ÍNDICE]); if (resultado < 0) return resultado;
        }
        return 0;
    }
    static void erro(int ÍNDICE) { resultado = 1; EntradaSaídaDoTerminal.Escrita("erro "); EntradaSaídaDoTerminal.número(ÍNDICE); EntradaSaídaDoTerminal.Caracteres(10); }
    static void Exibir_VALOR() {
        if (token_CONT_NÚM != 2) { EntradaSaídaDoTerminal.Escrita("사용법: cat ficheiro\n"); return; }
        int resultado = caminho(1); if (resultado < 0) { erro(resultado); return; }
        int ficheiro = FicheirosMemória.Abrir(0); if (ficheiro < 0) { erro(ficheiro); return; }
        while (true) { int VALOR = FicheirosMemória.Leitura(ficheiro); if (VALOR == 256) break; if (VALOR < 0) { erro(VALOR); break; } byteDeOrigem(VALOR); }
        FicheirosMemória.Fechar(ficheiro); EntradaSaídaDoTerminal.Caracteres(10);
    }
    static void Editar_VALOR() {
        if (token_CONT_NÚM != 2) { EntradaSaídaDoTerminal.Escrita("사용법: edit ficheiro\n"); return; }
        int resultado = caminho(1); if (resultado < 0) { erro(resultado); return; }
        Editar_nome_duração = duração_VALOR[1];
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Editar_nome_duração; Loop_ÍNDICE++) Editar_nome[Loop_ÍNDICE] = token_VALOR[pontoInicial[1] + Loop_ÍNDICE];
        EntradaSaídaDoTerminal.Escrita("EDIT: ficheiro 내용을 바꿉니다. .은 보존, Ctrl-C는 취소합니다(valorMáximo 16384바이트)\n");
        int Tamanho = 0;
        while (true) {
            EntradaSaídaDoTerminal.Escrita("edit> "); int entrada_VALOR = ler_linha_de_entrada();
            if (entrada_VALOR < 0) { EntradaSaídaDoTerminal.Escrita("EDIT CANCELLED\n"); return; }
            if (entrada_VALOR == 1 && linha_de_entrada[0] == '.') break;
            if (entrada_VALOR + 1 > Editado_Sumário.length - Tamanho) { EntradaSaídaDoTerminal.Escrita("EDIT CANCELLED: file too large\n"); return; }
            for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_VALOR; Loop_ÍNDICE++) Editado_Sumário[Tamanho++] = linha_de_entrada[Loop_ÍNDICE];
            Editado_Sumário[Tamanho++] = 10;
        }
        FicheirosMemória.caminho_START(Editar_nome_duração);
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Editar_nome_duração; Loop_ÍNDICE++) FicheirosMemória.caminho_byte(Loop_ÍNDICE, Editar_nome[Loop_ÍNDICE]);
        int ficheiro = FicheirosMemória.Abrir(577); if (ficheiro < 0) { erro(ficheiro); return; }
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Tamanho; Loop_ÍNDICE++) FicheirosMemória.Escrita(ficheiro, Editado_Sumário[Loop_ÍNDICE]);
        FicheirosMemória.Fechar(ficheiro); EntradaSaídaDoTerminal.Escrita("SAVED "); EntradaSaídaDoTerminal.número(Tamanho); EntradaSaídaDoTerminal.Escrita("byte_VALOR(주기억 ficheiro)\n");
    }
    static int valor_hexadecimal(int VALOR) {
        if (VALOR >= '0' && VALOR <= '9') return VALOR - '0';
        if (VALOR >= 'a' && VALOR <= 'f') return VALOR - 'a' + 10;
        if (VALOR >= 'A' && VALOR <= 'F') return VALOR - 'A' + 10;
        return -1;
    }
    static void entradaSaídaBinária(boolean inserirValor) {
        if (token_CONT_NÚM != 2) { EntradaSaídaDoTerminal.Escrita("사용법: load ficheiro | hex ficheiro\n"); return; }
        int resultado = caminho(1); if (resultado < 0) { erro(resultado); return; }
        if (!inserirValor) {
            int ficheiro = FicheirosMemória.Abrir(0); if (ficheiro < 0) { erro(ficheiro); return; }
            EntradaSaídaDoTerminal.Escrita("HEX BEGIN "); EntradaSaídaDoTerminal.número(FicheirosMemória.Tamanho(ficheiro)); EntradaSaídaDoTerminal.Caracteres(10);
            int entrada_CONT_NÚM_8f7753a1 = 0;
            while (true) {
                int VALOR = FicheirosMemória.Leitura(ficheiro); if (VALOR < 0 || VALOR == 256) break;
                EntradaSaídaDoTerminal.Caracteres("0123456789abcdef".charAt(VALOR >> 4)); EntradaSaídaDoTerminal.Caracteres("0123456789abcdef".charAt(VALOR & 15));
                if (++entrada_CONT_NÚM_8f7753a1 % 32 == 0) EntradaSaídaDoTerminal.Caracteres(10);
            }
            if (entrada_CONT_NÚM_8f7753a1 % 32 != 0) EntradaSaídaDoTerminal.Caracteres(10);
            FicheirosMemória.Fechar(ficheiro); EntradaSaídaDoTerminal.Escrita("HEX END\n"); return;
        }
        Editar_nome_duração = duração_VALOR[1];
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Editar_nome_duração; Loop_ÍNDICE++) Editar_nome[Loop_ÍNDICE] = token_VALOR[pontoInicial[1] + Loop_ÍNDICE];
        EntradaSaídaDoTerminal.Escrita("LOAD: 두 자리씩 십육진수를 입력하세요. .은 보존, Ctrl-C는 취소합니다\n");
        int Tamanho = 0;
        while (true) {
            EntradaSaídaDoTerminal.Escrita("hex> "); int entrada_VALOR = ler_linha_de_entrada();
            if (entrada_VALOR < 0) { EntradaSaídaDoTerminal.Escrita("LOAD CANCELLED\n"); return; }
            if (entrada_VALOR == 1 && linha_de_entrada[0] == '.') break;
            int câmera_frontal_VALOR = -1;
            for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < entrada_VALOR; Loop_ÍNDICE++) {
                if (linha_de_entrada[Loop_ÍNDICE] == 32 || linha_de_entrada[Loop_ÍNDICE] == 9) continue;
                int VALOR = valor_hexadecimal(linha_de_entrada[Loop_ÍNDICE]);
                if (VALOR < 0 || Tamanho >= Editado_Sumário.length) { EntradaSaídaDoTerminal.Escrita("LOAD CANCELLED: 십육진수가 잘못되었거나 파일이 너무 큽니다\n"); return; }
                if (câmera_frontal_VALOR < 0) câmera_frontal_VALOR = VALOR; else { Editado_Sumário[Tamanho++] = câmera_frontal_VALOR * 16 + VALOR; câmera_frontal_VALOR = -1; }
            }
            if (câmera_frontal_VALOR >= 0) { EntradaSaídaDoTerminal.Escrita("LOAD CANCELLED: 한 바이트를 이루는 두 자리가 필요합니다\n"); return; }
        }
        FicheirosMemória.caminho_START(Editar_nome_duração);
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Editar_nome_duração; Loop_ÍNDICE++) FicheirosMemória.caminho_byte(Loop_ÍNDICE, Editar_nome[Loop_ÍNDICE]);
        int ficheiro = FicheirosMemória.Abrir(577); if (ficheiro < 0) { erro(ficheiro); return; }
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Tamanho; Loop_ÍNDICE++) FicheirosMemória.Escrita(ficheiro, Editado_Sumário[Loop_ÍNDICE]);
        FicheirosMemória.Fechar(ficheiro); EntradaSaídaDoTerminal.Escrita("LOADED "); EntradaSaídaDoTerminal.número(Tamanho); EntradaSaídaDoTerminal.Escrita("byte_VALOR(주기억 ficheiro)\n");
    }
    static int ferramentas(int ÍNDICE) {
        return ferramenta_entrada(ÍNDICE, 1);
    }
    static int ferramenta_entrada(int ÍNDICE, int iniciar) {
        if (token_CONT_NÚM - iniciar > 8) return -22;
        Quadro.prepararArgumentos(token_CONT_NÚM - iniciar);
        for (int primeirosDados = iniciar; primeirosDados < token_CONT_NÚM; primeirosDados++) {
            if (duração_VALOR[primeirosDados] > 255) return -36;
            for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < duração_VALOR[primeirosDados]; Loop_ÍNDICE++) Quadro.argumento_byte(primeirosDados - iniciar, Loop_ÍNDICE, token_VALOR[pontoInicial[primeirosDados] + Loop_ÍNDICE]);
        }
        return ÍNDICE == -2 ? Quadro.executarArquivoLinux() : ÍNDICE < 0 ? Quadro.Executar_usuário_Arquivo() : Quadro.executar_usuário_app(ÍNDICE);
    }
    static int PYTHON_grupo() {
        if (token_CONT_NÚM > 8) return -22;
        Quadro.prepararArgumentos(token_CONT_NÚM);
        String caminho = "/lib/grupo.py";
        // Java 문자열을 셸의 UTF-8 argumentos 버퍼에 기록한다.
        int cargo_ÍNDICE = 0;
        for (int índiceOrdinal = 0; índiceOrdinal < caminho.length(); índiceOrdinal++) {
            int caractere_VALOR = caminho.charAt(índiceOrdinal);
            if (caractere_VALOR < 128) Quadro.argumento_byte(0, cargo_ÍNDICE++, caractere_VALOR);
            else { Quadro.argumento_byte(0, cargo_ÍNDICE++, 0xe0 | (caractere_VALOR >> 12)); Quadro.argumento_byte(0, cargo_ÍNDICE++, 0x80 | ((caractere_VALOR >> 6) & 63)); Quadro.argumento_byte(0, cargo_ÍNDICE++, 0x80 | (caractere_VALOR & 63)); }
        }
        for (int índiceOrdinal = 1; índiceOrdinal < token_CONT_NÚM; índiceOrdinal++) {
            if (duração_VALOR[índiceOrdinal] > 255) return -36;
            for (int caractere_VALOR = 0; caractere_VALOR < duração_VALOR[índiceOrdinal]; caractere_VALOR++) Quadro.argumento_byte(índiceOrdinal, caractere_VALOR, token_VALOR[pontoInicial[índiceOrdinal] + caractere_VALOR]);
        }
        return Quadro.executar_usuário_app(12);
    }
    static int execução_formato() {
        int valorProcessado = caminho(0); if (valorProcessado < 0) return valorProcessado;
        int ficheiro = FicheirosMemória.Abrir(0); if (ficheiro < 0) return ficheiro;
        int primeirosDados = FicheirosMemória.Leitura(ficheiro), byte_dados = FicheirosMemória.Leitura(ficheiro), ponto_de_código = FicheirosMemória.Leitura(ficheiro), à_direita_VALOR = FicheirosMemória.Leitura(ficheiro);
        FicheirosMemória.Fechar(ficheiro);
        if (primeirosDados == 127 && byte_dados == 'E' && ponto_de_código == 'L' && à_direita_VALOR == 'F') return 1;
        if (primeirosDados == 'P' && byte_dados == 'K' && ponto_de_código == 3 && à_direita_VALOR == 4) return 2;
        return 0;
    }
    static int executarExemplo(int ÍNDICE, String argumentos) {
        Quadro.prepararArgumentos(1);
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < argumentos.length(); Loop_ÍNDICE++) Quadro.argumento_byte(0, Loop_ÍNDICE, argumentos.charAt(Loop_ÍNDICE));
        return Quadro.executar_usuário_app(ÍNDICE);
    }
    static void SMS_byte(int ficheiro, int VALOR) { FicheirosMemória.Escrita(ficheiro, VALOR); }
    static void estático_Arquivo(String Nome, String Conteúdo_VALOR) {
        // grupo 파일명은 ASCII. ficheiro 내용은 UTF-8로 저장한다.
        FicheirosMemória.caminho_START(Nome.length());
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Nome.length(); Loop_ÍNDICE++) FicheirosMemória.caminho_byte(Loop_ÍNDICE, Nome.charAt(Loop_ÍNDICE));
        int ficheiro = FicheirosMemória.Abrir(193); if (ficheiro < 0) return;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Conteúdo_VALOR.length(); Loop_ÍNDICE++) {
            int ponto_de_código = Conteúdo_VALOR.charAt(Loop_ÍNDICE);
            if (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdbff && Loop_ÍNDICE + 1 < Conteúdo_VALOR.length()) ponto_de_código = 0x10000 + ((ponto_de_código - 0xd800) << 10) + Conteúdo_VALOR.charAt(++Loop_ÍNDICE) - 0xdc00;
            if (ponto_de_código < 128) SMS_byte(ficheiro, ponto_de_código);
            else {
                int número = ponto_de_código < 2048 ? 2 : ponto_de_código < 65536 ? 3 : 4;
                SMS_byte(ficheiro, (número == 2 ? 0xc0 : número == 3 ? 0xe0 : 0xf0) | (ponto_de_código >> (6 * (número - 1))));
                for (int entrada_CONT_NÚM_8f7753a1 = número - 1; entrada_CONT_NÚM_8f7753a1 > 0; entrada_CONT_NÚM_8f7753a1--) SMS_byte(ficheiro, 0x80 | ((ponto_de_código >> (6 * (entrada_CONT_NÚM_8f7753a1 - 1))) & 63));
            }
        }
        FicheirosMemória.Fechar(ficheiro);
    }
    static void ajudaDoHangul() {
        EntradaSaídaDoTerminal.Escrita("F9 ou Shift+Space ativa a escrita em português.\n");
        EntradaSaídaDoTerminal.Escrita("  [PT] keyboard; [EN] ASCII\n");
        EntradaSaídaDoTerminal.Escrita("  ; → ç\n");
        EntradaSaídaDoTerminal.Escrita("  F9: EN ↔ Português | Ctrl+Shift+V: UTF-8\n");
        EntradaSaídaDoTerminal.Escrita("  Ctrl+Shift+U: Unicode hex → Enter | Right Alt: AltGr\n");
        EntradaSaídaDoTerminal.Escrita("  help input | vi: i ... Esc :wq | Ctrl+Shift+T: + terminal\n");
    }
    static int caminhoDoExemplo(String Nome) {
        int byte_CONT_NÚM = 0;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Nome.length(); Loop_ÍNDICE++) { int ponto_de_código = Nome.charAt(Loop_ÍNDICE); if (ponto_de_código >= 0xd800 && ponto_de_código <= 0xdfff) return -22; byte_CONT_NÚM += ponto_de_código < 128 ? 1 : ponto_de_código < 2048 ? 2 : 3; }
        int valorProcessado = FicheirosMemória.caminho_START(byte_CONT_NÚM); if (valorProcessado < 0) return valorProcessado;
        int cargo_ÍNDICE = 0;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < Nome.length(); Loop_ÍNDICE++) {
            int ponto_de_código = Nome.charAt(Loop_ÍNDICE);
            if (ponto_de_código < 128) FicheirosMemória.caminho_byte(cargo_ÍNDICE++, ponto_de_código);
            else if (ponto_de_código < 2048) { FicheirosMemória.caminho_byte(cargo_ÍNDICE++, 0xc0 | (ponto_de_código >> 6)); FicheirosMemória.caminho_byte(cargo_ÍNDICE++, 0x80 | (ponto_de_código & 63)); }
            else { FicheirosMemória.caminho_byte(cargo_ÍNDICE++, 0xe0 | (ponto_de_código >> 12)); FicheirosMemória.caminho_byte(cargo_ÍNDICE++, 0x80 | ((ponto_de_código >> 6) & 63)); FicheirosMemória.caminho_byte(cargo_ÍNDICE++, 0x80 | (ponto_de_código & 63)); }
        }
        return 0;
    }
    static int pastaDeExemplos(String Nome) {
        int valorProcessado = caminhoDoExemplo(Nome); if (valorProcessado < 0) return valorProcessado;
        valorProcessado = FicheirosMemória.Criar_Diretório(); return valorProcessado == -17 ? 0 : valorProcessado;
    }
    static int arquivoDeExemplo(String Nome, String dados) {
        int valorProcessado = caminhoDoExemplo(Nome); if (valorProcessado < 0) return valorProcessado;
        int ficheiro = FicheirosMemória.Abrir(193); if (ficheiro == -17) return 0; if (ficheiro < 0) return ficheiro;
        for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < dados.length(); Loop_ÍNDICE += 2) {
            valorProcessado = FicheirosMemória.Escrita(ficheiro, valor_hexadecimal(dados.charAt(Loop_ÍNDICE)) * 16 + valor_hexadecimal(dados.charAt(Loop_ÍNDICE + 1)));
            if (valorProcessado < 0) { FicheirosMemória.Fechar(ficheiro); return valorProcessado; }
        }
        return FicheirosMemória.Fechar(ficheiro);
    }
    static void mostrar_ajuda() {
        Sistema_ferramenta.mostrar_ajuda();
        EntradaSaídaDoTerminal.Escrita("sshd / SSH start|stop|status: SSH :22 (user, 장치별 senha_VALOR)\n");
        EntradaSaídaDoTerminal.Escrita("vncd / remoto_visor start|stop|status: VNC :5900 (장치별 senha_VALOR)\n");
        EntradaSaídaDoTerminal.Escrita("SSH는 기존 콘솔 공유. RDP 서버는 아직 지원하지 않습니다.\n");
        EntradaSaídaDoTerminal.Escrita("help info pwd cd ls mkdir rmdir touch cp mv rm cat edit vi echo clear\n");
        EntradaSaídaDoTerminal.Escrita("wc grep head tail tee env export unset history sh source true false exit\n");
        EntradaSaídaDoTerminal.Escrita("Syntax: quotes, backslash, $NAME ${NAME} $? ; && || | < > >>\n");
        EntradaSaídaDoTerminal.Escrita("terminal / F12: GUI terminal; arrows/history/Tab; pipes <= 16384 bytes\n");
        EntradaSaídaDoTerminal.Escrita("valorDoCanto + ladoEsquerdo 버튼 arrastar_VALOR: terminal Tamanho alterar_VALOR; terminal size: COL_VALOR/LIN_VALOR\n");
        EntradaSaídaDoTerminal.Escrita("Ctrl+Shift+T: new terminal (max 4); F6: switch; drag title / X: close\n");
        EntradaSaídaDoTerminal.Escrita("vi FILE: i to insert; Esc then :wq to save and quit\n");
        EntradaSaídaDoTerminal.Escrita("load FILE | hex FILE | run FILE [ARGS] | ./FILE [ARGS] (ELF header, no suffix needed)\n");
        EntradaSaídaDoTerminal.Escrita("run --linux FILE [ARGS]: limited static ARM64 Linux syscall ABI\n");
        EntradaSaídaDoTerminal.Escrita("javac FILE.java | java CLASS [ARGS] (jkoros Java subset, not OpenJDK)\n");
        EntradaSaídaDoTerminal.Escrita("java -jar FILE.jar | ./FILE.jar [ARGS] (JVM subset)\n");
        EntradaSaídaDoTerminal.Escrita("jaot FILE.class|FILE.jar -o FILE.elf (static Java subset to native ARM64)\n");
        EntradaSaídaDoTerminal.Escrita("cc FILE.c -o FILE.elf | ftpd start|stop|status (TCP/SLIP)\n");
        EntradaSaídaDoTerminal.Escrita("python FILE.py | python -c 'CODE' (MicroPython)\n");
        EntradaSaídaDoTerminal.Escrita("pip install NAME[==VERSION] | pip list | pip uninstall NAME\n");
        EntradaSaídaDoTerminal.Escrita("pip: MicroPython fonte_árvore instalar_VALOR; host --network --pip valorNecessário; /lib는 RAM\n");
        EntradaSaídaDoTerminal.Escrita("gui | run cpp | net test | tasks | selftest | samples\n");
        EntradaSaídaDoTerminal.Escrita("C: guest TinyCC; C++: host SDK. RAM files disappear on reboot.\n");
        EntradaSaídaDoTerminal.Escrita("/example/java /example/c /example/python: examples ready at boot\n");
        EntradaSaídaDoTerminal.Escrita("example java|c|python: restore missing examples (keeps existing files)\n");
        ajudaDoHangul();
    }
    static void terminal(boolean houveComutação) {
        if (houveComutação && Quadro.terminal(2) != 0) { Quadro.terminal(0); EntradaSaídaDoTerminal.Escrita("TERMINAL CLOSED\n"); }
        else if (Quadro.terminal(1) < 0) erro(-19);
        else EntradaSaídaDoTerminal.Escrita("TERMINAL READY — Português terminal\nhelp: commands; F12: close; PgUp/PgDn: scroll\n");
    }
    static void comando() {
        if (token_CONT_NÚM == 0) return;
        if (Sistema_ferramenta.Executar_comando()) return;
        if (textoDeIgualdade(0,"sshd") || textoDeIgualdade(0,"SSH") || textoDeIgualdade(0,"vncd") || textoDeIgualdade(0,"remoto_visor")) {
            int Tipo_VALOR=textoDeIgualdade(0,"vncd")||textoDeIgualdade(0,"remoto_visor")?1:0;
            int Acção=textoDeIgualdade(1,"start")||textoDeIgualdade(1,"iniciar")?1:textoDeIgualdade(1,"stop")||textoDeIgualdade(1,"Parar")?0:2;
            int Estado_VALOR=Quadro.sombreamento(Tipo_VALOR,Acção);
            if(Estado_VALOR<0)erro(Estado_VALOR);else EntradaSaídaDoTerminal.Escrita(Quadro.sombreamento(Tipo_VALOR,2)>0?"RUNNING\n":"STOPPED\n");return;
        }
        if (textoDeIgualdade(0, "help") || textoDeIgualdade(0, "h")) { if (textoDeIgualdade(1, "ko") || textoDeIgualdade(1, "input")) ajudaDoHangul(); else mostrar_ajuda(); }
        else if (textoDeIgualdade(0, "info") || textoDeIgualdade(0, "i")) Núcleo.msinfo32_exe();
        else if (textoDeIgualdade(0, "pwd")) { FicheirosMemória.em_dia_gravar(); EntradaSaídaDoTerminal.Caracteres(10); }
        else if (textoDeIgualdade(0, "cd")) {
            int valorProcessado;
            if (token_CONT_NÚM == 1) { FicheirosMemória.caminho_START(1); valorProcessado = FicheirosMemória.caminho_byte(0, '/'); } else valorProcessado = token_CONT_NÚM == 2 ? caminho(1) : -22;
            if (valorProcessado >= 0) valorProcessado = FicheirosMemória.alterar_Diretório(); if (valorProcessado < 0) erro(valorProcessado);
        }
        else if (textoDeIgualdade(0, "ls") || textoDeIgualdade(0, "f")) {
            int argumento_ÍNDICE = textoDeIgualdade(1, "-l") ? 2 : 1, valorProcessado;
            if (token_CONT_NÚM == argumento_ÍNDICE) { FicheirosMemória.caminho_START(1); valorProcessado = FicheirosMemória.caminho_byte(0, '.'); } else valorProcessado = token_CONT_NÚM == argumento_ÍNDICE + 1 ? caminho(argumento_ÍNDICE) : -22;
            if (valorProcessado >= 0) valorProcessado = FicheirosMemória.entradasDoCaminho(); if (valorProcessado < 0) erro(valorProcessado);
        }
        else if (textoDeIgualdade(0, "mkdir") || textoDeIgualdade(0, "rmdir") || textoDeIgualdade(0, "touch")) shell_Ferramentas.Arquivo_cargo(textoDeIgualdade(0, "mkdir") ? "mkdir" : textoDeIgualdade(0, "rmdir") ? "rmdir" : "touch");
        else if (textoDeIgualdade(0, "cp") || textoDeIgualdade(0, "mv")) shell_Ferramentas.copiar_VALOR(textoDeIgualdade(0, "mv"));
        else if (textoDeIgualdade(0, "cat")) shell_Ferramentas.Exibir_VALOR();
        else if (textoDeIgualdade(0, "wc")) shell_Ferramentas.valorDaContagem();
        else if (textoDeIgualdade(0, "grep")) shell_Ferramentas.PROCURAR_entrada();
        else if (textoDeIgualdade(0, "head") || textoDeIgualdade(0, "tail")) shell_Ferramentas.HEAD_VALOR(textoDeIgualdade(0, "tail"));
        else if (textoDeIgualdade(0, "tee")) shell_Ferramentas.gravar_Juntos();
        else if (textoDeIgualdade(0, "env")) shell_sintaxe.mostrar_ambiente();
        else if (textoDeIgualdade(0, "export") || textoDeIgualdade(0, "unset")) {
            if (token_CONT_NÚM == 1) shell_sintaxe.mostrar_ambiente();
            for (int Loop_ÍNDICE = 1; Loop_ÍNDICE < token_CONT_NÚM; Loop_ÍNDICE++) { int valorProcessado = shell_sintaxe.ambiente_Configurações(Loop_ÍNDICE, textoDeIgualdade(0, "unset")); if (valorProcessado != 0) { resultado = valorProcessado; EntradaSaídaDoTerminal.Escrita("comando analisar_VALOR: variável_VALOR 이름이 잘못되었거나 예약된 이름이거나 ambiente 공간이 가득 찼습니다\n"); } }
        }
        else if (textoDeIgualdade(0, "sh") || textoDeIgualdade(0, "source")) shell_sintaxe.Executar_Arquivo();
        else if (textoDeIgualdade(0, "true")) resultado = 0;
        else if (textoDeIgualdade(0, "false")) resultado = 1;
        else if (textoDeIgualdade(0, "history")) editor_de_linha.mostrar_LOG();
        else if (textoDeIgualdade(0, "exit")) {
            if (shell_sintaxe.valorDaProfundidade > 0) { resultado = token_CONT_NÚM == 1 ? shell_sintaxe.Estado_VALOR : shell_Ferramentas.dígito_VALOR(1); if (resultado < 0 || resultado > 255) resultado = 2; shell_sintaxe.script_encerrar = true; }
            else if (Quadro.terminal(2) != 0) terminal(true);
            else EntradaSaídaDoTerminal.Escrita("Use Ctrl+A then X to stop QEMU.\n");
        }
        else if (textoDeIgualdade(0, "edit")) Editar_VALOR();
        else if (textoDeIgualdade(0, "load") || textoDeIgualdade(0, "hex")) entradaSaídaBinária(textoDeIgualdade(0, "load"));
        else if (textoDeIgualdade(0, "rm")) {
            if (token_CONT_NÚM < 2) { resultado = 2; EntradaSaídaDoTerminal.Escrita("사용법: rm ficheiro...\n"); }
            for (int Loop_ÍNDICE = 1; Loop_ÍNDICE < token_CONT_NÚM; Loop_ÍNDICE++) { int valorProcessado = caminho(Loop_ÍNDICE); if (valorProcessado == 0) valorProcessado = FicheirosMemória.apagar_entrada(); if (valorProcessado < 0) erro(valorProcessado); }
        }
        else if (textoDeIgualdade(0, "echo")) {
            int START_cargo = textoDeIgualdade(1, "-n") ? 2 : 1;
            for (int primeirosDados = START_cargo; primeirosDados < token_CONT_NÚM; primeirosDados++) { if (primeirosDados > START_cargo) EntradaSaídaDoTerminal.Caracteres(32); for (int Loop_ÍNDICE = 0; Loop_ÍNDICE < duração_VALOR[primeirosDados]; Loop_ÍNDICE++) Quadro.escreverNaPortaSérie(token_VALOR[pontoInicial[primeirosDados] + Loop_ÍNDICE]); }
            if (START_cargo == 1) EntradaSaídaDoTerminal.Caracteres(10);
        }
        else if (textoDeIgualdade(0, "clear")) EntradaSaídaDoTerminal.Escrita("\u001b[2J\u001b[H");
        else if (textoDeIgualdade(0, "javac") || textoDeIgualdade(0, "java") || textoDeIgualdade(0, "python") || textoDeIgualdade(0, "pip")) {
            int valorProcessado = textoDeIgualdade(0, "pip") ? PYTHON_grupo() : ferramentas(textoDeIgualdade(0, "javac") ? 10 : textoDeIgualdade(0, "java") ? 11 : 12); resultado = valorProcessado == -1005 ? -1005 : valorProcessado < 0 ? 126 : valorProcessado;
            if (valorProcessado != -1005 && !shell_sintaxe.emConexão) { EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); }
        }
        else if (textoDeIgualdade(0, "vi")) { int valorProcessado = ferramentas(13); resultado = valorProcessado == -1005 ? -1005 : valorProcessado < 0 ? 126 : valorProcessado; }
        else if (textoDeIgualdade(0, "cc") || textoDeIgualdade(0, "tcc")) { int valorProcessado = ferramentas(15); resultado = valorProcessado < 0 ? 126 : valorProcessado; if (!shell_sintaxe.emConexão) { EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); } }
        else if (textoDeIgualdade(0, "jaot")) { int valorProcessado = ferramentas(16); resultado = valorProcessado < 0 ? 126 : valorProcessado; if (!shell_sintaxe.emConexão) { EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); } }
        else if (textoDeIgualdade(0, "terminal")) {
            if (textoDeIgualdade(1, "size")) { int Tamanho = Quadro.terminal(13); EntradaSaídaDoTerminal.Escrita("TERMINAL SIZE "); EntradaSaídaDoTerminal.número(Tamanho & 65535); EntradaSaídaDoTerminal.Caracteres('x'); EntradaSaídaDoTerminal.número(Tamanho >>> 16); EntradaSaídaDoTerminal.Caracteres(10); }
            else terminal(false);
        }
        else if (textoDeIgualdade(0, "gui") || textoDeIgualdade(0, "v")) { Quadro.terminal(9); desktop.Executar_comando(); }
        else if (textoDeIgualdade(0, "c")) Núcleo.teste_C();
        else if (textoDeIgualdade(0, "tasks") || textoDeIgualdade(0, "t")) Núcleo.teste_Tasks();
        else if (textoDeIgualdade(0, "g")) Núcleo.tela();
        else if (textoDeIgualdade(0, "selftest") || textoDeIgualdade(0, "u")) Núcleo.testarProgramasDoUsuário();
        else if (textoDeIgualdade(0, "e") || (textoDeIgualdade(0, "run") && textoDeIgualdade(1, "cpp"))) {
            int valorProcessado = Quadro.executar_usuário_app(0); if (valorProcessado == 0) EntradaSaídaDoTerminal.Escrita("ELF DEMO PASS\n"); else erro(valorProcessado);
        }
        else if (textoDeIgualdade(0, "run")) { int valorProcessado = textoDeIgualdade(1, "--linux") ? ferramenta_entrada(-2, 2) : ferramentas(-1); resultado = valorProcessado == -1005 ? -1005 : valorProcessado < 0 ? 126 : valorProcessado; if (valorProcessado != -1005 && !shell_sintaxe.emConexão) { EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); } }
        else if (textoDeIgualdade(0, "n") || (textoDeIgualdade(0, "net") && textoDeIgualdade(1, "test"))) Núcleo.teste_Rede();
        else if (textoDeIgualdade(0, "ftpd")) {
            if (textoDeIgualdade(1, "start")) { int valorProcessado = Quadro.transferência_de_arquivo_serviço(1); if (valorProcessado < 0) erro(valorProcessado); else { EntradaSaídaDoTerminal.Escrita("FTP listening "); Sistema_ferramenta.gravar_email(Quadro.rede_Status(0,0)); EntradaSaídaDoTerminal.Escrita(":21 (SLIP / anonymous / RAM)\n"); } }
            else if (textoDeIgualdade(1, "stop")) { Quadro.transferência_de_arquivo_serviço(0); EntradaSaídaDoTerminal.Escrita("FTP stopped\n"); }
            else EntradaSaídaDoTerminal.Escrita(Quadro.transferência_de_arquivo_serviço(2) != 0 ? "FTP running\n" : "FTP stopped; ftpd start | stop | status\n");
        }
        else if (textoDeIgualdade(0, "samples")) { grupo.Preparar(); EntradaSaídaDoTerminal.Escrita("SAMPLES READY (existing files kept)\n"); }
        else if (textoDeIgualdade(0, "example")) {
            int Idioma = textoDeIgualdade(1, "java") ? 0 : textoDeIgualdade(1, "c") ? 1 : textoDeIgualdade(1, "python") ? 2 : -1;
            if (token_CONT_NÚM != 2 || Idioma < 0) EntradaSaídaDoTerminal.Escrita("example java|c|python: saídaTexto, ficheiro, 네트워크, 그래픽, Java Swing Janela Exemplos\n");
            else { int valorProcessado = PacoteDeExemplos.instalar_VALOR(Idioma); if (valorProcessado < 0) { erro(valorProcessado); if (valorProcessado == -28) EntradaSaídaDoTerminal.Escrita("RAM full: remove unused files, then retry example\n"); } else EntradaSaídaDoTerminal.Escrita("EXAMPLES READY /example (existing files kept)\n"); }
        }
        else {
            int formato_VALOR = execução_formato();
            if (formato_VALOR == 1 || formato_VALOR == 2) {
                int valorProcessado = ferramenta_entrada(formato_VALOR == 1 ? -1 : 14, 0); resultado = valorProcessado == -1005 ? -1005 : valorProcessado < 0 ? 126 : valorProcessado;
                if (valorProcessado != -1005 && !shell_sintaxe.emConexão) { EntradaSaídaDoTerminal.Escrita("exit "); EntradaSaídaDoTerminal.número(valorProcessado); EntradaSaídaDoTerminal.Caracteres(10); }
            } else if (formato_VALOR == 0) { resultado = 126; EntradaSaídaDoTerminal.Escrita("실행할 número 없습니다: ELF 또는 JAR 머리부가 필요합니다\n"); }
            else { resultado = 127; EntradaSaídaDoTerminal.Escrita("Unknown command. help: commands\n"); }
        }
    }
    public static void Executar_comando() {
        grupo.Preparar();
        for (int Idioma = 0; Idioma < 3; Idioma++) { int valorProcessado = PacoteDeExemplos.instalar_VALOR(Idioma); if (valorProcessado < 0) erro(valorProcessado); }
        mostrar_ajuda();
        while (true) {
            janela_sessão.Processo_VALOR_entrada(); if (janela_sessão.CV_execução()) continue;
            if (!janela_sessão.lerContinuação) EntradaSaídaDoTerminal.Escrita("jkoros-native> "); editor_de_linha.linha_de_comando = true; Quadro.remoto_aguarde(1); int Tamanho = ler_linha_de_entrada(); Quadro.remoto_aguarde(0); editor_de_linha.linha_de_comando = false;
            if (Tamanho == -3) continue;
            if (Tamanho == -2) EntradaSaídaDoTerminal.Escrita("comando analisar_VALOR: 명령줄이 너무 깁니다\n");
            if (Tamanho >= 0) { shell_sintaxe.script_encerrar = false; shell_sintaxe.Executar_comando(linha_de_entrada, 0, Tamanho, 0); } else shell_sintaxe.Estado_VALOR = 130;
            Quadro.encerrar_remoto_comando(shell_sintaxe.Estado_VALOR);
            editor_de_linha.Tamanho = editor_de_linha.cursor_VALOR = editor_de_linha.START_janela = 0;
        }
    }
}
