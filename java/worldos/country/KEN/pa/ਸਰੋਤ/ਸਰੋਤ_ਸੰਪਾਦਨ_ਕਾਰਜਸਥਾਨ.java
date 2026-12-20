// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.KEN.l_pa;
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
public final class ਸਰੋਤ_ਸੰਪਾਦਨ_ਕਾਰਜਸਥਾਨ {
    private final JFrame ਵਿੰਡੋ = new JFrame();
    private final JTextArea ਸਰੋਤ = new JTextArea();
    private final JTextArea ਆਉਟਪੁੱਟ = new JTextArea();
    private final JTextField ਮਾਰਗ = new JTextField("ਸਰੋਤ.java", 26);
    private final JTextField ਨਾਂ = new JTextField("ਸਰੋਤ", 15);
    private final JTextField ਆਰਗੂਮੈਂਟ = new JTextField(25);
    private final Properties ਸਿਸਟਮ_ਸੁਨੇਹੇ = new Properties();
    private final Path ਡਾਇਰੈਕਟਰੀ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ਕਾਰਜਕਾਰੀ_ਥਰਿੱਡ = Executors.newSingleThreadExecutor();
    private volatile Process ਪਰੋਸੈੱਸ;

    private String ਲੇਬਲ(String ਸਵਿੱਚ) {
        return ਸਿਸਟਮ_ਸੁਨੇਹੇ.getProperty(ਸਵਿੱਚ, ਸਵਿੱਚ);
    }

    private void ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(String ਟੈਕਸਟ) {
        SwingUtilities.invokeLater(() -> {
            ਆਉਟਪੁੱਟ.append(ਟੈਕਸਟ);
            ਆਉਟਪੁੱਟ.setCaretPosition(ਆਉਟਪੁੱਟ.getDocument().getLength());
        });
    }

    private void ਗਲਤੀ(Exception ਅਪਵਾਦ) {
        ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(ਲੇਬਲ("error") + ": " + ਅਪਵਾਦ.toString() + "\n");
    }

    private void ਬਟਨ(JPanel ਪੈਨਲ, String ਸਵਿੱਚ, Runnable ਐਕਸ਼ਨ) {
        JButton ਬਟਨ = new JButton(ਲੇਬਲ(ਸਵਿੱਚ));
        ਬਟਨ.addActionListener(ਇੰਟਰਫੇਸ_ਘਟਨਾ -> ਐਕਸ਼ਨ.run());
        ਪੈਨਲ.add(ਬਟਨ);
    }

    private void ਲੋਡ() {
        try {
            ਸਰੋਤ.setText(Files.readString(ਡਾਇਰੈਕਟਰੀ.resolve(ਮਾਰਗ.getText()), StandardCharsets.UTF_8));
            ਸਰੋਤ.setCaretPosition(0);
        } catch (Exception ਅਪਵਾਦ) { ਗਲਤੀ(ਅਪਵਾਦ); }
    }

    private boolean ਸੰਭਾਲੋ() {
        try {
            Path ਫਾਇਲ = ਡਾਇਰੈਕਟਰੀ.resolve(ਮਾਰਗ.getText()).normalize();
            Files.createDirectories(ਫਾਇਲ.getParent());
            Files.writeString(ਫਾਇਲ, ਸਰੋਤ.getText(), StandardCharsets.UTF_8);
            ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(ਲੇਬਲ("save") + ": " + ਫਾਇਲ + "\n");
            return true;
        } catch (Exception ਅਪਵਾਦ) { ਗਲਤੀ(ਅਪਵਾਦ); return false; }
    }

    private int ਚਲਾਓ(List<String> ਕਮਾਂਡ) throws Exception {
        ਪਰੋਸੈੱਸ = new ProcessBuilder(ਕਮਾਂਡ).directory(ਡਾਇਰੈਕਟਰੀ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ਅੱਖਰ_ਪੜ੍ਹਨ_ਵਾਲਾ = new BufferedReader(new InputStreamReader(ਪਰੋਸੈੱਸ.getInputStream(), StandardCharsets.UTF_8))) {
            String ਲਾਈਨ;
            while ((ਲਾਈਨ = ਅੱਖਰ_ਪੜ੍ਹਨ_ਵਾਲਾ.readLine()) != null) ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(ਲਾਈਨ + "\n");
        }
        int ਨਿਕਾਸ_ਕੋਡ = ਪਰੋਸੈੱਸ.waitFor();
        ਪਰੋਸੈੱਸ = null;
        ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(ਲੇਬਲ("result") + ": " + ਨਿਕਾਸ_ਕੋਡ + "\n");
        return ਨਿਕਾਸ_ਕੋਡ;
    }

