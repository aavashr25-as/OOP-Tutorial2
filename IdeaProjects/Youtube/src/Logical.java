import java.util.Scanner;

public class Logical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        if ((a + b) == c) {
            System.out.println("True: Third number is the sum of first two numbers.");
        } else {
            System.out.println("False: Third number is not the sum of first two numbers.");
        }
    }
}