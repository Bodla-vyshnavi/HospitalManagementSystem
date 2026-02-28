public class Doctor {
    private int doctor_id;
    private String name;
    private String specialization;
    private String phone;

    public Doctor(int doctor_id, String name, String specialization, String phone) {
        this.doctor_id = doctor_id;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
    }

    public int getDoctorId() { return doctor_id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return doctor_id + " | " + name + " | " + specialization + " | " + phone;
    }
}