// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class ᏗᏎᎯᎯ_ᏧᎬᏩᎶᏗᏯ {
    int ᏎᏍᏗ;
    synchronized void ᎤᏓᎨᏓ_ᎧᏁᏉᎩ_ᎤᏙᏪᎸ() { int 앞 = ᏎᏍᏗ; Thread.yield(); ᏎᏍᏗ = 앞 + 1; }
}
class ᏯᏛᏁᏗ_ᎠᏛᏁᎵᏓ implements Runnable {
    ᏗᏎᎯᎯ_ᏧᎬᏩᎶᏗᏯ 통; ᏯᏛᏁᏗ_ᎠᏛᏁᎵᏓ(ᏗᏎᎯᎯ_ᏧᎬᏩᎶᏗᏯ 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.ᎤᏓᎨᏓ_ᎧᏁᏉᎩ_ᎤᏙᏪᎸ(); }
}
class ᎪᏪᎵ_ᏕᎦᏅᏃᏛᎢ_ᏧᎬᏩᎶᏗᏯ extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        ᏗᏎᎯᎯ_ᏧᎬᏩᎶᏗᏯ 통 = new ᏗᏎᎯᎯ_ᏧᎬᏩᎶᏗᏯ(); Thread ᏌᏊᎢ = new Thread(new ᏯᏛᏁᏗ_ᎠᏛᏁᎵᏓ(통)); Thread ᏔᎵ = new Thread(new ᏯᏛᏁᏗ_ᎠᏛᏁᎵᏓ(통));
        ᏌᏊᎢ.start(); ᏔᎵ.start(); ᏌᏊᎢ.join(); ᏔᎵ.join(); System.out.println(통.ᏎᏍᏗ); System.out.println(ᏌᏊᎢ.isAlive());
        ᎪᏪᎵ_ᏕᎦᏅᏃᏛᎢ_ᏧᎬᏩᎶᏗᏯ 셋 = new ᎪᏪᎵ_ᏕᎦᏅᏃᏛᎢ_ᏧᎬᏩᎶᏗᏯ(); 셋.start(); 셋.join(); System.out.println(완료);
        try { ᏌᏊᎢ.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("ᎪᏪᎵ_ᏕᎦᏅᏃᏛᎢ_ᏧᎬᏩᎶᏗᏯ 완료");
    }
}
