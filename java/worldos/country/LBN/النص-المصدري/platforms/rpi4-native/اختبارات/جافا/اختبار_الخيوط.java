// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class عدّاد_قيمة {
    int رقم;
    synchronized void جمع_القيم() { int الكاميرا_الأمامية_قيمة = رقم; Thread.yield(); رقم = الكاميرا_الأمامية_قيمة + 1; }
}
class مهمة_إجراء implements Runnable {
    عدّاد_قيمة عدّاد_مرجع; مهمة_إجراء(عدّاد_قيمة عدّاد_مرجع) { this.عدّاد_مرجع = عدّاد_مرجع; }
    public void run() { for (int i = 0; i < 20; i++) عدّاد_مرجع.جمع_القيم(); }
}
class محادثة_قيمة extends Thread { public void run() { synchronized (اختبار_الخيوط.قفل_قيمة) { اختبار_الخيوط.مكتمل = 1; } } }
public class اختبار_الخيوط {
    static Object قفل_قيمة = new Object(); static int مكتمل;
    public static void main(String[] a) throws Exception {
        عدّاد_قيمة عدّاد_مرجع = new عدّاد_قيمة(); Thread واحد = new Thread(new مهمة_إجراء(عدّاد_مرجع)); Thread اثنان = new Thread(new مهمة_إجراء(عدّاد_مرجع));
        واحد.start(); اثنان.start(); واحد.join(); اثنان.join(); System.out.println(عدّاد_مرجع.رقم); System.out.println(واحد.isAlive());
        محادثة_قيمة العنصر_الثالث = new محادثة_قيمة(); العنصر_الثالث.start(); العنصر_الثالث.join(); System.out.println(مكتمل);
        try { واحد.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 يرفض_قيمة"); }
        System.out.println("محادثة_قيمة مكتمل");
    }
}
