// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SEN.l_wo;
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
    private final JFrame palanteer = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Yoonu_jëmale = new JTextField("source.java", 26);
    private final JTextField name = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process yokkute;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            output.append(Tekst);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void njumte(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable action) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(Yoonu_jëmale.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { njumte(exception); }
    }

    private boolean save() {
        try {
            Path bara_denc = directory.resolve(Yoonu_jëmale.getText()).normalize();
            Files.createDirectories(bara_denc.getParent());
            Files.writeString(bara_denc, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + bara_denc + "\n");
            return true;
        } catch (Exception exception) { njumte(exception); return false; }
    }

    private int execute(List<String> ndigel) throws Exception {
        yokkute = new ProcessBuilder(ndigel).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(yokkute.getInputStream(), StandardCharsets.UTF_8))) {
            String buum;
            while ((buum = reader.readLine()) != null) append(buum + "\n");
        }
        int result = yokkute.waitFor();
        yokkute = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!save()) return;
        String bara_denc = directory.resolve(Yoonu_jëmale.getText()).toString();
        String className = name.getText().trim();
        String Tekst = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), bara_denc));
                if (run && result == 0) {
                    List<String> ndigel = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Tekst));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) ndigel.add(parser.sval);
                    execute(ndigel);
                }
            } catch (Exception exception) { njumte(exception); }
        });
    }

    private void tees() {
        Process current = yokkute;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { njumte(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(palanteer) == JFileChooser.APPROVE_OPTION) {
            Yoonu_jëmale.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void doortal() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        palanteer.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        palanteer.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        palanteer.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                tees(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel bara_denc = new JPanel(new FlowLayout(FlowLayout.LEADING));
        bara_denc.add(new JLabel(label("file"))); bara_denc.add(Yoonu_jëmale);
        panel.add(bara_denc);
        JPanel Banqaasu_jumtukaayu_coppite = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Banqaasu_jumtukaayu_coppite, "open", () -> choose());
        button(Banqaasu_jumtukaayu_coppite, "save", () -> save());
        button(Banqaasu_jumtukaayu_coppite, "compile", () -> compile(false));
        button(Banqaasu_jumtukaayu_coppite, "run", () -> compile(true));
        button(Banqaasu_jumtukaayu_coppite, "stop", () -> tees());
        button(Banqaasu_jumtukaayu_coppite, "terminal", () -> terminal());
        panel.add(Banqaasu_jumtukaayu_coppite);
        JPanel Jekkal_yi = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Jekkal_yi.add(new JLabel(label("class"))); Jekkal_yi.add(name);
        Jekkal_yi.add(new JLabel(label("arguments"))); Jekkal_yi.add(arguments);
        panel.add(Jekkal_yi);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        palanteer.add(panel, BorderLayout.NORTH);
        palanteer.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Dayoo = Toolkit.getDefaultToolkit().getScreenSize();
        palanteer.setSize(Math.min(1240, Dayoo.width - 40), Math.min(760, Dayoo.height - 60));
        palanteer.setLocationRelativeTo(null);
        palanteer.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().doortal());
    }
}
