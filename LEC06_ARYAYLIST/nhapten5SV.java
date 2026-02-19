package LEC06_ARYAYLIST;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class nhapten5SV {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            System.out.print("nhap ten SV " + (i + 1) + ": ");
            String name = scanner.nextLine();
            names.add(name);
        }
        System.out.println("danh sach sinh vien: ");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
