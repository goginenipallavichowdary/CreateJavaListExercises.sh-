// Question 2: Write a Java program to iterate through all elements in a array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question2ArrayListIterateColors {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        // A for-each loop visits every color.
        for (String color : colors) {
            System.out.println(color);
        }
    }
}
