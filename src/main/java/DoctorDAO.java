import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DoctorDAO {
    public void viewDoctors() {
        String sql = "SELECT doctor_id, name, specialization FROM doctors ORDER BY doctor_id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Available Doctors ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("Doctor ID: %d | Name: %s | Specialization: %s%n",
                        rs.getInt("doctor_id"), rs.getString("name"),
                        rs.getString("specialization"));
            }
            if (!found) System.out.println("No doctors found. Run database/hospital.sql first.");
        } catch (SQLException e) {
            System.out.println("Could not load doctors: " + e.getMessage());
        }
    }
}
