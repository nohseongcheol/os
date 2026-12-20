// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BIH.l_sr;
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
public final class интегрисано_развојно_окружење {
    private final JFrame Прозор = new JFrame();
    private final JTextArea ИЗВОР = new JTextArea();
    private final JTextArea Излаз = new JTextArea();
    private final JTextField ПУТАЊА = new JTextField("ИЗВОР.java", 26);
    private final JTextField Назив = new JTextField("ИЗВОР", 15);
    private final JTextField Аргументи = new JTextField(25);
    private final Properties порукеСучеља = new Properties();
    private final Path Фасцикла = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService раднаНит = Executors.newSingleThreadExecutor();
    private volatile Process Процес;

    private String Натпис(String Кључ) {
        return порукеСучеља.getProperty(Кључ, Кључ);
    }

    private void допишиНаИзлаз(String Текст) {
        SwingUtilities.invokeLater(() -> {
            Излаз.append(Текст);
            Излаз.setCaretPosition(Излаз.getDocument().getLength());
        });
    }

    private void ГРЕШКА(Exception изузетакПриИзвршавању) {
        допишиНаИзлаз(Натпис("error") + ": " + изузетакПриИзвршавању.toString() + "\n");
    }

    private void дугме(JPanel Панел, String Кључ, Runnable радња) {
        JButton дугме = new JButton(Натпис(Кључ));
        дугме.addActionListener(Догађај -> радња.run());
        Панел.add(дугме);
    }

    private void Оптерећење() {
        try {
            ИЗВОР.setText(Files.readString(Фасцикла.resolve(ПУТАЊА.getText()), StandardCharsets.UTF_8));
            ИЗВОР.setCaretPosition(0);
        } catch (Exception изузетакПриИзвршавању) { ГРЕШКА(изузетакПриИзвршавању); }
    }

    private boolean Сачувај() {
        try {
            Path Датотека = Фасцикла.resolve(ПУТАЊА.getText()).normalize();
            Files.createDirectories(Датотека.getParent());
            Files.writeString(Датотека, ИЗВОР.getText(), StandardCharsets.UTF_8);
            допишиНаИзлаз(Натпис("save") + ": " + Датотека + "\n");
            return true;
        } catch (Exception изузетакПриИзвршавању) { ГРЕШКА(изузетакПриИзвршавању); return false; }
    }

    private int Изврши(List<String> Наредба) throws Exception {
        Процес = new ProcessBuilder(Наредба).directory(Фасцикла.toFile()).redirectErrorStream(true).start();
        try (BufferedReader читачЗнакова = new BufferedReader(new InputStreamReader(Процес.getInputStream(), StandardCharsets.UTF_8))) {
            String Ред;
            while ((Ред = читачЗнакова.readLine()) != null) допишиНаИзлаз(Ред + "\n");
        }
        int ИСХОД = Процес.waitFor();
        Процес = null;
        допишиНаИзлаз(Натпис("result") + ": " + ИСХОД + "\n");
        return ИСХОД;
    }

