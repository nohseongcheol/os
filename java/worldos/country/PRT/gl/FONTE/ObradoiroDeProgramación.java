// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PRT.l_gl;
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
public final class ObradoiroDeProgramación {
    private final JFrame Xanela = new JFrame();
    private final JTextArea FONTE = new JTextArea();
    private final JTextArea Saída = new JTextArea();
    private final JTextField CAMIÑO = new JTextField("FONTE.java", 26);
    private final JTextField Nome = new JTextField("FONTE", 15);
    private final JTextField Argumentos = new JTextField(25);
    private final Properties mensaxes = new Properties();
    private final Path Directorio = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService traballadorEnSegundoPlano = Executors.newSingleThreadExecutor();
    private volatile Process Proceso;

    private String Etiqueta(String Chave) {
        return mensaxes.getProperty(Chave, Chave);
    }

    private void engadirAoFinal(String Texto) {
        SwingUtilities.invokeLater(() -> {
            Saída.append(Texto);
            Saída.setCaretPosition(Saída.getDocument().getLength());
        });
    }

    private void ERRO(Exception excepción) {
        engadirAoFinal(Etiqueta("error") + ": " + excepción.toString() + "\n");
    }

    private void botón(JPanel panelDeEdición, String Chave, Runnable Acción) {
        JButton botón = new JButton(Etiqueta(Chave));
        botón.addActionListener(Evento -> Acción.run());
        panelDeEdición.add(botón);
    }

    private void Carga() {
        try {
            FONTE.setText(Files.readString(Directorio.resolve(CAMIÑO.getText()), StandardCharsets.UTF_8));
            FONTE.setCaretPosition(0);
        } catch (Exception excepción) { ERRO(excepción); }
    }

    private boolean Gardar() {
        try {
            Path Ficheiro = Directorio.resolve(CAMIÑO.getText()).normalize();
            Files.createDirectories(Ficheiro.getParent());
            Files.writeString(Ficheiro, FONTE.getText(), StandardCharsets.UTF_8);
            engadirAoFinal(Etiqueta("save") + ": " + Ficheiro + "\n");
            return true;
        } catch (Exception excepción) { ERRO(excepción); return false; }
    }

    private int Executar(List<String> Orde) throws Exception {
        Proceso = new ProcessBuilder(Orde).directory(Directorio.toFile()).redirectErrorStream(true).start();
        try (BufferedReader lectorDeLiñas = new BufferedReader(new InputStreamReader(Proceso.getInputStream(), StandardCharsets.UTF_8))) {
            String Liña;
            while ((Liña = lectorDeLiñas.readLine()) != null) engadirAoFinal(Liña + "\n");
        }
        int RESULTANTE = Proceso.waitFor();
        Proceso = null;
        engadirAoFinal(Etiqueta("result") + ": " + RESULTANTE + "\n");
        return RESULTANTE;
    }

    private void compilarCódigoFonte(boolean Executar_2) {
        if (!Gardar()) return;
        String Ficheiro = Directorio.resolve(CAMIÑO.getText()).toString();
        String Clase = Nome.getText().trim();
        String Texto = Argumentos.getText();
        traballadorEnSegundoPlano.submit(() -> {
            try {
                Files.createDirectories(Directorio.resolve("classes"));
                int RESULTANTE = Executar(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Directorio.resolve("classes").toString(), Ficheiro));
                if (Executar_2 && RESULTANTE == 0) {
                    List<String> Orde = new ArrayList<>(Arrays.asList("java", "-cp", Directorio.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Clase));
                    StreamTokenizer analizador = new StreamTokenizer(new StringReader(Texto));
                    analizador.resetSyntax(); analizador.wordChars(33, 65535); analizador.whitespaceChars(0, 32);
                    analizador.quoteChar('"'); analizador.quoteChar('\'');
                    while (analizador.nextToken() != StreamTokenizer.TT_EOF) Orde.add(analizador.sval);
                    Executar(Orde);
                }
            } catch (Exception excepción) { ERRO(excepción); }
        });
    }

    private void Deter() {
        Process Actual = Proceso;
        if (Actual != null) {
            Actual.descendants().forEach(ProcessHandle::destroyForcibly);
            Actual.destroyForcibly();
        }
    }

    private void terminalDeOrdes() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Directorio.toFile()).start(); }
        catch (Exception excepción) { ERRO(excepción); }
    }

    private void escoller() {
        JFileChooser selectorDeFicheiros = new JFileChooser(Directorio.toFile());
        if (selectorDeFicheiros.showOpenDialog(Xanela) == JFileChooser.APPROVE_OPTION) {
            CAMIÑO.setText(selectorDeFicheiros.getSelectedFile().getAbsolutePath());
            Carga();
        }
    }

    private void iniciar() {
        try (Reader lectorDeLiñas = new InputStreamReader(ObradoiroDeProgramación.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            mensaxes.load(lectorDeLiñas);
            Files.createDirectories(Directorio);
        } catch (Exception excepción) { throw new IllegalStateException(excepción); }
        Xanela.setTitle(Etiqueta("workspace") + " · WorldOS " + Etiqueta("identity"));
        Xanela.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Xanela.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Evento) {
                Deter(); traballadorEnSegundoPlano.shutdownNow(); System.exit(0);
            }
        });
        FONTE.setFont(new Font("Monospaced", Font.PLAIN, 17));
        FONTE.setTabSize(4);
        Saída.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Saída.setEditable(false);
        JPanel panelDeEdición = new JPanel(new GridLayout(0, 1));
        JPanel Ficheiro = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ficheiro.add(new JLabel(Etiqueta("file"))); Ficheiro.add(CAMIÑO);
        panelDeEdición.add(Ficheiro);
        JPanel Barra_de_ferramentas = new JPanel(new FlowLayout(FlowLayout.LEADING));
        botón(Barra_de_ferramentas, "open", () -> escoller());
        botón(Barra_de_ferramentas, "save", () -> Gardar());
        botón(Barra_de_ferramentas, "compile", () -> compilarCódigoFonte(false));
        botón(Barra_de_ferramentas, "run", () -> compilarCódigoFonte(true));
        botón(Barra_de_ferramentas, "stop", () -> Deter());
        botón(Barra_de_ferramentas, "terminal", () -> terminalDeOrdes());
        panelDeEdición.add(Barra_de_ferramentas);
        JPanel Configuración = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Configuración.add(new JLabel(Etiqueta("class"))); Configuración.add(Nome);
        Configuración.add(new JLabel(Etiqueta("arguments"))); Configuración.add(Argumentos);
        panelDeEdición.add(Configuración);
        JSplitPane panelDividido = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FONTE), new JScrollPane(Saída));
        panelDividido.setResizeWeight(0.72);
        Xanela.add(panelDeEdición, BorderLayout.NORTH);
        Xanela.add(panelDividido, BorderLayout.CENTER);
        panelDeEdición.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiqueta("locale"))));
        panelDividido.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        FONTE.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Saída.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Tamaño = Toolkit.getDefaultToolkit().getScreenSize();
        Xanela.setSize(Math.min(1240, Tamaño.width - 40), Math.min(760, Tamaño.height - 60));
        Xanela.setLocationRelativeTo(null);
        Xanela.setVisible(true);
        Carga();
        panelDividido.setDividerLocation(0.72);
        engadirAoFinal("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        engadirAoFinal(Etiqueta("help") + "\n");
    }

    public static void main(String[] Argumentos) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ObradoiroDeProgramación().iniciar());
    }
}
