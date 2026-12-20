// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ETH.l_am;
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
public final class የኮድ_ማርትዕ_የሥራ_ቦታ {
    private final JFrame መስኮት = new JFrame();
    private final JTextArea ምንጭ = new JTextArea();
    private final JTextArea ውጤት = new JTextArea();
    private final JTextField መተላለፊያ = new JTextField("ምንጭ.java", 26);
    private final JTextField ስም = new JTextField("ምንጭ", 15);
    private final JTextField የፕሮግራም_ግቤቶች = new JTextField(25);
    private final Properties የድረገጽ_መልክ_መልእክቶች = new Properties();
    private final Path ዳይሬክቶሪ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ሠራተኛ_ክር = Executors.newSingleThreadExecutor();
    private volatile Process ሂደቶች;

    private String ምልክት(String ቁልፍ) {
        return የድረገጽ_መልክ_መልእክቶች.getProperty(ቁልፍ, ቁልፍ);
    }

    private void በውጤቱ_መጨረሻ_ጨምር(String ጽሁፍ) {
        SwingUtilities.invokeLater(() -> {
            ውጤት.append(ጽሁፍ);
            ውጤት.setCaretPosition(ውጤት.getDocument().getLength());
        });
    }

    private void ስህተት(Exception የአፈጻጸም_ልዩ_ሁኔታ) {
        በውጤቱ_መጨረሻ_ጨምር(ምልክት("error") + ": " + የአፈጻጸም_ልዩ_ሁኔታ.toString() + "\n");
    }

    private void የትእዛዝ_አዝራር(JPanel ፓነል, String ቁልፍ, Runnable ተግባር) {
        JButton የትእዛዝ_አዝራር = new JButton(ምልክት(ቁልፍ));
        የትእዛዝ_አዝራር.addActionListener(የበይነገጽ_ክስተት -> ተግባር.run());
        ፓነል.add(የትእዛዝ_አዝራር);
    }

    private void መጫኛ() {
        try {
            ምንጭ.setText(Files.readString(ዳይሬክቶሪ.resolve(መተላለፊያ.getText()), StandardCharsets.UTF_8));
            ምንጭ.setCaretPosition(0);
        } catch (Exception የአፈጻጸም_ልዩ_ሁኔታ) { ስህተት(የአፈጻጸም_ልዩ_ሁኔታ); }
    }

    private boolean ማስቀመጫ() {
        try {
            Path ፋይል = ዳይሬክቶሪ.resolve(መተላለፊያ.getText()).normalize();
            Files.createDirectories(ፋይል.getParent());
            Files.writeString(ፋይል, ምንጭ.getText(), StandardCharsets.UTF_8);
            በውጤቱ_መጨረሻ_ጨምር(ምልክት("save") + ": " + ፋይል + "\n");
            return true;
        } catch (Exception የአፈጻጸም_ልዩ_ሁኔታ) { ስህተት(የአፈጻጸም_ልዩ_ሁኔታ); return false; }
    }

    private int መፈጸሚያ(List<String> ትእዛዝ) throws Exception {
        ሂደቶች = new ProcessBuilder(ትእዛዝ).directory(ዳይሬክቶሪ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader የቁምፊ_አንባቢ = new BufferedReader(new InputStreamReader(ሂደቶች.getInputStream(), StandardCharsets.UTF_8))) {
            String መስመር;
            while ((መስመር = የቁምፊ_አንባቢ.readLine()) != null) በውጤቱ_መጨረሻ_ጨምር(መስመር + "\n");
        }
        int የመውጫ_ኮድ = ሂደቶች.waitFor();
        ሂደቶች = null;
        በውጤቱ_መጨረሻ_ጨምር(ምልክት("result") + ": " + የመውጫ_ኮድ + "\n");
        return የመውጫ_ኮድ;
    }

