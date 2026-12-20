// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.POL.l_lt;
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
public final class ProgramavimoDirbtuvės {
    private final JFrame Langas = new JFrame();
    private final JTextArea ŠALTINIS = new JTextArea();
    private final JTextArea Išvestis = new JTextArea();
    private final JTextField KELIAS = new JTextField("ŠALTINIS.java", 26);
    private final JTextField Pavadinimas_2 = new JTextField("ŠALTINIS", 15);
    private final JTextField Argumentai = new JTextField(25);
    private final Properties pranešimai = new Properties();
    private final Path Aplankas = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService foninisVykdytojas = Executors.newSingleThreadExecutor();
    private volatile Process Procesas;

    private String Pavadinimas(String Raktas) {
        return pranešimai.getProperty(Raktas, Raktas);
    }

    private void pridėtiPabaigoje(String Tekstas) {
        SwingUtilities.invokeLater(() -> {
            Išvestis.append(Tekstas);
            Išvestis.setCaretPosition(Išvestis.getDocument().getLength());
        });
    }

    private void KLAIDA(Exception išimtis) {
        pridėtiPabaigoje(Pavadinimas("error") + ": " + išimtis.toString() + "\n");
    }

    private void mygtukas(JPanel Skydelis, String Raktas, Runnable Veiksmas) {
        JButton mygtukas = new JButton(Pavadinimas(Raktas));
        mygtukas.addActionListener(Įvykis -> Veiksmas.run());
        Skydelis.add(mygtukas);
    }

    private void Apkrova() {
        try {
            ŠALTINIS.setText(Files.readString(Aplankas.resolve(KELIAS.getText()), StandardCharsets.UTF_8));
            ŠALTINIS.setCaretPosition(0);
        } catch (Exception išimtis) { KLAIDA(išimtis); }
    }

    private boolean Įrašyti() {
        try {
            Path Failas = Aplankas.resolve(KELIAS.getText()).normalize();
            Files.createDirectories(Failas.getParent());
            Files.writeString(Failas, ŠALTINIS.getText(), StandardCharsets.UTF_8);
            pridėtiPabaigoje(Pavadinimas("save") + ": " + Failas + "\n");
            return true;
        } catch (Exception išimtis) { KLAIDA(išimtis); return false; }
    }

    private int Vykdyti(List<String> Komanda) throws Exception {
        Procesas = new ProcessBuilder(Komanda).directory(Aplankas.toFile()).redirectErrorStream(true).start();
        try (BufferedReader eilučiųSkaitytuvas = new BufferedReader(new InputStreamReader(Procesas.getInputStream(), StandardCharsets.UTF_8))) {
            String Eilutė;
            while ((Eilutė = eilučiųSkaitytuvas.readLine()) != null) pridėtiPabaigoje(Eilutė + "\n");
        }
        int REZULTATAS = Procesas.waitFor();
        Procesas = null;
        pridėtiPabaigoje(Pavadinimas("result") + ": " + REZULTATAS + "\n");
        return REZULTATAS;
    }

