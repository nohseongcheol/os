// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_kn;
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
public final class ಪ್ರೋಗ್ರಾಮಿಂಗ್ಕಾರ್ಯಾಗಾರ {
    private final JFrame ವಿಂಡೋ = new JFrame();
    private final JTextArea ಮೂಲ = new JTextArea();
    private final JTextArea ಔಟ್_ಪುಟ್ = new JTextArea();
    private final JTextField ಮಾರ್ಗ = new JTextField("ಮೂಲ.java", 26);
    private final JTextField ಹೆಸರು = new JTextField("ಮೂಲ", 15);
    private final JTextField ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು = new JTextField(25);
    private final Properties ಸಂಪರ್ಕತಳದ_ಸಂದೇಶಗಳು = new Properties();
    private final Path ಕೋಶ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ಹಿನ್ನೆಲೆ_ಕಾರ್ಯನಿರ್ವಾಹಕ = Executors.newSingleThreadExecutor();
    private volatile Process ಪ್ರಕ್ರಿಯೆ;

    private String ಲೇಬಲ್(String ಸಂದೇಶದ_ಕೀಲಿ) {
        return ಸಂಪರ್ಕತಳದ_ಸಂದೇಶಗಳು.getProperty(ಸಂದೇಶದ_ಕೀಲಿ, ಸಂದೇಶದ_ಕೀಲಿ);
    }

    private void ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(String ಪಠ್ಯ) {
        SwingUtilities.invokeLater(() -> {
            ಔಟ್_ಪುಟ್.append(ಪಠ್ಯ);
            ಔಟ್_ಪುಟ್.setCaretPosition(ಔಟ್_ಪುಟ್.getDocument().getLength());
        });
    }

    private void ದೋಷ(Exception ವಿನಾಯಿತಿ) {
        ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(ಲೇಬಲ್("error") + ": " + ವಿನಾಯಿತಿ.toString() + "\n");
    }

    private void ಗುಂಡಿ(JPanel ಫಲಕ, String ಸಂದೇಶದ_ಕೀಲಿ, Runnable ಹಕ್ರಿಯೆ) {
        JButton ಗುಂಡಿ = new JButton(ಲೇಬಲ್(ಸಂದೇಶದ_ಕೀಲಿ));
        ಗುಂಡಿ.addActionListener(ಘಟನೆ -> ಹಕ್ರಿಯೆ.run());
        ಫಲಕ.add(ಗುಂಡಿ);
    }

    private void ಲೋಡ್() {
        try {
            ಮೂಲ.setText(Files.readString(ಕೋಶ.resolve(ಮಾರ್ಗ.getText()), StandardCharsets.UTF_8));
            ಮೂಲ.setCaretPosition(0);
        } catch (Exception ವಿನಾಯಿತಿ) { ದೋಷ(ವಿನಾಯಿತಿ); }
    }

    private boolean ಉಳಿಸು() {
        try {
            Path ಕಡತ = ಕೋಶ.resolve(ಮಾರ್ಗ.getText()).normalize();
            Files.createDirectories(ಕಡತ.getParent());
            Files.writeString(ಕಡತ, ಮೂಲ.getText(), StandardCharsets.UTF_8);
            ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(ಲೇಬಲ್("save") + ": " + ಕಡತ + "\n");
            return true;
        } catch (Exception ವಿನಾಯಿತಿ) { ದೋಷ(ವಿನಾಯಿತಿ); return false; }
    }

    private int ಚಲಾಯಿಸು(List<String> ಆಜ್ಞೆ) throws Exception {
        ಪ್ರಕ್ರಿಯೆ = new ProcessBuilder(ಆಜ್ಞೆ).directory(ಕೋಶ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ಪಠ್ಯ_ಓದುಗ = new BufferedReader(new InputStreamReader(ಪ್ರಕ್ರಿಯೆ.getInputStream(), StandardCharsets.UTF_8))) {
            String ಸಾಲು;
            while ((ಸಾಲು = ಪಠ್ಯ_ಓದುಗ.readLine()) != null) ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(ಸಾಲು + "\n");
        }
        int ನಿರ್ಗಮನ_ಸಂಕೇತ = ಪ್ರಕ್ರಿಯೆ.waitFor();
        ಪ್ರಕ್ರಿಯೆ = null;
        ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(ಲೇಬಲ್("result") + ": " + ನಿರ್ಗಮನ_ಸಂಕೇತ + "\n");
        return ನಿರ್ಗಮನ_ಸಂಕೇತ;
    }

