// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_ur;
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
public final class پروگرام_سازی_کی_کارگاہ {
    private final JFrame ونڈو = new JFrame();
    private final JTextArea ماخذ_فائل = new JTextArea();
    private final JTextArea اخراج_کا_مقام = new JTextArea();
    private final JTextField راستہ_2 = new JTextField("ماخذ_فائل.java", 26);
    private final JTextField نام = new JTextField("ماخذ_فائل", 15);
    private final JTextField دلائل = new JTextField(25);
    private final Properties صارف_رابطے_کے_پیغامات = new Properties();
    private final Path راستہ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService پس_منظر_میں_کام_کرنے_والا = Executors.newSingleThreadExecutor();
    private volatile Process عمل_کاری;

    private String سرنامہ(String پیغام_کی_کلید) {
        return صارف_رابطے_کے_پیغامات.getProperty(پیغام_کی_کلید, پیغام_کی_کلید);
    }

    private void خروج_کے_آخر_میں_لکھیں(String متن) {
        SwingUtilities.invokeLater(() -> {
            اخراج_کا_مقام.append(متن);
            اخراج_کا_مقام.setCaretPosition(اخراج_کا_مقام.getDocument().getLength());
        });
    }

    private void غلطی(Exception استثنا) {
        خروج_کے_آخر_میں_لکھیں(سرنامہ("error") + ": " + استثنا.toString() + "\n");
    }

    private void بٹن(JPanel پینل, String پیغام_کی_کلید, Runnable عمل) {
        JButton بٹن = new JButton(سرنامہ(پیغام_کی_کلید));
        بٹن.addActionListener(واقعہ -> عمل.run());
        پینل.add(بٹن);
    }

    private void بوجھ() {
        try {
            ماخذ_فائل.setText(Files.readString(راستہ.resolve(راستہ_2.getText()), StandardCharsets.UTF_8));
            ماخذ_فائل.setCaretPosition(0);
        } catch (Exception استثنا) { غلطی(استثنا); }
    }

    private boolean محفوظ_کریں() {
        try {
            Path فائل_کا_نام = راستہ.resolve(راستہ_2.getText()).normalize();
            Files.createDirectories(فائل_کا_نام.getParent());
            Files.writeString(فائل_کا_نام, ماخذ_فائل.getText(), StandardCharsets.UTF_8);
            خروج_کے_آخر_میں_لکھیں(سرنامہ("save") + ": " + فائل_کا_نام + "\n");
            return true;
        } catch (Exception استثنا) { غلطی(استثنا); return false; }
    }

    private int اطلاق(List<String> حکم) throws Exception {
        عمل_کاری = new ProcessBuilder(حکم).directory(راستہ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader متن_پڑھنے_والا = new BufferedReader(new InputStreamReader(عمل_کاری.getInputStream(), StandardCharsets.UTF_8))) {
            String اندراج_کی_سطر;
            while ((اندراج_کی_سطر = متن_پڑھنے_والا.readLine()) != null) خروج_کے_آخر_میں_لکھیں(اندراج_کی_سطر + "\n");
        }
        int اختتامی_رمز = عمل_کاری.waitFor();
        عمل_کاری = null;
        خروج_کے_آخر_میں_لکھیں(سرنامہ("result") + ": " + اختتامی_رمز + "\n");
        return اختتامی_رمز;
    }

