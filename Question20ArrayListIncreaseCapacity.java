// Question 20: Write a Java program to increase the size of an array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question20ArrayListIncreaseCapacity {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.ensureCapacity(20); // Increase storage capacity without adding elements.
        System.out.println("Size after reserving capacity: " + colors.size());
        colors.add("Purple"); // Adding an element increases the list size.
        System.out.println("Size after adding a color: " + colors.size());
    }
}
