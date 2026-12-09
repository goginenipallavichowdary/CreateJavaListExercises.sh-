// Question 1: Write a Java program to append the specified element to the end of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question1LinkedListAppendElement {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.add("Purple"); // add() appends to a LinkedList.
        System.out.println(colors);
    }
}
