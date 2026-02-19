package LEC6_ARRYS;

import java.util.Scanner;

public class nhapmang {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("nhap a " + i + " : ");
            a[i] = scanner.nextInt();
        }
        System.out.print(" cac phan tu trong mang: ");
        for (int i = 0; i < n; i++) {
            System.out.print (a[i] + " ");
        }
    }
}
