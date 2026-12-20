// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ETH.l_am;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class የፕሮግራም_በይነገጽ {
    private የፕሮግራም_በይነገጽ() { }
    public static RandomAccessFile መክፈቻ(String መተላለፊያ, String የአሠራሩ_ዘዴ) throws IOException {
        return new RandomAccessFile(መተላለፊያ, የአሠራሩ_ዘዴ);
    }
    public static int ማንበቢያ(RandomAccessFile ፋይል, byte[] ውሂብ) throws IOException {
        return ፋይል.read(ውሂብ);
    }
    public static void መጻፊያ(RandomAccessFile ፋይል, byte[] ውሂብ) throws IOException {
        ፋይል.write(ውሂብ);
    }
    public static void የፋይል_ቦታ_ቀይር(RandomAccessFile ፋይል, long አካባቢ) throws IOException {
        ፋይል.seek(አካባቢ);
    }
    public static void የፋይል_ጽሑፍን_በዲስክ_አስቀምጥ(RandomAccessFile ፋይል) throws IOException {
        ፋይል.getFD().sync();
    }
    public static void መዝጊያ(RandomAccessFile ፋይል) throws IOException {
        ፋይል.close();
    }
    public static void ማስወገጃ(String መተላለፊያ) throws IOException {
        Files.delete(Paths.get(መተላለፊያ));
    }
    public static long መጠን(String መተላለፊያ) throws IOException {
        return Files.size(Paths.get(መተላለፊያ));
    }
    public static Socket መገናኛ(String የአውታረመረብ_አድራሻ, int የአውታረመረብ_ወደብ) throws IOException {
        return new Socket(የአውታረመረብ_አድራሻ, የአውታረመረብ_ወደብ);
    }
    public static DatagramSocket የዳታግራም_ሶኬት(int የአውታረመረብ_ወደብ) throws SocketException {
        return new DatagramSocket(የአውታረመረብ_ወደብ);
    }
    public static Thread የአፈጻጸም_ክር(Runnable ተግባር) {
        Thread የአፈጻጸም_ክር = new Thread(ተግባር);
        የአፈጻጸም_ክር.start();
        return የአፈጻጸም_ክር;
    }
    public static Process መፈጸሚያ(List<String> ትእዛዝ) throws IOException {
        return new ProcessBuilder(ትእዛዝ).start();
    }
}
