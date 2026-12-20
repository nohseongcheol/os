// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.ୟୋଗାୟୋଗ;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = ୟୋଗାୟୋଗ.ଖୋଲନ୍ତୁ(9431), ପଛ_ମୂଲ୍ୟ = ୟୋଗାୟୋଗ.ଖୋଲନ୍ତୁ(9432);
        try {
            ୟୋଗାୟୋଗ.ପଠାନ୍ତୁ(앞, 9432, "ଜାଭା UDP 한글😀"); System.out.println(ୟୋଗାୟୋଗ.받기(ପଛ_ମୂଲ୍ୟ));
            byte[] ଉତ୍ସ = 문자.부호화("회신"); 앞.send(new DatagramPacket(ଉତ୍ସ, ଉତ୍ସ.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); ପଛ_ମୂଲ୍ୟ.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(ପଛ_ମୂଲ୍ୟ.getLocalPort());
            ପଛ_ମୂଲ୍ୟ.setSoTimeout(10);
            try { ପଛ_ମୂଲ୍ୟ.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 ସମୟ_ମୂଲ୍ୟ 초과"); }
            ପଛ_ମୂଲ୍ୟ.close();
            try { ପଛ_ମୂଲ୍ୟ.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 ୟୋଗାୟୋଗ"); }
        } finally { 앞.close(); ପଛ_ମୂଲ୍ୟ.close(); }
    }
}
