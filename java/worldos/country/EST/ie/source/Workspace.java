// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.EST.l_ie;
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
    private final JFrame Fenestre = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Rute = new JTextField("source.java", 26);
    private final JTextField Nómine = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Liste_de_missages_del_sistema = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String Etiquette(String key) {
        return Liste_de_missages_del_sistema.getProperty(key, key);
    }

    private void append(String Textu) {
        SwingUtilities.invokeLater(() -> {
            output.append(Textu);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Erra(Exception exception) {
        append(Etiquette("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(Etiquette(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(Rute.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { Erra(exception); }
    }

    private boolean Publicar_changes() {
        try {
            Path Figura = directory.resolve(Rute.getText()).normalize();
            Files.createDirectories(Figura.getParent());
            Files.writeString(Figura, source.getText(), StandardCharsets.UTF_8);
            append(Etiquette("save") + ": " + Figura + "\n");
            return true;
        } catch (Exception exception) { Erra(exception); return false; }
    }

    private int execute(List<String> command) throws Exception {
        process = new ProcessBuilder(command).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = process.waitFor();
        process = null;
        append(Etiquette("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Publicar_changes()) return;
        String Figura = directory.resolve(Rute.getText()).toString();
        String className = Nómine.getText().trim();
        String Textu = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Figura));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Textu));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Erra(exception); }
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
        catch (Exception exception) { Erra(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(Fenestre) == JFileChooser.APPROVE_OPTION) {
            Rute.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Liste_de_missages_del_sistema.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        Fenestre.setTitle(Etiquette("workspace") + " · WorldOS " + Etiquette("identity"));
        Fenestre.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenestre.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Figura = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Figura.add(new JLabel(Etiquette("file"))); Figura.add(Rute);
        panel.add(Figura);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> choose());
        button(toolbar, "save", () -> Publicar_changes());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> stop());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Configurationes = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Configurationes.add(new JLabel(Etiquette("class"))); Configurationes.add(Nómine);
        Configurationes.add(new JLabel(Etiquette("arguments"))); Configurationes.add(arguments);
        panel.add(Configurationes);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        Fenestre.add(panel, BorderLayout.NORTH);
        Fenestre.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiquette("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Grandore = Toolkit.getDefaultToolkit().getScreenSize();
        Fenestre.setSize(Math.min(1240, Grandore.width - 40), Math.min(760, Grandore.height - 60));
        Fenestre.setLocationRelativeTo(null);
        Fenestre.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Etiquette("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().initialize());
    }
}
