// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PHL.l_fil;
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
public final class PagawaanNgPrograma {
    private final JFrame bintana = new JFrame();
    private final JTextArea kodigongPinagmulan = new JTextArea();
    private final JTextArea labasNgPrograma = new JTextArea();
    private final JTextField landas = new JTextField("kodigongPinagmulan.java", 26);
    private final JTextField pangalan = new JTextField("kodigongPinagmulan", 15);
    private final JTextField mgaArgumento = new JTextField(25);
    private final Properties mgaMensahe = new Properties();
    private final Path direktoryo = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService tagagawaSaLikuran = Executors.newSingleThreadExecutor();
    private volatile Process Proseso;

    private String kuninAngTatak(String susiNgMensahe) {
        return mgaMensahe.getProperty(susiNgMensahe, susiNgMensahe);
    }

    private void idagdagSaHulihan(String teksto) {
        SwingUtilities.invokeLater(() -> {
            labasNgPrograma.append(teksto);
            labasNgPrograma.setCaretPosition(labasNgPrograma.getDocument().getLength());
        });
    }

    private void ipakitaAngMali(Exception pagbubukod) {
        idagdagSaHulihan(kuninAngTatak("error") + ": " + pagbubukod.toString() + "\n");
    }

    private void pindutan(JPanel panelNgEditor, String susiNgMensahe, Runnable gawain) {
        JButton pindutan = new JButton(kuninAngTatak(susiNgMensahe));
        pindutan.addActionListener(pangyayari -> gawain.run());
        panelNgEditor.add(pindutan);
    }

    private void ikargaAngKodigo() {
        try {
            kodigongPinagmulan.setText(Files.readString(direktoryo.resolve(landas.getText()), StandardCharsets.UTF_8));
            kodigongPinagmulan.setCaretPosition(0);
        } catch (Exception pagbubukod) { ipakitaAngMali(pagbubukod); }
    }

    private boolean iimbakAngMgaPagbabago() {
        try {
            Path talaksan = direktoryo.resolve(landas.getText()).normalize();
            Files.createDirectories(talaksan.getParent());
            Files.writeString(talaksan, kodigongPinagmulan.getText(), StandardCharsets.UTF_8);
            idagdagSaHulihan(kuninAngTatak("save") + ": " + talaksan + "\n");
            return true;
        } catch (Exception pagbubukod) { ipakitaAngMali(pagbubukod); return false; }
    }

    private int isagawaAngUtos(List<String> utos) throws Exception {
        Proseso = new ProcessBuilder(utos).directory(direktoryo.toFile()).redirectErrorStream(true).start();
        try (BufferedReader tagabasaNgLinya = new BufferedReader(new InputStreamReader(Proseso.getInputStream(), StandardCharsets.UTF_8))) {
            String linya;
            while ((linya = tagabasaNgLinya.readLine()) != null) idagdagSaHulihan(linya + "\n");
        }
        int katayuanSaPagwawakas = Proseso.waitFor();
        Proseso = null;
        idagdagSaHulihan(kuninAngTatak("result") + ": " + katayuanSaPagwawakas + "\n");
        return katayuanSaPagwawakas;
    }

