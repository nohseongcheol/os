// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ALB.l_mk;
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
public final class ПрограмерскаРаботилница {
    private final JFrame прозорец = new JFrame();
    private final JTextArea ИЗВОР = new JTextArea();
    private final JTextArea излезОдПрограмата = new JTextArea();
    private final JTextField ПАТЕКА = new JTextField("ИЗВОР.java", 26);
    private final JTextField Име = new JTextField("ИЗВОР", 15);
    private final JTextField Аргументи = new JTextField(25);
    private final Properties Системски_пораки = new Properties();
    private final Path Папка = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService работнаНишка = Executors.newSingleThreadExecutor();
    private volatile Process Процес;

    private String Ознака(String клучНаПорака) {
        return Системски_пораки.getProperty(клучНаПорака, клучНаПорака);
    }

    private void допишиНаИзлез(String Текст) {
        SwingUtilities.invokeLater(() -> {
            излезОдПрограмата.append(Текст);
            излезОдПрограмата.setCaretPosition(излезОдПрограмата.getDocument().getLength());
        });
    }

    private void ГРЕШКА(Exception исклучок) {
        допишиНаИзлез(Ознака("error") + ": " + исклучок.toString() + "\n");
    }

    private void командноКопче(JPanel Панел, String клучНаПорака, Runnable Дејство) {
        JButton командноКопче = new JButton(Ознака(клучНаПорака));
        командноКопче.addActionListener(настан -> Дејство.run());
        Панел.add(командноКопче);
    }

    private void Искористување() {
        try {
            ИЗВОР.setText(Files.readString(Папка.resolve(ПАТЕКА.getText()), StandardCharsets.UTF_8));
            ИЗВОР.setCaretPosition(0);
        } catch (Exception исклучок) { ГРЕШКА(исклучок); }
    }

    private boolean Зачувај() {
        try {
            Path Датотека = Папка.resolve(ПАТЕКА.getText()).normalize();
            Files.createDirectories(Датотека.getParent());
            Files.writeString(Датотека, ИЗВОР.getText(), StandardCharsets.UTF_8);
            допишиНаИзлез(Ознака("save") + ": " + Датотека + "\n");
            return true;
        } catch (Exception исклучок) { ГРЕШКА(исклучок); return false; }
    }

    private int Изврши(List<String> Команда) throws Exception {
        Процес = new ProcessBuilder(Команда).directory(Папка.toFile()).redirectErrorStream(true).start();
        try (BufferedReader читачНаЗнаци = new BufferedReader(new InputStreamReader(Процес.getInputStream(), StandardCharsets.UTF_8))) {
            String редОдИзлезот;
            while ((редОдИзлезот = читачНаЗнаци.readLine()) != null) допишиНаИзлез(редОдИзлезот + "\n");
        }
        int излезенКод = Процес.waitFor();
        Процес = null;
        допишиНаИзлез(Ознака("result") + ": " + излезенКод + "\n");
        return излезенКод;
    }

