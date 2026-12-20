// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MLT.l_mt;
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
public final class PostTaxXogħolGħallProgrammazzjoni {
    private final JFrame tieqa = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField mogħdija = new JTextField("source.java", 26);
    private final JTextField Isem = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Messaġġi_tas_sistema = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Proċess;

    private String label(String key) {
        return Messaġġi_tas_sistema.getProperty(key, key);
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void żball(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable azzjoni) {
        JButton button = new JButton(label(key));
        button.addActionListener(avveniment -> azzjoni.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(mogħdija.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { żball(exception); }
    }

    private boolean Salva_l_bidliet() {
        try {
            Path fajl = directory.resolve(mogħdija.getText()).normalize();
            Files.createDirectories(fajl.getParent());
            Files.writeString(fajl, source.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + fajl + "\n");
            return true;
        } catch (Exception exception) { żball(exception); return false; }
    }

    private int execute(List<String> kmand) throws Exception {
        Proċess = new ProcessBuilder(kmand).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Proċess.getInputStream(), StandardCharsets.UTF_8))) {
            String linja;
            while ((linja = reader.readLine()) != null) append(linja + "\n");
        }
        int result = Proċess.waitFor();
        Proċess = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Salva_l_bidliet()) return;
        String fajl = directory.resolve(mogħdija.getText()).toString();
        String className = Isem.getText().trim();
        String text = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), fajl));
                if (run && result == 0) {
                    List<String> kmand = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(text));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) kmand.add(parser.sval);
                    execute(kmand);
                }
            } catch (Exception exception) { żball(exception); }
        });
    }

    private void waqqaf() {
        Process current = Proċess;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { żball(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(tieqa) == JFileChooser.APPROVE_OPTION) {
            mogħdija.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void inizjala() {
        try (Reader reader = new InputStreamReader(PostTaxXogħolGħallProgrammazzjoni.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Messaġġi_tas_sistema.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        tieqa.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        tieqa.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        tieqa.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent avveniment) {
                waqqaf(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel fajl = new JPanel(new FlowLayout(FlowLayout.LEADING));
        fajl.add(new JLabel(label("file"))); fajl.add(mogħdija);
        panel.add(fajl);
        JPanel Kaxxa_tal_għodda_għall_immodifikar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Kaxxa_tal_għodda_għall_immodifikar, "open", () -> choose());
        button(Kaxxa_tal_għodda_għall_immodifikar, "save", () -> Salva_l_bidliet());
        button(Kaxxa_tal_għodda_għall_immodifikar, "compile", () -> compile(false));
        button(Kaxxa_tal_għodda_għall_immodifikar, "run", () -> compile(true));
        button(Kaxxa_tal_għodda_għall_immodifikar, "stop", () -> waqqaf());
        button(Kaxxa_tal_għodda_għall_immodifikar, "terminal", () -> terminal());
        panel.add(Kaxxa_tal_għodda_għall_immodifikar);
        JPanel Konfigurazzjoni = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Konfigurazzjoni.add(new JLabel(label("class"))); Konfigurazzjoni.add(Isem);
        Konfigurazzjoni.add(new JLabel(label("arguments"))); Konfigurazzjoni.add(arguments);
        panel.add(Konfigurazzjoni);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        tieqa.add(panel, BorderLayout.NORTH);
        tieqa.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Daqs = Toolkit.getDefaultToolkit().getScreenSize();
        tieqa.setSize(Math.min(1240, Daqs.width - 40), Math.min(760, Daqs.height - 60));
        tieqa.setLocationRelativeTo(null);
        tieqa.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new PostTaxXogħolGħallProgrammazzjoni().inizjala());
    }
}
