// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.კომუნიკაცია;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = კომუნიკაცია.გახსნა(9431), უკან_მნიშვნელობა = კომუნიკაცია.გახსნა(9432);
        try {
            კომუნიკაცია.გაგზავნა(앞, 9432, "ჯავა UDP 한글😀"); System.out.println(კომუნიკაცია.받기(უკან_მნიშვნელობა));
            byte[] წყარო = 문자.부호화("회신"); 앞.send(new DatagramPacket(წყარო, წყარო.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); უკან_მნიშვნელობა.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(უკან_მნიშვნელობა.getLocalPort());
            უკან_მნიშვნელობა.setSoTimeout(10);
            try { უკან_მნიშვნელობა.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 დრო_მნიშვნელობა 초과"); }
            უკან_მნიშვნელობა.close();
            try { უკან_მნიშვნელობა.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 კომუნიკაცია"); }
        } finally { 앞.close(); უკან_მნიშვნელობა.close(); }
    }
}
