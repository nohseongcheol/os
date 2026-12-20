// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ARE.l_fa;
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
public final class کارگاه_برنامه_نویسی {
    private final JFrame پنجره = new JFrame();
    private final JTextArea مبداء = new JTextArea();
    private final JTextArea خروجی = new JTextArea();
    private final JTextField مسیر = new JTextField("مبداء.java", 26);
    private final JTextField نام = new JTextField("مبداء", 15);
    private final JTextField نشانوندها = new JTextField(25);
    private final Properties پیام_های_رابط = new Properties();
    private final Path فهرست_راهنما = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService اجراگر_پس_زمینه = Executors.newSingleThreadExecutor();
    private volatile Process فرآیند;

    private String برچسب(String کلید_پیام) {
        return پیام_های_رابط.getProperty(کلید_پیام, کلید_پیام);
    }

    private void افزودن_به_خروجی(String متن) {
        SwingUtilities.invokeLater(() -> {
            خروجی.append(متن);
            خروجی.setCaretPosition(خروجی.getDocument().getLength());
        });
    }

    private void خطا(Exception استثنا) {
        افزودن_به_خروجی(برچسب("error") + ": " + استثنا.toString() + "\n");
    }

    private void دکمه(JPanel تابلو, String کلید_پیام, Runnable کنش) {
        JButton دکمه = new JButton(برچسب(کلید_پیام));
        دکمه.addActionListener(رویداد_رابط -> کنش.run());
        تابلو.add(دکمه);
    }

    private void بار() {
        try {
            مبداء.setText(Files.readString(فهرست_راهنما.resolve(مسیر.getText()), StandardCharsets.UTF_8));
            مبداء.setCaretPosition(0);
        } catch (Exception استثنا) { خطا(استثنا); }
    }

    private boolean ذخیره() {
        try {
            Path پرونده = فهرست_راهنما.resolve(مسیر.getText()).normalize();
            Files.createDirectories(پرونده.getParent());
            Files.writeString(پرونده, مبداء.getText(), StandardCharsets.UTF_8);
            افزودن_به_خروجی(برچسب("save") + ": " + پرونده + "\n");
            return true;
        } catch (Exception استثنا) { خطا(استثنا); return false; }
    }

    private int اجرا(List<String> فرمان) throws Exception {
        فرآیند = new ProcessBuilder(فرمان).directory(فهرست_راهنما.toFile()).redirectErrorStream(true).start();
        try (BufferedReader خواننده_متن = new BufferedReader(new InputStreamReader(فرآیند.getInputStream(), StandardCharsets.UTF_8))) {
            String خط;
            while ((خط = خواننده_متن.readLine()) != null) افزودن_به_خروجی(خط + "\n");
        }
        int کد_خروج = فرآیند.waitFor();
        فرآیند = null;
        افزودن_به_خروجی(برچسب("result") + ": " + کد_خروج + "\n");
        return کد_خروج;
    }

