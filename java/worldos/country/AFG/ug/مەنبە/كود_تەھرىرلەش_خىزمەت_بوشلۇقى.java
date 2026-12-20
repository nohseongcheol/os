// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.AFG.l_ug;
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
public final class كود_تەھرىرلەش_خىزمەت_بوشلۇقى {
    private final JFrame كۆزنەك = new JFrame();
    private final JTextArea مەنبە = new JTextArea();
    private final JTextArea چىقار = new JTextArea();
    private final JTextField يول = new JTextField("مەنبە.java", 26);
    private final JTextField ئاتى = new JTextField("مەنبە", 15);
    private final JTextField ئۆزگەرگۈچىلەر = new JTextField(25);
    private final Properties ئارايۈز_ئۇچۇرلىرى = new Properties();
    private final Path مۇندەرىجە = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ئىشچى_تارماق_جەريان = Executors.newSingleThreadExecutor();
    private volatile Process جەريان;

    private String ئەن(String ئۇچۇر_ئاچقۇچى) {
        return ئارايۈز_ئۇچۇرلىرى.getProperty(ئۇچۇر_ئاچقۇچى, ئۇچۇر_ئاچقۇچى);
    }

    private void چىقىرىشنىڭ_ئاخىرىغا_قوش(String تېكىست) {
        SwingUtilities.invokeLater(() -> {
            چىقار.append(تېكىست);
            چىقار.setCaretPosition(چىقار.getDocument().getLength());
        });
    }

    private void خاتالىق(Exception مۇستەسنا_ھالەت) {
        چىقىرىشنىڭ_ئاخىرىغا_قوش(ئەن("error") + ": " + مۇستەسنا_ھالەت.toString() + "\n");
    }

    private void كۇنۇپكا(JPanel تاختا, String ئۇچۇر_ئاچقۇچى, Runnable مەشغۇلات) {
        JButton كۇنۇپكا = new JButton(ئەن(ئۇچۇر_ئاچقۇچى));
        كۇنۇپكا.addActionListener(ھادىسە -> مەشغۇلات.run());
        تاختا.add(كۇنۇپكا);
    }

    private void يۈك() {
        try {
            مەنبە.setText(Files.readString(مۇندەرىجە.resolve(يول.getText()), StandardCharsets.UTF_8));
            مەنبە.setCaretPosition(0);
        } catch (Exception مۇستەسنا_ھالەت) { خاتالىق(مۇستەسنا_ھالەت); }
    }

    private boolean ساقلاش() {
        try {
            Path ھۆججەت = مۇندەرىجە.resolve(يول.getText()).normalize();
            Files.createDirectories(ھۆججەت.getParent());
            Files.writeString(ھۆججەت, مەنبە.getText(), StandardCharsets.UTF_8);
            چىقىرىشنىڭ_ئاخىرىغا_قوش(ئەن("save") + ": " + ھۆججەت + "\n");
            return true;
        } catch (Exception مۇستەسنا_ھالەت) { خاتالىق(مۇستەسنا_ھالەت); return false; }
    }

    private int ئىجرا_قىل(List<String> بۇيرۇق) throws Exception {
        جەريان = new ProcessBuilder(بۇيرۇق).directory(مۇندەرىجە.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ھەرپ_ئوقۇغۇچ = new BufferedReader(new InputStreamReader(جەريان.getInputStream(), StandardCharsets.UTF_8))) {
            String قۇر;
            while ((قۇر = ھەرپ_ئوقۇغۇچ.readLine()) != null) چىقىرىشنىڭ_ئاخىرىغا_قوش(قۇر + "\n");
        }
        int چېكىنىش_كودى = جەريان.waitFor();
        جەريان = null;
        چىقىرىشنىڭ_ئاخىرىغا_قوش(ئەن("result") + ": " + چېكىنىش_كودى + "\n");
        return چېكىنىش_كودى;
    }

