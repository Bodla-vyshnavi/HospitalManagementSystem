public class Appointment {
    private int appointment_id;
    private int patient_id;
    private int doctor_id;
    private String appointment_date;

    public Appointment(int appointment_id, int patient_id, int doctor_id, String appointment_date) {
        this.appointment_id = appointment_id;
        this.patient_id = patient_id;
        this.doctor_id = doctor_id;
        this.appointment_date = appointment_date;
    }

    public int getAppointmentId() { return appointment_id; }
    public int getPatientId() { return patient_id; }
    public int getDoctorId() { return doctor_id; }
    public String getAppointmentDate() { return appointment_date; }

    @Override
    public String toString() {
        return appointment_id + " | Patient ID: " + patient_id + " | Doctor ID: " + doctor_id + " | " + appointment_date;
    }
}