    private void ምንጭ_ኮድ_አጠናቅር(boolean ማስኬጃ) {
        if (!ማስቀመጫ()) return;
        String ፋይል = ዳይሬክቶሪ.resolve(መተላለፊያ.getText()).toString();
        String መደብ = ስም.getText().trim();
        String ጽሁፍ = የፕሮግራም_ግቤቶች.getText();
        ሠራተኛ_ክር.submit(() -> {
            try {
                Files.createDirectories(ዳይሬክቶሪ.resolve("classes"));
                int የመውጫ_ኮድ = መፈጸሚያ(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ዳይሬክቶሪ.resolve("classes").toString(), ፋይል));
                if (ማስኬጃ && የመውጫ_ኮድ == 0) {
                    List<String> ትእዛዝ = new ArrayList<>(Arrays.asList("java", "-cp", ዳይሬክቶሪ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", መደብ));
                    StreamTokenizer አግልሎ_ማስቀመጥ = new StreamTokenizer(new StringReader(ጽሁፍ));
                    አግልሎ_ማስቀመጥ.resetSyntax(); አግልሎ_ማስቀመጥ.wordChars(33, 65535); አግልሎ_ማስቀመጥ.whitespaceChars(0, 32);
                    አግልሎ_ማስቀመጥ.quoteChar('"'); አግልሎ_ማስቀመጥ.quoteChar('\'');
                    while (አግልሎ_ማስቀመጥ.nextToken() != StreamTokenizer.TT_EOF) ትእዛዝ.add(አግልሎ_ማስቀመጥ.sval);
                    መፈጸሚያ(ትእዛዝ);
                }
            } catch (Exception የአፈጻጸም_ልዩ_ሁኔታ) { ስህተት(የአፈጻጸም_ልዩ_ሁኔታ); }
        });
    }

    private void ማስቆሚያ() {
        Process የአሁኑ_ሂደት = ሂደቶች;
        if (የአሁኑ_ሂደት != null) {
            የአሁኑ_ሂደት.descendants().forEach(ProcessHandle::destroyForcibly);
            የአሁኑ_ሂደት.destroyForcibly();
        }
    }

    private void ተርሚናል() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ዳይሬክቶሪ.toFile()).start(); }
        catch (Exception የአፈጻጸም_ልዩ_ሁኔታ) { ስህተት(የአፈጻጸም_ልዩ_ሁኔታ); }
    }

    private void ፋይል_ምረጥ() {
        JFileChooser ፋይል_መምረጫ_መስኮት = new JFileChooser(ዳይሬክቶሪ.toFile());
        if (ፋይል_መምረጫ_መስኮት.showOpenDialog(መስኮት) == JFileChooser.APPROVE_OPTION) {
            መተላለፊያ.setText(ፋይል_መምረጫ_መስኮት.getSelectedFile().getAbsolutePath());
            መጫኛ();
        }
    }

    private void ጀምር() {
        try (Reader የቁምፊ_አንባቢ = new InputStreamReader(የኮድ_ማርትዕ_የሥራ_ቦታ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            የድረገጽ_መልክ_መልእክቶች.load(የቁምፊ_አንባቢ);
            Files.createDirectories(ዳይሬክቶሪ);
        } catch (Exception የአፈጻጸም_ልዩ_ሁኔታ) { throw new IllegalStateException(የአፈጻጸም_ልዩ_ሁኔታ); }
        መስኮት.setTitle(ምልክት("workspace") + " · WorldOS " + ምልክት("identity"));
        መስኮት.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        መስኮት.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent የበይነገጽ_ክስተት) {
                ማስቆሚያ(); ሠራተኛ_ክር.shutdownNow(); System.exit(0);
            }
        });
        ምንጭ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ምንጭ.setTabSize(4);
        ውጤት.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ውጤት.setEditable(false);
        JPanel ፓነል = new JPanel(new GridLayout(0, 1));
        JPanel ፋይል = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ፋይል.add(new JLabel(ምልክት("file"))); ፋይል.add(መተላለፊያ);
        ፓነል.add(ፋይል);
        JPanel እቃ_መደርደሪያ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "open", () -> ፋይል_ምረጥ());
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "save", () -> ማስቀመጫ());
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "compile", () -> ምንጭ_ኮድ_አጠናቅር(false));
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "run", () -> ምንጭ_ኮድ_አጠናቅር(true));
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "stop", () -> ማስቆሚያ());
        የትእዛዝ_አዝራር(እቃ_መደርደሪያ, "terminal", () -> ተርሚናል());
        ፓነል.add(እቃ_መደርደሪያ);
        JPanel ማሰናጃዎች = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ማሰናጃዎች.add(new JLabel(ምልክት("class"))); ማሰናጃዎች.add(ስም);
        ማሰናጃዎች.add(new JLabel(ምልክት("arguments"))); ማሰናጃዎች.add(የፕሮግራም_ግቤቶች);
        ፓነል.add(ማሰናጃዎች);
        JSplitPane የተከፈለ_እይታ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ምንጭ), new JScrollPane(ውጤት));
        የተከፈለ_እይታ.setResizeWeight(0.72);
        መስኮት.add(ፓነል, BorderLayout.NORTH);
        መስኮት.add(የተከፈለ_እይታ, BorderLayout.CENTER);
        ፓነል.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ምልክት("locale"))));
        የተከፈለ_እይታ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ምንጭ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        ውጤት.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension መጠን = Toolkit.getDefaultToolkit().getScreenSize();
        መስኮት.setSize(Math.min(1240, መጠን.width - 40), Math.min(760, መጠን.height - 60));
        መስኮት.setLocationRelativeTo(null);
        መስኮት.setVisible(true);
        መጫኛ();
        የተከፈለ_እይታ.setDividerLocation(0.72);
        በውጤቱ_መጨረሻ_ጨምር("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        በውጤቱ_መጨረሻ_ጨምር(ምልክት("help") + "\n");
    }

    public static void main(String[] የፕሮግራም_ግቤቶች) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new የኮድ_ማርትዕ_የሥራ_ቦታ().ጀምር());
    }
}
