package Lec05_12126;
import java.util.Scanner;
public class trang25while {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int sum = 0;
        System.out.print("Enter a number (0 to quit):");
        int number = console.nextInt();
        while (number != 0) {
            sum = sum + number;
            System.out.print("enter a number (0 to quit);");
            number = console.nextInt();
        }
        System.out.println("the total is " + sum);
    }
}
