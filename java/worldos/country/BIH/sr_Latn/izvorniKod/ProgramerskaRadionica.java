// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BIH.l_sr_Latn;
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
    private final JTextArea izvorniKod = new JTextArea();
    private final JTextArea izlazPrograma = new JTextArea();
    private final JTextField putanja = new JTextField("izvorniKod.java", 26);
    private final JTextField Naziv = new JTextField("izvorniKod", 15);
    private final JTextField argumentiPrograma = new JTextField(25);
    private final Properties porukeSučelja = new Properties();
    private final Path direktorijumDatoteka = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService radnaNit = Executors.newSingleThreadExecutor();
    private volatile Process pokrenutiProces;

    private String Natpis(String ključPoruke) {
        return porukeSučelja.getProperty(ključPoruke, ključPoruke);
    }

    private void dopišiNaIzlaz(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            izlazPrograma.append(Tekst);
            izlazPrograma.setCaretPosition(izlazPrograma.getDocument().getLength());
        });
    }

    private void greška(Exception izuzetak) {
        dopišiNaIzlaz(Natpis("error") + ": " + izuzetak.toString() + "\n");
    }

    private void taster(JPanel upravljačkaTabla, String ključPoruke, Runnable Radnja) {
        JButton taster = new JButton(Natpis(ključPoruke));
        taster.addActionListener(događajSučelja -> Radnja.run());
        upravljačkaTabla.add(taster);
    }

    private void učitajIzvorniKod() {
        try {
            izvorniKod.setText(Files.readString(direktorijumDatoteka.resolve(putanja.getText()), StandardCharsets.UTF_8));
            izvorniKod.setCaretPosition(0);
        } catch (Exception izuzetak) { greška(izuzetak); }
    }

    private boolean Sačuvaj() {
        try {
            Path Datoteka = direktorijumDatoteka.resolve(putanja.getText()).normalize();
            Files.createDirectories(Datoteka.getParent());
            Files.writeString(Datoteka, izvorniKod.getText(), StandardCharsets.UTF_8);
            dopišiNaIzlaz(Natpis("save") + ": " + Datoteka + "\n");
            return true;
        } catch (Exception izuzetak) { greška(izuzetak); return false; }
    }

    private int izvršiProces(List<String> komanda) throws Exception {
        pokrenutiProces = new ProcessBuilder(komanda).directory(direktorijumDatoteka.toFile()).redirectErrorStream(true).start();
        try (BufferedReader čitačZnakova = new BufferedReader(new InputStreamReader(pokrenutiProces.getInputStream(), StandardCharsets.UTF_8))) {
            String redIzlaza;
            while ((redIzlaza = čitačZnakova.readLine()) != null) dopišiNaIzlaz(redIzlaza + "\n");
        }
        int izlazniKod = pokrenutiProces.waitFor();
        pokrenutiProces = null;
        dopišiNaIzlaz(Natpis("result") + ": " + izlazniKod + "\n");
        return izlazniKod;
    }

    private void prevediIzvorniKod(boolean pokreniGlavnuKlasu) {
        if (!Sačuvaj()) return;
        String Datoteka = direktorijumDatoteka.resolve(putanja.getText()).toString();
        String klasaSaGlavnomMetodom = Naziv.getText().trim();
        String Tekst = argumentiPrograma.getText();
        radnaNit.submit(() -> {
            try {
                Files.createDirectories(direktorijumDatoteka.resolve("classes"));
                int izlazniKod = izvršiProces(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", direktorijumDatoteka.resolve("classes").toString(), Datoteka));
                if (pokreniGlavnuKlasu && izlazniKod == 0) {
                    List<String> komanda = new ArrayList<>(Arrays.asList("java", "-cp", direktorijumDatoteka.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", klasaSaGlavnomMetodom));
                    StreamTokenizer analizator = new StreamTokenizer(new StringReader(Tekst));
                    analizator.resetSyntax(); analizator.wordChars(33, 65535); analizator.whitespaceChars(0, 32);
                    analizator.quoteChar('"'); analizator.quoteChar('\'');
                    while (analizator.nextToken() != StreamTokenizer.TT_EOF) komanda.add(analizator.sval);
                    izvršiProces(komanda);
                }
            } catch (Exception izuzetak) { greška(izuzetak); }
        });
    }

    private void zaustaviProces() {
        Process tekućiProces = pokrenutiProces;
        if (tekućiProces != null) {
            tekućiProces.descendants().forEach(ProcessHandle::destroyForcibly);
            tekućiProces.destroyForcibly();
        }
    }

    private void komandniTerminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(direktorijumDatoteka.toFile()).start(); }
        catch (Exception izuzetak) { greška(izuzetak); }
    }

    private void Izaberite_datoteku() {
        JFileChooser dijalogZaIzborDatoteke = new JFileChooser(direktorijumDatoteka.toFile());
        if (dijalogZaIzborDatoteke.showOpenDialog(prozor) == JFileChooser.APPROVE_OPTION) {
            putanja.setText(dijalogZaIzborDatoteke.getSelectedFile().getAbsolutePath());
            učitajIzvorniKod();
        }
    }

    private void pripremiRadniProstor() {
        try (Reader čitačZnakova = new InputStreamReader(ProgramerskaRadionica.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            porukeSučelja.load(čitačZnakova);
            Files.createDirectories(direktorijumDatoteka);
        } catch (Exception izuzetak) { throw new IllegalStateException(izuzetak); }
        prozor.setTitle(Natpis("workspace") + " · WorldOS " + Natpis("identity"));
        prozor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        prozor.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent događajSučelja) {
                zaustaviProces(); radnaNit.shutdownNow(); System.exit(0);
            }
        });
        izvorniKod.setFont(new Font("Monospaced", Font.PLAIN, 17));
        izvorniKod.setTabSize(4);
        izlazPrograma.setFont(new Font("Monospaced", Font.PLAIN, 14));
        izlazPrograma.setEditable(false);
        JPanel upravljačkaTabla = new JPanel(new GridLayout(0, 1));
        JPanel Datoteka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Datoteka.add(new JLabel(Natpis("file"))); Datoteka.add(putanja);
        upravljačkaTabla.add(Datoteka);
        JPanel trakaSaAlatkama = new JPanel(new FlowLayout(FlowLayout.LEADING));
        taster(trakaSaAlatkama, "open", () -> Izaberite_datoteku());
        taster(trakaSaAlatkama, "save", () -> Sačuvaj());
        taster(trakaSaAlatkama, "compile", () -> prevediIzvorniKod(false));
        taster(trakaSaAlatkama, "run", () -> prevediIzvorniKod(true));
        taster(trakaSaAlatkama, "stop", () -> zaustaviProces());
        taster(trakaSaAlatkama, "terminal", () -> komandniTerminal());
        upravljačkaTabla.add(trakaSaAlatkama);
        JPanel postavkePrograma = new JPanel(new FlowLayout(FlowLayout.LEADING));
        postavkePrograma.add(new JLabel(Natpis("class"))); postavkePrograma.add(Naziv);
        postavkePrograma.add(new JLabel(Natpis("arguments"))); postavkePrograma.add(argumentiPrograma);
        upravljačkaTabla.add(postavkePrograma);
        JSplitPane podeljeniPrikaz = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(izvorniKod), new JScrollPane(izlazPrograma));
        podeljeniPrikaz.setResizeWeight(0.72);
        prozor.add(upravljačkaTabla, BorderLayout.NORTH);
        prozor.add(podeljeniPrikaz, BorderLayout.CENTER);
        upravljačkaTabla.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Natpis("locale"))));
        podeljeniPrikaz.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        izvorniKod.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        izlazPrograma.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Veličina = Toolkit.getDefaultToolkit().getScreenSize();
        prozor.setSize(Math.min(1240, Veličina.width - 40), Math.min(760, Veličina.height - 60));
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
        učitajIzvorniKod();
        podeljeniPrikaz.setDividerLocation(0.72);
        dopišiNaIzlaz("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        dopišiNaIzlaz(Natpis("help") + "\n");
    }

    public static void main(String[] argumentiPrograma) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramerskaRadionica().pripremiRadniProstor());
    }
}
