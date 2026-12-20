// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LAO.l_lo;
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
public final class ບ່ອນຂຽນໂປຣແກຣມ {
    private final JFrame ປ່ອງຢ້ຽມ = new JFrame();
    private final JTextArea ລະຫັດຕົ້ນສະບັບ = new JTextArea();
    private final JTextArea ຂໍ້ຄວາມຜົນອອກ = new JTextArea();
    private final JTextField ເສັ້ນທາງໄຟລ໌ = new JTextField("ລະຫັດຕົ້ນສະບັບ.java", 26);
    private final JTextField ຊື່ = new JTextField("ລະຫັດຕົ້ນສະບັບ", 15);
    private final JTextField ຄ່າປະກອບຄຳສັ່ງ = new JTextField(25);
    private final Properties ຂໍ້ຄວາມສ່ວນຕິດຕໍ່ = new Properties();
    private final Path ໂຟນເດີ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ຕົວເຮັດວຽກເບື້ອງຫຼັງ = Executors.newSingleThreadExecutor();
    private volatile Process ຂະ_ບວນ_ການ;

    private String ຂໍ້ຄວາມປ້າຍ(String ກະແຈຂໍ້ຄວາມ) {
        return ຂໍ້ຄວາມສ່ວນຕິດຕໍ່.getProperty(ກະແຈຂໍ້ຄວາມ, ກະແຈຂໍ້ຄວາມ);
    }

    private void ເພີ່ມທ້າຍຜົນອອກ(String ຂໍ້ຄວາມ) {
        SwingUtilities.invokeLater(() -> {
            ຂໍ້ຄວາມຜົນອອກ.append(ຂໍ້ຄວາມ);
            ຂໍ້ຄວາມຜົນອອກ.setCaretPosition(ຂໍ້ຄວາມຜົນອອກ.getDocument().getLength());
        });
    }

    private void ຂໍ້ຜິດພາດ(Exception ຂໍ້ຍົກເວັ້ນ) {
        ເພີ່ມທ້າຍຜົນອອກ(ຂໍ້ຄວາມປ້າຍ("error") + ": " + ຂໍ້ຍົກເວັ້ນ.toString() + "\n");
    }

    private void ປຸ່ມ(JPanel ແຜງຄວບຄຸມ, String ກະແຈຂໍ້ຄວາມ, Runnable ການກະທຳ) {
        JButton ປຸ່ມ = new JButton(ຂໍ້ຄວາມປ້າຍ(ກະແຈຂໍ້ຄວາມ));
        ປຸ່ມ.addActionListener(ເຫດການ -> ການກະທຳ.run());
        ແຜງຄວບຄຸມ.add(ປຸ່ມ);
    }

    private void ໂຫຼດລະຫັດ() {
        try {
            ລະຫັດຕົ້ນສະບັບ.setText(Files.readString(ໂຟນເດີ.resolve(ເສັ້ນທາງໄຟລ໌.getText()), StandardCharsets.UTF_8));
            ລະຫັດຕົ້ນສະບັບ.setCaretPosition(0);
        } catch (Exception ຂໍ້ຍົກເວັ້ນ) { ຂໍ້ຜິດພາດ(ຂໍ້ຍົກເວັ້ນ); }
    }

    private boolean ບັນທຶກ() {
        try {
            Path ໄຟລ໌ = ໂຟນເດີ.resolve(ເສັ້ນທາງໄຟລ໌.getText()).normalize();
            Files.createDirectories(ໄຟລ໌.getParent());
            Files.writeString(ໄຟລ໌, ລະຫັດຕົ້ນສະບັບ.getText(), StandardCharsets.UTF_8);
            ເພີ່ມທ້າຍຜົນອອກ(ຂໍ້ຄວາມປ້າຍ("save") + ": " + ໄຟລ໌ + "\n");
            return true;
        } catch (Exception ຂໍ້ຍົກເວັ້ນ) { ຂໍ້ຜິດພາດ(ຂໍ້ຍົກເວັ້ນ); return false; }
    }

