// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SGP.l_ml;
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
public final class പ്രോഗ്രാമിങ്പണിപ്പുര {
    private final JFrame ജാലകം = new JFrame();
    private final JTextArea ഉറവിടം = new JTextArea();
    private final JTextArea ഫലം = new JTextArea();
    private final JTextField വഴി = new JTextField("ഉറവിടം.java", 26);
    private final JTextField പേരു് = new JTextField("ഉറവിടം", 15);
    private final JTextField നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ = new JTextField(25);
    private final Properties ഇടമുഖ_സന്ദേശങ്ങൾ = new Properties();
    private final Path ഡയറക്ടറി = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService പശ്ചാത്തല_പ്രവർത്തകൻ = Executors.newSingleThreadExecutor();
    private volatile Process പ്രക്രിയ;

    private String ലേബല്(String സന്ദേശ_കീ) {
        return ഇടമുഖ_സന്ദേശങ്ങൾ.getProperty(സന്ദേശ_കീ, സന്ദേശ_കീ);
    }

    private void ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(String പദാവലി) {
        SwingUtilities.invokeLater(() -> {
            ഫലം.append(പദാവലി);
            ഫലം.setCaretPosition(ഫലം.getDocument().getLength());
        });
    }

    private void പിശക്(Exception അപവാദം) {
        ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(ലേബല്("error") + ": " + അപവാദം.toString() + "\n");
    }

    private void ബട്ടൺ(JPanel പാളി, String സന്ദേശ_കീ, Runnable നടപടി) {
        JButton ബട്ടൺ = new JButton(ലേബല്(സന്ദേശ_കീ));
        ബട്ടൺ.addActionListener(ഇടപെടൽ_സംഭവം -> നടപടി.run());
        പാളി.add(ബട്ടൺ);
    }

    private void ലോഡ്() {
        try {
            ഉറവിടം.setText(Files.readString(ഡയറക്ടറി.resolve(വഴി.getText()), StandardCharsets.UTF_8));
            ഉറവിടം.setCaretPosition(0);
        } catch (Exception അപവാദം) { പിശക്(അപവാദം); }
    }

    private boolean സൂക്ഷിയ്ക്കുക() {
        try {
            Path ഫയല് = ഡയറക്ടറി.resolve(വഴി.getText()).normalize();
            Files.createDirectories(ഫയല്.getParent());
            Files.writeString(ഫയല്, ഉറവിടം.getText(), StandardCharsets.UTF_8);
            ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(ലേബല്("save") + ": " + ഫയല് + "\n");
            return true;
        } catch (Exception അപവാദം) { പിശക്(അപവാദം); return false; }
    }

    private int പ്രവര്_ത്തിപ്പിയ്ക്കുക(List<String> ആജ്ഞ) throws Exception {
        പ്രക്രിയ = new ProcessBuilder(ആജ്ഞ).directory(ഡയറക്ടറി.toFile()).redirectErrorStream(true).start();
        try (BufferedReader വാചക_വായനക്കാരൻ = new BufferedReader(new InputStreamReader(പ്രക്രിയ.getInputStream(), StandardCharsets.UTF_8))) {
            String വാചകവരി;
            while ((വാചകവരി = വാചക_വായനക്കാരൻ.readLine()) != null) ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(വാചകവരി + "\n");
        }
        int പുറത്തുകടക്കൽ_കോഡ് = പ്രക്രിയ.waitFor();
        പ്രക്രിയ = null;
        ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(ലേബല്("result") + ": " + പുറത്തുകടക്കൽ_കോഡ് + "\n");
        return പുറത്തുകടക്കൽ_കോഡ്;
    }

