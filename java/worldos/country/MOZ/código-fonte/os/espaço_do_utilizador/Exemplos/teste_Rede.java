// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class teste_Rede {
    public static int iniciar() {
        int primeiroOrdinal = espaço_do_utilizador.abrir_rede(45000);
        if (primeiroOrdinal < 0) { espaço_do_utilizador.Escrita("NETWORK UNAVAILABLE\n"); return 3; }
        int[] dados = new int[8];
        boolean valorDaPassagem = espaço_do_utilizador.abrir_rede(45000) == -98
            && espaço_do_utilizador.receber_dados(primeiroOrdinal, dados, 0) == -11
            && espaço_do_utilizador.receber_dados(primeiroOrdinal, dados, 50) == -110
            && espaço_do_utilizador.receber_dados(primeiroOrdinal, dados, 3000) == -22
            && espaço_do_utilizador.enviar_dados(primeiroOrdinal, 0x0a000202, 9, dados, 9) == -90
            && espaço_do_utilizador.receber_dados(primeiroOrdinal, null, 0) == -14
            && espaço_do_utilizador.Close_rede(primeiroOrdinal) == 0 && espaço_do_utilizador.Close_rede(primeiroOrdinal) == -9;
        espaço_do_utilizador.Escrita(valorDaPassagem ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return valorDaPassagem ? 0 : 1;
    }
}
