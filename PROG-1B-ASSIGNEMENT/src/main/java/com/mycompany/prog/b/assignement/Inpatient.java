/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog.b.assignement;

public class Inpatient extends Patient{
    private String bedNumber;
    private String wardNumber;
    
    public Inpatient() {
        super();
        this.wardNumber = "Ward 1";
        this.bedNumber = "Unassigned";
        setPatientCategory(PatientCategory.INPATIENT);
    }
    
    public Inpatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, String bedNumber) {
    super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
    this.bedNumber = bedNumber;
    this.wardNumber = "Ward 1";
  }

    public String getBedNumber(){ 
        return bedNumber; 
    }
    public void setBedNumber(String bedNumber){ 
        this.bedNumber = bedNumber; 
    }
    
    public String getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(String wardNumber) {
        this.wardNumber = wardNumber;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward Number: " + getWardNumber());
        System.out.println("Bed Number: " + getBedNumber());
    }
}
