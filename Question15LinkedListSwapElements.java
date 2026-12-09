// Question 15: Write a Java program of swap two elements in a linked list.

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Question15LinkedListSwapElements {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.swap(colors, 0, 2); // Switch the first and third colors.
        System.out.println(colors);
    }
}
