// Question 10: Write a Java program to get the first and last occurrence of the specified elements in a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question10LinkedListFindFirstAndLastOccurrence {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.add("Green"); // Add a second occurrence.
        System.out.println("First index: " + colors.indexOf("Green"));
        System.out.println("Last index: " + colors.lastIndexOf("Green"));
    }
}
