// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LAO.l_lo;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ການເຮັດວຽກຂອງລະບົບ {
    private ການເຮັດວຽກຂອງລະບົບ() { }
    public static RandomAccessFile ເປີດໄຟລ໌(String ເສັ້ນທາງໄຟລ໌, String ຮູບແບບເປີດໄຟລ໌) throws IOException {
        return new RandomAccessFile(ເສັ້ນທາງໄຟລ໌, ຮູບແບບເປີດໄຟລ໌);
    }
    public static int ອ່ານໄບຕ໌(RandomAccessFile ໄຟລ໌, byte[] ຂໍ້ມູນ) throws IOException {
        return ໄຟລ໌.read(ຂໍ້ມູນ);
    }
    public static void ຂຽນ(RandomAccessFile ໄຟລ໌, byte[] ຂໍ້ມູນ) throws IOException {
        ໄຟລ໌.write(ຂໍ້ມູນ);
    }
    public static void ຍ້າຍຕຳແໜ່ງໃນໄຟລ໌(RandomAccessFile ໄຟລ໌, long ຕຳແໜ່ງໃນໄຟລ໌) throws IOException {
        ໄຟລ໌.seek(ຕຳແໜ່ງໃນໄຟລ໌);
    }
    public static void ບັນທຶກຂໍ້ມູນລົງດິສກ໌(RandomAccessFile ໄຟລ໌) throws IOException {
        ໄຟລ໌.getFD().sync();
    }
    public static void ປິດ(RandomAccessFile ໄຟລ໌) throws IOException {
        ໄຟລ໌.close();
    }
    public static void ລຶບໄຟລ໌(String ເສັ້ນທາງໄຟລ໌) throws IOException {
        Files.delete(Paths.get(ເສັ້ນທາງໄຟລ໌));
    }
    public static long ຂະໜາດໄຟລ໌(String ເສັ້ນທາງໄຟລ໌) throws IOException {
        return Files.size(Paths.get(ເສັ້ນທາງໄຟລ໌));
    }
    public static Socket ເຊື່ອມຕໍ່(String ທີ່ຢູ່ເຄືອຂ່າຍ, int ເລກພອດ) throws IOException {
        return new Socket(ທີ່ຢູ່ເຄືອຂ່າຍ, ເລກພອດ);
    }
    public static DatagramSocket ເປີດຊັອກເກັດດາຕາແກຣມ(int ເລກພອດ) throws SocketException {
        return new DatagramSocket(ເລກພອດ);
    }
    public static Thread ເລີ່ມເທຣດ(Runnable ການກະທຳ) {
        Thread ເລີ່ມເທຣດ = new Thread(ການກະທຳ);
        ເລີ່ມເທຣດ.start();
        return ເລີ່ມເທຣດ;
    }
    public static Process ເຮັດຕາມຄຳສັ່ງ(List<String> ຄໍາສັ່ງ_1f12b8e2) throws IOException {
        return new ProcessBuilder(ຄໍາສັ່ງ_1f12b8e2).start();
    }
}
