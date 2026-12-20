// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_te;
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
public final class ప్రోగ్రామింగ్కార్యశాల {
    private final JFrame విండో = new JFrame();
    private final JTextArea వనరు = new JTextArea();
    private final JTextArea అవుట్పుట్ = new JTextArea();
    private final JTextField పాత్ = new JTextField("వనరు.java", 26);
    private final JTextField పేరు = new JTextField("వనరు", 15);
    private final JTextField ఆదేశ_పరామితులు = new JTextField(25);
    private final Properties అంతర్ముఖ_సందేశాలు = new Properties();
    private final Path డైరెక్టరీ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService నేపథ్య_కార్యనిర్వాహకం = Executors.newSingleThreadExecutor();
    private volatile Process క్రమణం;

    private String లేబుల్(String సందేశ_కీ) {
        return అంతర్ముఖ_సందేశాలు.getProperty(సందేశ_కీ, సందేశ_కీ);
    }

    private void ఫలితం_చివర_చేర్చు(String పాఠ్యము) {
        SwingUtilities.invokeLater(() -> {
            అవుట్పుట్.append(పాఠ్యము);
            అవుట్పుట్.setCaretPosition(అవుట్పుట్.getDocument().getLength());
        });
    }

    private void దోషం(Exception మినహాయింపు) {
        ఫలితం_చివర_చేర్చు(లేబుల్("error") + ": " + మినహాయింపు.toString() + "\n");
    }

    private void బటన్(JPanel ప్యానల్, String సందేశ_కీ, Runnable చర్య) {
        JButton బటన్ = new JButton(లేబుల్(సందేశ_కీ));
        బటన్.addActionListener(ఘటన -> చర్య.run());
        ప్యానల్.add(బటన్);
    }

    private void భారం() {
        try {
            వనరు.setText(Files.readString(డైరెక్టరీ.resolve(పాత్.getText()), StandardCharsets.UTF_8));
            వనరు.setCaretPosition(0);
        } catch (Exception మినహాయింపు) { దోషం(మినహాయింపు); }
    }

    private boolean దాచు() {
        try {
            Path దస్త్రం = డైరెక్టరీ.resolve(పాత్.getText()).normalize();
            Files.createDirectories(దస్త్రం.getParent());
            Files.writeString(దస్త్రం, వనరు.getText(), StandardCharsets.UTF_8);
            ఫలితం_చివర_చేర్చు(లేబుల్("save") + ": " + దస్త్రం + "\n");
            return true;
        } catch (Exception మినహాయింపు) { దోషం(మినహాయింపు); return false; }
    }

    private int అమలుపరుచు(List<String> ఆదేశము) throws Exception {
        క్రమణం = new ProcessBuilder(ఆదేశము).directory(డైరెక్టరీ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader పాఠ్య_పఠనకారి = new BufferedReader(new InputStreamReader(క్రమణం.getInputStream(), StandardCharsets.UTF_8))) {
            String పంక్తి;
            while ((పంక్తి = పాఠ్య_పఠనకారి.readLine()) != null) ఫలితం_చివర_చేర్చు(పంక్తి + "\n");
        }
        int నిష్క్రమణ_సంకేతం = క్రమణం.waitFor();
        క్రమణం = null;
        ఫలితం_చివర_చేర్చు(లేబుల్("result") + ": " + నిష్క్రమణ_సంకేతం + "\n");
        return నిష్క్రమణ_సంకేతం;
    }

