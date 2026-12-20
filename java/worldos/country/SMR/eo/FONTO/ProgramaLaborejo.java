// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SMR.l_eo;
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
public final class ProgramaLaborejo {
    private final JFrame fenestro = new JFrame();
    private final JTextArea FONTO = new JTextArea();
    private final JTextArea Eligo = new JTextArea();
    private final JTextField Vojo = new JTextField("FONTO.java", 26);
    private final JTextField Nomo = new JTextField("FONTO", 15);
    private final JTextField Argumentoj = new JTextField(25);
    private final Properties mesaĝoj = new Properties();
    private final Path Dosierujo = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService fonaLaboranto = Executors.newSingleThreadExecutor();
    private volatile Process Procezo;

    private String Etikedo(String mesaĝŝlosilo) {
        return mesaĝoj.getProperty(mesaĝŝlosilo, mesaĝŝlosilo);
    }

    private void aldoniFine(String Teksto) {
        SwingUtilities.invokeLater(() -> {
            Eligo.append(Teksto);
            Eligo.setCaretPosition(Eligo.getDocument().getLength());
        });
    }

    private void eraro(Exception escepto) {
        aldoniFine(Etikedo("error") + ": " + escepto.toString() + "\n");
    }

    private void butono(JPanel Panelo, String mesaĝŝlosilo, Runnable Ago) {
        JButton butono = new JButton(Etikedo(mesaĝŝlosilo));
        butono.addActionListener(evento -> Ago.run());
        Panelo.add(butono);
    }

    private void Ŝargo() {
        try {
            FONTO.setText(Files.readString(Dosierujo.resolve(Vojo.getText()), StandardCharsets.UTF_8));
            FONTO.setCaretPosition(0);
        } catch (Exception escepto) { eraro(escepto); }
    }

    private boolean Konservi() {
        try {
            Path Dosiero = Dosierujo.resolve(Vojo.getText()).normalize();
            Files.createDirectories(Dosiero.getParent());
            Files.writeString(Dosiero, FONTO.getText(), StandardCharsets.UTF_8);
            aldoniFine(Etikedo("save") + ": " + Dosiero + "\n");
            return true;
        } catch (Exception escepto) { eraro(escepto); return false; }
    }

    private int Lanĉu(List<String> Komando) throws Exception {
        Procezo = new ProcessBuilder(Komando).directory(Dosierujo.toFile()).redirectErrorStream(true).start();
        try (BufferedReader linilegilo = new BufferedReader(new InputStreamReader(Procezo.getInputStream(), StandardCharsets.UTF_8))) {
            String Linio;
            while ((Linio = linilegilo.readLine()) != null) aldoniFine(Linio + "\n");
        }
        int elirstato = Procezo.waitFor();
        Procezo = null;
        aldoniFine(Etikedo("result") + ": " + elirstato + "\n");
        return elirstato;
    }

    private void kompiliFontkodon(boolean Ruli) {
        if (!Konservi()) return;
        String Dosiero = Dosierujo.resolve(Vojo.getText()).toString();
        String Klaso = Nomo.getText().trim();
        String Teksto = Argumentoj.getText();
        fonaLaboranto.submit(() -> {
            try {
                Files.createDirectories(Dosierujo.resolve("classes"));
                int elirstato = Lanĉu(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Dosierujo.resolve("classes").toString(), Dosiero));
                if (Ruli && elirstato == 0) {
                    List<String> Komando = new ArrayList<>(Arrays.asList("java", "-cp", Dosierujo.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klaso));
                    StreamTokenizer argumentanalizilo = new StreamTokenizer(new StringReader(Teksto));
                    argumentanalizilo.resetSyntax(); argumentanalizilo.wordChars(33, 65535); argumentanalizilo.whitespaceChars(0, 32);
                    argumentanalizilo.quoteChar('"'); argumentanalizilo.quoteChar('\'');
                    while (argumentanalizilo.nextToken() != StreamTokenizer.TT_EOF) Komando.add(argumentanalizilo.sval);
                    Lanĉu(Komando);
                }
            } catch (Exception escepto) { eraro(escepto); }
        });
    }

    private void Halti() {
        Process Nuna = Procezo;
        if (Nuna != null) {
            Nuna.descendants().forEach(ProcessHandle::destroyForcibly);
            Nuna.destroyForcibly();
        }
    }

    private void Terminalo() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Dosierujo.toFile()).start(); }
        catch (Exception escepto) { eraro(escepto); }
    }

    private void Elekti_dosieron() {
        JFileChooser dosierelektilo = new JFileChooser(Dosierujo.toFile());
        if (dosierelektilo.showOpenDialog(fenestro) == JFileChooser.APPROVE_OPTION) {
            Vojo.setText(dosierelektilo.getSelectedFile().getAbsolutePath());
            Ŝargo();
        }
    }

    private void pravaloriziRedaktilon() {
        try (Reader linilegilo = new InputStreamReader(ProgramaLaborejo.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            mesaĝoj.load(linilegilo);
            Files.createDirectories(Dosierujo);
        } catch (Exception escepto) { throw new IllegalStateException(escepto); }
        fenestro.setTitle(Etikedo("workspace") + " · WorldOS " + Etikedo("identity"));
        fenestro.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fenestro.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent evento) {
                Halti(); fonaLaboranto.shutdownNow(); System.exit(0);
            }
        });
        FONTO.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FONTO.setTabSize(4);
        Eligo.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Eligo.setEditable(false);
        JPanel Panelo = new JPanel(new GridLayout(0, 1));
        JPanel Dosiero = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Dosiero.add(new JLabel(Etikedo("file"))); Dosiero.add(Vojo);
        Panelo.add(Dosiero);
        JPanel Ilobreto = new JPanel(new FlowLayout(FlowLayout.LEADING));
        butono(Ilobreto, "open", () -> Elekti_dosieron());
        butono(Ilobreto, "save", () -> Konservi());
        butono(Ilobreto, "compile", () -> kompiliFontkodon(false));
        butono(Ilobreto, "run", () -> kompiliFontkodon(true));
        butono(Ilobreto, "stop", () -> Halti());
        butono(Ilobreto, "terminal", () -> Terminalo());
        Panelo.add(Ilobreto);
        JPanel Agordoj = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Agordoj.add(new JLabel(Etikedo("class"))); Agordoj.add(Nomo);
        Agordoj.add(new JLabel(Etikedo("arguments"))); Agordoj.add(Argumentoj);
        Panelo.add(Agordoj);
        JSplitPane dividitaPanelo = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FONTO), new JScrollPane(Eligo));
        dividitaPanelo.setResizeWeight(0.72);
        fenestro.add(Panelo, BorderLayout.NORTH);
        fenestro.add(dividitaPanelo, BorderLayout.CENTER);
        Panelo.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etikedo("locale"))));
        dividitaPanelo.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FONTO.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Eligo.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Amplekso = Toolkit.getDefaultToolkit().getScreenSize();
        fenestro.setSize(Math.min(1240, Amplekso.width - 40), Math.min(760, Amplekso.height - 60));
        fenestro.setLocationRelativeTo(null);
        fenestro.setVisible(true);
        Ŝargo();
        dividitaPanelo.setDividerLocation(0.72);
        aldoniFine("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        aldoniFine(Etikedo("help") + "\n");
    }

    public static void main(String[] Argumentoj) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ProgramaLaborejo().pravaloriziRedaktilon());
    }
}
