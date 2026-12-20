// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_gu;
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
public final class પ્રોગ્રામિંગકાર્યશાળા {
    private final JFrame વિંડો = new JFrame();
    private final JTextArea સ્રોત = new JTextArea();
    private final JTextArea આઉટપુટ = new JTextArea();
    private final JTextField પથ = new JTextField("સ્રોત.java", 26);
    private final JTextField નામ = new JTextField("સ્રોત", 15);
    private final JTextField દલીલો = new JTextField(25);
    private final Properties ઇન્ટરફેસના_સંદેશા = new Properties();
    private final Path ડિરેક્ટરી = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService પૃષ્ઠભૂમિ_કાર્યકર્તા = Executors.newSingleThreadExecutor();
    private volatile Process પ્રક્રિયા;

    private String લેબલ(String કી) {
        return ઇન્ટરફેસના_સંદેશા.getProperty(કી, કી);
    }

    private void આઉટપુટના_અંતે_ઉમેરો(String લખાણ) {
        SwingUtilities.invokeLater(() -> {
            આઉટપુટ.append(લખાણ);
            આઉટપુટ.setCaretPosition(આઉટપુટ.getDocument().getLength());
        });
    }

    private void ભૂલ(Exception અપવાદ) {
        આઉટપુટના_અંતે_ઉમેરો(લેબલ("error") + ": " + અપવાદ.toString() + "\n");
    }

    private void બટન(JPanel પેનલ, String કી, Runnable ક્રિયા) {
        JButton બટન = new JButton(લેબલ(કી));
        બટન.addActionListener(ઘટના -> ક્રિયા.run());
        પેનલ.add(બટન);
    }

    private void લાવો() {
        try {
            સ્રોત.setText(Files.readString(ડિરેક્ટરી.resolve(પથ.getText()), StandardCharsets.UTF_8));
            સ્રોત.setCaretPosition(0);
        } catch (Exception અપવાદ) { ભૂલ(અપવાદ); }
    }

    private boolean સંગ્રહ_કરો() {
        try {
            Path ફાઈલ = ડિરેક્ટરી.resolve(પથ.getText()).normalize();
            Files.createDirectories(ફાઈલ.getParent());
            Files.writeString(ફાઈલ, સ્રોત.getText(), StandardCharsets.UTF_8);
            આઉટપુટના_અંતે_ઉમેરો(લેબલ("save") + ": " + ફાઈલ + "\n");
            return true;
        } catch (Exception અપવાદ) { ભૂલ(અપવાદ); return false; }
    }

    private int ચલાવો(List<String> આદેશ) throws Exception {
        પ્રક્રિયા = new ProcessBuilder(આદેશ).directory(ડિરેક્ટરી.toFile()).redirectErrorStream(true).start();
        try (BufferedReader લખાણ_વાંચનાર = new BufferedReader(new InputStreamReader(પ્રક્રિયા.getInputStream(), StandardCharsets.UTF_8))) {
            String લખાણની_પંક્તિ;
            while ((લખાણની_પંક્તિ = લખાણ_વાંચનાર.readLine()) != null) આઉટપુટના_અંતે_ઉમેરો(લખાણની_પંક્તિ + "\n");
        }
        int બહાર_નીકળવાનો_કોડ = પ્રક્રિયા.waitFor();
        પ્રક્રિયા = null;
        આઉટપુટના_અંતે_ઉમેરો(લેબલ("result") + ": " + બહાર_નીકળવાનો_કોડ + "\n");
        return બહાર_નીકળવાનો_કોડ;
    }

