// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CAN.l_yue;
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
public final class 程式工作間 {
    private final JFrame 主視窗 = new JFrame();
    private final JTextArea 原始碼 = new JTextArea();
    private final JTextArea 輸出文字 = new JTextArea();
    private final JTextField 檔案路徑 = new JTextField("原始碼.java", 26);
    private final JTextField 名稱 = new JTextField("原始碼", 15);
    private final JTextField 指令參數 = new JTextField(25);
    private final Properties 介面訊息 = new Properties();
    private final Path 目錄 = Paths.get(System.getProperty("user.home"), "workspace");
    private final ExecutorService 背景工作執行器 = Executors.newSingleThreadExecutor();
    private volatile Process 子程序;

    private String 標籤文字(String 訊息鍵) {
        return 介面訊息.getProperty(訊息鍵, 訊息鍵);
    }

    private void 加到輸出尾(String 文字) {
        SwingUtilities.invokeLater(() -> {
            輸出文字.append(文字);
            輸出文字.setCaretPosition(輸出文字.getDocument().getLength());
        });
    }

    private void 顯示錯誤(Exception 例外情況) {
        加到輸出尾(標籤文字("error") + ": " + 例外情況.toString() + "\n");
    }

    private void 按鈕(JPanel 控制面板, String 訊息鍵, Runnable 操作) {
        JButton 按鈕 = new JButton(標籤文字(訊息鍵));
        按鈕.addActionListener(介面事件 -> 操作.run());
        控制面板.add(按鈕);
    }

    private void 載入原始碼() {
        try {
            原始碼.setText(Files.readString(目錄.resolve(檔案路徑.getText()), StandardCharsets.UTF_8));
            原始碼.setCaretPosition(0);
        } catch (Exception 例外情況) { 顯示錯誤(例外情況); }
    }

    private boolean 儲存檔案() {
        try {
            Path 檔案 = 目錄.resolve(檔案路徑.getText()).normalize();
            Files.createDirectories(檔案.getParent());
            Files.writeString(檔案, 原始碼.getText(), StandardCharsets.UTF_8);
            加到輸出尾(標籤文字("save") + ": " + 檔案 + "\n");
            return true;
        } catch (Exception 例外情況) { 顯示錯誤(例外情況); return false; }
    }

    private int 執行指令(List<String> 指令) throws Exception {
        子程序 = new ProcessBuilder(指令).directory(目錄.toFile()).redirectErrorStream(true).start();
        try (BufferedReader 文字讀取器 = new BufferedReader(new InputStreamReader(子程序.getInputStream(), StandardCharsets.UTF_8))) {
            String 一行文字;
            while ((一行文字 = 文字讀取器.readLine()) != null) 加到輸出尾(一行文字 + "\n");
        }
        int 結束狀態碼 = 子程序.waitFor();
        子程序 = null;
        加到輸出尾(標籤文字("result") + ": " + 結束狀態碼 + "\n");
        return 結束狀態碼;
    }

