import java.util.Scanner;

public class Inputs {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = in.nextInt();

        System.out.print("Enter your salary: ");
        double salary = in.nextDouble();

        System.out.println("Your age is " + age);
        System.out.println("Your Salary is " + salary);
    }
}