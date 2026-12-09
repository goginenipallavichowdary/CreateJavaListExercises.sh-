// Question 12: Write a Java program to remove a specified element from a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question12LinkedListRemoveSpecifiedElement {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.remove("Green"); // Remove the first instance of this color.
        System.out.println(colors);
    }
}
