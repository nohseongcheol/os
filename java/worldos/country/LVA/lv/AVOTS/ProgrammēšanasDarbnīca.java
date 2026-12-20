// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LVA.l_lv;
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
public final class ProgrammēšanasDarbnīca {
    private final JFrame Logs = new JFrame();
    private final JTextArea AVOTS = new JTextArea();
    private final JTextArea Izvade = new JTextArea();
    private final JTextField CEĻŠ = new JTextField("AVOTS.java", 26);
    private final JTextField Nosaukums = new JTextField("AVOTS", 15);
    private final JTextField Parametri = new JTextField(25);
    private final Properties ziņojumi = new Properties();
    private final Path Mape = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService fonaDarbinieks = Executors.newSingleThreadExecutor();
    private volatile Process darbībasProcess;

    private String Etiķete(String Atslēga) {
        return ziņojumi.getProperty(Atslēga, Atslēga);
    }

    private void pievienotBeigās(String Teksts) {
        SwingUtilities.invokeLater(() -> {
            Izvade.append(Teksts);
            Izvade.setCaretPosition(Izvade.getDocument().getLength());
        });
    }

    private void Kļūda(Exception izņēmums) {
        pievienotBeigās(Etiķete("error") + ": " + izņēmums.toString() + "\n");
    }

    private void Pogas(JPanel Panelis, String Atslēga, Runnable Darbība) {
        JButton Pogas = new JButton(Etiķete(Atslēga));
        Pogas.addActionListener(Notikums -> Darbība.run());
        Panelis.add(Pogas);
    }

    private void Noslodze() {
        try {
            AVOTS.setText(Files.readString(Mape.resolve(CEĻŠ.getText()), StandardCharsets.UTF_8));
            AVOTS.setCaretPosition(0);
        } catch (Exception izņēmums) { Kļūda(izņēmums); }
    }

    private boolean Saglabāt() {
        try {
            Path Fails = Mape.resolve(CEĻŠ.getText()).normalize();
            Files.createDirectories(Fails.getParent());
            Files.writeString(Fails, AVOTS.getText(), StandardCharsets.UTF_8);
            pievienotBeigās(Etiķete("save") + ": " + Fails + "\n");
            return true;
        } catch (Exception izņēmums) { Kļūda(izņēmums); return false; }
    }

    private int Izpildīt(List<String> Komanda) throws Exception {
        darbībasProcess = new ProcessBuilder(Komanda).directory(Mape.toFile()).redirectErrorStream(true).start();
        try (BufferedReader rinduLasītājs = new BufferedReader(new InputStreamReader(darbībasProcess.getInputStream(), StandardCharsets.UTF_8))) {
            String Līniju;
            while ((Līniju = rinduLasītājs.readLine()) != null) pievienotBeigās(Līniju + "\n");
        }
        int iziešanasKods = darbībasProcess.waitFor();
        darbībasProcess = null;
        pievienotBeigās(Etiķete("result") + ": " + iziešanasKods + "\n");
        return iziešanasKods;
    }

