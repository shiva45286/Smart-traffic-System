package fraud;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FraudUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Fraud Detection Dashboard");
        frame.setSize(600, 500);
        frame.setLayout(new GridLayout(8, 2));

        JTextField userField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField locationField = new JTextField();
        JTextArea output = new JTextArea();

        JButton checkBtn = new JButton("Check Transaction");
        JButton viewBtn = new JButton("View All");
        JButton searchBtn = new JButton("Search User");
        JButton statsBtn = new JButton("View Stats");

        frame.add(new JLabel("User ID"));
        frame.add(userField);

        frame.add(new JLabel("Amount"));
        frame.add(amountField);

        frame.add(new JLabel("Location"));
        frame.add(locationField);

        frame.add(checkBtn);
        frame.add(viewBtn);
        frame.add(searchBtn);
        frame.add(statsBtn);

        frame.add(new JLabel("Output"));
        frame.add(new JScrollPane(output));

        // CHECK
        checkBtn.addActionListener(e -> {
            try {
                FraudSystem.Transaction tx = new FraudSystem.Transaction(
                        userField.getText(),
                        Double.parseDouble(amountField.getText()),
                        locationField.getText(),
                        System.currentTimeMillis()
                );

                boolean fraud = FraudSystem.FraudRules.fraudCheck.test(tx);

                FraudSystem.FraudRecord record =
                        new FraudSystem.FraudRecord(
                                tx.userId, tx.amount, tx.location, tx.timestamp, fraud
                        );

                FraudSystem.saveToDB(record);

                output.setText(fraud ? "🚨 FRAUD DETECTED\n" + record :
                        "✅ SAFE TRANSACTION\n" + record);

            } catch (Exception ex) {
                output.setText("Invalid input");
            }
        });

        // VIEW ALL
        viewBtn.addActionListener(e -> {
            JTable table = new JTable(
                    FraudSystem.getAllTransactions(),
                    new String[]{"ID", "User", "Amount", "Location", "Fraud"}
            );
            JOptionPane.showMessageDialog(null, new JScrollPane(table));
        });

        // SEARCH
        searchBtn.addActionListener(e -> {
            JTable table = new JTable(
                    FraudSystem.searchUser(userField.getText()),
                    new String[]{"ID", "Amount", "Location", "Fraud"}
            );
            JOptionPane.showMessageDialog(null, new JScrollPane(table));
        });

        // STATS
        statsBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, FraudSystem.getStats());
        });

        frame.setVisible(true);
    }
}