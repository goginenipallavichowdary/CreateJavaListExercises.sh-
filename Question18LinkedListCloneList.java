// Question 18: Write a Java program to clone an linked list to another linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question18LinkedListCloneList {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        @SuppressWarnings("unchecked") // clone() returns Object.
        LinkedList<String> copy = (LinkedList<String>) colors.clone();
        System.out.println(copy);
    }
}
