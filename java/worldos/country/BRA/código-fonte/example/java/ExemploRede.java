// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Português.nativo.conexão;
import Português.nativo.ArgumentosDeExecução;
import Português.nativo.datagrama_Canal;
import Português.nativo.Caracteres;
import Português.nativo.saídaTexto;
import Português.nativo.Verificações;
import Português.nativo.fluxo_de_entrada;
import Português.nativo.E_S_exceção;

public class ExemploRede {
    public static void iniciar() throws E_S_exceção {
        // host: python3 ferramentas/예제되돌림.py --tcp-port 9000 --udp-port 9001
        conexão Ligar = conexão.Abrir("10.0.2.2", Caracteres.analisar_inteiro(ArgumentosDeExecução.texto(0)));
        try {
            Ligar.TEMPOLIMITE(700);
            byte[] email = Caracteres.codificar("JAVA TCP Português\n");
            Ligar.saídaTexto().Escrita(email);
            fluxo_de_entrada entrada_VALOR = Ligar.entrada_VALOR();
            for (int número = 0; número < Caracteres.byte_CONT_NÚM(email); número++) {
                Verificações.exigirCondição(entrada_VALOR.Leitura() == (email[número] & 255), "TCP resposta 불일치");
            }
        } finally { Ligar.Fechar(); }
        datagrama_Canal empresa = datagrama_Canal.Abrir(0);
        try {
            empresa.TEMPOLIMITE(700);
            empresa.enviar("10.0.2.2", Caracteres.analisar_inteiro(ArgumentosDeExecução.texto(1)), "JAVA UDP Português");
            Verificações.exigirCondição(Caracteres.textoDeIgualdade(empresa.receber(), "JAVA UDP Português"), "UDP resposta 불일치");
        } finally { empresa.Fechar(); }
        saídaTexto.gravar_linha("JAVA 네트워크 verificar: TCP UDP Português");
    }
}
