// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class ተቃራኒ_እሴት {
    int ቁጥር;
    synchronized void ወፍራም_የመደመር_ምልክት() { int ፊት_እሴት = ቁጥር; Thread.yield(); ቁጥር = ፊት_እሴት + 1; }
}
class ተግባር_ምክር implements Runnable {
    ተቃራኒ_እሴት ተቃራኒ_ማጣቀሻ; ተግባር_ምክር(ተቃራኒ_እሴት ተቃራኒ_ማጣቀሻ) { this.ተቃራኒ_ማጣቀሻ = ተቃራኒ_ማጣቀሻ; }
    public void run() { for (int i = 0; i < 20; i++) ተቃራኒ_ማጣቀሻ.ወፍራም_የመደመር_ምልክት(); }
}
class ክር_እሴት extends Thread { public void run() { synchronized (가닥시험.መቆለፊያ) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object መቆለፊያ = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        ተቃራኒ_እሴት ተቃራኒ_ማጣቀሻ = new ተቃራኒ_እሴት(); Thread አንድ = new Thread(new ተግባር_ምክር(ተቃራኒ_ማጣቀሻ)); Thread ሁለት = new Thread(new ተግባር_ምክር(ተቃራኒ_ማጣቀሻ));
        አንድ.start(); ሁለት.start(); አንድ.join(); ሁለት.join(); System.out.println(ተቃራኒ_ማጣቀሻ.ቁጥር); System.out.println(አንድ.isAlive());
        ክር_እሴት 셋 = new ክር_እሴት(); 셋.start(); 셋.join(); System.out.println(완료);
        try { አንድ.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 አትቀበል_እሴት"); }
        System.out.println("ክር_እሴት 완료");
    }
}
