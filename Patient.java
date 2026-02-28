public class Patient {
    private int patient_id;
    private String name;
    private int age;
    private String gender;
    private String phone;

    public Patient(int patient_id, String name, int age, String gender, String phone) {
        this.patient_id = patient_id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }

    public int getPatientId() { return patient_id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return patient_id + " | " + name + " | " + age + " | " + gender + " | " + phone;
    }
}