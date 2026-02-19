package LEC06_150126;

import java.util.Scanner;

public class BT1PTBH {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a, b, c;
        System.out.print("Enter a: ");
        a = scanner.nextDouble();
        System.out.print("Enter b: ");
        b = scanner.nextDouble();
        System.out.print("Enter c: ");
        c = scanner.nextDouble();
        if (a == 0) {
            System.out.print("Khong phai PTBH");
        } else {
            double delta = (b * b) - 4 * a * c;
            System.out.println (" delta = " + delta);
            if (delta < 0) {
                System.out.println("PTVN ");
            } else if (delta > 0) {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println ("PT co 2 nghiem phan biet ");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            } else {
                double x = -b / (2 * a);
                System.out.println("PT co 1 no kep");
                System.out.println("x= " + x);
            }
        }
    }
}
