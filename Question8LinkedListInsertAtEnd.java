// Question 8: Write a Java program to insert the specified element at the end of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question8LinkedListInsertAtEnd {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.addLast("Purple"); // Put the new color after the current last color.
        System.out.println(colors);
    }
}
