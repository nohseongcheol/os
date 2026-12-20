// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.USA.l_chr;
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
    private final JFrame ᏦᎳᏂ = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField ᎠᏍᏓᏩᏛᏍᏗ = new JTextField("source.java", 26);
    private final JTextField name = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process ᎢᏯᏛᏁᎵᏓᏍᏗ;

    private String label(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void ᎦᎵᏓᏍᏔᏅ(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void ᎠᏐᏅᏍᏙᏗ(JPanel panel, String key, Runnable ᎠᏛᏁᎵᏓ) {
        JButton ᎠᏐᏅᏍᏙᏗ = new JButton(label(key));
        ᎠᏐᏅᏍᏙᏗ.addActionListener(ᎢᏳᎵᏍᏔᏂᏓᏍᏗᎢ -> ᎠᏛᏁᎵᏓ.run());
        panel.add(ᎠᏐᏅᏍᏙᏗ);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(ᎠᏍᏓᏩᏛᏍᏗ.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { ᎦᎵᏓᏍᏔᏅ(exception); }
    }

    private boolean save() {
        try {
            Path ᎠᏍᏆᏂᎪᏙᏗ = directory.resolve(ᎠᏍᏓᏩᏛᏍᏗ.getText()).normalize();
            Files.createDirectories(ᎠᏍᏆᏂᎪᏙᏗ.getParent());
            Files.writeString(ᎠᏍᏆᏂᎪᏙᏗ, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + ᎠᏍᏆᏂᎪᏙᏗ + "\n");
            return true;
        } catch (Exception exception) { ᎦᎵᏓᏍᏔᏅ(exception); return false; }
    }

    private int execute(List<String> ᎤᏁᏤᎸᎩ) throws Exception {
        ᎢᏯᏛᏁᎵᏓᏍᏗ = new ProcessBuilder(ᎤᏁᏤᎸᎩ).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(ᎢᏯᏛᏁᎵᏓᏍᏗ.getInputStream(), StandardCharsets.UTF_8))) {
            String ᏚᏓᏅᏅᎢ;
            while ((ᏚᏓᏅᏅᎢ = reader.readLine()) != null) append(ᏚᏓᏅᏅᎢ + "\n");
        }
        int result = ᎢᏯᏛᏁᎵᏓᏍᏗ.waitFor();
        ᎢᏯᏛᏁᎵᏓᏍᏗ = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!save()) return;
        String ᎠᏍᏆᏂᎪᏙᏗ = directory.resolve(ᎠᏍᏓᏩᏛᏍᏗ.getText()).toString();
        String className = name.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), ᎠᏍᏆᏂᎪᏙᏗ));
                if (run && result == 0) {
                    List<String> ᎤᏁᏤᎸᎩ = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) ᎤᏁᏤᎸᎩ.add(parser.sval);
                    execute(ᎤᏁᏤᎸᎩ);
                }
            } catch (Exception exception) { ᎦᎵᏓᏍᏔᏅ(exception); }
        });
    }

    private void ᎭᎴᏫᏍᏓ() {
        Process current = ᎢᏯᏛᏁᎵᏓᏍᏗ;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { ᎦᎵᏓᏍᏔᏅ(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(ᏦᎳᏂ) == JFileChooser.APPROVE_OPTION) {
            ᎠᏍᏓᏩᏛᏍᏗ.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void ᎠᏛᏅᎢᏍᏙᏗ() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        ᏦᎳᏂ.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        ᏦᎳᏂ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ᏦᎳᏂ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ᎢᏳᎵᏍᏔᏂᏓᏍᏗᎢ) {
                ᎭᎴᏫᏍᏓ(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel ᎠᏍᏆᏂᎪᏙᏗ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ᎠᏍᏆᏂᎪᏙᏗ.add(new JLabel(label("file"))); ᎠᏍᏆᏂᎪᏙᏗ.add(ᎠᏍᏓᏩᏛᏍᏗ);
        panel.add(ᎠᏍᏆᏂᎪᏙᏗ);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ᎠᏐᏅᏍᏙᏗ(toolbar, "open", () -> choose());
        ᎠᏐᏅᏍᏙᏗ(toolbar, "save", () -> save());
        ᎠᏐᏅᏍᏙᏗ(toolbar, "compile", () -> compile(false));
        ᎠᏐᏅᏍᏙᏗ(toolbar, "run", () -> compile(true));
        ᎠᏐᏅᏍᏙᏗ(toolbar, "stop", () -> ᎭᎴᏫᏍᏓ());
        ᎠᏐᏅᏍᏙᏗ(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel ᏕᎦᎧᎲᎢ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ᏕᎦᎧᎲᎢ.add(new JLabel(label("class"))); ᏕᎦᎧᎲᎢ.add(name);
        ᏕᎦᎧᎲᎢ.add(new JLabel(label("arguments"))); ᏕᎦᎧᎲᎢ.add(arguments);
        panel.add(ᏕᎦᎧᎲᎢ);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        ᏦᎳᏂ.add(panel, BorderLayout.NORTH);
        ᏦᎳᏂ.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ᎢᎩᏓ = Toolkit.getDefaultToolkit().getScreenSize();
        ᏦᎳᏂ.setSize(Math.min(1240, ᎢᎩᏓ.width - 40), Math.min(760, ᎢᎩᏓ.height - 60));
        ᏦᎳᏂ.setLocationRelativeTo(null);
        ᏦᎳᏂ.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().ᎠᏛᏅᎢᏍᏙᏗ());
    }
}
