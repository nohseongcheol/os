// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_gd;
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
public final class Workspace {
    private final JFrame uinneag = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Slighe = new JTextField("source.java", 26);
    private final JTextField Ainm = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Teachdaireachdan_an_t_siostaim = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Pròiseas;

    private String Leubail(String key) {
        return Teachdaireachdan_an_t_siostaim.getProperty(key, key);
    }

    private void append(String Teacsa) {
        SwingUtilities.invokeLater(() -> {
            output.append(Teacsa);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Mearachd(Exception exception) {
        append(Leubail("error") + ": " + exception.toString() + "\n");
    }

    private void putan(JPanel panel, String key, Runnable Gnìomh) {
        JButton putan = new JButton(Leubail(key));
        putan.addActionListener(tachartas -> Gnìomh.run());
        panel.add(putan);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(Slighe.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { Mearachd(exception); }
    }

    private boolean sàbhail() {
        try {
            Path faidhle = directory.resolve(Slighe.getText()).normalize();
            Files.createDirectories(faidhle.getParent());
            Files.writeString(faidhle, source.getText(), StandardCharsets.UTF_8);
            append(Leubail("save") + ": " + faidhle + "\n");
            return true;
        } catch (Exception exception) { Mearachd(exception); return false; }
    }

    private int Ruith(List<String> àithne) throws Exception {
        Pròiseas = new ProcessBuilder(àithne).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Pròiseas.getInputStream(), StandardCharsets.UTF_8))) {
            String loidhne;
            while ((loidhne = reader.readLine()) != null) append(loidhne + "\n");
        }
        int result = Pròiseas.waitFor();
        Pròiseas = null;
        append(Leubail("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!sàbhail()) return;
        String faidhle = directory.resolve(Slighe.getText()).toString();
        String className = Ainm.getText().trim();
        String Teacsa = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = Ruith(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), faidhle));
                if (run && result == 0) {
                    List<String> àithne = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Teacsa));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) àithne.add(parser.sval);
                    Ruith(àithne);
                }
            } catch (Exception exception) { Mearachd(exception); }
        });
    }

    private void stop() {
        Process current = Pròiseas;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Mearachd(exception); }
    }

    private void Tagh_faidhle() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(uinneag) == JFileChooser.APPROVE_OPTION) {
            Slighe.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void ro_shuidhich() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Teachdaireachdan_an_t_siostaim.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        uinneag.setTitle(Leubail("workspace") + " · WorldOS " + Leubail("identity"));
        uinneag.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        uinneag.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent tachartas) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel faidhle = new JPanel(new FlowLayout(FlowLayout.LEADING));
        faidhle.add(new JLabel(Leubail("file"))); faidhle.add(Slighe);
        panel.add(faidhle);
        JPanel Am_bàr_inneil_deasachaidh = new JPanel(new FlowLayout(FlowLayout.LEADING));
        putan(Am_bàr_inneil_deasachaidh, "open", () -> Tagh_faidhle());
        putan(Am_bàr_inneil_deasachaidh, "save", () -> sàbhail());
        putan(Am_bàr_inneil_deasachaidh, "compile", () -> compile(false));
        putan(Am_bàr_inneil_deasachaidh, "run", () -> compile(true));
        putan(Am_bàr_inneil_deasachaidh, "stop", () -> stop());
        putan(Am_bàr_inneil_deasachaidh, "terminal", () -> terminal());
        panel.add(Am_bàr_inneil_deasachaidh);
        JPanel roghainnean = new JPanel(new FlowLayout(FlowLayout.LEADING));
        roghainnean.add(new JLabel(Leubail("class"))); roghainnean.add(Ainm);
        roghainnean.add(new JLabel(Leubail("arguments"))); roghainnean.add(arguments);
        panel.add(roghainnean);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        uinneag.add(panel, BorderLayout.NORTH);
        uinneag.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Leubail("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Meud = Toolkit.getDefaultToolkit().getScreenSize();
        uinneag.setSize(Math.min(1240, Meud.width - 40), Math.min(760, Meud.height - 60));
        uinneag.setLocationRelativeTo(null);
        uinneag.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Leubail("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().ro_shuidhich());
    }
}
