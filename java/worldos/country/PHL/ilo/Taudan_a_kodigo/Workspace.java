// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PHL.l_ilo;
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
    private final JTextArea Taudan_a_kodigo = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("Taudan_a_kodigo.java", 26);
    private final JTextField Nagan = new JTextField("Taudan_a_kodigo", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Dagiti_mensahe_ti_sistema = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return Dagiti_mensahe_ti_sistema.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Biddut(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            Taudan_a_kodigo.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            Taudan_a_kodigo.setCaretPosition(0);
        } catch (Exception exception) { Biddut(exception); }
    }

    private boolean Idulin_dagiti_binaliwan() {
        try {
            Path Papeles = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Papeles.getParent());
            Files.writeString(Papeles, Taudan_a_kodigo.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Papeles + "\n");
            return true;
        } catch (Exception exception) { Biddut(exception); return false; }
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
        if (!Idulin_dagiti_binaliwan()) return;
        String Papeles = directory.resolve(path.getText()).toString();
        String className = Nagan.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Papeles));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Biddut(exception); }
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
        catch (Exception exception) { Biddut(exception); }
    }

    private void Agpili_iti_papeles() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Dagiti_mensahe_ti_sistema.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        Taudan_a_kodigo.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Taudan_a_kodigo.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Papeles = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Papeles.add(new JLabel(label("file"))); Papeles.add(path);
        panel.add(Papeles);
        JPanel Baras_ti_ramit_ti_panagurnos = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Baras_ti_ramit_ti_panagurnos, "open", () -> Agpili_iti_papeles());
        button(Baras_ti_ramit_ti_panagurnos, "save", () -> Idulin_dagiti_binaliwan());
        button(Baras_ti_ramit_ti_panagurnos, "compile", () -> compile(false));
        button(Baras_ti_ramit_ti_panagurnos, "run", () -> compile(true));
        button(Baras_ti_ramit_ti_panagurnos, "stop", () -> stop());
        button(Baras_ti_ramit_ti_panagurnos, "terminal", () -> terminal());
        panel.add(Baras_ti_ramit_ti_panagurnos);
        JPanel Dagiti_pannakaisaad = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Dagiti_pannakaisaad.add(new JLabel(label("class"))); Dagiti_pannakaisaad.add(Nagan);
        Dagiti_pannakaisaad.add(new JLabel(label("arguments"))); Dagiti_pannakaisaad.add(arguments);
        panel.add(Dagiti_pannakaisaad);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Taudan_a_kodigo), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Taudan_a_kodigo.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Kadakkel = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Kadakkel.width - 40), Math.min(760, Kadakkel.height - 60));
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
