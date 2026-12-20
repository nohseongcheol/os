// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class contador_VALOR {
    int número;
    synchronized void somarOperandos() { int câmera_frontal_VALOR = número; Thread.yield(); número = câmera_frontal_VALOR + 1; }
}
class Tarefa_Ação implements Runnable {
    contador_VALOR contador_Referência; Tarefa_Ação(contador_VALOR contador_Referência) { this.contador_Referência = contador_Referência; }
    public void run() { for (int i = 0; i < 20; i++) contador_Referência.somarOperandos(); }
}
class thread_VALOR extends Thread { public void run() { synchronized (testarThreads.bloquear_VALOR) { testarThreads.estáConcluído = 1; } } }
public class testarThreads {
    static Object bloquear_VALOR = new Object(); static int estáConcluído;
    public static void main(String[] a) throws Exception {
        contador_VALOR contador_Referência = new contador_VALOR(); Thread valorUm = new Thread(new Tarefa_Ação(contador_Referência)); Thread valorDois = new Thread(new Tarefa_Ação(contador_Referência));
        valorUm.start(); valorDois.start(); valorUm.join(); valorDois.join(); System.out.println(contador_Referência.número); System.out.println(valorUm.isAlive());
        thread_VALOR terceiroElemento = new thread_VALOR(); terceiroElemento.start(); terceiroElemento.join(); System.out.println(estáConcluído);
        try { valorUm.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 rejeitar_VALOR"); }
        System.out.println("thread_VALOR estáConcluído");
    }
}
