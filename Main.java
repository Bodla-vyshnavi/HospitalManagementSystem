import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital_db", "root", "Root@123");

            PatientDAO patientDAO = new PatientDAO(conn);
            DoctorDAO doctorDAO = new DoctorDAO(conn);
            AppointmentDAO appointmentDAO = new AppointmentDAO(conn);

            int choice;

            do {
                System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
                System.out.println("1. Add Patient");
                System.out.println("2. View All Patients");
                System.out.println("3. Update Patient");
                System.out.println("4. Delete Patient");
                System.out.println("5. Add Doctor");
                System.out.println("6. View All Doctors");
                System.out.println("7. Update Doctor");
                System.out.println("8. Delete Doctor");
                System.out.println("9. Add Appointment");
                System.out.println("10. View All Appointments");
                System.out.println("11. Update Appointment");
                System.out.println("12. Delete Appointment");
                System.out.println("13. Search Patient by Name");
                System.out.println("14. Search Doctor by Specialization");
                System.out.println("15. Report: Appointments per Doctor");
                System.out.println("16. Report: Appointments per Day");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    // ===== Patients =====
                    case 1:
                        System.out.print("Enter name: "); String pname = sc.nextLine();
                        System.out.print("Enter age: "); int page = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter gender: "); String pgender = sc.nextLine();
                        System.out.print("Enter phone: "); String pphone = sc.nextLine();
                        patientDAO.addPatient(new Patient(0, pname, page, pgender, pphone));
                        System.out.println("Patient added!");
                        break;
                    case 2:
                        for (Patient p : patientDAO.getAllPatients()) System.out.println(p);
                        break;
                    case 3:
                        System.out.print("Enter Patient ID to update: "); int pid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new name: "); String newName = sc.nextLine();
                        System.out.print("Enter new age: "); int newAge = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new gender: "); String newGender = sc.nextLine();
                        System.out.print("Enter new phone: "); String newPhone = sc.nextLine();
                        patientDAO.updatePatient(pid, newName, newAge, newGender, newPhone);
                        System.out.println("Patient updated!");
                        break;
                    case 4:
                        System.out.print("Enter Patient ID to delete: "); int delPid = sc.nextInt();
                        patientDAO.deletePatient(delPid);
                        System.out.println("Patient deleted!");
                        break;

                    // ===== Doctors =====
                    case 5:
                        System.out.print("Enter name: "); String dname = sc.nextLine();
                        System.out.print("Enter specialization: "); String dspec = sc.nextLine();
                        System.out.print("Enter phone: "); String dphone = sc.nextLine();
                        doctorDAO.addDoctor(new Doctor(0, dname, dspec, dphone));
                        System.out.println("Doctor added!");
                        break;
                    case 6:
                        for (Doctor d : doctorDAO.getAllDoctors()) System.out.println(d);
                        break;
                    case 7:
                        System.out.print("Enter Doctor ID to update: "); int did = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new name: "); String newDName = sc.nextLine();
                        System.out.print("Enter new specialization: "); String newDSpec = sc.nextLine();
                        System.out.print("Enter new phone: "); String newDPhone = sc.nextLine();
                        doctorDAO.updateDoctor(did, newDName, newDSpec, newDPhone);
                        System.out.println("Doctor updated!");
                        break;
                    case 8:
                        System.out.print("Enter Doctor ID to delete: "); int delDid = sc.nextInt();
                        doctorDAO.deleteDoctor(delDid);
                        System.out.println("Doctor deleted!");
                        break;

                    // ===== Appointments =====
                    case 9:
                        System.out.print("Enter Patient ID: "); int apid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Doctor ID: "); int adotid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter appointment date (YYYY-MM-DD): "); String adate = sc.nextLine();
                        appointmentDAO.addAppointment(new Appointment(0, apid, adotid, adate));
                        System.out.println("Appointment added!");
                        break;
                    case 10:
                        for (Appointment a : appointmentDAO.getAllAppointments()) System.out.println(a);
                        break;
                    case 11:
                        System.out.print("Enter Appointment ID to update: "); int aid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new Patient ID: "); int newApid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new Doctor ID: "); int newAdid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new date (YYYY-MM-DD): "); String newAdate = sc.nextLine();
                        appointmentDAO.updateAppointment(aid, newApid, newAdid, newAdate);
                        System.out.println("Appointment updated!");
                        break;
                    case 12:
                        System.out.print("Enter Appointment ID to delete: "); int delAid = sc.nextInt();
                        appointmentDAO.deleteAppointment(delAid);
                        System.out.println("Appointment deleted!");
                        break;

                    // ===== Search =====
                    case 13:
                        System.out.print("Enter patient name to search: "); String searchName = sc.nextLine();
                        List<Patient> patientResults = patientDAO.searchPatientByName(searchName);
                        if (patientResults.isEmpty()) System.out.println("No patients found.");
                        else for (Patient p : patientResults) System.out.println(p);
                        break;
                    case 14:
                        System.out.print("Enter doctor specialization to search: "); String searchSpec = sc.nextLine();
                        List<Doctor> doctorResults = doctorDAO.searchDoctorBySpecialization(searchSpec);
                        if (doctorResults.isEmpty()) System.out.println("No doctors found.");
                        else for (Doctor d : doctorResults) System.out.println(d);
                        break;

                    // ===== Reports =====
                    case 15:
                        appointmentDAO.reportAppointmentsPerDoctor();
                        break;
                    case 16:
                        appointmentDAO.reportAppointmentsPerDay();
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 0);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}