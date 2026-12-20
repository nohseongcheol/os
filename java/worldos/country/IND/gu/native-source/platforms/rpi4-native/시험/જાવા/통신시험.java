// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import ગુજરાતી.자체.문자;
import ગુજરાતી.자체.સંદેશાવ્યવહાર;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = સંદેશાવ્યવહાર.ખોલો(9431), બેક_મૂલ્ય = સંદેશાવ્યવહાર.ખોલો(9432);
        try {
            સંદેશાવ્યવહાર.મોકલો(앞, 9432, "જાવા UDP 한글😀"); System.out.println(સંદેશાવ્યવહાર.받기(બેક_મૂલ્ય));
            byte[] સ્રોત = 문자.부호화("회신"); 앞.send(new DatagramPacket(સ્રોત, સ્રોત.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); બેક_મૂલ્ય.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(બેક_મૂલ્ય.getLocalPort());
            બેક_મૂલ્ય.setSoTimeout(10);
            try { બેક_મૂલ્ય.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 સમય_મૂલ્ય 초과"); }
            બેક_મૂલ્ય.close();
            try { બેક_મૂલ્ય.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 સંદેશાવ્યવહાર"); }
        } finally { 앞.close(); બેક_મૂલ્ય.close(); }
    }
}
