// Question 17: Write a Java program to empty an array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question17ArrayListClearList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.clear(); // Remove all elements at once.
        System.out.println(colors);
    }
}
