// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MMR.l_my;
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
public final class ပရိုဂရမ်ရေးသားရာနေရာ {
    private final JFrame ဝင်းဒိုး = new JFrame();
    private final JTextArea မူရင်းကုဒ် = new JTextArea();
    private final JTextArea အထွက်စာသား = new JTextArea();
    private final JTextField ဖိုင်လမ်းကြောင်း = new JTextField("မူရင်းကုဒ်.java", 26);
    private final JTextField အမည် = new JTextField("မူရင်းကုဒ်", 15);
    private final JTextField အမိန့်အတွက်တန်ဖိုးများ = new JTextField(25);
    private final Properties မျက်နှာပြင်စာတိုများ = new Properties();
    private final Path ဖိုင်တွဲ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService နောက်ခံလုပ်ငန်းဆောင်ရွက်သူ = Executors.newSingleThreadExecutor();
    private volatile Process ပရိုဆက်စ်;

    private String အညွှန်းစာသား(String စာတိုသော့) {
        return မျက်နှာပြင်စာတိုများ.getProperty(စာတိုသော့, စာတိုသော့);
    }

    private void အထွက်စာသားအဆုံးတွင်ထည့်ရန်(String စာသား) {
        SwingUtilities.invokeLater(() -> {
            အထွက်စာသား.append(စာသား);
            အထွက်စာသား.setCaretPosition(အထွက်စာသား.getDocument().getLength());
        });
    }

    private void အမှား(Exception ခြွင်းချက်) {
        အထွက်စာသားအဆုံးတွင်ထည့်ရန်(အညွှန်းစာသား("error") + ": " + ခြွင်းချက်.toString() + "\n");
    }

    private void ခလုတ်(JPanel ထိန်းချုပ်မှုအကန့်, String စာတိုသော့, Runnable လုပ်ဆောင်ချက်) {
        JButton ခလုတ် = new JButton(အညွှန်းစာသား(စာတိုသော့));
        ခလုတ်.addActionListener(ဖြစ်ရပ် -> လုပ်ဆောင်ချက်.run());
        ထိန်းချုပ်မှုအကန့်.add(ခလုတ်);
    }

    private void မူရင်းကုဒ်ဖတ်သွင်းရန်() {
        try {
            မူရင်းကုဒ်.setText(Files.readString(ဖိုင်တွဲ.resolve(ဖိုင်လမ်းကြောင်း.getText()), StandardCharsets.UTF_8));
            မူရင်းကုဒ်.setCaretPosition(0);
        } catch (Exception ခြွင်းချက်) { အမှား(ခြွင်းချက်); }
    }

    private boolean ပြောင်းလဲမှုများကို_သိမ်းရန်() {
        try {
            Path ဖိုင် = ဖိုင်တွဲ.resolve(ဖိုင်လမ်းကြောင်း.getText()).normalize();
            Files.createDirectories(ဖိုင်.getParent());
            Files.writeString(ဖိုင်, မူရင်းကုဒ်.getText(), StandardCharsets.UTF_8);
            အထွက်စာသားအဆုံးတွင်ထည့်ရန်(အညွှန်းစာသား("save") + ": " + ဖိုင် + "\n");
            return true;
        } catch (Exception ခြွင်းချက်) { အမှား(ခြွင်းချက်); return false; }
    }

    private int အမိန့်ပေးလုပ်ဆောင်ရန်(List<String> အမိန့်) throws Exception {
        ပရိုဆက်စ် = new ProcessBuilder(အမိန့်).directory(ဖိုင်တွဲ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader စာသားဖတ်ကိရိယာ = new BufferedReader(new InputStreamReader(ပရိုဆက်စ်.getInputStream(), StandardCharsets.UTF_8))) {
            String စာတစ်ကြောင်း;
            while ((စာတစ်ကြောင်း = စာသားဖတ်ကိရိယာ.readLine()) != null) အထွက်စာသားအဆုံးတွင်ထည့်ရန်(စာတစ်ကြောင်း + "\n");
        }
        int အဆုံးသတ်ကုဒ် = ပရိုဆက်စ်.waitFor();
        ပရိုဆက်စ် = null;
        အထွက်စာသားအဆုံးတွင်ထည့်ရန်(အညွှန်းစာသား("result") + ": " + အဆုံးသတ်ကုဒ် + "\n");
        return အဆုံးသတ်ကုဒ်;
    }

