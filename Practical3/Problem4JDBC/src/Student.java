package Problem4JDBC.src;

public class Student {
    int studentId;
    String fullName;
    String email;
    String phone;
    int age;
    int courseId;

    Student(int studentId, String fullName, String email,
            String phone, int age, int courseId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.courseId = courseId;
    }

    @Override
    public String toString() {
        return studentId + " | " + fullName + " | " + email + " | "
                + phone + " | " + age + " | course " + courseId;
    }
}
