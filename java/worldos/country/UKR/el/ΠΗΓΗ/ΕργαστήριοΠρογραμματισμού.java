// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.UKR.l_el;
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
public final class ΕργαστήριοΠρογραμματισμού {
    private final JFrame Παράθυρο = new JFrame();
    private final JTextArea ΠΗΓΗ = new JTextArea();
    private final JTextArea Έξοδος = new JTextArea();
    private final JTextField ΔΙΑΔΡΟΜΗ = new JTextField("ΠΗΓΗ.java", 26);
    private final JTextField Όνομα = new JTextField("ΠΗΓΗ", 15);
    private final JTextField Παράμετροι = new JTextField(25);
    private final Properties μηνύματαΔιεπαφής = new Properties();
    private final Path Κατάλογος = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService εκτελεστήςΠαρασκηνίου = Executors.newSingleThreadExecutor();
    private volatile Process Διεργασία;

    private String Ετικέτα(String Κλειδί) {
        return μηνύματαΔιεπαφής.getProperty(Κλειδί, Κλειδί);
    }

    private void προσθήκηΣτηνΈξοδο(String Κείμενο) {
        SwingUtilities.invokeLater(() -> {
            Έξοδος.append(Κείμενο);
            Έξοδος.setCaretPosition(Έξοδος.getDocument().getLength());
        });
    }

    private void ΣΦΑΛΜΑ(Exception εξαίρεση) {
        προσθήκηΣτηνΈξοδο(Ετικέτα("error") + ": " + εξαίρεση.toString() + "\n");
    }

    private void κουμπί(JPanel Πίνακας_εφαρμογών, String Κλειδί, Runnable Ενέργεια) {
        JButton κουμπί = new JButton(Ετικέτα(Κλειδί));
        κουμπί.addActionListener(Συμβάν -> Ενέργεια.run());
        Πίνακας_εφαρμογών.add(κουμπί);
    }

    private void Φόρτος() {
        try {
            ΠΗΓΗ.setText(Files.readString(Κατάλογος.resolve(ΔΙΑΔΡΟΜΗ.getText()), StandardCharsets.UTF_8));
            ΠΗΓΗ.setCaretPosition(0);
        } catch (Exception εξαίρεση) { ΣΦΑΛΜΑ(εξαίρεση); }
    }

    private boolean Αποθήκευση() {
        try {
            Path Αρχείο = Κατάλογος.resolve(ΔΙΑΔΡΟΜΗ.getText()).normalize();
            Files.createDirectories(Αρχείο.getParent());
            Files.writeString(Αρχείο, ΠΗΓΗ.getText(), StandardCharsets.UTF_8);
            προσθήκηΣτηνΈξοδο(Ετικέτα("save") + ": " + Αρχείο + "\n");
            return true;
        } catch (Exception εξαίρεση) { ΣΦΑΛΜΑ(εξαίρεση); return false; }
    }

    private int Εκτέλεση(List<String> Εντολή) throws Exception {
        Διεργασία = new ProcessBuilder(Εντολή).directory(Κατάλογος.toFile()).redirectErrorStream(true).start();
        try (BufferedReader αναγνώστηςΚειμένου = new BufferedReader(new InputStreamReader(Διεργασία.getInputStream(), StandardCharsets.UTF_8))) {
            String Γραμμή;
            while ((Γραμμή = αναγνώστηςΚειμένου.readLine()) != null) προσθήκηΣτηνΈξοδο(Γραμμή + "\n");
        }
        int κωδικόςΕξόδου = Διεργασία.waitFor();
        Διεργασία = null;
        προσθήκηΣτηνΈξοδο(Ετικέτα("result") + ": " + κωδικόςΕξόδου + "\n");
        return κωδικόςΕξόδου;
    }

