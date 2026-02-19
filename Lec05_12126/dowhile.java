package Lec05_12126;

import java.util.Scanner;

public class dowhile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String phrase;
        do {
            System.out.print("type your password: ");
            phrase = scanner.next();
        } while (!phrase.equals("duytan"));
    }
}
