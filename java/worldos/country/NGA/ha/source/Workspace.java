// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NGA.l_ha;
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
    private final JFrame taga = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Hanyar_shiga = new JTextField("source.java", 26);
    private final JTextField Suna = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process haryar_aikin_na_ura;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String Rubutu) {
        SwingUtilities.invokeLater(() -> {
            output.append(Rubutu);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Kuskure(Exception banbanchi) {
        append(label("error") + ": " + banbanchi.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Aiki) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> Aiki.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(Hanyar_shiga.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception banbanchi) { Kuskure(banbanchi); }
    }

    private boolean Adanawa() {
        try {
            Path Fayil = directory.resolve(Hanyar_shiga.getText()).normalize();
            Files.createDirectories(Fayil.getParent());
            Files.writeString(Fayil, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Fayil + "\n");
            return true;
        } catch (Exception banbanchi) { Kuskure(banbanchi); return false; }
    }

    private int execute(List<String> Umarni) throws Exception {
        haryar_aikin_na_ura = new ProcessBuilder(Umarni).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(haryar_aikin_na_ura.getInputStream(), StandardCharsets.UTF_8))) {
            String Layi;
            while ((Layi = reader.readLine()) != null) append(Layi + "\n");
        }
        int result = haryar_aikin_na_ura.waitFor();
        haryar_aikin_na_ura = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean Tafiyar_da) {
        if (!Adanawa()) return;
        String Fayil = directory.resolve(Hanyar_shiga.getText()).toString();
        String Aji = Suna.getText().trim();
        String Rubutu = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Fayil));
                if (Tafiyar_da && result == 0) {
                    List<String> Umarni = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Aji));
                    StreamTokenizer tatsar_manhaja = new StreamTokenizer(new StringReader(Rubutu));
                    tatsar_manhaja.resetSyntax(); tatsar_manhaja.wordChars(33, 65535); tatsar_manhaja.whitespaceChars(0, 32);
                    tatsar_manhaja.quoteChar('"'); tatsar_manhaja.quoteChar('\'');
                    while (tatsar_manhaja.nextToken() != StreamTokenizer.TT_EOF) Umarni.add(tatsar_manhaja.sval);
                    execute(Umarni);
                }
            } catch (Exception banbanchi) { Kuskure(banbanchi); }
        });
    }

    private void Tsai_da() {
        Process current = haryar_aikin_na_ura;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception banbanchi) { Kuskure(banbanchi); }
    }

    private void Zaɓi_fayil() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(taga) == JFileChooser.APPROVE_OPTION) {
            Hanyar_shiga.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void Farko() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception banbanchi) { throw new IllegalStateException(banbanchi); }
        taga.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        taga.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        taga.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                Tsai_da(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Fayil = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fayil.add(new JLabel(label("file"))); Fayil.add(Hanyar_shiga);
        panel.add(Fayil);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> Zaɓi_fayil());
        button(toolbar, "save", () -> Adanawa());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> Tsai_da());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Saituttuka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Saituttuka.add(new JLabel(label("class"))); Saituttuka.add(Suna);
        Saituttuka.add(new JLabel(label("arguments"))); Saituttuka.add(arguments);
        panel.add(Saituttuka);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        taga.add(panel, BorderLayout.NORTH);
        taga.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Girma = Toolkit.getDefaultToolkit().getScreenSize();
        taga.setSize(Math.min(1240, Girma.width - 40), Math.min(760, Girma.height - 60));
        taga.setLocationRelativeTo(null);
        taga.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().Farko());
    }
}
