// Question 7: Write a Java program to search an element in a array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question7ArrayListSearchElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        String target = "Blue";
        System.out.println(target + " found: " + colors.contains(target));
    }
}
