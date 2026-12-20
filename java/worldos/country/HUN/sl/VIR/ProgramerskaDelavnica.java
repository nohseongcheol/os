// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.HUN.l_sl;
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
public final class ProgramerskaDelavnica {
    private final JFrame okno = new JFrame();
    private final JTextArea VIR = new JTextArea();
    private final JTextArea Izpis = new JTextArea();
    private final JTextField POT = new JTextField("VIR.java", 26);
    private final JTextField Ime = new JTextField("VIR", 15);
    private final JTextField Argumenti = new JTextField(25);
    private final Properties sporočilaVmesnika = new Properties();
    private final Path Mapa = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService izvajalnikVOzadju = Executors.newSingleThreadExecutor();
    private volatile Process Opravilo;

    private String Oznaka(String Ključ) {
        return sporočilaVmesnika.getProperty(Ključ, Ključ);
    }

    private void dodajNaKonecIzhoda(String Besedilo) {
        SwingUtilities.invokeLater(() -> {
            Izpis.append(Besedilo);
            Izpis.setCaretPosition(Izpis.getDocument().getLength());
        });
    }

    private void NAPAKA(Exception izjema) {
        dodajNaKonecIzhoda(Oznaka("error") + ": " + izjema.toString() + "\n");
    }

    private void Gumb(JPanel Pult, String Ključ, Runnable Dejanje) {
        JButton Gumb = new JButton(Oznaka(Ključ));
        Gumb.addActionListener(dogodekVmesnika -> Dejanje.run());
        Pult.add(Gumb);
    }

    private void Obremenjenost() {
        try {
            VIR.setText(Files.readString(Mapa.resolve(POT.getText()), StandardCharsets.UTF_8));
            VIR.setCaretPosition(0);
        } catch (Exception izjema) { NAPAKA(izjema); }
    }

    private boolean Shrani() {
        try {
            Path Datoteka = Mapa.resolve(POT.getText()).normalize();
            Files.createDirectories(Datoteka.getParent());
            Files.writeString(Datoteka, VIR.getText(), StandardCharsets.UTF_8);
            dodajNaKonecIzhoda(Oznaka("save") + ": " + Datoteka + "\n");
            return true;
        } catch (Exception izjema) { NAPAKA(izjema); return false; }
    }

    private int Izvedi(List<String> Ukaz) throws Exception {
        Opravilo = new ProcessBuilder(Ukaz).directory(Mapa.toFile()).redirectErrorStream(true).start();
        try (BufferedReader bralnikBesedila = new BufferedReader(new InputStreamReader(Opravilo.getInputStream(), StandardCharsets.UTF_8))) {
            String Črtni;
            while ((Črtni = bralnikBesedila.readLine()) != null) dodajNaKonecIzhoda(Črtni + "\n");
        }
        int REZULTAT = Opravilo.waitFor();
        Opravilo = null;
        dodajNaKonecIzhoda(Oznaka("result") + ": " + REZULTAT + "\n");
        return REZULTAT;
    }

