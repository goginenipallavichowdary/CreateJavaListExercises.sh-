// Question 3: Write a Java program to insert an element into the array list at the first position.

import java.util.ArrayList;
import java.util.Arrays;

public class Question3ArrayListInsertFirst {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.add(0, "Purple"); // Index 0 is the first position.
        System.out.println(colors);
    }
}
