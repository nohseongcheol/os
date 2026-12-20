// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ECU.l_qu;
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
    private final JTextArea Pukyu_qillqa = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("Pukyu_qillqa.java", 26);
    private final JTextField name = new JTextField("Pukyu_qillqa", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties MediaWiki_p_tukuy_willayninkuna = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return MediaWiki_p_tukuy_willayninkuna.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Pantasqa(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            Pukyu_qillqa.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            Pukyu_qillqa.setCaretPosition(0);
        } catch (Exception exception) { Pantasqa(exception); }
    }

    private boolean Hukchasqata_waqaychay() {
        try {
            Path Rikcha = directory.resolve(path.getText()).normalize();
            Files.createDirectories(Rikcha.getParent());
            Files.writeString(Rikcha, Pukyu_qillqa.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Rikcha + "\n");
            return true;
        } catch (Exception exception) { Pantasqa(exception); return false; }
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
        if (!Hukchasqata_waqaychay()) return;
        String Rikcha = directory.resolve(path.getText()).toString();
        String className = name.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Rikcha));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Pantasqa(exception); }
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
        catch (Exception exception) { Pantasqa(exception); }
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
            MediaWiki_p_tukuy_willayninkuna.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        Pukyu_qillqa.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Pukyu_qillqa.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Rikcha = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Rikcha.add(new JLabel(label("file"))); Rikcha.add(path);
        panel.add(Rikcha);
        JPanel Llamk_apunapaq_butunnintin_uma_siq_i = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "open", () -> choose());
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "save", () -> Hukchasqata_waqaychay());
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "compile", () -> compile(false));
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "run", () -> compile(true));
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "stop", () -> stop());
        button(Llamk_apunapaq_butunnintin_uma_siq_i, "terminal", () -> terminal());
        panel.add(Llamk_apunapaq_butunnintin_uma_siq_i);
        JPanel Churasqakuna = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Churasqakuna.add(new JLabel(label("class"))); Churasqakuna.add(name);
        Churasqakuna.add(new JLabel(label("arguments"))); Churasqakuna.add(arguments);
        panel.add(Churasqakuna);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Pukyu_qillqa), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Pukyu_qillqa.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Hatun_kay = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, Hatun_kay.width - 40), Math.min(760, Hatun_kay.height - 60));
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
