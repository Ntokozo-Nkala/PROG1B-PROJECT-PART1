/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog.b.assignement;

enum PatientCategory {
    INPATIENT,
    OUTPATIENT,
    EMERGENCY
   }
public class Patient{
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory patientCategory;
    
   public Patient() {
        this.patientId = "";
        this.firstName = "";
        this.lastName = "";
        this.age = 0;
        this.gender = "";
        this.medicalCondition = "";
        this.patientCategory = PatientCategory.OUTPATIENT;
    }
   
    public Patient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory patientCategory) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.patientCategory = patientCategory;
    }

    public String getPatientId(){ 
        return patientId; 
    }
    public String getFirstName(){ 
        return firstName; 
    }
    public String getLastName(){ 
        return lastName; 
    }
    public int getAge(){ 
        return age; 
    }
    public String getGender(){ 
        return gender; 
    }
    public String getMedicalCondition(){ 
        return medicalCondition; 
    }
    
    public PatientCategory getPatientCategory()
    {
        return patientCategory;
    }

    public void setFirstName(String firstName){
    this.firstName = firstName;
}

public void setLastName(String lastName){
    this.lastName = lastName;
}

public void setGender(String gender) {
    this.gender = gender;
}

public void setAge(int age) {
    this.age = age;
}

public void setMedicalCondition(String medicalCondition) {
    this.medicalCondition = medicalCondition;
}

public void setPatientCategory(PatientCategory patientCategory){
    this.patientCategory = patientCategory;
}

public void displayDetails() {
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("First Name: " + getFirstName());
        System.out.println("Last Name: " + getLastName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Medical Condition: " + getMedicalCondition());
        System.out.println("Patient Category: " + getPatientCategory());
    }
}