    private void isalinAngKodigoSaBytecode(boolean patakbuhin) {
        if (!iimbakAngMgaPagbabago()) return;
        String talaksan = direktoryo.resolve(landas.getText()).toString();
        String pangalanNgKlase = pangalan.getText().trim();
        String teksto = mgaArgumento.getText();
        tagagawaSaLikuran.submit(() -> {
            try {
                Files.createDirectories(direktoryo.resolve("classes"));
                int katayuanSaPagwawakas = isagawaAngUtos(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", direktoryo.resolve("classes").toString(), talaksan));
                if (patakbuhin && katayuanSaPagwawakas == 0) {
                    List<String> utos = new ArrayList<>(Arrays.asList("java", "-cp", direktoryo.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", pangalanNgKlase));
                    StreamTokenizer tagasuriNgArgumento = new StreamTokenizer(new StringReader(teksto));
                    tagasuriNgArgumento.resetSyntax(); tagasuriNgArgumento.wordChars(33, 65535); tagasuriNgArgumento.whitespaceChars(0, 32);
                    tagasuriNgArgumento.quoteChar('"'); tagasuriNgArgumento.quoteChar('\'');
                    while (tagasuriNgArgumento.nextToken() != StreamTokenizer.TT_EOF) utos.add(tagasuriNgArgumento.sval);
                    isagawaAngUtos(utos);
                }
            } catch (Exception pagbubukod) { ipakitaAngMali(pagbubukod); }
        });
    }

    private void ihintoAngProseso() {
        Process kasalukuyangProseso = Proseso;
        if (kasalukuyangProseso != null) {
            kasalukuyangProseso.descendants().forEach(ProcessHandle::destroyForcibly);
            kasalukuyangProseso.destroyForcibly();
        }
    }

    private void terminal() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(direktoryo.toFile()).start(); }
        catch (Exception pagbubukod) { ipakitaAngMali(pagbubukod); }
    }

    private void pumiliNgFile() {
        JFileChooser tagapiliNgFile = new JFileChooser(direktoryo.toFile());
        if (tagapiliNgFile.showOpenDialog(bintana) == JFileChooser.APPROVE_OPTION) {
            landas.setText(tagapiliNgFile.getSelectedFile().getAbsolutePath());
            ikargaAngKodigo();
        }
    }

    private void ihandaAngEditor() {
        try (Reader tagabasaNgLinya = new InputStreamReader(PagawaanNgPrograma.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            mgaMensahe.load(tagabasaNgLinya);
            Files.createDirectories(direktoryo);
        } catch (Exception pagbubukod) { throw new IllegalStateException(pagbubukod); }
        bintana.setTitle(kuninAngTatak("workspace") + " · WorldOS " + kuninAngTatak("identity"));
        bintana.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        bintana.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent pangyayari) {
                ihintoAngProseso(); tagagawaSaLikuran.shutdownNow(); System.exit(0);
            }
        });
        kodigongPinagmulan.setFont(new Font("Monospaced", Font.PLAIN, 17));
        kodigongPinagmulan.setTabSize(4);
        labasNgPrograma.setFont(new Font("Monospaced", Font.PLAIN, 14));
        labasNgPrograma.setEditable(false);
        JPanel panelNgEditor = new JPanel(new GridLayout(0, 1));
        JPanel talaksan = new JPanel(new FlowLayout(FlowLayout.LEADING));
        talaksan.add(new JLabel(kuninAngTatak("file"))); talaksan.add(landas);
        panelNgEditor.add(talaksan);
        JPanel hanayNgMgaKasangkapan = new JPanel(new FlowLayout(FlowLayout.LEADING));
        pindutan(hanayNgMgaKasangkapan, "open", () -> pumiliNgFile());
        pindutan(hanayNgMgaKasangkapan, "save", () -> iimbakAngMgaPagbabago());
        pindutan(hanayNgMgaKasangkapan, "compile", () -> isalinAngKodigoSaBytecode(false));
        pindutan(hanayNgMgaKasangkapan, "run", () -> isalinAngKodigoSaBytecode(true));
        pindutan(hanayNgMgaKasangkapan, "stop", () -> ihintoAngProseso());
        pindutan(hanayNgMgaKasangkapan, "terminal", () -> terminal());
        panelNgEditor.add(hanayNgMgaKasangkapan);
        JPanel Mga_Setting = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Mga_Setting.add(new JLabel(kuninAngTatak("class"))); Mga_Setting.add(pangalan);
        Mga_Setting.add(new JLabel(kuninAngTatak("arguments"))); Mga_Setting.add(mgaArgumento);
        panelNgEditor.add(Mga_Setting);
        JSplitPane hatingBintana = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(kodigongPinagmulan), new JScrollPane(labasNgPrograma));
        hatingBintana.setResizeWeight(0.72);
        bintana.add(panelNgEditor, BorderLayout.NORTH);
        bintana.add(hatingBintana, BorderLayout.CENTER);
        panelNgEditor.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(kuninAngTatak("locale"))));
        hatingBintana.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        kodigongPinagmulan.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        labasNgPrograma.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension lakiNgTalaksan = Toolkit.getDefaultToolkit().getScreenSize();
        bintana.setSize(Math.min(1240, lakiNgTalaksan.width - 40), Math.min(760, lakiNgTalaksan.height - 60));
        bintana.setLocationRelativeTo(null);
        bintana.setVisible(true);
        ikargaAngKodigo();
        hatingBintana.setDividerLocation(0.72);
        idagdagSaHulihan("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        idagdagSaHulihan(kuninAngTatak("help") + "\n");
    }

    public static void main(String[] mgaArgumento) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new PagawaanNgPrograma().ihandaAngEditor());
    }
}
