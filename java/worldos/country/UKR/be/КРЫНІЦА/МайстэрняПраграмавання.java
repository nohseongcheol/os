// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.UKR.l_be;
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
public final class МайстэрняПраграмавання {
    private final JFrame акно = new JFrame();
    private final JTextArea КРЫНІЦА = new JTextArea();
    private final JTextArea Выхад = new JTextArea();
    private final JTextField ШЛЯХ = new JTextField("КРЫНІЦА.java", 26);
    private final JTextField Назва = new JTextField("КРЫНІЦА", 15);
    private final JTextField аргументыКаманды = new JTextField(25);
    private final Properties паведамленніІнтэрфейсу = new Properties();
    private final Path Тэчка = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService выканаўцаФонавыхЗадач = Executors.newSingleThreadExecutor();
    private volatile Process Працэс;

    private String Адмеціна(String Ключ) {
        return паведамленніІнтэрфейсу.getProperty(Ключ, Ключ);
    }

    private void дадацьДаВываду(String Тэкст) {
        SwingUtilities.invokeLater(() -> {
            Выхад.append(Тэкст);
            Выхад.setCaretPosition(Выхад.getDocument().getLength());
        });
    }

    private void ПАМЫЛКА(Exception выключэнне) {
        дадацьДаВываду(Адмеціна("error") + ": " + выключэнне.toString() + "\n");
    }

    private void кнопка(JPanel Панэль, String Ключ, Runnable Дзеянне) {
        JButton кнопка = new JButton(Адмеціна(Ключ));
        кнопка.addActionListener(Падзея -> Дзеянне.run());
        Панэль.add(кнопка);
    }

    private void Загрузка() {
        try {
            КРЫНІЦА.setText(Files.readString(Тэчка.resolve(ШЛЯХ.getText()), StandardCharsets.UTF_8));
            КРЫНІЦА.setCaretPosition(0);
        } catch (Exception выключэнне) { ПАМЫЛКА(выключэнне); }
    }

    private boolean Захаваць() {
        try {
            Path Файл = Тэчка.resolve(ШЛЯХ.getText()).normalize();
            Files.createDirectories(Файл.getParent());
            Files.writeString(Файл, КРЫНІЦА.getText(), StandardCharsets.UTF_8);
            дадацьДаВываду(Адмеціна("save") + ": " + Файл + "\n");
            return true;
        } catch (Exception выключэнне) { ПАМЫЛКА(выключэнне); return false; }
    }

    private int Выкананне(List<String> Загад) throws Exception {
        Працэс = new ProcessBuilder(Загад).directory(Тэчка.toFile()).redirectErrorStream(true).start();
        try (BufferedReader чытальнікТэксту = new BufferedReader(new InputStreamReader(Працэс.getInputStream(), StandardCharsets.UTF_8))) {
            String радокТэксту;
            while ((радокТэксту = чытальнікТэксту.readLine()) != null) дадацьДаВываду(радокТэксту + "\n");
        }
        int кодВыхаду = Працэс.waitFor();
        Працэс = null;
        дадацьДаВываду(Адмеціна("result") + ": " + кодВыхаду + "\n");
        return кодВыхаду;
    }

