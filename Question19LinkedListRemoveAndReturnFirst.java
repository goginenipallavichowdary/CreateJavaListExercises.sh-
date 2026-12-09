// Question 19: Write a Java program to remove and return the first element of a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question19LinkedListRemoveAndReturnFirst {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        String first = colors.pollFirst(); // Return and remove the first color.
        System.out.println("Removed: " + first);
        System.out.println("Remaining: " + colors);
    }
}
