// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_te;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class వ్యవస్థకార్యాలు {
    private వ్యవస్థకార్యాలు() { }
    public static RandomAccessFile తెరువు(String పాత్, String రీతి) throws IOException {
        return new RandomAccessFile(పాత్, రీతి);
    }
    public static int చదువు(RandomAccessFile దస్త్రం, byte[] డేటా) throws IOException {
        return దస్త్రం.read(డేటా);
    }
    public static void వ్రాయుము(RandomAccessFile దస్త్రం, byte[] డేటా) throws IOException {
        దస్త్రం.write(డేటా);
    }
    public static void దస్త్రస్థానాన్నిమార్చు(RandomAccessFile దస్త్రం, long స్థానము) throws IOException {
        దస్త్రం.seek(స్థానము);
    }
    public static void దస్త్రాన్నిసమకాలీకరించు(RandomAccessFile దస్త్రం) throws IOException {
        దస్త్రం.getFD().sync();
    }
    public static void మూసివేయి(RandomAccessFile దస్త్రం) throws IOException {
        దస్త్రం.close();
    }
    public static void తీసివేయు(String పాత్) throws IOException {
        Files.delete(Paths.get(పాత్));
    }
    public static long పరిమాణం(String పాత్) throws IOException {
        return Files.size(Paths.get(పాత్));
    }
    public static Socket కనెక్టుచేయి(String జాల_చిరునామా, int పోర్టు) throws IOException {
        return new Socket(జాల_చిరునామా, పోర్టు);
    }
    public static DatagramSocket డేటాగ్రామ్_సాకెట్_తెరువు(int పోర్టు) throws SocketException {
        return new DatagramSocket(పోర్టు);
    }
    public static Thread థ్రెడ్_ప్రారంభించు(Runnable చర్య) {
        Thread థ్రెడ్_ప్రారంభించు = new Thread(చర్య);
        థ్రెడ్_ప్రారంభించు.start();
        return థ్రెడ్_ప్రారంభించు;
    }
    public static Process అమలుపరుచు(List<String> ఆదేశము) throws IOException {
        return new ProcessBuilder(ఆదేశము).start();
    }
}
