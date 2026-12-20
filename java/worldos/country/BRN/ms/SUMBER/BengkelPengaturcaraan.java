// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BRN.l_ms;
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
public final class BengkelPengaturcaraan {
    private final JFrame Tetingkap = new JFrame();
    private final JTextArea SUMBER = new JTextArea();
    private final JTextArea keluaranProgram = new JTextArea();
    private final JTextField LALUAN = new JTextField("SUMBER.java", 26);
    private final JTextField Nama = new JTextField("SUMBER", 15);
    private final JTextField argumenPerintah = new JTextField(25);
    private final Properties mesej = new Properties();
    private final Path Direktori = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService pekerjaLatar = Executors.newSingleThreadExecutor();
    private volatile Process Proses;

    private String dapatkanLabel(String Kunci) {
        return mesej.getProperty(Kunci, Kunci);
    }

    private void tambahDiHujung(String Teks) {
        SwingUtilities.invokeLater(() -> {
            keluaranProgram.append(Teks);
            keluaranProgram.setCaretPosition(keluaranProgram.getDocument().getLength());
        });
    }

    private void RALAT(Exception pengecualian) {
        tambahDiHujung(dapatkanLabel("error") + ": " + pengecualian.toString() + "\n");
    }

    private void Butang(JPanel panelPenyunting, String Kunci, Runnable Aksi) {
        JButton Butang = new JButton(dapatkanLabel(Kunci));
        Butang.addActionListener(Peristiwa -> Aksi.run());
        panelPenyunting.add(Butang);
    }

    private void Muatan() {
        try {
            SUMBER.setText(Files.readString(Direktori.resolve(LALUAN.getText()), StandardCharsets.UTF_8));
            SUMBER.setCaretPosition(0);
        } catch (Exception pengecualian) { RALAT(pengecualian); }
    }

    private boolean Simpan() {
        try {
            Path Fail = Direktori.resolve(LALUAN.getText()).normalize();
            Files.createDirectories(Fail.getParent());
            Files.writeString(Fail, SUMBER.getText(), StandardCharsets.UTF_8);
            tambahDiHujung(dapatkanLabel("save") + ": " + Fail + "\n");
            return true;
        } catch (Exception pengecualian) { RALAT(pengecualian); return false; }
    }

    private int Lakukan(List<String> Perintah) throws Exception {
        Proses = new ProcessBuilder(Perintah).directory(Direktori.toFile()).redirectErrorStream(true).start();
        try (BufferedReader pembacaBaris = new BufferedReader(new InputStreamReader(Proses.getInputStream(), StandardCharsets.UTF_8))) {
            String barisTeks;
            while ((barisTeks = pembacaBaris.readLine()) != null) tambahDiHujung(barisTeks + "\n");
        }
        int statusKeluar = Proses.waitFor();
        Proses = null;
        tambahDiHujung(dapatkanLabel("result") + ": " + statusKeluar + "\n");
        return statusKeluar;
    }

