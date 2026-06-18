package HotelReservationSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class HotelDashboard extends JFrame implements ActionListener {

    JTextField nameField, checkInField, checkOutField, searchField;
    JComboBox<String> roomBox, paymentBox;

    JButton bookBtn, cancelBtn, searchBtn, clearBtn;

    JTable table;
    DefaultTableModel model;

    JLabel bookingLabel, revenueLabel;

    int revenue = 0;

    public HotelDashboard() {
        setTitle("Premium Hotel Reservation System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(3, 1));

        JPanel row1 = new JPanel();
        row1.add(new JLabel("Customer Name"));
        nameField = new JTextField(10);
        row1.add(nameField);

        row1.add(new JLabel("Room Type"));
        roomBox = new JComboBox<>(new String[]{
                "Standard - 1500",
                "Deluxe - 3000",
                "Suite - 5000"
        });
        row1.add(roomBox);

        JPanel row2 = new JPanel();
        row2.add(new JLabel("Check-In"));
        checkInField = new JTextField(8);
        row2.add(checkInField);

        row2.add(new JLabel("Check-Out"));
        checkOutField = new JTextField(8);
        row2.add(checkOutField);

        row2.add(new JLabel("Payment"));
        paymentBox = new JComboBox<>(new String[]{
                "Paid", "Pending"
        });
        row2.add(paymentBox);

        JPanel row3 = new JPanel();

        bookBtn = new JButton("Book");
        cancelBtn = new JButton("Cancel Booking");
        searchBtn = new JButton("Search");
        clearBtn = new JButton("Clear");

        searchField = new JTextField(10);

        row3.add(bookBtn);
        row3.add(cancelBtn);
        row3.add(searchField);
        row3.add(searchBtn);
        row3.add(clearBtn);

        top.add(row1);
        top.add(row2);
        top.add(row3);

        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{
                        "Customer", "Room", "Check-In",
                        "Check-Out", "Bill", "Payment"
                }, 0);

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        bookingLabel = new JLabel("Total Bookings: 0");
        revenueLabel = new JLabel("Revenue: ₹0");

        bottom.add(bookingLabel);
        bottom.add(revenueLabel);

        add(bottom, BorderLayout.SOUTH);

        bookBtn.addActionListener(this);
        cancelBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        setVisible(true);
    }

    int getPrice() {
        String room = roomBox.getSelectedItem().toString();
        if (room.contains("1500")) return 1500;
        if (room.contains("3000")) return 3000;
        return 5000;
    }

    void updateStats() {
        bookingLabel.setText("Total Bookings: " + model.getRowCount());
        revenueLabel.setText("Revenue: ₹" + revenue);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bookBtn) {
            String name = nameField.getText();
            String room = roomBox.getSelectedItem().toString();
            String checkIn = checkInField.getText();
            String checkOut = checkOutField.getText();
            String payment = paymentBox.getSelectedItem().toString();

            int bill = getPrice();

            model.addRow(new Object[]{
                    name, room, checkIn, checkOut, bill, payment
            });

            revenue += bill;
            updateStats();
        }

        if (e.getSource() == cancelBtn) {
            int row = table.getSelectedRow();
            if (row != -1) {
                int bill = Integer.parseInt(
                        model.getValueAt(row, 4).toString()
                );
                revenue -= bill;
                model.removeRow(row);
                updateStats();
            }
        }

        if (e.getSource() == searchBtn) {
            String search = searchField.getText();

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0)
                        .toString()
                        .equalsIgnoreCase(search)) {
                    table.setRowSelectionInterval(i, i);
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Booking Not Found");
        }

        if (e.getSource() == clearBtn) {
            nameField.setText("");
            checkInField.setText("");
            checkOutField.setText("");
            searchField.setText("");
        }
    }
}