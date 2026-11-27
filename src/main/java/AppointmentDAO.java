import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AppointmentDAO {
    private final Scanner sc;
    private static final DateTimeFormatter INPUT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public AppointmentDAO(Scanner sc) {
        this.sc = sc;
    }

    public void bookAppointment() {
        try {
            System.out.print("Enter patient ID: ");
            int patientId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter doctor ID: ");
            int doctorId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter appointment date and time (yyyy-MM-dd HH:mm): ");
            LocalDateTime dateTime = LocalDateTime.parse(sc.nextLine().trim(), INPUT_FORMAT);

            if (!dateTime.isAfter(LocalDateTime.now())) {
                System.out.println("Please choose a future date and time.");
                return;
            }

            String sql = "INSERT INTO appointments "
                    + "(patient_id, doctor_id, appointment_datetime) VALUES (?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, patientId);
                ps.setInt(2, doctorId);
                ps.setTimestamp(3, Timestamp.valueOf(dateTime));
                ps.executeUpdate();
                System.out.println("Appointment booked successfully.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Patient ID and doctor ID must be numbers.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use yyyy-MM-dd HH:mm, for example 2026-12-01 10:30.");
        } catch (SQLException e) {
            System.out.println("Booking failed. Check that the patient and doctor IDs exist "
                    + "and that the doctor is not already booked at that time. Details: "
                    + e.getMessage());
        }
    }

    public void viewAppointments() {
        String sql = "SELECT a.appointment_id, p.name AS patient_name, "
                + "d.name AS doctor_name, d.specialization, "
                + "a.appointment_datetime, a.status "
                + "FROM appointments a "
                + "JOIN patients p ON a.patient_id = p.patient_id "
                + "JOIN doctors d ON a.doctor_id = d.doctor_id "
                + "ORDER BY a.appointment_datetime";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Appointments ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf(
                        "Appointment ID: %d | Patient: %s | Doctor: %s (%s) | Date: %s | Status: %s%n",
                        rs.getInt("appointment_id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getString("specialization"),
                        rs.getTimestamp("appointment_datetime"),
                        rs.getString("status"));
            }
            if (!found) System.out.println("No appointments booked yet.");
        } catch (SQLException e) {
            System.out.println("Could not load appointments: " + e.getMessage());
        }
    }
}
