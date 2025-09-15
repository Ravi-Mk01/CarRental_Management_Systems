
package com.ui;

import com.model.Car;
import com.service.CarService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import javax.swing.border.EtchedBorder;
import org.eclipse.wb.swing.FocusTraversalOnArray;

public class AdminDashboard extends JFrame {
    private final CarService carService = new CarService();
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID","Brand","Model","Reg No","Rent/Day","Status"}, 0);
    private final JTable table = new JTable(tableModel);
    private JLabel lblBrand;

    public AdminDashboard() {
    	setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\ash\\Desktop\\Java\\Projects\\Layered_projects\\Car_rental_ui\\images\\admin-icon-vector.jpg"));
    	setFont(new Font("Castellar", Font.BOLD | Font.ITALIC, 13));
        setTitle("Admin Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // Top controls
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(new Color(192, 192, 192));
        JTextField brand = new JTextField(8);
        JTextField model = new JTextField(8);
        JTextField reg = new JTextField(8);
        JTextField rent = new JTextField(6);
        JButton add = new JButton("Add Car");
        add.setBackground(new Color(0, 0, 0));
        add.setForeground(new Color(255, 255, 255));
        add.setFont(new Font("Segoe Print", Font.BOLD, 12));
        lblBrand = new JLabel("Brand:");
        lblBrand.setForeground(Color.BLACK);
        lblBrand.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        lblBrand.setBackground(new Color(255, 255, 255));
        lblBrand.setVerifyInputWhenFocusTarget(false);
        lblBrand.setToolTipText("");
        top.add(lblBrand); top.add(brand);
        JLabel label = new JLabel("Model:");
        label.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 12));
        top.add(label); top.add(model);
        JLabel label_1 = new JLabel("Reg No:");
        label_1.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        top.add(label_1); top.add(reg);
        JLabel label_2 = new JLabel("Rent/Day:");
        label_2.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 12));
        top.add(label_2); top.add(rent);
        top.add(add);

        // Mid controls
        JPanel mid = new JPanel(new FlowLayout(FlowLayout.LEFT));
        mid.setBackground(new Color(192, 192, 192));
        JButton showAll = new JButton("Show All");
        showAll.setBackground(new Color(0, 0, 0));
        showAll.setForeground(new Color(255, 255, 255));
        showAll.setFont(new Font("Segoe Print", Font.BOLD, 12));
        JButton showAvail = new JButton("Available");
        showAvail.setFont(new Font("Segoe Print", Font.BOLD, 12));
        showAvail.setForeground(new Color(255, 255, 255));
        showAvail.setBackground(new Color(0, 0, 0));
        JButton showBooked = new JButton("Booked");
        showBooked.setBackground(new Color(0, 0, 0));
        showBooked.setForeground(new Color(255, 255, 255));
        showBooked.setFont(new Font("Segoe Print", Font.BOLD, 12));
        JTextField removeId = new JTextField(5);
        JButton remove = new JButton("Remove by ID");
        remove.setBackground(new Color(0, 0, 0));
        remove.setForeground(new Color(255, 255, 255));
        remove.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        JTextField updId = new JTextField(5);
        JTextField updRent = new JTextField(6);
        JButton update = new JButton("Update Rent");
        update.setBackground(new Color(0, 0, 0));
        update.setForeground(new Color(255, 255, 255));
        update.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 11));
        mid.add(showAll); mid.add(showAvail); mid.add(showBooked);
        JLabel lblCarId = new JLabel("Car  ID:");
        lblCarId.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 11));
        lblCarId.setForeground(new Color(0, 0, 0));
        mid.add(lblCarId); mid.add(removeId); mid.add(remove);
        JLabel lblCarId_1 = new JLabel("Car ID:");
        lblCarId_1.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 11));
        lblCarId_1.setForeground(new Color(0, 0, 0));
        mid.add(lblCarId_1); mid.add(updId);
        JLabel label_5 = new JLabel("New Rent:");
        label_5.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 11));
        mid.add(label_5); mid.add(updRent); mid.add(update);

        // Table
        getContentPane().add(top, BorderLayout.NORTH);
        table.setFont(new Font("Tw Cen MT", Font.BOLD | Font.ITALIC, 13));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(new Color(192, 192, 192));
        scrollPane.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 13));
        scrollPane.setForeground(new Color(245, 222, 179));
        scrollPane.setBorder(new EtchedBorder(EtchedBorder.RAISED, new Color(64, 64, 64), new Color(64, 64, 64)));
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        scrollPane.setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{table}));
        getContentPane().add(mid, BorderLayout.SOUTH);

        // Actions
        add.addActionListener(e -> {
            try {
                String b = brand.getText().trim();
                String m = model.getText().trim();
                String r = reg.getText().trim();
                double rentVal = Double.parseDouble(rent.getText().trim());
                boolean ok = carService.addCar(b, m, r, rentVal);
                JOptionPane.showMessageDialog(this, ok ? "Car added!" : "Failed to add car.");
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        });

        showAll.addActionListener(e -> load(carService.allCars()));
        showAvail.addActionListener(e -> load(carService.availableCars()));
        showBooked.addActionListener(e -> load(carService.bookedCars()));

        remove.addActionListener(e -> {
            try {
                int id = Integer.parseInt(removeId.getText().trim());
                boolean ok = carService.removeCar(id);
                JOptionPane.showMessageDialog(this, ok ? "Removed!" : "Remove failed");
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        });

        update.addActionListener(e -> {
            try {
                int id = Integer.parseInt(updId.getText().trim());
                double newRent = Double.parseDouble(updRent.getText().trim());
                boolean ok = carService.updateRent(id, newRent);
                JOptionPane.showMessageDialog(this, ok ? "Updated!" : "Update failed");
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        });

        refreshAll();
    }

    private void refreshAll() { load(carService.allCars()); }

    private void load(List<Car> cars) {
        tableModel.setRowCount(0);
        for (Car c : cars) {
            tableModel.addRow(new Object[]{c.getId(), c.getBrand(), c.getModel(), c.getRegNo(), c.getRentPerDay(), c.getStatus()});
        }
    }
}
