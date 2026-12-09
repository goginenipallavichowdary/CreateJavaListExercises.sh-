// Question 17: Write a Java program to join two linked lists.

import java.util.Arrays;
import java.util.LinkedList;

public class Question17LinkedListJoinLists {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        LinkedList<String> extra = new LinkedList<>(Arrays.asList("Pink", "Orange"));
        colors.addAll(extra); // Append the second list.
        System.out.println(colors);
    }
}
