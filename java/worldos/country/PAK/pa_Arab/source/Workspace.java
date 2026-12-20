// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PAK.l_pa_Arab;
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
    private final JFrame کھڑکی = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField راہ = new JTextField("source.java", 26);
    private final JTextField name = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process عمل;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void نقص(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void بٹن(JPanel panel, String key, Runnable action) {
        JButton بٹن = new JButton(label(key));
        بٹن.addActionListener(واقعہ -> action.run());
        panel.add(بٹن);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(راہ.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { نقص(exception); }
    }

    private boolean محفوظ_کرو() {
        try {
            Path فائل = directory.resolve(راہ.getText()).normalize();
            Files.createDirectories(فائل.getParent());
            Files.writeString(فائل, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + فائل + "\n");
            return true;
        } catch (Exception exception) { نقص(exception); return false; }
    }

    private int execute(List<String> حکم) throws Exception {
        عمل = new ProcessBuilder(حکم).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(عمل.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = عمل.waitFor();
        عمل = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!محفوظ_کرو()) return;
        String فائل = directory.resolve(راہ.getText()).toString();
        String className = name.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), فائل));
                if (run && result == 0) {
                    List<String> حکم = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) حکم.add(parser.sval);
                    execute(حکم);
                }
            } catch (Exception exception) { نقص(exception); }
        });
    }

    private void روکو() {
        Process current = عمل;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { نقص(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(کھڑکی) == JFileChooser.APPROVE_OPTION) {
            راہ.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void آغاز_کرو() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        کھڑکی.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        کھڑکی.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        کھڑکی.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent واقعہ) {
                روکو(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel فائل = new JPanel(new FlowLayout(FlowLayout.LEADING));
        فائل.add(new JLabel(label("file"))); فائل.add(راہ);
        panel.add(فائل);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        بٹن(toolbar, "open", () -> choose());
        بٹن(toolbar, "save", () -> محفوظ_کرو());
        بٹن(toolbar, "compile", () -> compile(false));
        بٹن(toolbar, "run", () -> compile(true));
        بٹن(toolbar, "stop", () -> روکو());
        بٹن(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel سیٹنگاں = new JPanel(new FlowLayout(FlowLayout.LEADING));
        سیٹنگاں.add(new JLabel(label("class"))); سیٹنگاں.add(name);
        سیٹنگاں.add(new JLabel(label("arguments"))); سیٹنگاں.add(arguments);
        panel.add(سیٹنگاں);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        کھڑکی.add(panel, BorderLayout.NORTH);
        کھڑکی.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        کھڑکی.setSize(Math.min(1240, size.width - 40), Math.min(760, size.height - 60));
        کھڑکی.setLocationRelativeTo(null);
        کھڑکی.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().آغاز_کرو());
    }
}
