// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import العربية.ذاتي.المحارف;
import العربية.ذاتي.الاتصالات;
public class يختبر_شبكات {
    public static void main(String[] args) throws Exception {
        DatagramSocket الكاميرا_الأمامية_قيمة = الاتصالات.فتح(9431), عودة_قيمة = الاتصالات.فتح(9432);
        try {
            الاتصالات.يرسل(الكاميرا_الأمامية_قيمة, 9432, "جافا UDP 한글😀"); System.out.println(الاتصالات.يستلم(عودة_قيمة));
            byte[] مصدر = المحارف.يرمّز("회신"); الكاميرا_الأمامية_قيمة.send(new DatagramPacket(مصدر, مصدر.length, InetAddress.getByName("localhost"), 9432));
            byte[] القيمة_المستلمة = new byte[32]; DatagramPacket رزمةمستقلة = new DatagramPacket(القيمة_المستلمة, القيمة_المستلمة.length); عودة_قيمة.receive(رزمةمستقلة);
            System.out.println(رزمةمستقلة.getLength()); System.out.println(رزمةمستقلة.getPort()); System.out.println(رزمةمستقلة.getAddress().getHostAddress());
            System.out.println(عودة_قيمة.getLocalPort());
            عودة_قيمة.setSoTimeout(10);
            try { عودة_قيمة.receive(رزمةمستقلة); } catch (SocketTimeoutException e) { System.out.println("يستلم_قيمة قيمة_الوقت 초과"); }
            عودة_قيمة.close();
            try { عودة_قيمة.receive(رزمةمستقلة); } catch (java.io.IOException e) { System.out.println("닫힌 الاتصالات"); }
        } finally { الكاميرا_الأمامية_قيمة.close(); عودة_قيمة.close(); }
    }
}
