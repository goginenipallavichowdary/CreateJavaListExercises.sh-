// Question 6: Write a Java program to remove the third element from a array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question6ArrayListRemoveThird {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.remove(2); // The third element is at index 2.
        System.out.println(colors);
    }
}
