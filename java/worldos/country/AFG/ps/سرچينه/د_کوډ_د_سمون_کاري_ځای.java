// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.AFG.l_ps;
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
public final class د_کوډ_د_سمون_کاري_ځای {
    private final JFrame کړکۍ = new JFrame();
    private final JTextArea سرچينه = new JTextArea();
    private final JTextArea د_پروګرام_وتۍ = new JTextArea();
    private final JTextField يونلور = new JTextField("سرچينه.java", 26);
    private final JTextField نوم = new JTextField("سرچينه", 15);
    private final JTextField د_پروګرام_ارګومېنټونه = new JTextField(25);
    private final Properties د_غونډال_پيغامونه = new Properties();
    private final Path درکموند = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService کاري_تار = Executors.newSingleThreadExecutor();
    private volatile Process بهير;

    private String نښکه(String د_پیغام_کیلي) {
        return د_غونډال_پيغامونه.getProperty(د_پیغام_کیلي, د_پیغام_کیلي);
    }

    private void د_وتۍ_په_پای_کې_زیات_کړه(String ليکنه) {
        SwingUtilities.invokeLater(() -> {
            د_پروګرام_وتۍ.append(ليکنه);
            د_پروګرام_وتۍ.setCaretPosition(د_پروګرام_وتۍ.getDocument().getLength());
        });
    }

    private void تېروتنه(Exception د_اجرا_استثنا) {
        د_وتۍ_په_پای_کې_زیات_کړه(نښکه("error") + ": " + د_اجرا_استثنا.toString() + "\n");
    }

    private void د_امر_تڼۍ(JPanel چوکاټ, String د_پیغام_کیلي, Runnable چار) {
        JButton د_امر_تڼۍ = new JButton(نښکه(د_پیغام_کیلي));
        د_امر_تڼۍ.addActionListener(پېښه -> چار.run());
        چوکاټ.add(د_امر_تڼۍ);
    }

    private void لېښل() {
        try {
            سرچينه.setText(Files.readString(درکموند.resolve(يونلور.getText()), StandardCharsets.UTF_8));
            سرچينه.setCaretPosition(0);
        } catch (Exception د_اجرا_استثنا) { تېروتنه(د_اجرا_استثنا); }
    }

    private boolean ساتل() {
        try {
            Path دوتنه = درکموند.resolve(يونلور.getText()).normalize();
            Files.createDirectories(دوتنه.getParent());
            Files.writeString(دوتنه, سرچينه.getText(), StandardCharsets.UTF_8);
            د_وتۍ_په_پای_کې_زیات_کړه(نښکه("save") + ": " + دوتنه + "\n");
            return true;
        } catch (Exception د_اجرا_استثنا) { تېروتنه(د_اجرا_استثنا); return false; }
    }

    private int چلول(List<String> بولۍ) throws Exception {
        بهير = new ProcessBuilder(بولۍ).directory(درکموند.toFile()).redirectErrorStream(true).start();
        try (BufferedReader د_تورو_لوستونکی = new BufferedReader(new InputStreamReader(بهير.getInputStream(), StandardCharsets.UTF_8))) {
            String ليکه;
            while ((ليکه = د_تورو_لوستونکی.readLine()) != null) د_وتۍ_په_پای_کې_زیات_کړه(ليکه + "\n");
        }
        int د_وتلو_کوډ = بهير.waitFor();
        بهير = null;
        د_وتۍ_په_پای_کې_زیات_کړه(نښکه("result") + ": " + د_وتلو_کوډ + "\n");
        return د_وتلو_کوډ;
    }

