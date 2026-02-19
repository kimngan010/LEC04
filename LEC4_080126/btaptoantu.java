package LEC4_080126;

import java.util.Scanner;

public class btaptoantu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("what percentage did you earn? ");
        int percent = scanner.nextInt();
        if (percent >= 90) {
            System.out.println("you got an A!");
        }
        if (percent >= 80 && percent <= 100) {
            System.out.println("you got an B!");
        }
        if (percent >= 70 && percent <= 80) {
            System.out.println("you got an C!");
        }
        if (percent >= 60 && percent <= 70) {
            System.out.println("you got an B!");
        }
        if (percent < 60) {
            System.out.println("You got an F!");
        }
    }
}
