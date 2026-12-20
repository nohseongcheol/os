// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import java.net.*;
import java.io.*;
import java.nio.file.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class 통합시험 {
    interface Talvoud { long Lenn(); }
    static class 부모 { protected long Talvoud = 42; }
    static class 자식 extends 부모 implements Talvoud { public long Lenn() { return Talvoud; } }
    private static void 확인(boolean Diferadenn, String Anv) {
        if (!Diferadenn) throw new AssertionError(Anv);
        System.out.println("PASS " + Anv);
    }
    public static void main(String[] Arventennoù) throws Exception {
        String Testenn = "한글 日本語 العربية हिन्दी 😀";
        Path 저장 = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Restr.Skrivañ(저장, Testenn);
        확인(Restr.Lenn(저장).equals(Testenn), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Talvoud 객체 = new 자식();
        확인(객체.Lenn() == 42 && (long)자식.class.getMethod("Lenn").invoke(객체) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Sammad = new AtomicInteger();
        Thread 가닥 = 작업.Seveniñ_2("한글 가닥", () -> Sammad.set(123));
        작업.기다리기(가닥);
        확인(Sammad.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket servijer = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Kiez = servijer.accept()) {
                    BufferedReader Lenn = new BufferedReader(new InputStreamReader(Kiez.getInputStream()));
                    String 줄;
                    while ((줄 = Lenn.readLine()) != null && !줄.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(Testenn);
                    Kiez.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Kiez.getOutputStream().write(본문);
                } catch (IOException Fazi) { throw new UncheckedIOException(Fazi); }
            });
            확인(Kehentiñ.가져오기(URI.create("http://127.0.0.1:" + servijer.getLocalPort()), Duration.ofSeconds(30)).body().equals(Testenn), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (Arventennoù.length > 0 && Arventennoù[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font nodrezh = new Font("Dialog", Font.PLAIN, 18);
                확인(nodrezh.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(nodrezh.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(Testenn);
                글상자.setFont(nodrezh);
                JFrame Prenestr = Skramm.Prenestr("그래픽 검증", 글상자, 800, 240);
                BufferedImage Tresadenn = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Tresadenn.createGraphics();
                Prenestr.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Tresadenn, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException Fazi) { throw new UncheckedIOException(Fazi); }
                Prenestr.dispose();
                확인(글상자.getText().equals(Testenn), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
