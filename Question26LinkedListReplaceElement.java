// Question 26: Write a Java program to replace an element in a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question26LinkedListReplaceElement {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.set(2, "Purple"); // Replace the color at index 2.
        System.out.println(colors);
    }
}
