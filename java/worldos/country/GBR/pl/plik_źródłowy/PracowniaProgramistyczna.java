// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_pl;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import javax.swing.*;

/** WorldOS project-owned source. Standard Java API names are preserved. */
public final class PracowniaProgramistyczna {
    private final JFrame Okno = new JFrame();
    private final JTextArea plik_źródłowy = new JTextArea();
    private final JTextArea pozycja_wyjścia = new JTextArea();
    private final JTextField ścieżka_2 = new JTextField("plik_źródłowy.java", 26);
    private final JTextField Nazwa = new JTextField("plik_źródłowy", 15);
    private final JTextField argumenty = new JTextField(25);
    private final Properties komunikatyInterfejsu = new Properties();
    private final Path ścieżka = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService wykonawcaZadańWTle = Executors.newSingleThreadExecutor();
    private volatile Process Proces;

    private String Etykieta(String Klucz) {
        return komunikatyInterfejsu.getProperty(Klucz, Klucz);
    }

    private void dodaj_na_końcu_listy(String tekst) {
        SwingUtilities.invokeLater(() -> {
            pozycja_wyjścia.append(tekst);
            pozycja_wyjścia.setCaretPosition(pozycja_wyjścia.getDocument().getLength());
        });
    }

    private void błąd(Exception wyjątek) {
        dodaj_na_końcu_listy(Etykieta("error") + ": " + wyjątek.toString() + "\n");
    }

    private void przycisk(JPanel panelSterowania, String Klucz, Runnable Akcja) {
        JButton przycisk = new JButton(Etykieta(Klucz));
        przycisk.addActionListener(Wydarzenie -> Akcja.run());
        panelSterowania.add(przycisk);
    }

    private void Obciążenie() {
        try {
            plik_źródłowy.setText(Files.readString(ścieżka.resolve(ścieżka_2.getText()), StandardCharsets.UTF_8));
            plik_źródłowy.setCaretPosition(0);
        } catch (Exception wyjątek) { błąd(wyjątek); }
    }

    private boolean Zapisz() {
        try {
            Path nazwa_pliku = ścieżka.resolve(ścieżka_2.getText()).normalize();
            Files.createDirectories(nazwa_pliku.getParent());
            Files.writeString(nazwa_pliku, plik_źródłowy.getText(), StandardCharsets.UTF_8);
            dodaj_na_końcu_listy(Etykieta("save") + ": " + nazwa_pliku + "\n");
            return true;
        } catch (Exception wyjątek) { błąd(wyjątek); return false; }
    }

    private int Uruchom(List<String> polecenie) throws Exception {
        Proces = new ProcessBuilder(polecenie).directory(ścieżka.toFile()).redirectErrorStream(true).start();
        try (BufferedReader czytnikTekstu = new BufferedReader(new InputStreamReader(Proces.getInputStream(), StandardCharsets.UTF_8))) {
            String wiersz_wejścia;
            while ((wiersz_wejścia = czytnikTekstu.readLine()) != null) dodaj_na_końcu_listy(wiersz_wejścia + "\n");
        }
        int WYNIK = Proces.waitFor();
        Proces = null;
        dodaj_na_końcu_listy(Etykieta("result") + ": " + WYNIK + "\n");
        return WYNIK;
    }