    private void преведиИзворниКод(boolean Покрени) {
        if (!Сачувај()) return;
        String Датотека = Фасцикла.resolve(ПУТАЊА.getText()).toString();
        String класа = Назив.getText().trim();
        String Текст = Аргументи.getText();
        раднаНит.submit(() -> {
            try {
                Files.createDirectories(Фасцикла.resolve("classes"));
                int ИСХОД = Изврши(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Фасцикла.resolve("classes").toString(), Датотека));
                if (Покрени && ИСХОД == 0) {
                    List<String> Наредба = new ArrayList<>(Arrays.asList("java", "-cp", Фасцикла.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", класа));
                    StreamTokenizer рашчлањивачАргумената = new StreamTokenizer(new StringReader(Текст));
                    рашчлањивачАргумената.resetSyntax(); рашчлањивачАргумената.wordChars(33, 65535); рашчлањивачАргумената.whitespaceChars(0, 32);
                    рашчлањивачАргумената.quoteChar('"'); рашчлањивачАргумената.quoteChar('\'');
                    while (рашчлањивачАргумената.nextToken() != StreamTokenizer.TT_EOF) Наредба.add(рашчлањивачАргумената.sval);
                    Изврши(Наредба);
                }
            } catch (Exception изузетакПриИзвршавању) { ГРЕШКА(изузетакПриИзвршавању); }
        });
    }

    private void Заустави() {
        Process Тренутно = Процес;
        if (Тренутно != null) {
            Тренутно.descendants().forEach(ProcessHandle::destroyForcibly);
            Тренутно.destroyForcibly();
        }
    }

    private void Терминал() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Фасцикла.toFile()).start(); }
        catch (Exception изузетакПриИзвршавању) { ГРЕШКА(изузетакПриИзвршавању); }
    }

    private void Изаберите_датотеку() {
        JFileChooser Елемент_бирача_датотека = new JFileChooser(Фасцикла.toFile());
        if (Елемент_бирача_датотека.showOpenDialog(Прозор) == JFileChooser.APPROVE_OPTION) {
            ПУТАЊА.setText(Елемент_бирача_датотека.getSelectedFile().getAbsolutePath());
            Оптерећење();
        }
    }

    private void припремиРадниПростор() {
        try (Reader читачЗнакова = new InputStreamReader(интегрисано_развојно_окружење.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            порукеСучеља.load(читачЗнакова);
            Files.createDirectories(Фасцикла);
        } catch (Exception изузетакПриИзвршавању) { throw new IllegalStateException(изузетакПриИзвршавању); }
        Прозор.setTitle(Натпис("workspace") + " · WorldOS " + Натпис("identity"));
        Прозор.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Прозор.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Догађај) {
                Заустави(); раднаНит.shutdownNow(); System.exit(0);
            }
        });
        ИЗВОР.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ИЗВОР.setTabSize(4);
        Излаз.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Излаз.setEditable(false);
        JPanel Панел = new JPanel(new GridLayout(0, 1));
        JPanel Датотека = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Датотека.add(new JLabel(Натпис("file"))); Датотека.add(ПУТАЊА);
        Панел.add(Датотека);
        JPanel Трака_алата = new JPanel(new FlowLayout(FlowLayout.LEADING));
        дугме(Трака_алата, "open", () -> Изаберите_датотеку());
        дугме(Трака_алата, "save", () -> Сачувај());
        дугме(Трака_алата, "compile", () -> преведиИзворниКод(false));
        дугме(Трака_алата, "run", () -> преведиИзворниКод(true));
        дугме(Трака_алата, "stop", () -> Заустави());
        дугме(Трака_алата, "terminal", () -> Терминал());
        Панел.add(Трака_алата);
        JPanel Поставке = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Поставке.add(new JLabel(Натпис("class"))); Поставке.add(Назив);
        Поставке.add(new JLabel(Натпис("arguments"))); Поставке.add(Аргументи);
        Панел.add(Поставке);
        JSplitPane подељениПриказ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ИЗВОР), new JScrollPane(Излаз));
        подељениПриказ.setResizeWeight(0.72);
        Прозор.add(Панел, BorderLayout.NORTH);
        Прозор.add(подељениПриказ, BorderLayout.CENTER);
        Панел.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Натпис("locale"))));
        подељениПриказ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ИЗВОР.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Излаз.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Величина = Toolkit.getDefaultToolkit().getScreenSize();
        Прозор.setSize(Math.min(1240, Величина.width - 40), Math.min(760, Величина.height - 60));
        Прозор.setLocationRelativeTo(null);
        Прозор.setVisible(true);
        Оптерећење();
        подељениПриказ.setDividerLocation(0.72);
        допишиНаИзлаз("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        допишиНаИзлаз(Натпис("help") + "\n");
    }

    public static void main(String[] Аргументи) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new интегрисано_развојно_окружење().припремиРадниПростор());
    }
}
