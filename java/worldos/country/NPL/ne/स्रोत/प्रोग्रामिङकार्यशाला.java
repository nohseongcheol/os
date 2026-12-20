// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NPL.l_ne;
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
public final class प्रोग्रामिङकार्यशाला {
    private final JFrame सन्झ्याल = new JFrame();
    private final JTextArea स्रोत = new JTextArea();
    private final JTextArea निर्गत_पाठ = new JTextArea();
    private final JTextField मार्ग = new JTextField("स्रोत.java", 26);
    private final JTextField नाम = new JTextField("स्रोत", 15);
    private final JTextField तर्क = new JTextField(25);
    private final Properties अन्तरफलकका_सन्देश = new Properties();
    private final Path डाइरेक्टरी = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService पृष्ठभूमि_कार्यकर्ता = Executors.newSingleThreadExecutor();
    private volatile Process प्रक्रिया;

    private String लेबुल(String साँचो) {
        return अन्तरफलकका_सन्देश.getProperty(साँचो, साँचो);
    }

    private void निर्गतको_अन्त्यमा_थप्नुहोस्(String पाठ) {
        SwingUtilities.invokeLater(() -> {
            निर्गत_पाठ.append(पाठ);
            निर्गत_पाठ.setCaretPosition(निर्गत_पाठ.getDocument().getLength());
        });
    }

    private void त्रुटि(Exception अपवाद) {
        निर्गतको_अन्त्यमा_थप्नुहोस्(लेबुल("error") + ": " + अपवाद.toString() + "\n");
    }

    private void बटन(JPanel प्यानल, String साँचो, Runnable कार्य) {
        JButton बटन = new JButton(लेबुल(साँचो));
        बटन.addActionListener(घटना -> कार्य.run());
        प्यानल.add(बटन);
    }

    private void लोड_गर्नुहोस्() {
        try {
            स्रोत.setText(Files.readString(डाइरेक्टरी.resolve(मार्ग.getText()), StandardCharsets.UTF_8));
            स्रोत.setCaretPosition(0);
        } catch (Exception अपवाद) { त्रुटि(अपवाद); }
    }

    private boolean बचत_गर्नुहोस्() {
        try {
            Path फाइल = डाइरेक्टरी.resolve(मार्ग.getText()).normalize();
            Files.createDirectories(फाइल.getParent());
            Files.writeString(फाइल, स्रोत.getText(), StandardCharsets.UTF_8);
            निर्गतको_अन्त्यमा_थप्नुहोस्(लेबुल("save") + ": " + फाइल + "\n");
            return true;
        } catch (Exception अपवाद) { त्रुटि(अपवाद); return false; }
    }

    private int कार्यान्वयन_गर्नुहोस्(List<String> आदेश) throws Exception {
        प्रक्रिया = new ProcessBuilder(आदेश).directory(डाइरेक्टरी.toFile()).redirectErrorStream(true).start();
        try (BufferedReader पाठ_वाचक = new BufferedReader(new InputStreamReader(प्रक्रिया.getInputStream(), StandardCharsets.UTF_8))) {
            String रेखा;
            while ((रेखा = पाठ_वाचक.readLine()) != null) निर्गतको_अन्त्यमा_थप्नुहोस्(रेखा + "\n");
        }
        int निर्गमन_सङ्केत = प्रक्रिया.waitFor();
        प्रक्रिया = null;
        निर्गतको_अन्त्यमा_थप्नुहोस्(लेबुल("result") + ": " + निर्गमन_सङ्केत + "\n");
        return निर्गमन_सङ्केत;
    }

