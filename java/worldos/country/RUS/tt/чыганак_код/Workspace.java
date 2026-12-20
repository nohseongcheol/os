// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.RUS.l_tt;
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
    private final JFrame тәрәз = new JFrame();
    private final JTextArea чыганак_код = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Yul = new JTextField("чыганак_код.java", 26);
    private final JTextField İsem = new JTextField("чыганак_код", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Процесс;

    private String Yazma(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String Mäten) {
        SwingUtilities.invokeLater(() -> {
            output.append(Mäten);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Хата(Exception exception) {
        append(Yazma("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Гамәл) {
        JButton button = new JButton(Yazma(key));
        button.addActionListener(вакыйга -> Гамәл.run());
        panel.add(button);
    }

    private void load() {
        try {
            чыганак_код.setText(Files.readString(directory.resolve(Yul.getText()), StandardCharsets.UTF_8));
            чыганак_код.setCaretPosition(0);
        } catch (Exception exception) { Хата(exception); }
    }

    private boolean Saqla() {
        try {
            Path Birem = directory.resolve(Yul.getText()).normalize();
            Files.createDirectories(Birem.getParent());
            Files.writeString(Birem, чыганак_код.getText(), StandardCharsets.UTF_8);
            append(Yazma("save") + ": " + Birem + "\n");
            return true;
        } catch (Exception exception) { Хата(exception); return false; }
    }

    private int Башкару(List<String> команда) throws Exception {
        Процесс = new ProcessBuilder(команда).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Процесс.getInputStream(), StandardCharsets.UTF_8))) {
            String юл;
            while ((юл = reader.readLine()) != null) append(юл + "\n");
        }
        int result = Процесс.waitFor();
        Процесс = null;
        append(Yazma("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Saqla()) return;
        String Birem = directory.resolve(Yul.getText()).toString();
        String className = İsem.getText().trim();
        String Mäten = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = Башкару(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Birem));
                if (run && result == 0) {
                    List<String> команда = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Mäten));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) команда.add(parser.sval);
                    Башкару(команда);
                }
            } catch (Exception exception) { Хата(exception); }
        });
    }

    private void туктату() {
        Process current = Процесс;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Хата(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(тәрәз) == JFileChooser.APPROVE_OPTION) {
            Yul.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void инициализацияләү() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        тәрәз.setTitle(Yazma("workspace") + " · WorldOS " + Yazma("identity"));
        тәрәз.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        тәрәз.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent вакыйга) {
                туктату(); worker.shutdownNow(); System.exit(0);
            }
        });
        чыганак_код.setFont(new Font("Monospaced", Font.PLAIN, 17));
        чыганак_код.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Birem = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Birem.add(new JLabel(Yazma("file"))); Birem.add(Yul);
        panel.add(Birem);
        JPanel кораллар_паниле = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(кораллар_паниле, "open", () -> choose());
        button(кораллар_паниле, "save", () -> Saqla());
        button(кораллар_паниле, "compile", () -> compile(false));
        button(кораллар_паниле, "run", () -> compile(true));
        button(кораллар_паниле, "stop", () -> туктату());
        button(кораллар_паниле, "terminal", () -> terminal());
        panel.add(кораллар_паниле);
        JPanel Caylaw = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Caylaw.add(new JLabel(Yazma("class"))); Caylaw.add(İsem);
        Caylaw.add(new JLabel(Yazma("arguments"))); Caylaw.add(arguments);
        panel.add(Caylaw);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(чыганак_код), new JScrollPane(output));
        split.setResizeWeight(0.72);
        тәрәз.add(panel, BorderLayout.NORTH);
        тәрәз.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Yazma("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        чыганак_код.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Olılıq = Toolkit.getDefaultToolkit().getScreenSize();
        тәрәз.setSize(Math.min(1240, Olılıq.width - 40), Math.min(760, Olılıq.height - 60));
        тәрәз.setLocationRelativeTo(null);
        тәрәз.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Yazma("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().инициализацияләү());
    }
}