    private void مەنبە_كودىنى_تۈز(boolean ئىجرا_قىل_2) {
        if (!ساقلاش()) return;
        String ھۆججەت = مۇندەرىجە.resolve(يول.getText()).toString();
        String تىپ = ئاتى.getText().trim();
        String تېكىست = ئۆزگەرگۈچىلەر.getText();
        ئىشچى_تارماق_جەريان.submit(() -> {
            try {
                Files.createDirectories(مۇندەرىجە.resolve("classes"));
                int چېكىنىش_كودى = ئىجرا_قىل(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", مۇندەرىجە.resolve("classes").toString(), ھۆججەت));
                if (ئىجرا_قىل_2 && چېكىنىش_كودى == 0) {
                    List<String> بۇيرۇق = new ArrayList<>(Arrays.asList("java", "-cp", مۇندەرىجە.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", تىپ));
                    StreamTokenizer پارامېتىر_تەھلىللىگۈچ = new StreamTokenizer(new StringReader(تېكىست));
                    پارامېتىر_تەھلىللىگۈچ.resetSyntax(); پارامېتىر_تەھلىللىگۈچ.wordChars(33, 65535); پارامېتىر_تەھلىللىگۈچ.whitespaceChars(0, 32);
                    پارامېتىر_تەھلىللىگۈچ.quoteChar('"'); پارامېتىر_تەھلىللىگۈچ.quoteChar('\'');
                    while (پارامېتىر_تەھلىللىگۈچ.nextToken() != StreamTokenizer.TT_EOF) بۇيرۇق.add(پارامېتىر_تەھلىللىگۈچ.sval);
                    ئىجرا_قىل(بۇيرۇق);
                }
            } catch (Exception مۇستەسنا_ھالەت) { خاتالىق(مۇستەسنا_ھالەت); }
        });
    }

    private void توختا() {
        Process ھازىرقى_ۋاقىت = جەريان;
        if (ھازىرقى_ۋاقىت != null) {
            ھازىرقى_ۋاقىت.descendants().forEach(ProcessHandle::destroyForcibly);
            ھازىرقى_ۋاقىت.destroyForcibly();
        }
    }

    private void تېرمىنال() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(مۇندەرىجە.toFile()).start(); }
        catch (Exception مۇستەسنا_ھالەت) { خاتالىق(مۇستەسنا_ھالەت); }
    }

    private void تاللا() {
        JFileChooser ھۆججەت_تاللاش_كۆزنىكى = new JFileChooser(مۇندەرىجە.toFile());
        if (ھۆججەت_تاللاش_كۆزنىكى.showOpenDialog(كۆزنەك) == JFileChooser.APPROVE_OPTION) {
            يول.setText(ھۆججەت_تاللاش_كۆزنىكى.getSelectedFile().getAbsolutePath());
            يۈك();
        }
    }

    private void دەسلەپلەشتۈرمەك() {
        try (Reader ھەرپ_ئوقۇغۇچ = new InputStreamReader(كود_تەھرىرلەش_خىزمەت_بوشلۇقى.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ئارايۈز_ئۇچۇرلىرى.load(ھەرپ_ئوقۇغۇچ);
            Files.createDirectories(مۇندەرىجە);
        } catch (Exception مۇستەسنا_ھالەت) { throw new IllegalStateException(مۇستەسنا_ھالەت); }
        كۆزنەك.setTitle(ئەن("workspace") + " · WorldOS " + ئەن("identity"));
        كۆزنەك.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        كۆزنەك.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ھادىسە) {
                توختا(); ئىشچى_تارماق_جەريان.shutdownNow(); System.exit(0);
            }
        });
        مەنبە.setFont(new Font("Monospaced", Font.PLAIN, 17));
        مەنبە.setTabSize(4);
        چىقار.setFont(new Font("Monospaced", Font.PLAIN, 14));
        چىقار.setEditable(false);
        JPanel تاختا = new JPanel(new GridLayout(0, 1));
        JPanel ھۆججەت = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ھۆججەت.add(new JLabel(ئەن("file"))); ھۆججەت.add(يول);
        تاختا.add(ھۆججەت);
        JPanel قورال_بالداق = new JPanel(new FlowLayout(FlowLayout.LEADING));
        كۇنۇپكا(قورال_بالداق, "open", () -> تاللا());
        كۇنۇپكا(قورال_بالداق, "save", () -> ساقلاش());
        كۇنۇپكا(قورال_بالداق, "compile", () -> مەنبە_كودىنى_تۈز(false));
        كۇنۇپكا(قورال_بالداق, "run", () -> مەنبە_كودىنى_تۈز(true));
        كۇنۇپكا(قورال_بالداق, "stop", () -> توختا());
        كۇنۇپكا(قورال_بالداق, "terminal", () -> تېرمىنال());
        تاختا.add(قورال_بالداق);
        JPanel تەڭشەكلەر = new JPanel(new FlowLayout(FlowLayout.LEADING));
        تەڭشەكلەر.add(new JLabel(ئەن("class"))); تەڭشەكلەر.add(ئاتى);
        تەڭشەكلەر.add(new JLabel(ئەن("arguments"))); تەڭشەكلەر.add(ئۆزگەرگۈچىلەر);
        تاختا.add(تەڭشەكلەر);
        JSplitPane بۆلۈنگەن_كۆرۈنۈش = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(مەنبە), new JScrollPane(چىقار));
        بۆلۈنگەن_كۆرۈنۈش.setResizeWeight(0.72);
        كۆزنەك.add(تاختا, BorderLayout.NORTH);
        كۆزنەك.add(بۆلۈنگەن_كۆرۈنۈش, BorderLayout.CENTER);
        تاختا.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ئەن("locale"))));
        بۆلۈنگەن_كۆرۈنۈش.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        مەنبە.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        چىقار.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension چوڭلۇقى = Toolkit.getDefaultToolkit().getScreenSize();
        كۆزنەك.setSize(Math.min(1240, چوڭلۇقى.width - 40), Math.min(760, چوڭلۇقى.height - 60));
        كۆزنەك.setLocationRelativeTo(null);
        كۆزنەك.setVisible(true);
        يۈك();
        بۆلۈنگەن_كۆرۈنۈش.setDividerLocation(0.72);
        چىقىرىشنىڭ_ئاخىرىغا_قوش("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        چىقىرىشنىڭ_ئاخىرىغا_قوش(ئەن("help") + "\n");
    }

    public static void main(String[] ئۆزگەرگۈچىلەر) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new كود_تەھرىرلەش_خىزمەت_بوشلۇقى().دەسلەپلەشتۈرمەك());
    }
}
