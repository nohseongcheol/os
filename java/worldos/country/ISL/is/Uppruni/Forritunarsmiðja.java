// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ISL.l_is;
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
public final class Forritunarsmiðja {
    private final JFrame Gluggi = new JFrame();
    private final JTextArea Uppruni = new JTextArea();
    private final JTextArea úttakForrits = new JTextArea();
    private final JTextField SLÓÐ = new JTextField("Uppruni.java", 26);
    private final JTextField Heiti = new JTextField("Uppruni", 15);
    private final JTextField Viðföng = new JTextField(25);
    private final Properties skilaboð = new Properties();
    private final Path Mappa = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService bakgrunnsvinnsla = Executors.newSingleThreadExecutor();
    private volatile Process keyrsluferli;

    private String Skýring(String lykilstrengur) {
        return skilaboð.getProperty(lykilstrengur, lykilstrengur);
    }

    private void bætaViðEndann(String Texti) {
        SwingUtilities.invokeLater(() -> {
            úttakForrits.append(Texti);
            úttakForrits.setCaretPosition(úttakForrits.getDocument().getLength());
        });
    }

    private void Villa(Exception undantekning) {
        bætaViðEndann(Skýring("error") + ": " + undantekning.toString() + "\n");
    }

    private void hnappur(JPanel Skjástika, String lykilstrengur, Runnable Aðgerð) {
        JButton hnappur = new JButton(Skýring(lykilstrengur));
        hnappur.addActionListener(atburður -> Aðgerð.run());
        Skjástika.add(hnappur);
    }

    private void Hlaða() {
        try {
            Uppruni.setText(Files.readString(Mappa.resolve(SLÓÐ.getText()), StandardCharsets.UTF_8));
            Uppruni.setCaretPosition(0);
        } catch (Exception undantekning) { Villa(undantekning); }
    }

    private boolean Vista() {
        try {
            Path Skrá = Mappa.resolve(SLÓÐ.getText()).normalize();
            Files.createDirectories(Skrá.getParent());
            Files.writeString(Skrá, Uppruni.getText(), StandardCharsets.UTF_8);
            bætaViðEndann(Skýring("save") + ": " + Skrá + "\n");
            return true;
        } catch (Exception undantekning) { Villa(undantekning); return false; }
    }

    private int Keyra(List<String> Skipun) throws Exception {
        keyrsluferli = new ProcessBuilder(Skipun).directory(Mappa.toFile()).redirectErrorStream(true).start();
        try (BufferedReader línulesari = new BufferedReader(new InputStreamReader(keyrsluferli.getInputStream(), StandardCharsets.UTF_8))) {
            String Lína;
            while ((Lína = línulesari.readLine()) != null) bætaViðEndann(Lína + "\n");
        }
        int NIÐURSTAÐA = keyrsluferli.waitFor();
        keyrsluferli = null;
        bætaViðEndann(Skýring("result") + ": " + NIÐURSTAÐA + "\n");
        return NIÐURSTAÐA;
    }

    private void þýðaFrumkóða(boolean Keyra_2) {
        if (!Vista()) return;
        String Skrá = Mappa.resolve(SLÓÐ.getText()).toString();
        String Flokkur = Heiti.getText().trim();
        String Texti = Viðföng.getText();
        bakgrunnsvinnsla.submit(() -> {
            try {
                Files.createDirectories(Mappa.resolve("classes"));
                int NIÐURSTAÐA = Keyra(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Mappa.resolve("classes").toString(), Skrá));
                if (Keyra_2 && NIÐURSTAÐA == 0) {
                    List<String> Skipun = new ArrayList<>(Arrays.asList("java", "-cp", Mappa.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Flokkur));
                    StreamTokenizer þáttari = new StreamTokenizer(new StringReader(Texti));
                    þáttari.resetSyntax(); þáttari.wordChars(33, 65535); þáttari.whitespaceChars(0, 32);
                    þáttari.quoteChar('"'); þáttari.quoteChar('\'');
                    while (þáttari.nextToken() != StreamTokenizer.TT_EOF) Skipun.add(þáttari.sval);
                    Keyra(Skipun);
                }
            } catch (Exception undantekning) { Villa(undantekning); }
        });
    }

    private void Stopp() {
        Process Núverandi = keyrsluferli;
        if (Núverandi != null) {
            Núverandi.descendants().forEach(ProcessHandle::destroyForcibly);
            Núverandi.destroyForcibly();
        }
    }

    private void Skjáhermir() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Mappa.toFile()).start(); }
        catch (Exception undantekning) { Villa(undantekning); }
    }

    private void Velja_skrá() {
        JFileChooser skráaval = new JFileChooser(Mappa.toFile());
        if (skráaval.showOpenDialog(Gluggi) == JFileChooser.APPROVE_OPTION) {
            SLÓÐ.setText(skráaval.getSelectedFile().getAbsolutePath());
            Hlaða();
        }
    }

    private void frumstilla() {
        try (Reader línulesari = new InputStreamReader(Forritunarsmiðja.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            skilaboð.load(línulesari);
            Files.createDirectories(Mappa);
        } catch (Exception undantekning) { throw new IllegalStateException(undantekning); }
        Gluggi.setTitle(Skýring("workspace") + " · WorldOS " + Skýring("identity"));
        Gluggi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Gluggi.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent atburður) {
                Stopp(); bakgrunnsvinnsla.shutdownNow(); System.exit(0);
            }
        });
        Uppruni.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Uppruni.setTabSize(4);
        úttakForrits.setFont(new Font("Monospaced", Font.PLAIN, 14));
        úttakForrits.setEditable(false);
        JPanel Skjástika = new JPanel(new GridLayout(0, 1));
        JPanel Skrá = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Skrá.add(new JLabel(Skýring("file"))); Skrá.add(SLÓÐ);
        Skjástika.add(Skrá);
        JPanel Verkfærastika = new JPanel(new FlowLayout(FlowLayout.LEADING));
        hnappur(Verkfærastika, "open", () -> Velja_skrá());
        hnappur(Verkfærastika, "save", () -> Vista());
        hnappur(Verkfærastika, "compile", () -> þýðaFrumkóða(false));
        hnappur(Verkfærastika, "run", () -> þýðaFrumkóða(true));
        hnappur(Verkfærastika, "stop", () -> Stopp());
        hnappur(Verkfærastika, "terminal", () -> Skjáhermir());
        Skjástika.add(Verkfærastika);
        JPanel Stillingar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Stillingar.add(new JLabel(Skýring("class"))); Stillingar.add(Heiti);
        Stillingar.add(new JLabel(Skýring("arguments"))); Stillingar.add(Viðföng);
        Skjástika.add(Stillingar);
        JSplitPane skiptGluggarúða = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Uppruni), new JScrollPane(úttakForrits));
        skiptGluggarúða.setResizeWeight(0.72);
        Gluggi.add(Skjástika, BorderLayout.NORTH);
        Gluggi.add(skiptGluggarúða, BorderLayout.CENTER);
        Skjástika.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Skýring("locale"))));
        skiptGluggarúða.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Uppruni.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        úttakForrits.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Stærð = Toolkit.getDefaultToolkit().getScreenSize();
        Gluggi.setSize(Math.min(1240, Stærð.width - 40), Math.min(760, Stærð.height - 60));
        Gluggi.setLocationRelativeTo(null);
        Gluggi.setVisible(true);
        Hlaða();
        skiptGluggarúða.setDividerLocation(0.72);
        bætaViðEndann("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        bætaViðEndann(Skýring("help") + "\n");
    }

    public static void main(String[] Viðföng) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Forritunarsmiðja().frumstilla());
    }
}
