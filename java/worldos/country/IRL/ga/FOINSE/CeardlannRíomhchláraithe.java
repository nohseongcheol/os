// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRL.l_ga;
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
public final class CeardlannRíomhchláraithe {
    private final JFrame fuinneog = new JFrame();
    private final JTextArea FOINSE = new JTextArea();
    private final JTextArea Aschur = new JTextArea();
    private final JTextField CONAIR = new JTextField("FOINSE.java", 26);
    private final JTextField Ainm = new JTextField("FOINSE", 15);
    private final JTextField Argóintí = new JTextField(25);
    private final Properties teachtaireachtaí = new Properties();
    private final Path Comhadlann = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService oibríCúlra = Executors.newSingleThreadExecutor();
    private volatile Process Próiseas;

    private String Lipéad(String eochairTeachtaireachta) {
        return teachtaireachtaí.getProperty(eochairTeachtaireachta, eochairTeachtaireachta);
    }

    private void cuirLeisAnDeireadh(String Téacs) {
        SwingUtilities.invokeLater(() -> {
            Aschur.append(Téacs);
            Aschur.setCaretPosition(Aschur.getDocument().getLength());
        });
    }

    private void ERREÁID(Exception eisceacht) {
        cuirLeisAnDeireadh(Lipéad("error") + ": " + eisceacht.toString() + "\n");
    }

    private void cnaipe(JPanel Painéal, String eochairTeachtaireachta, Runnable Gníomh) {
        JButton cnaipe = new JButton(Lipéad(eochairTeachtaireachta));
        cnaipe.addActionListener(teagmhas -> Gníomh.run());
        Painéal.add(cnaipe);
    }

    private void Lód() {
        try {
            FOINSE.setText(Files.readString(Comhadlann.resolve(CONAIR.getText()), StandardCharsets.UTF_8));
            FOINSE.setCaretPosition(0);
        } catch (Exception eisceacht) { ERREÁID(eisceacht); }
    }

    private boolean Sábháil() {
        try {
            Path Comhad = Comhadlann.resolve(CONAIR.getText()).normalize();
            Files.createDirectories(Comhad.getParent());
            Files.writeString(Comhad, FOINSE.getText(), StandardCharsets.UTF_8);
            cuirLeisAnDeireadh(Lipéad("save") + ": " + Comhad + "\n");
            return true;
        } catch (Exception eisceacht) { ERREÁID(eisceacht); return false; }
    }

    private int Rith(List<String> Ordú) throws Exception {
        Próiseas = new ProcessBuilder(Ordú).directory(Comhadlann.toFile()).redirectErrorStream(true).start();
        try (BufferedReader léitheoirLínte = new BufferedReader(new InputStreamReader(Próiseas.getInputStream(), StandardCharsets.UTF_8))) {
            String Líne;
            while ((Líne = léitheoirLínte.readLine()) != null) cuirLeisAnDeireadh(Líne + "\n");
        }
        int stádasScoir = Próiseas.waitFor();
        Próiseas = null;
        cuirLeisAnDeireadh(Lipéad("result") + ": " + stádasScoir + "\n");
        return stádasScoir;
    }

