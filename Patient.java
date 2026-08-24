import java.util.ArrayList;
import java.util.Scanner;

// --- PATIENT CLASS ---
class Patient {
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private String patientCategory; // Inpatient, Outpatient, Emergency
    private int allocatedBedNumber; // -1 indicates no bed allocated yet

    // Constructor
    public Patient(String patientId, String firstName, String lastName, int age, 
                   String gender, String medicalCondition, String patientCategory) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.patientCategory = patientCategory;
        this.allocatedBedNumber = -1; // Default: no bed assigned
    }

    // Getters and Setters
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMedicalCondition() { return medicalCondition; }
    public void setMedicalCondition(String medicalCondition) { this.medicalCondition = medicalCondition; }

    public String getPatientCategory() { return patientCategory; }
    public void setPatientCategory(String patientCategory) { this.patientCategory = patientCategory; }

    public int getAllocatedBedNumber() { return allocatedBedNumber; }
    public void setAllocatedBedNumber(int allocatedBedNumber) { this.allocatedBedNumber = allocatedBedNumber; }

    @Override
    public String toString() {
        String bedInfo = (allocatedBedNumber == -1) ? "None" : String.valueOf(allocatedBedNumber);
        return String.format(
            "ID: %-8s | Name: %-15s | Age: %-3d | Gender: %-6s | Condition: %-15s | Category: %-10s | Bed: %s",
            patientId, (firstName + " " + lastName), age, gender, medicalCondition, patientCategory, bedInfo
        );
    }
}
