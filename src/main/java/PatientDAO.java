import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class PatientDAO {
    private final Scanner sc;

    public PatientDAO(Scanner sc) {
        this.sc = sc;
    }

    public void addPatient() {
        try {
            System.out.print("Enter patient name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter age: ");
            int age = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter gender: ");
            String gender = sc.nextLine().trim();

            System.out.print("Enter phone number: ");
            String phone = sc.nextLine().trim();

            if (name.isEmpty() || age < 1 || age > 130
                    || gender.isEmpty() || phone.isEmpty()) {
                System.out.println("Invalid details. Please try again.");
                return;
            }

            String sql = "INSERT INTO patients (name, age, gender, phone) VALUES (?, ?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, gender);
                ps.setString(4, phone);
                ps.executeUpdate();
                System.out.println("Patient registered successfully.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Age must be a number.");
        } catch (SQLException e) {
            System.out.println("Could not register patient: " + e.getMessage());
        }
    }

    public void viewPatients() {
        String sql = "SELECT patient_id, name, age, gender, phone FROM patients ORDER BY patient_id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Registered Patients ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | Name: %s | Age: %d | Gender: %s | Phone: %s%n",
                        rs.getInt("patient_id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("gender"),
                        rs.getString("phone"));
            }
            if (!found) System.out.println("No patients registered yet.");
        } catch (SQLException e) {
            System.out.println("Could not load patients: " + e.getMessage());
        }
    }
}
