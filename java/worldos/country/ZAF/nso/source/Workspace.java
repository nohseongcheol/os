// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ZAF.l_nso;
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
    private final JFrame lefastere = new JFrame();
    private final JTextArea source = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField Tsejana = new JTextField("source.java", 26);
    private final JTextField Leina = new JTextField("source", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties Melaetša_ya_tlhamego = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process tiragalo_a7054519;

    private String Leswao(String key) {
        return Melaetša_ya_tlhamego.getProperty(key, key);
    }

    private void append(String Sengwalwa) {
        SwingUtilities.invokeLater(() -> {
            output.append(Sengwalwa);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Phošo(Exception exception) {
        append(Leswao("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable Mogato) {
        JButton button = new JButton(Leswao(key));
        button.addActionListener(event -> Mogato.run());
        panel.add(button);
    }

    private void load() {
        try {
            source.setText(Files.readString(directory.resolve(Tsejana.getText()), StandardCharsets.UTF_8));
            source.setCaretPosition(0);
        } catch (Exception exception) { Phošo(exception); }
    }

    private boolean Boloka() {
        try {
            Path Faele = directory.resolve(Tsejana.getText()).normalize();
            Files.createDirectories(Faele.getParent());
            Files.writeString(Faele, source.getText(), StandardCharsets.UTF_8);
            append(Leswao("save") + ": " + Faele + "\n");
            return true;
        } catch (Exception exception) { Phošo(exception); return false; }
    }

    private int execute(List<String> Taelo) throws Exception {
        tiragalo_a7054519 = new ProcessBuilder(Taelo).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(tiragalo_a7054519.getInputStream(), StandardCharsets.UTF_8))) {
            String mothaladi;
            while ((mothaladi = reader.readLine()) != null) append(mothaladi + "\n");
        }
        int result = tiragalo_a7054519.waitFor();
        tiragalo_a7054519 = null;
        append(Leswao("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean Diriša) {
        if (!Boloka()) return;
        String Faele = directory.resolve(Tsejana.getText()).toString();
        String className = Leina.getText().trim();
        String Sengwalwa = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), Faele));
                if (Diriša && result == 0) {
                    List<String> Taelo = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Sengwalwa));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) Taelo.add(parser.sval);
                    execute(Taelo);
                }
            } catch (Exception exception) { Phošo(exception); }
        });
    }

    private void Emiša() {
        Process current = tiragalo_a7054519;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { Phošo(exception); }
    }

    private void choose() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(lefastere) == JFileChooser.APPROVE_OPTION) {
            Tsejana.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void thomiša() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Melaetša_ya_tlhamego.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        lefastere.setTitle(Leswao("workspace") + " · WorldOS " + Leswao("identity"));
        lefastere.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        lefastere.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent event) {
                Emiša(); worker.shutdownNow(); System.exit(0);
            }
        });
        source.setFont(new Font("Monospaced", Font.PLAIN, 17));
        source.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Faele = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Faele.add(new JLabel(Leswao("file"))); Faele.add(Tsejana);
        panel.add(Faele);
        JPanel Bara_ya_sedirišwa = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(Bara_ya_sedirišwa, "open", () -> choose());
        button(Bara_ya_sedirišwa, "save", () -> Boloka());
        button(Bara_ya_sedirišwa, "compile", () -> compile(false));
        button(Bara_ya_sedirišwa, "run", () -> compile(true));
        button(Bara_ya_sedirišwa, "stop", () -> Emiša());
        button(Bara_ya_sedirišwa, "terminal", () -> terminal());
        panel.add(Bara_ya_sedirišwa);
        JPanel Dipeakanyo = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Dipeakanyo.add(new JLabel(Leswao("class"))); Dipeakanyo.add(Leina);
        Dipeakanyo.add(new JLabel(Leswao("arguments"))); Dipeakanyo.add(arguments);
        panel.add(Dipeakanyo);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(source), new JScrollPane(output));
        split.setResizeWeight(0.72);
        lefastere.add(panel, BorderLayout.NORTH);
        lefastere.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Leswao("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        source.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Bogolo = Toolkit.getDefaultToolkit().getScreenSize();
        lefastere.setSize(Math.min(1240, Bogolo.width - 40), Math.min(760, Bogolo.height - 60));
        lefastere.setLocationRelativeTo(null);
        lefastere.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Leswao("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().thomiša());
    }
}
