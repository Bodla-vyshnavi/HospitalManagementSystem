import java.sql.*;
import java.util.*;

public class AppointmentDAO {
    private Connection conn;

    public AppointmentDAO(Connection conn) {
        this.conn = conn;
    }

    // Add appointment
    public void addAppointment(Appointment a) {
        try {
            String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setString(3, a.getAppointmentDate());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM appointments");
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("appointment_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update appointment
    public void updateAppointment(int id, int patientId, int doctorId, String date) {
        try {
            String sql = "UPDATE appointments SET patient_id=?, doctor_id=?, appointment_date=? WHERE appointment_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, date);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete appointment
    public void deleteAppointment(int id) {
        try {
            String sql = "DELETE FROM appointments WHERE appointment_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Optional: search appointments by patient ID
    public List<Appointment> searchAppointmentsByPatient(int patientId) {
        List<Appointment> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appointments WHERE patient_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("appointment_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Optional: search appointments by doctor ID
    public List<Appointment> searchAppointmentsByDoctor(int doctorId) {
        List<Appointment> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appointments WHERE doctor_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("appointment_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Optional: search appointments by date
    public List<Appointment> searchAppointmentsByDate(String date) {
        List<Appointment> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appointments WHERE appointment_date=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, date);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("appointment_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    // Appointments per Doctor
public void reportAppointmentsPerDoctor() {
    try {
        String sql = "SELECT d.name AS doctor_name, COUNT(a.appointment_id) AS total_appointments " +
                     "FROM doctors d LEFT JOIN appointments a ON d.doctor_id = a.doctor_id " +
                     "GROUP BY d.doctor_id";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        System.out.println("\nAppointments per Doctor:");
        System.out.println("-----------------------");
        while(rs.next()) {
            System.out.println(rs.getString("doctor_name") + " : " + rs.getInt("total_appointments"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

// Appointments per Day
public void reportAppointmentsPerDay() {
    try {
        String sql = "SELECT appointment_date, COUNT(appointment_id) AS total_appointments " +
                     "FROM appointments GROUP BY appointment_date";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        System.out.println("\nAppointments per Day:");
        System.out.println("---------------------");
        while(rs.next()) {
            System.out.println(rs.getString("appointment_date") + " : " + rs.getInt("total_appointments"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}