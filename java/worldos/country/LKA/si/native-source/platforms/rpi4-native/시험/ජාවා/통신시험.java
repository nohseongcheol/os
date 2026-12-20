// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.සන්නිවේදනය;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = සන්නිවේදනය.විවෘත_කරන්න(9431), ආපසු_අගය = සන්නිවේදනය.විවෘත_කරන්න(9432);
        try {
            සන්නිවේදනය.ඊමේල්(앞, 9432, "ජාවා UDP 한글😀"); System.out.println(සන්නිවේදනය.받기(ආපසු_අගය));
            byte[] මූලය = 문자.부호화("회신"); 앞.send(new DatagramPacket(මූලය, මූලය.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); ආපසු_අගය.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(ආපසු_අගය.getLocalPort());
            ආපසු_අගය.setSoTimeout(10);
            try { ආපසු_අගය.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 කල 초과"); }
            ආපසු_අගය.close();
            try { ආපසු_අගය.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 සන්නිවේදනය"); }
        } finally { 앞.close(); ආපසු_අගය.close(); }
    }
}
