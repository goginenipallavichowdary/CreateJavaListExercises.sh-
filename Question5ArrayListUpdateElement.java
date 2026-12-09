// Question 5: Write a Java program to update specific array element by given element.

import java.util.ArrayList;
import java.util.Arrays;

public class Question5ArrayListUpdateElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.set(2, "Purple"); // Replace the color at index 2.
        System.out.println(colors);
    }
}
