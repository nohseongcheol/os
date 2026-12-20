// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ISR.l_ti;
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
    private final JFrame መስኮት = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField መገዲ = new JTextField("source.java", 26);
    private final JTextField ስም = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process መስርሕ;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String ጽሑፍ) {
        SwingUtilities.invokeLater(() -> {
            output.append(ጽሑፍ);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void ጌጋ(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void መጠወቒ(JPanel panel, String key, Runnable action) {
        JButton መጠወቒ = new JButton(label(key));
        መጠወቒ.addActionListener(ፍጻመ -> action.run());
        panel.add(መጠወቒ);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(መገዲ.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { ጌጋ(exception); }
    }

    private boolean ለውጥታት_ኣቐምጥ() {
        try {
            Path ፋይል = directory.resolve(መገዲ.getText()).normalize();
            Files.createDirectories(ፋይል.getParent());
            Files.writeString(ፋይል, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + ፋይል + "\n");
            return true;
        } catch (Exception exception) { ጌጋ(exception); return false; }
    }

    private int execute(List<String> ትእዛዝ) throws Exception {
        መስርሕ = new ProcessBuilder(ትእዛዝ).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(መስርሕ.getInputStream(), StandardCharsets.UTF_8))) {
            String መስመር;
            while ((መስመር = reader.readLine()) != null) append(መስመር + "\n");
        }
        int result = መስርሕ.waitFor();
        መስርሕ = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!ለውጥታት_ኣቐምጥ()) return;
        String ፋይል = directory.resolve(መገዲ.getText()).toString();
        String className = ስም.getText().trim();
        String ጽሑፍ = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), ፋይል));
                if (run && result == 0) {
                    List<String> ትእዛዝ = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(ጽሑፍ));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) ትእዛዝ.add(parser.sval);
                    execute(ትእዛዝ);
                }
            } catch (Exception exception) { ጌጋ(exception); }
        });
    }

    private void ኣቑም() {
        Process current = መስርሕ;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { ጌጋ(exception); }
    }

    private void ፋይል_ምረጽ() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(መስኮት) == JFileChooser.APPROVE_OPTION) {
            መገዲ.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void ኣተስእ() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        መስኮት.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        መስኮት.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        መስኮት.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ፍጻመ) {
                ኣቑም(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel ፋይል = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ፋይል.add(new JLabel(label("file"))); ፋይል.add(መገዲ);
        panel.add(ፋይል);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        መጠወቒ(toolbar, "open", () -> ፋይል_ምረጽ());
        መጠወቒ(toolbar, "save", () -> ለውጥታት_ኣቐምጥ());
        መጠወቒ(toolbar, "compile", () -> compile(false));
        መጠወቒ(toolbar, "run", () -> compile(true));
        መጠወቒ(toolbar, "stop", () -> ኣቑም());
        መጠወቒ(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel ምምዕርራያት = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ምምዕርራያት.add(new JLabel(label("class"))); ምምዕርራያት.add(ስም);
        ምምዕርራያት.add(new JLabel(label("arguments"))); ምምዕርራያት.add(arguments);
        panel.add(ምምዕርራያት);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        መስኮት.add(panel, BorderLayout.NORTH);
        መስኮት.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension መጠን = Toolkit.getDefaultToolkit().getScreenSize();
        መስኮት.setSize(Math.min(1240, መጠን.width - 40), Math.min(760, መጠን.height - 60));
        መስኮት.setLocationRelativeTo(null);
        መስኮት.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().ኣተስእ());
    }
}
