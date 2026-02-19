package LEC4_080126;

import java.util.Scanner;

public class ifelse2 {

    public static int findNumberMax(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter A: ");
        int a = scanner.nextInt();
        System.out.print("enter B: ");
        int b = scanner.nextInt();
        if (a == b) {
            System.out.println("please enter a != b");
        } else {
            System.out.println("Max number: " + findNumberMax(a, b));
        }
    }
}
