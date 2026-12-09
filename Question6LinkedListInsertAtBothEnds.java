// Question 6: Write a Java program to insert elements into the linked list at the first and last position.

import java.util.Arrays;
import java.util.LinkedList;

public class Question6LinkedListInsertAtBothEnds {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.addFirst("Purple");
        colors.addLast("Pink");
        System.out.println(colors);
    }
}
