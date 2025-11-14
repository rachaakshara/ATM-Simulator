import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ATM_Simulator extends JFrame implements ActionListener {
    double balance = 5000;
    String lastTransaction = "No transactions yet";
    int pin = 1234;
    boolean loggedIn = false;

    JTextField pinField, amountField;
    JTextArea displayArea;
    JButton loginBtn, balanceBtn, depositBtn, withdrawBtn, lastTxnBtn, exitBtn;

    public ATM_Simulator() {
        setTitle("ATM Simulator");
        setSize(450, 550);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // light background

        JLabel title = new JLabel("ATM SIMULATOR", SwingConstants.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 24));
        title.setForeground(new Color(50, 50, 150));
        title.setBounds(50, 20, 350, 40);
        add(title);

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinLabel.setBounds(50, 80, 150, 25);
        pinLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(pinLabel);

        pinField = new JTextField();
        pinField.setBounds(200, 80, 150, 25);
        pinField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(pinField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 120, 120, 35);
        loginBtn.setBackground(new Color(173, 216, 230));
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.addActionListener(this);
        add(loginBtn);

        displayArea = new JTextArea();
        displayArea.setBounds(50, 170, 350, 120);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        displayArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2, true));
        displayArea.setBackground(new Color(245, 245, 245));
        add(displayArea);

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setBounds(50, 310, 150, 25);
        amountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(200, 310, 150, 25);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(amountField);

        balanceBtn = createButton("Balance", 350);
        depositBtn = createButton("Deposit", 390);
        withdrawBtn = createButton("Withdraw", 430);
        lastTxnBtn = createButton("Last Transaction", 470);
        exitBtn = createButton("Exit", 510);

        setVisible(true);
    }

    private JButton createButton(String text, int y) {
        JButton b = new JButton(text);
        b.setBounds(150, y, 150, 30);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(new Color(173, 216, 230));
        b.setForeground(Color.BLACK);
        b.setFocusPainted(false);
        b.addActionListener(this);
        b.setEnabled(false);
        add(b);
        return b;
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == loginBtn) {
            try {
                int enteredPin = Integer.parseInt(pinField.getText());
                if (enteredPin == pin) {
                    loggedIn = true;
                    displayArea.setText("Login Successful!\nWelcome!");
                    enableButtons(true);
                } else {
                    displayArea.setText("Incorrect PIN! Try again.");
                }
            } catch (Exception ex) {
                displayArea.setText("Please enter a valid 4-digit PIN!");
            }
        } else if (src == balanceBtn && loggedIn) {
            displayArea.setText("Current Balance: ₹" + balance);
        } else if (src == depositBtn && loggedIn) {
            try {
                double amt = Double.parseDouble(amountField.getText());
                if (amt > 0) {
                    balance += amt;
                    lastTransaction = "Deposited ₹" + amt;
                    displayArea.setText("₹" + amt + " deposited successfully!");
                    showReceipt("Deposit", amt);
                } else {
                    displayArea.setText("Enter valid amount!");
                }
            } catch (Exception ex) {
                displayArea.setText("Enter valid number!");
            }
        } else if (src == withdrawBtn && loggedIn) {
            try {
                double amt = Double.parseDouble(amountField.getText());
                if (amt > 0 && amt <= balance) {
                    balance -= amt;
                    lastTransaction = "Withdrew ₹" + amt;
                    displayArea.setText("₹" + amt + " withdrawn successfully!");
                    showReceipt("Withdrawal", amt);
                } else if (amt > balance) {
                    displayArea.setText("Insufficient balance!");
                } else {
                    displayArea.setText("Enter valid amount!");
                }
            } catch (Exception ex) {
                displayArea.setText("Enter valid number!");
            }
        } else if (src == lastTxnBtn && loggedIn) {
            displayArea.setText("Last Transaction: " + lastTransaction);
        } else if (src == exitBtn) {
            System.exit(0);
        }
    }

    void enableButtons(boolean status) {
        balanceBtn.setEnabled(status);
        depositBtn.setEnabled(status);
        withdrawBtn.setEnabled(status);
        lastTxnBtn.setEnabled(status);
        exitBtn.setEnabled(status);
    }

    void showReceipt(String type, double amt) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String dateTime = formatter.format(new Date());
        String receipt = "----- ATM RECEIPT -----\n" +
                         "Transaction: " + type + "\n" +
                         "Amount: ₹" + amt + "\n" +
                         "Balance: ₹" + balance + "\n" +
                         "Date & Time: " + dateTime + "\n" +
                         "-----------------------";
        JOptionPane.showMessageDialog(this, receipt, "Transaction Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new ATM_Simulator();
    }
}
