// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.KEN.l_so;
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
public final class GoobtaBarnaamijQorista {
    private final JFrame daaqad = new JFrame();
    private final JTextArea koodhkaIsha = new JTextArea();
    private final JTextArea qoraalkaSooSaarka = new JTextArea();
    private final JTextField jidkaFaylka = new JTextField("koodhkaIsha.java", 26);
    private final JTextField magac = new JTextField("koodhkaIsha", 15);
    private final JTextField doodahaAmarka = new JTextField(25);
    private final Properties farriimaha = new Properties();
    private final Path galkaFaylasha = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService fuliyahaHawlahaDambe = Executors.newSingleThreadExecutor();
    private volatile Process geeddiSocod;

    private String qoraalkaSummadda(String furahaFarriinta) {
        return farriimaha.getProperty(furahaFarriinta, furahaFarriinta);
    }

    private void kuDarDhammaadkaSooSaarka(String qoraal) {
        SwingUtilities.invokeLater(() -> {
            qoraalkaSooSaarka.append(qoraal);
            qoraalkaSooSaarka.setCaretPosition(qoraalkaSooSaarka.getDocument().getLength());
        });
    }

    private void Qalad(Exception kaReebitaan) {
        kuDarDhammaadkaSooSaarka(qoraalkaSummadda("error") + ": " + kaReebitaan.toString() + "\n");
    }

    private void badhan(JPanel guddigaXakamaynta, String furahaFarriinta, Runnable fal) {
        JButton badhan = new JButton(qoraalkaSummadda(furahaFarriinta));
        badhan.addActionListener(dhacdo -> fal.run());
        guddigaXakamaynta.add(badhan);
    }

    private void sooGeliKoodhkaIsha() {
        try {
            koodhkaIsha.setText(Files.readString(galkaFaylasha.resolve(jidkaFaylka.getText()), StandardCharsets.UTF_8));
            koodhkaIsha.setCaretPosition(0);
        } catch (Exception kaReebitaan) { Qalad(kaReebitaan); }
    }

    private boolean kaydiFaylka() {
        try {
            Path Fayl = galkaFaylasha.resolve(jidkaFaylka.getText()).normalize();
            Files.createDirectories(Fayl.getParent());
            Files.writeString(Fayl, koodhkaIsha.getText(), StandardCharsets.UTF_8);
            kuDarDhammaadkaSooSaarka(qoraalkaSummadda("save") + ": " + Fayl + "\n");
            return true;
        } catch (Exception kaReebitaan) { Qalad(kaReebitaan); return false; }
    }

    private int fuliAmar(List<String> amar) throws Exception {
        geeddiSocod = new ProcessBuilder(amar).directory(galkaFaylasha.toFile()).redirectErrorStream(true).start();
        try (BufferedReader akhristahaQoraalka = new BufferedReader(new InputStreamReader(geeddiSocod.getInputStream(), StandardCharsets.UTF_8))) {
            String sadar;
            while ((sadar = akhristahaQoraalka.readLine()) != null) kuDarDhammaadkaSooSaarka(sadar + "\n");
        }
        int summaddaBixitaanka = geeddiSocod.waitFor();
        geeddiSocod = null;
        kuDarDhammaadkaSooSaarka(qoraalkaSummadda("result") + ": " + summaddaBixitaanka + "\n");
        return summaddaBixitaanka;
    }

