// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.THA.l_shn;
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
    private final JTextArea မၢႆၶူတ်ႉငဝ်ႈငႃႇ = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField path = new JTextField("မၢႆၶူတ်ႉငဝ်ႈငႃႇ.java", 26);
    private final JTextField ၸိုဝ်ႈ = new JTextField("မၢႆၶူတ်ႉငဝ်ႈငႃႇ", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties ၶေႃႈၶၢဝ်ႇ_ပိူင်သၢင်ႈ = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return ၶေႃႈၶၢဝ်ႇ_ပိူင်သၢင်ႈ.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void ၽိတ်းပိူင်ႈ(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            မၢႆၶူတ်ႉငဝ်ႈငႃႇ.setText(Files.readString(directory.resolve(path.getText()), StandardCharsets.UTF_8));
            မၢႆၶူတ်ႉငဝ်ႈငႃႇ.setCaretPosition(0);
        } catch (Exception exception) { ၽိတ်းပိူင်ႈ(exception); }
    }

    private boolean သိမ်းလွင်ႈလႅၵ်ႈလၢႆႈ() {
        try {
            Path ၾၢႆႇ = directory.resolve(path.getText()).normalize();
            Files.createDirectories(ၾၢႆႇ.getParent());
            Files.writeString(ၾၢႆႇ, မၢႆၶူတ်ႉငဝ်ႈငႃႇ.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + ၾၢႆႇ + "\n");
            return true;
        } catch (Exception exception) { ၽိတ်းပိူင်ႈ(exception); return false; }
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
        if (!သိမ်းလွင်ႈလႅၵ်ႈလၢႆႈ()) return;
        String ၾၢႆႇ = directory.resolve(path.getText()).toString();
        String className = ၸိုဝ်ႈ.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), ၾၢႆႇ));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { ၽိတ်းပိူင်ႈ(exception); }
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
        catch (Exception exception) { ၽိတ်းပိူင်ႈ(exception); }
    }

    private void လိူၵ်ႈၾၢႆႇ() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ၶေႃႈၶၢဝ်ႇ_ပိူင်သၢင်ႈ.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        မၢႆၶူတ်ႉငဝ်ႈငႃႇ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        မၢႆၶူတ်ႉငဝ်ႈငႃႇ.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel ၾၢႆႇ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ၾၢႆႇ.add(new JLabel(label("file"))); ၾၢႆႇ.add(path);
        panel.add(ၾၢႆႇ);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> လိူၵ်ႈၾၢႆႇ());
        button(toolbar, "save", () -> သိမ်းလွင်ႈလႅၵ်ႈလၢႆႈ());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> stop());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel ၵၢၼ်လိူၵ်ႈၶၼ် = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ၵၢၼ်လိူၵ်ႈၶၼ်.add(new JLabel(label("class"))); ၵၢၼ်လိူၵ်ႈၶၼ်.add(ၸိုဝ်ႈ);
        ၵၢၼ်လိူၵ်ႈၶၼ်.add(new JLabel(label("arguments"))); ၵၢၼ်လိူၵ်ႈၶၼ်.add(arguments);
        panel.add(ၵၢၼ်လိူၵ်ႈၶၼ်);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(မၢႆၶူတ်ႉငဝ်ႈငႃႇ), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        မၢႆၶူတ်ႉငဝ်ႈငႃႇ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension သႅၼ်း = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, သႅၼ်း.width - 40), Math.min(760, သႅၼ်း.height - 60));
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
