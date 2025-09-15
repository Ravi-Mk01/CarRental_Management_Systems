package com.ui;

import com.model.Car;
import com.dao.BookingDAO;
import com.dao.CarDAO;
import com.model.Booking;
import com.service.CarService;
import com.service.BookingService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.awt.Window.Type;

public class CustomerDashboard extends JFrame {
    private final int customerId;
    private final String customerName;
    private final CarService carService = new CarService();
    private final BookingService bookingService = new BookingService();

    // Models
    private final DefaultTableModel carModel = new DefaultTableModel(
            new String[]{"ID","Brand","Model","Reg No","Rent/Day"}, 0
    );
    private final JTable carTable = new JTable(carModel);   

    private final DefaultTableModel myModel = new DefaultTableModel(
            new String[]{"ID","Car ID","Start","End","Total","Status"}, 0
    );
    private final JTable myTable = new JTable(myModel);

    public CustomerDashboard(int customerId, String customerName) {
    	setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\ash\\Desktop\\Java\\Projects\\Layered_projects\\Car_rental_ui\\images\\cutmer.png"));
        this.customerId = customerId;
        this.customerName = customerName;
        setTitle("Customer Dashboard - " + customerName);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // Top - booking controls
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(new Color(192, 192, 192));
        JTextField carId = new JTextField(5);
        JTextField start = new JTextField(10);
        JTextField end = new JTextField(10);
        JButton book = new JButton("Book Car");
        book.setBackground(new Color(0, 0, 0));
        book.setForeground(new Color(255, 255, 255));
        book.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));

        JTextField cancelId = new JTextField(5);
        JTextField cancelCarId = new JTextField(5);
        JButton cancel = new JButton("Cancel Booking");
        cancel.setBackground(new Color(0, 0, 0));
        cancel.setForeground(new Color(255, 255, 255));
        cancel.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));

        JLabel label = new JLabel("Car ID:");
        label.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label); top.add(carId);

        JLabel label_1 = new JLabel("Start (YYYY-MM-DD):");
        label_1.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_1); top.add(start);

        JLabel label_2 = new JLabel("End (YYYY-MM-DD):");
        label_2.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_2); top.add(end);
        top.add(book);

        JLabel label_3 = new JLabel("Booking ID:");
        label_3.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_3); top.add(cancelId);

        JLabel label_4 = new JLabel("Car ID:");
        label_4.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_4); top.add(cancelCarId);
        top.add(cancel);

        carTable.setFont(new Font("Tw Cen MT", Font.BOLD | Font.ITALIC, 13));
        carTable.setBackground(new Color(255, 255, 255));

        // Center split
        JScrollPane scrollPane = new JScrollPane(carTable);
        myTable.setFont(new Font("Tw Cen MT", Font.BOLD | Font.ITALIC, 13));
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
            scrollPane, new JScrollPane(myTable));
        split.setDividerLocation(280);

        // Bottom controls
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setBackground(new Color(192, 192, 192));
        JButton refreshAvail = new JButton("Refresh Available Cars");
        refreshAvail.setBackground(new Color(0, 0, 0));
        refreshAvail.setForeground(new Color(255, 255, 255));
        refreshAvail.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));

        JButton refreshMy = new JButton("Refresh My Bookings");
        refreshMy.setBackground(new Color(0, 0, 0));
        refreshMy.setForeground(new Color(255, 255, 255));
        refreshMy.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));

        bottom.add(refreshAvail); bottom.add(refreshMy);

        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);

        // Load initial data
        refreshAvailable();
        refreshMine();

        // Actions
        book.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(carId.getText().trim());
                Booking b = bookingService.book(customerId, cid, start.getText().trim(), end.getText().trim());
                if (b != null) {
                    JOptionPane.showMessageDialog(this, "Booked! Total: " + b.getTotalPrice() + " (ID: " + b.getId() + ")");
                    refreshAvailable();
                    refreshMine();
                } else {
                    JOptionPane.showMessageDialog(this, "Booking failed or car not available.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        });

        cancel.addActionListener(e -> {
            try {
                int bid = Integer.parseInt(cancelId.getText().trim());
                int cid = Integer.parseInt(cancelCarId.getText().trim());
                boolean ok = bookingService.cancel(bid, cid);
                JOptionPane.showMessageDialog(this, ok ? "Cancelled!" : "Cancel failed.");
                refreshAvailable();
                refreshMine();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        refreshAvail.addActionListener(e -> refreshAvailable());
        refreshMy.addActionListener(e -> refreshMine());
    }

    private void refreshAvailable() {
        List<Car> cars = carService.availableCars();
        System.out.println("Available cars: " + cars.size()); // Debug print
        loadCars(cars);
    }

    private void refreshMine() {
        List<Booking> list = bookingService.myBookings(customerId);
        System.out.println("My bookings: " + list.size()); // Debug print
        myModel.setRowCount(0);
        for (Booking b : list) {
            myModel.addRow(new Object[]{
                    b.getId(), b.getCarId(), b.getStartDate(), b.getEndDate(), b.getTotalPrice(), b.getStatus()
            });
        }
    }

    private void loadCars(List<Car> cars) {
        carModel.setRowCount(0);
        for (Car c : cars) {
            carModel.addRow(new Object[]{
                    c.getId(), c.getBrand(), c.getModel(), c.getRegNo(), c.getRentPerDay()
            });
        }
    }
    
  
}






















/*
package com.ui;

import com.model.Car;
import com.model.Booking;
import com.service.CarService;
import com.service.BookingService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerDashboard extends JFrame {
    private final int customerId;
    private final String customerName;
    private final CarService carService = new CarService();
    private final BookingService bookingService = new BookingService();

    private final DefaultTableModel carModel = new DefaultTableModel(new String[]{"ID","Brand","Model","Reg No","Rent/Day"}, 0);
    private final JTable carTable = new JTable(new DefaultTableModel(
    	new Object[][] {
    	},
    	new String[] {
    		"ID", "Brand", "Model", "Reg No", "Rent/Day"
    	}
    ));

    private final DefaultTableModel myModel = new DefaultTableModel(new String[]{"ID","Car ID","Start","End","Total","Status"}, 0);
    private final JTable myTable = new JTable(myModel);

    public CustomerDashboard(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        setTitle("Customer Dashboard - " + customerName);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // Top - booking controls
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(new Color(222, 184, 135));
        JTextField carId = new JTextField(5);
        JTextField start = new JTextField(10);
        JTextField end = new JTextField(10);
        JButton book = new JButton("Book Car");
        book.setBackground(new Color(0, 0, 0));
        book.setForeground(new Color(255, 255, 255));
        book.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        JTextField cancelId = new JTextField(5);
        JTextField cancelCarId = new JTextField(5);
        JButton cancel = new JButton("Cancel Booking");
        cancel.setBackground(new Color(0, 0, 0));
        cancel.setForeground(new Color(255, 255, 255));
        cancel.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        JLabel label = new JLabel("Car ID:");
        label.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label); top.add(carId);
        JLabel label_1 = new JLabel("Start (YYYY-MM-DD):");
        label_1.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_1); top.add(start);
        JLabel label_2 = new JLabel("End (YYYY-MM-DD):");
        label_2.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_2); top.add(end);
        top.add(book);
        JLabel label_3 = new JLabel("Booking ID:");
        label_3.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        label_3.setBackground(new Color(255, 255, 255));
        label_3.setForeground(new Color(0, 0, 0));
        top.add(label_3); top.add(cancelId);
        JLabel label_4 = new JLabel("Car ID:");
        label_4.setFont(new Font("Segoe Script", Font.BOLD | Font.ITALIC, 11));
        top.add(label_4); top.add(cancelCarId);
        top.add(cancel);
        carTable.setSurrendersFocusOnKeystroke(true);
        carTable.setFillsViewportHeight(true);
        carTable.setColumnSelectionAllowed(true);
        carTable.setCellSelectionEnabled(true);
        carTable.setFont(new Font("Segoe UI Symbol", Font.BOLD | Font.ITALIC, 12));
        carTable.setBackground(new Color(255, 255, 255));

        // Center split
        JScrollPane scrollPane = new JScrollPane(carTable);
        scrollPane.setEnabled(false);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
            scrollPane, new JScrollPane(myTable));
        split.setDividerLocation(280);

        // Bottom controls
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setBackground(new Color(222, 184, 135));
        JButton refreshAvail = new JButton("Refresh Available Cars");
        refreshAvail.setBackground(new Color(0, 0, 0));
        refreshAvail.setForeground(new Color(255, 255, 255));
        refreshAvail.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        JButton refreshMy = new JButton("Refresh My Bookings");
        refreshMy.setBackground(new Color(0, 0, 0));
        refreshMy.setFont(new Font("Segoe Print", Font.BOLD | Font.ITALIC, 12));
        refreshMy.setForeground(new Color(255, 255, 255));
        bottom.add(refreshAvail); bottom.add(refreshMy);

        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);

        // Actions
        refreshAvailable();
        refreshMine();

        book.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(carId.getText().trim());
                Booking b = bookingService.book(customerId, cid, start.getText().trim(), end.getText().trim());
                if (b != null) {
                    JOptionPane.showMessageDialog(this, "Booked! Total: " + b.getTotalPrice() + " (ID: " + b.getId() + ")");
                    refreshAvailable();
                    refreshMine();
                } else {
                    JOptionPane.showMessageDialog(this, "Booking failed or car not available.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        });

        cancel.addActionListener(e -> {
            try {
                int bid = Integer.parseInt(cancelId.getText().trim());
                int cid = Integer.parseInt(cancelCarId.getText().trim());
                boolean ok = bookingService.cancel(bid, cid);
                JOptionPane.showMessageDialog(this, ok ? "Cancelled!" : "Cancel failed.");
                refreshAvailable();
                refreshMine();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        refreshAvail.addActionListener(e -> refreshAvailable());
        refreshMy.addActionListener(e -> refreshMine());
    }

    private void refreshAvailable() {
        loadCars(carService.availableCars());
    }

    private void refreshMine() {
        List<Booking> list = bookingService.myBookings(customerId);
        myModel.setRowCount(0);
        for (Booking b : list) {
            myModel.addRow(new Object[]{b.getId(), b.getCarId(), b.getStartDate(), b.getEndDate(), b.getTotalPrice(), b.getStatus()});
        }
    }

    private void loadCars(List<Car> cars) {
        carModel.setRowCount(0);
        for (Car c : cars) {
            carModel.addRow(new Object[]{c.getId(), c.getBrand(), c.getModel(), c.getRegNo(), c.getRentPerDay()});
        }
    }
}*/
