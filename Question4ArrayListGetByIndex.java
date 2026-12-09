// Question 4: Write a Java program to retrieve an element (at a specified index) from a given array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question4ArrayListGetByIndex {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        int index = 2; // Index 2 is the third position.
        System.out.println(colors.get(index));
    }
}
