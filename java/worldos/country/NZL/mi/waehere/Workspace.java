// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NZL.l_mi;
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
    private final JFrame matapihi = new JFrame();
    private final JTextArea waehere = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField ara = new JTextField("waehere.java", 26);
    private final JTextField Ingoa = new JTextField("waehere", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Pānui_pūnaha = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Hātepe;

    private String label(String key) {
        return Pānui_pūnaha.getProperty(key, key);
    }

    private void append(String Ngā_kupu) {
        SwingUtilities.invokeLater(() -> {
            output.append(Ngā_kupu);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Pōhēhē(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable hohenga) {
        JButton button = new JButton(label(key));
        button.addActionListener(event -> hohenga.run());
        panel.add(button);
    }

    private void load() {
        try {
            waehere.setText(Files.readString(directory.resolve(ara.getText()), StandardCharsets.UTF_8));
            waehere.setCaretPosition(0);
        } catch (Exception exception) { Pōhēhē(exception); }
    }

    private boolean Pupuri() {
        try {
            Path Kōnae = directory.resolve(ara.getText()).normalize();
            Files.createDirectories(Kōnae.getParent());
            Files.writeString(Kōnae, waehere.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + Kōnae + "\n");
            return true;
        } catch (Exception exception) { Pōhēhē(exception); return false; }
    }

    private int execute(List<String> tono) throws Exception {
        Hātepe = new ProcessBuilder(tono).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Hātepe.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) append(line + "\n");
        }
        int result = Hātepe.waitFor();
        Hātepe = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Pupuri()) return;
        String Kōnae = directory.resolve(ara.getText()).toString();
        String className = Ingoa.getText().trim();
        String Ngā_kupu = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Kōnae));
                if (run && result == 0) {
                    List<String> tono = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Ngā_kupu));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) tono.add(parser.sval);
                    execute(tono);
                }
            } catch (Exception exception) { Pōhēhē(exception); }
        });
    }

    private void Whakamutua() {
        Process current = Hātepe;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Pōhēhē(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(matapihi) == JFileChooser.APPROVE_OPTION) {
            ara.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void arawhiti() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Pānui_pūnaha.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        matapihi.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        matapihi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        matapihi.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                Whakamutua(); worker.shutdownNow(); System.exit(0);
            }
        });
        waehere.setFont(new Font("Monospaced", Font.PLAIN, 17));
        waehere.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Kōnae = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Kōnae.add(new JLabel(label("file"))); Kōnae.add(ara);
        panel.add(Kōnae);
        JPanel paeutauta = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(paeutauta, "open", () -> choose());
        button(paeutauta, "save", () -> Pupuri());
        button(paeutauta, "compile", () -> compile(false));
        button(paeutauta, "run", () -> compile(true));
        button(paeutauta, "stop", () -> Whakamutua());
        button(paeutauta, "terminal", () -> terminal());
        panel.add(paeutauta);
        JPanel Ngā_Tautuhinga = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ngā_Tautuhinga.add(new JLabel(label("class"))); Ngā_Tautuhinga.add(Ingoa);
        Ngā_Tautuhinga.add(new JLabel(label("arguments"))); Ngā_Tautuhinga.add(arguments);
        panel.add(Ngā_Tautuhinga);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(waehere), new JScrollPane(output));
        split.setResizeWeight(0.72);
        matapihi.add(panel, BorderLayout.NORTH);
        matapihi.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        waehere.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Rahi = Toolkit.getDefaultToolkit().getScreenSize();
        matapihi.setSize(Math.min(1240, Rahi.width - 40), Math.min(760, Rahi.height - 60));
        matapihi.setLocationRelativeTo(null);
        matapihi.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().arawhiti());
    }
}
