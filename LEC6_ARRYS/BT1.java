package LEC6_ARRYS;

public class BT1 {

    public static void main(String[] args) {
        int[] numbers = new int[10];
        for (int i = 0; i < 8; i++) {
            numbers[i] = i * 2; // khi i = 0; numbers[0] = 0 * 2;
                                // khi i = 1; numbers[1] = 1 * 2;
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
}
