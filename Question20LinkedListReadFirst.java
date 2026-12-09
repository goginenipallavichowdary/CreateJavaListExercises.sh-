// Question 20: Write a Java program to retrieve but does not remove, the first element of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question20LinkedListReadFirst {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println("First: " + colors.peekFirst()); // Read without removing.
        System.out.println("List: " + colors);
    }
}
