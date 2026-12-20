// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_mr;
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
public final class प्रोग्रामिंगकार्यशाळा {
    private final JFrame विंडो = new JFrame();
    private final JTextArea स्त्रोत = new JTextArea();
    private final JTextArea आउटपुट = new JTextArea();
    private final JTextField मार्ग = new JTextField("स्त्रोत.java", 26);
    private final JTextField नाव = new JTextField("स्त्रोत", 15);
    private final JTextField बाबी = new JTextField(25);
    private final Properties संवादातील_संदेश = new Properties();
    private final Path संचयीका = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService पार्श्वभूमी_कार्यकर्ता = Executors.newSingleThreadExecutor();
    private volatile Process प्रक्रिया;

    private String लेबल(String किल्ली) {
        return संवादातील_संदेश.getProperty(किल्ली, किल्ली);
    }

    private void निर्गमाच्या_शेवटी_जोडा(String पाठ्य) {
        SwingUtilities.invokeLater(() -> {
            आउटपुट.append(पाठ्य);
            आउटपुट.setCaretPosition(आउटपुट.getDocument().getLength());
        });
    }

    private void त्रुटी(Exception अपवाद) {
        निर्गमाच्या_शेवटी_जोडा(लेबल("error") + ": " + अपवाद.toString() + "\n");
    }

    private void कळ_बटण(JPanel पटल, String किल्ली, Runnable कृती) {
        JButton कळ_बटण = new JButton(लेबल(किल्ली));
        कळ_बटण.addActionListener(घटना -> कृती.run());
        पटल.add(कळ_बटण);
    }

    private void भार() {
        try {
            स्त्रोत.setText(Files.readString(संचयीका.resolve(मार्ग.getText()), StandardCharsets.UTF_8));
            स्त्रोत.setCaretPosition(0);
        } catch (Exception अपवाद) { त्रुटी(अपवाद); }
    }

    private boolean संचयीता_करा() {
        try {
            Path फाइल = संचयीका.resolve(मार्ग.getText()).normalize();
            Files.createDirectories(फाइल.getParent());
            Files.writeString(फाइल, स्त्रोत.getText(), StandardCharsets.UTF_8);
            निर्गमाच्या_शेवटी_जोडा(लेबल("save") + ": " + फाइल + "\n");
            return true;
        } catch (Exception अपवाद) { त्रुटी(अपवाद); return false; }
    }

    private int कार्यान्वित_करा(List<String> आदेश) throws Exception {
        प्रक्रिया = new ProcessBuilder(आदेश).directory(संचयीका.toFile()).redirectErrorStream(true).start();
        try (BufferedReader मजकूर_वाचक = new BufferedReader(new InputStreamReader(प्रक्रिया.getInputStream(), StandardCharsets.UTF_8))) {
            String ओळ;
            while ((ओळ = मजकूर_वाचक.readLine()) != null) निर्गमाच्या_शेवटी_जोडा(ओळ + "\n");
        }
        int निर्गमन_संकेतांक = प्रक्रिया.waitFor();
        प्रक्रिया = null;
        निर्गमाच्या_शेवटी_जोडा(लेबल("result") + ": " + निर्गमन_संकेतांक + "\n");
        return निर्गमन_संकेतांक;
    }

