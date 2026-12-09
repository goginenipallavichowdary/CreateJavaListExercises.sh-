// Question 13: Write a Java program to remove first and last element from a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question13LinkedListRemoveBothEnds {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.removeFirst();
        colors.removeLast();
        System.out.println(colors);
    }
}
