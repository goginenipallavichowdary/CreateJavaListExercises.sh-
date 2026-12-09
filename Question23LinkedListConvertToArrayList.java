// Question 23: Write a Java program to convert a linked list to array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class Question23LinkedListConvertToArrayList {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ArrayList<String> converted = new ArrayList<>(colors); // Copy into an ArrayList.
        System.out.println(converted);
    }
}
