package LEC06_ARYAYLIST;

import java.util.ArrayList;
import java.util.Arrays;

public class Example2_T8 {

    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("red");
        colors.add("yellow");
        colors.add("black");
        colors.add("white");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println(colors.get(i));
        }
        for (String color : colors) {
            System.out.println(color);
        }
    }
}
