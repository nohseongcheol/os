// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRN.l_kaa;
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
    private final JFrame window = new JFrame();
    private final JTextArea derek_kodı = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("derek_kodı.java", 26);
    private final JTextField At = new JTextField("derek_kodı", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Sistema_xabarları = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return Sistema_xabarları.getProperty(key, key);
    }

    private void append(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            output.append(Tekst);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Qátelik(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            derek_kodı.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            derek_kodı.setCaretPosition(0);
        } catch (Exception exception) { Qátelik(exception); }
    }

    private boolean Ózgerislerdi_saqlaw() {
        try {
            Path Fayl_beti = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Fayl_beti.getParent());
            Files.writeString(Fayl_beti, derek_kodı.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Fayl_beti + "\n");
            return true;
        } catch (Exception exception) { Qátelik(exception); return false; }
    }

    private int execute(List<String> command) throws Exception {
        process = new ProcessBuilder(command).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = process.waitFor();
        process = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Ózgerislerdi_saqlaw()) return;
        String Fayl_beti = directory.resolve(path.getText()).toString();
        String className = At.getText().trim();
        String Tekst = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Fayl_beti));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Tekst));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Qátelik(exception); }
        });
    }

    private void stop() {
        Process current = process;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Qátelik(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Sistema_xabarları.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        derek_kodı.setFont(new Font("Monospaced", Font.PLAIN, 17));
        derek_kodı.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Fayl_beti = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fayl_beti.add(new JLabel(label("file"))); Fayl_beti.add(path);
        panel.add(Fayl_beti);
        JPanel Redaktorlaw_ásbapları_paneli = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Redaktorlaw_ásbapları_paneli, "open", () -> choose());
        button(Redaktorlaw_ásbapları_paneli, "save", () -> Ózgerislerdi_saqlaw());
        button(Redaktorlaw_ásbapları_paneli, "compile", () -> compile(false));
        button(Redaktorlaw_ásbapları_paneli, "run", () -> compile(true));
        button(Redaktorlaw_ásbapları_paneli, "stop", () -> stop());
        button(Redaktorlaw_ásbapları_paneli, "terminal", () -> terminal());
        panel.add(Redaktorlaw_ásbapları_paneli);
        JPanel Sazlawlar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Sazlawlar.add(new JLabel(label("class"))); Sazlawlar.add(At);
        Sazlawlar.add(new JLabel(label("arguments"))); Sazlawlar.add(arguments);
        panel.add(Sazlawlar);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(derek_kodı), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        derek_kodı.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Kólem = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Kólem.width - 40), Math.min(760, Kólem.height - 60));
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().initialize());
    }
}
