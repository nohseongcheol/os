// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.COL.l_guc;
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
    private final JFrame analaaya = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField wopu_a_ttaaleemüin = new JTextField("source.java", 26);
    private final JTextField name = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void ajachitia(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable aa_inra_awai) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> aa_inra_awai.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(wopu_a_ttaaleemüin.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { ajachitia(exception); }
    }

    private boolean save() {
        try {
            Path anaajaalaa = directory.resolve(wopu_a_ttaaleemüin.getText()).normalize();
            Files.createDirectories(anaajaalaa.getParent());
            Files.writeString(anaajaalaa, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + anaajaalaa + "\n");
            return true;
        } catch (Exception exception) { ajachitia(exception); return false; }
    }

    private int execute(List<String> aluwataaya) throws Exception {
        process = new ProcessBuilder(aluwataaya).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String liinia;
            while ((liinia = reader.readLine()) != null) append(liinia + "\n");
        }
        int result = process.waitFor();
        process = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!save()) return;
        String anaajaalaa = directory.resolve(wopu_a_ttaaleemüin.getText()).toString();
        String className = name.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), anaajaalaa));
                if (run && result == 0) {
                    List<String> aluwataaya = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) aluwataaya.add(parser.sval);
                    execute(aluwataaya);
                }
            } catch (Exception exception) { ajachitia(exception); }
        });
    }

    private void eimale_eraa() {
        Process current = process;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { ajachitia(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(analaaya) == JFileChooser.APPROVE_OPTION) {
            wopu_a_ttaaleemüin.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        analaaya.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        analaaya.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        analaaya.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                eimale_eraa(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel anaajaalaa = new JPanel(new FlowLayout(FlowLayout.LEADING));
        anaajaalaa.add(new JLabel(label("file"))); anaajaalaa.add(wopu_a_ttaaleemüin);
        panel.add(anaajaalaa);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> choose());
        button(toolbar, "save", () -> save());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> eimale_eraa());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Apansajaa = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Apansajaa.add(new JLabel(label("class"))); Apansajaa.add(name);
        Apansajaa.add(new JLabel(label("arguments"))); Apansajaa.add(arguments);
        panel.add(Apansajaa);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        analaaya.add(panel, BorderLayout.NORTH);
        analaaya.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        analaaya.setSize(Math.min(1240, size.width - 40), Math.min(760, size.height - 60));
        analaaya.setLocationRelativeTo(null);
        analaaya.setVisible(true);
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
