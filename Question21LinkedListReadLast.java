// Question 21: Write a Java program to retrieve but does not remove, the last element of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question21LinkedListReadLast {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println("Last: " + colors.peekLast()); // Read without removing.
        System.out.println("List: " + colors);
    }
}