    private void ururiKoodhkaIsha(boolean socodsiiBarnaamijka) {
        if (!kaydiFaylka()) return;
        String Fayl = galkaFaylasha.resolve(jidkaFaylka.getText()).toString();
        String magacaFasalka = magac.getText().trim();
        String qoraal = doodahaAmarka.getText();
        fuliyahaHawlahaDambe.submit(() -> {
            try {
                Files.createDirectories(galkaFaylasha.resolve("classes"));
                int summaddaBixitaanka = fuliAmar(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", galkaFaylasha.resolve("classes").toString(), Fayl));
                if (socodsiiBarnaamijka && summaddaBixitaanka == 0) {
                    List<String> amar = new ArrayList<>(Arrays.asList("java", "-cp", galkaFaylasha.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", magacaFasalka));
                    StreamTokenizer falanqeeyahaDoodaha = new StreamTokenizer(new StringReader(qoraal));
                    falanqeeyahaDoodaha.resetSyntax(); falanqeeyahaDoodaha.wordChars(33, 65535); falanqeeyahaDoodaha.whitespaceChars(0, 32);
                    falanqeeyahaDoodaha.quoteChar('"'); falanqeeyahaDoodaha.quoteChar('\'');
                    while (falanqeeyahaDoodaha.nextToken() != StreamTokenizer.TT_EOF) amar.add(falanqeeyahaDoodaha.sval);
                    fuliAmar(amar);
                }
            } catch (Exception kaReebitaan) { Qalad(kaReebitaan); }
        });
    }

    private void joojiGeeddiSocodka() {
        Process geeddiSocodkaHadda = geeddiSocod;
        if (geeddiSocodkaHadda != null) {
            geeddiSocodkaHadda.descendants().forEach(ProcessHandle::destroyForcibly);
            geeddiSocodkaHadda.destroyForcibly();
        }
    }

    private void furDaaqaddaAmarka() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(galkaFaylasha.toFile()).start(); }
        catch (Exception kaReebitaan) { Qalad(kaReebitaan); }
    }

    private void dooroFayl() {
        JFileChooser daaqaddaDoorashadaFaylka = new JFileChooser(galkaFaylasha.toFile());
        if (daaqaddaDoorashadaFaylka.showOpenDialog(daaqad) == JFileChooser.APPROVE_OPTION) {
            jidkaFaylka.setText(daaqaddaDoorashadaFaylka.getSelectedFile().getAbsolutePath());
            sooGeliKoodhkaIsha();
        }
    }

    private void diyaariDaaqadda() {
        try (Reader akhristahaQoraalka = new InputStreamReader(GoobtaBarnaamijQorista.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            farriimaha.load(akhristahaQoraalka);
            Files.createDirectories(galkaFaylasha);
        } catch (Exception kaReebitaan) { throw new IllegalStateException(kaReebitaan); }
        daaqad.setTitle(qoraalkaSummadda("workspace") + " · WorldOS " + qoraalkaSummadda("identity"));
        daaqad.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        daaqad.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent dhacdo) {
                joojiGeeddiSocodka(); fuliyahaHawlahaDambe.shutdownNow(); System.exit(0);
            }
        });
        koodhkaIsha.setFont(new Font("Monospaced", Font.PLAIN, 17));
        koodhkaIsha.setTabSize(4);
        qoraalkaSooSaarka.setFont(new Font("Monospaced", Font.PLAIN, 14));
        qoraalkaSooSaarka.setEditable(false);
        JPanel guddigaXakamaynta = new JPanel(new GridLayout(0, 1));
        JPanel Fayl = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fayl.add(new JLabel(qoraalkaSummadda("file"))); Fayl.add(jidkaFaylka);
        guddigaXakamaynta.add(Fayl);
        JPanel safkaQalabka = new JPanel(new FlowLayout(FlowLayout.LEADING));
        badhan(safkaQalabka, "open", () -> dooroFayl());
        badhan(safkaQalabka, "save", () -> kaydiFaylka());
        badhan(safkaQalabka, "compile", () -> ururiKoodhkaIsha(false));
        badhan(safkaQalabka, "run", () -> ururiKoodhkaIsha(true));
        badhan(safkaQalabka, "stop", () -> joojiGeeddiSocodka());
        badhan(safkaQalabka, "terminal", () -> furDaaqaddaAmarka());
        guddigaXakamaynta.add(safkaQalabka);
        JPanel dejimaha = new JPanel(new FlowLayout(FlowLayout.LEADING));
        dejimaha.add(new JLabel(qoraalkaSummadda("class"))); dejimaha.add(magac);
        dejimaha.add(new JLabel(qoraalkaSummadda("arguments"))); dejimaha.add(doodahaAmarka);
        guddigaXakamaynta.add(dejimaha);
        JSplitPane guddiLabaQayboodAh = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(koodhkaIsha), new JScrollPane(qoraalkaSooSaarka));
        guddiLabaQayboodAh.setResizeWeight(0.72);
        daaqad.add(guddigaXakamaynta, BorderLayout.NORTH);
        daaqad.add(guddiLabaQayboodAh, BorderLayout.CENTER);
        guddigaXakamaynta.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(qoraalkaSummadda("locale"))));
        guddiLabaQayboodAh.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        koodhkaIsha.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        qoraalkaSooSaarka.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension cabbirkaFaylka = Toolkit.getDefaultToolkit().getScreenSize();
        daaqad.setSize(Math.min(1240, cabbirkaFaylka.width - 40), Math.min(760, cabbirkaFaylka.height - 60));
        daaqad.setLocationRelativeTo(null);
        daaqad.setVisible(true);
        sooGeliKoodhkaIsha();
        guddiLabaQayboodAh.setDividerLocation(0.72);
        kuDarDhammaadkaSooSaarka("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        kuDarDhammaadkaSooSaarka(qoraalkaSummadda("help") + "\n");
    }

    public static void main(String[] doodahaAmarka) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new GoobtaBarnaamijQorista().diyaariDaaqadda());
    }
}
