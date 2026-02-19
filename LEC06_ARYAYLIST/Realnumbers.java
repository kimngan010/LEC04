package LEC06_ARYAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Realnumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> numbers = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            System.out.print("nhap so thuc " + (i + 1) + ": ");
            double x = scanner.nextDouble();
            numbers.add(x);
        }
        System.out.println("danh sach 7 so thuc: ");
        for (double num : numbers) {
            System.out.println(num);
        }
    }
}
