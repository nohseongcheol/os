// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.TUR.l_az;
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
public final class İnteqrasiya_olunmuş_inkişaf_mühiti {
    private final JFrame pəncərə = new JFrame();
    private final JTextArea QAYNAQ = new JTextArea();
    private final JTextArea proqramÇıxışı = new JTextArea();
    private final JTextField Cığır = new JTextField("QAYNAQ.java", 26);
    private final JTextField Ad = new JTextField("QAYNAQ", 15);
    private final JTextField proqramArqumentləri = new JTextField(25);
    private final Properties Sistem_məlumatları = new Properties();
    private final Path Cərgə = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService işçiAxın = Executors.newSingleThreadExecutor();
    private volatile Process Proses;

    private String Etiket(String Açar) {
        return Sistem_məlumatları.getProperty(Açar, Açar);
    }

    private void çıxışaƏlavəEt(String Mətn) {
        SwingUtilities.invokeLater(() -> {
            proqramÇıxışı.append(Mətn);
            proqramÇıxışı.setCaretPosition(proqramÇıxışı.getDocument().getLength());
        });
    }

    private void XƏTA(Exception istisna) {
        çıxışaƏlavəEt(Etiket("error") + ": " + istisna.toString() + "\n");
    }

    private void idarəetməDüyməsi(JPanel idarəetməPaneli, String Açar, Runnable Gedişat) {
        JButton idarəetməDüyməsi = new JButton(Etiket(Açar));
        idarəetməDüyməsi.addActionListener(interfeysHadisəsi -> Gedişat.run());
        idarəetməPaneli.add(idarəetməDüyməsi);
    }

    private void Yük() {
        try {
            QAYNAQ.setText(Files.readString(Cərgə.resolve(Cığır.getText()), StandardCharsets.UTF_8));
            QAYNAQ.setCaretPosition(0);
        } catch (Exception istisna) { XƏTA(istisna); }
    }

    private boolean Qeyd_Et() {
        try {
            Path FAYL = Cərgə.resolve(Cığır.getText()).normalize();
            Files.createDirectories(FAYL.getParent());
            Files.writeString(FAYL, QAYNAQ.getText(), StandardCharsets.UTF_8);
            çıxışaƏlavəEt(Etiket("save") + ": " + FAYL + "\n");
            return true;
        } catch (Exception istisna) { XƏTA(istisna); return false; }
    }

    private int prosesiİcraEt(List<String> Əmr) throws Exception {
        Proses = new ProcessBuilder(Əmr).directory(Cərgə.toFile()).redirectErrorStream(true).start();
        try (BufferedReader simvolOxuyucusu = new BufferedReader(new InputStreamReader(Proses.getInputStream(), StandardCharsets.UTF_8))) {
            String Giriş;
            while ((Giriş = simvolOxuyucusu.readLine()) != null) çıxışaƏlavəEt(Giriş + "\n");
        }
        int çıxışKodu = Proses.waitFor();
        Proses = null;
        çıxışaƏlavəEt(Etiket("result") + ": " + çıxışKodu + "\n");
        return çıxışKodu;
    }

