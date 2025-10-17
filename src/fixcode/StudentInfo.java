package fixcode;

public class StudentInfo {

    public String showStudentInfo(String name, int age, double gpa) {
        // Hilangkan trailing zero agar hasil "3.5" bukan "3.50"
        String gpaStr = (gpa % 1 == 0) ? String.format("%.0f", gpa) : String.valueOf(gpa);

        String result = "Name: " + name + "\n" +
                        "Age : " + age + "\n" +
                        "GPA : " + gpaStr + "\n";

        return result;
    }
}