    private void 編譯原始碼(boolean 執行程式) {
        if (!儲存檔案()) return;
        String 檔案 = 目錄.resolve(檔案路徑.getText()).toString();
        String 類別名 = 名稱.getText().trim();
        String 文字 = 指令參數.getText();
        背景工作執行器.submit(() -> {
            try {
                Files.createDirectories(目錄.resolve("classes"));
                int 結束狀態碼 = 執行指令(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", "/opt/worldos/edition.jar",
                        "-d", 目錄.resolve("classes").toString(), 檔案));
                if (執行程式 && 結束狀態碼 == 0) {
                    List<String> 指令 = new ArrayList<>(Arrays.asList("java", "-cp", 目錄.resolve("classes")
                            + File.pathSeparator + "/opt/worldos/edition.jar", 類別名));
                    StreamTokenizer 參數分析器 = new StreamTokenizer(new StringReader(文字));
                    參數分析器.resetSyntax(); 參數分析器.wordChars(33, 65535); 參數分析器.whitespaceChars(0, 32);
                    參數分析器.quoteChar('"'); 參數分析器.quoteChar('\'');
                    while (參數分析器.nextToken() != StreamTokenizer.TT_EOF) 指令.add(參數分析器.sval);
                    執行指令(指令);
                }
            } catch (Exception 例外情況) { 顯示錯誤(例外情況); }
        });
    }

    private void 停止程序() {
        Process 而家嘅程序 = 子程序;
        if (而家嘅程序 != null) {
            而家嘅程序.descendants().forEach(ProcessHandle::destroyForcibly);
            而家嘅程序.destroyForcibly();
        }
    }

    private void 開終端機() {
        try { new ProcessBuilder("xterm", "-fa", "monospace", "-fs", "12", "-e", "/bin/sh")
                .directory(目錄.toFile()).start(); }
        catch (Exception 例外情況) { 顯示錯誤(例外情況); }
    }

    private void 揀檔案() {
        JFileChooser 揀檔案視窗 = new JFileChooser(目錄.toFile());
        if (揀檔案視窗.showOpenDialog(主視窗) == JFileChooser.APPROVE_OPTION) {
            檔案路徑.setText(揀檔案視窗.getSelectedFile().getAbsolutePath());
            載入原始碼();
        }
    }

    private void 設定主視窗() {
        try (Reader 文字讀取器 = new InputStreamReader(程式工作間.class.getResourceAsStream("/messages.properties"), StandardCharsets.UTF_8)) {
            介面訊息.load(文字讀取器);
            Files.createDirectories(目錄);
        } catch (Exception 例外情況) { throw new IllegalStateException(例外情況); }
        主視窗.setTitle(標籤文字("workspace") + " · WorldOS " + 標籤文字("identity"));
        主視窗.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        主視窗.addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent 介面事件) {
                停止程序(); 背景工作執行器.shutdownNow(); System.exit(0);
            }
        });
        原始碼.setFont(new Font("Monospaced", Font.PLAIN, 17));
        原始碼.setTabSize(4);
        輸出文字.setFont(new Font("Monospaced", Font.PLAIN, 14));
        輸出文字.setEditable(false);
        JPanel 控制面板 = new JPanel(new GridLayout(0, 1));
        JPanel 檔案 = new JPanel(new FlowLayout(FlowLayout.LEADING));
        檔案.add(new JLabel(標籤文字("file"))); 檔案.add(檔案路徑);
        控制面板.add(檔案);
        JPanel 工具列 = new JPanel(new FlowLayout(FlowLayout.LEADING));
        按鈕(工具列, "open", () -> 揀檔案());
        按鈕(工具列, "save", () -> 儲存檔案());
        按鈕(工具列, "compile", () -> 編譯原始碼(false));
        按鈕(工具列, "run", () -> 編譯原始碼(true));
        按鈕(工具列, "stop", () -> 停止程序());
        按鈕(工具列, "terminal", () -> 開終端機());
        控制面板.add(工具列);
        JPanel 執行設定 = new JPanel(new FlowLayout(FlowLayout.LEADING));
        執行設定.add(new JLabel(標籤文字("class"))); 執行設定.add(名稱);
        執行設定.add(new JLabel(標籤文字("arguments"))); 執行設定.add(指令參數);
        控制面板.add(執行設定);
        JSplitPane 分割窗格 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(原始碼), new JScrollPane(輸出文字));
        分割窗格.setResizeWeight(0.72);
        主視窗.add(控制面板, BorderLayout.NORTH);
        主視窗.add(分割窗格, BorderLayout.CENTER);
        控制面板.applyComponentOrientation(ComponentOrientation.getOrientation(Locale.forLanguageTag(標籤文字("locale"))));
        分割窗格.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        // Source code has its own bidirectional ordering; do not reverse the source editor.
        原始碼.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        輸出文字.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        Dimension 檔案大小 = Toolkit.getDefaultToolkit().getScreenSize();
        主視窗.setSize(Math.min(1240, 檔案大小.width - 40), Math.min(760, 檔案大小.height - 60));
        主視窗.setLocationRelativeTo(null);
        主視窗.setVisible(true);
        載入原始碼();
        分割窗格.setDividerLocation(0.72);
        加到輸出尾("OpenJDK " + System.getProperty("java.version") + " · " + System.getProperty("os.name") + "\n");
        加到輸出尾(標籤文字("help") + "\n");
    }

    public static void main(String[] 指令參數) {
        Locale.setDefault(Locale.forLanguageTag(System.getProperty("worldos.locale", "en")));
        SwingUtilities.invokeLater(() -> new 程式工作間().設定主視窗());
    }
}
