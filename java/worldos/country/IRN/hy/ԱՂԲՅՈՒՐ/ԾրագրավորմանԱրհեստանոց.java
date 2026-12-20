// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRN.l_hy;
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
public final class ԾրագրավորմանԱրհեստանոց {
    private final JFrame պատուհան = new JFrame();
    private final JTextArea ԱՂԲՅՈՒՐ = new JTextArea();
    private final JTextArea Ելք = new JTextArea();
    private final JTextField Ճանապարհ = new JTextField("ԱՂԲՅՈՒՐ.java", 26);
    private final JTextField Անուն = new JTextField("ԱՂԲՅՈՒՐ", 15);
    private final JTextField հրամանի_փաստարկներ = new JTextField(25);
    private final Properties միջերեսի_հաղորդագրություններ = new Properties();
    private final Path ֆայլապանակ = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService ֆոնային_կատարիչ = Executors.newSingleThreadExecutor();
    private volatile Process Գործընթաց;

    private String Պիտակ(String Բանալի) {
        return միջերեսի_հաղորդագրություններ.getProperty(Բանալի, Բանալի);
    }

    private void ավելացնել_ելքի_վերջում(String Տեքստ) {
        SwingUtilities.invokeLater(() -> {
            Ելք.append(Տեքստ);
            Ելք.setCaretPosition(Ելք.getDocument().getLength());
        });
    }

    private void Սխալ(Exception բացառություն) {
        ավելացնել_ելքի_վերջում(Պիտակ("error") + ": " + բացառություն.toString() + "\n");
    }

    private void կոճակ(JPanel Վահանակ, String Բանալի, Runnable Գործողություն) {
        JButton կոճակ = new JButton(Պիտակ(Բանալի));
        կոճակ.addActionListener(միջերեսի_իրադարձություն -> Գործողություն.run());
        Վահանակ.add(կոճակ);
    }

    private void Բեռնում() {
        try {
            ԱՂԲՅՈՒՐ.setText(Files.readString(ֆայլապանակ.resolve(Ճանապարհ.getText()), StandardCharsets.UTF_8));
            ԱՂԲՅՈՒՐ.setCaretPosition(0);
        } catch (Exception բացառություն) { Սխալ(բացառություն); }
    }

    private boolean Պահել() {
        try {
            Path Ֆայլ = ֆայլապանակ.resolve(Ճանապարհ.getText()).normalize();
            Files.createDirectories(Ֆայլ.getParent());
            Files.writeString(Ֆայլ, ԱՂԲՅՈՒՐ.getText(), StandardCharsets.UTF_8);
            ավելացնել_ելքի_վերջում(Պիտակ("save") + ": " + Ֆայլ + "\n");
            return true;
        } catch (Exception բացառություն) { Սխալ(բացառություն); return false; }
    }

    private int Կատարել(List<String> Հրահանգ) throws Exception {
        Գործընթաց = new ProcessBuilder(Հրահանգ).directory(ֆայլապանակ.toFile()).redirectErrorStream(true).start();
        try (BufferedReader տեքստի_ընթերցիչ = new BufferedReader(new InputStreamReader(Գործընթաց.getInputStream(), StandardCharsets.UTF_8))) {
            String տեքստի_տող;
            while ((տեքստի_տող = տեքստի_ընթերցիչ.readLine()) != null) ավելացնել_ելքի_վերջում(տեքստի_տող + "\n");
        }
        int ավարտի_կոդ = Գործընթաց.waitFor();
        Գործընթաց = null;
        ավելացնել_ելքի_վերջում(Պիտակ("result") + ": " + ավարտի_կոդ + "\n");
        return ավարտի_կոդ;
    }

