import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of classes conducted: ");
        int conductclass = sc.nextInt();

        System.out.print("Enter the no. of classes attended by the students: ");
        int attendclass = sc.nextInt();

        double attendance = ((double) attendclass / conductclass) * 100;
        System.out.println(attendance);

        if (attendance >= 75)
            System.out.print("Eligible for exam");
        else
            System.out.print("Not Eligible");
    }
}