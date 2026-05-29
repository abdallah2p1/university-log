package university.model;

import java.util.List;

public class Student {

    private String studentId;
    private String name;
    private String nameEnglish;
    private String password;
    private String major;
    private String birthplace;
    private String nationalId;
    private String registrationDate;
    private String semester;
    private List<Subject> subjects;

    public Student(String studentId, String name, String nameEnglish,
                   String password, String major, String birthplace,
                   String nationalId, String registrationDate, String semester,
                   List<Subject> subjects) {
        this.studentId = studentId;
        this.name = name;
        this.nameEnglish = nameEnglish;
        this.password = password;
        this.major = major;
        this.birthplace = birthplace;
        this.nationalId = nationalId;
        this.registrationDate = registrationDate;
        this.semester = semester;
        this.subjects = subjects;
    }

    public String getStudentId()       { return studentId; }
    public String getName()            { return name; }
    public String getNameEnglish()     { return nameEnglish; }
    public String getPassword()        { return password; }
    public String getMajor()           { return major; }
    public String getBirthplace()      { return birthplace; }
    public String getNationalId()      { return nationalId; }
    public String getRegistrationDate(){ return registrationDate; }
    public String getSemester()        { return semester; }
    public List<Subject> getSubjects() { return subjects; }
}
