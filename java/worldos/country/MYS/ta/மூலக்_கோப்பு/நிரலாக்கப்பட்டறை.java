// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MYS.l_ta;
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
public final class நிரலாக்கப்பட்டறை {
    private final JFrame சாளரம் = new JFrame();
    private final JTextArea மூலக்_கோப்பு = new JTextArea();
    private final JTextArea வெளியீட்டு_இடம் = new JTextArea();
    private final JTextField பாதை_2 = new JTextField("மூலக்_கோப்பு.java", 26);
    private final JTextField பெயர் = new JTextField("மூலக்_கோப்பு", 15);
    private final JTextField செயலுருபுகள் = new JTextField(25);
    private final Properties இடைமுகச்செய்திகள் = new Properties();
    private final Path பாதை = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService பின்பணிஇயக்கி = Executors.newSingleThreadExecutor();
    private volatile Process செயல்பாடு;

    private String விளக்கச்சீட்டு(String விசை) {
        return இடைமுகச்செய்திகள்.getProperty(விசை, விசை);
    }

    private void வெளியீட்டில்சேர்(String உரை) {
        SwingUtilities.invokeLater(() -> {
            வெளியீட்டு_இடம்.append(உரை);
            வெளியீட்டு_இடம்.setCaretPosition(வெளியீட்டு_இடம்.getDocument().getLength());
        });
    }

    private void பிழை(Exception விதிவிலக்கு) {
        வெளியீட்டில்சேர்(விளக்கச்சீட்டு("error") + ": " + விதிவிலக்கு.toString() + "\n");
    }

    private void பொத்தான்(JPanel பலகம், String விசை, Runnable செயல்) {
        JButton பொத்தான் = new JButton(விளக்கச்சீட்டு(விசை));
        பொத்தான்.addActionListener(இடைமுகநிகழ்வு -> செயல்.run());
        பலகம்.add(பொத்தான்);
    }

    private void பளு்றி() {
        try {
            மூலக்_கோப்பு.setText(Files.readString(பாதை.resolve(பாதை_2.getText()), StandardCharsets.UTF_8));
            மூலக்_கோப்பு.setCaretPosition(0);
        } catch (Exception விதிவிலக்கு) { பிழை(விதிவிலக்கு); }
    }

    private boolean S_சேமிக்கவும்() {
        try {
            Path கோப்பின்_பெயர் = பாதை.resolve(பாதை_2.getText()).normalize();
            Files.createDirectories(கோப்பின்_பெயர்.getParent());
            Files.writeString(கோப்பின்_பெயர், மூலக்_கோப்பு.getText(), StandardCharsets.UTF_8);
            வெளியீட்டில்சேர்(விளக்கச்சீட்டு("save") + ": " + கோப்பின்_பெயர் + "\n");
            return true;
        } catch (Exception விதிவிலக்கு) { பிழை(விதிவிலக்கு); return false; }
    }

    private int செயற்படுத்துக(List<String> கட்டளை) throws Exception {
        செயல்பாடு = new ProcessBuilder(கட்டளை).directory(பாதை.toFile()).redirectErrorStream(true).start();
        try (BufferedReader உரைவாசிப்பான் = new BufferedReader(new InputStreamReader(செயல்பாடு.getInputStream(), StandardCharsets.UTF_8))) {
            String உள்ளீட்டு_வரி;
            while ((உள்ளீட்டு_வரி = உரைவாசிப்பான்.readLine()) != null) வெளியீட்டில்சேர்(உள்ளீட்டு_வரி + "\n");
        }
        int வெளியேற்றக்குறியீடு = செயல்பாடு.waitFor();
        செயல்பாடு = null;
        வெளியீட்டில்சேர்(விளக்கச்சீட்டு("result") + ": " + வெளியேற்றக்குறியீடு + "\n");
        return வெளியேற்றக்குறியீடு;
    }

