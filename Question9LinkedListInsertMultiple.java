// Question 9: Write a Java program to insert some elements at the specified position into a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question9LinkedListInsertMultiple {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.addAll(2, Arrays.asList("Purple", "Pink")); // Insert both colors starting at index 2.
        System.out.println(colors);
    }
}
