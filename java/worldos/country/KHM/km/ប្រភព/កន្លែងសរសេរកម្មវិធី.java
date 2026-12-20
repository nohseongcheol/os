// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.KHM.l_km;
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
public final class កន្លែងសរសេរកម្មវិធី {
    private final JFrame វីនដូ = new JFrame();
    private final JTextArea ប្រភព = new JTextArea();
    private final JTextArea លទ្ធផល = new JTextArea();
    private final JTextField ផ្លូវ = new JTextField("ប្រភព.java", 26);
    private final JTextField ឈ្មោះ = new JTextField("ប្រភព", 15);
    private final JTextField អាគុយម៉ង់ = new JTextField(25);
    private final Properties សារចំណុចប្រទាក់ = new Properties();
    private final Path ថត = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService កម្មករផ្ទៃខាងក្រោយ = Executors.newSingleThreadExecutor();
    private volatile Process ដំណើរការ;

    private String អត្ថបទស្លាក(String សោសារ) {
        return សារចំណុចប្រទាក់.getProperty(សោសារ, សោសារ);
    }

    private void បន្ថែមទៅចុងលទ្ធផល(String អត្ថបទ) {
        SwingUtilities.invokeLater(() -> {
            លទ្ធផល.append(អត្ថបទ);
            លទ្ធផល.setCaretPosition(លទ្ធផល.getDocument().getLength());
        });
    }

    private void កំហុស(Exception ការលើកលែង) {
        បន្ថែមទៅចុងលទ្ធផល(អត្ថបទស្លាក("error") + ": " + ការលើកលែង.toString() + "\n");
    }

    private void ប៊ូតុង(JPanel បន្ទះ, String សោសារ, Runnable អំពើ) {
        JButton ប៊ូតុង = new JButton(អត្ថបទស្លាក(សោសារ));
        ប៊ូតុង.addActionListener(ព្រឹត្តិការណ៍ -> អំពើ.run());
        បន្ទះ.add(ប៊ូតុង);
    }

    private void ផ្ទុកកូដប្រភព() {
        try {
            ប្រភព.setText(Files.readString(ថត.resolve(ផ្លូវ.getText()), StandardCharsets.UTF_8));
            ប្រភព.setCaretPosition(0);
        } catch (Exception ការលើកលែង) { កំហុស(ការលើកលែង); }
    }

    private boolean រក្សាទុក() {
        try {
            Path ឯកសារ = ថត.resolve(ផ្លូវ.getText()).normalize();
            Files.createDirectories(ឯកសារ.getParent());
            Files.writeString(ឯកសារ, ប្រភព.getText(), StandardCharsets.UTF_8);
            បន្ថែមទៅចុងលទ្ធផល(អត្ថបទស្លាក("save") + ": " + ឯកសារ + "\n");
            return true;
        } catch (Exception ការលើកលែង) { កំហុស(ការលើកលែង); return false; }
    }

    private int ប្រតិបត្តិ(List<String> ពាក្យ_បញ្ជា) throws Exception {
        ដំណើរការ = new ProcessBuilder(ពាក្យ_បញ្ជា).directory(ថត.toFile()).redirectErrorStream(true).start();
        try (BufferedReader ឧបករណ៍អានអត្ថបទ = new BufferedReader(new InputStreamReader(ដំណើរការ.getInputStream(), StandardCharsets.UTF_8))) {
            String បន្ទាត់;
            while ((បន្ទាត់ = ឧបករណ៍អានអត្ថបទ.readLine()) != null) បន្ថែមទៅចុងលទ្ធផល(បន្ទាត់ + "\n");
        }
        int លេខកូដចាកចេញ = ដំណើរការ.waitFor();
        ដំណើរការ = null;
        បន្ថែមទៅចុងលទ្ធផល(អត្ថបទស្លាក("result") + ": " + លេខកូដចាកចេញ + "\n");
        return លេខកូដចាកចេញ;
    }

