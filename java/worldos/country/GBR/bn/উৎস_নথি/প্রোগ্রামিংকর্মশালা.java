// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_bn;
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
public final class প্রোগ্রামিংকর্মশালা {
    private final JFrame উইন্ডো = new JFrame();
    private final JTextArea উৎস_নথি = new JTextArea();
    private final JTextArea নির্গমের_অবস্থান = new JTextArea();
    private final JTextField পথ_2 = new JTextField("উৎস_নথি.java", 26);
    private final JTextField নাম = new JTextField("উৎস_নথি", 15);
    private final JTextField আর্গুমেন্ট_তালিকা = new JTextField(25);
    private final Properties বার্তাসমূহ = new Properties();
    private final Path পথ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService পটভূমিরকর্মী = Executors.newSingleThreadExecutor();
    private volatile Process প্রসেস;

    private String লেবেল(String বার্তারচাবি) {
        return বার্তাসমূহ.getProperty(বার্তারচাবি, বার্তারচাবি);
    }

    private void শেষেযোগকরুন(String পাঠ) {
        SwingUtilities.invokeLater(() -> {
            নির্গমের_অবস্থান.append(পাঠ);
            নির্গমের_অবস্থান.setCaretPosition(নির্গমের_অবস্থান.getDocument().getLength());
        });
    }

    private void ত্রুটি(Exception ব্যতিক্রম) {
        শেষেযোগকরুন(লেবেল("error") + ": " + ব্যতিক্রম.toString() + "\n");
    }

    private void বোতাম(JPanel প্যানেল, String বার্তারচাবি, Runnable কাজ) {
        JButton বোতাম = new JButton(লেবেল(বার্তারচাবি));
        বোতাম.addActionListener(ঘটনা -> কাজ.run());
        প্যানেল.add(বোতাম);
    }

    private void লোড() {
        try {
            উৎস_নথি.setText(Files.readString(পথ.resolve(পথ_2.getText()), StandardCharsets.UTF_8));
            উৎস_নথি.setCaretPosition(0);
        } catch (Exception ব্যতিক্রম) { ত্রুটি(ব্যতিক্রম); }
    }

    private boolean সংরক্ষণ() {
        try {
            Path নথির_নাম = পথ.resolve(পথ_2.getText()).normalize();
            Files.createDirectories(নথির_নাম.getParent());
            Files.writeString(নথির_নাম, উৎস_নথি.getText(), StandardCharsets.UTF_8);
            শেষেযোগকরুন(লেবেল("save") + ": " + নথির_নাম + "\n");
            return true;
        } catch (Exception ব্যতিক্রম) { ত্রুটি(ব্যতিক্রম); return false; }
    }

    private int চালানো(List<String> আদেশ) throws Exception {
        প্রসেস = new ProcessBuilder(আদেশ).directory(পথ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader লাইনপাঠক = new BufferedReader(new InputStreamReader(প্রসেস.getInputStream(), StandardCharsets.UTF_8))) {
            String নিবেশের_পঙ্_ক্তি;
            while ((নিবেশের_পঙ্_ক্তি = লাইনপাঠক.readLine()) != null) শেষেযোগকরুন(নিবেশের_পঙ্_ক্তি + "\n");
        }
        int প্রস্থানসংকেত = প্রসেস.waitFor();
        প্রসেস = null;
        শেষেযোগকরুন(লেবেল("result") + ": " + প্রস্থানসংকেত + "\n");
        return প্রস্থানসংকেত;
    }

