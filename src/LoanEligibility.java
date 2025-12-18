import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter monthly income: ");
        int income = sc.nextInt();

        System.out.print("Enter credit score: ");
        int creditScore = sc.nextInt();

        if (age >= 21 && income >= 25000 && creditScore >= 700) {
            System.out.println("Loan Approved");
        } else {
            System.out.println("Loan Rejected");
        }

        sc.close();
    }
}

