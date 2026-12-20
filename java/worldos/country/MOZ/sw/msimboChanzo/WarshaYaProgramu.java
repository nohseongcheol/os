// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MOZ.l_sw;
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
public final class WarshaYaProgramu {
    private final JFrame dirisha = new JFrame();
    private final JTextArea msimboChanzo = new JTextArea();
    private final JTextArea matokeoYaProgramu = new JTextArea();
    private final JTextField njia = new JTextField("msimboChanzo.java", 26);
    private final JTextField Jina = new JTextField("msimboChanzo", 15);
    private final JTextField hojaZaAmri = new JTextField(25);
    private final Properties jumbe = new Properties();
    private final Path saraka = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService mtekelezajiWaUsuli = Executors.newSingleThreadExecutor();
    private volatile Process Mchakato;

    private String pataLebo(String ufunguoWaUjumbe) {
        return jumbe.getProperty(ufunguoWaUjumbe, ufunguoWaUjumbe);
    }

    private void ongezaMwishoni(String matini) {
        SwingUtilities.invokeLater(() -> {
            matokeoYaProgramu.append(matini);
            matokeoYaProgramu.setCaretPosition(matokeoYaProgramu.getDocument().getLength());
        });
    }

    private void kosa(Exception vighairi) {
        ongezaMwishoni(pataLebo("error") + ": " + vighairi.toString() + "\n");
    }

    private void kitufe(JPanel paneli, String ufunguoWaUjumbe, Runnable kitendo) {
        JButton kitufe = new JButton(pataLebo(ufunguoWaUjumbe));
        kitufe.addActionListener(tukio -> kitendo.run());
        paneli.add(kitufe);
    }

    private void pakiaMsimbo() {
        try {
            msimboChanzo.setText(Files.readString(saraka.resolve(njia.getText()), StandardCharsets.UTF_8));
            msimboChanzo.setCaretPosition(0);
        } catch (Exception vighairi) { kosa(vighairi); }
    }

    private boolean Hifadhi_mabadiliko() {
        try {
            Path faili = saraka.resolve(njia.getText()).normalize();
            Files.createDirectories(faili.getParent());
            Files.writeString(faili, msimboChanzo.getText(), StandardCharsets.UTF_8);
            ongezaMwishoni(pataLebo("save") + ": " + faili + "\n");
            return true;
        } catch (Exception vighairi) { kosa(vighairi); return false; }
    }

    private int tekelezaAmri(List<String> amri) throws Exception {
        Mchakato = new ProcessBuilder(amri).directory(saraka.toFile()).redirectErrorStream(true).start();
        try (BufferedReader kisomaMistari = new BufferedReader(new InputStreamReader(Mchakato.getInputStream(), StandardCharsets.UTF_8))) {
            String mstari;
            while ((mstari = kisomaMistari.readLine()) != null) ongezaMwishoni(mstari + "\n");
        }
        int haliYaKutoka = Mchakato.waitFor();
        Mchakato = null;
        ongezaMwishoni(pataLebo("result") + ": " + haliYaKutoka + "\n");
        return haliYaKutoka;
    }

