import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientDAO patientDAO = new PatientDAO(sc);
        DoctorDAO doctorDAO = new DoctorDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO(sc);

        while (true) {
            System.out.println("\n================================");
            System.out.println("   HOSPITAL APPOINTMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. View Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. View Appointments");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 6.");
                continue;
            }

            switch (choice) {
                case 1 -> patientDAO.addPatient();
                case 2 -> patientDAO.viewPatients();
                case 3 -> doctorDAO.viewDoctors();
                case 4 -> appointmentDAO.bookAppointment();
                case 5 -> appointmentDAO.viewAppointments();
                case 6 -> {
                    System.out.println("Thank you for using the system.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Select 1 to 6.");
            }
        }
    }
}