    private void prevediIzvornoKodo(boolean Zaženi) {
        if (!Shrani()) return;
        String Datoteka = Mapa.resolve(POT.getText()).toString();
        String Razred = Ime.getText().trim();
        String Besedilo = Argumenti.getText();
        izvajalnikVOzadju.submit(() -> {
            try {
                Files.createDirectories(Mapa.resolve("classes"));
                int REZULTAT = Izvedi(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Mapa.resolve("classes").toString(), Datoteka));
                if (Zaženi && REZULTAT == 0) {
                    List<String> Ukaz = new ArrayList<>(Arrays.asList("java", "-cp", Mapa.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Razred));
                    StreamTokenizer razčlenjevalnik = new StreamTokenizer(new StringReader(Besedilo));
                    razčlenjevalnik.resetSyntax(); razčlenjevalnik.wordChars(33, 65535); razčlenjevalnik.whitespaceChars(0, 32);
                    razčlenjevalnik.quoteChar('"'); razčlenjevalnik.quoteChar('\'');
                    while (razčlenjevalnik.nextToken() != StreamTokenizer.TT_EOF) Ukaz.add(razčlenjevalnik.sval);
                    Izvedi(Ukaz);
                }
            } catch (Exception izjema) { NAPAKA(izjema); }
        });
    }

    private void Zaustavi() {
        Process trenutniProces = Opravilo;
        if (trenutniProces != null) {
            trenutniProces.descendants().forEach(ProcessHandle::destroyForcibly);
            trenutniProces.destroyForcibly();
        }
    }

    private void Terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Mapa.toFile()).start(); }
        catch (Exception izjema) { NAPAKA(izjema); }
    }

    private void Izberite_datoteko() {
        JFileChooser izbirnikDatotek = new JFileChooser(Mapa.toFile());
        if (izbirnikDatotek.showOpenDialog(okno) == JFileChooser.APPROVE_OPTION) {
            POT.setText(izbirnikDatotek.getSelectedFile().getAbsolutePath());
            Obremenjenost();
        }
    }

    private void inicializirati() {
        try (Reader bralnikBesedila = new InputStreamReader(ProgramerskaDelavnica.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            sporočilaVmesnika.load(bralnikBesedila);
            Files.createDirectories(Mapa);
        } catch (Exception izjema) { throw new IllegalStateException(izjema); }
        okno.setTitle(Oznaka("workspace") + " · WorldOS " + Oznaka("identity"));
        okno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        okno.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent dogodekVmesnika) {
                Zaustavi(); izvajalnikVOzadju.shutdownNow(); System.exit(0);
            }
        });
        VIR.setFont(new Font("Monospaced", Font.PLAIN, 17));
        VIR.setTabSize(4);
        Izpis.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Izpis.setEditable(false);
        JPanel Pult = new JPanel(new GridLayout(0, 1));
        JPanel Datoteka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Datoteka.add(new JLabel(Oznaka("file"))); Datoteka.add(POT);
        Pult.add(Datoteka);
        JPanel Orodna_vrstica = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Gumb(Orodna_vrstica, "open", () -> Izberite_datoteko());
        Gumb(Orodna_vrstica, "save", () -> Shrani());
        Gumb(Orodna_vrstica, "compile", () -> prevediIzvornoKodo(false));
        Gumb(Orodna_vrstica, "run", () -> prevediIzvornoKodo(true));
        Gumb(Orodna_vrstica, "stop", () -> Zaustavi());
        Gumb(Orodna_vrstica, "terminal", () -> Terminal());
        Pult.add(Orodna_vrstica);
        JPanel Nastavitve = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Nastavitve.add(new JLabel(Oznaka("class"))); Nastavitve.add(Ime);
        Nastavitve.add(new JLabel(Oznaka("arguments"))); Nastavitve.add(Argumenti);
        Pult.add(Nastavitve);
        JSplitPane razdeljenoPodokno = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(VIR), new JScrollPane(Izpis));
        razdeljenoPodokno.setResizeWeight(0.72);
        okno.add(Pult, BorderLayout.NORTH);
        okno.add(razdeljenoPodokno, BorderLayout.CENTER);
        Pult.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Oznaka("locale"))));
        razdeljenoPodokno.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        VIR.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Izpis.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Velikost = Toolkit.getDefaultToolkit().getScreenSize();
        okno.setSize(Math.min(1240, Velikost.width - 40), Math.min(760, Velikost.height - 60));
        okno.setLocationRelativeTo(null);
        okno.setVisible(true);
        Obremenjenost();
        razdeljenoPodokno.setDividerLocation(0.72);
        dodajNaKonecIzhoda("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        dodajNaKonecIzhoda(Oznaka("help") + "\n");
    }

    public static void main(String[] Argumenti) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramerskaDelavnica().inicializirati());
    }
}
