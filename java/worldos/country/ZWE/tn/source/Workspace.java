// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ZWE.l_tn;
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
    private final JFrame fensetere = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField tsela = new JTextField("source.java", 26);
    private final JTextField name = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Melaetsa_ya_maranyane = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Thulaganyo;

    private String label(String key) {
        return Melaetsa_ya_maranyane.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void phoso(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(tsela.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { phoso(exception); }
    }

    private boolean save() {
        try {
            Path faele = directory.resolve(tsela.getText()).normalize();
            Files.createDirectories(faele.getParent());
            Files.writeString(faele, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + faele + "\n");
            return true;
        } catch (Exception exception) { phoso(exception); return false; }
    }

    private int execute(List<String> Taelo) throws Exception {
        Thulaganyo = new ProcessBuilder(Taelo).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Thulaganyo.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = Thulaganyo.waitFor();
        Thulaganyo = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!save()) return;
        String faele = directory.resolve(tsela.getText()).toString();
        String className = name.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), faele));
                if (run && result == 0) {
                    List<String> Taelo = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) Taelo.add(parser.sval);
                    execute(Taelo);
                }
            } catch (Exception exception) { phoso(exception); }
        });
    }

    private void emisa() {
        Process current = Thulaganyo;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { phoso(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(fensetere) == JFileChooser.APPROVE_OPTION) {
            tsela.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void go_baakanyetsa_tiriso() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Melaetsa_ya_maranyane.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        fensetere.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        fensetere.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fensetere.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                emisa(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel faele = new JPanel(new FlowLayout(FlowLayout.LEADING));
        faele.add(new JLabel(label("file"))); faele.add(tsela);
        panel.add(faele);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> choose());
        button(toolbar, "save", () -> save());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> emisa());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Didirisiwa = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Didirisiwa.add(new JLabel(label("class"))); Didirisiwa.add(name);
        Didirisiwa.add(new JLabel(label("arguments"))); Didirisiwa.add(arguments);
        panel.add(Didirisiwa);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        fensetere.add(panel, BorderLayout.NORTH);
        fensetere.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        fensetere.setSize(Math.min(1240, size.width - 40), Math.min(760, size.height - 60));
        fensetere.setLocationRelativeTo(null);
        fensetere.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().go_baakanyetsa_tiriso());
    }
}
