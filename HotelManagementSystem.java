import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class HotelManagementSystem extends JFrame {

    
    private DefaultTableModel model;
    
    private JTextField nameField;
    private JTextField phoneField;
    private JComboBox<String> roomBox;
    private JComboBox<String> typeBox;

    
    private ArrayList<Room> rooms = new ArrayList<>();

    public HotelManagementSystem() {
        setTitle("Hotel Management System");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        
        JPanel topPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        topPanel.add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        topPanel.add(phoneField);

        topPanel.add(new JLabel("Room Number:"));
        roomBox = new JComboBox<>(new String[]{"101", "102", "103", "104", "105"});
        topPanel.add(roomBox);

        topPanel.add(new JLabel("Room Type:"));
        typeBox = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
        topPanel.add(typeBox);

        JButton bookBtn = new JButton("Book Room");
        JButton checkoutBtn = new JButton("Check Out");
        JButton clearBtn = new JButton("Clear");
        JButton exitBtn = new JButton("Exit");

        topPanel.add(bookBtn);
        topPanel.add(checkoutBtn);
        topPanel.add(clearBtn);
        topPanel.add(exitBtn);

        add(topPanel, BorderLayout.NORTH);
        String[] cols = {"Room No", "Customer", "Phone", "Type", "Status"};
        model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

    
        for (int i = 101; i <= 105; i++) {
            rooms.add(new Room(i));
            model.addRow(new Object[]{i, "", "", "Standard", "Available"});
        }



        bookBtn.addActionListener(e -> bookRoom());
        checkoutBtn.addActionListener(e -> checkOut());
        clearBtn.addActionListener(e -> clearFields());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    
    private void bookRoom() {
        int roomNo = Integer.parseInt(roomBox.getSelectedItem().toString());
        String name = nameField.getText();
        String phone = phoneField.getText();
        String type = typeBox.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        Room room = getRoom(roomNo);

        if (room.booked) {
            JOptionPane.showMessageDialog(this, "Room already booked!");
            return;
        }

        room.booked = true;
        room.customer = name;
        room.phone = phone;
        room.type = type;

        updateTable();

        JOptionPane.showMessageDialog(this, "Room Booked Successfully!");
    }

    
    private void checkOut() {
        int roomNo = Integer.parseInt(roomBox.getSelectedItem().toString());
        Room room = getRoom(roomNo);

        if (!room.booked) {
            JOptionPane.showMessageDialog(this, "Room is already empty!");
            return;
        }

        room.booked = false;
        room.customer = "";
        room.phone = "";
        room.type = "Standard";

        updateTable();

        JOptionPane.showMessageDialog(this, "Checked Out Successfully!");
    }

    
    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
    }


    private Room getRoom(int no) {
        for (Room r : rooms) {
            if (r.roomNo == no) return r;
        }
        return null;
    }

    
    private void updateTable() {
        model.setRowCount(0);

        for (Room r : rooms) {
            model.addRow(new Object[]{
                    r.roomNo,
                    r.customer,
                    r.phone,
                    r.type,
                    r.booked ? "Occupied" : "Available"
            });
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HotelManagementSystem().setVisible(true);
        });
    }

    
    static class Room {
        int roomNo;
        String customer = "";
        String phone = "";
        String type = "Standard";
        boolean booked = false;

        Room(int roomNo) {
            this.roomNo = roomNo;
        }
    }
}