    private void компајлирајИзворенКод(boolean Изврши_2) {
        if (!Зачувај()) return;
        String Датотека = Папка.resolve(ПАТЕКА.getText()).toString();
        String Класа = Име.getText().trim();
        String Текст = Аргументи.getText();
        работнаНишка.submit(() -> {
            try {
                Files.createDirectories(Папка.resolve("classes"));
                int излезенКод = Изврши(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Папка.resolve("classes").toString(), Датотека));
                if (Изврши_2 && излезенКод == 0) {
                    List<String> Команда = new ArrayList<>(Arrays.asList("java", "-cp", Папка.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Класа));
                    StreamTokenizer анализатор = new StreamTokenizer(new StringReader(Текст));
                    анализатор.resetSyntax(); анализатор.wordChars(33, 65535); анализатор.whitespaceChars(0, 32);
                    анализатор.quoteChar('"'); анализатор.quoteChar('\'');
                    while (анализатор.nextToken() != StreamTokenizer.TT_EOF) Команда.add(анализатор.sval);
                    Изврши(Команда);
                }
            } catch (Exception исклучок) { ГРЕШКА(исклучок); }
        });
    }

    private void Стоп() {
        Process тековенПроцес = Процес;
        if (тековенПроцес != null) {
            тековенПроцес.descendants().forEach(ProcessHandle::destroyForcibly);
            тековенПроцес.destroyForcibly();
        }
    }

    private void Терминал() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Папка.toFile()).start(); }
        catch (Exception исклучок) { ГРЕШКА(исклучок); }
    }

    private void Одберете_податотека() {
        JFileChooser дијалогЗаИзборНаДатотека = new JFileChooser(Папка.toFile());
        if (дијалогЗаИзборНаДатотека.showOpenDialog(прозорец) == JFileChooser.APPROVE_OPTION) {
            ПАТЕКА.setText(дијалогЗаИзборНаДатотека.getSelectedFile().getAbsolutePath());
            Искористување();
        }
    }

    private void подготвиРаботенПростор() {
        try (Reader читачНаЗнаци = new InputStreamReader(ПрограмерскаРаботилница.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Системски_пораки.load(читачНаЗнаци);
            Files.createDirectories(Папка);
        } catch (Exception исклучок) { throw new IllegalStateException(исклучок); }
        прозорец.setTitle(Ознака("workspace") + " · WorldOS " + Ознака("identity"));
        прозорец.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        прозорец.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent настан) {
                Стоп(); работнаНишка.shutdownNow(); System.exit(0);
            }
        });
        ИЗВОР.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ИЗВОР.setTabSize(4);
        излезОдПрограмата.setFont(new Font("Monospaced", Font.PLAIN, 14));
        излезОдПрограмата.setEditable(false);
        JPanel Панел = new JPanel(new GridLayout(0, 1));
        JPanel Датотека = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Датотека.add(new JLabel(Ознака("file"))); Датотека.add(ПАТЕКА);
        Панел.add(Датотека);
        JPanel Лента_со_алатки = new JPanel(new FlowLayout(FlowLayout.LEADING));
        командноКопче(Лента_со_алатки, "open", () -> Одберете_податотека());
        командноКопче(Лента_со_алатки, "save", () -> Зачувај());
        командноКопче(Лента_со_алатки, "compile", () -> компајлирајИзворенКод(false));
        командноКопче(Лента_со_алатки, "run", () -> компајлирајИзворенКод(true));
        командноКопче(Лента_со_алатки, "stop", () -> Стоп());
        командноКопче(Лента_со_алатки, "terminal", () -> Терминал());
        Панел.add(Лента_со_алатки);
        JPanel Подесувања = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Подесувања.add(new JLabel(Ознака("class"))); Подесувања.add(Име);
        Подесувања.add(new JLabel(Ознака("arguments"))); Подесувања.add(Аргументи);
        Панел.add(Подесувања);
        JSplitPane поделенПриказ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ИЗВОР), new JScrollPane(излезОдПрограмата));
        поделенПриказ.setResizeWeight(0.72);
        прозорец.add(Панел, BorderLayout.NORTH);
        прозорец.add(поделенПриказ, BorderLayout.CENTER);
        Панел.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Ознака("locale"))));
        поделенПриказ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ИЗВОР.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        излезОдПрограмата.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Големина = Toolkit.getDefaultToolkit().getScreenSize();
        прозорец.setSize(Math.min(1240, Големина.width - 40), Math.min(760, Големина.height - 60));
        прозорец.setLocationRelativeTo(null);
        прозорец.setVisible(true);
        Искористување();
        поделенПриказ.setDividerLocation(0.72);
        допишиНаИзлез("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        допишиНаИзлез(Ознака("help") + "\n");
    }

    public static void main(String[] Аргументи) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ПрограмерскаРаботилница().подготвиРаботенПростор());
    }
}
