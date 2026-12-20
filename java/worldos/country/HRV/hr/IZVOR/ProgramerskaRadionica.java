// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.HRV.l_hr;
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
    private final JFrame Prozor = new JFrame();
    private final JTextArea IZVOR = new JTextArea();
    private final JTextArea Izlaz = new JTextArea();
    private final JTextField PUTANJA = new JTextField("IZVOR.java", 26);
    private final JTextField Ime = new JTextField("IZVOR", 15);
    private final JTextField Argumenti = new JTextField(25);
    private final Properties porukeSučelja = new Properties();
    private final Path Direktorij = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService pozadinskiIzvršitelj = Executors.newSingleThreadExecutor();
    private volatile Process Proces;

    private String Natpis(String Ključ) {
        return porukeSučelja.getProperty(Ključ, Ključ);
    }

    private void dodajNaKrajIzlaza(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            Izlaz.append(Tekst);
            Izlaz.setCaretPosition(Izlaz.getDocument().getLength());
        });
    }

    private void GREŠKA(Exception iznimka) {
        dodajNaKrajIzlaza(Natpis("error") + ": " + iznimka.toString() + "\n");
    }

    private void gumb(JPanel Ploča, String Ključ, Runnable Aktivnost) {
        JButton gumb = new JButton(Natpis(Ključ));
        gumb.addActionListener(Događaj -> Aktivnost.run());
        Ploča.add(gumb);
    }

    private void Opterečenje() {
        try {
            IZVOR.setText(Files.readString(Direktorij.resolve(PUTANJA.getText()), StandardCharsets.UTF_8));
            IZVOR.setCaretPosition(0);
        } catch (Exception iznimka) { GREŠKA(iznimka); }
    }

    private boolean Spremi() {
        try {
            Path Datoteka = Direktorij.resolve(PUTANJA.getText()).normalize();
            Files.createDirectories(Datoteka.getParent());
            Files.writeString(Datoteka, IZVOR.getText(), StandardCharsets.UTF_8);
            dodajNaKrajIzlaza(Natpis("save") + ": " + Datoteka + "\n");
            return true;
        } catch (Exception iznimka) { GREŠKA(iznimka); return false; }
    }

    private int Izvrši(List<String> Naredba) throws Exception {
        Proces = new ProcessBuilder(Naredba).directory(Direktorij.toFile()).redirectErrorStream(true).start();
        try (BufferedReader čitačTeksta = new BufferedReader(new InputStreamReader(Proces.getInputStream(), StandardCharsets.UTF_8))) {
            String redakTeksta;
            while ((redakTeksta = čitačTeksta.readLine()) != null) dodajNaKrajIzlaza(redakTeksta + "\n");
        }
        int REZULTAT = Proces.waitFor();
        Proces = null;
        dodajNaKrajIzlaza(Natpis("result") + ": " + REZULTAT + "\n");
        return REZULTAT;
    }

    private void prevediIzvorniKod(boolean Pokreni) {
        if (!Spremi()) return;
        String Datoteka = Direktorij.resolve(PUTANJA.getText()).toString();
        String Razred = Ime.getText().trim();
        String Tekst = Argumenti.getText();
        pozadinskiIzvršitelj.submit(() -> {
            try {
                Files.createDirectories(Direktorij.resolve("classes"));
                int REZULTAT = Izvrši(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Direktorij.resolve("classes").toString(), Datoteka));
                if (Pokreni && REZULTAT == 0) {
                    List<String> Naredba = new ArrayList<>(Arrays.asList("java", "-cp", Direktorij.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Razred));
                    StreamTokenizer analizator = new StreamTokenizer(new StringReader(Tekst));
                    analizator.resetSyntax(); analizator.wordChars(33, 65535); analizator.whitespaceChars(0, 32);
                    analizator.quoteChar('"'); analizator.quoteChar('\'');
                    while (analizator.nextToken() != StreamTokenizer.TT_EOF) Naredba.add(analizator.sval);
                    Izvrši(Naredba);
                }
            } catch (Exception iznimka) { GREŠKA(iznimka); }
        });
    }

    private void Zaustavi() {
        Process Trenutno = Proces;
        if (Trenutno != null) {
            Trenutno.descendants().forEach(ProcessHandle::destroyForcibly);
            Trenutno.destroyForcibly();
        }
    }

    private void otvoriTerminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Direktorij.toFile()).start(); }
        catch (Exception iznimka) { GREŠKA(iznimka); }
    }

    private void izaberi() {
        JFileChooser dijalogZaOdabirDatoteke = new JFileChooser(Direktorij.toFile());
        if (dijalogZaOdabirDatoteke.showOpenDialog(Prozor) == JFileChooser.APPROVE_OPTION) {
            PUTANJA.setText(dijalogZaOdabirDatoteke.getSelectedFile().getAbsolutePath());
            Opterečenje();
        }
    }

    private void pripremiProzor() {
        try (Reader čitačTeksta = new InputStreamReader(ProgramerskaRadionica.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            porukeSučelja.load(čitačTeksta);
            Files.createDirectories(Direktorij);
        } catch (Exception iznimka) { throw new IllegalStateException(iznimka); }
        Prozor.setTitle(Natpis("workspace") + " · WorldOS " + Natpis("identity"));
        Prozor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Prozor.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Događaj) {
                Zaustavi(); pozadinskiIzvršitelj.shutdownNow(); System.exit(0);
            }
        });
        IZVOR.setFont(new Font("Monospaced", Font.PLAIN, 17));
        IZVOR.setTabSize(4);
        Izlaz.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Izlaz.setEditable(false);
        JPanel Ploča = new JPanel(new GridLayout(0, 1));
        JPanel Datoteka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Datoteka.add(new JLabel(Natpis("file"))); Datoteka.add(PUTANJA);
        Ploča.add(Datoteka);
        JPanel Alatna_traka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        gumb(Alatna_traka, "open", () -> izaberi());
        gumb(Alatna_traka, "save", () -> Spremi());
        gumb(Alatna_traka, "compile", () -> prevediIzvorniKod(false));
        gumb(Alatna_traka, "run", () -> prevediIzvorniKod(true));
        gumb(Alatna_traka, "stop", () -> Zaustavi());
        gumb(Alatna_traka, "terminal", () -> otvoriTerminal());
        Ploča.add(Alatna_traka);
        JPanel Postavke = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Postavke.add(new JLabel(Natpis("class"))); Postavke.add(Ime);
        Postavke.add(new JLabel(Natpis("arguments"))); Postavke.add(Argumenti);
        Ploča.add(Postavke);
        JSplitPane podijeljenoOkno = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(IZVOR), new JScrollPane(Izlaz));
        podijeljenoOkno.setResizeWeight(0.72);
        Prozor.add(Ploča, BorderLayout.NORTH);
        Prozor.add(podijeljenoOkno, BorderLayout.CENTER);
        Ploča.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Natpis("locale"))));
        podijeljenoOkno.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        IZVOR.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Izlaz.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Veličina = Toolkit.getDefaultToolkit().getScreenSize();
        Prozor.setSize(Math.min(1240, Veličina.width - 40), Math.min(760, Veličina.height - 60));
        Prozor.setLocationRelativeTo(null);
        Prozor.setVisible(true);
        Opterečenje();
        podijeljenoOkno.setDividerLocation(0.72);
        dodajNaKrajIzlaza("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        dodajNaKrajIzlaza(Natpis("help") + "\n");
    }

    public static void main(String[] Argumenti) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramerskaRadionica().pripremiProzor());
    }
}
