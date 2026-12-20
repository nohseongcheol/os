// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ITA.l_ca;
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
public final class TallerDeProgramació {
    private final JFrame Finestra = new JFrame();
    private final JTextArea FONT = new JTextArea();
    private final JTextArea Sortida = new JTextArea();
    private final JTextField Camí = new JTextField("FONT.java", 26);
    private final JTextField Nom = new JTextField("FONT", 15);
    private final JTextField argumentsDeLaComanda = new JTextField(25);
    private final Properties missatges = new Properties();
    private final Path Directori = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService treballadorEnSegonPla = Executors.newSingleThreadExecutor();
    private volatile Process Procés;

    private String Etiqueta(String Clau) {
        return missatges.getProperty(Clau, Clau);
    }

    private void afegirAlFinal(String textEscrit) {
        SwingUtilities.invokeLater(() -> {
            Sortida.append(textEscrit);
            Sortida.setCaretPosition(Sortida.getDocument().getLength());
        });
    }

    private void s_ha_produït_un_error(Exception excepció) {
        afegirAlFinal(Etiqueta("error") + ": " + excepció.toString() + "\n");
    }

    private void Botó(JPanel Quadre, String Clau, Runnable Acció) {
        JButton Botó = new JButton(Etiqueta(Clau));
        Botó.addActionListener(Esdeveniment -> Acció.run());
        Quadre.add(Botó);
    }

    private void Càrrega() {
        try {
            FONT.setText(Files.readString(Directori.resolve(Camí.getText()), StandardCharsets.UTF_8));
            FONT.setCaretPosition(0);
        } catch (Exception excepció) { s_ha_produït_un_error(excepció); }
    }

    private boolean Desa() {
        try {
            Path Fitxer = Directori.resolve(Camí.getText()).normalize();
            Files.createDirectories(Fitxer.getParent());
            Files.writeString(Fitxer, FONT.getText(), StandardCharsets.UTF_8);
            afegirAlFinal(Etiqueta("save") + ": " + Fitxer + "\n");
            return true;
        } catch (Exception excepció) { s_ha_produït_un_error(excepció); return false; }
    }

    private int Executa(List<String> Ordre) throws Exception {
        Procés = new ProcessBuilder(Ordre).directory(Directori.toFile()).redirectErrorStream(true).start();
        try (BufferedReader lectorDeLínies = new BufferedReader(new InputStreamReader(Procés.getInputStream(), StandardCharsets.UTF_8))) {
            String línia;
            while ((línia = lectorDeLínies.readLine()) != null) afegirAlFinal(línia + "\n");
        }
        int RESULTAT = Procés.waitFor();
        Procés = null;
        afegirAlFinal(Etiqueta("result") + ": " + RESULTAT + "\n");
        return RESULTAT;
    }

    private void compilarCodiFont(boolean Executa_2) {
        if (!Desa()) return;
        String Fitxer = Directori.resolve(Camí.getText()).toString();
        String Classe = Nom.getText().trim();
        String textEscrit = argumentsDeLaComanda.getText();
        treballadorEnSegonPla.submit(() -> {
            try {
                Files.createDirectories(Directori.resolve("classes"));
                int RESULTAT = Executa(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Directori.resolve("classes").toString(), Fitxer));
                if (Executa_2 && RESULTAT == 0) {
                    List<String> Ordre = new ArrayList<>(Arrays.asList("java", "-cp", Directori.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Classe));
                    StreamTokenizer analitzador = new StreamTokenizer(new StringReader(textEscrit));
                    analitzador.resetSyntax(); analitzador.wordChars(33, 65535); analitzador.whitespaceChars(0, 32);
                    analitzador.quoteChar('"'); analitzador.quoteChar('\'');
                    while (analitzador.nextToken() != StreamTokenizer.TT_EOF) Ordre.add(analitzador.sval);
                    Executa(Ordre);
                }
            } catch (Exception excepció) { s_ha_produït_un_error(excepció); }
        });
    }

    private void Atura() {
        Process Actual = Procés;
        if (Actual != null) {
            Actual.descendants().forEach(ProcessHandle::destroyForcibly);
            Actual.destroyForcibly();
        }
    }

    private void terminalDeComandes() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Directori.toFile()).start(); }
        catch (Exception excepció) { s_ha_produït_un_error(excepció); }
    }

    private void escull() {
        JFileChooser selectorDeFitxers = new JFileChooser(Directori.toFile());
        if (selectorDeFitxers.showOpenDialog(Finestra) == JFileChooser.APPROVE_OPTION) {
            Camí.setText(selectorDeFitxers.getSelectedFile().getAbsolutePath());
            Càrrega();
        }
    }

    private void inicialitzar() {
        try (Reader lectorDeLínies = new InputStreamReader(TallerDeProgramació.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            missatges.load(lectorDeLínies);
            Files.createDirectories(Directori);
        } catch (Exception excepció) { throw new IllegalStateException(excepció); }
        Finestra.setTitle(Etiqueta("workspace") + " · WorldOS " + Etiqueta("identity"));
        Finestra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Finestra.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Esdeveniment) {
                Atura(); treballadorEnSegonPla.shutdownNow(); System.exit(0);
            }
        });
        FONT.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FONT.setTabSize(4);
        Sortida.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Sortida.setEditable(false);
        JPanel Quadre = new JPanel(new GridLayout(0, 1));
        JPanel Fitxer = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fitxer.add(new JLabel(Etiqueta("file"))); Fitxer.add(Camí);
        Quadre.add(Fitxer);
        JPanel Barra_d_eines = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Botó(Barra_d_eines, "open", () -> escull());
        Botó(Barra_d_eines, "save", () -> Desa());
        Botó(Barra_d_eines, "compile", () -> compilarCodiFont(false));
        Botó(Barra_d_eines, "run", () -> compilarCodiFont(true));
        Botó(Barra_d_eines, "stop", () -> Atura());
        Botó(Barra_d_eines, "terminal", () -> terminalDeComandes());
        Quadre.add(Barra_d_eines);
        JPanel Ajusts = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ajusts.add(new JLabel(Etiqueta("class"))); Ajusts.add(Nom);
        Ajusts.add(new JLabel(Etiqueta("arguments"))); Ajusts.add(argumentsDeLaComanda);
        Quadre.add(Ajusts);
        JSplitPane panellDividit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FONT), new JScrollPane(Sortida));
        panellDividit.setResizeWeight(0.72);
        Finestra.add(Quadre, BorderLayout.NORTH);
        Finestra.add(panellDividit, BorderLayout.CENTER);
        Quadre.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiqueta("locale"))));
        panellDividit.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FONT.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Sortida.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Mida = Toolkit.getDefaultToolkit().getScreenSize();
        Finestra.setSize(Math.min(1240, Mida.width - 40), Math.min(760, Mida.height - 60));
        Finestra.setLocationRelativeTo(null);
        Finestra.setVisible(true);
        Càrrega();
        panellDividit.setDividerLocation(0.72);
        afegirAlFinal("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        afegirAlFinal(Etiqueta("help") + "\n");
    }

    public static void main(String[] argumentsDeLaComanda) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new TallerDeProgramació().inicialitzar());
    }
}
