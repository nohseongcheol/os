// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DEU.l_hsb;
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
    private final JTextField Mjeno = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Systemowe_zdźělenki = new Properties();
    private final Path Zapisk = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String label(String key) {
        return Systemowe_zdźělenki.getProperty(key, key);
    }

    private void append(String Tekst) {
        SwingUtilities.invokeLater(() -> {
            output.append(Tekst);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Zmylk(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Akcija) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> Akcija.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(Zapisk.resolve(path.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { Zmylk(exception); }
    }

    private boolean Změny_składować() {
        try {
            Path Dataja = Zapisk.resolve(path.getText()).normalize();
            Files.createDirectories(Dataja.getParent());
            Files.writeString(Dataja, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Dataja + "\n");
            return true;
        } catch (Exception exception) { Zmylk(exception); return false; }
    }

    private int Wuwjesć(List<String> command) throws Exception {
        process = new ProcessBuilder(command).directory(Zapisk.toFile()).redirectErrorStream(true).start();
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
        if (!Změny_składować()) return;
        String Dataja = Zapisk.resolve(path.getText()).toString();
        String Klasa = Mjeno.getText().trim();
        String Tekst = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(Zapisk.resolve("classes"));
                int result = Wuwjesć(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Zapisk.resolve("classes").toString(), Dataja));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", Zapisk.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klasa));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Tekst));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    Wuwjesć(command);
                }
            } catch (Exception exception) { Zmylk(exception); }
        });
    }

    private void Zastajić() {
        Process current = process;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Zapisk.toFile()).start(); }
        catch (Exception exception) { Zmylk(exception); }
    }

    private void Dataju_wubrać() {
        JFileChooser chooser = new JFileChooser(Zapisk.toFile());
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            path.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Systemowe_zdźělenki.load(reader);
            Files.createDirectories(Zapisk);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        window.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                Zastajić(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Dataja = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Dataja.add(new JLabel(label("file"))); Dataja.add(path);
        panel.add(Dataja);
        JPanel Gratowa_lajsta_za_wobdźěłowanje = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Gratowa_lajsta_za_wobdźěłowanje, "open", () -> Dataju_wubrać());
        button(Gratowa_lajsta_za_wobdźěłowanje, "save", () -> Změny_składować());
        button(Gratowa_lajsta_za_wobdźěłowanje, "compile", () -> compile(false));
        button(Gratowa_lajsta_za_wobdźěłowanje, "run", () -> compile(true));
        button(Gratowa_lajsta_za_wobdźěłowanje, "stop", () -> Zastajić());
        button(Gratowa_lajsta_za_wobdźěłowanje, "terminal", () -> terminal());
        panel.add(Gratowa_lajsta_za_wobdźěłowanje);
        JPanel Nastajenja = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Nastajenja.add(new JLabel(label("class"))); Nastajenja.add(Mjeno);
        Nastajenja.add(new JLabel(label("arguments"))); Nastajenja.add(arguments);
        panel.add(Nastajenja);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        window.add(panel, BorderLayout.NORTH);
        window.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension wulkosć_byte = Toolkit.getDefaultToolkit().getScreenSize();
        window.setSize(Math.min(1240, wulkosć_byte.width - 40), Math.min(760, wulkosć_byte.height - 60));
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
