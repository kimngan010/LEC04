package LEC4_080126;

import java.util.Scanner;

public class timtoado {

    public static int quadrant(double x, double y) {
        if (x > 0 && y > 0) {
            return 1;
        } else if (x < 0 && y > 0) {
            return 2;
        } else if (x < 0 && y < 0) {
            return 3;
        } else if (x > 0 && y < 0) {
            return 4;
        } else {
//            equals 0;
 return 0;
        }
    }
public static void Main (String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Enter x: ");
        double x = scanner.nextDouble();
        System.out.print ("Enter y: ");
        double y = scanner.nextDouble();
        System.out.print ("quadrant: " + quadrant(x,y));
    }
}
