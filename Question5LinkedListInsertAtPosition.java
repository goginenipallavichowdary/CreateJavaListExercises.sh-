// Question 5: Write a Java program to insert the specified element at the specified position in the linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question5LinkedListInsertAtPosition {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.add(2, "Purple"); // Insert at index 2 and shift later items.
        System.out.println(colors);
    }
}
