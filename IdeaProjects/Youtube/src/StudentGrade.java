import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        String grade =
                (marks >= 91) ? "A+" :
                        (marks >= 86) ? "A" :
                        (marks >= 81) ? "A-" :
                        (marks >= 76) ? "B+" :
                        (marks >= 71) ? "B" :
                        (marks >= 66) ? "B-" :
                        (marks >= 61) ? "C+" :
                        (marks >= 50) ? "C" :
                        (marks >= 45) ? "D" : "F";

        System.out.println("Grade: " + grade);
    }
}