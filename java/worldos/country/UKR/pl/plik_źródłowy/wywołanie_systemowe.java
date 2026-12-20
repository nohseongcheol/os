// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.UKR.l_pl;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class wywołanie_systemowe {
    private wywołanie_systemowe() { }
    public static RandomAccessFile Otwórz(String ścieżka_2, String Tryb) throws IOException {
        return new RandomAccessFile(ścieżka_2, Tryb);
    }
    public static int Odczyt(RandomAccessFile nazwa_pliku, byte[] dane) throws IOException {
        return nazwa_pliku.read(dane);
    }
    public static void Zapis(RandomAccessFile nazwa_pliku, byte[] dane) throws IOException {
        nazwa_pliku.write(dane);
    }
    public static void ustawPozycjęPliku(RandomAccessFile nazwa_pliku, long pozycja) throws IOException {
        nazwa_pliku.seek(pozycja);
    }
    public static void synchronizujPlik(RandomAccessFile nazwa_pliku) throws IOException {
        nazwa_pliku.getFD().sync();
    }
    public static void Zamknięte(RandomAccessFile nazwa_pliku) throws IOException {
        nazwa_pliku.close();
    }
    public static void Usuń(String ścieżka_2) throws IOException {
        Files.delete(Paths.get(ścieżka_2));
    }
    public static long Rozmiar(String ścieżka_2) throws IOException {
        return Files.size(Paths.get(ścieżka_2));
    }
    public static Socket Połącz(String Adres, int numerPortu) throws IOException {
        return new Socket(Adres, numerPortu);
    }
    public static DatagramSocket otwórzGniazdoDatagramowe(int numerPortu) throws SocketException {
        return new DatagramSocket(numerPortu);
    }
    public static Thread uruchomWątek(Runnable Akcja) {
        Thread uruchomWątek = new Thread(Akcja);
        uruchomWątek.start();
        return uruchomWątek;
    }
    public static Process Uruchom(List<String> polecenie) throws IOException {
        return new ProcessBuilder(polecenie).start();
    }
}