    private void स्रोतसंहिता_संकलित_करा(boolean सुरू_करा) {
        if (!संचयीता_करा()) return;
        String फाइल = संचयीका.resolve(मार्ग.getText()).toString();
        String वर्ग = नाव.getText().trim();
        String पाठ्य = बाबी.getText();
        पार्श्वभूमी_कार्यकर्ता.submit(() -> {
            try {
                Files.createDirectories(संचयीका.resolve("classes"));
                int निर्गमन_संकेतांक = कार्यान्वित_करा(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", संचयीका.resolve("classes").toString(), फाइल));
                if (सुरू_करा && निर्गमन_संकेतांक == 0) {
                    List<String> आदेश = new ArrayList<>(Arrays.asList("java", "-cp", संचयीका.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", वर्ग));
                    StreamTokenizer व्याकरणविश्लेषक = new StreamTokenizer(new StringReader(पाठ्य));
                    व्याकरणविश्लेषक.resetSyntax(); व्याकरणविश्लेषक.wordChars(33, 65535); व्याकरणविश्लेषक.whitespaceChars(0, 32);
                    व्याकरणविश्लेषक.quoteChar('"'); व्याकरणविश्लेषक.quoteChar('\'');
                    while (व्याकरणविश्लेषक.nextToken() != StreamTokenizer.TT_EOF) आदेश.add(व्याकरणविश्लेषक.sval);
                    कार्यान्वित_करा(आदेश);
                }
            } catch (Exception अपवाद) { त्रुटी(अपवाद); }
        });
    }

    private void थांबा() {
        Process चालू_प्रक्रिया = प्रक्रिया;
        if (चालू_प्रक्रिया != null) {
            चालू_प्रक्रिया.descendants().forEach(ProcessHandle::destroyForcibly);
            चालू_प्रक्रिया.destroyForcibly();
        }
    }

    private void टर्मिनल() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(संचयीका.toFile()).start(); }
        catch (Exception अपवाद) { त्रुटी(अपवाद); }
    }

    private void संचिका_निवडा() {
        JFileChooser फाइल_निवड_संवाद = new JFileChooser(संचयीका.toFile());
        if (फाइल_निवड_संवाद.showOpenDialog(विंडो) == JFileChooser.APPROVE_OPTION) {
            मार्ग.setText(फाइल_निवड_संवाद.getSelectedFile().getAbsolutePath());
            भार();
        }
    }

    private void आरंभ_करा() {
        try (Reader मजकूर_वाचक = new InputStreamReader(प्रोग्रामिंगकार्यशाळा.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            संवादातील_संदेश.load(मजकूर_वाचक);
            Files.createDirectories(संचयीका);
        } catch (Exception अपवाद) { throw new IllegalStateException(अपवाद); }
        विंडो.setTitle(लेबल("workspace") + " · WorldOS " + लेबल("identity"));
        विंडो.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        विंडो.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent घटना) {
                थांबा(); पार्श्वभूमी_कार्यकर्ता.shutdownNow(); System.exit(0);
            }
        });
        स्त्रोत.setFont(new Font("Monospaced", Font.PLAIN, 17));
        स्त्रोत.setTabSize(4);
        आउटपुट.setFont(new Font("Monospaced", Font.PLAIN, 14));
        आउटपुट.setEditable(false);
        JPanel पटल = new JPanel(new GridLayout(0, 1));
        JPanel फाइल = new JPanel(new FlowLayout(FlowLayout.LEADING));
        फाइल.add(new JLabel(लेबल("file"))); फाइल.add(मार्ग);
        पटल.add(फाइल);
        JPanel साधनपट्टी = new JPanel(new FlowLayout(FlowLayout.LEADING));
        कळ_बटण(साधनपट्टी, "open", () -> संचिका_निवडा());
        कळ_बटण(साधनपट्टी, "save", () -> संचयीता_करा());
        कळ_बटण(साधनपट्टी, "compile", () -> स्रोतसंहिता_संकलित_करा(false));
        कळ_बटण(साधनपट्टी, "run", () -> स्रोतसंहिता_संकलित_करा(true));
        कळ_बटण(साधनपट्टी, "stop", () -> थांबा());
        कळ_बटण(साधनपट्टी, "terminal", () -> टर्मिनल());
        पटल.add(साधनपट्टी);
        JPanel संयोजना = new JPanel(new FlowLayout(FlowLayout.LEADING));
        संयोजना.add(new JLabel(लेबल("class"))); संयोजना.add(नाव);
        संयोजना.add(new JLabel(लेबल("arguments"))); संयोजना.add(बाबी);
        पटल.add(संयोजना);
        JSplitPane विभाजित_फलक = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(स्त्रोत), new JScrollPane(आउटपुट));
        विभाजित_फलक.setResizeWeight(0.72);
        विंडो.add(पटल, BorderLayout.NORTH);
        विंडो.add(विभाजित_फलक, BorderLayout.CENTER);
        पटल.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(लेबल("locale"))));
        विभाजित_फलक.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        स्त्रोत.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        आउटपुट.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension आकार = Toolkit.getDefaultToolkit().getScreenSize();
        विंडो.setSize(Math.min(1240, आकार.width - 40), Math.min(760, आकार.height - 60));
        विंडो.setLocationRelativeTo(null);
        विंडो.setVisible(true);
        भार();
        विभाजित_फलक.setDividerLocation(0.72);
        निर्गमाच्या_शेवटी_जोडा("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        निर्गमाच्या_शेवटी_जोडा(लेबल("help") + "\n");
    }

    public static void main(String[] बाबी) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new प्रोग्रामिंगकार्यशाळा().आरंभ_करा());
    }
}