    private void kompilujKodŹródłowy(boolean Uruchom_2) {
        if (!Zapisz()) return;
        String nazwa_pliku = ścieżka.resolve(ścieżka_2.getText()).toString();
        String Klasa = Nazwa.getText().trim();
        String tekst = argumenty.getText();
        wykonawcaZadańWTle.submit(() -> {
            try {
                Files.createDirectories(ścieżka.resolve("classes"));
                int WYNIK = Uruchom(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ścieżka.resolve("classes").toString(), nazwa_pliku));
                if (Uruchom_2 && WYNIK == 0) {
                    List<String> polecenie = new ArrayList<>(Arrays.asList("java", "-cp", ścieżka.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klasa));
                    StreamTokenizer analizatorArgumentów = new StreamTokenizer(new StringReader(tekst));
                    analizatorArgumentów.resetSyntax(); analizatorArgumentów.wordChars(33, 65535); analizatorArgumentów.whitespaceChars(0, 32);
                    analizatorArgumentów.quoteChar('"'); analizatorArgumentów.quoteChar('\'');
                    while (analizatorArgumentów.nextToken() != StreamTokenizer.TT_EOF) polecenie.add(analizatorArgumentów.sval);
                    Uruchom(polecenie);
                }
            } catch (Exception wyjątek) { błąd(wyjątek); }
        });
    }

    private void Zatrzymaj() {
        Process bieżąca_pozycja = Proces;
        if (bieżąca_pozycja != null) {
            bieżąca_pozycja.descendants().forEach(ProcessHandle::destroyForcibly);
            bieżąca_pozycja.destroyForcibly();
        }
    }

    private void interpretator_poleceń() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ścieżka.toFile()).start(); }
        catch (Exception wyjątek) { błąd(wyjątek); }
    }

    private void wybierz() {
        JFileChooser oknoWyboruPliku = new JFileChooser(ścieżka.toFile());
        if (oknoWyboruPliku.showOpenDialog(Okno) == JFileChooser.APPROVE_OPTION) {
            ścieżka_2.setText(oknoWyboruPliku.getSelectedFile().getAbsolutePath());
            Obciążenie();
        }
    }

    private void przygotujOkno() {
        try (Reader czytnikTekstu = new InputStreamReader(PracowniaProgramistyczna.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            komunikatyInterfejsu.load(czytnikTekstu);
            Files.createDirectories(ścieżka);
        } catch (Exception wyjątek) { throw new IllegalStateException(wyjątek); }
        Okno.setTitle(Etykieta("workspace") + " · WorldOS " + Etykieta("identity"));
        Okno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Okno.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Wydarzenie) {
                Zatrzymaj(); wykonawcaZadańWTle.shutdownNow(); System.exit(0);
            }
        });
        plik_źródłowy.setFont(new Font("Monospaced", Font.PLAIN, 17));
        plik_źródłowy.setTabSize(4);
        pozycja_wyjścia.setFont(new Font("Monospaced", Font.PLAIN, 14));
        pozycja_wyjścia.setEditable(false);
        JPanel panelSterowania = new JPanel(new GridLayout(0, 1));
        JPanel nazwa_pliku = new JPanel(new FlowLayout(FlowLayout.LEADING));
        nazwa_pliku.add(new JLabel(Etykieta("file"))); nazwa_pliku.add(ścieżka_2);
        panelSterowania.add(nazwa_pliku);
        JPanel Pasek_narzędziowy = new JPanel(new FlowLayout(FlowLayout.LEADING));
        przycisk(Pasek_narzędziowy, "open", () -> wybierz());
        przycisk(Pasek_narzędziowy, "save", () -> Zapisz());
        przycisk(Pasek_narzędziowy, "compile", () -> kompilujKodŹródłowy(false));
        przycisk(Pasek_narzędziowy, "run", () -> kompilujKodŹródłowy(true));
        przycisk(Pasek_narzędziowy, "stop", () -> Zatrzymaj());
        przycisk(Pasek_narzędziowy, "terminal", () -> interpretator_poleceń());
        panelSterowania.add(Pasek_narzędziowy);
        JPanel Ustawienia = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ustawienia.add(new JLabel(Etykieta("class"))); Ustawienia.add(Nazwa);
        Ustawienia.add(new JLabel(Etykieta("arguments"))); Ustawienia.add(argumenty);
        panelSterowania.add(Ustawienia);
        JSplitPane panelDzielony = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(plik_źródłowy), new JScrollPane(pozycja_wyjścia));
        panelDzielony.setResizeWeight(0.72);
        Okno.add(panelSterowania, BorderLayout.NORTH);
        Okno.add(panelDzielony, BorderLayout.CENTER);
        panelSterowania.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etykieta("locale"))));
        panelDzielony.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        plik_źródłowy.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        pozycja_wyjścia.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Rozmiar = Toolkit.getDefaultToolkit().getScreenSize();
        Okno.setSize(Math.min(1240, Rozmiar.width - 40), Math.min(760, Rozmiar.height - 60));
        Okno.setLocationRelativeTo(null);
        Okno.setVisible(true);
        Obciążenie();
        panelDzielony.setDividerLocation(0.72);
        dodaj_na_końcu_listy("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        dodaj_na_końcu_listy(Etykieta("help") + "\n");
    }

    public static void main(String[] argumenty) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new PracowniaProgramistyczna().przygotujOkno());
    }
}