    private void ಮೂಲಸಂಕೇತವನ್ನು_ಕಂಪೈಲ್_ಮಾಡು(boolean ಚಲಾಯಿಸು_2) {
        if (!ಉಳಿಸು()) return;
        String ಕಡತ = ಕೋಶ.resolve(ಮಾರ್ಗ.getText()).toString();
        String ವರ್ಗದ_ಹೆಸರು = ಹೆಸರು.getText().trim();
        String ಪಠ್ಯ = ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು.getText();
        ಹಿನ್ನೆಲೆ_ಕಾರ್ಯನಿರ್ವಾಹಕ.submit(() -> {
            try {
                Files.createDirectories(ಕೋಶ.resolve("classes"));
                int ನಿರ್ಗಮನ_ಸಂಕೇತ = ಚಲಾಯಿಸು(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ಕೋಶ.resolve("classes").toString(), ಕಡತ));
                if (ಚಲಾಯಿಸು_2 && ನಿರ್ಗಮನ_ಸಂಕೇತ == 0) {
                    List<String> ಆಜ್ಞೆ = new ArrayList<>(Arrays.asList("java", "-cp", ಕೋಶ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", ವರ್ಗದ_ಹೆಸರು));
                    StreamTokenizer ಪಾರ್ಸರ್ = new StreamTokenizer(new StringReader(ಪಠ್ಯ));
                    ಪಾರ್ಸರ್.resetSyntax(); ಪಾರ್ಸರ್.wordChars(33, 65535); ಪಾರ್ಸರ್.whitespaceChars(0, 32);
                    ಪಾರ್ಸರ್.quoteChar('"'); ಪಾರ್ಸರ್.quoteChar('\'');
                    while (ಪಾರ್ಸರ್.nextToken() != StreamTokenizer.TT_EOF) ಆಜ್ಞೆ.add(ಪಾರ್ಸರ್.sval);
                    ಚಲಾಯಿಸು(ಆಜ್ಞೆ);
                }
            } catch (Exception ವಿನಾಯಿತಿ) { ದೋಷ(ವಿನಾಯಿತಿ); }
        });
    }

    private void ನಿಲ್ಲು() {
        Process ಪ್ರಸ್ತುತ_ಪ್ರಕ್ರಿಯೆ = ಪ್ರಕ್ರಿಯೆ;
        if (ಪ್ರಸ್ತುತ_ಪ್ರಕ್ರಿಯೆ != null) {
            ಪ್ರಸ್ತುತ_ಪ್ರಕ್ರಿಯೆ.descendants().forEach(ProcessHandle::destroyForcibly);
            ಪ್ರಸ್ತುತ_ಪ್ರಕ್ರಿಯೆ.destroyForcibly();
        }
    }

    private void ಟರ್ಮಿನಲ್() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ಕೋಶ.toFile()).start(); }
        catch (Exception ವಿನಾಯಿತಿ) { ದೋಷ(ವಿನಾಯಿತಿ); }
    }

    private void ಕಡತವನ್ನು_ಆಯ್ಕೆಮಾಡಿ() {
        JFileChooser ಕಡತ_ಆಯ್ಕೆಯ_ಕಿಟಕಿ = new JFileChooser(ಕೋಶ.toFile());
        if (ಕಡತ_ಆಯ್ಕೆಯ_ಕಿಟಕಿ.showOpenDialog(ವಿಂಡೋ) == JFileChooser.APPROVE_OPTION) {
            ಮಾರ್ಗ.setText(ಕಡತ_ಆಯ್ಕೆಯ_ಕಿಟಕಿ.getSelectedFile().getAbsolutePath());
            ಲೋಡ್();
        }
    }

    private void ಆರಂಭಗೊಳಿಸು() {
        try (Reader ಪಠ್ಯ_ಓದುಗ = new InputStreamReader(ಪ್ರೋಗ್ರಾಮಿಂಗ್ಕಾರ್ಯಾಗಾರ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ಸಂಪರ್ಕತಳದ_ಸಂದೇಶಗಳು.load(ಪಠ್ಯ_ಓದುಗ);
            Files.createDirectories(ಕೋಶ);
        } catch (Exception ವಿನಾಯಿತಿ) { throw new IllegalStateException(ವಿನಾಯಿತಿ); }
        ವಿಂಡೋ.setTitle(ಲೇಬಲ್("workspace") + " · WorldOS " + ಲೇಬಲ್("identity"));
        ವಿಂಡೋ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ವಿಂಡೋ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ಘಟನೆ) {
                ನಿಲ್ಲು(); ಹಿನ್ನೆಲೆ_ಕಾರ್ಯನಿರ್ವಾಹಕ.shutdownNow(); System.exit(0);
            }
        });
        ಮೂಲ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ಮೂಲ.setTabSize(4);
        ಔಟ್_ಪುಟ್.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ಔಟ್_ಪುಟ್.setEditable(false);
        JPanel ಫಲಕ = new JPanel(new GridLayout(0, 1));
        JPanel ಕಡತ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ಕಡತ.add(new JLabel(ಲೇಬಲ್("file"))); ಕಡತ.add(ಮಾರ್ಗ);
        ಫಲಕ.add(ಕಡತ);
        JPanel ಉಪಕರಣಪಟ್ಟಿ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "open", () -> ಕಡತವನ್ನು_ಆಯ್ಕೆಮಾಡಿ());
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "save", () -> ಉಳಿಸು());
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "compile", () -> ಮೂಲಸಂಕೇತವನ್ನು_ಕಂಪೈಲ್_ಮಾಡು(false));
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "run", () -> ಮೂಲಸಂಕೇತವನ್ನು_ಕಂಪೈಲ್_ಮಾಡು(true));
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "stop", () -> ನಿಲ್ಲು());
        ಗುಂಡಿ(ಉಪಕರಣಪಟ್ಟಿ, "terminal", () -> ಟರ್ಮಿನಲ್());
        ಫಲಕ.add(ಉಪಕರಣಪಟ್ಟಿ);
        JPanel ಸಿದ್ಧತೆಗಳು = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ಸಿದ್ಧತೆಗಳು.add(new JLabel(ಲೇಬಲ್("class"))); ಸಿದ್ಧತೆಗಳು.add(ಹೆಸರು);
        ಸಿದ್ಧತೆಗಳು.add(new JLabel(ಲೇಬಲ್("arguments"))); ಸಿದ್ಧತೆಗಳು.add(ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು);
        ಫಲಕ.add(ಸಿದ್ಧತೆಗಳು);
        JSplitPane ವಿಭಜಿತ_ಫಲಕ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ಮೂಲ), new JScrollPane(ಔಟ್_ಪುಟ್));
        ವಿಭಜಿತ_ಫಲಕ.setResizeWeight(0.72);
        ವಿಂಡೋ.add(ಫಲಕ, BorderLayout.NORTH);
        ವಿಂಡೋ.add(ವಿಭಜಿತ_ಫಲಕ, BorderLayout.CENTER);
        ಫಲಕ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ಲೇಬಲ್("locale"))));
        ವಿಭಜಿತ_ಫಲಕ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ಮೂಲ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        ಔಟ್_ಪುಟ್.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ಗಾತ್ರ = Toolkit.getDefaultToolkit().getScreenSize();
        ವಿಂಡೋ.setSize(Math.min(1240, ಗಾತ್ರ.width - 40), Math.min(760, ಗಾತ್ರ.height - 60));
        ವಿಂಡೋ.setLocationRelativeTo(null);
        ವಿಂಡೋ.setVisible(true);
        ಲೋಡ್();
        ವಿಭಜಿತ_ಫಲಕ.setDividerLocation(0.72);
        ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ಔಟ್ಪುಟಿನ_ಕೊನೆಗೆ_ಸೇರಿಸು(ಲೇಬಲ್("help") + "\n");
    }

    public static void main(String[] ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ಪ್ರೋಗ್ರಾಮಿಂಗ್ಕಾರ್ಯಾಗಾರ().ಆರಂಭಗೊಳಿಸು());
    }
}
