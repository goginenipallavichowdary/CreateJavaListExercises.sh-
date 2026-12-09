// Question 11: Write a Java program to display the elements and their positions in a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question11LinkedListDisplayPositions {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        int index = 0;
        for (String color : colors) {
            System.out.println(index + ": " + color);
            index++;
        }
    }
}
