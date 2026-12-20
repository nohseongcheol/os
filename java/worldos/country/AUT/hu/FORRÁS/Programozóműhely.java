// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.AUT.l_hu;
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
public final class Programozóműhely {
    private final JFrame Ablak = new JFrame();
    private final JTextArea FORRÁS = new JTextArea();
    private final JTextArea Kimenet = new JTextArea();
    private final JTextField ÚTVONAL = new JTextField("FORRÁS.java", 26);
    private final JTextField Név = new JTextField("FORRÁS", 15);
    private final JTextField Argumentumok = new JTextField(25);
    private final Properties felületiÜzenetek = new Properties();
    private final Path Könyvtár = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService háttérfeladatVégrehajtó = Executors.newSingleThreadExecutor();
    private volatile Process Folyamat;

    private String Címke(String Billentyű) {
        return felületiÜzenetek.getProperty(Billentyű, Billentyű);
    }

    private void kimenethezFűz(String Szöveg) {
        SwingUtilities.invokeLater(() -> {
            Kimenet.append(Szöveg);
            Kimenet.setCaretPosition(Kimenet.getDocument().getLength());
        });
    }

    private void HIBA(Exception kivétel) {
        kimenethezFűz(Címke("error") + ": " + kivétel.toString() + "\n");
    }

    private void gomb(JPanel vezérlőpanel, String Billentyű, Runnable Művelet) {
        JButton gomb = new JButton(Címke(Billentyű));
        gomb.addActionListener(Esemény -> Művelet.run());
        vezérlőpanel.add(gomb);
    }

    private void Terhelés() {
        try {
            FORRÁS.setText(Files.readString(Könyvtár.resolve(ÚTVONAL.getText()), StandardCharsets.UTF_8));
            FORRÁS.setCaretPosition(0);
        } catch (Exception kivétel) { HIBA(kivétel); }
    }

    private boolean Mentés() {
        try {
            Path Fájl = Könyvtár.resolve(ÚTVONAL.getText()).normalize();
            Files.createDirectories(Fájl.getParent());
            Files.writeString(Fájl, FORRÁS.getText(), StandardCharsets.UTF_8);
            kimenethezFűz(Címke("save") + ": " + Fájl + "\n");
            return true;
        } catch (Exception kivétel) { HIBA(kivétel); return false; }
    }

    private int Végrehajtás(List<String> Parancs) throws Exception {
        Folyamat = new ProcessBuilder(Parancs).directory(Könyvtár.toFile()).redirectErrorStream(true).start();
        try (BufferedReader szövegolvasó = new BufferedReader(new InputStreamReader(Folyamat.getInputStream(), StandardCharsets.UTF_8))) {
            String Vonal;
            while ((Vonal = szövegolvasó.readLine()) != null) kimenethezFűz(Vonal + "\n");
        }
        int kilépésiKód = Folyamat.waitFor();
        Folyamat = null;
        kimenethezFűz(Címke("result") + ": " + kilépésiKód + "\n");
        return kilépésiKód;
    }

    private void forráskódFordítása(boolean Futtatás) {
        if (!Mentés()) return;
        String Fájl = Könyvtár.resolve(ÚTVONAL.getText()).toString();
        String Osztály = Név.getText().trim();
        String Szöveg = Argumentumok.getText();
        háttérfeladatVégrehajtó.submit(() -> {
            try {
                Files.createDirectories(Könyvtár.resolve("classes"));
                int kilépésiKód = Végrehajtás(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Könyvtár.resolve("classes").toString(), Fájl));
                if (Futtatás && kilépésiKód == 0) {
                    List<String> Parancs = new ArrayList<>(Arrays.asList("java", "-cp", Könyvtár.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Osztály));
                    StreamTokenizer elemző = new StreamTokenizer(new StringReader(Szöveg));
                    elemző.resetSyntax(); elemző.wordChars(33, 65535); elemző.whitespaceChars(0, 32);
                    elemző.quoteChar('"'); elemző.quoteChar('\'');
                    while (elemző.nextToken() != StreamTokenizer.TT_EOF) Parancs.add(elemző.sval);
                    Végrehajtás(Parancs);
                }
            } catch (Exception kivétel) { HIBA(kivétel); }
        });
    }

    private void Leállítás() {
        Process Jelenlegi = Folyamat;
        if (Jelenlegi != null) {
            Jelenlegi.descendants().forEach(ProcessHandle::destroyForcibly);
            Jelenlegi.destroyForcibly();
        }
    }

    private void Terminál() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Könyvtár.toFile()).start(); }
        catch (Exception kivétel) { HIBA(kivétel); }
    }

    private void Válasszon() {
        JFileChooser fájlválasztó = new JFileChooser(Könyvtár.toFile());
        if (fájlválasztó.showOpenDialog(Ablak) == JFileChooser.APPROVE_OPTION) {
            ÚTVONAL.setText(fájlválasztó.getSelectedFile().getAbsolutePath());
            Terhelés();
        }
    }

    private void inicializál() {
        try (Reader szövegolvasó = new InputStreamReader(Programozóműhely.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            felületiÜzenetek.load(szövegolvasó);
            Files.createDirectories(Könyvtár);
        } catch (Exception kivétel) { throw new IllegalStateException(kivétel); }
        Ablak.setTitle(Címke("workspace") + " · WorldOS " + Címke("identity"));
        Ablak.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Ablak.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Esemény) {
                Leállítás(); háttérfeladatVégrehajtó.shutdownNow(); System.exit(0);
            }
        });
        FORRÁS.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FORRÁS.setTabSize(4);
        Kimenet.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Kimenet.setEditable(false);
        JPanel vezérlőpanel = new JPanel(new GridLayout(0, 1));
        JPanel Fájl = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fájl.add(new JLabel(Címke("file"))); Fájl.add(ÚTVONAL);
        vezérlőpanel.add(Fájl);
        JPanel Eszköztár = new JPanel(new FlowLayout(FlowLayout.LEADING));
        gomb(Eszköztár, "open", () -> Válasszon());
        gomb(Eszköztár, "save", () -> Mentés());
        gomb(Eszköztár, "compile", () -> forráskódFordítása(false));
        gomb(Eszköztár, "run", () -> forráskódFordítása(true));
        gomb(Eszköztár, "stop", () -> Leállítás());
        gomb(Eszköztár, "terminal", () -> Terminál());
        vezérlőpanel.add(Eszköztár);
        JPanel Beállítások = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Beállítások.add(new JLabel(Címke("class"))); Beállítások.add(Név);
        Beállítások.add(new JLabel(Címke("arguments"))); Beállítások.add(Argumentumok);
        vezérlőpanel.add(Beállítások);
        JSplitPane osztottPanel = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FORRÁS), new JScrollPane(Kimenet));
        osztottPanel.setResizeWeight(0.72);
        Ablak.add(vezérlőpanel, BorderLayout.NORTH);
        Ablak.add(osztottPanel, BorderLayout.CENTER);
        vezérlőpanel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Címke("locale"))));
        osztottPanel.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FORRÁS.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Kimenet.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Méret = Toolkit.getDefaultToolkit().getScreenSize();
        Ablak.setSize(Math.min(1240, Méret.width - 40), Math.min(760, Méret.height - 60));
        Ablak.setLocationRelativeTo(null);
        Ablak.setVisible(true);
        Terhelés();
        osztottPanel.setDividerLocation(0.72);
        kimenethezFűz("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        kimenethezFűz(Címke("help") + "\n");
    }

    public static void main(String[] Argumentumok) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Programozóműhely().inicializál());
    }
}
