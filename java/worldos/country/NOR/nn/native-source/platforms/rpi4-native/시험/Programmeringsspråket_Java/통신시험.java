// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.kommunikasjon;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = kommunikasjon.Opna(9431), TILBAKE_VALUE = kommunikasjon.Opna(9432);
        try {
            kommunikasjon.sende(앞, 9432, "Programmeringsspråket_Java UDP 한글😀"); System.out.println(kommunikasjon.받기(TILBAKE_VALUE));
            byte[] KJELDE = 문자.부호화("회신"); 앞.send(new DatagramPacket(KJELDE, KJELDE.length, InetAddress.getByName("localhost"), 9432));
            byte[] RECEIVED_VALUE = new byte[32]; DatagramPacket 전문 = new DatagramPacket(RECEIVED_VALUE, RECEIVED_VALUE.length); TILBAKE_VALUE.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(TILBAKE_VALUE.getLocalPort());
            TILBAKE_VALUE.setSoTimeout(10);
            try { TILBAKE_VALUE.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 TIME_VALUE 초과"); }
            TILBAKE_VALUE.close();
            try { TILBAKE_VALUE.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 kommunikasjon"); }
        } finally { 앞.close(); TILBAKE_VALUE.close(); }
    }
}
