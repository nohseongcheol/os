// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MKD.l_sq;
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
public final class PunishteProgramimi {
    private final JFrame Dritare = new JFrame();
    private final JTextArea BURIMI = new JTextArea();
    private final JTextArea daljaEProgramit = new JTextArea();
    private final JTextField POZICIONI = new JTextField("BURIMI.java", 26);
    private final JTextField Emër = new JTextField("BURIMI", 15);
    private final JTextField Argumente = new JTextField(25);
    private final Properties mesazhe = new Properties();
    private final Path Dosje = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService punuesNëSfond = Executors.newSingleThreadExecutor();
    private volatile Process Proçes;

    private String Etiketë(String Çeles) {
        return mesazhe.getProperty(Çeles, Çeles);
    }

    private void shtoNëFund(String Teksti) {
        SwingUtilities.invokeLater(() -> {
            daljaEProgramit.append(Teksti);
            daljaEProgramit.setCaretPosition(daljaEProgramit.getDocument().getLength());
        });
    }

    private void GABIM(Exception përjashtim) {
        shtoNëFund(Etiketë("error") + ": " + përjashtim.toString() + "\n");
    }

    private void Buton(JPanel panelRedaktimi, String Çeles, Runnable Veprim) {
        JButton Buton = new JButton(Etiketë(Çeles));
        Buton.addActionListener(Ngjarje -> Veprim.run());
        panelRedaktimi.add(Buton);
    }

    private void Ngarko() {
        try {
            BURIMI.setText(Files.readString(Dosje.resolve(POZICIONI.getText()), StandardCharsets.UTF_8));
            BURIMI.setCaretPosition(0);
        } catch (Exception përjashtim) { GABIM(përjashtim); }
    }

    private boolean Ruaj() {
        try {
            Path Kartelë = Dosje.resolve(POZICIONI.getText()).normalize();
            Files.createDirectories(Kartelë.getParent());
            Files.writeString(Kartelë, BURIMI.getText(), StandardCharsets.UTF_8);
            shtoNëFund(Etiketë("save") + ": " + Kartelë + "\n");
            return true;
        } catch (Exception përjashtim) { GABIM(përjashtim); return false; }
    }

    private int Kryej(List<String> Komanda) throws Exception {
        Proçes = new ProcessBuilder(Komanda).directory(Dosje.toFile()).redirectErrorStream(true).start();
        try (BufferedReader lexuesRreshtash = new BufferedReader(new InputStreamReader(Proçes.getInputStream(), StandardCharsets.UTF_8))) {
            String rreshtTeksti;
            while ((rreshtTeksti = lexuesRreshtash.readLine()) != null) shtoNëFund(rreshtTeksti + "\n");
        }
        int gjendjaEDaljes = Proçes.waitFor();
        Proçes = null;
        shtoNëFund(Etiketë("result") + ": " + gjendjaEDaljes + "\n");
        return gjendjaEDaljes;
    }