    private void سرچینه_کوډ_تالیف_کړه(boolean ځغلول) {
        if (!ساتل()) return;
        String دوتنه = درکموند.resolve(يونلور.getText()).toString();
        String د_اصلي_مېتود_ټولګی = نوم.getText().trim();
        String ليکنه = د_پروګرام_ارګومېنټونه.getText();
        کاري_تار.submit(() -> {
            try {
                Files.createDirectories(درکموند.resolve("classes"));
                int د_وتلو_کوډ = چلول(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", درکموند.resolve("classes").toString(), دوتنه));
                if (ځغلول && د_وتلو_کوډ == 0) {
                    List<String> بولۍ = new ArrayList<>(Arrays.asList("java", "-cp", درکموند.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", د_اصلي_مېتود_ټولګی));
                    StreamTokenizer د_ارګومېنټونو_شنونکی = new StreamTokenizer(new StringReader(ليکنه));
                    د_ارګومېنټونو_شنونکی.resetSyntax(); د_ارګومېنټونو_شنونکی.wordChars(33, 65535); د_ارګومېنټونو_شنونکی.whitespaceChars(0, 32);
                    د_ارګومېنټونو_شنونکی.quoteChar('"'); د_ارګومېنټونو_شنونکی.quoteChar('\'');
                    while (د_ارګومېنټونو_شنونکی.nextToken() != StreamTokenizer.TT_EOF) بولۍ.add(د_ارګومېنټونو_شنونکی.sval);
                    چلول(بولۍ);
                }
            } catch (Exception د_اجرا_استثنا) { تېروتنه(د_اجرا_استثنا); }
        });
    }

    private void تمول() {
        Process روانه_پروسه = بهير;
        if (روانه_پروسه != null) {
            روانه_پروسه.descendants().forEach(ProcessHandle::destroyForcibly);
            روانه_پروسه.destroyForcibly();
        }
    }

    private void پايالی() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(درکموند.toFile()).start(); }
        catch (Exception د_اجرا_استثنا) { تېروتنه(د_اجرا_استثنا); }
    }

    private void يوه_دوتنه_وټاکئ() {
        JFileChooser د_دوتنې_د_ټاکلو_کړکۍ = new JFileChooser(درکموند.toFile());
        if (د_دوتنې_د_ټاکلو_کړکۍ.showOpenDialog(کړکۍ) == JFileChooser.APPROVE_OPTION) {
            يونلور.setText(د_دوتنې_د_ټاکلو_کړکۍ.getSelectedFile().getAbsolutePath());
            لېښل();
        }
    }

    private void کاري_ځای_چمتو_کړه() {
        try (Reader د_تورو_لوستونکی = new InputStreamReader(د_کوډ_د_سمون_کاري_ځای.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            د_غونډال_پيغامونه.load(د_تورو_لوستونکی);
            Files.createDirectories(درکموند);
        } catch (Exception د_اجرا_استثنا) { throw new IllegalStateException(د_اجرا_استثنا); }
        کړکۍ.setTitle(نښکه("workspace") + " · WorldOS " + نښکه("identity"));
        کړکۍ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        کړکۍ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent پېښه) {
                تمول(); کاري_تار.shutdownNow(); System.exit(0);
            }
        });
        سرچينه.setFont(new Font("Monospaced", Font.PLAIN, 17));
        سرچينه.setTabSize(4);
        د_پروګرام_وتۍ.setFont(new Font("Monospaced", Font.PLAIN, 14));
        د_پروګرام_وتۍ.setEditable(false);
        JPanel چوکاټ = new JPanel(new GridLayout(0, 1));
        JPanel دوتنه = new JPanel(new FlowLayout(FlowLayout.LEADING));
        دوتنه.add(new JLabel(نښکه("file"))); دوتنه.add(يونلور);
        چوکاټ.add(دوتنه);
        JPanel توکپټه = new JPanel(new FlowLayout(FlowLayout.LEADING));
        د_امر_تڼۍ(توکپټه, "open", () -> يوه_دوتنه_وټاکئ());
        د_امر_تڼۍ(توکپټه, "save", () -> ساتل());
        د_امر_تڼۍ(توکپټه, "compile", () -> سرچینه_کوډ_تالیف_کړه(false));
        د_امر_تڼۍ(توکپټه, "run", () -> سرچینه_کوډ_تالیف_کړه(true));
        د_امر_تڼۍ(توکپټه, "stop", () -> تمول());
        د_امر_تڼۍ(توکپټه, "terminal", () -> پايالی());
        چوکاټ.add(توکپټه);
        JPanel امستنې = new JPanel(new FlowLayout(FlowLayout.LEADING));
        امستنې.add(new JLabel(نښکه("class"))); امستنې.add(نوم);
        امستنې.add(new JLabel(نښکه("arguments"))); امستنې.add(د_پروګرام_ارګومېنټونه);
        چوکاټ.add(امستنې);
        JSplitPane وېشل_شوی_لید = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(سرچينه), new JScrollPane(د_پروګرام_وتۍ));
        وېشل_شوی_لید.setResizeWeight(0.72);
        کړکۍ.add(چوکاټ, BorderLayout.NORTH);
        کړکۍ.add(وېشل_شوی_لید, BorderLayout.CENTER);
        چوکاټ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(نښکه("locale"))));
        وېشل_شوی_لید.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        سرچينه.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        د_پروګرام_وتۍ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension کچ = Toolkit.getDefaultToolkit().getScreenSize();
        کړکۍ.setSize(Math.min(1240, کچ.width - 40), Math.min(760, کچ.height - 60));
        کړکۍ.setLocationRelativeTo(null);
        کړکۍ.setVisible(true);
        لېښل();
        وېشل_شوی_لید.setDividerLocation(0.72);
        د_وتۍ_په_پای_کې_زیات_کړه("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        د_وتۍ_په_پای_کې_زیات_کړه(نښکه("help") + "\n");
    }

    public static void main(String[] د_پروګرام_ارګومېنټونه) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new د_کوډ_د_سمون_کاري_ځای().کاري_ځای_چمتو_کړه());
    }
}
