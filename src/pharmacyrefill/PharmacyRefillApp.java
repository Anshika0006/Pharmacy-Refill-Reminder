
package pharmacyrefill;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class PharmacyRefillApp {

    private static ArrayList<Patient> patients = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "medicines.txt";

    public static void main(String[] args) {

        loadData();

        int choice;

        do {
            System.out.println("\n===== PHARMACY REFILL REMINDER =====");
            System.out.println("1. Add patient and medicine");
            System.out.println("2. View all refill schedules");
            System.out.println("3. View pending refill reminders");
            System.out.println("4. Add medicine stock (complete refill)");
            System.out.println("5. Patient-wise summary");
            System.out.println("6. Save and exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPatientAndMedicine();
                    break;

                case 2:
                    viewSchedules();
                    break;

                case 3:
                    viewReminders();
                    break;

                case 4:
                    refillMedicine();
                    break;

                case 5:
                    showSummary();
                    break;

                case 6:
                    saveData();
                    System.out.println("Data saved. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    private static void addPatientAndMedicine() {

        System.out.print("Enter patient name: ");
        String patientName = sc.nextLine().trim();

        if (patientName.isEmpty() || patientName.contains("|")) {
            System.out.println("Please enter a valid name.");
            return;
        }

        Patient patient = findPatient(patientName);

        if (patient == null) {
            patient = new Patient(patientName);
            patients.add(patient);
        }

        System.out.print("Enter medicine name: ");
        String medicineName = sc.nextLine().trim();

        System.out.print("Quantity used per day: ");
        int daily = readPositiveNumber();

        System.out.print("Current stock quantity: ");
        int stock = readNonNegativeNumber();

        System.out.print("Remind me when stock reaches: ");
        int level = readNonNegativeNumber();

        Medicine medicine = new Medicine(medicineName, daily, stock, level);

        patient.addMedicine(medicine);

        saveData();

        System.out.println("Patient and medicine added successfully.");
    }

    private static int readPositiveNumber() {

        int number;

        do {
            while (!sc.hasNextInt()) {
                System.out.print("Enter a whole number: ");
                sc.next();
            }

            number = sc.nextInt();
            sc.nextLine();

            if (number <= 0) {
                System.out.print("Enter a number greater than zero: ");
            }

        } while (number <= 0);

        return number;
    }

    private static int readNonNegativeNumber() {

        int number;

        do {
            while (!sc.hasNextInt()) {
                System.out.print("Enter a whole number: ");
                sc.next();
            }

            number = sc.nextInt();
            sc.nextLine();

            if (number < 0) {
                System.out.print("Enter zero or a positive number: ");
            }

        } while (number < 0);

        return number;
    }

    private static Patient findPatient(String name) {

        for (Patient patient : patients) {
            if (patient.getName().equalsIgnoreCase(name)) {
                return patient;
            }
        }

        return null;
    }

    private static void viewSchedules() {

        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient patient : patients) {

            System.out.println("\nPatient: " + patient.getName());

            patient.getMedicines().sort(
                Comparator.comparing(Medicine::getExpectedRefillDate)
            );

            for (Medicine medicine : patient.getMedicines()) {
                medicine.display();
            }
        }
    }

    private static void viewReminders() {

        boolean found = false;

        System.out.println("\n===== PENDING REFILL REMINDERS =====");

        for (Patient patient : patients) {

            for (Medicine medicine : patient.getMedicines()) {

                if (medicine.needsRefill()) {

                    System.out.println(
                        "Patient: " + patient.getName()
                        + " | Medicine: " + medicine.getName()
                        + " | Stock: " + medicine.getStock()
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No pending refill reminders.");
        }
    }

    private static void refillMedicine() {

        System.out.print("Enter patient name: ");
        String patientName = sc.nextLine();

        Patient patient = findPatient(patientName);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("Enter medicine name: ");
        String medicineName = sc.nextLine();

        for (Medicine medicine : patient.getMedicines()) {

            if (medicine.getName().equalsIgnoreCase(medicineName)) {

                System.out.print("Enter quantity to add: ");
                int quantity = readPositiveNumber();

                medicine.addStock(quantity);
                saveData();

                System.out.println(
                    "Refill completed. New stock: " + medicine.getStock()
                );

                return;
            }
        }

        System.out.println("Medicine not found for this patient.");
    }

    private static void showSummary() {

        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient patient : patients) {

            int totalMedicines = patient.getMedicines().size();

            int totalStock = patient.getMedicines().stream()
                    .mapToInt(medicine -> medicine.getStock())
                    .sum();

            long reminderCount = patient.getMedicines().stream()
                    .filter(medicine -> medicine.needsRefill())
                    .count();

            System.out.println("\nPatient: " + patient.getName());
            System.out.println("Total medicines: " + totalMedicines);
            System.out.println("Total stock units: " + totalStock);
            System.out.println("Pending reminders: " + reminderCount);
        }
    }

    private static void saveData() {

        try (FileWriter writer = new FileWriter(FILE_NAME)) {

            for (Patient patient : patients) {

                for (Medicine medicine : patient.getMedicines()) {

                    writer.write(
                        patient.getName() + "|"
                        + medicine.getName() + "|"
                        + medicine.getDailyQuantity() + "|"
                        + medicine.getStock() + "|"
                        + medicine.getRefillLevel() + "\n"
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }

    private static void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length == 5) {

                    Patient patient = findPatient(parts[0]);

                    if (patient == null) {
                        patient = new Patient(parts[0]);
                        patients.add(patient);
                    }

                    int daily = Integer.parseInt(parts[2]);
                    int stock = Integer.parseInt(parts[3]);
                    int level = Integer.parseInt(parts[4]);

                    patient.addMedicine(
                        new Medicine(parts[1], daily, stock, level)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not load saved data: " + e.getMessage());
        }
    }
}
