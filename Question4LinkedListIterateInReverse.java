// Question 4: Write a Java program to iterate a linked list in reverse order.

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class Question4LinkedListIterateInReverse {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Iterator<String> iterator = colors.descendingIterator(); // Start at the end.
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