    private void μεταγλώττισηΠηγαίουΚώδικα(boolean Εκτέλεση_2) {
        if (!Αποθήκευση()) return;
        String Αρχείο = Κατάλογος.resolve(ΔΙΑΔΡΟΜΗ.getText()).toString();
        String Κλάση = Όνομα.getText().trim();
        String Κείμενο = Παράμετροι.getText();
        εκτελεστήςΠαρασκηνίου.submit(() -> {
            try {
                Files.createDirectories(Κατάλογος.resolve("classes"));
                int κωδικόςΕξόδου = Εκτέλεση(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", Κατάλογος.resolve("classes").toString(), Αρχείο));
                if (Εκτέλεση_2 && κωδικόςΕξόδου == 0) {
                    List<String> Εντολή = new ArrayList<>(Arrays.asList("java", "-cp", Κατάλογος.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Κλάση));
                    StreamTokenizer ανάλυση = new StreamTokenizer(new StringReader(Κείμενο));
                    ανάλυση.resetSyntax(); ανάλυση.wordChars(33, 65535); ανάλυση.whitespaceChars(0, 32);
                    ανάλυση.quoteChar('"'); ανάλυση.quoteChar('\'');
                    while (ανάλυση.nextToken() != StreamTokenizer.TT_EOF) Εντολή.add(ανάλυση.sval);
                    Εκτέλεση(Εντολή);
                }
            } catch (Exception εξαίρεση) { ΣΦΑΛΜΑ(εξαίρεση); }
        });
    }

    private void Στοπ() {
        Process Τρέχον = Διεργασία;
        if (Τρέχον != null) {
            Τρέχον.descendants().forEach(ProcessHandle::destroyForcibly);
            Τρέχον.destroyForcibly();
        }
    }

    private void Τερματικό() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(Κατάλογος.toFile()).start(); }
        catch (Exception εξαίρεση) { ΣΦΑΛΜΑ(εξαίρεση); }
    }

    private void επιλογή() {
        JFileChooser διάλογοςΕπιλογήςΑρχείου = new JFileChooser(Κατάλογος.toFile());
        if (διάλογοςΕπιλογήςΑρχείου.showOpenDialog(Παράθυρο) == JFileChooser.APPROVE_OPTION) {
            ΔΙΑΔΡΟΜΗ.setText(διάλογοςΕπιλογήςΑρχείου.getSelectedFile().getAbsolutePath());
            Φόρτος();
        }
    }

    private void αρχικοποίησηΠαραθύρου() {
        try (Reader αναγνώστηςΚειμένου = new InputStreamReader(ΕργαστήριοΠρογραμματισμού.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            μηνύματαΔιεπαφής.load(αναγνώστηςΚειμένου);
            Files.createDirectories(Κατάλογος);
        } catch (Exception εξαίρεση) { throw new IllegalStateException(εξαίρεση); }
        Παράθυρο.setTitle(Ετικέτα("workspace") + " · WorldOS " + Ετικέτα("identity"));
        Παράθυρο.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Παράθυρο.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent Συμβάν) {
                Στοπ(); εκτελεστήςΠαρασκηνίου.shutdownNow(); System.exit(0);
            }
        });
        ΠΗΓΗ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ΠΗΓΗ.setTabSize(4);
        Έξοδος.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Έξοδος.setEditable(false);
        JPanel Πίνακας_εφαρμογών = new JPanel(new GridLayout(0, 1));
        JPanel Αρχείο = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Αρχείο.add(new JLabel(Ετικέτα("file"))); Αρχείο.add(ΔΙΑΔΡΟΜΗ);
        Πίνακας_εφαρμογών.add(Αρχείο);
        JPanel Εργαλειοθήκη = new JPanel(new FlowLayout(FlowLayout.LEADING));
        κουμπί(Εργαλειοθήκη, "open", () -> επιλογή());
        κουμπί(Εργαλειοθήκη, "save", () -> Αποθήκευση());
        κουμπί(Εργαλειοθήκη, "compile", () -> μεταγλώττισηΠηγαίουΚώδικα(false));
        κουμπί(Εργαλειοθήκη, "run", () -> μεταγλώττισηΠηγαίουΚώδικα(true));
        κουμπί(Εργαλειοθήκη, "stop", () -> Στοπ());
        κουμπί(Εργαλειοθήκη, "terminal", () -> Τερματικό());
        Πίνακας_εφαρμογών.add(Εργαλειοθήκη);
        JPanel Ρυθμίσεις = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ρυθμίσεις.add(new JLabel(Ετικέτα("class"))); Ρυθμίσεις.add(Όνομα);
        Ρυθμίσεις.add(new JLabel(Ετικέτα("arguments"))); Ρυθμίσεις.add(Παράμετροι);
        Πίνακας_εφαρμογών.add(Ρυθμίσεις);
        JSplitPane διαιρεμένοΠλαίσιο = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ΠΗΓΗ), new JScrollPane(Έξοδος));
        διαιρεμένοΠλαίσιο.setResizeWeight(0.72);
        Παράθυρο.add(Πίνακας_εφαρμογών, BorderLayout.NORTH);
        Παράθυρο.add(διαιρεμένοΠλαίσιο, BorderLayout.CENTER);
        Πίνακας_εφαρμογών.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Ετικέτα("locale"))));
        διαιρεμένοΠλαίσιο.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ΠΗΓΗ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Έξοδος.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Μέγεθος = Toolkit.getDefaultToolkit().getScreenSize();
        Παράθυρο.setSize(Math.min(1240, Μέγεθος.width - 40), Math.min(760, Μέγεθος.height - 60));
        Παράθυρο.setLocationRelativeTo(null);
        Παράθυρο.setVisible(true);
        Φόρτος();
        διαιρεμένοΠλαίσιο.setDividerLocation(0.72);
        προσθήκηΣτηνΈξοδο("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        προσθήκηΣτηνΈξοδο(Ετικέτα("help") + "\n");
    }

    public static void main(String[] Παράμετροι) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ΕργαστήριοΠρογραμματισμού().αρχικοποίησηΠαραθύρου());
    }
}
