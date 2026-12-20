// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.TUR.l_ka;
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
public final class პროგრამირების_სახელოსნო {
    private final JFrame ფანჯარა = new JFrame();
    private final JTextArea წყარო = new JTextArea();
    private final JTextArea გამოტანილიტექსტი = new JTextArea();
    private final JTextField გეზი = new JTextField("წყარო.java", 26);
    private final JTextField სახელი = new JTextField("წყარო", 15);
    private final JTextField ბრძანებისარგუმენტები = new JTextField(25);
    private final Properties ინტერფეისისშეტყობინებები = new Properties();
    private final Path დასტა = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ფონურიდავალებებისშემსრულებელი = Executors.newSingleThreadExecutor();
    private volatile Process პროცესი;

    private String სათაური(String შეტყობინებისგასაღები) {
        return ინტერფეისისშეტყობინებები.getProperty(შეტყობინებისგასაღები, შეტყობინებისგასაღები);
    }

    private void გამოტანისბოლოშიდამატება(String ტექსტი) {
        SwingUtilities.invokeLater(() -> {
            გამოტანილიტექსტი.append(ტექსტი);
            გამოტანილიტექსტი.setCaretPosition(გამოტანილიტექსტი.getDocument().getLength());
        });
    }

    private void შეცდომა(Exception გამონაკლისი) {
        გამოტანისბოლოშიდამატება(სათაური("error") + ": " + გამონაკლისი.toString() + "\n");
    }

    private void ღილაკი(JPanel პანელი, String შეტყობინებისგასაღები, Runnable ქმედება) {
        JButton ღილაკი = new JButton(სათაური(შეტყობინებისგასაღები));
        ღილაკი.addActionListener(მოვლენა -> ქმედება.run());
        პანელი.add(ღილაკი);
    }

    private void ჩატვირთვა() {
        try {
            წყარო.setText(Files.readString(დასტა.resolve(გეზი.getText()), StandardCharsets.UTF_8));
            წყარო.setCaretPosition(0);
        } catch (Exception გამონაკლისი) { შეცდომა(გამონაკლისი); }
    }

    private boolean შეინახე() {
        try {
            Path ფაილი = დასტა.resolve(გეზი.getText()).normalize();
            Files.createDirectories(ფაილი.getParent());
            Files.writeString(ფაილი, წყარო.getText(), StandardCharsets.UTF_8);
            გამოტანისბოლოშიდამატება(სათაური("save") + ": " + ფაილი + "\n");
            return true;
        } catch (Exception გამონაკლისი) { შეცდომა(გამონაკლისი); return false; }
    }

    private int შესრულება(List<String> ბრძანება) throws Exception {
        პროცესი = new ProcessBuilder(ბრძანება).directory(დასტა.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ტექსტისწამკითხველი = new BufferedReader(new InputStreamReader(პროცესი.getInputStream(), StandardCharsets.UTF_8))) {
            String ხაზი;
            while ((ხაზი = ტექსტისწამკითხველი.readLine()) != null) გამოტანისბოლოშიდამატება(ხაზი + "\n");
        }
        int დასრულებისკოდი = პროცესი.waitFor();
        პროცესი = null;
        გამოტანისბოლოშიდამატება(სათაური("result") + ": " + დასრულებისკოდი + "\n");
        return დასრულებისკოდი;
    }

