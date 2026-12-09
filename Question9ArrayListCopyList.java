// Question 9: Write a Java program to copy one array list into another.

import java.util.ArrayList;
import java.util.Arrays;

public class Question9ArrayListCopyList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ArrayList<String> copy = new ArrayList<>();
        copy.addAll(colors); // Copy the elements into a separate list.
        System.out.println(copy);
    }
}
