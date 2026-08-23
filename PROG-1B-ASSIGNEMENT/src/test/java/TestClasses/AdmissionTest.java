/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestClasses;
import com.mycompany.prog.b.assignement.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdmissionTest {
    @BeforeEach
    public void setUp() {
        Admission.getPatientRecordsArray().clear();
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                Admission.getWardBeds()[row][col] = null;
            }
        }
    }

    @Test
    public void testRegisterPatientSuccess() {
        String expected = "Patient registered successfully";
        String actual = Admission.registerPatient("#P1001", "John", "Doe", 30, "Male", "Fever", "Inpatient");
        assertEquals(expected, actual);
    }

    @Test
    public void testSearchPatientSuccess() {
        Admission.registerPatient("#P1002", "Jane", "Smith", 25, "Female", "Flu", "Outpatient");
        String actual = Admission.searchPatientById("#P1002");
        assertTrue(actual.contains("Jane Smith"));
    }

    @Test
    public void testUpdatePatientDetailsSuccess() {
        Admission.registerPatient("#P1003", "Alice", "Brown", 40, "Female", "Asthma", "Inpatient");
        String expected = "Patient Information updated successfully.";
        String actual = Admission.updatePatient("#P1003", "Alice", "Green", "Female", 41, "Recovered");
        assertEquals(expected, actual);
    }

    @Test
    public void testDeletePatientSuccess() {
        Admission.registerPatient("#P1004", "Bob", "White", 50, "Male", "Cardiac", "Outpatient");
        String expected = "Patient was deleted successfully.";
        String actual = Admission.deletePatientById("#P1004");
        assertEquals(expected, actual);
    }

    @Test
    public void testAllocateBedSuccess() {
        Admission.registerPatient("#P1005", "Charlie", "Black", 60, "Male", "Surgery", "Inpatient");
        String actual = Admission.allocateBed("#P1005");
        assertTrue(actual.contains("Bed B01 allocated to Charlie"));
    }

    @Test
    public void testReleaseBedSuccess() {
        Admission.registerPatient("#P1006", "David", "Miller", 35, "Male", "Fracture", "Inpatient");
        Admission.allocateBed("#P1006");
        String expected = "BedB01 successfully released for patient ID: #P1006";
        String actual = Admission.releaseBed("#P1006");
        assertEquals(expected, actual);
    }

    @Test
    public void testPreventAllocatingOccupiedBedFailure() {
        Admission.registerPatient("#P1008", "Frank", "Taylor", 45, "Male", "Observation", "Inpatient");
        Admission.allocateBed("#P1008");
        String expected = "Error: Patient Frank already has bed B01allocated";
        String actual = Admission.allocateBed("#P1008");
        assertEquals(expected, actual);
    }

    @Test
    public void testPreventBedAllocationWhenFullFailure() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                Inpatient patient = new Inpatient("P" + row + col, "Test", "Patient", 30, "Male", "Condition", "B" + row + col);
                Admission.getWardBeds()[row][col] = patient;
            }
        }
        Admission.registerPatient("#P2021", "Extra", "Patient", 30, "Female", "Stable", "Inpatient");
        String actual = Admission.allocateBed("#P2021");
        assertTrue(actual.toLowerCase().contains("full") || actual.toLowerCase().contains("no available"));
    }

    @Test
    public void testSortPatientsBySurnameSuccess() {
        Admission.registerPatient("#P1003", "Zack", "Zulu", 22, "Male", "Checkup", "Outpatient");
        Admission.registerPatient("#P1001", "Adam", "Alpha", 25, "Male", "Checkup", "Outpatient");
        Admission.sortPatientsBySurname();
        String expectedFirstSurname = "Alpha";
        String actualFirstSurname = Admission.getPatientRecordsArray().get(0).getLastName();
        assertEquals(expectedFirstSurname, actualFirstSurname);
    }
}
