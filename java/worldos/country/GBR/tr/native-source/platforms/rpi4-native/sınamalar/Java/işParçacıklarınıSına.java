// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class sayaç_değer {
    int sayı;
    synchronized void artı() { int ön_kamera_değer = sayı; Thread.yield(); sayı = ön_kamera_değer + 1; }
}
class Görev_Eylem implements Runnable {
    sayaç_değer sayaç_Başvuru; Görev_Eylem(sayaç_değer sayaç_Başvuru) { this.sayaç_Başvuru = sayaç_Başvuru; }
    public void run() { for (int i = 0; i < 20; i++) sayaç_Başvuru.artı(); }
}
class yazışma_değer extends Thread { public void run() { synchronized (işParçacıklarınıSına.kilit_değer) { işParçacıklarınıSına.tamamMı = 1; } } }
public class işParçacıklarınıSına {
    static Object kilit_değer = new Object(); static int tamamMı;
    public static void main(String[] a) throws Exception {
        sayaç_değer sayaç_Başvuru = new sayaç_değer(); Thread bir = new Thread(new Görev_Eylem(sayaç_Başvuru)); Thread iki = new Thread(new Görev_Eylem(sayaç_Başvuru));
        bir.start(); iki.start(); bir.join(); iki.join(); System.out.println(sayaç_Başvuru.sayı); System.out.println(bir.isAlive());
        yazışma_değer üçüncüÖge = new yazışma_değer(); üçüncüÖge.start(); üçüncüÖge.join(); System.out.println(tamamMı);
        try { bir.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 reddetmek_değer"); }
        System.out.println("yazışma_değer tamamMı");
    }
}
