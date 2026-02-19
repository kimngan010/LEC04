package LEC6_ARRYS;

import java.util.Scanner;
import java.util.Arrays;//

public class temp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("how many day' s temperatures? ");
        int n = scanner.nextInt();
        int[] temps = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Day " + (i + 1) + "'s high temp: ");
            temps[i] = scanner.nextInt();
            sum += temps[i];
        }
        double avg = (double) sum / n;
        System.out.println("average temp = " + avg);
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (temps[i] > avg) {
                count++;
            }
        }
        System.out.println(count + " days were above average. ");
        Arrays.sort(temps);// Sắp xếp mẳng temps theo thứ tự tăng dần
        System.out.println("two coldest days: " + temps[0] + ", " + temps[1]);
        System.out.println("two hottest days: " + temps[temps.length - 1] + ", " + temps[temps.length - 2]);

    }
}
