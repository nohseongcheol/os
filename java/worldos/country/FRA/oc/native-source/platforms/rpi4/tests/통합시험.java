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
    interface Valor { long Lectura(); }
    static class 부모 { protected long Valor = 42; }
    static class 자식 extends 부모 implements Valor { public long Lectura() { return Valor; } }
    private static void 확인(boolean condicion, String Nom) {
        if (!condicion) throw new AssertionError(Nom);
        System.out.println("PASS " + Nom);
    }
    public static void main(String[] 인수) throws Exception {
        String Tèxte = "한글 日本語 العربية हिन्दी 😀";
        Path Sauva = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Fichièr.Escritura(Sauva, Tèxte);
        확인(Fichièr.Lectura(Sauva).equals(Tèxte), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Valor 객체 = new 자식();
        확인(객체.Lectura() == 42 && (long)자식.class.getMethod("Lectura").invoke(객체) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Soma = new AtomicInteger();
        Thread 가닥 = 작업.Executar_2("한글 가닥", () -> Soma.set(123));
        작업.기다리기(가닥);
        확인(Soma.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Servidor = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Socket = Servidor.accept()) {
                    BufferedReader Lectura = new BufferedReader(new InputStreamReader(Socket.getInputStream()));
                    String Linha;
                    while ((Linha = Lectura.readLine()) != null && !Linha.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(Tèxte);
                    Socket.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Socket.getOutputStream().write(본문);
                } catch (IOException ERROR) { throw new UncheckedIOException(ERROR); }
            });
            확인(comunicacion.가져오기(URI.create("http://127.0.0.1:" + Servidor.getLocalPort()), Duration.ofSeconds(30)).body().equals(Tèxte), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (인수.length > 0 && 인수[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font polissa = new Font("Dialog", Font.PLAIN, 18);
                확인(polissa.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(polissa.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(Tèxte);
                글상자.setFont(polissa);
                JFrame Fenèstra = ecran.Fenèstra("그래픽 검증", 글상자, 800, 240);
                BufferedImage Dessenh = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Dessenh.createGraphics();
                Fenèstra.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Dessenh, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException ERROR) { throw new UncheckedIOException(ERROR); }
                Fenèstra.dispose();
                확인(글상자.getText().equals(Tèxte), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
