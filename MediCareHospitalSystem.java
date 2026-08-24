package medicare.hospital.patient.admission.system;

import java.util.ArrayList;
import java.util.Scanner;

public class MediCareHospitalSystem {
    private static final ArrayList<Patient> patientList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Ward ward = new Ward(20);

    public static void main(String[] args) {
        int choice;
        do {
            displayMainMenu();
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: displayAllPatients(); break;
                case 6: allocateBed(); break;
                case 7: releaseBed(); break;
                case 8: generateWardReport(); break;
                case 9: System.out.println("\nExiting system. Goodbye!"); break;
                default: System.out.println("Invalid option! Try again.");
            }
        } while (choice != 9);
    }

    private static void displayMainMenu() {
        System.out.println("\n=============================================");
        System.out.println("     MEDICARE HOSPITAL ADMISSION SYSTEM      ");
        System.out.println("=============================================");
        System.out.println("1. Register New Patient");
        System.out.println("2. Search Patient by ID");
        System.out.println("3. Update Patient Details");
        System.out.println("4. Delete Patient Record");
        System.out.println("5. Display All Registered Patients");
        System.out.println("6. Allocate Hospital Bed");
        System.out.println("7. Release Hospital Bed");
        System.out.println("8. Generate Ward Report");
        System.out.println("9. Exit Application");
        System.out.println("=============================================");
    }

    private static Patient findPatientById(String id) {
        for (Patient p : patientList) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    private static void registerPatient() {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();

        if (findPatientById(id) != null) {
            System.out.println("Error: A patient with this ID already exists.");
            return;
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();
        
        System.out.print("Enter Age: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a valid age number: ");
            scanner.next();
        }
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine().trim();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine().trim();
        
        System.out.print("Enter Category (Inpatient, Outpatient, Emergency): ");
        String category = scanner.nextLine().trim();

        patientList.add(new Patient(id, firstName, lastName, age, gender, condition, category));
        System.out.println("Patient successfully registered!");
    }

    private static void searchPatient() {
        System.out.println("\n--- Search Patient ---");
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient != null) {
            System.out.println("\nPatient Record Found:");
            System.out.println(patient);
        } else {
            System.out.println("Patient with ID " + id + " not found.");
        }
    }

    private static void updatePatient() {
        System.out.println("\n--- Update Patient Details ---");
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("Enter New First Name (" + patient.getFirstName() + "): ");
        String fName = scanner.nextLine().trim();
        if (!fName.isEmpty()) patient.setFirstName(fName);

        System.out.print("Enter New Last Name (" + patient.getLastName() + "): ");
        String lName = scanner.nextLine().trim();
        if (!lName.isEmpty()) patient.setLastName(lName);

        System.out.print("Enter New Age (" + patient.getAge() + ") or press Enter to skip: ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                patient.setAge(Integer.parseInt(ageInput));
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Keeping old age.");
            }
        }

        System.out.print("Enter New Gender (" + patient.getGender() + "): ");
        String gender = scanner.nextLine().trim();
        if (!gender.isEmpty()) patient.setGender(gender);

        System.out.print("Enter New Condition (" + patient.getMedicalCondition() + "): ");
        String condition = scanner.nextLine().trim();
        if (!condition.isEmpty()) patient.setMedicalCondition(condition);

        System.out.print("Enter New Category (" + patient.getPatientCategory() + "): ");
        String category = scanner.nextLine().trim();
        if (!category.isEmpty()) patient.setPatientCategory(category);

        System.out.println("Patient details successfully updated!");
    }

    private static void deletePatient() {
        System.out.println("\n--- Delete Patient Record ---");
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient != null) {
            if (patient.getAllocatedBedNumber() != -1) {
                ward.releaseBed(patient.getAllocatedBedNumber());
            }
            patientList.remove(patient);
            System.out.println("Patient record successfully removed.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    private static void displayAllPatients() {
        System.out.println("\n--- Registered Patients List ---");
        if (patientList.isEmpty()) {
            System.out.println("No patients currently registered.");
            return;
        }
        for (Patient p : patientList) {
            System.out.println(p);
        }
    }

    private static void allocateBed() {
        System.out.println("\n--- Allocate Hospital Bed ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        if (patient.getAllocatedBedNumber() != -1) {
            System.out.println("Patient already allocated Bed #" + patient.getAllocatedBedNumber());
            return;
        }

        System.out.print("Enter Bed Number (1-20): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a valid bed number: ");
            scanner.next();
        }
        int bedNum = scanner.nextInt();
        scanner.nextLine();

        if (ward.allocateBed(bedNum)) {
            patient.setAllocatedBedNumber(bedNum);
            System.out.println("Bed #" + bedNum + " successfully allocated to " + patient.getFirstName() + " " + patient.getLastName());
        } else {
            System.out.println("Allocation failed: Bed is either invalid or already occupied.");
        }
    }

    private static void releaseBed() {
        System.out.println("\n--- Release Hospital Bed ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        int currentBed = patient.getAllocatedBedNumber();
        if (currentBed == -1) {
            System.out.println("This patient currently has no bed allocated.");
            return;
        }

        if (ward.releaseBed(currentBed)) {
            patient.setAllocatedBedNumber(-1);
            System.out.println("Bed #" + currentBed + " successfully released.");
        } else {
            System.out.println("Error releasing bed.");
        }
    }

    private static void generateWardReport() {
        System.out.println("\n--- Ward Occupancy Report ---");
        System.out.println("Total Capacity : " + ward.getTotalCapacity());
        System.out.println("Occupied Beds  : " + ward.getOccupiedCount());
        System.out.println("Available Beds : " + (ward.getTotalCapacity() - ward.getOccupiedCount()));
        System.out.println("---------------------------------------------");

        for (int i = 1; i <= ward.getTotalCapacity(); i++) {
            String status = ward.isBedOccupied(i) ? "OCCUPIED" : "AVAILABLE";
            System.out.printf("Bed %-2d: %s%n", i, status);
        }
    }
}