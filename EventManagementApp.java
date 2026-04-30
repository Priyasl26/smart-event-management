import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EventManagementApp extends JFrame implements ActionListener {

    JButton addBtn, viewBtn, updateBtn, deleteBtn;
    Connection con;

    public EventManagementApp() {

        setTitle("Smart Event Management System");
        setSize(400, 300);
        setLayout(new GridLayout(5,1));

        addBtn = new JButton("Add Event");
        viewBtn = new JButton("View Events");
        updateBtn = new JButton("Update Event");
        deleteBtn = new JButton("Delete Event");

        add(addBtn);
        add(viewBtn);
        add(updateBtn);
        add(deleteBtn);

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        connectDB();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // DB Connection
    public void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/event_db",
                "root",
                "priy@s*22" // change password
            );
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Failed!");
        }
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addBtn) addEvent();
        if(e.getSource() == viewBtn) viewEvents();
        if(e.getSource() == updateBtn) updateEvent();
        if(e.getSource() == deleteBtn) deleteEvent();
    }

    // Add Event
    public void addEvent() {
        try {
            String name = JOptionPane.showInputDialog("Enter Event Name:");
            String date = JOptionPane.showInputDialog("Enter Event Date:");
            String venue = JOptionPane.showInputDialog("Enter Venue:");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO events(event_name, event_date, venue) VALUES(?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, date);
            ps.setString(3, venue);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Event Added!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding event");
        }
    }

    // View Events
    public void viewEvents() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM events");

            String data = "ID\tName\tDate\tVenue\n";

            while(rs.next()) {
                data += rs.getInt("id") + "\t" +
                        rs.getString("event_name") + "\t" +
                        rs.getString("event_date") + "\t" +
                        rs.getString("venue") + "\n";
            }

            JTextArea ta = new JTextArea(data);
            JOptionPane.showMessageDialog(this, new JScrollPane(ta));

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error fetching data");
        }
    }

    // Update Event
    public void updateEvent() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to update:"));
            String name = JOptionPane.showInputDialog("Enter New Event Name:");
            String date = JOptionPane.showInputDialog("Enter New Date:");
            String venue = JOptionPane.showInputDialog("Enter New Venue:");

            PreparedStatement ps = con.prepareStatement(
                "UPDATE events SET event_name=?, event_date=?, venue=? WHERE id=?"
            );

            ps.setString(1, name);
            ps.setString(2, date);
            ps.setString(3, venue);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                JOptionPane.showMessageDialog(this, "Updated Successfully!");
            else
                JOptionPane.showMessageDialog(this, "Event Not Found!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating event");
        }
    }

    // Delete Event
    public void deleteEvent() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to delete:"));

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM events WHERE id=?"
            );

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                JOptionPane.showMessageDialog(this, "Deleted Successfully!");
            else
                JOptionPane.showMessageDialog(this, "Event Not Found!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting event");
        }
    }

    public static void main(String[] args) {
        new EventManagementApp();
    }
}