    private void tafsiriMsimboKuwaMsimboBaiti(boolean endesha) {
        if (!Hifadhi_mabadiliko()) return;
        String faili = saraka.resolve(njia.getText()).toString();
        String jinaLaDarasa = Jina.getText().trim();
        String matini = hojaZaAmri.getText();
        mtekelezajiWaUsuli.submit(() -> {
            try {
                Files.createDirectories(saraka.resolve("classes"));
                int haliYaKutoka = tekelezaAmri(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", saraka.resolve("classes").toString(), faili));
                if (endesha && haliYaKutoka == 0) {
                    List<String> amri = new ArrayList<>(Arrays.asList("java", "-cp", saraka.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", jinaLaDarasa));
                    StreamTokenizer kichanganuzi = new StreamTokenizer(new StringReader(matini));
                    kichanganuzi.resetSyntax(); kichanganuzi.wordChars(33, 65535); kichanganuzi.whitespaceChars(0, 32);
                    kichanganuzi.quoteChar('"'); kichanganuzi.quoteChar('\'');
                    while (kichanganuzi.nextToken() != StreamTokenizer.TT_EOF) amri.add(kichanganuzi.sval);
                    tekelezaAmri(amri);
                }
            } catch (Exception vighairi) { kosa(vighairi); }
        });
    }

    private void sitishaMchakato() {
        Process mchakatoWaSasa = Mchakato;
        if (mchakatoWaSasa != null) {
            mchakatoWaSasa.descendants().forEach(ProcessHandle::destroyForcibly);
            mchakatoWaSasa.destroyForcibly();
        }
    }

    private void terminali() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(saraka.toFile()).start(); }
        catch (Exception vighairi) { kosa(vighairi); }
    }

    private void chaguaFaili() {
        JFileChooser kichaguaFaili = new JFileChooser(saraka.toFile());
        if (kichaguaFaili.showOpenDialog(dirisha) == JFileChooser.APPROVE_OPTION) {
            njia.setText(kichaguaFaili.getSelectedFile().getAbsolutePath());
            pakiaMsimbo();
        }
    }

    private void anzilisha() {
        try (Reader kisomaMistari = new InputStreamReader(WarshaYaProgramu.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            jumbe.load(kisomaMistari);
            Files.createDirectories(saraka);
        } catch (Exception vighairi) { throw new IllegalStateException(vighairi); }
        dirisha.setTitle(pataLebo("workspace") + " · WorldOS " + pataLebo("identity"));
        dirisha.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        dirisha.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent tukio) {
                sitishaMchakato(); mtekelezajiWaUsuli.shutdownNow(); System.exit(0);
            }
        });
        msimboChanzo.setFont(new Font("Monospaced", Font.PLAIN, 17));
        msimboChanzo.setTabSize(4);
        matokeoYaProgramu.setFont(new Font("Monospaced", Font.PLAIN, 14));
        matokeoYaProgramu.setEditable(false);
        JPanel paneli = new JPanel(new GridLayout(0, 1));
        JPanel faili = new JPanel(new FlowLayout(FlowLayout.LEADING));
        faili.add(new JLabel(pataLebo("file"))); faili.add(njia);
        paneli.add(faili);
        JPanel Mwambaa_zana_wa_kuhariri = new JPanel(new FlowLayout(FlowLayout.LEADING));
        kitufe(Mwambaa_zana_wa_kuhariri, "open", () -> chaguaFaili());
        kitufe(Mwambaa_zana_wa_kuhariri, "save", () -> Hifadhi_mabadiliko());
        kitufe(Mwambaa_zana_wa_kuhariri, "compile", () -> tafsiriMsimboKuwaMsimboBaiti(false));
        kitufe(Mwambaa_zana_wa_kuhariri, "run", () -> tafsiriMsimboKuwaMsimboBaiti(true));
        kitufe(Mwambaa_zana_wa_kuhariri, "stop", () -> sitishaMchakato());
        kitufe(Mwambaa_zana_wa_kuhariri, "terminal", () -> terminali());
        paneli.add(Mwambaa_zana_wa_kuhariri);
        JPanel Mipangilio = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Mipangilio.add(new JLabel(pataLebo("class"))); Mipangilio.add(Jina);
        Mipangilio.add(new JLabel(pataLebo("arguments"))); Mipangilio.add(hojaZaAmri);
        paneli.add(Mipangilio);
        JSplitPane kigawanyaDirisha = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(msimboChanzo), new JScrollPane(matokeoYaProgramu));
        kigawanyaDirisha.setResizeWeight(0.72);
        dirisha.add(paneli, BorderLayout.NORTH);
        dirisha.add(kigawanyaDirisha, BorderLayout.CENTER);
        paneli.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(pataLebo("locale"))));
        kigawanyaDirisha.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        msimboChanzo.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        matokeoYaProgramu.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Ukubwa = Toolkit.getDefaultToolkit().getScreenSize();
        dirisha.setSize(Math.min(1240, Ukubwa.width - 40), Math.min(760, Ukubwa.height - 60));
        dirisha.setLocationRelativeTo(null);
        dirisha.setVisible(true);
        pakiaMsimbo();
        kigawanyaDirisha.setDividerLocation(0.72);
        ongezaMwishoni("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ongezaMwishoni(pataLebo("help") + "\n");
    }

    public static void main(String[] hojaZaAmri) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new WarshaYaProgramu().anzilisha());
    }
}
