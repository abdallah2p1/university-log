package university.controller;

import university.data.StudentDatabase;
import university.model.Student;

public class LoginController {

    public Student login(String studentId, String password) {
        if (studentId == null || studentId.isBlank() ||
            password == null || password.isBlank()) {
            return null;
        }
        return StudentDatabase.findByIdAndPassword(studentId.trim(), password);
    }
}
