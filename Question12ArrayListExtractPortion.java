// Question 12: Write a Java program to extract a portion of a array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Question12ArrayListExtractPortion {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        List<String> portion = colors.subList(1, 3); // Include index 1 and stop before 3.
        System.out.println(portion);
    }
}
