// Question 13: Write a Java program to compare two array lists.

import java.util.ArrayList;
import java.util.Arrays;

public class Question13ArrayListCompareLists {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ArrayList<String> other = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println(colors.equals(other)); // Same elements in the same order.
    }
}
