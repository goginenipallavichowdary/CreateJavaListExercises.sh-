// Question 16: Write a Java program to shuffle the elements in a linked list.

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Question16LinkedListShuffleColors {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.shuffle(colors); // The order may change on each run.
        System.out.println(colors);
    }
}
