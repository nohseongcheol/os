// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Português.nativo.*;

public class TesteDeExceçõesEmCoreano {
    static void padrão_TEMPOLIMITE() throws java.io.IOException {
        throw new java.net.SocketTimeoutException("원래 exceção");
    }
    public static void main(String[] argumentos) throws E_S_exceção {
        try { throw new aguarde_TEMPOLIMITE_exceção("estado_de_espera extremoFinal"); }
        catch (aguarde_TEMPOLIMITE_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new email_PROC_exceção("Endereço falha_VALOR"); }
        catch (E_S_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoDeFicheiroEmFalta("ficheiro falha_VALOR"); }
        catch (java.io.IOException erro) { saídaTexto.gravar_linha("표준 상위 exceção 호환"); }
        try { padrão_TEMPOLIMITE(); }
        catch (aguarde_TEMPOLIMITE_exceção capturaIncorreta) { saídaTexto.gravar_linha("잘못된 alternativo_nome"); }
        catch (java.io.IOException erroDeOrigem) { saídaTexto.gravar_linha("Português 예외의 독립된 TIPO_área"); }
        try { ficheiro.Leitura("없는한글파일"); }
        catch (ExceçãoDeFicheiroEmFalta erro) { saídaTexto.gravar_linha("ficheiro erro Português CONVERTER_VALOR"); }
        try { Caracteres.analisar_inteiro("숫자가아님"); }
        catch (número_formato_falha erro) { saídaTexto.gravar_linha("dígito_VALOR erro Português CONVERTER_VALOR"); }
        try { Verificações.exigirCondição(false, "Verificações falha_VALOR"); }
        catch (inválido_argumento_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new limites_da_matriz_exceção("recortar falha_VALOR"); }
        catch (ExceçãoDeLimites erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new referência_nula_exceção("빈 Referência"); }
        catch (java.lang.RuntimeException erro) { saídaTexto.gravar_linha("Executar_comando exceção 호환"); }
        try { throw new exceção("직접 정의한 descrição"); }
        catch (exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new thread_Estado_exceção("thread_Estado_exceção"); }
        catch (thread_Estado_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new aguarde_TEMPOLIMITE_exceção("aguarde_TEMPOLIMITE_exceção"); }
        catch (aguarde_TEMPOLIMITE_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoDeEsperaInterrompida("ExceçãoDeEsperaInterrompida"); }
        catch (ExceçãoDeEsperaInterrompida erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoDeÍndiceDaCadeia("ExceçãoDeÍndiceDaCadeia"); }
        catch (ExceçãoDeÍndiceDaCadeia erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new limites_da_matriz_exceção("limites_da_matriz_exceção"); }
        catch (limites_da_matriz_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new MATRIZ_Store_falha("MATRIZ_Store_falha"); }
        catch (MATRIZ_Store_falha erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoDeLimites("ExceçãoDeLimites"); }
        catch (ExceçãoDeLimites erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new referência_nula_exceção("referência_nula_exceção"); }
        catch (referência_nula_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoAritmética("ExceçãoAritmética"); }
        catch (ExceçãoAritmética erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new Estado_exceção("Estado_exceção"); }
        catch (Estado_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new número_formato_falha("número_formato_falha"); }
        catch (número_formato_falha erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new execução_exceção("execução_exceção"); }
        catch (execução_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new exceção("exceção"); }
        catch (exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new negativo_MATRIZ_dimensionar_falha("negativo_MATRIZ_dimensionar_falha"); }
        catch (negativo_MATRIZ_dimensionar_falha erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new E_S_exceção("E_S_exceção"); }
        catch (E_S_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new inválido_argumento_exceção("inválido_argumento_exceção"); }
        catch (inválido_argumento_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new email_PROC_exceção("email_PROC_exceção"); }
        catch (email_PROC_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new comunicação_exceção("comunicação_exceção"); }
        catch (comunicação_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new ExceçãoDeFicheiroEmFalta("ExceçãoDeFicheiroEmFalta"); }
        catch (ExceçãoDeFicheiroEmFalta erro) { saídaTexto.gravar_linha(erro.descrição()); }
        try { throw new TIPO_coerção_exceção("TIPO_coerção_exceção"); }
        catch (TIPO_coerção_exceção erro) { saídaTexto.gravar_linha(erro.descrição()); }
        saídaTexto.gravar_linha("Português exceção Processo_VALOR_entrada estáConcluído");
    }
}
