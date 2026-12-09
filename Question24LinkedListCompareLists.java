// Question 24: Write a Java program to compare two linked lists.

import java.util.Arrays;
import java.util.LinkedList;

public class Question24LinkedListCompareLists {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        LinkedList<String> other = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println(colors.equals(other)); // Same elements in the same order.
    }
}