    private void mənbəKoduKompilyasiyaEt(boolean İcra_Et) {
        if (!Qeyd_Et()) return;
        String FAYL = Cərgə.resolve(Cığır.getText()).toString();
        String Sinif = Ad.getText().trim();
        String Mətn = proqramArqumentləri.getText();
        işçiAxın.submit(() -> {
            try {
                Files.createDirectories(Cərgə.resolve("classes"));
                int çıxışKodu = prosesiİcraEt(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Cərgə.resolve("classes").toString(), FAYL));
                if (İcra_Et && çıxışKodu == 0) {
                    List<String> Əmr = new ArrayList<>(Arrays.asList("java", "-cp", Cərgə.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Sinif));
                    StreamTokenizer arqumentTəhlilçisi = new StreamTokenizer(new StringReader(Mətn));
                    arqumentTəhlilçisi.resetSyntax(); arqumentTəhlilçisi.wordChars(33, 65535); arqumentTəhlilçisi.whitespaceChars(0, 32);
                    arqumentTəhlilçisi.quoteChar('"'); arqumentTəhlilçisi.quoteChar('\'');
                    while (arqumentTəhlilçisi.nextToken() != StreamTokenizer.TT_EOF) Əmr.add(arqumentTəhlilçisi.sval);
                    prosesiİcraEt(Əmr);
                }
            } catch (Exception istisna) { XƏTA(istisna); }
        });
    }

    private void Dayan() {
        Process cariProses = Proses;
        if (cariProses != null) {
            cariProses.descendants().forEach(ProcessHandle::destroyForcibly);
            cariProses.destroyForcibly();
        }
    }

    private void əmrTerminalı() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Cərgə.toFile()).start(); }
        catch (Exception istisna) { XƏTA(istisna); }
    }

    private void Fayl_seç() {
        JFileChooser faylSeçimiPəncərəsi = new JFileChooser(Cərgə.toFile());
        if (faylSeçimiPəncərəsi.showOpenDialog(pəncərə) == JFileChooser.APPROVE_OPTION) {
            Cığır.setText(faylSeçimiPəncərəsi.getSelectedFile().getAbsolutePath());
            Yük();
        }
    }

    private void işSahəsiniHazırla() {
        try (Reader simvolOxuyucusu = new InputStreamReader(İnteqrasiya_olunmuş_inkişaf_mühiti.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            Sistem_məlumatları.load(simvolOxuyucusu);
            Files.createDirectories(Cərgə);
        } catch (Exception istisna) { throw new IllegalStateException(istisna); }
        pəncərə.setTitle(Etiket("workspace") + " · WorldOS " + Etiket("identity"));
        pəncərə.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        pəncərə.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent interfeysHadisəsi) {
                Dayan(); işçiAxın.shutdownNow(); System.exit(0);
            }
        });
        QAYNAQ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        QAYNAQ.setTabSize(4);
        proqramÇıxışı.setFont(new Font("Monospaced", Font.PLAIN, 14));
        proqramÇıxışı.setEditable(false);
        JPanel idarəetməPaneli = new JPanel(new GridLayout(0, 1));
        JPanel FAYL = new JPanel(new FlowLayout(FlowLayout.LEADING));
        FAYL.add(new JLabel(Etiket("file"))); FAYL.add(Cığır);
        idarəetməPaneli.add(FAYL);
        JPanel Vasitə_Çubuğu = new JPanel(new FlowLayout(FlowLayout.LEADING));
        idarəetməDüyməsi(Vasitə_Çubuğu, "open", () -> Fayl_seç());
        idarəetməDüyməsi(Vasitə_Çubuğu, "save", () -> Qeyd_Et());
        idarəetməDüyməsi(Vasitə_Çubuğu, "compile", () -> mənbəKoduKompilyasiyaEt(false));
        idarəetməDüyməsi(Vasitə_Çubuğu, "run", () -> mənbəKoduKompilyasiyaEt(true));
        idarəetməDüyməsi(Vasitə_Çubuğu, "stop", () -> Dayan());
        idarəetməDüyməsi(Vasitə_Çubuğu, "terminal", () -> əmrTerminalı());
        idarəetməPaneli.add(Vasitə_Çubuğu);
        JPanel Sazlama = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Sazlama.add(new JLabel(Etiket("class"))); Sazlama.add(Ad);
        Sazlama.add(new JLabel(Etiket("arguments"))); Sazlama.add(proqramArqumentləri);
        idarəetməPaneli.add(Sazlama);
        JSplitPane bölünmüşGörünüş = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(QAYNAQ), new JScrollPane(proqramÇıxışı));
        bölünmüşGörünüş.setResizeWeight(0.72);
        pəncərə.add(idarəetməPaneli, BorderLayout.NORTH);
        pəncərə.add(bölünmüşGörünüş, BorderLayout.CENTER);
        idarəetməPaneli.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Etiket("locale"))));
        bölünmüşGörünüş.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        QAYNAQ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        proqramÇıxışı.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Böyüklük = Toolkit.getDefaultToolkit().getScreenSize();
        pəncərə.setSize(Math.min(1240, Böyüklük.width - 40), Math.min(760, Böyüklük.height - 60));
        pəncərə.setLocationRelativeTo(null);
        pəncərə.setVisible(true);
        Yük();
        bölünmüşGörünüş.setDividerLocation(0.72);
        çıxışaƏlavəEt("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        çıxışaƏlavəEt(Etiket("help") + "\n");
    }

    public static void main(String[] proqramArqumentləri) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new İnteqrasiya_olunmuş_inkişaf_mühiti().işSahəsiniHazırla());
    }
}
