// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.통신;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = 통신.Ṣi(9431), Padà_sẹ́yìn_iye = 통신.Ṣi(9432);
        try {
            통신.í_meèlì(앞, 9432, "Java UDP 한글😀"); System.out.println(통신.받기(Padà_sẹ́yìn_iye));
            byte[] orísun = 문자.부호화("회신"); 앞.send(new DatagramPacket(orísun, orísun.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); Padà_sẹ́yìn_iye.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(Padà_sẹ́yìn_iye.getLocalPort());
            Padà_sẹ́yìn_iye.setSoTimeout(10);
            try { Padà_sẹ́yìn_iye.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 ìgbà 초과"); }
            Padà_sẹ́yìn_iye.close();
            try { Padà_sẹ́yìn_iye.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 통신"); }
        } finally { 앞.close(); Padà_sẹ́yìn_iye.close(); }
    }
}