    private void საწყისიკოდისკომპილაცია(boolean გაშვება) {
        if (!შეინახე()) return;
        String ფაილი = დასტა.resolve(გეზი.getText()).toString();
        String კლასი = სახელი.getText().trim();
        String ტექსტი = ბრძანებისარგუმენტები.getText();
        ფონურიდავალებებისშემსრულებელი.submit(() -> {
            try {
                Files.createDirectories(დასტა.resolve("classes"));
                int დასრულებისკოდი = შესრულება(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", დასტა.resolve("classes").toString(), ფაილი));
                if (გაშვება && დასრულებისკოდი == 0) {
                    List<String> ბრძანება = new ArrayList<>(Arrays.asList("java", "-cp", დასტა.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", კლასი));
                    StreamTokenizer არგუმენტებისგამრჩევი = new StreamTokenizer(new StringReader(ტექსტი));
                    არგუმენტებისგამრჩევი.resetSyntax(); არგუმენტებისგამრჩევი.wordChars(33, 65535); არგუმენტებისგამრჩევი.whitespaceChars(0, 32);
                    არგუმენტებისგამრჩევი.quoteChar('"'); არგუმენტებისგამრჩევი.quoteChar('\'');
                    while (არგუმენტებისგამრჩევი.nextToken() != StreamTokenizer.TT_EOF) ბრძანება.add(არგუმენტებისგამრჩევი.sval);
                    შესრულება(ბრძანება);
                }
            } catch (Exception გამონაკლისი) { შეცდომა(გამონაკლისი); }
        });
    }

    private void შეჩერება() {
        Process მიმდინარეპროცესი = პროცესი;
        if (მიმდინარეპროცესი != null) {
            მიმდინარეპროცესი.descendants().forEach(ProcessHandle::destroyForcibly);
            მიმდინარეპროცესი.destroyForcibly();
        }
    }

    private void ტერმინალი() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(დასტა.toFile()).start(); }
        catch (Exception გამონაკლისი) { შეცდომა(გამონაკლისი); }
    }

    private void აირჩიეთ_ფაილი() {
        JFileChooser ფაილისარჩევისფანჯარა = new JFileChooser(დასტა.toFile());
        if (ფაილისარჩევისფანჯარა.showOpenDialog(ფანჯარა) == JFileChooser.APPROVE_OPTION) {
            გეზი.setText(ფაილისარჩევისფანჯარა.getSelectedFile().getAbsolutePath());
            ჩატვირთვა();
        }
    }

    private void ინიციალიზება() {
        try (Reader ტექსტისწამკითხველი = new InputStreamReader(პროგრამირების_სახელოსნო.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ინტერფეისისშეტყობინებები.load(ტექსტისწამკითხველი);
            Files.createDirectories(დასტა);
        } catch (Exception გამონაკლისი) { throw new IllegalStateException(გამონაკლისი); }
        ფანჯარა.setTitle(სათაური("workspace") + " · WorldOS " + სათაური("identity"));
        ფანჯარა.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ფანჯარა.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent მოვლენა) {
                შეჩერება(); ფონურიდავალებებისშემსრულებელი.shutdownNow(); System.exit(0);
            }
        });
        წყარო.setFont(new Font("Monospaced", Font.PLAIN, 17));
        წყარო.setTabSize(4);
        გამოტანილიტექსტი.setFont(new Font("Monospaced", Font.PLAIN, 14));
        გამოტანილიტექსტი.setEditable(false);
        JPanel პანელი = new JPanel(new GridLayout(0, 1));
        JPanel ფაილი = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ფაილი.add(new JLabel(სათაური("file"))); ფაილი.add(გეზი);
        პანელი.add(ფაილი);
        JPanel ხელსაწყოთა_ველი = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ღილაკი(ხელსაწყოთა_ველი, "open", () -> აირჩიეთ_ფაილი());
        ღილაკი(ხელსაწყოთა_ველი, "save", () -> შეინახე());
        ღილაკი(ხელსაწყოთა_ველი, "compile", () -> საწყისიკოდისკომპილაცია(false));
        ღილაკი(ხელსაწყოთა_ველი, "run", () -> საწყისიკოდისკომპილაცია(true));
        ღილაკი(ხელსაწყოთა_ველი, "stop", () -> შეჩერება());
        ღილაკი(ხელსაწყოთა_ველი, "terminal", () -> ტერმინალი());
        პანელი.add(ხელსაწყოთა_ველი);
        JPanel პარამეტრები = new JPanel(new FlowLayout(FlowLayout.LEADING));
        პარამეტრები.add(new JLabel(სათაური("class"))); პარამეტრები.add(სახელი);
        პარამეტრები.add(new JLabel(სათაური("arguments"))); პარამეტრები.add(ბრძანებისარგუმენტები);
        პანელი.add(პარამეტრები);
        JSplitPane გაყოფილიპანელი = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(წყარო), new JScrollPane(გამოტანილიტექსტი));
        გაყოფილიპანელი.setResizeWeight(0.72);
        ფანჯარა.add(პანელი, BorderLayout.NORTH);
        ფანჯარა.add(გაყოფილიპანელი, BorderLayout.CENTER);
        პანელი.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(სათაური("locale"))));
        გაყოფილიპანელი.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        წყარო.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        გამოტანილიტექსტი.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ზომა = Toolkit.getDefaultToolkit().getScreenSize();
        ფანჯარა.setSize(Math.min(1240, ზომა.width - 40), Math.min(760, ზომა.height - 60));
        ფანჯარა.setLocationRelativeTo(null);
        ფანჯარა.setVisible(true);
        ჩატვირთვა();
        გაყოფილიპანელი.setDividerLocation(0.72);
        გამოტანისბოლოშიდამატება("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        გამოტანისბოლოშიდამატება(სათაური("help") + "\n");
    }

    public static void main(String[] ბრძანებისარგუმენტები) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new პროგრამირების_სახელოსნო().ინიციალიზება());
    }
}