    private void կազմարկել_ելատեքստը(boolean Գործարկել) {
        if (!Պահել()) return;
        String Ֆայլ = ֆայլապանակ.resolve(Ճանապարհ.getText()).toString();
        String Կարգ = Անուն.getText().trim();
        String Տեքստ = հրամանի_փաստարկներ.getText();
        ֆոնային_կատարիչ.submit(() -> {
            try {
                Files.createDirectories(ֆայլապանակ.resolve("classes"));
                int ավարտի_կոդ = Կատարել(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", ֆայլապանակ.resolve("classes").toString(), Ֆայլ));
                if (Գործարկել && ավարտի_կոդ == 0) {
                    List<String> Հրահանգ = new ArrayList<>(Arrays.asList("java", "-cp", ֆայլապանակ.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", Կարգ));
                    StreamTokenizer փաստարկների_վերլուծիչ = new StreamTokenizer(new StringReader(Տեքստ));
                    փաստարկների_վերլուծիչ.resetSyntax(); փաստարկների_վերլուծիչ.wordChars(33, 65535); փաստարկների_վերլուծիչ.whitespaceChars(0, 32);
                    փաստարկների_վերլուծիչ.quoteChar('"'); փաստարկների_վերլուծիչ.quoteChar('\'');
                    while (փաստարկների_վերլուծիչ.nextToken() != StreamTokenizer.TT_EOF) Հրահանգ.add(փաստարկների_վերլուծիչ.sval);
                    Կատարել(Հրահանգ);
                }
            } catch (Exception բացառություն) { Սխալ(բացառություն); }
        });
    }

    private void Կանգառ() {
        Process ընթացիկ_գործընթաց = Գործընթաց;
        if (ընթացիկ_գործընթաց != null) {
            ընթացիկ_գործընթաց.descendants().forEach(ProcessHandle::destroyForcibly);
            ընթացիկ_գործընթաց.destroyForcibly();
        }
    }

    private void Տերմինալ() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(ֆայլապանակ.toFile()).start(); }
        catch (Exception բացառություն) { Սխալ(բացառություն); }
    }

    private void Ընտրել_նիշք() {
        JFileChooser նիշքի_ընտրության_պատուհան = new JFileChooser(ֆայլապանակ.toFile());
        if (նիշքի_ընտրության_պատուհան.showOpenDialog(պատուհան) == JFileChooser.APPROVE_OPTION) {
            Ճանապարհ.setText(նիշքի_ընտրության_պատուհան.getSelectedFile().getAbsolutePath());
            Բեռնում();
        }
    }

    private void նախապատրաստել_պատուհանը() {
        try (Reader տեքստի_ընթերցիչ = new InputStreamReader(ԾրագրավորմանԱրհեստանոց.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            միջերեսի_հաղորդագրություններ.load(տեքստի_ընթերցիչ);
            Files.createDirectories(ֆայլապանակ);
        } catch (Exception բացառություն) { throw new IllegalStateException(բացառություն); }
        պատուհան.setTitle(Պիտակ("workspace") + " · WorldOS " + Պիտակ("identity"));
        պատուհան.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        պատուհան.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent միջերեսի_իրադարձություն) {
                Կանգառ(); ֆոնային_կատարիչ.shutdownNow(); System.exit(0);
            }
        });
        ԱՂԲՅՈՒՐ.setFont(new Font("Monospaced", Font.PLAIN, 17));
        ԱՂԲՅՈՒՐ.setTabSize(4);
        Ելք.setFont(new Font("Monospaced", Font.PLAIN, 14));
        Ելք.setEditable(false);
        JPanel Վահանակ = new JPanel(new GridLayout(0, 1));
        JPanel Ֆայլ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Ֆայլ.add(new JLabel(Պիտակ("file"))); Ֆայլ.add(Ճանապարհ);
        Վահանակ.add(Ֆայլ);
        JPanel Գործիքների_վահանակ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        կոճակ(Գործիքների_վահանակ, "open", () -> Ընտրել_նիշք());
        կոճակ(Գործիքների_վահանակ, "save", () -> Պահել());
        կոճակ(Գործիքների_վահանակ, "compile", () -> կազմարկել_ելատեքստը(false));
        կոճակ(Գործիքների_վահանակ, "run", () -> կազմարկել_ելատեքստը(true));
        կոճակ(Գործիքների_վահանակ, "stop", () -> Կանգառ());
        կոճակ(Գործիքների_վահանակ, "terminal", () -> Տերմինալ());
        Վահանակ.add(Գործիքների_վահանակ);
        JPanel Նախընտրանքներ = new JPanel(new FlowLayout(FlowLayout.LEADING));
        Նախընտրանքներ.add(new JLabel(Պիտակ("class"))); Նախընտրանքներ.add(Անուն);
        Նախընտրանքներ.add(new JLabel(Պիտակ("arguments"))); Նախընտրանքներ.add(հրամանի_փաստարկներ);
        Վահանակ.add(Նախընտրանքներ);
        JSplitPane բաժանված_վահանակ = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ԱՂԲՅՈՒՐ), new JScrollPane(Ելք));
        բաժանված_վահանակ.setResizeWeight(0.72);
        պատուհան.add(Վահանակ, BorderLayout.NORTH);
        պատուհան.add(բաժանված_վահանակ, BorderLayout.CENTER);
        Վահանակ.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(Պիտակ("locale"))));
        բաժանված_վահանակ.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        ԱՂԲՅՈՒՐ.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Ելք.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension Չափս = Toolkit.getDefaultToolkit().getScreenSize();
        պատուհան.setSize(Math.min(1240, Չափս.width - 40), Math.min(760, Չափս.height - 60));
        պատուհան.setLocationRelativeTo(null);
        պատուհան.setVisible(true);
        Բեռնում();
        բաժանված_վահանակ.setDividerLocation(0.72);
        ավելացնել_ելքի_վերջում("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        ավելացնել_ելքի_վերջում(Պիտակ("help") + "\n");
    }

    public static void main(String[] հրամանի_փաստարկներ) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new ԾրագրավորմանԱրհեստանոց().նախապատրաստել_պատուհանը());
    }
}