    private void kompilKodSumber(boolean Jalan) {
        if (!Simpan()) return;
        String Fail = Direktori.resolve(LALUAN.getText()).toString();
        String Kelas = Nama.getText().trim();
        String Teks = argumenPerintah.getText();
        pekerjaLatar.submit(() -> {
            try {
                Files.createDirectories(Direktori.resolve("classes"));
                int statusKeluar = Lakukan(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Direktori.resolve("classes").toString(), Fail));
                if (Jalan && statusKeluar == 0) {
                    List<String> Perintah = new ArrayList<>(Arrays.asList("java", "-cp", Direktori.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Kelas));
                    StreamTokenizer penghurai = new StreamTokenizer(new StringReader(Teks));
                    penghurai.resetSyntax(); penghurai.wordChars(33, 65535); penghurai.whitespaceChars(0, 32);
                    penghurai.quoteChar('"'); penghurai.quoteChar('\'');
                    while (penghurai.nextToken() != StreamTokenizer.TT_EOF) Perintah.add(penghurai.sval);
                    Lakukan(Perintah);
                }
            } catch (Exception pengecualian) { RALAT(pengecualian); }
        });
    }

    private void Henti() {
        Process Semasa = Proses;
        if (Semasa != null) {
            Semasa.descendants().forEach(ProcessHandle::destroyForcibly);
            Semasa.destroyForcibly();
        }
    }

    private void terminalPerintah() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Direktori.toFile()).start(); }
        catch (Exception pengecualian) { RALAT(pengecualian); }
    }

    private void Pilih_fail() {
        JFileChooser pemilihFail = new JFileChooser(Direktori.toFile());
        if (pemilihFail.showOpenDialog(Tetingkap) == JFileChooser.APPROVE_OPTION) {
            LALUAN.setText(pemilihFail.getSelectedFile().getAbsolutePath());
            Muatan();
        }
    }

    private void mengasal() {
        try (Reader pembacaBaris = new InputStreamReader(BengkelPengaturcaraan.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            mesej.load(pembacaBaris);
            Files.createDirectories(Direktori);
        } catch (Exception pengecualian) { throw new IllegalStateException(pengecualian); }
        Tetingkap.setTitle(dapatkanLabel("workspace") + " · WorldOS " + dapatkanLabel("identity"));
        Tetingkap.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Tetingkap.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Peristiwa) {
                Henti(); pekerjaLatar.shutdownNow(); System.exit(0);
            }
        });
        SUMBER.setFont(new Font("Monospaced", Font.PLAIN, 17));
        SUMBER.setTabSize(4);
        keluaranProgram.setFont(new Font("Monospaced", Font.PLAIN, 14));
        keluaranProgram.setEditable(false);
        JPanel panelPenyunting = new JPanel(new GridLayout(0, 1));
        JPanel Fail = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Fail.add(new JLabel(dapatkanLabel("file"))); Fail.add(LALUAN);
        panelPenyunting.add(Fail);
        JPanel Palang_Alat = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Butang(Palang_Alat, "open", () -> Pilih_fail());
        Butang(Palang_Alat, "save", () -> Simpan());
        Butang(Palang_Alat, "compile", () -> kompilKodSumber(false));
        Butang(Palang_Alat, "run", () -> kompilKodSumber(true));
        Butang(Palang_Alat, "stop", () -> Henti());
        Butang(Palang_Alat, "terminal", () -> terminalPerintah());
        panelPenyunting.add(Palang_Alat);
        JPanel Tetapan = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Tetapan.add(new JLabel(dapatkanLabel("class"))); Tetapan.add(Nama);
        Tetapan.add(new JLabel(dapatkanLabel("arguments"))); Tetapan.add(argumenPerintah);
        panelPenyunting.add(Tetapan);
        JSplitPane anakTetingkapTerbahagi = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(SUMBER), new JScrollPane(keluaranProgram));
        anakTetingkapTerbahagi.setResizeWeight(0.72);
        Tetingkap.add(panelPenyunting, BorderLayout.NORTH);
        Tetingkap.add(anakTetingkapTerbahagi, BorderLayout.CENTER);
        panelPenyunting.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(dapatkanLabel("locale"))));
        anakTetingkapTerbahagi.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        SUMBER.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        keluaranProgram.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Saiz = Toolkit.getDefaultToolkit().getScreenSize();
        Tetingkap.setSize(Math.min(1240, Saiz.width - 40), Math.min(760, Saiz.height - 60));
        Tetingkap.setLocationRelativeTo(null);
        Tetingkap.setVisible(true);
        Muatan();
        anakTetingkapTerbahagi.setDividerLocation(0.72);
        tambahDiHujung("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        tambahDiHujung(dapatkanLabel("help") + "\n");
    }

    public static void main(String[] argumenPerintah) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new BengkelPengaturcaraan().mengasal());
    }
}
