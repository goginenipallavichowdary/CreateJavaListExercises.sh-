// Question 3: Write a Java program to iterate through all elements in a linked list starting at the specified position.

import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class Question3LinkedListIterateFromPosition {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ListIterator<String> iterator = colors.listIterator(1); // Start at the second item.
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
