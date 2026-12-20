// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ESP.l_gl;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class OperaciónsDoSistema {
    private OperaciónsDoSistema() { }
    public static RandomAccessFile Abrir(String CAMIÑO, String Modo) throws IOException {
        return new RandomAccessFile(CAMIÑO, Modo);
    }
    public static int Lectura(RandomAccessFile Ficheiro, byte[] datos) throws IOException {
        return Ficheiro.read(datos);
    }
    public static void Escritura(RandomAccessFile Ficheiro, byte[] datos) throws IOException {
        Ficheiro.write(datos);
    }
    public static void fixarPosiciónDoFicheiro(RandomAccessFile Ficheiro, long Posición) throws IOException {
        Ficheiro.seek(Posición);
    }
    public static void sincronizarFicheiro(RandomAccessFile Ficheiro) throws IOException {
        Ficheiro.getFD().sync();
    }
    public static void Pechar(RandomAccessFile Ficheiro) throws IOException {
        Ficheiro.close();
    }
    public static void Retirar(String CAMIÑO) throws IOException {
        Files.delete(Paths.get(CAMIÑO));
    }
    public static long Tamaño(String CAMIÑO) throws IOException {
        return Files.size(Paths.get(CAMIÑO));
    }
    public static Socket Conectar(String enderezoDeRede, int Porto) throws IOException {
        return new Socket(enderezoDeRede, Porto);
    }
    public static DatagramSocket abrirSocketDeDatagramas(int Porto) throws SocketException {
        return new DatagramSocket(Porto);
    }
    public static Thread iniciarFío(Runnable Acción) {
        Thread iniciarFío = new Thread(Acción);
        iniciarFío.start();
        return iniciarFío;
    }
    public static Process Executar(List<String> Orde) throws IOException {
        return new ProcessBuilder(Orde).start();
    }
}
