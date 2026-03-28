
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InterestCalculator extends JFrame {
    private JTextField principalField, rateField, timeField;
    private JLabel resultLabel;
    
    public InterestCalculator() {
        setTitle("Simple Interest Calculator");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 5, 5));
        
        // Input fields
        add(new JLabel("Principal Amount ($):"));
        principalField = new JTextField();
        add(principalField);
        
        add(new JLabel("Interest Rate (%):"));
        rateField = new JTextField();
        add(rateField);
        
        add(new JLabel("Time (years):"));
        timeField = new JTextField();
        add(timeField);
        
        // Calculate button
        JButton calculateButton = new JButton("Calculate Interest");
        add(calculateButton);
        
        // Result display
        resultLabel = new JLabel("", JLabel.CENTER);
        add(resultLabel);
        
        // Clear button
        JButton clearButton = new JButton("Clear");
        add(clearButton);
        
        calculateButton.addActionListener(e -> calculate());
        clearButton.addActionListener(e -> clear());
    }
    
    private void calculate() {
        try {
            double principal = Double.parseDouble(principalField.getText());
            double rate = Double.parseDouble(rateField.getText());
            double time = Double.parseDouble(timeField.getText());
            
            double interest = (principal * rate * time) / 100;
            double total = principal + interest;
            
            resultLabel.setText("<html>Interest: $" + String.format("%.2f", interest) +
                               "<br>Total: $" + String.format("%.2f", total) + "</html>");
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers!");
        }
    }
    
    private void clear() {
        principalField.setText("");
        rateField.setText("");
        timeField.setText("");
        resultLabel.setText("");
    }
    
    public static void main(String[] args) {
        new InterestCalculator().setVisible(true);
    }
}
