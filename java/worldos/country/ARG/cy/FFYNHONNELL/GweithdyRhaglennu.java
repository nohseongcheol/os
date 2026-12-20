// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ARG.l_cy;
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
public final class GweithdyRhaglennu {
    private final JFrame ffenestr = new JFrame();
    private final JTextArea FFYNHONNELL = new JTextArea();
    private final JTextArea Allbwn = new JTextArea();
    private final JTextField LLWYBR = new JTextField("FFYNHONNELL.java", 26);
    private final JTextField Enw = new JTextField("FFYNHONNELL", 15);
    private final JTextField dadleuonGorchymyn = new JTextField(25);
    private final Properties negeseuon = new Properties();
    private final Path Cyfeiriadur = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService gweithiwrCefndir = Executors.newSingleThreadExecutor();
    private volatile Process Proses;

    private String caelLabel(String Allwed) {
        return negeseuon.getProperty(Allwed, Allwed);
    }

    private void ychwaneguAtYDiwedd(String Testun) {
        SwingUtilities.invokeLater(() -> {
            Allbwn.append(Testun);
            Allbwn.setCaretPosition(Allbwn.getDocument().getLength());
        });
    }

    private void Gwall(Exception eithriad) {
        ychwaneguAtYDiwedd(caelLabel("error") + ": " + eithriad.toString() + "\n");
    }

    private void botwm(JPanel panelGolygu, String Allwed, Runnable Gweithrediad) {
        JButton botwm = new JButton(caelLabel(Allwed));
        botwm.addActionListener(digwyddiad -> Gweithrediad.run());
        panelGolygu.add(botwm);
    }

    private void Llwyth() {
        try {
            FFYNHONNELL.setText(Files.readString(Cyfeiriadur.resolve(LLWYBR.getText()), StandardCharsets.UTF_8));
            FFYNHONNELL.setCaretPosition(0);
        } catch (Exception eithriad) { Gwall(eithriad); }
    }

    private boolean Cadw() {
        try {
            Path Ffeil = Cyfeiriadur.resolve(LLWYBR.getText()).normalize();
            Files.createDirectories(Ffeil.getParent());
            Files.writeString(Ffeil, FFYNHONNELL.getText(), StandardCharsets.UTF_8);
            ychwaneguAtYDiwedd(caelLabel("save") + ": " + Ffeil + "\n");
            return true;
        } catch (Exception eithriad) { Gwall(eithriad); return false; }
    }

    private int Gweithredu(List<String> Gorchymyn) throws Exception {
        Proses = new ProcessBuilder(Gorchymyn).directory(Cyfeiriadur.toFile()).redirectErrorStream(true).start();
        try (BufferedReader darllenyddLlinellau = new BufferedReader(new InputStreamReader(Proses.getInputStream(), StandardCharsets.UTF_8))) {
            String llinell;
            while ((llinell = darllenyddLlinellau.readLine()) != null) ychwaneguAtYDiwedd(llinell + "\n");
        }
        int statwsYmadael = Proses.waitFor();
        Proses = null;
        ychwaneguAtYDiwedd(caelLabel("result") + ": " + statwsYmadael + "\n");
        return statwsYmadael;
    }

