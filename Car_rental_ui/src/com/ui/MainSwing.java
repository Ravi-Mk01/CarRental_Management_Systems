
 package com.ui;

import javax.swing.*;
import java.awt.*;

public class MainSwing extends JFrame {
    private JButton adminBtn;
    private BackgroundPanel bgPanel;

    public MainSwing() {
    	
    	setForeground(new Color(128, 128, 128));
    	setFont(new Font("Berlin Sans FB Demi", Font.ITALIC, 15));
        setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\ash\\Desktop\\Java\\Projects\\Layered_projects\\Car_rental_ui\\images\\car-logo.jpg"));
        setBackground(new Color(15, 99, 117));
        setTitle("Car Rental System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        // Background image in CENTER
        bgPanel =    new BackgroundPanel("images/care.png");
        bgPanel.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        getContentPane().add(bgPanel, BorderLayout.CENTER);

        // Buttons panel in SOUTH
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        // Admin Button
        adminBtn = new JButton("Admin Login");
        adminBtn.setForeground(Color.WHITE);
        adminBtn.setBackground(Color.BLACK);
        adminBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        adminBtn.setFont(new Font("Segoe Print", Font.BOLD, 15));

        // Customer Button
        JButton customerBtn = new JButton("Customer Login / Signup");
        customerBtn.setForeground(Color.WHITE);
        customerBtn.setBackground(Color.BLACK);
        customerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        customerBtn.setFont(new Font("Segoe Script", Font.BOLD, 15));

        buttonPanel.add(adminBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonPanel.add(customerBtn);

        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        // Listeners
        adminBtn.addActionListener(e -> new AdminLoginDialog(this).setVisible(true));
        customerBtn.addActionListener(e -> new CustomerAuthUI().setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainSwing().setVisible(true));
    }
}

// Custom Background Panel
class BackgroundPanel extends JPanel {
    private Image backgroundImage;

    public BackgroundPanel(String imagePath) {
        try {
            this.backgroundImage = new ImageIcon(imagePath).getImage();
        } catch (Exception e) {
            e.printStackTrace();
            this.backgroundImage = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

// Admin Login Dialog
class AdminLoginDialog extends JDialog {
    public AdminLoginDialog(JFrame parent) {
        super(parent, "Admin Login", true);
        setSize(350, 200);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2, 6, 6));

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe Print", Font.BOLD, 15));
        userLabel.setForeground(Color.BLACK);
        add(userLabel);

        // Username Field
        user.setFont(new Font("Segoe Print", Font.BOLD, 15));
        add(user);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe Print", Font.BOLD, 15));
        passLabel.setForeground(Color.BLACK);
        add(passLabel);

        // Password Field
        pass.setFont(new Font("Segoe Print", Font.BOLD, 15));
        pass.setHorizontalAlignment(SwingConstants.LEFT);
        add(pass);

        // Login Button
        JButton login = new JButton("Login");
        login.setForeground(Color.WHITE);
        login.setBackground(Color.BLACK);
        login.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        login.setFont(new Font("Segoe Print", Font.BOLD, 15));

        // Cancel Button
        JButton cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(new Color(128, 0, 0)); // Dark red
        cancel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cancel.setFont(new Font("Segoe Script", Font.BOLD, 15));

        add(login);
        add(cancel);

        // Listeners
        login.addActionListener(e -> {
            com.dao.Auth_DAO auth = new com.dao.Auth_DAO();
            if (auth.adminLogin(user.getText().trim(), new String(pass.getPassword()))) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();
                new AdminDashboard().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancel.addActionListener(e -> dispose());
    }
}














