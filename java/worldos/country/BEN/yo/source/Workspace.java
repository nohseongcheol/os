// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BEN.l_yo;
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
    private final JFrame wínńdò = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField ọ̀nà = new JTextField("source.java", 26);
    private final JTextField Orúkọ = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Àwọn_ìránṣẹ́_sistẹmu = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Ìlànà;

    private String label(String key) {
        return Àwọn_ìránṣẹ́_sistẹmu.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void àṣìṣe(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable ìṣe) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> ìṣe.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(ọ̀nà.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { àṣìṣe(exception); }
    }

    private boolean Ìfipamọ́_àtúnṣe() {
        try {
            Path Fáìlì = directory.resolve(ọ̀nà.getText()).normalize();
            Files.createDirectories(Fáìlì.getParent());
            Files.writeString(Fáìlì, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Fáìlì + "\n");
            return true;
        } catch (Exception exception) { àṣìṣe(exception); return false; }
    }

    private int execute(List<String> Àṣẹ) throws Exception {
        Ìlànà = new ProcessBuilder(Àṣẹ).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Ìlànà.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = Ìlànà.waitFor();
        Ìlànà = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean Rọ́ọ̀nù) {
        if (!Ìfipamọ́_àtúnṣe()) return;
        String Fáìlì = directory.resolve(ọ̀nà.getText()).toString();
        String kíláàsì = Orúkọ.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Fáìlì));
                if (Rọ́ọ̀nù && result == 0) {
                    List<String> Àṣẹ = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", kíláàsì));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) Àṣẹ.add(parser.sval);
                    execute(Àṣẹ);
                }
            } catch (Exception exception) { àṣìṣe(exception); }
        });
    }

    private void Dúró() {
        Process current = Ìlànà;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { àṣìṣe(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(wínńdò) == JFileChooser.APPROVE_OPTION) {
            ọ̀nà.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void pàjùbà() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Àwọn_ìránṣẹ́_sistẹmu.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        wínńdò.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        wínńdò.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        wínńdò.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                Dúró(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Fáìlì = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fáìlì.add(new JLabel(label("file"))); Fáìlì.add(ọ̀nà);
        panel.add(Fáìlì);
        JPanel Àtúnṣe_sí_pẹpẹ_irinṣẹ́ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "open", () -> choose());
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "save", () -> Ìfipamọ́_àtúnṣe());
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "compile", () -> compile(false));
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "run", () -> compile(true));
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "stop", () -> Dúró());
        button(Àtúnṣe_sí_pẹpẹ_irinṣẹ́, "terminal", () -> terminal());
        panel.add(Àtúnṣe_sí_pẹpẹ_irinṣẹ́);
        JPanel Àwọn_ààtò = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Àwọn_ààtò.add(new JLabel(label("class"))); Àwọn_ààtò.add(Orúkọ);
        Àwọn_ààtò.add(new JLabel(label("arguments"))); Àwọn_ààtò.add(arguments);
        panel.add(Àwọn_ààtò);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        wínńdò.add(panel, BorderLayout.NORTH);
        wínńdò.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Ìwọ̀n = Toolkit.getDefaultToolkit().getScreenSize();
        wínńdò.setSize(Math.min(1240, Ìwọ̀n.width - 40), Math.min(760, Ìwọ̀n.height - 60));
        wínńdò.setLocationRelativeTo(null);
        wínńdò.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().pàjùbà());
    }
}
