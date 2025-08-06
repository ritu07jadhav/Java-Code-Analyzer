package myLearning;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.border.TitledBorder;


public class SelfLearningGUI extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SelfLearningGUI().setVisible(true));
    }

    public SelfLearningGUI() {
        setTitle("💡 Java Code Explainer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ✨ Custom Dark Theme Colors
        Color bgColor = new Color(30, 30, 30);         // Background
        Color fgColor = new Color(235, 235, 235);      // Foreground (text)
        Color accentColor = new Color(0, 123, 255);    // Blue accent
        Color errorColor = new Color(180, 30, 30);     // Red for "Clear" button

        // 🔹 Title Label
        JLabel titleLabel = new JLabel("Java Code Explainer", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(fgColor);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        add(titleLabel, BorderLayout.NORTH);


     // 🔹 Input Text Area
        inputArea = new JTextArea(20, 50);
        inputArea.setFont(new Font("Consolas", Font.BOLD, 16));                 // Bold + bigger font
        inputArea.setForeground(new Color(255, 255, 255));                      // White text
        inputArea.setBackground(new Color(20, 20, 20));                         // Dark background
        inputArea.setCaretColor(new Color(255, 255, 255));                      // White caret

        TitledBorder inputBorder = BorderFactory.createTitledBorder("Paste Java Code");
        inputBorder.setTitleColor(Color.WHITE);                                // White title
        inputArea.setBorder(inputBorder);

        JScrollPane inputScroll = new JScrollPane(inputArea);



// 🔹 Output Text Area
        outputArea = new JTextArea(20, 50);
        outputArea.setFont(new Font("Consolas", Font.BOLD, 16));
        outputArea.setForeground(new Color(255, 255, 255));
        outputArea.setBackground(new Color(20, 20, 20));
        outputArea.setCaretColor(new Color(255, 255, 255));

        TitledBorder border = BorderFactory.createTitledBorder("Explanation Output");
        border.setTitleColor(Color.WHITE);
        outputArea.setBorder(border);

        JScrollPane outputScroll = new JScrollPane(outputArea);


        // 🔹 Horizontal Split
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, inputScroll, outputScroll);
        splitPane.setDividerLocation(500);  // Set initial divider location
        splitPane.setResizeWeight(0.5);
        splitPane.setBackground(bgColor);
        add(splitPane, BorderLayout.CENTER);

        // 🔹 Buttons
        JButton analyzeBtn = createStyledButton("Analyze Code", accentColor, fgColor);
        JButton clearBtn = createStyledButton("Clear All", errorColor, fgColor);

        analyzeBtn.addActionListener(e -> analyzeCode());
        clearBtn.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bgColor);
        buttonPanel.add(analyzeBtn);
        buttonPanel.add(clearBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // 🔹 Frame Background
        getContentPane().setBackground(bgColor);
    }

    private void analyzeCode() {
        outputArea.setText("");
        ArrayList<String> codeLines = new ArrayList<>();
        String[] lines = inputArea.getText().split("\\n");

        try (FileWriter writer = new FileWriter("explanation_output.txt")) {
            int lineNum = 1;
            for (String line : lines) {
                codeLines.add(line);
                String explanation = "Line " + lineNum + ": ";
                explanation += SelfLearningLogic.explainLine(line);
                outputArea.append(explanation + "\n");
                writer.write(explanation + "\n");
                lineNum++;
            }
            JOptionPane.showMessageDialog(this, "✅ Done! Output saved to explanation_output.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            outputArea.append("❌ Error saving file: " + e.getMessage());
        }
    }

    private void styleTextArea(JTextArea area, Color fg, Color bg) {
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setForeground(fg);
        area.setBackground(bg);
        area.setCaretColor(fg);
        area.setMargin(new Insets(10, 10, 10, 10));
    }

    private JButton createStyledButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }
}
