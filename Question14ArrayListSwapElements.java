// Question 14: Write a Java program of swap two elements in an array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question14ArrayListSwapElements {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.swap(colors, 0, 2); // Switch the first and third colors.
        System.out.println(colors);
    }
}