    private void ماخذ_کوڈ_کمپائل_کریں(boolean چلائیں) {
        if (!محفوظ_کریں()) return;
        String فائل_کا_نام = راستہ.resolve(راستہ_2.getText()).toString();
        String کلاس_کا_نام = نام.getText().trim();
        String متن = دلائل.getText();
        پس_منظر_میں_کام_کرنے_والا.submit(() -> {
            try {
                Files.createDirectories(راستہ.resolve("classes"));
                int اختتامی_رمز = اطلاق(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", راستہ.resolve("classes").toString(), فائل_کا_نام));
                if (چلائیں && اختتامی_رمز == 0) {
                    List<String> حکم = new ArrayList<>(Arrays.asList("java", "-cp", راستہ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", کلاس_کا_نام));
                    StreamTokenizer دلائل_کا_تجزیہ_کار = new StreamTokenizer(new StringReader(متن));
                    دلائل_کا_تجزیہ_کار.resetSyntax(); دلائل_کا_تجزیہ_کار.wordChars(33, 65535); دلائل_کا_تجزیہ_کار.whitespaceChars(0, 32);
                    دلائل_کا_تجزیہ_کار.quoteChar('"'); دلائل_کا_تجزیہ_کار.quoteChar('\'');
                    while (دلائل_کا_تجزیہ_کار.nextToken() != StreamTokenizer.TT_EOF) حکم.add(دلائل_کا_تجزیہ_کار.sval);
                    اطلاق(حکم);
                }
            } catch (Exception استثنا) { غلطی(استثنا); }
        });
    }

    private void روکیں() {
        Process موجودہ_مقام = عمل_کاری;
        if (موجودہ_مقام != null) {
            موجودہ_مقام.descendants().forEach(ProcessHandle::destroyForcibly);
            موجودہ_مقام.destroyForcibly();
        }
    }

    private void حکم_کی_تشریح_کرنے_والا() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(راستہ.toFile()).start(); }
        catch (Exception استثنا) { غلطی(استثنا); }
    }

    private void منتخب_کریں() {
        JFileChooser فائل_چننے_کی_کھڑکی = new JFileChooser(راستہ.toFile());
        if (فائل_چننے_کی_کھڑکی.showOpenDialog(ونڈو) == JFileChooser.APPROVE_OPTION) {
            راستہ_2.setText(فائل_چننے_کی_کھڑکی.getSelectedFile().getAbsolutePath());
            بوجھ();
        }
    }

    private void ابتدا_کریں() {
        try (Reader متن_پڑھنے_والا = new InputStreamReader(پروگرام_سازی_کی_کارگاہ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            صارف_رابطے_کے_پیغامات.load(متن_پڑھنے_والا);
            Files.createDirectories(راستہ);
        } catch (Exception استثنا) { throw new IllegalStateException(استثنا); }
        ونڈو.setTitle(سرنامہ("workspace") + " · WorldOS " + سرنامہ("identity"));
        ونڈو.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ونڈو.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent واقعہ) {
                روکیں(); پس_منظر_میں_کام_کرنے_والا.shutdownNow(); System.exit(0);
            }
        });
        ماخذ_فائل.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ماخذ_فائل.setTabSize(4);
        اخراج_کا_مقام.setFont(new Font("Monospaced", Font.PLAIN, 14));
        اخراج_کا_مقام.setEditable(false);
        JPanel پینل = new JPanel(new GridLayout(0, 1));
        JPanel فائل_کا_نام = new JPanel(new FlowLayout(FlowLayout.LEADING));
        فائل_کا_نام.add(new JLabel(سرنامہ("file"))); فائل_کا_نام.add(راستہ_2);
        پینل.add(فائل_کا_نام);
        JPanel اوزار_پٹی = new JPanel(new FlowLayout(FlowLayout.LEADING));
        بٹن(اوزار_پٹی, "open", () -> منتخب_کریں());
        بٹن(اوزار_پٹی, "save", () -> محفوظ_کریں());
        بٹن(اوزار_پٹی, "compile", () -> ماخذ_کوڈ_کمپائل_کریں(false));
        بٹن(اوزار_پٹی, "run", () -> ماخذ_کوڈ_کمپائل_کریں(true));
        بٹن(اوزار_پٹی, "stop", () -> روکیں());
        بٹن(اوزار_پٹی, "terminal", () -> حکم_کی_تشریح_کرنے_والا());
        پینل.add(اوزار_پٹی);
        JPanel ترتیبات = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ترتیبات.add(new JLabel(سرنامہ("class"))); ترتیبات.add(نام);
        ترتیبات.add(new JLabel(سرنامہ("arguments"))); ترتیبات.add(دلائل);
        پینل.add(ترتیبات);
        JSplitPane منقسم_تختہ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ماخذ_فائل), new JScrollPane(اخراج_کا_مقام));
        منقسم_تختہ.setResizeWeight(0.72);
        ونڈو.add(پینل, BorderLayout.NORTH);
        ونڈو.add(منقسم_تختہ, BorderLayout.CENTER);
        پینل.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(سرنامہ("locale"))));
        منقسم_تختہ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ماخذ_فائل.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        اخراج_کا_مقام.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension حجم = Toolkit.getDefaultToolkit().getScreenSize();
        ونڈو.setSize(Math.min(1240, حجم.width - 40), Math.min(760, حجم.height - 60));
        ونڈو.setLocationRelativeTo(null);
        ونڈو.setVisible(true);
        بوجھ();
        منقسم_تختہ.setDividerLocation(0.72);
        خروج_کے_آخر_میں_لکھیں("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        خروج_کے_آخر_میں_لکھیں(سرنامہ("help") + "\n");
    }

    public static void main(String[] دلائل) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new پروگرام_سازی_کی_کارگاہ().ابتدا_کریں());
    }
}
