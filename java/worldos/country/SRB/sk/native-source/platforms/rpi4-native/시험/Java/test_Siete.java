// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import Slovenský.vlastné.문자;
import Slovenský.vlastné.Komunikácia;
public class test_Siete {
    public static void main(String[] args) throws Exception {
        DatagramSocket predný_VALUE = Komunikácia.Otvoriť(9431), BACK_VALUE = Komunikácia.Otvoriť(9432);
        try {
            Komunikácia.odoslať(predný_VALUE, 9432, "Java UDP 한글😀"); System.out.println(Komunikácia.dostať(BACK_VALUE));
            byte[] ZDROJ = 문자.kódovať("회신"); predný_VALUE.send(new DatagramPacket(ZDROJ, ZDROJ.length, InetAddress.getByName("localhost"), 9432));
            byte[] RECEIVED_VALUE = new byte[32]; DatagramPacket datagram = new DatagramPacket(RECEIVED_VALUE, RECEIVED_VALUE.length); BACK_VALUE.receive(datagram);
            System.out.println(datagram.getLength()); System.out.println(datagram.getPort()); System.out.println(datagram.getAddress().getHostAddress());
            System.out.println(BACK_VALUE.getLocalPort());
            BACK_VALUE.setSoTimeout(10);
            try { BACK_VALUE.receive(datagram); } catch (SocketTimeoutException e) { System.out.println("dostať_VALUE čas_VALUE 초과"); }
            BACK_VALUE.close();
            try { BACK_VALUE.receive(datagram); } catch (java.io.IOException e) { System.out.println("닫힌 Komunikácia"); }
        } finally { predný_VALUE.close(); BACK_VALUE.close(); }
    }
}
