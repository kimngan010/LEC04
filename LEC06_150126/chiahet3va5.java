package LEC06_150126;

import java.util.Scanner;

public class chiahet3va5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("nhap n: ");
        n = scanner.nextInt();
        System.out.println("cac so tu 1 den n chia het cho 3 va 5: ");
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
