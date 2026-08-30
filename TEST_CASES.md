# LearnTrack – Test Cases

## Test Data

Use the following sample data while testing:

- Student: Bhavneet
- Email: bhavneet@gmail.com
- Specialization: Java
- Course: Java Backend
- Description: Core Java and Backend Development

## Test Cases

| ID | Test Case | Steps / Input | Expected Result |
|---|---|---|---|
| TC-01 | Add valid student | Select `1`, enter valid name, email and specialization | Student is created and an ID is displayed |
| TC-02 | Add student with empty name | Select `1`, leave name empty | `InvalidInputException` / invalid name message is displayed |
| TC-03 | Add student with invalid email | Select `1`, enter an invalid email such as `abc` | Invalid email message is displayed |
| TC-04 | View students | Select `2` after creating a student | Created student is displayed |
| TC-05 | Find existing student | Select `3`, enter an existing student ID | Correct student details are displayed |
| TC-06 | Find missing student | Select `3`, enter an ID that does not exist | `EntityNotFoundException` message is displayed |
| TC-07 | Add valid course | Select `4`, enter course name and description | Course is created and an ID is displayed |
| TC-08 | View courses | Select `5` after creating a course | Created course is displayed |
| TC-09 | Deactivate course | Select `7`, enter an existing course ID | Course becomes inactive |
| TC-10 | Activate course | Select `6`, enter the same course ID | Course becomes active |
| TC-11 | Enroll valid student | Create student and active course, select `8`, enter both IDs | Enrollment is created with `ACTIVE` status |
| TC-12 | Enroll missing student | Select `8`, enter a non-existing student ID | `EntityNotFoundException` is displayed |
| TC-13 | Enroll in inactive course | Deactivate a course, then select `8` and use its ID | Enrollment is rejected |
| TC-14 | Duplicate enrollment | Enroll the same student in the same course twice | Second enrollment is rejected |
| TC-15 | View enrollments | Select `9` after creating an enrollment | Enrollment details and status are displayed |
| TC-16 | Complete enrollment | Select `10`, enter an active enrollment ID | Enrollment status changes to `COMPLETED` |
| TC-17 | Cancel enrollment | Create another enrollment, select `11`, enter its ID | Enrollment status changes to `CANCELLED` |
| TC-18 | Missing enrollment | Select `10` or `11`, enter a non-existing enrollment ID | `EntityNotFoundException` is displayed |
| TC-19 | Invalid menu option | Enter an unsupported menu number | Invalid menu option message is displayed |
| TC-20 | Non-numeric menu input | Enter text instead of a menu number | Application asks for a valid number |

## Final Acceptance Test

A complete successful workflow should be:

1. Add a student.
2. Add a course.
3. Confirm the course is active.
4. Enroll the student.
5. View the enrollment and confirm `ACTIVE`.
6. Complete the enrollment.
7. View the enrollment and confirm `COMPLETED`.
8. Create another enrollment if required.
9. Cancel it and confirm `CANCELLED`.
10. Verify duplicate and invalid-input scenarios.