    private void மூலக்குறியைத்தொகு(boolean செயல்படுத்துக) {
        if (!S_சேமிக்கவும்()) return;
        String கோப்பின்_பெயர் = பாதை.resolve(பாதை_2.getText()).toString();
        String வகுப்பு = பெயர்.getText().trim();
        String உரை = செயலுருபுகள்.getText();
        பின்பணிஇயக்கி.submit(() -> {
            try {
                Files.createDirectories(பாதை.resolve("classes"));
                int வெளியேற்றக்குறியீடு = செயற்படுத்துக(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", பாதை.resolve("classes").toString(), கோப்பின்_பெயர்));
                if (செயல்படுத்துக && வெளியேற்றக்குறியீடு == 0) {
                    List<String> கட்டளை = new ArrayList<>(Arrays.asList("java", "-cp", பாதை.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", வகுப்பு));
                    StreamTokenizer பார்சர் = new StreamTokenizer(new StringReader(உரை));
                    பார்சர்.resetSyntax(); பார்சர்.wordChars(33, 65535); பார்சர்.whitespaceChars(0, 32);
                    பார்சர்.quoteChar('"'); பார்சர்.quoteChar('\'');
                    while (பார்சர்.nextToken() != StreamTokenizer.TT_EOF) கட்டளை.add(பார்சர்.sval);
                    செயற்படுத்துக(கட்டளை);
                }
            } catch (Exception விதிவிலக்கு) { பிழை(விதிவிலக்கு); }
        });
    }

    private void நிறுத்து() {
        Process நடப்பு_இடம் = செயல்பாடு;
        if (நடப்பு_இடம் != null) {
            நடப்பு_இடம்.descendants().forEach(ProcessHandle::destroyForcibly);
            நடப்பு_இடம்.destroyForcibly();
        }
    }

    private void கட்டளை_விளக்கி() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(பாதை.toFile()).start(); }
        catch (Exception விதிவிலக்கு) { பிழை(விதிவிலக்கு); }
    }

    private void கோப்பைத்தேர்ந்தெடு() {
        JFileChooser கோப்புத்தேர்வுச்சாளரம் = new JFileChooser(பாதை.toFile());
        if (கோப்புத்தேர்வுச்சாளரம்.showOpenDialog(சாளரம்) == JFileChooser.APPROVE_OPTION) {
            பாதை_2.setText(கோப்புத்தேர்வுச்சாளரம்.getSelectedFile().getAbsolutePath());
            பளு்றி();
        }
    }

    private void சாளரத்தைஆயத்தப்படுத்து() {
        try (Reader உரைவாசிப்பான் = new InputStreamReader(நிரலாக்கப்பட்டறை.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            இடைமுகச்செய்திகள்.load(உரைவாசிப்பான்);
            Files.createDirectories(பாதை);
        } catch (Exception விதிவிலக்கு) { throw new IllegalStateException(விதிவிலக்கு); }
        சாளரம்.setTitle(விளக்கச்சீட்டு("workspace") + " · WorldOS " + விளக்கச்சீட்டு("identity"));
        சாளரம்.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        சாளரம்.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent இடைமுகநிகழ்வு) {
                நிறுத்து(); பின்பணிஇயக்கி.shutdownNow(); System.exit(0);
            }
        });
        மூலக்_கோப்பு.setFont(new Font("Monospaced", Font.PLAIN, 17));
        மூலக்_கோப்பு.setTabSize(4);
        வெளியீட்டு_இடம்.setFont(new Font("Monospaced", Font.PLAIN, 14));
        வெளியீட்டு_இடம்.setEditable(false);
        JPanel பலகம் = new JPanel(new GridLayout(0, 1));
        JPanel கோப்பின்_பெயர் = new JPanel(new FlowLayout(FlowLayout.LEADING));
        கோப்பின்_பெயர்.add(new JLabel(விளக்கச்சீட்டு("file"))); கோப்பின்_பெயர்.add(பாதை_2);
        பலகம்.add(கோப்பின்_பெயர்);
        JPanel கருவிப்பட்டை = new JPanel(new FlowLayout(FlowLayout.LEADING));
        பொத்தான்(கருவிப்பட்டை, "open", () -> கோப்பைத்தேர்ந்தெடு());
        பொத்தான்(கருவிப்பட்டை, "save", () -> S_சேமிக்கவும்());
        பொத்தான்(கருவிப்பட்டை, "compile", () -> மூலக்குறியைத்தொகு(false));
        பொத்தான்(கருவிப்பட்டை, "run", () -> மூலக்குறியைத்தொகு(true));
        பொத்தான்(கருவிப்பட்டை, "stop", () -> நிறுத்து());
        பொத்தான்(கருவிப்பட்டை, "terminal", () -> கட்டளை_விளக்கி());
        பலகம்.add(கருவிப்பட்டை);
        JPanel அமைப்புகள் = new JPanel(new FlowLayout(FlowLayout.LEADING));
        அமைப்புகள்.add(new JLabel(விளக்கச்சீட்டு("class"))); அமைப்புகள்.add(பெயர்);
        அமைப்புகள்.add(new JLabel(விளக்கச்சீட்டு("arguments"))); அமைப்புகள்.add(செயலுருபுகள்);
        பலகம்.add(அமைப்புகள்);
        JSplitPane பிரிக்கப்பட்டபலகை = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(மூலக்_கோப்பு), new JScrollPane(வெளியீட்டு_இடம்));
        பிரிக்கப்பட்டபலகை.setResizeWeight(0.72);
        சாளரம்.add(பலகம், BorderLayout.NORTH);
        சாளரம்.add(பிரிக்கப்பட்டபலகை, BorderLayout.CENTER);
        பலகம்.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(விளக்கச்சீட்டு("locale"))));
        பிரிக்கப்பட்டபலகை.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        மூலக்_கோப்பு.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        வெளியீட்டு_இடம்.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension அளவு = Toolkit.getDefaultToolkit().getScreenSize();
        சாளரம்.setSize(Math.min(1240, அளவு.width - 40), Math.min(760, அளவு.height - 60));
        சாளரம்.setLocationRelativeTo(null);
        சாளரம்.setVisible(true);
        பளு்றி();
        பிரிக்கப்பட்டபலகை.setDividerLocation(0.72);
        வெளியீட்டில்சேர்("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        வெளியீட்டில்சேர்(விளக்கச்சீட்டு("help") + "\n");
    }

    public static void main(String[] செயலுருபுகள்) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new நிரலாக்கப்பட்டறை().சாளரத்தைஆயத்தப்படுத்து());
    }
}
