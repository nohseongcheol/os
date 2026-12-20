// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DNK.l_da;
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
public final class Programmeringsværksted {
    private final JFrame Vindue = new JFrame();
    private final JTextArea KILDE = new JTextArea();
    private final JTextArea Udgang = new JTextArea();
    private final JTextField Sti = new JTextField("KILDE.java", 26);
    private final JTextField Navn = new JTextField("KILDE", 15);
    private final JTextField Argumenter = new JTextField(25);
    private final Properties meddelelser = new Properties();
    private final Path Mappe = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService baggrundsarbejder = Executors.newSingleThreadExecutor();
    private volatile Process Proces;

    private String Etiket(String Nøgle) {
        return meddelelser.getProperty(Nøgle, Nøgle);
    }

    private void tilføjTilSidst(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            Udgang.append(Tekst);
            Udgang.setCaretPosition(Udgang.getDocument().getLength());
        });
    }

    private void fejl(Exception undtagelse) {
        tilføjTilSidst(Etiket("error") + ": " + undtagelse.toString() + "\n");
    }

    private void knap(JPanel redigeringspanel, String Nøgle, Runnable Handling) {
        JButton knap = new JButton(Etiket(Nøgle));
        knap.addActionListener(hændelse -> Handling.run());
        redigeringspanel.add(knap);
    }

    private void Belastning() {
        try {
            KILDE.setText(Files.readString(Mappe.resolve(Sti.getText()), StandardCharsets.UTF_8));
            KILDE.setCaretPosition(0);
        } catch (Exception undtagelse) { fejl(undtagelse); }
    }

    private boolean Gem() {
        try {
            Path Fil = Mappe.resolve(Sti.getText()).normalize();
            Files.createDirectories(Fil.getParent());
            Files.writeString(Fil, KILDE.getText(), StandardCharsets.UTF_8);
            tilføjTilSidst(Etiket("save") + ": " + Fil + "\n");
            return true;
        } catch (Exception undtagelse) { fejl(undtagelse); return false; }
    }

    private int Kør(List<String> Kommando) throws Exception {
        Proces = new ProcessBuilder(Kommando).directory(Mappe.toFile()).redirectErrorStream(true).start();
        try (BufferedReader linjelæser = new BufferedReader(new InputStreamReader(Proces.getInputStream(), StandardCharsets.UTF_8))) {
            String Linje;
            while ((Linje = linjelæser.readLine()) != null) tilføjTilSidst(Linje + "\n");
        }
        int afslutningsstatus = Proces.waitFor();
        Proces = null;
        tilføjTilSidst(Etiket("result") + ": " + afslutningsstatus + "\n");
        return afslutningsstatus;
    }

    private void kompilerKildekode(boolean Kør_2) {
        if (!Gem()) return;
        String Fil = Mappe.resolve(Sti.getText()).toString();
        String Klasse = Navn.getText().trim();
        String Tekst = Argumenter.getText();
        baggrundsarbejder.submit(() -> {
            try {
                Files.createDirectories(Mappe.resolve("classes"));
                int afslutningsstatus = Kør(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Mappe.resolve("classes").toString(), Fil));
                if (Kør_2 && afslutningsstatus == 0) {
                    List<String> Kommando = new ArrayList<>(Arrays.asList("java", "-cp", Mappe.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klasse));
                    StreamTokenizer argumentfortolker = new StreamTokenizer(new StringReader(Tekst));
                    argumentfortolker.resetSyntax(); argumentfortolker.wordChars(33, 65535); argumentfortolker.whitespaceChars(0, 32);
                    argumentfortolker.quoteChar('"'); argumentfortolker.quoteChar('\'');
                    while (argumentfortolker.nextToken() != StreamTokenizer.TT_EOF) Kommando.add(argumentfortolker.sval);
                    Kør(Kommando);
                }
            } catch (Exception undtagelse) { fejl(undtagelse); }
        });
    }

    private void standsProces() {
        Process Aktive = Proces;
        if (Aktive != null) {
            Aktive.descendants().forEach(ProcessHandle::destroyForcibly);
            Aktive.destroyForcibly();
        }
    }

    private void kommandoterminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Mappe.toFile()).start(); }
        catch (Exception undtagelse) { fejl(undtagelse); }
    }

    private void vælg() {
        JFileChooser filvælger = new JFileChooser(Mappe.toFile());
        if (filvælger.showOpenDialog(Vindue) == JFileChooser.APPROVE_OPTION) {
            Sti.setText(filvælger.getSelectedFile().getAbsolutePath());
            Belastning();
        }
    }

    private void klargørEditor() {
        try (Reader linjelæser = new InputStreamReader(Programmeringsværksted.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            meddelelser.load(linjelæser);
            Files.createDirectories(Mappe);
        } catch (Exception undtagelse) { throw new IllegalStateException(undtagelse); }
        Vindue.setTitle(Etiket("workspace") + " · WorldOS " + Etiket("identity"));
        Vindue.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Vindue.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent hændelse) {
                standsProces(); baggrundsarbejder.shutdownNow(); System.exit(0);
            }
        });
        KILDE.setFont(new Font("Monospaced", Font.PLAIN, 17));
        KILDE.setTabSize(4);
        Udgang.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Udgang.setEditable(false);
        JPanel redigeringspanel = new JPanel(new GridLayout(0, 1));
        JPanel Fil = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fil.add(new JLabel(Etiket("file"))); Fil.add(Sti);
        redigeringspanel.add(Fil);
        JPanel Værktøjslinje = new JPanel(new FlowLayout(FlowLayout.LEADING));
        knap(Værktøjslinje, "open", () -> vælg());
        knap(Værktøjslinje, "save", () -> Gem());
        knap(Værktøjslinje, "compile", () -> kompilerKildekode(false));
        knap(Værktøjslinje, "run", () -> kompilerKildekode(true));
        knap(Værktøjslinje, "stop", () -> standsProces());
        knap(Værktøjslinje, "terminal", () -> kommandoterminal());
        redigeringspanel.add(Værktøjslinje);
        JPanel Indstillinger = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Indstillinger.add(new JLabel(Etiket("class"))); Indstillinger.add(Navn);
        Indstillinger.add(new JLabel(Etiket("arguments"))); Indstillinger.add(Argumenter);
        redigeringspanel.add(Indstillinger);
        JSplitPane opdeltRude = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(KILDE), new JScrollPane(Udgang));
        opdeltRude.setResizeWeight(0.72);
        Vindue.add(redigeringspanel, BorderLayout.NORTH);
        Vindue.add(opdeltRude, BorderLayout.CENTER);
        redigeringspanel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiket("locale"))));
        opdeltRude.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        KILDE.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Udgang.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Størrelse = Toolkit.getDefaultToolkit().getScreenSize();
        Vindue.setSize(Math.min(1240, Størrelse.width - 40), Math.min(760, Størrelse.height - 60));
        Vindue.setLocationRelativeTo(null);
        Vindue.setVisible(true);
        Belastning();
        opdeltRude.setDividerLocation(0.72);
        tilføjTilSidst("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        tilføjTilSidst(Etiket("help") + "\n");
    }

    public static void main(String[] Argumenter) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Programmeringsværksted().klargørEditor());
    }
}
