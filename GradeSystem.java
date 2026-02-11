
public class GradeSystem {

    public static void main(String[] args) {
        executeGradeReport(85);
    }

    public static void executeGradeReport(double score) {

        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }

        char letterGrade = calculateLetterGrade(score);

        displayPerformanceMessage(letterGrade);
    }

    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {

        if (score >= 80) return 'A';
        else if (score >= 70) return 'B';
        else if (score >= 60) return 'C';
        else if (score >= 50) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade) {

        if (grade == 'A') {
            System.out.println("Excellent performance!");
        } 
        else if (grade == 'B') {
            System.out.println("Very good performance!");
        } 
        else if (grade == 'C') {
            System.out.println("Good performance!");
        } 
        else if (grade == 'D') {
            System.out.println("Pass.");
        } 
        else {
            System.out.println("Fail. Work harder.");
        }
    }
}
