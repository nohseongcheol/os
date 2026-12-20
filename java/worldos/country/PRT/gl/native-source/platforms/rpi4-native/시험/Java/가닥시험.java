// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void suma() { int frontal_VALOR = 수; Thread.yield(); 수 = frontal_VALOR + 1; }
}
class tarefa_acción implements Runnable {
    셈통 통; tarefa_acción(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.suma(); }
}
class tema_VALOR extends Thread { public void run() { synchronized (가닥시험.bloquear_VALOR) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object bloquear_VALOR = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread un = new Thread(new tarefa_acción(통)); Thread dous = new Thread(new tarefa_acción(통));
        un.start(); dous.start(); un.join(); dous.join(); System.out.println(통.수); System.out.println(un.isAlive());
        tema_VALOR 셋 = new tema_VALOR(); 셋.start(); 셋.join(); System.out.println(완료);
        try { un.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 rexeitar_VALOR_e3ecc00b"); }
        System.out.println("tema_VALOR 완료");
    }
}
