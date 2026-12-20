// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SGP.l_ml;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class സിസ്റ്റംപ്രവർത്തനങ്ങൾ {
    private സിസ്റ്റംപ്രവർത്തനങ്ങൾ() { }
    public static RandomAccessFile തുറക്കുക(String വഴി, String രീതി) throws IOException {
        return new RandomAccessFile(വഴി, രീതി);
    }
    public static int വായന(RandomAccessFile ഫയല്, byte[] ഡാറ്റാ) throws IOException {
        return ഫയല്.read(ഡാറ്റാ);
    }
    public static void എഴുത്തു്(RandomAccessFile ഫയല്, byte[] ഡാറ്റാ) throws IOException {
        ഫയല്.write(ഡാറ്റാ);
    }
    public static void ഫയൽസ്ഥാനംമാറ്റുക(RandomAccessFile ഫയല്, long സ്ഥാനം) throws IOException {
        ഫയല്.seek(സ്ഥാനം);
    }
    public static void ഫയൽസമന്വയിപ്പിക്കുക(RandomAccessFile ഫയല്) throws IOException {
        ഫയല്.getFD().sync();
    }
    public static void അടയ്ക്കു(RandomAccessFile ഫയല്) throws IOException {
        ഫയല്.close();
    }
    public static void നീക്കം_ചെയ്യുക(String വഴി) throws IOException {
        Files.delete(Paths.get(വഴി));
    }
    public static long വലിപ്പം(String വഴി) throws IOException {
        return Files.size(Paths.get(വഴി));
    }
    public static Socket കണക്ടു്_ചെയ്യുക(String ശൃംഖലാവിലാസം, int പോര്_ട്ട്) throws IOException {
        return new Socket(ശൃംഖലാവിലാസം, പോര്_ട്ട്);
    }
    public static DatagramSocket ഡാറ്റാഗ്രാം_സോക്കറ്റ്_തുറക്കുക(int പോര്_ട്ട്) throws SocketException {
        return new DatagramSocket(പോര്_ട്ട്);
    }
    public static Thread ത്രെഡ്_ആരംഭിക്കുക(Runnable നടപടി) {
        Thread ത്രെഡ്_ആരംഭിക്കുക = new Thread(നടപടി);
        ത്രെഡ്_ആരംഭിക്കുക.start();
        return ത്രെഡ്_ആരംഭിക്കുക;
    }
    public static Process പ്രവര്_ത്തിപ്പിയ്ക്കുക(List<String> ആജ്ഞ) throws IOException {
        return new ProcessBuilder(ആജ്ഞ).start();
    }
}
