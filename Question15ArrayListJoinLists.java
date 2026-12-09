// Question 15: Write a Java program to join two array lists.

import java.util.ArrayList;
import java.util.Arrays;

public class Question15ArrayListJoinLists {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ArrayList<String> extra = new ArrayList<>(Arrays.asList("Pink", "Orange"));
        colors.addAll(extra); // Append all the colors from the second list.
        System.out.println(colors);
    }
}
