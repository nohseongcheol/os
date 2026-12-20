// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BIH.l_bs;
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
public final class ProgramerskaRadionica {
    private final JFrame prozor = new JFrame();
    private final JTextArea IZVOR = new JTextArea();
    private final JTextArea Ispis = new JTextArea();
    private final JTextField Putanja = new JTextField("IZVOR.java", 26);
    private final JTextField Naziv = new JTextField("IZVOR", 15);
    private final JTextField Argumenti = new JTextField(25);
    private final Properties poruke = new Properties();
    private final Path Direktorij = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService pozadinskiRadnik = Executors.newSingleThreadExecutor();
    private volatile Process proces;

    private String Oznaka(String Ključ) {
        return poruke.getProperty(Ključ, Ključ);
    }

    private void dodajNaKraj(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            Ispis.append(Tekst);
            Ispis.setCaretPosition(Ispis.getDocument().getLength());
        });
    }

    private void GRESKA(Exception izuzetak) {
        dodajNaKraj(Oznaka("error") + ": " + izuzetak.toString() + "\n");
    }

    private void dugme(JPanel Ploča, String Ključ, Runnable radnja) {
        JButton dugme = new JButton(Oznaka(Ključ));
        dugme.addActionListener(događaj -> radnja.run());
        Ploča.add(dugme);
    }

    private void Opterećenje() {
        try {
            IZVOR.setText(Files.readString(Direktorij.resolve(Putanja.getText()), StandardCharsets.UTF_8));
            IZVOR.setCaretPosition(0);
        } catch (Exception izuzetak) { GRESKA(izuzetak); }
    }

    private boolean Snimi() {
        try {
            Path Fajl = Direktorij.resolve(Putanja.getText()).normalize();
            Files.createDirectories(Fajl.getParent());
            Files.writeString(Fajl, IZVOR.getText(), StandardCharsets.UTF_8);
            dodajNaKraj(Oznaka("save") + ": " + Fajl + "\n");
            return true;
        } catch (Exception izuzetak) { GRESKA(izuzetak); return false; }
    }

    private int Izvrši(List<String> Naredba) throws Exception {
        proces = new ProcessBuilder(Naredba).directory(Direktorij.toFile()).redirectErrorStream(true).start();
        try (BufferedReader čitačRedova = new BufferedReader(new InputStreamReader(proces.getInputStream(), StandardCharsets.UTF_8))) {
            String Linija;
            while ((Linija = čitačRedova.readLine()) != null) dodajNaKraj(Linija + "\n");
        }
        int izlazniStatus = proces.waitFor();
        proces = null;
        dodajNaKraj(Oznaka("result") + ": " + izlazniStatus + "\n");
        return izlazniStatus;
    }

    private void prevediIzvorniKod(boolean Pokreni) {
        if (!Snimi()) return;
        String Fajl = Direktorij.resolve(Putanja.getText()).toString();
        String klasa = Naziv.getText().trim();
        String Tekst = Argumenti.getText();
        pozadinskiRadnik.submit(() -> {
            try {
                Files.createDirectories(Direktorij.resolve("classes"));
                int izlazniStatus = Izvrši(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Direktorij.resolve("classes").toString(), Fajl));
                if (Pokreni && izlazniStatus == 0) {
                    List<String> Naredba = new ArrayList<>(Arrays.asList("java", "-cp", Direktorij.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", klasa));
                    StreamTokenizer analizatorArgumenata = new StreamTokenizer(new StringReader(Tekst));
                    analizatorArgumenata.resetSyntax(); analizatorArgumenata.wordChars(33, 65535); analizatorArgumenata.whitespaceChars(0, 32);
                    analizatorArgumenata.quoteChar('"'); analizatorArgumenata.quoteChar('\'');
                    while (analizatorArgumenata.nextToken() != StreamTokenizer.TT_EOF) Naredba.add(analizatorArgumenata.sval);
                    Izvrši(Naredba);
                }
            } catch (Exception izuzetak) { GRESKA(izuzetak); }
        });
    }

    private void Zaustavi() {
        Process trenutniProces = proces;
        if (trenutniProces != null) {
            trenutniProces.descendants().forEach(ProcessHandle::destroyForcibly);
            trenutniProces.destroyForcibly();
        }
    }

    private void komandniTerminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Direktorij.toFile()).start(); }
        catch (Exception izuzetak) { GRESKA(izuzetak); }
    }

    private void Izaberite_datoteku() {
        JFileChooser biračDatoteka = new JFileChooser(Direktorij.toFile());
        if (biračDatoteka.showOpenDialog(prozor) == JFileChooser.APPROVE_OPTION) {
            Putanja.setText(biračDatoteka.getSelectedFile().getAbsolutePath());
            Opterećenje();
        }
    }

    private void inicijalizirati() {
        try (Reader čitačRedova = new InputStreamReader(ProgramerskaRadionica.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            poruke.load(čitačRedova);
            Files.createDirectories(Direktorij);
        } catch (Exception izuzetak) { throw new IllegalStateException(izuzetak); }
        prozor.setTitle(Oznaka("workspace") + " · WorldOS " + Oznaka("identity"));
        prozor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        prozor.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent događaj) {
                Zaustavi(); pozadinskiRadnik.shutdownNow(); System.exit(0);
            }
        });
        IZVOR.setFont(new Font("Monospaced", Font.PLAIN, 17));
        IZVOR.setTabSize(4);
        Ispis.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Ispis.setEditable(false);
        JPanel Ploča = new JPanel(new GridLayout(0, 1));
        JPanel Fajl = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fajl.add(new JLabel(Oznaka("file"))); Fajl.add(Putanja);
        Ploča.add(Fajl);
        JPanel Alatna_traka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        dugme(Alatna_traka, "open", () -> Izaberite_datoteku());
        dugme(Alatna_traka, "save", () -> Snimi());
        dugme(Alatna_traka, "compile", () -> prevediIzvorniKod(false));
        dugme(Alatna_traka, "run", () -> prevediIzvorniKod(true));
        dugme(Alatna_traka, "stop", () -> Zaustavi());
        dugme(Alatna_traka, "terminal", () -> komandniTerminal());
        Ploča.add(Alatna_traka);
        JPanel Postavke = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Postavke.add(new JLabel(Oznaka("class"))); Postavke.add(Naziv);
        Postavke.add(new JLabel(Oznaka("arguments"))); Postavke.add(Argumenti);
        Ploča.add(Postavke);
        JSplitPane podijeljenoOkno = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(IZVOR), new JScrollPane(Ispis));
        podijeljenoOkno.setResizeWeight(0.72);
        prozor.add(Ploča, BorderLayout.NORTH);
        prozor.add(podijeljenoOkno, BorderLayout.CENTER);
        Ploča.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Oznaka("locale"))));
        podijeljenoOkno.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        IZVOR.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Ispis.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Veličina = Toolkit.getDefaultToolkit().getScreenSize();
        prozor.setSize(Math.min(1240, Veličina.width - 40), Math.min(760, Veličina.height - 60));
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
        Opterećenje();
        podijeljenoOkno.setDividerLocation(0.72);
        dodajNaKraj("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        dodajNaKraj(Oznaka("help") + "\n");
    }

    public static void main(String[] Argumenti) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramerskaRadionica().inicijalizirati());
    }
}