    private void മൂലകോഡ്_കംപൈൽ_ചെയ്യുക(boolean നടപ്പിലാക്കുക) {
        if (!സൂക്ഷിയ്ക്കുക()) return;
        String ഫയല് = ഡയറക്ടറി.resolve(വഴി.getText()).toString();
        String ക്ലാസ്സ് = പേരു്.getText().trim();
        String പദാവലി = നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ.getText();
        പശ്ചാത്തല_പ്രവർത്തകൻ.submit(() -> {
            try {
                Files.createDirectories(ഡയറക്ടറി.resolve("classes"));
                int പുറത്തുകടക്കൽ_കോഡ് = പ്രവര്_ത്തിപ്പിയ്ക്കുക(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ഡയറക്ടറി.resolve("classes").toString(), ഫയല്));
                if (നടപ്പിലാക്കുക && പുറത്തുകടക്കൽ_കോഡ് == 0) {
                    List<String> ആജ്ഞ = new ArrayList<>(Arrays.asList("java", "-cp", ഡയറക്ടറി.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", ക്ലാസ്സ്));
                    StreamTokenizer പാഴ്_സർ = new StreamTokenizer(new StringReader(പദാവലി));
                    പാഴ്_സർ.resetSyntax(); പാഴ്_സർ.wordChars(33, 65535); പാഴ്_സർ.whitespaceChars(0, 32);
                    പാഴ്_സർ.quoteChar('"'); പാഴ്_സർ.quoteChar('\'');
                    while (പാഴ്_സർ.nextToken() != StreamTokenizer.TT_EOF) ആജ്ഞ.add(പാഴ്_സർ.sval);
                    പ്രവര്_ത്തിപ്പിയ്ക്കുക(ആജ്ഞ);
                }
            } catch (Exception അപവാദം) { പിശക്(അപവാദം); }
        });
    }

    private void നിര്_ത്തുക() {
        Process നിലവിലെ_പ്രക്രിയ = പ്രക്രിയ;
        if (നിലവിലെ_പ്രക്രിയ != null) {
            നിലവിലെ_പ്രക്രിയ.descendants().forEach(ProcessHandle::destroyForcibly);
            നിലവിലെ_പ്രക്രിയ.destroyForcibly();
        }
    }

    private void ടെ_ര്മിനല്() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ഡയറക്ടറി.toFile()).start(); }
        catch (Exception അപവാദം) { പിശക്(അപവാദം); }
    }

    private void പ്രമാണം_തിരഞ്ഞെടുക്കുക() {
        JFileChooser ഫയൽ_തിരഞ്ഞെടുക്കാനുള്ള_ജാലകം = new JFileChooser(ഡയറക്ടറി.toFile());
        if (ഫയൽ_തിരഞ്ഞെടുക്കാനുള്ള_ജാലകം.showOpenDialog(ജാലകം) == JFileChooser.APPROVE_OPTION) {
            വഴി.setText(ഫയൽ_തിരഞ്ഞെടുക്കാനുള്ള_ജാലകം.getSelectedFile().getAbsolutePath());
            ലോഡ്();
        }
    }

    private void തുടക്കമിടുക() {
        try (Reader വാചക_വായനക്കാരൻ = new InputStreamReader(പ്രോഗ്രാമിങ്പണിപ്പുര.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ഇടമുഖ_സന്ദേശങ്ങൾ.load(വാചക_വായനക്കാരൻ);
            Files.createDirectories(ഡയറക്ടറി);
        } catch (Exception അപവാദം) { throw new IllegalStateException(അപവാദം); }
        ജാലകം.setTitle(ലേബല്("workspace") + " · WorldOS " + ലേബല്("identity"));
        ജാലകം.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ജാലകം.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ഇടപെടൽ_സംഭവം) {
                നിര്_ത്തുക(); പശ്ചാത്തല_പ്രവർത്തകൻ.shutdownNow(); System.exit(0);
            }
        });
        ഉറവിടം.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ഉറവിടം.setTabSize(4);
        ഫലം.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ഫലം.setEditable(false);
        JPanel പാളി = new JPanel(new GridLayout(0, 1));
        JPanel ഫയല് = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ഫയല്.add(new JLabel(ലേബല്("file"))); ഫയല്.add(വഴി);
        പാളി.add(ഫയല്);
        JPanel ടൂള്_ബാര് = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ബട്ടൺ(ടൂള്_ബാര്, "open", () -> പ്രമാണം_തിരഞ്ഞെടുക്കുക());
        ബട്ടൺ(ടൂള്_ബാര്, "save", () -> സൂക്ഷിയ്ക്കുക());
        ബട്ടൺ(ടൂള്_ബാര്, "compile", () -> മൂലകോഡ്_കംപൈൽ_ചെയ്യുക(false));
        ബട്ടൺ(ടൂള്_ബാര്, "run", () -> മൂലകോഡ്_കംപൈൽ_ചെയ്യുക(true));
        ബട്ടൺ(ടൂള്_ബാര്, "stop", () -> നിര്_ത്തുക());
        ബട്ടൺ(ടൂള്_ബാര്, "terminal", () -> ടെ_ര്മിനല്());
        പാളി.add(ടൂള്_ബാര്);
        JPanel സജ്ജീകരണം = new JPanel(new FlowLayout(FlowLayout.LEADING));
        സജ്ജീകരണം.add(new JLabel(ലേബല്("class"))); സജ്ജീകരണം.add(പേരു്);
        സജ്ജീകരണം.add(new JLabel(ലേബല്("arguments"))); സജ്ജീകരണം.add(നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ);
        പാളി.add(സജ്ജീകരണം);
        JSplitPane വിഭജിച്ച_പാളി = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ഉറവിടം), new JScrollPane(ഫലം));
        വിഭജിച്ച_പാളി.setResizeWeight(0.72);
        ജാലകം.add(പാളി, BorderLayout.NORTH);
        ജാലകം.add(വിഭജിച്ച_പാളി, BorderLayout.CENTER);
        പാളി.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ലേബല്("locale"))));
        വിഭജിച്ച_പാളി.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ഉറവിടം.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        ഫലം.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension വലിപ്പം = Toolkit.getDefaultToolkit().getScreenSize();
        ജാലകം.setSize(Math.min(1240, വലിപ്പം.width - 40), Math.min(760, വലിപ്പം.height - 60));
        ജാലകം.setLocationRelativeTo(null);
        ജാലകം.setVisible(true);
        ലോഡ്();
        വിഭജിച്ച_പാളി.setDividerLocation(0.72);
        ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ഫലത്തിന്റെ_അവസാനത്തിൽ_ചേർക്കുക(ലേബല്("help") + "\n");
    }

    public static void main(String[] നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new പ്രോഗ്രാമിങ്പണിപ്പുര().തുടക്കമിടുക());
    }
}
