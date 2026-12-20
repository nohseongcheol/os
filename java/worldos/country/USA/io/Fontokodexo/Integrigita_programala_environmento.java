// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.USA.l_io;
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
public final class Integrigita_programala_environmento {
    private final JFrame window = new JFrame();
    private final JTextArea Fontokodexo = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("Fontokodexo.java", 26);
    private final JTextField Nomo = new JTextField("Fontokodexo", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Omna_sistemo_mesaji = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return Omna_sistemo_mesaji.getProperty(key, key);
    }

    private void append(String Etiketo) {
        SwingUtilities.invokeLater(() -> {
            output.append(Etiketo);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Eroro(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void butono(JPanel panel, String key, Runnable action) {
        JButton butono = new JButton(label(key));
        butono.addActionListener(event -> action.run());
        panel.add(butono);
    }

    private void load() {
        try {
            Fontokodexo.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            Fontokodexo.setCaretPosition(0);
        } catch (Exception exception) { Eroro(exception); }
    }

    private boolean Konservez_chanji() {
        try {
            Path Arkivo = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Arkivo.getParent());
            Files.writeString(Arkivo, Fontokodexo.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Arkivo + "\n");
            return true;
        } catch (Exception exception) { Eroro(exception); return false; }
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
        if (!Konservez_chanji()) return;
        String Arkivo = directory.resolve(path.getText()).toString();
        String className = Nomo.getText().trim();
        String Etiketo = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Arkivo));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Etiketo));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Eroro(exception); }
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
        catch (Exception exception) { Eroro(exception); }
    }

    private void Selektar_dokumento() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Integrigita_programala_environmento.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Omna_sistemo_mesaji.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        Fontokodexo.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Fontokodexo.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Arkivo = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Arkivo.add(new JLabel(label("file"))); Arkivo.add(path);
        panel.add(Arkivo);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        butono(toolbar, "open", () -> Selektar_dokumento());
        butono(toolbar, "save", () -> Konservez_chanji());
        butono(toolbar, "compile", () -> compile(false));
        butono(toolbar, "run", () -> compile(true));
        butono(toolbar, "stop", () -> stop());
        butono(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Parametri = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Parametri.add(new JLabel(label("class"))); Parametri.add(Nomo);
        Parametri.add(new JLabel(label("arguments"))); Parametri.add(arguments);
        panel.add(Parametri);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Fontokodexo), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Fontokodexo.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Grandeso = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Grandeso.width - 40), Math.min(760, Grandeso.height - 60));
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Integrigita_programala_environmento().initialize());
    }
}
