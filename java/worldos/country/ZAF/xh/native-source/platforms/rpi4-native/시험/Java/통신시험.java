// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import isiXhosa.자체.문자;
import isiXhosa.자체.Unxibelelwano;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = Unxibelelwano.Vula(9431), Emva_ixabiso = Unxibelelwano.Vula(9432);
        try {
            Unxibelelwano.thumela(앞, 9432, "Java UDP 한글😀"); System.out.println(Unxibelelwano.받기(Emva_ixabiso));
            byte[] UMTHOMBO = 문자.부호화("회신"); 앞.send(new DatagramPacket(UMTHOMBO, UMTHOMBO.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); Emva_ixabiso.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(Emva_ixabiso.getLocalPort());
            Emva_ixabiso.setSoTimeout(10);
            try { Emva_ixabiso.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 ixesha 초과"); }
            Emva_ixabiso.close();
            try { Emva_ixabiso.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 Unxibelelwano"); }
        } finally { 앞.close(); Emva_ixabiso.close(); }
    }
}
