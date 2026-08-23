/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog.b.assignement;
import java.util.ArrayList;

public class Admission {
    
    private static ArrayList<Patient> patientRecordsArray = new ArrayList<>(); 
    private static final int row = 4;
    private static final int col = 5;
    private static Inpatient[][] wardBeds = new Inpatient[row][col];
    
    
    public static String registerPatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, String categoryInput) {
        for (int i = 0; i < patientRecordsArray.size(); i++) {
        if (patientRecordsArray.get(i).getPatientId().equalsIgnoreCase(patientId)) {
            return "Error: Patient ID already exists.";
        }
    }
    PatientCategory category;
    try {
        category = PatientCategory.valueOf(categoryInput.trim().toUpperCase());
    } catch (IllegalArgumentException e){
        return "Error: Invalid category! Allowed options: INPATIENT, OUTPATIENT, EMERGENCY.";
    }
     Patient newPatient;
    if (category == PatientCategory.INPATIENT) {
    newPatient = new Inpatient(patientId, firstName, lastName, age, gender, medicalCondition, null);
    } else{
    newPatient = new Patient(patientId, firstName, lastName, age, gender, medicalCondition, category);
    }
    patientRecordsArray.add(newPatient);
    return "Patient registered successfully";
}
    
    public static String searchPatientById(String patientId) {
      for (int i = 0; i < patientRecordsArray.size(); i++) {
        if (patientRecordsArray.get(i).getPatientId().equalsIgnoreCase(patientId)) {
            Patient patient = patientRecordsArray.get(i);
            return "--------- Patient Found  --------" + "\n" + 
                   "Name: " + patient.getFirstName() + " " + patient.getLastName() + "\n" +
                   "Age: " + patient.getAge() + "\n" +
                   "Gender: " + patient.getGender() + "\n" +
                   "Medical Condition: " + patient.getMedicalCondition() + "\n"+
                   "Category: " + patient.getPatientCategory();
        }
    }
        return "No patient found with ID: " + patientId;
    }
   
    
    public static String allocateBed(String patientId) {
    Patient foundPatient = null;
    for (int i = 0; i < patientRecordsArray.size(); i++) {
        if (patientRecordsArray.get(i).getPatientId().equalsIgnoreCase(patientId)) {
            foundPatient = patientRecordsArray.get(i);
            break;
        }
    }
    if (foundPatient == null) {
        return "Error: No patient found with ID: " + patientId;
    }

    if (foundPatient.getClass() == Inpatient.class) {
        Inpatient inpatient = (Inpatient) foundPatient;
        
        if (inpatient.getBedNumber() != null) {
            return "Error: Patient " + inpatient.getFirstName() + " already has bed " + inpatient.getBedNumber() + " allocated";
        }
        for (int row = 0; row < wardBeds.length; row++) {            
        for (int col = 0; col < wardBeds[row].length; col++) {
        if (wardBeds[row][col] == null) {
            int bedNumber = (row * wardBeds[row].length) + col + 1;
            String assignedBed = String.format("B%02d", bedNumber);
            wardBeds[row][col] = inpatient;
            inpatient.setBedNumber(assignedBed);
            return "Bed " + assignedBed + " allocated to " + inpatient.getFirstName();
        }
    }
}
        return "Error: Ward is full, No beds available.";
    }
    return "Error: Only inpatients can be allocated a bed!";
}

    public static String updatePatient(String updateId, String newFirstName, String newLastName, String newGender, int newAge, String newMedicalCondition) {
        for (int i = 0; i < patientRecordsArray.size(); i++) {
            Patient currentPatient = patientRecordsArray.get(i);
            if (currentPatient.getPatientId().equalsIgnoreCase(updateId)) {
                currentPatient.setFirstName(newFirstName);
                currentPatient.setLastName(newLastName);
                currentPatient.setGender(newGender);
                currentPatient.setAge(newAge); 
                currentPatient.setMedicalCondition(newMedicalCondition);
               return "Patient Information updated successfully.";
            }
        }
        return "Error: Patient not found for updating.";
    }
    
    public static String deletePatientById(String patientId) {
    for (int i = 0; i < patientRecordsArray.size(); i++) { 
            Patient currentPatient = patientRecordsArray.get(i);
            if (currentPatient.getPatientId().equalsIgnoreCase(patientId)) {
                if (currentPatient instanceof Inpatient) {
                    releaseBed(patientId);
                }
                patientRecordsArray.remove(i);
                return "Patient was deleted successfully.";
            }
        }
        return "Error: Patient not found.";
    }
    
    public static void displayAllPatients(){
    if (patientRecordsArray.isEmpty()) {
        System.out.println("No patients are currently registered in the system.");
        return;
    }
    System.out.println("\n------- ALL REGISTERED PATIENTS: -------");
    for (int i = 0; i < patientRecordsArray.size(); i++) {
        Patient patient = patientRecordsArray.get(i);
        System.out.println("Patient #" + (i + 1));
        System.out.println("ID: " + patient.getPatientId());
        System.out.println("Name: " + patient.getFirstName() + " " + patient.getLastName());
        System.out.println("Age: " + patient.getAge());
        System.out.println("Gender: " + patient.getGender());
        System.out.println("Medical Condition: " + patient.getMedicalCondition());
        System.out.println("Category: " + patient.getPatientCategory());
        System.out.println("===============================");
    }
}
    
    public static String releaseBed(String patientId) {
    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] != null && wardBeds[row][col].getPatientId().equalsIgnoreCase(patientId)) {
                Inpatient inpatient = (Inpatient) wardBeds[row][col];
                String releasedBedNumber = inpatient.getBedNumber();
                inpatient.setBedNumber(null);
                wardBeds[row][col] = null;
                return "Bed" + releasedBedNumber + " successfully released for patient ID: " + patientId;
            }
        }
    }
    return "Error: Patient ID " + patientId + " is not assigned to any bed.";
}

    public static void displayWardLayout(){
    System.out.println("\n----- Ward Layout ------");
    for (int r = 0; r < wardBeds.length; r++) {
        for (int c = 0; c < wardBeds[r].length; c++) {
            int bedNumber = (r * wardBeds[r].length) + c + 1;
            System.out.print(String.format("[B%02d] ", bedNumber));
        }
        System.out.println();
    }
}
    
    public static void displayAvailableBeds() {
    System.out.println("\n ------Available Beds-----");
    boolean found = false;
    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] == null) {
                int bedNumber = (row * wardBeds[row].length) + col + 1;
                System.out.print(String.format("B%02d ", bedNumber));
                found = true;
            }
        }
    }
    if (!found) {
        System.out.print("No beds currently available.");
    }
    System.out.println();
}
    
    public static void displayOccupiedBeds() {
    System.out.println("\n------ Occupied Beds -------");
    boolean found = false;

    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] != null) {
                Inpatient patient = wardBeds[row][col];
                System.out.println(patient.getBedNumber() + ": " + patient.getFirstName() + " " + patient.getLastName() + " ID: " + patient.getPatientId());
                found = true;
            }
        }
    }
    if (!found) {
        System.out.println("No beds are currently occupied.");
    }
}
    
    public static void displayTotalRegisteredPatients(){
    System.out.println("\nTotal Registered Patients: " + patientRecordsArray.size());
}
    
    public static void displayTotalOccupiedBeds() {
    int occupiedBedCount = 0;
    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] != null) {
                occupiedBedCount++;
            }
        }
    }
    System.out.println("\nTotal Occupied Beds: " + occupiedBedCount + " out of 20");
}
    
    public static void displayWardOccupancyPercentage(){
    int occupiedBedCount = 0;
    int totalWardBeds = wardBeds.length * wardBeds[0].length;
    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] != null) {
                occupiedBedCount++;
            }
        }
    }
    double occupancyPercentage = ((double) occupiedBedCount / totalWardBeds) * 100.0;
    System.out.println(String.format("\nWard Occupancy Percentage: %.2f%%", occupancyPercentage));
}
    
    public static void displayWardReport() {
     int occupiedBeds = 0;
    for (int row = 0; row < wardBeds.length; row++) {
        for (int col = 0; col < wardBeds[row].length; col++) {
            if (wardBeds[row][col] != null) {
                occupiedBeds++;
            }
        }
    }
    int totalBeds = 20;
    int availableBeds = totalBeds - occupiedBeds;
    System.out.println("\n----- Ward Report ------");
    System.out.println("Total Beds: " + totalBeds);
    System.out.println("Occupied Beds: " + occupiedBeds);
    System.out.println("Available Beds: " + availableBeds);
}
    
   public static void sortPatientsBySurname() {
    for (int currentIndex = 1; currentIndex < patientRecordsArray.size(); currentIndex++) {
        Patient keyPatient = patientRecordsArray.get(currentIndex);
        int previousIndex = currentIndex - 1;

        while (previousIndex >= 0 && patientRecordsArray.get(previousIndex).getLastName()
                .compareToIgnoreCase(keyPatient.getLastName()) > 0) {
            patientRecordsArray.set(previousIndex + 1, patientRecordsArray.get(previousIndex));
            previousIndex--;
        }
        patientRecordsArray.set(previousIndex + 1, keyPatient);
    }
}
   
   //Getters for test file
   public static ArrayList<Patient> getPatientRecordsArray() {
    return patientRecordsArray;
}

public static Inpatient[][] getWardBeds() {
    return wardBeds;
}
}
    
 