// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LUX.l_lb;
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
public final class Programméieratelier {
    private final JFrame Fënster = new JFrame();
    private final JTextArea Quelltext = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Wee = new JTextField("Quelltext.java", 26);
    private final JTextField Numm = new JTextField("Quelltext", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties All_Systemmessagen = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Prozess;

    private String label(String key) {
        return All_Systemmessagen.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Feeler(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Aktioun) {
        JButton button = new JButton(label(key));
        button.addActionListener(Evenement -> Aktioun.run());
        panel.add(button);
    }

    private void load() {
        try {
            Quelltext.setText(Files.readString(directory.resolve(Wee.getText()), StandardCharsets.UTF_8));
            Quelltext.setCaretPosition(0);
        } catch (Exception exception) { Feeler(exception); }
    }

    private boolean Ännerunge_späicheren() {
        try {
            Path Fichier = directory.resolve(Wee.getText()).normalize();
            Files.createDirectories(Fichier.getParent());
            Files.writeString(Fichier, Quelltext.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Fichier + "\n");
            return true;
        } catch (Exception exception) { Feeler(exception); return false; }
    }

    private int Ausféieren(List<String> Befeel) throws Exception {
        Prozess = new ProcessBuilder(Befeel).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Prozess.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = Prozess.waitFor();
        Prozess = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Ännerunge_späicheren()) return;
        String Fichier = directory.resolve(Wee.getText()).toString();
        String className = Numm.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = Ausféieren(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Fichier));
                if (run && result == 0) {
                    List<String> Befeel = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) Befeel.add(parser.sval);
                    Ausféieren(Befeel);
                }
            } catch (Exception exception) { Feeler(exception); }
        });
    }

    private void stop() {
        Process current = Prozess;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Feeler(exception); }
    }

    private void E_Fichier_eraussichen() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(Fënster) == JFileChooser.APPROVE_OPTION) {
            Wee.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialiséieren() {
        try (Reader reader = new InputStreamReader(Programméieratelier.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            All_Systemmessagen.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        Fënster.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        Fënster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fënster.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Evenement) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        Quelltext.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Quelltext.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Fichier = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fichier.add(new JLabel(label("file"))); Fichier.add(Wee);
        panel.add(Fichier);
        JPanel Ännerungsgeschierläischt = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Ännerungsgeschierläischt, "open", () -> E_Fichier_eraussichen());
        button(Ännerungsgeschierläischt, "save", () -> Ännerunge_späicheren());
        button(Ännerungsgeschierläischt, "compile", () -> compile(false));
        button(Ännerungsgeschierläischt, "run", () -> compile(true));
        button(Ännerungsgeschierläischt, "stop", () -> stop());
        button(Ännerungsgeschierläischt, "terminal", () -> terminal());
        panel.add(Ännerungsgeschierläischt);
        JPanel Astellungen = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Astellungen.add(new JLabel(label("class"))); Astellungen.add(Numm);
        Astellungen.add(new JLabel(label("arguments"))); Astellungen.add(arguments);
        panel.add(Astellungen);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Quelltext), new JScrollPane(output));
        split.setResizeWeight(0.72);
        Fënster.add(panel, BorderLayout.NORTH);
        Fënster.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Quelltext.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Gréisst = Toolkit.getDefaultToolkit().getScreenSize();
        Fënster.setSize(Math.min(1240, Gréisst.width - 40), Math.min(760, Gréisst.height - 60));
        Fënster.setLocationRelativeTo(null);
        Fënster.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Programméieratelier().initialiséieren());
    }
}
