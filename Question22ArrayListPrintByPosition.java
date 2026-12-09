// Question 22: Write a Java program to print all the elements of a ArrayList using the position of the elements.

import java.util.ArrayList;
import java.util.Arrays;

public class Question22ArrayListPrintByPosition {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        // Use the index to read and print each element.
        for (int index = 0; index < colors.size(); index++) {
            System.out.println(index + ": " + colors.get(index));
        }
    }
}
