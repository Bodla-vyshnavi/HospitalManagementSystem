import java.sql.*;
import java.util.*;

public class DoctorDAO {
    private Connection conn;

    public DoctorDAO(Connection conn) { this.conn = conn; }

    // Add doctor
    public void addDoctor(Doctor d) {
        try {
            String sql = "INSERT INTO doctors (name, specialization, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialization());
            ps.setString(3, d.getPhone());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM doctors");
            while (rs.next()) {
                list.add(new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("name"),
                    rs.getString("specialization"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Search doctors by specialization
    public List<Doctor> searchDoctorBySpecialization(String specialization) {
        List<Doctor> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM doctors WHERE specialization LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + specialization + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("name"),
                    rs.getString("specialization"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Update doctor
    public void updateDoctor(int id, String name, String specialization, String phone) {
        try {
            String sql = "UPDATE doctors SET name=?, specialization=?, phone=? WHERE doctor_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Delete doctor
    public void deleteDoctor(int id) {
        try {
            String sql = "DELETE FROM doctors WHERE doctor_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}