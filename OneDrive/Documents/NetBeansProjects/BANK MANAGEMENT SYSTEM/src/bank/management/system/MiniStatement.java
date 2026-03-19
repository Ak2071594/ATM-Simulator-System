package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {
    String pinnumber;

    MiniStatement(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("Mini Statement");
        setLayout(null);

        // Bank Name Label
        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 200, 20);
        bank.setFont(new Font("Raleway", Font.BOLD, 16));
        add(bank);

        // Card Number Label
        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        // Mini Statement Content
        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 200);
        mini.setFont(new Font("Raleway", Font.PLAIN, 12));
        add(mini);

        // Balance Label
        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 300, 20);
        balance.setFont(new Font("Raleway", Font.BOLD, 14));
        add(balance);

        // Fetch Card Details
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("cardnumber");
                card.setText("Card Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        // Fetch Transactions and Calculate Balance
        int bal = 0;
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
            StringBuilder statement = new StringBuilder("<html>");
            while (rs.next()) {
                statement.append(rs.getString("date")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                         .append(rs.getString("type")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                         .append(rs.getString("amount")).append("<br><br>");
                if (rs.getString("type").equals("Deposit")) {
                    bal += Integer.parseInt(rs.getString("amount"));
                } else {
                    bal -= Integer.parseInt(rs.getString("amount"));
                }
            }
            statement.append("</html>");
            mini.setText(statement.toString());
            balance.setText("Your Current Balance: Rs " + bal);
        } catch (Exception e) {
            System.out.println(e);
        }

        // Frame Settings
        setSize(400, 600);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}
