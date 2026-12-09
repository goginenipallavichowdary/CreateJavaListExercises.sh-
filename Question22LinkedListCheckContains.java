// Question 22: Write a Java program to check if a particular element exists in a linked list.

import java.util.Arrays;
import java.util.LinkedList;

public class Question22LinkedListCheckContains {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        String target = "Blue";
        System.out.println(target + " found: " + colors.contains(target));
    }
}
