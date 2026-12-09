// Question 8: Write a Java program to sort a given array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question8ArrayListSortColors {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.sort(colors); // Sort the strings alphabetically.
        System.out.println(colors);
    }
}
