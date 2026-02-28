import java.sql.*;
import java.util.*;

public class PatientDAO {
    private Connection conn;

    public PatientDAO(Connection conn) { this.conn = conn; }

    // Add patient
    public void addPatient(Patient p) {
        try {
            String sql = "INSERT INTO patients (name, age, gender, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getPhone());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM patients");
            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Search patients by name
    public List<Patient> searchPatientByName(String name) {
        List<Patient> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM patients WHERE name LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Update patient
    public void updatePatient(int id, String name, int age, String gender, String phone) {
        try {
            String sql = "UPDATE patients SET name=?, age=?, gender=?, phone=? WHERE patient_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Delete patient
    public void deletePatient(int id) {
        try {
            String sql = "DELETE FROM patients WHERE patient_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}