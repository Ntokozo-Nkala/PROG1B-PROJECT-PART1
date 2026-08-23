/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog.b.assignement;

import java.util.Scanner;


public class Main {

public static void main(String[] args){
      
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("|       Welcome to MediCare Hospital    |");
        System.out.println("========================================");
 
        while(true){
            System.out.println("\n------ Hospital Admission System Menu -------");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient by ID");
            System.out.println("3. Update Patient Details");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Registered Patients");
            System.out.println("6. Allocate Bed to Inpatient");
            System.out.println("7. Release Bed on Discharge");
            System.out.println("8. Display Ward Layout");
            System.out.println("9. Display Available Beds");
            System.out.println("10.Display Total Number of Occupied Bed");
            System.out.println("11.Display Ward Occupany Percentage");
            System.out.println("12. Display Ward Report");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim(); 


            switch (choice) {
                case "1":
                    System.out.print("Enter Patient ID (eg. #P1234): ");
                    String patientId = scanner.nextLine();
                    
                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();
                    
                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();
                    
                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(scanner.nextLine().trim());
                    
                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();
                    
                    System.out.print("Enter Medical Condition: ");
                    String medicalCondition = scanner.nextLine();
                    
                    System.out.print("Enter Category (eg. Inpatient, Outpatient or Emergency): ");
                    String categoryInput = scanner.nextLine();
                  
                    System.out.println();
                    String registerResult = Admission.registerPatient(patientId, firstName, lastName, age, gender, medicalCondition, categoryInput);
                    System.out.println(registerResult);
                    break;

                case "2":
                    System.out.print("Enter Patient ID to search: ");
                    String searchId = scanner.nextLine();
                    System.out.println();
                    String searchResult = Admission.searchPatientById(searchId);
                    System.out.println(searchResult);
                    break;

                case "3":
                    System.out.print("Enter Patient ID to update: ");
                    String updateId = scanner.nextLine();
                    
                    System.out.print("Enter New First Name: ");
                    String newFirstName = scanner.nextLine();
                    
                    System.out.print("Enter New Last Name: ");
                    String newLastName = scanner.nextLine();
                    
                    System.out.print("Enter New Gender: ");
                    String newGender = scanner.nextLine();
                    
                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter New Medical Condition: ");
                    String newMedicalCondition = scanner.nextLine();
                    
                    System.out.print("Enter Category: ");
                    String patientCategory = scanner.nextLine();
                    
                    String updateResult = Admission.updatePatient(updateId, newFirstName, newLastName, newGender, newAge, newMedicalCondition);
                    System.out.println(updateResult);
                    break;

                case "4":
                    System.out.print("Enter Patient ID to delete: ");
                    String deletePatientById = scanner.nextLine();
                    
                    String deleteResult = Admission.deletePatientById(deletePatientById);
                    System.out.println(deleteResult);
                    break;
                    
                case "5":
                    Admission.sortPatientsBySurname();
                    Admission.displayAllPatients();
                    break;

                case "6":
                    System.out.print("Enter ID of Inpatient to allocate a bed: ");
                     String id = scanner.nextLine();
                      String admissionResult = Admission.allocateBed(id);
                       System.out.println(admissionResult);
                   break;
                   
                   case "7":
                    System.out.print("Enter Patient ID to release bed: ");
                    String releaseId = scanner.nextLine();
                    String releaseResult = Admission.releaseBed(releaseId);
                    System.out.println(releaseResult);
                    break;

                case "8":
                    Admission.displayWardLayout();
                    break;

                case "9":
                    Admission.displayAvailableBeds();
                    break;

                case "10":
                    Admission.displayOccupiedBeds();
                    break;
                    
                    case "11":
                    Admission.displayWardOccupancyPercentage();
                    break;
                   
                case "12":
                    Admission.displayWardReport();
                    break;
                    
                    case "13":
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 13.");
                    break;
            }
        }
    }

}



