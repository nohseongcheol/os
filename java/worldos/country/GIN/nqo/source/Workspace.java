// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GIN.l_nqo;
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
    private final JTextField ߕߐ߮ = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties ߞߊ߲ߞߋ_ߗߋߛߓߍ_ߟߎ߬ = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return ߞߊ߲ߞߋ_ߗߋߛߓߍ_ߟߎ߬.getProperty(key, key);
    }

    private void append(String ߞߟߏߘߋ߲) {
        SwingUtilities.invokeLater(() -> {
            output.append(ߞߟߏߘߋ߲);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void ߝߎ߬ߕߎ߲߬ߕߌ(Exception exception) {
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
        } catch (Exception exception) { ߝߎ߬ߕߎ߲߬ߕߌ(exception); }
    }

    private boolean ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲_ߠߊߞߎ߲߬ߘߎ߬() {
        try {
            Path ߞߐߕߐ߮ = directory.resolve(path.getText()).normalize();
            Files.createDirectories(ߞߐߕߐ߮.getParent());
            Files.writeString(ߞߐߕߐ߮, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + ߞߐߕߐ߮ + "\n");
            return true;
        } catch (Exception exception) { ߝߎ߬ߕߎ߲߬ߕߌ(exception); return false; }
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
        if (!ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲_ߠߊߞߎ߲߬ߘߎ߬()) return;
        String ߞߐߕߐ߮ = directory.resolve(path.getText()).toString();
        String className = ߕߐ߮.getText().trim();
        String ߞߟߏߘߋ߲ = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), ߞߐߕߐ߮));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(ߞߟߏߘߋ߲));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { ߝߎ߬ߕߎ߲߬ߕߌ(exception); }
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
        catch (Exception exception) { ߝߎ߬ߕߎ߲߬ߕߌ(exception); }
    }

    private void ߞߐߕߐ߮_ߘߏ߫_ߓߊߕߐ߬ߡߐ߲߬() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ߞߊ߲ߞߋ_ߗߋߛߓߍ_ߟߎ߬.load(reader);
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
        JPanel ߞߐߕߐ߮ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ߞߐߕߐ߮.add(new JLabel(label("file"))); ߞߐߕߐ߮.add(path);
        panel.add(ߞߐߕߐ߮);
        JPanel ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "open", () -> ߞߐߕߐ߮_ߘߏ߫_ߓߊߕߐ߬ߡߐ߲߬());
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "save", () -> ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲_ߠߊߞߎ߲߬ߘߎ߬());
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "compile", () -> compile(false));
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "run", () -> compile(true));
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "stop", () -> stop());
        button(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲, "terminal", () -> terminal());
        panel.add(ߖߐ߯ߙߊ߲߫_ߝߙߊߕߌ_ߡߊ߬ߦߟߍ߬ߡߊ߲߬ߠߌ߲);
        JPanel ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ.add(new JLabel(label("class"))); ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ.add(ߕߐ߮);
        ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ.add(new JLabel(label("arguments"))); ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ.add(arguments);
        panel.add(ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ߢߊ߲ߞߊ߲ = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, ߢߊ߲ߞߊ߲.width - 40), Math.min(760, ߢߊ߲ߞߊ߲.height - 60));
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