    private void tiomsaighCódFoinseach(boolean Rith_2) {
        if (!Sábháil()) return;
        String Comhad = Comhadlann.resolve(CONAIR.getText()).toString();
        String Aicme = Ainm.getText().trim();
        String Téacs = Argóintí.getText();
        oibríCúlra.submit(() -> {
            try {
                Files.createDirectories(Comhadlann.resolve("classes"));
                int stádasScoir = Rith(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Comhadlann.resolve("classes").toString(), Comhad));
                if (Rith_2 && stádasScoir == 0) {
                    List<String> Ordú = new ArrayList<>(Arrays.asList("java", "-cp", Comhadlann.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Aicme));
                    StreamTokenizer parsálaíArgóintí = new StreamTokenizer(new StringReader(Téacs));
                    parsálaíArgóintí.resetSyntax(); parsálaíArgóintí.wordChars(33, 65535); parsálaíArgóintí.whitespaceChars(0, 32);
                    parsálaíArgóintí.quoteChar('"'); parsálaíArgóintí.quoteChar('\'');
                    while (parsálaíArgóintí.nextToken() != StreamTokenizer.TT_EOF) Ordú.add(parsálaíArgóintí.sval);
                    Rith(Ordú);
                }
            } catch (Exception eisceacht) { ERREÁID(eisceacht); }
        });
    }

    private void Stad() {
        Process próiseasReatha = Próiseas;
        if (próiseasReatha != null) {
            próiseasReatha.descendants().forEach(ProcessHandle::destroyForcibly);
            próiseasReatha.destroyForcibly();
        }
    }

    private void Teirminéal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Comhadlann.toFile()).start(); }
        catch (Exception eisceacht) { ERREÁID(eisceacht); }
    }

    private void roghnaighComhad() {
        JFileChooser roghnóirComhad = new JFileChooser(Comhadlann.toFile());
        if (roghnóirComhad.showOpenDialog(fuinneog) == JFileChooser.APPROVE_OPTION) {
            CONAIR.setText(roghnóirComhad.getSelectedFile().getAbsolutePath());
            Lód();
        }
    }

    private void túsaigh() {
        try (Reader léitheoirLínte = new InputStreamReader(CeardlannRíomhchláraithe.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            teachtaireachtaí.load(léitheoirLínte);
            Files.createDirectories(Comhadlann);
        } catch (Exception eisceacht) { throw new IllegalStateException(eisceacht); }
        fuinneog.setTitle(Lipéad("workspace") + " · WorldOS " + Lipéad("identity"));
        fuinneog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fuinneog.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent teagmhas) {
                Stad(); oibríCúlra.shutdownNow(); System.exit(0);
            }
        });
        FOINSE.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FOINSE.setTabSize(4);
        Aschur.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Aschur.setEditable(false);
        JPanel Painéal = new JPanel(new GridLayout(0, 1));
        JPanel Comhad = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Comhad.add(new JLabel(Lipéad("file"))); Comhad.add(CONAIR);
        Painéal.add(Comhad);
        JPanel Barra_Uirlisí = new JPanel(new FlowLayout(FlowLayout.LEADING));
        cnaipe(Barra_Uirlisí, "open", () -> roghnaighComhad());
        cnaipe(Barra_Uirlisí, "save", () -> Sábháil());
        cnaipe(Barra_Uirlisí, "compile", () -> tiomsaighCódFoinseach(false));
        cnaipe(Barra_Uirlisí, "run", () -> tiomsaighCódFoinseach(true));
        cnaipe(Barra_Uirlisí, "stop", () -> Stad());
        cnaipe(Barra_Uirlisí, "terminal", () -> Teirminéal());
        Painéal.add(Barra_Uirlisí);
        JPanel Socruithe = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Socruithe.add(new JLabel(Lipéad("class"))); Socruithe.add(Ainm);
        Socruithe.add(new JLabel(Lipéad("arguments"))); Socruithe.add(Argóintí);
        Painéal.add(Socruithe);
        JSplitPane pánaRoinnte = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FOINSE), new JScrollPane(Aschur));
        pánaRoinnte.setResizeWeight(0.72);
        fuinneog.add(Painéal, BorderLayout.NORTH);
        fuinneog.add(pánaRoinnte, BorderLayout.CENTER);
        Painéal.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Lipéad("locale"))));
        pánaRoinnte.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FOINSE.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Aschur.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Méid = Toolkit.getDefaultToolkit().getScreenSize();
        fuinneog.setSize(Math.min(1240, Méid.width - 40), Math.min(760, Méid.height - 60));
        fuinneog.setLocationRelativeTo(null);
        fuinneog.setVisible(true);
        Lód();
        pánaRoinnte.setDividerLocation(0.72);
        cuirLeisAnDeireadh("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        cuirLeisAnDeireadh(Lipéad("help") + "\n");
    }

    public static void main(String[] Argóintí) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new CeardlannRíomhchláraithe().túsaigh());
    }
}
