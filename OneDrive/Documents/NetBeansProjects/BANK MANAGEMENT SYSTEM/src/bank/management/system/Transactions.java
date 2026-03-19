package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Transactions extends JFrame implements ActionListener {

    JButton deposit, withdrawal, fastCash, miniStatement, pinChange, balanceEnquiry, exit;
    String pinNumber;

    // Constructor with pinNumber as parameter
    public Transactions(String pinNumber) {
        this.pinNumber = pinNumber;
        initializeUI(); // Initialize the UI elements
    }

    // Method to set up the user interface
    private void initializeUI() {
        setLayout(null);

        // Background Image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon resizedIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(resizedIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Heading Label
        JLabel heading = new JLabel("Please Select Your Transaction");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("System", Font.BOLD, 16));
        heading.setBounds(235, 400, 700, 35);
        backgroundLabel.add(heading);

        // Buttons for transactions
        deposit = createButton("DEPOSIT", 170, 499, backgroundLabel);
        withdrawal = createButton("CASH WITHDRAWAL", 390, 499, backgroundLabel);
        fastCash = createButton("FAST CASH", 170, 543, backgroundLabel);
        miniStatement = createButton("MINI STATEMENT", 390, 543, backgroundLabel);
        pinChange = createButton("PIN CHANGE", 170, 588, backgroundLabel);
        balanceEnquiry = createButton("BALANCE ENQUIRY", 390, 588, backgroundLabel);
        exit = createButton("EXIT", 390, 633, backgroundLabel);

        // Frame Settings
        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }

    // Helper method to create buttons and add them to a container
    private JButton createButton(String text, int x, int y, Container container) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 150, 35);
        button.addActionListener(this);
        container.add(button);
        return button;
    }

    // Action event handling
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(pinNumber).setVisible(true);
        } else if (ae.getSource() == withdrawal) {
            setVisible(false);
            new Withdrawl(pinNumber).setVisible(true);
        } else if (ae.getSource() == fastCash) {
            setVisible(false);
            new FastCash(pinNumber).setVisible(true);
        } else if (ae.getSource() == miniStatement) {
            new MiniStatement(pinNumber).setVisible(true);
        } else if (ae.getSource() == pinChange) {
            setVisible(false);
            new PinChange(pinNumber).setVisible(true);
        } else if (ae.getSource() == balanceEnquiry) {
            setVisible(false);
            new BalanceEnquiry(pinNumber).setVisible(true);
        } else if (ae.getSource() == exit) {
            System.exit(0);
        }
    }

    // Main method for testing the frame
    public static void main(String[] args) {
        new Transactions("").setVisible(true);
    }
}
