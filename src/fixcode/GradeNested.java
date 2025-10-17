package fixcode;

public class GradeNested {

    public String getGradeInfo(String subject, int score) {
        String grade;
        String subjectOutput = subject;

        // Cek nama mapel
        if (subject.equalsIgnoreCase("Math")) {
            // Math: A ≥ 90, B ≥ 75, C < 75
            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else {
                grade = "C";
            }

        } else if (subject.equalsIgnoreCase("English")) {
            // English: A ≥ 85, B ≥ 70, C < 70
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else {
                grade = "C";
            }

        } else {
            // Subjek tidak dikenal
            subjectOutput = "Unknown";
            grade = "N/A";
        }

        return "Subject: " + subjectOutput + ", Grade: " + grade;
    }
}