    private void ចងក្រងកូដប្រភព(boolean រត់) {
        if (!រក្សាទុក()) return;
        String ឯកសារ = ថត.resolve(ផ្លូវ.getText()).toString();
        String ថ្នាក់ = ឈ្មោះ.getText().trim();
        String អត្ថបទ = អាគុយម៉ង់.getText();
        កម្មករផ្ទៃខាងក្រោយ.submit(() -> {
            try {
                Files.createDirectories(ថត.resolve("classes"));
                int លេខកូដចាកចេញ = ប្រតិបត្តិ(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ថត.resolve("classes").toString(), ឯកសារ));
                if (រត់ && លេខកូដចាកចេញ == 0) {
                    List<String> ពាក្យ_បញ្ជា = new ArrayList<>(Arrays.asList("java", "-cp", ថត.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", ថ្នាក់));
                    StreamTokenizer មុខងារ_ញែក = new StreamTokenizer(new StringReader(អត្ថបទ));
                    មុខងារ_ញែក.resetSyntax(); មុខងារ_ញែក.wordChars(33, 65535); មុខងារ_ញែក.whitespaceChars(0, 32);
                    មុខងារ_ញែក.quoteChar('"'); មុខងារ_ញែក.quoteChar('\'');
                    while (មុខងារ_ញែក.nextToken() != StreamTokenizer.TT_EOF) ពាក្យ_បញ្ជា.add(មុខងារ_ញែក.sval);
                    ប្រតិបត្តិ(ពាក្យ_បញ្ជា);
                }
            } catch (Exception ការលើកលែង) { កំហុស(ការលើកលែង); }
        });
    }

    private void បញ្ឈប់() {
        Process ដំណើរការបច្ចុប្បន្ន = ដំណើរការ;
        if (ដំណើរការបច្ចុប្បន្ន != null) {
            ដំណើរការបច្ចុប្បន្ន.descendants().forEach(ProcessHandle::destroyForcibly);
            ដំណើរការបច្ចុប្បន្ន.destroyForcibly();
        }
    }

    private void ស្ថានីយ() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ថត.toFile()).start(); }
        catch (Exception ការលើកលែង) { កំហុស(ការលើកលែង); }
    }

    private void ជ្រើសរើសឯកសារ() {
        JFileChooser ប្រអប់ជ្រើសឯកសារ = new JFileChooser(ថត.toFile());
        if (ប្រអប់ជ្រើសឯកសារ.showOpenDialog(វីនដូ) == JFileChooser.APPROVE_OPTION) {
            ផ្លូវ.setText(ប្រអប់ជ្រើសឯកសារ.getSelectedFile().getAbsolutePath());
            ផ្ទុកកូដប្រភព();
        }
    }

    private void រៀបចំបង្អួច() {
        try (Reader ឧបករណ៍អានអត្ថបទ = new InputStreamReader(កន្លែងសរសេរកម្មវិធី.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            សារចំណុចប្រទាក់.load(ឧបករណ៍អានអត្ថបទ);
            Files.createDirectories(ថត);
        } catch (Exception ការលើកលែង) { throw new IllegalStateException(ការលើកលែង); }
        វីនដូ.setTitle(អត្ថបទស្លាក("workspace") + " · WorldOS " + អត្ថបទស្លាក("identity"));
        វីនដូ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        វីនដូ.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent ព្រឹត្តិការណ៍) {
                បញ្ឈប់(); កម្មករផ្ទៃខាងក្រោយ.shutdownNow(); System.exit(0);
            }
        });
        ប្រភព.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ប្រភព.setTabSize(4);
        លទ្ធផល.setFont(new Font("Monospaced", Font.PLAIN, 14));
        លទ្ធផល.setEditable(false);
        JPanel បន្ទះ = new JPanel(new GridLayout(0, 1));
        JPanel ឯកសារ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ឯកសារ.add(new JLabel(អត្ថបទស្លាក("file"))); ឯកសារ.add(ផ្លូវ);
        បន្ទះ.add(ឯកសារ);
        JPanel របារ_ឧបករណ៍ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ប៊ូតុង(របារ_ឧបករណ៍, "open", () -> ជ្រើសរើសឯកសារ());
        ប៊ូតុង(របារ_ឧបករណ៍, "save", () -> រក្សាទុក());
        ប៊ូតុង(របារ_ឧបករណ៍, "compile", () -> ចងក្រងកូដប្រភព(false));
        ប៊ូតុង(របារ_ឧបករណ៍, "run", () -> ចងក្រងកូដប្រភព(true));
        ប៊ូតុង(របារ_ឧបករណ៍, "stop", () -> បញ្ឈប់());
        ប៊ូតុង(របារ_ឧបករណ៍, "terminal", () -> ស្ថានីយ());
        បន្ទះ.add(របារ_ឧបករណ៍);
        JPanel ការកំណត់ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        ការកំណត់.add(new JLabel(អត្ថបទស្លាក("class"))); ការកំណត់.add(ឈ្មោះ);
        ការកំណត់.add(new JLabel(អត្ថបទស្លាក("arguments"))); ការកំណត់.add(អាគុយម៉ង់);
        បន្ទះ.add(ការកំណត់);
        JSplitPane ផ្ទាំងចែកពីរ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ប្រភព), new JScrollPane(លទ្ធផល));
        ផ្ទាំងចែកពីរ.setResizeWeight(0.72);
        វីនដូ.add(បន្ទះ, BorderLayout.NORTH);
        វីនដូ.add(ផ្ទាំងចែកពីរ, BorderLayout.CENTER);
        បន្ទះ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(អត្ថបទស្លាក("locale"))));
        ផ្ទាំងចែកពីរ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ប្រភព.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        លទ្ធផល.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension ទំហំ = Toolkit.getDefaultToolkit().getScreenSize();
        វីនដូ.setSize(Math.min(1240, ទំហំ.width - 40), Math.min(760, ទំហំ.height - 60));
        វីនដូ.setLocationRelativeTo(null);
        វីនដូ.setVisible(true);
        ផ្ទុកកូដប្រភព();
        ផ្ទាំងចែកពីរ.setDividerLocation(0.72);
        បន្ថែមទៅចុងលទ្ធផល("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        បន្ថែមទៅចុងលទ្ធផល(អត្ថបទស្លាក("help") + "\n");
    }

    public static void main(String[] អាគុយម៉ង់) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new កន្លែងសរសេរកម្មវិធី().រៀបចំបង្អួច());
    }
}
