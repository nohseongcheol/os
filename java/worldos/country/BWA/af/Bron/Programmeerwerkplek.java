// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BWA.l_af;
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
public final class Programmeerwerkplek {
    private final JFrame venster = new JFrame();
    private final JTextArea Bron = new JTextArea();
    private final JTextArea Afvoer = new JTextArea();
    private final JTextField Pad = new JTextField("Bron.java", 26);
    private final JTextField Naam = new JTextField("Bron", 15);
    private final JTextField opdragargumente = new JTextField(25);
    private final Properties boodskappe = new Properties();
    private final Path Gids = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService agtergrondwerker = Executors.newSingleThreadExecutor();
    private volatile Process Proses;

    private String etiket(String boodskapsleutel) {
        return boodskappe.getProperty(boodskapsleutel, boodskapsleutel);
    }

    private void voegAgteraan(String Teks) {
        SwingUtilities.invokeLater(() -> {
            Afvoer.append(Teks);
            Afvoer.setCaretPosition(Afvoer.getDocument().getLength());
        });
    }

    private void Fout(Exception uitsondering) {
        voegAgteraan(etiket("error") + ": " + uitsondering.toString() + "\n");
    }

    private void knoppie(JPanel Paneel, String boodskapsleutel, Runnable Aksie) {
        JButton knoppie = new JButton(etiket(boodskapsleutel));
        knoppie.addActionListener(gebeurtenis -> Aksie.run());
        Paneel.add(knoppie);
    }

    private void Lading() {
        try {
            Bron.setText(Files.readString(Gids.resolve(Pad.getText()), StandardCharsets.UTF_8));
            Bron.setCaretPosition(0);
        } catch (Exception uitsondering) { Fout(uitsondering); }
    }

    private boolean Stoor() {
        try {
            Path Lêer = Gids.resolve(Pad.getText()).normalize();
            Files.createDirectories(Lêer.getParent());
            Files.writeString(Lêer, Bron.getText(), StandardCharsets.UTF_8);
            voegAgteraan(etiket("save") + ": " + Lêer + "\n");
            return true;
        } catch (Exception uitsondering) { Fout(uitsondering); return false; }
    }

    private int Voer_uit(List<String> Opdrag) throws Exception {
        Proses = new ProcessBuilder(Opdrag).directory(Gids.toFile()).redirectErrorStream(true).start();
        try (BufferedReader reëlleser = new BufferedReader(new InputStreamReader(Proses.getInputStream(), StandardCharsets.UTF_8))) {
            String teksreël;
            while ((teksreël = reëlleser.readLine()) != null) voegAgteraan(teksreël + "\n");
        }
        int uitgangstatus = Proses.waitFor();
        Proses = null;
        voegAgteraan(etiket("result") + ": " + uitgangstatus + "\n");
        return uitgangstatus;
    }

    private void kompileerBronkode(boolean Loop) {
        if (!Stoor()) return;
        String Lêer = Gids.resolve(Pad.getText()).toString();
        String Klas = Naam.getText().trim();
        String Teks = opdragargumente.getText();
        agtergrondwerker.submit(() -> {
            try {
                Files.createDirectories(Gids.resolve("classes"));
                int uitgangstatus = Voer_uit(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Gids.resolve("classes").toString(), Lêer));
                if (Loop && uitgangstatus == 0) {
                    List<String> Opdrag = new ArrayList<>(Arrays.asList("java", "-cp", Gids.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Klas));
                    StreamTokenizer ontleder = new StreamTokenizer(new StringReader(Teks));
                    ontleder.resetSyntax(); ontleder.wordChars(33, 65535); ontleder.whitespaceChars(0, 32);
                    ontleder.quoteChar('"'); ontleder.quoteChar('\'');
                    while (ontleder.nextToken() != StreamTokenizer.TT_EOF) Opdrag.add(ontleder.sval);
                    Voer_uit(Opdrag);
                }
            } catch (Exception uitsondering) { Fout(uitsondering); }
        });
    }

    private void stopProses() {
        Process huidigeProses = Proses;
        if (huidigeProses != null) {
            huidigeProses.descendants().forEach(ProcessHandle::destroyForcibly);
            huidigeProses.destroyForcibly();
        }
    }

    private void Terminaal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Gids.toFile()).start(); }
        catch (Exception uitsondering) { Fout(uitsondering); }
    }

    private void Kies_n_lêer() {
        JFileChooser lêerkieser = new JFileChooser(Gids.toFile());
        if (lêerkieser.showOpenDialog(venster) == JFileChooser.APPROVE_OPTION) {
            Pad.setText(lêerkieser.getSelectedFile().getAbsolutePath());
            Lading();
        }
    }

    private void inisialiseer() {
        try (Reader reëlleser = new InputStreamReader(Programmeerwerkplek.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            boodskappe.load(reëlleser);
            Files.createDirectories(Gids);
        } catch (Exception uitsondering) { throw new IllegalStateException(uitsondering); }
        venster.setTitle(etiket("workspace") + " · WorldOS " + etiket("identity"));
        venster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        venster.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent gebeurtenis) {
                stopProses(); agtergrondwerker.shutdownNow(); System.exit(0);
            }
        });
        Bron.setFont(new Font("Monospaced", Font.PLAIN, 17));
        Bron.setTabSize(4);
        Afvoer.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Afvoer.setEditable(false);
        JPanel Paneel = new JPanel(new GridLayout(0, 1));
        JPanel Lêer = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Lêer.add(new JLabel(etiket("file"))); Lêer.add(Pad);
        Paneel.add(Lêer);
        JPanel Nutsbalk = new JPanel(new FlowLayout(FlowLayout.LEADING));
        knoppie(Nutsbalk, "open", () -> Kies_n_lêer());
        knoppie(Nutsbalk, "save", () -> Stoor());
        knoppie(Nutsbalk, "compile", () -> kompileerBronkode(false));
        knoppie(Nutsbalk, "run", () -> kompileerBronkode(true));
        knoppie(Nutsbalk, "stop", () -> stopProses());
        knoppie(Nutsbalk, "terminal", () -> Terminaal());
        Paneel.add(Nutsbalk);
        JPanel Instellings = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Instellings.add(new JLabel(etiket("class"))); Instellings.add(Naam);
        Instellings.add(new JLabel(etiket("arguments"))); Instellings.add(opdragargumente);
        Paneel.add(Instellings);
        JSplitPane verdeelvenster = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Bron), new JScrollPane(Afvoer));
        verdeelvenster.setResizeWeight(0.72);
        venster.add(Paneel, BorderLayout.NORTH);
        venster.add(verdeelvenster, BorderLayout.CENTER);
        Paneel.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(etiket("locale"))));
        verdeelvenster.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        Bron.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Afvoer.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Grootte = Toolkit.getDefaultToolkit().getScreenSize();
        venster.setSize(Math.min(1240, Grootte.width - 40), Math.min(760, Grootte.height - 60));
        venster.setLocationRelativeTo(null);
        venster.setVisible(true);
        Lading();
        verdeelvenster.setDividerLocation(0.72);
        voegAgteraan("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        voegAgteraan(etiket("help") + "\n");
    }

    public static void main(String[] opdragargumente) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new Programmeerwerkplek().inisialiseer());
    }
}
