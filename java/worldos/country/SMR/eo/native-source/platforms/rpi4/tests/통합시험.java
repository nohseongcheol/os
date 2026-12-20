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
    interface Valoro { long Lego(); }
    static class 부모 { protected long Valoro = 42; }
    static class 자식 extends 부모 implements Valoro { public long Lego() { return Valoro; } }
    private static void 확인(boolean Kondiĉo, String Nomo) {
        if (!Kondiĉo) throw new AssertionError(Nomo);
        System.out.println("PASS " + Nomo);
    }
    public static void main(String[] Argumentoj) throws Exception {
        String Teksto = "한글 日本語 العربية हिन्दी 😀";
        Path 저장 = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Dosiero.Skribo(저장, Teksto);
        확인(Dosiero.Lego(저장).equals(Teksto), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Valoro Objekto = new 자식();
        확인(Objekto.Lego() == 42 && (long)자식.class.getMethod("Lego").invoke(Objekto) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Sumo = new AtomicInteger();
        Thread 가닥 = 작업.Ruli("한글 가닥", () -> Sumo.set(123));
        작업.기다리기(가닥);
        확인(Sumo.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Servilo = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Konekt_interfaco = Servilo.accept()) {
                    BufferedReader Lego = new BufferedReader(new InputStreamReader(Konekt_interfaco.getInputStream()));
                    String Linio;
                    while ((Linio = Lego.readLine()) != null && !Linio.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(Teksto);
                    Konekt_interfaco.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Konekt_interfaco.getOutputStream().write(본문);
                } catch (IOException eraro) { throw new UncheckedIOException(eraro); }
            });
            확인(interkomunikiĝo.가져오기(URI.create("http://127.0.0.1:" + Servilo.getLocalPort()), Duration.ofSeconds(30)).body().equals(Teksto), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (Argumentoj.length > 0 && Argumentoj[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font tiparo = new Font("Dialog", Font.PLAIN, 18);
                확인(tiparo.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(tiparo.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(Teksto);
                글상자.setFont(tiparo);
                JFrame Fenestro = ekrano.Fenestro("그래픽 검증", 글상자, 800, 240);
                BufferedImage desegnado = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = desegnado.createGraphics();
                Fenestro.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(desegnado, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException eraro) { throw new UncheckedIOException(eraro); }
                Fenestro.dispose();
                확인(글상자.getText().equals(Teksto), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