    private void မူရင်းကုဒ်ကိုကွန်ပိုင်လုပ်ရန်(boolean R_ဆောင်ရွက်ပါ) {
        if (!ပြောင်းလဲမှုများကို_သိမ်းရန်()) return;
        String ဖိုင် = ဖိုင်တွဲ.resolve(ဖိုင်လမ်းကြောင်း.getText()).toString();
        String အတန်းအမည် = အမည်.getText().trim();
        String စာသား = အမိန့်အတွက်တန်ဖိုးများ.getText();
        နောက်ခံလုပ်ငန်းဆောင်ရွက်သူ.submit(() -> {
            try {
                Files.createDirectories(ဖိုင်တွဲ.resolve("classes"));
                int အဆုံးသတ်ကုဒ် = အမိန့်ပေးလုပ်ဆောင်ရန်(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ဖိုင်တွဲ.resolve("classes").toString(), ဖိုင်));
                if (R_ဆောင်ရွက်ပါ && အဆုံးသတ်ကုဒ် == 0) {
                    List<String> အမိန့် = new ArrayList<>(Arrays.asList("java", "-cp", ဖိုင်တွဲ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", အတန်းအမည်));
                    StreamTokenizer အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ = new StreamTokenizer(new StringReader(စာသား));
                    အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.resetSyntax(); အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.wordChars(33, 65535); အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.whitespaceChars(0, 32);
                    အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.quoteChar('"'); အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.quoteChar('\'');
                    while (အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.nextToken() != StreamTokenizer.TT_EOF) အမိန့်.add(အမိန့်တန်ဖိုးခွဲခြမ်းကိရိယာ.sval);
                    အမိန့်ပေးလုပ်ဆောင်ရန်(အမိန့်);
                }
            } catch (Exception ခြွင်းချက်) { အမှား(ခြွင်းချက်); }
        });
    }

    private void ပရိုဆက်စ်ရပ်ရန်() {
        Process လက်ရှိပရိုဆက်စ် = ပရိုဆက်စ်;
        if (လက်ရှိပရိုဆက်စ် != null) {
            လက်ရှိပရိုဆက်စ်.descendants().forEach(ProcessHandle::destroyForcibly);
            လက်ရှိပရိုဆက်စ်.destroyForcibly();
        }
    }

    private void တာမီနယ်ဖွင့်ရန်() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ဖိုင်တွဲ.toFile()).start(); }
        catch (Exception ခြွင်းချက်) { အမှား(ခြွင်းချက်); }
    }

    private void ဖိုင်တစ်ခု_ရွေးချယ်ရန်() {
        JFileChooser ဖိုင်ရွေးချယ်ရာဝင်းဒိုး = new JFileChooser(ဖိုင်တွဲ.toFile());
        if (ဖိုင်ရွေးချယ်ရာဝင်းဒိုး.showOpenDialog(ဝင်းဒိုး) == JFileChooser.APPROVE_OPTION) {
            ဖိုင်လမ်းကြောင်း.setText(ဖိုင်ရွေးချယ်ရာဝင်းဒိုး.getSelectedFile().getAbsolutePath());
            မူရင်းကုဒ်ဖတ်သွင်းရန်();
        }
    }

    private void ဝင်းဒိုးပြင်ဆင်ရန်() {
        try (Reader စာသားဖတ်ကိရိယာ = new InputStreamReader(ပရိုဂရမ်ရေးသားရာနေရာ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            မျက်နှာပြင်စာတိုများ.load(စာသားဖတ်ကိရိယာ);
            Files.createDirectories(ဖိုင်တွဲ);
        } catch (Exception ခြွင်းချက်) { throw new IllegalStateException(ခြွင်းချက်); }
        ဝင်းဒိုး.setTitle(အညွှန်းစာသား("workspace") + " · WorldOS " + အညွှန်းစာသား("identity"));
        ဝင်းဒိုး.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ဝင်းဒိုး.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ဖြစ်ရပ်) {
                ပရိုဆက်စ်ရပ်ရန်(); နောက်ခံလုပ်ငန်းဆောင်ရွက်သူ.shutdownNow(); System.exit(0);
            }
        });
        မူရင်းကုဒ်.setFont(new Font("Monospaced", Font.PLAIN, 17));
        မူရင်းကုဒ်.setTabSize(4);
        အထွက်စာသား.setFont(new Font("Monospaced", Font.PLAIN, 14));
        အထွက်စာသား.setEditable(false);
        JPanel ထိန်းချုပ်မှုအကန့် = new JPanel(new GridLayout(0, 1));
        JPanel ဖိုင် = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ဖိုင်.add(new JLabel(အညွှန်းစာသား("file"))); ဖိုင်.add(ဖိုင်လမ်းကြောင်း);
        ထိန်းချုပ်မှုအကန့်.add(ဖိုင်);
        JPanel တည်းဖြတ်_ကိရိယာဘား = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "open", () -> ဖိုင်တစ်ခု_ရွေးချယ်ရန်());
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "save", () -> ပြောင်းလဲမှုများကို_သိမ်းရန်());
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "compile", () -> မူရင်းကုဒ်ကိုကွန်ပိုင်လုပ်ရန်(false));
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "run", () -> မူရင်းကုဒ်ကိုကွန်ပိုင်လုပ်ရန်(true));
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "stop", () -> ပရိုဆက်စ်ရပ်ရန်());
        ခလုတ်(တည်းဖြတ်_ကိရိယာဘား, "terminal", () -> တာမီနယ်ဖွင့်ရန်());
        ထိန်းချုပ်မှုအကန့်.add(တည်းဖြတ်_ကိရိယာဘား);
        JPanel သတ်မှတ်ချက်များ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        သတ်မှတ်ချက်များ.add(new JLabel(အညွှန်းစာသား("class"))); သတ်မှတ်ချက်များ.add(အမည်);
        သတ်မှတ်ချက်များ.add(new JLabel(အညွှန်းစာသား("arguments"))); သတ်မှတ်ချက်များ.add(အမိန့်အတွက်တန်ဖိုးများ);
        ထိန်းချုပ်မှုအကန့်.add(သတ်မှတ်ချက်များ);
        JSplitPane နှစ်ပိုင်းခွဲအကန့် = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(မူရင်းကုဒ်), new JScrollPane(အထွက်စာသား));
        နှစ်ပိုင်းခွဲအကန့်.setResizeWeight(0.72);
        ဝင်းဒိုး.add(ထိန်းချုပ်မှုအကန့်, BorderLayout.NORTH);
        ဝင်းဒိုး.add(နှစ်ပိုင်းခွဲအကန့်, BorderLayout.CENTER);
        ထိန်းချုပ်မှုအကန့်.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(အညွှန်းစာသား("locale"))));
        နှစ်ပိုင်းခွဲအကန့်.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        မူရင်းကုဒ်.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        အထွက်စာသား.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension အရွယ်အစား = Toolkit.getDefaultToolkit().getScreenSize();
        ဝင်းဒိုး.setSize(Math.min(1240, အရွယ်အစား.width - 40), Math.min(760, အရွယ်အစား.height - 60));
        ဝင်းဒိုး.setLocationRelativeTo(null);
        ဝင်းဒိုး.setVisible(true);
        မူရင်းကုဒ်ဖတ်သွင်းရန်();
        နှစ်ပိုင်းခွဲအကန့်.setDividerLocation(0.72);
        အထွက်စာသားအဆုံးတွင်ထည့်ရန်("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        အထွက်စာသားအဆုံးတွင်ထည့်ရန်(အညွှန်းစာသား("help") + "\n");
    }

    public static void main(String[] အမိန့်အတွက်တန်ဖိုးများ) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ပရိုဂရမ်ရေးသားရာနေရာ().ဝင်းဒိုးပြင်ဆင်ရန်());
    }
}