    private void همگردانی_کد_مبدأ(boolean اجرا_2) {
        if (!ذخیره()) return;
        String پرونده = فهرست_راهنما.resolve(مسیر.getText()).toString();
        String رده = نام.getText().trim();
        String متن = نشانوندها.getText();
        اجراگر_پس_زمینه.submit(() -> {
            try {
                Files.createDirectories(فهرست_راهنما.resolve("classes"));
                int کد_خروج = اجرا(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", فهرست_راهنما.resolve("classes").toString(), پرونده));
                if (اجرا_2 && کد_خروج == 0) {
                    List<String> فرمان = new ArrayList<>(Arrays.asList("java", "-cp", فهرست_راهنما.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", رده));
                    StreamTokenizer مفسر = new StreamTokenizer(new StringReader(متن));
                    مفسر.resetSyntax(); مفسر.wordChars(33, 65535); مفسر.whitespaceChars(0, 32);
                    مفسر.quoteChar('"'); مفسر.quoteChar('\'');
                    while (مفسر.nextToken() != StreamTokenizer.TT_EOF) فرمان.add(مفسر.sval);
                    اجرا(فرمان);
                }
            } catch (Exception استثنا) { خطا(استثنا); }
        });
    }

    private void توقف() {
        Process گشودن_سوکت_داده_نگار = فرآیند;
        if (گشودن_سوکت_داده_نگار != null) {
            گشودن_سوکت_داده_نگار.descendants().forEach(ProcessHandle::destroyForcibly);
            گشودن_سوکت_داده_نگار.destroyForcibly();
        }
    }

    private void پایانه() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(فهرست_راهنما.toFile()).start(); }
        catch (Exception استثنا) { خطا(استثنا); }
    }

    private void انتخاب_یک_پرونده() {
        JFileChooser گزینشگر_پرونده = new JFileChooser(فهرست_راهنما.toFile());
        if (گزینشگر_پرونده.showOpenDialog(پنجره) == JFileChooser.APPROVE_OPTION) {
            مسیر.setText(گزینشگر_پرونده.getSelectedFile().getAbsolutePath());
            بار();
        }
    }

    private void آماده_سازی_پنجره() {
        try (Reader خواننده_متن = new InputStreamReader(کارگاه_برنامه_نویسی.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            پیام_های_رابط.load(خواننده_متن);
            Files.createDirectories(فهرست_راهنما);
        } catch (Exception استثنا) { throw new IllegalStateException(استثنا); }
        پنجره.setTitle(برچسب("workspace") + " · WorldOS " + برچسب("identity"));
        پنجره.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        پنجره.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent رویداد_رابط) {
                توقف(); اجراگر_پس_زمینه.shutdownNow(); System.exit(0);
            }
        });
        مبداء.setFont(new Font("Monospaced", Font.PLAIN, 17));
        مبداء.setTabSize(4);
        خروجی.setFont(new Font("Monospaced", Font.PLAIN, 14));
        خروجی.setEditable(false);
        JPanel تابلو = new JPanel(new GridLayout(0, 1));
        JPanel پرونده = new JPanel(new FlowLayout(FlowLayout.LEADING));
        پرونده.add(new JLabel(برچسب("file"))); پرونده.add(مسیر);
        تابلو.add(پرونده);
        JPanel نوار_ابزار = new JPanel(new FlowLayout(FlowLayout.LEADING));
        دکمه(نوار_ابزار, "open", () -> انتخاب_یک_پرونده());
        دکمه(نوار_ابزار, "save", () -> ذخیره());
        دکمه(نوار_ابزار, "compile", () -> همگردانی_کد_مبدأ(false));
        دکمه(نوار_ابزار, "run", () -> همگردانی_کد_مبدأ(true));
        دکمه(نوار_ابزار, "stop", () -> توقف());
        دکمه(نوار_ابزار, "terminal", () -> پایانه());
        تابلو.add(نوار_ابزار);
        JPanel تنظیمات = new JPanel(new FlowLayout(FlowLayout.LEADING));
        تنظیمات.add(new JLabel(برچسب("class"))); تنظیمات.add(نام);
        تنظیمات.add(new JLabel(برچسب("arguments"))); تنظیمات.add(نشانوندها);
        تابلو.add(تنظیمات);
        JSplitPane قاب_دوبخشی = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(مبداء), new JScrollPane(خروجی));
        قاب_دوبخشی.setResizeWeight(0.72);
        پنجره.add(تابلو, BorderLayout.NORTH);
        پنجره.add(قاب_دوبخشی, BorderLayout.CENTER);
        تابلو.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(برچسب("locale"))));
        قاب_دوبخشی.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        مبداء.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        خروجی.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension اندازه = Toolkit.getDefaultToolkit().getScreenSize();
        پنجره.setSize(Math.min(1240, اندازه.width - 40), Math.min(760, اندازه.height - 60));
        پنجره.setLocationRelativeTo(null);
        پنجره.setVisible(true);
        بار();
        قاب_دوبخشی.setDividerLocation(0.72);
        افزودن_به_خروجی("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        افزودن_به_خروجی(برچسب("help") + "\n");
    }

    public static void main(String[] نشانوندها) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new کارگاه_برنامه_نویسی().آماده_سازی_پنجره());
    }
}
