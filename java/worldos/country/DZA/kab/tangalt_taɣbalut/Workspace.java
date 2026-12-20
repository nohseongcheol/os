// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DZA.l_kab;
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
    private final JFrame Asfaylu = new JFrame();
    private final JTextArea tangalt_taɣbalut = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Abrid = new JTextField("tangalt_taɣbalut.java", 26);
    private final JTextField Isem = new JTextField("tangalt_taɣbalut", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Izen_n_system = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process process;

    private String Aglam(String key) {
        return Izen_n_system.getProperty(key, key);
    }

    private void append(String Aḍris) {
        SwingUtilities.invokeLater(() -> {
            output.append(Aḍris);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Agul(Exception exception) {
        append(Aglam("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Tigawt) {
        JButton button = new JButton(Aglam(key));
        button.addActionListener(event -> Tigawt.run());
        panel.add(button);
    }

    private void load() {
        try {
            tangalt_taɣbalut.setText(Files.readString(directory.resolve(Abrid.getText()), StandardCharsets.UTF_8));
            tangalt_taɣbalut.setCaretPosition(0);
        } catch (Exception exception) { Agul(exception); }
    }

    private boolean Sekles_asnifel() {
        try {
            Path Afaylu = directory.resolve(Abrid.getText()).normalize();
            Files.createDirectories(Afaylu.getParent());
            Files.writeString(Afaylu, tangalt_taɣbalut.getText(), StandardCharsets.UTF_8);
            append(Aglam("save") + ": " + Afaylu + "\n");
            return true;
        } catch (Exception exception) { Agul(exception); return false; }
    }

    private int execute(List<String> command) throws Exception {
        process = new ProcessBuilder(command).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = process.waitFor();
        process = null;
        append(Aglam("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Sekles_asnifel()) return;
        String Afaylu = directory.resolve(Abrid.getText()).toString();
        String className = Isem.getText().trim();
        String Aḍris = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Afaylu));
                if (run && result == 0) {
                    List<String> command = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Aḍris));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) command.add(parser.sval);
                    execute(command);
                }
            } catch (Exception exception) { Agul(exception); }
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
        catch (Exception exception) { Agul(exception); }
    }

    private void Fren_afaylu() {
        JFileChooser Awiǧit_n_umafran_n_yifuyla = new JFileChooser(directory.toFile());
        if (Awiǧit_n_umafran_n_yifuyla.showOpenDialog(Asfaylu) == JFileChooser.APPROVE_OPTION) {
            Abrid.setText(Awiǧit_n_umafran_n_yifuyla.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Izen_n_system.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        Asfaylu.setTitle(Aglam("workspace") + " · WorldOS " + Aglam("identity"));
        Asfaylu.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Asfaylu.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        tangalt_taɣbalut.setFont(new Font("Monospaced", Font.PLAIN, 17));
        tangalt_taɣbalut.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Afaylu = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Afaylu.add(new JLabel(Aglam("file"))); Afaylu.add(Abrid);
        panel.add(Afaylu);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(toolbar, "open", () -> Fren_afaylu());
        button(toolbar, "save", () -> Sekles_asnifel());
        button(toolbar, "compile", () -> compile(false));
        button(toolbar, "run", () -> compile(true));
        button(toolbar, "stop", () -> stop());
        button(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Iɣewwaṛen = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Iɣewwaṛen.add(new JLabel(Aglam("class"))); Iɣewwaṛen.add(Isem);
        Iɣewwaṛen.add(new JLabel(Aglam("arguments"))); Iɣewwaṛen.add(arguments);
        panel.add(Iɣewwaṛen);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(tangalt_taɣbalut), new JScrollPane(output));
        split.setResizeWeight(0.72);
        Asfaylu.add(panel, BorderLayout.NORTH);
        Asfaylu.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Aglam("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        tangalt_taɣbalut.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Tiddi_bytes_octets = Toolkit.getDefaultToolkit().getScreenSize();
        Asfaylu.setSize(Math.min(1240, Tiddi_bytes_octets.width - 40), Math.min(760, Tiddi_bytes_octets.height - 60));
        Asfaylu.setLocationRelativeTo(null);
        Asfaylu.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Aglam("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().initialize());
    }
}