    private void మూలకోడ్_కంపైల్_చేయి(boolean నడుపుము) {
        if (!దాచు()) return;
        String దస్త్రం = డైరెక్టరీ.resolve(పాత్.getText()).toString();
        String తరగతి = పేరు.getText().trim();
        String పాఠ్యము = ఆదేశ_పరామితులు.getText();
        నేపథ్య_కార్యనిర్వాహకం.submit(() -> {
            try {
                Files.createDirectories(డైరెక్టరీ.resolve("classes"));
                int నిష్క్రమణ_సంకేతం = అమలుపరుచు(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", డైరెక్టరీ.resolve("classes").toString(), దస్త్రం));
                if (నడుపుము && నిష్క్రమణ_సంకేతం == 0) {
                    List<String> ఆదేశము = new ArrayList<>(Arrays.asList("java", "-cp", డైరెక్టరీ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", తరగతి));
                    StreamTokenizer పార్సర్ = new StreamTokenizer(new StringReader(పాఠ్యము));
                    పార్సర్.resetSyntax(); పార్సర్.wordChars(33, 65535); పార్సర్.whitespaceChars(0, 32);
                    పార్సర్.quoteChar('"'); పార్సర్.quoteChar('\'');
                    while (పార్సర్.nextToken() != StreamTokenizer.TT_EOF) ఆదేశము.add(పార్సర్.sval);
                    అమలుపరుచు(ఆదేశము);
                }
            } catch (Exception మినహాయింపు) { దోషం(మినహాయింపు); }
        });
    }

    private void నిలిపి_వేయు() {
        Process ప్రస్తుతం = క్రమణం;
        if (ప్రస్తుతం != null) {
            ప్రస్తుతం.descendants().forEach(ProcessHandle::destroyForcibly);
            ప్రస్తుతం.destroyForcibly();
        }
    }

    private void టెర్మినల్() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(డైరెక్టరీ.toFile()).start(); }
        catch (Exception మినహాయింపు) { దోషం(మినహాయింపు); }
    }

    private void ఎన్నుకొను() {
        JFileChooser దస్త్ర_ఎంపిక_కిటికీ = new JFileChooser(డైరెక్టరీ.toFile());
        if (దస్త్ర_ఎంపిక_కిటికీ.showOpenDialog(విండో) == JFileChooser.APPROVE_OPTION) {
            పాత్.setText(దస్త్ర_ఎంపిక_కిటికీ.getSelectedFile().getAbsolutePath());
            భారం();
        }
    }

    private void సంకల్పించు() {
        try (Reader పాఠ్య_పఠనకారి = new InputStreamReader(ప్రోగ్రామింగ్కార్యశాల.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            అంతర్ముఖ_సందేశాలు.load(పాఠ్య_పఠనకారి);
            Files.createDirectories(డైరెక్టరీ);
        } catch (Exception మినహాయింపు) { throw new IllegalStateException(మినహాయింపు); }
        విండో.setTitle(లేబుల్("workspace") + " · WorldOS " + లేబుల్("identity"));
        విండో.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        విండో.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ఘటన) {
                నిలిపి_వేయు(); నేపథ్య_కార్యనిర్వాహకం.shutdownNow(); System.exit(0);
            }
        });
        వనరు.setFont(new Font("Monospaced", Font.PLAIN, 17));
        వనరు.setTabSize(4);
        అవుట్పుట్.setFont(new Font("Monospaced", Font.PLAIN, 14));
        అవుట్పుట్.setEditable(false);
        JPanel ప్యానల్ = new JPanel(new GridLayout(0, 1));
        JPanel దస్త్రం = new JPanel(new FlowLayout(FlowLayout.LEADING));
        దస్త్రం.add(new JLabel(లేబుల్("file"))); దస్త్రం.add(పాత్);
        ప్యానల్.add(దస్త్రం);
        JPanel పనిముట్ల_పట్టా = new JPanel(new FlowLayout(FlowLayout.LEADING));
        బటన్(పనిముట్ల_పట్టా, "open", () -> ఎన్నుకొను());
        బటన్(పనిముట్ల_పట్టా, "save", () -> దాచు());
        బటన్(పనిముట్ల_పట్టా, "compile", () -> మూలకోడ్_కంపైల్_చేయి(false));
        బటన్(పనిముట్ల_పట్టా, "run", () -> మూలకోడ్_కంపైల్_చేయి(true));
        బటన్(పనిముట్ల_పట్టా, "stop", () -> నిలిపి_వేయు());
        బటన్(పనిముట్ల_పట్టా, "terminal", () -> టెర్మినల్());
        ప్యానల్.add(పనిముట్ల_పట్టా);
        JPanel అమరికలు = new JPanel(new FlowLayout(FlowLayout.LEADING));
        అమరికలు.add(new JLabel(లేబుల్("class"))); అమరికలు.add(పేరు);
        అమరికలు.add(new JLabel(లేబుల్("arguments"))); అమరికలు.add(ఆదేశ_పరామితులు);
        ప్యానల్.add(అమరికలు);
        JSplitPane విభజిత_ఫలకం = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(వనరు), new JScrollPane(అవుట్పుట్));
        విభజిత_ఫలకం.setResizeWeight(0.72);
        విండో.add(ప్యానల్, BorderLayout.NORTH);
        విండో.add(విభజిత_ఫలకం, BorderLayout.CENTER);
        ప్యానల్.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(లేబుల్("locale"))));
        విభజిత_ఫలకం.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        వనరు.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        అవుట్పుట్.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension పరిమాణం = Toolkit.getDefaultToolkit().getScreenSize();
        విండో.setSize(Math.min(1240, పరిమాణం.width - 40), Math.min(760, పరిమాణం.height - 60));
        విండో.setLocationRelativeTo(null);
        విండో.setVisible(true);
        భారం();
        విభజిత_ఫలకం.setDividerLocation(0.72);
        ఫలితం_చివర_చేర్చు("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ఫలితం_చివర_చేర్చు(లేబుల్("help") + "\n");
    }

    public static void main(String[] ఆదేశ_పరామితులు) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ప్రోగ్రామింగ్కార్యశాల().సంకల్పించు());
    }
}