    private void kompilētPirmkodu(boolean Palaist) {
        if (!Saglabāt()) return;
        String Fails = Mape.resolve(CEĻŠ.getText()).toString();
        String Klase = Nosaukums.getText().trim();
        String Teksts = Parametri.getText();
        fonaDarbinieks.submit(() -> {
            try {
                Files.createDirectories(Mape.resolve("classes"));
                int iziešanasKods = Izpildīt(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Mape.resolve("classes").toString(), Fails));
                if (Palaist && iziešanasKods == 0) {
                    List<String> Komanda = new ArrayList<>(Arrays.asList("java", "-cp", Mape.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klase));
                    StreamTokenizer parsētājs = new StreamTokenizer(new StringReader(Teksts));
                    parsētājs.resetSyntax(); parsētājs.wordChars(33, 65535); parsētājs.whitespaceChars(0, 32);
                    parsētājs.quoteChar('"'); parsētājs.quoteChar('\'');
                    while (parsētājs.nextToken() != StreamTokenizer.TT_EOF) Komanda.add(parsētājs.sval);
                    Izpildīt(Komanda);
                }
            } catch (Exception izņēmums) { Kļūda(izņēmums); }
        });
    }

    private void Pārtraukt() {
        Process Pašreizējais = darbībasProcess;
        if (Pašreizējais != null) {
            Pašreizējais.descendants().forEach(ProcessHandle::destroyForcibly);
            Pašreizējais.destroyForcibly();
        }
    }

    private void Terminālis() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Mape.toFile()).start(); }
        catch (Exception izņēmums) { Kļūda(izņēmums); }
    }

    private void izvēlēties() {
        JFileChooser datņuAtlasītājs = new JFileChooser(Mape.toFile());
        if (datņuAtlasītājs.showOpenDialog(Logs) == JFileChooser.APPROVE_OPTION) {
            CEĻŠ.setText(datņuAtlasītājs.getSelectedFile().getAbsolutePath());
            Noslodze();
        }
    }

    private void inicializētRedaktoru() {
        try (Reader rinduLasītājs = new InputStreamReader(ProgrammēšanasDarbnīca.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ziņojumi.load(rinduLasītājs);
            Files.createDirectories(Mape);
        } catch (Exception izņēmums) { throw new IllegalStateException(izņēmums); }
        Logs.setTitle(Etiķete("workspace") + " · WorldOS " + Etiķete("identity"));
        Logs.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Logs.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Notikums) {
                Pārtraukt(); fonaDarbinieks.shutdownNow(); System.exit(0);
            }
        });
        AVOTS.setFont(new Font("Monospaced", Font.PLAIN, 17));
        AVOTS.setTabSize(4);
        Izvade.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Izvade.setEditable(false);
        JPanel Panelis = new JPanel(new GridLayout(0, 1));
        JPanel Fails = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fails.add(new JLabel(Etiķete("file"))); Fails.add(CEĻŠ);
        Panelis.add(Fails);
        JPanel Rīkjosla = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Pogas(Rīkjosla, "open", () -> izvēlēties());
        Pogas(Rīkjosla, "save", () -> Saglabāt());
        Pogas(Rīkjosla, "compile", () -> kompilētPirmkodu(false));
        Pogas(Rīkjosla, "run", () -> kompilētPirmkodu(true));
        Pogas(Rīkjosla, "stop", () -> Pārtraukt());
        Pogas(Rīkjosla, "terminal", () -> Terminālis());
        Panelis.add(Rīkjosla);
        JPanel Uzstādījumi = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Uzstādījumi.add(new JLabel(Etiķete("class"))); Uzstādījumi.add(Nosaukums);
        Uzstādījumi.add(new JLabel(Etiķete("arguments"))); Uzstādījumi.add(Parametri);
        Panelis.add(Uzstādījumi);
        JSplitPane dalītāRūts = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(AVOTS), new JScrollPane(Izvade));
        dalītāRūts.setResizeWeight(0.72);
        Logs.add(Panelis, BorderLayout.NORTH);
        Logs.add(dalītāRūts, BorderLayout.CENTER);
        Panelis.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiķete("locale"))));
        dalītāRūts.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        AVOTS.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Izvade.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Izmērs = Toolkit.getDefaultToolkit().getScreenSize();
        Logs.setSize(Math.min(1240, Izmērs.width - 40), Math.min(760, Izmērs.height - 60));
        Logs.setLocationRelativeTo(null);
        Logs.setVisible(true);
        Noslodze();
        dalītāRūts.setDividerLocation(0.72);
        pievienotBeigās("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        pievienotBeigās(Etiķete("help") + "\n");
    }

    public static void main(String[] Parametri) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgrammēšanasDarbnīca().inicializētRedaktoru());
    }
}
