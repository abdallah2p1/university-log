package university.data;

import university.model.Student;
import university.model.Subject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StudentDatabase {

    private static final Map<String, Student> STUDENTS = new HashMap<>();

    static {
        STUDENTS.put("32201001065", new Student(
                "32201001065",
                "عبد الله طاهر داود علي",
                "ABDALLAH THAHER DAOUD ALI",
                "password123",
                "الاتصالات وتكنولوجيا المعلومات - علم الحاسوب",
                "AMMAN",
                "2000886221",
                "2026/2025",
                "الفصل الدراسي الأول",
                Arrays.asList(
                        new Subject("30801474", "التدريب الميداني لطلبة علم الحاسوب",
                                "0 / 0", "0 / 0", "0", 0, ""),
                        new Subject("30801501", "مشروع التخرج",
                                "0 / 0", "0 / 0", "0", 0, ""),
                        new Subject("30801465", "تحليل الخوارزميات",
                                "0 / 0", "0 / 0", "0", 2, "")
                )
        ));

        STUDENTS.put("12345678", new Student(
                "12345678",
                "سارة أحمد محمود",
                "SARA AHMAD MAHMOUD",
                "sara2024",
                "هندسة البرمجيات",
                "AMMAN",
                "1999123456",
                "2026/2025",
                "الفصل الدراسي الثاني",
                Arrays.asList(
                        new Subject("20501301", "هياكل البيانات",
                                "18 / 20", "8 / 10", "15", 1, ""),
                        new Subject("20501302", "قواعد البيانات",
                                "16 / 20", "9 / 10", "14", 0, "ممتاز"),
                        new Subject("20501303", "الشبكات الحاسوبية",
                                "17 / 20", "10 / 10", "16", 0, "")
                )
        ));
    }

    public static Student findByIdAndPassword(String id, String password) {
        Student student = STUDENTS.get(id);
        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }

    public static boolean studentExists(String id) {
        return STUDENTS.containsKey(id);
    }
}