    private void ਸਰੋਤ_ਕੋਡ_ਕੰਪਾਇਲ_ਕਰੋ(boolean ਚਲਾਓ_2) {
        if (!ਸੰਭਾਲੋ()) return;
        String ਫਾਇਲ = ਡਾਇਰੈਕਟਰੀ.resolve(ਮਾਰਗ.getText()).toString();
        String ਕਲਾਸ = ਨਾਂ.getText().trim();
        String ਟੈਕਸਟ = ਆਰਗੂਮੈਂਟ.getText();
        ਕਾਰਜਕਾਰੀ_ਥਰਿੱਡ.submit(() -> {
            try {
                Files.createDirectories(ਡਾਇਰੈਕਟਰੀ.resolve("classes"));
                int ਨਿਕਾਸ_ਕੋਡ = ਚਲਾਓ(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ਡਾਇਰੈਕਟਰੀ.resolve("classes").toString(), ਫਾਇਲ));
                if (ਚਲਾਓ_2 && ਨਿਕਾਸ_ਕੋਡ == 0) {
                    List<String> ਕਮਾਂਡ = new ArrayList<>(Arrays.asList("java", "-cp", ਡਾਇਰੈਕਟਰੀ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", ਕਲਾਸ));
                    StreamTokenizer ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ = new StreamTokenizer(new StringReader(ਟੈਕਸਟ));
                    ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.resetSyntax(); ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.wordChars(33, 65535); ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.whitespaceChars(0, 32);
                    ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.quoteChar('"'); ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.quoteChar('\'');
                    while (ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.nextToken() != StreamTokenizer.TT_EOF) ਕਮਾਂਡ.add(ਆਰਗੂਮੈਂਟ_ਵਿਸ਼ਲੇਸ਼ਕ.sval);
                    ਚਲਾਓ(ਕਮਾਂਡ);
                }
            } catch (Exception ਅਪਵਾਦ) { ਗਲਤੀ(ਅਪਵਾਦ); }
        });
    }

    private void ਰੋਕੋ() {
        Process ਮੌਜੂਦਾ_ਪ੍ਰਕਿਰਿਆ = ਪਰੋਸੈੱਸ;
        if (ਮੌਜੂਦਾ_ਪ੍ਰਕਿਰਿਆ != null) {
            ਮੌਜੂਦਾ_ਪ੍ਰਕਿਰਿਆ.descendants().forEach(ProcessHandle::destroyForcibly);
            ਮੌਜੂਦਾ_ਪ੍ਰਕਿਰਿਆ.destroyForcibly();
        }
    }

    private void ਟਰਮੀਨਲ() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ਡਾਇਰੈਕਟਰੀ.toFile()).start(); }
        catch (Exception ਅਪਵਾਦ) { ਗਲਤੀ(ਅਪਵਾਦ); }
    }

    private void ਫ਼ਾਈਲ_ਚੁਣੋ() {
        JFileChooser ਫ਼ਾਇਲ_ਚੋਣਕਾਰ_ਵਿਜੈਟ = new JFileChooser(ਡਾਇਰੈਕਟਰੀ.toFile());
        if (ਫ਼ਾਇਲ_ਚੋਣਕਾਰ_ਵਿਜੈਟ.showOpenDialog(ਵਿੰਡੋ) == JFileChooser.APPROVE_OPTION) {
            ਮਾਰਗ.setText(ਫ਼ਾਇਲ_ਚੋਣਕਾਰ_ਵਿਜੈਟ.getSelectedFile().getAbsolutePath());
            ਲੋਡ();
        }
    }

    private void ਅਰੰਭ_ਕਰੋ() {
        try (Reader ਅੱਖਰ_ਪੜ੍ਹਨ_ਵਾਲਾ = new InputStreamReader(ਸਰੋਤ_ਸੰਪਾਦਨ_ਕਾਰਜਸਥਾਨ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ਸਿਸਟਮ_ਸੁਨੇਹੇ.load(ਅੱਖਰ_ਪੜ੍ਹਨ_ਵਾਲਾ);
            Files.createDirectories(ਡਾਇਰੈਕਟਰੀ);
        } catch (Exception ਅਪਵਾਦ) { throw new IllegalStateException(ਅਪਵਾਦ); }
        ਵਿੰਡੋ.setTitle(ਲੇਬਲ("workspace") + " · WorldOS " + ਲੇਬਲ("identity"));
        ਵਿੰਡੋ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ਵਿੰਡੋ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ਇੰਟਰਫੇਸ_ਘਟਨਾ) {
                ਰੋਕੋ(); ਕਾਰਜਕਾਰੀ_ਥਰਿੱਡ.shutdownNow(); System.exit(0);
            }
        });
        ਸਰੋਤ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ਸਰੋਤ.setTabSize(4);
        ਆਉਟਪੁੱਟ.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ਆਉਟਪੁੱਟ.setEditable(false);
        JPanel ਪੈਨਲ = new JPanel(new GridLayout(0, 1));
        JPanel ਫਾਇਲ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ਫਾਇਲ.add(new JLabel(ਲੇਬਲ("file"))); ਫਾਇਲ.add(ਮਾਰਗ);
        ਪੈਨਲ.add(ਫਾਇਲ);
        JPanel ਟੂਲਬਾਰ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ਬਟਨ(ਟੂਲਬਾਰ, "open", () -> ਫ਼ਾਈਲ_ਚੁਣੋ());
        ਬਟਨ(ਟੂਲਬਾਰ, "save", () -> ਸੰਭਾਲੋ());
        ਬਟਨ(ਟੂਲਬਾਰ, "compile", () -> ਸਰੋਤ_ਕੋਡ_ਕੰਪਾਇਲ_ਕਰੋ(false));
        ਬਟਨ(ਟੂਲਬਾਰ, "run", () -> ਸਰੋਤ_ਕੋਡ_ਕੰਪਾਇਲ_ਕਰੋ(true));
        ਬਟਨ(ਟੂਲਬਾਰ, "stop", () -> ਰੋਕੋ());
        ਬਟਨ(ਟੂਲਬਾਰ, "terminal", () -> ਟਰਮੀਨਲ());
        ਪੈਨਲ.add(ਟੂਲਬਾਰ);
        JPanel ਸੈਟਿੰਗ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ਸੈਟਿੰਗ.add(new JLabel(ਲੇਬਲ("class"))); ਸੈਟਿੰਗ.add(ਨਾਂ);
        ਸੈਟਿੰਗ.add(new JLabel(ਲੇਬਲ("arguments"))); ਸੈਟਿੰਗ.add(ਆਰਗੂਮੈਂਟ);
        ਪੈਨਲ.add(ਸੈਟਿੰਗ);
        JSplitPane ਵੰਡਿਆ_ਦ੍ਰਿਸ਼ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ਸਰੋਤ), new JScrollPane(ਆਉਟਪੁੱਟ));
        ਵੰਡਿਆ_ਦ੍ਰਿਸ਼.setResizeWeight(0.72);
        ਵਿੰਡੋ.add(ਪੈਨਲ, BorderLayout.NORTH);
        ਵਿੰਡੋ.add(ਵੰਡਿਆ_ਦ੍ਰਿਸ਼, BorderLayout.CENTER);
        ਪੈਨਲ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ਲੇਬਲ("locale"))));
        ਵੰਡਿਆ_ਦ੍ਰਿਸ਼.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ਸਰੋਤ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        ਆਉਟਪੁੱਟ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ਆਕਾਰ = Toolkit.getDefaultToolkit().getScreenSize();
        ਵਿੰਡੋ.setSize(Math.min(1240, ਆਕਾਰ.width - 40), Math.min(760, ਆਕਾਰ.height - 60));
        ਵਿੰਡੋ.setLocationRelativeTo(null);
        ਵਿੰਡੋ.setVisible(true);
        ਲੋਡ();
        ਵੰਡਿਆ_ਦ੍ਰਿਸ਼.setDividerLocation(0.72);
        ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ਆਉਟਪੁੱਟ_ਦੇ_ਅੰਤ_ਵਿੱਚ_ਜੋੜੋ(ਲੇਬਲ("help") + "\n");
    }

    public static void main(String[] ਆਰਗੂਮੈਂਟ) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ਸਰੋਤ_ਸੰਪਾਦਨ_ਕਾਰਜਸਥਾਨ().ਅਰੰਭ_ਕਰੋ());
    }
}
