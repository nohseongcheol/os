// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.RUS.l_sah;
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
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("source.java", 26);
    private final JTextField Аата = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Тиһик_биллэриилэрэ = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return Тиһик_биллэриилэрэ.getProperty(key, key);
    }

    private void append(String Ыстатыйаҕа_көстөрө) {
        SwingUtilities.invokeLater(() -> {
            output.append(Ыстатыйаҕа_көстөрө);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Алҕас(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { Алҕас(exception); }
    }

    private boolean Уларытыылары_бигэргэтии() {
        try {
            Path Билэ = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Билэ.getParent());
            Files.writeString(Билэ, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Билэ + "\n");
            return true;
        } catch (Exception exception) { Алҕас(exception); return false; }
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
        if (!Уларытыылары_бигэргэтии()) return;
        String Билэ = directory.resolve(path.getText()).toString();
        String className = Аата.getText().trim();
        String Ыстатыйаҕа_көстөрө = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Билэ));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Ыстатыйаҕа_көстөрө));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Алҕас(exception); }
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
        catch (Exception exception) { Алҕас(exception); }
    }

    private void Билэни_тал() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Тиһик_биллэриилэрэ.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Билэ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Билэ.add(new JLabel(label("file"))); Билэ.add(path);
        panel.add(Билэ);
        JPanel Көннөрүү_хаптаһына_панель = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Көннөрүү_хаптаһына_панель, "open", () -> Билэни_тал());
        button(Көннөрүү_хаптаһына_панель, "save", () -> Уларытыылары_бигэргэтии());
        button(Көннөрүү_хаптаһына_панель, "compile", () -> compile(false));
        button(Көннөрүү_хаптаһына_панель, "run", () -> compile(true));
        button(Көннөрүү_хаптаһына_панель, "stop", () -> stop());
        button(Көннөрүү_хаптаһына_панель, "terminal", () -> terminal());
        panel.add(Көннөрүү_хаптаһына_панель);
        JPanel Туруоруулар = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Туруоруулар.add(new JLabel(label("class"))); Туруоруулар.add(Аата);
        Туруоруулар.add(new JLabel(label("arguments"))); Туруоруулар.add(arguments);
        panel.add(Туруоруулар);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Кээмэйэ = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Кээмэйэ.width - 40), Math.min(760, Кээмэйэ.height - 60));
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
