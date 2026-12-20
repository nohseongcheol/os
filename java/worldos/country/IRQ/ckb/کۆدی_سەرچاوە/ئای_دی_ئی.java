// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRQ.l_ckb;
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
public final class ئای_دی_ئی {
    private final JFrame پەنجەرە = new JFrame();
    private final JTextArea کۆدی_سەرچاوە = new JTextArea();
    private final JTextArea output = new JTextArea();
    private final JTextField گوزەر = new JTextField("کۆدی_سەرچاوە.java", 26);
    private final JTextField ناو = new JTextField("کۆدی_سەرچاوە", 15);
    private final JTextField arguments = new JTextField(25);
    private final Properties پەیامەکانی_سیستەم = new Properties();
    private final Path directory = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile Process پرۆسە;

    private String label(String key) {
        return پەیامەکانی_سیستەم.getProperty(key, key);
    }

    private void append(String دەق) {
        SwingUtilities.invokeLater(() -> {
            output.append(دەق);
            output.setCaretPosition(output.getDocument().getLength());
        });
    }

    private void هەڵە(Exception exception) {
        append(label("error") + ": " + exception.toString() + "\n");
    }

    private void button(JPanel panel, String key, Runnable کردار) {
        JButton button = new JButton(label(key));
        button.addActionListener(پێشهات -> کردار.run());
        panel.add(button);
    }

    private void load() {
        try {
            کۆدی_سەرچاوە.setText(Files.readString(directory.resolve(گوزەر.getText()), StandardCharsets.UTF_8));
            کۆدی_سەرچاوە.setCaretPosition(0);
        } catch (Exception exception) { هەڵە(exception); }
    }

    private boolean پاشەکەوتکردنی_گۆڕانکارییەکان() {
        try {
            Path فایل = directory.resolve(گوزەر.getText()).normalize();
            Files.createDirectories(فایل.getParent());
            Files.writeString(فایل, کۆدی_سەرچاوە.getText(), StandardCharsets.UTF_8);
            append(label("save") + ": " + فایل + "\n");
            return true;
        } catch (Exception exception) { هەڵە(exception); return false; }
    }

    private int execute(List<String> فەرمان) throws Exception {
        پرۆسە = new ProcessBuilder(فەرمان).directory(directory.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(پرۆسە.getInputStream(), StandardCharsets.UTF_8))) {
            String دێڕ;
            while ((دێڕ = reader.readLine()) != null) append(دێڕ + "\n");
        }
        int result = پرۆسە.waitFor();
        پرۆسە = null;
        append(label("result") + ": " + result + "\n");
        return result;
    }

    private void compile(boolean run) {
        if (!پاشەکەوتکردنی_گۆڕانکارییەکان()) return;
        String فایل = directory.resolve(گوزەر.getText()).toString();
        String className = ناو.getText().trim();
        String دەق = arguments.getText();
        worker.submit(() -> {
            try {
                Files.createDirectories(directory.resolve("classes"));
                int result = execute(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", directory.resolve("classes").toString(), فایل));
                if (run && result == 0) {
                    List<String> فەرمان = new ArrayList<>(Arrays.asList("java", "-cp", directory.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", className));
                    StreamTokenizer parser = new StreamTokenizer(new StringReader(دەق));
                    parser.resetSyntax(); parser.wordChars(33, 65535); parser.whitespaceChars(0, 32);
                    parser.quoteChar('"'); parser.quoteChar('\'');
                    while (parser.nextToken() != StreamTokenizer.TT_EOF) فەرمان.add(parser.sval);
                    execute(فەرمان);
                }
            } catch (Exception exception) { هەڵە(exception); }
        });
    }

    private void stop() {
        Process current = پرۆسە;
        if (current != null) {
            current.descendants().forEach(ProcessHandle::destroyForcibly);
            current.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(directory.toFile()).start(); }
        catch (Exception exception) { هەڵە(exception); }
    }

    private void پەڕگەیەک_دەستنیشان_بکە() {
        JFileChooser chooser = new JFileChooser(directory.toFile());
        if (chooser.showOpenDialog(پەنجەرە) == JFileChooser.APPROVE_OPTION) {
            گوزەر.setText(chooser.getSelectedFile().getAbsolutePath());
            load();
        }
    }

    private void initialize() {
        try (Reader reader = new InputStreamReader(ئای_دی_ئی.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            پەیامەکانی_سیستەم.load(reader);
            Files.createDirectories(directory);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        پەنجەرە.setTitle(label("workspace") + " · WorldOS " + label("identity"));
        پەنجەرە.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        پەنجەرە.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent پێشهات) {
                stop(); worker.shutdownNow(); System.exit(0);
            }
        });
        کۆدی_سەرچاوە.setFont(new Font("Monospaced", Font.PLAIN, 17));
        کۆدی_سەرچاوە.setTabSize(4);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setEditable(false);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        JPanel فایل = new JPanel(new FlowLayout(FlowLayout.LEADING));
        فایل.add(new JLabel(label("file"))); فایل.add(گوزەر);
        panel.add(فایل);
        JPanel شریتامرازی_دەستکاریکردن = new JPanel(new FlowLayout(FlowLayout.LEADING));
        button(شریتامرازی_دەستکاریکردن, "open", () -> پەڕگەیەک_دەستنیشان_بکە());
        button(شریتامرازی_دەستکاریکردن, "save", () -> پاشەکەوتکردنی_گۆڕانکارییەکان());
        button(شریتامرازی_دەستکاریکردن, "compile", () -> compile(false));
        button(شریتامرازی_دەستکاریکردن, "run", () -> compile(true));
        button(شریتامرازی_دەستکاریکردن, "stop", () -> stop());
        button(شریتامرازی_دەستکاریکردن, "terminal", () -> terminal());
        panel.add(شریتامرازی_دەستکاریکردن);
        JPanel ڕێکخستنەکان = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ڕێکخستنەکان.add(new JLabel(label("class"))); ڕێکخستنەکان.add(ناو);
        ڕێکخستنەکان.add(new JLabel(label("arguments"))); ڕێکخستنەکان.add(arguments);
        panel.add(ڕێکخستنەکان);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(کۆدی_سەرچاوە), new JScrollPane(output));
        split.setResizeWeight(0.72);
        پەنجەرە.add(panel, BorderLayout.NORTH);
        پەنجەرە.add(split, BorderLayout.CENTER);
        panel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(label("locale"))));
        split.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        کۆدی_سەرچاوە.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        output.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension قەبارە = Toolkit.getDefaultToolkit().getScreenSize();
        پەنجەرە.setSize(Math.min(1240, قەبارە.width - 40), Math.min(760, قەبارە.height - 60));
        پەنجەرە.setLocationRelativeTo(null);
        پەنجەرە.setVisible(true);
        load();
        split.setDividerLocation(0.72);
        append("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        append(label("help") + "\n");
    }

    public static void main(String[] arguments) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ئای_دی_ئی().initialize());
    }
}