    private void crynhoiCodFfynhonnell(boolean Gweithredu_2) {
        if (!Cadw()) return;
        String Ffeil = Cyfeiriadur.resolve(LLWYBR.getText()).toString();
        String Dosbarth = Enw.getText().trim();
        String Testun = dadleuonGorchymyn.getText();
        gweithiwrCefndir.submit(() -> {
            try {
                Files.createDirectories(Cyfeiriadur.resolve("classes"));
                int statwsYmadael = Gweithredu(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Cyfeiriadur.resolve("classes").toString(), Ffeil));
                if (Gweithredu_2 && statwsYmadael == 0) {
                    List<String> Gorchymyn = new ArrayList<>(Arrays.asList("java", "-cp", Cyfeiriadur.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Dosbarth));
                    StreamTokenizer dosrannwrDadleuon = new StreamTokenizer(new StringReader(Testun));
                    dosrannwrDadleuon.resetSyntax(); dosrannwrDadleuon.wordChars(33, 65535); dosrannwrDadleuon.whitespaceChars(0, 32);
                    dosrannwrDadleuon.quoteChar('"'); dosrannwrDadleuon.quoteChar('\'');
                    while (dosrannwrDadleuon.nextToken() != StreamTokenizer.TT_EOF) Gorchymyn.add(dosrannwrDadleuon.sval);
                    Gweithredu(Gorchymyn);
                }
            } catch (Exception eithriad) { Gwall(eithriad); }
        });
    }

    private void Atal() {
        Process prosesGyfredol = Proses;
        if (prosesGyfredol != null) {
            prosesGyfredol.descendants().forEach(ProcessHandle::destroyForcibly);
            prosesGyfredol.destroyForcibly();
        }
    }

    private void Terfynell() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Cyfeiriadur.toFile()).start(); }
        catch (Exception eithriad) { Gwall(eithriad); }
    }

    private void Dewis_ffeil() {
        JFileChooser dewiswrFfeiliau = new JFileChooser(Cyfeiriadur.toFile());
        if (dewiswrFfeiliau.showOpenDialog(ffenestr) == JFileChooser.APPROVE_OPTION) {
            LLWYBR.setText(dewiswrFfeiliau.getSelectedFile().getAbsolutePath());
            Llwyth();
        }
    }

    private void ymgychwyn() {
        try (Reader darllenyddLlinellau = new InputStreamReader(GweithdyRhaglennu.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            negeseuon.load(darllenyddLlinellau);
            Files.createDirectories(Cyfeiriadur);
        } catch (Exception eithriad) { throw new IllegalStateException(eithriad); }
        ffenestr.setTitle(caelLabel("workspace") + " · WorldOS " + caelLabel("identity"));
        ffenestr.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ffenestr.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent digwyddiad) {
                Atal(); gweithiwrCefndir.shutdownNow(); System.exit(0);
            }
        });
        FFYNHONNELL.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FFYNHONNELL.setTabSize(4);
        Allbwn.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Allbwn.setEditable(false);
        JPanel panelGolygu = new JPanel(new GridLayout(0, 1));
        JPanel Ffeil = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ffeil.add(new JLabel(caelLabel("file"))); Ffeil.add(LLWYBR);
        panelGolygu.add(Ffeil);
        JPanel Bar_Dewis = new JPanel(new FlowLayout(FlowLayout.LEADING));
        botwm(Bar_Dewis, "open", () -> Dewis_ffeil());
        botwm(Bar_Dewis, "save", () -> Cadw());
        botwm(Bar_Dewis, "compile", () -> crynhoiCodFfynhonnell(false));
        botwm(Bar_Dewis, "run", () -> crynhoiCodFfynhonnell(true));
        botwm(Bar_Dewis, "stop", () -> Atal());
        botwm(Bar_Dewis, "terminal", () -> Terfynell());
        panelGolygu.add(Bar_Dewis);
        JPanel Gosodiadau = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Gosodiadau.add(new JLabel(caelLabel("class"))); Gosodiadau.add(Enw);
        Gosodiadau.add(new JLabel(caelLabel("arguments"))); Gosodiadau.add(dadleuonGorchymyn);
        panelGolygu.add(Gosodiadau);
        JSplitPane cwarelHollt = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FFYNHONNELL), new JScrollPane(Allbwn));
        cwarelHollt.setResizeWeight(0.72);
        ffenestr.add(panelGolygu, BorderLayout.NORTH);
        ffenestr.add(cwarelHollt, BorderLayout.CENTER);
        panelGolygu.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(caelLabel("locale"))));
        cwarelHollt.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FFYNHONNELL.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Allbwn.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Maint = Toolkit.getDefaultToolkit().getScreenSize();
        ffenestr.setSize(Math.min(1240, Maint.width - 40), Math.min(760, Maint.height - 60));
        ffenestr.setLocationRelativeTo(null);
        ffenestr.setVisible(true);
        Llwyth();
        cwarelHollt.setDividerLocation(0.72);
        ychwaneguAtYDiwedd("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ychwaneguAtYDiwedd(caelLabel("help") + "\n");
    }

    public static void main(String[] dadleuonGorchymyn) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new GweithdyRhaglennu().ymgychwyn());
    }
}