    private int ເຮັດຕາມຄຳສັ່ງ(List<String> ຄໍາສັ່ງ_1f12b8e2) throws Exception {
        ຂະ_ບວນ_ການ = new ProcessBuilder(ຄໍາສັ່ງ_1f12b8e2).directory(ໂຟນເດີ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ຕົວອ່ານຂໍ້ຄວາມ = new BufferedReader(new InputStreamReader(ຂະ_ບວນ_ການ.getInputStream(), StandardCharsets.UTF_8))) {
            String ແຖວຂໍ້ຄວາມ;
            while ((ແຖວຂໍ້ຄວາມ = ຕົວອ່ານຂໍ້ຄວາມ.readLine()) != null) ເພີ່ມທ້າຍຜົນອອກ(ແຖວຂໍ້ຄວາມ + "\n");
        }
        int ລະຫັດອອກ = ຂະ_ບວນ_ການ.waitFor();
        ຂະ_ບວນ_ການ = null;
        ເພີ່ມທ້າຍຜົນອອກ(ຂໍ້ຄວາມປ້າຍ("result") + ": " + ລະຫັດອອກ + "\n");
        return ລະຫັດອອກ;
    }

    private void ແປລະຫັດຕົ້ນສະບັບ(boolean ເລີ່ມໂປຣແກຣມ) {
        if (!ບັນທຶກ()) return;
        String ໄຟລ໌ = ໂຟນເດີ.resolve(ເສັ້ນທາງໄຟລ໌.getText()).toString();
        String ຊື່ຄລາສ = ຊື່.getText().trim();
        String ຂໍ້ຄວາມ = ຄ່າປະກອບຄຳສັ່ງ.getText();
        ຕົວເຮັດວຽກເບື້ອງຫຼັງ.submit(() -> {
            try {
                Files.createDirectories(ໂຟນເດີ.resolve("classes"));
                int ລະຫັດອອກ = ເຮັດຕາມຄຳສັ່ງ(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ໂຟນເດີ.resolve("classes").toString(), ໄຟລ໌));
                if (ເລີ່ມໂປຣແກຣມ && ລະຫັດອອກ == 0) {
                    List<String> ຄໍາສັ່ງ_1f12b8e2 = new ArrayList<>(Arrays.asList("java", "-cp", ໂຟນເດີ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", ຊື່ຄລາສ));
                    StreamTokenizer ຕົວແຍກວິເຄາະ = new StreamTokenizer(new StringReader(ຂໍ້ຄວາມ));
                    ຕົວແຍກວິເຄາະ.resetSyntax(); ຕົວແຍກວິເຄາະ.wordChars(33, 65535); ຕົວແຍກວິເຄາະ.whitespaceChars(0, 32);
                    ຕົວແຍກວິເຄາະ.quoteChar('"'); ຕົວແຍກວິເຄາະ.quoteChar('\'');
                    while (ຕົວແຍກວິເຄາະ.nextToken() != StreamTokenizer.TT_EOF) ຄໍາສັ່ງ_1f12b8e2.add(ຕົວແຍກວິເຄາະ.sval);
                    ເຮັດຕາມຄຳສັ່ງ(ຄໍາສັ່ງ_1f12b8e2);
                }
            } catch (Exception ຂໍ້ຍົກເວັ້ນ) { ຂໍ້ຜິດພາດ(ຂໍ້ຍົກເວັ້ນ); }
        });
    }

    private void ຢຸດຂະບວນການ() {
        Process ຂະບວນການປັດຈຸບັນ = ຂະ_ບວນ_ການ;
        if (ຂະບວນການປັດຈຸບັນ != null) {
            ຂະບວນການປັດຈຸບັນ.descendants().forEach(ProcessHandle::destroyForcibly);
            ຂະບວນການປັດຈຸບັນ.destroyForcibly();
        }
    }

    private void ເປີດເທີມິນໍ() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ໂຟນເດີ.toFile()).start(); }
        catch (Exception ຂໍ້ຍົກເວັ້ນ) { ຂໍ້ຜິດພາດ(ຂໍ້ຍົກເວັ້ນ); }
    }

    private void ເລືອກໄຟລ໌() {
        JFileChooser ປ່ອງເລືອກໄຟລ໌ = new JFileChooser(ໂຟນເດີ.toFile());
        if (ປ່ອງເລືອກໄຟລ໌.showOpenDialog(ປ່ອງຢ້ຽມ) == JFileChooser.APPROVE_OPTION) {
            ເສັ້ນທາງໄຟລ໌.setText(ປ່ອງເລືອກໄຟລ໌.getSelectedFile().getAbsolutePath());
            ໂຫຼດລະຫັດ();
        }
    }

    private void ກຽມປ່ອງຢ້ຽມ() {
        try (Reader ຕົວອ່ານຂໍ້ຄວາມ = new InputStreamReader(ບ່ອນຂຽນໂປຣແກຣມ.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            ຂໍ້ຄວາມສ່ວນຕິດຕໍ່.load(ຕົວອ່ານຂໍ້ຄວາມ);
            Files.createDirectories(ໂຟນເດີ);
        } catch (Exception ຂໍ້ຍົກເວັ້ນ) { throw new IllegalStateException(ຂໍ້ຍົກເວັ້ນ); }
        ປ່ອງຢ້ຽມ.setTitle(ຂໍ້ຄວາມປ້າຍ("workspace") + " · WorldOS " + ຂໍ້ຄວາມປ້າຍ("identity"));
        ປ່ອງຢ້ຽມ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ປ່ອງຢ້ຽມ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ເຫດການ) {
                ຢຸດຂະບວນການ(); ຕົວເຮັດວຽກເບື້ອງຫຼັງ.shutdownNow(); System.exit(0);
            }
        });
        ລະຫັດຕົ້ນສະບັບ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ລະຫັດຕົ້ນສະບັບ.setTabSize(4);
        ຂໍ້ຄວາມຜົນອອກ.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ຂໍ້ຄວາມຜົນອອກ.setEditable(false);
        JPanel ແຜງຄວບຄຸມ = new JPanel(new GridLayout(0, 1));
        JPanel ໄຟລ໌ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ໄຟລ໌.add(new JLabel(ຂໍ້ຄວາມປ້າຍ("file"))); ໄຟລ໌.add(ເສັ້ນທາງໄຟລ໌);
        ແຜງຄວບຄຸມ.add(ໄຟລ໌);
        JPanel ແຖບເຄື່ອງມື = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ປຸ່ມ(ແຖບເຄື່ອງມື, "open", () -> ເລືອກໄຟລ໌());
        ປຸ່ມ(ແຖບເຄື່ອງມື, "save", () -> ບັນທຶກ());
        ປຸ່ມ(ແຖບເຄື່ອງມື, "compile", () -> ແປລະຫັດຕົ້ນສະບັບ(false));
        ປຸ່ມ(ແຖບເຄື່ອງມື, "run", () -> ແປລະຫັດຕົ້ນສະບັບ(true));
        ປຸ່ມ(ແຖບເຄື່ອງມື, "stop", () -> ຢຸດຂະບວນການ());
        ປຸ່ມ(ແຖບເຄື່ອງມື, "terminal", () -> ເປີດເທີມິນໍ());
        ແຜງຄວບຄຸມ.add(ແຖບເຄື່ອງມື);
        JPanel ການຕັ້ງຄ່າ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ການຕັ້ງຄ່າ.add(new JLabel(ຂໍ້ຄວາມປ້າຍ("class"))); ການຕັ້ງຄ່າ.add(ຊື່);
        ການຕັ້ງຄ່າ.add(new JLabel(ຂໍ້ຄວາມປ້າຍ("arguments"))); ການຕັ້ງຄ່າ.add(ຄ່າປະກອບຄຳສັ່ງ);
        ແຜງຄວບຄຸມ.add(ການຕັ້ງຄ່າ);
        JSplitPane ແຜງແບ່ງສອງ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ລະຫັດຕົ້ນສະບັບ), new JScrollPane(ຂໍ້ຄວາມຜົນອອກ));
        ແຜງແບ່ງສອງ.setResizeWeight(0.72);
        ປ່ອງຢ້ຽມ.add(ແຜງຄວບຄຸມ, BorderLayout.NORTH);
        ປ່ອງຢ້ຽມ.add(ແຜງແບ່ງສອງ, BorderLayout.CENTER);
        ແຜງຄວບຄຸມ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(ຂໍ້ຄວາມປ້າຍ("locale"))));
        ແຜງແບ່ງສອງ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ລະຫັດຕົ້ນສະບັບ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        ຂໍ້ຄວາມຜົນອອກ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ຂະໜາດໄຟລ໌ = Toolkit.getDefaultToolkit().getScreenSize();
        ປ່ອງຢ້ຽມ.setSize(Math.min(1240, ຂະໜາດໄຟລ໌.width - 40), Math.min(760, ຂະໜາດໄຟລ໌.height - 60));
        ປ່ອງຢ້ຽມ.setLocationRelativeTo(null);
        ປ່ອງຢ້ຽມ.setVisible(true);
        ໂຫຼດລະຫັດ();
        ແຜງແບ່ງສອງ.setDividerLocation(0.72);
        ເພີ່ມທ້າຍຜົນອອກ("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ເພີ່ມທ້າຍຜົນອອກ(ຂໍ້ຄວາມປ້າຍ("help") + "\n");
    }

    public static void main(String[] ຄ່າປະກອບຄຳສັ່ງ) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ບ່ອນຂຽນໂປຣແກຣມ().ກຽມປ່ອງຢ້ຽມ());
    }
}
