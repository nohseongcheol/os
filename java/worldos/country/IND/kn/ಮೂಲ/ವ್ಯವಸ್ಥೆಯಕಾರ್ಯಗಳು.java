// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_kn;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ವ್ಯವಸ್ಥೆಯಕಾರ್ಯಗಳು {
    private ವ್ಯವಸ್ಥೆಯಕಾರ್ಯಗಳು() { }
    public static RandomAccessFile ತೆರೆ(String ಮಾರ್ಗ, String ಸ್ಥಿತಿ) throws IOException {
        return new RandomAccessFile(ಮಾರ್ಗ, ಸ್ಥಿತಿ);
    }
    public static int ಓದು(RandomAccessFile ಕಡತ, byte[] ಡೇಟಾ) throws IOException {
        return ಕಡತ.read(ಡೇಟಾ);
    }
    public static void ಬರೆ(RandomAccessFile ಕಡತ, byte[] ಡೇಟಾ) throws IOException {
        ಕಡತ.write(ಡೇಟಾ);
    }
    public static void ಕಡತದಸ್ಥಾನಬದಲಿಸು(RandomAccessFile ಕಡತ, long ಸ್ಥಾನ) throws IOException {
        ಕಡತ.seek(ಸ್ಥಾನ);
    }
    public static void ಕಡತವನ್ನುಸಿಂಕ್ರೊನೈಸ್ಮಾಡು(RandomAccessFile ಕಡತ) throws IOException {
        ಕಡತ.getFD().sync();
    }
    public static void ಮುಚ್ಚು(RandomAccessFile ಕಡತ) throws IOException {
        ಕಡತ.close();
    }
    public static void ತೆಗೆದು_ಹಾಕು(String ಮಾರ್ಗ) throws IOException {
        Files.delete(Paths.get(ಮಾರ್ಗ));
    }
    public static long ಗಾತ್ರ(String ಮಾರ್ಗ) throws IOException {
        return Files.size(Paths.get(ಮಾರ್ಗ));
    }
    public static Socket ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು(String ಜಾಲ_ವಿಳಾಸ, int ಸಂಪರ್ಕಸ್ಥಾನ) throws IOException {
        return new Socket(ಜಾಲ_ವಿಳಾಸ, ಸಂಪರ್ಕಸ್ಥಾನ);
    }
    public static DatagramSocket ಡೇಟಾಗ್ರಾಮ್_ಸಾಕೆಟ್_ತೆರೆ(int ಸಂಪರ್ಕಸ್ಥಾನ) throws SocketException {
        return new DatagramSocket(ಸಂಪರ್ಕಸ್ಥಾನ);
    }
    public static Thread ಥ್ರೆಡ್_ಆರಂಭಿಸು(Runnable ಹಕ್ರಿಯೆ) {
        Thread ಥ್ರೆಡ್_ಆರಂಭಿಸು = new Thread(ಹಕ್ರಿಯೆ);
        ಥ್ರೆಡ್_ಆರಂಭಿಸು.start();
        return ಥ್ರೆಡ್_ಆರಂಭಿಸು;
    }
    public static Process ಚಲಾಯಿಸು(List<String> ಆಜ್ಞೆ) throws IOException {
        return new ProcessBuilder(ಆಜ್ಞೆ).start();
    }
}
