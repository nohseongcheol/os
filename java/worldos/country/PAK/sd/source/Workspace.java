// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PAK.l_sd;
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
    private final JFrame دري = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField راههه = new JTextField("source.java", 26);
    private final JTextField نالو = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties سرشتائي_نياپا = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process عمل_a7054519;

    private String label(String key) {
        return سرشتائي_نياپا.getProperty(key, key);
    }

    private void append(String متن) {
        SwingUtilities.invokeLater(() -> {
            output.append(متن);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void نقص(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void بٽن(JPanel panel, String key, Runnable عمل) {
        JButton بٽن = new JButton(label(key));
        بٽن.addActionListener(واقعو -> عمل.run());
        panel.add(بٽن);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(راههه.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { نقص(exception); }
    }

    private boolean محفوظ_ڪريو() {
        try {
            Path فائل = directory.resolve(راههه.getText()).normalize();
            Files.createDirectories(فائل.getParent());
            Files.writeString(فائل, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + فائل + "\n");
            return true;
        } catch (Exception exception) { نقص(exception); return false; }
    }

    private int execute(List<String> حڪم) throws Exception {
        عمل_a7054519 = new ProcessBuilder(حڪم).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(عمل_a7054519.getInputStream(), StandardCharsets.UTF_8))) {
            String لڪير;
            while ((لڪير = reader.readLine()) != null) append(لڪير + "\n");
        }
        int result = عمل_a7054519.waitFor();
        عمل_a7054519 = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!محفوظ_ڪريو()) return;
        String فائل = directory.resolve(راههه.getText()).toString();
        String className = نالو.getText().trim();
        String متن = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), فائل));
                if (run && result == 0) {
                    List<String> حڪم = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(متن));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) حڪم.add(parser.sval);
                    execute(حڪم);
                }
            } catch (Exception exception) { نقص(exception); }
        });
    }

    private void روڪيو() {
        Process current = عمل_a7054519;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { نقص(exception); }
    }

    private void ڪو_فائيل_چونڊِو() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(دري) == JFileChooser.APPROVE_OPTION) {
            راههه.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void شروع_ڪريو() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            سرشتائي_نياپا.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        دري.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        دري.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        دري.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent واقعو) {
                روڪيو(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel فائل = new JPanel(new FlowLayout(FlowLayout.LEADING));
        فائل.add(new JLabel(label("file"))); فائل.add(راههه);
        panel.add(فائل);
        JPanel سنوار_اوزار_پٽي = new JPanel(new FlowLayout(FlowLayout.LEADING));
        بٽن(سنوار_اوزار_پٽي, "open", () -> ڪو_فائيل_چونڊِو());
        بٽن(سنوار_اوزار_پٽي, "save", () -> محفوظ_ڪريو());
        بٽن(سنوار_اوزار_پٽي, "compile", () -> compile(false));
        بٽن(سنوار_اوزار_پٽي, "run", () -> compile(true));
        بٽن(سنوار_اوزار_پٽي, "stop", () -> روڪيو());
        بٽن(سنوار_اوزار_پٽي, "terminal", () -> terminal());
        panel.add(سنوار_اوزار_پٽي);
        JPanel سيٽنگون = new JPanel(new FlowLayout(FlowLayout.LEADING));
        سيٽنگون.add(new JLabel(label("class"))); سيٽنگون.add(نالو);
        سيٽنگون.add(new JLabel(label("arguments"))); سيٽنگون.add(arguments);
        panel.add(سيٽنگون);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        دري.add(panel, BorderLayout.NORTH);
        دري.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ماپَ = Toolkit.getDefaultToolkit().getScreenSize();
        دري.setSize(Math.min(1240, ماپَ.width - 40), Math.min(760, ماپَ.height - 60));
        دري.setLocationRelativeTo(null);
        دري.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().شروع_ڪريو());
    }
}
