// Question 2: Write a Java program to iterate through all elements in a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question2LinkedListIterateColors {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        // Visit each color from first to last.
        for (String color : colors) {
            System.out.println(color);
        }
    }
}