    private void kompiliuotiPirminįKodą(boolean Paleisti) {
        if (!Įrašyti()) return;
        String Failas = Aplankas.resolve(KELIAS.getText()).toString();
        String Klasė = Pavadinimas_2.getText().trim();
        String Tekstas = Argumentai.getText();
        foninisVykdytojas.submit(() -> {
            try {
                Files.createDirectories(Aplankas.resolve("classes"));
                int REZULTATAS = Vykdyti(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Aplankas.resolve("classes").toString(), Failas));
                if (Paleisti && REZULTATAS == 0) {
                    List<String> Komanda = new ArrayList<>(Arrays.asList("java", "-cp", Aplankas.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klasė));
                    StreamTokenizer analizatorius = new StreamTokenizer(new StringReader(Tekstas));
                    analizatorius.resetSyntax(); analizatorius.wordChars(33, 65535); analizatorius.whitespaceChars(0, 32);
                    analizatorius.quoteChar('"'); analizatorius.quoteChar('\'');
                    while (analizatorius.nextToken() != StreamTokenizer.TT_EOF) Komanda.add(analizatorius.sval);
                    Vykdyti(Komanda);
                }
            } catch (Exception išimtis) { KLAIDA(išimtis); }
        });
    }

    private void Sustabdyti() {
        Process Dabartinis = Procesas;
        if (Dabartinis != null) {
            Dabartinis.descendants().forEach(ProcessHandle::destroyForcibly);
            Dabartinis.destroyForcibly();
        }
    }

    private void Terminalas() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Aplankas.toFile()).start(); }
        catch (Exception išimtis) { KLAIDA(išimtis); }
    }

    private void pasirinkite() {
        JFileChooser failųParinkiklis = new JFileChooser(Aplankas.toFile());
        if (failųParinkiklis.showOpenDialog(Langas) == JFileChooser.APPROVE_OPTION) {
            KELIAS.setText(failųParinkiklis.getSelectedFile().getAbsolutePath());
            Apkrova();
        }
    }

    private void parengtiRedaktorių() {
        try (Reader eilučiųSkaitytuvas = new InputStreamReader(ProgramavimoDirbtuvės.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            pranešimai.load(eilučiųSkaitytuvas);
            Files.createDirectories(Aplankas);
        } catch (Exception išimtis) { throw new IllegalStateException(išimtis); }
        Langas.setTitle(Pavadinimas("workspace") + " · WorldOS " + Pavadinimas("identity"));
        Langas.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Langas.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Įvykis) {
                Sustabdyti(); foninisVykdytojas.shutdownNow(); System.exit(0);
            }
        });
        ŠALTINIS.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ŠALTINIS.setTabSize(4);
        Išvestis.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Išvestis.setEditable(false);
        JPanel Skydelis = new JPanel(new GridLayout(0, 1));
        JPanel Failas = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Failas.add(new JLabel(Pavadinimas("file"))); Failas.add(KELIAS);
        Skydelis.add(Failas);
        JPanel Įrankių_juosta = new JPanel(new FlowLayout(FlowLayout.LEADING));
        mygtukas(Įrankių_juosta, "open", () -> pasirinkite());
        mygtukas(Įrankių_juosta, "save", () -> Įrašyti());
        mygtukas(Įrankių_juosta, "compile", () -> kompiliuotiPirminįKodą(false));
        mygtukas(Įrankių_juosta, "run", () -> kompiliuotiPirminįKodą(true));
        mygtukas(Įrankių_juosta, "stop", () -> Sustabdyti());
        mygtukas(Įrankių_juosta, "terminal", () -> Terminalas());
        Skydelis.add(Įrankių_juosta);
        JPanel Nustatymai = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Nustatymai.add(new JLabel(Pavadinimas("class"))); Nustatymai.add(Pavadinimas_2);
        Nustatymai.add(new JLabel(Pavadinimas("arguments"))); Nustatymai.add(Argumentai);
        Skydelis.add(Nustatymai);
        JSplitPane padalytasSkydelis = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ŠALTINIS), new JScrollPane(Išvestis));
        padalytasSkydelis.setResizeWeight(0.72);
        Langas.add(Skydelis, BorderLayout.NORTH);
        Langas.add(padalytasSkydelis, BorderLayout.CENTER);
        Skydelis.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Pavadinimas("locale"))));
        padalytasSkydelis.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ŠALTINIS.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Išvestis.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Dydis = Toolkit.getDefaultToolkit().getScreenSize();
        Langas.setSize(Math.min(1240, Dydis.width - 40), Math.min(760, Dydis.height - 60));
        Langas.setLocationRelativeTo(null);
        Langas.setVisible(true);
        Apkrova();
        padalytasSkydelis.setDividerLocation(0.72);
        pridėtiPabaigoje("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        pridėtiPabaigoje(Pavadinimas("help") + "\n");
    }

    public static void main(String[] Argumentai) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramavimoDirbtuvės().parengtiRedaktorių());
    }
}
