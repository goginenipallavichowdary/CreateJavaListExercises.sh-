// Question 25: Write a Java program to test an linked list is empty or not.

import java.util.Arrays;
import java.util.LinkedList;

public class Question25LinkedListCheckEmpty {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before clear: " + colors.isEmpty());
        colors.clear();
        System.out.println("After clear: " + colors.isEmpty());
    }
}
