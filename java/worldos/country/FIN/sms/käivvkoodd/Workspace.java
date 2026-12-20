// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.FIN.l_sms;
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
    private final JTextArea käivvkoodd = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("käivvkoodd.java", 26);
    private final JTextField Nõmm = new JTextField("käivvkoodd", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Riâžldõksaaǥǥ = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process proseʹss;

    private String label(String key) {
        return Riâžldõksaaǥǥ.getProperty(key, key);
    }

    private void append(String Teʹkstt) {
        SwingUtilities.invokeLater(() -> {
            output.append(Teʹkstt);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Vââʹǩǩ(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            käivvkoodd.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            käivvkoodd.setCaretPosition(0);
        } catch (Exception exception) { Vââʹǩǩ(exception); }
    }

    private boolean Ruõkk_muttsid() {
        try {
            Path Teâttõs = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Teâttõs.getParent());
            Files.writeString(Teâttõs, käivvkoodd.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Teâttõs + "\n");
            return true;
        } catch (Exception exception) { Vââʹǩǩ(exception); return false; }
    }

    private int execute(List<String> command) throws Exception {
        proseʹss = new ProcessBuilder(command).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(proseʹss.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = proseʹss.waitFor();
        proseʹss = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Ruõkk_muttsid()) return;
        String Teâttõs = directory.resolve(path.getText()).toString();
        String className = Nõmm.getText().trim();
        String Teʹkstt = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Teâttõs));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Teʹkstt));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Vââʹǩǩ(exception); }
        });
    }

    private void stop() {
        Process current = proseʹss;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Vââʹǩǩ(exception); }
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
            Riâžldõksaaǥǥ.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        käivvkoodd.setFont(new Font("Monospaced", Font.PLAIN, 17));
        käivvkoodd.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Teâttõs = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Teâttõs.add(new JLabel(label("file"))); Teâttõs.add(path);
        panel.add(Teâttõs);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> choose());
        button(toolbar, "save", () -> Ruõkk_muttsid());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> stop());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Asetõõzz = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Asetõõzz.add(new JLabel(label("class"))); Asetõõzz.add(Nõmm);
        Asetõõzz.add(new JLabel(label("arguments"))); Asetõõzz.add(arguments);
        panel.add(Asetõõzz);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(käivvkoodd), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        käivvkoodd.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Šorradvuõtt = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Šorradvuõtt.width - 40), Math.min(760, Šorradvuõtt.height - 60));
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
