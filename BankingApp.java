import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class BankingApp extends JFrame {

    private HashMap<String, Double> accounts = new HashMap<>();
    private JTextField fromField, toField, amountField;
    private JTextArea logArea;

    public BankingApp() {
        setTitle("Banking Transaction App");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        JPanel buttonPanel = new JPanel(new FlowLayout());

        fromField = new JTextField();
        toField = new JTextField();
        amountField = new JTextField();

        inputPanel.add(new JLabel("From Account: "));
        inputPanel.add(fromField);
        inputPanel.add(new JLabel("To Account: "));
        inputPanel.add(toField);
        inputPanel.add(new JLabel("Amount: "));
        inputPanel.add(amountField);

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton transferBtn = new JButton("Transfer");
        JButton balanceBtn = new JButton("Check Balance");

        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(transferBtn);
        buttonPanel.add(balanceBtn);

        logArea = new JTextArea();
        logArea.setEditable(false);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Default Accounts
        accounts.put("A001", 1000.0);
        accounts.put("A002", 500.0);
        accounts.put("A003", 2500.0);

        log("Initialized Accounts:");
        displayBalances();

        depositBtn.addActionListener(e -> deposit());
        withdrawBtn.addActionListener(e -> withdraw());
        transferBtn.addActionListener(e -> transfer());
        balanceBtn.addActionListener(e -> checkBalance());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void deposit() {
        String acc = toField.getText().trim();
        double amt = Double.parseDouble(amountField.getText());
        accounts.put(acc, accounts.getOrDefault(acc, 0.0) + amt);
        log("Deposited ₹" + amt + " into " + acc);
        displayBalances();
    }

    private void withdraw() {
        String acc = fromField.getText().trim();
        double amt = Double.parseDouble(amountField.getText());

        if (accounts.getOrDefault(acc, 0.0) >= amt) {
            accounts.put(acc, accounts.get(acc) - amt);
            log("Withdrew ₹" + amt + " from " + acc);
        } else {
            log("❌ Withdraw failed: Insufficient balance in " + acc);
        }
        displayBalances();
    }

    private void transfer() {
        String from = fromField.getText().trim();
        String to = toField.getText().trim();
        double amt = Double.parseDouble(amountField.getText());

        if (!accounts.containsKey(from) || !accounts.containsKey(to)) {
            log("❌ Transfer failed: Account missing");
            return;
        }

        double fromBal = accounts.get(from);

        if (fromBal >= amt) {
            accounts.put(from, fromBal - amt);
            accounts.put(to, accounts.get(to) + amt);
            log("✔ Transfer: ₹" + amt + " from " + from + " to " + to);
        } else {
            log("❌ Transfer failed: Insufficient balance — ROLLBACK");
        }
        displayBalances();
    }

    private void checkBalance() {
        String acc = fromField.getText().trim();
        if (!accounts.containsKey(acc)) {
            JOptionPane.showMessageDialog(this, "Account not found!");
            return;
        }
        JOptionPane.showMessageDialog(this, acc + " Balance: ₹" + accounts.get(acc));
    }

    private void displayBalances() {
        log("\n--- Current Account Balances ---");
        accounts.forEach((k, v) -> log(k + ": ₹" + v));
        log("--------------------------------\n");
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankingApp::new);
    }
}
