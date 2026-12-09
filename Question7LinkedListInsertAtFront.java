// Question 7: Write a Java program to insert the specified element at the front of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question7LinkedListInsertAtFront {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.addFirst("Purple"); // Put the new color before the current first color.
        System.out.println(colors);
    }
}