    private void përpiloKodinBurimor(boolean Ekzekuto) {
        if (!Ruaj()) return;
        String Kartelë = Dosje.resolve(POZICIONI.getText()).toString();
        String Klasa = Emër.getText().trim();
        String Teksti = Argumente.getText();
        punuesNëSfond.submit(() -> {
            try {
                Files.createDirectories(Dosje.resolve("classes"));
                int gjendjaEDaljes = Kryej(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Dosje.resolve("classes").toString(), Kartelë));
                if (Ekzekuto && gjendjaEDaljes == 0) {
                    List<String> Komanda = new ArrayList<>(Arrays.asList("java", "-cp", Dosje.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klasa));
                    StreamTokenizer analizues = new StreamTokenizer(new StringReader(Teksti));
                    analizues.resetSyntax(); analizues.wordChars(33, 65535); analizues.whitespaceChars(0, 32);
                    analizues.quoteChar('"'); analizues.quoteChar('\'');
                    while (analizues.nextToken() != StreamTokenizer.TT_EOF) Komanda.add(analizues.sval);
                    Kryej(Komanda);
                }
            } catch (Exception përjashtim) { GABIM(përjashtim); }
        });
    }

    private void Ndalo() {
        Process E_tanishme = Proçes;
        if (E_tanishme != null) {
            E_tanishme.descendants().forEach(ProcessHandle::destroyForcibly);
            E_tanishme.destroyForcibly();
        }
    }

    private void Terminali() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Dosje.toFile()).start(); }
        catch (Exception përjashtim) { GABIM(përjashtim); }
    }

    private void zgjidhni() {
        JFileChooser zgjedhësSkedarësh = new JFileChooser(Dosje.toFile());
        if (zgjedhësSkedarësh.showOpenDialog(Dritare) == JFileChooser.APPROVE_OPTION) {
            POZICIONI.setText(zgjedhësSkedarësh.getSelectedFile().getAbsolutePath());
            Ngarko();
        }
    }

    private void filloj() {
        try (Reader lexuesRreshtash = new InputStreamReader(PunishteProgramimi.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            mesazhe.load(lexuesRreshtash);
            Files.createDirectories(Dosje);
        } catch (Exception përjashtim) { throw new IllegalStateException(përjashtim); }
        Dritare.setTitle(Etiketë("workspace") + " · WorldOS " + Etiketë("identity"));
        Dritare.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Dritare.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Ngjarje) {
                Ndalo(); punuesNëSfond.shutdownNow(); System.exit(0);
            }
        });
        BURIMI.setFont(new Font("Monospaced", Font.PLAIN, 17));
        BURIMI.setTabSize(4);
        daljaEProgramit.setFont(new Font("Monospaced", Font.PLAIN, 14));
        daljaEProgramit.setEditable(false);
        JPanel panelRedaktimi = new JPanel(new GridLayout(0, 1));
        JPanel Kartelë = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Kartelë.add(new JLabel(Etiketë("file"))); Kartelë.add(POZICIONI);
        panelRedaktimi.add(Kartelë);
        JPanel Paneli_i_instrumentëve = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Buton(Paneli_i_instrumentëve, "open", () -> zgjidhni());
        Buton(Paneli_i_instrumentëve, "save", () -> Ruaj());
        Buton(Paneli_i_instrumentëve, "compile", () -> përpiloKodinBurimor(false));
        Buton(Paneli_i_instrumentëve, "run", () -> përpiloKodinBurimor(true));
        Buton(Paneli_i_instrumentëve, "stop", () -> Ndalo());
        Buton(Paneli_i_instrumentëve, "terminal", () -> Terminali());
        panelRedaktimi.add(Paneli_i_instrumentëve);
        JPanel Rregullime = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Rregullime.add(new JLabel(Etiketë("class"))); Rregullime.add(Emër);
        Rregullime.add(new JLabel(Etiketë("arguments"))); Rregullime.add(Argumente);
        panelRedaktimi.add(Rregullime);
        JSplitPane panelINdarë = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(BURIMI), new JScrollPane(daljaEProgramit));
        panelINdarë.setResizeWeight(0.72);
        Dritare.add(panelRedaktimi, BorderLayout.NORTH);
        Dritare.add(panelINdarë, BorderLayout.CENTER);
        panelRedaktimi.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiketë("locale"))));
        panelINdarë.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        BURIMI.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        daljaEProgramit.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Madhësi = Toolkit.getDefaultToolkit().getScreenSize();
        Dritare.setSize(Math.min(1240, Madhësi.width - 40), Math.min(760, Madhësi.height - 60));
        Dritare.setLocationRelativeTo(null);
        Dritare.setVisible(true);
        Ngarko();
        panelINdarë.setDividerLocation(0.72);
        shtoNëFund("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        shtoNëFund(Etiketë("help") + "\n");
    }

    public static void main(String[] Argumente) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new PunishteProgramimi().filloj());
    }
}
