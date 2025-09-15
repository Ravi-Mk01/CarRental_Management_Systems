
package com.ui;

import com.dao.Auth_DAO;
import com.service.CustomerService;
import com.model.Customer;

import javax.swing.*;
import java.awt.*;

public class CustomerAuthUI extends JFrame {
    private final Auth_DAO auth = new Auth_DAO();
    private final CustomerService customerService = new CustomerService();

    public CustomerAuthUI() {
    	setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\ash\\Desktop\\Java\\Projects\\Layered_projects\\Car_rental_ui\\images\\cas.png"));
    	getContentPane().setBackground(new Color(210, 180, 140));
        setTitle("Customer Login / Signup");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new GridLayout(1,2));

        // Login panel
        JPanel login = new JPanel(new GridLayout(5,1,6,6));
        JTextField loginEmail = new JTextField();
        loginEmail.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        JPasswordField loginPass = new JPasswordField();
        loginPass.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        JButton loginBtn = new JButton("Login");
        loginBtn.setForeground(new Color(255, 255, 255));
        loginBtn.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 18));
        loginBtn.setBackground(new Color(0, 0, 0));
        JLabel label = new JLabel("Email:");
        label.setHorizontalAlignment(SwingConstants.LEFT);
        label.setForeground(new Color(0, 0, 0));
        label.setBackground(new Color(210, 180, 140));
        label.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 16));
        login.add(label);
        login.add(loginEmail);
        JLabel label_1 = new JLabel("Password:");
        label_1.setBackground(new Color(222, 184, 135));
        label_1.setHorizontalAlignment(SwingConstants.LEFT);
        label_1.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 16));
        login.add(label_1);
        login.add(loginPass);
        login.add(loginBtn);

        // Signup panel
        JPanel signup = new JPanel(new GridLayout(9,1,6,6));
        JTextField name = new JTextField();
        name.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 12));
        JTextField phone = new JTextField();
        phone.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 12));
        JTextField email = new JTextField();
        email.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 12));
        JPasswordField pass = new JPasswordField();
        pass.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 12));
        JButton signupBtn = new JButton("Signup");
        signupBtn.setBackground(new Color(0, 0, 0));
        signupBtn.setForeground(new Color(255, 255, 255));
        signupBtn.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 18));
        JLabel label_2 = new JLabel("Name:");
        label_2.setBackground(new Color(210, 180, 140));
        label_2.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 16));
        signup.add(label_2); signup.add(name);
        JLabel label_3 = new JLabel("Phone:");
        label_3.setBackground(new Color(210, 180, 140));
        label_3.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 16));
        signup.add(label_3); signup.add(phone);
        JLabel label_4 = new JLabel("Email:");
        label_4.setBackground(new Color(210, 180, 140));
        label_4.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 16));
        signup.add(label_4); signup.add(email);
        JLabel label_5 = new JLabel("Password:");
        label_5.setBackground(new Color(210, 180, 140));
        label_5.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 16));
        signup.add(label_5); signup.add(pass);
        signup.add(signupBtn);

        getContentPane().add(login); getContentPane().add(signup);

        loginBtn.addActionListener(e -> {
            String em = loginEmail.getText().trim();
            String pw = new String(loginPass.getPassword());
            Customer c = auth.customerLogin(em, pw);
            if (c != null) {
                JOptionPane.showMessageDialog(this, "Welcome " + c.getName());
                new CustomerDashboard(c.getId(), c.getName()).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        signupBtn.addActionListener(e -> {
            boolean ok = customerService.addCustomer(
                name.getText().trim(), phone.getText().trim(), email.getText().trim(), new String(pass.getPassword())
            );
            JOptionPane.showMessageDialog(this, ok ? "Signup successful! Please login." : "Email already exists or failed.");
        });
    }
}
