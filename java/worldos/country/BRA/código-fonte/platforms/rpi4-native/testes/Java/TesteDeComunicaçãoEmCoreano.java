// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Português.nativo.*;

/** 동일 바이트코드를 OpenJDK와 nativo JVM에서 실행하는 comunicação 계약 testes. */
public class TesteDeComunicaçãoEmCoreano {
    public static void main(String[] argumentos) throws E_S_exceção {
        porta_de_recepção porta_VALOR = conexão_transporte.abrirReceptor(0);
        conexão convidado_VALOR = conexão_transporte.Abrir("127.0.0.1", porta_VALOR.número_da_porta());
        conexão proprietário_identificador = porta_VALOR.receber();
        convidado_VALOR.TEMPOLIMITE(200); proprietário_identificador.TEMPOLIMITE(200);
        Verificações.exigirCondição(convidado_VALOR.conexãoEstabelecida() && !convidado_VALOR.TI_fechado(), "Ligar Estado_VALOR");
        Verificações.exigirCondição(proprietário_identificador.número_da_porta() == convidado_VALOR.local_número_da_porta(), "par_VALOR número_da_porta");
        Verificações.exigirCondição(convidado_VALOR.número_da_porta() == proprietário_identificador.local_número_da_porta(), "local_Scope número_da_porta");
        fluxo_de_entrada entrada_VALOR = proprietário_identificador.entrada_VALOR(); fluxo_de_saída saída_página = convidado_VALOR.saídaTexto();
        byte[] email = Caracteres.codificar("한글 fluxo_VALOR");
        saída_página.Escrita(email, 0, email.length); saída_página.emitirValor();
        byte[] RECEBER_SMS = new byte[email.length];
        int leitura_CONT_NÚM = 0;
        while (leitura_CONT_NÚM < RECEBER_SMS.length) {
            int leituraAdicional = entrada_VALOR.Leitura(RECEBER_SMS, leitura_CONT_NÚM, RECEBER_SMS.length - leitura_CONT_NÚM);
            Verificações.exigirCondição(leituraAdicional > 0, "예상하지 않은 ficheiro extremidadeFinal"); leitura_CONT_NÚM += leituraAdicional;
        }
        Verificações.exigirCondição(Caracteres.textoDeIgualdade(Caracteres.descriptografar_dados(RECEBER_SMS), "한글 fluxo_VALOR"), "subparte 읽기와 Escrita");
        saída_página.Escrita(new byte[] {17, 18});
        byte[] lerInteiroDe16Bits = new byte[2];
        int primeiraLeitura = entrada_VALOR.Leitura(lerInteiroDe16Bits);
        Verificações.exigirCondição(primeiraLeitura > 0 && lerInteiroDe16Bits[0] == 17, "MATRIZ_VALOR Leitura");
        if (primeiraLeitura == 1) lerInteiroDe16Bits[1] = (byte)entrada_VALOR.Leitura();
        Verificações.exigirCondição(lerInteiroDe16Bits[1] == 18, "valorDoResto Leitura");
        proprietário_identificador.saídaTexto().Escrita(255);
        Verificações.exigirCondição(convidado_VALOR.entrada_VALOR().Leitura() == 255, "Codificação_VALOR 없는 한 byte_VALOR");
        saída_página.Fechar();
        Verificações.exigirCondição(convidado_VALOR.TI_fechado() && entrada_VALOR.Leitura() == -1, "닫기와 ficheiro extremidadeFinal");
        entrada_VALOR.Fechar(); Verificações.exigirCondição(proprietário_identificador.TI_fechado(), "entrada_VALOR fluxo_VALOR Fechar");
        convidado_VALOR.Fechar(); proprietário_identificador.Fechar();
        porta_VALOR.TEMPOLIMITE(15);
        boolean execução_TEMPOLIMITE = false;
        try { porta_VALOR.receber(); } catch (aguarde_TEMPOLIMITE_exceção erroEsperado) { execução_TEMPOLIMITE = true; }
        Verificações.exigirCondição(execução_TEMPOLIMITE, "receber_VALOR TEMPOLIMITE");
        porta_VALOR.Fechar(); Verificações.exigirCondição(porta_VALOR.TI_fechado(), "porta_de_recepção Fechar");
        datagrama_Canal extremidadeReceptora = datagrama_Canal.Abrir(0), extremidadeEmissora = datagrama_Canal.Abrir(0);
        extremidadeReceptora.TEMPOLIMITE(200);
        extremidadeEmissora.enviar("127.0.0.1", extremidadeReceptora.número_da_porta(), "datagrama 한글");
        Verificações.exigirCondição(Caracteres.textoDeIgualdade(extremidadeReceptora.receber(), "datagrama 한글"), "datagrama 송수신");
        extremidadeEmissora.Fechar(); extremidadeReceptora.Fechar();
        Verificações.exigirCondição(extremidadeEmissora.TI_fechado() && extremidadeReceptora.TI_fechado(), "datagrama Fechar");
        saídaTexto.gravar_linha("Português comunicação verificar: Ligar datagrama fluxo_VALOR execução_TEMPOLIMITE Fechar");
    }
}
