// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.TJK.l_tg;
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
    private final JFrame равзана = new JFrame();
    private final JTextArea Коди_манбаъ = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField масир = new JTextField("Коди_манбаъ.java", 26);
    private final JTextField Ном = new JTextField("Коди_манбаъ", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties messages = new Properties();
    private final Path Феҳраст = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process Раванд;

    private String Барчасп(String key) {
        return messages.getProperty(key, key);
    }

    private void append(String Матн) {
        SwingUtilities.invokeLater(() -> {
            output.append(Матн);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void Хато(Exception exception) {
        append(Барчасп("error") + ": " + exception.toString() + "\n");
    }

    private void тугма(JPanel panel, String key, Runnable Амал) {
        JButton тугма = new JButton(Барчасп(key));
        тугма.addActionListener(рӯйдод -> Амал.run());
        panel.add(тугма);
    }

    private void load() {
        try {
            Коди_манбаъ.setText(Files.readString(Феҳраст.resolve(масир.getText()), StandardCharsets.UTF_8));
            Коди_манбаъ.setCaretPosition(0);
        } catch (Exception exception) { Хато(exception); }
    }

    private boolean Захир_кардан() {
        try {
            Path Файл = Феҳраст.resolve(масир.getText()).normalize();
            Files.createDirectories(Файл.getParent());
            Files.writeString(Файл, Коди_манбаъ.getText(), StandardCharsets.UTF_8);
            append(Барчасп("save") + ": " + Файл + "\n");
            return true;
        } catch (Exception exception) { Хато(exception); return false; }
    }

    private int Иҷро_кардан(List<String> фармон) throws Exception {
        Раванд = new ProcessBuilder(фармон).directory(Феҳраст.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Раванд.getInputStream(), StandardCharsets.UTF_8))) {
            String хат;
            while ((хат = reader.readLine()) != null) append(хат + "\n");
        }
        int result = Раванд.waitFor();
        Раванд = null;
        append(Барчасп("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!Захир_кардан()) return;
        String Файл = Феҳраст.resolve(масир.getText()).toString();
        String Синф = Ном.getText().trim();
        String Матн = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(Феҳраст.resolve("classes"));
                int result = Иҷро_кардан(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Феҳраст.resolve("classes").toString(), Файл));
                if (run && result == 0) {
                    List<String> фармон = new ArrayList<>(Arrays.asList("java", "-cp", Феҳраст.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Синф));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(Матн));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) фармон.add(parser.sval);
                    Иҷро_кардан(фармон);
                }
            } catch (Exception exception) { Хато(exception); }
        });
    }

    private void қатъ_кардан() {
        Process current = Раванд;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Феҳраст.toFile()).start(); }
        catch (Exception exception) { Хато(exception); }
    }

    private void Интихоб_кардани_файл() {
        JFileChooser chooser = new JFileChooser(Феҳраст.toFile());
        if (chooser.showOpenDialog(равзана) == JFileChooser.APPROVE_OPTION) {
            масир.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void оғоз_додан() {
        try (Reader reader = new InputStreamReader(Workspace.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            messages.load(reader);
            Files.createDirectories(Феҳраст);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        равзана.setTitle(Барчасп("workspace") + " · WorldOS " + Барчасп("identity"));
        равзана.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        равзана.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent рӯйдод) {
                қатъ_кардан(); worker.shutdownNow(); System.exit(0);
            }
        });
        Коди_манбаъ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Коди_манбаъ.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel Файл = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Файл.add(new JLabel(Барчасп("file"))); Файл.add(масир);
        panel.add(Файл);
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING));
        тугма(toolbar, "open", () -> Интихоб_кардани_файл());
        тугма(toolbar, "save", () -> Захир_кардан());
        тугма(toolbar, "compile", () -> compile(false));
        тугма(toolbar, "run", () -> compile(true));
        тугма(toolbar, "stop", () -> қатъ_кардан());
        тугма(toolbar, "terminal", () -> terminal());
        panel.add(toolbar);
        JPanel Танзимот = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Танзимот.add(new JLabel(Барчасп("class"))); Танзимот.add(Ном);
        Танзимот.add(new JLabel(Барчасп("arguments"))); Танзимот.add(arguments);
        panel.add(Танзимот);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Коди_манбаъ), new JScrollPane(output));
        split.setResizeWeight(0.72);
        равзана.add(panel, BorderLayout.NORTH);
        равзана.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Барчасп("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Коди_манбаъ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Андоза = Toolkit.getDefaultToolkit().getScreenSize();
        равзана.setSize(Math.min(1240, Андоза.width - 40), Math.min(760, Андоза.height - 60));
        равзана.setLocationRelativeTo(null);
        равзана.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(Барчасп("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Workspace().оғоз_додан());
    }
}