    private void સ્રોતકોડ_કમ્પાઇલ_કરો(boolean ચલાવો_2) {
        if (!સંગ્રહ_કરો()) return;
        String ફાઈલ = ડિરેક્ટરી.resolve(પથ.getText()).toString();
        String વર્ગ = નામ.getText().trim();
        String લખાણ = દલીલો.getText();
        પૃષ્ઠભૂમિ_કાર્યકર્તા.submit(() -> {
            try {
                Files.createDirectories(ડિરેક્ટરી.resolve("classes"));
                int બહાર_નીકળવાનો_કોડ = ચલાવો(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ડિરેક્ટરી.resolve("classes").toString(), ફાઈલ));
                if (ચલાવો_2 && બહાર_નીકળવાનો_કોડ == 0) {
                    List<String> આદેશ = new ArrayList<>(Arrays.asList("java", "-cp", ડિરેક્ટરી.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", વર્ગ));
                    StreamTokenizer દલીલ_વિશ્લેષક = new StreamTokenizer(new StringReader(લખાણ));
                    દલીલ_વિશ્લેષક.resetSyntax(); દલીલ_વિશ્લેષક.wordChars(33, 65535); દલીલ_વિશ્લેષક.whitespaceChars(0, 32);
                    દલીલ_વિશ્લેષક.quoteChar('"'); દલીલ_વિશ્લેષક.quoteChar('\'');
                    while (દલીલ_વિશ્લેષક.nextToken() != StreamTokenizer.TT_EOF) આદેશ.add(દલીલ_વિશ્લેષક.sval);
                    ચલાવો(આદેશ);
                }
            } catch (Exception અપવાદ) { ભૂલ(અપવાદ); }
        });
    }

    private void અટકાવો() {
        Process હાલની_પ્રક્રિયા = પ્રક્રિયા;
        if (હાલની_પ્રક્રિયા != null) {
            હાલની_પ્રક્રિયા.descendants().forEach(ProcessHandle::destroyForcibly);
            હાલની_પ્રક્રિયા.destroyForcibly();
        }
    }

    private void ટર્મિનલ() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ડિરેક્ટરી.toFile()).start(); }
        catch (Exception અપવાદ) { ભૂલ(અપવાદ); }
    }

    private void ફાઈલ_પસંદ_કરો() {
        JFileChooser ફાઇલ_પસંદગી_સંવાદ = new JFileChooser(ડિરેક્ટરી.toFile());
        if (ફાઇલ_પસંદગી_સંવાદ.showOpenDialog(વિંડો) == JFileChooser.APPROVE_OPTION) {
            પથ.setText(ફાઇલ_પસંદગી_સંવાદ.getSelectedFile().getAbsolutePath());
            લાવો();
        }
    }

    private void શરૂ_કરો() {
        try (Reader લખાણ_વાંચનાર = new InputStreamReader(પ્રોગ્રામિંગકાર્યશાળા.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ઇન્ટરફેસના_સંદેશા.load(લખાણ_વાંચનાર);
            Files.createDirectories(ડિરેક્ટરી);
        } catch (Exception અપવાદ) { throw new IllegalStateException(અપવાદ); }
        વિંડો.setTitle(લેબલ("workspace") + " · WorldOS " + લેબલ("identity"));
        વિંડો.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        વિંડો.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ઘટના) {
                અટકાવો(); પૃષ્ઠભૂમિ_કાર્યકર્તા.shutdownNow(); System.exit(0);
            }
        });
        સ્રોત.setFont(new Font("Monospaced", Font.PLAIN, 17));
        સ્રોત.setTabSize(4);
        આઉટપુટ.setFont(new Font("Monospaced", Font.PLAIN, 14));
        આઉટપુટ.setEditable(false);
        JPanel પેનલ = new JPanel(new GridLayout(0, 1));
        JPanel ફાઈલ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ફાઈલ.add(new JLabel(લેબલ("file"))); ફાઈલ.add(પથ);
        પેનલ.add(ફાઈલ);
        JPanel સાધનપટ્ટી = new JPanel(new FlowLayout(FlowLayout.LEADING));
        બટન(સાધનપટ્ટી, "open", () -> ફાઈલ_પસંદ_કરો());
        બટન(સાધનપટ્ટી, "save", () -> સંગ્રહ_કરો());
        બટન(સાધનપટ્ટી, "compile", () -> સ્રોતકોડ_કમ્પાઇલ_કરો(false));
        બટન(સાધનપટ્ટી, "run", () -> સ્રોતકોડ_કમ્પાઇલ_કરો(true));
        બટન(સાધનપટ્ટી, "stop", () -> અટકાવો());
        બટન(સાધનપટ્ટી, "terminal", () -> ટર્મિનલ());
        પેનલ.add(સાધનપટ્ટી);
        JPanel સુયોજના = new JPanel(new FlowLayout(FlowLayout.LEADING));
        સુયોજના.add(new JLabel(લેબલ("class"))); સુયોજના.add(નામ);
        સુયોજના.add(new JLabel(લેબલ("arguments"))); સુયોજના.add(દલીલો);
        પેનલ.add(સુયોજના);
        JSplitPane વિભાજિત_ફલક = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(સ્રોત), new JScrollPane(આઉટપુટ));
        વિભાજિત_ફલક.setResizeWeight(0.72);
        વિંડો.add(પેનલ, BorderLayout.NORTH);
        વિંડો.add(વિભાજિત_ફલક, BorderLayout.CENTER);
        પેનલ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(લેબલ("locale"))));
        વિભાજિત_ફલક.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        સ્રોત.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        આઉટપુટ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension માપ = Toolkit.getDefaultToolkit().getScreenSize();
        વિંડો.setSize(Math.min(1240, માપ.width - 40), Math.min(760, માપ.height - 60));
        વિંડો.setLocationRelativeTo(null);
        વિંડો.setVisible(true);
        લાવો();
        વિભાજિત_ફલક.setDividerLocation(0.72);
        આઉટપુટના_અંતે_ઉમેરો("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        આઉટપુટના_અંતે_ઉમેરો(લેબલ("help") + "\n");
    }

    public static void main(String[] દલીલો) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new પ્રોગ્રામિંગકાર્યશાળા().શરૂ_કરો());
    }
}
