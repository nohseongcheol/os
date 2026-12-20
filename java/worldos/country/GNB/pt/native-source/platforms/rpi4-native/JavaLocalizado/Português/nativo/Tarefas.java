// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;
/** Tarefas thread_VALOR: 하나의 Executar_comando fluxo_VALOR. nativo JVM 안에서 comando 수를 기준으로 번갈아 실행한다. */
public final class Tarefas {
    private Tarefas() {}
    public static tarefaSegundoPlano iniciar(TarefaExecutável Tarefa_Ação) { tarefaSegundoPlano thread_VALOR = new tarefaSegundoPlano(Tarefa_Ação); thread_VALOR.START_Tarefa(); return thread_VALOR; }
    public static void aguardarConclusão(tarefaSegundoPlano thread_VALOR) throws ExceçãoDeEsperaInterrompida { thread_VALOR.aguardarConclusão(); }
    public static boolean estáVivo(tarefaSegundoPlano thread_VALOR) { return thread_VALOR.estáVivo(); }
    public static void LUCRO_Tarefa() { tarefaSegundoPlano.LUCRO_Tarefa(); }
}