    private void скампілявацьЗыходныКод(boolean Выканаць) {
        if (!Захаваць()) return;
        String Файл = Тэчка.resolve(ШЛЯХ.getText()).toString();
        String Клас = Назва.getText().trim();
        String Тэкст = аргументыКаманды.getText();
        выканаўцаФонавыхЗадач.submit(() -> {
            try {
                Files.createDirectories(Тэчка.resolve("classes"));
                int кодВыхаду = Выкананне(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Тэчка.resolve("classes").toString(), Файл));
                if (Выканаць && кодВыхаду == 0) {
                    List<String> Загад = new ArrayList<>(Arrays.asList("java", "-cp", Тэчка.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Клас));
                    StreamTokenizer аналізатар = new StreamTokenizer(new StringReader(Тэкст));
                    аналізатар.resetSyntax(); аналізатар.wordChars(33, 65535); аналізатар.whitespaceChars(0, 32);
                    аналізатар.quoteChar('"'); аналізатар.quoteChar('\'');
                    while (аналізатар.nextToken() != StreamTokenizer.TT_EOF) Загад.add(аналізатар.sval);
                    Выкананне(Загад);
                }
            } catch (Exception выключэнне) { ПАМЫЛКА(выключэнне); }
        });
    }

    private void Спыніць() {
        Process Дзейны = Працэс;
        if (Дзейны != null) {
            Дзейны.descendants().forEach(ProcessHandle::destroyForcibly);
            Дзейны.destroyForcibly();
        }
    }

    private void Тэрмінал() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Тэчка.toFile()).start(); }
        catch (Exception выключэнне) { ПАМЫЛКА(выключэнне); }
    }

    private void Выбраць_файл() {
        JFileChooser акноВыбаруФайла = new JFileChooser(Тэчка.toFile());
        if (акноВыбаруФайла.showOpenDialog(акно) == JFileChooser.APPROVE_OPTION) {
            ШЛЯХ.setText(акноВыбаруФайла.getSelectedFile().getAbsolutePath());
            Загрузка();
        }
    }

    private void ініцыялізаваць() {
        try (Reader чытальнікТэксту = new InputStreamReader(МайстэрняПраграмавання.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            паведамленніІнтэрфейсу.load(чытальнікТэксту);
            Files.createDirectories(Тэчка);
        } catch (Exception выключэнне) { throw new IllegalStateException(выключэнне); }
        акно.setTitle(Адмеціна("workspace") + " · WorldOS " + Адмеціна("identity"));
        акно.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        акно.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Падзея) {
                Спыніць(); выканаўцаФонавыхЗадач.shutdownNow(); System.exit(0);
            }
        });
        КРЫНІЦА.setFont(new Font("Monospaced", Font.PLAIN, 17));
        КРЫНІЦА.setTabSize(4);
        Выхад.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Выхад.setEditable(false);
        JPanel Панэль = new JPanel(new GridLayout(0, 1));
        JPanel Файл = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Файл.add(new JLabel(Адмеціна("file"))); Файл.add(ШЛЯХ);
        Панэль.add(Файл);
        JPanel Панэль_начыння = new JPanel(new FlowLayout(FlowLayout.LEADING));
        кнопка(Панэль_начыння, "open", () -> Выбраць_файл());
        кнопка(Панэль_начыння, "save", () -> Захаваць());
        кнопка(Панэль_начыння, "compile", () -> скампілявацьЗыходныКод(false));
        кнопка(Панэль_начыння, "run", () -> скампілявацьЗыходныКод(true));
        кнопка(Панэль_начыння, "stop", () -> Спыніць());
        кнопка(Панэль_начыння, "terminal", () -> Тэрмінал());
        Панэль.add(Панэль_начыння);
        JPanel Усталёўкі = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Усталёўкі.add(new JLabel(Адмеціна("class"))); Усталёўкі.add(Назва);
        Усталёўкі.add(new JLabel(Адмеціна("arguments"))); Усталёўкі.add(аргументыКаманды);
        Панэль.add(Усталёўкі);
        JSplitPane падзеленаяПанэль = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(КРЫНІЦА), new JScrollPane(Выхад));
        падзеленаяПанэль.setResizeWeight(0.72);
        акно.add(Панэль, BorderLayout.NORTH);
        акно.add(падзеленаяПанэль, BorderLayout.CENTER);
        Панэль.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Адмеціна("locale"))));
        падзеленаяПанэль.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        КРЫНІЦА.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Выхад.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Памер = Toolkit.getDefaultToolkit().getScreenSize();
        акно.setSize(Math.min(1240, Памер.width - 40), Math.min(760, Памер.height - 60));
        акно.setLocationRelativeTo(null);
        акно.setVisible(true);
        Загрузка();
        падзеленаяПанэль.setDividerLocation(0.72);
        дадацьДаВываду("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        дадацьДаВываду(Адмеціна("help") + "\n");
    }

    public static void main(String[] аргументыКаманды) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new МайстэрняПраграмавання().ініцыялізаваць());
    }
}
