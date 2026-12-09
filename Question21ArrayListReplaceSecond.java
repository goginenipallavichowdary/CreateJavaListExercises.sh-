// Question 21: Write a Java program to replace the second element of a ArrayList with the specified element.

import java.util.ArrayList;
import java.util.Arrays;

public class Question21ArrayListReplaceSecond {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.set(1, "Purple"); // The second element is at index 1.
        System.out.println(colors);
    }
}
