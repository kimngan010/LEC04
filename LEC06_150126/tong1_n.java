
package LEC06_150126;
import java.util.Scanner;
public class tong1_n {
    public static void main (String [] args ){
        Scanner scanner = new Scanner (System.in);
        int n ;
        int tong = 0;
        System.out.print ("nhap n: ");
        n = scanner.nextInt ();
        for (int i = 1; i <= n; i++){
            tong += i;
        }
        System.out.println(" tong cac so tu 1 den n = " + tong);
    } 
}