    private void উৎসকোডসংকলনকরুন(boolean চালনা) {
        if (!সংরক্ষণ()) return;
        String নথির_নাম = পথ.resolve(পথ_2.getText()).toString();
        String শ্রেণিরনাম = নাম.getText().trim();
        String পাঠ = আর্গুমেন্ট_তালিকা.getText();
        পটভূমিরকর্মী.submit(() -> {
            try {
                Files.createDirectories(পথ.resolve("classes"));
                int প্রস্থানসংকেত = চালানো(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", পথ.resolve("classes").toString(), নথির_নাম));
                if (চালনা && প্রস্থানসংকেত == 0) {
                    List<String> আদেশ = new ArrayList<>(Arrays.asList("java", "-cp", পথ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", শ্রেণিরনাম));
                    StreamTokenizer পার্সার = new StreamTokenizer(new StringReader(পাঠ));
                    পার্সার.resetSyntax(); পার্সার.wordChars(33, 65535); পার্সার.whitespaceChars(0, 32);
                    পার্সার.quoteChar('"'); পার্সার.quoteChar('\'');
                    while (পার্সার.nextToken() != StreamTokenizer.TT_EOF) আদেশ.add(পার্সার.sval);
                    চালানো(আদেশ);
                }
            } catch (Exception ব্যতিক্রম) { ত্রুটি(ব্যতিক্রম); }
        });
    }

    private void বন্ধ_করুন_2() {
        Process বর্তমান_অবস্থান = প্রসেস;
        if (বর্তমান_অবস্থান != null) {
            বর্তমান_অবস্থান.descendants().forEach(ProcessHandle::destroyForcibly);
            বর্তমান_অবস্থান.destroyForcibly();
        }
    }

    private void আদেশ_ব্যাখ্যাকারী() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(পথ.toFile()).start(); }
        catch (Exception ব্যতিক্রম) { ত্রুটি(ব্যতিক্রম); }
    }

    private void একটি_ফাইল_নির্বাচন_করুন() {
        JFileChooser ফাইলনির্বাচক = new JFileChooser(পথ.toFile());
        if (ফাইলনির্বাচক.showOpenDialog(উইন্ডো) == JFileChooser.APPROVE_OPTION) {
            পথ_2.setText(ফাইলনির্বাচক.getSelectedFile().getAbsolutePath());
            লোড();
        }
    }

    private void সম্পাদকপ্রস্তুতকরুন() {
        try (Reader লাইনপাঠক = new InputStreamReader(প্রোগ্রামিংকর্মশালা.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            বার্তাসমূহ.load(লাইনপাঠক);
            Files.createDirectories(পথ);
        } catch (Exception ব্যতিক্রম) { throw new IllegalStateException(ব্যতিক্রম); }
        উইন্ডো.setTitle(লেবেল("workspace") + " · WorldOS " + লেবেল("identity"));
        উইন্ডো.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        উইন্ডো.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ঘটনা) {
                বন্ধ_করুন_2(); পটভূমিরকর্মী.shutdownNow(); System.exit(0);
            }
        });
        উৎস_নথি.setFont(new Font("Monospaced", Font.PLAIN, 17));
        উৎস_নথি.setTabSize(4);
        নির্গমের_অবস্থান.setFont(new Font("Monospaced", Font.PLAIN, 14));
        নির্গমের_অবস্থান.setEditable(false);
        JPanel প্যানেল = new JPanel(new GridLayout(0, 1));
        JPanel নথির_নাম = new JPanel(new FlowLayout(FlowLayout.LEADING));
        নথির_নাম.add(new JLabel(লেবেল("file"))); নথির_নাম.add(পথ_2);
        প্যানেল.add(নথির_নাম);
        JPanel টুলবার = new JPanel(new FlowLayout(FlowLayout.LEADING));
        বোতাম(টুলবার, "open", () -> একটি_ফাইল_নির্বাচন_করুন());
        বোতাম(টুলবার, "save", () -> সংরক্ষণ());
        বোতাম(টুলবার, "compile", () -> উৎসকোডসংকলনকরুন(false));
        বোতাম(টুলবার, "run", () -> উৎসকোডসংকলনকরুন(true));
        বোতাম(টুলবার, "stop", () -> বন্ধ_করুন_2());
        বোতাম(টুলবার, "terminal", () -> আদেশ_ব্যাখ্যাকারী());
        প্যানেল.add(টুলবার);
        JPanel সেটিংস = new JPanel(new FlowLayout(FlowLayout.LEADING));
        সেটিংস.add(new JLabel(লেবেল("class"))); সেটিংস.add(নাম);
        সেটিংস.add(new JLabel(লেবেল("arguments"))); সেটিংস.add(আর্গুমেন্ট_তালিকা);
        প্যানেল.add(সেটিংস);
        JSplitPane বিভক্তফলক = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(উৎস_নথি), new JScrollPane(নির্গমের_অবস্থান));
        বিভক্তফলক.setResizeWeight(0.72);
        উইন্ডো.add(প্যানেল, BorderLayout.NORTH);
        উইন্ডো.add(বিভক্তফলক, BorderLayout.CENTER);
        প্যানেল.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(লেবেল("locale"))));
        বিভক্তফলক.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        উৎস_নথি.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        নির্গমের_অবস্থান.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension আকার = Toolkit.getDefaultToolkit().getScreenSize();
        উইন্ডো.setSize(Math.min(1240, আকার.width - 40), Math.min(760, আকার.height - 60));
        উইন্ডো.setLocationRelativeTo(null);
        উইন্ডো.setVisible(true);
        লোড();
        বিভক্তফলক.setDividerLocation(0.72);
        শেষেযোগকরুন("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        শেষেযোগকরুন(লেবেল("help") + "\n");
    }

    public static void main(String[] আর্গুমেন্ট_তালিকা) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new প্রোগ্রামিংকর্মশালা().সম্পাদকপ্রস্তুতকরুন());
    }
}
