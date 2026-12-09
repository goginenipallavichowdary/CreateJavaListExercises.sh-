// Question 14: Write a Java program to remove all the elements from a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question14LinkedListClearList {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.clear(); // Remove all elements.
        System.out.println(colors);
    }
}
