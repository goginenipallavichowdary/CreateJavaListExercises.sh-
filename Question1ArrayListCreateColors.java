// Question 1: Write a Java program to create a new array list, add some colors (string) and print out the collection.

import java.util.ArrayList;

public class Question1ArrayListCreateColors {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red"); // Add the colors one at a time.
        colors.add("Green");
        colors.add("Blue");
        System.out.println(colors);
    }
}
