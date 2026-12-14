# University Enrollment & Billing System (Modular v2)

Refactored multi-file Object-Oriented Programming (OOP) architecture for the University Enrollment & Billing System.

## Package Structure
- `com.university.interfaces`: Segregated role capabilities (`Auditable`, `Billable`, `ClearanceEligible`, `DiscountEligible`, `Enrollable`, `FlatGrantEligible`, `RecordPrintable`, `StipendReceivable`)
- `com.university.model`: Encapsulated domain hierarchy (`UniversityMember`, `AcademicStudent`, `RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`)
- `com.university.service`: Safe polymorphic registry and service operations (`UniversityRegistryService`)
- `com.university.app`: Interactive console entry point (`UniversityConsoleApp`)

## Inheritance Structure (Multilevel)
```
UniversityMember (abstract)
 +-- AcademicStudent (abstract)
 |    +-- GraduateStudent
 |    |    +-- TeachingAssistant      <-- Level 4: Member -> Academic -> Graduate -> TA
 |    +-- RegularUndergrad
 |    +-- InternationalExchangeStudent
 +-- ExternalAuditor
```
`TeachingAssistant` now extends `GraduateStudent` and reuses its unit cap, tuition rate, lab/library fee and thesis topic; it only adds the assigned course and stipend. Because a TA is a graduate student, the constructor now also takes a thesis topic.

## Fixes for the Legacy Diagnosis
- **Mixed percentage/flat grant:** the old single grant method is split into `DiscountEligible` (rate 0.0-1.0) and `FlatGrantEligible` (PHP amount).
- **Tuition vs. stipend conflation:** a TA's tuition balance is now billed like any graduate student; the stipend is payroll (`StipendReceivable`) and shown separately.

## Build & Run
```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin com.university.app.UniversityConsoleApp
```
