package LEC06_ARYAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Sole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> numbers = new ArrayList<>();
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("nhap so thu tu " + (i+i)+ ": ");
            a[i] = scanner.nextInt();
        }
        System.out.println("cac so le: ");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 != 0) {
                System.out.println(a[i]);
            }
        }
    }
}
