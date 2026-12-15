# MediCare Hospital Admission System

A console-based Java application for registering and managing hospital patients and inpatient bed allocations. It is developed as a Maven project and includes JUnit 5 tests for core admission operations.

## Features

- Register patients as **INPATIENT**, **OUTPATIENT**, or **EMERGENCY**.
- Prevent duplicate patient IDs.
- Search for a patient by ID.
- Update patient name, gender, age, and medical condition.
- Delete patients and release their assigned beds automatically.
- Allocate beds only to inpatient patients.
- Prevent a patient from receiving more than one bed.
- Reject bed allocation when the 20-bed ward is full.
- Release occupied beds on discharge.
- Display:
  - All registered patients, sorted by surname
  - The ward layout
  - Available beds
  - Occupied beds
  - Ward occupancy percentage
  - A ward summary report
- Run automated JUnit 5 tests through Maven.

## Technology Stack

- Java
- Apache Maven
- JUnit 5 (Jupiter)
- GitHub Actions

The Maven configuration uses `maven.compiler.release` set to **25**. The source package is `com.mycompany.prog.b.assignement`.

## Project Structure

```text
.
├── .github/workflows/
│   └── admission.yml          # Maven build and test workflow
├── PROG-1B-ASSIGNEMENT/
│   ├── src/
│   │   ├── main/java/com/mycompany/prog/b/assignement/
│   │   │   ├── Main.java          # Console entry point and menu
│   │   │   ├── Admission.java     # Patient and ward management operations
│   │   │   ├── Patient.java       # Base patient model and categories
│   │   │   └── Inpatient.java     # Inpatient model with bed and ward details
│   │   └── test/java/TestClasses/
│   │       └── AdmissionTest.java # JUnit 5 test cases
│   ├── pom.xml                    # Module Maven configuration
│   └── target/                    # Generated Maven build output
├── pom.xml                        # Repository-level Maven configuration
└── README.md
```

## Prerequisites

- JDK 25 or a compatible JDK required by the configured Maven compiler release
- Apache Maven 3.x

Verify the installed tools:

```bash
java -version
mvn -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Ntokozo-Nkala/PROG1B-PROJECT-PART1.git
cd PROG1B-PROJECT-PART1
```

### 2. Build the project

```bash
mvn clean package
```

The build is a JAR packaging project. It may also copy compiled classes and test reports into the `target/` directory.

### 3. Run the application

Compile the source and run the console entry point:

```bash
mvn compile
java -cp target/classes com.mycompany.prog.b.assignement.Main
```

To run from the `PROG-1B-ASSIGNEMENT` module directory instead:

```bash
cd PROG-1B-ASSIGNEMENT
mvn compile
java -cp target/classes com.mycompany.prog.b.assignement.Main
```

## Application Menu

When the application starts, it presents a numbered menu:

| Option | Operation |
|---|---|
| 1 | Register a patient |
| 2 | Search for a patient by ID |
| 3 | Update patient details |
| 4 | Delete a patient |
| 5 | Display all patients, sorted by surname |
| 6 | Allocate a ward bed |
| 7 | Release a ward bed |
| 8 | Display the ward layout |
| 9 | Display available beds |
| 10 | Display occupied beds |
| 11 | Display ward occupancy percentage |
| 12 | Display a ward report |
| 13 | Exit |

Example patient category values are:

- `Inpatient`
- `Outpatient`
- `Emergency`

Category values are matched without case sensitivity.

## Ward and Bed Model

The ward is represented by a two-dimensional array with:

- 4 rows
- 5 columns
- 20 total beds

Beds are assigned sequentially as `B01` through `B20`. The first available position in row-major order is selected, and each bed can hold only one inpatient at a time.

## Running Tests

Run the complete JUnit 5 test suite from the repository root:

```bash
mvn test
```

Or run the tests from the module directory:

```bash
cd PROG-1B-ASSIGNEMENT
mvn test
```

The tests cover patient registration, searching, updating, deletion, duplicate IDs, bed allocation, bed release, full-ward handling, and surname sorting.

Maven Surefire reports are generated in:

```text
target/surefire-reports/
```

## Continuous Integration

The GitHub Actions workflow in `.github/workflows/admission.yml` runs on pushes and manual workflow dispatches. It packages the project and runs the Maven test suite.

## Data Persistence

This is an in-memory application. Patient and ward records exist only while the program process is running. Restarting the application clears all registered patients and bed assignments.

## Known Implementation Notes

- Patient records are stored in a static `ArrayList`.
- Ward beds are stored in a static `Inpatient[][]` array.
- The update operation updates name, gender, age, and medical condition fields.
- Maven test dependencies use JUnit Jupiter 5.10.3.
- The current workflow setup specifies JDK 22, while the Maven configuration specifies Java release 25; use JDK 25 locally to match `pom.xml` or update the workflow and compiler release to a common supported JDK version.

## Contributing

1. Create a feature branch.
2. Make focused changes.
3. Add or update JUnit tests for behavior changes.
4. Run `mvn test`.
5. Open a pull request with a clear description of the change.

## License

No license is currently specified for this repository. All rights remain with the repository owner unless a license is added.