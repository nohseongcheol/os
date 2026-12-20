// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class contatore_VALORE {
    int numero;
    synchronized void sommaOperandi() { int frontale_VALORE = numero; Thread.yield(); numero = frontale_VALORE + 1; }
}
class task_Action implements Runnable {
    contatore_VALORE contatore_fonti; task_Action(contatore_VALORE contatore_fonti) { this.contatore_fonti = contatore_fonti; }
    public void run() { for (int i = 0; i < 20; i++) contatore_fonti.sommaOperandi(); }
}
class thread_VALORE extends Thread { public void run() { synchronized (verificaThread.blocco_VALORE_978a15a5) { verificaThread.èCompletato = 1; } } }
public class verificaThread {
    static Object blocco_VALORE_978a15a5 = new Object(); static int èCompletato;
    public static void main(String[] a) throws Exception {
        contatore_VALORE contatore_fonti = new contatore_VALORE(); Thread uno = new Thread(new task_Action(contatore_fonti)); Thread due = new Thread(new task_Action(contatore_fonti));
        uno.start(); due.start(); uno.join(); due.join(); System.out.println(contatore_fonti.numero); System.out.println(uno.isAlive());
        thread_VALORE terzoElemento = new thread_VALORE(); terzoElemento.start(); terzoElemento.join(); System.out.println(èCompletato);
        try { uno.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 rifiutare_VALORE"); }
        System.out.println("thread_VALORE èCompletato");
    }
}