    private void स्रोतकोड_कम्पाइल_गर्नुहोस्(boolean चलाउनुहोस्) {
        if (!बचत_गर्नुहोस्()) return;
        String फाइल = डाइरेक्टरी.resolve(मार्ग.getText()).toString();
        String वर्ग = नाम.getText().trim();
        String पाठ = तर्क.getText();
        पृष्ठभूमि_कार्यकर्ता.submit(() -> {
            try {
                Files.createDirectories(डाइरेक्टरी.resolve("classes"));
                int निर्गमन_सङ्केत = कार्यान्वयन_गर्नुहोस्(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", डाइरेक्टरी.resolve("classes").toString(), फाइल));
                if (चलाउनुहोस् && निर्गमन_सङ्केत == 0) {
                    List<String> आदेश = new ArrayList<>(Arrays.asList("java", "-cp", डाइरेक्टरी.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", वर्ग));
                    StreamTokenizer तर्क_विश्लेषक = new StreamTokenizer(new StringReader(पाठ));
                    तर्क_विश्लेषक.resetSyntax(); तर्क_विश्लेषक.wordChars(33, 65535); तर्क_विश्लेषक.whitespaceChars(0, 32);
                    तर्क_विश्लेषक.quoteChar('"'); तर्क_विश्लेषक.quoteChar('\'');
                    while (तर्क_विश्लेषक.nextToken() != StreamTokenizer.TT_EOF) आदेश.add(तर्क_विश्लेषक.sval);
                    कार्यान्वयन_गर्नुहोस्(आदेश);
                }
            } catch (Exception अपवाद) { त्रुटि(अपवाद); }
        });
    }

    private void रोक्नुहोस्() {
        Process चालु_प्रक्रिया = प्रक्रिया;
        if (चालु_प्रक्रिया != null) {
            चालु_प्रक्रिया.descendants().forEach(ProcessHandle::destroyForcibly);
            चालु_प्रक्रिया.destroyForcibly();
        }
    }

    private void टर्मिनल() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(डाइरेक्टरी.toFile()).start(); }
        catch (Exception अपवाद) { त्रुटि(अपवाद); }
    }

    private void फाइल_चयन_गर्नुहोस्() {
        JFileChooser फाइल_छनोट_संवाद = new JFileChooser(डाइरेक्टरी.toFile());
        if (फाइल_छनोट_संवाद.showOpenDialog(सन्झ्याल) == JFileChooser.APPROVE_OPTION) {
            मार्ग.setText(फाइल_छनोट_संवाद.getSelectedFile().getAbsolutePath());
            लोड_गर्नुहोस्();
        }
    }

    private void आरम्भिक() {
        try (Reader पाठ_वाचक = new InputStreamReader(प्रोग्रामिङकार्यशाला.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            अन्तरफलकका_सन्देश.load(पाठ_वाचक);
            Files.createDirectories(डाइरेक्टरी);
        } catch (Exception अपवाद) { throw new IllegalStateException(अपवाद); }
        सन्झ्याल.setTitle(लेबुल("workspace") + " · WorldOS " + लेबुल("identity"));
        सन्झ्याल.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        सन्झ्याल.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent घटना) {
                रोक्नुहोस्(); पृष्ठभूमि_कार्यकर्ता.shutdownNow(); System.exit(0);
            }
        });
        स्रोत.setFont(new Font("Monospaced", Font.PLAIN, 17));
        स्रोत.setTabSize(4);
        निर्गत_पाठ.setFont(new Font("Monospaced", Font.PLAIN, 14));
        निर्गत_पाठ.setEditable(false);
        JPanel प्यानल = new JPanel(new GridLayout(0, 1));
        JPanel फाइल = new JPanel(new FlowLayout(FlowLayout.LEADING));
        फाइल.add(new JLabel(लेबुल("file"))); फाइल.add(मार्ग);
        प्यानल.add(फाइल);
        JPanel उपकरणपट्टी = new JPanel(new FlowLayout(FlowLayout.LEADING));
        बटन(उपकरणपट्टी, "open", () -> फाइल_चयन_गर्नुहोस्());
        बटन(उपकरणपट्टी, "save", () -> बचत_गर्नुहोस्());
        बटन(उपकरणपट्टी, "compile", () -> स्रोतकोड_कम्पाइल_गर्नुहोस्(false));
        बटन(उपकरणपट्टी, "run", () -> स्रोतकोड_कम्पाइल_गर्नुहोस्(true));
        बटन(उपकरणपट्टी, "stop", () -> रोक्नुहोस्());
        बटन(उपकरणपट्टी, "terminal", () -> टर्मिनल());
        प्यानल.add(उपकरणपट्टी);
        JPanel सेटिङ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        सेटिङ.add(new JLabel(लेबुल("class"))); सेटिङ.add(नाम);
        सेटिङ.add(new JLabel(लेबुल("arguments"))); सेटिङ.add(तर्क);
        प्यानल.add(सेटिङ);
        JSplitPane विभाजित_पाटी = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(स्रोत), new JScrollPane(निर्गत_पाठ));
        विभाजित_पाटी.setResizeWeight(0.72);
        सन्झ्याल.add(प्यानल, BorderLayout.NORTH);
        सन्झ्याल.add(विभाजित_पाटी, BorderLayout.CENTER);
        प्यानल.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(लेबुल("locale"))));
        विभाजित_पाटी.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        स्रोत.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        निर्गत_पाठ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension आकार = Toolkit.getDefaultToolkit().getScreenSize();
        सन्झ्याल.setSize(Math.min(1240, आकार.width - 40), Math.min(760, आकार.height - 60));
        सन्झ्याल.setLocationRelativeTo(null);
        सन्झ्याल.setVisible(true);
        लोड_गर्नुहोस्();
        विभाजित_पाटी.setDividerLocation(0.72);
        निर्गतको_अन्त्यमा_थप्नुहोस्("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        निर्गतको_अन्त्यमा_थप्नुहोस्(लेबुल("help") + "\n");
    }

    public static void main(String[] तर्क) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new प्रोग्रामिङकार्यशाला().आरम्भिक());
    }
}
